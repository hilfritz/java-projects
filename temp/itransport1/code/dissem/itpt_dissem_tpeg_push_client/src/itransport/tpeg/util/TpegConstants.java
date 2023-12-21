package itransport.tpeg.util;

public class TpegConstants {

	public static final String	CONFIG_FILENAME									= "./config/TpegClientPushConfig.properties";

	/*
	 * Keys to retrieved the configurations
	 */
	public static final String	USERNAME_KEY									= "TPEG.CLIENT.LOGIN.USERNAME";
	public static final String	PASSWORD_KEY									= "TPEG.CLIENT.LOGIN.PASSWORD";
	public static final String	CLIENT_PORT_KEY									= "TPEG.CLIENT.PORT";

	public static final String	CLIENT_OUTPUT_MAIN_PATH_KEY						= "TPEG.CLIENT.OUTPUT.MAIN.PATH";
	public static final String	CLIENT_OUTPUT_INCIDENT_PATH_KEY					= "TPEG.CLIENT.OUTPUT.INCIDENT.PATH";
	public static final String	CLIENT_OUTPUT_TRAFFIC_SPEED_PATH_KEY			= "TPEG.CLIENT.OUTPUT.TRAFFIC.SPEED.PATH";
	public static final String	CLIENT_OUTPUT_TECHNICAL_ALARM_PATH_KEY			= "TPEG.CLIENT.OUTPUT.TECHNICAL.ALARM.PATH";
	public static final String	CLIENT_OUTPUT_TRAVEL_TIME_PATH_KEY				= "TPEG.CLIENT.OUTPUT.TRAVEL_TIME.PATH";
	public static final String	CLIENT_OUTPUT_EA_TRAVEL_TIME_PATH_KEY			= "TPEG.CLIENT.OUTPUT.EA_TRAVEL_TIME.PATH";
	public static final String	CLIENT_OUTPUT_ROADWORK_PATH_KEY					= "TPEG.CLIENT.OUTPUT.ROADWORK.PATH";
	public static final String	CLIENT_OUTPUT_PLANNED_ROADWORK_PATH_KEY			= "TPEG.CLIENT.OUTPUT.PLANNED_ROADWORK.PATH";

	public static final String	HOUSEKEEP_INCIDENT_KEY							= "TPEG.CLIENT.HOUSEKEEP.INCIDENT.MAX.COUNT";
	public static final String	HOUSEKEEP_TRAFFIC_SPEED_KEY						= "TPEG.CLIENT.HOUSEKEEP.TRAFFIC.SPEED.MAX.COUNT";
	public static final String	HOUSEKEEP_TECHNICAL_ALARM_KEY					= "TPEG.CLIENT.HOUSEKEEP.TECHNICAL.ALARM.MAX.COUNT";
	public static final String	HOUSEKEEP_TRAVEL_TIME_KEY						= "TPEG.CLIENT.HOUSEKEEP.TRAVEL_TIME.MAX.COUNT";
	public static final String	HOUSEKEEP_EA_TRAVEL_TIME_KEY						= "TPEG.CLIENT.HOUSEKEEP.EA_TRAVEL_TIME.MAX.COUNT";
	public static final String	HOUSEKEEP_ROADWORK_KEY							= "TPEG.CLIENT.HOUSEKEEP.ROADWORK.MAX.COUNT";
	public static final String	HOUSEKEEP_PLANNED_ROADWORK_KEY					= "TPEG.CLIENT.HOUSEKEEP.PLANNED_ROADWORK.MAX.COUNT";

	public static final String	HTTP_VALID_TARGET								= "/tpeg_push";
	public static final String	HTTP_METHOD_POST								= "POST";
	public static final String	HTTP_PARAM_TPEG_TYPE							= "tpegType";
	public static final String	HTTP_RESPONSE_SUCCESS							= "Done";

	// TPEG types
	public static final String	TPEG_TYPE_INCIDENT								= "TPEG_INCIDENT";
	public static final String	TPEG_TYPE_TECH_ALARM							= "TPEG_TECH_ALARM";
	public static final String	TPEG_TYPE_TRAFFIC_SPEED							= "TPEG_TRAFFIC_SPEED";
	public static final String	TPEG_TYPE_TRAVEL_TIME							= "TPEG_TRAVEL_TIME";
	public static final String	TPEG_TYPE_TRAVEL_TIME_EA						= "TPEG_TRAVEL_TIME_EA";
	public static final String	TPEG_TYPE_ROADWORK								= "TPEG_ROADWORK";
	public static final String	TPEG_TYPE_PLANNED_ROADWORK						= "TPEG_PLANNED_ROADWORK";

	// Housekeep
	public static final String	TPEG_XML_FILE_EXTENSION							= ".xml";
	public static final String	TPEG_INCIDENT_XML_FILENAME_PREFIX				= "Incident_";
	public static final String	TPEG_TECHNICAL_ALARM_XML_FILENAME_PREFIX		= "TechnicalAlarm_";
	public static final String	TPEG_TRAFFIC_SPEED_XML_FILENAME_PREFIX			= "TrafficSpeed_";
	public static final String	TPEG_TRAVEL_TIME_XML_FILENAME_PREFIX			= "TravelTime_";
	public static final String	TPEG_ROADWORK_XML_FILENAME_PREFIX				= "Roadwork_";
	public static final String	TPEG_PLANNED_ROADWORK_TIME_XML_FILENAME_PREFIX	= "PlannedRoadwork_";
}
