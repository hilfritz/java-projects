package itransport.oim.oie.intf.umh;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.OPE_Status;
import itransport.OPE_Status_ListHolder;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_EMASApp_Item;
import itransport.oim.oie.alarm.tech.Tech_Alarm_EMASTac_Item;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.rtattr.RTAttribute_OPE_Buffer;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: 1) to hold all ope status comes from RT Attribute, IWs can view the
 * status and create OPE alarm form it to send to UMH. (No persistant need
 * because the OPE status comes from RT atttribute when OIE or EMAS interface
 * restarted. 2) to automatically send EMAS App and Tac alarm to UMH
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
 * @author Chen Gang
 * @version 1.0
 */

public class UMHAutomicAlarmHandling {
	private static Logger log = Logger.getLogger(UMHAutomicAlarmHandling.class);
	private static Map<String, OPE_Status> _map = new HashMap<String, OPE_Status>(); // to hold OPE status for IW to
	// view, equipment id the key

	/**
	 * get one ope status of a given equipment id
	 * 
	 * @param eqt_id String
	 * @return OPE_Status
	 */
	private static OPE_Status getFromBuffer(String eqt_id) {
		synchronized (_map) {
			return _map.get(eqt_id);
		}
	}

	/**
	 * When an OPE status comes from RT attribute, put it here and notify all IW, IW
	 * could view the OPE status list and choose non-operation one (with ope=0,1,3)
	 * to create an OPE alarm to send to UMH
	 * 
	 * @param eqt_id    String
	 * @param opeStatus String
	 * @param detDate   long
	 */
	public static void statusChanged_Ope(String eqt_id, String opeStatus, long detDate) {
		if (GlobalVars.isPlatformMode()) { // umh only in platform
			log.debug("UMHAutomicAlarmHandling.statusChanged_Ope() Start, Eqt ID=" + eqt_id + ", Status=" + opeStatus);

			OPE_Status old = getFromBuffer(eqt_id);
			byte zone_id;
			if (old != null) {
				zone_id = old.zoneId; // re-use zone id so we can save some time
			} else {
				zone_id = DB_ZoneEquip.getZoneID(eqt_id); // else read from db
			}

			OPE_Status ope = new OPE_Status(eqt_id, opeStatus, detDate, zone_id, -1);
			synchronized (_map) {
				_map.put(ope.equipID, ope);
			}

			// for UMH2
			if (opeStatus.equals(RTAttribute_OPE_Buffer.OPE_YES2)
					|| opeStatus.equals(RTAttribute_OPE_Buffer.OPE_YES4)) {
				String ope_alarm_id_partial = Tech_Alarm_Base.ORIGIN_EMAS + "_" + eqt_id + "_ope";

				// to send close to UMH if there is already a work order
				UMHSendHandling.sendClose_OPE(ope_alarm_id_partial, detDate);

				// if an equipment become operational, to remove a open alarm
				// from UMH send buffer if any
				UMHSendHandling.removeOpeAlarm(ope_alarm_id_partial);

				// if an equipment become operational, to remove a open alarm
				// from Tech Alarm buffer if any
				// Yang xiaobo April 2006
				TechAlarmHandling.removeOpeAlarm(ope_alarm_id_partial);
				// /////////////////////////////////////////////

			}

			// notify IWs of this event
			// CorbaEventChannel.notifyUMHOPEStatus(ope);--ope status do not
			// need fresh
			log.debug("UMHAutomicAlarmHandling.statusChanged_Ope() End");
		}
	}

	/**
	 * IW to get all current OPE status list
	 * 
	 * @param user_id  String
	 * @param ope_list Equip_Status_SeqHolder
	 * @return int
	 */
	public static int getCurrentOPEStatus(OPE_Status_ListHolder ope_list) {
		synchronized (_map) {
			ope_list.value = _map.values().toArray(new OPE_Status[0]);
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * When an APP status comes from RT attribute, put it in sending buffer
	 * (automatic alarm)
	 * 
	 * @param eqt_id    String
	 * @param opeStatus String
	 * @param detDate   long
	 */
	public static void statusChanged_app(String eqt_id, String status, long detDate) {
		// class id="app" and attribute type="ste", status="0"-->not running or
		// "1"--running
		log.debug("UMHAutomicAlarmHandling.statusChanged_app() Start, Eqt ID=" + eqt_id + ", Status=" + status);
		Tech_Alarm_EMASApp_Item item = new Tech_Alarm_EMASApp_Item(eqt_id, "app", status, detDate);

		if (status.equals("0")) {
			// sending it to UMH
			UMHSendHandling.send(item);
			// for EMAS Ope, App and Tac alarm, save to history db just after
			// send item put in send buffer
			item.saveToHisDB();
		} else if (status.equals("1")) { // remove it from sending buffer
			UMHSendHandling.removeTac_App(item.getID());
		} else { // wrror, invalid status value
			log.error("UMHAutomicAlarmHandling.statusChanged_app(), Invalidate Status Value=" + status);
		}
		log.debug("UMHAutomicAlarmHandling.statusChanged_app() End");
	}

	/**
	 * When a TAC status comes from RT attribute, put it in sending buffer
	 * (automatic alarm)
	 * 
	 * @param eqt_id    String
	 * @param opeStatus String
	 * @param detDate   long
	 */
	public static void statusChanged_Tac(String eqt_id, String status, long detDate) {
		// class_id="tac" && attrType="ste", status="0"-->bad, "1"-->good
		log.debug("UMHAutomicAlarmHandling.statusChanged_Tac() Start, Eqt ID=" + eqt_id + ", Status=" + status);

		Tech_Alarm_EMASTac_Item item = new Tech_Alarm_EMASTac_Item(eqt_id, "tac", status, detDate);
		if (status.equals("0")) {
			// send it to UMH
			UMHSendHandling.send(item);
			// for EMAS Ope, App and Tac alarm, save to history db just after
			// send item put in send buffer
			item.saveToHisDB();
		} else if (status.equals("1")) { // remove it from sending buffer
			UMHSendHandling.removeTac_App(item.getID());
		} else { // wrror, invalid status value
			log.error("UMHAutomicAlarmHandling.statusChanged_Tac(), Invalidate Status Value=" + status);
		}
		log.debug("UMHAutomicAlarmHandling.statusChanged_Tac() End");
	}

}
