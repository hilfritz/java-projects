package system.globals;

import java.io.*;
import java.util.*;

import javax.swing.*;
import java.sql.Connection;
import java.awt.event.ActionListener;

import org.omg.CORBA.portable.IDLEntity;

import itransportITPMS.ITPMS_itransport_Interface;
import itransportITPMS.IncidentData;
import itransportITPMS.PredefPlanData;
import itransportITPMS.RemoteCtrlData;
import itransportITPMS.VMSMsgData;

public class Globals {

	/* Initialize the Hash Map */
	public static HashMap<String, String> STRING_MAP_FIELDS = new HashMap<String, String>();
	
	public static HashMap<String, Boolean> BOOLEAN_MAP_FIELDS = new HashMap<String, Boolean>();
	
	public static HashMap<String, String[]> MAP_DATA_FIELDS = new HashMap<String, String[]>();
	
	public static HashMap<String, IDLEntity> MAP_STRUCTURE_FIELDS = new HashMap<String, IDLEntity>();
	
	public static boolean QUIT;
	
	public static int REMOTE_CTRL_STEP_NUM = 0;
	
	public static RemoteCtrlData[] REMOTE_CTRL_DATA;
	
	/* Initialize the String for the Arguments */
	public static String[] ARGS;
	
	/* Global variable for the Selected Text from the List Tree */
	public static IDLEntity IDL_ENTITY = null;
	
	/* Initialize the File Properties for the Simulator */
	public static String FILE_PROPS = null;
	
	/* Initialize the File Properties for the Log4J */
	public static String LOG4J_PROPS = null; 
	
	/* Get all the Strings in one list */
	public static List<String> LST_STRINGS = new ArrayList<String>();
	
	/* Initialize the Properties Variable */
	public static java.util.Properties APP_PROPS = null;
	
	public static boolean EXCEPTION_LOGS = true;
	
	public static boolean SHOW_DATA_STRUCT = false;
	
	public static boolean IS_TERMINATE_CLIENT = false;
	
	public static boolean IS_CLIENT_PING_DEAD = false;
	
	/* Initialize set value for the database connection */
	public static boolean ENABLE_DATABASE_CONNECTION = false;
	
	/* Global Variable for Client Session ID */
	public static long  CLIENT_SESSION_ID;
	
	/* Global Variable for Server Session ID */
	public static long  SERVER_SESSION_ID;
	
	/* Global Variable for Database Connection */
	public static Connection DB_CONNECTION;
	
	/* Initialize the Interface */
	public static ITPMS_itransport_Interface OBJ_INTERFACE = null;
	
	public static IncidentData INCIDENT_HOLDER;
	
	public static VMSMsgData VMSMSGDATA_HOLDER;
	
	public static PredefPlanData PREDEFPLAN_HOLDER;
	
	public static int IR_INC = 0;
	
	public static int PP_INC = 0;

	public static int VMS_INC = 0;
	
	public static ArrayList<PredefPlanData> PREDEFPLAN_SEQ_HOLDER= new ArrayList<PredefPlanData>();
	
	public static ArrayList<IncidentData> INCIDENT_SEQ_HOLDER = new ArrayList<IncidentData>();
	
	public static ArrayList<VMSMsgData> VMSMSGDATA_SEQ_HOLDER = new ArrayList<VMSMsgData>();
	
	/*********************** JAVA SWING INTERFACES *******************************/
	
	public static JComboBox CMB_EQPT_ID, CMB_EQPT_TYP, CMB_FAILURE_CLASS;
	
	public static String ACT_EVENT, DLG_EVENT, DLG_SUB_EVENT;
	
	public static JMenu COMP_MENU = new JMenu();
	
	public static JMenu COMP_MODE = new JMenu();
	
	public static JFrame DLG_FRAME = new JFrame();
	
	public static JFrame DLG_SUB_FRAME = new JFrame();
	
	public static JButton BTN_ORB, BTN_TEST;
	
	public static ActionListener DLG_LISTENER = null;
	
	public static StringWriter WRITE_STRING = new StringWriter();
	
	public static JTextArea LOGS_TEXT_FIELD = new JTextArea(20,35);	

	public static List<JRadioButton> LIST_RADIO_BUTTONS = new ArrayList<JRadioButton>();
	
	public final static PipedInputStream PIPE_INPUT = new PipedInputStream(); 
	
	public final static PipedInputStream PIPE_SUB_INPUT = new PipedInputStream(); 

}
