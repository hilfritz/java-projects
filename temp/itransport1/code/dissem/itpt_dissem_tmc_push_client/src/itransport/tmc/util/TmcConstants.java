package itransport.tmc.util;

public class TmcConstants {

	public static final String	CONFIG_FILENAME							= "./config/TmcClientPushConfig.properties";

	/*
	 * Keys to retrieved the configurations
	 */
	public static final String	USERNAME_KEY							= "TMC.CLIENT.LOGIN.USERNAME";
	public static final String	PASSWORD_KEY							= "TMC.CLIENT.LOGIN.PASSWORD";
	public static final String	CLIENT_PORT_KEY							= "TMC.CLIENT.PORT";

	public static final String	CLIENT_OUTPUT_MAIN_PATH_KEY				= "TMC.CLIENT.OUTPUT.MAIN.PATH";
	public static final String	CLIENT_OUTPUT_INCIDENT_PATH_KEY			= "TMC.CLIENT.OUTPUT.INCIDENT.PATH";
	public static final String	CLIENT_OUTPUT_TRAFFIC_SPEED_PATH_KEY	= "TMC.CLIENT.OUTPUT.TRAFFIC.SPEED.PATH";
	public static final String	CLIENT_OUTPUT_TECHNICAL_ALARM_PATH_KEY	= "TMC.CLIENT.OUTPUT.TECHNICAL.ALARM.PATH";
	public static final String	CLIENT_OUTPUT_TRAVEL_TIME_PATH_KEY		= "TMC.CLIENT.OUTPUT.TRAVEL_TIME.PATH";
	public static final String	CLIENT_OUTPUT_EA_TRAVEL_TIME_PATH_KEY	= "TMC.CLIENT.OUTPUT.EA.TRAVEL_TIME.PATH";
	public static final String	CLIENT_OUTPUT_PGS_PATH_KEY				= "TMC.CLIENT.OUTPUT.PGS.PATH";
	public static final String	CLIENT_OUTPUT_LOCATION_TABLE_PATH_KEY	= "TMC.CLIENT.OUTPUT.LOCATION.TABLE.PATH";

	public static final String	HOUSEKEEP_INCIDENT_KEY					= "TMC.CLIENT.HOUSEKEEP.INCIDENT.MAX.COUNT";
	public static final String	HOUSEKEEP_TRAFFIC_SPEED_KEY				= "TMC.CLIENT.HOUSEKEEP.TRAFFIC.SPEED.MAX.COUNT";
	public static final String	HOUSEKEEP_TECHNICAL_ALARM_KEY			= "TMC.CLIENT.HOUSEKEEP.TECHNICAL.ALARM.MAX.COUNT";
	public static final String	HOUSEKEEP_TRAVEL_TIME_KEY				= "TMC.CLIENT.HOUSEKEEP.TRAVEL_TIME.MAX.COUNT";
	public static final String	HOUSEKEEP_EA_TRAVEL_TIME_KEY			= "TMC.CLIENT.HOUSEKEEP.EA_TRAVEL_TIME.MAX.COUNT";
	public static final String	HOUSEKEEP_PGS_KEY						= "TMC.CLIENT.HOUSEKEEP.PGS.MAX.COUNT";
	public static final String	HOUSEKEEP_LOCATION_TABLE_KEY			= "TMC.CLIENT.HOUSEKEEP.LOCATION.TABLE.MAX.COUNT";

	public static final String	HTTP_VALID_TARGET						= "/tmc_push";
	public static final String	HTTP_METHOD_POST						= "POST";
	public static final String	HTTP_PARAM_TMC_TYPE						= "tmcType";
	public static final String	HTTP_RESPONSE_SUCCESS					= "Done";

	// TMC types
	public static final String	TMC_TYPE_INCIDENT						= "TMC_INCIDENT";
	public static final String	TMC_TYPE_PGS							= "TMC_PGS";
	public static final String	TMC_TYPE_TECH_ALARM						= "TMC_TECH_ALARM";
	public static final String	TMC_TYPE_TRAFFIC_SPEED					= "TMC_TRAFFIC_SPEED";
	public static final String	TMC_TYPE_TRAVEL_TIME					= "TMC_TRAVEL_TIME";
	public static final String	TMC_TYPE_TRAVEL_TIME_EA					= "TMC_TRAVEL_TIME_EA";
	public static final String	TMC_TYPE_LOCATION_TABLE					= "TMC_LOCATION_TABLE";

	// Housekeep
	public static final String	TMC_XML_FILE_EXTENSION					= ".xml";
	public static final String	TMC_ZIP_FILE_EXTENSION					= ".zip";
	public static final String	TMC_INCIDENT_XML_FILENAME_PREFIX		= "Incident_";
	public static final String	TMC_TECHNICAL_ALARM_XML_FILENAME_PREFIX	= "TechnicalAlarm_";
	public static final String	TMC_PGS_XML_FILENAME_PREFIX				= "PGS_";
	public static final String	TMC_TRAFFIC_SPEED_XML_FILENAME_PREFIX	= "TrafficSpeed_";
	public static final String	TMC_TRAVEL_TIME_XML_FILENAME_PREFIX		= "TravelTime_";
	public static final String	TMC_LOCATION_TABLE_FILENAME_PREFIX		= "TMC_LOCATION_TABLE_";
}
