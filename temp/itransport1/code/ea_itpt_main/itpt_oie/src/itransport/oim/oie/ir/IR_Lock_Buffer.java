package itransport.oim.oie.ir;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.Itpt_IR;
import itransport.oim.oie.iw.UserProfile;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When an IW user open/edit an IR, the IR should be locked and can
 * only view by other IW users. After the IW user who owns the lock close the IR
 * edit window, a msg will be sent to OI Engine so OI Engine can unlock this IR.
 * However, if an IW crashed without unlock an IR, the IR can no longer be
 * edited by any other IW users. Here we need a machanism to release this locked
 * IR if this IW is crashed and the user is forced logged out by DO. In this
 * buffer, user id--ir id relations are mantained
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class IR_Lock_Buffer {
	private static Logger log = Logger.getLogger(IR_Lock_Buffer.class);
	private static Map<String, UserProfile> _map = new HashMap<String, UserProfile>(); // key: IR ID, value: UserProfile

	/**
	 * user to lock an IR
	 * 
	 * @param user_profile UserProfile
	 * @param ir_id        int
	 * @return boolean: true if the use lock this ir successfully, else return false
	 */
	public synchronized static boolean lock(UserProfile user_profile, IR_Item item) {
		String user_id = user_profile.getUserID();
		log.debug("IR_Lock_Buffer.lock(), User=" + user_id + ", IR ID=" + item.getIR_ID());

		if (!user_profile.canManageIR()) {
			log.debug("IR_Lock_Buffer.lock(), Lock IR Failed, User Has No Right To Manage IR, User ID=" + user_id
					+ ", IR ID=" + item.getIR_ID());
			return false; // if the user cannot manage IR, return false
		}

		// lock only allowed if this user owns the zone id of this IR
		byte zone_id = item.getZone_ID();
		if (!(user_profile.ownsZone(zone_id) || user_profile.coversZone(zone_id))) {
			log.debug("IR_Lock_Buffer.lock(), Do Not Own or Cover Zone of This IR, Lock Do Not Allowed. User=" + user_id
					+ ", IR ID=" + item.getIR_ID());
			return false;
		}

		// see if the IR is locked by any user already
		int ir_id = item.getIR_ID();
		String key = String.valueOf(ir_id);
		UserProfile oldProfile = _map.get(key);

		if (oldProfile != null) { // someone already locked it
			String old_user = oldProfile.getUserID();
			if (old_user.equals(user_id)) { // it the user himself is the one
											// who locked it
				log.debug("IR_Lock_Buffer.lock(), IR ID=" + ir_id + " is Already Locked by This User=" + old_user
						+ ". Lock Allowed");
				return true;
			} else { // someone else locked it
				log.debug("IR_Lock_Buffer.lock(), IR ID=" + ir_id + " is Already Locked by Other User=" + old_user
						+ ", On IW=" + oldProfile.getIwID() + ". Lock Do Not Allowed");
				return false;
			}
		} else { // this ir is not locked by anyone, so lock it and return true
			log.debug("IR_Lock_Buffer.lock(), To Lock IR ID=" + ir_id + ", User=" + user_id + ", On IW="
					+ user_profile.getIwID());
			_map.put(key, user_profile);
			return true;
		}
	}

	/**
	 * user to unlock an IR
	 * 
	 * @param user_id String
	 * @param ir_id   int
	 * @return boolean
	 */
	public synchronized static boolean unlock(String user_id, int ir_id) {
		log.debug("IR_Lock_Buffer.unlock(), User ID=" + user_id + ", IR ID=" + ir_id);

		String key = String.valueOf(ir_id);
		UserProfile old_user_profile = _map.get(key);

		if (old_user_profile == null) {
			log.debug("IR_Lock_Buffer.unlock(), IR ID=" + ir_id + " is Not Found in Lock Buffer");
			return false;
		} else {
			String old_user = old_user_profile.getUserID();
			if (old_user.equals(user_id)) { // unlock can only do by the user
											// who locked it
				log.debug("IR_Lock_Buffer.unlock(), To Unlock IR ID=" + ir_id);
				_map.remove(key);
				final Itpt_IR[] subIrs = IRHandling.getJunctionSubIR(ir_id);
				for (int i = 0; i < subIrs.length; i++) {
					String subIRKey = String.valueOf(subIrs[i].irmain.IR_ID);
					log.debug("IR_Lock_Buffer.unlock(), To Unlock Junctioin Sub IR ID=" + subIRKey);
					_map.remove(subIRKey);
				}
				return true;
			} else {
				log.debug("IR_Lock_Buffer.unlock(), Can Not Unlock IR ID=" + ir_id + " It is Locked by User=" + old_user
						+ " On IW=" + old_user_profile.getIwID());
				return false;
			}
		}
	}

	/**
	 * DO to force unlock all IR locked by a specific user id
	 * 
	 * @param user_id String
	 */
	public synchronized static void forceUnlock(String user_id) {
		log.debug("IR_Lock_Buffer.forceUnlock(), User ID=" + user_id);
		Iterator<String> it = _map.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next();
			UserProfile old_user_profile = _map.get(key);
			String old_user = old_user_profile.getUserID();
			if (old_user.equals(user_id)) {
				log.debug("IR_Lock_Buffer.forceUnlock(), To Unloack IR ID=" + key + ", Locked By " + user_id);
				it.remove();
			}
		}
	}

	/**
	 * when a user logout, to unlock all IR locked by he/she
	 * 
	 * @param user_id String
	 */
	public synchronized static void unlock(String user_id) {
		log.debug("IR_Lock_Buffer.unlock(), User ID=" + user_id);
		Iterator<String> it = _map.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next();
			UserProfile old_user_profile = _map.get(key);
			String old_user = old_user_profile.getUserID();
			if (old_user.equals(user_id)) {
				log.debug("IR_Lock_Buffer.unlock(), IR Lock Found, to be Removed, IR ID=" + key);
				it.remove();
			}
		}
	}

	// /////////////////////////////////ver 6.24
	// COR//////////////////////////////////////////
	public synchronized static UserProfile getIRCurrentUser(UserProfile user_profile, int ir_id) {
		String user_id = user_profile.getUserID();
		String key = String.valueOf(ir_id);
		UserProfile oldProfile = _map.get(key);

		if (oldProfile != null) { // someone already locked it
			String old_user = oldProfile.getUserID();
			if (old_user.equals(user_id)) { // it the user himself is the one
											// who locked it
				log.debug("IR_Lock_Buffer.getIRCurrentUser(), IR ID=" + ir_id + " is Locked by User=" + old_user);
				return user_profile;
			} else { // someone else locked it
				log.debug("IR_Lock_Buffer.getIRCurrentUser(), IR ID=" + ir_id + " is Locked by Other User=" + old_user
						+ ", On IW=" + oldProfile.getIwID());
				return oldProfile;
			}
		} else { // this ir is not locked by anyone, so lock it
			log.debug("IR_Lock_Buffer.getIRCurrentUser(), IR ID=" + ir_id + ", User=" + user_id + ", On IW="
					+ user_profile.getIwID());
			return null;
		}
	}
	// /////////////////////////////////////////////////////////////////////////////////////////////////
}
