package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_Equipment;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_EA_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.equipment.EquipmentClassifier;

public class Tech_Alarm_EA_Item extends Tech_Alarm_Base {

	private itransport.Tech_Alarm_EA _data;

	public itransport.Tech_Alarm_EA getData() {
		return _data;
	}

	@Override
	public boolean passFilter() {
		return Filter_Setting.passFilter(_data);
	}

	public int sendAckToEA() {
		String systemID = GlobalVars.ITS_EA;

		if (_data.alarmID.startsWith(GlobalVars.ITS_EA)) {
			systemID = GlobalVars.ITS_EA;
		} else if (_data.alarmID.startsWith(GlobalVars.ITS_PGS)) {
			systemID = GlobalVars.ITS_PGS;
		} else if (_data.alarmID.startsWith(GlobalVars.ITS_RCS)) {
			systemID = GlobalVars.ITS_RCS;
		} else {
			log.error("Invalid Failure class. Cannot get systemID, alarm ID = " + _data.alarmID);
			return GlobalVars.RETURN_FAILED;
		}

		return CorbaClientEA.OI_EA_Tech_Alarm_Ack(systemID, _data.alarmID);
	}

	@Override
	public boolean sendToAllCCMs() {
		CorbaEventChannel.sendToAllCCM(_data);
		return true;
	}

	@Override
	public int getAlarmType() {
		return Tech_Alarm_Base.TECH_ALARM_EA;
	}

	@Override
	protected String createID() {
		return Tech_Alarm_Base.ORIGIN_EA + "_" + _data.equipID + "_" + _data.alarmCode;
	}

	@Override
	public String getID() {
		return _data.alarmID;
	}

	protected String equipmentID() {
		return _data.equipID;
	}

	@Override
	public void appendZoneID() {
		_data.zoneId = DB_ZoneEquip.getEAZoneID(_data.equipID);
	}

	private void appendDescription() {
		if ("".equals(_data.desc)) {
			_data.desc = DB_Alarm_Desc.getDesc(_data.equipID, _data.alarmCode);
			log.info("appendDescription. ID = " + _data.equipID + ", alarm code = " + _data.alarmCode + "description ="
					+ _data.desc);
		}

		if (_data.desc == null) {
			log.warn("appendDescription. description is null");
			_data.desc = DB_Alarm_Desc.getDescFromDB(_data.equipID, _data.alarmCode);
		}
	}

	@Override
	public boolean sendToAllCCMsClose() {
		CorbaEventChannel.sendCloseToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsAck() {
		CorbaEventChannel.sendAckToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsReplace() {
		CorbaEventChannel.sendReplaceToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsCloseWithoutAck() {
		CorbaEventChannel.sendCloseWithoutAckToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsDelete() {
		CorbaEventChannel.sendDeleteToAllCCM(_data.alarmID);
		return true;
	}

	@Override
	public boolean saveToHisDB() {
		try {
			DB_His_Tech_Alarm.save(_data, _user_profile);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("EA Alarm Save to History DB Failed, alarm_id=" + this.getID());
			return false;
		}
	}

	@Override
	public boolean saveToDB() {
		if (_saved) {
			deleteFromDB();
		}

		try {
			log.debug("Tech_Alarm_EA_Item.saveToDB() EA Alarm Save to DB");
			DB_Tech_Alarm.save(_data);
			_saved = true;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("EA Alarm Save to DB Failed, alarm_id=" + this.getID());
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
			DB_Tech_Alarm.delete(_data.alarmID);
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
	}

	@Override
	public void insertDataIntoAny(org.omg.CORBA.Any any) {
		itransport.Tech_Alarm_EAHelper.insert(any, _data);
	}

	@Override
	public void setStatusToOpen() {
		_data.status = Tech_Alarm_Base.EA_STATUS_RAISED;
	}

	@Override
	public void setStatusToAcknowledged() {
		_data.status = Tech_Alarm_Base.EA_STATUS_ACKNOWLEDGED;
		if (_data.ackDate == 0) {
			_data.ackDate = System.currentTimeMillis();
		}
	}

	@Override
	public boolean isAcknowledged() {
		return _data.status == Tech_Alarm_Base.EA_STATUS_ACKNOWLEDGED;
	}

	@Override
	public void setStatusToClose() {
		_data.status = Tech_Alarm_Base.EA_STATUS_CLEARED;

		if (_data.clearDate == 0)
			_data.clearDate = System.currentTimeMillis();

	}

	@Override
	public boolean isClosed() {
		return _data.status == Tech_Alarm_Base.EA_STATUS_CLEARED;
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	@Override
	public void setAlarmID(String alarm_id) {
		_data.alarmID = alarm_id;
	}

	@Override
	public void updateUMHRelatedFields() {
		try {
			DB_Tech_Alarm.updateCommFields(_data);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	/**
	 * allowSendToUMH
	 * 
	 * @return boolean
	 */
	@Override
	public boolean allowSendToUMH() {
		return ((_data.status == Tech_Alarm_Base.EA_STATUS_CLEARED
				|| _data.status == Tech_Alarm_Base.EA_STATUS_ACKNOWLEDGED)
				&& _data.UMH_send_flag.equalsIgnoreCase(UMH_SEND_STATUS_NOSEND));

	}

	public long getDetectionTime() {
		return _data.detTime;
	}

	/**
	 * Called by CorbaServerIW.CO_UMH_SendEAAlarm
	 * 
	 * @param data
	 */
	public Tech_Alarm_EA_Item(itransport.Tech_Alarm_EA data) {
		_data = data;

		if (_data.reported_failure_class.isEmpty()) {
			_data.reported_failure_class = GlobalVars.getClassID_EA(data.equipID);
		}

		if (_data.failureClass.isEmpty()) {
			_data.failureClass = GlobalVars.getClassID_EA(data.equipID);
		}

		if (_data.UMH_send_flag.trim().equals("")) {
			_data.UMH_send_flag = UMH_SEND_STATUS_NOSEND;
		}

		if (EquipmentClassifier.isEAEquipment(_data.failureClass))
			setOrigin(Tech_Alarm_Base.UMH_ORIGIN_EA);
		else if (EquipmentClassifier.isPGSEquipment(_data.failureClass))
			setOrigin(Tech_Alarm_Base.UMH_ORIGIN_PGS);
		else if (EquipmentClassifier.isRCSEquipment(_data.failureClass))
			setOrigin(Tech_Alarm_Base.UMH_ORIGIN_RCS);
		else
			log.warn("Unknown failureClass: " + _data.failureClass);

		appendZoneID();
		appendDescription();

		log.debug("itransport.Tech_Alarm_EA_Item = " + _data.toString());
	}

	public Tech_Alarm_EA_Item(itransportEA.Tech_Alarm_EA data) {
		_data = new itransport.Tech_Alarm_EA();

		_data.alarmID = data.alarm_id;
		_data.alarmCode = Integer.parseInt(data.alarmCode);
		_data.equipID = data.equipmentId;

		if (_data.reported_failure_class.isEmpty()) {
			_data.reported_failure_class = GlobalVars.getClassID_EA(data.equipmentId);
		}

		_data.failureClass = data.failure_class;

		if (_data.failureClass.isEmpty()) {
			_data.failureClass = GlobalVars.getClassID_EA(data.equipmentId);
		}

		_data.detTime = data.detectDate;
		_data.status = Short.valueOf(data.status);
		_data.ackDate = data.ackDate;
		_data.clearDate = data.clearDate;
		_data.UMH_send_flag = "N";
		_data.problem_code = GlobalVars
				.ChangeNull(DB_Alarm_Desc.getUMHProblemCodeForEA(_data.failureClass, Integer.parseInt(data.alarmCode)));

		if (data.status.equals("")) {
			_data.status = Short.valueOf(Tech_Alarm_Base.STATUS_OPEN);
		} else {
			_data.status = Short.valueOf(data.status);
		}

		if (_data.status == Tech_Alarm_Base.EA_STATUS_CLEARED) {
			_data.clearDate = data.clearDate;
		}

		if (EquipmentClassifier.isEAEquipment(_data.failureClass))
			setOrigin(Tech_Alarm_Base.UMH_ORIGIN_EA);
		else if (EquipmentClassifier.isPGSEquipment(_data.failureClass))
			setOrigin(Tech_Alarm_Base.UMH_ORIGIN_PGS);
		else if (EquipmentClassifier.isRCSEquipment(_data.failureClass))
			setOrigin(Tech_Alarm_Base.UMH_ORIGIN_RCS);
		else
			log.warn("Unknown failureClass: " + _data.failureClass);

		appendZoneID();
		appendDescription();

		log.debug("itransportEA.Tech_Alarm_EA_Item = " + _data.toString());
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
		String startTime = f.format(new Date(_data.detTime));

		String para = startTime + "|" + _data.reported_failure_class + "|" + _data.alarmCode + "|" + _data.reported_by;

		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_REMOVE_BUFFER, _data.alarmID, para); // cmdkey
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
		String startTime = f.format(new Date(_data.detTime));

		String para = startTime + "|" + _data.reported_failure_class + "|" + _data.alarmCode + "|" + _data.reported_by;
		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_ALARM_SEND, _data.alarmID, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	// if the alarm is not sent to or already sent to UMH, it can be removed
	// if it is waiting, can not remove
	// if it is not acknowledged, it cannot be removed
	@Override
	public boolean canBeRemoved() {
		boolean ret = (isUMHFlag_New() || isUMHFlag_Sent());
		return ret;
	}

	/**
	 * setDupAlarmConfirmed
	 */
	@Override
	public void UMHDupAlarm() {
		_data.dup = true;
	}

	/**
	 * notifyUMHSendSuccess
	 * 
	 * @return boolean
	 */
	@Override
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarmID };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_EA(id);
		return true;
	}

	/**
	 * needSendCloseToUMH
	 * 
	 * @return boolean
	 */
	// ver 6.23
	@Override
	public boolean needSendCloseToUMH() {
		return true;
	}

	@Override
	public UMHSend_Base getSendItem() {
		return new UMHSend_EA_Item(_data);
	}

	static public void setGISFlag(itransport.Tech_Alarm_EA data) {
		Logger.getLogger(Tech_Alarm_EA_Item.class).info("Tech_Alarm_EA_Item.setGISFlag, alarm_id=" + data.alarmID);
		try {
			String gis_alarm_code = "0";

			if (data.status != 2) {
				gis_alarm_code = "1";
			}

			DB_Equipment.setAlarmValue_EA(data.equipID, gis_alarm_code);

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

	static public void resetGISFlag(itransport.Tech_Alarm_EA data) {
		try {
			if (data.alarmCode == Short.parseShort(TECH_ALARM_EA_STATUS_LINK_DOWN)) {
				DB_Equipment.setAlarmValue_EA_CONN(data.equipID, false);
			} else
				DB_Equipment.setAlarmValue_EA(data.equipID, String.valueOf(data.alarmCode));

		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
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
	public String getUser() {
		return _data.userId;
	}

	@Override
	public void setAckTime(long ackTime) {
		_data.ackDate = ackTime;
	}

	@Override
	public void setClearTime(long time) {
		_data.clearDate = time;
	}

	public void setOrigin(int origin) {
		_data.caller_Origin = (short) origin;
	}
}
