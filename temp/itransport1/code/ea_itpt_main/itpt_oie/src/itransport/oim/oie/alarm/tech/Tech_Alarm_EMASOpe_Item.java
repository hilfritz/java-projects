package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.omg.CORBA.Any;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.Tech_Alarm_EMAS;
import itransport.Tech_Alarm_EMASHelper;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_EMASOpe_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title
 * </p>
 * <p>
 * Description: The class represents an EMAS OPE alarm
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class Tech_Alarm_EMASOpe_Item extends Tech_Alarm_Base {
	private Tech_Alarm_EMAS _data;

	public Tech_Alarm_EMASOpe_Item(Tech_Alarm_EMAS data) {
		_data = data;
	}

	public Tech_Alarm_EMASOpe_Item(UserProfile user_profile, ITPT_UMH_ITSAlarmOpen data) {
		_data = new Tech_Alarm_EMAS();

		// alarm id created by IW,=="EM_"+<equipment id>+"_"+"ope"+<opevalue>

		_data.alarm_id = data.Alarm_ID;
		_data.detectDate = data.Alarm_Start_Time;
		_data.equipmentId = data.Asset_Code;
		_data.caller_contact_no = data.Caller_Contact_No;
		_data.caller_name = data.Caller_Name;
		_data.caller_time = data.Caller_Time;

		_data.cso_name = data.CSO_Name;
		_data.remarks = data.Remarks;
		_data.reported_by = data.Reported_By;
		_data.reported_failure_class = data.Reported_Failure_Class;
		_data.alarmCode = data.Reported_Problem_Code;
		_data.report_time = data.Report_time;
		_data.work_order_priority = (byte) data.Work_Order_Priority;
		_data.desc = data.WO_Desc;

		_user_profile = user_profile;
		if (_user_profile != null) {
			_data.userId = _user_profile.getUserID();
		}

		appendDescription();
	}

	private void appendDescription() {
		if ("".equals(_data.desc))
			_data.desc = DB_Alarm_Desc.getDesc(_data);
	}

	@Override
	public boolean allowSendToUMH() {
		return true;
	}

	@Override
	public UMHSend_Base getSendItem() {
		return new UMHSend_EMASOpe_Item(_data);
	}

	@Override
	public void appendZoneID() {
	}

	@Override
	protected String createID() {
		return _data.alarm_id;
	}

	@Override
	public boolean deleteFromDB() {
		return false;
	}

	@Override
	public long getAckTime() {
		return 0L;
	}

	@Override
	public int getAlarmType() {
		return Tech_Alarm_Base.TECH_ALARM_EAMS_OPE;
	}

	@Override
	public long getClearTime() {
		return 0L;
	}

	@Override
	public String getID() {
		return _data.alarm_id;
	}

	@Override
	public String getUser() {
		return _user_profile.getUserID();
	}

	@Override
	public void insertDataIntoAny(Any any) {
		Tech_Alarm_EMASHelper.insert(any, _data);
	}

	@Override
	public boolean isAcknowledged() {
		return true;
	}

	@Override
	public boolean isClosed() {
		return false;
	}

	@Override
	public boolean saveToDB() {
		return false; // EMAS Ope, App and Tac do not save to current db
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
	public boolean sendToAllCCMs() {
		// CorbaEventChannel.sendToAllCCM(_data);
		// return true;
		return false; // ope does not synchronized all IWs, so no event to send
						// to all IWs
	}

	@Override
	public boolean sendToAllCCMsAck() {
		return false;
	}

	@Override
	public boolean sendToAllCCMsClose() {
		return false;
	}

	@Override
	public boolean sendToAllCCMsCloseWithoutAck() {
		return false;
	}

	@Override
	public boolean sendToAllCCMsDelete() {
		return false;
	}

	@Override
	public boolean sendToAllCCMsReplace() {
		// CorbaEventChannel.sendReplaceToAllCCM(_data);
		return false;
	}

	@Override
	public void setAckTime(long time) {
	}

	@Override
	public void setAlarmID(String alarm_id) {
	}

	@Override
	public void setClearTime(long time) {
	}

	@Override
	public void setStatusToAcknowledged() {
	}

	@Override
	public void setStatusToClose() {
	}

	@Override
	public void setStatusToOpen() {
	}

	@Override
	public void setUser(UserProfile user_profile) {
		_user_profile = user_profile;
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	@Override
	public boolean updateClearToDB() {
		return false;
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

		String para = startTime + "|" + _data.reported_failure_class + "|" + _data.alarmCode + "|" + _data.reported_by;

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

		String para = startTime + "|" + _data.reported_failure_class + "|" + _data.alarmCode + "|" + _data.reported_by;
		try {
			DB_His_Log.logOPECmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.CMD_TYPE_UMH_ALARM_SEND, _data.alarm_id, para); // cmdkey
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	// ope alarm never exists in current buffer, so this function is actually no
	// use
	@Override
	public boolean canBeRemoved() {
		return true;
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
	public boolean notifyUMHSendSuccess() {
		String[] id = { _data.alarm_id };
		CorbaEventChannel.notifyUMHAlarmSendSuccess_EMAS(id);
		return true;
	}

	@Override
	public boolean needSendCloseToUMH() {
		// ver 6.23
		// return _data.equipmentId.startsWith("ax") ||
		// _data.equipmentId.startsWith("af");
		return true;
	}

	// //alarm id created by IW,=="EM_"+<equipment id>+"_"+"ope"+<opevalue>
	// public static boolean isOpeAlarm(String alarm_id){
	// StringTokenizer st=new StringTokenizer(alarm_id,"_");
	// if(st.countTokens()<3)
	// return false;
	// else{
	// String em=st.nextToken();
	// String eqt_id=st.nextToken();
	// String ope=st.nextToken();
	// return Tech_Alarm_Base.ORIGIN_EMAS.equals(em)&&
	// ope.startsWith("ope");
	// }
	// }

	public static boolean isOpeAlarm(String alarm_id, String problem_code) {
		return alarm_id.startsWith(Tech_Alarm_Base.ORIGIN_EMAS) && problem_code.toLowerCase().startsWith("ope");
	}

	public static boolean isOpeCallinAlarm(String alarm_id, String problem_code) {
		return alarm_id.startsWith(Tech_Alarm_Base.ORIGIN_CALLIN) && problem_code.toLowerCase().startsWith("ope");

	}

}
