package itransport.oim.intf.kpe.util;

import itransport.oim.intf.kpe.link.ITKPELink;
import itransport.oim.intf.kpe.link.ITOILink;
import itransport.oim.intf.kpe.link.KPEITLink;
import itransport.oim.intf.kpe.link.OIITLink;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 * 
 *          Modified by Yang xiaobo at December 2005 Modified by Yang xiaobo at January 2006
 */

public final class Constant {
    private Constant() {
    }
    
    // orb class associated values
    public final static String ORB_CLASS_KEY = "org.omg.CORBA.ORBClass";
    public final static String ORB_SINGLETON_CLASS_KEY = "org.omg.CORBA.ORBSingletonClass";
    public final static String ORB_CLASS_VALUE = "com.inprise.vbroker.orb.ORB";
    public final static String ORB_SINGLETON_CLASS_VALUE = "com.inprise.vbroker.orb.ORBSingleton";
    public final static String ORB_INIT_REF = "ORBInitRef";
    public final static String INITIAL_REFERENCE = "NameService";
    public final static String VBRLKER_AGENT_ENABLELOCATOR = "vbroker.agent.enableLocator";
    
    // public final static String HOST_ADDRESS = "vbroker.se.iiop_tp.scm.iiop_tp.host";
    
    // public final static String HOST_ADDRESS = "vbroker.se.iiop_tp.proxyHost";
    public final static String HOST_ADDRESS = "vbroker.se.iiop_tp.host";
    public final static String LISTENER_PORT = "vbroker.se.iiop_tp.scm.iiop_tp.listener.port";
    
    // Domain Name
    public final static String LOG_DOMAIN_NAME = "ITRANSPORT-KPE INTERFACE";
    
    // Security Message JCU
    public final static byte[] JCU_SALT = { (byte) 0xd4, (byte) 0xa3, (byte) 0xff, (byte) 0x9e, (byte) 0x12,
            (byte) 0xc7, (byte) 0xd0, (byte) 0x84 };
    public final static String JCU_IDENTIFIER = "iTransport";
    public final static int JCU_ITERATION_COUNT = 20;
    
    // link class name
    public final static String IT_KPE_LINK = ITKPELink.class.getName();
    public final static String IT_OI_LINK = ITOILink.class.getName();
    public final static String KPE_IT_LINK = KPEITLink.class.getName();
    public final static String OI_IT_LINK = OIITLink.class.getName();
    
    // direction of method call
    public final static String IT_OI_DIRECTION = "INTERFACE->OIE : ";
    public final static String IT_KPE_DIRECTION = "INTERFACE->KPE : ";
    public final static String OI_IT_DIRECTION = "OIE->INTERFACE : ";
    public final static String KPE_IT_DIRECTION = "KPE->INTERFACE : ";
    
    // JDBC type
    public final static String JDBC_THIN = "THIN";
    public final static String JDBC_OCI = "OCI";
    
    // database key
    public final static String DB_GIS_KEY = "gis";
    public final static String DB_OPERATION_KEY = "operation";
    public final static String DB_HISTORY_KEY = "history";
    
    // return result : 0 for success, 1 for failure
    public final static short SUCCESS = 0;
    public final static short FAILURE = 1;
    
    // OIE return -1 for failure, need to be convet
    public final static short OIE_FAILURE = -1;
    
    // int boolean mapping : 1 for true, 0 for false
    public final static short TRUE_VALUE = 1;
    public final static short FALSE_VALUE = 0;
    
    // formular items format
    public final static String FORMULAR_R = "R";
    public final static String FORMULAR_L = "L";
    public final static String FORMULAR_K = "K";
    public final static String FORMULAR_REF_SEPERATOR = "-";
    
    // default value
    public final static short TRAFFICDATA_NO_SPEED = 999;
    public final static float TRAFFICDATA_NO_OCCUPANCY = 9999;
    public final static short TRAFFICDATA_NO_VOLUME = 9999;
    public final static float TRAFFICDATA_NO_HEADWAY = 999;
    public final static short TRAVELTIME_DEFAULT = -1;
    
    // ir type
    public static final int ACCIDENT = 0;
    public static final int ROAD_WORK = 1;
    public static final int VEH_BREAKDOWN = 3;
    public static final int WEATHER = 4;
    public static final int OBSTACLE = 5;
    public static final int ROAD_BLOCK = 7;
    public static final int SLOW_TRAFFIC = 8;
    public static final int MISCELLANEOUS = 9;
    public static final int DIVERSION = 11;
    public static final int UNATTENDED_VEH = 14;
    // ******** KPE IR TYPE ************
    public static final int FIRE = 15;
    public static final int PLANT_FAILURE = 16;
    public static final int REVERSE_FLOW = 17;
    // ***********************************
    
    // carriageway type
    public static final int MAIN_CARRIAGEWAY = 0;
    
    public static final String KPE_ROAD_NAME = "KPE";
    
    // Electronic Sign Board type
    public static final int KPE_LUS = 0;
    public static final int KPE_TID = 1;
    public static final int KPE_AVMS = 2;
    public static final int KPE_EVMS = 3;
    public static final int KPE_TVMS = 4;
    public static final int KPE_TLED = 5;
    public static final int KPE_TFS = 6;
    public static final int KPE_VSL = 7;
    public static final int KPE_BARRIER = 8;
    public static final int KPE_CCTC = 9;
    public static final int MCE_TIDM = 10; // MCE
    public static final int MCE_EVMM = 11; // MCE
    public static final int MCE_MVMS = 12; // MCE
    public static final int MCE_AVMM = 13; // MCE
    public static final int MCE_LUSA = 14; // MCE
    public static final int MCE_LUSM = 15; // MCE
    public static final int MCE_BARRIER = 16; // MCE
    public static final int MCE_TFSM = 17; // MCE
    public static final int MCE_VSLM = 18; // MCE
    public static final int MCE_VSLR = 19; // MCE
    public static final int KPE_TCLS = 20; // KPE
    public static final int MCE_TCLM = 21; // MCE
    public static final int INVALID_TYPE = -1;
    
    // KPE-related GIS_XXX table equipment id prefix
    public static final String LUS_PREFIX = "LUS";
    public static final String TID_PREFIX = "TID";
    public static final String AVMS_PREFIX = "AVMS";
    public static final String EVMS_PREFIX = "EVMS";
    public static final String TVMS_PREFIX = "VMS";
    public static final String TLED_PREFIX = "TLED";
    public static final String TFS_PREFIX = "TFS";
    public static final String VSL_PREFIX = "VSL";
    public static final String CCTC_PREFIX = "CCTC";
    public static final String BARRIER_PREFIX = "BAR";
    
    // MCE-related GIX_XXX table equipment id prefix
    public static final String TCLS_PREFIX = "TCLS";
    public static final String TCLM_PREFIX = "TCLM";
    public static final String VSLM_PREFIX = "VSLM";
    public static final String VSLR_PREFIX = "VSLR";
    public static final String TFSM_PREFIX = "TFSM";
    public static final String BARRIER_MCE_PREFIX = "BARR";
    public static final String LUSA_PREFIX = "LUSA";
    public static final String LUSM_PREFIX = "LUSM";
    public static final String TIDM_PREFIX = "TIDM";
    public static final String EVMM_PREFIX = "EVMM";
    public static final String MVMS_PREFIX = "MVMS";
    public static final String AVMM_PREFIX = "AVMM";
    
    public static final String EQUIP_ID_SEPERATOR = "_";
    
    // Mapping Table Column Name
    public static final String MAPPING_TABLE_NAME = "KPE_EQUIP_MAPPING";
    
    // PeriodTask key
    public static final int TRAVEL_TIME_PERIOD_TASK = 0;
    public static final int LINK_MONITOR_PERIOD_TASK = 1;
    public static final int NAMING_SERVICE_PERIOD_TASK = 2;
    public static final int MAPPING_UPDATE_PERIOD_TASK = 3;
    public static final int TIMEOUT_PERIOD_TASK = 5;
    public static final int TRAFFIC_DATA_PERIOD_TASK = 4; // traffic data
    
    // milliseconds
    public final static long SECOND_MILLISECONDS = 1000L;
    public final static long MINUTE_MILLISECONDS = 60 * SECOND_MILLISECONDS;
    public final static long HOUR_MILLISECONDS = 60 * MINUTE_MILLISECONDS;
    public final static long DAY_MILLISECONDS = 24 * HOUR_MILLISECONDS;
    
    // equipment type
    public final static int EQUIPMENT_ID = 0;
    public final static int CAMERA_ID = 1;
    public final static int BARRIERS_ID = 2;
    
    // attribute type
    public final static String ATTRIBUTE_TYPE_DISPLAY = "dis";
    public final static String ATTRIBUTE_TYPE_STATUS = "sta";
    
    // multiple sending times
    public final static int MULTIPLE_SENDING_TIMES = 3;
    
    // cannot find cause in database
    public final static int NOT_FOUND_CAUSE = -1;
    
    // Electronic Sign Board Graphic Page and Text Page
    public static final int GraphicMaxPages = 10;
    public static final int TextMaxPages = 10;
    
}