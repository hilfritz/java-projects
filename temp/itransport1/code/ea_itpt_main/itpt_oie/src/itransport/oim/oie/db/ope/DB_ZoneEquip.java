package itransport.oim.oie.db.ope;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.db.gis.DB_GIS_FELS_Traffic_Attr;
import itransport.oim.oie.db.gis.DB_GIS_Ptz_Attr;
import itransport.oim.oie.db.gis.DB_GIS_SOS_Attr;
import itransport.oim.oie.db.gis.DB_GIS_Tun_Lus_Attr;
import itransport.oim.oie.db.gis.DB_GIS_VMS_Attr;
import itransport.oim.oie.db.gis.DB_GIS_WEBCAM_Attr;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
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

public class DB_ZoneEquip {
	private static Logger log = Logger.getLogger(DB_ZoneEquip.class);
	public static byte INVALIDATE_ZONE_ID = -1;

	public static byte CTE_TUNNEL_ZONE_ID = 0;

	public static byte CTRL_ROOM_ZONE_ID = 99;
	private static Map<String, Integer> _map = new HashMap<String, Integer>();

	private static Map<String, Byte> _zone_buffer = new HashMap<String, Byte>(); // to speed up zone ID
	// lookup, put it in the
	// buffer
	private static Map<String, Byte> _zone_buffer_ea = new HashMap<String, Byte>(); // to speed up zone ID
	// lookup, put it in the
	// buffer

	static {
		// 1 zone id=-1
		_map.put("com", new Integer(0));
		_map.put("fls", new Integer(1));
		_map.put("mat", new Integer(1));
		_map.put("mac", new Integer(2));
		_map.put("tac", new Integer(2));
		_map.put("hor", new Integer(2));
		_map.put("app", new Integer(2));
		_map.put("ims", new Integer(2));
		_map.put("efw", new Integer(2));
		// end of 1

		// 2 zone id can find from table gisdbo.GIS_FELS_TRAFFIC_ATTR
		_map.put("vtr", new Integer(3)); // gisdbo.GIS_FELS_TRAFFIC_ATTR
		_map.put("det", new Integer(3)); // gisdbo.GIS_FELS_TRAFFIC_ATTR
		_map.put("wcs", new Integer(3)); // gisdbo.GIS_FELS_TRAFFIC_ATTR
		// end of 2

		// 3 zone id==-1 (Invalidate zone id)
		_map.put("mon", new Integer(4)); // gisdbo.GIS_MON_ATTR

		// 4 zone id=0, these equipments id begin with "ax"
		_map.put("air", new Integer(5)); // gisdbo.GIS_PMCS_AIRCON_FAN
		_map.put("rtp", new Integer(6)); // gisdbo.GIS_PMCS_AIRCON_TEMP

		_map.put("tmp", new Integer(7)); // gisdbo.GIS_PMCS_DRAINAGE_PUMP
		_map.put("dwp", new Integer(7)); // gisdbo.GIS_PMCS_DRAINAGE_PUMP
		_map.put("clp", new Integer(7)); // gisdbo.GIS_PMCS_DRAINAGE_PUMP

		_map.put("tms", new Integer(8)); // gisdbo.GIS_PMCS_DRAINAGE_SUMP
		_map.put("dws", new Integer(9)); // gisdbo.GIS_PMCS_DRAINAGE_SUMP
		_map.put("cls", new Integer(9)); // gisdbo.GIS_PMCS_DRAINAGE_SUMP

		_map.put("fir", new Integer(10)); // gisdbo.GIS_PMCS_FIRE_AREA
		_map.put("vdo", new Integer(11)); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE
		_map.put("pdo", new Integer(11)); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE
		_map.put("bre", new Integer(11)); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE
		_map.put("sta", new Integer(11)); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE

		_map.put("pfa", new Integer(12)); // gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN
		_map.put("nfa", new Integer(12)); // gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN

		_map.put("pho", new Integer(13)); // gisdbo.GIS_PMCS_LIGHTING_CONTROL
		_map.put("lln", new Integer(14)); // gisdbo.GIS_PMCS_LIGHTING_LINEBAR
		_map.put("lls", new Integer(14)); // gisdbo.GIS_PMCS_LIGHTING_LINEBAR

		_map.put("lsw", new Integer(15)); // gisdbo.GIS_PMCS_LIGHTING_LINEDIMLVL
		_map.put("lpa", new Integer(16)); // gisdbo.GIS_PMCS_LIGHTING_PANEL
		_map.put("bsw", new Integer(17)); // gisdbo.GIS_PMCS_LIGHTING_SWITCHING
		_map.put("blg", new Integer(18)); // gisdbo.GIS_PMCS_LIGHTING_SWITCHUNIT

		_map.put("hiv", new Integer(19)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hic", new Integer(19)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("ann", new Integer(19)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("hip", new Integer(20)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hvo", new Integer(20)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hio", new Integer(20)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hvf", new Integer(20)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("lmi", new Integer(20)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("hvb", new Integer(21)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("bcp", new Integer(21)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("hvm", new Integer(22)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hvp", new Integer(23)); // GIS_PMCS_POWER_EQUIP
		_map.put("lmo", new Integer(24)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("uvr", new Integer(25)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("dcp", new Integer(25)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("upv", new Integer(25)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("epu", new Integer(25)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("gen", new Integer(26)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("ats", new Integer(27)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("mts", new Integer(27)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("unb", new Integer(27)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("umb", new Integer(27)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("epo", new Integer(28)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("ups", new Integer(29)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("ane", new Integer(30)); // gisdbo.GIS_PMCS_VENT_AIRQUALITY

		_map.put("cot", new Integer(31)); // gisdbo.GIS_PMCS_VENT_AIRQUALITY
		_map.put("coe", new Integer(31)); // gisdbo.GIS_PMCS_VENT_AIRQUALITY
		_map.put("vis", new Integer(31)); // gisdbo.GIS_PMCS_VENT_AIRQUALITY

		_map.put("jfa", new Integer(32)); // gisdbo.GIS_PMCS_VENT_FAN
		_map.put("fpe", new Integer(33)); // gisdbo.GIS_PMCS_VENT_FANPANELEMGCY
		_map.put("fpp", new Integer(34)); // gisdbo.GIS_PMCS_VENT_FANPANELPOWER
		_map.put("tsf", new Integer(35)); // gisdbo.GIS_PMCS_VENT_LEVEL
		// end of 4

		// 5, zone id can find from table gisdbo.GIS_PTZ_ATTR
		_map.put("ptz", new Integer(36)); // gisdbo.GIS_PTZ_ATTR

		// 6, zone id can find from table gisdbo.GIS_SOS_ATTR
		_map.put("sos", new Integer(37)); // gisdbo.GIS_SOS_ATTR

		// 7, zone id can find from table gisdbo.GIS_SOS_ATTR
		_map.put("lus", new Integer(38)); // gisdbo.GIS_SOS_ATTR

		// 8, zone id can find from table gisdbo.GIS_SOS_ATTR
		_map.put("vms", new Integer(39)); // gisdbo.GIS_SOS_ATTR

		_map.put("asi", new Integer(40)); // gisdbo.GIS_VMS_ATTR
		_map.put("ted", new Integer(41)); // gisdbo.GIS_VMS_ATTR,gisdbo.GIS_TUN_VMS_ATTR
		_map.put("tmd", new Integer(42)); // gisdbo.GIS_VMS_ATTR,gisdbo.GIS_TUN_VMS_ATTR
		_map.put("ttd", new Integer(43)); // gisdbo.GIS_VMS_ATTR,gisdbo.GIS_TUN_VMS_ATTR
		// end of 8

		// 9 zone id=-1 for next class id
		_map.put("stg", new Integer(44));

		// 10, zone id can find from table gisdbo.GIS_PTZ_ATTR
		_map.put("web", new Integer(45)); // gisdbo.GIS_PTZ_ATTR version 6.14

		// TT172
		_map.put("bio", new Integer(46));
		_map.put("cup", new Integer(47));
		_map.put("epi", new Integer(48));
		_map.put("esp", new Integer(49));
		_map.put("hio", new Integer(50));
		_map.put("hip", new Integer(51));
		_map.put("hvb", new Integer(52));
		_map.put("hvf", new Integer(53));
		_map.put("hvo", new Integer(54));
		_map.put("ilf", new Integer(55));
		_map.put("la2", new Integer(56));
		_map.put("la3", new Integer(57));
		_map.put("lsc", new Integer(58));
		_map.put("map", new Integer(59));
		_map.put("nav", new Integer(60));
		_map.put("nes", new Integer(61));
		_map.put("new", new Integer(62));
		_map.put("nio", new Integer(63));
		_map.put("nma", new Integer(64));
		_map.put("nmn", new Integer(65));
		_map.put("nws", new Integer(66));
		_map.put("pav", new Integer(67));
		_map.put("pcc", new Integer(68));
		_map.put("pet", new Integer(69));
		_map.put("pew", new Integer(70));
		_map.put("pnw", new Integer(71));
		_map.put("sap", new Integer(72));
		_map.put("sos", new Integer(73));
		_map.put("tio", new Integer(74));
		_map.put("ltc", new Integer(75));
		_map.put("hbb", new Integer(76));
		_map.put("itm", new Integer(77));

		// TT187
		_map.put("dtt", new Integer(3));
		_map.put("psc", new Integer(36));
		_map.put("tic", new Integer(79)); // gisdbo.GIS_VMS_ATTR
		_map.put("tip", new Integer(80)); // gisdbo.GIS_VMS_ATTR
		_map.put("tep", new Integer(81)); // gisdbo.GIS_VMS_ATTR
		_map.put("ttp", new Integer(82)); // gisdbo.GIS_VMS_ATTR
		_map.put("tsp", new Integer(83)); // gisdbo.GIS_VMS_ATTR

		_map.put("mtt", new Integer(84));
		_map.put("att", new Integer(85));
		_map.put("hbc", new Integer(86));
		_map.put("hbd", new Integer(87));
		_map.put("wec", new Integer(88));
	}

	public static byte getZoneID(String equipment_id) {
		Byte zone_id = _zone_buffer.get(equipment_id);
		if (zone_id == null) {
			byte temp = getZoneID_Internal(equipment_id);
			_zone_buffer.put(equipment_id, new Byte(temp));
			return temp;
		} else {
			return zone_id.byteValue();
		}
	}

	public static byte getEAZoneID(String equipment_id) {
		Byte zone_id = _zone_buffer_ea.get(equipment_id);
		if (zone_id == null) {
			byte temp = getEAZoneID_Internal(equipment_id);
			_zone_buffer_ea.put(equipment_id, new Byte(temp));
			return temp;
		} else {
			return zone_id.byteValue();
		}
	}

	private static byte getEAZoneID_Internal(String equipment_id) {
		try {
			return DB_Equipment.getEAZoneID(equipment_id);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return DB_ZoneEquip.INVALIDATE_ZONE_ID;
		}
	}

	private static byte getZoneID_Internal(String equipment_id) {
		if (equipment_id.startsWith("ax")) {
			return 0; // zone id is always 0 for equipment id begins with "ax"
		} else {
			try {
				Integer i = _map.get(GlobalVars.getClassID(equipment_id));
				if (i == null) {
					log.error("Zone ID Not Found for Equipment ID=" + equipment_id);
					return DB_ZoneEquip.INVALIDATE_ZONE_ID;
				}

				switch (i.intValue()) {
				case 0:
				case 1:
				case 2:
					return DB_ZoneEquip.CTRL_ROOM_ZONE_ID;

				case 3:
					return DB_GIS_FELS_Traffic_Attr.getZoneID(equipment_id);

				case 4:
					return DB_ZoneEquip.CTRL_ROOM_ZONE_ID;

				case 36:
				case 45:
					return DB_GIS_Ptz_Attr.getZoneID(equipment_id);

				case 37:
					return DB_GIS_SOS_Attr.getZoneID(equipment_id);

				case 38:
					return DB_GIS_Tun_Lus_Attr.getZoneID(equipment_id);

				case 39:
				case 40:
				case 41:
				case 42:
				case 43:
				case 79:
				case 80:
				case 81:
				case 82:
				case 83:
					return DB_GIS_VMS_Attr.getZoneID(equipment_id);

				case 44:
					return DB_ZoneEquip.CTRL_ROOM_ZONE_ID;

				case 46:
				case 47:
				case 48:
				case 49:
				case 50:
				case 51:
				case 52:
				case 53:
				case 54:
				case 55:
				case 56:
				case 57:
				case 58:
				case 59:
				case 60:
				case 61:
				case 62:
				case 63:
				case 64:
				case 65:
				case 66:
				case 67:
				case 68:
				case 69:
				case 70:
				case 71:
				case 72:
				case 73:
				case 74:
				case 75:
				case 76:
				case 77:
				case 84:
				case 85:
				case 86:
				case 87:
					return DB_ZoneEquip.CTE_TUNNEL_ZONE_ID;
				case 88:
					return DB_GIS_WEBCAM_Attr.getZoneID(equipment_id);

				default:
					return DB_ZoneEquip.INVALIDATE_ZONE_ID;
				}
			} catch (Exception e) {
				ErrorHandling.DBError(e);
				return DB_ZoneEquip.INVALIDATE_ZONE_ID;
			}
		}
	}

}
