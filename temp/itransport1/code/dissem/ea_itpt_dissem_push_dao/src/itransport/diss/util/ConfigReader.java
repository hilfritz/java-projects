package itransport.diss.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.apache.log4j.Logger;

public class ConfigReader {

	private static Logger			log			= Logger.getLogger(ConfigReader.class);

	private static final Properties	appConfigs	= new Properties();

	private static final String	CONFIG_FILE_URL						= "/usr/local/itransport/data/DissemPushConfig.properties";

	// Keys to retrieved the configurations
	private static final String	EA_CLIENT_URL_KEY					= "ea.client.url";
	private static final String	PUSH_STATIC_IMAGES_INTERVAL_KEY		= "dissem.ws.properties.push.static.images.interval";
	private static final String	PUSH_RETRY_INTERVAL_KEY				= "dissem.ws.properties.push.retry.interval";

	private static final String	PUSH_STATIC_IMAGES_KPE_PATH_KEY		= "dissem.ws.properties.push.static.images.kpe.path";
	private static final String	PUSH_STATIC_IMAGES_EMAS_PATH_KEY	= "dissem.ws.properties.push.static.images.emas.path";
	private static final String	PUSH_STATIC_FILES_PATH_KEY			= "dissem.ws.properties.push.static.files.path";
	private static final String	PUSH_STATIC_FILE_ERP_PATH_KEY		= "dissem.ws.properties.push.static.files.erp.path";
	private static final String	PUSH_STATIC_IMAGES_KPE_LIST_KEY		= "dissem.ws.properties.push.static.images.kpe.list.file";
	private static final String	PUSH_STATIC_IMAGES_EMAS_LIST_KEY	= "dissem.ws.properties.push.static.images.emas.list.file";

	private static final String	PUSH_FTP_THRESHOLD_KEY				= "dissem.ws.properties.push.ftp.threshold";

	private static final String	PUSH_CONN_FAILURE_THRESHOLD_KEY		= "dissem.ws.properties.push.connection.failure.threshold";

	// Static Constructor to load the configuration from file
	static {
		InputStream configFile = null;
		try {
			configFile = new FileInputStream(CONFIG_FILE_URL);
			appConfigs.load(configFile);
			configFile.close();
			log.info("Success in loading Push app config file");
		} catch (Exception e) {
			log.error("Error in loading Push app config file: " + e.getMessage(), e);
		} finally {
			if (configFile != null) {
				try {
					configFile.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	public static Properties getAppconfigs() {
		return appConfigs;
	}

	public static String getEaClientUrl() {
		return appConfigs.getProperty(EA_CLIENT_URL_KEY);
	}

	public static int getStaticImagesPushInterval() {
		return Integer.parseInt(appConfigs.getProperty(PUSH_STATIC_IMAGES_INTERVAL_KEY));
	}

	public static int getRetryPushInterval() {
		return Integer.parseInt(appConfigs.getProperty(PUSH_RETRY_INTERVAL_KEY));
	}

	public static String getStaticImagesKpePath() {
		return appConfigs.getProperty(PUSH_STATIC_IMAGES_KPE_PATH_KEY);
	}

	public static String getStaticImagesEmasPath() {
		return appConfigs.getProperty(PUSH_STATIC_IMAGES_EMAS_PATH_KEY);
	}

	public static String getStaticFilesPath() {
		return appConfigs.getProperty(PUSH_STATIC_FILES_PATH_KEY);
	}

	public static String getStaticFileErpPath() {
		return appConfigs.getProperty(PUSH_STATIC_FILE_ERP_PATH_KEY);
	}

	public static String getStaticImagesKpeList() {
		return appConfigs.getProperty(PUSH_STATIC_IMAGES_KPE_LIST_KEY);
	}

	public static String getStaticImagesEmasList() {
		return appConfigs.getProperty(PUSH_STATIC_IMAGES_EMAS_LIST_KEY);
	}

	public static int getFtpThreshold() {
		return Integer.parseInt(appConfigs.getProperty(PUSH_FTP_THRESHOLD_KEY));
	}

	public static int getConnFailureThreshold() {
		return Integer.parseInt(appConfigs.getProperty(PUSH_CONN_FAILURE_THRESHOLD_KEY));
	}
}
