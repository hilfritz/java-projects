package itransport.oim.intf.ers;

import itransport.utils.PropertiesUtil;

import java.util.Properties;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: ERS Interface
 * </p>
 * <p>
 * Description: Interface between EMAS and OI engine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company:
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 * */

public class Configs {

	private static Logger log = Logger.getLogger(Configs.class);

	private final static int _defaultPort = 8000;
	private final static int SOCKET_PERIO_CHECK = 30; // 30 second

	private static Properties _p = new Properties();

	private static int parseInt(String value, int defaultValue) {
		try {
			return Integer.parseInt(value);
		} catch (Exception e) {
			log.error("Error, default value will be used. error msg:", e);
			return defaultValue;
		}
	}

	// ///////////////ERS//////////////////////////////////

	public static int getMain_Thread_Sleep_Time() {
		String temp = _p.getProperty("Main_Thread_Sleep_Time");
		return parseInt(temp, 8);
	}

	// Socket Server port number
	public static int getServerPort() {
		try {
			String port = _p.getProperty("ServerPort");
			return Integer.parseInt(port);
		} catch (Exception e) {
			log.error(e);
			return _defaultPort;
		}
	}

	public static String getNameServerAddress() {
		return _p.getProperty("NameServerAddress");
	}

	public static String getNameServerPort() {
		return _p.getProperty("NameServerPort");
	}

	public final static String getProjectContextName() {
		return _p.getProperty("ProjectContextName");
	}

	public final static String getERSContextName() {
		return _p.getProperty("ERSContextName");
	}

	public final static String getOIERSInterfaceName() {
		return _p.getProperty("OIERSInterfaceName");
	}

	public final static String getOIContextName() {
		return _p.getProperty("OIContextName");
	}

	public final static String getERSOIInterfaceName() {
		return _p.getProperty("ERSOIInterfaceName");
	}

	public static String getORBInitRef() {
		String host = getNameServerAddress();
		String port = getNameServerPort();
		return "NameService=corbaloc:iiop:" + host + ":" + port + "/NameService";
	}

	public static boolean loadProperties(String fileName) {
		try {
			PropertiesUtil.initApplicationProperties(fileName, _p);
			return true;

		} catch (Exception e) {
			log.error("Error:" + e);
		}
		return false;
	}

	public static int getName_Server_Checking_Period() {
		String temp = _p.getProperty("Name_Server_Checking_Period");
		return parseInt(temp, 60);
	}

	public static int getOI_CONN_Checking_Period() {
		String temp = _p.getProperty("OI_CONN_Checking_Period");
		return parseInt(temp, 30);
	}

	public static int getERS_CONN_Checking_Period() {
		String temp = _p.getProperty("ERS_CONN_Checking_Period");
		return parseInt(temp, 60);
	}

	public static int getSOCKET_PERIO_CHECK() {
		String temp = _p.getProperty("SOCKET_PERIO_CHECK");
		return parseInt(temp, SOCKET_PERIO_CHECK);
	}

	public static int getERSConnTimeoutInterval() {
		String temp = _p.getProperty("ERS_CONN_Timeout_Interval");
		return parseInt(temp, 60);
	}

	// /////////////////////////////////////////////////////////////////////////
	// Database Configation //
	// /////////////////////////////////////////////////////////////////////////
	/**
	 * Get Operation Database funciton URL
	 * 
	 * @return Operation Database URL
	 */
	public static String getOpeDBURL() {
		return _p.getProperty("OPEDBURL").trim();
	}

	/**
	 * Get Operation Database funciton username
	 * 
	 * @return Operation Database username
	 */
	public static String getOpeDBUserName() {
		return _p.getProperty("OPEDBUserName").trim();
	}

	/**
	 * Get Operation Database funciton password, this password is encypted by using JCU
	 * 
	 * @return Operation Database password (JCU Encrypted)
	 */
	public static String getOpeDBPassword() {
		try {
			String result = _p.getProperty("OPEDBPassword").trim();
			// result = Constant.DB_PASSWORD;
			return result;
		} catch (Exception ex) {
			log.error(ex);
			return "";
		}
	}

	/**
	 * Get History Database funciton URL
	 * 
	 * @return History Database URL
	 */
	public static String getHistoryDBURL() {
		return _p.getProperty("HISTDBURL").trim();
	}

	/**
	 * Get History Database funciton username
	 * 
	 * @return History Database username
	 */
	public static String getHistoryDBUserName() {
		return _p.getProperty("HISTDBUserName").trim();
	}

	/**
	 * Get History Database funciton password, this password is encypted by using JCU
	 * 
	 * @return History Database password (JCU Encrypted)
	 */
	public static String getHistoryDBPassword() {
		try {
			String result = _p.getProperty("HISTDBPassword").trim();
			// result = Constant.DB_PASSWORD;
			return result;
		} catch (Exception ex) {
			log.error(ex);
			return "";
		}
	}
}
