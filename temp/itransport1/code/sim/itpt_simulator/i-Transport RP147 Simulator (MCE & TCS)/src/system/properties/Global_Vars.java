/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.properties;



import ITransportKPE.ITransport_KPE_Interface;
import itransportEA.EA_itransport_Interface;
import itransportEA.RemoteCtrlData;
import itransportITPMS.ITPMS_itransport_Interface;
import java.io.File;
import java.io.PipedInputStream;
import java.util.Random;

public class Global_Vars {
    
    public static boolean TCS_ERROR_DETECTED = false;
    
    public static boolean RUN_DISSEM = false;
    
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
    
    public static long ST_IT_CLIENT_SESSION_ID;
    public static long IT_ST_CLIENT_SESSION_ID;
    
    public static long KPE_MCE_IT_CLIENT_SESSION_ID;
    public static long IT_KPE_MCE_CLIENT_SESSION_ID;
    
    /* TERMINATED CHECKING VARIABLE */
    public static boolean EA_ITPT_CLIENT_TERMINATED = false;
    public static boolean ITPT_EA_CLIENT_TERMINATED = false;
    
    public static boolean ST_ITPT_CLIENT_TERMINATED = false;
    public static boolean ITPT_ST_CLIENT_TERMINATED = false;
    
    public static boolean KPE_MCE_ITPT_CLIENT_TERMINATED = false;
    public static boolean ITPT_KPE_MCE_CLIENT_TERMINATED = false;
    
    
    public static EA_itransport_Interface OBJ_EA_INTERFACE = null;
    public static ITPMS_itransport_Interface OBJ_ST_INTERFACE = null;
    public static ITransport_KPE_Interface OBJ_KPE_MCE_INTERFACE = null;
    
    
    /* EA Remote Control ID's */
            
    public static String EA_REMOTE_EQUIPMENT_ID = null;
    public static String EA_REMOTE_EQUIPMENT_TYPE = null;
    
    public static String EA_REMOTE_EXEC_ID_DIMLVL = null;
    public static String EA_REMOTE_EXEC_ID_VMSMSG = null;

    public static String EA_REMOTE_COMM_ID_DIMLVL = null;
    public static String EA_REMOTE_COMM_ID_VMSMSG = null;
    
    public static RemoteCtrlData EA_REMOTE_DATA_DIMLVL = null;
    public static RemoteCtrlData EA_REMOTE_DATA_VMSMSG = null;
    
    
    public static String ALERT_ID = "EA_DET_5160012";
    public static File ALERT_SNAPSHOT_FILE = null;
    
        
    public static int KPE_MCE_INCIDENT_ID = 0;
    public static int KPE_MCE_ITPT_INCIDENT_ID = 0;
    public static boolean KPE_MCE_ITPT_ACTION_TAKEN = false;
    
    
}
