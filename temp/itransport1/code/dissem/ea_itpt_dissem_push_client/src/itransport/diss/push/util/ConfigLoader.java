package itransport.diss.push.util;

import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Properties;

import org.apache.commons.codec.binary.Hex;
import org.apache.log4j.Logger;

/*
 * This class will load the required configuration from Config.properties file
 */
public class ConfigLoader {
	private static Logger			log												= Logger.getLogger(ConfigLoader.class);

	private static final Properties	appConfigs										= new Properties();
	private static final String		CONFIG_FOLDER									= "./config";
	private static final String		configFilename									= CONFIG_FOLDER
																						+ "/DissemClientPushConfig.properties";

	/*
	 * Keys to retrieved the configurations
	 */
	private static final String		USERNAME_KEY									= "dissem.ws.push.client.login.username";
	private static final String		PASSWORD_KEY									= "dissem.ws.push.client.login.password";
	private static final String		CLIENT_PORT_KEY									= "dissem.ws.push.client.port";

	private static final String		CLIENT_OUTPUT_MAIN_PATH_KEY						= "dissem.ws.push.client.output.main.path";
	private static final String		CLIENT_OUTPUT_INCIDENTS_PATH_KEY				= "dissem.ws.push.client.output.incidents.path";
	private static final String		CLIENT_OUTPUT_TRAFFIC_DATA_PATH_KEY				= "dissem.ws.push.client.output.trafficdata.path";
	private static final String		CLIENT_OUTPUT_TRAFFIC_DATA_SPD_PATH_KEY			= "dissem.ws.push.client.output.trafficdata.spd.path";
	private static final String		CLIENT_OUTPUT_TRAFFIC_DATA_TIME_PATH_KEY		= "dissem.ws.push.client.output.trafficdata.time.path";
	private static final String		CLIENT_OUTPUT_TRAFFIC_DATA_VOL_PATH_KEY			= "dissem.ws.push.client.output.trafficdata.vol.path";
	private static final String		CLIENT_OUTPUT_TRAFFIC_DATA_SPD_BAND_PATH_KEY	= "dissem.ws.push.client.output.trafficdata.spd.band.path";
	private static final String		CLIENT_OUTPUT_ERP_RATES_PATH_KEY				= "dissem.ws.push.client.output.erprates.path";
	private static final String		CLIENT_OUTPUT_VMS_PATH_KEY						= "dissem.ws.push.client.output.vms.path";
	private static final String		CLIENT_OUTPUT_FG_VMS_PATH_KEY					= "dissem.ws.push.client.output.fg.vms.path";
	private static final String		CLIENT_OUTPUT_TECHNICAL_ALARMS_PATH_KEY			= "dissem.ws.push.client.output.technicalalarms.path";
	private static final String		CLIENT_OUTPUT_TRAVEL_TIMES_PATH_KEY				= "dissem.ws.push.client.output.traveltimes.path";
	private static final String		CLIENT_OUTPUT_ROAD_OPENING_PATH_KEY				= "dissem.ws.push.client.output.roadopening.path";
	private static final String		CLIENT_OUTPUT_PLANNED_ROAD_OPENING_PATH_KEY		= "dissem.ws.push.client.output.plannedroadopening.path";
	private static final String		CLIENT_OUTPUT_PGS_PATH_KEY						= "dissem.ws.push.client.output.pgs.path";
	private static final String		CLIENT_OUTPUT_STATIC_FILES_PATH_KEY				= "dissem.ws.push.client.output.staticfiles.path";
	private static final String		CLIENT_OUTPUT_STATIC_IMAGES_PATH_KEY			= "dissem.ws.push.client.output.staticimages.path";
	private static final String		CLIENT_OUTPUT_TRAVEL_TIMES_EA_PATH_KEY			= "dissem.ws.push.client.output.traveltimes.ea.path";

	private static final String		HOUSEKEEP_INCIDENTS_KEY							= "dissem.ws.push.client.incidents.maxcount";
	private static final String		HOUSEKEEP_TRAFFIC_DATA_KEY						= "dissem.ws.push.client.trafficdata.maxcount";
	private static final String		HOUSEKEEP_TRAFFIC_DATA_TIME_KEY					= "dissem.ws.push.client.trafficdata.time.maxcount";
	private static final String		HOUSEKEEP_TRAFFIC_DATA_VOL_KEY					= "dissem.ws.push.client.trafficdata.vol.maxcount";
	private static final String		HOUSEKEEP_TRAFFIC_DATA_SPD_KEY					= "dissem.ws.push.client.trafficdata.spd.maxcount";
	private static final String		HOUSEKEEP_TRAFFIC_DATA_SPD_BAND_KEY				= "dissem.ws.push.client.trafficdata.spd.band.maxcount";
	private static final String		HOUSEKEEP_ERP_RATES_KEY							= "dissem.ws.push.client.erprates.maxcount";
	private static final String		HOUSEKEEP_VMS_KEY								= "dissem.ws.push.client.vms.maxcount";
	private static final String		HOUSEKEEP_TECHNICAL_ALARMS_KEY					= "dissem.ws.push.client.technicalalarms.maxcount";
	private static final String		HOUSEKEEP_TRAVEL_TIMES_KEY						= "dissem.ws.push.client.traveltimes.maxcount";
	private static final String		HOUSEKEEP_ROAD_OPENING_KEY						= "dissem.ws.push.client.roadopening.maxcount";
	private static final String		HOUSEKEEP_PLANNED_ROAD_OPENING_KEY				= "dissem.ws.push.client.plannedroadopening.maxcount";
	private static final String		HOUSEKEEP_PGS_KEY								= "dissem.ws.push.client.pgs.maxcount";
	private static final String		HOUSEKEEP_STATIC_FILES_KEY						= "dissem.ws.push.client.staticfiles.maxcount";
	private static final String		HOUSEKEEP_STATIC_IMAGES_KEY						= "dissem.ws.push.client.staticimages.maxcount";
	private static final String		HOUSEKEEP_TRAVEL_TIMES_EA_KEY					= "dissem.ws.push.client.traveltimes.ea.maxcount";

	// Static Constructor to load the configuration from file
	static {
		try {
			FileInputStream configFile = new FileInputStream(configFilename);
			appConfigs.load(configFile);
			configFile.close();
		} catch (Exception e) {
			log.error("Error in loading config file: " + e.getMessage(), e);
		}
	}

	public static String getUsername() {
		return appConfigs.getProperty(USERNAME_KEY);
	}

	public static String getPassword() {
		return passwordToSHA2(appConfigs.getProperty(PASSWORD_KEY));
	}

	public static int getClientPortNumber() {
		return Integer.parseInt(appConfigs.getProperty(CLIENT_PORT_KEY));
	}

	public static String getClientMainOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_MAIN_PATH_KEY);
	}

	public static String getClientERPRatesOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_ERP_RATES_PATH_KEY);
	}

	public static String getClientIncidentsOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_INCIDENTS_PATH_KEY);
	}

	public static String getClientPlannedRoadOpeningOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_PLANNED_ROAD_OPENING_PATH_KEY);
	}

	public static String getClientRoadOpeningOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_ROAD_OPENING_PATH_KEY);
	}

	public static String getClientStaticFilesOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_STATIC_FILES_PATH_KEY);
	}

	public static String getClientStaticImagesOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_STATIC_IMAGES_PATH_KEY);
	}

	public static String getClientTechnicalAlarmsOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_TECHNICAL_ALARMS_PATH_KEY);
	}

	public static String getClientTrafficDataOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_TRAFFIC_DATA_PATH_KEY);
	}

	public static String getClientTrafficDataSpdOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_TRAFFIC_DATA_SPD_PATH_KEY);
	}

	public static String getClientTrafficDataTimeOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_TRAFFIC_DATA_TIME_PATH_KEY);
	}

	public static String getClientTrafficDataVolOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_TRAFFIC_DATA_VOL_PATH_KEY);
	}

	public static String getClientTrafficDataSpdBandOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_TRAFFIC_DATA_SPD_BAND_PATH_KEY);
	}

	public static String getClientTravelTimesOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_TRAVEL_TIMES_PATH_KEY);
	}

	public static String getClientTravelTimesEaOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_TRAVEL_TIMES_EA_PATH_KEY);
	}

	public static String getClientVMSOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_VMS_PATH_KEY);
	}
	
	/**
	 * @author dwang
	 * @return
	 */
	public static String getClientFGVMSOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_FG_VMS_PATH_KEY);
	}

	public static String getClientPgsOutputPath() {
		return appConfigs.getProperty(CLIENT_OUTPUT_PGS_PATH_KEY);
	}

	public static int getHousekeepIncidentsMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_INCIDENTS_KEY));
	}

	public static int getHousekeepTrafficDataMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_TRAFFIC_DATA_KEY));
	}

	public static int getHousekeepTrafficDataSpdMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_TRAFFIC_DATA_SPD_KEY));
	}

	public static int getHousekeepTrafficDataTimeMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_TRAFFIC_DATA_TIME_KEY));
	}

	public static int getHousekeepTrafficDataVolMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_TRAFFIC_DATA_VOL_KEY));
	}

	public static int getHousekeepTrafficDataSpdBandMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_TRAFFIC_DATA_SPD_BAND_KEY));
	}

	public static int getHousekeepERPRatesMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_ERP_RATES_KEY));
	}

	public static int getHousekeepVMSMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_VMS_KEY));
	}

	public static int getHousekeepTechnicalAlarmsMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_TECHNICAL_ALARMS_KEY));
	}

	public static int getHousekeepTravelTimesMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_TRAVEL_TIMES_KEY));
	}

	public static int getHousekeepRoadOpeningsMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_ROAD_OPENING_KEY));
	}

	public static int getHousekeepPlannedRoadOpeningMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_PLANNED_ROAD_OPENING_KEY));
	}

	public static int getHousekeepPgsMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_PGS_KEY));
	}

	public static int getHousekeepStaticFilesMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_STATIC_FILES_KEY));
	}

	public static int getHousekeepStaticImagesMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_STATIC_IMAGES_KEY));
	}

	public static int getHousekeepTravelTimesEaMaxCount() {
		return Integer.parseInt(appConfigs.getProperty(HOUSEKEEP_TRAVEL_TIMES_EA_KEY));
	}

	public static String getConfigFolder() {
		return CONFIG_FOLDER;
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
