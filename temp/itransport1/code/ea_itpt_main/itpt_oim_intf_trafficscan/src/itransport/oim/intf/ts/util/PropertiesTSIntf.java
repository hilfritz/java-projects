package itransport.oim.intf.ts.util;

import itransport.utils.PropertiesUtil;

import java.util.Properties;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * properties class
 * <p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET Singapore Technologies
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class PropertiesTSIntf {
	private static Logger log = Logger.getLogger(PropertiesTSIntf.class);
	private static Properties _properties = new Properties();

	/* Database settings */
	private static final int DEFAULT_DB_MAX_POOL_SIZE = 20;

	private static final String PROPKEY_DB_HIST_URL = "HistURL";
	private static final String PROPKEY_DB_HIST_USERNAME = "HistUserName";
	private static final String PROPKEY_DB_HIST_PASSWORD = "HistPassword";
	private static final String PROPKEY_DB_HIST_MAX_POOL_SIZE = "HistMaxPoolSize";

	private static final String PROPKEY_DB_OPE_URL = "OpeURL";
	private static final String PROPKEY_DB_OPE_USERNAME = "OpeUserName";
	private static final String PROPKEY_DB_OPE_PASSWORD = "OpePassword";
	private static final String PROPKEY_DB_OPE_MAX_POOL_SIZE = "OpeMaxPoolSize";

	/* Timeout settings for no traffic measure data */
	private static final String PROPKEY_TRAFFICMEASURE_TIMEOUT = "TrafficMeasureTimeout";
	private static final long DEFAULT_TRAFFICMEASURE_TIMEOUT = 15 * 60 * 1000L; // 15 minutes

	private static final String PROPKEY_LOG_SUBSTRUCT_THRESHOLD = "LogSubStructThreshold";

	/* GUI image file settings */
	private static final String PROPKEY_GUI_IMAGE_FILE_WARN = "GUIImageFileWarn";

	/* Alarm settings for no traffic measure data detection/recovery */
	private static final String PROPKEY_TRAFFICMEASURE_CLASS_ID = "TrafficMeasureClassID";
	private static final String PROPKEY_TRAFFICMEASURE_INSTANCE_ID = "TrafficMeasureInstanceID";
	private static final String PROPKEY_TRAFFICMEASURE_ATTRIBUTE_CODE = "TrafficMeasureAttributeCode";

	/* Alarm settings for TS ext link (IT_TS_LINK) failure/recovery */
	private static final String PROPKEY_LINK_CLASS_ID = "LinkClassID";
	private static final String PROPKEY_LINK_INSTANCE_ID = "LinkInstanceID";
	private static final String PROPKEY_LINK_ATTRIBUTE_CODE = "LinkAttributeCode";

	/* TS name server settings */
	// private static final String PROPKEY_NAMESERVER_TS_NAME = "NameServerTSName";
	// private static final String PROPKEY_NAMESERVER_TS_HOSTNAME = "NameServerTSHostName";
	private static final String PROPKEY_NAMESERVER_TS_ADDRESS = "NameServerTSAddress";
	private static final String PROPKEY_NAMESERVER_TS_PORT = "NameServerTSPort";

	/* ITPT name server settings */
	// private static final String PROPKEY_NAMESERVER_ITPT_NAME = "NameServerITPTName";
	// private static final String PROPKEY_NAMESERVER_ITPT_HOSTNAME = "NameServerITPTHostName";
	private static final String PROPKEY_NAMESERVER_ITPT_ADDRESS = "NameServerITPTAddress";
	private static final String PROPKEY_NAMESERVER_ITPT_PORT = "NameServerITPTPort";

	/* CORBA name context settings */
	private static final String PROPKEY_NAMECONTEXT_IT2OIE = "NameContextITOIE";
	private static final String PROPKEY_NAMECONTEXT_TS2IT = "NameContextTSIT";
	private static final String PROPKEY_NAMECONTEXT_IT2TS = "NameContextITTS";

	/* Settings for reconnection attempt (OIE_IT_LINK and IT_TS_LINK) interval */
	private static final String PROPKEY_RECONNECT_INTERVAL = "C_PERIO_CONNECT";
	private static final long DEFAULT_CONNECT_INTERVAL = 3000L; // 3 second

	/* Settings for interval between receipt of filter status & initial sending of current alarms */
	private static final String PROPKEY_INITIAL_SENDALARM_DELAY = "InitialSendAlarmDelay";
	private static final long DEFAULT_INITIAL_SENDALARM_DELAY = 60 * 1000L; // 1 minute

	/* TS-IT ping timeout settings */
	private static final String PROPKEY_C_PERIO_PING_TIMEOUT = "C_PERIO_PING_TIMEOUT";
	private static final long DEFAULT_C_PERIO_PING_TIMEOUT = 60 * 1000L; // 1 minute

	/* Ping interval settings for TSO_Ping and IT-TS ping */
	private static final String PROPKEY_C_PERIO_PING = "C_PERIO_PING";
	private static final long DEFAULT_C_PERIO_PING = 30 * 1000L;

	/* Setting for interval between checking properties files for changes */
	private static final String PROPKEY_PROPS_CHK_INTERVAL = "PropsCheckInterval";

	private PropertiesTSIntf() {
	}

	public static void loadPropertiesByPath(String filePath) throws Exception {
		PropertiesUtil.initApplicationProperties(filePath, _properties);
	}

	// /* Database settings */
	public static String getDBHistURL() {
		return _properties.getProperty(PROPKEY_DB_HIST_URL).trim();
	}

	public static String getDBHistUserName() {
		return _properties.getProperty(PROPKEY_DB_HIST_USERNAME).trim();
	}

	public static String getDBHistPassword() {
		return ITTSUtil.decrypt(_properties.getProperty(PROPKEY_DB_HIST_PASSWORD).trim());
	}

	public static int getDBHistMaxPoolSize() {
		try {
			return Integer.parseInt(_properties.getProperty(PROPKEY_DB_HIST_MAX_POOL_SIZE).trim());
		} catch (Exception ex) {
			log.warn("parseInt Error, using default value 20", ex);
			return DEFAULT_DB_MAX_POOL_SIZE;
		}
	}

	public static String getDBOpeURL() {
		return _properties.getProperty(PROPKEY_DB_OPE_URL).trim();
	}

	public static String getDBOpeUserName() {
		return _properties.getProperty(PROPKEY_DB_OPE_USERNAME).trim();
	}

	public static String getDBOpePassword() {
		return ITTSUtil.decrypt(_properties.getProperty(PROPKEY_DB_OPE_PASSWORD).trim());
	}

	public static int getDBOpeMaxPoolSize() {
		try {
			return Integer.parseInt(_properties.getProperty(PROPKEY_DB_OPE_MAX_POOL_SIZE).trim());
		} catch (Exception ex) {
			log.warn("parseInt Error, using default value 20", ex);
			return DEFAULT_DB_MAX_POOL_SIZE;
		}
	}

	public static long getTrafficMeasureTimeout() {
		try {
			float temp = Float.parseFloat(_properties.getProperty(PROPKEY_TRAFFICMEASURE_TIMEOUT).trim());
			return (long) (temp * 60 * 1000);
		} catch (Exception ex) {
			log.warn("parseFloat Error, using default value 15 minutes", ex);
			return DEFAULT_TRAFFICMEASURE_TIMEOUT;
		}
	}

	public static int getLogSubStructThreshold() {
		return Integer.parseInt(_properties.getProperty(PROPKEY_LOG_SUBSTRUCT_THRESHOLD).trim());
	}

	// /*GUI image file path */
	public static String getGUIImageFileWarn() {
		return _properties.getProperty(PROPKEY_GUI_IMAGE_FILE_WARN).trim();
	}

	// /* Alarm settings for no traffic measure data detection/recovery */
	public static String getTrafficMeasureClassID() {
		return _properties.getProperty(PROPKEY_TRAFFICMEASURE_CLASS_ID).trim();
	}

	public static String getTrafficMeasureInstanceID() {
		return _properties.getProperty(PROPKEY_TRAFFICMEASURE_INSTANCE_ID).trim();
	}

	public static String getTrafficMeasureAttributeCode() {
		return _properties.getProperty(PROPKEY_TRAFFICMEASURE_ATTRIBUTE_CODE).trim();
	}

	// /* Alarm settings for TS ext link (IT_TS_LINK) failure/recovery */
	public static String getLinkClassID() {
		return _properties.getProperty(PROPKEY_LINK_CLASS_ID).trim();
	}

	public static String getLinkInstanceID() {
		return _properties.getProperty(PROPKEY_LINK_INSTANCE_ID).trim();
	}

	public static String getLinkAttributeCode() {
		return _properties.getProperty(PROPKEY_LINK_ATTRIBUTE_CODE).trim();
	}

	public static String getNameServerTSAddress() {
		return _properties.getProperty(PROPKEY_NAMESERVER_TS_ADDRESS).trim();
	}

	public static String getNameServerTSPort() {
		return _properties.getProperty(PROPKEY_NAMESERVER_TS_PORT).trim();
	}

	public static String getNameServerTSORBInitRef() {
		return ("NameService=corbaloc:iiop:" + getNameServerTSAddress() + ":" + getNameServerTSPort() + "/NameService");
	}

	public static String getNameServerITPTAddress() {
		return _properties.getProperty(PROPKEY_NAMESERVER_ITPT_ADDRESS).trim();
	}

	public static String getNameServerITPTPort() {
		return _properties.getProperty(PROPKEY_NAMESERVER_ITPT_PORT).trim();
	}

	public static String getNameServerITPTORBInitRef() {
		return ("NameService=corbaloc:iiop:" + getNameServerITPTAddress() + ":" + getNameServerITPTPort() + "/NameService");
	}

	// /* CORBA name context settings */
	public static String getNameContextITOIE() {
		return _properties.getProperty(PROPKEY_NAMECONTEXT_IT2OIE);
	}

	public static String getNameContextITTS() {
		return _properties.getProperty(PROPKEY_NAMECONTEXT_IT2TS).trim();
	}

	public static String getNameContextTSIT() {
		return _properties.getProperty(PROPKEY_NAMECONTEXT_TS2IT).trim();
	}

	// /* Settings for reconnection attempt (OIE_IT_LINK and IT_TS_LINK) interval */
	public static long getCPerioConnect() {
		try {
			return (Long.parseLong(_properties.getProperty(PROPKEY_RECONNECT_INTERVAL).trim()) * 1000);
		} catch (Exception ex) {
			log.warn("Parse reconnection interval Error, using default value " + DEFAULT_CONNECT_INTERVAL + "msec", ex);
			return DEFAULT_CONNECT_INTERVAL;
		}
	}

	// /* Settings for interval between receipt of filter status & initial sending of current alarms */
	public static long getInitialSendAlarmDelay() {
		try {
			float temp = Float.parseFloat(_properties.getProperty(PROPKEY_INITIAL_SENDALARM_DELAY).trim());
			return (long) (temp * 60 * 1000);
		} catch (Exception ex) {
			log.warn("Parse initial send alarm delay Error, using default value " + DEFAULT_INITIAL_SENDALARM_DELAY
					+ "msec", ex);
			return DEFAULT_INITIAL_SENDALARM_DELAY;
		}
	}

	// /* TS-IT ping timeout settings */
	public static long getCPerioPingTimeout() {
		try {
			return (Long.parseLong(_properties.getProperty(PROPKEY_C_PERIO_PING_TIMEOUT).trim()) * 1000);
		} catch (Exception ex) {
			log.warn("Parse C_PERIO_PING_TIMEOUT Error, using default value " + DEFAULT_C_PERIO_PING_TIMEOUT + "msec",
					ex);
			return DEFAULT_C_PERIO_PING_TIMEOUT;
		}
	}

	// /* Ping interval settings for TSO_Ping and IT-TS ping */
	public static long getCPerioPing() {
		try {
			return (Long.parseLong(_properties.getProperty(PROPKEY_C_PERIO_PING).trim()) * 1000);
		} catch (Exception ex) {
			log.warn("Parse C_PERIO_PING Error, using default value " + DEFAULT_C_PERIO_PING + "msec", ex);
			return DEFAULT_C_PERIO_PING;
		}
	}

	// /* Setting for interval between checking properties files for changes */
	public static long getPropsCheckInterval() {
		final long DEFAULT_PROPS_CHK_INT = 30 * 1000L;
		try {
			float temp = Float.parseFloat(_properties.getProperty(PROPKEY_PROPS_CHK_INTERVAL).trim());
			return (long) (temp * 60 * 1000);
		} catch (Exception ex) {
			log.warn("Parse properties checking interval Error, using default value " + DEFAULT_PROPS_CHK_INT + "msec",
					ex);
			return DEFAULT_PROPS_CHK_INT;
		}
	}
}