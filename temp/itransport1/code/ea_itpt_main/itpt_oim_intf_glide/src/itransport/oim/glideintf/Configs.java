package itransport.oim.glideintf;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import au.gov.nsw.rta.tsb.util.Constants;
import au.gov.nsw.rta.tsb.util.DesEncrypter;
import itransport.utils.PropertiesUtil;
import itransport.utils.security.JCU;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Loads All GlideInterface Properties in to Buffer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 23 Jun 2003 The DayofWeek value (0 = Sunday, 1 = Monday, 2 =
 *          Tuesday, 3 = Wednesday, 4 = Thursday, 5 = Friday, 6 = Saturday)
 *          represents the day of the week
 */

class ScheduleParkSite_Wrapper {
	int DayofWeek;
	String startTime;
	String endTime;

	ScheduleParkSite_Wrapper(int DayofWeek, String startTime, String endTime) {
		this.DayofWeek = DayofWeek;
		this.startTime = startTime;
		this.endTime = endTime;

	}
}

public class Configs {

	private static Properties _props;
	private static JCU _jcu = new JCU();
	private static DesEncrypter desEncrypter = null;

	private static Logger _log = Logger.getLogger(Configs.class);

	static {
		try {
			desEncrypter = new DesEncrypter(Constants.SHARED_PASS_PHRASE);
		} catch (Exception ex) {
			_log.error("Error in creating DesEncrypter", ex);
		}
	}

	public static void main(String[] args) {
		try {
			if (args.length == 2) {
				if (args[0].equals("Glide_Encrypt")) {
					System.out.println("Encrypted Password: " + desEncrypter.encrypt(args[1]));
					return;
				} else if (args[0].equals("Glide_Decrypt")) {
					System.out.println("Decrypted Password: " + desEncrypter.decrypt(args[1]));
					return;
				} else if (args[0].equals("Itpt_Encrypt")) {
					System.out.println("Encrypted Password: " + _jcu.encrypt(args[1]));
					return;
				} else if (args[0].equals("Itpt_Decrypt")) {
					System.out.println("Decrypted Password: " + getDecrypted(args[1]));
					return;
				}
			}
		} catch (Exception ex) {
			_log.error(ex);
		}

		System.out.println("For Glide Password");
		System.out.println("Usage1: Glide_Encrypt password");
		System.out.println("Usage2: Glide_Decrypt password");
		System.out.println("Usage3: Itpt_Encrypt password");
		System.out.println("Usage4: Itpt_Decrypt password");
	}

	/**
	 * Loads Properties into Buffer
	 * 
	 * @param propfilelocation
	 * @return
	 */
	public static void loadProperties(String propfilelocation) {
		try {
			_props = new Properties();
			PropertiesUtil.initApplicationProperties(propfilelocation, _props);
		} catch (Exception pe) {
			_log.error(pe);
			System.exit(1);
		}
	}

	public static int getRunningMode() {
		return Integer.parseInt(_props.getProperty("RunningMode"));
	}

	public static String getOIENameServerHost() {
		String host = System.getProperty("OIENameServerHost");
		if (host == null) {
			host = _props.getProperty("OIENameServerHost", "");
		}
		return host;
	}

	public static int getOIENameServerPort() {
		String port = System.getProperty("OIENameServerPort");
		if (port == null) {
			port = _props.getProperty("OIENameServerPort", "");
		}
		return Integer.parseInt(port);
	}

	public static String getOIEORBInitRef() {
		String host = getOIENameServerHost();
		String port = String.valueOf(getOIENameServerPort());
		return "NameService=corbaloc:iiop:" + host + ":" + port + "/NameService";
	}

	public static String getProjectContextName() {
		return _props.getProperty("ProjectContextName", "");
	}

	public static String getOIEContextName() {
		return _props.getProperty("OIContextName", "");
	}

	public static String getGlideOIContextName() {
		return _props.getProperty("GlideOIContextName", "");
	}

	public static String getOIEGlideContextName() {
		return _props.getProperty("OIGlideContextName", "");
	}

	public static String getGlideContextName() {
		return _props.getProperty("GlideContextName");
	}

	public static String getFullContextName() {
		String projCtxtName = _props.getProperty("ProjectContextName", "");
		String OICtxtName = _props.getProperty("OIContextName", "");
		String glideOICtxtName = _props.getProperty("GlideOIContextName", "");
		return projCtxtName + "/" + OICtxtName + "/" + glideOICtxtName;
	}

	public static String getScatsNameServerHost() {
		return _props.getProperty("ScatsNameServerHost", "");
	}

	public static int getScatsNameServerPort() {
		return Integer.parseInt(_props.getProperty("ScatsNameServerPort", ""));
	}

	public static String getScatsContextName() {
		return _props.getProperty("ScatsContextName");
	}

	// for simulating alarms getGlideScatsContextName()
	public static String getGlideScatsContextName() {
		return _props.getProperty("GlideScatsContextName");
	}

	public static short getScatsUserId() {
		return (short) Integer.parseInt(_props.getProperty("ScatsUserId", ""));
	}

	public static String getScatsPassword() {
		return getGlideEncrypted(getDecrypted(_props.getProperty("ScatsPassword", "")));
	}

	public static String getScatsORBInitRef() {
		String host = getScatsNameServerHost();
		String port = String.valueOf(getScatsNameServerPort());
		return "NameService=corbaloc:iiop:" + host + ":" + port + "/NameService";
	}

	public static int getScatsMessageTimeLimit() {
		return Integer.parseInt(_props.getProperty("ScatsMessageTimeLimit", "120"));
	}

	public static int getScatsChannelsRetryPeriod() {
		return Integer.parseInt(_props.getProperty("ScatsChannelsRetryPeriod", "120"));
	}

	public static int getLinksMonitorPeriod() {
		return Integer.parseInt(_props.getProperty("LinksMonitorPeriod", "10"));
	}

	public static String getAlarmFilterFile() {
		return _props.getProperty("AlarmsFilterFile");
	}

	public static String getAbbreviatorLocation() {
		return _props.getProperty("AbbreviatorLocation");
	}

	public static int getConfigDataInterval() {
		return Integer.parseInt(_props.getProperty("ConfigDataInterval", "604800000"));
	}

	/**
	 * get parked alarm file checking interval from property file Yang xiaobo
	 * 01/05/2005
	 * 
	 * @return
	 */
	public static long getParkedAlarmFileCheckingInterval() {
		return Integer.parseInt(_props.getProperty("ParkedAlarmFileCheckingInterval", "1440"));
	}

	public static String getManualMapMatchContext() {
		return _props.getProperty("MapMatchContextName");
	}

	public static int getSMDOccurence() {
		return Integer.parseInt(_props.getProperty("SMDOccurence"));
	}

	public static int getUCDOccurence() {
		return Integer.parseInt(_props.getProperty("UCDOccurence"));
	}

	public static int getUCDFrequency() {
		return Integer.parseInt(_props.getProperty("UCDFrequency"));
	}

	public static int getEventLogPeriod() {
		return Integer.parseInt(_props.getProperty("EventLogPeriod"));
	}

	public static int getEventLogOffset() {
		return Integer.parseInt(_props.getProperty("EventLogOffset"));
	}

	public static int getGlideOIERetryPeriod() {
		return Integer.parseInt(_props.getProperty("GlideOIERetryPeriod"));
	}

	public static int getScatsLinkUpToOIE() {
		return Integer.parseInt(_props.getProperty("ScatsLinkUpToOIE"));
	}

	public static int getMainThreadSleepTime() {
		return Integer.parseInt(_props.getProperty("MainThreadSleepTime"));
	}

	public static String getOPEDBURL() {
		return _props.getProperty("OPEDBURL");
	}

	public static String getOPEDBUserName() {
		return _props.getProperty("OPEDBUserName");
	}

	public static String getOPEDBPassword() {
		return getDecrypted(_props.getProperty("OPEDBPassword"));
	}

	public static String getGISDBURL() {
		return _props.getProperty("GISDBURL");
	}

	public static String getGISDBUserName() {
		return _props.getProperty("GISDBUserName");
	}

	public static String getGISDBPassword() {
		return getDecrypted(_props.getProperty("GISDBPassword"));
	}

//	public static String getFBDBURL() {
//		return _props.getProperty("FBDBURL");
//	}

//	public static String getFBDBUserName() {
//		return _props.getProperty("FBDBUserName");
//	}

//	public static String getFBDBPassword() {
//		return getDecrypted(_props.getProperty("FBDBPassword"));
//	}

	public static String getHISTDBURL() {
		return _props.getProperty("HISTDBURL");
	}

	public static String getHISTDBUserName() {
		return _props.getProperty("HISTDBUserName");
	}

	public static String getHISTDBPassword() {
		return getDecrypted(_props.getProperty("HISTDBPassword"));
	}

	public static int getRequestTimeOut() {
		return Integer.parseInt(_props.getProperty("RequestTimeOut"));
	}

	public static int WaitForRegionStoredPlans() {
		return Integer.parseInt(_props.getProperty("WaitForRegionStoredPlans"));
	}

	public static int WaitForSiteStoredPlans() {
		return Integer.parseInt(_props.getProperty("WaitForSiteStoredPlans"));
	}

	public static String GlideStartTimeFileName() {
		return _props.getProperty("GlideStartTimeFileName");
	}

	public static String GlideEndTimeFileName() {
		return _props.getProperty("GlideEndTimeFileName");
	}

	/**
	 * For Debugging, can stop sending det counts to oie (tihub)
	 * 
	 * @return
	 */
	public static String sendDetCountsToOIE() {
		return _props.getProperty("DetCountsToOIE");
	}

	/**
	 * Returns Alarm Filter Properties
	 * 
	 * @return
	 */
	public static Set<String> getAlarmFilters() {
		Set<String> filter = new HashSet<String>();
		String fileLocation = getAlarmFilterFile();
		Properties fiterProps = loadAlarmFilters(fileLocation);
		String filters = fiterProps.getProperty("AlarmsFilter", "");
		StringTokenizer tokens = new StringTokenizer(filters, "|");
		int num = tokens.countTokens();
		for (int i = 0; i < num; i++) {
			String temp = tokens.nextToken();
			int index = temp.indexOf(',');
			filter.add(temp.substring(0, index));
		}
		return filter;
	}

	/**
	 * Returns Region Alarm Filter Properties
	 * 
	 * @return
	 */
	public static Set<String> getRegionAlarmFilters() {
		Set<String> filter = new HashSet<String>();
		String fileLocation = getAlarmFilterFile();
		Properties fiterProps = loadAlarmFilters(fileLocation);
		String filters = fiterProps.getProperty("RegionAlarmsFilter", "");
		StringTokenizer tokens = new StringTokenizer(filters, "|");
		int num = tokens.countTokens();
		for (int i = 0; i < num; i++) {
			String temp = tokens.nextToken();
			int index = temp.indexOf(',');
			filter.add(temp.substring(0, index));

		}

		return filter;
	}

	/**
	 * Returns Parked Alarm Filter Properties Yang xiaobo 01/05/2006
	 * 
	 * @return
	 */
	public static Set<String> getParkedAlarmFilters() {
		Set<String> filter = new HashSet<String>();
		String fileLocation = getAlarmFilterFile();
		Properties fiterProps = loadAlarmFilters(fileLocation);
		String filters = fiterProps.getProperty("ParkedAlarmsFilter", "");
		StringTokenizer tokens = new StringTokenizer(filters, "|");
		int num = tokens.countTokens();
		for (int i = 0; i < num; i++) {
			String temp = tokens.nextToken();
			int index = temp.indexOf(',');
			filter.add(temp.substring(0, index));
		}
		return filter;
	}

	/**
	 * reload Parked Alarm Filter list from file By dayofweek Yang xiaobo 01/05/2006
	 * 
	 * @return
	 */
	public static boolean loadParkedAlarmFilters() {
		synchronized (CorbaServerOIE._pkFilterSchedule) {

			try {
				String fileLocation = getAlarmFilterFile();
				Properties fiterProps = loadAlarmFilters(fileLocation);
				String filters;
				CorbaServerOIE._pkFilterSchedule.clear();

				filters = fiterProps.getProperty("ParkSite_Mon", "");
				parsingParkSiteString(Calendar.MONDAY, filters);

				filters = fiterProps.getProperty("ParkSite_Tue", "");
				parsingParkSiteString(Calendar.TUESDAY, filters);

				filters = fiterProps.getProperty("ParkSite_Wed", "");
				parsingParkSiteString(Calendar.WEDNESDAY, filters);

				filters = fiterProps.getProperty("ParkSite_Thu", "");
				parsingParkSiteString(Calendar.THURSDAY, filters);

				filters = fiterProps.getProperty("ParkSite_Fri", "");
				parsingParkSiteString(Calendar.FRIDAY, filters);

				filters = fiterProps.getProperty("ParkSite_Sat", "");
				parsingParkSiteString(Calendar.SATURDAY, filters);

				filters = fiterProps.getProperty("ParkSite_Sun", "");
				parsingParkSiteString(Calendar.SUNDAY, filters);
			} catch (Exception pe) {
				_log.error(pe);
				return false;
			}
		}
		return true;
	}

	/**
	 * @param int dayofWeek, String stringParkSite Parsing the park site information
	 *            to String Format
	 *            =<site_id>,<start_date>-<end_date>,<start_date>-<end_date>...
	 * @return
	 */
	public static boolean parsingParkSiteString(int dayofWeek, String stringParkSite) {

		String sKey;
		try {
			if (stringParkSite != null) {
				StringTokenizer sk = new StringTokenizer(stringParkSite, "|");

				while (sk.hasMoreTokens()) {

					String temp = sk.nextToken();

					int pos1 = temp.indexOf(',');
					if (pos1 == -1) { // wrong format
					} else {
						// ///////////////////////////////////
						String temp1 = temp.substring(0, pos1);
						String tempStartTime = "", tempEndTime = "";

						int posTime = temp.indexOf(",", pos1 + 1);

						if (posTime == -1) {
							// Only one time range for this site
							int posDash = temp.indexOf("-", pos1 + 1);
							long temp2 = getTime(temp.substring(pos1 + 1, posDash));
							long temp3 = getTime(temp.substring(posDash + 1));
							tempStartTime = String.valueOf(temp2);
							tempEndTime = String.valueOf(temp3);
						} else {
							// / for mutil time range

							int posMutilDash = temp.indexOf("-", pos1 + 1);

							long temp2 = getTime(temp.substring(pos1 + 1, posMutilDash));
							long temp3 = getTime(temp.substring(posMutilDash + 1, posTime));

							tempStartTime = String.valueOf(temp2);
							tempEndTime = String.valueOf(temp3);

							pos1 = posTime;
							posTime = temp.indexOf(",", pos1 + 1);

							while (posTime != -1) {
								posMutilDash = temp.indexOf("-", pos1 + 1);

								temp2 = getTime(temp.substring(pos1 + 1, posMutilDash));
								temp3 = getTime(temp.substring(posMutilDash + 1, posTime));

								tempStartTime = tempStartTime + "|" + String.valueOf(temp2);
								tempEndTime = tempEndTime + "|" + String.valueOf(temp3);

								pos1 = posTime;
								posTime = temp.indexOf(",", pos1 + 1);
							}
							if (posTime == -1) {
								posMutilDash = temp.indexOf("-", pos1 + 1);

								temp2 = getTime(temp.substring(pos1 + 1, posMutilDash));
								temp3 = getTime(temp.substring(posMutilDash + 1));

								tempStartTime = tempStartTime + "|" + String.valueOf(temp2);
								tempEndTime = tempEndTime + "|" + String.valueOf(temp3);
							}

						}
						if (!temp1.equals("")) {
							ScheduleParkSite_Wrapper pkSite = new ScheduleParkSite_Wrapper(dayofWeek, tempStartTime,
									tempEndTime);
							sKey = CorbaServerOIE.getPKKey(dayofWeek, temp1);
							CorbaServerOIE._pkFilterSchedule.put(sKey, pkSite);

						}

					}
				}
			}
		} catch (Exception pe) {
			_log.error(pe);
			return false;
		}

		return true;
	}

	public static long getTime(String sTime) {

		int pos = sTime.indexOf(':');
		String h = sTime.substring(0, pos);
		String m = sTime.substring(pos + 1);

		long time_h = Integer.parseInt(h.trim());
		long time_m = Integer.parseInt(m.trim());
		long time = time_h * 60 * 60 * 1000L + time_m * 60 * 1000L;
		return time;
	}

	/**
	 * Loads Alarm Filter into Buffer
	 * 
	 * @param propfilelocation
	 * @return
	 */
	private static Properties loadAlarmFilters(String propfilelocation) {

		Properties Props = null;
		try {
			File propFile = new File(propfilelocation);
			InputStream PropertyFile = new FileInputStream(propFile);
			Props = new Properties();
			Props.load(PropertyFile);
			PropertyFile.close();
		} catch (Exception pe) {
			_log.error(pe);
		}
		return Props;
	}

	/**
	 * Retruns Decrypted String
	 * 
	 * @param str
	 * @return
	 */
	public static String getDecrypted(String str) {

		String decrypted = null;
		try {
			decrypted = _jcu.decrypt(str);
		} catch (Exception e) {
			_log.error(e);
		}
		return decrypted;
	}

	/**
	 * Retruns Encrypted String
	 * 
	 * @param str
	 * @return
	 */
	public static String getGlideEncrypted(String str) {

		String encrypted = null;
		try {
			encrypted = desEncrypter.encrypt(str);
		} catch (Exception e) {
			_log.error(e);
		}
		return encrypted;
	}
}
