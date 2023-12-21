package itransport.oim.oie.alarm.tech;

import org.apache.log4j.Logger;

import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.iw.UserProfile;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The base class of technical alarms, it defines the common
 * features of all kind of alarms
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

public abstract class Tech_Alarm_Base {
	protected Logger log = Logger.getLogger(this.getClass());

	public static final int TECH_ALARM_EMAS = 1;

	// public static final int TECH_ALARM_EMAS_EQUIP = 2;
	public static final int TECH_ALARM_GLIDE = 3;
	public static final int TECH_ALARM_JEye = 4;
	public static final int TECH_ALARM_THRESHOLD = 8;

	// added by Wang Dongyun on 20050125 for UMH
	public static final int TECH_ALARM_EAMS_CALLIN = 9;
	public static final int TECH_ALARM_GLIDE_CALLIN = 10;
	public static final int TECH_ALARM_EAMS_OPE = 11;
	public static final int TECH_ALARM_EAMS_TAC = 12;
	public static final int TECH_ALARM_EAMS_APP = 13;

	public static final int TECH_ALARM_JEye_CALLIN = 14;

	public static final int TECH_ALARM_ST = 20;
	public static final int TECH_ALARM_ST_CALLIN = 21;

	public static final int TECH_ALARM_ERS = 25; // ver ERS

	public static final int TECH_ALARM_EA = 26;
	public static final int TECH_ALARM_EA_CALLIN = 27;

	public static final int TECH_ALARM_ITPT_CALLIN = 28;

	public static final String ORIGIN_EMAS = "EM";
	public static final String ORIGIN_EMAS_CALLIN = "CE";

	public static final String ORIGIN_GLIDE = "GL";
	public static final String ORIGIN_GLIDE_CALLIN = "CG";

	public static final String ORIGIN_CALLIN = "CI";

	public static final String ORIGIN_JEYE = "JE";
	public static final String ORIGIN_JEYE_CALLIN = "CJ";

	public static final String ORIGIN_ST = "ST";
	public static final String ORIGIN_FCT = "FCT";
	public static final String ORIGIN_WVT = "WVT";
	public static final String ORIGIN_ST_CALLIN = "CF";

	public static final String ORIGIN_ERS = "ERS";

	public static final String ORIGIN_TRAFFIC_SCAN = "TS";

	public static final String ORIGIN_EA = "EA";
	public static final String ORIGIN_EA_CALLIN = "CA";

	public static final String ORIGIN_PGS = "PG";
	public static final String ORIGIN_PGS_CALLIN = "CP";

	public static final String ORIGIN_ITPT = "ITPT";
	public static final String ORIGIN_ITPT_CALLIN = "CI";

	public static final String ORIGIN_GLIDE_NODATA = "CORBASERVER";

	// public static final String ORIGIN_TSM_FAULT_RIMS_TLMTP = "RM";
	public static final String ORIGIN_THRESHOLD = "TH";
	public static final String ORIGIN_THRESHOLD_CALLIN = "CT";

	public static final String ORIGIN_INFERENCE = "IFM";

	public static final String TECH_ALARM_EMAS_TYPE_OPE = "OPE";
	public static final String TECH_ALARM_EMAS_TYPE_TAC = "TAC";
	public static final String TECH_ALARM_EMAS_TYPE_APP = "APP";

	public static final String TECH_ALARM_EA_STATUS_LINK_DOWN = "1";

	public static final String STATUS_OPEN = "OPEN";
	public static final String STATUS_ACKNOWLEDGED = "ACK";
	public static final String STATUS_CLOSED = "CLOSED";
	public static final String STATUS_SENTTOTSM = "SEND_TO_TSM";
	public static final String STATUS_RECTIFIED = "RECTIFIED";

	// added for UMH sending--Jan. 25, 2005 Chen Gang
	public static final String UMH_SEND_STATUS_WAIT = "W";
	public static final String UMH_SEND_STATUS_SENT = "S";
	public static final String UMH_SEND_STATUS_ERROR = "E";
	public static final String UMH_SEND_STATUS_NOSEND = "N";
	// added for UMH sending--Jan. 25, 2005 Chen Gang--end

	public static final int UMH_ORIGIN_PUBLIC = 0;
	public static final int UMH_ORIGIN_EMAS = 1;
	public static final int UMH_ORIGIN_GLIDE = 1;

	public static final int UMH_ORIGIN_TAFFICSCAN = 1;
	public static final int UMH_ORIGIN_JEYE = 3;
	public static final int UMH_ORIGIN_JEYECALLIN = 4;

	// ////////////////Short Tunnel ///////////////
	public static final int UMH_ORIGIN_ST = 5;
	public static final int UMH_ORIGIN_STCALLIN = 6;
	// //////////////////////////////////////////////
	public static final int UMH_ORIGIN_EA = 7;
	public static final int UMH_ORIGIN_EAACLLIN = 8;
	public static final int UMH_ORIGIN_PGS = 9;
	public static final int UMH_ORIGIN_PGSCLLIN = 10;
	public static final int UMH_ORIGIN_ITRANSPORT = 11;
	public static final int UMH_ORIGIN_RCS = 12;

	public static final int UMH_ORIGIN_TCS = 13;

	// /////////////////// EA ////////////////////////
	public static final short EA_STATUS_ACKNOWLEDGED = 0;
	public static final short EA_STATUS_RAISED = 1;
	public static final short EA_STATUS_CLEARED = 2;
	// //////////////////////////////////////////////

	public boolean _saved = false;
	protected UserProfile _user_profile;

	public UserProfile getUserProfile() {
		return _user_profile;
	}

	public abstract int getAlarmType();

	public abstract void setUser(UserProfile user_profile);

	public abstract String getUser();

	public abstract long getAckTime();

	public abstract void setAckTime(long time);

	public abstract long getClearTime();

	public abstract void setClearTime(long time);

	public abstract void appendZoneID();

	protected abstract String createID();

	public abstract boolean saveToHisDB();

	public abstract boolean updateClearToDB();

	public abstract boolean saveToDB();

	// public abstract boolean updateDB();
	public abstract boolean deleteFromDB();

	public abstract boolean sendToAllCCMs();

	public abstract boolean sendToAllCCMsClose();

	public abstract boolean sendToAllCCMsAck();

	public abstract boolean sendToAllCCMsReplace();

	public abstract boolean sendToAllCCMsCloseWithoutAck();

	// public abstract boolean sendToAllCCMsReplace();

	public abstract boolean sendToAllCCMsDelete();

	public abstract String getID();

	public abstract void setAlarmID(String alarm_id);

	@Override
	public abstract String toString();

	public abstract void insertDataIntoAny(org.omg.CORBA.Any any);

	public abstract void setStatusToOpen();

	public abstract void setStatusToAcknowledged();

	public abstract boolean isAcknowledged();

	public abstract void setStatusToClose();

	public abstract boolean isClosed();

	abstract public boolean notifyUMHSendSuccess();

	public boolean passFilter() {
		return true; // only be overrided in emas, emas equip, glide and
						// jeyesiii
	}

	// if an alarm is send to UMH, the UMH related fields should be updated
	public abstract void updateUMHRelatedFields();

	public abstract UMHSend_Base getSendItem();

	public abstract boolean allowSendToUMH();

	public abstract void setUMHFlag_Wait();

	public abstract boolean isUMHFlag_Wait();

	public abstract void setUMHFlag_Sent();

	public abstract boolean isUMHFlag_Sent();

	public abstract void setUMHFlag_New();

	public abstract boolean isUMHFlag_New();

	public abstract void setUMHFlag_Error();

	public abstract boolean isUMHFlag_Error();

	abstract public boolean canBeRemoved();

	abstract public void logUMHSend(UserProfile user_profile);

	abstract public void logUMHCancelSend(UserProfile user_profile);

	abstract public void UMHDupAlarm();

	public abstract boolean needSendCloseToUMH();
}
