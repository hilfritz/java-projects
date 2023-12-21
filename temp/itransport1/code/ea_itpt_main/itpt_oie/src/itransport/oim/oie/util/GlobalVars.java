package itransport.oim.oie.util;

import java.sql.SQLException;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.InvalidName;
import org.omg.CosNaming.NamingContextPackage.NotFound;
import org.omg.PortableServer.POAHelper;

import itransport.oim.oie.OIEngineMain;
import itransport.oim.oie.alarm.InitAlarm;
import itransport.oim.oie.alert.InitAlert;
import itransport.oim.oie.alert.TrafficAlertHandling;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.gis.DB_GIS_Glide_Site;
import itransport.oim.oie.db.his.DB_His_Emas_Pmcs_Rt_Attr;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_Ctrl_RT_Mapping;
import itransport.oim.oie.db.ope.DB_Curr_Login_Info;
import itransport.oim.oie.db.ope.DB_EAC_Sys_Health_Mapping;
import itransport.oim.oie.db.ope.DB_EAEquipment;
import itransport.oim.oie.db.ope.DB_ExpWay_Code;
import itransport.oim.oie.db.ope.DB_Glide_Site_Arm_Det_EA;
import itransport.oim.oie.db.ope.DB_Glide_Tech_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_Health_Status;
import itransport.oim.oie.db.ope.DB_Holiday;
import itransport.oim.oie.db.ope.DB_IR_Failed_ID;
import itransport.oim.oie.db.ope.DB_ItptEquipment;
import itransport.oim.oie.db.ope.DB_LinkID_EAEquip;
import itransport.oim.oie.db.ope.DB_LinkID_EMASEquip;
import itransport.oim.oie.db.ope.DB_LinkID_Glide;
import itransport.oim.oie.db.ope.DB_LinkID_TcsEquip;
import itransport.oim.oie.db.ope.DB_NodeID_Glide;
import itransport.oim.oie.db.ope.DB_Region;
import itransport.oim.oie.db.ope.DB_RoadName_Mapping;
import itransport.oim.oie.db.ope.DB_TCS_Alarm_Problem_Mapping;
import itransport.oim.oie.db.ope.DB_VMS_Default_Msg;
import itransport.oim.oie.db.ope.DB_VMS_Lib;
import itransport.oim.oie.db.ope.DB_ZoneDEM;
import itransport.oim.oie.db.ope.DB_ZoneSite;
import itransport.oim.oie.db.ope.DB_ZoneTSM;
import itransport.oim.oie.intf.ea.EAC_ROAD_CONFIG;
import itransport.oim.oie.intf.emas.EMAS_AckStatus_Buffer;
import itransport.oim.oie.intf.emas.EMAS_PastLaneTrafficMeasure;
import itransport.oim.oie.intf.emas.EMAS_PastTrafficMeasure;
import itransport.oim.oie.intf.glide.Glide_DetectNoDataTask;
import itransport.oim.oie.intf.jeyes.JEye_GIS_Mapping;
import itransport.oim.oie.intf.rims.RIMSGIS_Server;
import itransport.oim.oie.intf.umh.UMHDupAlarmHandling;
import itransport.oim.oie.intf.umh.UMHSendHandling;
import itransport.oim.oie.intf.umh.UMHWorkOrderHandling;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.ip.IP_Logger;
import itransport.oim.oie.ir.IRHandling;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.pp.PPHandling;
import itransport.oim.oie.pp.PP_Response_Buffer;
import itransport.oim.oie.rtattr.RTAttributeMonitoring;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.SystemTimeoutHandling;
import itransport.oim.oie.util.sys.System_ID;
import itransport.oim.oie.vms.VmsHandling;
import itransport.utils.DB_Connection;
import itransport.utils.PropertiesUtil;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper of all global variables
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class GlobalVars {
	private static Logger log = Logger.getLogger(GlobalVars.class);
	public static final int MODE_PLATFORM = 0;
	public static final int MODE_FALLBACK = 1;
	public static final int MODE_TRAINNING = 2;

	public static final int DEFAULT_IW_COUNT = 8;

	public static final int RETURN_SUCCESS = 0;
	public static final int RETURN_FAILED = -1;

	public static final int RETURN_CAMERA_NOT_FOUND = -10;
	public static final int RETURN_EMASDB_FAILED = -99;

	public static final int INVALIDATE_FAX = -1;

	public static final int STATUS_EMAS_OK = 100;
	public static final int STATUS_EMAS_BAD = 99;

	public static final int STATUS_EA_OK = 100;
	public static final int STATUS_EA_BAD = 99;

	public static final int STATUS_GLIDE_OK = 100;
	public static final int STATUS_GLIDE_BAD = 99;

	public static final int STATUS_KPE_BAD = 99;

	public static final String ITS_ST = "ST";
	public static final String ITS_EMAS = "EMAS";
	public static final String ITS_EA = "EA";
	public static final String ITS_PGS = "PGS";
	public static final String ITS_RCS = "RCS";

	private static int _mode = Configs.getRunningMode(); // fullback mode or
															// platform mode
	private static int _mode_pre = Configs.getPreviousRunningMode(); // previous
																		// running
																		// mode

	private static ORB _orb = null;
	private static org.omg.CosNaming.NamingContextExt _rootContext = null;
	private static org.omg.PortableServer.POA _rootPOA = null;

	private static boolean _platform_auto_mode = false;
	private static boolean _sendIP = Configs.getIPSendout();

	private static JCU _jcu = new JCU();

	// version 6.33
	private static boolean _GLIDEDetectCountIntervalAdjust = Configs.getGLIDEDetectCountIntervalAdjust();

	/* ver 6.30 - RT monitoring */
	public static RTAttributeMonitoring rt_mon = RTAttributeMonitoring.getInstance();

	// EA PGS Link
	public static long pgs_link_down_date = 0L;
	public static long pgs_link_up_date = 0L;
	public static long ea_link_down_date = 0L;
	public static long ea_link_up_date = 0L;

	// EA Link Recovery
	public static final String EA_PAST_DATA_STATE_IDLE = "IDLE";
	public static final String EA_PAST_DATA_STATE_REQUESTING = "REQUESTING";

	public static final String EA_PAST_DATA_TYPE_TRAVEL_TIME = "TRAVEL_TIME";
	public static final String EA_PAST_DATA_TYPE_TRAFFIC_MEASURE = "TRAFFIC_MEASURE";
	public static final String EA_PAST_DATA_TYPE_TRAFFIC_ALERT = "TRAFFIC_ALERT";
	public static final String EA_PAST_DATA_TYPE_CARPARK_DATA = "CARPARK_DATA";
	public static final String EA_PAST_DATA_TYPE_TECH_ALARM = "TECH_ALARM";
	public static final String EA_PAST_DATA_TYPE_VMS_MSG = "VMS_MSG";

	public static final String EA_LINK_RECOVERY_SYSTEM_ID = "EA_LINK";
	public static final String PGS_LINK_RECOVERY_SYSTEM_ID = "PGS_LINK";
	public static final String RCS_LINK_RECOVERY_SYSTEM_ID = "RCS_LINK";
	public static final String TFELS_LINK_RECOVERY_SYSTEM_ID = "TFELS_LINK";

	public static final String EA_PAST_DATA_ALARM_CODE_TRAVEL_TIME = "1";
	public static final String EA_PAST_DATA_ALARM_CODE_TRAFFIC_MEASURE = "2";
	public static final String EA_PAST_DATA_ALARM_CODE_TRAFFIC_ALERT = "3";
	public static final String EA_PAST_DATA_ALARM_CODE_CARPARK_DATA = "4";
	public static final String EA_PAST_DATA_ALARM_CODE_TECHNICAL_ALARM = "5";

	public static final int EWAY_FCT = 10;
	public static final int EWAY_WVT = 11;

	public static final int NO_OF_ZONE = 10;
	public static final int ZONE_KPE = 10;
	public static final int ZONE_MCE = 20;
	public static final int ZONE_FCT = 81;
	public static final int ZONE_WVT = 82;
	public static final int ZONE_SGT = 83;

	public static final int ZONE_CONTROL_ROOM = 99;
	
	public static final int CONNECTION_TIME_OUT_FOR_HIST_TRAFFIC_MEASURE_EA=120000;

	public static boolean IPSendout() {
		return _sendIP;
	}

	public static boolean GLIDEDetectCountIntervalAdjust() {
		return _GLIDEDetectCountIntervalAdjust;
	}

	public static String decrypt(String value) {
		try {
			return _jcu.decrypt(value);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return null;
		}
	}

	// init all global variables, read tables
	// any init failure will cause program exit
	public static boolean init() {
		log.info("init()");
		// if do not send IP out, log them in IP_Logger for testing
		if (!IPSendout())
			IP_Logger.start();

		// //start a seperate thread to get UDP broadcast
		// FallbackBroadcastReceiver.start();

		log.debug("To init Orb");
		_orb = initOrb();

		log.debug("To Get Name Context");
		_rootContext = getNamingContext();

		log.debug("To Get POA");
		_rootPOA = getRootPOA(_orb);

		// in fallback, start broadcast udp
//		if (GlobalVars.isFallbackMode()) {
//			FallbackBroadcast.start();
//		} else {
		// ////////////////// Version 6.15 //////////////
//		FallbackBroadcastReceiver.waitForMsg();
//		if (FallbackBroadcastReceiver.isUDPBroadcasting()) {
//			log.info("another OIE FB instance is active, Stop because i-Transport in Fallback mode now");
//			System.exit(0);
//		} else {
		log.debug("OIE FB instance is not active");
//		}
		// ///////////////////////////// ////////////////////

//		}

		log.debug("Filter_Setting.init()...");
		Filter_Setting.init();
		log.debug("Filter_Setting.init()... Done");

		return true;
	}

	private static void getPreviouseRunningMode() {
		log.debug("GlobalVars.getPreviouseRunningMode()");
//		Timestamp timeF;
//		Timestamp timeP;
//
//		// ////////////////////////////////////////////////////////
//
//		if (!DB_Connection.isFallbackDBReady()) {
//			log.info("GlobalVars.getPreviouseRunningMode() Fallback DB is not available !");
		_mode_pre = MODE_PLATFORM;
		return;
//		}
//
//		try {
//			timeF = DB_Health_Status.getOIEUpTime_Fallback();
//			log.info("GlobalVars.getPreviouseRunningMode() Time OIE Up FB =" + timeF);
//		} catch (SQLException e) {
//			ErrorHandling.DBError(e);
//			// if fallback db read exception, we assume previous running in
//			// platform
//			_mode_pre = MODE_PLATFORM;
//			return;
//		}
//
//		try {
//			timeP = DB_Health_Status.getOIEUpTime_Platform();
//			log.info("GlobalVars.getPreviouseRunningMode() Time OIE Up PF =" + timeP);
//		} catch (SQLException e) {
//			ErrorHandling.DBError(e);
//			// if platform db read exception, we assume previous running in
//			// platform
//			_mode_pre = MODE_PLATFORM;
//			return;
//		}
//
//		long term = (timeF.getTime() - timeP.getTime()) / 1000;
//		if (term <= 0) { // platform up time is more late than fallback
//			log.info("GlobalVars.getPreviouseRunningMode(), Decided Previouse Running Mode=Platform");
//			_mode_pre = MODE_PLATFORM;
//		} else {
//			log.info("GlobalVars.getPreviouseRunningMode(), Decided Previouse Running Mode=Fallback");
//			_mode_pre = MODE_FALLBACK;
//		}
	}

	public static void initDBPools() throws SQLException {
		// Init OPE DataSource
		DB_Connection.initPool(DB_Connection.CONN.OPE, Configs.getOperationJDBCURL(), Configs.getOperationDBUser(),
				Configs.getOperationDBPassword(), Configs.getConnectionPoolSizeOpe());

		// Init HIST DataSource
		DB_Connection.initPool(DB_Connection.CONN.HIST, Configs.getHistoryJDBCURL(), Configs.getHistoryDBUser(),
				Configs.getHistoryDBPassword(), Configs.getConnectionPoolSizeHist());

		// Init FB DataSource
//		DB_Connection.initPool(DB_Connection.CONN.FB, Configs.getFallbackJDBCURL(), Configs.getFallbackDBUser(),
//				Configs.getFallbackDBPassword(), Configs.getConnectionPoolSizeOpe_FB());

	}

	public static void initData() throws SQLException {
		// init database connection before any database operation
		log.debug("DB_Connection.init()...");
		initDBPools();
		log.debug("DB_Connection.init()... Done");

		if (isPlatformMode()) {
			// automatically judge the previous running mode
			getPreviouseRunningMode();
			// init all mappings and configs
		}
		log.info("Running Mode  : " + getRunningMode());
		log.info("Previous Mode : " + getPreviousRunningMode());

		log.debug("DB Table Data init...");

		DB_EAC_Sys_Health_Mapping.init();
		System_ID.init();
		SystemStatusHandling.init();
		EMAS_AckStatus_Buffer.init();
		TTDThresholdHandling.init();
		DB_LinkID_EMASEquip.init();
		DB_LinkID_Glide.init();

		DB_IR_Failed_ID.deleteOld();

		// ST October 2010: added for EA
		DB_LinkID_EAEquip.init();

		DB_LinkID_TcsEquip.init();

		DB_ZoneSite.init();
		DB_ZoneDEM.init();
		DB_ZoneTSM.init();

		DB_NodeID_Glide.init();
		DB_GIS_Glide_Site.init();

		DB_RoadName_Mapping.init();

		DB_ExpWay_Code.init();
		DB_Region.init();

		// init alarm description of emas and glide
		// ST October 2010: include init alarm description of EA
		DB_Alarm_Desc.init();
		DB_EAEquipment.init();
		DB_Glide_Site_Arm_Det_EA.init();
		DB_VMS_Lib.init();
		VmsHandling.init();
		EAC_ROAD_CONFIG.init();
		DB_ItptEquipment.init();

		DB_His_Emas_Pmcs_Rt_Attr.init();

		DB_TCS_Alarm_Problem_Mapping.init();

		// For new equipments for JEYES
		if (GlobalVars.isPlatformMode()) {
			JEye_GIS_Mapping.init();
		}

		// For Glide No Data TechnicalAlarm to UMH
		if (GlobalVars.isPlatformMode()) {
			DB_Holiday.init();
		}

		try {
			DB_Glide_Tech_Alarm_Desc.init();
		} catch (SQLException e) {
			log.error(e);
			System.exit(0);
		}

		DB_Ctrl_RT_Mapping.init();

		log.debug("DB Table Data init... Done");

		log.debug("Buffer Data init... ");
		// restore logged on user buffer from database
		if (GlobalVars.getRunningMode() == GlobalVars.getPreviousRunningMode()) {
			UserLogHandling.restoreBufferFromDB(); // if same mode, restore
													// login information
		} else { // otherwise clear the previous login infor from db
			UserLogHandling.clearCurrLoginInfoFromDB();

			// init response plan buffer in platform mode
		}
		if (GlobalVars.isPlatformMode()) {
			PP_Response_Buffer.init();

			// init scheduled plan
		}
		PPHandling.initScheduled_Plan_Buffer();

		// start wathdog for table eway_layout and mapping_update (only on
		// platform)
		// ST october 2010: include watch dog for EA
		if (GlobalVars.isPlatformMode()) {
			IPHandling.initBufferFromDB();
		}

		// Tech_Alarm_TSMFault_Timer.start();

		// to set all emas equipment down when oie startup
		DB_Health_Status.setEMASEquipDown();

		// ST oct 2010: added for EA
		// to set all EA equipment down when oie startup
		DB_Health_Status.setEAEquipDown();

		log.debug("Buffer Data init... Done");

		// log.debug("FB OIE is still active, no init data transfer transaction from F
		// to P");
		// ST oct 2010: need to init for EA or not?? (not specified in FD)
		InitAlarm.initBufferFromCurrentDB();

		// if we switch mode from fallback to platform (F2P) we need restore
		// some data from FB database
//		if (GlobalVars.isPlatformMode() && GlobalVars.getPreviousRunningMode() == GlobalVars.MODE_FALLBACK) {
//
//			log.debug("data transfer transaction from F to P...");
//
//			// copy tagging status&comment back to platform db
//			itransport.Equip_Tagging[] data = DB_EMAS_Equip_Tagging.readFromFallbackDB();
//			// delete old tagging data and save the new to db
//			DB_EMAS_Equip_Tagging.saveToPlatformDB(data);
//
//			// ST oct 2010: added for EA
//			// copy tagging status&comment back to platform db
//			itransport.Equip_Tagging[] dataEa = DB_EA_Equip_Tagging.readFromFallbackDB();
//			// delete old tagging data and save the new to db
//			DB_EA_Equip_Tagging.saveToPlatformDB(dataEa);
//
//			// copy history log back to platform database
//			try {
//				DB_His_Fallback.processHisLog();
//			} catch (SQLException e) {
//				ErrorHandling.DBError(e);
//			}
//
//			// copy histroy IR and current IR back to platform database
//			try {
//				DB_His_Fallback.buildIDMapping();
//				DB_Fallback.buildIDMapping();
//				DB_His_Fallback.processHisIR();
//				DB_Fallback.processIR();
//			} catch (SQLException e) {
//				ErrorHandling.DBError(e);
//			}
//
//			log.info("data transfer transaction from F to P... Done");
//		} // if platform and prev mode=fallback

		log.debug("Other Data and Buffer init...");

		InitAlarm.init();

		// ///////////////////////////////////////////////////////////////
		TrafficAlertHandling.initBufferForAID();
		InitAlert.clearCurrentDB();

		// read tagging status and comments from db
		TaggingHandling.initBufferFromDB();

		// read current IR from database in platform or from fallback to
		// fallback mode
		// otherwise read from EMAS2 when EMAS2 corba client is ready
		if (GlobalVars.isPlatformMode()
		/*
		 * || (GlobalVars.isFallbackMode() && (GlobalVars.getPreviousRunningMode() ==
		 * GlobalVars.MODE_FALLBACK))
		 */) {
			IRHandling.initCurrentIRBufferFromDB();
		}

		if (GlobalVars.isPlatformMode()) {
			IRHandling.initIR_To_KPE_MCE_Buffer();
		}

		// ////////////////////////////////////////////////////////

		// start thread for IW time out checking
		SystemTimeoutHandling.initData();

//		if (GlobalVars.isFallbackMode()) {
//			APHandling.schedule();
//		}
		if (GlobalVars.isPlatformMode()) {
			IPHandling.initBufferFromDB();

			// for UMH, Feb. 02, 2005, Chen Gang--Start
			UMHWorkOrderHandling.initBufferFromDB();
			UMHWorkOrderHandling.init72hrBufferFromDB();

			UMHSendHandling.initBufferFromDB();
			UMHDupAlarmHandling.initBufferFromDB();
			// for UMH, Feb. 02, 2005, Chen Gang--End

			// version 6.13.
			EMAS_PastTrafficMeasure.getInstance();
			EMAS_PastLaneTrafficMeasure.getInstance();
			Glide_DetectNoDataTask.getInstance();
		}

		log.debug("Other Data and Buffer init... Done");

	}

	public static String ChangeNull(String value) {
		return value == null ? "" : value;
	}

	public static java.sql.Timestamp ChangeNull(java.sql.Timestamp value) {
		return value == null ? new java.sql.Timestamp(0L) : value;
	}

	public static void setAutoMode(boolean mode) {
		_platform_auto_mode = mode;
	}

	public static boolean getAutoMode() {
		return _platform_auto_mode;
	}

	public static void clear() {
		// close all database connections, resources
		RIMSGIS_Server.exit();
		// then sleep for a while for logger to finish writing
		try {
			Thread.sleep(2000);
		} catch (InterruptedException ex) {
		}
	}

	public static void setPlatformMode(boolean mode) {
		if (mode) {
			_mode = GlobalVars.MODE_PLATFORM;
		}
	}
//	@Deprecated
//	public static void setFallbackMode(boolean mode) {
//		if (mode) {
//			_mode = GlobalVars.MODE_FALLBACK;
//		}
//	}

	public static int getRunningMode() {
		return _mode; // platform mode or fullback mode
	}

	public static int getPreviousRunningMode() {
		return _mode_pre; // platform mode or fullback mode
	}

	public static boolean isPlatformMode() {
		return _mode == GlobalVars.MODE_PLATFORM;
	}
//	@Deprecated
//	public static boolean isFallbackMode() {
//		return _mode == GlobalVars.MODE_FALLBACK;
//	}

	/* ver 6.30 - RT monitoring */
	public static boolean isVMS(String class_id) {
		if (class_id.equalsIgnoreCase("vms") || class_id.equalsIgnoreCase("tmd") || class_id.equalsIgnoreCase("ted")
				|| class_id.equalsIgnoreCase("ttd") || class_id.equalsIgnoreCase("asi")
				|| class_id.equalsIgnoreCase("ttp") || class_id.equalsIgnoreCase("tsp")
				|| class_id.equalsIgnoreCase("tip") || class_id.equalsIgnoreCase("tep")
				|| class_id.equalsIgnoreCase("tic")) {
			return true;
		}
		return false;
	}

	// ////////////////////////////////////////////////////////////////////////

	synchronized public static org.omg.CORBA.ORB getOrb() {
		return _orb;
	}

	public static void orbRun() {
		_orb.run();
	}

	public static void shutdownOrb(boolean waitForComplete) {
		_orb.shutdown(waitForComplete);
	}

	public static void resetOrb() {
		if (GlobalVars._orb != null) {
			try {
				GlobalVars._orb.shutdown(false);
			} catch (Exception e) {
				log.error(e);
			}
			GlobalVars._orb = null;
		}
		if (_rootContext != null) {
			try {
				_rootContext.destroy();
			} catch (Exception e) {
			}
			_rootContext = null;
		}
		if (_rootPOA != null) {
			try {
				_rootPOA.the_POAManager()._release();
			} catch (Exception e) {
				log.error(e);
			}
			_rootPOA = null;
		}
	}

	public synchronized static ORB initOrb() {

		Properties p = System.getProperties();

		p.put("ORBInitRef", Configs.getORBInitRef());
		p.put("ORBDefaultInitRef", Configs.getORBDefaultInitRef());
		p.putAll(PropertiesUtil.getVbrokerProperties());

		System.setProperties(p);

		String[] args = new String[0]; // to make ORB.init() happy
		ORB orb = ORB.init(args, null);

		return orb;

	}

	public static org.omg.CORBA.Any createCorbaAny() {
		return _orb.create_any();
	}

	public static org.omg.CosNaming.NamingContextExt getNamingContext() {
		org.omg.CosNaming.NamingContextExt context = null;
		while (context == null) {
			try {
				org.omg.CORBA.Object obj = _orb.resolve_initial_references("NameService");
				context = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);
			} catch (org.omg.CORBA.ORBPackage.InvalidName e) {
				log.warn("Resolve Name Service Failed, Retry. " + e.getMessage());
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (org.omg.CORBA.OBJECT_NOT_EXIST e) {
				log.warn("Resolve Name Service Failed, Retry. ", e);
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (org.omg.CORBA.OBJ_ADAPTER e) {
				log.warn("Resolve Name Service Failed, Retry. ", e);
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			} catch (Exception e) { // added Mar. 05, 2004. catch any exception
				log.error("Resolve Name Service Failed, Retry. ", e);
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ex1) {
				}
			}
		} // while

		try {
			Thread.sleep(2000);
		} catch (InterruptedException ex1) {
		}

		return context;
	}

	public static void createOI_IWContext() throws org.omg.CORBA.UserException {
		String pathName = Configs.getProjectContextName() + "/" + Configs.getIWContextName();
		NameComponent[] ns_name = _rootContext.to_name(pathName);
		createContextPath(_rootContext, ns_name);
	}

	public static void createContextPath(NamingContext nc, NameComponent[] name) throws org.omg.CORBA.UserException {
		NamingContext tmpCxt = nc;
		NameComponent[] tmpName = new NameComponent[1];
		for (int i = 0; i < name.length; i++) {
			try {
				tmpName[0] = name[i];
				tmpCxt = tmpCxt.bind_new_context(tmpName);
			} catch (NotFound ex) {
				continue;
			} catch (AlreadyBound ex) {
				tmpCxt = org.omg.CosNaming.NamingContextExtHelper.narrow(tmpCxt.resolve(tmpName));
				continue;
			} catch (InvalidName e) {
				throw e;
			} catch (CannotProceed e) {
				throw e;
			}
		}
	}

	public static void bindObject(NamingContext nc, NameComponent[] name, org.omg.CORBA.Object obj)
			throws org.omg.CORBA.UserException {
		try {
			nc.rebind(name, obj);
		} catch (NotFound nf) {
			NameComponent[] tmpName = new NameComponent[name.length - 1];
			for (int i = 0; i < name.length - 1; i++) {
				tmpName[i] = name[i];
			}
			createContextPath(nc, tmpName);
			nc.rebind(name, obj);
		}
	}

	public static org.omg.CosNaming.NamingContext bindContext(org.omg.CosNaming.NamingContext parentContext,
			String contextName) {

		NameComponent[] ns_name = { new NameComponent(contextName, "") };
		int count = 3; // we will try 3 time to bind or resolve a context
		while (count-- >= 0) {
			try {
				org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
				log.debug("Context resolved:" + contextName);
				return org.omg.CosNaming.NamingContextHelper.narrow(obj);
			} catch (Exception e) { // don't care
				log.warn(e);
			}

			// the context not exists, so we need to bind a new one
			log.debug("Context not found, to bind a new one:" + contextName);
			NamingContext newContext = null;
			try {
				newContext = parentContext.bind_new_context(ns_name);
				log.debug("Context bound success:" + contextName);
				return newContext;
			} catch (Exception e) {
				log.warn("Bind context error, try again:" + e.getMessage());

			}
		} // while
		log.debug("GlobalVars.bindContext() failed, Program Exit. parentContext=" + parentContext + ",contextName="
				+ contextName);
		System.exit(0);
		return null;
	}

	public static org.omg.CosNaming.NamingContext resolveContext(org.omg.CosNaming.NamingContext parentContext,
			String contextName) throws Exception {
		NameComponent[] ns_name = { new NameComponent(contextName, "") };

		org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
		log.debug("Context resolved:" + contextName);
		return org.omg.CosNaming.NamingContextHelper.narrow(obj);
	}

	public static org.omg.PortableServer.POA getRootPOA(ORB orb) {
		org.omg.PortableServer.POA poa = null;
		try {
			poa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
		} catch (org.omg.CORBA.ORBPackage.InvalidName e) {
			log.debug("GlobalVars.getRootPOA(), Fatal error, program exit:" + e.getMessage());
			log.warn(e);
			System.exit(0);
		} catch (Exception e) {
			log.debug("GlobalVars.getRootPOA(), Fatal error, program exit:" + e.getMessage());
			log.warn(e);
			System.exit(0);
		}
		return poa;
	}

	static public String getDefaultMsg(String equipID) {
		String default_value = DB_VMS_Default_Msg.getDefaultMsg(equipID);
		if (default_value == null) {
			default_value = DB_VMS_Default_Msg.getDefaultMsgByClassID(equipID);
		}
		if (default_value == null) {
			Exception e = new Exception("Warnning, No Default Msg Found For Equipment ID=" + equipID);
			ErrorHandling.MiscError(e);
			default_value = "";
		}
		return default_value;
	}

	static public String getDefaultMsgST(String equipID) {
		String default_value = DB_VMS_Default_Msg.getDefaultMsg(equipID);
		if (default_value == null) {
			default_value = DB_VMS_Default_Msg.getDefaultMsgByClassIDST(equipID);
		}
		if (default_value == null) {
			Exception e = new Exception("Warnning, No Default Msg Found For Equipment ID=" + equipID);
			ErrorHandling.MiscError(e);
			default_value = "";
		}
		return default_value;
	}

	public static org.omg.PortableServer.POA getRootPOA() {
		return _rootPOA;
	}

	public static boolean reloadProperties(UserProfile user_profile) {
		// reload filtering setting config
		Filter_Setting.init();
		Configs.reloadProperties();
		// ******************for test only********************************
		boolean sendTestEvent = Configs.getSendTestEvent();
		if (sendTestEvent) {
			// CorbaEventChannel.startSendTestingData();
		}
		// ****************************************************************
		DB_His_Log.logOPECmd(user_profile, "PROP_LOAD", "", "Success");
		return true;
	} // end reloadProperties()

	public static boolean shutdownOIE(UserProfile user_profile) {
		log.info("GlobalVars.shutdownOIE() START, User ID=" + user_profile.getUserID() + ", IW ID="
				+ user_profile.getIwID());

		DB_His_Log.logOPECmd(user_profile, "OIE_SHUTDOWN", "", "");

		Thread stop = new Thread(new Runnable() {

			@Override
			public void run() {
				// shutdown interface before shutdown OIE
				log.info("Shutdown EMAS Interface");
				CorbaClientEMAS.OE_ShutDown();

				log.info("Shutdown EMAS Interface2");
				CorbaClientEMAS2.OE_Shutdown();

				log.info("Shutdown GLIDE Interface");
				CorbaClientGLIDE.OG_Shutdown();

				log.info("Shutdown ST Interface");
				CorbaClientST.OS_ShutDown();

				log.info("Shutdown EA Interface");
				CorbaClientEA.OI_EA_Shutdown();

				log.info("Shutdown RISM GIS Server");
				RIMSGIS_Server.exit();

				// before shutdown, remove all currently logged on user from db
				try {
					DB_Curr_Login_Info.deleteAll();
				} catch (SQLException e) {
					ErrorHandling.DBError(e);
				}

				// prepare for shutdown
				log.info("Shutdown OIE");
				OIEngineMain.shutDown();

				log.warn("Waiting for 60s for threads to stop ...");
				try {
					Thread.sleep(30000);
				} catch (InterruptedException e) {
				}
				log.warn("FORCE EXIT ...");
				System.exit(0);
			}
		}, "ShudownOIE");
		stop.setDaemon(true);
		stop.run();

		log.info("GlobalVars.shutdownOIE() END");
		return true;
	} // end shutdownOIE()

	/**
	 * getClassID
	 * 
	 * @param equip_id String
	 * @return String
	 */
	public static String getClassID(String equip_id) {
		if (equip_id == null || equip_id.length() < 5) {
			log.warn("Wrong Equipment ID=" + equip_id + ", Class ID Set As N/A");
			return "N/A";
		} else
			return equip_id.substring(2, 5);
	}

	/**
	 * getClassID_ST Short Tunnel
	 * 
	 * @param equip_id String
	 * @return String
	 */
	public static String getClassID_ST(String equip_id) {

		if (equip_id == null) {
			log.warn(new Exception("Wrong Equipment ID=" + equip_id + ", Class ID Set As N/A"));
			return "N/A";

		} else if (equip_id.equalsIgnoreCase("DLY")) {
			return "DLY";

		} else {
			int position = equip_id.indexOf("_");
			String classID = equip_id.substring(0, position);
			return classID;
		}
	}

	public static String getClassID_EA(String equipId) {
		// log.debug("GlobalVars.getClassID_EAL EquipId =" + equipId);
		if (equipId == null) {
			log.warn(new Exception("Wrong Equipment ID=" + equipId + ", Class ID Set As N/A"));
			return "N/A";
		} else {
			int position = equipId.indexOf("_");
			String classID = equipId.substring(0, position);

			// If the class ID contains two digit at the end, is RCS equipment
			if (Character.isDigit(classID.charAt(classID.length() - 2))
					&& Character.isDigit(classID.charAt(classID.length() - 1))) {

				// classID for RCS equipment is after "_" and minus last 2 digit
				classID = equipId.substring(position + 1, equipId.length() - 2);
			}

			return classID;
		}
	}

	public static String getTokenDelimiter() {
		return "^";
	}

	public static String getPageDelimiter() {
		return "~";
	}

	public static String getLineDelimiter() {
		return "`";
	}

	public static String getEATrafficAlertDescription(String incidentType) {
		int i = Integer.parseInt(incidentType);
		String ret = "";
		switch (i) {
		case 1:
			ret = "Stopped vehicle";
			break;
		case 2:
			ret = "Inverse Direction";
			break;
		case 3:
			ret = "Slow speed";
			break;
		case 4:
			ret = "Congestion";
			break;
		case 5:
			ret = "Congestion Clear";
			break;
		}

		return ret;
	}

}