package itransport.oim.oie.alarm.reading;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import itransport.Reading_Alarm_STHelper;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.DB_His_Reading_Alarm;
import itransport.oim.oie.db.ope.DB_Equipment;
import itransport.oim.oie.db.ope.DB_Reading_Alarm;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_ST_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents a ST reading alarm
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: STEE
 * </p>
 * 
 * @author Yang xiaobo
 * @version dec 2006
 */

public class Reading_Alarm_ST_Item extends Reading_Alarm_Base {
	private final itransport.Reading_Alarm_ST _data;

	public Reading_Alarm_ST_Item(itransport.Reading_Alarm_ST data) {
		_data = data;

		if (_data.alarm_id == null || _data.alarm_id.isEmpty()) {
			_data.alarm_id = createID();
		}

		if ("".equals(_data.status)) {
			_data.status = Reading_Alarm_Base.STATUS_OPEN;
		}

		if ("1".equals(_data.status)) {
			_data.status = Reading_Alarm_Base.STATUS_OPEN;
		}

		if (_data.status.equals("2") && (_data.ackTime != 0)) {
			_data.status = Tech_Alarm_Base.STATUS_CLOSED;
		}

		if (_data.status.equals("2") && (_data.ackTime == 0)) {
			_data.status = Tech_Alarm_Base.STATUS_OPEN;
		}

		if ("".equals(_data.reported_failure_class)) {
			_data.reported_failure_class = GlobalVars.getClassID(_data.equipmentId);
		}

		if (_data.UMH_send_flag.trim().equals("")) {
			_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_NOSEND;
		}

		appendDescription();
	}

	public void setAlarmID(String alarm_id) {
		_data.alarm_id = alarm_id;
	}

	@Override
	public String equipmentID() {
		return _data.equipmentId;
	}

	@Override
	public void setUser(UserProfile user_profile) {
		_user_profile = user_profile;
		_data.userId = _user_profile.getUserID();
	}

	@Override
	public boolean passFilter() {
		return Filter_Setting.passFilter(_data);
	}

	public boolean sendAckToST() {

		CorbaClientST.OS_Reading_Alarm_Ack(_data.equipmentId, _data.reported_failure_class, _data.alarmCode);
		return true;
	}

	@Override
	public boolean saveToHisDB() {
		try {
			DB_His_Reading_Alarm.save(_data, _user_profile);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("Save To History DB Failed, alarm_id=" + _data.alarm_id);
			return false;
		}
	}

	@Override
	public void appendDescription() {
		if ("".equals(_data.alarm_description)) {
			try {
				_data.alarm_description = DB_UMH_ProblemCode.getDesc_ST(_data.reported_failure_class, _data.alarmCode);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
				_data.alarm_description = "N/A";
			}
		}

	}

	@Override
	public void setStatusToOpen() {
		_data.status = Reading_Alarm_Base.STATUS_OPEN;
	}

	@Override
	public void setStatusToACK() {
		_data.status = Reading_Alarm_Base.STATUS_ACKED;
		_data.ackTime = System.currentTimeMillis();
	}

	@Override
	public void setStatusToClose() {
		_data.status = Reading_Alarm_Base.STATUS_CLOSED;
		_data.clearTime = System.currentTimeMillis();
		resetGISFlag();
	}

	@Override
	protected String createID() {
		return _data.tunnelName + "_" + _data.equipmentId + "_" + _data.alarmCode;
	}

	@Override
	public String getID() {
		return _data.alarm_id;
	}

	@Override
	public long getAckTime() {
		return _data.ackTime;
	}

	// public void InformAllIWsOfDeletion() {
	// CorbaEventChannel.informDeleteion(_data);
	// }

	@Override
	public void sendToAllCCMs() {
		CorbaEventChannel.sendReadingAlarmNewToAllIW(_data);
	}

	@Override
	public void sendAckToAllCCMs() {
		CorbaEventChannel.sendReadingAlarmAckToAllCCMs(_data);
	}

	@Override
	public void sendCloseToAllCCMs() {
		CorbaEventChannel.sendReadingAlarmCloseToAllCCMs(_data);
	}

	@Override
	public void sendCloseWithoutAckToAllCCMs() {
		CorbaEventChannel.sendReadingAlarmCloseToAllCCMs(_data);
	}

	@Override
	public void sendToAllCCMsReplace() {
		CorbaEventChannel.sendReadingAlarmReplaceToAllIW(_data);
	}

	@Override
	public String toString() {
		return "data=" + _data.toString();
	}

	@Override
	public org.omg.CORBA.Any toAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		Reading_Alarm_STHelper.insert(any, _data);
		return any;
	}

	@Override
	public int getAlarmType() {
		return Reading_Alarm_Base.TYPE_ST_ALARM;
	}

	@Override
	public boolean isClosed() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_CLOSED);
	}

	@Override
	public void setStatus(String status) {
		_data.status = status;
	}

	@Override
	public boolean saveToDB() {
		if (_saved) {
			deleteFromDB();

		}
		try {
			DB_Reading_Alarm.saveST(_data);
			_saved = true;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("Save To DB Failed, alarm_id=" + _data.alarm_id);
			return false;
		}
	}

	@Override
	public boolean updateClearTimeToDB() {
		try {
			DB_Reading_Alarm.updateClearTime(_data);
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	@Override
	public boolean deleteFromDB() {
		try {
			DB_Reading_Alarm.delete(_data.alarm_id);
			_saved = false;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	@Override
	public boolean isAcknowledged() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED);
	}

	@Override
	public long getClearTime() {
		return _data.clearTime;
	}

	@Override
	public void setClearTime(long clearTime) {
		_data.clearTime = clearTime;
	}

	@Override
	public UMHSend_Base getSendItem() {
		return new UMHSend_ST_Item(_data);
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

	// if the alarm is not sent to or already sent to UMH, it can be removed
	// if it is waiting, can not remove
	@Override
	public boolean canBeRemoved() {
		return isUMHFlag_New() || isUMHFlag_Sent();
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
			DB_Reading_Alarm.updateCommFields(_data);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	@Override
	public boolean allowSendToUMH() {
		return (_data.status.equals(Tech_Alarm_Base.STATUS_CLOSED)
				|| _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED))
				&& _data.UMH_send_flag.equalsIgnoreCase(Tech_Alarm_Base.UMH_SEND_STATUS_NOSEND);
	}

	/**
	 * needSendCloseToUMH
	 * 
	 * @return boolean
	 */
	@Override
	public boolean needSendCloseToUMH() {
		// ver 6.23
		// return _data.equipmentId.startsWith("ax");
		return true;
	}

	@Override
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarm_id };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_PMCS(id);
		return true;
	}

	@Override
	public void updateGISDB() {
		try {

			DB_Equipment.setAlarmValue_ST(_data.equipmentId, false);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	static public void resetGISFlag(itransport.Reading_Alarm_ST data) {
		try {

			DB_Equipment.setAlarmValue_ST(data.equipmentId, false);
			if (isFireAlarm(data)) {
				DB_Equipment.setFireAlarmValue_ST(data.equipmentId, false);
			}

		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	static public void setGISFlag(itransport.Reading_Alarm_ST data) {
		try {
			DB_Equipment.setAlarmValue_ST(data.equipmentId, true);

			if (isFireAlarm(data)) {
				DB_Equipment.setFireAlarmValue_ST(data.equipmentId, true);
			}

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

	static protected boolean isFireAlarm(itransport.Reading_Alarm_ST data) {
		if (data.alarmCode.startsWith("FIRE-")) {
			return true;
		}
		return false;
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
	public boolean updateClearToDB() {
		try {
			DB_Reading_Alarm.updateClear(_data);
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

}
