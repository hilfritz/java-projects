package itransportEA.oim.intf.ea.util;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 0.1
 */

public final class Constant {

	public final static String LOG_DOMAIN_NAME = "INTFEA";

	public final static String INITIAL_REFERENCE = "NameService";

	// return result : 0 for success
	public final static short SUCCESS = 0;
	// Internal reply result 0 or 1
	public final static short FAILURE = -1; //

	// external reply result
	public final static short FAILURE_SYSTEM = 4;

	// START TIME
	public static final long EQUIP_STATUS_START_TIME = System.currentTimeMillis() + 60 * 1000L;

	// Shutdown status for EA

	public static final short SHUTDOWN_STATUS = 1;

	// System ID
	public final static String SYSTEM_ID_EA = "EA";
	public final static String SYSTEM_ID_PGS = "PGS";
	public final static String SYSTEM_ID_RCS = "RCS";

	// Equipment Type
	public final static String EQUIPMENT_TYPE_VMS = "VMS";

	// PeriodTask key
	public final static int PING_EA_PERIOD_TASK = 1;
	public final static int PING_OIE_PERIOD_TASK = 2;
	public final static int NAMING_SERVICE_PERIOD_TASK = 3;
	public final static int EA_STATUS_POLL_PERIOD_TASK = 4;
	public final static int EA_TRAVEL_TIME_UPDATE_TASK = 5;

	// return value for IR_FAILURE
	public final static short IR_FAILURE = -1;

	// milliseconds
	public final static long SECOND_MILLISECONDS = 1000L;
	public final static long MINUTE_MILLISECONDS = 60 * SECOND_MILLISECONDS;

	// get past data action
	public final static int PAST_TRAFFIC_MEASURE = 1;
	public final static int PAST_TRAVEL_TIME = 2;
	public final static int PAST_EQUIP_STATUS = 3;
	public final static int PAST_TECH_ALARM = 4;

	// orb class associated values
	public final static String ORB_INIT_REF = "ORBInitRef";

	// Traffic measure data default value
	public final static short TRAFFICDATA_SPEED = 999; // 999 if no data
	public final static short TRAFFICDATA_OCCUPANCY = 9999; // 9999 if no data
	public final static short TRAFFICDATA_VOLUME_TOTAL = 29999; // 29999 if no
																// data
	public final static short TRAFFICDATA_COUNT_CLASS1 = 29999; // 29999 if no
																// data
	public final static short TRAFFICDATA_COUNT_CLASS2 = 29999; // 29999 if no
																// data
	public final static short TRAFFICDATA_COUNT_CLASS3 = 29999; // 29999 if no
																// data
	public final static short TRAFFICDATA_COUNT_CLASS4 = 29999; // 29999 if no
																// data
	public final static short TRAFFICDATA_COUNT_CLASS5 = 29999; // 29999 if no
																// data
	public final static short TRAFFICDATA_NO_HEADWAY = 999; // 999 if no data
	public final static short TRAFFICDATA_LANEID = -99; // -99:carriageway, 1:
														// right 2:middle 3:left

	// Max Connection Pool Size
	public final static int MAX_DB_CONN_POOL_SIZE = 20;

	public static String getErrorDescription(int errorCode) {
		String s = "";
		switch (errorCode) {
		case -1:
			s = "parameter is of invalid data type or format";
			break;

		case -2:
			s = "parameter is outside valid range";
			break;

		case -3:
			s = "function call is not valid in the current context";
			break;

		case -4:
			s = "system failure is encountered during processing";
			break;

		case -5:
			s = "invalid reference number (e.g. equipment ID)";
			break;
		case -6:
			s = "specified graphic/pictogram ID not found in LC";
			break;
		case -7:
			s = "invalid command parameters";
			break;
		case -8:
			s = "unknown command code";
			break;
		case -9:
			s = "check sum error";
			break;
		case -99:
			s = "others";
			break;

		}

		return s;
	}

}
