package itransport.tmc.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.apache.log4j.Logger;

public class TmcPushConfigs {
	private static final Logger		log			= Logger.getLogger(TmcPushConfigs.class);
	private static final Properties	appConfigs	= new Properties();

	// Static Constructor to load the configuration from file
	static {
		InputStream configFile = null;
		try {
			configFile = new FileInputStream(TmcConstants.CONFIG_FILE_URL);
			appConfigs.load(configFile);

			log.info("TMC application config loaded successfully.");
			log.info("Loaded configs: " + appConfigs);
		} catch (Exception e) {
			log.error("Error in loading app config file(" + TmcConstants.CONFIG_FILE_URL + "): ", e);
		} finally {
			if (configFile != null) {
				try {
					configFile.close();
				} catch (IOException e) {
					log.warn("Unable to close opened config file", e);
				}
			}
		}
	}

	/**
	 * This method will extract int from text. If not able to extract, will
	 * return the default number
	 * 
	 * @param number
	 * @param defaultNumber
	 * @return
	 */
	private static int extractInt(String number, int defaultNumber) {
		try {
			return Integer.parseInt(number);
		} catch (Exception ex) {
			return defaultNumber;
		}
	}

	public static String getDBHostname() {
		return appConfigs.getProperty(TmcConstants.DB_HOSTNAME);
	}

	public static String getDBPort() {
		return appConfigs.getProperty(TmcConstants.DB_PORT);
	}

	public static String getDBSchema() {
		return appConfigs.getProperty(TmcConstants.DB_SCHEMA);
	}

	public static String getDBUsername() {
		return appConfigs.getProperty(TmcConstants.DB_USERNAME);
	}

	public static String getDBPassword() {
		return appConfigs.getProperty(TmcConstants.DB_PASSWORD);
	}

	public static String getDBPoolName() {
		return appConfigs.getProperty(TmcConstants.DB_POOL_NAME);
	}

	public static int getDBPoolMaxConn() {
		return extractInt(appConfigs.getProperty(TmcConstants.DB_POOL_MAX_CONN), 30);
	}

	public static String getClientURL() {
		return appConfigs.getProperty(TmcConstants.CLIENT_URL);
	}

	public static int getPushRetryInterval() {
		return extractInt(appConfigs.getProperty(TmcConstants.PUSH_RETRY_INTERVAL), 15);
	}

	public static int getPushConnectionFailureThreshold() {
		return extractInt(appConfigs.getProperty(TmcConstants.PUSH_CONNECTION_FAILURE_THRESHOLD), 30);
	}

	public static int getHousekeepDays() {
		return extractInt(appConfigs.getProperty(TmcConstants.HOUSEKEEP_DAYS), 7);
	}

	public static int getHeavyTrafficEwayThreshold() {
		return extractInt(appConfigs.getProperty(TmcConstants.TMC_HEAVY_TRAFFIC_EWAY_THRESHOLD), 40);
	}

	public static int getHeavyTrafficArterialThreshold() {
		return extractInt(appConfigs.getProperty(TmcConstants.TMC_HEAVY_TRAFFIC_ARTERIAL_THRESHOLD), 20);
	}

	public static String getXmlLocation() {
		return appConfigs.getProperty(TmcConstants.TMC_XML_LOCATION);
	}

	public static String getXmlIncidentFolder() {
		return appConfigs.getProperty(TmcConstants.TMC_XML_INCIDENT_FOLDER);
	}

	public static String getXmlPgsFolder() {
		return appConfigs.getProperty(TmcConstants.TMC_XML_PGS_FOLDER);
	}

	public static String getXmlTrafficSpeedFolder() {
		return appConfigs.getProperty(TmcConstants.TMC_XML_TRAFFIC_SPEED_FOLDER);
	}

	public static String getXmlTravelTimeFolder() {
		return appConfigs.getProperty(TmcConstants.TMC_XML_TRAVEL_TIME_FOLDER);
	}
	
	public static String getXmlEATravelTimeFolder() {
		return appConfigs.getProperty(TmcConstants.TMC_XML_EA_TRAVEL_TIME_FOLDER);
	}

	public static String getXmlTechnicalAlarmFolder() {
		return appConfigs.getProperty(TmcConstants.TMC_XML_TECHNICAL_ALARM_FOLDER);
	}

	public static String getLocationTableFolder() {
		return appConfigs.getProperty(TmcConstants.TMC_LOCATION_TABLE_FOLDER);
	}
    
	/**
	 * Get the Web Server IP address
	 * @author Wang Da
	 */
	public static String getWebServerIpAddress() {
		return appConfigs.getProperty(TmcConstants.TMC_WEB_SERVER_IP);
	}
	
	/**
	 * Get the Web Server port number
	 */
	public static String getWebServerPort(){
		return appConfigs.getProperty(TmcConstants.TMC_WEB_SERVER_PORT);
	}
	
	/**
	 * Get the current push mode
	 * Internal : From TMC server to Web server
	 * External : From Web server to external users
	 */
	public static String getCurrentPushMode(){
		return appConfigs.getProperty(TmcConstants.PUSH_MODE);
	}
}
