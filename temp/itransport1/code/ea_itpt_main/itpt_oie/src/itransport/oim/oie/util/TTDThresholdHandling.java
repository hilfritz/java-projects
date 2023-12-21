package itransport.oim.oie.util;

import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.TTDThresholdStruct;
import itransport.Tech_Alarm_TTDThreshold;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_TTDThreshold_Item;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_TTD_Threshold;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.logging.LogString;

/**
 * <p>
 * Title: TTDThresholdHandling
 * </p>
 * <p>
 * Description: Handles TTD threshold requests
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */
class TTDInfo {
	String dest;
	int travel_time;
	int delay;

	TTDInfo() {
	}

}

public class TTDThresholdHandling {
	private static Logger log = Logger.getLogger(TTDThresholdHandling.class);

	public static final String THRESHOLD_PROBLEM_CODE = "TH";

	private static TTDThresholdBuffer _buffer = new TTDThresholdBuffer();

	/**
	 * Loads from database and add to buffer. Required to be executed for this class
	 * to function
	 * 
	 * @return True if ok.
	 */
	public static boolean init() {
		TTDThresholdStruct[] thresholdList = null;
		try {
			thresholdList = DB_TTD_Threshold.retrieveAllThresholds();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return false;
		}

		_buffer.clear();
		_buffer.add(thresholdList);
		return true;
	} // end init()

	/**
	 * Modifies equipment's thresolds, informs other CCMs and Logs transaction.
	 * 
	 * @param userID       The user making the transaction.
	 * @param equipID      Equipment for modification
	 * @param ttdThreshold The new threshold
	 * @return Number of rows affected.
	 */
	public static int updateTTDThreshold(String userID, String equipID, TTDThresholdStruct ttdThreshold) {
		int count = 0;
		log.debug("TTDThresholdHandling.updateTTDThreshold() START");
		boolean exist = _buffer.exist(equipID);

		try {
			if (exist) {
				count = DB_TTD_Threshold.updateEquipThreshold(ttdThreshold);
			} else {
				count = DB_TTD_Threshold.insertEquipThreshold(ttdThreshold);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_TTDThresholdUpdate(ttdThreshold);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(ttdThreshold);
				DB_His_Log.logOPECmd(config, "THOLD_CONF", equipID, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
			// update buffer
			init();
		}
		log.debug("TTDThresholdHandling.updateTTDThreshold() END");

		return count;
	} // end updateTTDThreshold()

	/**
	 * Gets an equipment's threshold
	 * 
	 * @param equipID The equipment's threshold to obtain
	 * @return A structure containing the threshold
	 */
	public static TTDThresholdStruct getTTDEquipThreshold(String equipID) {
		log.debug("TTDThresholdHandling.getTTDEquipThreshold() START");
		TTDThresholdStruct returnStruct = _buffer.getThresholdStruct(equipID);

		// TTDThresholdStruct returnStruct = null;
		// try {
		// returnStruct = DB_TTD_Threshold.retrieveEquipThreshold(equipID);
		// }
		// catch (Exception e) {
		// ErrorHandling.DBError(e);
		// }
		log.debug("TTDThresholdHandling.getTTDEquipThreshold() END");
		return returnStruct;
	} // end getTTDEquipThreshold()

	/**
	 * Gets all thresholds from TTDs
	 * 
	 * @return A structure containing all thresholds
	 */
	public static TTDThresholdStruct[] getTTDThresholds() {
		log.debug("TTDThresholdHandling.getTTDThresholds() START");
		TTDThresholdStruct[] returnStruct = _buffer.getAllThresholdStructs();
		// TTDThresholdStruct[] returnStruct = null;
		// try {
		// returnStruct = DB_TTD_Threshold.retrieveAllThresholds();
		// }
		// catch (Exception e) {
		// ErrorHandling.DBError(e);
		// }
		log.debug("TTDThresholdHandling.getTTDThresholds() END");
		return returnStruct;
	} // end getTTDThresholds()

	// public static float

	/**
	 * checks if the equipment-destination's time is beyond threshold given by
	 * within +/- 50% of stated value. Assumes equipment-destination exists. Else
	 * return true but is not meaningful
	 * 
	 * @param equipID     Equipment ID
	 * @param destination Destination
	 * @param time        Time
	 * @return True if over the threhsold range.
	 */
	public static boolean isOverThreshold(String equipID, String destination, int time) {
		if (!_buffer.exist(equipID, destination)) {
			new Exception("Threshold of Equipment ID=" + equipID + " not Found. Equals To Over Threshold");
			// version 6.33
			// ErrorHandling.MiscError(e);
			return false;
		}

		boolean isOverThreshold = true;
		float val = _buffer.getThreshold(equipID, destination);

		// added ver 6.23 by H.B.
		float upperLimit = Configs.getTTDThresholdMaxFactor() * val;
		float lowerLimit = Configs.getTTDThresholdMinFactor() * val;

		if (time <= upperLimit && time >= lowerLimit) {
			isOverThreshold = false;
		}
		return isOverThreshold;
	} // end isOverThreshold

	public static boolean exist(String equipID, String destination) {
		return _buffer.exist(equipID, destination);
	} // end existEquipmentThreshold()

	public static String[] parseSSTValueToStrings(String s) {
		try {
			List<String> list = new LinkedList<String>();
			TTDInfo[] info = parseSSTValue(s);
			for (int i = 0; i < info.length; i++) {
				if (info[i] == null) {
					list.add(" ");
					list.add(" ");
				} else {
					list.add(info[i].dest);
					list.add(String.valueOf(info[i].travel_time));
				}
			}

			while (list.size() < 12)
				list.add(" ");

			return list.toArray(new String[0]);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			String[] ret = new String[12];
			for (int i = 0; i < ret.length; i++)
				ret[i] = " ";
			return ret;
		}
	}

	public static TTDInfo[] parseSSTValue(String s) {
		// sst value comes with lines seperated by "," and elements in lines
		// seperated by " "
		// sample: a1 b1 c1,a2 b2 c2,a3 b3 c3
		// or: a1 b1 c1/a2 b2 c2,a3 b3 c3,a4 b4 c4
		// or some lines can be empty (line1 and line2 empty):,,a3 b3 c3
		// or (line3 is empty):a1 b1 c1,a2 b2 c2,
		// or all lines can be empty: ,,

		List<TTDInfo> list = new LinkedList<TTDInfo>();
		String[] lines = getLines(s);
		for (int i = 0; i < lines.length; i++) {
			String[] pages = getPages(lines[i]);
			for (int j = 0; j < pages.length; j++) {
				TTDInfo info = getTTDInfo(pages[j]);
				list.add(info);
			}
		}
		return list.toArray(new TTDInfo[0]);
	}

	// to seperate string into array by space
	// but the road name may contain space, so get the elements from back to
	// front
	private static TTDInfo getTTDInfo(String s) {
		if (s == null)
			return null;

		try {
			StringTokenizer st = new StringTokenizer(s);
			int c = st.countTokens();
			if (c < 1)
				return null;

			LinkedList<String> list = new LinkedList<String>();
			while (st.hasMoreTokens()) {
				list.add(st.nextToken());
			}

			TTDInfo info = new TTDInfo();

			// /////// Version 6.16 Only for old TTD e.g. eqtID=aattd_v319,
			// attrType=sst, attrValue= 11, 9, 13
			if (c == 1) {
				info.delay = 0;
				info.travel_time = Integer.parseInt(s.trim());
				info.dest = " ";
				return info;
			}
			// ////////////////////////////////////////////

			// last one is delay time
			info.delay = Integer.parseInt(list.removeLast());
			// second last is travel time
			info.travel_time = Integer.parseInt(list.removeLast());
			// the reminder is road name
			info.dest = list.removeLast();
			while (list.size() > 0) {
				info.dest = list.removeLast() + " " + info.dest;
			}
			if (info.dest.equals(""))
				info.dest = " ";

			return info;
		} catch (Exception e) {
			ErrorHandling.MiscError("Parse Error For Value=" + s, e);
			return null;
		}
	}

	// to seperate string into array by ',', there must be 3 lines
	private static String[] getLines(String s) {
		s += ","; // make the string terminated with ","

		List<String> list = new LinkedList<String>();
		StringBuffer sb = new StringBuffer("");
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c != ',') {
				sb.append(c);
			} else { // a new line (maybe empty)
				list.add(sb.toString());
				sb = new StringBuffer();
			}
		}
		return list.toArray(new String[0]);
	}

	// to seperate string into array by '/', there must be 2 pages
	private static String[] getPages(String s) {
		String[] ret = { "", "" };
		try {
			String temp = s + "/"; // make the string terminated with "/"
			int index1 = temp.indexOf("/");
			int index2 = temp.lastIndexOf("/");
			if (index1 == index2) {
				ret[0] = s;
				ret[1] = null;
				return ret;
			} else {
				ret[0] = s.substring(0, index1);
				ret[1] = s.substring(index1 + 1);
				return ret;
			}
		} catch (Exception e) {
			ErrorHandling.MiscError(s, e);
			return ret;
		}
	}

	public static boolean handleTTDThresholdAlarm(String equipId, String attrType, String attrValue, long detDate) {
		boolean ret = false;
		try {
			TTDInfo[] info = parseSSTValue(attrValue);
			for (int i = 0; i < info.length; i++) {
				if (info[i] != null) {
					if (isOverThreshold(equipId, info[i].dest, info[i].travel_time)) {
						int val = _buffer.getThreshold(equipId, info[i].dest); // added
																				// April
																				// 15,
																				// 2005,
																				// Chen
																				// Gang
						handleNew(equipId, detDate, info[i].dest, info[i].travel_time, val); // found a alarm
																								// handle it
						ret = true; // and return true, which means that we have
									// a threshold alarm
					}
				}
			}
			return ret;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return ret;
		}
	}

	private static void handleNew(String equipId, long detDate, String destination, int time, int timeDelay) {
		Tech_Alarm_TTDThreshold alarm_data = new Tech_Alarm_TTDThreshold("", "", (byte) 0, detDate, 0, 0, "", equipId,
				destination, time, timeDelay, "", // UMH_send_flag,
				0L, // report_time,
				(byte) 0, // work_order_priority,
				"", // reported_failure_class,
				"", // remarks,
				"", // reported_by,
				"", // caller_name,
				"", // caller_contact_no,
				0L, // long caller_time,
				"", // cso_name,
				false, (short) Tech_Alarm_Base.UMH_ORIGIN_EMAS);/*
																 * ver 6.26 - MJR94 - new "Caller_Origin" field
																 */

		Tech_Alarm_TTDThreshold_Item alarm = new Tech_Alarm_TTDThreshold_Item(alarm_data);
		TechAlarmHandling.handleNew(alarm);
	}
}

/**
 * <p>
 * Title: TTDThresholdBuffer
 * </p>
 * <p>
 * Description: Implements memory buffer to enable a faster TTD_Threshold search
 * It has two hashtables to facilitate retrievals of thresholds.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0
 */
class TTDThresholdBuffer {
	private final Hashtable<String, Integer> _htKey; // handles key(equipID + destination) search for
	// threshold value
	private final Hashtable<String, TTDThresholdStruct> _htEqt; // handles equipID search for TTDThresholdStruct

	public TTDThresholdBuffer() {
		_htKey = new Hashtable<String, Integer>();
		_htEqt = new Hashtable<String, TTDThresholdStruct>();
	}

	/**
	 * Clears the buffer
	 */
	synchronized public void clear() {
		_htKey.clear();
		_htEqt.clear();
	}

	/**
	 * Adds a list of thresholds
	 * 
	 * @param structList Array of TTDThresholdstruct
	 */
	synchronized public void add(TTDThresholdStruct[] structList) {
		for (int i = 0; i < structList.length; i++) {
			addStruct(structList[i]);
		}
	} // end add()

	/**
	 * Adds a threshold
	 * 
	 * @param struct TTDThresholdstruct
	 */
	synchronized public void add(TTDThresholdStruct struct) {
		addStruct(struct);
	} // end add()

	/**
	 * Returns threshold value based on Equipment and destination
	 * 
	 * @param eqtID       Equipment ID
	 * @param destination Destination
	 * @return threshold value. -1 if not found.
	 */
	synchronized public int getThreshold(String eqtID, String destination) {
		Integer i = _htKey.get(toKey(eqtID, destination));
		if (i != null) {
			return i.intValue();
		} else {
			Logger.getLogger(TTDThresholdHandling.class)
					.error("Threshold Not Found for Equipment Id=" + eqtID + ",0 Will be Used as Threshod");
			return 0;
		}
	} // end getThreshold()

	/**
	 * Returns a threshold structure based on an equipment ID
	 * 
	 * @param eqtID Equipment ID
	 * @return threshold structure
	 */
	synchronized public TTDThresholdStruct getThresholdStruct(String eqtID) {
		return _htEqt.get(eqtID);
	} // end getThresholdStruct()

	/**
	 * Returns all the threshold structs
	 * 
	 * @return An Array of threshold structs
	 */
	synchronized public TTDThresholdStruct[] getAllThresholdStructs() {
		TTDThresholdStruct[] returnStruct = null;
		Vector<TTDThresholdStruct> vtr = new Vector<TTDThresholdStruct>(_htEqt.values());
		if (vtr.size() != 0) {
			returnStruct = vtr.toArray(new TTDThresholdStruct[0]);
		} else {
			returnStruct = new TTDThresholdStruct[0];
		}
		return returnStruct;
	} // end getAllThresholdStructs()

	/**
	 * Checks if the equipment-destination exists
	 * 
	 * @param eqtID       Equipment ID
	 * @param destination Destination
	 * @return True if exist
	 */
	synchronized public boolean exist(String eqtID, String destination) {
		String key = toKey(eqtID, destination);
		return existKey(key);
	} // end exist()

	/**
	 * Checks if equipment exists
	 * 
	 * @param equipID The equipment ID
	 * @return true if exist
	 */
	synchronized public boolean exist(String equipID) {
		return existEquipID(equipID);
	} // end exist()

	private void addStruct(TTDThresholdStruct struct) {
		String equipID = struct.EQT_ID;
		String destination = null;
		short threshold = 0;

		String key = null;
		for (int i = 0; i < struct.TTT_LIST.length; i++) {
			destination = struct.TTT_LIST[i].DESTINATION;
			threshold = struct.TTT_LIST[i].THRESHOLD;
			key = toKey(equipID, destination);
			// remove value if already existing.
			if (existKey(key)) {
				_htKey.remove(key);
				_htEqt.remove(equipID);
			}
			// add to buffer (2 hashtables)
			_htKey.put(key, new Integer(threshold));
			_htEqt.put(equipID, struct);
		}
	} // end addStruct()

	private String toKey(String eqtID, String destination) {
		return eqtID + ":" + destination;
	}

	private boolean existKey(String key) {
		return _htKey.containsKey(key);
	} // end existKey()

	private boolean existEquipID(String equipID) {
		return _htEqt.containsKey(equipID);
	} // end existEquipID()

//	public static void main(String[] args) {
//		String[] ret;
//		// sst value comes with lines seperated by "," and elements in lines
//		// seperated by " "
//		// sample: a1 b1 c1,a2 b2 c2,a3 b3 c3
//		// or: a1 b1 c1/a2 b2 c2,a3 b3 c3,a4 b4 c4
//		// or some lines can be empty (line1 and line2 empty):,,a3 b3 c3
//		// or (line3 is empty):a1 b1 c1,a2 b2 c2,
//		// or all lines can be empty: ,,
//		String s1 = "a1 b1 c1,a2 b2 c2,a3 b3 c3";
//		String s2 = "a1 b1 c1/a2 b2 c2,a3 b3 c3,a4 b4 c4";
//		String s3 = ",,a3 b3 c3";
//		String s4 = "a1 b1 c1,a2 b2 c2,";
//		String s5 = ",,";
//
//		ret = TTDThresholdHandling.parseSSTValueToStrings(s1);
//		ret = TTDThresholdHandling.parseSSTValueToStrings(s2);
//		ret = TTDThresholdHandling.parseSSTValueToStrings(s3);
//		ret = TTDThresholdHandling.parseSSTValueToStrings(s4);
//		ret = TTDThresholdHandling.parseSSTValueToStrings(s5);
//	}

} // end class TTDThresholdBuffer
