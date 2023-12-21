package system.globals;

public class App_DS_Constants {

	
	public static String[] seqLoginStrings = {"Username:", "Password:"};
	
	public static String[] EQPT_STATUS_CODE = {"Select Status", "AVMS_GET_DISP_MSG", "AVMS_GET_DIM_LVL", "EVMS_GET_DISP_MSG", "EVMS_GET_DIM_LVL",
												"TMD_GET_DISP_MSG", "TMD_GET_DIM_LVL", "TSD_GET_DISP_MSG", "TSD_GET_DIM_LVL", "LUS_DISP_ASP", 
												"LUS_GET_DIM_LVL", "RBBI_MSG_LIST", "RBIW_MSG_LIST", "PLC"}; 
	
	/* Displays all the Equipment Status Options */
	public static String[] EQPT_STATUS_VALUES = {"Select Status", "AVMSMsgPageData", "stAVMS_CurrDimLvl", "EVMSMsgPageData", 
												 "stEVMS_CurrDimLvl", "TMDMsgPageData", "stTMD_CurrDimLvl",
												 "TSDMsgPageData", "stTSD_CurrDimLvl", "stRBBI_CurrMsg", 
												 "stRBIW_CurrMsg", "1", "0"};
	
	
	/* Selection list for the radio buttons to be displayed */
	public static Object[] ITPMS_MENU = {"ST_ITPT_Logout", "ST_ITPT_End_Of_InitialSending", "ST_ITPT_Traffic_Measure", "ST_ITPT_Traffic_Measure_5min",
											"ST_ITPT_Equip_Status", "ST_ITPT_Equip_Status_InitialAll", "ST_ITPT_Tech_Alarm", "ST_ITPT_TechAlarm_Pending",
											"ST_ITPT_Reading_Alarm", "ST_ITPT_ReadingAlarm_Pending", "ST_ITPT_Plant_Reading", "ST_ITPT_Traffic_Alert", 
											"ST_ITPT_TrafficAlert_Pending",  "ST_ITPT_RemoteCtrl_Resp", "ST_ITPT_SystemSettings_Update", "ST_ITPT_TunnelStatus_Update"};
	
	
	public static Object[] CORBA_MENU = {"ITRANSPORT MENU", 
											new Object[] {"ITPMS TO ITPT MENU","ST_ITPT_Login","ST_ITPT_Logout","ST_ITPT_Ping",
										 	new Object[] {"ST_ITPT_Traffic_Measure", "TrafficMeasureData"},
										 	new Object[] {"ST_ITPT_Traffic_Measure_5min", "TrafficMeasureData"},
										 	new Object[] {"ST_ITPT_Equip_Status", "EquipStatusData", 
												new Object[] {"Status Value", "AVMSMsgPageData", "stAVMS_CurrDimLvl",
														  "EVMSMsgPageData", "stEVMS_CurrDimLvl", "TMDMsgPageData", "stTMD_CurrDimLvl",
														  "TSDMsgPageData", "stTSD_CurrDimLvl", "stRBBI_CurrMsg", "stRBIW_CurrMsg","PLC Slave"}},
											"ST_ITPT_Equip_Status_InitialAll",
										    new Object[] {"ST_ITPT_Tech_Alarm", "TechAlarmData"},
										    new Object[] {"ST_ITPT_TechAlarm_Pending", "TechAlarmData"},
										    new Object[] {"ST_ITPT_Reading_Alarm", "ReadingAlarmData"},
										    new Object[] {"ST_ITPT_ReadingAlarm_Pending", "ReadingAlarmData"},
										    new Object[] {"ST_ITPT_Plant_Reading", "PlantReadingData"},
										 	new Object[] {"ST_ITPT_Traffic_Alert", "TrafficAlertData"},
										 	new Object[] {"ST_ITPT_TrafficAlert_Pending", "TrafficAlertData"},
										 	"ST_ITPT_End_Of_InitialSending", "ST_ITPT_RemoteCtrl_Resp",
										 	"ST_ITPT_SystemSettings_Update", "ST_ITPT_TunnelStatus_Update"}};

}
