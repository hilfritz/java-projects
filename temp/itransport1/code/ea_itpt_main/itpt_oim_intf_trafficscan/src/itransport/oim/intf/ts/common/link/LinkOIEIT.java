package itransport.oim.intf.ts.common.link;

import itransport.oim.intf.ts.LinkManager;
import itransport.oim.intf.ts.TSInterface;
import itransport.oim.intf.ts.cache.BufferTSAlarm;
import itransport.oim.intf.ts.cache.BufferTSAlarmStatus;
import itransport.oim.intf.ts.cache.DBCacheTSFault;
import itransport.oim.intf.ts.cache.ICache;
import itransport.oim.intf.ts.client.CorbaClientOIE;
import itransport.oim.intf.ts.common.ServiceLocator;
import itransport.oim.intf.ts.common.exception.LinkException;
import itransport.oim.intf.ts.common.exception.LinkManagerException;
import itransport.oim.intf.ts.function.IProcessor;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.ITTSUtil;
import itransport.oim.intf.ts.util.PropertiesTSIntf;
import itransport.oim.ts.corba.TS_OIE_Interface;
import itransport.utils.NamingService;

import java.util.Iterator;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * Abstract of OIE_IT_LINK(internal link), describe attributes and behaviors
 * <p>
 * of OIE_IT_LINK
 * <p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET Singapore Technologies
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class LinkOIEIT extends Link {
	private static Logger log = Logger.getLogger(LinkOIEIT.class);
	private static final String METHOD_DIR_TSI_OIE = "TSI->OIE: ";
	private final NamingService _remote = null;
	private final static Object _lock = new Object();

	// private final static String CONNECT_OIE_FAIL = "Cannot connect to OIE. To retry.";
	// private final static String PING_OIE_FAIL = "Ping OIE Error. To retry.";
	// private final static String GET_REF_START = "Get OIE reference Start";
	// private final static String GET_REF_END = "Get OIE reference End";

	/**
	 * check OIEITLink up or down.
	 * <p>
	 * ITNaming Service down : OIEITLink down
	 * <p>
	 * send ping to OIEngine, any corba exception catched : OIEITLink down
	 * <p>
	 * 
	 * */
	@Override
	public void check() {
		try {
			// send ping to OIEngine
			CorbaClientOIE corbaClientOIE = BeanFactory.getCorbaClientOIE();
			corbaClientOIE.ping();
		} catch (Exception ex) {
			log.error("Link check Error.", ex);
			if (!(ex instanceof org.omg.CORBA.OBJECT_NOT_EXIST)) {
				this.setLinkStatus(false);
			}
		}
	}

	/**
	 * if the linkStatus is false that means the link is down already.
	 * <p>
	 * this system will set initialized true and set ITTS3Link status
	 * <p>
	 * down.
	 * 
	 * @param linkStatus
	 *            boolean
	 */
	@Override
	public synchronized void setLinkStatus(boolean linkStatus) {
		if (!linkStatus) {
			if (this.isLinkUp()) {
				log.info("Internal " + super.LINK_DOWN_MESSAGE);
			}
			this.setInitialEstab(true); // set initialized

			/* clear BufferTSAlarmStatus and BufferTSAlarm */
			BufferTSAlarmStatus.getInstance().clear();
			BufferTSAlarm.getInstance().clear();
			/**
			 * If it is not the first time for application to run then make all system made threads waiting
			 * */
			if (!TSInterface.isInitialStartup()) {
				ITTSUtil.startThreadsWaiting();
				ITTSUtil.startThreadWaiting(BeanFactory.getRunnableIntLinkStatusMonitor());
			}

			ITTSUtil.startupThread();

			try {
				LinkManager.getInstance().getLink(Constant.IT_TS_LINK).setLinkStatus(false);
			} catch (LinkManagerException ex) {
				log.error("Get link Error.", ex);
			}
		} else {
			this.setInitialEstab(false);
		}

		this.linkUp = linkStatus;
	}

	/**
	 * link start up
	 * 
	 * @exception LinkException
	 * */
	@Override
	public void startup() throws LinkException {
		BeanFactory.destroyNamingServiceITPT();
		/* obtarins the OIEngine reference from Naming Server */
		TS_OIE_Interface oieInterface = null;
		while (true) {
			log.info("Get OIE reference Start.");
			try {
				ServiceLocator.getInstance().clear(); // clear all object reference in cache
				oieInterface = locator.getTSOIEInterface();
				log.info("Get OIE reference End.");
				break;
			} catch (Exception ex) {
				log.error("Get OIE reference Error. Cannot connect to OIE. To retry later.", ex);
				try {
					Thread.sleep(PropertiesTSIntf.getCPerioConnect());
				} catch (InterruptedException interrupted) {
					log.warn("Sleep interrupted.", ex);
				}
			}
		}

		/* send first TSO_Ping to OIE */
		log.info(METHOD_DIR_TSI_OIE + "First TSO_Ping() Start.");
		oieInterface.TSO_Ping();
		log.info(METHOD_DIR_TSI_OIE + "First TSO_Ping() End.");

		log.info("Internal " + super.LINK_UP_MESSAGE);

		/* push current alarm in cache to OIEngine */
		this.pushAlarmsToOIE();

		this.setLinkStatus(true);

		/* start periodic TSO_Ping */
		ITTSUtil.startThread(BeanFactory.getRunnableIntLinkStatusMonitor());
	}

	/**
	 * push current alarm in cache to OIEngine
	 * 
	 * @exception LinkException
	 * */
	private void pushAlarmsToOIE() throws LinkException {
		try {
			ICache cache = DBCacheTSFault.getInstance();
			int length = cache.size();
			if (length == 0) {
				return;
			}

			Iterator iterator = cache.values();
			IProcessor processor = BeanFactory.getProcessor();
			T_Alarm[] alarms = new T_Alarm[length];

			int i = 0;
			while (iterator.hasNext()) {
				alarms[i] = (T_Alarm) iterator.next();
				i++;
			}
			/* process the current alarm array */
			processor.process(alarms);
		} catch (Exception ex) {
			log.error("Push alarm to OIE Error.", ex);
			throw new LinkException(ex);
		}
	}

	@Override
	public void build() throws LinkException {
		throw new UnsupportedOperationException(super.UNSUPPORTED_OPERATION);
	}

	@Override
	public void shutdown() {
		throw new UnsupportedOperationException(super.UNSUPPORTED_OPERATION);
	}
}
