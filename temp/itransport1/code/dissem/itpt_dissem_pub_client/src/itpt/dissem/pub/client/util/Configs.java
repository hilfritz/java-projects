package itpt.dissem.pub.client.util;

import itransport.utils.PropertiesUtil;

import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;

public class Configs {
	private static final Logger log = Logger.getLogger(Configs.class);
	private static Properties _p = new Properties();
	
	public static boolean loadProperties(String fileName) {
		try {
			PropertiesUtil.initApplicationProperties(fileName, _p);
			return true;
		} catch (IOException e) {
			log.error(
					"Fatal Error, Can not Read Properties File for PUB Interface. ",
					e);
			throw new IllegalArgumentException(
					"Can not Read Properties File for PUB Interface");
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
	
	public static int getWebServiceTreadPoolSize() {
		String temp = _p.getProperty(PUBIntfConstant.CONST_KEY_WEB_THREAD_POOL_SIZE);
		return parseInt(temp, PUBIntfConstant.CONST_KEY_DEFAULT_WEB_POOL_SIZE);
	}
	
	public static int getProcessTreadPoolSize() {
		String temp = _p.getProperty(PUBIntfConstant.CONST_KEY_PROCESS_THREAD_POOL_SIZE);
		return parseInt(temp, PUBIntfConstant.CONST_KEY_DEFAULT_PROCESS_POOL_SIZE);
	}
	
	public static double getImgHeightRatio() {
		String temp = _p.getProperty(PUBIntfConstant.CONST_KEY_CCTV_IMG_HEIGHT_RATIO);
		return parseDouble(temp, PUBIntfConstant.CONST_KEY_DEFAULT_IMG_HEIGHT_RATIO);
	}
	
	public static double getImgWidthRatio() {
		String temp = _p.getProperty(PUBIntfConstant.CONST_KEY_CCTV_IMG_WIDTH_RATIO);
		return parseDouble(temp, PUBIntfConstant.CONST_KEY_DEFAULT_IMG_WIDTH_RATIO);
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
	
	private static double parseDouble(String value, double defaultValue) {
		if (value == null) {
			return defaultValue;
		}
		
		try {
			return Double.parseDouble(value);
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
