package itransport.tpeg.utils;

public class TpegConstants {

	// This stores the location of the config file
	public static final String	CONFIG_FILE_URL								= "/usr/local/itransport/data/TPEGPushConfig.properties";
	// public static final String CONFIG_FILE_URL =
	// "C:/workspaces/lta.rp147.new/itpt_dissem_tpeg_push_server/data/TPEGPushConfig.properties";

	// DB configs
	public static final String	DB_HOSTNAME									= "ITRANSPORT.TPEG.DB.HOSTNAME";
	public static final String	DB_PORT										= "ITRANSPORT.TPEG.DB.PORT";
	public static final String	DB_SCHEMA									= "ITRANSPORT.TPEG.DB.SCHEMA";
	public static final String	DB_USERNAME									= "ITRANSPORT.TPEG.DB.USERNAME";
	public static final String	DB_PASSWORD									= "ITRANSPORT.TPEG.DB.PASSWORD";

	// DB connection string configs
	public static final String	DB_CONNECTION_STRING_HOSTNAME				= "HOSTNAME";
	public static final String	DB_CONNECTION_STRING_PORT					= "PORT";
	public static final String	DB_CONNECTION_STRING_SCHEMA					= "SCHEMA";
	public static final String	DB_CONNECTION_STRING_USERNAME				= "USERNAME";
	public static final String	DB_CONNECTION_STRING_PASSWORD				= "PASSWORD";

	// Mysql DB connection pool configs
	public static final String	DB_POOL_NAME								= "ITRANSPORT.TPEG.DB.POOL.NAME";
	public static final String	DB_POOL_MAX_CONN							= "ITRANSPORT.TPEG.DB.POOL.MAX.CONN";

	// Application configs
	public static final int		XML_MEMORY_BUFFER_INITIAL_SIZE				= 5242880;
	public static final String	CLIENT_URL									= "ITRANSPORT.TPEG.CLIENT.URL";
	public static final String	PUSH_RETRY_INTERVAL							= "ITRANSPORT.TPEG.PUSH.RETRY.INTERVAL";
	public static final String	PUSH_CONNECTION_FAILURE_THRESHOLD			= "ITRANSPORT.TPEG.PUSH.CONNECTION.FAILURE.THRESHOLD";

	public static final String	HOUSEKEEP_DAYS								= "ITRANSPORT.TPEG.XML.HOUSEKEEP.DAYS";

	public static final String	TPEG_HEAVY_TRAFFIC_EWAY_THRESHOLD			= "ITRANSPORT.TPEG.HEAVY.TRAFFIC.EWAY.THRESHOLD";
	public static final String	TPEG_HEAVY_TRAFFIC_ARTERIAL_THRESHOLD		= "ITRANSPORT.TPEG.HEAVY.TRAFFIC.ARTERIAL.THRESHOLD";

	// Generated TPEG message filenames
	public static final String	TPEG_XML_FILE_EXTENSION						= ".xml";
	public static final String	TPEG_TMP_FILE_EXTENSION						= ".tmp";
	public static final String	TPEG_INCIDENT_XML_FILENAME_PREFIX			= "Incident_";
	public static final String	TPEG_TECHNICAL_ALARM_XML_FILENAME_PREFIX	= "TechnicalAlarm_";
	public static final String	TPEG_TRAFFIC_SPEED_XML_FILENAME_PREFIX		= "TrafficSpeed_";
	public static final String	TPEG_TRAVEL_TIME_XML_FILENAME_PREFIX		= "TravelTime_";
	public static final String	TPEG_ROADWORK_XML_FILENAME_PREFIX			= "Roadwork_";
	public static final String	TPEG_PLANNED_ROADWORK_XML_FILENAME_PREFIX	= "PlannedRoadwork_";

	// Output XML files main folder
	public static final String	TPEG_XML_LOCATION							= "ITRANSPORT.TPEG.XML.LOCATION";

	// Sub folder of each traffic type
	public static final String	TPEG_XML_INCIDENT_FOLDER					= "ITRANSPORT.TPEG.XML.INCIDENT.FOLDER";
	public static final String	TPEG_XML_TRAFFIC_SPEED_FOLDER				= "ITRANSPORT.TPEG.XML.TRAFFIC.SPEED.FOLDER";
	public static final String	TPEG_XML_TECHNICAL_ALARM_FOLDER				= "ITRANSPORT.TPEG.XML.TECHNICAL.ALARM.FOLDER";
	public static final String	TPEG_XML_TRAVEL_TIME_FOLDER					= "ITRANSPORT.TPEG.XML.TRAVEL.TIME.FOLDER";
	public static final String	TPEG_XML_EA_TRAVEL_TIME_FOLDER				= "ITRANSPORT.TPEG.XML.EA.TRAVEL.TIME.FOLDER";
	public static final String	TPEG_XML_ROADWORK_FOLDER					= "ITRANSPORT.TPEG.XML.ROADWORK.FOLDER";
	public static final String	TPEG_XML_PLANNED_ROADWORK_FOLDER			= "ITRANSPORT.TPEG.XML.PLANNED.ROADWORK.FOLDER";

	// TPEg types
	public static final String	TPEG_TYPE_INCIDENT							= "TPEG_INCIDENT";
	public static final String	TPEG_TYPE_TECH_ALARM						= "TPEG_TECH_ALARM";
	public static final String	TPEG_TYPE_TRAFFIC_SPEED						= "TPEG_TRAFFIC_SPEED";
	public static final String	TPEG_TYPE_TRAVEL_TIME						= "TPEG_TRAVEL_TIME";
	public static final String	TPEG_TYPE_TRAVEL_TIME_EA					= "TPEG_TRAVEL_TIME_EA";
	public static final String	TPEG_TYPE_ROADWORK							= "TPEG_ROADWORK";
	public static final String	TPEG_TYPE_PLANNED_ROADWORK					= "TPEG_PLANNED_ROADWORK";

	// TPEG Tags
	public static final String	TPEG_TAG_HEADER								= "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n";
	public static final String	TPEG_TAG_DOCTYPE							= "<!DOCTYPE tpeg_document PUBLIC \"-//LTA/tpegML/EN\" \"tpegML.dtd\">\n";
	public static final String	TPEG_TAG_TPEG_DOCUMENT						= "tpeg_document";
	public static final String	TPEG_TAG_TPEG_MESSAGE						= "tpeg_message";
	public static final String	TPEG_TAG_FACILITIES_PERFORMANCE				= "facilities_performance";
	public static final String	TPEG_TAG_TRAFFIC_CONTROL					= "traffic_control";
	public static final String	TPEG_TAG_ROAD_TRAFFIC_MESSAGE				= "road_traffic_message";
	public static final String	TPEG_TAG_LOCATION_CONTAINER					= "location_container";
	public static final String	TPEG_TAG_LOCATION_COORDINATES				= "location_coordinates";
	public static final String	TPEG_TAG_MODE_TYPE_LIST						= "mode_type_list";
	public static final String	TPEG_TAG_MODE_OF_TRANSPORT					= "mode_of_transport";
	public static final String	TPEG_TAG_WGS84								= "WGS84";
	public static final String	TPEG_TAG_LOCATION_DESCRIPTOR				= "location_descriptor";
	public static final String	TPEG_TAG_ORIGINATOR							= "originator";
	public static final String	TPEG_TAG_SUMMARY							= "summary";
	public static final String	TPEG_TAG_NETWORK_CONDITIONS					= "network_conditions";
	public static final String	TPEG_TAG_ROADWORKS							= "roadworks";
	public static final String	TPEG_TAG_CONDITION_STATUS					= "condition_status";
	public static final String	TPEG_TAG_NETWORK_PERFORMANCE				= "network_performance";
	public static final String	TPEG_TAG_PERFORMANCE						= "performance";
	public static final String	TPEG_TAG_SPEED								= "speed";
	public static final String	TPEG_TAG_TRAVEL_TIME						= "travel_time";
	public static final String	TPEG_TAG_ACCIDENTS							= "accidents";
	public static final String	TPEG_TAG_POSITION							= "position";
	public static final String	TPEG_TAG_VEHICLES							= "vehicles";
	public static final String	TPEG_TAG_VEHICLE_PROBLEM					= "vehicle_problem";
	public static final String	TPEG_TAG_VEHICLE_INFO						= "vehicle_info";
	public static final String	TPEG_TAG_RESTRICTION						= "restriction";
	public static final String	TPEG_TAG_OBSTRUCTIONS						= "obstructions";
	public static final String	TPEG_TAG_OBJECT								= "object";
	public static final String	TPEG_TAG_OBJECT_PROBLEM						= "object_problem";
	public static final String	TPEG_TAG_ROAD_CONDITIONS					= "road_conditions";
	public static final String	TPEG_TAG_SURFACE							= "surface";
	public static final String	TPEG_TAG_VISIBILITY							= "visibility";
	public static final String	TPEG_TAG_OBSCURITY							= "obscurity";
	public static final String	TPEG_TAG_WEATHER							= "weather";
	public static final String	TPEG_TAG_WIND								= "wind";
	public static final String	TPEG_TAG_DIRECTION							= "direction";

	// TPEG ATTRIBUTE
	public static final String	TPEG_ATTRIBUTE_GENERATION_TIME				= "generation_time";
	public static final String	TPEG_ATTRIBUTE_TRAFFIC_CONTROL_TYPE			= "traffic_control_type";
	public static final String	TPEG_ATTRIBUTE_TRAFFIC_CONTROL_STATUS		= "traffic_control_status";
	public static final String	TPEG_ATTRIBUTE_MESSAGE_ID					= "message_id";
	public static final String	TPEG_ATTRIBUTE_MESSAGE_GENERATION_TIME		= "message_generation_time";
	public static final String	TPEG_ATTRIBUTE_VERSION_NUMBER				= "version_number";
	public static final String	TPEG_ATTRIBUTE_START_TIME					= "start_time";
	public static final String	TPEG_ATTRIBUTE_STOP_TIME					= "stop_time";
	public static final String	TPEG_ATTRIBUTE_SEVERITY_FACTOR				= "severity_factor";
	public static final String	TPEG_ATTRIBUTE_LANGUAGE						= "language";
	public static final String	TPEG_ATTRIBUTE_LOCATION_TYPE				= "location_type";
	public static final String	TPEG_ATTRIBUTE_MODE_OF_TRANSPORT			= "mode_of_transport";
	public static final String	TPEG_ATTRIBUTE_LATITUDE						= "latitude";
	public static final String	TPEG_ATTRIBUTE_LONGITUDE					= "longitude";
	public static final String	TPEG_ATTRIBUTE_DESCRIPTOR_TYPE				= "descriptor_type";
	public static final String	TPEG_ATTRIBUTE_DESCRIPTOR					= "descriptor";
	public static final String	TPEG_ATTRIBUTE_XML_LANGUAGE					= "xml:lang";
	public static final String	TPEG_ATTRIBUTE_COUNTRY						= "country";
	public static final String	TPEG_ATTRIBUTE_ORIGINATOR_NAME				= "originator_name";
	public static final String	TPEG_ATTRIBUTE_ROADWORKS					= "roadworks";
	public static final String	TPEG_ATTRIBUTE_CONDITION_STATUS				= "condition_status";
	public static final String	TPEG_ATTRIBUTE_NETWORK_PERFORMANCE			= "network_performance";
	public static final String	TPEG_ATTRIBUTE_METRES_PER_SECOND			= "metres_per_second";
	public static final String	TPEG_ATTRIBUTE_MINUTES						= "minutes";
	public static final String	TPEG_ATTRIBUTE_POSITION						= "position";
	public static final String	TPEG_ATTRIBUTE_NUMBER_OF					= "number_of";
	public static final String	TPEG_ATTRIBUTE_VEHICLE_PROBLEM				= "vehicle_problem";
	public static final String	TPEG_ATTRIBUTE_VEHICLE_TYPE					= "vehicle_type";
	public static final String	TPEG_ATTRIBUTE_RESTRICTION					= "restriction";
	public static final String	TPEG_ATTRIBUTE_OBJECT_PROBLEM				= "object_problem";
	public static final String	TPEG_ATTRIBUTE_SURFACE_CONDITION			= "surface_condtition";
	public static final String	TPEG_ATTRIBUTE_GENERAL_MAGNITUDE			= "general_magnitude";
	public static final String	TPEG_ATTRIBUTE_OBSCURITY_PROBLEM			= "obscurity_problem";
	public static final String	TPEG_ATTRIBUTE_VISIBILITY_DISTANCE			= "visibility_distance";
	public static final String	TPEG_ATTRIBUTE_WIND_SPEED					= "wind_speed";
	public static final String	TPEG_ATTRIBUTE_WIND_PROBLEM					= "wind_problem";
	public static final String	TPEG_ATTRIBUTE_DIRECTION_TYPE				= "direction_type";

	// TPEG Message ID
	public static final int		TPEG_MESSAGE_ID_LENGTH_AFTER_PREFIX			= 9;
	public static final String	TPEG_MESSAGE_ID_INCIDENT_PREFIX				= "1";
	public static final String	TPEG_MESSAGE_ID_NON_INCIDENT_PREFIX			= "2";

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

	// Technical Alarm Type
	public static final int		TECHNICAL_ALARM_TYPE_BLACKOUT				= 2;
	public static final int		TECHNICAL_ALARM_TYPE_FLASHING_YELLOW		= 13;
	
	//Web Server Configuration Keys
	public static final String	TPEG_WEB_SERVER_IP							= "ITRANSPORT.TPEG.WEBSERVER.IP";
	public static final String	TPEG_WEB_SERVER_PORT						= "ITRANSPORT.TPEG.WEBSERVER.PORT";

	//TMC Push Mode configuration
	public static final String  PUSH_MODE									= "ITRANSPORT.TPEG.PUSHMODE";
}
