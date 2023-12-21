package itransport.oim.intf.jeyes;

import java.io.FileWriter;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAManagerPackage.AdapterInactive;
import org.omg.PortableServer.POAPackage.ObjectNotActive;
import org.omg.PortableServer.POAPackage.ServantAlreadyActive;
import org.omg.PortableServer.POAPackage.WrongPolicy;

import JE_ITPT.InvalidateUser;
import JE_ITPT.JEtoITPT;
import JE_ITPT.JEtoITPTHelper;
import JE_ITPT.JEtoITPTPOA;
import JE_ITPT.JeEqtFaultStruct;

/**
 * <p>Title: </p>
 * <p>Description: The class is the server of JEye interface</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: </p>
 * @author Chen Gang
 * @version 1.0
 */

public class CorbaServerJEye  extends JEtoITPTPOA {

	private static Logger log = Logger.getLogger(CorbaServerJEye.class);

	public static boolean init() throws WrongPolicy, ServantAlreadyActive,
	AdapterInactive, WrongPolicy, ObjectNotActive, IOException {
		POA my_poa = GlobalVars.getMyPOA("JEtoITPT_poa");
		CorbaServerJEye servant = new CorbaServerJEye();

		byte[] ap_id = my_poa.activate_object(servant);
		JEtoITPT ap = JEtoITPTHelper.narrow(my_poa.id_to_reference(ap_id));

		//activate servant
		my_poa.the_POAManager().activate();

		//use ior file instead of naming service
		String ior_name = Configs.getIORFileName();
		FileWriter fout = null;
		try {
			fout = new FileWriter(ior_name);
			fout.write(GlobalVars.getOrb().object_to_string(ap));
		}
		catch (IOException e) {
			throw e;
		}
		finally {
			if (fout != null)
				try {
					fout.close();
				}
			catch (IOException e) {
			}
		}
		return true;
	}

	/**
	 * Login using encryped password
	 *
	 * @param user_id String
	 * @param password String
	 * @return int
	 */
	public String Login(String user_id, String password) throws InvalidateUser {
		log.info("CorbaServerJEye.Login() Start, User ID=" + user_id +
				", Password=" + password);
		try {
			String session_id = UserValidator.validate(user_id, password);
			log.info("CorbaServerJEye.Login() End, Successed, User ID=" +
					user_id + ", Session ID=" + session_id);
			return session_id;
		}
		catch (InvalidateUser e) {
			log.info("CorbaServerJEye.Login() End, Failed, User ID=" +
					user_id);
			throw e;
		}
	}

	/**
	 * InitialAllJeStatus, when JEye connects with this server, it will send all equipments status
	 * , includes Open ones (
	 * @param status JeEqtFaultStruct[]
	 * @param session_id String
	 * @return int
	 */
	public int InitialAllJeStatus(JeEqtFaultStruct[] status, String session_id) {
		log.info("CorbaServerJEye.InitialAllJeStatus() Start, Session ID=" +
				session_id + ", Data Len=" + status.length);
		UserLogInfo user_info;
		if (null != (user_info = UserValidator.getUserLogInfo(session_id))) {
			user_info._ping_time = System.currentTimeMillis();
			AlarmHandling.statusInit(status);
			log.info("CorbaServerJEye.InitialAllJeStatus() End, Session ID=" + session_id);
			//after consolidates with OIE alarms, JEye link up
			GlobalVars.setJEyeOK();
			CorbaClientOI.J3O_Ping(GlobalVars.getJEyeStatus());
			return GlobalVars.RETURN_SUCCESS;
		}
		else {
			log.info("CorbaServerJEye.InitialAllJeStatus() End, No User For Session ID=" + session_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * JeStatus
	 *
	 * @param status JeEqtFaultStruct
	 * @param session_id String
	 * @return int
	 */
	public int JeStatus(JeEqtFaultStruct status, String session_id) {
		log.info("CorbaServerJEye.JeStatus() Start, Session ID=" +
				session_id + ", Status=" + status.toString());
		UserLogInfo user_info;
		if (null != (user_info = UserValidator.getUserLogInfo(session_id))) {
			user_info._ping_time = System.currentTimeMillis();
			AlarmHandling.statusChanged(status);
			log.info("CorbaServerJEye.JeStatus() End, Session ID=" + session_id);
			return GlobalVars.RETURN_SUCCESS;
		}
		else {
			log.info(
					"CorbaServerJEye.JeStatus() End, No User For Session ID=" +
					session_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * Ping
	 *
	 * @param session_id String
	 * @return int
	 */
	public int Ping(String session_id) {
		log.info("CorbaServerJEye.Ping() Start, Session ID=" + session_id);
		UserLogInfo user_info;
		if (null != (user_info = UserValidator.getUserLogInfo(session_id))) {
			user_info._ping_time = System.currentTimeMillis();
			log.info("CorbaServerJEye.Ping() End, Session ID=" + session_id);
			return GlobalVars.RETURN_SUCCESS;
		}
		else {
			log.info("CorbaServerJEye.Ping() End, No User For Session ID=" + session_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

}
