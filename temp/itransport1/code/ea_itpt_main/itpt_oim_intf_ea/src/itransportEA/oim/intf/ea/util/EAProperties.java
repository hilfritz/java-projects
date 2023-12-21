package itransportEA.oim.intf.ea.util;

import java.util.Properties;

import org.apache.log4j.Logger;

import itransport.utils.PropertiesUtil;

public final class EAProperties {

	private final static Properties properties = new Properties();

	private static Logger logger = Logger.getLogger(EAProperties.class);

	// itransport Naming Context
	private final static String IT_NAMING_CONTEXT = "ITNamingContext";
	private final static String OI_NAMING_CONTEXT = "OINamingContext";

	// EA Naming Context
	private final static String EA_NAMING_CONTEXT = "EANamingContext";
	private final static String ITPT_NAMING_CONTEXT = "ITPTNamingContext";

	private final static String RUNNING_MODE = "running_mode";

	// Period task parameters
	private final static String REQUEST_TIME_OUT = "RequestTimeOut"; // orb timeout

	// ver 6.1
	private final static String EA_PING_TIMEOUT = "EAPingTimeout"; // ping timeout

	// internal (oi) naming server parameters
	private final static String OIE_NAME_SERVER_HOST = "OIENameServerHost";
	private final static String OIE_NAME_SERVER_PORT = "OIENameServerPort";

	// external (EA) naming server parameters
	private final static String EA_NAME_SERVER_HOST = "EANameServerHost";
	private final static String EA_NAME_SERVER_PORT = "EANameServerPort";

	// OIE and ST retry time interval
	private final static String EA_RETRY_INTERVAL = "EARetryInterval";
	private final static String OIE_RETRY_INTERVAL = "OIERetryInterval";
	private final static String LOGIN_INTERVAL = "LoginInterval";
	private final static String IT_RETRY_INTERVAL = "ITRetryInterval";

	// EA interface validation parameters to log into Tyco, assigned by Tyco
	private final static String EA_INTFACE_USERNAME = "EAIntfUserName";
	private final static String EA_INTFACE_PASSWORD = "EAIntfPassword";
	// EA validation parameters to log into i-transport, assigned by itransport
	private final static String EA_ITPT_USER_NAME = "EAITPTUserName";
	private final static String EA_ITPT_PASSWORD = "EAITPTPassword";

	/*----------------------Load Property file---------------------------------*/
	/**
	 * This method will read and load the interface properties file
	 * 
	 * @param propertiesFile the path of the properties files
	 */
	public static void loadEAProperties(String propertiesFile) {
		try {
			PropertiesUtil.initApplicationProperties(propertiesFile, properties);
		} catch (Exception ex) {
			logger.error("[EAproperties]load EAProperties error", ex);
		}
	}

	/*------------------------Corba name service context----------------*/

	/**
	 * A full conetxt OIE Server.
	 * <p>
	 * This context will be registered to nameserver running in between OIE and
	 * Interface by OIE
	 * <p>
	 * Interface looks up a name service accroding to this context as a client
	 * <p>
	 * ITPT(client) --> OIE(Server)
	 * 
	 * @return Full context of OIE server
	 */
	public static String getFullOIEContextName() {
		String name = properties.getProperty(IT_NAMING_CONTEXT).trim(); //
		return name;
	}

	/**
	 * A full conetxt ST Interface Server.
	 * <p>
	 * This context will be registered to nameserver running in between OIE and
	 * Interface
	 * <p>
	 * OIE(client) --> ITPT(Server)
	 * <p>
	 * ITRANSPORT/ST/oi_st
	 * 
	 * @return Full context of interface server
	 */
	public static String getFullITContextName() {
		String name = properties.getProperty(OI_NAMING_CONTEXT).trim();
		return name;
	}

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
	public static String getEAORBInitRef() {
		return ("NameService=corbaloc:iiop:" + getEA_NAME_SERVER_HOST() + ":" + getEA_NAME_SERVER_PORT()
				+ "/NameService");
	}

	/**
	 * Get Port number of Name Server running in between OIE and Interface
	 * 
	 * @return OIE name server Port number
	 */
	public static String getOIENameServerPort() {
		String result = System.getProperty(OIE_NAME_SERVER_PORT);
		if (result == null) {
			result = properties.getProperty(OIE_NAME_SERVER_PORT).trim();
		}
		return result;
	}

	/**
	 * Get Host Name of Name Server running in between OIE and Interface
	 * 
	 * @return OIE name server host name
	 */
	public static String getOIENameServerHost() {
		String result = System.getProperty(OIE_NAME_SERVER_HOST);
		if (result == null) {
			result = properties.getProperty(OIE_NAME_SERVER_HOST).trim();
		}
		return result;
	}

	/**
	 * Get Host Name of Name Server running in between Stub and Interface
	 * 
	 * @return Stub name server host name
	 */
	public static String getEA_NAME_SERVER_HOST() {
		String result = properties.getProperty(EA_NAME_SERVER_HOST).trim();
		return result;
	}

	/**
	 * Get Port Number of Name Server running in between Stub and Interface
	 * 
	 * @return Stub server Port Number
	 */
	public static String getEA_NAME_SERVER_PORT() {
		String result = properties.getProperty(EA_NAME_SERVER_PORT).trim();
		return result;
	}

	public static String getEANamingContext() {
		return properties.getProperty(EA_NAMING_CONTEXT).trim();
	}

	public static String getNamingContext() {
		String namingContext = properties.getProperty(ITPT_NAMING_CONTEXT).trim();
		logger.info("getNamingContext(): Naming Context for Server Side with OIE: " + namingContext);
		return namingContext;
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
		} catch (Exception ex) {
			logger.debug("getRequestTimeOut() parseLong error, using default value", ex);
			return 30 * 1000000;
		}
	}

	/*------------Corba Link Timeout parameters settings------------------------*/

	public static long getEARetryInterval() {
		try {
			return Integer.parseInt(properties.getProperty(EA_RETRY_INTERVAL).trim()) * 1000L;
		} catch (Exception ex) {
			logger.debug("[EAProperties]getEARetryInterval() parseInt error, using default value", ex);
			return 30000L;
		}
	}

	public static long getOIERetryInterval() {
		try {
			return Integer.parseInt(properties.getProperty(OIE_RETRY_INTERVAL).trim()) * 1000L;
		} catch (Exception ex) {
			logger.debug("[EAProperties] getOIERetryInterval() parseInt error, using default value", ex);
			return 30000L;
		}
	}

	public static long getITRetryInterval() {
		try {
			return Integer.parseInt(properties.getProperty(IT_RETRY_INTERVAL).trim()) * 1000L;
		} catch (Exception ex) {
			logger.debug("[STProperties]getITRetryInterval() parseInt error, using default value", ex);
			return 30000L;
		}
	}

	public static long getLoginInterval() {
		try {
			return Integer.parseInt(properties.getProperty(LOGIN_INTERVAL).trim()) * 1000L;
		} catch (Exception ex) {
			logger.debug("[EAProperties]getLoginInterval() parseInt error, using default value", ex);
			return 10000L;
		}
	}

	/*---------- User Authentication settings---------------------------------*/
	/**
	 * Get valid Username of login interafce , it is used to authendicate the stub
	 * user
	 * 
	 * @return valid username of interface
	 */
	public static String getEAInterfaceUserName() {
		return properties.getProperty(EA_INTFACE_USERNAME).trim();
	}

	/**
	 * Get valid password of login interafce , it is used to authendicate the stub
	 * user
	 * 
	 * @return valid password of interface
	 */
	public static String getEAInterfacePassword() {
		String result = properties.getProperty(EA_INTFACE_PASSWORD).trim();
		return result;
	}

	/**
	 * Get valid Username of login Stub , it is used by interface to login stub
	 * 
	 * @return valid username of stub
	 */
	public static String getEAITPTUserName() {
		return properties.getProperty(EA_ITPT_USER_NAME).trim();
	}

	/**
	 * Get valid password of login stub , it is used by interface to login stub
	 * 
	 * @return valid password of stub
	 */
	public static String getEAITPTPassword() {
		String result = properties.getProperty(EA_ITPT_PASSWORD).trim();
		return result;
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

	/**
	 * ver 6.1
	 */
	public static long getEAPingTimeout() {
		try {
			return Integer.parseInt(properties.getProperty(EA_PING_TIMEOUT).trim()) * 60 * 1000L;
		} catch (Exception ex) {
			logger.debug("getEAPingTimeout() parseInt error, using default value", ex);
			return 5 * Constant.MINUTE_MILLISECONDS;
		}
	}

}
