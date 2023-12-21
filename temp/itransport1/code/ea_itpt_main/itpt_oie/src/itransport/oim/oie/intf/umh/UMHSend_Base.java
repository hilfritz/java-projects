package itransport.oim.oie.intf.umh;

import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.db.ope.umh.DB_UMH_FailureClass;
import itransport.oim.oie.db.ope.umh.DB_UMH_SendBuffer_EMASAlarm;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The base class of a UMH send item. it defines common features of
 * UMH send item, which contains the necessary information of an alarm needs
 * sending to UMH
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

public abstract class UMHSend_Base {
	protected Logger log = Logger.getLogger(this.getClass());

	public static final int INVALID_ID = -1;

	protected ITPT_UMH_ITSAlarmOpen _data = new ITPT_UMH_ITSAlarmOpen();

	public boolean isConfirmed() {
		return _data.Confirm_Flag;
	}

	public void setConfirmed(boolean value) {
		_data.Confirm_Flag = value;
	}

	public String getAlarmID() {
		return _data.Alarm_ID;
	}

	public int getUniqueID() {
		return _data.unique_id;
	}

	public void saveToDB() throws SQLException {
		try {
			int id = DB_UMH_SendBuffer_EMASAlarm.save(_data);
			_data.unique_id = id; // save to db then get the unique id of the
									// send item
		} catch (SQLException e) {
			throw e;
		}
	}

	public void deleteFromDB() {
		log.debug("UMHSend_Base.deleteFromDB(), Alarm ID=" + _data.Alarm_ID + ", Unique ID=" + _data.unique_id);
		try {
			DB_UMH_SendBuffer_EMASAlarm.delete(_data.unique_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	abstract public void send();

	public ITPT_UMH_ITSAlarmOpen getData() {
		return _data;
	}

	private static boolean isFire(ITPT_UMH_ITSAlarmOpen data) {
		return (!data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_CALLIN))
				&& Reading_Alarm_Base.isFireReadingAlarm(data.Alarm_ID, data.Reported_Problem_Code);
	}

	private static boolean isFireCallin(ITPT_UMH_ITSAlarmOpen data) {
		String class_id = GlobalVars.getClassID(data.Asset_Code);
		return data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_CALLIN)
				&& Reading_Alarm_Base.isFireReadingAlarm(class_id, data.Reported_Problem_Code);

	}

	private static boolean isPMCS(ITPT_UMH_ITSAlarmOpen data) {
		String class_id = GlobalVars.getClassID(data.Asset_Code);
		return (!data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_CALLIN))
				&& Reading_Alarm_Base.isPMCSReadingAlarm(class_id, data.Reported_Problem_Code);
	}

	private static boolean isPMCSCallin(ITPT_UMH_ITSAlarmOpen data) {
		String class_id = GlobalVars.getClassID(data.Asset_Code);
		return data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_CALLIN)
				&& Reading_Alarm_Base.isPMCSReadingAlarm(class_id, data.Reported_Problem_Code);
	}

	private static boolean isEMAS(ITPT_UMH_ITSAlarmOpen data) {
		return data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_EMAS);
	}

	private static boolean isEMASCallin(ITPT_UMH_ITSAlarmOpen data) {
		return data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_CALLIN)
				&& DB_UMH_FailureClass.isEMASCallin(data.Reported_Failure_Class);
	}

	private static boolean isGLIDE(ITPT_UMH_ITSAlarmOpen data) {
		return data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_GLIDE)
				|| data.Alarm_ID.contains(Tech_Alarm_Base.ORIGIN_GLIDE_NODATA);
	}

	private static boolean isGLIDECallin(ITPT_UMH_ITSAlarmOpen data) {
		return data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_CALLIN)
				&& DB_UMH_FailureClass.isGLIDECallin(data.Reported_Failure_Class);
	}

	private static boolean isEMASOpe(ITPT_UMH_ITSAlarmOpen data) {
		// for OPE alarm, _data.Reported_Problem_Code = ope0,ope1 or ope3 for
		// OPE Alarm
		return data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_EMAS) && data.Reported_Problem_Code.startsWith("ope");
	}

	private static boolean isEMASApp(ITPT_UMH_ITSAlarmOpen data) {
		// for App alarm, _data.Reported_Failure_Class = "app";
		return data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_EMAS) && data.Reported_Problem_Code.endsWith("app");
	}

	private static boolean isEMASTac(ITPT_UMH_ITSAlarmOpen data) {
		// for Tac alarm, _data.Reported_Failure_Class = "tac";
		return data.Alarm_ID.startsWith(Tech_Alarm_Base.ORIGIN_EMAS) && data.Reported_Failure_Class.endsWith("tac");
	}

	public static UMHSend_Base getSendItem(ITPT_UMH_ITSAlarmOpen data) throws Exception {
		if (UMHSend_Base.isEMASOpe(data)) {
			return new UMHSend_EMASOpe_Item(data);
		} else if (UMHSend_Base.isEMASApp(data)) { // shoud be automatic alarm
			return new UMHSend_EMASApp_Item(data);
		} else if (UMHSend_Base.isEMASTac(data)) { // shoud be automatic alarm
			return new UMHSend_EMASTac_Item(data);
		} else if (UMHSend_Base.isEMAS(data)) { // NOTE: isEMAS() should put
												// behand isEMASXXX()
			return new UMHSend_EMAS_Item(data);
		} else if (UMHSend_Base.isEMASCallin(data)) {
			return new UMHSend_EMASCallin_Item(data);
		} else if (UMHSend_Base.isGLIDE(data)) {
			return new UMHSend_GLIDE_Item(data);
		} else if (UMHSend_Base.isGLIDECallin(data)) {
			return new UMHSend_GLIDECallin_Item(data);

		} else if (UMHSend_Base.isFire(data)) {
			return new UMHSend_Fire_Item(data);
		} else if (UMHSend_Base.isFireCallin(data)) {
			return new UMHSend_FireCallin_Item(data);
		} else if (UMHSend_Base.isPMCS(data)) {
			return new UMHSend_PMCS_Item(data);
		} else if (UMHSend_Base.isPMCSCallin(data)) {
			return new UMHSend_PMCSCallin_Item(data);

		} else {
			return new UMHSend2_Item(data);
		}
	}
}
