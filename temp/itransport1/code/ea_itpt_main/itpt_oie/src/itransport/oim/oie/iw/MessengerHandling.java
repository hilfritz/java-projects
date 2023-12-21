package itransport.oim.oie.iw;

import org.apache.log4j.Logger;

import itransport.oim.oie.intf.emas.EMASEquipCtrlHandling;
import itransport.oim.oie.util.GlobalVars;

public class MessengerHandling {
	private static Logger log = Logger.getLogger(EMASEquipCtrlHandling.class);

	public static int sendMessage(UserProfile user_profile, String[] userList, String message) {
		if (user_profile == null) {
			log.error("MessengerHandling.sendMessage(), source user profile is null");
			return GlobalVars.RETURN_FAILED;
		}
		String fromUser = user_profile.getUserID();
		new MessageQueue(userList, fromUser, message);

		return GlobalVars.RETURN_SUCCESS;
	}
}
