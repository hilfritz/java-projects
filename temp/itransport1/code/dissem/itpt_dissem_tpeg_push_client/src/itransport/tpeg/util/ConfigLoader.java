package itransport.tpeg.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Properties;

import org.apache.commons.codec.binary.Hex;
import org.apache.log4j.Logger;

/*
 * This class will load the required configuration from file
 */
public class ConfigLoader {
	private static Logger			log			= Logger.getLogger(ConfigLoader.class);
	private static final Properties	appConfigs	= new Properties();

	// Static Constructor to load the configuration from file
	static {
		InputStream configFile = null;
		try {
			configFile = new FileInputStream(TpegConstants.CONFIG_FILENAME);
			appConfigs.load(configFile);

			log.info("TPEG client config loaded successfully.");
			log.info("Loaded configs: " + appConfigs);
		} catch (Exception e) {
			log.error("Error in loading TPEG client config file(" + TpegConstants.CONFIG_FILENAME + "): ", e);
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

	public static String getUsername() {
		return appConfigs.getProperty(TpegConstants.USERNAME_KEY);
	}

	public static String getPassword() {
		return passwordToSHA2(appConfigs.getProperty(TpegConstants.PASSWORD_KEY));
	}

	public static int getClientPortNumber() {
		return Integer.parseInt(appConfigs.getProperty(TpegConstants.CLIENT_PORT_KEY));
	}

	public static String getClientMainOutputPath() {
		return appConfigs.getProperty(TpegConstants.CLIENT_OUTPUT_MAIN_PATH_KEY);
	}

	public static String getClientIncidentOutputPath() {
		return appConfigs.getProperty(TpegConstants.CLIENT_OUTPUT_INCIDENT_PATH_KEY);
	}

	public static String getClientTrafficSpeedOutputPath() {
		return appConfigs.getProperty(TpegConstants.CLIENT_OUTPUT_TRAFFIC_SPEED_PATH_KEY);
	}

	public static String getClientTechnicalAlarmOutputPath() {
		return appConfigs.getProperty(TpegConstants.CLIENT_OUTPUT_TECHNICAL_ALARM_PATH_KEY);
	}

	public static String getClientTravelTimeOutputPath() {
		return appConfigs.getProperty(TpegConstants.CLIENT_OUTPUT_TRAVEL_TIME_PATH_KEY);
	}
	
	public static String getClientEATravelTimeOutputPath() {
		return appConfigs.getProperty(TpegConstants.CLIENT_OUTPUT_EA_TRAVEL_TIME_PATH_KEY);
	}

	public static String getClientRoadworkOutputPath() {
		return appConfigs.getProperty(TpegConstants.CLIENT_OUTPUT_ROADWORK_PATH_KEY);
	}

	public static String getClientPlannedRoadworkOutputPath() {
		return appConfigs.getProperty(TpegConstants.CLIENT_OUTPUT_PLANNED_ROADWORK_PATH_KEY);
	}

	public static int getHousekeepIncidentMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(TpegConstants.HOUSEKEEP_INCIDENT_KEY));
	}

	public static int getHousekeepTrafficSpeedMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(TpegConstants.HOUSEKEEP_TRAFFIC_SPEED_KEY));
	}

	public static int getHousekeepTechnicalAlarmMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(TpegConstants.HOUSEKEEP_TECHNICAL_ALARM_KEY));
	}

	public static int getHousekeepTravelTimeMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(TpegConstants.HOUSEKEEP_TRAVEL_TIME_KEY));
	}
	
	public static int getHousekeepEATravelTimeMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(TpegConstants.HOUSEKEEP_EA_TRAVEL_TIME_KEY));
	}

	public static int getHousekeepRoadworkMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(TpegConstants.HOUSEKEEP_ROADWORK_KEY));
	}

	public static int getHousekeepPlannedRoadworkMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(TpegConstants.HOUSEKEEP_PLANNED_ROADWORK_KEY));
	}

	private static String passwordToSHA2(String password) {
		try {
			MessageDigest algorithm = MessageDigest.getInstance("SHA-512");
			algorithm.reset();
			algorithm.update(password.getBytes());
			byte[] sha2Password = algorithm.digest();

			return new String(Hex.encodeHex(sha2Password)).toUpperCase();

		} catch (Exception e) {
			log.error("Error in digest password: " + e.getMessage(), e);
			return null;
		}

	}
}
