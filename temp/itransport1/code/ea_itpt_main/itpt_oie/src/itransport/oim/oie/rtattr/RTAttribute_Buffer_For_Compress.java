package itransport.oim.oie.rtattr;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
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
 * @version 1.0, 10 Jun 2003
 */
class Status_Wrapper {
	String equipId;
	String attrType;
	String attrValue;
	long detDate;

	Status_Wrapper(String equipId, String attrType, String attrValue, long detDate) {
		this.equipId = equipId;
		this.attrType = attrType;
		this.attrValue = attrValue;
		this.detDate = detDate;
	}
}

public class RTAttribute_Buffer_For_Compress {
	private static Logger log = Logger.getLogger(RTAttribute_Buffer_For_Compress.class);
	private static boolean _compress_begin = false;

	private static Map<String, String> _map = new HashMap<String, String>(); // mapping of table name----class
	// id
	private static Map<String, String> _affected_classes = null; // affected class
	private static Map<String, Status_Wrapper> _status = null; // buffer of status during compression

	static {
		// the relationship between table and class id
		_map.put("GISDBO.GIS_FELS_TRAFFIC_ATTR", "vtr");
		_map.put("GISDBO.GIS_FELS_TRAFFIC_ATTR", "det");
		_map.put("GISDBO.GIS_FELS_TRAFFIC_ATTR", "wcs");

		_map.put("GISDBO.GIS_MON_ATTR", "mon");
		_map.put("GISDBO.GIS_PMCS_AIRCON_FAN", "air");
		_map.put("GISDBO.GIS_PMCS_AIRCON_TEMP", "rtp");

		_map.put("GISDBO.GIS_PMCS_DRAINAGE_PUMP", "tmp");
		_map.put("GISDBO.GIS_PMCS_DRAINAGE_PUMP", "dwp");
		_map.put("GISDBO.GIS_PMCS_DRAINAGE_PUMP", "clp");

		_map.put("GISDBO.GIS_PMCS_DRAINAGE_SUMP", "tms");
		_map.put("GISDBO.GIS_PMCS_DRAINAGE_SUMP", "dws");
		_map.put("GISDBO.GIS_PMCS_DRAINAGE_SUMP", "cls");
		_map.put("GISDBO.GIS_PMCS_FIRE_AREA", "fir");

		_map.put("GISDBO.GIS_PMCS_FIRE_DOOR_STAIRCASE", "vdo");
		_map.put("GISDBO.GIS_PMCS_FIRE_DOOR_STAIRCASE", "pdo");
		_map.put("GISDBO.GIS_PMCS_FIRE_DOOR_STAIRCASE", "bre");
		_map.put("GISDBO.GIS_PMCS_FIRE_DOOR_STAIRCASE", "sta");

		_map.put("GISDBO.GIS_PMCS_FIRE_STAIRCASE_FAN", "pfa");
		_map.put("GISDBO.GIS_PMCS_FIRE_STAIRCASE_FAN", "nfa");
		_map.put("GISDBO.GIS_PMCS_LIGHTING_CONTROL", "pho");

		_map.put("GISDBO.GIS_PMCS_LIGHTING_LINEBAR", "lln");
		_map.put("GISDBO.GIS_PMCS_LIGHTING_LINEBAR", "lls");

		_map.put("GISDBO.GIS_PMCS_LIGHTING_LINEDIMLVL", "lsw");
		_map.put("GISDBO.GIS_PMCS_LIGHTING_PANEL", "lpa");
		_map.put("GISDBO.GIS_PMCS_LIGHTING_SWITCHING", "bsw");
		_map.put("GISDBO.GIS_PMCS_LIGHTING_SWITCHUNIT", "blg");

		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "hiv");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "hic");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "ann");

		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "hip");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "hvo");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "hio");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "hvf");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "lmi");

		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "hvb");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "bcp");

		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "hvm");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "hvp");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "lmo");

		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "uvr");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "dcp");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "upv");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "epu");

		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "gen");

		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "ats");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "mts");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "unb");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "umb");

		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "epo");
		_map.put("GISDBO.GIS_PMCS_POWER_EQUIP", "ups");
		_map.put("GISDBO.GIS_PMCS_VENT_AIRQUALITY", "ane");

		_map.put("GISDBO.GIS_PMCS_VENT_AIRQUALITY", "cot");
		_map.put("GISDBO.GIS_PMCS_VENT_AIRQUALITY", "coe");
		_map.put("GISDBO.GIS_PMCS_VENT_AIRQUALITY", "vis");

		_map.put("GISDBO.GIS_PMCS_VENT_FAN", "jfa");
		_map.put("GISDBO.GIS_PMCS_VENT_FANPANELEMGCY", "fpe");
		_map.put("GISDBO.GIS_PMCS_VENT_FANPANELPOWER", "fpp");
		_map.put("GISDBO.GIS_PMCS_VENT_LEVEL", "tsf");
		_map.put("GISDBO.GIS_PTZ_ATTR", "ptz");
		_map.put("GISDBO.GIS_PTZ_ATTR", "web"); // / version 6.14
		_map.put("GISDBO.GIS_SOS_ATTR", "sos");
		_map.put("GISDBO.GIS_TUN_LUS_ATTR", "lus");
		_map.put("GISDBO.GIS_VMS_ATTR", "vms");
		_map.put("GISDBO.GIS_VMS_ATTR", "asi");

		_map.put("GISDBO.GIS_VMS_ATTR", "ted");
		_map.put("GISDBO.GIS_TUN_VMS_ATTR", "ted");

		_map.put("GISDBO.GIS_VMS_ATTR", "tmd");
		_map.put("GISDBO.GIS_TUN_VMS_ATTR", "tmd");
		_map.put("GISDBO.GIS_VMS_ATTR", "ttd");
		_map.put("GISDBO.GIS_TUN_VMS_ATTR", "ttd");
	}

	public static synchronized boolean compressBegin(String[] table_names) {
		log.debug("RTAttribute_Buffer_For_Compress.compressBegin()");
		if (_compress_begin) { // duplicate beigins
			Exception e = new Exception("A Pending Compress Not Ended or Duplicated Compress");
			ErrorHandling.MiscError(e);
			return false;
		} else {
			_compress_begin = true;
			CorbaEventChannel.sendToAllCCM_switchIWGIS_DEM(false);
			// from table name to find class id that be affected
			_affected_classes = new HashMap<String, String>();
			_status = new HashMap<String, Status_Wrapper>();
			for (int i = 0; i < table_names.length; i++) {
				String class_id = _map.get(table_names[i].toUpperCase());
				if (class_id != null) {
					_affected_classes.put(class_id, class_id);
				} else {
					log.debug("RTAttribute_Buffer_For_Compress.compressBegin, Class id not found for table:"
							+ table_names[i]);
				}
			}
			return false;
		}
	}

	public static synchronized boolean compressEnd(boolean success) {
		log.debug("RTAttribute_Buffer_For_Compress.compressEnd()");
		// write all buffered status to RTAttribute handling in a seperate
		// thread
		if (!_compress_begin) { // no begin msg got
			Exception e = new Exception("A Pending Compress not End or Duplicated End Msg");
			ErrorHandling.MiscError(e);
			return false;
		} else {
			CorbaEventChannel.sendToAllCCM_switchIWGIS_DEM(true);
			if (success) {
				_compress_begin = false;
				restoreStatus();
				return true;
			} else { // a failded compress, do nothing, just reset status
				_compress_begin = false;
				return true;
			}
		}
	}

	public static synchronized boolean isCompressBegin() {
		// if a compression is in process
		return _compress_begin;
	}

	public static synchronized boolean isAffected(String class_id) {
		return _affected_classes.containsKey(class_id);
	}

	public static synchronized void saveStatus(String equipId, String attrType, String attrValue, long detDate) {
		Status_Wrapper wrapper = new Status_Wrapper(equipId, attrType, attrValue, detDate);
		_status.put(equipId, wrapper);
	}

	private static void restoreStatus() {
		log.debug("RTAttribure_Buffer_For_Compress.restorStatus() Begin");
		Iterator<Status_Wrapper> it = _status.values().iterator();
		while (it.hasNext()) {
			Status_Wrapper wrapper = it.next();
			String class_id = GlobalVars.getClassID(wrapper.equipId);
			Integer class_no = RTAttribute_ClassID_Mapping.getClassNumber(class_id);
			if (class_no != null) {
				RTAttribute_UpdateDB.processOne(wrapper.equipId, wrapper.attrType, wrapper.attrValue, wrapper.detDate,
						class_no.intValue());
			}
		}
		log.debug("RTAttribure_Buffer_For_Compress.restorStatus() End");
	}

}
