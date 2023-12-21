/**
 * 
 */
package system.common;

import itransportEA.*;
import java.util.Date;

/**
 * @author harvy.torres
 *
 */
public class Globals {

	/* Checks the ORB object is intialize */
	public static boolean ORB_INIT = false;
	
	/* Checks the Server object is intialize */
	public static boolean SERVER_INIT = false;
	 
	/* Checks the Client object is intialize */
	public static boolean CLIENT_INIT = false;
	  
	/* Checks the Client's Authentication */
	public static boolean CLIENT_AUTHENTICATED = false;
	
	/* Checks the Server's Authentication */
	public static boolean SERVER_AUTHENTICATED = false;
	
	/* Set state for the disable connectivity */
	public static final boolean DISABLE_CONNECTION = false;
	
	/* Set state for shutdown */
	public static final boolean ENABLE_SHUTDOWN = false;
	
	/* Increments the state for the Initialize Items */
	public static int INCREMENT_STATE = 0;
	
	/* Initialize the Properties Variable */
	public static java.util.Properties APP_PROPS = null;
	
	/* Initialize the File Properties for the Simulator */
	public static String FILE_PROPS = null;
	
	/* Initialize the File Properties for the Log4J */
	public static String LOG4J_PROPS = null; 
	
	/* Global values for the Success and Failure State */
	public final static int SUCCESS = 0;
	public final static int FAILURE = -1;
	
	/* XML File Location */
	public static String XML_DIR = null;
	public static String XML_CONFIG = null;
	
	/* Client and Server checking global variables */
	public static boolean IS_ENABLE_CLIENT = true;
	public static boolean IS_ENABLE_SERVER = true;
	  
	/* Session ID's */
	public static int CLIENT_SESSION_ID = 0;
	public static int SERVER_SESSION_ID = 0;
	  
	/* Timer Configurations */
	public static int RESET = 1;
	public static int TIMER_ONE = 1;
	public static int TIMER_TWO = 1;
	public static int TIMER_THREE = 1;
	public static final int TIMER_THIRTHY = 30;
	public static final int TIMER_ONE_MIN = 60;
	public static final int TIMER_FIVE_MIN = 300;
	public static final int TIMER_TEN_SEC = 10;

	/* Equipment Status Data */
	public static itransportEA.EquipStatusData[] EQUIP_STATUS_DATA = null; 
	
	/* Remote Control Response Data */
	public static String EXECUTION_ID = "iwh_"+(new Date().getTime());
	public static String COMMAND_ID = "iwh"+(new Date().getTime());
	public static int EXECUTION_RESULTS = 0;

	public static int PPID = 0;
	
	
	/* VMS Message Data Global Variable */
	public static VMSMsgData VMS_MSG_DATA = null;
	
	/* Alert ID Global Variables */
	public static String ALERT_ID = "EA_DET_5160012";

	public static String REMOTE_EXEC_ID_DIMLVL = null;
	public static String REMOTE_EXEC_ID_VMSMSG = null;
	
	public static String REMOTE_COMM_ID_DIMLVL = null;
	public static String REMOTE_COMM_ID_VMSMSG = null;
	
	public static RemoteCtrlData REMOTE_DATA_DIMLVL = null;
	public static RemoteCtrlData REMOTE_DATA_VMSMSG = null;
	
	public static boolean ENABLE_REMOTE_RESPONSE_DIMLVL = false;
	public static boolean ENABLE_REMOTE_RESPONSE_VMSMSG = false;
	
	public static boolean ENABLE_PGSPASTCARPARK_DATA = false;
	
	public static boolean ENABLE_DATABASE_CONNECTION = false;
}
