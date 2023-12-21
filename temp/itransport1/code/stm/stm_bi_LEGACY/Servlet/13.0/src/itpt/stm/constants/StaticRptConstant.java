package itpt.stm.constants;

public class StaticRptConstant 
{
	/**
	 * The key used to register and retrieve the cron4j scheduler within the
	 * current servlet context.
	 */
	public static String SCHEDULER = "cron4j.scheduler";
	
	/**
	 * List of report type
	 */
	public static String EMAS_REPORT_TYPE = "EM";
	public static String EA_REPORT_TYPE = "EA";
	public static String GLIDE_REPORT_TYPE = "GL";
	public static String RAWDATA_REPORT_TYPE = "RW";
	public static String TRANSPORT_PLANNING_REPORT_TYPE = "TP";
	public static String TRAFFIC_MANAGEMENT_REPORT_TYPE = "TM";
	public static String TRAFFIC_MANAGEMENT_EA_REPORT_TYPE = "TEA";
	public static String ROAD_SAFETY_REPORT_TYPE = "RS";
	public static String ROAD_SAFETY_EA_REPORT_TYPE = "REA";

	public static int ERROR = 0;
	public static int SUCCESS = 1;

	/**
	 * List of context variables
	 */
	public static String stmSPProp = "stmSPProp";
	
	public static String SUCCESS_PAGE = "message.jsp";
	public static String INVALID_REPORTTYPE_PAGE = "reportTypeError.jsp";
	
	/**
	 * Report Parameter Types
	 */
	public static String PARAM_PERIOD = "P";
	public static String PARAM_DATE = "D";
	public static String PARAM_WEEKLY = "W";
	public static String PARAM_MONTHLY = "M";
	public static String PARAM_YEARLY = "Y";
	public static String PARAM_CUSTOM = "C";
}
