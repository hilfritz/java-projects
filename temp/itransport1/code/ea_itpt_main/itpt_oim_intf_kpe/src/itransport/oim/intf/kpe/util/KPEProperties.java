package itransport.oim.intf.kpe.util;

import itransport.utils.ItptEncoder;
import itransport.utils.PropertiesUtil;

import java.util.Properties;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * 
 *         Modified by Yangxiaobo at October 2005.
 * @version 1.0
 */

public final class KPEProperties {
    
    private static String _propertiesFile;
    private final static Logger log = Logger.getLogger(KPEProperties.class);
    
    private KPEProperties() {
    }
    
    private final static Properties properties = new Properties();
    
    // log file parameters
    private final static String LOG_FILE_PATH = "LogFilePath";
    private final static String KPE_INTERFACE_LOG = "KPEInterfaceLog";
    private final static String LOG_FILE_EXTENSION = "LogFileExtension";
    // internal (oi) naming server parameters
    private final static String OIE_NAME_SERVER_HOST = "OIENameServerHost";
    private final static String OIE_NAME_SERVER_PORT = "OIENameServerPort";
    private final static String PROJECT_CONTEXT_NAME = "ProjectContextName";
    private final static String KPE_CONTEXT_NAME = "KpeContextName";
    private final static String KPE_OI_CONTEXT_NAME = "KpeOIContextName";
    private final static String OI_KPE_CONTEXT_NAME = "OIKpeContextName";
    private final static String OI_CONTEXT_NAME = "OIContextName";
    // KPEInterface ior is location, pass this file to typco by email
    private final static String KPE_INTERFACE_IOR = "KpeInterfaceIor";
    // KPEITPMS ior location from tyco(get by email & keep in this location)
    private final static String KPE_ITPMS_IOR = "KpeItpmsIor";
    // kpe interface validation parameters to log into Tyco, assigned by Tyco
    private final static String KPE_INTFACE_USERNAME = "KPEIntfUserName";
    private final static String KPE_INTFACE_PASSWORD = "KPEIntfPassword";
    // kpe itpms validation parameters to log into i-transport, assigned by itransport
    private final static String KPE_ITPMS_USER_NAME = "KPEITPMSUserName";
    private final static String KPE_ITPMS_PASSWORD = "KPEITPMSPassword";
    // kpe link monitor parameters
    private final static String LINKS_MONITOR_PERIOD = "LinksMonitorPeriod";
    private final static String KPE_MESSAGE_TIME_LIMIT = "KpeMessageTimeLimit";
    private final static String IMPLEMENT_TIME_OUT = "ImplementTimeOut";
    private final static String REQUEST_TIME_OUT = "RequestTimeOut";
    private final static String TRAVEL_TIME_FREQUENCY = "TravelTimeFrequency";
    private final static String TRAFFIC_DATA_FREQUENCY = "TrafficDataFrequency";
    // the period that kpeInterface retry to connect to OIE before shutting down
    private final static String KPE_OIE_RETRY_PERIOD = "KpeOIERetryPeriod";
    // Operation DB parameters
    private final static String OPERATION_DB_URL = "OPEDBURL";
    private final static String OPERATION_DB_USER_NAME = "OPEDBUserName";
    private final static String OPERATION_DB_PASSWORD = "OPEDBPassword";
    // history DB Parameters
    private final static String HISTORY_DB_URL = "HISTDBURL";
    private final static String HISTORY_DB_USER_NAME = "HISTDBUserName";
    private final static String HISTORY_DB_PASSWORD = "HISTDBPassword";
    /*
     * main thread sleep time, after every sleep time it will check if any of the application is down, and reinitialize
     * if needed
     */
    private final static String MAIN_THREAD_SLEEP_TIME = "MainThreadSleepTime";
    // enables sending 3 times
    private final static String ENABLE_MULTIPLE_SEND = "EnableMultipleSending";
    private final static String MULTIPLE_SENDING_TIMES = "MultipleSendingTimes";
    // start oie simulator
    private final static String TRAVEL_TIME_SIMULATION = "TravelTimeSimulation";
    private final static String TRAFFIC_DATA_SIMULATION = "TrafficDataSimulation";
    private final static String ACCEPT_SESSION_ID_EXCEPTION = "AcceptSessionIdException";
    private final static String JDBC_DRIVER = "JDBCDriver";
    private final static String TRAVEL_TIME_INTERVAL = "TrafficTimeInterval";
    private final static String INITIAL_DELAY_TIME = "InitialDelayTime";
    
    private final static String MAPPING_TABLE_CHECK_START_TIME_H = "MappingTableCheckStartTimeHours";
    private final static String MAPPING_TABLE_CHECK_START_TIME_M = "MappingTableCheckStartTimeMinutes";
    
    private final static String MAPPING_TABLE_CHECK_PERIOD = "MappingTableCheckPeriod";
    private final static String KPE_TIME_OUT = "KPETimeout";
    private final static String OIE_TIME_OUT = "OIETimeout";
    private final static String NS_CHECK_PERIOD = "NSCheckPeriod";
    private final static String KPE_RETRY_PERIOD = "KPERetryPeriod";
    private final static String PING_OI_PERIOD = "PingOIPeriod";
    private final static String OIE_RETRY_INTERVAL = "OIERetryInterval";
    private final static String LOGIN_INTERVAL = "LoginInterval";
    private final static String LINK_CHECK_PERIOD = "LinkCheckPeriod";
    
    private final static String GEOINFO_IP = "GEOINFOIP";
    private final static String GEOINFO_PORT = "GEOINFOPort";
    private final static String GEOINFO_USER_NAME = "GEOINFOUserName";
    private final static String GEOINFO_PASSWORD = "GEOINFOPassword";
    
    private final static String HOST_ADDRESS = "Host_Address";
    private final static String LISTENER_PORT = "Listener_Port";
    
    private final static String SEPERATOR = "/";
    
    // *******************************************************
    
    private static ItptEncoder _itptEncoder = new ItptEncoder();
    
    // ********************************************************
    
    public static void loadKPEProperties(String propertiesFile) {
        try {
            PropertiesUtil.initApplicationProperties(propertiesFile, properties);
        } catch (Exception ex) {
            log.error("load Properties error", ex);
        }
    }
    
    public static void reload() {
        synchronized (properties) {
            properties.clear();
            loadKPEProperties(_propertiesFile);
        }
    }
    
    public static String getLogFilePath() {
        return properties.getProperty(LOG_FILE_PATH).trim();
    }
    
    public static String getKPEInterfaceLog() {
        return properties.getProperty(KPE_INTERFACE_LOG).trim();
    }
    
    public static String getLogFileExtension() {
        return properties.getProperty(LOG_FILE_EXTENSION).trim();
    }
    
    public static String getOIENameServerHost() {
        return properties.getProperty(OIE_NAME_SERVER_HOST).trim();
    }
    
    public static String getOIENameServerPort() {
        return properties.getProperty(OIE_NAME_SERVER_PORT).trim();
    }
    
    public static String getProjectContextName() {
        return properties.getProperty(PROJECT_CONTEXT_NAME).trim();
    }
    
    public static String getKpeContextName() {
        return properties.getProperty(KPE_CONTEXT_NAME).trim();
    }
    
    public static String getKpeOIContextName() {
        return properties.getProperty(KPE_OI_CONTEXT_NAME).trim();
    }
    
    public static String getOIKpeContextName() {
        return properties.getProperty(OI_KPE_CONTEXT_NAME).trim();
    }
    
    public static String getOIContextName() {
        return properties.getProperty(OI_CONTEXT_NAME).trim();
    }
    
    public static String getFullOIEContextName() {
        return getProjectContextName() + SEPERATOR + getOIContextName() + SEPERATOR + getKpeOIContextName();
    }
    
    public static String getFullKpeContextName() {
        return getProjectContextName() + SEPERATOR + getKpeContextName() + SEPERATOR + getOIKpeContextName();
    }
    
    public static String getKpeInterfaceIor() {
        return properties.getProperty(KPE_INTERFACE_IOR).trim();
    }
    
    public static String getKpeItpmsIor() {
        return properties.getProperty(KPE_ITPMS_IOR).trim();
    }
    
    public static String getKPEInterfaceUserName() {
        return properties.getProperty(KPE_INTFACE_USERNAME).trim();
    }
    
    public static String getKPEInterfacePassword() {
        String result = properties.getProperty(KPE_INTFACE_PASSWORD).trim();
        // result = KPEUtil.decrypt(result);
        return result;
    }
    
    public static String getKPEITPMSUserName() {
        return properties.getProperty(KPE_ITPMS_USER_NAME).trim();
    }
    
    public static String getKPEITPMSPassword() {
        String result = properties.getProperty(KPE_ITPMS_PASSWORD).trim();
        // result = KPEUtil.decrypt(result);
        return result;
    }
    
    public static long getLinksMonitorPeriod() {
        try {
            return (Long.parseLong(properties.getProperty(LINKS_MONITOR_PERIOD).trim()) * 1000);
        } catch (Exception ex) {
            log.debug("getLinksMonitorPeriod() parseLong error, using default value", ex);
            return 5 * 1000L;
        }
    }
    
    public static long getKpeMessageTimeLimit() {
        try {
            return (Long.parseLong(properties.getProperty(KPE_MESSAGE_TIME_LIMIT).trim()) * 1000);
        } catch (Exception ex) {
            log.debug("getKpeMessageTimeLimit() parseLong error, using default value", ex);
            return 120 * 1000L;
        }
    }
    
    public static boolean getImplementTimeOut() {
        return Boolean.valueOf(properties.getProperty(IMPLEMENT_TIME_OUT).trim()).booleanValue();
    }
    
    public static int getRequestTimeOut() {
        try {
            return (Integer.parseInt(properties.getProperty(REQUEST_TIME_OUT).trim()) * 10000000);
        } catch (Exception ex) {
            log.debug("getRequestTimeOut() parseLong error, using default value", ex);
            return 30 * 10000000;
        }
    }
    
    public static long getTravelTimeFrequency() {
        try {
            return (Long.parseLong(properties.getProperty(TRAVEL_TIME_FREQUENCY).trim()) * 1000);
        } catch (Exception ex) {
            log.debug("getTravelTimeFrequency() parseLong error, using default value", ex);
            return 60 * 1000L;
        }
    }
    
    public static long getTrafficDataFrequency() {
        try {
            return (Long.parseLong(properties.getProperty(TRAFFIC_DATA_FREQUENCY).trim()) * 1000);
        } catch (Exception ex) {
            log.debug("getTrafficDataFrequency() parseLong error, using default value", ex);
            return 300 * 1000L;
        }
    }
    
    public static long getKpeOIERetryPeriod() {
        try {
            return (Long.parseLong(properties.getProperty(KPE_OIE_RETRY_PERIOD).trim()) * 1000);
        } catch (Exception ex) {
            log.debug("getKpeOIERetryPeriod() parseLong error, using default value", ex);
            return 90 * 1000L;
        }
    }
    
    public static String getOpeDBURL() {
        return properties.getProperty(OPERATION_DB_URL).trim();
    }
    
    public static String getOpeDBUserName() {
        return properties.getProperty(OPERATION_DB_USER_NAME).trim();
    }
    
    public static String getOpeDBPassword() {
        try {
            return _itptEncoder.decode(properties.getProperty(OPERATION_DB_PASSWORD).trim());
        } catch (Exception ex) {
            log.debug("getOpeDBPassword() ", ex);
            return "";
        }
    }
    
    public static String getHistoryDBURL() {
        return properties.getProperty(HISTORY_DB_URL).trim();
    }
    
    public static String getHistoryDBUserName() {
        return properties.getProperty(HISTORY_DB_USER_NAME).trim();
    }
    
    public static String getHistoryDBPassword() {
        try {
            return _itptEncoder.decode(properties.getProperty(HISTORY_DB_PASSWORD).trim());
        } catch (Exception ex) {
            log.debug("getHistoryDBPassword() ", ex);
            return "";
        }
    }
    
    public static long getMainThreadSleepTime() {
        try {
            return (Long.parseLong(properties.getProperty(MAIN_THREAD_SLEEP_TIME).trim()) * 1000);
        } catch (Exception ex) {
            log.debug("getMainThreadSleepTime() parseLong error, using default value", ex);
            return 10 * 1000L;
        }
    }
    
    public static boolean getEnableMultipleSending() {
        return Boolean.valueOf(properties.getProperty(ENABLE_MULTIPLE_SEND).trim()).booleanValue();
    }
    
    public static boolean getTravelTimeSimulation() {
        return Boolean.valueOf(properties.getProperty(TRAVEL_TIME_SIMULATION).trim()).booleanValue();
    }
    
    public static boolean getTrafficDataSimulation() {
        return Boolean.valueOf(properties.getProperty(TRAFFIC_DATA_SIMULATION).trim()).booleanValue();
    }
    
    public static boolean getAcceptSessionIdException() {
        return Boolean.valueOf(properties.getProperty(ACCEPT_SESSION_ID_EXCEPTION).trim()).booleanValue();
    }
    
    public static String getJDBCDriver() {
        return (properties.getProperty(JDBC_DRIVER).trim()).toUpperCase();
    }
    
    public static int getMultipleSendingTimes() {
        try {
            return Integer.parseInt(properties.getProperty(MULTIPLE_SENDING_TIMES).trim());
        } catch (Exception ex) {
            log.debug("getMultipleSendingTimes() parseInt error, using default value", ex);
            return 3;
        }
    }
    
    public static long getTravelTimeInterval() {
        try {
            return Long.parseLong(properties.getProperty(TRAVEL_TIME_INTERVAL).trim()) * 1000;
        } catch (Exception ex) {
            log.debug("getTravelTimeInterval() parseLong error, using default value", ex);
            return 5 * Constant.MINUTE_MILLISECONDS;
        }
    }
    
    public static long getInitialDelayTime() {
        try {
            return Long.parseLong(properties.getProperty(INITIAL_DELAY_TIME).trim()) * 1000;
        } catch (Exception ex) {
            log.debug("getInitialDelayTime() parseLong error, using default value", ex);
            return 60000L;
        }
    }
    
    public static long getMappingTableCheckStartTime() {
        long time_h = Integer.parseInt(properties.getProperty(MAPPING_TABLE_CHECK_START_TIME_H).trim());
        long time_m = Integer.parseInt(properties.getProperty(MAPPING_TABLE_CHECK_START_TIME_M).trim());
        long time = time_h * Constant.HOUR_MILLISECONDS + time_m * Constant.MINUTE_MILLISECONDS;
        return time;
    }
    
    public static long getMappingTableCheckPeriod() {
        try {
            return Long.parseLong(properties.getProperty(MAPPING_TABLE_CHECK_PERIOD).trim()) * 60 * 1000;
        } catch (Exception ex) {
            log.debug("getMappingTableCheckPeriod() parseLong error, using default value", ex);
            return Constant.DAY_MILLISECONDS;
        }
    }
    
    public static long getKPETimeout() {
        try {
            return Integer.parseInt(properties.getProperty(KPE_TIME_OUT).trim()) * 60 * 1000L;
        } catch (Exception ex) {
            log.debug("getKPETimeout() parseInt error, using default value", ex);
            return Constant.MINUTE_MILLISECONDS;
        }
    }
    
    public static long getOIETimeout() {
        try {
            return Integer.parseInt(properties.getProperty(OIE_TIME_OUT).trim()) * 60 * 1000L;
        } catch (Exception ex) {
            log.debug("getOIETimeout() parseInt error, using default value", ex);
            return Constant.MINUTE_MILLISECONDS;
        }
    }
    
    public static long getNSCheckPeriod() {
        try {
            return Integer.parseInt(properties.getProperty(NS_CHECK_PERIOD).trim()) * 60 * 1000L;
        } catch (Exception ex) {
            log.debug("getNSCheckPeriod() parseInt error, using default value", ex);
            return Constant.MINUTE_MILLISECONDS;
        }
    }
    
    public static long getKPERetryPeriod() {
        try {
            return Integer.parseInt(properties.getProperty(KPE_RETRY_PERIOD).trim()) * 60 * 1000L;
        } catch (Exception ex) {
            log.debug("getKPERetryPeriod() parseInt error, using default value", ex);
            return Constant.MINUTE_MILLISECONDS;
        }
    }
    
    public static long getPingOIPeriod() {
        try {
            return Integer.parseInt(properties.getProperty(PING_OI_PERIOD).trim()) * 1000L;
        } catch (Exception ex) {
            log.debug("getPingOIPeriod() parseInt error, using default value", ex);
            return Constant.MINUTE_MILLISECONDS;
        }
    }
    
    public static long getOIERetryInterval() {
        try {
            return Integer.parseInt(properties.getProperty(OIE_RETRY_INTERVAL).trim()) * 1000L;
        } catch (Exception ex) {
            log.debug("getOIERetryInterval() parseInt error, using default value", ex);
            return 30000L;
        }
    }
    
    public static long getITRetryInterval() {
        try {
            return Integer.parseInt(properties.getProperty(OIE_RETRY_INTERVAL).trim()) * 1000L;
        } catch (Exception ex) {
            log.debug("getITRetryInterval() parseInt error, using default value", ex);
            return 30000L;
        }
    }
    
    public static String getITORBInitRef() {
        return ("NameService=corbaloc:iiop:" + getOIENameServerHost() + ":" + getOIENameServerPort() + "/NameService");
    }
    
    public static long getLoginInterval() {
        try {
            return Integer.parseInt(properties.getProperty(LOGIN_INTERVAL).trim()) * 1000L;
        } catch (Exception ex) {
            log.debug("getLoginInterval() parseInt error, using default value", ex);
            return 10000L;
        }
    }
    
    public static long getLinkCheckPeriod() {
        try {
            return Integer.parseInt(properties.getProperty(LINK_CHECK_PERIOD).trim()) * 1000L;
        } catch (Exception ex) {
            log.debug("getLinkCheckPeriod() parseInt error, using default value", ex);
            return 10000L;
        }
    }
    
    public static String getGEOINFOIP() {
        return properties.getProperty(GEOINFO_IP).trim();
    }
    
    public static int getGEOINFOPort() {
        return (Integer.parseInt(properties.getProperty(GEOINFO_PORT).trim()));
    }
    
    public static String getGEOINFOUserName() {
        return properties.getProperty(GEOINFO_USER_NAME).trim();
    }
    
    public static String getGEOINFOPasswordWord() {
        
        try {
            return _itptEncoder.decode(properties.getProperty(GEOINFO_PASSWORD).trim());
        } catch (Exception ex) {
            log.debug("getGEOINFOPasswordWord() ", ex);
            return "";
        }
        
    }
    
    public static String getHost_Address() {
        return properties.getProperty(HOST_ADDRESS).trim();
    }
    
    public static String getListener_Port() {
        return properties.getProperty(LISTENER_PORT).trim();
    }
    
}
