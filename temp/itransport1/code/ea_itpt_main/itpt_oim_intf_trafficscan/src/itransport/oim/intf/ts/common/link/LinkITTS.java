package itransport.oim.intf.ts.common.link;

import itransport.oim.intf.ts.TSInterface;
import itransport.oim.intf.ts.bao.AbstractSystemAlarm;
import itransport.oim.intf.ts.bao.IBAOSystemAlarm;
import itransport.oim.intf.ts.client.CorbaClientOIE;
import itransport.oim.intf.ts.client.CorbaClientTS;
import itransport.oim.intf.ts.common.ServiceLocator;
import itransport.oim.intf.ts.common.exception.LinkException;
import itransport.oim.intf.ts.util.ActionHelper;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.ITTSUtil;
import itransport.oim.intf.ts.util.PropertiesTSIntf;
import itransport.oim.intf.ts.util.TimerHelper;
import itransport.utils.NamingService;

import org.apache.log4j.Logger;

import IT2TS.sendTSObject;
import TS2IT.T_Alarm;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * Abstract of IT_TS_LINK(external link), describe attributes and behaviors
 * <p>
 * of IT_TS_LINK
 * <p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET Singapore Technologies
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.1
 * 
 *          <p>
 *          Revision 1.1 2005/08/26 Tao Xuesong
 *          <p>
 *          <code>Problem : </code> When IT_TS_LINK starts up, send TSO_Ping() to OIEngine twice
 *          <p>
 *          <code>Solution :</code> Take place of link check process at startup() method with sending ping to
 *          TrafficScan Side
 * 
 *          Version Date Author Remarks ---------------------------------------- 1.1 20050826 TXS Perform link check
 *          within startup() by pinging TrafficScan 1.2 20050912 TMY Added initCorbaServer() method to
 *          register/re-register CORBA server object on TS name server 1.2 20050913 TMY Init/re-init Corba server object
 *          on TS name server when startup() is called 1.2 20050913 TMY Re-register CORBA server reference on TS name
 *          server upon encountering ServiceLocatorException in startup(), retry ping after reconnection interval 1.2
 *          20050913 TMY No need to wait for first TS-IT Ping timeout if first TS-IT Ping has been received after CORBA
 *          server is registered on TS name server 1.3 20051114 TMY Log the retrieval of the corbaClientTS reference.
 *          This requires getting the reference before it is retrieved on an on-demand basis when sendPing() is executed
 */

public class LinkITTS extends Link {
	private static Logger log = Logger.getLogger(LinkITTS.class);

	private NamingService _remote = null;
	private static boolean _ready = false;

	// private final static String START_MESSAGE = "Register ITransport Corba Servant into TS Name Server Start.";
	// private final static String END_MESSAGE = "Register ITransport Corba Servant into TS Name Server End.";
	// private final static String FAIL_MESSAGE = "Register ITransport Corba Servant into TS Name Server Error.";

	/**
	 * check the link is up or not.
	 * <p>
	 * OIEITLink down : ITTSLink down
	 * <p>
	 * TSNaming Service down : ITTSLink down
	 * <p>
	 * ITNaming Service down : ITTSLink down
	 * <p>
	 * send ping to Traffic Scan side, any corba exception catched : ITTSLink down
	 * <p>
	 * cannot receive any request from Traffic Scan side during the expired timer : ITTSLink down
	 * <p>
	 * 
	 * @exception LinkException
	 * */
	@Override
	public void check() {
		try {
			/* send ping to TrafficScan Side */
			CorbaClientTS corbaClientTS = BeanFactory.getCorbaClientTS();
			corbaClientTS.ping();
		} catch (Exception ex) {
			log.error("Link check Error.", ex);
			if (!(ex instanceof org.omg.CORBA.OBJECT_NOT_EXIST)) {
				this.setLinkStatus(false);
			}
		}
	}

	/**
	 * build a new link
	 * <P>
	 * That means need to build a new servant and register it in the name server
	 * <p>
	 * register the namingservice
	 * 
	 * @exception LinkException
	 * */
	@Override
	public void build() throws LinkException {
		try {
			log.info("Register ITransport Corba Servant into TS Name Server Start.");
			/* destroy & re-register TS Naming Service Object */
			BeanFactory.destroyNamingServiceTS();
			_remote = BeanFactory.getNamingServiceTS();
			_remote.register();
			/* set _ready as true and notify all waiting threads in this object */
			synchronized (this) {
				_ready = true;
				notifyAll();
			}

			/*
			 * clear existing TS Corba client object reference inside ServiceLocator, so that the latest reference for
			 * CorbaClientTS is used
			 */
			ServiceLocator.getInstance().clearTSService();
			log.info("Register ITransport Corba Servant into TS Name Server End.");
			_remote.run();
		} catch (Exception ex) {
			log.error("Register ITransport Corba Servant into TS Name Server Error.", ex);
			throw new LinkException(ex);
		}
	}

	/**
	 * destory current link
	 * 
	 * @exception LinkException
	 * */
	@Override
	public synchronized void shutdown() {
		this.setLinkStatus(false);
	}

	/**
	 * override the parent setLinkUp method. if the linkStatus is false that means
	 * <p>
	 * the link is down already.
	 * 
	 * @param linkStatus
	 *            boolean
	 * */
	@Override
	public synchronized void setLinkStatus(boolean linkStatus) {
		if (!linkStatus) {
			if (this.isLinkUp()) {
				log.info("External " + super.LINK_DOWN_MESSAGE);
			}
			this.setInitialEstab(true); // set initialized
			TimerHelper.resetTimer(); // reset timer
			/**
			 * If it is not the first time for application to run then make all system made threads waiting
			 * */
			if (!TSInterface.isInitialStartup()) {
				ITTSUtil.startThreadsWaiting();
			}
			ITTSUtil.startupITTSLinkThread();
		}

		this.linkUp = linkStatus;

		if (TSInterface.isInitialStartup()) {
			return;
		}

		/* handle Link status alarm */
		AbstractSystemAlarm systemAlarmLinkStatus = BeanFactory.getSystemAlarmLinkStatus();
		IBAOSystemAlarm bao = BeanFactory.getBAOSystemAlarm();

		try {
			if (!isLinkUp()) {
				bao.open(systemAlarmLinkStatus);
			} else {
				bao.release(systemAlarmLinkStatus);
			}
		} catch (Exception ex) {
			log.error("LinkStatusAlarm Error.", ex);
		}
		/* end of handling */
	}

	/**
	 * link start up. The following is steps : 1. register ITTS servant in TS NamingServer. Go to next step till it is
	 * successful
	 * <p>
	 * 2. send ping to TrafficScan Side
	 * <p>
	 * 3. send a link status down closure alarm to OIEngine
	 * <p>
	 * 
	 * @exception LinkException
	 * */
	// [20051114] TMY: Log the retrieval of the corbaClientTS reference. This requires getting the reference before it
	// is retrieved on an on-demand basis when sendPing() is executed
	@Override
	public void startup() throws LinkException {
		try {
			/* [20050913] TMY: init/re-init Corba server object on TS name server */
			initCorbaServer();

			/*
			 * send ping to TrafficScan Side Revision 1.1 by Tao Xuesong
			 */
			try {
				log.info("Get TS reference Start.");
				/* clear TSIT Service inside ServiceLocator */
				ServiceLocator.getInstance().clearTSService();
				/* first attempt to get CorbaClientTS reference for pinging TS during TS-IT link setup */
				// [20051114] TMY: get the corbaClientTS reference now instead of deferring until it is retrieved on an
				// on-demand basis when sendPing() is executed
				sendTSObject sendTSObjectRef = ServiceLocator.getInstance().getSendTSObject();
				log.info("Get TS reference End.");

				CorbaClientTS corbaClientTS_FirstAttempt = BeanFactory.getCorbaClientTS();
				corbaClientTS_FirstAttempt.ping();
			} catch (Exception ex) {
				// [20051114] TMY: check whether exception is due to problem in getting client reference or ping error
				if (ex instanceof itransport.library.common.exception.ServiceLocatorException)
					log.error("Get TS reference Error. Cannot connect to TS. To retry later.", ex);
				else
					log.error("IT_TS ping Error.", ex);

				/*
				 * [20050913] TMY: re-register CORBA server reference on TS name server upon encountering
				 * ServiceLocatorException, retry ping after reconnection interval
				 */
				while (true) {
					try {
						initCorbaServer();

						try {
							Thread.sleep(PropertiesTSIntf.getCPerioConnect());
						} catch (InterruptedException ie) {
						}

						log.info("Get TS reference Start.");
						/* clear TSIT Service inside ServiceLocator */
						ServiceLocator.getInstance().clearTSService();
						/* retry getting CorbaClientTS reference for pinging TS during TS-IT link setup */
						// [20051114] TMY: get the corbaClientTS reference now instead of deferring until it is
						// retrieved on an on-demand basis when sendPing() is executed
						sendTSObject sendTSObjectRef = ServiceLocator.getInstance().getSendTSObject();
						log.info("Get TS reference End.");

						CorbaClientTS corbaClientTS_Retry = BeanFactory.getCorbaClientTS();
						corbaClientTS_Retry.ping();
						break;
					} catch (Exception ex1) {
						if (ex1 instanceof itransport.library.common.exception.ServiceLocatorException)
							log.error("Get TS reference Error. Cannot connect to TS. To retry later.", ex1);
						else
							log.error("IT_TS ping Error.", ex1);
					}
				}

				// return;
			}
			/* End of Revision 1.1 */

			/*
			 * [20050913] TMY: no need to wait if first TS-IT Ping has been received after CORBA server is registered on
			 * TS name server
			 */
			if (!ActionHelper.getFirstTSITPingRecvFlag()) {
				/*
				 * revision 1.2
				 */
				// wait at least C_PERIO_PING_TIMEOUT
				log.info("First TS_IT ping timeout check Start.");
				Object lock = ITTSUtil.getLockFirstPingTimeout();
				synchronized (lock) {
					try {
						log.debug("First TS_IT ping wait Start.");
						lock.wait(PropertiesTSIntf.getCPerioPingTimeout());
						log.debug("First TS_IT ping wait End. " + new java.util.Date(TimerHelper.getLastPingTime()));
					} catch (Exception interrupted) {
						log.warn("Wait interrupted.", interrupted);
					}
				}
				log.info("First TS_IT ping timeout check End.");

				/**
				 * check it is ping timeout or not
				 * */
				if (TimerHelper.isPingTimeout()) {
					log.warn("TS_IT ping timed out.");
					this.setLinkStatus(false);
					return;
				}
			}
			log.info("External " + super.LINK_UP_MESSAGE);

			if (!TSInterface.isInitialStartup()) {
				this.setLinkStatus(true);
				return;
			}

			/*
			 * It it is the first time for application to run, system will send a link status closure alarm to OIEngine
			 */
			AbstractSystemAlarm linkStatus = BeanFactory.getSystemAlarmLinkStatus();
			long current = System.currentTimeMillis();
			T_Alarm alarm = linkStatus.generate(current, current, Constant.RELEASED_ALARM);

			CorbaClientOIE oieClient = BeanFactory.getCorbaClientOIE();
			oieClient.push(alarm);
			this.setLinkStatus(true);
		} catch (Exception ex) {
			/* exception encountered after ping is recv from TS, caused by sending alarm to OIE */
			if (!(ex instanceof org.omg.CORBA.OBJECT_NOT_EXIST)) {
				ITTSUtil.startupITTSLinkThread();
			}
			throw new LinkException(ex);
		}
	}

	/*
	 * public void notifyTimeout(){ synchronized(ITTSUtil.getLock()){ notifyAll(); } }
	 */

	/**
	 * start a thread to build link
	 * */
	private void startLinkBuild() {
		new Thread(new Runnable() {
			@Override
			public void run() {
				while (true) {
					try {
						build();
						break;
					} catch (Exception ex) {
						log.error("Link build Error.", ex);
					}

					try {
						Thread.sleep(PropertiesTSIntf.getCPerioConnect());
					} catch (Exception ex) {
					}
				}
			}
		}).start();
	}

	/**
	 * [20050912] TMY: added method to register/re-register CORBA server object on TS name server
	 * <p>
	 * Existing ORB will be shutdown and set to null. New ORB will be then be created & started
	 * <p>
	 */
	private void initCorbaServer() {
		/*
		 * reset flag for indicating whether first TS-IT Ping has been recv since CORBA server is registered on TS name
		 * server
		 */
		ActionHelper.setFirstTSITPingRecvFlag(false);

		/* shutdown any existing ORB, create new ORB, start ORB */
		this.startLinkBuild();

		/* wait for completion of name context binding in NamingService.register(String, Object) */
		synchronized (this) {
			while (!_ready) {
				try {
					wait();
				} catch (InterruptedException interrupted) {
				}
			}
			_ready = false;
		}
	}
}