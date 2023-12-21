package itransport.oim.oie.intf.emas;

import java.sql.SQLException;
import java.util.HashMap;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.intf.umh.UMHAutomicAlarmHandling;
import itransport.oim.oie.intf.umh.UMHSendHandling;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.rtattr.RTAttribute_OPE_Buffer;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

public class EMAS_ITM {
	private static Logger log = Logger.getLogger(EMAS_ITM.class);
	private static final String ITM_CLASS_ID = "itm";
	private static HashMap<String, EMAS_ITM_Alarm_Item> buffer = new HashMap<String, EMAS_ITM_Alarm_Item>();

	public static boolean isEmasItm(String equipId) {
		return ITM_CLASS_ID.equals(equipId);
	}

	public static void handleItmOpe(String equipId, String attrType, String attrValue, long detDate) {
		log.debug("Handling start: " + equipId + " - " + attrType + " - " + attrValue);

		try {
			UMHAutomicAlarmHandling.statusChanged_Ope(equipId, attrValue, detDate);
			if (!RTAttribute_OPE_Buffer.OPE_YES2.equals(attrValue)
					&& !RTAttribute_OPE_Buffer.OPE_YES4.equals(attrValue)) {
				ITPT_UMH_ITSAlarmOpen alarm = generateOpeAlarm(equipId, attrValue, detDate);
				TechAlarmHandling.sendEMASOpeAlarmToUMH(UserProfile.getNullUserProfile(), alarm);
			}
		} catch (Exception ex) {
			log.error("Error in handleItmOpe", ex);
		}

		log.debug("Handling end: " + equipId + " - " + attrType + " - " + attrValue);
	}

	private static ITPT_UMH_ITSAlarmOpen generateOpeAlarm(String equipId, String attrValue, long detDate)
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
			return "No connection to the remote FELS Machine";
		case 1:
			return "autotest equipment detects a severe error";
		case 2:
			return "Can access to the image shared folder on the remote FELS Machine";
		case 3:
			return "local control";
		case 4:
			return "Can access to the image shared folder on the remote FELS Machine";
		case 5:
			return "unknown";
		default:
			throw new Exception("Unkown ope value: " + value);
		}
	}

	public static boolean processItm(String equipId, String attrType, String attrValue) {
		boolean result = false;

		try {
			log.debug("processItm equipId=" + equipId + ", attrType=" + attrType + ", attrValue=" + attrValue);
			EMAS_ITM_Alarm_Item item = new EMAS_ITM_Alarm_Item(equipId, attrType, attrValue);

			if (item.isOpen()) {
				faultAlarmOpen(item);
			} else {
				faultAlarmClose(item);
			}

		} catch (Exception ex) {
			log.error("Error in processItm!", ex);
		}

		return result;
	}

	private static void faultAlarmOpen(EMAS_ITM_Alarm_Item item) {
		String alarm_id = item.getID();
		log.debug("EMAS_ITM.faultAlarmOpen() Start, Alarm ID=" + alarm_id);

		EMAS_ITM_Alarm_Item old = buffer.get(alarm_id);
		if (old == null) {
			buffer.put(alarm_id, item);
			sendOpenToUMH(item);
		}

		log.debug("EMAS_ITM.faultAlarmOpen() End, Alarm ID=" + alarm_id);
	}

	private static void faultAlarmClose(EMAS_ITM_Alarm_Item item) {
		log.debug("EMAS_ITM.faultAlarmClose() Start, Alarm ID=" + item.getID());
		buffer.remove(item.getID());
		sendCloseToUMH(item);
		log.debug("EMAS_ITM.faultAlarmClose() End, Alarm ID=" + item.getID());
	}

	private static void sendOpenToUMH(EMAS_ITM_Alarm_Item item) {
		log.debug("EMAS_ITM.sendOpenToUMH() Start, Alarm ID=" + item.getID());
		UMHSend_Base sendItem = item.getSendItem();

		try {
			sendItem.saveToDB(); // first save the send item to db so we can get
									// the unique id
			sendItem.send();
			log.debug("EMAS_ITM.sendOpenToUMH() End, Alarm ID=" + item.getID());
		} catch (SQLException e) {
			ErrorHandling.DBError("EMAS_ITM.sendOpenToUMH(), Save Failed For Alarm ID=" + item.getID(), e);
			return;
		}
	}

	private static void sendCloseToUMH(EMAS_ITM_Alarm_Item item) {
		log.debug("EMAS_ITM.sendCloseToUMH() Start, Alarm ID=" + item.getID());
		String alarm_id = item.getID();

		// if there is an open alarm found in send buffer, remove it and do not
		// send close to umh
		UMHSend_Base sendItem = UMHSendHandling.removeOpen_UMH2(alarm_id);
		if (sendItem != null) {
			log.debug("EMAS_ITM.sendCloseToUMH(), Open Alarm Found In Send Buffer, Removed");
			sendItem.deleteFromDB();
		}

		log.debug("EMAS_ITM.sendCloseToUMH(), Open Alarm Not Found In Send Buffer, Send Close To UMH");
		UMHSendHandling.sendClose_UMH2(alarm_id, item.getSendingTime());
		log.debug("EMAS_ITM.sendCloseToUMH() End, Alarm ID=" + item.getID());
	}
}
