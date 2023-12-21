package itransport.oim.oie.intf.emas;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.intf.umh.UMHAutomicAlarmHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.rtattr.RTAttribute_OPE_Buffer;
import itransport.oim.oie.util.GlobalVars;

public class EMAS_WCA_OPE {
	private static Logger log = Logger.getLogger(EMAS_WCA_OPE.class);
	private static final String WCA_CLASS_ID = "wca";

	public static boolean isEmasWCA(String equipId) {
		return WCA_CLASS_ID.equals(equipId);
	}

	public static void handleWcaOpe(String equipId, String attrType, String attrValue, long detDate) {
		log.debug("Handling start: " + equipId + " - " + attrType + " - " + attrValue);

		try {
			UMHAutomicAlarmHandling.statusChanged_Ope(equipId, attrValue, detDate);
			if (!RTAttribute_OPE_Buffer.OPE_YES2.equals(attrValue)
					&& !RTAttribute_OPE_Buffer.OPE_YES4.equals(attrValue)) {
				ITPT_UMH_ITSAlarmOpen alarm = generateAlarm(equipId, attrValue, detDate);
				TechAlarmHandling.sendEMASOpeAlarmToUMH(UserProfile.getNullUserProfile(), alarm);
			}
		} catch (Exception ex) {
			log.error("Error in handleWcaOpe", ex);
		}

		log.debug("Handling end: " + equipId + " - " + attrType + " - " + attrValue);
	}

	private static ITPT_UMH_ITSAlarmOpen generateAlarm(String equipId, String attrValue, long detDate)
			throws Exception {
		ITPT_UMH_ITSAlarmOpen alarm = new ITPT_UMH_ITSAlarmOpen();
		alarm.Report_time = System.currentTimeMillis();
		alarm.Alarm_Start_Time = detDate;
		alarm.Asset_Code = equipId;
		alarm.Reported_Failure_Class = GlobalVars.getClassID(equipId);
		alarm.Reported_Problem_Code = "ope" + attrValue;
		alarm.Alarm_ID = "EM_" + equipId + "_ope" + attrValue;
		alarm.WO_Desc = getOpeDescription(Integer.parseInt(attrValue));
		alarm.Remarks = "";
		alarm.Reported_By = "EMAS";
		alarm.Origin = (short) Tech_Alarm_Base.UMH_ORIGIN_EMAS;
		alarm.Caller_Name = "";
		alarm.Caller_Contact_No = "";
		alarm.Caller_Time = 0;
		alarm.CSO_Name = "";
		alarm.Confirm_Flag = false;
		alarm.Work_Order_Priority = 0;
		alarm.unique_id = 0;

		return alarm;

	}

	private static String getOpeDescription(int value) throws Exception {
		switch (value) {
		case 0:
			return "no connection with the equipment";
		case 1:
			return "autotest equipment detects a severe error";
		case 2:
			return "operational";
		case 3:
			return "local control";
		case 4:
			return "operational";
		case 5:
			return "unknown";
		default:
			throw new Exception("Unkown ope value: " + value);
		}
	}
}
