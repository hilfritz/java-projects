package itransport.oim.oie.alarm.reading;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import itransport.Reading_Alarm_FireHelper;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.DB_His_Reading_Alarm;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_Reading_Alarm;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_Fire_Item;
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
 * Description: The class to represents a fire alarm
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

public class Reading_Alarm_Fire_Item extends Reading_Alarm_Base {

	private final itransport.Reading_Alarm_Fire _data;

	public Reading_Alarm_Fire_Item(itransport.Reading_Alarm_Fire data) {
		_data = data;
		_data.alarm_id = createID();

		if ("".equals(_data.reported_failure_class))
			_data.reported_failure_class = GlobalVars.getClassID(_data.equipmentId);

		if ("".equals(_data.status))
			_data.status = Reading_Alarm_Base.STATUS_OPEN;

		if (_data.UMH_send_flag.trim().equals("")) {
			_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_NOSEND;
		}

		appendZoneID();
		appendDescription();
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

	public void appendZoneID() {

		_data.zoneId = DB_ZoneEquip.CTE_TUNNEL_ZONE_ID;
	}

	public boolean sendAckToEMAS() {

		// // Yang xiaobo Modified for dummy stf Alarm ,do not send ack to EMAS
		if (_data.alarmCode.equals("stf")) {
			log.info("sendAckToEMAS() Do not send dummy stf fire alarm to EMAS. Eqt ID=" + _data.equipmentId);
			return true;
		}
		// ////////////////////////////////////

		CorbaClientEMAS.OE_Technical_Alarm_ACK(_data.detectDate, _data.equipmentId, _data.alarmCode);
		return true;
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
	public long getClearTime() {
		return _data.clearTime;
	}

	@Override
	public void updateGISDB() {
		log.info("Reading_Alarm_Fire_Item.updateGISDB() Start, Eqt ID=" + _data.equipmentId);
		Integer class_no = RTAttribute_ClassID_Mapping.getClassNumber(GlobalVars.getClassID(_data.equipmentId));
		if (class_no != null) {
			RTAttribute_UpdateDB.processOne(_data.equipmentId, _data.alarmCode, "0", _data.detectDate,
					class_no.intValue());
		}
		log.info("Reading_Alarm_Fire_Item.updateGISDB() End, Eqt ID=" + _data.equipmentId);
	}

	@Override
	public void setClearTime(long clearTime) {
		_data.clearTime = clearTime;
	}

	public int getFireAreaID() {
		// format of equipment id=affir_XXX, eg: affir_405, here XXX is fire
		// area id
		int pos = _data.equipmentId.indexOf('_');
		if (pos != -1) {
			String temp = _data.equipmentId.substring(pos + 1);
			try {
				return Integer.parseInt(temp);
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} else {
			log.error("Wrong Fire Area ID for Equipment ID=" + _data.equipmentId);
		}
		return -1;
	}

	@Override
	public boolean saveToDB() {
		if (_saved) {
			deleteFromDB();

		}
		try {
			DB_Reading_Alarm.saveFire(_data);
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
	public boolean saveToHisDB() {
		try {
			DB_His_Reading_Alarm.save(_data, _user_profile);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("Save To histroy DB Failed, alarm_id=" + _data.alarm_id);
			return false;
		}
	}

	@Override
	protected String createID() {
		return Tech_Alarm_Base.ORIGIN_EMAS + "_" + _data.equipmentId + "_" + _data.alarmCode;
	}

	@Override
	public void appendDescription() {
		if ("".equals(_data.alarm_description))
			_data.alarm_description = DB_Alarm_Desc.getDesc(_data);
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
	// CorbaEventChannel.infor.informDeleteion(_data);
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
		Reading_Alarm_FireHelper.insert(any, _data);
		return any;
	}

	@Override
	public int getAlarmType() {
		return Reading_Alarm_Base.TYPE_FIRE_ALARM;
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
	}

	@Override
	public boolean isAcknowledged() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED);
	}

	@Override
	public UMHSend_Base getSendItem() {
		return new UMHSend_Fire_Item(_data);
	}

	// public Reading_Alarm_Fire_Item(Reading_Alarm_PMCS data) {
	// _data = new itransport.Reading_Alarm_Fire();
	// _data.ackTime = data.ackTime;
	// _data.alarmCode = data.alarmCode;
	// _data.alarm_description = data.alarm_description;
	//
	// _data.clearTime = data.clearTime;
	// _data.detectDate = data.detectDate;
	// _data.equipmentId = data.equipmentId;
	// _data.freeText = data.freeText;
	// _data.userId = data.userId;
	//
	// if("".equals(_data.status))
	// _data.status = Reading_Alarm_Base.STATUS_OPEN;
	//
	// _data.alarm_id = createID();
	// appendDescription();
	// }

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
		return true;
	}

	@Override
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarm_id };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_Fire(id);
		return true;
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
