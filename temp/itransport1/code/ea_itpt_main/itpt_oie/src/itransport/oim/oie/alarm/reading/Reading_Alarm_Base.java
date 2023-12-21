package itransport.oim.oie.alarm.reading;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.iw.UserProfile;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The base class of reading alarms, it defines the common features
 * of reading alarm
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003 Yang xiaobo modified march 2006
 */

abstract public class Reading_Alarm_Base {
	protected Logger log = Logger.getLogger(this.getClass());
	protected UserProfile _user_profile;

	// /////////// Yang xiaobo 28/03/2006
	public UserProfile getUserProfile() {
		return _user_profile;
	}

	// //////////////////////// /////////////////

	// public final static int TYPE_TTD_THRESHOLD = 0;
	public final static int TYPE_FIRE_ALARM = 1;
	public final static int TYPE_PMCS_ALARM = 2;

	public final static int TYPE_FIRE_CALLIN = 3;
	public final static int TYPE_PMCS_CALLIN = 4;

	public final static int TYPE_ST_ALARM = 5;
	public final static int TYPE_ST_CALLIN = 6;

	public final static int TYPE_EA_ALARM = 7;

	public final static String STATUS_ACKED = "ACK";
	public final static String STATUS_OPEN = "OPEN";
	public final static String STATUS_CLOSED = "CLOSED";

	public final static String ORIGIN_FIRE = "FR";
	public final static String ORIGIN_FIRE_CALLIN = "CF";

	public final static String ORIGIN_PMCS = "PM";
	public final static String ORIGIN_PMCS_CALLIN = "CP";

	public final static String ORIGIN_ST = "ST";
	public final static String ORIGIN_ST_CALLIN = "CF";

	public final static String ORIGIN_EA = "EA";

	protected boolean _saved = false;

	public abstract String getID();

	protected abstract String createID();

	public abstract void setStatusToACK();

	// public abstract boolean sendAckToEMAS();

	public abstract void setStatusToOpen();

	public abstract void setStatusToClose();

	public abstract boolean isAcknowledged();

	public abstract boolean isClosed();

	public abstract void sendToAllCCMs();

	public abstract void sendAckToAllCCMs();

	public abstract void sendCloseToAllCCMs();

	public abstract void sendCloseWithoutAckToAllCCMs();

	public abstract void sendToAllCCMsReplace();

	public abstract boolean saveToHisDB();

	public abstract void appendDescription();

	public abstract boolean saveToDB();

	public abstract boolean updateClearTimeToDB();

	public abstract boolean deleteFromDB();

	public abstract long getClearTime();

	public abstract void setClearTime(long clearTime);

	public abstract void setUser(UserProfile user_profile);

	public abstract void setStatus(String status);

	public abstract void updateGISDB();

	public abstract boolean passFilter();

	public abstract org.omg.CORBA.Any toAny();

	public abstract int getAlarmType();

	@Override
	public abstract String toString();

	public abstract String equipmentID();

	public abstract boolean needSendCloseToUMH();

	public Reading_Alarm_Base() {
	}

	// if an alarm is send to UMH, the UMH related fields should be updated
	public abstract void updateUMHRelatedFields();

	public abstract UMHSend_Base getSendItem();

	public abstract boolean allowSendToUMH();

	public abstract void setUMHFlag_Wait();

	public abstract boolean isUMHFlag_Wait();

	public abstract void setUMHFlag_Sent();

	public abstract boolean isUMHFlag_Sent();

	public abstract void setUMHFlag_New();

	public abstract boolean isUMHFlag_New();

	public abstract void setUMHFlag_Error();

	public abstract boolean isUMHFlag_Error();

	abstract public boolean canBeRemoved();

	abstract public void logUMHSend(UserProfile user_profile);

	abstract public void logUMHCancelSend(UserProfile user_profile);

	abstract public void UMHDupAlarm();

	abstract public boolean notifyUMHSendSuccess();

	abstract public long getAckTime();

	public abstract boolean updateClearToDB();

	public abstract void setAckTime(long time);

	public abstract void setStatusToAcknowledged();

	// next arrays constain all alarm codes
	// private static final String[] lus = { "daa", "dab", "dac"}; //defect
	// private static final String[] vtr = { "dac", "das"}; //defect
	// private static final String[] det = { "daz", "dac"}; //defect

	// next arrays contain all reading alarm (String[]
	// <class_id>={<alarm_code>,...})
	private static final String[] jfa = { "dsh" };
	private static final String[] ane = { "dsl", "dsh", "ds1", "ds2", "ds3" };
	private static final String[] cot = { "dsl", "dsh", "ds1", "ds2", "ds3" };
	private static final String[] coe = { "dsl", "dsh", "ds1", "ds2" };
	private static final String[] vis = { "dsl", "dsh", "ds1", "ds2", "ds3" };

	private static final String[] air = { "dsh" };
	private static final String[] rtp = { "dsl", "dsh", "dsn" };
	private static final String[] pho = { "ds1", "ds2" };
	private static final String[] blg = { "dsb" };
	private static final String[] tmp = { "dsb", "dsm" };

	private static final String[] tms = { "dsw", "dsl", "dsb" };
	private static final String[] dwp = { "dsm" };
	private static final String[] clp = { "dsm" };
	private static final String[] cls = { "dsw", "dsl" };
	private static final String[] vdo = { "dsc" };

	private static final String[] pdo = { "dsc" };
	private static final String[] sta = { "dst", "dss" };
	private static final String[] pfa = { "dsm" };
	private static final String[] nfa = { "dsm" };
	private static final String[] hiv = { "dsu", "dsv" };

	private static final String[] hic = { "dsu", "dsv" };
	private static final String[] hip = { "dsu", "dso" };
	private static final String[] hvb = { "dsa" };
	private static final String[] hvf = { "dsu", "dso" };
	private static final String[] hvp = { "dsb" };

	private static final String[] dcp = { "dsb" };
	private static final String[] gen = { "dsr", "dsh", "dsb", "ds1", "ds2" };
	private static final String[] ups = { "dsb" };
	private static final String[] ann = { "dsf" };
	private static final String[] bcp = { "dsa" };

	private static final String[] upv = { "dsv" };
	private static final String[] epu = { "dsv" };

	// TT172
	private static final String[] cas = { "dss" };
	private static final String[] cup = { "dso", "dsu" };
	private static final String[] fct = { "dsf", "dsh" };
	private static final String[] gsm = { "ds2" };
	private static final String[] map = { "dsf" };
	private static final String[] sap = { "dsf" };

	// fire alarm Yang xiaobo stf fire alarm added April 2006 for UMH2
	private static final String[] fir = { "dsf", "stf" };

	private static HashMap<String, List<String>> _mapReading = new HashMap<String, List<String>>();
	private static HashMap<String, List<String>> _mapFire = new HashMap<String, List<String>>();

	static {
		// the hashmap will contains all class id as key
		// and corresponding alarm codes (in a list) as value

		// fire alarm
		_mapFire.put("fir", Arrays.asList(fir));

		// reading alarm
		_mapReading.put("jfa", Arrays.asList(jfa));
		_mapReading.put("ane", Arrays.asList(ane));
		_mapReading.put("cot", Arrays.asList(cot));
		_mapReading.put("coe", Arrays.asList(coe));
		_mapReading.put("vis", Arrays.asList(vis));

		_mapReading.put("air", Arrays.asList(air));
		_mapReading.put("rtp", Arrays.asList(rtp));
		_mapReading.put("pho", Arrays.asList(pho));
		_mapReading.put("blg", Arrays.asList(blg));
		_mapReading.put("tmp", Arrays.asList(tmp));

		_mapReading.put("tms", Arrays.asList(tms));
		_mapReading.put("dwp", Arrays.asList(dwp));
		_mapReading.put("clp", Arrays.asList(clp));
		_mapReading.put("cls", Arrays.asList(cls));
		_mapReading.put("vdo", Arrays.asList(vdo));

		_mapReading.put("pdo", Arrays.asList(pdo));
		_mapReading.put("sta", Arrays.asList(sta));
		_mapReading.put("pfa", Arrays.asList(pfa));
		_mapReading.put("nfa", Arrays.asList(nfa));
		_mapReading.put("hiv", Arrays.asList(hiv));

		_mapReading.put("hic", Arrays.asList(hic));
		_mapReading.put("hip", Arrays.asList(hip));
		_mapReading.put("hvb", Arrays.asList(hvb));
		_mapReading.put("hvf", Arrays.asList(hvf));
		_mapReading.put("hvp", Arrays.asList(hvp));

		_mapReading.put("dcp", Arrays.asList(dcp));
		_mapReading.put("gen", Arrays.asList(gen));
		_mapReading.put("ups", Arrays.asList(ups));
		_mapReading.put("ann", Arrays.asList(ann));
		_mapReading.put("bcp", Arrays.asList(bcp));

		_mapReading.put("upv", Arrays.asList(upv));
		_mapReading.put("epu", Arrays.asList(epu));

		// TT172
		_mapReading.put("cas", Arrays.asList(cas));
		_mapReading.put("cup", Arrays.asList(cup));
		_mapReading.put("fct", Arrays.asList(fct));
		_mapReading.put("gsm", Arrays.asList(gsm));
		_mapReading.put("map", Arrays.asList(map));
		_mapReading.put("sap", Arrays.asList(sap));

	}

	public static boolean isPMCSReadingAlarm(String class_id, String alarm_code) {

		List<String> list = _mapReading.get(class_id.toLowerCase());
		if ((list != null) && list.contains(alarm_code.toLowerCase())) {
			return true;
		} else {
			return false;
		}
	}

	public static boolean isFireReadingAlarm(String class_id, String alarm_code) {
		List<String> list = _mapFire.get(class_id.toLowerCase());
		if ((list != null) && list.contains(alarm_code.toLowerCase())) {
			return true;
		} else {
			return false;
		}
	}

}
