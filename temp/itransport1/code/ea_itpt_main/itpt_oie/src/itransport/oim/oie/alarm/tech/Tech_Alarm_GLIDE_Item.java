package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;

import javax.management.InstanceNotFoundException;

import org.apache.log4j.Logger;

import itransport.Tech_Alarm_GLIDE;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.db.gis.DB_GIS_Glide_Site;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_Glide_Tech_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_NodeID_Glide;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_ZoneSite;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_GLIDE_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents a GLIDE technical alarm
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

public class Tech_Alarm_GLIDE_Item extends Tech_Alarm_Base {
	private static Logger log = Logger.getLogger(Tech_Alarm_GLIDE_Item.class);
	public static final int BLACK_OUT = 2;
	public static final int FLASHING_YELLOW = 13;

	private final String _reported_Problem_Code;
	private final Tech_Alarm_GLIDE _data;

	@Override
	public int getAlarmType() {
		// indicate this alarm is of emas, glide, tsm or jeye
		return Tech_Alarm_Base.TECH_ALARM_GLIDE;
	}

	@Override
	public boolean allowSendToUMH() {
		return (_data.status.equals(Tech_Alarm_Base.STATUS_CLOSED)
				|| _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED))
				&& _data.UMH_send_flag.equalsIgnoreCase(UMH_SEND_STATUS_NOSEND);
	}

	private boolean isRegionAlarm() {
		return _data.source_id >= 100000 && _data.source_id <= 164000;
	}

	public static boolean isRegionAlarm(Tech_Alarm_GLIDE data) {
		return data.source_id >= 100000 && data.source_id <= 164000;
	}

	@Override
	protected String createID() {
		// tech alarm: source_id < 65000
		if (!isRegionAlarm()) {
			return Tech_Alarm_Base.ORIGIN_GLIDE + "_" + _data.source_id + "_" + _data.alarm_type;
		} else { // region alarm: source id>=100000 && <=164000
			// return Tech_Alarm_Base.ORIGIN_GLIDE + "_RC" + (_data.source_id /
			// 1000 - 100 + 1) + "_" + _data.alarm_type;

			/*
			 * ver 6.28 - region_no will be retrieved from Glide intf "regionMap" mapping
			 * table
			 */
			short reg_no = (short) (_data.source_id / 1000 - 100 + 1);
			org.omg.CORBA.StringHolder _name = new org.omg.CORBA.StringHolder();
			CorbaClientGLIDE.OG_Get_RegionName(reg_no, _name);
			String region_name = _name.value;
			return Tech_Alarm_Base.ORIGIN_GLIDE + "_" + region_name + "_" + _data.alarm_type;
			// ////////////////////////////////////////////////////////////////////////////////////////
		}
	}

	@Override
	public String getID() {
		return _data.alarm_id;
	}

	@Override
	public void setAlarmID(String alarm_id) {
		_data.alarm_id = alarm_id;
	}

	public int source_id() {
		return _data.source_id;
	}

	public void sendToDEM() {
		if (GlobalVars.isPlatformMode()) {
			_data.node_id = DB_NodeID_Glide.getNodeID(_data.source_id);
			CorbaClientDEM.OD_GLIDE_Tech_Alarm(_data);
		}
	}

	public boolean isFlashYellow() {
		return _data.alarm_type == FLASHING_YELLOW; // defined in table
													// GLIDE_TECH_ALARM_DESC
	}

	public boolean isBlackOut() {
		return _data.alarm_type == BLACK_OUT; // defined in table
												// GLIDE_TECH_ALARM_DESC
	}

	public boolean equipFailure() {
		return _data.alarm_type == BLACK_OUT // 2
				|| _data.alarm_type == FLASHING_YELLOW // 13
				|| _data.alarm_type == 14 // NC, no carrier
				|| _data.alarm_type == 6 // ST, stop talking
				|| _data.alarm_type == 12 // FL, fallback
				|| _data.alarm_type == 0 // PF, Controller Power Failure
				|| _data.alarm_type == 1 // WD, Controller Watchdog
				|| _data.alarm_type == 31; // DZ, communication hardware failure
	}

	@Override
	public void appendZoneID() {
		_data.zoneId = DB_ZoneSite.getZoneID(source_id());
	}

	private void appendDescription() {
		if ("".equals(_data.desc))
			_data.desc = DB_Alarm_Desc.getDesc(_data);
	}

	@Override
	public boolean saveToHisDB() {
		try {
			DB_His_Tech_Alarm.save(_data, _user_profile);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("GLIDE Alarm Save to History DB Failed, alarm_id=" + this.getID());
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
			log.error("GLIDE Alarm Save to DB Failed, alarm_id=" + this.getID());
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

	public boolean updateAckToDB() {
		try {
			DB_Tech_Alarm.updateAck(_data);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public boolean updateGlideUserToDB() {
		try {
			DB_Tech_Alarm.updateGlideUser(_data);
			return true;
		} catch (Exception e) {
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

	public int sendAckToGLIDE() {
		return CorbaClientGLIDE.OG_ackAlarm(_data.raw_alarm_id);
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

	public boolean sendToAllCCMsUpdate() {
		CorbaEventChannel.sendUpdateToAllCCM(_data);
		return true;
	}

	@Override
	public void insertDataIntoAny(org.omg.CORBA.Any any) {
		itransport.Tech_Alarm_GLIDEHelper.insert(any, _data);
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

	public void setGlideUserID(byte glide_user_id) {
		_data.glid_userid = glide_user_id;
	}

	public byte getGlideUserID() {
		// if the alarm is acked by glide, this user id will be set to Non Zero
		return _data.glid_userid;
	}

	public void setGlideCount(short count) {
		_data.count = count;
	}

	public short getGlideCount() {
		return _data.count;
	}

	@Override
	public boolean isAcknowledged() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_ACKNOWLEDGED);
	}

	@Override
	public void setStatusToClose() {
		_data.status = Tech_Alarm_Base.STATUS_CLOSED;
		resetGISFlag();

		if (_data.clearDate == 0) {
			_data.clearDate = System.currentTimeMillis();
		}
	}

	@Override
	public boolean isClosed() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_CLOSED);
	}

	static public void setGISFlag(Tech_Alarm_GLIDE data) {
		// set status field in table GIS_Glide_Site to 1, site id (source id) is
		// the key
		try {
			DB_GIS_Glide_Site.update(data.source_id, data.alarm_type, true);
		} catch (InstanceNotFoundException e) {
			log.warn(e.getMessage());
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void setGISFlag() {
		setGISFlag(_data);
	}

	static public void resetGISFlag(Tech_Alarm_GLIDE data) {
		// set status field in table GIS_Glide_Site to 0, site id (source id) is
		// the key
		try {
			DB_GIS_Glide_Site.update(data.source_id, data.alarm_type, false);
		} catch (InstanceNotFoundException e) {
			log.warn(e.getMessage());
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void resetGISFlag() {
		resetGISFlag(_data);
	}

	@Override
	public boolean passFilter() {
		return Filter_Setting.passFilter(_data);
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	/**
	 * needManualClear Some types of glide alarm can not be cleared by Glide system
	 * itself but from IW operator, so when an alarm of these kinds is cleared by
	 * IW, OI should send clear msg to Glide
	 * 
	 * @return boolean true if a glide alarm need manual clear, false otherwise
	 */
	public boolean needManualClear() {
		Set<String> codes = Configs.getGlide_Manual_Clear_AlarmType();
		return codes.contains(String.valueOf(_data.alarm_type));
	}

	public boolean sendClearToGLIDE() {
		CorbaClientGLIDE.OG_clearAlarm(_data.raw_alarm_id);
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

	public Tech_Alarm_GLIDE_Item(Tech_Alarm_GLIDE data) {
		_data = data;
		_data.alarm_id = createID();
		if (_data.status.equals("")) {
			_data.status = Tech_Alarm_Base.STATUS_OPEN;
		}
		if (_data.UMH_send_flag.trim().equals("")) {
			_data.UMH_send_flag = UMH_SEND_STATUS_NOSEND;
		}

		appendZoneID();
		appendDescription();

		_reported_Problem_Code = DB_Glide_Tech_Alarm_Desc.getDesc(_data.alarm_type);

		if ("".equals(_data.reported_failure_class)) {
			try {
				_data.reported_failure_class = DB_UMH_ProblemCode.getFailureClass_GLIDE(_reported_Problem_Code);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
				_data.reported_failure_class = "";
			}
		}
	}

	public int getSourceID() {
		return _data.source_id;
	}

	@Override
	public UMHSend_Base getSendItem() {
		return new UMHSend_GLIDE_Item(_data);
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

		String para = startTime + "|" + _data.reported_failure_class + "|" + _reported_Problem_Code + "|"
				+ _data.reported_by;

		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_REMOVE_BUFFER, _data.alarm_id, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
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

		String para = startTime + "|" + _data.reported_failure_class + "|" + _reported_Problem_Code + "|"
				+ _data.reported_by;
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
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarm_id };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_GLIDE(id);
		return true;
	}

	@Override
	public boolean needSendCloseToUMH() {
		return true;
	}

}
