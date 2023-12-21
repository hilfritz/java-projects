package itransport.twitter.utils;

import itransport.twitter.dataobject.ExclusionTime;
import itransport.twitter.dataobject.IrSubType;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Properties;

import org.apache.log4j.Logger;

public class TwitterConfigs {
	private static final Logger							log					= Logger.getLogger(TwitterConfigs.class);
	private static final Properties						appConfigs			= new Properties();

	// Mapping of Incident Types/SubTypes mapping allowed to convert to Tweets
	private static final HashMap<Integer, IrSubType>	allowedIrTypes		= new HashMap<Integer, IrSubType>();

	// Exclusion Start/End Time
	private static final ExclusionTime					exclusionStartTime	= new ExclusionTime();
	private static final ExclusionTime					exclusionEndTime	= new ExclusionTime();

	public static void init(String url) throws Exception {
		InputStream configFile = null;
		try {
			configFile = new FileInputStream(url);
			appConfigs.load(configFile);

			populateAllowedIrTypes();
			populateExclusionStartEndTime();

			log.info("Twitter Service application config loaded successfully.");
			log.info("Loaded configs: " + appConfigs);
		} catch (Exception e) {
			log.error("Error in loading app config file(" + url + "): ", e);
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
	 * Populate the allowed IR Type and Sub Type.<br>
	 * Format of configs:
	 * IR_TYPE=IR_SUB_TYPE,IR_SUB_TYPE;IR_TYPE=IR_SUB_TYPE,IR_SUB_TYPE
	 */
	private static void populateAllowedIrTypes() {
		String[] irTypeSets = appConfigs.getProperty(TwitterConstants.ALLOWED_IR_TYPE_SUBTYPE_KEY).split(";");

		// Process the IR Types
		for (String irTypeSet : irTypeSets) {
			String[] temp = irTypeSet.split("=");

			int irType = Integer.parseInt(temp[0]);
			String[] irSubTypeSets = temp[1].split(",");

			// Process the IR Sub Types
			IrSubType irSubTypes = new IrSubType();
			for (String subType : irSubTypeSets) {
				irSubTypes.addSubType(Integer.parseInt(subType));
			}

			allowedIrTypes.put(irType, irSubTypes);
		}
	}

	/**
	 * Populate the exclusion Start/End Time
	 */
	private static void populateExclusionStartEndTime() {
		String startTimeString = appConfigs.getProperty(TwitterConstants.EXCLUSION_START_TIME_KEY);
		String endTimeString = appConfigs.getProperty(TwitterConstants.EXCLUSION_END_TIME_KEY);

		if (startTimeString != null && startTimeString.length() > 0 && endTimeString != null
			&& endTimeString.length() > 0) {

			log.info("Exclusion Start Time: " + startTimeString);
			exclusionStartTime.setHour(Integer.parseInt(startTimeString.split(":")[0]));
			exclusionStartTime.setMinutes(Integer.parseInt(startTimeString.split(":")[1]));

			log.info("Exclusion End Time: " + endTimeString);
			exclusionEndTime.setHour(Integer.parseInt(endTimeString.split(":")[0]));
			exclusionEndTime.setMinutes(Integer.parseInt(endTimeString.split(":")[1]));
		} else {
			log.info("No Exclusion Time configured");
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

	public static String getTwitter4JURL() {
		return appConfigs.getProperty(TwitterConstants.TWITTER4J_PROP_KEY);
	}

	public static int getListeningPort() {
		return extractInt(appConfigs.getProperty(TwitterConstants.LISTENING_PORT_KEY), 8888);
	}

	public static String getListeningIncomingIp() {
		return appConfigs.getProperty(TwitterConstants.LISTENING_INCOMING_IP_KEY);
	}

	public static String getTinyUrl() {
		return appConfigs.getProperty(TwitterConstants.TINY_URL_KEY);
	}

	public static String getTinyUrlPrefix() {
		return appConfigs.getProperty(TwitterConstants.TINY_URL_PREFIX_KEY);
	}

	public static ExclusionTime getExclusionStartTime() {
		return exclusionStartTime;
	}

	public static ExclusionTime getExclusionEndTime() {
		return exclusionEndTime;
	}

	/**
	 * Check if the IR Type/Sub Type is allowed to convert to Tweets
	 * 
	 * @param irType
	 * @param irSubType
	 * @return
	 */
	public static boolean isAllowedIrTypeSubType(int irType, int irSubType) {

		// Try to get the IR Type
		IrSubType irSubTypes = allowedIrTypes.get(irType);
		if (irSubTypes != null) {
			// Try to get the IR Sub Type
			return irSubTypes.contains(irSubType);
		} else {
			return false;
		}
	}

	public static String[] getTwitterAccountNames() {
		String names = appConfigs.getProperty(TwitterConstants.ACCOUNT_NAME_KEY);
		
		if(names==null){
			// if not found...
			return null;
		}
		
		return names.split(TwitterConstants.ACCOUNT_NAME_SEPARATOR);
	}
	
	public static String getTwitterSendingRate() {
		String names = appConfigs.getProperty(TwitterConstants.TWEETS_SENDING_RATE);
		
		if(names==null){
			// if not found...
			return null;
		}
		
		return names;
	}
	
	public static String getTwitterBufferLifeTime() {
		String names = appConfigs.getProperty(TwitterConstants.TWEETS_LIFE_TIME_IN_BUFFER);
		
		if(names==null){
			// if not found...
			return null;
		}
		
		return names;
	}

	public static String getTwitter4JURL(String name) {
		return appConfigs.getProperty(TwitterConstants.NAME_TWITTER4J_PROP_KEY + TwitterConstants.FULL_STOP_CHAR + name);
	}

	public static Boolean getTwitterEnableFlag(String name) {
		String enableConfig = appConfigs.getProperty(TwitterConstants.NAME_TWITTER4J_ENABLE + TwitterConstants.FULL_STOP_CHAR + name);
		if(enableConfig==null){
			// If not configured, consider not enable...
			return false;
		}
		return enableConfig.equalsIgnoreCase("Y") || enableConfig.equalsIgnoreCase("YES") || enableConfig.startsWith("Y") || enableConfig.startsWith("y");
	}
}
