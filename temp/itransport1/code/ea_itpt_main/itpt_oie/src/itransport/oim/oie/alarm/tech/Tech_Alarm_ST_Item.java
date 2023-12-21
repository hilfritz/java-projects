package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Logger;

import itransport.Tech_Alarm_ST;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_Equipment;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_ST_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: STEE-InfoComm
 * </p>
 * 
 * @author Yang xiaobo
 */

public class Tech_Alarm_ST_Item extends Tech_Alarm_Base {

	private static Logger log = Logger.getLogger(Tech_Alarm_ST_Item.class);

	private final Tech_Alarm_ST _data;

	public Tech_Alarm_ST_Item(Tech_Alarm_ST data) {
		_data = data;
		if (_data.alarm_id == null || _data.alarm_id.isEmpty()) {
			_data.alarm_id = createID();
		}
		if (_data.status.equals("")) {
			_data.status = Tech_Alarm_Base.STATUS_OPEN;
		}

		if (_data.status.equals("1")) {
			_data.status = Tech_Alarm_Base.STATUS_OPEN;
		}

		if (_data.status.equals("2") && (_data.ackDate != 0)) {
			_data.status = Tech_Alarm_Base.STATUS_CLOSED;
		}

		if (_data.status.equals("2") && (_data.ackDate == 0)) {
			_data.status = Tech_Alarm_Base.STATUS_OPEN;
		}

		if (_data.ackDate != 0) {
			_data.status = Tech_Alarm_Base.STATUS_ACKNOWLEDGED;
		}

		if (_data.UMH_send_flag.trim().equals("")) {
			_data.UMH_send_flag = UMH_SEND_STATUS_NOSEND;
		}

		appendZoneID();
		appendDescription();
	}

	/**
	 * getAlarmType
	 * 
	 * @return int
	 */
	@Override
	public int getAlarmType() {
		return Tech_Alarm_Base.TECH_ALARM_ST;
	}

	/**
	 * appendZoneID
	 */
	@Override
	public void appendZoneID() {
		// No need to append zone ID as zone ID is set by ST Interface
	}

	/**
	 * createID
	 * 
	 * @return String
	 */
	@Override
	protected String createID() {
		if (_data.tunnelName.isEmpty()) {
			// Alarm not specific to a tunnel
			return "ST_" + _data.equipmentId + "_" + _data.alarmCode; // problem_code;

		} else {
			return _data.tunnelName + "_" + _data.equipmentId + "_" + _data.alarmCode; // problem_code;
		}
	}

	public Tech_Alarm_ST getSTData() {
		return _data;
	}

	@Override
	public String getID() {
		return _data.alarm_id;
	}

	public String getAlarmCode() {
		return _data.alarmCode;
	}

	@Override
	public void setAlarmID(String alarm_id) {
		_data.alarm_id = alarm_id;
	}

	@Override
	public boolean saveToHisDB() {
		try {
			DB_His_Tech_Alarm.save(_data, _user_profile);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("ST Alarm Save to History DB Failed, alarm_id=" + this.getID());
			return false;
		}
	}

	@Override
	public boolean saveToDB() {
		if (_saved) {
			deleteFromDB();
		}

		try {
			DB_Tech_Alarm.saveST(_data);
			_saved = true;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("ST Alarm Save to DB Failed, alarm_id=" + this.getID());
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
	public void setUser(UserProfile user_profile) {
		_user_profile = user_profile;
		_data.userId = _user_profile.getUserID();
	}

	@Override
	public String getUser() {
		return _data.userId;
	}

	@Override
	public long getAckTime() {
		return _data.ackDate;
	}

	@Override
	public long getClearTime() {
		return _data.clearDate;
	}

	@Override
	public void setClearTime(long time) {
		_data.clearDate = time;
	}

	@Override
	public boolean sendToAllCCMs() {
		CorbaEventChannel.sendToAllCCM_ST(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsClose() {
		CorbaEventChannel.sendCloseToAllCCM_ST(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsDelete() {
		CorbaEventChannel.sendDeleteToAllCCM(_data.alarm_id);
		return true;
	}

	@Override
	public boolean sendToAllCCMsAck() {
		CorbaEventChannel.sendAckToAllCCM_ST(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsCloseWithoutAck() {
		CorbaEventChannel.sendCloseWithoutAckToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsReplace() {
		CorbaEventChannel.sendUpdateToAllCCM_ST(_data);
		return true;
	}

	@Override
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarm_id };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_ST(id);
		return true;
	}

	@Override
	public void insertDataIntoAny(org.omg.CORBA.Any any) {
		itransport.Tech_Alarm_STHelper.insert(any, _data);
	}

	@Override
	public void setStatusToOpen() {
		_data.status = Tech_Alarm_Base.STATUS_OPEN;
	}

	@Override
	public void setStatusToAcknowledged() {
		_data.status = Tech_Alarm_Base.STATUS_ACKNOWLEDGED;
		_data.ackDate = System.currentTimeMillis();
	}

	@Override
	public void setAckTime(long ackTime) {
		_data.ackDate = ackTime;
	}

	@Override
	public boolean isAcknowledged() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED);
	}

	@Override
	public void setStatusToClose() {
		_data.status = Tech_Alarm_Base.STATUS_CLOSED;
		_data.clearDate = System.currentTimeMillis();
		resetGISFlag();
	}

	@Override
	public boolean isClosed() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_CLOSED);
	}

	@Override
	public boolean passFilter() {
		return Filter_Setting.passFilter(_data);
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	private void appendDescription() {
		if ("".equals(_data.desc)) {
			try {
				_data.desc = DB_UMH_ProblemCode.getDesc_ST(_data.failure_class, _data.problem_code);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
				_data.desc = "N/A";
			}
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

		String para = startTime + "|" + _data.reported_failure_class + "|" + _data.failure_class + "|"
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

		String para = startTime + "|" + _data.reported_failure_class + "|" + _data.failure_class + "|"
				+ _data.reported_by;

		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_REMOVE_BUFFER, _data.alarm_id, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	// for alarm never send to UMH, it can be removed
	@Override
	public boolean canBeRemoved() {
		return isUMHFlag_New() || isUMHFlag_Sent();
	}

	/**
	 * isError
	 * 
	 * @return boolean
	 */
	@Override
	public boolean isUMHFlag_Error() {
		return Tech_Alarm_Base.UMH_SEND_STATUS_ERROR.equalsIgnoreCase(_data.UMH_send_flag);
	}

	/**
	 * isNoSend
	 * 
	 * @return boolean
	 */
	@Override
	public boolean isUMHFlag_New() {
		return Tech_Alarm_Base.UMH_SEND_STATUS_NOSEND.equalsIgnoreCase(_data.UMH_send_flag);
	}

	/**
	 * isSent
	 * 
	 * @return boolean
	 */
	@Override
	public boolean isUMHFlag_Sent() {
		return Tech_Alarm_Base.UMH_SEND_STATUS_SENT.equalsIgnoreCase(_data.UMH_send_flag);
	}

	/**
	 * isWait
	 * 
	 * @return boolean
	 */
	@Override
	public boolean isUMHFlag_Wait() {
		return Tech_Alarm_Base.UMH_SEND_STATUS_WAIT.equalsIgnoreCase(_data.UMH_send_flag);
	}

	/**
	 * setError
	 */
	@Override
	public void setUMHFlag_Error() {
		_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_ERROR;
	}

	/**
	 * setNosend
	 */
	@Override
	public void setUMHFlag_New() {
		_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_NOSEND;
	}

	/**
	 * setSent
	 */
	@Override
	public void setUMHFlag_Sent() {
		_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_SENT;
	}

	/**
	 * setWait
	 */
	@Override
	public void setUMHFlag_Wait() {
		_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_WAIT;
	}

	/**
	 * allowSendToUMH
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
		return new UMHSend_ST_Item(_data);
	}

	@Override
	public boolean needSendCloseToUMH() {
		return true;
	}

	public int sendAckToST() {
		return CorbaClientST.OS_Tech_Alarm_Ack(_data.equipmentId, _data.failure_class, _data.alarmCode);
	}

	static public void resetGISFlag(Tech_Alarm_ST data) {
		try {
			// If the alarm is because of a link failure, no need to update the GIS tables
			if (data.alarmCode.equals("ST_LNK")) {
				return;
			}

			log.info("resetGISFlag for " + data.equipmentId + " - " + data.alarm_id + "," + data.alarmCode);
			if (data.alarmCode.equalsIgnoreCase("NMS-COM-ERR")) {
				DB_Equipment.setAlarmValue_ST_CONN(data.equipmentId, false);
			} else {
				DB_Equipment.setAlarmValue_ST(data.equipmentId, false);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	static public void setGISFlag(Tech_Alarm_ST data) {
		try {
			// If the alarm is because of a link failure, no need to update the GIS tables
			if (data.alarmCode.equals("ST_LNK")) {
				return;
			}

			log.info("setGISFlag for " + data.equipmentId + " - " + data.alarm_id + "," + data.alarmCode);
			if (data.alarmCode.equalsIgnoreCase("NMS-COM-ERR")) {
				DB_Equipment.setAlarmValue_ST_CONN(data.equipmentId, true);
			} else
				DB_Equipment.setAlarmValue_ST(data.equipmentId, true);

		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void setGISFlag() {
		setGISFlag(_data);
	}

	public void resetGISFlag() {
		resetGISFlag(_data);
	}

	public String equipmentID() {
		return _data.equipmentId;
	}

}
