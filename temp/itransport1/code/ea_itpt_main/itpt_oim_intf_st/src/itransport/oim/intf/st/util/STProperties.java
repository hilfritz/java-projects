package itransport.oim.intf.st.util;

import itransport.utils.PropertiesUtil;

import java.util.Properties;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: STProperties
 * </p>
 * <p>
 * Description: To retrieve the Interface properties value
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public final class STProperties {

	private static Logger log = Logger.getLogger(STProperties.class);

	private STProperties() {
	}

	private final static Properties properties = new Properties();
	/*
	 * main thread sleep time, after every sleep time it will check if any of the application is down, and reinitialize
	 * if needed
	 */
	private final static String MAIN_THREAD_SLEEP_TIME = "MainThreadSleepTime";

	private final static String RUNNING_MODE = "running_mode";

	// OIE and ST retry time interval
	private final static String OIE_RETRY_INTERVAL = "OIERetryInterval";
	private final static String ST_RETRY_INTERVAL = "STRetryInterval";
	private final static String IT_RETRY_INTERVAL = "ITRetryInterval";
	private final static String LOGIN_INTERVAL = "LoginInterval";
	private final static String REQUEST_TIME_OUT = "RequestTimeOut"; // orb timeout
	private final static String INITIAL_DELAY_TIME = "InitialDelayTime";

	// internal (oi) naming server parameters
	private final static String OIE_NAME_SERVER_HOST = "OIENameServerHost";
	private final static String OIE_NAME_SERVER_PORT = "OIENameServerPort";

	// external (ST) naming server parameters
	private final static String ST_NAME_SERVER_HOST = "STNameServerHost";
	private final static String ST_NAME_SERVER_PORT = "STNameServerPort";

	// ST Naming Context
	private final static String ST_NAMING_CONTEXT = "STNamingContext";
	private final static String ITPT_NAMING_CONTEXT = "ITPTNamingContext";
	// itransport Naming Context
	private final static String OI_NAMING_CONTEXT = "OINamingContext";
	private final static String IT_NAMING_CONTEXT = "ITNamingContext";

	// Period task parameters
	private final static String MAPPING_TABLE_CHECK_START_TIME_H = "MappingTableCheckStartTimeHours";
	private final static String MAPPING_TABLE_CHECK_START_TIME_M = "MappingTableCheckStartTimeMinutes";

	// ver 6.1
	private final static String ST_PING_TIMEOUT = "STPingTimeout"; // ping timeout

	// ST interface validation parameters to log into Tyco, assigned by Tyco
	private final static String ST_INTFACE_USERNAME = "STIntfUserName";
	private final static String ST_INTFACE_PASSWORD = "STIntfPassword";
	// ST validation parameters to log into i-transport, assigned by itransport
	private final static String ST_ITPT_USER_NAME = "STITPTUserName";
	private final static String ST_ITPT_PASSWORD = "STITPTPassword";

	// Operation DB parameters
	private final static String OPERATION_DB_URL = "OPEDBURL";
	private final static String OPERATION_DB_USER_NAME = "OPEDBUserName";
	private final static String OPERATION_DB_PASSWORD = "OPEDBPassword";
	// history DB Parameters
	private final static String HISTORY_DB_URL = "HISTDBURL";
	private final static String HISTORY_DB_USER_NAME = "HISTDBUserName";
	private final static String HISTORY_DB_PASSWORD = "HISTDBPassword";
	// history DB Parameters
	private final static String GIS_DB_URL = "GISDBURL";
	private final static String GIS_DB_USER_NAME = "GISDBUserName";
	private final static String GIS_DB_PASSWORD = "GISDBPassword";

	// Plant reading Threshold - plant reading filtering
	private final static String THRESHOLD_FILTER_INTERVAL = "ThresholdInterval";

	// VMS duration
	private final static String VMS_DURATION = "duration";
	
	// Equip Status Buffer Threshold
	private final static String EQUIP_STATUS_TASK_BUFFER_THRESHOLD = "EquipStatusTask.Buffer.Threshold";

	/*----------------------Load Property file---------------------------------*/
	/**
	 * This method will read and load the interface properties file
	 * 
	 * @param propertiesFile
	 *            the path of the properties files
	 */
	public static void loadSTProperties(String propertiesFile) {
		try {
			PropertiesUtil.initApplicationProperties(propertiesFile, properties);
		} catch (Exception ex) {
			log.error("load Properties error", ex);
		}
	}

	/*-----------Current Mode of itransport-----------------------------*/
	/**
	 * Get the current running mode of i-Transport system
	 * 
	 * @return current running mode. 0 is "Platform mode", 1 is "Fallback Mode"
	 */
	public static short getRunningMode() {
		return Short.parseShort(properties.getProperty(RUNNING_MODE).trim());
	}

	/*------------------------Corba name service context----------------*/
	/**
	 * A full conetxt ST Interface Server.
	 * <p>
	 * This context will be registered to nameserver running in between OIE and Interface
	 * <p>
	 * OIE(client) --> ITPT(Server)
	 * <p>
	 * ITRANSPORT/ST/oi_st
	 * 
	 * @return Full context of interface server
	 */
	public static String getFullITContextName() {
		final String name = properties.getProperty(OI_NAMING_CONTEXT).trim();
		return name;
	}

	/**
	 * A full conetxt OIE Server.
	 * <p>
	 * This context will be registered to nameserver running in between OIE and Interface by OIE
	 * <p>
	 * Interface looks up a name service accroding to this context as a client
	 * <p>
	 * ITPT(client) --> OIE(Server)
	 * 
	 * @return Full context of OIE server
	 */
	public static String getFullOIEContextName() {
		final String name = properties.getProperty(IT_NAMING_CONTEXT).trim(); //
		return name;
	}

	public static String getSTNamingContext() {
		return properties.getProperty(ST_NAMING_CONTEXT).trim();
	}

	public static String getNamingContext() {
		return properties.getProperty(ITPT_NAMING_CONTEXT).trim();
	}

	/*-------------------------Corba name service Settings-----------------*/
	/**
	 * Get ORB initial reference in between OIE and Interface
	 * 
	 * @return ORB initial reference
	 */
	public static String getITORBInitRef() {
		return ("NameService=corbaloc:iiop:" + getOIENameServerHost() + ":" + getOIENameServerPort() + "/NameService");
	}

	/**
	 * Get ORB initial reference in between Stub and Interface
	 * 
	 * @return ORB initial reference
	 */
	public static String getSTORBInitRef() {
		return ("NameService=corbaloc:iiop:" + getST_NAME_SERVER_HOST() + ":" + getST_NAME_SERVER_PORT() + "/NameService");
	}

	/**
	 * Get Host Name of Name Server running in between OIE and Interface
	 * 
	 * @return OIE name server host name
	 */
	public static String getOIENameServerHost() {
		String host = System.getProperty(OIE_NAME_SERVER_HOST);
		if (host == null) {
			host = properties.getProperty(OIE_NAME_SERVER_HOST).trim();
		}
		return host;
	}

	/**
	 * Get Port number of Name Server running in between OIE and Interface
	 * 
	 * @return OIE name server Port number
	 */
	public static String getOIENameServerPort() {
		String port = System.getProperty(OIE_NAME_SERVER_PORT);
		if (port == null) {
			port = properties.getProperty(OIE_NAME_SERVER_PORT).trim();
		}
		return port;
	}

	/**
	 * Get Host Name of Name Server running in between Stub and Interface
	 * 
	 * @return Stub name server host name
	 */
	public static String getST_NAME_SERVER_HOST() {
		final String result = properties.getProperty(ST_NAME_SERVER_HOST).trim();
		return result;
	}

	/**
	 * Get Port Number of Name Server running in between Stub and Interface
	 * 
	 * @return Stub server Port Number
	 */
	public static String getST_NAME_SERVER_PORT() {
		final String result = properties.getProperty(ST_NAME_SERVER_PORT).trim();
		return result;
	}

	/*---------- User Authentication settings---------------------------------*/
	/**
	 * Get valid Username of login interafce , it is used to authendicate the stub user
	 * 
	 * @return valid username of interface
	 */
	public static String getSTInterfaceUserName() {
		return properties.getProperty(ST_INTFACE_USERNAME).trim();
	}

	/**
	 * Get valid password of login interafce , it is used to authendicate the stub user
	 * 
	 * @return valid password of interface
	 */
	public static String getSTInterfacePassword() {
		final String result = properties.getProperty(ST_INTFACE_PASSWORD).trim();
		return result;
	}

	/**
	 * Get valid Username of login Stub , it is used by interface to login stub
	 * 
	 * @return valid username of stub
	 */
	public static String getSTITPTUserName() {
		return properties.getProperty(ST_ITPT_USER_NAME).trim();
	}

	/**
	 * Get valid password of login stub , it is used by interface to login stub
	 * 
	 * @return valid password of stub
	 */
	public static String getSTITPTPassword() {
		final String result = properties.getProperty(ST_ITPT_PASSWORD).trim();
		return result;
	}

	/*------------Corba Link Timeout parameters settings------------------------*/
	public static long getOIERetryInterval() {
		try {
			return Integer.parseInt(properties.getProperty(OIE_RETRY_INTERVAL).trim()) * 1000L;
		} catch (final Exception ex) {
			log.debug("[STProperties] getOIERetryInterval() parseInt error, using default value", ex);
			return 30000L;
		}
	}

	public static long getSTRetryInterval() {
		try {
			return Integer.parseInt(properties.getProperty(ST_RETRY_INTERVAL).trim()) * 1000L;
		} catch (final Exception ex) {
			log.debug("[STProperties]getSTRetryInterval() parseInt error, using default value", ex);
			return 30000L;
		}
	}

	public static long getITRetryInterval() {
		try {
			return Integer.parseInt(properties.getProperty(IT_RETRY_INTERVAL).trim()) * 1000L;
		} catch (final Exception ex) {
			log.debug("[STProperties]getITRetryInterval() parseInt error, using default value", ex);
			return 30000L;
		}
	}

	public static long getLoginInterval() {
		try {
			return Integer.parseInt(properties.getProperty(LOGIN_INTERVAL).trim()) * 1000L;
		} catch (final Exception ex) {
			log.debug("[STProperties]getLoginInterval() parseInt error, using default value", ex);
			return 10000L;
		}
	}

	/*------------------------------------------------------------------
	 * Period Task settings parameters
	 -------------------------------------------------------------------*/
	/**
	 * This method is called by {@link InitialMonitor} only to get the delay time of system initialization
	 * 
	 * @return time period of delay. If can't get correct time, default value 60 seconds will be used
	 */
	public static long getInitialDelayTime() {
		try {
			return Long.parseLong(properties.getProperty(INITIAL_DELAY_TIME).trim()) * 1000;
		} catch (final Exception ex) {
			log.debug("getInitialDelayTime() parseLong error, using default value", ex);
			return 60000L;
		}
	}

	/**
	 * ver 6.1
	 */
	public static long getSTPingTimeout() {
		try {
			return Integer.parseInt(properties.getProperty(ST_PING_TIMEOUT).trim()) * 60 * 1000L;
		} catch (final Exception ex) {
			log.debug("getSTPingTimeout() parseInt error, using default value", ex);
			return 5 * Constant.MINUTE_MILLISECONDS;
		}
	}

	public static long getMainThreadSleepTime() {
		try {
			return (Long.parseLong(properties.getProperty(MAIN_THREAD_SLEEP_TIME).trim()) * 1000);
		} catch (final Exception ex) {
			log.debug("getMainThreadSleepTime() parseLong error, using default value", ex);
			return 10 * 1000L;
		}
	}

	/**
	 * Get Operation Database funciton URL
	 * 
	 * @return Operation Database URL
	 */
	public static String getOpeDBURL() {
		return properties.getProperty(OPERATION_DB_URL).trim();
	}

	/**
	 * Get Operation Database funciton username
	 * 
	 * @return Operation Database username
	 */
	public static String getOpeDBUserName() {
		return properties.getProperty(OPERATION_DB_USER_NAME).trim();
	}

	/**
	 * Get Operation Database funciton password, this password is encypted by using JCU
	 * 
	 * @return Operation Database password (JCU Encrypted)
	 */
	public static String getOpeDBPassword() {
		try {
			final String result = properties.getProperty(OPERATION_DB_PASSWORD).trim();
			// result = Constant.DB_PASSWORD;
			return result;
		} catch (final Exception ex) {
			log.debug("getOpeDBPassword() ", ex);
			return "";
		}
	}

	/**
	 * Get History Database funciton URL
	 * 
	 * @return History Database URL
	 */
	public static String getHistoryDBURL() {
		return properties.getProperty(HISTORY_DB_URL).trim();
	}

	/**
	 * Get History Database funciton username
	 * 
	 * @return History Database username
	 */
	public static String getHistoryDBUserName() {
		return properties.getProperty(HISTORY_DB_USER_NAME).trim();
	}

	/**
	 * Get History Database funciton password, this password is encypted by using JCU
	 * 
	 * @return History Database password (JCU Encrypted)
	 */
	public static String getHistoryDBPassword() {
		try {
			final String result = properties.getProperty(HISTORY_DB_PASSWORD).trim();
			// result = Constant.DB_PASSWORD;
			return result;
		} catch (final Exception ex) {
			log.debug("getHistoryDBPassword() ", ex);
			return "";
		}
	}

	/**
	 * Get GIS Database funciton URL
	 * 
	 * @return GIS Database URL
	 */
	public static String getGISDBURL() {
		return properties.getProperty(GIS_DB_URL).trim();
	}

	/**
	 * Get GIS Database funciton username
	 * 
	 * @return GIS Database username
	 */
	public static String getGISDBUserName() {
		return properties.getProperty(GIS_DB_USER_NAME).trim();
	}

	/**
	 * Get GIS Database funciton password, this password is encypted by using JCU
	 * 
	 * @return GIS Database password (JCU Encrypted)
	 */
	public static String getGISDBPassword() {
		try {
			final String result = properties.getProperty(GIS_DB_PASSWORD).trim();
			// result = Constant.DB_PASSWORD;
			return result;
		} catch (final Exception ex) {
			log.debug("getGISDBPassword() ", ex);
			return "";
		}
	}

	/*-----------------------Mapping Table and ORB timeout--------------------*/
	/**
	 * Get the timeout period of Corba request. It is ORB timeout.
	 * 
	 * @return ORB timeout, default value is 30 seconds
	 */
	public static int getRequestTimeOut() {
		try {
			return (Integer.parseInt(properties.getProperty(REQUEST_TIME_OUT).trim()) * 10000000);
		} catch (final Exception ex) {
			log.debug("getRequestTimeOut() parseLong error, using default value", ex);
			return 30 * 1000000;
		}
	}

	/**
	 * Get the time of Mapping Table period task starting
	 * 
	 * @return Mapping table period task start time
	 */
	public static long getMappingTableCheckStartTime() {
		final long time_h = Integer.parseInt(properties.getProperty(MAPPING_TABLE_CHECK_START_TIME_H).trim());
		final long time_m = Integer.parseInt(properties.getProperty(MAPPING_TABLE_CHECK_START_TIME_M).trim());
		final long time = time_h * Constant.HOUR_MILLISECONDS + time_m * Constant.MINUTE_MILLISECONDS;
		return time;
	}

	/*--------Plant Reading Threshold - Plant reading filtering----------*/
	/**
	 * A filter interval when sending a Plant reading (in minutes)
	 * 
	 * @return plant reading filter interval
	 */
	public static int getFilterInterval() {
		try {
			final String interval = properties.getProperty(THRESHOLD_FILTER_INTERVAL).trim();
			final int num = Integer.parseInt(interval);
			return num;
		} catch (final Exception ex) {
			log.debug("[STProperties]getFilterInterval().parseInt() error, using default value", ex);
			return Constant.DEFAULT_THRESHOLD_FILTER_INTERVAL;
		}
	}

	/**
	 * Get the value threshold of filtering readings...
	 * 
	 * @return a value threshold (null if does not apply)
	 */
	public static int getValueThreshold(final String equipType, final String readingCode) {
		try {
			String threshold = properties.getProperty("Threshold." + equipType + "." + readingCode);

			if (threshold != null) {
				return Integer.parseInt(threshold);
			}
		} catch (final Exception ex) {
			log.error("Error getting reading threshold for " + equipType + "." + readingCode
					+ ", using default value :" + Constant.DEFAULT_THRESHOLD_VALUE, ex);
		}
		return Constant.DEFAULT_THRESHOLD_VALUE;
	}

	/**
	 * Get the max value of a readings...
	 * 
	 * @return the max value for the reading (null if does not apply)
	 */
	public static Float getReadingMaxValue(final String equipType, final String readingCode) {
		try {
			String threshold = properties.getProperty("MaxReading." + equipType + "." + readingCode);
			log.debug("MaxReading." + equipType + "." + readingCode + "=" + threshold);

			if (threshold != null) {
				return Float.parseFloat(threshold);
			}
		} catch (final Exception ex) {
			log.error("Error getting reading max value for " + equipType + "." + readingCode + ", no max value ");
		}
		return null;
	}

	/**
	 * Get the min value of a readings...
	 * 
	 * @return the max value for the reading (null if does not apply)
	 */
	public static Float getReadingMinValue(final String equipType, final String readingCode) {
		try {
			String threshold = properties.getProperty("MinReading." + equipType + "." + readingCode);
			log.debug("MinReading." + equipType + "." + readingCode + "=" + threshold);

			if (threshold != null) {
				return Float.parseFloat(threshold);
			}
		} catch (final Exception ex) {
			log.error("Error getting reading max value for " + equipType + "." + readingCode + ", no max value ");
		}
		return 0f;
	}

	public static short getVMSDuration() {
		try {
			return Short.parseShort(properties.getProperty(VMS_DURATION));
		} catch (final Exception ex) {
			log.debug("[STProperties]getVMSDuration() parseShort() error, using default value", ex);
			return Constant.DEFAULT_VMS_DURATION;
		}
	}

	public static String getPLCControlValueType(String classID, String command, String tunnelID) {
		try {
			String temp = properties.getProperty("PLCControlValueFormat." + Constant.getTunnel(tunnelID) + "."
					+ classID + "." + command);
			log.debug("PLCControlValueFormat." + Constant.getTunnel(tunnelID) + "." + classID + "." + command + "="
					+ temp);

			if (temp != null && !temp.isEmpty()) {
				return temp;
			}

			temp = properties.getProperty("PLCControlValueFormat." + Constant.getTunnel(tunnelID) + ".default");
			if (temp != null && !temp.isEmpty()) {
				return temp;
			}

		} catch (final Exception ex) {
		}
		return "BIT8";// Default array of 8 bits
	}
	
	public static int getEquipStatusTaskBufferThreshold() {
		try {
			return Integer.parseInt(properties.getProperty(EQUIP_STATUS_TASK_BUFFER_THRESHOLD));
		} catch (final Exception ex) {
			log.debug("[STProperties]getEquipStatusTaskBufferThreshold() parseInt() error, using default value", ex);
			return 1000;
		}
	}
}