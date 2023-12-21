package itransport.tem.utils;

import java.io.FileInputStream;
import java.util.Enumeration;
import java.util.Properties;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.engine.IlrRuleset;
import itransport.tem.db.DBConnect;
import itransport.utils.ItptEncoder;

public class TEMPpty {
	private static final Log LOG = LogFactory.getLog(TEMPpty.class);

	private static Properties prop = null;
	public static IlrRuleset temRuleset = null;
	public static String nameService;
	public static String nameServerAddress;
	public static String nameServerPort;
	public static String diNameLvl1;
	public static String diNameLvl2;
	public static String diNameLvl3;
	public static String diNamePOA;
	public static String idNameLvl1;
	public static String idNameLvl2;
	public static String idNameLvl3;
	public static String isNameLvl1;
	public static String isNameLvl2;
	public static String isNameLvl3;
	public static String siNameLvl1;
	public static String siNameLvl2;
	public static String siNameLvl3;
	public static String siNamePOA;
	public static int nameSrvPingCycle;
	public static int corbaRetryCycle;
	public static int corbaRetryTimes;

	public static String jdbcDriver;
	public static String dbURLTest;
	public static String dbUserTest;
	public static String dbPasswordTest;
	public static String dbURLLive;
	public static String dbUserLive;
	public static String dbPasswordLive;

	public static String dbURLHist;
	public static String dbUserHist;
	public static String dbPasswordHist;
	public static String connIdEmas;
	public static String connIdGlide;
	public static String connIdEmasIntf;
	public static String connIdGlideIntf;
	public static String dbGISIPAddr;
	public static int dbGISServiceNo;
	public static String dbGISUserID;
	public static String dbGISPasswd;
	public static String dbGISIPAddr2;
	public static int dbGISServiceNo2;
	public static String dbGISUserID2;
	public static String dbGISPasswd2;
	public static int msgHandlerSleepCycle;
	public static int evtHandlerSleepCycle;
	public static int planHandlerSleepCycle;
	public static int minSimIrID;
	public static String handleIrEventTypes;
	public static String handleIrNonEventTypes;
	public static boolean revertEmas;
	public static boolean revertGlide;
	public static float ipOaW;
	public static float ipOrW;
	public static float ipMaW;
	public static String ipCmdStatusDef;
	public static int linkedIrMaxTidChk;
	public static boolean linkedIrTunExientChk;
	public static boolean linkedIrDirChk;
	public static boolean linkedIrTotClsChk;
	public static boolean linkedIrSubNumTypeChk;
	public static boolean shockwaveOn;
	public static int swMethod;
	public static int swEstDuration;
	public static int swNumTimeSteps;
	public static int swLoopIntv;
	public static String tedPortalRed;
	public static String tedPortalAmber;
	public static String tedPortalDef;
	public static boolean removeGreenLus;
	public static String mainLaneConvertor;
	public static String shoulderLaneConvertor;
	public static String fileNameTemRules;
	public static int glideLocktime;
	public static int glideCheckIntv;
	public static int clLimMax;
	public static int clLimMin;
	public static int spLimMax;
	public static float deltaCycleTime;
	public static int deltaSplitValue;
	public static int deltaSplitValueNonCI;
	public static int minSpvForOtherPhase;
	public static int minSpvForStretchPhase;
	public static float dsThreshold;
	public static int simulTimes;
	public static int highDsTimes;
	public static int dsSimulType;
	public static boolean glideSimuOn;
	public static float lusRedZoneLength;
	public static float lusWarnZoneLength;
	public static float lusRangeForShoulderEvt;

	// added by Yaoli for WSV Tunnel
	public static float lusWsvRedZoneLength;
	public static float lusWsvWarnZoneLength;
	public static float lusWsvRangeForShoulderEvt;
	// end of adding

	public static float alertZoneLengthMainWay;
	public static float alertZoneLengthMainCarriage;
	public static float alertZoneLengthExit;
	public static float alertZoneLengthTotClosureExit;
	public static float massJamLength;
	public static float affectedTsdRange;
	public static float atExitDnRange;
	public static float atExitUpRangeE;
	public static float atExitUpRange;
	public static float xKmAhead;
	public static int tidCntNormalRule;
	public static int exitCntNormalRule;
	public static int tidCntMassJamRule;
	public static int exitCntMassJamRule;
	public static int tidCntTotClosureRule;
	public static int exitCntTotClosureRule;
	public static int adjTidCntNormalRule;
	public static int adjExitCntNormalRule;
	public static float distTwoIrTotClosure;
	public static float distToAdjPoint;
	public static int alertTidNeeded;
	public static float notAppKm;
	public static int notAppIrId;
	public static int notAppCaseId;
	public static int notAppModelId;
	public static int notAppSegId;
	public static int notAppLinkId;
	public static int notAppNodeId;
	public static int notAppSiteId;
	public static int notAppTime;
	public static int notAppTimeId = -1;
	public static int notAppTypeDetail;
	public static int notAppControlParam;
	public static int notAppModelType;
	public static double notAppWtThd;
	public static int notAppMaxN;
	public static int notAppDir;
	public static int notAppIncPercent;
	public static double notAppCovThd;
	public static int notAppPt;
	public static int notAppDangerType;
	public static int flashMin;
	public static int flashMax;
	public static int delayMin;
	public static int delayMax;
	public static int tedCharMax;
	public static int tedLineMax;
	public static int tedPageMax;
	public static int tidCharMax;
	public static int tidLineMax;
	public static int tidPageMax;
	public static int tmdCharMax;
	public static int tmdLineMax;
	public static int tmdPageMax;
	public static int ttdCharMax;
	public static int ttdLineMax;
	public static int ttdPageMax;
	public static int stTmdCharMax;
	public static int stTmdLineMax;
	public static int stTmdPageMax;
	public static int stAvmsCharMax;
	public static int stAvmsLineMax;
	public static int stAvmsPageMax;

	// added for WSV Tunnel on Aug 04 2011 - YL
	public static int wsvEvmsCharMax;
	public static int wsvEvmsLineMax;
	public static int wsvEvmsPageMax;
	public static int wsvAvmsCharMax;
	public static int wsvAvmsLineMax;
	public static int wsvAvmsPageMax;
	// end of adding

	public static int nodeIdMax;
	public static float kmMarkMax;
	public static int roadnameMaxLength;
	public static int locDetailMaxLength;
	public static int dirMax;
	public static int dangerTypeMax;
	public static int laneBlockageSize;
	public static int caseIdMax;
	public static int priorityMax;
	public static int priorityMin;
	public static int caseDescMaxLength;
	public static int irIdMax;
	public static int siteIdMax;
	public static int congtStatusMax;
	public static int congtStatusMin;
	public static int ipIdMax;
	public static int ipIdMin;
	public static int durationMax;
	public static int durationMin;
	public static int cycleLengthMax;
	public static int cycleLengthMin;
	public static int splitPlanMax;
	public static int splitPlanMin;
	public static int splitChangeMax;
	public static int splitChangeMin;
	public static int changeTypeMax;
	public static int changeTypeMin;
	public static int linkPlanMax;
	public static int linkPlanMin;
	public static int offsetSelectMax;
	public static int offsetSelectMin;
	public static int actionListMax;
	public static int actionListMin;
	public static int offsetPlanMax;
	public static int offsetPlanMin;
	public static String ilogVmDir;
	public static String ilogJRuleDir;
	public static String ilogJRuleLaxDir;
	public static String ilogJRuleAntDir;
	public static String ilogDevPath;
	public static String ilogModPath;
	public static String ilogMngrPath;
	public static int numSimLicense;
	public static int simTimeOut;
	public static int logLevel;
	public static float kpeAerDistance;
	public static float kpeMaxDistance;

	/**
	 * WangDa added for MCE version
	 */
	public static float mceAerDistance;
	public static float mceMaxDistance;

	public static String fdTemLogFile;
	public static int maxScreenLines;
	public static String fnPwdFile;
	public static int maxRecordsCount;
	public static String testIRTableName;
	public static String dbLink;
	public static String sendMode;
	public static String borlandLicenseDir;
	public static boolean planForLockedSite;

	// ST: added for RP147-EA
	public static int eaEndOfGzKm;
	public static int eaAlertZoneVMSCount;
	public static int eaGuideZoneVMSCount;
	// YL added for new AER design
	public static int eaAlertZoneLength;
	// end of adding
	public static int eaJamZoneVMSCount;
	public static int eaAdjEwayTidCount;
	public static int eaAdjEwayExitCount;
	public static int eaRvmsCharMaxWithPic;
	public static int eaRvmsLineMaxWithPic;
	public static int eaRvmsCharMax;
	public static int eaRvmsLineMax;
	public static boolean DB_ACTIVATED = true;
	public static int eaCvmsJctNonTotalClosureLineMax;
	public static int eaCvmsIncLineMax;
	public static int eaCvmsLineMax;
	public static int eaCvmsCharMax;
	public static int eaCvmsCharMaxWithPic;
	public static int eaCvmsLineMaxWithPic;
	public static int eaRvmsJctNonTotalClosureLineMax;
	public static int eaRvmsIncLineMax;
	public static int multiVehThreshold;
	public static float eaMassJamLength;
	public static int eaAvmsCountNonTotalClosure;
	public static int eaAvmsCountTotalClosure;
	public static String eaDisplayPriority2;
	public static String eaDisplayPriority3;
	public static String eaDisplayPriority4;
	public static String eaIncMsgColor;
	public static String eaJamMsgColor;
	public static String eaActionAdvMsgColor;
	public static String msgLineDelimiter;
	public static String msgPageDelimiter;
	public static String msgTokenDelimiter;
	public static String msgSplitDelimiter; // YL added for EA full graphic for pic codes
	public static int eaRvmsCharMaxFgRef; // YL added for EA full graphic for pic codes

	public static int eaCvmsLineMax_FG;
	public static int eaCvmsCharMax_FG;
	public static int eaRvmsLineMax_FG;
	public static int eaRvmsCharMax_FG;

	// added for EMAS Full Graphic enchancement
	public static int TIPLineMax_FG;
	public static int TIPCharMax_FG;
	public static int TIPPageMax_FG;
	public static int TTPLineMax_FG;
	public static int TTPCharMax_FG;
	public static int TTPPageMax_FG;
	public static int TEPLineMax_FG;
	public static int TEPCharMax_FG;
	public static int TEPPageMax_FG;
	public static int TSPLineMax_FG;
	public static int TSPCharMax_FG;
	public static int TSPPageMax_FG;

	public static String defaultTIPTemplateId;
	public static String defaultTTPTemplateId;
	public static String defaultTEPTemplateId;
	public static String defaultTSPTemplateId;

	public static int eeNormalMsgColor;
	public static int eeClosedMsgColor;

	public static String defaultEEToggleDuration;

	public static boolean disabledExistingVMS;
	public static String disabledEwayNameForEEVMS;
	public static String changeOfVMSType;

	public static int eaGuideZoneTotalClosure;
	public static String pptyFilePath;

	// YL added for EAC IR affects WSV
	public static float WsvOnCor52Dir1UpKm;
	public static float WsvOnCor52Dir1DnKm;
	public static float WsvOnCor52Dir2UpKm;
	public static float WsvOnCor52Dir2DnKm;

	// WangDa added for Expressway TTD for Heavy Traffic Change Request
	public static float EwyTTDKm;
	
	// Tian He added for Expressway exit on the right Change Request
	public static String EwayRightExit;

	// Yijia: added reject cmd status for reverting shared equipments
	public static String cmdStatusReject;
	
	// Tian He added for Tunnel Exit IR from KPE/MCE
	public static String KPEEntranceExitsName;
	public static String MCEEntranceExitsName;

	//added for Eway Glide Junction change
	public static int ewayGlideSplitChange;
	//public static int ewayGlideChangeType; 
	public static int ewayGlideLockTime;
	public static int ewayGlideDelay;
	public static int activeSPPercentMax;
	public static int activeSPPercentMin;
	public static int ewayGlideChangeType;
	
	/** For testing only */
	protected TEMPpty() {
		// empty constructor for unit testing only
	}

	public TEMPpty(final String[] propertyFile) {
		reloadProperties(propertyFile);
	}

	public TEMPpty(final String propertyFile) {
		final String[] arrFiles = new String[1];
		arrFiles[0] = propertyFile;
		reloadProperties(arrFiles);
	}

	public TEMPpty(final String temPropertyFile, final String passwordPropertyFile) {
		reloadPropertiesForIlog(temPropertyFile, passwordPropertyFile);
		LOG.debug("Properties for Ilog loaded OK");

	}

	public static void reloadProperties(final String[] propertyFile) {
		if (prop == null) {
			prop = new Properties();
		}

		try {
			for (int i = 0; i < propertyFile.length; ++i) {
				if ((propertyFile[i] != null) || (propertyFile[i].length() > 1)) {
					try {
						final FileInputStream fis = new FileInputStream(propertyFile[i]);
						prop.load(fis);
						fis.close();
						LOG.debug("Loading properties from " + propertyFile[i] + ", Num of ppty loaded: " + prop.size());
					} catch (final Exception e) {
						LOG.error("Error while opening properties file for ILOG: " + propertyFile[i], e);
					}

				}
			}
			assignPptyToVariable();

			try {
				final FileInputStream fis = new FileInputStream(fnPwdFile);
				prop.load(fis);
				fis.close();
			} catch (final Exception e) {
				LOG.error("Error while opening properties file: " + fnPwdFile, e);
			}
			assignPwdToVariable();

			if (!(isCorrectDBPwd())) {
				return;
			} else {
				// TEMRuleset.loadTEMRules(fileNameTemRules);
				temRuleset = new IlrRuleset();

				final long time1 = System.currentTimeMillis();
				final boolean parsed = temRuleset.parseFileName(fileNameTemRules);
				if (!(parsed)) {
					LOG.info("Parsing not OK. \nRuleEngine program terminates.\nPlease inform Knowledge Engineers to check the rulesets");
				}

				final long time2 = System.currentTimeMillis();
				LOG.info("time taken for parsing ruleset: " + ((time2 - time1) / 1000.0F) + " sec");
			}

		} catch (final Exception e) {
			LOG.error("Exception while loading properties: " + e.getMessage(), e);
		}
	}

	public static void reloadPropertiesForIlog(final String temPropertyFile, final String passwordPropertyFile) {
		if (prop == null) {
			prop = new Properties();
		}

		try {
			try {
				final FileInputStream fis = new FileInputStream(temPropertyFile);
				prop.load(fis);
				fis.close();
				LOG.debug("Loading properties from " + temPropertyFile + ", Num of ppty=" + prop.size());
			} catch (final Exception e) {
				LOG.error("Error while opening properties file for ILOG: " + temPropertyFile, e);
			}

			assignPptyToVariable();

			try {
				final FileInputStream fis = new FileInputStream(passwordPropertyFile);
				prop.load(fis);
				fis.close();
			} catch (final Exception e) {
				LOG.error("Error while opening properties file for ILOG: " + passwordPropertyFile, e);
			}
			assignPwdToVariable();

		} catch (final Exception e) {
			LOG.error("Fail to load Properties for ILOG: " + e.getMessage(), e);

		}

	}

	private static void assignPptyToVariable() {
		nameService = getStringPpty("NameService_");
		nameServerAddress = getStringPpty("NameServerAddress_");
		nameServerPort = getStringPpty("NameServerPort_");
		diNameLvl1 = getStringPpty("DI_nameLvl1_");
		diNameLvl2 = getStringPpty("DI_nameLvl2_");
		diNameLvl3 = getStringPpty("DI_nameLvl3_");
		diNamePOA = getStringPpty("DI_namePOA_");
		idNameLvl1 = getStringPpty("ID_nameLvl1_");
		idNameLvl2 = getStringPpty("ID_nameLvl2_");
		idNameLvl3 = getStringPpty("ID_nameLvl3_");
		isNameLvl1 = getStringPpty("IS_nameLvl1_");
		isNameLvl2 = getStringPpty("IS_nameLvl2_");
		isNameLvl3 = getStringPpty("IS_nameLvl3_");
		siNameLvl1 = getStringPpty("SI_nameLvl1_");
		siNameLvl2 = getStringPpty("SI_nameLvl2_");
		siNameLvl3 = getStringPpty("SI_nameLvl3_");
		siNamePOA = getStringPpty("SI_namePOA_");
		nameSrvPingCycle = getIntPpty("NAMESERVICE_PING_CYCLE_");
		corbaRetryCycle = getIntPpty("CORBA_RETRY_CYCLE_");
		corbaRetryTimes = getIntPpty("CORBA_RETRY_TIMES_");
		jdbcDriver = getStringPpty("jdbcDriver");
		dbURLTest = getStringPpty("dbURLTest");
		dbUserTest = getStringPpty("dbUserTest");
		dbURLLive = getStringPpty("dbURLLive");
		dbUserLive = getStringPpty("dbUserLive");
		dbURLHist = getStringPpty("dbURLHist");
		dbUserHist = getStringPpty("dbUserHist");

		connIdEmas = getStringPpty("CONNID_EMAS");
		connIdGlide = getStringPpty("CONNID_GLIDE");
		connIdEmasIntf = getStringPpty("CONNID_EMASIntf");
		connIdGlideIntf = getStringPpty("CONNID_GLIDEIntf");

		dbGISIPAddr = getStringPpty("dbGISIPAddr");
		dbGISServiceNo = getIntPpty("dbGISServiceNo");
		dbGISUserID = getStringPpty("dbGISUserID");
		dbGISIPAddr2 = getStringPpty("dbGISIPAddr2");
		dbGISServiceNo2 = getIntPpty("dbGISServiceNo2");
		dbGISUserID2 = getStringPpty("dbGISUserID2");

		evtHandlerSleepCycle = getIntPpty("EVENTHANDLER_SLEEP_CYCLE");
		msgHandlerSleepCycle = getIntPpty("MESSAGEHANDLER_SLEEP_CYCLE");
		planHandlerSleepCycle = getIntPpty("PLANHANDLER_SLEEP_CYCLE");
		minSimIrID = getIntPpty("MIN_SIM_IRID");
		handleIrEventTypes = getStringPpty("HANDLE_IR_EVENT_TYPES");
		handleIrNonEventTypes = getStringPpty("HANDLE_IR_NONEVENT_TYPES");
		revertEmas = getBooleanPpty("REVERT_EMAS");
		revertGlide = getBooleanPpty("REVERT_GLIDE");
		ipOaW = getFloatPpty("IP_OA_W");
		ipOrW = getFloatPpty("IP_OR_W");
		ipMaW = getFloatPpty("IP_MA_W");
		ipCmdStatusDef = getStringPpty("IP_CMDSTATUS_DEF");
		linkedIrMaxTidChk = getIntPpty("LINKED_IR_MAXTID_CHK");
		linkedIrTunExientChk = getBooleanPpty("LINKED_IR_TUNEXIENT_CHK");
		linkedIrDirChk = getBooleanPpty("LINKED_IR_DIR_CHK");
		linkedIrTotClsChk = getBooleanPpty("LINKED_IR_TOTCLS_CHK");
		linkedIrSubNumTypeChk = getBooleanPpty("LINKED_IR_SUBNUMTYPE_CHK");
		planForLockedSite = getBooleanPpty("PLAN_FOR_LOCKEDSITE");

		shockwaveOn = getBooleanPpty("SHOCKWAVE_ON");
		swMethod = getIntPpty("SW_METHOD");
		swEstDuration = getIntPpty("SW_EST_DURATION");
		swNumTimeSteps = getIntPpty("SW_NUM_TIME_STEPS");
		swLoopIntv = getIntPpty("SW_LOOP_INTERVAL");

		tedPortalRed = getStringPpty("TED_PORTAL_RED");
		tedPortalAmber = getStringPpty("TED_PORTAL_AMBER");
		tedPortalDef = getStringPpty("TED_PORTAL_DEF");
		removeGreenLus = getBooleanPpty("REMOVE_GREEN_LUS");
		mainLaneConvertor = getStringPpty("MainLaneConvertor");
		shoulderLaneConvertor = getStringPpty("ShoulderLaneConvertor");

		glideCheckIntv = getIntPpty("GLIDE_CHECK_INTERVAL");
		fileNameTemRules = getStringPpty("FILE_NAME_TEMRULES");

		glideLocktime = getIntPpty("GLIDE_LOCK_TIME");
		glideCheckIntv = getIntPpty("GLIDE_CHECK_INTERVAL");
		clLimMax = getIntPpty("CL_LIM_MAX");
		clLimMin = getIntPpty("CL_LIM_MIN");
		spLimMax = getIntPpty("SP_LIM_MAX");
		deltaCycleTime = getFloatPpty("DELTA_CYCLE_TIME");
		deltaSplitValue = getIntPpty("DELTA_SPLIT_VALUE");
		deltaSplitValueNonCI = getIntPpty("DELTA_SPLIT_VALUE_NONCI");
		minSpvForOtherPhase = getIntPpty("MIN_SPV_FOR_OTHERPHASE");
		minSpvForStretchPhase = getIntPpty("MIN_SPV_FOR_STRETCHPHASE");
		dsThreshold = getFloatPpty("DS_THRESHOLD");

		simulTimes = getIntPpty("SIMULATION_TIMES");

		highDsTimes = getIntPpty("HIGH_DS_TIMES");
		dsSimulType = getIntPpty("DS_SIMULATION_TYPE");
		glideSimuOn = getBooleanPpty("GLIDE_SIMU_ON");

		lusRedZoneLength = getFloatPpty("LUS_RED_ZONE_LENGTH");
		lusWarnZoneLength = getFloatPpty("LUS_WARNING_ZONE_LENGTH");
		lusRangeForShoulderEvt = getFloatPpty("LUS_RANGE_FOR_SHOULDER_EVENT");

		alertZoneLengthMainWay = getFloatPpty("ALERT_ZONE_LENGTH_MAINWAY");
		alertZoneLengthMainCarriage = getFloatPpty("ALERT_ZONE_LENGTH_MAINCARRIAGE");
		alertZoneLengthExit = getFloatPpty("ALERT_ZONE_LENGTH_EXIT");
		alertZoneLengthTotClosureExit = getFloatPpty("ALERT_ZONE_LENGTH_TOTAL_CLOSURE_EIXT");
		massJamLength = getFloatPpty("MASSIVE_JAM_LENGTH");
		affectedTsdRange = getFloatPpty("AFFECTED_TSD_RANGE");
		atExitDnRange = getFloatPpty("AT_EXIT_DN_RANGE");
		atExitUpRange = getFloatPpty("AT_EXIT_UP_RANGE");
		// TODO check if atExitUpRangeE = atExitUpRange
		atExitUpRangeE = getFloatPpty("AT_EXIT_UP_RANGE");
		xKmAhead = getFloatPpty("X_KM_AHEAD");

		tidCntNormalRule = getIntPpty("TID_COUNT_NORMAL_RULE");
		exitCntNormalRule = getIntPpty("EXIT_COUNT_NORMAL_RULE");
		tidCntMassJamRule = getIntPpty("TID_COUNT_MASSIVEJAM_RULE");
		exitCntMassJamRule = getIntPpty("EXIT_COUNT_MASSIVEJAM_RULE");
		tidCntTotClosureRule = getIntPpty("TID_COUNT_TOTALCLOSURE_RULE");
		exitCntTotClosureRule = getIntPpty("EXIT_COUNT_TOTALCLOSURE_RULE");
		adjTidCntNormalRule = getIntPpty("ADJ_TID_COUNT_NORMAL_RULE");
		adjExitCntNormalRule = getIntPpty("ADJ_EXIT_COUNT_NORMAL_RULE");
		distTwoIrTotClosure = getFloatPpty("DIST_2IR_TOTALCLOSURE");

		distToAdjPoint = getFloatPpty("DIST_TO_ADJ_POINT");
		alertTidNeeded = getIntPpty("ALERT_TID_NEEDED");
		kpeAerDistance = getFloatPpty("KPEAER_DISTANCE");
		kpeMaxDistance = getFloatPpty("KPE_MAX_DISTANCE");
		/**
		 * WangDa added for MCE version
		 */
		mceAerDistance = getFloatPpty("MCEAER_DISTANCE");
		mceMaxDistance = getFloatPpty("MCE_MAX_DISTANCE");

		notAppKm = getFloatPpty("NOT_APP_KM");
		notAppIrId = getIntPpty("NOT_APP_IRID");
		notAppCaseId = getIntPpty("NOT_APP_CASEID");
		notAppModelId = getIntPpty("NOT_APP_MODELID");
		notAppSegId = getIntPpty("NOT_APP_SEGID");
		notAppLinkId = getIntPpty("NOT_APP_LINKID");
		notAppNodeId = getIntPpty("NOT_APP_NODEID");
		notAppSiteId = getIntPpty("NOT_APP_SITEID");
		notAppTime = getIntPpty("NOT_APP_TIME");
		notAppTypeDetail = getIntPpty("NOT_APP_TYPEDETAIL");
		notAppControlParam = getIntPpty("NOT_APP_CONTROL_PARAM");
		notAppModelType = getIntPpty("NOT_APP_MODEL_TYPE");
		notAppWtThd = getDoublePpty("NOT_APP_WT_THD");
		notAppMaxN = getIntPpty("NOT_APP_MAX_N");
		notAppDir = getIntPpty("NOT_APP_DIR");
		notAppIncPercent = getIntPpty("NOT_APP_INCPERCENT");
		notAppCovThd = getDoublePpty("NOT_APP_COVTHD");
		notAppPt = getIntPpty("NOT_APP_PT");
		notAppDangerType = getIntPpty("NOT_APP_DANGERTYPE");

		flashMin = getIntPpty("FLASH_MIN");
		flashMax = getIntPpty("FLASH_MAX");
		delayMin = getIntPpty("DELAY_MIN");
		delayMax = getIntPpty("DELAY_MAX");
		tedCharMax = getIntPpty("TED_CHAR_MAX");
		tedLineMax = getIntPpty("TED_LINE_MAX");
		tedPageMax = getIntPpty("TED_PAGE_MAX");
		tidCharMax = getIntPpty("TID_CHAR_MAX");
		tidLineMax = getIntPpty("TID_LINE_MAX");
		tidPageMax = getIntPpty("TID_PAGE_MAX");
		tmdCharMax = getIntPpty("TMD_CHAR_MAX");
		tmdLineMax = getIntPpty("TMD_LINE_MAX");
		tmdPageMax = getIntPpty("TMD_PAGE_MAX");
		ttdCharMax = getIntPpty("TTD_CHAR_MAX");
		ttdLineMax = getIntPpty("TTD_LINE_MAX");
		ttdPageMax = getIntPpty("TTD_PAGE_MAX");
		stTmdCharMax = getIntPpty("ST_TMD_CHAR_MAX");
		stTmdLineMax = getIntPpty("ST_TMD_LINE_MAX");
		stTmdPageMax = getIntPpty("ST_TMD_PAGE_MAX");
		stAvmsCharMax = getIntPpty("ST_AVMS_CHAR_MAX");
		stAvmsLineMax = getIntPpty("ST_AVMS_LINE_MAX");
		stAvmsPageMax = getIntPpty("ST_AVMS_PAGE_MAX");

		// added for WSV - YL
		wsvEvmsCharMax = getIntPpty("WSV_EVMS_CHAR_MAX");
		wsvEvmsLineMax = getIntPpty("WSV_EVMS_LINE_MAX");
		wsvEvmsPageMax = getIntPpty("WSV_EVMS_PAGE_MAX");
		wsvAvmsCharMax = getIntPpty("WSV_AVMS_CHAR_MAX");
		wsvAvmsLineMax = getIntPpty("WSV_AVMS_LINE_MAX");
		wsvAvmsPageMax = getIntPpty("WSV_AVMS_PAGE_MAX");

		WsvOnCor52Dir1UpKm = getFloatPpty("WSV_ON_EAC52_DIR1_UP_KM");
		WsvOnCor52Dir1DnKm = getFloatPpty("WSV_ON_EAC52_DIR1_DN_KM");
		WsvOnCor52Dir2UpKm = getFloatPpty("WSV_ON_EAC52_DIR2_UP_KM");
		WsvOnCor52Dir2DnKm = getFloatPpty("WSV_ON_EAC52_DIR2_DN_KM");

		nodeIdMax = getIntPpty("NODE_ID_MAX");
		kmMarkMax = getFloatPpty("KM_MARK_MAX");
		roadnameMaxLength = getIntPpty("ROADNAME_MAX_LENGTH");
		locDetailMaxLength = getIntPpty("LOC_DETAIL_MAX_LENGTH");
		dirMax = getIntPpty("DIR_MAX");
		dangerTypeMax = getIntPpty("DANGERTYPE_MAX");
		laneBlockageSize = getIntPpty("LANE_BLOCKAGE_SIZE");
		caseIdMax = getIntPpty("CASE_ID_MAX");
		priorityMax = getIntPpty("PRIORITY_MAX");
		priorityMin = getIntPpty("PRIORITY_MIN");
		caseDescMaxLength = getIntPpty("CASE_DESC_MAX_LENGTH");
		irIdMax = getIntPpty("IRID_MAX");
		siteIdMax = getIntPpty("SITE_ID_MAX");
		congtStatusMax = getIntPpty("CONGT_STATUS_MAX");
		congtStatusMin = getIntPpty("CONGT_STATUS_MIN");
		ipIdMax = getIntPpty("IPID_MAX");
		ipIdMin = getIntPpty("IPID_MIN");
		durationMax = getIntPpty("DURATION_MAX");
		durationMin = getIntPpty("DURATION_MIN");
		cycleLengthMax = getIntPpty("CYCLE_LENGTH_MAX");
		cycleLengthMin = getIntPpty("CYCLE_LENGTH_MIN");
		splitPlanMax = getIntPpty("SPLIT_PLAN_MAX");
		splitPlanMin = getIntPpty("SPLIT_PLAN_MIN");
		splitChangeMax = getIntPpty("SPLIT_CHANGE_MAX");
		splitChangeMin = getIntPpty("SPLIT_CHANGE_MIN");
		changeTypeMax = getIntPpty("CHANGE_TYPE_MAX");
		changeTypeMin = getIntPpty("CHANGE_TYPE_MIN");
		linkPlanMax = getIntPpty("LINK_PLAN_MAX");
		linkPlanMin = getIntPpty("LINK_PLAN_MIN");
		offsetSelectMax = getIntPpty("OFFSET_SELECT_MAX");
		offsetSelectMin = getIntPpty("OFFSET_SELECT_MIN");
		actionListMax = getIntPpty("ACTION_LIST_MAX");
		actionListMin = getIntPpty("ACTION_LIST_MIN");
		offsetPlanMax = getIntPpty("OFFSET_PLAN_MAX");
		offsetPlanMin = getIntPpty("OFFSET_PLAN_MIN");
		maxRecordsCount = (int) getFloatPpty("max_records_count");

		ilogVmDir = getStringPpty("ILOG_VM_DIR");
		ilogJRuleDir = getStringPpty("ILOG_JRULE_DIR");
		ilogJRuleLaxDir = getStringPpty("ILOG_JRULE_LAX_DIR");
		ilogJRuleAntDir = getStringPpty("ILOG_JRULE_ANT_DIR");

		// Added FILE_NAME_TEMRULES to get the path of the ruleset file
		fileNameTemRules = getStringPpty("FILE_NAME_TEMRULES");
		ilogDevPath = getStringPpty("ilogDevPath_");
		ilogModPath = getStringPpty("ilogModPath_");
		ilogMngrPath = getStringPpty("ilogMngrPath_");

		testIRTableName = getStringPpty("TEST_IR_TABLENAME");

		numSimLicense = getIntPpty("NUM_SIM_LICENSE");
		simTimeOut = getIntPpty("SIM_TIMEOUT");

		logLevel = getIntPpty("LOG_LEVEL");
		fdTemLogFile = getStringPpty("TEMLogFile");
		fnPwdFile = getStringPpty("fn_PwdFile_");
		maxScreenLines = getIntPpty("MAX_SCREENLINES");

		dbLink = getStringPpty("DBLINK");
		sendMode = getStringPpty("SEND_MODE");

		// ST: added for RP147-EA
		eaEndOfGzKm = getIntPpty("EA_GZ_KM");
		eaAlertZoneVMSCount = getIntPpty("EA_AZ_VMS_COUNT");
		eaGuideZoneVMSCount = getIntPpty("EA_GZ_VMS_COUNT");

		// YL added for new AER design
		eaAlertZoneLength = getIntPpty("EA_AZ_KM_LENGTH");
		// end of adding

		eaJamZoneVMSCount = getIntPpty("EA_JZ_VMS_COUNT");
		eaAdjEwayTidCount = getIntPpty("EA_ADJ_EWAY_TID_COUNT");
		eaAdjEwayExitCount = getIntPpty("EA_ADJ_EWAY_EXIT_COUNT");
		eaRvmsCharMaxWithPic = getIntPpty("EA_RVMS_CHAR_MAX_WITH_PIC");

		eaRvmsCharMaxFgRef = getIntPpty("EA_RVMS_CHAR_MAX_FG_REF"); // Max number of characters for ref road name
		eaRvmsLineMaxWithPic = getIntPpty("EA_RVMS_LINE_MAX_WITH_PIC");
		eaRvmsCharMax = getIntPpty("EA_RVMS_CHAR_MAX");
		eaRvmsLineMax = getIntPpty("EA_RVMS_LINE_MAX");
		eaCvmsJctNonTotalClosureLineMax = getIntPpty("EA_CVMS_JCT_NON_TOT_CLOSURE_LINE_MAX");
		eaCvmsIncLineMax = getIntPpty("EA_CVMS_INC_LINE_MAX");
		eaCvmsLineMax = getIntPpty("EA_CVMS_LINE_MAX");
		eaCvmsCharMax = getIntPpty("EA_CVMS_CHAR_MAX");

		// YL
		eaCvmsLineMax_FG = getIntPpty("EA_CVMS_LINE_MAX_FG");
		eaCvmsCharMax_FG = getIntPpty("EA_CVMS_CHAR_MAX_FG");
		eaRvmsLineMax_FG = getIntPpty("EA_RVMS_LINE_MAX_FG");
		eaRvmsCharMax_FG = getIntPpty("EA_RVMS_CHAR_MAX_FG");

		TIPLineMax_FG = getIntPpty("TIP_LINE_MAX_FG");
		TIPCharMax_FG = getIntPpty("TIP_CHAR_MAX_FG");
		TIPPageMax_FG = getIntPpty("TIP_PAGE_MAX_FG");
		TTPLineMax_FG = getIntPpty("TTP_LINE_MAX_FG");
		TTPCharMax_FG = getIntPpty("TTP_CHAR_MAX_FG");
		TTPPageMax_FG = getIntPpty("TTP_PAGE_MAX_FG");
		TEPLineMax_FG = getIntPpty("TEP_LINE_MAX_FG");
		TEPCharMax_FG = getIntPpty("TEP_CHAR_MAX_FG");
		TEPPageMax_FG = getIntPpty("TEP_PAGE_MAX_FG");
		TSPLineMax_FG = getIntPpty("TSP_LINE_MAX_FG");
		TSPCharMax_FG = getIntPpty("TSP_CHAR_MAX_FG");
		TSPPageMax_FG = getIntPpty("TSP_PAGE_MAX_FG");

		defaultTIPTemplateId = getStringPpty("DEFAULT_TIP_TEMPLATE_ID");
		defaultTTPTemplateId = getStringPpty("DEFAULT_TTP_TEMPLATE_ID");
		defaultTEPTemplateId = getStringPpty("DEFAULT_TEP_TEMPLATE_ID");
		defaultTSPTemplateId = getStringPpty("DEFAULT_TSP_TEMPLATE_ID");

		eeNormalMsgColor = getIntPpty("EE_NORMAL_MSG_COLOR");
		eeClosedMsgColor = getIntPpty("EE_CLOSED_MSG_COLOR");

		defaultEEToggleDuration = getStringPpty("DEFAULT_EE_TOGGLE_DURATION");

		disabledExistingVMS = "Y".equalsIgnoreCase(getStringPpty("DISABLED_EXISTING_VMS"));
		disabledEwayNameForEEVMS = getStringPpty("LIST_DISABLED_EWAY_FOR_EE_VMS");
		changeOfVMSType = getStringPpty("CHANGE_OF_VMS_TYPE");

		eaCvmsCharMaxWithPic = getIntPpty("EA_CVMS_CHAR_MAX_WITH_PIC");
		eaCvmsLineMaxWithPic = getIntPpty("EA_CVMS_LINE_MAX_WITH_PIC");
		eaRvmsJctNonTotalClosureLineMax = getIntPpty("EA_RVMS_JCT_NON_TOT_CLOSURE_LINE_MAX");
		eaRvmsIncLineMax = getIntPpty("EA_RVMS_INC_LINE_MAX");
		multiVehThreshold = getIntPpty("EA_MULTI_VEH_THRESHOLD");
		eaMassJamLength = getFloatPpty("EA_MASSIVE_JAM_LENGTH");
		eaAvmsCountNonTotalClosure = getIntPpty("EA_AVMS_COUNT_NON_TOTAL_CLOSURE");
		eaAvmsCountTotalClosure = getIntPpty("EA_AVMS_COUNT_TOTAL_CLOSURE");
		eaDisplayPriority2 = getStringPpty("EA_DISP_PRIORITY_2");
		eaDisplayPriority3 = getStringPpty("EA_DISP_PRIORITY_3");
		eaDisplayPriority4 = getStringPpty("EA_DISP_PRIORITY_4");
		eaIncMsgColor = getStringPpty("EA_INC_MSG_COLOR");
		eaJamMsgColor = getStringPpty("EA_JAM_MSG_COLOR");
		eaActionAdvMsgColor = getStringPpty("EA_ACTION_ADV_MSG_COLOR");
		msgLineDelimiter = getStringPpty("MSG_LINE_DELIMITER");
		msgPageDelimiter = getStringPpty("MSG_PAGE_DELIMITER");
		msgTokenDelimiter = getStringPpty("MSG_TOKEN_DELIMITER");
		msgSplitDelimiter = getStringPpty("MSG_SPLIT_DELIMITER");
		eaGuideZoneTotalClosure = getIntPpty("EA_GZ_KM_TOTAL_CLOSURE");
		pptyFilePath = getStringPpty("PPTY_FILE_PATH");

		// WangDa added for Expressway TTD Heavy Traffic Change Request
		EwyTTDKm = getFloatPpty("EWAY_TTD_KM");
		
		// Tian He added for Expressway Exit on the right Change Request.
		EwayRightExit = getStringPpty("EWAY_EXITS_ON_THE_RIGHT");

		cmdStatusReject = getStringPpty("CMD_STATUS_REJECT");

		// Tian He added for Tunnel Exit IR from KPE/MCE
		KPEEntranceExitsName = getStringPpty("KPE_ENTRANCE_EXIT_NAME");
		MCEEntranceExitsName = getStringPpty("MCE_ENTRANCE_EXIT_NAME");
		
		//Yijia - added for Glide junctions at Eway exits change
		ewayGlideSplitChange = getIntPpty("EWAY_GLIDE_SPLIT_CHANGE");
		//ewayGlideChangeType = getIntPpty("EWAY_GLIDE_CHANGE_TYPE"); 
		ewayGlideLockTime = getIntPpty("EWAY_GLIDE_LOCK_TIME");
		ewayGlideDelay = getIntPpty("EWAY_GLIDE_DELAY");
		activeSPPercentMax = getIntPpty("ACTIVESP_PERCENT_MAX");
		activeSPPercentMin = getIntPpty("ACTIVESP_PERCENT_MIN");
		ewayGlideChangeType = getIntPpty("GLIDE_CHANGE_TYPE");
	}
	
	public static void assignPwdToVariable() {
		try {

			ItptEncoder encoder = new ItptEncoder();
			dbPasswordLive = encoder.decode(getStringPpty("dbPasswordLive"));
			dbPasswordTest = encoder.decode(getStringPpty("dbPasswordTest"));
			dbPasswordHist = encoder.decode(getStringPpty("dbPasswordHist"));
			dbGISPasswd = encoder.decode(getStringPpty("dbGISPasswd"));
			dbGISPasswd2 = encoder.decode(getStringPpty("dbGISPasswd2"));

			// Without encryption
//			 dbPasswordLive = getStringPpty("dbPasswordLive");
//			 dbPasswordTest = getStringPpty("dbPasswordTest");
//			 dbPasswordHist = getStringPpty("dbPasswordHist");
//			 dbGISPasswd = getStringPpty("dbGISPasswd");
//			 dbGISPasswd2 = getStringPpty("dbGISPasswd2");

		} catch (final Exception e) {
			LOG.error("Exception while assigning pwd to Variables: " + e.getMessage(), e);

		}
	}

	private static final int DEFAULT_INTEGER = -1;

	public static int getIntPpty(final String name) {
		try {
			final String value = prop.getProperty(name);
			if (StringUtils.isEmpty(value)) {
				LOG.warn("WARNING: Integer Property=" + name + " not found or empty. Using default value ("
						+ DEFAULT_INTEGER + ") instead (may cause error).");
				return DEFAULT_INTEGER;
			}

			return Integer.parseInt(value.trim());
		} catch (final Exception e) {
			LOG.error("Integer Property=" + name + " generated exception: " + e.getMessage(), e);
		}

		LOG.warn("WARNING: Integer Property=" + name + " invalid. Using default value (" + DEFAULT_INTEGER
				+ ") instead (may cause error).");
		return DEFAULT_INTEGER;
	}

	private static final float DEFAULT_FLOAT = -1.0F;

	public static float getFloatPpty(final String name) {
		try {
			final String value = prop.getProperty(name);
			if (StringUtils.isEmpty(value)) {
				LOG.warn("WARNING: Float Property=" + name + " not found or empty. Using default value ("
						+ DEFAULT_FLOAT + ") instead (may cause error).");
				return DEFAULT_FLOAT;
			}
			return Float.parseFloat(value.trim());
		} catch (final Exception e) {
			LOG.error("Float Property=" + name + " generated exception: " + e.getMessage(), e);
		}

		LOG.warn("WARNING: Float Property=" + name + " invalid. Using default value (" + DEFAULT_FLOAT
				+ ") instead (may cause error).");
		return DEFAULT_FLOAT;
	}

	private static final double DEFAULT_DOUBLE = -1.0D;

	public static double getDoublePpty(final String name) {
		try {
			final String value = prop.getProperty(name);
			if (StringUtils.isEmpty(value)) {
				LOG.warn("WARNING: Double Property=" + name + " not found or empty. Using default value ("
						+ DEFAULT_DOUBLE + ") instead (may cause error).");
				return DEFAULT_DOUBLE;
			}

			return Double.parseDouble(value.trim());
		} catch (final Exception e) {
			LOG.error("Double Property=" + name + " generated exception: " + e.getMessage(), e);
		}

		LOG.warn("WARNING: Double Property=" + name + " invalid. Using default value (" + DEFAULT_DOUBLE
				+ ") instead (may cause error).");
		return DEFAULT_DOUBLE;
	}

	private static final boolean DEFAULT_BOOLEAN = false;

	public static boolean getBooleanPpty(final String name) {
		try {
			final String value = prop.getProperty(name);
			if (value == null) {
				LOG.warn("WARNING: Boolean Property=" + name + " not found. Using default value (" + DEFAULT_BOOLEAN
						+ ") instead (may cause error).");
				return DEFAULT_BOOLEAN;
			}

			if (value.trim().equalsIgnoreCase("true")) {
				return true;
			}
			if (value.trim().equalsIgnoreCase("false")) {
				return false;
			}
		} catch (final Exception e) {
			LOG.error("Boolean Property=" + name + " generated exception: " + e.getMessage(), e);
		}

		LOG.warn("WARNING: Boolean Property=" + name + " invalid. Using default value (" + DEFAULT_BOOLEAN
				+ ") instead (may cause error).");
		return DEFAULT_BOOLEAN;
	}

	private static final String DEFAULT_STRING = null;

	public static String getStringPpty(final String name) {
		return getStringPpty(name, DEFAULT_STRING);
	}
	
	public static String getStringPpty(final String name, final String defaultValue) {
		try {
			final String value = prop.getProperty(name);
			if (value == null) {
				LOG.warn("WARNING: String Property=" + name + " not found. Using default value (" + defaultValue
						+ ") instead (may cause error).");
				return defaultValue;
			}
			return value.trim();
		} catch (final Exception e) {
			LOG.error("String Property=" + name + " generated exception: " + e.getMessage(), e);
		}
		LOG.warn("WARNING: String Property=" + name + " invalid. Using default value (" + defaultValue
				+ ") instead (may cause error).");
		return defaultValue;
	}

	public static void showPropertyValues(final String[] propertyFile) {
		reloadProperties(propertyFile);
		final Enumeration enum1 = prop.propertyNames();
		while (enum1.hasMoreElements()) {
			final String name = (String) enum1.nextElement();
			final String value = prop.getProperty(name);
			LOG.info("Property:[" + name + "] = [" + value + "]");
		}
	}

	public static boolean isCorrectDBPwd() {
		boolean out = true;
		DBConnect dbLiveConnect = null;
		DBConnect dbTestConnect = null;
		DBConnect dbHistConnect = null;
		try {
			LOG.trace("Checking connections to DB; Getting Live Cx, Test Cx and Hist cx");

			dbLiveConnect = new DBConnect(jdbcDriver, dbURLLive, dbUserLive, dbPasswordLive);

			dbTestConnect = new DBConnect(jdbcDriver, dbURLTest, dbUserTest, dbPasswordTest);

			dbHistConnect = new DBConnect(jdbcDriver, dbURLHist, dbUserHist, dbPasswordHist);
		} catch (final Exception e) {
			LOG.error("Exception in getting DB connections: Wrong user ID/password ", e);
			out = false;
		} finally {
			try {
				if (dbLiveConnect != null) {
					dbLiveConnect.dbClose();
					dbLiveConnect = null;
				}
				if (dbTestConnect != null) {
					dbTestConnect.dbClose();
					dbTestConnect = null;
				}
				if (dbHistConnect != null) {
					dbHistConnect.dbClose();
					dbHistConnect = null;
				}

			} catch (final Exception e) {
				LOG.error("Exception in getting DB connection:  Error in closing the DB: " + e.getMessage(), e);
			}
		}

		return out;
	}
	
	public static boolean isEwayRightExits(String locDetails) {
		if (TEMPpty.EwayRightExit == null || locDetails == null
				|| locDetails.isEmpty()) {
			return false;
		} else {
			return TEMPpty.EwayRightExit.contains(locDetails);
		}
	}
	
	public static boolean isKPEEntranceExit(String locDetail){
		if (TEMPpty.KPEEntranceExitsName == null || locDetail == null
				|| locDetail.isEmpty()) {
			return false;
		} else {
			return TEMPpty.KPEEntranceExitsName.contains(locDetail);
		}
	}
	
	public static boolean isMCEEntranceExit(String locDetail){
		if (TEMPpty.MCEEntranceExitsName == null || locDetail == null
				|| locDetail.isEmpty()) {
			return false;
		} else {
			return TEMPpty.MCEEntranceExitsName.contains(locDetail);
		}
	}
}