package itransport.oim.intf.ts.util;

import itransport.oim.intf.ts.LinkManager;
import itransport.oim.intf.ts.bao.AbstractSystemAlarm;
import itransport.oim.intf.ts.bao.IBAOSystemAlarm;
import itransport.oim.intf.ts.common.exception.LinkManagerException;
import itransport.oim.intf.ts.common.link.Link;
import itransport.oim.intf.ts.function.ISaver;
import itransport.oim.ts.corba.TS_OIE_InterfaceHelper;
import itransport.utils.NamingService;
import itransport.utils.exception.NamingServiceException;

import org.apache.log4j.Logger;

import IT2TS.sendTSObjectHelper;
import TS2IT.sendITObjectHelper;

/**
 * <p>
 * Title: ActionHelper
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * helper class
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
 *          Version Date Author Remarks -------------------------------------- 1.1 20050913 TMY Added synchronized flag
 *          for indicating whether 1st TS-IT ping has been recv since CORBA server is registered on TS name server
 */

public class ActionHelper {
	private static Logger log = Logger.getLogger(ActionHelper.class);

	/*
	 * [20050913] TMY: added semaphore for flag indicating whether 1st TS-IT ping has been recv since CORBA server is
	 * registered on TS name server
	 */
	private static final Object _lockFirstTSITPingRecv = new Object();
	private static boolean _firstTSITPingRecv = false;

	private ActionHelper() {
	}

	// private static QueueManager manager = QueueManager.getInstance();
	private static ISaver _saver = BeanFactory.getSaver();

	/**
	 * check TSNaming Service, if any exception thrown during the process
	 * <p>
	 * the system will destroy TSNaming Service and clear the remote object reference cache
	 * 
	 * @exception NamingServiceException
	 * */
	public static void checkNameServerTS() throws NamingServiceException {
		try {
			NamingService tsNaming = BeanFactory.getNamingServiceTS();
			sendITObjectHelper.narrow(tsNaming.lookup(PropertiesTSIntf.getNameContextTSIT()));
			sendTSObjectHelper.narrow(tsNaming.lookup(PropertiesTSIntf.getNameContextITTS()));
			tsNaming.setStatus(true);
		} catch (Exception ex) {
			throw new NamingServiceException(ex);
		}
	}

	/**
	 * check ITNaming Service, if any exception thrown during the process
	 * <p>
	 * the system will destroy ITNaming Service and clear the remote object reference cache
	 * 
	 * @exception NamingServiceException
	 * */
	public static void checkNameServerITPT() throws NamingServiceException {
		try {
			NamingService itNaming = BeanFactory.getNamingServiceITPT();
			TS_OIE_InterfaceHelper.narrow(itNaming.lookup(PropertiesTSIntf.getNameContextITOIE()));
			itNaming.setStatus(true);
		} catch (Exception ex) {
			throw new NamingServiceException(ex);
		}
	}

	/**
	 * open/release system generated alarms (link status alarm & no traffic measure data alarm)
	 * 
	 * @param alarm
	 *            AbstractSystemAlarm
	 * @param action
	 *            int
	 * @exception Exception
	 * */
	public static void handleSystemAlarm(AbstractSystemAlarm alarm, int action) throws Exception {
		switch (action) {
		case Constant.OPEN_ALARM_ACTION:
			alarm.open();
			break;
		case Constant.RELEASE_ALARM_ACTION:
			alarm.release();
			break;
		default:
			break;
		}
	}

	/**
	 * check whether traffic measure data has not been received for more than the timeout duration.
	 * 
	 * @exception Exception
	 * */
	public static void checkNoTrafficMeasureData() throws Exception {
		if (TimerHelper.isNoTrafficMeasureDataTimedOut()) {
			/*
			 * if no data receiving alarm has been released then raise a new thread to open a new no data receiving
			 * alarm
			 */
			AbstractSystemAlarm idle = BeanFactory.getSystemAlarmNoTrafficMeasureData();
			IBAOSystemAlarm bao = BeanFactory.getBAOSystemAlarm();
			bao.open(idle);
		}
	}

	/**
	 * check whether the ITTSLink is down or not, if the link is down
	 * <p>
	 * then open a link down alarm. call link method check first, if link
	 * <p>
	 * down then open a link status down alarm
	 * 
	 * @exception Exception
	 * */
	public static void pingExtLink() throws Exception {
		Link link = LinkManager.getInstance().getLink(Constant.IT_TS_LINK);
		link.check();
	}

	/**
	 * check whether IT_TS_LINK and OIE_IT_LINK are up or not
	 * <p>
	 * both of them are up then it is unblocked, else this system will deny access
	 * */
	public static void checkLinksStatus() {
		Link oieLink = null;
		Link itLink = null;
		try {
			oieLink = LinkManager.getInstance().getLink(Constant.OIE_IT_LINK);
		} catch (LinkManagerException ex) {
			log.error("Get OIE-TSIntf link Error.", ex);
			throw new org.omg.CORBA.OBJECT_NOT_EXIST();
		}

		try {
			itLink = LinkManager.getInstance().getLink(Constant.IT_TS_LINK);
		} catch (LinkManagerException ex) {
			log.error("Get TS-TSIntf link Error.", ex);
			throw new org.omg.CORBA.OBJECT_NOT_EXIST();
		}

		/* check whether OIE_IT_LINK is up or not */
		if (!oieLink.isLinkUp()) {
			log.warn("OIE-TSIntf link down.");
			throw new org.omg.CORBA.OBJECT_NOT_EXIST();
		}
		/* check whether IT_TS_LINK is up or not */
		if (!itLink.isLinkUp()) {
			log.warn("TS-TSIntf link down.");
			throw new org.omg.CORBA.OBJECT_NOT_EXIST();
		}
	}

	/**
	 * [20050913] TMY: added flag for indicating whether 1st TS-IT Ping has been recv since CORBA server is registered
	 * on TS name server
	 * <p>
	 * This flag will be set to false immediately after the registration of CORBA server on TS name server
	 * <p>
	 * 
	 * @param: value boolean
	 */
	public static void setFirstTSITPingRecvFlag(boolean value) {
		synchronized (_lockFirstTSITPingRecv) {
			_firstTSITPingRecv = value;
		}
	}

	/**
	 * [20050913] TMY: get status of flag for indicating whether 1st TS-IT Ping has been recv since CORBA server is
	 * registered on TS name server
	 * <p>
	 * 
	 * @return: boolean
	 */
	public static boolean getFirstTSITPingRecvFlag() {
		synchronized (_lockFirstTSITPingRecv) {
			return _firstTSITPingRecv;
		}
	}
}