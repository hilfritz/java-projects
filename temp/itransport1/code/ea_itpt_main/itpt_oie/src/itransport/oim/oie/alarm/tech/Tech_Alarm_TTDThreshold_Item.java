package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import itransport.Tech_Alarm_TTDThresholdHelper;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_TTDThreshold_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TTDThresholdHandling;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents a TTD threshold alarm
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class Tech_Alarm_TTDThreshold_Item extends Tech_Alarm_Base {

	private final itransport.Tech_Alarm_TTDThreshold _data;

	public Tech_Alarm_TTDThreshold_Item(itransport.Tech_Alarm_TTDThreshold data) {
		_data = data;

		if (_data.status.equals("")) {
			_data.status = Tech_Alarm_Base.STATUS_OPEN;
		}

		if (_data.ackTime != 0) {
			_data.status = Tech_Alarm_Base.STATUS_ACKNOWLEDGED;

		}

		if (_data.UMH_send_flag.trim().equals("")) {
			_data.UMH_send_flag = UMH_SEND_STATUS_NOSEND;
		}

		if ("".equals(_data.reported_failure_class))
			_data.reported_failure_class = GlobalVars.getClassID(_data.equipmentId);

		_data.alarm_id = createID();
		appendZoneID();
	}

	@Override
	public void setClearTime(long time) {
		_data.clearDate = time;
	}

	@Override
	public String getUser() {
		return _data.userId;
	}

	@Override
	public void setUser(UserProfile user_profile) {
		_user_profile = user_profile;
		_data.userId = _user_profile.getUserID();
	}

	@Override
	public long getClearTime() {
		return _data.clearDate;
	}

	@Override
	public long getAckTime() {
		return _data.ackTime;
	}

	@Override
	public void appendZoneID() {
		_data.zoneId = DB_ZoneEquip.getZoneID(_data.equipmentId);
	}

	protected String equipmentID() {
		return _data.equipmentId;
	}

	@Override
	public boolean saveToDB() {
		if (_saved) {
			deleteFromDB();
		}

		try {
			DB_Tech_Alarm.save(_data);
			_saved = true;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("TTD Threshold Alarm Save to DB Failed, alarm_id=" + this.getID());
			return false;
		}
	}

	@Override
	public boolean updateClearToDB() {
		try {
			DB_Tech_Alarm.updateClear(_data);
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	@Override
	public boolean saveToHisDB() {
		try {
			DB_His_Tech_Alarm.save(_data, _user_profile);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("TTD Threshold Alarm Save to History DB Failed, alarm_id=" + this.getID());
			return false;
		}
	}

	@Override
	public boolean deleteFromDB() {
		try {
			DB_Tech_Alarm.delete(_data.alarm_id);
			_saved = false;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	@Override
	public void setStatusToAcknowledged() {
		_data.status = Tech_Alarm_Base.STATUS_ACKNOWLEDGED;
		_data.ackTime = System.currentTimeMillis();
	}

	@Override
	public void setAckTime(long ackTime) {
		_data.ackTime = ackTime;
	}

	@Override
	public void setStatusToClose() {
		_data.status = Tech_Alarm_Base.STATUS_CLOSED;
		_data.clearDate = System.currentTimeMillis();
	}

	@Override
	public void setStatusToOpen() {
		_data.status = Tech_Alarm_Base.STATUS_OPEN;
	}

	@Override
	protected String createID() {
		return Tech_Alarm_Base.ORIGIN_THRESHOLD + "_" + _data.equipmentId + "_" + _data.destination;
	}

	@Override
	public String getID() {
		return _data.alarm_id;
	}

	@Override
	public void setAlarmID(String alarm_id) {
		_data.alarm_id = alarm_id;
	}

	@Override
	public boolean sendToAllCCMsClose() {
		CorbaEventChannel.sendCloseToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsAck() {
		CorbaEventChannel.sendAckToAllCCMs(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsCloseWithoutAck() {
		CorbaEventChannel.sendCloseWithoutAckToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsReplace() {
		CorbaEventChannel.sendReplaceToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsDelete() {
		CorbaEventChannel.sendDeleteToAllCCM(_data.alarm_id);
		return true;
	}

	@Override
	public boolean sendToAllCCMs() {
		CorbaEventChannel.sendAlarmNewToAllIW(_data);
		return true;
	}

	public void sendAckToAllCCMs() {
		CorbaEventChannel.sendAckToAllCCMs(_data);
	}

	public void sendCloseToAllCCMs() {
		CorbaEventChannel.sendCloseToAllCCMs(_data);
	}

	@Override
	public boolean isClosed() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_CLOSED);
	}

	@Override
	public boolean isAcknowledged() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED);
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	public org.omg.CORBA.Any toAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		Tech_Alarm_TTDThresholdHelper.insert(any, _data);
		return any;
	}

	@Override
	public int getAlarmType() {
		return Tech_Alarm_Base.TECH_ALARM_THRESHOLD;
	}

	@Override
	public void insertDataIntoAny(org.omg.CORBA.Any any) {
		itransport.Tech_Alarm_TTDThresholdHelper.insert(any, _data);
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

		String para = startTime + "|" + _data.reported_failure_class + "|" + "_data.alarmCode" + "|"
				+ _data.reported_by;
		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_ALARM_SEND, _data.alarm_id, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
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

		String para = startTime + "|" + _data.reported_failure_class + "|" + "_data.alarmCode" + "|"
				+ _data.reported_by;

		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_REMOVE_BUFFER, _data.alarm_id, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	@Override
	public boolean canBeRemoved() {
		return isUMHFlag_New() || isUMHFlag_Sent();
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
	 * allowSendToUMH, TTDThreshold alarm never send to UMH interface
	 * 
	 * @return boolean
	 */
	@Override
	public boolean allowSendToUMH() {
		return (_data.status.equals(Tech_Alarm_Base.STATUS_CLOSED)
				|| _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED))
				&& _data.UMH_send_flag.equalsIgnoreCase(UMH_SEND_STATUS_NOSEND);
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
	public UMHSend_Base getSendItem() {
		return new UMHSend_TTDThreshold_Item(_data);
	}

	public static boolean isTTDThresholdAlarm(String equipment_id, String problem_code) {
		String class_id = GlobalVars.getClassID(equipment_id);
		return "TTD".equalsIgnoreCase(class_id)
				&& TTDThresholdHandling.THRESHOLD_PROBLEM_CODE.equalsIgnoreCase(problem_code);
	}

	@Override
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarm_id };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_Threshold(id);
		return true;
	}

	/**
	 * needSendCloseToUMH
	 * 
	 * @return boolean
	 */
	@Override
	public boolean needSendCloseToUMH() {
		return false;
	}

}
