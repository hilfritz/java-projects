package itransport.dissem.nea.client.util;

import itransport.utils.PropertiesUtil;

import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;

public class Configs {
	private static final Logger log = Logger.getLogger(Configs.class);
	private static Properties _p = new Properties();

	/**
	 * To load properties from a file. This function must be called before use
	 * any function of this class
	 * 
	 * @param fileName
	 *            String
	 * @return boolean
	 */
	public static boolean loadProperties(String fileName) {
		try {
			PropertiesUtil.initApplicationProperties(fileName, _p);
			return true;
		} catch (IOException e) {
			log.error(
					"Fatal Error, Can not Read Properties File for OI Engine. ",
					e);
			throw new IllegalArgumentException(
					"Can not Read Properties File for NEA Interface");
		}
	}

	public static boolean reloadProperties() {
		try {
			PropertiesUtil.refreshApplicationProperties();
			return true;
		} catch (IOException e) {
			log.error("Can not Reload properties file: ", e);
		}
		return false;
	}

	public static int getTreadPoolSize() {
		String temp = _p.getProperty("Thread_Pool_Size");
		return parseInt(temp, 20);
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
	
	public static String getStringProperty(String key){
		String value = _p.getProperty(key);
		return value;
	}
}
