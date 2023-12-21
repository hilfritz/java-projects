package itransport.tpeg.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.apache.log4j.Logger;

public class TpegPushConfigs {
	private static final Logger		log			= Logger.getLogger(TpegPushConfigs.class);
	private static final Properties	appConfigs	= new Properties();

	// Static Constructor to load the configuration from file
	static {
		InputStream configFile = null;
		try {
			configFile = new FileInputStream(TpegConstants.CONFIG_FILE_URL);
			appConfigs.load(configFile);

			log.info("TPEG application config loaded successfully.");
			log.info("Loaded configs: " + appConfigs);
		} catch (Exception e) {
			log.error("Error in loading app config file(" + TpegConstants.CONFIG_FILE_URL + "): ", e);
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
		return appConfigs.getProperty(TpegConstants.DB_HOSTNAME);
	}

	public static String getDBPort() {
		return appConfigs.getProperty(TpegConstants.DB_PORT);
	}

	public static String getDBSchema() {
		return appConfigs.getProperty(TpegConstants.DB_SCHEMA);
	}

	public static String getDBUsername() {
		return appConfigs.getProperty(TpegConstants.DB_USERNAME);
	}

	public static String getDBPassword() {
		return appConfigs.getProperty(TpegConstants.DB_PASSWORD);
	}

	public static String getDBPoolName() {
		return appConfigs.getProperty(TpegConstants.DB_POOL_NAME);
	}

	public static int getDBPoolMaxConn() {
		return extractInt(appConfigs.getProperty(TpegConstants.DB_POOL_MAX_CONN), 30);
	}

	public static String getClientURL() {
		return appConfigs.getProperty(TpegConstants.CLIENT_URL);
	}

	public static int getPushRetryInterval() {
		return extractInt(appConfigs.getProperty(TpegConstants.PUSH_RETRY_INTERVAL), 15);
	}

	public static int getPushConnectionFailureThreshold() {
		return extractInt(appConfigs.getProperty(TpegConstants.PUSH_CONNECTION_FAILURE_THRESHOLD), 30);
	}

	public static int getHousekeepDays() {
		return extractInt(appConfigs.getProperty(TpegConstants.HOUSEKEEP_DAYS), 7);
	}

	public static int getHeavyTrafficEwayThreshold() {
		return extractInt(appConfigs.getProperty(TpegConstants.TPEG_HEAVY_TRAFFIC_EWAY_THRESHOLD), 40);
	}

	public static int getHeavyTrafficArterialThreshold() {
		return extractInt(appConfigs.getProperty(TpegConstants.TPEG_HEAVY_TRAFFIC_ARTERIAL_THRESHOLD), 20);
	}

	public static String getXmlLocation() {
		return appConfigs.getProperty(TpegConstants.TPEG_XML_LOCATION);
	}

	public static String getXmlIncidentFolder() {
		return appConfigs.getProperty(TpegConstants.TPEG_XML_INCIDENT_FOLDER);
	}

	public static String getXmlRoadworkFolder() {
		return appConfigs.getProperty(TpegConstants.TPEG_XML_ROADWORK_FOLDER);
	}

	public static String getXmlPlannedRoadworkFolder() {
		return appConfigs.getProperty(TpegConstants.TPEG_XML_PLANNED_ROADWORK_FOLDER);
	}

	public static String getXmlTrafficSpeedFolder() {
		return appConfigs.getProperty(TpegConstants.TPEG_XML_TRAFFIC_SPEED_FOLDER);
	}

	public static String getXmlTravelTimeFolder() {
		return appConfigs.getProperty(TpegConstants.TPEG_XML_TRAVEL_TIME_FOLDER);
	}
	
	public static String getXmlEATravelTimeFolder() {
		return appConfigs.getProperty(TpegConstants.TPEG_XML_EA_TRAVEL_TIME_FOLDER);
	}

	public static String getXmlTechnicalAlarmFolder() {
		return appConfigs.getProperty(TpegConstants.TPEG_XML_TECHNICAL_ALARM_FOLDER);
	}
	
	/**
	 * Get the Web Server IP address
	 * @author Wang Da
	 */
	public static String getWebServerIpAddress(){
		return appConfigs.getProperty(TpegConstants.TPEG_WEB_SERVER_IP);
	}
	
	/**
	 * Get the Web Server port number
	 */
	public static String getWebServerPort(){
		return appConfigs.getProperty(TpegConstants.TPEG_WEB_SERVER_PORT);
	}
	
	/**
	 * Get the current push mode
	 * Internal : From TPEG server to Web server
	 * External : From Web server to external users
	 */
	public static String getCurrentPushMode(){
		return appConfigs.getProperty(TpegConstants.PUSH_MODE);
	}
}
