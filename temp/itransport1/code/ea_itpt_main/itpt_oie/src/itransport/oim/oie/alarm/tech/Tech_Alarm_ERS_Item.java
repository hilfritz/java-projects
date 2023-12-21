package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;

import itransport.Tech_Alarm_ERS;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientERS;
import itransport.oim.oie.db.gis.DB_GIS_VMS_Attr;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_Equipment;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.intf.umh.UMHSend_Base;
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
 * @author H.B.
 * @version ver ERS
 */

public class Tech_Alarm_ERS_Item extends Tech_Alarm_Base {
	private static final String LINK_FAILURE_ALARM_ID = "ERS_ERS_IT_CLNK_ERS_LNK";

	private Tech_Alarm_ERS _data;

	public Tech_Alarm_ERS_Item(Tech_Alarm_ERS data) {
		_data = data;
		_data.alarm_id = createID();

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

		// ERS alarm will not send to UMH
		_data.UMH_send_flag = UMH_SEND_STATUS_NOSEND;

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
		return Tech_Alarm_Base.TECH_ALARM_ERS;
	}

	/**
	 * appendZoneID
	 */
	@Override
	public void appendZoneID() {
		try {
			_data.zoneId = DB_GIS_VMS_Attr.getERSZoneID(_data.equipmentId);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

	}

	/**
	 * createID
	 * 
	 * @return String
	 */
	@Override
	protected String createID() {
		return Tech_Alarm_Base.ORIGIN_ERS + "_" + _data.equipmentId + "_" + _data.alarmCode; // problem_code;
	}

	public Tech_Alarm_ERS getERSData() {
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
			log.error("ERS Alarm Save to History DB Failed, alarm_id=" + this.getID());
			return false;
		}
	}

	@Override
	public boolean saveToDB() {
		if (_saved) {
			deleteFromDB();
		}

		try {
			DB_Tech_Alarm.saveERS(_data);
			_saved = true;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("ERS Alarm Save to DB Failed, alarm_id=" + this.getID());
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
		CorbaEventChannel.sendToAllCCM_ERS(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsClose() {
		CorbaEventChannel.sendCloseToAllCCM_ERS(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsDelete() {
		CorbaEventChannel.sendDeleteToAllCCM(_data.alarm_id);
		return true;
	}

	@Override
	public boolean sendToAllCCMsAck() {
		CorbaEventChannel.sendAckToAllCCM_ERS(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsCloseWithoutAck() {
		CorbaEventChannel.sendCloseWithoutAckToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsReplace() {
		CorbaEventChannel.sendUpdateToAllCCM_ERS(_data);
		return true;
	}

	@Override
	public boolean notifyUMHSendSuccess() {
		// String[] id = {_data.alarm_id};
		// CorbaEventChannel.notifyUMHAlarmSendSuccess_ST(id);
		return true;
	}

	@Override
	public void insertDataIntoAny(org.omg.CORBA.Any any) {
		itransport.Tech_Alarm_ERSHelper.insert(any, _data);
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
			if (_data.equipmentId.equalsIgnoreCase("ERS_IT_CLNK"))
				_data.desc = "Link failure";
			else
				_data.desc = DB_Alarm_Desc.getDesc(_data);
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
		/*
		 * final String format = "yyyyMMddHH:mm:ss"; SimpleDateFormat f = new
		 * SimpleDateFormat(format); String startTime = f.format(new
		 * Date(_data.detectDate));
		 * 
		 * String para = startTime + "|" + _data.reported_failure_class + "|" +
		 * _data.failure_class + "|" + _data.reported_by; try {
		 * DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(),
		 * user_profile.getIwID(), user_profile.getProfileID(),
		 * DB_His_Log.CMD_TYPE_UMH_ALARM_SEND, _data.alarm_id, para); //cmdkey } catch
		 * (SQLException e) { ErrorHandling.DBError(e); }
		 */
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
		/*
		 * final String format = "yyyyMMddHH:mm:ss"; SimpleDateFormat f = new
		 * SimpleDateFormat(format); String startTime = f.format(new
		 * Date(_data.detectDate));
		 * 
		 * String para = startTime + "|" + _data.reported_failure_class + "|" +
		 * _data.failure_class + "|" + _data.reported_by;
		 * 
		 * try { DB_His_Log.logOPECmd(System.currentTimeMillis(),
		 * user_profile.getUserID(), user_profile.getIwID(),
		 * user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_REMOVE_BUFFER,
		 * _data.alarm_id, para); //cmdkey } catch (SQLException e) {
		 * ErrorHandling.DBError(e); }
		 */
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

	public boolean isLinkFailure() {
		return _data.alarm_id.equals(LINK_FAILURE_ALARM_ID);
	}

	public static boolean isLinkFailure(String alarm_id) {
		return alarm_id.equals(LINK_FAILURE_ALARM_ID);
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
		return false;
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
		/*
		 * try { DB_Tech_Alarm.updateCommFields(_data); } catch (SQLException e) {
		 * ErrorHandling.DBError(e); }
		 */
	}

	@Override
	public UMHSend_Base getSendItem() {
		return null;
		// return new UMHSend_ERS_Item(_data);

	}

	@Override
	public boolean needSendCloseToUMH() {
		return false;
	}

	/**
	 * getLinkFailureID
	 * 
	 * @return String
	 */
	public static String getLinkFailureID() {
		return LINK_FAILURE_ALARM_ID;
	}

	public int sendAckToERS() {
		return CorbaClientERS.ERS_Tech_Alarm_Ack(_data.ackDate, _data.equipmentId, _data.alarmCode, _data.desc);
	}

	static public void resetGISFlag(Tech_Alarm_ERS data) {
		try {
			DB_Equipment.setAlarmValue_ERS(data.equipmentId, false);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	static public void setGISFlag(Tech_Alarm_ERS data) {
		try {
			DB_Equipment.setAlarmValue_ERS(data.equipmentId, true);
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

	protected String equipmentID() {
		return _data.equipmentId;
	}

}
