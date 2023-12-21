package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Logger;

import itransport.Tech_Alarm_EMAS;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_RTAttribute_Alarm;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_EMAS_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.rtattr.RTAttribute_ClassID_Mapping;
import itransport.oim.oie.rtattr.RTAttribute_UpdateDB;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents an EMAS technical alarm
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

public class Tech_Alarm_EMAS_Item extends Tech_Alarm_Base {
	private final Tech_Alarm_EMAS _data;

	@Override
	public int getAlarmType() {
		return Tech_Alarm_Base.TECH_ALARM_EMAS;
	}

	@Override
	protected String createID() {
		return Tech_Alarm_Base.ORIGIN_EMAS + "_" + _data.equipmentId + "_" + _data.alarmCode;
	}

	@Override
	public String getID() {
		return _data.alarm_id;
	}

	public String equipmentID() {
		return _data.equipmentId;
	}

	@Override
	public void appendZoneID() {
		_data.zoneId = DB_ZoneEquip.getZoneID(_data.equipmentId);
	}

	private void appendDescription() {
		if ("".equals(_data.desc))
			_data.desc = DB_Alarm_Desc.getDesc(_data);
	}

	@Override
	public boolean sendToAllCCMs() {
		CorbaEventChannel.sendToAllCCM(_data);
		return true;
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
		CorbaEventChannel.sendDeleteToAllCCM(_data.alarm_id);
		return true;
	}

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
			log.error("EMAS Alarm Save to DB Failed, alarm_id=" + this.getID());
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

	public boolean sendAckToEMAS() {
		CorbaClientEMAS.OE_Technical_Alarm_ACK(_data.detectDate, _data.equipmentId, _data.alarmCode);
		return true;
	}

	@Override
	public void insertDataIntoAny(org.omg.CORBA.Any any) {
		itransport.Tech_Alarm_EMASHelper.insert(any, _data);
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
	}

	@Override
	public boolean isClosed() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_CLOSED);
	}

	@Override
	public boolean passFilter() {
		return Filter_Setting.passFilter(_data);
	}

	static public void updateGISDB(Tech_Alarm_EMAS data) {
		Logger log = Logger.getLogger(Tech_Alarm_EMAS_Item.class);
		log.info("Tech_Alarm_EMAS_Item.updateGISDB() Start, Eqt ID=" + data.equipmentId);
		Integer class_no = RTAttribute_ClassID_Mapping.getClassNumber(GlobalVars.getClassID(data.equipmentId));
		if (class_no != null) {
			RTAttribute_UpdateDB.processOne(data.equipmentId, data.alarmCode, "0", data.detectDate,
					class_no.intValue());
		}
		log.info("Tech_Alarm_EMAS_Item.updateGISDB() End, Eqt ID=" + data.equipmentId);
	}

	public void updateGISDB() {
		updateGISDB(_data);
	}

	static public void clearRTAttributeTable(Tech_Alarm_EMAS data) {
		Logger log = Logger.getLogger(Tech_Alarm_EMAS_Item.class);
		log.info("Tech_Alarm_EMAS_Item.clearRTAttributeTable() Start, Eqt ID=" + data.equipmentId);
		String class_id = GlobalVars.getClassID(data.equipmentId);
		if (class_id.equals("lus")) {
			// save alarmCode to table gis_tun_lus_attr
			String sql = "update gisdbo.gis_tun_lus_attr set " + data.alarmCode + " =? where EQT_ID=?";
			DB_RTAttribute_Alarm.updateTable(sql, 0, data.equipmentId);
		} else if (class_id.equals("vtr")) {
			// save alarmcode to table gis_fels_traffic_attr
			String sql = "update gisdbo.gis_fels_traffic_attr set " + data.alarmCode + " =? where EQT_ID=?";
			DB_RTAttribute_Alarm.updateTable(sql, 0, data.equipmentId);
		} else if (class_id.equals("det")) {
			// save alarmcode to table gis_fels_traffic_attr
			String sql = "update gisdbo.gis_fels_traffic_attr set " + data.alarmCode + " =? where EQT_ID=?";
			DB_RTAttribute_Alarm.updateTable(sql, 0, data.equipmentId);
		}
		log.info("Tech_Alarm_EMAS_Item.clearRTAttributeTable() End, Eqt ID=" + data.equipmentId);
	}

	public void clearRTAttributeTable() {
		clearRTAttributeTable(_data);
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	@Override
	public void setAlarmID(String alarm_id) {
		_data.alarm_id = alarm_id;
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
	public boolean allowSendToUMH() {
		return (_data.status.equals(Tech_Alarm_Base.STATUS_CLOSED)
				|| _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED))
				&& _data.UMH_send_flag.equalsIgnoreCase(UMH_SEND_STATUS_NOSEND);
	}

	public Tech_Alarm_EMAS_Item(Tech_Alarm_EMAS data) {
		_data = data;
		_data.alarm_id = createID();

		if ("".equals(_data.reported_failure_class))
			_data.reported_failure_class = GlobalVars.getClassID(_data.equipmentId);

		if (_data.status.equals("")) {
			_data.status = Tech_Alarm_Base.STATUS_OPEN;
		}

		if (_data.UMH_send_flag.trim().equals("")) {
			_data.UMH_send_flag = UMH_SEND_STATUS_NOSEND;
		}

		appendZoneID();
		appendDescription();

	}

	/**
	 * if the alarm is choosed to send to UMH, call this function to generate send
	 * data for UMH interface
	 * 
	 * @return UMHSend_Base
	 */
	@Override
	public UMHSend_Base getSendItem() {
		return new UMHSend_EMAS_Item(_data);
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

	/**
	 * notifyUMHSendSuccess
	 * 
	 * @return boolean
	 */
	@Override
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarm_id };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_EMAS(id);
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
		// return _data.equipmentId.startsWith("ax");
	}

}
