package itransport.dissem.nea.client.util;

public class NEAIntfConstant {
	public static final String CONST_KEY_CONFIGURATION_FILE = "NEA_Interface_Config";

	public static final String CONST_KEY_NEA_MQ_HOST_NAME = "NEA_MQ_HOST_NAME";
	public static final String CONST_KEY_NEA_MQ_PORT = "NEA_MQ_PORT";
	public static final String CONST_KEY_NEA_MQ_KEYSTORE_DIR = "NEA_MQ_KEYSTORE_DIR";
	public static final String CONST_KEY_NEA_MQ_CHANNEL = "NEA_MQ_CHANNEL";
	public static final String CONST_KEY_NEA_MQ_QUEUEMANAGER = "NEA_MQ_QUEUEMANAGER";
	public static final String CONST_KEY_NEA_MQ_TOPIC_RAINFALL = "NEA_MQ_RAINFALL_TOPICNAME";
	public static final String CONST_KEY_NEA_MQ_TOPIC_PSI = "NEA_MQ_PSI_TOPICNAME";
	public static final String CONST_KEY_NEA_MQ_SUBSCRIPTION_NAME_RAINFALL = "NEA_MQ_RAINFALL_SUBSCRIPTIONAME";
	public static final String CONST_KEY_NEA_MQ_SUBSCRIPTION_NAME_PSI = "NEA_MQ_PSI_SUBSCRIPTIONAME";
	
	public static final String CONST_KEY_NEA_MQ_AMBIENT_PSI_TYPE = "OVERALL AND REGIONAL PSI DATA (24HR PSI, 3HR PSI, POLLUTANT CONCENTRATION AND SUB-INDEX).";
	public static final String CONST_KEY_NEA_MQ_WEATHER_DATA_TYPE = "5-MIN RAINFALL DATA FROM THE WEATHER STATIONS";

	public static final String CONST_KEY_NEA_URL_FORMAT = "NEA_URL_Prefix";
	public static final String CONST_KEY_NEA_URL_KEY_REFERENCE = "NEA_URL_Key_Reference";
	public static final String CONST_KEY_NEA_URL_CONNECT_TIMEOUT = "NEA_URL_Connection_Timeout";
	public static final String CONST_KEY_NEA_URL_EXCEPTION_RETRY_TIME = "NEA_URL_Exception_Retry_Time";
	public static final String CONST_KEY_NEA_URL_DATASET_NOWCAST_2HR = "NEA_URL_Key_Dataset_NowCast_2Hr";
	public static final String CONST_KEY_NEA_URL_DATASET_FORECAST_24HR = "NEA_URL_Key_Dataset_Forecast_24Hr";
	public static final String CONST_KEY_NEA_URL_DATASET_OUTLOOK_4DAYS = "NEA_URL_Key_Dataset_Outlook_4Days";
	
	public static final String CONST_KEY_XML_SCHEMA_NOWCAST_2HR = "NEA_XML_Schema_NowCast_2Hr";
	public static final String CONST_KEY_XML_SCHEMA_FORECAST_24HR = "NEA_XML_Schema_Forecast_24Hr";
	public static final String CONST_KEY_XML_SCHEMA_OUTLOOK_4DAYS = "NEA_XML_Schema_Outlook_4Days";

	public static final String CONST_KEY_FORAMT_2HR_NOWCAST_DATE = "NEA_Forecast_Date_Format_2hr_NowCast";
	public static final String CONST_KEY_FORAMT_2HR_NOWCAST_TIME = "NEA_Forecast_Time_Format_2hr_NowCast";
	
	public static final String CONST_KEY_FORAMT_24HR_FORECAST_DATE = "NEA_Forecast_Date_Format_24hr_ForeCast";
	public static final String CONST_KEY_FORAMT_24HR_FORECAST_TIME = "NEA_Forecast_Time_Format_24hr_ForeCast";
	
	public static final String CONST_KEY_FORAMT_4DAYS_OUTLOOK_DATE = "NEA_Forecast_Date_Format_4days_Outlook";
	public static final String CONST_KEY_FORAMT_4DAYS_OUTLOOK_TIME = "NEA_Forecast_Time_Format_4days_Outlook";

	public static final String CONST_KEY_FORAMT_AMBIENT_PSI_DATETIME = "NEA_Forecast_DateTime_Format_Ambient_PSI";
	public static final String CONST_KEY_FORAMT_WEATHER_DATA_DATETIME = "NEA_Forecast_DateTime_Format_Weather_Data";
	
	public static final String CONST_KEY_MYSQL_HOSTNAME = "MySQL_DB_HostName";
	public static final String CONST_KEY_MYSQL_PORT = "MySQL_DB_Port";
	public static final String CONST_KEY_MYSQL_DB_NAME = "MySQL_DB_DBName";
	public static final String CONST_KEY_MYSQL_USERNAME = "MySQL_DB_UserName";
	public static final String CONST_KEY_MYSQL_PASSWORD = "MySQL_DB_Password";
	
	public static final String CONST_KEY_MAX_ARCHIVING_LIFE_NEA_AMBIENT_PSI = "NEA_MQ_PSI_ARCHIVING_MAX_HOUR_LIFE";
	public static final String CONST_KEY_MAX_ARCHIVING_LIFE_NEA_WEATHER_DATA = "NEA_MQ_WEATHER_ARCHIVING_MAX_HOUR_LIFE";
	
	public static final int CONST_ERROR_EXIT_MISSING_CONFIGURATION_FILE = 101;
}
