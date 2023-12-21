package itransport.oim.oie.intf.umh;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.UMH_Dup_Alarm;
import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.umh.DB_UMH_DuplicateAlarm;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents a UMH duplicated alarm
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

public class UMHDupAlarm_Item {
	UMH_Dup_Alarm _data;
	String _iw_id;

	public UMH_Dup_Alarm getData() {
		return _data;
	}

	public void saveToDB() {
		try {
			int unique_ID = DB_UMH_DuplicateAlarm.save(_data);
			_data.alarm.unique_id = unique_ID;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void deleteFromDB() {
		try {
			DB_UMH_DuplicateAlarm.delete(_data.alarm.unique_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public int getUniqueID() {
		return _data.alarm.unique_id;
	}

	public String getAlarmID() {
		return _data.alarm.Alarm_ID;
	}

	public boolean confirmSend() {
		return _data.alarm.Confirm_Flag;
	}

	public String getIWID() {
		return _iw_id;
	}

	public long getStartTime() {
		return _data.alarm.Alarm_Start_Time;
	}

	/**
	 * when dup alarm comes from UMH interface, the user information (include IW ID)
	 * lost, we should have some way to find the iw id out or set it to default FC
	 * (falut coodinator)
	 * 
	 * @param iw_id String
	 */
	public void setIWID(String iw_id) {
		_iw_id = iw_id;
	}

	public int informIW() {
		return CorbaClientIWs.OC_Duplicate_Alarm(_iw_id, _data);
	}

	/**
	 * when a dup alarm need send back to UMH, it should be transferred into one
	 * kind of UMH Send Item
	 * 
	 * @throws Exception
	 * @return UMHSend_Base
	 */
	public UMHSend_Base getSendItem() throws Exception {
		return UMHSend_Base.getSendItem(_data.alarm);
	}

	/**
	 * logUMHCancelSend
	 * 
	 * @param user_profile UserProfile
	 */
	public void logUMHCancelSend(UserProfile user_profile) {
		// Operator command logged into HIST_OPE_CMD_LOG with cmd type =
		// REMOVE_BUFFER
		// cmd key = alarm id, cmd para = <alarm start time yyyymmddhhmmss>|
		// <reported failure class>|<reported problem code>|<reported by>
		final String format = "yyyyMMddHH:mm:ss";
		SimpleDateFormat f = new SimpleDateFormat(format);
		String startTime = f.format(new Date(_data.alarm.Alarm_Start_Time));

		String para = startTime + "|" + _data.alarm.Reported_Failure_Class + "|" + _data.alarm.Reported_Problem_Code
				+ "|" + _data.alarm.Reported_By;
		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_CANCEL_DUP_ALARM, _data.alarm.Alarm_ID, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	@Override
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("itransport.oim.oie.UMHDupAlarm_Item{");
		sb.append("IW ID=" + _iw_id);
		sb.append(_data.toString());
		sb.append("}");
		return sb.toString();
	}

	/**
	 * logUMHSend
	 * 
	 * @param user_profile UserProfile
	 */
	public void logUMHSend(UserProfile user_profile) {
		// Operator command logged into HIST_OPE_CMD_LOG with cmd type =
		// UMH_ALARM_SEND
		// cmd key = alarm id, cmd para = <alarm start time yyyymmddhhmmss>|
		// <reported failure class>|<reported problem code>|<reported by>
		final String format = "yyyyMMddHH:mm:ss";
		SimpleDateFormat f = new SimpleDateFormat(format);
		String startTime = f.format(new Date(_data.alarm.Alarm_Start_Time));

		String para = startTime + "|" + _data.alarm.Reported_Failure_Class + "|" + _data.alarm.Reported_Problem_Code
				+ "|" + _data.alarm.Reported_By;
		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_ALARM_SEND, _data.alarm.Alarm_ID, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public String getReported_Problem_Code() {
		return _data.alarm.Reported_Problem_Code;
	}

	public UMHDupAlarm_Item(String iw_id, ITPT_UMH_ITSAlarmOpen data, String[] dup_wo_id) {
		_data = new UMH_Dup_Alarm(data, dup_wo_id);
		_iw_id = iw_id;
	}

	public UMHDupAlarm_Item(String iw_id, UMH_Dup_Alarm data) {
		_data = data;
		_iw_id = iw_id;
	}
}
