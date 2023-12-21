package itransport.oim.oie.util;

import java.util.HashMap;
import java.util.Map;

import itransport.EMASTrafficMeasure;
import itransport.STTrafficMeasure;
import itransport.ea.EATrafficMeasure;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.ope.DB_Link_Data;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class hold all data for _period seconds, then save to
 * database. It is only used in fallback mode.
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
 * 
 * 
 *          Change RP137 STERIA MINDY TAN fuse(EATrafficMeasure[]),
 *          fuse(EAAdjustedSpeed[])
 * 
 */

public class TrafficMeasureHandling {
	private static Map<String, EMASTrafficMeasure> _map = new HashMap<String, EMASTrafficMeasure>();
	private static long _lastTime = System.currentTimeMillis();

	private static Map<String, STTrafficMeasure> _map_st = new HashMap<String, STTrafficMeasure>();
	private static long _lastTime_st = System.currentTimeMillis();

	// For EA Traffic Measure
	private static Map<String, EATrafficMeasure> _map_eatm = new HashMap<String, EATrafficMeasure>();
//	private static long _lastTime_eatm = System.currentTimeMillis();

	// For EA Adjusted Speed
//	private static Map _map_eaas = new HashMap<Object, Object>();
//	private static long _lastTime_eaas = System.currentTimeMillis();

	// For EA Travel Time
//	private static Map _map_eatt = new HashMap<Object, Object>();
//	private static long _lastTime_eatt = System.currentTimeMillis();

	private static boolean _truncateLinkData = false;

	// only be called in fallback mode, OIE directly updates Link_Data table and
	// notifies all CCMs (no DEM)
	public static void fuse(itransport.EMASTrafficMeasure[] tm) {
		// hold data in a hashmap, counting station (==equipment id) is the key
		for (int i = 0; i < tm.length; i++) {
			_map.put(String.valueOf(tm[i].LinkId), tm[i]);

		}
		long time = System.currentTimeMillis();
		if (time - _lastTime >= Configs.getTraffic_Measure_Update_Period() * 1000) {
			itransport.EMASTrafficMeasure[] data = _map.values().toArray(new itransport.EMASTrafficMeasure[0]);
			// truncate old data
			DB_Link_Data.truncate();

			_truncateLinkData = true;
			// save current data to database
			DB_Link_Data.save(data);
			// tell IW that traffic measure arrived and so GIS can refresh
			CorbaEventChannel.sendToAllCCM(new itransport.EMASTrafficMeasure[0]);
			// remember the time
			_lastTime = time;
			// and clear all data, preparing to hold data coming next
			_map.clear();
		}
	}

	// only be called in fallback mode, for Short Tunnel, OIE directly updates
	// Link_Data table and notifies all CCMs (no DEM)
	public static void fuse(itransport.STTrafficMeasure[] tm) {
		// hold data in a hashmap, conting station (==equipment id) is the key
		for (int i = 0; i < tm.length; i++) {
			_map_st.put(String.valueOf(tm[i].LinkId), tm[i]);

		}
		long time = System.currentTimeMillis();
		if (time - _lastTime_st >= Configs.getTraffic_Measure_Update_Period() * 1000) {
			itransport.STTrafficMeasure[] data = _map_st.values().toArray(new itransport.STTrafficMeasure[0]);
			// no truncate old data
			if (!_truncateLinkData) {
				DB_Link_Data.truncate();
				_truncateLinkData = true;
			}
			// save current data to database
			if (!DB_Link_Data.save(data))
				_truncateLinkData = false;

			// tell IW that traffic measure arrived and so GIS can refresh
			CorbaEventChannel.sendToAllCCM(new itransport.EMASTrafficMeasure[0]);
			// remember the time
			_lastTime_st = time;
			// and clear all data, preparing to hold data coming next
			_map_st.clear();
		}
	}

	// only be called in fallback mode, OIE directly updates Link_Data table and
	// notifies all CCMs (no DEM)
	public static void fuse(itransport.ea.EATrafficMeasure[] tm) {
		// hold data in a hashmap, counting station (==equipment id) is the key
		for (int i = 0; i < tm.length; i++) {
			_map_eatm.put(String.valueOf(tm[i].equipId), tm[i]);

		}
		long time = System.currentTimeMillis();
		if (time - _lastTime >= Configs.getTraffic_Measure_Update_Period() * 1000) {
			itransport.ea.EATrafficMeasure[] data = _map_eatm.values().toArray(new itransport.ea.EATrafficMeasure[0]);
			// truncate old data
			DB_Link_Data.truncate();

			_truncateLinkData = true;
			// save current data to database
			DB_Link_Data.save(data);
			// tell IW that traffic measure arrived and so GIS can refresh
			CorbaEventChannel.sendToAllCCM(new EMASTrafficMeasure[0]);
			// remember the time
//			_lastTime_eatm = time;
			// and clear all data, preparing to hold data coming next
			_map_eatm.clear();
		}
	}

}
