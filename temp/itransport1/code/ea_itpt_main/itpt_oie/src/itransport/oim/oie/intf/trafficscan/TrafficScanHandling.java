package itransport.oim.oie.intf.trafficscan;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.intf.umh.UMHSendHandling;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.sys.SystemStatusHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Implmentation of traffic scan alarm handling logic
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class TrafficScanHandling {
	private static Logger log = Logger.getLogger(TrafficScanHandling.class);
	private static Map<String, TrafficScan_Alarm_Item> _map = new HashMap<String, TrafficScan_Alarm_Item>();// buffer to
																											// hold all
																											// ts faults
	// (TS_FAULT_Buffer), seems no use

	public static void faultAlarmOpen(TrafficScan_Alarm_Item item) {
		String alarm_id = item.getID();
		log.debug("TrafficScanHandling.faultAlarmOpen() Start, Alarm ID=" + alarm_id);

		TrafficScan_Alarm_Item old = _map.get(alarm_id);
		if (old == null) {
			_map.put(alarm_id, item);
			sendOpenToUMH(item);
		}
		// else ignore
		log.debug("TrafficScanHandling.faultAlarmOpen() End, Alarm ID=" + alarm_id);
	}

	public static void faultAlarmClose(TrafficScan_Alarm_Item item) {
		log.debug("TrafficScanHandling.faultAlarmClose() Start, Alarm ID=" + item.getID());
		_map.remove(item.getID());
		sendCloseToUMH(item);
		log.debug("TrafficScanHandling.faultAlarmClose() End, Alarm ID=" + item.getID());
	}

	/*
	 * OIE receives a TrafficScan no traffic measure fault open a. Add the fault
	 * into TS_FAULT_Buffer, b. Update the fault status into OPE database table
	 * GISDBO.GIS_SYS_HEALTH_CONN, c. Broadcast the fault to all IWs for them to
	 * update the System health status. d. Send the fault open to UMH Interface.
	 * (The details will be discussed during UMH phase II)
	 */
	public static void noDataAlarmOpen(TrafficScan_Alarm_Item item) {
		log.debug("TrafficScanHandling.noDataAlarmOpen() Start, Alarm ID=" + item.getID());

		String alarm_id = item.getID();
		TrafficScan_Alarm_Item old = _map.get(alarm_id);

		if (old == null) {
			log.debug("TrafficScanHandling.noDataAlarmOpen(), New Open, Alarm ID=" + alarm_id);
			_map.put(alarm_id, item);
			if (SystemStatusHandling.isSendTrafficScanExtLink())
				sendOpenToUMH(item);
		} else {
			log.debug("TrafficScanHandling.noDataAlarmOpen(), Dup Open, Alarm ID=" + alarm_id);
		}
		SystemStatusHandling.TrafficScan_NoData_Open();
		log.debug("TrafficScanHandling.noDataAlarmOpen() End, Alarm ID=" + alarm_id);
	}

	/*
	 * OIE receives a TrafficScan no traffic measure fault close a. Clear the alarm
	 * from TS_FAULT_Buffer, b. Update the fault status into OPE database table
	 * GISDBO.GIS_SYS_HEALTH_CONN, c. Broadcast the fault to all IWs for them to
	 * update the System health status. d. Send the alarm close to UMH Interface.
	 * The details will be discussed during UMH phase II)
	 */
	public static void noDataAlarmClose(TrafficScan_Alarm_Item item) {
		log.debug("TrafficScanHandling.noDataAlarmClose() Start, Alarm ID=" + item.getID());
		_map.remove(item.getID());
		SystemStatusHandling.TrafficScan_NoData_Close();

		if (SystemStatusHandling.isSendTrafficScanExtLink())
			sendCloseToUMH(item);
		log.debug("TrafficScanHandling.noDataAlarmClose() End, Alarm ID=" + item.getID());
	}

	/*
	 * OIE receives a TrafficScan link down a. Add the fault into TS_FAULT_Buffer,
	 * b. Update the fault status into OPE database table
	 * GISDBO.GIS_SYS_HEALTH_CONN, c. Broadcast the fault to all IWs for them to
	 * update the System health status. d. Send the fault open to UMH Interface.
	 * (The details will be discussed during UMH phase II)
	 */
	public static void linkAlarmOpen(TrafficScan_Alarm_Item item) {
		log.debug("TrafficScanHandling.linkAlarmOpen() Start, Alarm ID=" + item.getID());

		String alarm_id = item.getID();
		TrafficScan_Alarm_Item old = _map.get(alarm_id);

		if (old == null) {
			log.debug("TrafficScanHandling.linkAlarmOpen(), New Open, Alarm ID=" + item.getID());
			_map.put(alarm_id, item);
			if (SystemStatusHandling.isSendTrafficScanExtLink())
				sendOpenToUMH(item);
		} else {
			log.debug("TrafficScanHandling.linkAlarmOpen(), Dup Open, Alarm ID=" + item.getID());
		}
		SystemStatusHandling.TrafficScan_Linkdown();
		log.debug("TrafficScanHandling.linkAlarmOpen() End, Alarm ID=" + item.getID());
	}

	public static void linkAlarmClose(TrafficScan_Alarm_Item item) {
		log.debug("TrafficScanHandling.linkAlarmClose() Start, Alarm ID=" + item.getID());
		_map.remove(item.getID());
		SystemStatusHandling.TrafficScan_Linkup();

		if (SystemStatusHandling.isSendTrafficScanExtLink())
			sendCloseToUMH(item);
		log.debug("TrafficScanHandling.linkAlarmClose() End, Alarm ID=" + item.getID());
	}

	private static void sendOpenToUMH(TrafficScan_Alarm_Item item) {
		log.debug("TrafficScanHandling.sendOpenToUMH() Start, Alarm ID=" + item.getID());
		UMHSend_Base sendItem = item.getSendItem();

		try {
			sendItem.saveToDB(); // first save the send item to db so we can get
									// the unique id
			sendItem.send();
			log.debug("TrafficScanHandling.sendOpenToUMH() End, Alarm ID=" + item.getID());
		} catch (SQLException e) {
			ErrorHandling.DBError("TrafficScanHandling.sendOpenToUMH(), Save Failed For Alarm ID=" + item.getID(), e);
			return;
		}
	}

	private static void sendCloseToUMH(TrafficScan_Alarm_Item item) {
		log.debug("TrafficScanHandling.sendCloseToUMH() Start, Alarm ID=" + item.getID());
		String alarm_id = item.getID();

		// if there is an open alarm found in send buffer, remove it and do not
		// send close to umh
		UMHSend_Base sendItem = UMHSendHandling.removeOpen_UMH2(alarm_id);
		if (sendItem != null) {
			log.debug("TrafficScanHandling.sendCloseToUMH(), Open Alarm Found In Send Buffer, Removed");
			sendItem.deleteFromDB();
		}

		log.debug("TrafficScanHandling.sendCloseToUMH(), Open Alarm Not Found In Send Buffer, Send Close To UMH");
		UMHSendHandling.sendClose_UMH2(alarm_id, item.getSendingTime());
		log.debug("TrafficScanHandling.sendCloseToUMH() End, Alarm ID=" + item.getID());
	}
}
