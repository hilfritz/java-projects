package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.omg.CORBA.Any;

import itransport.Tech_Alarm_Itpt;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.umh.DB_Hist_UMH_Callin_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_ItptCallin_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;

public class Tech_Alarm_ItptCallin_Item extends Tech_Alarm_Base {
	private Tech_Alarm_Itpt _data;

	public Tech_Alarm_ItptCallin_Item(UserProfile user_profile, Tech_Alarm_Itpt data) {

		_user_profile = user_profile;

		if (data.failureClass.isEmpty()) {
			data.failureClass = data.reported_failure_class;
		}

		_data = data;

		if (_data.UMH_send_flag.trim().equals("")) {
			_data.UMH_send_flag = UMH_SEND_STATUS_NOSEND;
		}

		_data.status = Tech_Alarm_Base.STATUS_ACKNOWLEDGED;
		appendDescription();
	}

	@Override
	public int getAlarmType() {
		return Tech_Alarm_Base.TECH_ALARM_ITPT_CALLIN;
	}

	@Override
	public void setUser(UserProfile user_profile) {
		_user_profile = user_profile;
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
	public void setAckTime(long time) {
		_data.ackDate = time;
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
	public void appendZoneID() {
		_data.zoneId = DB_ZoneEquip.getEAZoneID(_data.equipID);
	}

	@Override
	protected String createID() {
		return Tech_Alarm_Base.UMH_ORIGIN_EA + "_" + _data.equipID + "_" + _data.alarmCode;
	}

	@Override
	public boolean saveToHisDB() {
		try {
			DB_Hist_UMH_Callin_Tech_Alarm.saveItptCallin(_data, _user_profile);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("ST Callin Alarm Save to History DB Failed, alarm_id=" + this.getID());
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
	public boolean saveToDB() {
		if (_saved) {
			deleteFromDB();
		}

		try {
			DB_Tech_Alarm.saveItptCallin(_data);
			_saved = true;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("Itpt Callin Alarm Save to DB Failed, alarm_id=" + this.getID());
			return false;
		}
	}

	@Override
	public boolean deleteFromDB() {
		try {
			DB_Tech_Alarm.delete(_data.alarmID);
			_saved = false;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	@Override
	public boolean sendToAllCCMs() {
		CorbaEventChannel.sendToAllCCM_ItptCallin(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsClose() {
		CorbaEventChannel.sendCloseToAllCCM_ItptCallin(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsAck() {
		CorbaEventChannel.sendAckToAllCCM_ItptCallin(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsReplace() {
		CorbaEventChannel.sendUpdateToAllCCM_ItptCallin(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsCloseWithoutAck() {
		CorbaEventChannel.sendUpdateToAllCCM_ItptCallin(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsDelete() {
		CorbaEventChannel.sendDeleteToAllCCM(_data.alarmID);
		return true;
	}

	@Override
	public String getID() {
		return _data.alarmID;
	}

	@Override
	public void setAlarmID(String alarm_id) {
		_data.alarmID = alarm_id;

	}

	@Override
	public String toString() {
		return _data.toString();
	}

	@Override
	public void insertDataIntoAny(Any any) {
		itransport.Tech_Alarm_ItptHelper.insert(any, _data);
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
	public boolean isAcknowledged() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED);
	}

	@Override
	public void setStatusToClose() {
		_data.status = Tech_Alarm_Base.STATUS_CLOSED;
		_data.clearDate = System.currentTimeMillis();

	}

	@Override
	public boolean isClosed() {
		return _data.status == Tech_Alarm_Base.STATUS_CLOSED;
	}

	@Override
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarmID };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_ST(id);
		return true;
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
		return new UMHSend_ItptCallin_Item(_data);
	}

	@Override
	public boolean allowSendToUMH() {
		return (_data.status.equals(Tech_Alarm_Base.STATUS_CLOSED)
				|| _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED))
				&& _data.UMH_send_flag.equalsIgnoreCase(UMH_SEND_STATUS_NOSEND);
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
	public void setUMHFlag_Sent() {
		_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_SENT;
	}

	@Override
	public boolean isUMHFlag_Sent() {
		return Tech_Alarm_Base.UMH_SEND_STATUS_SENT.equalsIgnoreCase(_data.UMH_send_flag);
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
	public void setUMHFlag_Error() {
		_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_ERROR;

	}

	@Override
	public boolean isUMHFlag_Error() {
		return Tech_Alarm_Base.UMH_SEND_STATUS_ERROR.equalsIgnoreCase(_data.UMH_send_flag);
	}

	@Override
	public boolean canBeRemoved() {
		return isUMHFlag_New() || isUMHFlag_Sent();
	}

	@Override
	public void logUMHSend(UserProfile user_profile) {
		// Operator command logged into HIST_OPE_CMD_LOG with cmd type =
		// UMH_ALARM_SEND
		// cmd key = alarm id, cmd para = <alarm start time yyyymmddhhmmss>|
		// <reported failure class>|<reported problem code>|<reported by>
		final String format = "yyyyMMddHH:mm:ss";
		SimpleDateFormat f = new SimpleDateFormat(format);
		String startTime = f.format(new Date(_data.detTime));

		String para = startTime + "|" + _data.reported_failure_class + "|" + _data.reported_failure_class + "|"
				+ _data.reported_by;
		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_ALARM_SEND, _data.alarmID, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	@Override
	public void logUMHCancelSend(UserProfile user_profile) {
		// Operator command logged into HIST_OPE_CMD_LOG with cmd type =
		// REMOVE_BUFFER
		// cmd key = alarm id, cmd para = <alarm start time yyyymmddhhmmss>|
		// <reported failure class>|<reported problem code>|<reported by>
		final String format = "yyyyMMddHH:mm:ss";
		SimpleDateFormat f = new SimpleDateFormat(format);
		String startTime = f.format(new Date(_data.detTime));

		String para = startTime + "|" + _data.reported_failure_class + "|" + _data.reported_failure_class + "|"
				+ _data.reported_by;

		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_REMOVE_BUFFER, _data.alarmID, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	@Override
	public void UMHDupAlarm() {
		_data.dup = true;
	}

	@Override
	public boolean needSendCloseToUMH() {
		return true;
	}

	private void appendDescription() {
		if ("".equals(_data.desc)) {
			try {
				_data.desc = DB_UMH_ProblemCode.getDesc_Itpt(_data.failureClass, _data.alarmCode);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
				_data.desc = "N/A";
			}
		}
	}
}
