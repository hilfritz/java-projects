package itpt.stm.constants;

/**
 * Constants collection.
 */
public interface StaticConstant {
	/**
	 * Session constants through the application
	 */
	public static String STMSession = "STMSession";
	public static String DEFAULT_WEBSESSION_TIMEOUT = "1200";

	/**
	 * List of context variables
	 */
	public static String GLOBAL_RESOURCES = "itpt.stm.GLOBAL_RESOURCES";

	/**
	 * Error message holder
	 */
	public static String ERROR_MESSAGE = "itpt.stm.ERROR_MESSAGE";
	public static String CUSTOM_MESSAGE = "itpt.stm.CUSTOM_MESSAGE";

	/**
	 * Oracle discovery status
	 */
	public static String ORACLE_DISCOVERY_CREATED = "Y";
	public static String ORACLE_DISCOVERY_NOTCREATED = "N";

	/**
	 * JSP paginated string
	 */
	public static String PAGINATED_LIST = "itpt.stm.PAGINATED_LIST";
	public static String RESULT_LIST = "itpt.stm.RESULT_LIST";
	public static String RESULT = "itpt.stm.RESULT";
	public static String CURRENT_PAGE = "itpt.stm.CURRENT_PAGE";
	public static String ORDER_BY = "itpt.stm.ORDER_BY";

	/**
	 * Global error message
	 */
	public static String INVALIDREQUEST_MESSAGE = "IR";
	public static String ACCESSRIGHT_MESSAGE = "AR";
	public static String SESSIONEXPIRED_MESSAGE = "SE";
	public static String MULTIPLELOGON_MESSAGE = "ML";
	public static String CUSTOMIZE_MESSAGE = "CM";

	public static String DEFAULT_PAGING_PER_PAGE = "15";

	/**
	 * Administration functions
	 */
	public static String ADMINISTRATION_FUNCTION_TYPE = "99999";
	public static String DEFAULT_ADMIN_USER = "STATADMIN";
}
