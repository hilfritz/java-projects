package itransport.sms.staging.server.util;

public class Constant {
	public static final String CONST_RECEIVING_KEY_DELIMITER = " ";
	
	public static final String CONFIG_MOOBICAST_URL = "MoobiCast_URL";
	public static final String CONFIG_ITPT_KEY = "ITPT_Key";
	public static final String CONFIG_ITPT_NAME = "ITPT_Name";
	public static final String CONFIG_USER_ACCOUNT = "USER_Account";
	public static final String CONFIG_USER_PASSWORD = "USER_Password";
	public static final String CONFIG_THRESHOLD_COUNT = "limit_count";
	public static final String CONFIG_THRESHOLD_HOUR = "interval_hour";
	public static final String CONFIG_MAX_RETRY = "max_retry";
	public static final String CONFIG_SEND_SMS_HTTPS_CONNECT_TIMEOUT_MS = "send_sms_https_connect_timeout_ms";
	public static final String CONFIG_SEND_SMS_HTTPS_READ_TIMEOUT_MS = "send_sms_https_read_timeout_ms";

	public static final int DEFAULT_SCHEDULER_FIXED_INTERVAL = 15000;
	public static final int DEFAULT_SEND_SMS_HTTPS_CONNECT_TIMEOUT_MS = 0;
	public static final int DEFAULT_SEND_SMS_HTTPS_READ_TIMEOUT_MS = 0;
	public static final int DEFAULT_RETRY_INTERVAL = 3;
	public static final String LTA_USER_SMSID = "LTA.SMSId";
	public static final String DELIM = ",";
	public static final String XX_NUMBERS = "XX";
	public static final String YY_HOURS = "yy";
	public static final String BLOCK_PHONE_NUMBER = "99999999";
	public static final String RECEIVED_CODE = "888";
	public static final String BYPASS_OTP = "OTP";
}
