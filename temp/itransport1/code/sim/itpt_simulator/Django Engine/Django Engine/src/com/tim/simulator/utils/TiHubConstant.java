package com.tim.simulator.utils;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>This class is used to read TI-Hub propertiy file that is reside on data/tihub.pro: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang DongYun
 * @version 1.0
 */

import com.tim.simulator.visibroker.TiHubCommon;
import com.tim.simulator.visibroker.TiHubIrSubTypeCanning;
import com.tim.simulator.visibroker.TiHubIrSubTypeSkipLaneCanning;
import itransport.utils.ItptEncoder;
import java.io.DataOutputStream;

import java.io.FileInputStream;
import java.util.Calendar;
import java.util.Properties;

import org.apache.log4j.Logger;

public class TiHubConstant {
	
    private static final Logger log = Logger.getLogger(TiHubConstant.class);
	
    public static String[] MAIN_ARG;
    
    public static DataOutputStream outputDataStream = null;
    
    /** keep all the TI-Hub properties */
    // protected static Properties _TiHubPro = new Properties();

    private static String ORACLE_OPE_TNS_NAME = null;

    private static String ORACLE_HIST_TNS_NAME = null;

    private static String ORACLE_OPE_USER_NAME = null;

    private static String ORACLE_OPE_PASSWORD = null;

    private static String ORACLE_HIST_USER_NAME = null;

    private static String ORACLE_HIST_PASSWORD = null;

    private static int ORACLE_MAX_OPE_POOL;

    private static int ORACLE_MAX_HIST_POOL;

    private static String NameServerAddress = null;

    private static String NameServerPort = null;

    private static String BorlandEnterpriseLicenseDir = null;

    private static String OIE_DEM_NAMING_SERVICE_NAME = null;

    private static String TEM_DEM_NAMING_SERVICE_NAME = null;

    private static String DEM_OIE_NAMING_SERVICE_NAME = null;

    private static String DEM_TEM_NAMING_SERVICE_NAME = null;

    private static String DEM_SIM_NAMING_SERVICE_NAME = null;

    private static int NO_WEB_SERVER;

    private static String[] IOR_NAME_WEB = null;

    private static String IOR_NAME_DISS = null;

    private static int FUSED_DATA_STORE_INTERVAL;

    private static int FUSED_DATA_CURR_STORE_INTERVAL;

    private static int EMAS_DATA_STORE_INTERVAL;

    private static int DATA_FUSION_PERIOD;

    private static int TEM_DATA_INTERVAL;

    private static int INCIDENT_PERIOD;

    private static int TRAFFIC_DATA_INTERVAL;

    private static int CURR_DB_DATA_LIFE_SPAN;

    private static int TRAFFIC_DATA_LIFE_SPAN;

    private static float EST_DATA_PARAMETER;

    private static int EST_DATA_UPDATE_PERIOD;

    // private static int MAP_RELOAD_INTERVAL;

    // modified by Wang Dongyun on 20050114 for KPE

    private static int TRAVEL_TIME_INTERVAL;

    private static int TRAVEL_TIME_RANGE;

    private static int TRAVEL_TIME_DELAY;

    private static int SEND_KPE_INTERVAL;

    private static String TT_ENT_EXT_FILE_NAME;

    //

    private static float ERP_SPEED_WEIGHT;

    private static float ERP_VOL_WEIGHT;

    private static float ERP_OCC_WEIGHT;

    private static float EMAS_SPEED_WEIGHT;

    private static float EMAS_VOL_WEIGHT;

    private static float EMAS_OCC_WEIGHT;

    private static float ST_SPEED_WEIGHT;

    private static float ST_VOL_WEIGHT;

    private static float ST_OCC_WEIGHT;

    private static float JEYE_SPEED_WEIGHT;

    private static float JEYE_VOL_WEIGHT;

    private static float JEYE_OCC_WEIGHT;

    private static float TRAFFICSCAN_SPEED_WEIGHT;

    private static float GLIDE_VOL_WEIGHT;

    // modified by Wang Dongyun on 20050114 for KPE

    private static float KPE_SPEED_WEIGHT;
    private static float KPE_VOL_WEIGHT;
    private static float KPE_OCC_WEIGHT;
    //
    private static int SPEED_VALID_RANGE;
    private static int VOL_VALID_RANGE;
    private static int OCC_VALID_RANGE;
    // private static int DS_VALID_RANGE;
    private static String SOCKET_SERVER_NAME = null;
    private static int SOCKET_SERVER_PORT;
    private static int SOCKET_CLIENT_SLEEP_TIME;
    protected static boolean SCREEN_OUTPUT;
    // modified by Wang Dongyun on 20050610 for KPE
    private static int KPE_NO_SPEED_LINK_NUM;
    //
    // modified by Wang Dongyun on 20050901
    private static int MAPPING_UPDATE_CHECK_TIME;
    // modified by Wang Dongyun on 20050929
    private static int PING_INTERVAL;
    // modified by Wang Dongyun on 20070907 for KPE
    private static boolean KPE_IR_VMS_DISPLAY;
    private static boolean ESTIMATE_THREAD_RUNNING;
    // modified by Wang Dongyun on 20081015 for filtering some type of IR
    private static String IR_BLOCKED = null;
    // end modify

    // ST 03/08/2010: added for RP147-EA
    private static float EA_SPEED_WEIGHT;
    private static float EA_VOL_WEIGHT;
    private static float EA_OCC_WEIGHT;
    private static int SEND_EA_FUSED_SPEED_INTERVAL;
    private static int PGS_INTERVAL;
    private static int EA_DISSEM_TT_INTERVAL;
    private static int EA_NO_SPEED_LINK_NUM;
    private static int EA_TT_EXTRA_DELAY;
    private static int EA_FUSED_SPEED_TYPE;
    private static int EA_TRAFFIC_DATA_INTERVAL;
    private static int EA_MEASURE_TYPE_FUSION;
    private static int EA_TT_DATA_TYPE;
    private static String SEND_INCIDENT_TO_DISSEM = null;
    private static String SEND_ALARM_TO_DISSEM = null;
    private static String SEND_TRAFFICDATA_TO_DISSEM = null;
    private static String SEND_VMS_TO_DISSEM = null;
    private static String SEND_RO_TO_DISSEM = null;
    private static String SEND_PGSINFO_TO_DISSEM = null;
    private static String SEND_EA_TT_TO_DISSEM = null;
    private static String EMAS_BLOCKED = null;
    private static String GLIDE_BLOCKED = null;
    private static String KPE_BLOCKED = null;
    private static String EA_BLOCKED = null;
    // for SYSADM
    private static String OIM_NAME = null;
    private static String TEM_NAME = null;
    private static String TIM_NAME = null;
    private static String STM_NAME = null;
    private static String SIM_NAME = null;
    private static String Dissem_NAME = null;
    private static String PPTY_FILE_PATH = null;
    private static String SYS_DEM_NAMING_SERVICE_NAME = null;

    // TCS
    private static float TCS_SPEED_WEIGHT;
    private static float TCS_VOL_WEIGHT;
    private static float TCS_OCC_WEIGHT;
    private static int TCS_MEASURE_TYPE_FUSION;

    /** read in the TI-Hub property file when class loading */
    static {
            TiHubConstant.readProperties();
    }

    /** read the TI-Hub property file */
    synchronized public static void readProperties() {
            // String prop_filename = "data/tihub.pro";
            // log.info("Reading property file: "+TiHubApp._propertyFile);
            log.info("Reading property file: " + TiHubCommon.getPropertyFile());
            FileInputStream fis = null;
            Properties pro = null;
            try {
                    pro = new Properties();
                    fis = new FileInputStream(TiHubCommon.getPropertyFile());
                    // fis = new FileInputStream(prop_filename);
                    pro.load(fis);
                    fis.close();

                    ORACLE_OPE_TNS_NAME = pro.getProperty("ORACLE_OPE_TNS_NAME");
                    // log.info(ORACLE_OPE_TNS_NAME);
                    log.info("OPE: " + ORACLE_OPE_TNS_NAME);
                    ORACLE_HIST_TNS_NAME = pro.getProperty("ORACLE_HIST_TNS_NAME");
                    // log.info(ORACLE_HIST_TNS_NAME);
                    log.info("HIS: " + ORACLE_HIST_TNS_NAME);
                    ORACLE_OPE_USER_NAME = pro.getProperty("ORACLE_OPE_USER_NAME");
                    // log.info(ORACLE_OPE_USER_NAME);

                    // ST 01/03/2010: use itptEncoder instead of JCU
                    ORACLE_OPE_PASSWORD = pro.getProperty("ORACLE_OPE_PASSWORD");
                    ItptEncoder mjcu = new ItptEncoder();
                    ORACLE_OPE_PASSWORD = mjcu.decode(ORACLE_OPE_PASSWORD);
                    // log.info(ORACLE_OPE_PASSWORD);
                    ORACLE_HIST_USER_NAME = pro.getProperty("ORACLE_HIST_USER_NAME");
                    // log.info(ORACLE_HIST_USER_NAME);
                    ORACLE_HIST_PASSWORD = pro.getProperty("ORACLE_HIST_PASSWORD");
                    ORACLE_HIST_PASSWORD = mjcu.decode(ORACLE_HIST_PASSWORD);
                    mjcu = null;
                    // log.info(ORACLE_HIST_PASSWORD);
                    ORACLE_MAX_OPE_POOL = Integer.parseInt(pro.getProperty("ORACLE_MAX_OPE_POOL"));
                    // log.info(ORACLE_MAX_OPE_POOL);
                    log.info("" + ORACLE_MAX_OPE_POOL);
                    ORACLE_MAX_HIST_POOL = Integer.parseInt(pro.getProperty("ORACLE_MAX_HIST_POOL"));
                    // log.info(ORACLE_MAX_HIST_POOL);
                    log.info("" + ORACLE_MAX_HIST_POOL);
                    NameServerAddress = pro.getProperty("NameServerAddress");
                    // log.info(NameServerAddress);
                    log.info("NS:  " + NameServerAddress);
                    NameServerPort = pro.getProperty("NameServerPort");
                    // log.info(NameServerPort);
                    log.info("Port: " + NameServerPort);
                    BorlandEnterpriseLicenseDir = pro.getProperty("BorlandEnterpriseLicenseDir");
                    // log.info(BorlandEnterpriseLicenseDir);
                    log.info(BorlandEnterpriseLicenseDir);
                    OIE_DEM_NAMING_SERVICE_NAME = pro.getProperty("OIE_DEM_NAMING_SERVICE_NAME");
                    // log.info(OIE_DEM_NAMING_SERVICE_NAME);
                    log.info("OD NS: " + OIE_DEM_NAMING_SERVICE_NAME);
                    TEM_DEM_NAMING_SERVICE_NAME = pro.getProperty("TEM_DEM_NAMING_SERVICE_NAME");
                    log.info("ID NS: " + TEM_DEM_NAMING_SERVICE_NAME);
                    DEM_OIE_NAMING_SERVICE_NAME = pro.getProperty("DEM_OIE_NAMING_SERVICE_NAME");
                    // log.info(DEM_OIE_NAMING_SERVICE_NAME);
                    log.info("DO NS: " + DEM_OIE_NAMING_SERVICE_NAME);
                    // DEM_DISS_NAMING_SERVICE_NAME = pro.getProperty("DEM_DISS_NAMING_SERVICE_NAME");
                    // log.info(DEM_DISS_NAMING_SERVICE_NAME);
                    DEM_TEM_NAMING_SERVICE_NAME = pro.getProperty("DEM_TEM_NAMING_SERVICE_NAME");
                    log.info("DI NS: " + DEM_TEM_NAMING_SERVICE_NAME);
                    DEM_SIM_NAMING_SERVICE_NAME = pro.getProperty("DEM_SIM_NAMING_SERVICE_NAME");
                    // log.info(DEM_SIM_NAMING_SERVICE_NAME);
                    log.info("DS NS: " + DEM_SIM_NAMING_SERVICE_NAME);
                    SYS_DEM_NAMING_SERVICE_NAME = pro.getProperty("SYS_DEM_NAMING_SERVICE_NAME");
                    log.info("SYS TIM NS: " + SYS_DEM_NAMING_SERVICE_NAME);

                    NO_WEB_SERVER = Integer.parseInt(pro.getProperty("NO_WEB_SERVER"));
                    // log.info(NO_WEB_SERVER);
                    log.info("" + NO_WEB_SERVER);
                    IOR_NAME_WEB = new String[NO_WEB_SERVER];
                    for (int i = 0; i < NO_WEB_SERVER; i++) {
                            IOR_NAME_WEB[i] = pro.getProperty("IOR_NAME_WEB" + i);
                            // log.info(IOR_NAME_WEB[i]);
                            log.info(IOR_NAME_WEB[i]);
                    }
                    IOR_NAME_DISS = pro.getProperty("IOR_NAME_DISS");
                    // log.info(IOR_NAME_DISS);
                    log.info("Diss IOR: " + IOR_NAME_DISS);
                    // TELECOM_IOR_NAME = pro.getProperty("TELECOM_IOR_NAME");
                    // log.info(TELECOM_IOR_NAME);
                    FUSED_DATA_STORE_INTERVAL = Integer.parseInt(pro.getProperty("FUSED_DATA_STORE_INTERVAL"));
                    // log.info(FUSED_DATA_STORE_INTERVAL);
                    log.info("" + FUSED_DATA_STORE_INTERVAL);
                    FUSED_DATA_CURR_STORE_INTERVAL = Integer.parseInt(pro.getProperty("FUSED_DATA_CURR_STORE_INTERVAL"));
                    // log.info(FUSED_DATA_CURR_STORE_INTERVAL);
                    log.info("" + FUSED_DATA_CURR_STORE_INTERVAL);
                    EMAS_DATA_STORE_INTERVAL = Integer.parseInt(pro.getProperty("EMAS_DATA_STORE_INTERVAL"));
                    // log.info(EMAS_DATA_STORE_INTERVAL);
                    log.info("" + EMAS_DATA_STORE_INTERVAL);
                    DATA_FUSION_PERIOD = Integer.parseInt(pro.getProperty("DATA_FUSION_PERIOD"));
                    TiHubCommon.setDataFusionPeriod(DATA_FUSION_PERIOD * 60000);
                    // log.info(DATA_FUSION_PERIOD);
                    log.info("" + DATA_FUSION_PERIOD);
                    // GLIDE_SMD_INTERVAL = Integer.parseInt(pro.getProperty("GLIDE_SMD_INTERVAL"));
                    // log.info(GLIDE_SMD_INTERVAL);
                    // GLIDE_DETECTOR_COUNT_INTERVAL = Integer.parseInt(pro.getProperty("GLIDE_DETECTOR_COUNT_INTERVAL"));
                    // log.info(GLIDE_DETECTOR_COUNT_INTERVAL);
                    TEM_DATA_INTERVAL = Integer.parseInt(pro.getProperty("TEM_DATA_INTERVAL"));
                    log.info("" + TEM_DATA_INTERVAL);
                    INCIDENT_PERIOD = Integer.parseInt(pro.getProperty("INCIDENT_PERIOD"));
                    // log.info(INCIDENT_PERIOD);
                    log.info("" + INCIDENT_PERIOD);
                    TRAFFIC_DATA_INTERVAL = Integer.parseInt(pro.getProperty("TRAFFIC_DATA_INTERVAL"));
                    // log.info(TRAFFIC_DATA_INTERVAL);
                    log.info("" + TRAFFIC_DATA_INTERVAL);
                    CURR_DB_DATA_LIFE_SPAN = Integer.parseInt(pro.getProperty("CURR_DB_DATA_LIFE_SPAN"));
                    TiHubCommon.setDBDataLifeSpan(CURR_DB_DATA_LIFE_SPAN * 60000);
                    // log.info(CURR_DB_DATA_LIFE_SPAN);
                    log.info("" + CURR_DB_DATA_LIFE_SPAN);
                    TRAFFIC_DATA_LIFE_SPAN = Integer.parseInt(pro.getProperty("TRAFFIC_DATA_LIFE_SPAN"));
                    TiHubCommon.setDataLifeSpan(TRAFFIC_DATA_LIFE_SPAN * 60000);
                    // log.info(TRAFFIC_DATA_LIFE_SPAN);
                    log.info("" + TRAFFIC_DATA_LIFE_SPAN);
                    EST_DATA_PARAMETER = Float.parseFloat(pro.getProperty("EST_DATA_PARAMETER"));
                    // log.info(EST_DATA_PARAMETER);
                    log.info("" + EST_DATA_PARAMETER);
                    EST_DATA_UPDATE_PERIOD = Integer.parseInt(pro.getProperty("EST_DATA_UPDATE_PERIOD"));
                    // log.info(EST_DATA_UPDATE_PERIOD);
                    log.info("" + EST_DATA_UPDATE_PERIOD);
                    // MAP_RELOAD_INTERVAL = Integer.parseInt(pro.getProperty("MAP_RELOAD_INTERVAL"));
                    // log.info(MAP_RELOAD_INTERVAL);
                    // log.info(""+MAP_RELOAD_INTERVAL);
                    // modified by Wang Dongyun on 20050114 for KPE
                    TT_ENT_EXT_FILE_NAME = pro.getProperty("TT_ENT_EXT_FILE_NAME");
                    TRAVEL_TIME_INTERVAL = Integer.parseInt(pro.getProperty("TRAVEL_TIME_INTERVAL"));
                    TRAVEL_TIME_RANGE = Integer.parseInt(pro.getProperty("TRAVEL_TIME_RANGE"));
                    TRAVEL_TIME_DELAY = Integer.parseInt(pro.getProperty("TRAVEL_TIME_DELAY"));
                    SEND_KPE_INTERVAL = Integer.parseInt(pro.getProperty("SEND_KPE_INTERVAL"));
                    //
                    // modified by Wang Dongyun on 20050610 for KPE
                    KPE_NO_SPEED_LINK_NUM = Integer.parseInt(pro.getProperty("KPE_NO_SPEED_LINK_NUM"));
                    log.info("KPE no speed link num:" + KPE_NO_SPEED_LINK_NUM);
                    //
                    // modified by Wang Dongyun on 20050901
                    MAPPING_UPDATE_CHECK_TIME = Integer.parseInt(pro.getProperty("MAPPING_UPDATE_CHECK_TIME"));
                    //
                    // log.info(""+MAP_RELOAD_INTERVAL);
                    ERP_SPEED_WEIGHT = Float.parseFloat(pro.getProperty("ERP_SPEED_WEIGHT"));
                    // log.info(ERP_SPEED_WEIGHT);
                    ERP_VOL_WEIGHT = Float.parseFloat(pro.getProperty("ERP_VOL_WEIGHT"));
                    // log.info(ERP_VOL_WEIGHT);
                    ERP_OCC_WEIGHT = Float.parseFloat(pro.getProperty("ERP_OCC_WEIGHT"));
                    // log.info(ERP_OCC_WEIGHT);
                    EMAS_SPEED_WEIGHT = Float.parseFloat(pro.getProperty("EMAS_SPEED_WEIGHT"));
                    // log.info(EMAS_SPEED_WEIGHT);
                    EMAS_VOL_WEIGHT = Float.parseFloat(pro.getProperty("EMAS_VOL_WEIGHT"));
                    // log.info(EMAS_VOL_WEIGHT);
                    EMAS_OCC_WEIGHT = Float.parseFloat(pro.getProperty("EMAS_OCC_WEIGHT"));
                    // log.info(EMAS_OCC_WEIGHT);
                    // for short tunnel
                    ST_SPEED_WEIGHT = Float.parseFloat(pro.getProperty("ST_SPEED_WEIGHT"));
                    ST_VOL_WEIGHT = Float.parseFloat(pro.getProperty("ST_VOL_WEIGHT"));
                    ST_OCC_WEIGHT = Float.parseFloat(pro.getProperty("ST_OCC_WEIGHT"));

                    JEYE_SPEED_WEIGHT = Float.parseFloat(pro.getProperty("JEYE_SPEED_WEIGHT"));
                    // log.info(JEYE_SPEED_WEIGHT);
                    JEYE_VOL_WEIGHT = Float.parseFloat(pro.getProperty("JEYE_VOL_WEIGHT"));
                    // log.info(JEYE_VOL_WEIGHT);
                    JEYE_OCC_WEIGHT = Float.parseFloat(pro.getProperty("JEYE_OCC_WEIGHT"));
                    // log.info(JEYE_OCC_WEIGHT);
                    TRAFFICSCAN_SPEED_WEIGHT = Float.parseFloat(pro.getProperty("TRAFFICSCAN_SPEED_WEIGHT"));
                    // log.info(TRAFFICSCAN_SPEED_WEIGHT);
                    GLIDE_VOL_WEIGHT = Float.parseFloat(pro.getProperty("GLIDE_VOL_WEIGHT"));
                    // log.info(GLIDE_VOL_WEIGHT);
                    // modified by Wang Dongyun on 20050114 for KPE
                    KPE_SPEED_WEIGHT = Float.parseFloat(pro.getProperty("KPE_SPEED_WEIGHT"));
                    // log.info(EMAS_SPEED_WEIGHT);
                    KPE_VOL_WEIGHT = Float.parseFloat(pro.getProperty("KPE_VOL_WEIGHT"));
                    // log.info(EMAS_VOL_WEIGHT);
                    KPE_OCC_WEIGHT = Float.parseFloat(pro.getProperty("KPE_OCC_WEIGHT"));
                    // log.info(EMAS_OCC_WEIGHT);
                    //
                    SPEED_VALID_RANGE = Integer.parseInt(pro.getProperty("SPEED_VALID_RANGE"));
                    // log.info(SPEED_VALID_RANGE);
                    VOL_VALID_RANGE = Integer.parseInt(pro.getProperty("VOL_VALID_RANGE"));
                    // log.info(VOL_VALID_RANGE);
                    OCC_VALID_RANGE = Integer.parseInt(pro.getProperty("OCC_VALID_RANGE"));
                    // log.info(OCC_VALID_RANGE);
                    SOCKET_SERVER_NAME = pro.getProperty("SOCKET_SERVER_NAME");
                    // log.info(SOCKET_SERVER_NAME);
                    log.info(SOCKET_SERVER_NAME);
                    SOCKET_SERVER_PORT = Integer.parseInt(pro.getProperty("SOCKET_SERVER_PORT"));
                    // log.info(SOCKET_SERVER_PORT);
                    log.info("" + SOCKET_SERVER_PORT);
                    SOCKET_CLIENT_SLEEP_TIME = Integer.parseInt(pro.getProperty("SOCKET_CLIENT_SLEEP_TIME"));
                    // ping intervel
                    PING_INTERVAL = Integer.parseInt(pro.getProperty("PING_INTERVAL"));
                    // screen output
                    final String temp_screen = pro.getProperty("SCREEN_OUTPUT");
                    if (temp_screen.equalsIgnoreCase("Y")) {
                            SCREEN_OUTPUT = true;
                    } else {
                            SCREEN_OUTPUT = false;
                    }
                    // log.info("socket sleep time:"+SOCKET_CLIENT_SLEEP_TIME);
                    // log.info("screen output:"+SCREEN_OUTPUT);
                    log.info("" + SOCKET_CLIENT_SLEEP_TIME);
                    if (pro.getProperty("SEND_TO_WEB").equalsIgnoreCase("Y")) {
                            TiHubCommon.setSendWebFlag(true);
                    } else {
                            TiHubCommon.setSendWebFlag(false);
                    }
                    if (pro.getProperty("SEND_TO_SIM").equalsIgnoreCase("Y")) {
                            TiHubCommon.setSendSimulationFlag(true);
                    } else {
                            TiHubCommon.setSendSimulationFlag(false);
                    }
                    final String temp_estimate = pro.getProperty("ESTIMATE_THREAD_RUNNING");
                    if (temp_estimate.equalsIgnoreCase("Y")) {
                            ESTIMATE_THREAD_RUNNING = true;
                    } else {
                            ESTIMATE_THREAD_RUNNING = false;
                    }
                    final String temp_kpe = pro.getProperty("KPE_IR_VMS_DISPLAY");
                    if (temp_kpe.equalsIgnoreCase("Y")) {
                            KPE_IR_VMS_DISPLAY = true;
                    } else {
                            KPE_IR_VMS_DISPLAY = false;
                    }
                    // added by Wang Dongyun on 20081015 for filtering blocked IR not sent to Dissem & Interactive map

                    IR_BLOCKED = pro.getProperty("IR_BLOCKED");
                    log.info("BLOCKED TYPE IR: " + IR_BLOCKED);

                    // ST 03/08/2010: added for EA
                    EA_SPEED_WEIGHT = Float.parseFloat(pro.getProperty("EA_SPEED_WEIGHT"));
                    log.info("EA_SPEED_WEIGHT: " + EA_SPEED_WEIGHT);
                    EA_VOL_WEIGHT = Float.parseFloat(pro.getProperty("EA_VOL_WEIGHT"));
                    log.info("EA_VOL_WEIGHT: " + EA_VOL_WEIGHT);
                    EA_OCC_WEIGHT = Float.parseFloat(pro.getProperty("EA_OCC_WEIGHT"));
                    log.info("EA_OCC_WEIGHT: " + EA_OCC_WEIGHT);
                    SEND_EA_FUSED_SPEED_INTERVAL = Integer.parseInt(pro.getProperty("SEND_EA_FUSED_SPEED_INTERVAL"));
                    log.info("SEND_EA_FUSED_SPEED_INTERVAL: " + SEND_EA_FUSED_SPEED_INTERVAL);
                    PGS_INTERVAL = Integer.parseInt(pro.getProperty("PGS_INTERVAL"));
                    log.info("PGS_INTERVAL: " + PGS_INTERVAL);

                    EA_DISSEM_TT_INTERVAL = Integer.parseInt(pro.getProperty("EA_DISSEM_TT_INTERVAL"));
                    log.info("EA_DISSEM_TT_INTERVAL: " + EA_DISSEM_TT_INTERVAL);
                    EA_NO_SPEED_LINK_NUM = Integer.parseInt(pro.getProperty("EA_NO_SPEED_LINK_NUM"));
                    log.info("EA_NO_SPEED_LINK_NUM: " + EA_NO_SPEED_LINK_NUM);
                    EA_TT_EXTRA_DELAY = Integer.parseInt(pro.getProperty("EA_TT_EXTRA_DELAY"));
                    log.info("EA_TT_EXTRA_DELAY: " + EA_TT_EXTRA_DELAY);
                    EA_FUSED_SPEED_TYPE = Integer.parseInt(pro.getProperty("EA_FUSED_SPEED_TYPE"));
                    log.info("EA_FUSED_SPEED_TYPE: " + EA_FUSED_SPEED_TYPE);
                    EA_TRAFFIC_DATA_INTERVAL = Integer.parseInt(pro.getProperty("EA_TRAFFIC_DATA_INTERVAL"));
                    log.info("EA_TRAFFIC_DATA_INTERVAL: " + EA_TRAFFIC_DATA_INTERVAL);
                    EA_MEASURE_TYPE_FUSION = Integer.parseInt(pro.getProperty("EA_MEASURE_TYPE_FUSION"));
                    log.info("EA_MEASURE_TYPE_FUSION: " + EA_MEASURE_TYPE_FUSION);
                    EA_TT_DATA_TYPE = Integer.parseInt(pro.getProperty("EA_TT_DATA_TYPE"));
                    log.info("EA_TT_DATA_TYPE: " + EA_TT_DATA_TYPE);
                    SEND_INCIDENT_TO_DISSEM = pro.getProperty("SEND_INCIDENT_TO_DISSEM");
                    log.info("SEND_INCIDENT_TO_DISSEM: " + SEND_INCIDENT_TO_DISSEM);
                    SEND_ALARM_TO_DISSEM = pro.getProperty("SEND_ALARM_TO_DISSEM");
                    log.info("SEND_ALARM_TO_DISSEM: " + SEND_ALARM_TO_DISSEM);
                    SEND_TRAFFICDATA_TO_DISSEM = pro.getProperty("SEND_TRAFFICDATA_TO_DISSEM");
                    log.info("SEND_TRAFFICDATA_TO_DISSEM: " + SEND_TRAFFICDATA_TO_DISSEM);
                    SEND_VMS_TO_DISSEM = pro.getProperty("SEND_VMS_TO_DISSEM");
                    log.info("SEND_VMS_TO_DISSEM: " + SEND_VMS_TO_DISSEM);

                    SEND_RO_TO_DISSEM = pro.getProperty("SEND_RO_TO_DISSEM");
                    log.info("SEND_RO_TO_DISSEM: " + SEND_RO_TO_DISSEM);
                    SEND_PGSINFO_TO_DISSEM = pro.getProperty("SEND_PGSINFO_TO_DISSEM");
                    log.info("SEND_PGSINFO_TO_DISSEM: " + SEND_PGSINFO_TO_DISSEM);
                    SEND_EA_TT_TO_DISSEM = pro.getProperty("SEND_EA_TT_TO_DISSEM");
                    log.info("SEND_EA_TT_TO_DISSEM: " + SEND_EA_TT_TO_DISSEM);
                    EMAS_BLOCKED = pro.getProperty("EMAS_BLOCKED");
                    log.info("EMAS_BLOCKED: " + EMAS_BLOCKED);
                    GLIDE_BLOCKED = pro.getProperty("GLIDE_BLOCKED");
                    log.info("GLIDE_BLOCKED: " + GLIDE_BLOCKED);
                    KPE_BLOCKED = pro.getProperty("KPE_BLOCKED");
                    log.info("KPE_BLOCKED: " + KPE_BLOCKED);
                    EA_BLOCKED = pro.getProperty("EA_BLOCKED");
                    log.info("EA_BLOCKED: " + EA_BLOCKED);

                    TCS_SPEED_WEIGHT = Float.parseFloat(pro.getProperty("TCS_SPEED_WEIGHT"));
                    log.info("TCS_SPEED_WEIGHT: " + TCS_SPEED_WEIGHT);
                    TCS_VOL_WEIGHT = Float.parseFloat(pro.getProperty("TCS_VOL_WEIGHT"));
                    log.info("TCS_VOL_WEIGHT: " + TCS_VOL_WEIGHT);
                    TCS_OCC_WEIGHT = Float.parseFloat(pro.getProperty("TCS_OCC_WEIGHT"));
                    log.info("TCS_OCC_WEIGHT: " + TCS_OCC_WEIGHT);
                    TCS_MEASURE_TYPE_FUSION = Integer.parseInt(pro.getProperty("TCS_MEASURE_TYPE_FUSION"));
                    log.info("TCS_MEASURE_TYPE_FUSION: " + TCS_MEASURE_TYPE_FUSION);

                    OIM_NAME = pro.getProperty("OIM_NAME");
                    TEM_NAME = pro.getProperty("TEM_NAME");
                    TIM_NAME = pro.getProperty("TIM_NAME");
                    STM_NAME = pro.getProperty("STM_NAME");
                    SIM_NAME = pro.getProperty("SIM_NAME");
                    Dissem_NAME = pro.getProperty("Dissem_NAME");
                    PPTY_FILE_PATH = pro.getProperty("PPTY_FILE_PATH");

                    TiHubIrSubTypeCanning.init(pro.getProperty("IR_SUB_TYPE_CANNING"));
                    TiHubIrSubTypeSkipLaneCanning.init(pro.getProperty("IR_SUB_TYPE_SKIP_LANE_CANNING"));

                    log.info("End reading properties file");

            } catch (final Exception e) {
                    log.error(e);
            } finally {
                    fis = null;
                    pro = null;
            }
    }

    synchronized public static String getPptyFilePath() {
            return PPTY_FILE_PATH;
    }

    synchronized public static String getOIMModuleName() {
            return OIM_NAME;
    }

    synchronized public static String getTEMModuleName() {
            return TEM_NAME;
    }

    synchronized public static String getTIMModuleName() {
            return TIM_NAME;
    }

    synchronized public static String getSTMModuleName() {
            return STM_NAME;
    }

    synchronized public static String getSIMModuleName() {
            return SIM_NAME;
    }

    synchronized public static String getDissemModuleName() {
            return Dissem_NAME;
    }

    synchronized public static String getSendIncidentToDissem() {
            return SEND_INCIDENT_TO_DISSEM;
    }

    synchronized public static String getSendAlarmToDissem() {
            return SEND_ALARM_TO_DISSEM;
    }

    synchronized public static String getSendTrafficDataToDissem() {
            return SEND_TRAFFICDATA_TO_DISSEM;
    }

    synchronized public static String getSendVMSMsgToDissem() {
            return SEND_VMS_TO_DISSEM;
    }

    synchronized public static String getSendROToDissem() {
            return SEND_RO_TO_DISSEM;
    }

    synchronized public static String getSendPGSInfoToDissem() {
            return SEND_PGSINFO_TO_DISSEM;
    }

    synchronized public static String getSendEaTravelTimeToDissem() {
            return SEND_EA_TT_TO_DISSEM;
    }

    synchronized public static String getEmasBlocked() {
            return EMAS_BLOCKED;
    }

    synchronized public static String getEaBlocked() {
            return EA_BLOCKED;
    }

    synchronized public static String getKpeBlocked() {
            return KPE_BLOCKED;
    }

    synchronized public static String getGlideBlocked() {
            return GLIDE_BLOCKED;
    }

    /** get Oracle operational database tns name */
    synchronized public static String getOracleOpeTNSName() {
            return ORACLE_OPE_TNS_NAME;
    }

    /** get Oracle historical database tns name */
    synchronized public static String getOracleHistTNSName() {
            return ORACLE_HIST_TNS_NAME;
    }

    /** get Oracle user name */
    synchronized public static String getOracleOpeUserName() {
            return ORACLE_OPE_USER_NAME;
    }

    /** get Oracle password */
    synchronized public static String getOracleOpePassword() {
            return ORACLE_OPE_PASSWORD;
    }

    /** get Oracle user name */
    synchronized public static String getOracleHistUserName() {
            return ORACLE_HIST_USER_NAME;
    }

    /** get Oracle password */
    synchronized public static String getOracleHistPassword() {
            return ORACLE_HIST_PASSWORD;
    }

    /** get the maximum number of i-transport operational connection */
    public static int getMaxOpePool() {
            return ORACLE_MAX_OPE_POOL;
    }

    /** get the maximum number of i-transport historical connection */
    public static int getMaxHistPool() {
            return ORACLE_MAX_HIST_POOL;
    }

    /** get the naming service IP address */
    public static String getNameServerAddress() {
            return NameServerAddress;
    }

    /** get the naming service port number */
    public static String getNameServerPort() {
            return NameServerPort;
    }

    /** get the Borland license directory */
    public static String getBorlandLicenseDir() {
            return BorlandEnterpriseLicenseDir;
    }

    /** get TI-HUB CORBA service name for OI Engine */
    synchronized public static String getOIEDEMNamingService() {
            return OIE_DEM_NAMING_SERVICE_NAME;
    }

    /** get TI-HUB CORBA service name for Sysadm */
    synchronized public static String getSYSDEMNamingService() {
            return SYS_DEM_NAMING_SERVICE_NAME;
    }

    /** get TI-HUB CORBA service name for Traffic Expert module */
    synchronized public static String getTEMDEMNamingService() {
            return TEM_DEM_NAMING_SERVICE_NAME;
    }

    /** get OI Engine CORBA service name for TI-Hub */
    synchronized public static String getDEMOIENamingService() {
            return DEM_OIE_NAMING_SERVICE_NAME;
    }

    /** get Web server CORBA service name */
    synchronized public static String getWebIORName(final int i) {
            return IOR_NAME_WEB[i];
    }

    /** get Dissemination server CORBA service name */
    synchronized public static String getDISSIORName() {
            return IOR_NAME_DISS;
    }

    /** get Traffic Expert module CORBA service name for TI-Hub */
    synchronized public static String getDEMTEMNamingService() {
            return DEM_TEM_NAMING_SERVICE_NAME;
    }

    /** get Simulation module CORBA service name for TI-Hub */
    synchronized public static String getDEMSIMNamingService() {
            return DEM_SIM_NAMING_SERVICE_NAME;
    }

    /** get the number of web servers */
    synchronized public static int getNoWebServer() {
            return NO_WEB_SERVER;
    }

    /** get data fusion period in minutes */
    public static int getDataFusionPeriod() {
            return DATA_FUSION_PERIOD;
    }

    /** get traffic data dissemination interval in minutes */
    public static int getDataDisseminateInterval() {
            return TRAFFIC_DATA_INTERVAL;
    }

    /** get traffic fused data store interval in minutes for historical DB */
    synchronized public static int getFusedDataStoreInterval() {
            return FUSED_DATA_STORE_INTERVAL;
    }

    /** get traffic fused data store interval in minutes for operational DB */
    synchronized public static int getFusedDataCurrStoreInterval() {
            return FUSED_DATA_CURR_STORE_INTERVAL;
    }

    /** get EMAS traffic data store interval in minutes */
    synchronized public static int getEMASDataStoreInterval() {
            return EMAS_DATA_STORE_INTERVAL;
    }

    /** get the inference module dissemination in minutes */
    synchronized public static int getTEMDataInterval() {
            return TEM_DATA_INTERVAL;
    }

    /**
     * modified by Wang Dongyun on 20050114 get the travel time interval in minutes
     */
    synchronized public static int getTTInterval() {
            return TRAVEL_TIME_INTERVAL;
    }

    /**
     * modified by Wang Dongyun on 20050117 get the maximum travel time interval in minutes
     */
    synchronized public static int getTTRange() {
            return TRAVEL_TIME_RANGE;
    }

    /**
     * modified by Wang Dongyun on 20050131 get the maximum travel time interval in minutes
     */
    synchronized public static String getTTConfigFileName() {
            return TT_ENT_EXT_FILE_NAME;
    }

    /**
     * modified by Wang Dongyun on 20050118 get the interval of sending data to KPE
     */
    synchronized public static int getKPEDataInterval() {
            return SEND_KPE_INTERVAL;
    }

    /**
     * modified by Wang Dongyun on 20050117 get the travel time delay in milli-seconds
     */
    synchronized public static int getTTDelay() {
            return TRAVEL_TIME_DELAY * 1000;
    }

    /**
     * modified by Wang Dongyun on 20050117 get the travel time delay in milli-seconds
     */
    synchronized public static int getKPENoSpeedLinkNum() {
            return KPE_NO_SPEED_LINK_NUM;
    }

    /**
     * modified by Wang Dongyun on 20050901 get the travel time delay in milli-seconds
     */
    synchronized public static int getMappingUpdateCheckTime() {
            return MAPPING_UPDATE_CHECK_TIME;
    }

    /** get incident, alert and VMS message dissemination interval in minutes */
    synchronized public static int getIncidentPeriod() {
            return INCIDENT_PERIOD;
    }

    /** get traffic data life span in minutes */
    public static int getTrafficDataLifeSpan() {
            return TRAFFIC_DATA_LIFE_SPAN;
    }

    /** get estimated traffic data alpha parameter */
    synchronized public static float getEstDataParameter() {
            return EST_DATA_PARAMETER;
    }

    /** get estimated traffic data update period in minutes */
    synchronized public static int getEstDataUpdatePeriod() {
            return EST_DATA_UPDATE_PERIOD;
    }

    /** get ERP speed weight */
    synchronized public static float getErpSpeedWeight() {
            return ERP_SPEED_WEIGHT;
    }

    /** get ERP volume weight */
    synchronized public static float getErpVolWeight() {
            return ERP_VOL_WEIGHT;
    }

    /** get ERP occupancy weight */
    synchronized public static float getErpOccWeight() {
            return ERP_OCC_WEIGHT;
    }

    /** get EMAS speed weight */
    synchronized public static float getEmasSpeedWeight() {
            return EMAS_SPEED_WEIGHT;
    }

    /** get EMAS volume weight */
    synchronized public static float getEmasVolWeight() {
            return EMAS_VOL_WEIGHT;
    }

    /** get EMAS occupancy weight */
    synchronized public static float getEmasOccWeight() {
            return EMAS_OCC_WEIGHT;
    }

    /** get Short Tunnel speed weight */
    synchronized public static float getSTSpeedWeight() {
            return ST_SPEED_WEIGHT;
    }

    /** get Short Tunnel volume weight */
    synchronized public static float getSTVolWeight() {
            return ST_VOL_WEIGHT;
    }

    /** get Short Tunnel occupancy weight */
    synchronized public static float getSTOccWeight() {
            return ST_OCC_WEIGHT;
    }

    /** get JEYE speed weight */
    synchronized public static float getJeyeSpeedWeight() {
            return JEYE_SPEED_WEIGHT;
    }

    /** get JEYE volume weight */
    synchronized public static float getJeyeVolWeight() {
            return JEYE_VOL_WEIGHT;
    }

    /** get JEYE occupancy weight */
    synchronized public static float getJeyeOccWeight() {
            return JEYE_OCC_WEIGHT;
    }

    /** get TrafficScan speed weight */
    synchronized public static float getTrafficScanSpeedWeight() {
            return TRAFFICSCAN_SPEED_WEIGHT;
    }

    /** get GLIDE volume weight */
    synchronized public static float getGlideVolWeight() {
            return GLIDE_VOL_WEIGHT;
    }

    // modified by Wang Dongyun on 20050118 for KPE
    /** get KPE speed weight */
    synchronized public static float getKPESpeedWeight() {
            return KPE_SPEED_WEIGHT;
    }

    /** get KPE vol weight */
    synchronized public static float getKPEVolWeight() {
            return KPE_VOL_WEIGHT;
    }

    /** get KPE occ weight */
    synchronized public static float getKPEOccWeight() {
            return KPE_OCC_WEIGHT;
    }

    //

    /** get speed valid range */
    synchronized public static int getSpeedRange() {
            return SPEED_VALID_RANGE;
    }

    /** get volume valid range */
    synchronized public static int getVolRange() {
            return VOL_VALID_RANGE;
    }

    /** get occupancy valid range */
    synchronized public static int getOccRange() {
            return OCC_VALID_RANGE;
    }

    /** get socket server name */
    synchronized public static String getSocketServerName() {
            return SOCKET_SERVER_NAME;
    }

    /** get socket server point */
    synchronized public static int getSocketSreverPort() {
            return SOCKET_SERVER_PORT;
    }

    /** get socket client sleep time */
    synchronized public static long getSocketClientSleepTime() {
            return SOCKET_CLIENT_SLEEP_TIME * 60000;
    }

    synchronized public static boolean getEstiamteThreadRunning() {
            return ESTIMATE_THREAD_RUNNING;
    }

    /** get the delay the timer should wait, in milliseconds */
    public static int getDelay(final int base) {
            int min;
            long wait_milli_sec, currTime;

            // get the data fusion period in minutes
            Calendar cal = Calendar.getInstance();
            min = cal.get(Calendar.MINUTE);

            if ((min % base) == 0) {
                    cal.set(Calendar.MINUTE, (min + base));
                    cal.set(Calendar.SECOND, 0);
                    cal.set(Calendar.MILLISECOND, 0);
                    currTime = Calendar.getInstance().getTime().getTime();
                    wait_milli_sec = cal.getTime().getTime() - currTime;
            } else {
                    min = min + base - (min % base);
                    cal.set(Calendar.MINUTE, min);
                    cal.set(Calendar.SECOND, 0);
                    cal.set(Calendar.MILLISECOND, 0);
                    currTime = Calendar.getInstance().getTime().getTime();
                    wait_milli_sec = cal.getTime().getTime() - currTime;
            }
            cal = null;
            return (int) wait_milli_sec;
    }

    /** get the delay the timer should wait, in milliseconds when the time is in zero seconds */
    public static long getRelativeDelay(final int base) {
            int min;

            // get the data fusion period in minutes
            final Calendar cal = Calendar.getInstance();
            min = cal.get(Calendar.MINUTE);

            if ((min % base) == 0) {
                    // cal.set(Calendar.MINUTE,min+base);
                    cal.add(Calendar.MINUTE, base);
                    cal.set(Calendar.SECOND, 0);
                    cal.set(Calendar.MILLISECOND, 30);
            } else {
                    // cal.set(Calendar.MINUTE,min+(base-(min%base)));
                    cal.add(Calendar.MINUTE, (base - (min % base)));
                    cal.set(Calendar.SECOND, 0);
                    cal.set(Calendar.MILLISECOND, 30);
            }

            return (cal.getTime().getTime());
    }

    /** get the ping interval */
    synchronized public static int getPingInterval() {
            return PING_INTERVAL;
    }

    synchronized public static boolean getKPEIRVMSDisplay() {
            return KPE_IR_VMS_DISPLAY;
    }

    // modified by Wang Dongyun on 20081015 for IR blockage
    synchronized public static String getIRBlockage() {
            return IR_BLOCKED;
    }

    // end modify

    // ST 06/08/2010: added for RP 147 - send fused data to EA
    synchronized public static int getSendEaFusedDataInterval() {
            return SEND_EA_FUSED_SPEED_INTERVAL;
    }

    /** get EA speed weight */
    synchronized public static float getEaSpeedWeight() {
            return EA_SPEED_WEIGHT;
    }

    /** get EA volume weight */
    synchronized public static float getEaVolWeight() {
            return EA_VOL_WEIGHT;
    }

    /** get EA occupancy weight */
    synchronized public static float getEaOccWeight() {
            return EA_OCC_WEIGHT;
    }

    /** get the PGS-CMS interval */
    synchronized public static int getPgsInterval() {
            return PGS_INTERVAL;
    }

    /** get the EA travel time to dissem interval */
    synchronized public static int getEaTravelTimeInterval() {
            return EA_DISSEM_TT_INTERVAL;
    }

    /** get the maximum number of links without speed */
    synchronized public static int getEaNoSpeedLinkNum() {
            return EA_NO_SPEED_LINK_NUM;
    }

    synchronized public static int getEaTravelTimeExtraDelay() {
            return EA_TT_EXTRA_DELAY;
    }

    synchronized public static int getEaFusedSpeedType() {
            return EA_FUSED_SPEED_TYPE;
    }

    /** get ea traffic data dissemination interval in minutes */
    public static int getEaDataDisseminateInterval() {
            return EA_TRAFFIC_DATA_INTERVAL;
    }

    /** get the measure type to use for fusion */
    public static int getEaMeasureTypeForFusion() {
            return EA_MEASURE_TYPE_FUSION;
    }

    /** get the TT measure type */
    public static int getEaTTDataType() {
            return EA_TT_DATA_TYPE;
    }

    // end add

    /** get TCS speed weight */
    synchronized public static float getTcsSpeedWeight() {
            return TCS_SPEED_WEIGHT;
    }

    /** get TCS volume weight */
    synchronized public static float getTcsVolWeight() {
            return TCS_VOL_WEIGHT;
    }

    /** get TCS occupancy weight */
    synchronized public static float getTcsOccWeight() {
            return TCS_OCC_WEIGHT;
    }

    /** get the TCS measure type to use for fusion */
    public static int getTcsMeasureTypeForFusion() {
            return TCS_MEASURE_TYPE_FUSION;
    }	
}
