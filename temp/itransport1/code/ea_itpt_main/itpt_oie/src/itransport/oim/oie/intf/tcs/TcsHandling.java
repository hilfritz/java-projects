package itransport.oim.oie.intf.tcs;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.Tech_Alarm_TCS;
import itransport.oim.oie.intf.umh.UMHSendHandling;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Implementation of TCS alarm handling logic
 * </p>
 */

public class TcsHandling {
	private static Logger log = Logger.getLogger(TcsHandling.class);
	private static Map<String, TCS_Alarm_Item> buffer = new HashMap<String, TCS_Alarm_Item>();// buffer
																								// to
																								// hold
																								// all
																								// TCS
																								// faults

	public static String getEquipmentClass(Tech_Alarm_TCS alarm) {
		return alarm.alarmId.split("_")[1];
	}

	public static void techAlarmOpen(TCS_Alarm_Item alarm) throws Exception {
		log.debug("TcsHandling.techAlarmOpen() Start, Alarm ID=" + alarm.getID());

		TCS_Alarm_Item old = buffer.get(alarm.getID());
		if (old == null) {
			buffer.put(alarm.getID(), alarm);
			sendOpenToUMH(alarm);
		}

		log.debug("TcsHandling.techAlarmOpen() End, Alarm ID=" + alarm.getID());
	}

	public static void techAlarmClose(TCS_Alarm_Item alarm) {
		log.debug("TcsHandling.techAlarmClose() Start, Alarm ID=" + alarm.getID());
		buffer.remove(alarm.getID());
		sendCloseToUMH(alarm);

		log.debug("TcsHandling.techAlarmClose() End, Alarm ID=" + alarm.getID());
	}

	private static void sendOpenToUMH(TCS_Alarm_Item item) throws Exception {
		log.debug("TcsHandling.sendOpenToUMH() Start, Alarm ID=" + item.getID());
		UMHSend_Base sendItem = item.getSendItem();

		try {
			sendItem.saveToDB(); // first save the send item to db so we can get
									// the unique id
			sendItem.send();
			log.debug("TcsHandling.sendOpenToUMH() End, Alarm ID=" + item.getID());
		} catch (SQLException e) {
			ErrorHandling.DBError("TcsHandling.sendOpenToUMH(), Save Failed For Alarm ID=" + item.getID(), e);
			return;
		}
	}

	private static void sendCloseToUMH(TCS_Alarm_Item item) {
		log.debug("TcsHandling.sendCloseToUMH() Start, Alarm ID=" + item.getID());
		String alarm_id = item.getID();

		// if there is an open alarm found in send buffer, remove it and do not
		// send close to umh
		UMHSend_Base sendItem = UMHSendHandling.removeOpen_UMH2(alarm_id);
		if (sendItem != null) {
			log.debug("TcsHandling.sendCloseToUMH(), Open Alarm Found In Send Buffer, Removed");
			sendItem.deleteFromDB();
		}

		log.debug("TcsHandling.sendCloseToUMH(), Open Alarm Not Found In Send Buffer, Send Close To UMH");
		UMHSendHandling.sendClose_UMH2(alarm_id, item.getClearTime());
		log.debug("TcsHandling.sendCloseToUMH() End, Alarm ID=" + item.getID());
	}
}
