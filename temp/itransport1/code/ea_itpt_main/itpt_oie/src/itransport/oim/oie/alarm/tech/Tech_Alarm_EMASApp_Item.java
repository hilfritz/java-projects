package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.omg.CORBA.Any;

import itransport.Tech_Alarm_EMAS;
import itransport.Tech_Alarm_EMASHelper;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_EMASApp_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents an EMAS application alarm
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

public class Tech_Alarm_EMASApp_Item extends Tech_Alarm_Base {
	private Tech_Alarm_EMAS _data;

	public Tech_Alarm_EMASApp_Item(Tech_Alarm_EMAS data) {
		_data = data;
	}

	@Override
	public boolean allowSendToUMH() {
		return true;
	}

	public Tech_Alarm_EMASApp_Item(String eqt_id, String class_id, String status, long detDate) {
		_data = new Tech_Alarm_EMAS();

		_data.alarm_id = Tech_Alarm_Base.ORIGIN_EMAS + "_" + eqt_id + "_" + "ste"; // .Alarm_ID
		_data.detectDate = detDate; // .Alarm_Start_Time
		_data.equipmentId = eqt_id; // .Asset_Code
		_data.caller_contact_no = ""; // .Caller_Contact_No
		_data.caller_name = ""; // Caller_Name
		_data.caller_time = 0; // .Caller_Time =
		// _data.Confirm_Flag = false;
		_data.cso_name = ""; // .CSO_Name =
		// _data.Origin = UMHSend_Base.ORIGIN_EMAS;
		_data.remarks = "EMAS App Alarm"; // .Remarks =
		_data.reported_by = "EMAS"; // .Reported_By

		_data.reported_failure_class = "app"; // .Reported_Failure_Class =
		_data.alarmCode = "ste"; // .Reported_Problem_Code =
		_data.report_time = System.currentTimeMillis(); // .Report_time =
		_data.work_order_priority = 0; // .Work_Order_Priority
		_data.desc = DB_Alarm_Desc.getDescByEqtID(eqt_id, _data.alarmCode); // .WO_Desc
																			// =

		// next fields not used
		_data.userId = "";
		_data.zoneId = 0;

		_data.ackDate = 0;
		_data.clearDate = 0;
		_data.status = "";
		_data.freeText = "";
		_data.UMH_send_flag = "";
	}

	@Override
	public UMHSend_Base getSendItem() {
		return new UMHSend_EMASApp_Item(_data);
	}

	/**
	 * appendZoneID
	 */
	@Override
	public void appendZoneID() {
	}

	/**
	 * createID
	 * 
	 * @return String
	 */
	@Override
	protected String createID() {
		return "";
	}

	/**
	 * deleteFromDB
	 * 
	 * @return boolean
	 */
	@Override
	public boolean deleteFromDB() {
		return false;
	}

	/**
	 * getAckTime
	 * 
	 * @return long
	 */
	@Override
	public long getAckTime() {
		return 0L;
	}

	/**
	 * getAlarmType
	 * 
	 * @return int
	 */
	@Override
	public int getAlarmType() {
		return Tech_Alarm_Base.TECH_ALARM_EAMS_APP;
	}

	/**
	 * getClearTime
	 * 
	 * @return long
	 */
	@Override
	public long getClearTime() {
		return 0L;
	}

	/**
	 * getID
	 * 
	 * @return String
	 */
	@Override
	public String getID() {
		return _data.alarm_id;
	}

	/**
	 * getUser
	 * 
	 * @return String
	 */
	@Override
	public String getUser() {
		return "";
	}

	/**
	 * insertDataIntoAny
	 * 
	 * @param any Any
	 */
	@Override
	public void insertDataIntoAny(Any any) {
		Tech_Alarm_EMASHelper.insert(any, _data);
	}

	/**
	 * isAcknowledged
	 * 
	 * @return boolean
	 */
	@Override
	public boolean isAcknowledged() {
		return false;
	}

	/**
	 * isClosed
	 * 
	 * @return boolean
	 */
	@Override
	public boolean isClosed() {
		return false;
	}

	/**
	 * saveToDB
	 * 
	 * @return boolean
	 */
	@Override
	public boolean saveToDB() {
		return false; // EMAS Ope, App and Tac do not save to current db
	}

	/**
	 * saveToHisDB
	 * 
	 * @return boolean
	 */
	@Override
	public boolean saveToHisDB() {
		try {
			DB_His_Tech_Alarm.save(_data, _user_profile);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("EMAS Alarm Save to History DB Failed, alarm_id=" + this.getID());
			return false;
		}
	}

	/**
	 * sendToAllCCMs
	 * 
	 * @return boolean
	 */
	@Override
	public boolean sendToAllCCMs() {
		return false;
	}

	/**
	 * sendToAllCCMsAck
	 * 
	 * @return boolean
	 */
	@Override
	public boolean sendToAllCCMsAck() {
		return false;
	}

	/**
	 * sendToAllCCMsClose
	 * 
	 * @return boolean
	 */
	@Override
	public boolean sendToAllCCMsClose() {
		return false;
	}

	/**
	 * sendToAllCCMsCloseWithoutAck
	 * 
	 * @return boolean
	 */
	@Override
	public boolean sendToAllCCMsCloseWithoutAck() {
		return false;
	}

	/**
	 * sendToAllCCMsDelete
	 * 
	 * @return boolean
	 */
	@Override
	public boolean sendToAllCCMsDelete() {
		return false;
	}

	/**
	 * sendToAllCCMsReplace
	 * 
	 * @return boolean
	 */
	@Override
	public boolean sendToAllCCMsReplace() {
		return false;
	}

	/**
	 * setAckTime
	 * 
	 * @param time long
	 */
	@Override
	public void setAckTime(long time) {
	}

	@Override
	public void setUMHFlag_New() {
		_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_NOSEND;
	}

	@Override
	public boolean isUMHFlag_New() {
		return Tech_Alarm_Base.UMH_SEND_STATUS_NOSEND.equalsIgnoreCase(_data.UMH_send_flag);
	}

	@Override
	public void setUMHFlag_Sent() {
		_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_SENT;
	}

	@Override
	public boolean isUMHFlag_Sent() {
		return Tech_Alarm_Base.UMH_SEND_STATUS_SENT.equalsIgnoreCase(_data.UMH_send_flag);
	}

	@Override
	public void setUMHFlag_Wait() {
		_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_WAIT;
	}

	@Override
	public boolean isUMHFlag_Wait() {
		return Tech_Alarm_Base.UMH_SEND_STATUS_WAIT.equalsIgnoreCase(_data.UMH_send_flag);
	}

	@Override
	public void setUMHFlag_Error() {
		_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_ERROR;
	}

	@Override
	public boolean isUMHFlag_Error() {
		return Tech_Alarm_Base.UMH_SEND_STATUS_ERROR.equalsIgnoreCase(_data.UMH_send_flag);
	}

	/**
	 * setAlarmID
	 * 
	 * @param alarm_id String
	 */
	@Override
	public void setAlarmID(String alarm_id) {
	}

	/**
	 * setClearTime
	 * 
	 * @param time long
	 */
	@Override
	public void setClearTime(long time) {
	}

	/**
	 * setStatusToAcknowledged
	 */
	@Override
	public void setStatusToAcknowledged() {
	}

	/**
	 * setStatusToClose
	 */
	@Override
	public void setStatusToClose() {
	}

	/**
	 * setStatusToOpen
	 */
	@Override
	public void setStatusToOpen() {
	}

	/**
	 * setUser
	 * 
	 * @param user_profile UserProfile
	 */
	@Override
	public void setUser(UserProfile user_profile) {
	}

	/**
	 * toString
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "";
	}

	/**
	 * updateClearToDB
	 * 
	 * @return boolean
	 */
	@Override
	public boolean updateClearToDB() {
		return false;
	}

	/**
	 * logUMHCancelSend
	 * 
	 * @param user_profile UserProfile
	 * @param returnValue  int
	 */
	@Override
	public void logUMHCancelSend(UserProfile user_profile) {
		// Operator command logged into HIST_OPE_CMD_LOG with cmd type =
		// REMOVE_BUFFER
		// cmd key = alarm id, cmd para = <alarm start time yyyymmddhhmmss>|
		// <reported failure class>|<reported problem code>|<reported by>
		final String format = "yyyyMMddHH:mm:ss";
		SimpleDateFormat f = new SimpleDateFormat(format);
		String startTime = f.format(new Date(_data.detectDate));

		String para = startTime + "|" + _data.reported_failure_class + "|" + _data.alarmCode + "|" + _data.reported_by;

		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_REMOVE_BUFFER, _data.alarm_id, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	/**
	 * logUMHSend
	 * 
	 * @param user_profile UserProfile
	 * @param returnValue  int
	 */
	@Override
	public void logUMHSend(UserProfile user_profile) {
		// Operator command logged into HIST_OPE_CMD_LOG with cmd type =
		// UMH_ALARM_SEND
		// cmd key = alarm id, cmd para = <alarm start time yyyymmddhhmmss>|
		// <reported failure class>|<reported problem code>|<reported by>
		final String format = "yyyyMMddHH:mm:ss";
		SimpleDateFormat f = new SimpleDateFormat(format);
		String startTime = f.format(new Date(_data.detectDate));

		String para = startTime + "|" + _data.reported_failure_class + "|" + _data.alarmCode + "|" + _data.reported_by;
		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_ALARM_SEND, _data.alarm_id, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	// app alarm never exists in current buffer, so this function is actually no
	// use
	@Override
	public boolean canBeRemoved() {
		return true;
	}

	/**
	 * setDupAlarmConfirmed
	 */
	@Override
	public void UMHDupAlarm() {
		_data.dup = true;
	}

	@Override
	public void updateUMHRelatedFields() {
		try {
			DB_Tech_Alarm.updateCommFields(_data);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	@Override
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarm_id };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_EMAS(id);
		return true;
	}

	@Override
	public boolean needSendCloseToUMH() {
		return false;
	}

}
