package itransport.oim.oie.iw;

import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.ZoneIwUserInfoStruct;
import itransport.ZoneIwUserInfoStructSeqHolder;
import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_Curr_Login_Info;
import itransport.oim.oie.ir.IR_Lock_Buffer;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.logging.LogString;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The implementation of user login/logout
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003 Updates: added function forceUserLogout() and
 *          getCurrentZoneIwUserInfo, Sep 15, 2003, Chen Gang
 */

public class UserLogHandling {
	private static Logger log = Logger.getLogger(UserLogHandling.class);
	// the buffer to hold all logged in user and their user profile (user id as
	// key)
	private static UserProfile_Buffer _buffer = new UserProfile_Buffer();

	public static boolean isUserLoggedIn(String userID) {
		return _buffer.hasUser(userID);
	}

	public static boolean isProfileLoggedIn(String profileID) {
		return _buffer.hasProfileID(profileID);
	}

	public static boolean user_Login(UserProfile user_profile) {
		log.debug("UserLogHandling.user_Login(), User Profile=" + user_profile.toString());

		if (!_buffer.isAllowedToLogIn(user_profile)) {
			return false;
		}

		String iw_id = user_profile.getIwID();
		UserProfile[] oldUsers = _buffer.userOnIW(iw_id);
		for (int i = 0; i < oldUsers.length; i++) {
			log.debug(
					"UserLogHandling.user_Login(), To Remove Old User=" + oldUsers[i].getUserID() + " On IW=" + iw_id);
			_buffer.remove(oldUsers[i]);
			IR_Lock_Buffer.unlock(oldUsers[i].getUserID()); // and unlock all IR
															// this old user may
															// lock
		}

		_buffer.insert(user_profile);
		CorbaClientIWs.initClient(iw_id);

		byte[] byteArray = user_profile.getZoneID();
		DB_His_Log.logOPECmd(user_profile, DB_His_Log.CMD_TYPE_USER_LOGIN, LogString.toString(byteArray), "");

		return true;
	} // end user_Login

	public static boolean user_Logout_Force(String superuser_id, String user_id) {
		log.debug("UserLogHandling.user_Logout_force() userID=" + user_id + " Force Logged Out By +" + superuser_id);
		return logout(user_id);
	}

	public static boolean user_Logout(String user_id) {
		log.debug("UserLogHandling.user_Logout() userID=" + user_id);
		return logout(user_id);
	}

	private static boolean logout(String user_id) {
		// 1) Obtains configuration
		UserProfile user_profile = _buffer.retrieve(user_id);

		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for user id=" + user_id);
			ErrorHandling.MiscError(e);
			return false;
		}
		// 2) Removes from buffer
		_buffer.remove(user_profile);
		IR_Lock_Buffer.unlock(user_profile.getUserID()); // and unlock all IR
															// this user may
															// lock

		// 3) Miscellaneous
		// String iw_id=user_profile.getIwID();
		// still keep the corba client of this iw in buffer in case some ack msg
		// was
		// received from emas after a user logged out.
		// CorbaClientIWs.remove(iw_id);

		// 4) log transaction
		byte[] byteArray = user_profile.getZoneID();
		String sZoneID = "";
		for (int i = 0; i < byteArray.length; i++) {
			sZoneID += byteArray[i];
		}

		DB_His_Log.logOPECmd(user_profile, DB_His_Log.CMD_TYPE_USER_LOGOUT, sZoneID, "");

		return true;
	}

	// when OI started, all previously logged on user profiles will be restored
	// into
	public static void restoreBufferFromDB() {
		_buffer.restoreFromDB();
	}

	public static void clearCurrLoginInfoFromDB() {
		try {
			DB_Curr_Login_Info.deleteAll();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public static UserProfile retrieveUserProfile(String userID) {
		return _buffer.retrieve(userID);
	}

	/**
	 * Logs out another user
	 * 
	 * @param superuser_id The user initiating the logout
	 * @param user_id      The userID to be logged out
	 * @return Success indicator
	 */
	public static int forceUserLogout(String superuser_id, String user_id) {
		// duty officer can force logout a user
		log.debug("UserLogHandling.forceUserLogout(),superuser_id=" + superuser_id + ",user id=" + user_id);
		if (_buffer.hasUser(user_id)) {
			user_Logout_Force(superuser_id, user_id); // force log out a user
														// and delete it from db
			IR_Lock_Buffer.forceUnlock(user_id); // and unlock all IR this user
													// may lock
			return GlobalVars.RETURN_SUCCESS;
		} else {
			Exception e = new Exception("User Not Found in Buffer, user id=" + user_id);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * Gets all the current users list (currently logged on)
	 * 
	 * @param cur_ziu_lst The list of IW User information
	 * @return Success indicator
	 */
	public static int getCurrentZoneIwUserInfo(ZoneIwUserInfoStructSeqHolder cur_ziu_lst) {
		UserProfile[] user_profiles = _buffer.getAllIWUserInfo();
		ZoneIwUserInfoStruct[] infos = new ZoneIwUserInfoStruct[user_profiles.length];

		for (int i = 0; i < user_profiles.length; i++) {
			infos[i] = new ZoneIwUserInfoStruct();
			infos[i].IW_ID = user_profiles[i].getIwID();
			infos[i].USER_ID = user_profiles[i].getUserID();

			if (user_profiles[i].isZoneBased()) { // if a user is zone based,
													// return the zones occupied
				infos[i].ZONE_ID = user_profiles[i].getZoneID();
			} else { // else do not return
				infos[i].ZONE_ID = new byte[0];
			}
		}
		cur_ziu_lst.value = infos;
		return GlobalVars.RETURN_SUCCESS;
	}

	public static String[] getAllIWs() {
		return _buffer.getAllIWs();
	}

	public static String[] getAllOnlineUsers() {
		return _buffer.getAllOnlineUsers();
	}

	/**
	 * get a user logged on one iw if any, null if not
	 * 
	 * @param iw_id String
	 * @return String
	 */
	public static UserProfile getUserLoggedOnIW(String iw_id) {
		return _buffer.getUserLoggedOnIW(iw_id);
	}

	public static UserProfile testLoginUser(UserProfile user_profile) {
		_buffer.insert(user_profile);

		return user_profile;
	}
}
