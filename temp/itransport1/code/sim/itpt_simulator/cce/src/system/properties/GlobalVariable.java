/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.properties;



import ITransportKPE.ITransport_KPE_Interface;
import com.simulator.api.CorbaSessions;
import itransport.oim.oie.corba.GLIDE_OIE;
import itransport.oim.oie.corba.IW_OIE_Interface;
import itransportEA.EA_itransport_Interface;
import itransportEA.IncidentData;
import itransportEA.PredefPlanData;
import itransportEA.RemoteCtrlData;
import itransportEA.TravelTimeData;
import itransportEA.VMSMsgData;
import itransportITPMS.ITPMS_itransport_Interface;
import java.io.File;
import java.io.PipedInputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;


public class GlobalVariable {
    
    public static CorbaSessions APP_SESSION = null;
    
    public static Connection ORA_CONN = null;

    public static Connection MYSQL_CONN = null;
    
    /* Initialize the Properties Variable */
    public static java.util.Properties OBJ_PROPS = null;
    
    public static SystemProperties APP_PROPS = null;
    
    public static String APP_UI_VERSION = "V3.0.0";

    /* Checks for EMAS Interface Program */
    public static boolean IS_EMAS_SYSTEM_NEW = false;

    public static boolean TCS_INITIALIZED = false;

    public static boolean TCS_ERROR_DETECTED = false;

    public static boolean RUN_DISSEM = false;

    public static String EMAS_REMOTE_VMS_MSG = "";

    public static String getIncidentRecordID = "";
    public static String getIncidentRecordIPID = "";

    public static Random RANDOM = new Random();

    public static int SUCCESS = 0;
    public static int FAILURE = 1;

    public static boolean QUIT = false;

    public static String DLG_CMB_DATA = null;

    public final static PipedInputStream PIPE_INPUT = new PipedInputStream();

    public static int CTRL_MODE = 4;

    public static String CONFIG_PARAM_NAME = null;
    public static String CONFIG_PARAM_VALUE = null;

    public static String SELECT_FROM_DUAL = "SELECT * FROM DUAL";
    public static String MULTIPLE_START_INSERT = "INSERT ALL ";

    public static boolean STATUSEA = false;
    public static boolean STATUSST = false;
    public static boolean STATUSKPE_MCE = false;

    public static String[] GETARGS = null;

    /* PING */
    public static int EA_IT_PING = 1;
    public static int IT_EA_PING = 1;

    public static int ST_IT_PING = 1;
    public static int IT_ST_PING = 1;

    public static int KPE_MCE_IT_PING = 1;
    public static int IT_KPE_MCE_PING = 1;

    /* SESSION ID'S */
    public static long EA_IT_CLIENT_SESSION_ID;
    public static long IT_EA_CLIENT_SESSION_ID;

    public static long EA2_IT_CLIENT_SESSION_ID;
    public static long IT_EA2_CLIENT_SESSION_ID;

    public static long ST_IT_CLIENT_SESSION_ID;
    public static long IT_ST_CLIENT_SESSION_ID;

    public static long KPE_MCE_IT_CLIENT_SESSION_ID;
    public static long IT_KPE_MCE_CLIENT_SESSION_ID;

    /* TERMINATED CHECKING VARIABLE */
    public static boolean Ea_Itpt_CLIENT_TERMINATED = false;
    public static boolean ITPT_EA_CLIENT_TERMINATED = false;

    public static boolean ST_ITPT_CLIENT_TERMINATED = false;
    public static boolean ITPT_ST_CLIENT_TERMINATED = false;

    public static boolean KPE_MCE_ITPT_CLIENT_TERMINATED = false;
    public static boolean ITPT_KPE_MCE_CLIENT_TERMINATED = false;


    public static EA_itransport_Interface OBJ_EA_INTERFACE = null;
    public static ITPMS_itransport_Interface OBJ_ST_INTERFACE = null;
    public static ITransport_KPE_Interface OBJ_KPE_MCE_INTERFACE = null;
    public static GLIDE_OIE OBJ_GLIDE_INTERFACE = null;
    public static IW_OIE_Interface OBJ_OIE_INTERFACE = null;

    public static long EA_TRAFFIC_MEASURE_START = 0;
    
    public static long EA_TRAFFIC_MEASURE_END = 0;
    
    
    /* EA Remote Control ID's */

    public static String EA_REMOTE_EQUIPMENT_ID = null;
    public static String EA_REMOTE_EQUIPMENT_TYPE = null;

    public static String EA_REMOTE_EXEC_ID_DIMLVL = null;
    public static String EA_REMOTE_EXEC_ID_VMSMSG = null;

    public static String EA_REMOTE_COMM_ID_DIMLVL = null;
    public static String EA_REMOTE_COMM_ID_VMSMSG = null;

    public static RemoteCtrlData EA_REMOTE_DATA_DIMLVL = null;
    public static RemoteCtrlData EA_REMOTE_DATA_VMSMSG = null;

    /*EA System Settings*/
    public static HashMap<String,String> SYSTEM_SETTINGS = new HashMap<String,String>();

    /*String to send message*/
    public static HashMap<String,String> BROADCAST_MESSAGE = new HashMap<String,String>();

    /* Global EA Data */
    public static HashMap<String,String> EA_SYSTEM_DATA;

    /*List of all EA Incident Records*/
    public static IncidentData[] IR_SET_LISTS = null;
    public static IncidentData[] IR_SET_LISTS_EA2 = null;

    /*List of all Predefined Plans for EA*/
    public static List<PredefPlanData> PP_ARRAY_LIST = new LinkedList<PredefPlanData>();
    public static PredefPlanData[] PP_SET_LISTS = null;

    /*List of all VMS Message Data*/
    public static VMSMsgData[] VMS_SET_LISTS = null;
    public static VMSMsgData[] VMS_SET_LISTS_EA2 = null;

    /*List of all VMS Message Data*/
    public static TravelTimeData[] TRAVEL_TIME_SET_LISTS = null;
    public static TravelTimeData[] TRAVEL_TIME_SET_LISTS_EA2 = null;


    public static String ALERT_ID = "EA_DET_5160012";
    public static File ALERT_SNAPSHOT_FILE = null;


    public static int KPE_MCE_INCIDENT_ID = 0;
    public static int KPE_MCE_ITPT_INCIDENT_ID = 0;
    public static boolean KPE_MCE_ITPT_ACTION_TAKEN = false;


}
