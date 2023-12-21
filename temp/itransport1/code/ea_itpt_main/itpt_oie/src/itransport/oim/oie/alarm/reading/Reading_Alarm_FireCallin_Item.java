package itransport.oim.oie.alarm.reading;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;

import itransport.Reading_Alarm_FireHelper;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.umh.DB_Hist_UMH_Reading_Alarm;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_Reading_Alarm;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_FireCallin_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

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
 * Company: CET
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */

public class Reading_Alarm_FireCallin_Item extends Reading_Alarm_Base {
	private static Logger log = Logger.getLogger(Reading_Alarm_FireCallin_Item.class);
	itransport.Reading_Alarm_Fire _data;

	public Reading_Alarm_FireCallin_Item(UserProfile user_profile, itransport.Reading_Alarm_Fire data) {
		_data = data;
		_user_profile = user_profile;

		if ("".equals(_data.status)) {
			_data.status = Reading_Alarm_Base.STATUS_ACKED;
			// for callin, the desc already filled by IW
		}

		if ("".equals(_data.reported_failure_class))
			_data.reported_failure_class = GlobalVars.getClassID(_data.equipmentId);

		if (_data.UMH_send_flag.trim().equals("")) {
			_data.UMH_send_flag = Tech_Alarm_Base.UMH_SEND_STATUS_NOSEND;
		}

		appendZoneID();
		appendDescription();
	}

	@Override
	public UMHSend_Base getSendItem() {
		return new UMHSend_FireCallin_Item(_data);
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

	@Override
	public long getAckTime() {
		return _data.ackTime;
	}

	/**
	 * createID
	 * 
	 * @return String
	 */
	@Override
	protected String createID() {
		return Reading_Alarm_Base.ORIGIN_FIRE_CALLIN + "_" + _data.equipmentId + "_" + _data.alarmCode;
	}

	@Override
	public void setStatusToOpen() {
		_data.status = Reading_Alarm_Base.STATUS_OPEN;
	}

	/**
	 * setStatusToACK
	 */
	@Override
	public void setStatusToACK() {
		_data.status = Reading_Alarm_Base.STATUS_ACKED;
		_data.ackTime = System.currentTimeMillis();
	}

	public void appendZoneID() {
		_data.zoneId = DB_ZoneEquip.CTE_TUNNEL_ZONE_ID;
	}

	/**
	 * sendAckToEMAS
	 * 
	 * @return boolean
	 */
	public boolean sendAckToEMAS() {
		return false;// do nothing
	}

	/**
	 * setStatusToClose
	 */
	@Override
	public void setStatusToClose() {
		_data.status = Reading_Alarm_Base.STATUS_CLOSED;
		_data.clearTime = System.currentTimeMillis();
	}

	/**
	 * isAcknowledged
	 * 
	 * @return boolean
	 */
	@Override
	public boolean isAcknowledged() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED);
	}

	@Override
	public boolean isClosed() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_CLOSED);
	}

	@Override
	public void sendToAllCCMs() {
		CorbaEventChannel.sendFireCallinAlarmNewToAllIW(_data);
	}

	@Override
	public void sendAckToAllCCMs() {
		CorbaEventChannel.sendFireCallinAlarmReplaceToAllIW(_data);
	}

	@Override
	public void sendCloseToAllCCMs() {
		CorbaEventChannel.sendFireCallinAlarmCloseToAllCCMs(_data);
	}

	@Override
	public void sendCloseWithoutAckToAllCCMs() {
		CorbaEventChannel.sendFireCallinAlarmReplaceToAllIW(_data);
	}

	@Override
	public void sendToAllCCMsReplace() {
		CorbaEventChannel.sendFireCallinAlarmReplaceToAllIW(_data);
	}

	/**
	 * saveToHisDB
	 * 
	 * @return boolean
	 */
	@Override
	public boolean saveToHisDB() {
		try {
			DB_Hist_UMH_Reading_Alarm.save(_data, _user_profile);
			return true;
		} catch (SQLException e) {
			ErrorHandling.DB_ModeSwitchError(e);
			return false;
		}
	}

	/**
	 * appendDescription
	 */
	@Override
	public void appendDescription() {
		if ("".equals(_data.alarm_description))
			_data.alarm_description = DB_Alarm_Desc.getDesc(_data);
	}

	/**
	 * saveToDB
	 * 
	 * @return boolean
	 */
	@Override
	public boolean saveToDB() {
		if (_saved) {
			deleteFromDB();

		}
		try {
			DB_Reading_Alarm.saveFireCallin(_data);
			_saved = true;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("Save To DB Failed, alarm_id=" + _data.alarm_id);
			return false;
		}

	}

	/**
	 * updateClearTimeToDB
	 * 
	 * @return boolean
	 */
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

	/**
	 * deleteFromDB
	 * 
	 * @return boolean
	 */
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

	/**
	 * getClearTime
	 * 
	 * @return long
	 */
	@Override
	public long getClearTime() {
		return _data.clearTime;
	}

	/**
	 * setClearTime
	 * 
	 * @param clearTime long
	 */
	@Override
	public void setClearTime(long clearTime) {
		_data.clearTime = clearTime;
	}

	/**
	 * setUser
	 * 
	 * @param user_profile UserProfile
	 */
	@Override
	public void setUser(UserProfile user_profile) {
		_user_profile = user_profile;
	}

	/**
	 * setStatus
	 * 
	 * @param status String
	 */
	@Override
	public void setStatus(String status) {
		_data.status = status;
	}

	/**
	 * updateGISDB
	 */
	@Override
	public void updateGISDB() {
		// do nothing
	}

	/**
	 * passFilter
	 * 
	 * @return boolean
	 */
	@Override
	public boolean passFilter() {
		return true;
	}

	/**
	 * toAny
	 * 
	 * @return Any
	 */
	@Override
	public Any toAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		Reading_Alarm_FireHelper.insert(any, _data);
		return any;
	}

	/**
	 * getAlarmType
	 * 
	 * @return int
	 */
	@Override
	public int getAlarmType() {
		return Reading_Alarm_Base.TYPE_FIRE_CALLIN;
	}

	/**
	 * toString
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return _data.toString();
	}

	/**
	 * equipmentID
	 * 
	 * @return String
	 */
	@Override
	public String equipmentID() {
		return _data.equipmentId;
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
