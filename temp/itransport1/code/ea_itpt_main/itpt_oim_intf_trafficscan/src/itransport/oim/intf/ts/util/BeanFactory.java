package itransport.oim.intf.ts.util;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.ts.bao.AbstractSystemAlarm;
import itransport.oim.intf.ts.bao.BAOSystemAlarm;
import itransport.oim.intf.ts.bao.CorbaServerTS;
import itransport.oim.intf.ts.bao.IBAOSystemAlarm;
import itransport.oim.intf.ts.bao.RunnableExtLinkStatusMonitor;
import itransport.oim.intf.ts.bao.RunnableNoTrafficMeasureDataTimeoutCheck;
import itransport.oim.intf.ts.bao.SystemAlarmLinkStatus;
import itransport.oim.intf.ts.bao.SystemAlarmNoTrafficMeasureData;
import itransport.oim.intf.ts.client.CorbaClientOIE;
import itransport.oim.intf.ts.client.CorbaClientTS;
import itransport.oim.intf.ts.common.naming.NamingServiceITPT;
import itransport.oim.intf.ts.common.naming.NamingServiceTS;
import itransport.oim.intf.ts.function.IProcessor;
import itransport.oim.intf.ts.function.IReceiver;
import itransport.oim.intf.ts.function.ISaver;
import itransport.oim.intf.ts.function.IValidator;
import itransport.oim.intf.ts.function.Processor;
import itransport.oim.intf.ts.function.Receiver;
import itransport.oim.intf.ts.function.Saver;
import itransport.oim.intf.ts.function.Validator;
import itransport.oim.intf.ts.server.RunnableBufferedTSAlarmDispatcher;
import itransport.oim.intf.ts.server.RunnableIntLinkStatusMonitor;
import itransport.oim.intf.ts.server.RunnableNamingServiceMonitor;
import itransport.oim.intf.ts.server.RunnableTSITPingTimeoutCheck;
import itransport.oim.intf.ts.sql.history.DAOHistTSFault;
import itransport.oim.intf.ts.sql.history.DAOHistTSTrafficMeasure;
import itransport.oim.intf.ts.sql.history.IDAOHistTSFault;
import itransport.oim.intf.ts.sql.history.IDAOHistTSTrafficMeasure;
import itransport.oim.intf.ts.sql.operation.DAOTSFault;
import itransport.oim.intf.ts.sql.operation.DAOTSIFilterConfig;
import itransport.oim.intf.ts.sql.operation.IDAOTSFault;
import itransport.oim.intf.ts.sql.operation.IDAOTSIFilterConfig;
import itransport.utils.NamingService;
import itransport.utils.exception.NamingServiceException;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;

/**
 * <p>
 * Title: BeanFactory
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * <p>
 * BeanFactory: Accessor class for singleton objects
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
 *          Version Date Author Remarks -------------------------------------- 1.1 20050920 TMY Added description for
 *          class
 */

public final class BeanFactory {
	private static Logger log = Logger.getLogger(BeanFactory.class);

	private static NamingService _namingServiceTS = null;
	private static NamingService _namingServiceITPT = null;
	private static ORB _orbTS = null;
	private static ORB _orbITPT = null;
	private final static Object _lockNamingServiceTS = new Object();
	private final static Object _lockNamingServiceITPT = new Object();
	private final static Object _lockORB = new Object();

	private BeanFactory() {
	}

	/**
	 * get OIEITClient
	 * 
	 * @return OIEITClient
	 * */
	public static CorbaClientOIE getCorbaClientOIE() {
		return ClientHolder._corbaClientOIE;
	}

	/**
	 * get ITTSClient
	 * 
	 * @return ITTSClient
	 * */
	public static CorbaClientTS getCorbaClientTS() {
		return ClientHolder._corbaClientTS;
	}

	/**
	 * get ORB object
	 * 
	 * @return ORB
	 * */
	public synchronized static ORB getORBTS() {
		if (_orbTS == null) {
			_orbTS = ITTSUtil.initTSORB();
		}
		return _orbTS;
	}

	/**
	 * reset ts_orb
	 * */
	public synchronized static void resetORBTS() {
		if (_orbTS != null) {
			_orbTS.shutdown(false);
			// ts_orb.destroy();
			_orbTS = null;
		}
	}

	/**
	 * get ORB object
	 * 
	 * @return ORB
	 * */
	public static ORB getORBITPT() {
		synchronized (_lockORB) {
			if (_orbITPT == null) {
				_orbITPT = ITTSUtil.initITORB();
			}
			return _orbITPT;
		}
	}

	/**
	 * reset it_orb
	 * */
	public static void resetORBITPT() {
		synchronized (_lockORB) {
			if (_orbITPT != null) {
				_orbITPT.shutdown(false);
				// it_orb.destroy();
				_orbITPT = null;
			}
		}
	}

	/**
	 * get TSNamingService
	 * 
	 * @return RemoteService
	 * */
	public static NamingService getNamingServiceTS() {
		synchronized (_lockNamingServiceTS) {
			try {
				if (_namingServiceTS == null) {
					_namingServiceTS = new NamingServiceTS(getORBTS(), Constant.INITIAL_REFERENCE);
				}
			} catch (NamingServiceException naming) {
				log.error("Create TS naming service Error.", naming);
				_namingServiceTS = null;
			}
			return _namingServiceTS;
		}
	}

	/**
	 * reset TSNamingService
	 * */
	public static void destroyNamingServiceTS() {
		synchronized (_lockNamingServiceTS) {
			if (_namingServiceTS == null) {
				return;
			}

			try {
				_namingServiceTS.destroy();
			} catch (Exception ex) {
				log.error("Shutdown TS naming service Error.", ex);
			}
			_namingServiceTS = null;
		}
	}

	/**
	 * get ITNamingService
	 * 
	 * @return RemoteService
	 * */
	public static NamingService getNamingServiceITPT() {
		synchronized (_lockNamingServiceITPT) {
			try {
				if (_namingServiceITPT == null) {
					_namingServiceITPT = new NamingServiceITPT(getORBITPT(), Constant.INITIAL_REFERENCE);

				}
			} catch (NamingServiceException naming) {
				log.error("Create ITPT naming service Error.", naming);
				_namingServiceITPT = null;
			}
			return _namingServiceITPT;
		}
	}

	/**
	 * reset ITNamingService
	 * */
	public static void destroyNamingServiceITPT() {
		synchronized (_lockNamingServiceITPT) {
			if (_namingServiceITPT == null) {
				return;
			}

			try {
				_namingServiceITPT.destroy();
			} catch (Exception ex) {
				log.error("Shutdown ITPT naming service Error.", ex);
			}
			_namingServiceITPT = null;
		}
	}

	/**
	 * generate a new object based on the key passed in
	 * 
	 * @param key
	 *            String class name string
	 * @return Object
	 * */
	public static Object newInstance(String key) {
		try {
			Class clazz = Class.forName(key);
			return clazz.newInstance();
		} catch (Exception ex) {
			log.error("newInstance() Error. Key=" + key, ex);
			return null;
		}
	}

	/**
	 * get IDAOHistTSTrafficMeasure Object
	 * 
	 * @return IDAOHistTSTrafficMeasure
	 * */
	public static IDAOHistTSTrafficMeasure getDAOHistTSTrafficMeasure() {
		return DAOHolder.daoHistTSTrafficMeasure;
	}

	/**
	 * get IDAOTSIFilterConfig object
	 * 
	 * @return IDAOTSIFilterConfig
	 * */
	public static IDAOTSIFilterConfig getDAOTSIFilterConfig() {
		return DAOHolder.daoTSIFilterConfig;
	}

	/**
	 * get IDAOTSFault Object
	 * 
	 * @return IDAOTSFault
	 * */
	public static IDAOTSFault getDAOTSFault() {
		return DAOHolder.daoTSFault;
	}

	/**
	 * get IDAOHistTSFault object
	 * 
	 * @return IDAOHistTSFault
	 * */
	public static IDAOHistTSFault getDAOHistTSFault() {
		return DAOHolder.daoHistTSFault;
	}

	/**
	 * get IProcessor object
	 * 
	 * @return IProcessor
	 * */
	public static IProcessor getProcessor() {
		return BAOHolder.processor;
	}

	/**
	 * get SystemAlarmNoTrafficMeasureData object
	 * 
	 * @return SystemAlarmNoTrafficMeasureData
	 * */
	public static AbstractSystemAlarm getSystemAlarmNoTrafficMeasureData() {
		return BAOHolder.systemAlarmNoTrafficMeasureData;
	}

	/**
	 * get SystemAlarmLinkStatus object
	 * 
	 * @return SystemAlarmLinkStatus
	 * */
	public static AbstractSystemAlarm getSystemAlarmLinkStatus() {
		return BAOHolder.systemAlarmLinkStatus;
	}

	/**
	 * get CorbaServerTS object
	 * 
	 * @return CorbaServerTS
	 * */
	public static CorbaServerTS getCorbaServerTS() {
		return BAOHolder.corbaServerTS;
	}

	/**
	 * get IValidator object
	 * 
	 * @return IValidator
	 * */
	public static IValidator getValidator() {
		return BAOHolder.validator;
	}

	/**
	 * get ISaver object
	 * 
	 * @return ISaver
	 * */
	public static ISaver getSaver() {
		return BAOHolder.saver;
	}

	public static IReceiver getReceiver() {
		return BAOHolder.receiver;
	}

	public static IBAOSystemAlarm getBAOSystemAlarm() {
		return BAOHolder.bao;
	}

	/**
	 * private holding class for the DAOs for the database tables
	 * */
	private static class DAOHolder {
		static final IDAOHistTSTrafficMeasure daoHistTSTrafficMeasure = new DAOHistTSTrafficMeasure();
		static final IDAOTSIFilterConfig daoTSIFilterConfig = new DAOTSIFilterConfig();
		static final IDAOTSFault daoTSFault = new DAOTSFault();
		static final IDAOHistTSFault daoHistTSFault = new DAOHistTSFault();
	}

	/**
	 * private holding class for alarms & alarm processors
	 * */
	private static class BAOHolder {
		static final ISaver saver = new Saver();
		static final IValidator validator = new Validator();
		static final IReceiver receiver = new Receiver();
		static final AbstractSystemAlarm systemAlarmNoTrafficMeasureData = new SystemAlarmNoTrafficMeasureData();
		static final AbstractSystemAlarm systemAlarmLinkStatus = new SystemAlarmLinkStatus();
		static final IBAOSystemAlarm bao = new BAOSystemAlarm();
		static final IProcessor processor = new Processor();
		static final CorbaServerTS corbaServerTS = new CorbaServerTS();
	}

	/**
	 * private holder class for CORBA clients
	 * */
	private static class ClientHolder {
		private final static CorbaClientOIE _corbaClientOIE = new CorbaClientOIE();
		private final static CorbaClientTS _corbaClientTS = new CorbaClientTS();
	}

	/**
	 * private holder class for the runnable interfaces used in periodic threads
	 */
	private static class RunnableHolder {
		private final static AbstractRunnable _runnableNamingServiceMonitor = new RunnableNamingServiceMonitor();
		private final static AbstractRunnable _runnableBufferedTSAlarmDispatcher = new RunnableBufferedTSAlarmDispatcher();
		private final static AbstractRunnable _runnableTrafficMeasureDataTimeoutCheck = new RunnableNoTrafficMeasureDataTimeoutCheck();
		private final static AbstractRunnable _runnableExtLinkStatusMonitor = new RunnableExtLinkStatusMonitor();
		private final static AbstractRunnable _runnableTSITPingTimeoutCheck = new RunnableTSITPingTimeoutCheck();
		private final static AbstractRunnable _runnableIntLinkStatusMonitor = new RunnableIntLinkStatusMonitor();
	}

	public static AbstractRunnable getRunnableNamingServiceMonitor() {
		return RunnableHolder._runnableNamingServiceMonitor;
	}

	public static AbstractRunnable getRunnableBufferedTSAlarmDispatcher() {
		return RunnableHolder._runnableBufferedTSAlarmDispatcher;
	}

	public static AbstractRunnable getRunnableTrafficMeasureDataTimeoutCheck() {
		return RunnableHolder._runnableTrafficMeasureDataTimeoutCheck;
	}

	public static AbstractRunnable getRunnableExtLinkStatusMonitor() {
		return RunnableHolder._runnableExtLinkStatusMonitor;
	}

	public static AbstractRunnable getRunnableTSITPingTimeoutCheck() {
		return RunnableHolder._runnableTSITPingTimeoutCheck;
	}

	public static AbstractRunnable getRunnableIntLinkStatusMonitor() {
		return RunnableHolder._runnableIntLinkStatusMonitor;
	}
}
