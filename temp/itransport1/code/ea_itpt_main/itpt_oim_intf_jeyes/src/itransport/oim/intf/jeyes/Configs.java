package itransport.oim.intf.jeyes;

import itransport.utils.PropertiesUtil;

import java.io.IOException;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Sep 2005
 * 
 **/

public class Configs {
	private static Properties _p = null;
	private static Logger log = Logger.getLogger(Configs.class);

	public static boolean loadProperties(String fileName) {
		try {
			_p = new Properties();
			PropertiesUtil.initApplicationProperties(fileName, _p);
			return true;
		} catch (IOException e) {
			log.error("Can not Read Properties File. Program Exit", e);
			System.exit(0);
		}
		return false;
	}

	public static String getNameServerAddress() {
		return _p.getProperty("NameServerAddress");
	}

	public static int getNameServerPort() {
		String temp = _p.getProperty("NameServerPort");
		return parseInt(temp, 20000);
	}

	public final static String getProjectContextName() {
		return _p.getProperty("ProjectContextName");
	}

	public final static String getOIContextName() {
		return _p.getProperty("OIContextName");
	}

	public final static String getJEYE_OIInterfaceName() {
		return _p.getProperty("JEYEOIInterfaceName");
	}

	private static int parseInt(String value, int defaultValue) {
		if (value == null) {
			return defaultValue;
		}

		try {
			return Integer.parseInt(value);
		} catch (Exception e) {
			log.error("Number Parsing Error, Default Value Will Be Used", e);
			return defaultValue;
		}
	}

	public static String getORBInitRef() {
		String host = getNameServerAddress();
		int port = getNameServerPort();
		return "NameService=corbaloc:iiop:" + host + ":" + port + "/NameService";
	}

	public static String getAgentEnableLocator() {
		String enable = _p.getProperty("AgentEnableLocator");
		return enable == null ? "false" : enable;
	}

	public static int getMainSleepTime() {
		String temp = _p.getProperty("MainSleepTime");
		return parseInt(temp, 10);
	}

	public static String getIORFileName() {
		return _p.getProperty("IORFileName", "./JEyeServer.ior");
	}

	public static String getORBHostIPForJEye() {
		return _p.getProperty("ORBHostIPForJEye", "localhost");
	}

	public static String getORBListenerPortForJEye() {
		return _p.getProperty("ORBListenerPortForJEye", "21000");
	}

	public static int getSession_Timeout() {
		String temp = _p.getProperty("Session_Timeout", "30");
		return parseInt(temp, 30);
	}

	public static String getCipherSalt() {
		return _p.getProperty("CipherSalt");
	}

	public static String getCipherInitString() {
		return _p.getProperty("CipherInitString");
	}

	public static int getCipherInterationCnt() {
		String temp = _p.getProperty("CipherInterationCnt");
		return parseInt(temp, 20);
	}

	public static String getJEyeUserID() {
		return _p.getProperty("JEyeUserID");
	}

	public static String getJEyePassword() {
		return _p.getProperty("JEyePassword");
	}

	public static Set<String> getUpdateEqtTypes() {
		Set<String> set = new HashSet<String>();
		String temp = _p.getProperty("Update_Eqt_Type");
		StringTokenizer st = new StringTokenizer(temp, "|");
		while (st.hasMoreTokens()) {
			set.add(st.nextToken());
		}
		return set;
	}

	public static int getUpdate_Day() {
		String temp = _p.getProperty("Update_Day");
		return parseInt(temp, 0);
	}

	public static int getUpdate_Hour() {
		String temp = _p.getProperty("Update_Time");
		StringTokenizer st = new StringTokenizer(temp, ":");
		if (st.hasMoreTokens())
			temp = st.nextToken();
		else
			temp = "0";
		return parseInt(temp, 0);
	}

	public static int getUpdate_Minute() {
		String temp = _p.getProperty("Update_Time");
		StringTokenizer st = new StringTokenizer(temp, ":");
		if (st.countTokens() < 2)
			return 0;

		temp = st.nextToken();
		temp = st.nextToken();
		return parseInt(temp, 0);
	}

	public static int getUpdate_Seconds() {
		String temp = _p.getProperty("Update_Time");
		StringTokenizer st = new StringTokenizer(temp, ":");

		if (st.countTokens() < 3)
			return 0;

		temp = st.nextToken();
		temp = st.nextToken();
		temp = st.nextToken();
		return parseInt(temp, 0);
	}

	public static String getOperationJDBCURL() {
		return _p.getProperty("OPERATION_JDBCURL");
	}

	public static String getOperationDBUser() {
		return _p.getProperty("OPERATION_DBUser");
	}

	public static String getOperationDBPassword() {
		String temp = _p.getProperty("OPERATION_DBPassword");
		return GlobalVars.decrypt(temp);
	}

	public static String getStaggingJDBCURL() {
		return _p.getProperty("Stagging_JDBCURL");
	}

	public static String getStaggingDBUser() {
		return _p.getProperty("Stagging_DBUser");
	}

	public static String getStaggingDBPassword() {
		String temp = _p.getProperty("Stagging_DBPassword");
		return GlobalVars.decrypt(temp);
	}

	public static String getInitAlarmsFile() {
		return _p.getProperty("InitAlarmsFile");
	}

}
