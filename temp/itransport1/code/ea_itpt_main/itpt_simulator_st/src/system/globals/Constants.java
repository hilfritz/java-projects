package system.globals;

import java.awt.*;
import java.text.*;
import org.apache.log4j.Logger;

public class Constants {

	/************************** SOFTWARE INFORMATION TABLE ***********************/

	/**
	 * D = Development
	 * R = Release
	 * S = Special Release
	 */
	public final static String SW_APP_ENVIRONMENT = "R"; 
	
	public final static int SW_APP_MAJOR = 1;
	
	public final static int SW_APP_MINOR = 10;
	
	public final static String SW_APP_VERSION = SW_APP_MAJOR + "." + SW_APP_MINOR + "." + SW_APP_ENVIRONMENT;

	/*****************************************************************************/
	
	public final static boolean STOP_THREAD = true;
	
	/* Constant for Success of any implementation */
	public final static int ACHIEVE = 1;
	
	/* Constant for Success of any implementation */
	public final static int SUCCESS = 0;
	
	/* Constant for Failure of any implementation */
	public final static int FAILURE = -1;
	
	/* Constant for Invalid implementation */
	public final static int INVALID = -1; 
	
	public static Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
	
	/* Log Constant for System Application */
	public final static Logger LOG_SYSAPP = Logger.getLogger("SystemApplicationLog");
	
	/* Time format */
	public static SimpleDateFormat DATE_TIME_FORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	public static String ASTERISK = " ***************** ";
	
	/* Actions Command for the button */
	
	public final static String EXIT_ITEM = "exit_app";
	
	public final static String START_ORB = "start_orb";
	
	public final static String TEST_ITEMS = "test_item";
	
	public final static String CLEAR_LOGS = "clear_logs";
	
	public final static String SELECT_MODE = "select_mode";
	
	public final static String LOAD_PROPERTIES = "load_properties";
	
	public final static String SHOW_STRUCTURE = "show_structure";
	
	public final static String MODIFY_STRUCTURE = "modify_structure";
	
	public final static String SELECT_EQPT_ID = "select_eqpt_id";

	public final static String SELECT_STATUS_CODE = "select_status_code";
	
	public final static String SELECT_STATUS_VALUE = "select_status_value";

}

