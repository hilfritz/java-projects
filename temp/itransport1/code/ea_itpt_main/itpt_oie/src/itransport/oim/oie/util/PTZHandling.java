package itransport.oim.oie.util;

import org.apache.log4j.Logger;

import itransport.PTZLockStruct;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_Equipment;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;

/**
 * <p>
 * Title: PTZHandling
 * </p>
 * <p>
 * Description: handles PTZ related
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */

public class PTZHandling {
	private static Logger log = Logger.getLogger(PTZHandling.class);

	public static int setLockStatus(String userID, String eqt_id, short lock_stat) {
		int count = 0;
		log.debug("PTZHandling.setLockStatus() START");
		try {
			count = DB_Equipment.setPTZStatus(eqt_id, lock_stat);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			// Signal other CCMs
			PTZLockStruct struct = new PTZLockStruct(eqt_id, lock_stat);
			CorbaEventChannel.sendToAllCCM_setPTZLockStatus(struct);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				DB_His_Log.logOPECmd(config, "CAMLK_CONF", eqt_id, "" + lock_stat);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("PTZHandling.setLockStatus() END");

		return count;
	} // end setLockStatus()

	public static String[] getLockStatus() {
		log.debug("PTZHandling.getLockStatus() START");
		String[] returnStruct = null;
		try {
			returnStruct = DB_Equipment.getAllPTZStatus();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("PTZHandling.getLockStatus() END");
		return returnStruct;
	} // end getLockStatus()

	public PTZHandling() {
	}

}
