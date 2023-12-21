package itransport.oim.oie.iw;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: SwitchHandling
 * </p>
 * <p>
 * Description: Handles various switching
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

public class SwitchHandling {
	private static Logger log = Logger.getLogger(SwitchHandling.class);

	/**
	 * Handles the switching on/off of the Inference module, or between PACM/PMCM
	 * 
	 * @param userID User initiating the switch
	 * @param flag   True for Inference ON,
	 * @return True if successful
	 */
	public static boolean switchIFM(String userID, boolean flag) {
		boolean ret;
		log.debug("SwitchHandling.switchIFM() START");
		// Informs DEM
		ret = CorbaClientDEM.OD_Need_IP(flag);
		// If Unable to send message to DEM, return false.
		if (ret == false) {
			return false;
		}

		// Update Platform mode (Auto Mode if Inference is true, else Manual
		// Mode)
		GlobalVars.setAutoMode(flag);
		// inform CCMs

		// log
		String state;
		if (flag) {
			state = "ON";
			CorbaEventChannel.sendToAllCCM_switchTEM((short) 0); // 0--auto
		} else {
			state = "OFF";
			CorbaEventChannel.sendToAllCCM_switchTEM((short) 1); // 1--manual
		}
		UserProfile config = UserLogHandling.retrieveUserProfile(userID);
		if (config != null) {
			DB_His_Log.logOPECmd(config, "IFM_SWI", state, "");
		} else {
			log.debug("Unable to get user configuration.");
		}

		log.debug("SwitchHandling.switchIFM() END");
		return true;
	} // end switchIFM()

	/**
	 * Handles the switching on/off of the Inference module, or between PACM/PMCM
	 * 
	 * @param userID User initiating the switch
	 * @param flag   True for Inference ON,
	 * @return True if successful
	 */
	public static boolean switchTEM(String userID, boolean flag) {
		boolean ret;
		log.debug("SwitchHandling.switchTEM() START");
		// Informs DEM
		ret = CorbaClientDEM.OD_Need_IP(flag);
		// If Unable to send message to DEM, return false.
		if (ret == false) {
			return false;
		}

		// Update Platform mode (Auto Mode if Inference is true, else Manual
		// Mode)
		GlobalVars.setAutoMode(flag);
		// inform CCMs

		// log
		String state;
		if (flag) {
			state = "ON";
			CorbaEventChannel.sendToAllCCM_switchTEM((short) 0); // 0--auto
		} else {
			state = "OFF";
			CorbaEventChannel.sendToAllCCM_switchTEM((short) 1); // 1--manual
		}
		UserProfile config = UserLogHandling.retrieveUserProfile(userID);
		if (config != null) {
			DB_His_Log.logOPECmd(config, "TEM_SWI", state, "");
		} else {
			log.debug("Unable to get user configuration.");
		}

		log.debug("SwitchHandling.switchTEM() END");
		return true;
	} // end switchTEM()

	/**
	 * Handles switching of GIS switching
	 * 
	 * @param userID User initiating the switch
	 * @param flag   True/False
	 * @return True if successful
	 */
	public static boolean switchIWGIS(String userID, boolean flag) {
		log.debug("SwitchHandling.switchIWGIS() START");
		// inform CCMs
		CorbaEventChannel.sendToAllCCM_switchIWGIS(flag);
		// log
		String state;
		if (flag) {
			state = "ON";
		} else {
			state = "OFF";
		}
		UserProfile config = UserLogHandling.retrieveUserProfile(userID);
		if (config != null) {
			DB_His_Log.logOPECmd(config, "GIS_SWI", state, "");
		} else {
			log.debug("Unable to get user configuration.");
		}
		log.debug("SwitchHandling.switchIWGIS() END");
		return true;
	} // end switchIWGIS()

	/**
	 * Handles switching to Platform Control Mode (from fallback)
	 * 
	 * @param userID User making the switch
	 * @return true on success
	 */
	public static boolean switchToPCM(String userID) {
		// inform CCM
		CorbaEventChannel.sendToAllCCM_switchToPCM();
		// log
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile != null) {
			DB_His_Log.logOPECmd(user_profile, "MOD_SWI", "PCM", "");
			// Proceed to shutdown
			GlobalVars.shutdownOIE(user_profile);
			return true;
		} else {
			log.debug("User Profile Not Found For User ID=" + userID);
			return false;
		}
	} // end switchToPCM()

	// added by Chen Gang, Mar. 255, 2004. IW need to switch AID on/off
	public static int setAIDStatus(UserProfile user_profile, boolean ewayFlag, boolean status) {
		if (CorbaClientDEM.OD_Set_AID_Status(ewayFlag, status) == 0) { // 0--status
																		// change
																		// sucessed
			CorbaEventChannel.notifyAIDStatusChanged(ewayFlag, status == true ? 0 : 1);
			// log
			String state = "Eway:" + ewayFlag + ",Status=" + status;
			DB_His_Log.logOPECmd(user_profile, "GIS_SWI", state, "");
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_FAILED;
		}
	}

	public SwitchHandling() {
	}

}
