package itransport.oim.oie.util;

import java.io.IOException;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import itransport.utils.PropertiesUtil;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents all configuration of OIE, it reads
 * properties from properties file
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 * 
 **/

public class Configs {
	private static Properties _p = new Properties();

	private static Logger log = Logger.getLogger(Configs.class);

	/**
	 * To load properties from a file. This function must be called before use any
	 * function of this class
	 * 
	 * @param fileName String
	 * @return boolean
	 */
	public static boolean loadProperties(String fileName) {

		try {
			PropertiesUtil.initApplicationProperties(fileName, _p);
			return true;
		} catch (IOException e) {
			log.error("Fatal Error, Can not Read Properties File for OI Engine. Program Exit: ", e);
			System.exit(0);
		}
		return false;
	}

	public static boolean reloadProperties() {
		try {
			PropertiesUtil.refreshApplicationProperties();
			return true;
		} catch (IOException e) {
			log.error("Can not Reload properties file: ", e);
		}
		return false;
	}

	public static String getNameServerAddress() {
		String result = System.getProperty("NameServerAddress");
		if (result == null) {
			result = _p.getProperty("NameServerAddress");
		}
		log.debug("NameServerAddress:" + result);
		return result;
	}

	public static int getNameServerPort() {
		String result = System.getProperty("NameServerPort");
		if (result == null) {
			result = _p.getProperty("NameServerPort");
		}
		log.debug("NameServerPort:" + result);
		return parseInt(result, 20000);
	}

	public final static String getProjectContextName() {
		return _p.getProperty("ProjectContextName");
	}

	public final static String getEMASContextName() {
		return _p.getProperty("EMASContextName");
	}

	public final static String getEAContextName() {
		return _p.getProperty("EAContextName");
	}

	public final static String getOI_EMASInterfaceName() {
		return _p.getProperty("OIEMASInterfaceName");
	}

	public final static String getOI_EAInterfaceName() {
		return _p.getProperty("OIEAInterfaceName");
	}

	public final static String getOI_EMASInterface2Name() {
		return _p.getProperty("OIEMASInterface2Name");
	}

	public final static String getOIContextName() {
		return _p.getProperty("OIContextName");
	}

	public final static String getEMAS_OIInterfaceName() {
		return _p.getProperty("EMASOIInterfaceName");
	}

	public final static String getEA_OIInterfaceName() {
		return _p.getProperty("EAOIInterfaceName");
	}

	public final static String getKPEContextName() {
		return _p.getProperty("KPEContextName");
	}

	public final static String getKPE_OIInterfaceName() {
		return _p.getProperty("KPEOIInterfaceName");
	}

	public final static String getOI_KPEInterfaceName() {
		return _p.getProperty("OI_KPEInterfaceName");
	}

	public final static String getSTContextName() {
		return _p.getProperty("STContextName");
	}

	public final static String getST_OIInterfaceName() {
		return _p.getProperty("STOIInterfaceName");
	}

	public final static String getOI_STInterfaceName() {
		return _p.getProperty("OI_STInterfaceName");
	}

	public final static String getERSContextName() {
		return _p.getProperty("ERSContextName");
	}

	public final static String getERS_OIInterfaceName() {
		return _p.getProperty("ERSOIInterfaceName");
	}

	public final static String getOI_ERSInterfaceName() {
		return _p.getProperty("OI_ERSInterfaceName");
	}

	public final static String getDEM_OIInterfaceName() {
		return _p.getProperty("DEMOIInterfaceName");
	}

	public final static String getSYSAW_OIInterfaceName() {
		return _p.getProperty("SYSAWOIInterfaceName");
	}

	public final static String getDEMContextName() {
		return _p.getProperty("DEMContextName");
	}

	public final static String getOI_DEMInterfaceName() {
		return _p.getProperty("OIDEMInterfaceName");
	}

	public final static String getGLIDEContextName() {
		return _p.getProperty("GLIDContextName");
	}

	public final static String getOI_GLIDEInterfaceName() {
		return _p.getProperty("OIGLIDInterfaceName");
	}

	public final static String getIW_OIInterfaceName() {
		return _p.getProperty("IWOIInterfaceName");
	}

	public final static String getGLIDE_OIInterfaceName() {
		return _p.getProperty("GLIDOIInterfaceName");
	}

	public final static String getTrafficScan_OIInterfaceName() {
		return _p.getProperty("TrafficScanOIInterfaceName");
	}

	public final static String getJEyesI_OIInterfaceName() {
		return _p.getProperty("JEyesIOIInterfaceName");
	}

	public final static String getERP_OIInterfaceName() {
		return _p.getProperty("ERPOIInterfaceName");
	}

	public final static String getRIMSROOIInterfaceName() {
		return _p.getProperty("RIMSROOIInterfaceName");
	}

	public final static String getUMH_OIInterfaceName() {
		return _p.getProperty("UMH_OIInterfaceName");
	}

	public final static String getUMHContextName() {
		return _p.getProperty("UMHContextName");
	}

	public final static String getOI_UMHInterfaceName() {
		return _p.getProperty("OI_UMHInterfaceName");
	}

	public final static String getTCS_OIInterfaceName() {
		return _p.getProperty("TCSOIInterfaceName");
	}

	private static int parseInt(String value, int defaultValue) {
		if (value == null) {
			return defaultValue;
		}

		try {
			return Integer.parseInt(value);
		} catch (Exception e) {
			ErrorHandling.MiscError("Number Parsing Error, Default Value Will Be Used", e);
			return defaultValue;
		}
	}

	// added ver 6.23 by H.B.
	private static float parseFloat(String value, float defaultValue) {
		if (value == null) {
			return defaultValue;
		}

		try {
			return Float.parseFloat(value);
		} catch (Exception e) {
			ErrorHandling.MiscError("Number Parsing Error, Default Value Will Be Used", e);
			return defaultValue;
		}
	}

	private static short parseShort(String value, short defaultValue) {
		try {
			return Short.parseShort(value);
		} catch (Exception e) {
			ErrorHandling.MiscError("Number Parsing Error, Default Value Will Be Used", e);
			return defaultValue;
		}
	}

	private static boolean parseBoolean(String value, boolean defaultValue) {
		if (value == null) {
			return defaultValue;
		} else {
			return value.equalsIgnoreCase("true"); // return true if and only if
													// value equals to "true"
		}
	}

	public final static int getEMAS_RC_CCS_ACK_TIMEOUT() {
		String temp = _p.getProperty("EMAS_RC_CCS_ACK_TIMEOUT");
		return parseInt(temp, 30);
	}

	public final static int getEMAS_RC_FELS_ACK_TIMEOUT() {
		String temp = _p.getProperty("EMAS_RC_FELS_ACK_TIMEOUT");
		return parseInt(temp, 30);
	}

	public final static int getEMAS_RC_EA_ACK_TIMEOUT() {
		String temp = _p.getProperty("EMAS_RC_EA_ACK_TIMEOUT");
		return parseInt(temp, 90);
	}

	public static String getORBInitRef() {
		String host = getNameServerAddress();
		String port = String.valueOf(getNameServerPort());
		return "NameService=corbaloc:iiop:" + host + ":" + port + "/NameService";
	}

	public static int getTech_Alarm_Buffer_ReservedTime() {
		String temp = _p.getProperty("Tech_Alarm_Buffer_ReservedTime");
		return parseInt(temp, 1800);
	}

	public static int getReading_Alarm_Buffer_ReservedTime() {
		String temp = _p.getProperty("Reading_Alarm_Buffer_ReservedTime");
		return parseInt(temp, 1800);
	}

	public static int getTraffic_Alert_Buffer_ReservedTime() {
		String temp = _p.getProperty("Traffic_Alert_Buffer_ReservedTime");
		return parseInt(temp, 600); // default 10 min
	}

	public static int getScheduled_Plan_Notify_Time() {
		String temp = _p.getProperty("Scheduled_Plan_Notify_Time");
		return parseInt(temp, 60000);
	}

	public static int getTSMFault_Buffer_SleepTime() {
		String temp = _p.getProperty("TSMFault_Buffer_SleepTime");
		return parseInt(temp, 3600);
	}

	public static int getTSMFault_Buffer_ReservedTime() {
		String temp = _p.getProperty("TSMFault_Buffer_ReservedTime");
		return parseInt(temp, 3600);
	}

	public static int getAPS_Change_Limit() {
		String temp = _p.getProperty("APS_Change_Limit");
		return parseInt(temp, 4);
	}

	public static boolean isVerbose() {
		String temp = _p.getProperty("Verbose", "false");
		return "True".equalsIgnoreCase(temp);
	}

	public static String getHistoryJDBCURL() {
		return _p.getProperty("HISTORY_JDBCURL");
	}

	public static String getOperationJDBCURL() {
		return _p.getProperty("OPERATION_JDBCURL");
	}
	
	public static int getHistTrafficMeasureEaTimeout() {
		String value = _p.getProperty("CONNECTION_TIME_OUT_FOR_HIST_TRAFFIC_MEASURE_EA");
		try { 
			return Integer.parseInt(value);
		} catch (Exception exception) {
			log.error(exception.getMessage());
			return GlobalVars.CONNECTION_TIME_OUT_FOR_HIST_TRAFFIC_MEASURE_EA;
		}
	}
//	@Deprecated
//	public static String getFallbackJDBCURL() {
//		return _p.getProperty("FALLBACK_JDBCURL");
//	}

	public static String getHistoryDBUser() {
		return _p.getProperty("HISTORY_DBUser");
	}

	public static String getHistoryDBPassword() {
		String temp = _p.getProperty("HISTORY_DBPassword");
		return GlobalVars.decrypt(temp);
	}

	public static String getOperationDBUser() {
		return _p.getProperty("OPERATION_DBUser");
	}

	public static String getOperationDBPassword() {
		String temp = _p.getProperty("OPERATION_DBPassword");
		return GlobalVars.decrypt(temp);
	}
//	@Deprecated
//	public static String getFallbackDBUser() {
//		return _p.getProperty("FALLBACK_DBUser");
//	}
//	@Deprecated
//	public static String getFallbackDBPassword() {
//		String temp = _p.getProperty("FALLBACK_DBPassword");
//		return GlobalVars.decrypt(temp);
//	}

	public static int getMainSleepTime() {
		String temp = _p.getProperty("MainSleepTime");
		return parseInt(temp, 10);
	}

	public static int getRunningMode() {
//		String temp = _p.getProperty("RunningMode");
//		return parseInt(temp, GlobalVars.MODE_PLATFORM);
		return GlobalVars.MODE_PLATFORM;
	}

	public static int getPreviousRunningMode() {
//		String temp;
//		// if in platform mode, read from properties file
//		if (GlobalVars.MODE_PLATFORM == getRunningMode()) {
//			temp = _p.getProperty("RunningMode_Previous");
//		} else { // in fallback mode, read from system properties
//			temp = System.getProperty("RunningMode_Previous");
//		}
//		return parseInt(temp, GlobalVars.MODE_PLATFORM);
		return GlobalVars.MODE_PLATFORM;
	}

	public static String getEventChannelContextName() {
		return _p.getProperty("EventChannelContextName");
	}

	public static String getOI_IWEventChannelName() {
		return _p.getProperty("OI_IWEventChannelName");
	}

	public static String getRT_EventChannelName() {
		return _p.getProperty("RT_EventChannelName");
	}

	public static String getPMCS_EventChannelName() {
		return _p.getProperty("PMCS_EventChannelName");
	}

	public static String getIWContextName() {
		return _p.getProperty("IWContextName");
	}

	public static String getOI_IWInterfaceName(String iwid) {
		String temp = _p.getProperty("OIIWInterfaceName");
		return temp + "_" + iwid;
	}

	public static int getIWCount() {
		String temp = _p.getProperty("IW_COUNT");
		return parseInt(temp, GlobalVars.DEFAULT_IW_COUNT);
	}

	public static String[] getIWIDs() {
		int count = getIWCount();
		String[] temp = new String[count];
		for (int i = 0; i < count; i++) {
			String property_name = "IW" + i;
			temp[i] = _p.getProperty(property_name);
		}
		return temp;
	}

	public static String getAlarmFilterConfigFileName() {
		return _p.getProperty("Alarm_Filter_Config_File_Name");
	}

	public static String getAlertFilterConfigFileName() {
		return _p.getProperty("Alert_Filter_Config_File_Name");
	}

	public static int getIWTimeoutLength() {
		String temp = _p.getProperty("IW_Timeout");
		return parseInt(temp, 10);
	}

	public static int getT3Length() {
		String temp = _p.getProperty("T3");
		return parseInt(temp, 900);
	}
//	@Deprecated
//	public static int getFallbackBroadcastSleepTime() {
//		String temp = _p.getProperty("FALLBACK_BROADCAST_SLEEP_TIME");
//		return parseInt(temp, 10);
//	}
//	@Deprecated
//	public static String getFallbackBroadcastUDPAddress() {
//		return _p.getProperty("FALLBACK_BROADCAST_UDP_ADDRESS", "10.66.255.255");
//	}
//	@Deprecated
//	public static String getFallbackUDPCastingMode() {
//		return _p.getProperty("FALLBACK_UDP_MODE", "broadcast"); // broadcast or multicast
//	}
//	@Deprecated
//	public static short getFallbackBroadcastUDPPort() {
//		String temp = _p.getProperty("FALLBACK_BROADCAST_UDP_PORT");
//		return parseShort(temp, (short) 2003);
//	}

	public static int getConnectionPoolSizeOpe() {
		String temp = _p.getProperty("CONNECTION_POOL_SIZE_OPE");
		return parseInt(temp, 15);
	}

	public static int getConnectionPoolSizeHist() {
		String temp = _p.getProperty("CONNECTION_POOL_SIZE_HIST");
		return parseInt(temp, 5);
	}
//	@Deprecated
//	public static int getConnectionPoolSizeOpe_FB() {
//		String temp = _p.getProperty("CONNECTION_POOL_SIZE_OPE_FB");
//		return parseInt(temp, 5);
//	}

	public static int getPMCS_TrafficMeasure_Timer_SleepTime() {
		String temp = _p.getProperty("PMCS_TrafficMeasure_Timer_SleepTime");
		return parseInt(temp, 10);
	}

	public static int getPMCS_TrafficMeasure_Timeout() {
		String temp = _p.getProperty("PMCS_TrafficMeasure_Timeout");
		return parseInt(temp, 120);
	}

	public static int getGLIDE_DataSending_Timeout() {
		String temp = _p.getProperty("GLIDE_DataSending_Timeout");
		return parseInt(temp, 120);
	}

	public static short getGLIDE_MAX_Lock_Time() {
		String temp = _p.getProperty("GLIDE_MAX_Lock_Time");
		return parseShort(temp, (short) 60); // in minutes
	}

	public static String getPIC_CODE_FILE_PATH() {
		String temp = _p.getProperty("PIC_CODE_FILE_PATH");
		return temp;
	}

	public static String getEMAS_ERROR_FILE_PREFIX() {
		return _p.getProperty("EMAS_ERROR_FILE_PREFIX");
	}

	public static String getEMAS_ERROR_FILE_PATH() {
		return _p.getProperty("EMAS_ERROR_FILE_PATH");
	}

	public static String getEMAS_ERROR_FILE_EXTENSION() {
		return _p.getProperty("EMAS_ERROR_FILE_EXTENSION");
	}

	public static String getEA_ERROR_FILE_PREFIX() {
		return _p.getProperty("EA_ERROR_FILE_PREFIX");
	}

	public static String getEA_ERROR_FILE_PATH() {
		return _p.getProperty("EA_ERROR_FILE_PATH");
	}

	public static String getEA_ERROR_FILE_EXTENSION() {
		return _p.getProperty("EA_ERROR_FILE_EXTENSION");
	}

	public static int getTSMFault_Timer_SleepTime() {
		String temp = _p.getProperty("TSMFault_Timer_SleepTime");
		return parseInt(temp, 15 * 60); // default 15 minutes
	}

	public static int getEMASOrGLIDE() {
		String temp = _p.getProperty("EMAS_OR_GLIDE", "0");
		return parseInt(temp, 0);
	}
//	@Deprecated
//	public static int getFALLBACK_CONNECTION_CHECK_PERIOD() {
//		String temp = _p.getProperty("FALLBACK_CONNECTION_CHECK_PERIOD");
//		return parseInt(temp, 300);
//	}

	public static int getName_Server_Checking_Period() {
		String temp = _p.getProperty("Name_Server_Checking_Period");
		return parseInt(temp, 60);
	}

	public static int getTraffic_Measure_Update_Period() {
		String temp = _p.getProperty("Traffic_Measure_Update_Period");
		return parseInt(temp, 120);
	}

	public static int getJEye1TimeOut() {
		String temp = _p.getProperty("JEye1TimeOut");
		return parseInt(temp, 360);
	}

	public static int getJEye3TimeOut() {
		String temp = _p.getProperty("JEye3TimeOut");
		return parseInt(temp, 120);
	}

	public static int getERPTimeOut() {
		String temp = _p.getProperty("ERPTimeOut");
		return parseInt(temp, 360);
	}

	public static int getTrafficScanTimeOut() {
		String temp = _p.getProperty("TrafficScanTimeOut");
		return parseInt(temp, 360);
	}

	public static int getRIMSROTimeOut() {
		String temp = _p.getProperty("RIMSROTimeOut");
		return parseInt(temp, 360);
	}

	public static int getTCSTimeOut() {
		String temp = _p.getProperty("TCSTimeOut");
		return parseInt(temp, 360);
	}

	public static Set<String> getGlide_Manual_Clear_AlarmType() {
		String temp = _p.getProperty("Glide_Manual_Clear_AlarmType", "");
		StringTokenizer st = new StringTokenizer(temp, "|");
		Set<String> codes = new HashSet<String>();
		while (st.hasMoreTokens()) {
			codes.add(st.nextToken());
		}
		return codes;
	}

	public static int getAnticipated_IR_Notify_Time() {
		String temp = _p.getProperty("Anticipated_IR_Notify_Time");
		return parseInt(temp, 900);
	}

	public static String getDefaultOpeStatus() {
		String temp = _p.getProperty("DefaultOpeStatus", "0");
		if (temp != null) {
			return temp;
		} else {
			Exception e = new Exception("DefaultOpeStatus Not Defined, 0 Will Be Used");
			ErrorHandling.MiscError(e);
			return "0";
		}
	}

	public static String getEndTimeFileName() {
		String temp = _p.getProperty("EndTimeFileName", "./oieendtime");
		return temp;
	}

	public static String getStartTimeFileName() {
		String temp = _p.getProperty("StartTimeFileName", "./oiestarttime");
		return temp;
	}

	public static int getIPTimeoutLength() {
		String temp = _p.getProperty("IPTimeoutLength");
		return parseInt(temp, 60);
	}

	public static int getAPSleepLength() {
		String temp = _p.getProperty("APSleepLength");
		return parseInt(temp, 6);
	}

	public static int getAPRequestTimeoutLength() {
		String temp = _p.getProperty("APRequestTimeoutLength");
		return parseInt(temp, 30);
	}

	public static int getAPReceiveTimeoutLength() {
		String temp = _p.getProperty("APReceiveTimeoutLength");
		return parseInt(temp, 30);
	}

	public static int getAPMergeTimeoutLength() {
		String temp = _p.getProperty("APMergeTimeoutLength");
		return parseInt(temp, 30);
	}

	public static String getIPLogFilePrefix() {
		return _p.getProperty("IPLogFilePrefix", "./IPLog_");
	}

	public static String getIPLogFileSuffix() {
		return _p.getProperty("IPLogFileSuffix", ".txt");
	}

	public static String getEMASDFileName() {
		return _p.getProperty("EMASDFileName", "../emasd");
	}

	public static int getRIMSGIS_ServerPort() {
		String temp = _p.getProperty("RIMSGIS_ServerPort");
		return parseInt(temp, 2525);
	}

	public static int getMemMonitorTime() {
		String temp = _p.getProperty("MemMonitorTime");
		return parseInt(temp, 120);
	}

	public static boolean getIPSendout() {
		String temp = _p.getProperty("IPSendout");
		return parseBoolean(temp, false);
	}

	public static int getMaximumEventDelayTime() {
		String temp = _p.getProperty("MaximumEventDelayTime");
		return parseInt(temp, 4);
	}

	public static boolean getSendTestEvent() {
		String temp = _p.getProperty("SendTestEvent", "false");
		return temp.equalsIgnoreCase("true");
	}

	public static boolean isEventChannelDebugMode() {
		return parseBoolean(_p.getProperty("EventChannelDebugMode"), false);
	}

	public static boolean isEventChannelDebugMode_RT() {
		return parseBoolean(_p.getProperty("EventChannelDebugMode_RT"), false);
	}

	public static boolean isEventChannelDebugMode_PMCS() {
		return parseBoolean(_p.getProperty("EventChannelDebugMode_PMCS"), false);
	}

	public static String getFaultCoordinator() {
		return _p.getProperty("FaultCoordinator", "iw7");
	}

	public static int getWorkOrder72hrBufferTime() {
		String temp = _p.getProperty("WorkOrder72hrBufferTime");
		return parseInt(temp, 72 * 60 * 60);
	}

	public static String getDupAlarmCheckTime() {
		return _p.getProperty("DupAlarmCheckTime", "23:00:00");
	}

	public static int getPMCS_EA_TrafficMeasure_Timer_SleepTime() {
		String temp = _p.getProperty("PMCS_EA_TrafficMeasure_Timer_SleepTime");
		return parseInt(temp, 10);
	}

	public static int getPMCS_EA_TrafficMeasure_Timeout() {
		String temp = _p.getProperty("PMCS_EA_TrafficMeasure_Timeout");
		return parseInt(temp, 120);
	}

	public static int getTreadPoolSize() {
		String temp = _p.getProperty("Thread_Pool_Size");
		return parseInt(temp, 20);
	}

	/**
	 * any <class_id>_<attributetype> in this set will be discarded
	 * 
	 * @return Set
	 */
	public static Set<String> getRTAttributeFilter() {
		Set<String> set = new HashSet<String>();
		String temp = _p.getProperty("RTAttributeFilter");
		if (temp != null) {
			StringTokenizer st = new StringTokenizer(temp, "|");
			while (st.hasMoreTokens()) {
				set.add(st.nextToken());
			}
		}
		return set;
	}

	/**
	 * any <class_id>_<attributetype> in this set Event will be discarded
	 * 
	 * @return Set version 6.12
	 */
	public static Set<String> getRTAttributeFilterEvent() {
		Set<String> set = new HashSet<String>();
		String temp = _p.getProperty("RTAttributeFilterEvent");
		if (temp != null) {
			StringTokenizer st = new StringTokenizer(temp, "|");
			while (st.hasMoreTokens()) {
				set.add(st.nextToken());
			}
		}
		return set;
	}

	public static String getORBDefaultInitRef() {
		String orb = _p.getProperty("ORBDefaultInitRef");
		String nshost = System.getProperty("NameServerAddress");
		if (nshost != null) {
			String oldNshost = _p.getProperty("NameServerAddress");
			orb = orb.replaceAll(oldNshost, nshost);
		}
		log.debug("ORBDefaultInitRef:" + orb);
		return orb;
	}

	public static int getMapping_Table_Check_Period() {
		String temp = _p.getProperty("Mapping_Table_Check_Period");
		return parseInt(temp, 3600);
	}

	public static String getJEye3_OIInterfaceName() {
		return _p.getProperty("JEye3_OIInterfaceName");
	}

	public static int getDEM_Traffic_Measure_Fused_Timeout() {
		String temp = _p.getProperty("DEM_Traffic_Measure_Fused_Timeout");
		return parseInt(temp, 120);
	}

	public static long getKPE_IR_Finished_ReserveTime() {
		String temp = _p.getProperty("KPE_IR_Finished_ReserveTime");
		return parseInt(temp, 864000);// 10 day=10*24hr=10*1440min=10*68400sec
	}

	public static int getORBRoundTripTimeout_IW() {
		String temp = _p.getProperty("ORBRoundTripTimeout_IW");
		return parseInt(temp, 10);
	}

	public static String getST_ERROR_FILE_PREFIX() {
		return _p.getProperty("ST_ERROR_FILE_PREFIX");
	}

	public static String getST_ERROR_FILE_PATH() {
		return _p.getProperty("ST_ERROR_FILE_PATH");
	}

	public static String getST_ERROR_FILE_EXTENSION() {
		return _p.getProperty("ST_ERROR_FILE_EXTENSION");
	}

	// added ver 6.23 by H.B.
	public static float getTTDThresholdMaxFactor() {
		String temp = _p.getProperty("TTDTHRESHOLD_MAX_FACTOR");
		return parseFloat(temp, 1F);
	}

	// added ver 6.23 by H.B.
	public static float getTTDThresholdMinFactor() {
		String temp = _p.getProperty("TTDTHRESHOLD_MIN_FACTOR");
		return parseFloat(temp, 0.5F);
	}

	public static boolean getVMSMonitoringFlag() {
		return parseBoolean("VMSMonitoring", true);
	}

	public static boolean getGLIDEDetectCountIntervalAdjust() {
		String temp = _p.getProperty("GLIDEDetectCountIntervalAdjust", "true");
		return temp.equalsIgnoreCase("true");
	}

	public static int getEaLinkRecoverySleepMins() {
		return parseInt(_p.getProperty("EaLinkRecoverySleepMins"), 60);
	}

	public static int getEaLinkRecoveryTimeoutMins() {
		return parseInt(_p.getProperty("EaLinkRecoveryTimeoutMins"), 60);
	}

	public static int getEA_EqtStatus_Buffer_SleepTime() {
		String temp = _p.getProperty("EA_Equip_Status_Buffer_SleepTime");
		return parseInt(temp, 3600); // default 1 hour
	}

	public static boolean getIsTestEA() {
		String temp = _p.getProperty("Is_EA_Test");
		return parseBoolean(temp, true);
	}

	public static String getAm_peak_start_time() {
		return _p.getProperty("am_peak_start_time");
	}

	public static String getAm_peak_end_time() {
		return _p.getProperty("am_peak_end_time");
	}

	public static String getPm_peak_start_time() {
		return _p.getProperty("pm_peak_start_time");
	}

	public static String getPm_peak_end_time() {
		return _p.getProperty("pm_peak_end_time");
	}

	public static int getNo_det_count_duration() {
		String temp = _p.getProperty("no_det_count_duration");
		return parseInt(temp, 60); // default 1 minute
	}

	public static int getNo_ucd_count_duration() {
		String temp = _p.getProperty("no_ucd_count_duration");
		return parseInt(temp, 60); // default 1 minute
	}

	public final static String getEaFullGraphicFontFile() {
		return _p.getProperty("EaFullGraphicFontFile");
	}

	public final static String getFullGraphicEaPath() {
		return _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_PATH") + _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_EA");
	}

	public final static String getFullGraphicEmasPath() {
		return _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_PATH") + _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_EMAS");
	}

	public final static String getFullGraphicKpePath() {
		return _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_PATH") + _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_KPE");
	}

	public final static String getFullGraphicStAvmsPath() {
		return _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_PATH") + _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_ST_AVMS");
	}

	public final static String getFullGraphicStEvmsPath() {
		return _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_PATH") + _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_ST_EVMS");
	}

	public final static String getFullGraphicStTmdPath() {
		return _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_PATH") + _p.getProperty("FULL_GRAPHIC_VMS_PICCODE_ST_TMD");
	}

	public static int getEmasPmcsMeasureIdleThreshold() {
		String temp = _p.getProperty("EMAS_PMCS_MEASURE_IDLE_THRESHOLD");
		return parseInt(temp, 6); // default 6 seconds
	}

	public final static String getEmasTrafficAlertSftpIp() {
		return _p.getProperty("EMAS_TRAFFIC_ALERT_SFTP_IP");
	}

	public final static int getEmasTrafficAlertSftpPort() {
		return parseInt(_p.getProperty("EMAS_TRAFFIC_ALERT_SFTP_PORT"), 22);
	}

	public final static String getEmasTrafficAlertSftpRemotePath() {
		return _p.getProperty("EMAS_TRAFFIC_ALERT_SFTP_REMOTE_PATH");
	}

	public final static String getEmasTrafficAlertSftpUsername() {
		return _p.getProperty("EMAS_TRAFFIC_ALERT_SFTP_USERNAME");
	}

	public final static String getEmasTrafficAlertSftpPassword() {
		return GlobalVars.decrypt(_p.getProperty("EMAS_TRAFFIC_ALERT_SFTP_PASSWORD"));
	}
}
