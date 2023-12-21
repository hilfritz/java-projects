package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.management.InstanceNotFoundException;

import org.apache.log4j.Logger;

import itransport.Tech_Alarm_JEYE;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.gis.DB_GIS_JEyePtzAttr;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.intf.jeyes.JEye_GIS_Mapping;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_JEye_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents a JEye technical alarm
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

public class Tech_Alarm_JEye_Item extends Tech_Alarm_Base {
	private final static String LINK_FAILURE_EQT_CODE = "JE_IT_CLNK";
	private final static String LINK_FAILURE_CLASS = "JE_CLNK";
	private final static String LINK_FAILURE_PROBLEM_CODE = "JE_LF";
	private static Logger log = Logger.getLogger(Tech_Alarm_JEye_Item.class);

	private final Tech_Alarm_JEYE _data;

	public Tech_Alarm_JEye_Item(Tech_Alarm_JEYE data) {
		_data = data;
		_data.alarm_id = createID();

		if (_data.status.equals("")) {
			_data.status = Tech_Alarm_Base.STATUS_OPEN;
		}
		if (_data.ackDate != 0) {
			_data.status = Tech_Alarm_Base.STATUS_ACKNOWLEDGED;
		}

		if (_data.UMH_send_flag.trim().equals("")) {
			_data.UMH_send_flag = UMH_SEND_STATUS_NOSEND;
		}

		if ("".equals(_data.reported_failure_class))
			_data.reported_failure_class = GlobalVars.getClassID(_data.equipment_code);

		appendZoneID();
		appendDescription();
	}

	public Tech_Alarm_JEYE getJEyeData() {
		return _data;
	}

	@Override
	public void appendZoneID() {
		_data.zoneId = DB_GIS_JEyePtzAttr.getZoneID(_data.equipment_code);
	}

	@Override
	public int getAlarmType() {
		return Tech_Alarm_Base.TECH_ALARM_JEye;
	}

	@Override
	protected String createID() {
		return Tech_Alarm_Base.ORIGIN_JEYE + "_" + _data.equipment_code + "_" + _data.problem_code;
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
	public boolean saveToHisDB() {
		try {
			DB_His_Tech_Alarm.save(_data, _user_profile);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("JEye Alarm Save to History DB Failed, alarm_id=" + this.getID());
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
			log.error("JEye Alarm Save to DB Failed, alarm_id=" + this.getID());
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
		CorbaEventChannel.sendToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsClose() {
		CorbaEventChannel.sendCloseToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsDelete() {
		CorbaEventChannel.sendDeleteToAllCCM(_data.alarm_id);
		return true;
	}

	@Override
	public boolean sendToAllCCMsAck() {
		CorbaEventChannel.sendAckToAllCCM(_data);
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
	public void insertDataIntoAny(org.omg.CORBA.Any any) {
		itransport.Tech_Alarm_JEYEHelper.insert(any, _data);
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

	static public void resetGISFlag(Tech_Alarm_JEYE data) {
		try {
			JEye_GIS_Mapping.resetGISTalbe(data.equipment_code);
		} catch (InstanceNotFoundException e) {
			log.error(e);
		}
	}

	static public void setGISFlag(Tech_Alarm_JEYE data) {
		try {
			JEye_GIS_Mapping.setGISTalbe(data.equipment_code);
		} catch (InstanceNotFoundException e) {
			log.error(e);
		}
	}

	public void setGISFlag() {
		setGISFlag(_data);
	}

	public void resetGISFlag() {
		resetGISFlag(_data);
	}

	private void appendDescription() {
		if ("".equals(_data.desc))
			try {
				_data.desc = DB_UMH_ProblemCode.getDesc_JEye(_data.failure_class, _data.problem_code);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
				_data.desc = "N/A";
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

	// for jeye alarm never send to UMH, it can be removed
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

	public boolean isLinkFailure() {
		return _data.equipment_code.equals(LINK_FAILURE_EQT_CODE) && _data.failure_class.equals(LINK_FAILURE_CLASS)
				&& _data.problem_code.equals(LINK_FAILURE_PROBLEM_CODE);
	}

	public static boolean isLinkFailure(String equipment_code, String failure_class, String problem_code) {
		return equipment_code.equals(LINK_FAILURE_EQT_CODE) && failure_class.equals(LINK_FAILURE_CLASS)
				&& problem_code.equals(LINK_FAILURE_PROBLEM_CODE);
	}

	public static boolean isLinkFailure(String alarm_id) {
		String temp_id = Tech_Alarm_Base.ORIGIN_JEYE + "_" + LINK_FAILURE_EQT_CODE + "_" + LINK_FAILURE_PROBLEM_CODE;
		return temp_id.equals(alarm_id);
	}

	@Override
	public UMHSend_Base getSendItem() {
		return new UMHSend_JEye_Item(_data);
	}

	@Override
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarm_id };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_JEye(id);
		return true;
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

	/**
	 * getLinkFailureID
	 * 
	 * @return String
	 */
	public static String getLinkFailureID() {
		String temp_id = Tech_Alarm_Base.ORIGIN_JEYE + "_" + LINK_FAILURE_EQT_CODE + "_" + LINK_FAILURE_PROBLEM_CODE;

		return temp_id;
	}

}
