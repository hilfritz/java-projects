package itransport.oim.intf.emas2;

import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;

import itransport.utils.PropertiesUtil;

public class Configs {
	private static Logger log = Logger.getLogger(Configs.class);
	private static Properties _p = new Properties();

	public static String getORBInitRef() {
		String host = getNameServerAddress();
		String port = getNameServerPort();
		return "NameService=corbaloc:iiop:" + host + ":" + port + "/NameService";
	}

	public static boolean loadProperties(String fileName) {
		try {
			PropertiesUtil.initApplicationProperties(fileName, _p);
			return true;
		} catch (IOException e) {
			return false;
		}
	}

	public static int getName_Server_Checking_Period() {
		String temp = _p.getProperty("Name_Server_Checking_Period", "60");
		final int result = parseInt(temp, 60);
		log.debug("Name_Server_Checking_Period=" + result);
		return result;
	}

	public final static String getProjectContextName() {
		final String result = _p.getProperty("ProjectContextName");
		log.debug("ProjectContextName=" + result);
		return result;
	}

	public final static String getEMASContextName() {
		final String result = _p.getProperty("EMASContextName");
		log.debug("EMASContextName=" + result);
		return result;
	}

	public final static String getOIEMASInterfaceName() {
		final String result = _p.getProperty("OIEMASInterfaceName");
		log.debug("OIEMASInterfaceName=" + result);
		return result;
	}

	public final static int getMainThreadSleepTime() {
		String temp = _p.getProperty("Main_Thread_Sleep_Time");
		final int result = parseInt(temp, 8);
		log.debug("Main_Thread_Sleep_Time=" + result);
		return result;
	}

	public final static String getEmasJDBCURL() {
		final String result = _p.getProperty("EMAS_JDBCURL");
		log.debug("EMAS_JDBCURL=" + result);
		return result;
	}

	public static String getEmasDBUser() {
		final String result = _p.getProperty("EMAS_DBUser");
		log.debug("EMAS_DBUser=" + result);
		return result;
	}

	public static String getEmasDBPassword() {
		String temp = _p.getProperty("EMAS_DBPassword");
		final String result = GlobalVars.decrypt(temp);
		log.debug("EMAS_DBPassword=" + result);
		return result;
	}

	public static int getConnectionPoolSizeEmas() {
		String temp = _p.getProperty("CONNECTION_POOL_SIZE_EMAS");
		final int result = parseInt(temp, 15);
		log.debug("CONNECTION_POOL_SIZE_EMAS=" + result);
		return result;
	}

	private static int parseInt(String value, int defaultValue) {
		try {
			return Integer.parseInt(value);
		} catch (Exception e) {
			log.error("Error, default value will be used. error msg:", e);
			return defaultValue;
		}
	}

	private static String getNameServerAddress() {
		String host = System.getProperty("NameServerAddress");
		if (host == null) {
			host = _p.getProperty("NameServerAddress");
		}
		log.debug("NameServerAddress=" + host);
		return host;
	}

	private static String getNameServerPort() {
		String port = System.getProperty("NameServerPort");
		if (port == null) {
			port = _p.getProperty("NameServerPort");
		}
		log.debug("NameServerPort=" + port);
		return port;
	}
}
