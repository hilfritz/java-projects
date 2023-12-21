package itransport.oim.intf.tcs.util;

import itransport.utils.PropertiesUtil;

import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;

public class Configs {
	private static Logger log = Logger.getLogger(Configs.class);
	private static Properties prop = new Properties();

	public static boolean init(String filename) {
		try {
			PropertiesUtil.initApplicationProperties(filename, prop);
			return true;
		} catch (IOException e) {
			log.error("Fatal Error, Can not Read Properties File", e);
		}
		return false;

	}

	private static int extractInt(String value, int defaultValue) {
		try {
			return Integer.parseInt(value);
		} catch (Exception ex) {
			return defaultValue;
		}
	}

	public static String getORBInitRef() {
		String host = getNameServerAddress();
		String port = getNameServerPort();
		return "NameService=corbaloc:iiop:" + host + ":" + port
				+ "/NameService";
	}

	public static String getNameServerAddress() {
		String host = System.getProperty("NameServerAddress");
		if (host == null) {
			host = prop.getProperty("NameServerAddress");
		}
		return host;
	}

	public static String getNameServerPort() {
		String port = System.getProperty("NameServerPort");
		if (port == null) {
			port = prop.getProperty("NameServerPort");
		}
		return port;
	}

	public static String getTCSAddress() {
		return prop.getProperty("TCSAddress");
	}

	public static int getTCSPort() {
		return extractInt(prop.getProperty("TCSPort"), 0);
	}

	public static int getNameServerCheckingPeriod() {
		return extractInt(prop.getProperty("NameServerCheckingPeriod"), 30);
	}

	public static String getProjectContextName() {
		return prop.getProperty("ProjectContextName");
	}

	public static String getOIContextName() {
		return prop.getProperty("OIContextName");
	}

	public static String getTCSOIInterfaceName() {
		return prop.getProperty("TCSOIInterfaceName");
	}

	public static int getMainThreadSleepTime() {
		return extractInt(prop.getProperty("MainThreadSleepTime"), 8);
	}

	public static int getTcsSocketTimeout() {
		return extractInt(prop.getProperty("TcsSocketTimeout"), 60000);
	}

	public static int getTcsSocketConnectionFailureThreshold() {
		return extractInt(
				prop.getProperty("TcsSocketConnectionFailureThreshold"), 3);
	}

	public static int getTcsSocketConnectInterval() {
		return extractInt(prop.getProperty("TcsSocketConnectInterval"), 10);
	}

	public static int getTcsSocketTimeoutInterval() {
		return extractInt(prop.getProperty("TcsSocketTimeoutInterval"), 3);
	}
}
