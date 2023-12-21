package itransport.oim.oie.intf.umh;

import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.UMH_Dup_Alarm;
import itransport.UMH_Dup_Alarm_ListHolder;
import itransport.oim.oie.alarm.reading.ReadingAlarmHandling;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Base;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_EMASOpe_Item;
import itransport.oim.oie.db.ope.umh.DB_UMH_DuplicateAlarm;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The implementation of UMH duplicated alarm hanlding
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

public class UMHDupAlarmHandling {
	private static Logger log = Logger.getLogger(UMHDupAlarmHandling.class);
	// the buffer to hold all duplicated alarms comes from UMH
	private static UMHDupAlarm_Buffer _buffer = UMHDupAlarm_Buffer.getInstance();

	/**
	 * UMH send a dup alarm whenever it thinks the alarm is duplicated. due to link
	 * down/up, the duplicate alarm msg may come very late after the alarm itself
	 * removed, so no need to check if there is an alarm in buffer for this dup
	 * alarm
	 * 
	 * @param data        ITPT_UMH_ITSAlarmOpen
	 * @param dup_wo_list String[]
	 */
	public static void duplicate_Alarm(ITPT_UMH_ITSAlarmOpen data, String[] dup_wo_list) {
		log.debug("UMHDupAlarmHandling.duplicate_Alarm() Start, Alarm ID=" + data.Alarm_ID);
		String iw_id = getOwnerIW(data.Alarm_ID);
		UMHDupAlarm_Item dup = new UMHDupAlarm_Item(iw_id, data, dup_wo_list);
		handleDupAlarm_Internal(dup);
		log.debug("UMHDupAlarmHandling.duplicate_Alarm() End, Alarm ID=" + data.Alarm_ID + ", Unique ID="
				+ dup.getUniqueID());
	}

	private static int handleDupAlarm_Internal(UMHDupAlarm_Item item) {
		item.saveToDB(); // persistant and get unique id from DB
		_buffer.put(item); // then save to buffer

		// first to find it from tech alarm list
		Tech_Alarm_Base tech_alarm = TechAlarmHandling.getAlarmItem(item.getAlarmID());
		if (tech_alarm != null) {
			tech_alarm.UMHDupAlarm();// to set UMH dup flag
			tech_alarm.sendToAllCCMsReplace();// and then inform all CCMs to
												// replace the alarm

			item.informIW();// then inform the owner IW
			return GlobalVars.RETURN_SUCCESS;
		}

		// if not found, then from the reading alarm list
		Reading_Alarm_Base reading_alarm = ReadingAlarmHandling.getAlarmItem(item.getAlarmID());
		if (reading_alarm != null) {
			reading_alarm.UMHDupAlarm();// to set UMH dup flag
			reading_alarm.sendToAllCCMsReplace();// and then inform all CCMs to
													// replace the alarm
			item.informIW();// then inform the owner IW
			return GlobalVars.RETURN_SUCCESS;
		}

		if (Tech_Alarm_EMASOpe_Item.isOpeCallinAlarm(item.getAlarmID(), item.getReported_Problem_Code())) {
			log.debug("UMHDupAlarmHandling.handleDupAlarm_Internal(), Ope Callin Alarm ID=" + item.getAlarmID());
			item.informIW();
			return GlobalVars.RETURN_SUCCESS;
		}

		if (Tech_Alarm_EMASOpe_Item.isOpeAlarm(item.getAlarmID(), item.getReported_Problem_Code())) {
			log.debug("UMHDupAlarmHandling.handleDupAlarm_Internal(), Ope Alarm ID=" + item.getAlarmID());
			item.informIW();
			return GlobalVars.RETURN_SUCCESS;
		}

		log.debug("UMHDupAlarmHandling.handleDupAlarm_Internal(), Unknown Type, Alarm ID=" + item.getAlarmID());
		// not found in both list, can do nothing
		return GlobalVars.RETURN_FAILED;
	}

	/**
	 * dup alarm send from UMH interface lost user information, so we have to get
	 * the adequate iw id to handle this dup alarm
	 * 
	 * @param alarm_id String
	 * @return String Modified by Yang xiaobo March 2006 for UMH2
	 **/
	private static String getOwnerIW(String alarm_id) {
		// to decide which iw should handle this dup alarm. after this time, the
		// dup alarm
		// will always be handled by this iw

		log.debug("UMHDupAlarmHandling.getOwnerIW() For Alarm ID=" + alarm_id);
		String default_iw = Configs.getFaultCoordinator();

		// try to get the parent alarm so we know which user send this alarm to
		// UMH
		// the user maybe logged out, so this iw either no user logged on or
		// other user is logged on it
		Tech_Alarm_Base alarm = TechAlarmHandling.getAlarmItem(alarm_id);

		Reading_Alarm_Base reading_alarm = ReadingAlarmHandling.getAlarmItem(alarm_id);

		// Tech_Alarm_EMASOpe_Item tt =
		// TechAlarmHandling.getAlarmItem(alarm_id);

		String iw_id = "";

		if (alarm == null && reading_alarm == null) {
			log.debug("UMHDupAlarmHandling.getOwnerIW(), Alarm Not Found, Use Default IW For Alarm ID=" + alarm_id);
			return default_iw;
		}

		if (alarm != null) {
			if (alarm.getUserProfile() == null) {
				log.debug("UMHDupAlarmHandling.getOwnerIW(), User Profile Not Found, Use Default IW For Tech Alarm ID="
						+ alarm_id);
				return default_iw;
			} else {
				iw_id = alarm.getUserProfile().getIwID();
			}
		}

		if (reading_alarm != null) {
			if (reading_alarm.getUserProfile() == null) {
				log.debug(
						"UMHDupAlarmHandling.getOwnerIW(), User Profile Not Found, Use Default IW For Reading Alarm ID="
								+ alarm_id);
				return default_iw;
			} else {
				iw_id = reading_alarm.getUserProfile().getIwID();
			}
		}

		UserProfile user_profile = UserLogHandling.getUserLoggedOnIW(iw_id);

		// if current no user logged on this iw, or this uesr has no privilege
		if (user_profile == null || !user_profile.canManageTechAlarm()) {
			log.debug("UMHDupAlarmHandling.getOwnerIW(), No User on IW=" + iw_id
					+ ", or User No Right Manage Alarm, Use Default IW For Alarm ID=" + alarm_id);
			return default_iw;
		} else {
			iw_id = user_profile.getIwID();
			log.debug("UMHDupAlarmHandling.getOwnerIW(), IW ID=" + iw_id + " For Alarm ID=" + alarm_id);
			return iw_id;
		}

	}

	/**
	 * when an IW logged in, it will read all dup alarm deemed to be handled by it
	 * 
	 * @param iw_id          String
	 * @param dup_alarm_list UMH_Dup_Alarm_ListHolder, hold and return all dup
	 *                       alarms of the specific IW
	 * @return int
	 */
	public static int getDupAlarmOfIW(String iw_id, UMH_Dup_Alarm_ListHolder dup_alarm_list) {
		log.debug("UMHDupAlarmHandling.getDupAlarmOfIW() Start, IW ID=" + iw_id);
		dup_alarm_list.value = _buffer.getDupAlarmOfIW(iw_id);
		for (int i = 0; i < dup_alarm_list.value.length; i++) {
			log.debug("UMHDupAlarmHandling.getDupAlarmOfIW(), Alarm ID=" + dup_alarm_list.value[i].alarm.Alarm_ID);
		}
		log.debug("UMHDupAlarmHandling.getDupAlarmOfIW() End, IW ID=" + iw_id);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * An IW choose to send/not send a duplicate alarm
	 * 
	 * @param user_profile UserProfile
	 * @param unique_id    int
	 * @param confirm      boolean
	 * @return int
	 */
	public static int confirmDupAlarm(UserProfile user_profile, int unique_id, boolean confirm) {
		UMHDupAlarm_Item item = _buffer.get(unique_id);
		if (item == null) {
			log.error("UMHDupAlarmHandling.confirmDupAlarm(), Dup Alarm Not Found For Unique ID=" + unique_id);
			return GlobalVars.RETURN_FAILED;
		}

		if (confirm) { // to resend the alarm, remove from buffer and db, send
						// again to UMH
			try {
				UMHSend_Base sendItem = item.getSendItem();
				// remove the dup alarm from buffer and db
				_buffer.delete(unique_id);
				item.deleteFromDB();

				// send data to UMH
				sendItem.setConfirmed(true);
				sendItem.saveToDB();// save to db to get unique ID
				sendItem.send();// then put into send buffer

				item.logUMHSend(user_profile);
				return GlobalVars.RETURN_SUCCESS;
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
				return GlobalVars.RETURN_FAILED;
			}
		} else { // do not send the alarm, just remove it form buffer and db
			_buffer.delete(unique_id);
			item.deleteFromDB();
			item.logUMHCancelSend(user_profile);
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	/**
	 * this function need to find IW ID from Tech Alarm buffer, so it should be
	 * called after the init of tech alarm buffer
	 */
	public static void initBufferFromDB() {
		try {
			UMH_Dup_Alarm[] alarm = DB_UMH_DuplicateAlarm.getAll();
			for (int i = 0; i < alarm.length; i++) {
				String iw_id = findIWID(alarm[i].alarm.Alarm_ID);
				UMHDupAlarm_Item item = new UMHDupAlarm_Item(iw_id, alarm[i]);
				_buffer.put(item);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	/**
	 * because IW ID is not include in dup alarm, so we have to find out which IW
	 * should handle the dup alarm after OIE down/up and init dup alarm buffer from
	 * DB
	 * 
	 * @param alarm_id String
	 * @return String Modified by yang xiaobo
	 */
	private static String findIWID(String alarm_id) {
		Tech_Alarm_Base item = TechAlarmHandling.getAlarmItem(alarm_id);
		Reading_Alarm_Base reading_alarm = ReadingAlarmHandling.getAlarmItem(alarm_id);

		if (item != null && item.getUserProfile() != null) {
			return item.getUserProfile().getIwID();
		}

		if (reading_alarm != null && reading_alarm.getUserProfile() != null) {
			return reading_alarm.getUserProfile().getIwID();
		}

		return Configs.getFaultCoordinator();

	}
}
