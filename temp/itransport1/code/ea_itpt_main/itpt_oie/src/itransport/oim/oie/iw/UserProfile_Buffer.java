package itransport.oim.oie.iw;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import itransport.oim.oie.db.ope.DB_Curr_Login_Info;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title: IW_User_Buffer
 * </p>
 * <p>
 * Description: A buffer that contains real time information of all IW users
 * currently logged on to IW. It has 2 internal storages - a hashtable
 * containing the user profile (indexed by userID) and a vector of ZoneIDs. Both
 * has to be updated on adding or deleting (log in and out) The ZoneID is kept
 * seperated as Duty Officer and Fault Coord does not need to register the Zone
 * ID when they log in.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003 Update: Added function getAllIWUserInfo(), Sep. 15,
 *          2003, Chen Gang Modified, removed seperated zone[] to store all
 *          logged in zone ids, now use the user profile in buffer to decide if
 *          a zone is occupied. Jun. 16, 2004, Chen Gang
 */

public class UserProfile_Buffer {
	private Map<String, UserProfile> _map = new HashMap<String, UserProfile>(); // contains userID as Key, UserProfile
																				// as
	// Object

	public UserProfile_Buffer() {
	}

	public synchronized UserProfile retrieve(String userID) {
		return _map.get(userID);
	}

	/**
	 * Adds a user into the buffer (logged on list)
	 * 
	 * @param config UserProfile
	 */
	public synchronized void insert(UserProfile user_profile) {
		_map.put(user_profile.getUserID(), user_profile);

		// save current logged on user into db so it can be restored
		try {
			DB_Curr_Login_Info.save(user_profile);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

	} // end insertBuffer()

	public synchronized void restoreFromDB() {
		UserProfile[] user_profiles = DB_Curr_Login_Info.getAll();
		for (int i = 0; i < user_profiles.length; i++) {
			_map.put(user_profiles[i].getUserID(), user_profiles[i]);
		}
	}

	/**
	 * Removes a user from the buffer (logged on list)
	 * 
	 * @param config UserProfile
	 */
	public synchronized void remove(UserProfile user_profile) {
		_map.remove(user_profile.getUserID());

		// delete the user from current logged on db
		try {
			DB_Curr_Login_Info.delete(user_profile);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	} // end removeBuffer

	/**
	 * Checks if a user is in buffer (logged in)
	 * 
	 * @param userID User ID
	 * @return true if user is currently logged in
	 */
	public synchronized boolean hasUser(String userID) {
		return _map.containsKey(userID);
	} // end hasUser()

	/**
	 * Checks if a profile ID is in the logged in list
	 * 
	 * @param profileID The profile ID to be checked
	 * @return True if the profile is logged in.
	 */
	public synchronized boolean hasProfileID(String profileID) {
		Iterator<UserProfile> it = _map.values().iterator();
		while (it.hasNext()) {
			UserProfile profile = it.next();
			if (profile.getProfileID().equals(profileID)) {
				return true;
			}
		}
		return false;
	}

	// get all currently logged in user profiles
	public synchronized UserProfile[] getAllIWUserInfo() {
		Iterator<UserProfile> it = _map.values().iterator();
		List<UserProfile> list = new LinkedList<UserProfile>();
		while (it.hasNext()) {
			UserProfile up = it.next();
			list.add(up);
		}
		return list.toArray(new UserProfile[0]);
	}

	// get all IWs that currently has a user logged in
	public synchronized String[] getAllIWs() {
		UserProfile[] user_profiles = _map.values().toArray(new UserProfile[0]);
		String[] iw = new String[user_profiles.length];

		for (int i = 0; i < user_profiles.length; i++) {
			iw[i] = user_profiles[i].getIwID();
		}
		return iw;
	}

	/**
	 * Checks if the user is allowed to log in. Ensures that 1) user ID is not in
	 * the buffer (ie not logged in) 2) if normal operator, the zone ID is not
	 * occupied.
	 * 
	 * @param userInfo user profile to be checked against
	 * @return true if allowed to log in.
	 */
	public synchronized boolean isAllowedToLogIn(UserProfile user_profile) {
		// 1) checks for userID already logged in
		// modified by Chen Gang, Mar. 15, 2004, Allow a user re-logged in if
		// the user id and iw id are same
		String user_id = user_profile.getUserID();
		String iw_id = user_profile.getIwID();

		UserProfile old_user_profile = retrieve(user_id);

		if (old_user_profile != null) { // the user already logged in
			if (user_id.equals(old_user_profile.getUserID()) && iw_id.equals(old_user_profile.getIwID())) {
				// the user and iw are same
				if (sameZoneIDs(user_profile, old_user_profile)) {
					_map.put(user_profile.getUserID(), user_profile);
					return true;
				} else {
					String msg = "User" + user_id
							+ " Re-log to Same IW With Different Zone ID or ZoneBased, Not Allowed";
					ErrorHandling.MiscError(new Exception(msg));
					return false;
				}
			} else {
				String msg = "User" + user_id + " Has Already Logged in IW=" + old_user_profile.getIwID();
				ErrorHandling.MiscError(new Exception(msg));
				return false;
			}
		}

		// 2) checks if the zone has been occupied if the user is zone based.
		if (user_profile.isZoneBased()) {
			String curr_logged_user = occupied(user_profile.getZoneID());
			if (curr_logged_user != null) {
				String msg = "Log in Not Allowed, Zone Has Already Occupied By User=" + curr_logged_user;
				ErrorHandling.MiscError(new Exception(msg));
				return false;
			}
		}
		return true;
	} // end isAllowedToLogIn()

	// return true if the IDs is occupied by any existing user
	private synchronized String occupied(byte[] IDs) {
		Iterator<UserProfile> it = _map.values().iterator();
		while (it.hasNext()) {
			UserProfile profile = it.next();
			if (profile.isZoneBased() && profile.occupied(IDs)) {
				return profile.getUserID();
			}
		}
		return null;
	}

	private synchronized boolean sameZoneIDs(UserProfile up1, UserProfile up2) {
		if (!up1.isZoneBased() && !up2.isZoneBased()) {
			return true;
		}

		if (!up1.isZoneBased() || !up2.isZoneBased()) {
			return false;
		}

		byte[] zone1 = up1.getZoneID();
		byte[] zone2 = up2.getZoneID();

		if (zone1.length != zone2.length) {
			return false;
		}

		for (int i = 0; i < zone2.length; i++) {
			if (zone2[i] != zone1[i]) {
				return false;
			}
		}
		return true;
	}

	// return true if an IW already logged
	public synchronized UserProfile[] userOnIW(String iw_id) {
		Iterator<UserProfile> it = _map.values().iterator();
		List<UserProfile> list = new LinkedList<UserProfile>();
		while (it.hasNext()) {
			UserProfile profile = it.next();
			if (profile.getIwID().equals(iw_id)) {
				list.add(profile);
			}
		}
		return list.toArray(new UserProfile[0]);
	}

	// return true if an IW already logged
	public synchronized UserProfile getUserLoggedOnIW(String iw_id) {
		Iterator<UserProfile> it = _map.values().iterator();
		while (it.hasNext()) {
			UserProfile profile = it.next();
			if (profile.getIwID().equals(iw_id)) {
				return profile;
			}
		}
		return null;
	}

	public String[] getAllOnlineUsers() {
		UserProfile[] user_profiles = _map.values().toArray(new UserProfile[0]);
		String[] userList = new String[user_profiles.length];

		for (int i = 0; i < user_profiles.length; i++) {
			userList[i] = user_profiles[i].getUserID();
		}
		return userList;
	}

}
