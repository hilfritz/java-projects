package itransport.oim.oie.iw;

import org.apache.log4j.Logger;

import itransport.IWFuncConfigStruct;
import itransport.IWUserConfigStruct;
import itransport.IWUserProfileConfigStruct;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_User_Lib;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.logging.LogString;

/**
 * <p>
 * Title: UserLibHandling
 * </p>
 * <p>
 * Description: Provides user profile related functions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew keong
 * @version 1.0, 10 Jun 2003
 */

public class UserLibHandling {
	private static Logger log = Logger.getLogger(UserLibHandling.class);

	/**
	 * Returns IW User configuration
	 * 
	 * @return Structure of IW user configuration
	 */
	public static IWUserConfigStruct[] getIWUserConfig() {
		log.debug("UserLibHandling.getIWUserConfig() START");

		try {
			IWUserConfigStruct[] returnStruct = DB_User_Lib.retrieveIWUserConfig();
			log.debug("UserLibHandling.getIWUserConfig() END");
			return returnStruct;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new IWUserConfigStruct[0];
		}
	} // end getIWUserConfig()

	/**
	 * Returns IW Function configuration
	 * 
	 * @return Structure of IW function configuration
	 */
	public static IWFuncConfigStruct[] getIWFuncConfig() {
		log.debug("UserLibHandling.getIWUserConfig() START");
		IWFuncConfigStruct[] returnStruct = null;
		try {
			returnStruct = DB_User_Lib.retrieveIWFuncConfig();
			log.debug("UserLibHandling.getIWUserConfig() END");
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		return returnStruct;
	} // end getIWFuncConfig()

	/**
	 * Returns IWUser profile configuration
	 * 
	 * @return structure containing the configuration
	 */
	public static IWUserProfileConfigStruct[] getIWUserProfileConfig() {
		log.debug("UserLibHandling.getIWUserProfileConfig() START");
		IWUserProfileConfigStruct[] returnStruct = null;
		try {
			returnStruct = DB_User_Lib.retrieveIWUserProfileConfig();
			log.debug("UserLibHandling.getIWUserProfileConfig() END");
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		return returnStruct;
	} // end getIWUserProfileConfig()

	/**
	 * Inserts a new IW user, inform CCMs and logs transaction
	 * 
	 * @param userID   user making the transaction
	 * @param userInfo The new IW User to be added
	 * @return Number of rows inserted. Correct = 1.
	 */
	public static int insertIWUser(String userID, itransport.IWUserConfigStruct userInfo) {
		int count = 0;

		log.debug("UserLibHandling.insertIWUser() START");
		try {
			count = DB_User_Lib.insertIWUser(userInfo);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_userAdd(userInfo);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(userInfo);
				DB_His_Log.logOPECmd(config, "USER_A", userInfo.USER_ID, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("UserLibHandling.insertIWUser() END");

		return count;
	} // end insertIWUser

	/**
	 * Updates IW user
	 * 
	 * @param userID   User making the transaction
	 * @param userInfo user information to be updated
	 * @return number of rows updated. Correct = 1
	 */
	public static int updateIWUser(String userID, itransport.IWUserConfigStruct userInfo) {
		int count = 0;

		log.debug("UserLibHandling.updateIWUser() START");
		try {
			count = DB_User_Lib.updateIWUser(userInfo);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_userModify(userInfo);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(userInfo);
				DB_His_Log.logOPECmd(config, "USER_M", userInfo.USER_ID, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("UserLibHandling.updateIWUser() END");

		return count;
	} // end updateIWUser()

	/**
	 * Delete a IW user
	 * 
	 * @param userID   user making the transaction
	 * @param iwUserID user to be deleted
	 * @return Number of rows deleted.
	 */
	public static int deleteIWUser(String userID, String iwUserID) {
		int count = 0;

		log.debug("UserLibHandling.deleteIWUser() START");
		// if user is currently logged in, do not allow delete.
		if (UserLogHandling.isUserLoggedIn(iwUserID)) {
			log.debug("User ID[" + iwUserID + "] is logged in. Cannot be deleted.");
			ErrorHandling.MiscError(new Exception("User ID[" + iwUserID + "] is logged in. Cannot be deleted."));
			return 0;
		}
		try {
			count = DB_User_Lib.deleteIWUser(iwUserID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_userDelete(iwUserID);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				DB_His_Log.logOPECmd(config, "USER_D", iwUserID, "");
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("UserLibHandling.updateIWUser() END");

		return count;
	} // end deleteIWUser()

	/**
	 * Replaces all IW Funcs with the given list.
	 * 
	 * @param userID     User making the transaction
	 * @param iwFuncList The new list
	 * @return number of rows added. Correct is 1.
	 */
	// public static int updateIWFunc(String userID,
	// itransport.IWFuncConfigStruct[] iwFuncList) {
	// int count = 0;
	// log.debug("UserLibHandling.updateIWFunc() START");
	// try {
	// count = DB_User_Lib.replaceIWFuncs(iwFuncList);
	// }
	// catch (Exception e) {
	// ErrorHandling.DBError(e);
	// }
	// if (count > 0) {
	// // Signal other CCMs
	// CorbaEventChannel.sendToAllCCM_IWFuncModify(iwFuncList);
	// // log user activity
	// UserProfile config = UserLogHandling.retrieveUserProfile(userID);
	// if (config != null){
	// String logString = "";
	// for (int i=0; i<iwFuncList.length; i++){
	// logString += LogString.toString(iwFuncList[i]);
	// }
	// DB_His_Log.logOPECmd(config, "IW_FLST_U", "", logString);
	// }
	// else{
	// log.debug("Unable to get user configuration.");
	// }
	// }
	// log.debug("UserLibHandling.updateIWFunc() END");
	//
	// return count;
	// } // end updateIWFunc

	/**
	 * Inserts a IW user profile
	 * 
	 * @param userID      The user making the transaction
	 * @param profileInfo The new IW user profile.
	 * @return Number if rows Inserted. Correct is 1.
	 */
	public static int insertIWUserProfile(String userID, itransport.IWUserProfileConfigStruct profileInfo) {
		int count = 0;

		log.debug("UserLibHandling.insertIWUserProfile() START");
		try {
			count = DB_User_Lib.insertIWUserProfile(profileInfo);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_IWUserProfileInsert(profileInfo);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(profileInfo);
				DB_His_Log.logOPECmd(config, "IW_PROF_A", profileInfo.PROFILE_ID, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("UserLibHandling.insertIWUserProfile() END");

		return count;
	} // end insertIWUserProfile

	/**
	 * Updates the IW user profile
	 * 
	 * @param userID      user making the transaction
	 * @param profileInfo The profile to be updated
	 * @return Number of rows inserted. Correct = 1
	 */
	public static int updateIWUserProfile(String userID, itransport.IWUserProfileConfigStruct profileInfo) {
		int count = 0;

		log.debug("UserLibHandling.updateIWUserProfile() START");
		try {
			count = DB_User_Lib.updateIWUserProfile(profileInfo);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_IWUserProfileUpdate(profileInfo);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(profileInfo);
				DB_His_Log.logOPECmd(config, "IW_PROF_M", profileInfo.PROFILE_ID, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("UserLibHandling.updateIWUserProfile() END");

		return count;
	} // end modifyIWUserProfile()

	/**
	 * Deletes a IW User profile
	 * 
	 * @param userID    The user making the transaction
	 * @param profileID The Profile to be deleted
	 * @return Number of rows deleted.
	 */
	public static int deleteIWUserProfile(String userID, String profileID) {
		int count = 0;
		int countProfiles = 0;

		log.debug("UserLibHandling.deleteIWUserProfile() START");
		// if profile is currently logged in, do not allow delete.
		if (UserLogHandling.isProfileLoggedIn(profileID)) {
			log.debug("Profile ID[" + profileID + "] is logged in. Cannot be deleted.");
			ErrorHandling.MiscError(new Exception("Profile ID[" + profileID + "] is logged in. Cannot be deleted."));
			return 0;
		}

		try {
			countProfiles = DB_User_Lib.countExisingProfiles(profileID);
			if (countProfiles == 0) {
				// check that no users is having thsi profile.
				// allow delete only if no users is having this profile
				count = DB_User_Lib.deleteIWUserProfile(profileID);
			} else {
				throw new Exception("There exist users in the database using profile[" + profileID
						+ "]. Should not delete this profile.");
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_IWUserProfileDelete(profileID);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				DB_His_Log.logOPECmd(config, "IW_PROF_D", profileID, "");
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("UserLibHandling.deleteIWUserProfile() END");

		return count;
	} // end deleteIWUserProfile()

}
