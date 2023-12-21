package umh.motion.constants;

public class Constants {
	public static final String DATE_TYPE = "DATE";
	public static final String DOUBLE_TYPE = "DOUBLE";
	public static final String STRING_TYPE = "STRING";

	public static final String DB_SCHEMA = "MAXIMO";
	public static final String DB_INTF_SCHEMA = "UMHINTERFACE";

	public static final String WORKORDER_TABLE = "workorder";
	public static final String EQUIPMENT_TABLE = "equipment";
	public static final String WOASSIGNMENTQUEUE_TABLE = "woassignmntqueue";
	public static final String SERVICECONTRACT_TABLE = "servicecontract";
	public static final String LOCATIONS_TABLE = "locations";
	public static final String WOPRIORITY_TABLE = "workpriority";
	public static final String LABOR_TABLE = "labor";
	public static final String DYNALIST_TABLE = "dyna_list";
	public static final String COMPANIES_TABLE = "companies";
	public static final String USER_TABLE = "user";
	public static final String FAILURECLASS_TABLE = "failureclass";
	public static final String MOTION_WORKORDER_REQ_TABLE = "motion_workorder_req";
	public static final String MOTION_AUTOKEY_TABLE = "motion_autokey";

	public static final int DEFAULT_WONUM_SEED = 10000000;

	public static final String EMAS_SITEID = "EMAS";
	public static final String EMASARTERIAL_SITEID = "EA";
	public static final String WOODSVILLE_SITEID = "WVT";
	public static final String TRAFFICLIGHT_SITEID = "TLS";

	public static final String MOTION_TABLE = "_motion_temp";

	public static final String CORRECTIVE_MAINTENANCE = "CM";
	public static final String PREVENTIVE_MAINTENANCE = "PM";

	public static final String getXMLFilename(final String tableName) {
		return tableName + ".xml";
	}
};
