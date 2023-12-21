package itransport.tmc.utils;

public class TmcConstants {

	// This stores the location of the config file
	public static final String	CONFIG_FILE_URL								= "/usr/local/itransport/data/TMCPushConfig.properties";
	// public static final String CONFIG_FILE_URL =
	// "C:/workspaces/lta.rp147.new/itpt_dissem_tmc_push_server/data/TMCPushConfig.properties";

	// DB configs
	public static final String	DB_HOSTNAME									= "ITRANSPORT.TMC.DB.HOSTNAME";
	public static final String	DB_PORT										= "ITRANSPORT.TMC.DB.PORT";
	public static final String	DB_SCHEMA									= "ITRANSPORT.TMC.DB.SCHEMA";
	public static final String	DB_USERNAME									= "ITRANSPORT.TMC.DB.USERNAME";
	public static final String	DB_PASSWORD									= "ITRANSPORT.TMC.DB.PASSWORD";

	// DB connection string configs
	public static final String	DB_CONNECTION_STRING_HOSTNAME				= "HOSTNAME";
	public static final String	DB_CONNECTION_STRING_PORT					= "PORT";
	public static final String	DB_CONNECTION_STRING_SCHEMA					= "SCHEMA";
	public static final String	DB_CONNECTION_STRING_USERNAME				= "USERNAME";
	public static final String	DB_CONNECTION_STRING_PASSWORD				= "PASSWORD";

	// Mysql DB connection pool configs
	public static final String	DB_POOL_NAME								= "ITRANSPORT.TMC.DB.POOL.NAME";
	public static final String	DB_POOL_MAX_CONN							= "ITRANSPORT.TMC.DB.POOL.MAX.CONN";

	// Application configs
	public static final int		XML_MEMORY_BUFFER_INITIAL_SIZE				= 5242880;

	public static final String	CLIENT_URL									= "ITRANSPORT.TMC.CLIENT.URL";
	public static final String	PUSH_RETRY_INTERVAL							= "ITRANSPORT.TMC.PUSH.RETRY.INTERVAL";
	public static final String	PUSH_CONNECTION_FAILURE_THRESHOLD			= "ITRANSPORT.TMC.PUSH.CONNECTION.FAILURE.THRESHOLD";

	public static final String	HOUSEKEEP_DAYS								= "ITRANSPORT.TMC.XML.HOUSEKEEP.DAYS";

	public static final String	TMC_HEAVY_TRAFFIC_EWAY_THRESHOLD			= "ITRANSPORT.TMC.HEAVY.TRAFFIC.EWAY.THRESHOLD";
	public static final String	TMC_HEAVY_TRAFFIC_ARTERIAL_THRESHOLD		= "ITRANSPORT.TMC.HEAVY.TRAFFIC.ARTERIAL.THRESHOLD";

	// Generated TMC message filenames
	public static final String	TMC_XML_FILE_EXTENSION						= ".xml";
	public static final String	TMC_TMP_FILE_EXTENSION						= ".tmp";
	public static final String	TMC_INCIDENT_XML_FILENAME_PREFIX			= "Incident_";
	public static final String	TMC_TECHNICAL_ALARM_XML_FILENAME_PREFIX		= "TechnicalAlarm_";
	public static final String	TMC_PGS_XML_FILENAME_PREFIX					= "PGS_";
	public static final String	TMC_TRAFFIC_SPEED_XML_FILENAME_PREFIX		= "TrafficSpeed_";
	public static final String	TMC_TRAVEL_TIME_XML_FILENAME_PREFIX			= "TravelTime_";

	// TMC Location Table Zip File
	public static final String	TMC_LOCATION_TABLE_FILE_EXTENSION			= ".zip";
	public static final String	TMC_LOCATION_TABLE_FILENAME_PREFIX			= "TMC_LOCATION_TABLE_";

	// Output XML files main folder
	public static final String	TMC_XML_LOCATION							= "ITRANSPORT.TMC.XML.LOCATION";

	// Sub folder of each traffic type
	public static final String	TMC_XML_INCIDENT_FOLDER						= "ITRANSPORT.TMC.XML.INCIDENT.FOLDER";
	public static final String	TMC_XML_PGS_FOLDER							= "ITRANSPORT.TMC.XML.PGS.FOLDER";
	public static final String	TMC_XML_TRAFFIC_SPEED_FOLDER				= "ITRANSPORT.TMC.XML.TRAFFIC.SPEED.FOLDER";
	public static final String	TMC_XML_TECHNICAL_ALARM_FOLDER				= "ITRANSPORT.TMC.XML.TECHNICAL.ALARM.FOLDER";
	public static final String	TMC_XML_TRAVEL_TIME_FOLDER					= "ITRANSPORT.TMC.XML.TRAVEL.TIME.FOLDER";
	public static final String	TMC_XML_EA_TRAVEL_TIME_FOLDER				= "ITRANSPORT.TMC.XML.EA.TRAVEL.TIME.FOLDER";

	// Sub folder to store TMC Location Table Zip File
	public static final String	TMC_LOCATION_TABLE_FOLDER					= "ITRANSPORT.TMC.LOCATION.TABLE.FOLDER";

	// TMC types
	public static final String	TMC_TYPE_INCIDENT							= "TMC_INCIDENT";
	public static final String	TMC_TYPE_PGS								= "TMC_PGS";
	public static final String	TMC_TYPE_TECH_ALARM							= "TMC_TECH_ALARM";
	public static final String	TMC_TYPE_TRAFFIC_SPEED						= "TMC_TRAFFIC_SPEED";
	public static final String	TMC_TYPE_TRAVEL_TIME						= "TMC_TRAVEL_TIME";
	public static final String 	TMC_TYPE_TRAVEL_TIME_EA						= "TMC_TRAVEL_TIME_EA";
	public static final String	TMC_TYPE_LOCATION_TABLE						= "TMC_LOCATION_TABLE";

	// TMC Tags
	public static final String	TMC_TAG_HEADER								= "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n";
	public static final String	TMC_TAG_TMC_MESSAGE							= "TMCMessage";
	public static final String	TMC_TAG_PROVIDER							= "Provider";
	public static final String	TMC_TAG_TIMESTAMP							= "TimeStamp";
	public static final String	TMC_TAG_VERSION								= "Version";
	public static final String	TMC_TAG_EVENT_MESSAGE						= "EventMessage";
	public static final String	TMC_TAG_MESSAGE_ID							= "MessageID";
	public static final String	TMC_TAG_DURATION							= "Duration";
	public static final String	TMC_TAG_ALERT_C								= "AlertC";
	public static final String	TMC_TAG_SEQ_ID								= "SeqID";
	public static final String	TMC_TAG_UPDATE_CLASS_ID						= "UpdateClassID";
	public static final String	TMC_TAG_LOCATION_CODE						= "LocationCode";
	public static final String	TMC_TAG_EVENT_CODE							= "EventCode";
	public static final String	TMC_TAG_DIRECTION							= "Direction";
	public static final String	TMC_TAG_EXTENT								= "Extent";
	public static final String	TMC_TAG_QUANTIFIER							= "Quantifier";

	// TMC Cancellation Event Code
	public static final String	TMC_CANCEL_EVENT_CODE_TECH_ALARM			= "1837";
	public static final String	TMC_CANCEL_EVENT_CODE_PGS					= "2038";
	public static final String	TMC_CANCEL_EVENT_CODE_LANE_BLOCKAGE			= "625";

	// TMC Event Code
	public static final String	TMC_EVENT_CODE_TECH_ALARM					= "1804";
	public static final String	TMC_EVENT_CODE_TRAFFIC_SPEED				= "122";
	public static final String	TMC_EVENT_CODE_PGS_FULL						= "1918";
	public static final String	TMC_EVENT_CODE_PGS_PERCENT_FULL				= "1903";
	public static final String	TMC_EVENT_CODE_TRAVEL_TIME					= "1696";

	// TMC Update Class ID
	public static final String	TMC_UPDATE_CLASS_ID_TECH_ALARM				= "25";
	public static final String	TMC_UPDATE_CLASS_ID_TRAFFIC_SPEED			= "1";
	public static final String	TMC_UPDATE_CLASS_ID_TRAVEL_TIME				= "22";
	public static final String	TMC_UPDATE_CLASS_ID_PGS						= "28";

	// TMC Message ID
	public static final int		TMC_MESSAGE_ID_LENGTH_AFTER_PREFIX			= 9;
	public static final String	TMC_MESSAGE_ID_INCIDENT_PREFIX				= "1";
	public static final String	TMC_MESSAGE_ID_TECH_ALARM_PREFIX			= "2";
	public static final String	TMC_MESSAGE_ID_PGS_PREFIX					= "3";
	public static final String	TMC_MESSAGE_ID_TRAFFIC_SPEED_PREFIX			= "4";
	public static final String	TMC_MESSAGE_ID_TRAVEL_TIME_PREFIX			= "5";

	// Travel Time Type
	public static final int		TRAVEL_TIME_TYPE							= 1;
	public static final int		EA_TRAVEL_TIME_TYPE							= 2;

	// IR Types
	public static final int		IR_TYPE_ACCIDENT							= 0;
	public static final int		IR_TYPE_ROADWORK							= 1;
	public static final int		IR_TYPE_VEHICLE_BREAKDOWN					= 3;
	public static final int		IR_TYPE_WEATHER								= 4;
	public static final int		IR_TYPE_OBSTACLE							= 5;
	public static final int		IR_TYPE_ROADBLOCK							= 7;
	public static final int		IR_TYPE_HEAVY_TRAFFIC						= 8;
	public static final int		IR_TYPE_UNATTENDED_VEHICLE					= 14;
	public static final int		IR_TYPE_FIRE								= 15;
	public static final int		IR_TYPE_REVERSE_FLOW						= 17;

	// IR Loc Type
	public static final int		IR_LOC_TYPE_EWAY							= 0;
	public static final int		IR_LOC_TYPE_ARTERIAL						= 2;
	public static final int		IR_LOC_TYPE_EA								= 3;

	// IR Lane Blockage
	public static final char	IR_LANE_NOT_IN_USE							= '9';
	public static final char	IR_LANE_NORMAL								= '1';
	public static final String	TMC_EVENT_CODE_ROAD_SHOULDER_LANE_BLOCKED	= "510";
	public static final String	TMC_EVENT_CODE_TURNING_LANE_BLOCKED			= "643";
	public static final String	TMC_EVENT_CODE_LANES_BLOCKED				= "520";
	public static final String	TMC_EVENT_CODE_LEFT_LANES_BLOCKED			= "509";
	public static final String	TMC_EVENT_CODE_RIGHT_LANES_BLOCKED			= "507";
	public static final String	TMC_EVENT_CODE_CENTRE_LANES_BLOCKED			= "508";

	// TMC IR Update Class ID
	public static final String	TMC_UPDATE_CLASS_ID_IR_LANE_BLOCKAGE		= "5";

	// TMC IR Event Code
	public static final String	TMC_EVENT_CODE_IR_TYPE_0_SUBTYPE_0			= "203";
	public static final String	TMC_EVENT_CODE_IR_TYPE_0_SUBTYPE_1			= "342";
	public static final String	TMC_EVENT_CODE_IR_TYPE_0_SUBTYPE_2			= "337";
	public static final String	TMC_EVENT_CODE_IR_TYPE_0_SUBTYPE_3			= "11";
	public static final String	TMC_EVENT_CODE_IR_TYPE_0_SUBTYPE_7			= "201";
	public static final String	TMC_EVENT_CODE_IR_TYPE_0_SUBTYPE_8			= "202";

	// Technical Alarm HashMap Keys
	public static final String	CANCELED_NODE_IDS							= "CANCELED_NODE_IDS";
	public static final String	SENT_NODE_IDS								= "SENT_NODE_IDS";
	
	//Web Server Configuration Keys
	/**
	 * @author Wang Da
	 */
	public static final String	TMC_WEB_SERVER_IP							= "ITRANSPORT.TMC.WEBSERVER.IP";
	public static final String	TMC_WEB_SERVER_PORT							= "ITRANSPORT.TMC.WEBSERVER.PORT";
	
	//TMC Push Mode configuration
	public static final String 	PUSH_MODE									= "ITRANSPORT.TMC.PUSHMODE";
}
