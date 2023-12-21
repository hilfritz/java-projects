package itransport.oim.oie.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import itransport.Reading_Alarm_Fire;
import itransport.Reading_Alarm_PMCS;
import itransport.Reading_Alarm_ST;
import itransport.Tech_Alarm_EMAS;
import itransport.Tech_Alarm_ERS;
import itransport.Tech_Alarm_GLIDE;
import itransport.Tech_Alarm_JEYE;
import itransport.Tech_Alarm_ST;
import itransport.Traffic_Alert_EMAS;
import itransport.Traffic_Alert_GLIDE;
import itransport.Traffic_Alert_Inference;
import itransport.Traffic_Alert_ST;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Alarm and alert filtering of OIE
 * </p>
 * OI read filter config file to decide if a alarm or alert should be filtered
 * out. For tech alarm, the file format defined as: zone=<zone1>|<zone2>......
 * source=EMAS|GLIDE|JE
 * emas_alarm_type=<class_id>,<alarm_code>|<class_id>,<alarm_code>...
 * glide_alarm_type=<alarm_type>|<alarm_type>...
 * emas_equipment_id=<eqt_id>|<eqt_id>... glide_site_id=<site_id>|<site_id>
 * 
 * For traffic alart, the format defined as:
 * source="DET"|"CLA"|"UCD"|"SOS"|"AID".... zone=<zone1>|<zone2>...
 * emas_equipment_id=<eqt_id>|<eqt_id>...
 * glide_sa=<region>,<sa#>|<region>,<sa#>....
 * 
 * Any alarm or alert meets any of the criterion defined in the filtering files
 * should be ignored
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

public class Filter_Setting {
	private static Logger log = Logger.getLogger(Filter_Setting.class);
	public static String SOURCE_EMAS = "EMAS";
	public static String SOURCE_GLIDE = "GLIDE";

	public static String SOURCE_JEYE = "JEYE";

	public static String SOURCE_ST = "ST";
	public static String SOURCE_ERS = "ERS";
	public static String SOURCE_EA = "EA";

	public static String SOURCE_INFERENCE = "INFERENCE";

	private static boolean _filter_smd = false;

	private static Set<String> _alarm_source = new HashSet<String>();
	private static Set<String> _alarm_zone = new HashSet<String>();
	private static Set<String> _alarm_ea_type = new HashSet<String>();
	private static Set<String> _alarm_emas_type = new HashSet<String>();
	private static Set<String> _alarm_glide_type = new HashSet<String>();
	private static Set<String> _alarm_emas_eqt_id = new HashSet<String>();
	private static Set<String> _alarm_glide_site_id = new HashSet<String>();

	private static Set<String> _alarm_st_type = new HashSet<String>();
	private static Set<String> _alarm_st_eqt_id = new HashSet<String>();

	private static Set<String> _alert_source = new HashSet<String>();
	private static Set<String> _alert_zone = new HashSet<String>();
	private static Set<String> _alert_emas_eqt_id = new HashSet<String>();
	private static Set<String> _alert_ea_eqt_id = new HashSet<String>();
	private static Set<String> _alert_glide_sa = new HashSet<String>();

	public static boolean filterSMD() {
		return _filter_smd;
	}

	public static boolean passFilter(String class_id, String equipID, byte zone_id, String alarmCode) {
		return passAlarmZone(zone_id) && passAlarmEMASEquipmentID(equipID) && passAlarmEMASType(class_id, alarmCode);
	}

	public static boolean passFilter(Reading_Alarm_PMCS alarm) {
		// see if an EMAS alarm is filtered, zone id of reading alarm is always
		// 0
		try {
			return passAlarmSource(Filter_Setting.SOURCE_EMAS) && passAlarmZone((byte) 0)
					&& passAlarmEMASType(GlobalVars.getClassID(alarm.equipmentId), alarm.alarmCode)
					&& passAlarmEMASEquipmentID(alarm.equipmentId);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return false;
		}
	}

	public static boolean passFilter(Reading_Alarm_Fire alarm) {
		// see if an EMAS alarm is filtered, zone id of reading alarm is always
		// 0 (in tunnel)
		return passAlarmSource(Filter_Setting.SOURCE_EMAS) && passAlarmZone((byte) 0)
				&& passAlarmEMASType(GlobalVars.getClassID(alarm.equipmentId), alarm.alarmCode)
				&& passAlarmEMASEquipmentID(alarm.equipmentId);
	}

	public static boolean passFilter(Reading_Alarm_ST alarm) {
		// see if an ST alarm is filtered, zone id of reading alarm is always 0
		try {
			return passAlarmSource(Filter_Setting.SOURCE_ST) && passAlarmZone((byte) 0)
					&& passAlarmSTType(GlobalVars.getClassID_ST(alarm.equipmentId), alarm.alarmCode)
					&& passAlarmSTEquipmentID(alarm.equipmentId);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return false;
		}
	}

	public static boolean passFilter(itransport.Tech_Alarm_EA alarm) {
		// see if an EA alarm is filtered
		return passAlarmSource(Filter_Setting.SOURCE_EA) && passAlarmEAType(GlobalVars.getClassID_EA(alarm.equipID));
	}

	public static boolean passFilter(Tech_Alarm_EMAS alarm) {
		// see if an EMAS alarm is filtered
		return passAlarmSource(Filter_Setting.SOURCE_EMAS) && passAlarmZone(alarm.zoneId)
				&& passAlarmEMASType(GlobalVars.getClassID(alarm.equipmentId), alarm.alarmCode)
				&& passAlarmEMASEquipmentID(alarm.equipmentId);
	}

	public static boolean passFilter(Tech_Alarm_GLIDE alarm) {
		// see if a GLIDE alarm is filtered
		return passAlarmSource(Filter_Setting.SOURCE_GLIDE) && passAlarmZone(alarm.zoneId)
				&& passAlarmGLIDEType(alarm.alarm_type) && passAlarmGLIDESiteID(alarm.source_id);
	}

	public static boolean passFilter(Tech_Alarm_JEYE alarm) {
		// see if a JEye alarm is filtered
		return passAlarmSource(Filter_Setting.SOURCE_JEYE) && passAlarmZone(alarm.zoneId);
	}

	public static boolean passFilter(Tech_Alarm_ST alarm) {
		return passAlarmSource(Filter_Setting.SOURCE_ST) && passAlarmZone(alarm.zoneId);
	}

	// ///////////////////////ver
	// ERS///////////////////////////////////////////////
	public static boolean passFilter(Tech_Alarm_ERS alarm) {
		return passAlarmSource(Filter_Setting.SOURCE_ERS) && passAlarmZone(alarm.zoneId);
	}

	// /////////////////////////////////////////////////////////////////

	public static boolean passFilter(Traffic_Alert_Inference alert) {
		// see if an Inference alert is filtered
		return passAlertSource(Filter_Setting.SOURCE_INFERENCE) && passAlertZone(alert.zoneId);
	}

	public static boolean passFilter(Traffic_Alert_EMAS alert) {
		// see if an EMAS alert is filtered
		return passAlertSource(Filter_Setting.SOURCE_EMAS) && passAlertZone(alert.zoneId)
				&& passAlertEMASEquipmentID(alert.equipmentId);
	}

	public static boolean passFilter(Traffic_Alert_ST alert) {
		// see if an Short Tunnel alert is filtered
		return passAlertSource(Filter_Setting.SOURCE_ST) && passAlertZone(alert.zoneId)
				&& passAlertSTEquipmentID(alert.equipmentId);
	}

	public static boolean passFilter(Traffic_Alert_GLIDE alert) {
		// see if a GLIDE alert is filtered
		return passAlertSource(Filter_Setting.SOURCE_GLIDE) && passAlertZone(alert.zoneId)
				&& passAlertGLIDESA(alert.region_Name, alert.sa_No);
	}

	public static boolean passFilter(itransport.Traffic_Alert_EA alert) {
		// see if a GLIDE alert is filtered
		return passAlertSource(Filter_Setting.SOURCE_EA) && passAlertZone(alert.zoneId)
				&& passAlertEAEquipmentID(alert.equipID);
	}

	// for alarm filtering
	private static boolean passAlarmSource(String source) {
		synchronized (_alarm_source) {
			return !_alarm_source.contains(source);
		}
	}

	private static boolean passAlarmZone(byte zone_id) {
		synchronized (_alarm_zone) {
			return !_alarm_zone.contains(String.valueOf(zone_id));
		}
	}

	private static boolean passAlarmEAType(String class_id) {
		synchronized (_alarm_ea_type) {
			return !_alarm_ea_type.contains(class_id);
		}
	}

	private static boolean passAlarmEMASType(String class_id, String alarm_code) {
		synchronized (_alarm_emas_type) {
			return !_alarm_emas_type.contains(class_id + "_" + alarm_code);
		}
	}

	private static boolean passAlarmSTType(String class_id, String alarm_code) {
		synchronized (_alarm_st_type) {
			return !_alarm_st_type.contains(class_id + "_" + alarm_code);
		}
	}

	private static boolean passAlarmSTEquipmentID(String eqt_id) {
		synchronized (_alarm_st_eqt_id) {
			return !_alarm_st_eqt_id.contains(eqt_id);
		}
	}

	private static boolean passAlarmGLIDEType(int type) {
		synchronized (_alarm_glide_type) {
			return !_alarm_glide_type.contains(String.valueOf(type));
		}
	}

	private static boolean passAlarmEMASEquipmentID(String eqt_id) {
		synchronized (_alarm_emas_eqt_id) {
			return !_alarm_emas_eqt_id.contains(eqt_id);
		}
	}

	private static boolean passAlarmGLIDESiteID(int site_id) {
		synchronized (_alarm_glide_site_id) {
			return !_alarm_glide_site_id.contains(String.valueOf(site_id));
		}
	}

	// for alert filtering
	private static boolean passAlertSource(String source) {
		synchronized (_alert_source) {
			return !_alert_source.contains(source);
		}
	}

	private static boolean passAlertZone(byte zone_id) {
		synchronized (_alert_zone) {
			return !_alert_zone.contains(String.valueOf(zone_id));
		}
	}

	private static boolean passAlertEMASEquipmentID(String eqt_id) {
		synchronized (_alert_emas_eqt_id) {
			return !_alert_emas_eqt_id.contains(eqt_id);
		}
	}

	private static boolean passAlertSTEquipmentID(String eqt_id) {
		synchronized (_alert_emas_eqt_id) {
			return !_alert_emas_eqt_id.contains(eqt_id);
		}
	}

	private static boolean passAlertGLIDESA(String region, int sa_no) {
		synchronized (_alert_glide_sa) {
			return !_alert_glide_sa.contains(region + "_" + String.valueOf(sa_no));
		}
	}

	private static boolean passAlertEAEquipmentID(String eqt_id) {
		synchronized (_alert_ea_eqt_id) {
			return !_alert_ea_eqt_id.contains(eqt_id);
		}
	}

	public static void init() {
		synchronized (_alarm_source) {
			_alarm_source.clear();
		}
		synchronized (_alarm_zone) {
			_alarm_zone.clear();
		}
		synchronized (_alarm_ea_type) {
			_alarm_ea_type.clear();
		}
		synchronized (_alarm_emas_type) {
			_alarm_emas_type.clear();
		}
		synchronized (_alarm_glide_type) {
			_alarm_glide_type.clear();
		}
		synchronized (_alarm_emas_eqt_id) {
			_alarm_emas_eqt_id.clear();
		}
		synchronized (_alarm_glide_site_id) {
			_alarm_glide_site_id.clear();
		}
		synchronized (_alert_source) {
			_alert_source.clear();
		}
		synchronized (_alert_zone) {
			_alert_zone.clear();
		}
		synchronized (_alert_emas_eqt_id) {
			_alert_emas_eqt_id.clear();
		}
		synchronized (_alert_glide_sa) {
			_alert_glide_sa.clear();
		}
		synchronized (_alarm_st_type) {
			_alarm_st_type.clear();
		}
		synchronized (_alarm_st_eqt_id) {
			_alarm_st_eqt_id.clear();
		}

		// OI engine will read in the filter setting properties file during its
		// start-up.
		// This file will contain filters for preventing OI engine from
		// sending certain technical alarms or traffic alert to any IW.
		// The filters are set by alarm source, alarm type, zone, expressway,
		// and individual
		// alarm. Individual alarm can be filtered by equipment ID (for
		// EMAS/J-Eyes III)
		// or site ID (for GLIDE).
		String alarm_filter = Configs.getAlarmFilterConfigFileName();
		if (alarm_filter == null) {
			Exception e = new Exception(
					"Warnning, No Alarm Filtering File Defined, There Will be No Filter Applies to Technical Alarm");
			log.error(e);
		} else {
			processAlarmFilterFile(alarm_filter);
		}

		String alert_filter = Configs.getAlertFilterConfigFileName();
		if (alarm_filter == null) {
			Exception e = new Exception(
					"Warnning, No Alert Filtering File Defined, There Will be No Filter Applies to Traffic Alert");
			log.error(e);
		} else {
			processAlertFilterFile(alert_filter);
		}
	}

	private static void processAlarmFilterFile(String fileName) {
		FileInputStream in = null;
		Properties p = null;
		try {
			in = new FileInputStream(fileName);
			p = new Properties();
			p.load(in);
			parseAlarmFilter(p);
		} catch (IOException e) {
			ErrorHandling.MiscError(e);
		} finally {
			try {
				if (in != null) {
					in.close();
				}
			} catch (IOException ex) {
			}
		}
	}

	private static void processAlertFilterFile(String fileName) {
		FileInputStream in = null;
		Properties p = null;
		try {
			in = new FileInputStream(fileName);
			p = new Properties();
			p.load(in);
			parseAlertFilter(p);
		} catch (IOException e) {
			ErrorHandling.MiscError(e);
		} finally {
			try {
				if (in != null) {
					in.close();
				}
			} catch (IOException ex) {
			}
		}
	}

	private static void parseAlarmFilter(Properties p) {
		String filter_smd = p.getProperty("filter_smd");
		if (filter_smd != null && filter_smd.toLowerCase().equals("true")) {
			log.debug("To Filter SMD Data From Glide");
			_filter_smd = true;
		} else {
			_filter_smd = false;

		}
		synchronized (_alarm_source) {
			// init _alarm_source
			String source = p.getProperty("source");
			log.debug("Alarm Filter Source:" + source);
			if (source != null) {
				StringTokenizer sk = new StringTokenizer(source, "|");
				while (sk.hasMoreTokens()) {
					_alarm_source.add(sk.nextToken());
				}
			}
		}

		synchronized (_alarm_zone) {
			// init _alarm_zone
			String zone = p.getProperty("zone");
			log.debug("Alarm Filter Zone:" + zone);
			if (zone != null) {
				StringTokenizer sk = new StringTokenizer(zone, "|");
				while (sk.hasMoreTokens()) {
					_alarm_zone.add(sk.nextToken());
				}
			}
		}

		// The file will contain Equipment Type to be filtered out
		synchronized (_alarm_ea_type) {
			// init _ea_emas_type
			String ea_alarm_type = p.getProperty("ea_alarm_type");
			log.debug("Alarm Filter EA Alarm Type:" + ea_alarm_type);
			if (ea_alarm_type != null) {
				StringTokenizer sk = new StringTokenizer(ea_alarm_type, "|");

				while (sk.hasMoreTokens()) {
					String temp = sk.nextToken();
					_alarm_ea_type.add(temp);
				}
			}
		}

		synchronized (_alarm_emas_type) {
			// init _alarm_emas_type
			String emas_alarm_type = p.getProperty("emas_alarm_type");
			log.debug("Alarm Filter EMAS Alarm Type:" + emas_alarm_type);
			if (emas_alarm_type != null) {
				StringTokenizer sk = new StringTokenizer(emas_alarm_type, "|");
				// emas_alarm_type=<class_id>,<alarm_code>, so we split it again
				while (sk.hasMoreTokens()) {
					String temp = sk.nextToken();
					int pos = temp.indexOf(',');
					if (pos == -1) { // wrong format
						Exception e = new Exception("Wrong Format of EMAS Alarm Type:" + temp);
						ErrorHandling.MiscError(e);
					} else {
						String temp1 = temp.substring(0, pos);
						String temp2 = temp.substring(pos + 1);
						if (temp1.equals("") || temp2.equals("")) {
							Exception e = new Exception("Wrong Format of EMAS Alarm Type:" + temp);
							ErrorHandling.MiscError(e);
						} else {
							_alarm_emas_type.add(temp1 + '_' + temp2);
						}
					}
				}
			}
		}

		synchronized (_alarm_st_type) {
			// init _alarm_st_type
			String st_alarm_type = p.getProperty("st_alarm_type");
			log.debug("Alarm Filter ST Alarm Type:" + st_alarm_type);
			if (st_alarm_type != null) {
				StringTokenizer sk = new StringTokenizer(st_alarm_type, "|");
				// st_alarm_type=<class_id>,<alarm_code>, so we split it again
				while (sk.hasMoreTokens()) {
					String temp = sk.nextToken();
					int pos = temp.indexOf(',');
					if (pos == -1) { // wrong format
						Exception e = new Exception("Wrong Format of ST Alarm Type:" + temp);
						ErrorHandling.MiscError(e);
					} else {
						String temp1 = temp.substring(0, pos);
						String temp2 = temp.substring(pos + 1);
						if (temp1.equals("") || temp2.equals("")) {
							Exception e = new Exception("Wrong Format of ST Alarm Type:" + temp);
							ErrorHandling.MiscError(e);
						} else {
							_alarm_st_type.add(temp1 + '_' + temp2);
						}
					}
				}
			}
		}

		synchronized (_alarm_glide_type) {
			// init _alarm_glide_type
			String glide_alarm_type = p.getProperty("glide_alarm_type");
			log.debug("Alarm Filter Glide Alarm Type:" + glide_alarm_type);
			if (glide_alarm_type != null) {
				StringTokenizer sk = new StringTokenizer(glide_alarm_type, "|");
				while (sk.hasMoreTokens()) {
					_alarm_glide_type.add(sk.nextToken());
				}
			}
		}

		synchronized (_alarm_emas_eqt_id) {
			// init _alarm_emas_eqt_id
			String emas_equipment_id = p.getProperty("emas_equipment_id");
			log.debug("Alarm Filter EMAS Equipment ID:" + emas_equipment_id);
			if (emas_equipment_id != null) {
				StringTokenizer sk = new StringTokenizer(emas_equipment_id, "|");
				while (sk.hasMoreTokens()) {
					_alarm_emas_eqt_id.add(sk.nextToken());
				}
			}
		}

		synchronized (_alarm_st_eqt_id) {
			// init _alarm_st_eqt_id
			String st_equipment_id = p.getProperty("st_equipment_id");
			log.debug("Alarm Filter ST Equipment ID:" + st_equipment_id);
			if (st_equipment_id != null) {
				StringTokenizer sk = new StringTokenizer(st_equipment_id, "|");
				while (sk.hasMoreTokens()) {
					_alarm_st_eqt_id.add(sk.nextToken());
				}
			}
		}

		synchronized (_alarm_glide_site_id) {
			// init _alarm_glide_site_id
			String glide_site_id = p.getProperty("glide_site_id");
			log.debug("Alarm Filter EMAS Equipment ID:" + glide_site_id);
			if (glide_site_id != null) {
				StringTokenizer sk = new StringTokenizer(glide_site_id, "|");
				while (sk.hasMoreTokens()) {
					_alarm_glide_site_id.add(sk.nextToken());
				}
			}
		}
	}

	private static void parseAlertFilter(Properties p) {
		synchronized (_alert_source) {
			// init _alert_source
			String source = p.getProperty("source");
			log.debug("Alert Filter Source:" + source);
			if (source != null) {
				StringTokenizer sk = new StringTokenizer(source, "|");
				while (sk.hasMoreTokens()) {
					_alert_source.add(sk.nextToken());
				}
			}
		}

		synchronized (_alert_zone) {
			// init _alert_zone.contains
			String zone = p.getProperty("zone");
			log.debug("Alert Filter Source:" + zone);
			if (zone != null) {
				StringTokenizer sk = new StringTokenizer(zone, "|");
				while (sk.hasMoreTokens()) {
					_alert_zone.add(sk.nextToken());
				}
			}
		}

		synchronized (_alert_emas_eqt_id) {
			// init _alert_emas_eqt_id
			String emas_equipment_id = p.getProperty("emas_equipment_id");
			log.debug("Alert Filter EMAS Equipment ID:" + emas_equipment_id);
			if (emas_equipment_id != null) {
				StringTokenizer sk = new StringTokenizer(emas_equipment_id, "|");
				while (sk.hasMoreTokens()) {
					_alert_emas_eqt_id.add(sk.nextToken());
				}
			}
		}
		synchronized (_alert_glide_sa) {
			// init _alert_glide_sa
			String glide_sa = p.getProperty("glide_sa");
			log.debug("Alarm Filter EMAS Equipment ID:" + glide_sa);
			if (glide_sa != null) {
				StringTokenizer sk = new StringTokenizer(glide_sa, "|");
				while (sk.hasMoreTokens()) {
					String temp = sk.nextToken();
					int pos = temp.indexOf(',');
					if (pos == -1) {
						Exception e = new Exception("Wrong Format of GLDIE SA:" + temp);
						ErrorHandling.MiscError(e);
					} else {
						String temp1 = temp.substring(0, pos);
						String temp2 = temp.substring(pos + 1);
						if (temp1.equals("") || temp2.equals("")) {
							Exception e = new Exception("Wrong Format of GLDIE SA:" + temp);
							ErrorHandling.MiscError(e);
						} else {
							_alert_glide_sa.add(temp1 + '_' + temp2);
						}
					}
				}
			}
		}
	}

	private Filter_Setting() {
	}

//	private static void printIterator(String name, Iterator it) {
//		log.debug(name);
//		while (it.hasNext()) {
//			log.debug(it.next());
//		}
//	}

	// public static void main(String[] args) {
	// if (args.length < 1) {
	// System.out
	// .println("Usage: java -cp <class_path> properties_file_name");
	// System.exit(0);
	// }
	// if (!Configs.loadProperties(args[0])) { // properties must be loaded
	// // before doing anything
	// System.out.println("Load properties file " + args[0] + " failed");
	// System.exit(0);
	// }
	//
	// Filter_Setting.init();
	// Filter_Setting.printIterator("alert source",
	// Filter_Setting._alert_source.iterator());
	// Filter_Setting.printIterator("alert zone", _alert_zone.iterator());
	// Filter_Setting.printIterator("alert emas eqt id",
	// _alert_emas_eqt_id.iterator());
	// Filter_Setting.printIterator("alert glide sa",
	// _alert_glide_sa.iterator());
	//
	// Filter_Setting.printIterator("alarm source", _alarm_source.iterator());
	// Filter_Setting.printIterator("alarm zone", _alarm_zone.iterator());
	// Filter_Setting.printIterator("alarm emas type",
	// _alarm_emas_type.iterator());
	// Filter_Setting.printIterator("alarm glide type",
	// _alarm_glide_type.iterator());
	// Filter_Setting.printIterator("alarm emas eqt id",
	// _alarm_emas_eqt_id.iterator());
	// Filter_Setting.printIterator("alarm glide site id",
	// _alarm_glide_site_id.iterator());
	//
	// }

}
