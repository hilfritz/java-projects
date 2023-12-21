package itransport.oim.intf.jeyes;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.apache.log4j.Logger;

import JE_ITPT.JEtoITPT;
import JE_ITPT.JEtoITPTHelper;
import JE_ITPT.JeEqtFaultStruct;

/**
 * <p>Title: </p>
 * <p>Description: the JEye Stub for testing only</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: </p>
 * @author Chen Gang
 * @version 1.0
 */

public class JEyeClient {
	private static Logger log = Logger.getLogger(JEyeClient.class);

	private static JEtoITPT _intf = null;

	private static boolean _exit=false;
	private static String _session_id = null;
	private static boolean _ready=false;

	public static void setExit(){
		_exit=true;
	}

	public static void sendAlarm(JeEqtFaultStruct alarm){
		if(_ready)
			_intf.JeStatus(alarm,_session_id);
		else
			log.info("Client Not Ready");
	}

	public static void init() throws FileNotFoundException, IOException {
		// Initialize the ORB.
		org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(new String[0], null);

		// Specify the timeout in 100s of Nanosecs.
		// e.g. To set a timeout of 10 secs, set 10 * 10^7 nanosecs
		int rttTimeout = 10;
		org.omg.CORBA.Any policyValue = orb.create_any();
		policyValue.insert_long(rttTimeout * 10000000);
		/* commented by ckc cos cannot create policy
    //Create Policy
    try {
      Policy rttPolicy = orb.create_policy(
      org.omg.Messaging.RELATIVE_RT_TIMEOUT_POLICY_TYPE.value, policyValue);
      PolicyManager orbManager = PolicyManagerHelper.narrow(
      orb.resolve_initial_references("ORBPolicyManager"));
      orbManager.set_policy_overrides(new Policy[] {rttPolicy},
                                      SetOverrideType.SET_OVERRIDE);
    }
    catch (Exception e) {
      GlobalVars.exception("Create Timeout Policy Failed",e);
    }
		 */
		// Read the object reference (IOR) from a file
		String fname = Configs.getIORFileName();

		//LineNumberReader input = new LineNumberReader(new FileReader(fname));
		BufferedReader input = null;
		try {
			input = new BufferedReader(new FileReader(fname));
			org.omg.CORBA.Object object = orb.string_to_object(input.readLine());
			_intf = JEtoITPTHelper.narrow(object);
		}
		catch (FileNotFoundException e) {
			throw e;
		}
		catch (IOException e) {
			throw e;
		}
		finally {
			if (input != null)
				try {
					input.close();
				}
			catch (IOException e) {
			}
		}
	}

	private static void ping(){
		try {
			_intf.Ping(_session_id);
		}
		catch (Exception e) {
			log.error(e);
			_ready=false;
		}

	}

	public static void main(String[] args) {
		JEyeClientGUI gui=new JEyeClientGUI();
		gui.show();

		if (args.length != 1) {
			log.error("Usage: java itransport.oim.jeyeintf.Main <properties_file_name>");
			System.exit(0);
		}

		Configs.loadProperties(args[0]);


		//now enter working status, keep ping JEye interface
		while(!_exit){
			if(!_ready){
				log.info("To Initialize");
				initialize();
			}
			else{
				log.info("Ping JEye Interface");
				ping();
			}

			try {
				Thread.sleep(10 * 1000);
			}
			catch (InterruptedException ex) {
			}
		}
	}

	/**
	 * initialize
	 */
	private static void initialize() {
		//init orb, read ior file and resolve as JEye interface server
		try {
			init();
		}
		catch (Exception e) {
			log.error("Init Failed, Re-try",e);
			_ready=false;
			return;
		}

		try {
			String user_id=Configs.getJEyeUserID();
			String pwd=Configs.getJEyePassword();
			_session_id = _intf.Login(user_id, pwd);
		}
		catch (Exception e) {
			log.error("Log Failed, Re-try",e);
			_ready=false;
			return;
		}

		//as port of init process, send init alarms to JEye interface
		try {
			JeEqtFaultStruct[] status = InitAlarms.readAlarms();
			for(int i=0;i<status.length;i++){
				log.info("Init Alarms["+i+"]="+status[i].toString());
			}
			_intf.InitialAllJeStatus(status,_session_id);
		}
		catch (Exception e) {
			log.error("Send Init Alarms Failed, Re-try",e);
			_ready=false;
			return;
		}
		log.info("Init Successed");
		_ready=true;
	}

}
