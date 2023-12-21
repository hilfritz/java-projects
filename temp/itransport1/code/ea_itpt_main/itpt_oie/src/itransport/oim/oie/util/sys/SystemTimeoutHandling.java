package itransport.oim.oie.util.sys;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import itransport.oim.oie.util.Configs;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: For some I-transport interface (e.g. JEye, ERP, Traffic Scan,
 * RIMSRO), OIE only acts as CORBA server, so there is no way for OIE to know if
 * the interface is down or up. A machanism defined for this senarion that if no
 * message comes for a specific time, the interface will be deemed down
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

public class SystemTimeoutHandling {
	private static Map<String, Long> _map_time = new HashMap<String, Long>();

	public static void pingReceived(String iw_id) {
		synchronized (_map_time) {
			// this function called when an IW send ping to OI
			_map_time.put(iw_id, new Long(System.currentTimeMillis()));
		}
		SystemStatusHandling.statusChangedToGood(iw_id, "IW Ready");
	}

	public static void msgReceived(String id, long time) {
		synchronized (_map_time) {
			// this function called when an interface send msg to OI
			_map_time.put(id, new Long(time));
		}
		SystemStatusHandling.statusChangedToGood(id, "Link Up");
	}

	private static void checkTimeout() {
		List<String> list = new LinkedList<String>();
		// to see if any IW idle for a long time
		synchronized (_map_time) {
			Iterator<String> it = _map_time.keySet().iterator();
			while (it.hasNext()) {
				String id = it.next();
				Long time = _map_time.get(id);
				if (System.currentTimeMillis() - time.longValue() > Configs.getIWTimeoutLength() * 1000L) {
					// this iw is idle for a long time, considered break down
					list.add(id);
				}
			} // while
		} // synch

		while (list.size() > 0) {
			String id = list.remove(0);
			SystemStatusHandling.statusChangedToBad(id, "Timeout Found");

			// special for TrafficScan, OIE only acts as a server for it, so OIE
			// know it is down
			// only from timeout then the external link status of it also need
			// update--Aug. 2005, Chen Gang
			if (System_ID.TRAFFIC_SCAN_INTERFACE.equals(id)) {
				id = System_ID.TRAFFIC_SCAN;
				SystemStatusHandling.statusChangedToBad(id,
						"TrafficScan Supposed Down Due To TafficScan Interface Timeout Found");

				id = System_ID.TRAFFIC_SCAN_NO_TRAFFIC_DATA;
				SystemStatusHandling.statusChangedToBad(id,
						"TrafficScan NoData Due To TafficScan Interface Timeout Found");
			} else if (System_ID.JEYE3_INTERFACE.equals(id)) {
				id = System_ID.JEYE3;
				SystemStatusHandling.statusChangedToBad(id, "JEye Supposed Down Due To JEye Interface Timeout Found");
			} else if (System_ID.TCS_INTERFACE.equals(id)) {
				id = System_ID.TCS;
				SystemStatusHandling.statusChangedToBad(id, "TCS Supposed Down Due To TCS Interface Timeout Found");
			}

		}
	}

	public static void initData() {
		String[] iw_ids = System_ID.getAllIWIDs();
		for (int i = 0; i < iw_ids.length; i++) {
			_map_time.put(iw_ids[i], new Long(System.currentTimeMillis()));

		}
		String[] system_ids = System_ID.getServerOnlySystemIDs();
		for (int i = 0; i < system_ids.length; i++) {
			_map_time.put(system_ids[i], new Long(System.currentTimeMillis()));
		}
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			checkTimeout();
		}
	}

}
