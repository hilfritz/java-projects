// MainFrm.cpp : implementation of the CMainFrame class
//
// ------------------------------------------------------------------------- //
// File: MainFrm.cpp
//
// Objective: Visual C++ CMainFrame class implementation
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : Yinghe 01/10/2004 :Distinguish between zone base and non-zone based operator
//            Yang xiaobo 01/10/2005
//
// Remarks	:
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"

#include "ElsListView.h"
#include "SvrListenSock.h"
#include "SvrConnectedSock.h"
#include "AvalancheDlg.h"
#include "ThumbnailDlg.h"
#include "TtdThresholdDlg.h"
#include "ELSID2IRID.h"

#include "MainFrm.h"
#include "FaxTemplateForm.h"
#include "MessagingSvcDlg.h"
#include "StatusControl.h"
#include "StatusStatic.h"

#include "TechAlarmView.h"
#include "TrafficAlertCfgDlg.h"
#include "TrafficAlertHandling.h"
#include "IRLabelCfg.h"
#include "EquipEditCtrlDlg.h"
#include "ForceUserLogout.h"
#include "IWErrorLog.h"
#include "ElsAllView.h"

#include "ConfirmModeSwitchDlg.h"
#include "UserCheckDlg.h"
#include "PrntScreen.h"
#include "UnblockUserDlg.h"
#include "IWPwdPolicyDlg.h"

#include "UMHSelEquipment.h"
#include "UMHSelEA.h"
#include "UMHSelItpt.h"
#include "UMHCallInDlg.h"
#include "UMHSeleGLIDESiteID.h"
#include <sys/timeb.h>
#include "UMHDuplicateAlarmDlg.h"
#include "CCMUMHData.h"

#include "ProgressWnd.h"

#include "UMHSelJeye.h"

#include "UMHSelST.h"
#include "UMHSelFCT.h"       //WangDa added for WVT version
#include "UMHSelWVI.h"		//WangDa added for WVT version
#include "UMHSelSGT.h"		//WangDa added for WVT version
#include "ZoneManager.h"

#include "ReadingView.h"
#include "Els3JunctionDlg.h"

#include "TechnicalAlarmHandling.h"
#include "ReadingAlarmHandling.h"
#include "MiscHandling.h"

#include "ProtocolRx.h"
#include "SocketRx.h"
#include "SocketDx.h"
#include "SocketTx.h"
#include "Telnet.h"
#include "EquipIdParser.h"

#include "MessengerDlg.h"
#include "MessengerHandling.h"
#include "MessageLogDlg.h"

#include "FBServerSelDlg.h"
#include "ConfigFile.h"
#include "VmsTemplateLoader.h"
#include "VmsTemplateLoaderDB.h"

using namespace std;
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

//version 6.15 take off timer of ping oie
//#define TIMER_PING_OIE				100
#define TIMER_GET_SYSTEM_STATUS		101
#define TIMER_RETREIVE_EVENT		102
//#define TIMER_PING_GIS				103   // take off version 6.14
#define TIMER_RETRIEVE_OPE_ALARM	104

#define TIMER_CLEAR_ALERT	105
#define TIMER_CLEAR_TECH_ALARM	106
#define TIMER_CLEAR_READING_ALARM	107
#define TIMER_UPDATE_ELS_ID 108
#define TIMER_ASK_RESTART_CCM 109

#define TIME_OUT_INTERVAL_2	60000	//*YL*

// Statusbar Location

#define CORBA_CONNECTION_LOCATION    1
#define EMAS_STATUS_LOCATION         3
#define GLIDE_STATUS_LOCATION        7
#define UMH_STATUS_LOCATION          9

#define KPE_STATUS_LOCATION          11
#define ST_STATUS_LOCATION           13

#define TAGGING_STATUS_LOCATION      15
#define FIRE_PLAN_STATUS_LOCATION    16

const CString SIMULATION_PATH = "C:\\tt0103\\SIMSecureFTP\\runSIMSecureFTP_DIW.bat";

#define EWAY_AID_FLAG             true
#define ART_AID_FLAG              false

enum CURRENT_IFM_STATUS
{
	IFM_DOWN = 0,
	IFM_UP,
	IFM_MANUAL,
	IFM_AUTO
};

enum TOOLBAR_POS
{
	VEN_NE = 1,
	VEN_NW,
	VEN_SE,
	VEN_SW,
	VEN_FCT
};

// const int FIRE_PLAN_TEXT_POS = 9;
CStatusStatic c_HealthStatusIcon;
CStatusStatic c_EMASHealthStatusIcon;
CStatusStatic c_EAHealthStatusIcon;
CStatusStatic c_GLIDEHealthStatusIcon;
CStatusStatic c_UMHHealthStatusIcon;
CStatusStatic c_ServerHealthStatusIcon;
CStatusStatic c_STHealthStatusIcon;
CStatusStatic c_KPEHealthStatusIcon;

int nGisTriggerEqCtl = 0;
int nGisTriggerJunctionCtl = 0;
int nReSendTriggerEqCtl = 0;

IMPLEMENT_DYNAMIC(CMainFrame, CMDIFrameWnd)

	BEGIN_MESSAGE_MAP(CMainFrame, CMDIFrameWnd)
	ON_WM_INITMENU()
	//{{AFX_MSG_MAP(CMainFrame)
	ON_WM_SYSCOMMAND()
	ON_WM_CREATE()
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ACCIDENT, OnEventsElsCreateAccident)
	ON_COMMAND(ID_EVENTS_ELS_VIEWEDIT, OnEventsElsViewEdit)
	ON_COMMAND(ID_EQP_CTL_CAMERA, OnEqpCtlCamera)
	ON_COMMAND(ID_BUTTON_MAP, OnButtonMap)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_UNATTENDEDVEHICLE, OnEventsElsCreateUnattendedvehicle)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_VEHICLEBREAKDOWN, OnEventsElsCreateVehiclebreakdown)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_OBSTACLES, OnEventsElsCreateObstacles)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_SLOWTRAFFIC, OnEventsElsCreateSlowtraffic)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ROADWORKS, OnEventsElsCreateRoadworks)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_WEATHER, OnEventsElsCreateWeather)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ROADBLOCK, OnEventsElsCreateRoadblock)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_MISCELLANEOUS, OnEventsElsCreateMiscellaneous)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_DIVERSION, OnEventsElsCreateDiversion)
	ON_COMMAND(ID_EVENTS_EQUIPMENTCONTROL, OnEventsEquipmentControl)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ART_ACCIDENT, OnEventsElsCreateArtAccident)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ART_VEHICLEBREAKDOWN, OnEventsElsCreateArtVehiclebreakdown)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ART_UNATTENDEDVEHICLE, OnEventsElsCreateArtUnattendedvehicle)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ART_ROADWORKS, OnEventsElsCreateArtRoadworks)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ART_OBSTACLES, OnEventsElsCreateArtObstacles)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ART_SLOWTRAFFIC, OnEventsElsCreateArtSlowtraffic)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ART_WEATHER, OnEventsElsCreateArtWeather)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ART_ROADBLOCK, OnEventsElsCreateArtRoadblock)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ART_MISCELLANEOUS, OnEventsElsCreateArtMiscellaneous)
	ON_COMMAND(ID_EVENTS_ELS_CREATE_ART_DIVERSION, OnEventsElsCreateArtDiversion)
	ON_COMMAND(ID_EVENTS_TRAFFICALERT, OnEventsTrafficalert)
	ON_COMMAND(ID_HISTORY_TRAFFICALERT, OnHistoryTrafficAlert)
	ON_COMMAND(ID_CFG_PMCS_TAG, OnCfgPmcsTag)
	ON_COMMAND(ID_CFG_PICTOGRAM, OnCfgPictogram)
	ON_COMMAND(ID_HISTORY_OPERATORCOMMAND, OnHistoryOperatorcommand)
	ON_COMMAND(ID_HIS_TECH_ALARM, OnHisTechAlarm)
	ON_COMMAND(ID_FILE_NEW, OnFileNew)
	ON_WM_MOVING()
	ON_WM_SIZING()
	ON_COMMAND(ID_SESSION_LOGOUT, OnSessionLogout)
	ON_COMMAND(ID_EVENTS_TECHNICALALARM_TECHNICALALARM, OnEventsTechnicalalarmTechnicalalarm)
	ON_COMMAND(ID_EVENTS_TECHNICALALARM_READINGMEASURE, OnEventsTechnicalalarmReadingmeasure)
	ON_COMMAND(ID_EVENTS_ACTIONPLAN_PREDEFINEDPLAN, OnEventsActionplanPredefinedplan)
	ON_COMMAND(ID_EVENTS_ACTIONPLAN_IMPLEMENT, OnEventsActionplanImplement)
	ON_COMMAND(ID_CONFIGURATION_AVALANCHE, OnConfigurationAvalanche)
	ON_COMMAND(ID_CONFIGURATION_TTDTHRESHOLD, OnConfigurationTtdthreshold)
	ON_COMMAND(ID_CONFIGRATION_MODE_MANUAL, OnConfigrationModeManual)
	ON_UPDATE_COMMAND_UI(ID_CONFIGRATION_MODE_MANUAL, OnUpdateConfigrationModeManual)
	ON_COMMAND(ID_CONFIGRATION_MODE_AUTOMATIC, OnConfigrationModeAutomatic)
	ON_UPDATE_COMMAND_UI(ID_CONFIGRATION_MODE_AUTOMATIC, OnUpdateConfigrationModeAutomatic)
	ON_COMMAND(ID_CONFIGRATION_MODE_FALLBACK, OnConfigrationModeFallback)
	ON_UPDATE_COMMAND_UI(ID_CONFIGRATION_MODE_FALLBACK, OnUpdateConfigrationModeFallback)
	ON_COMMAND(ID_EVENTS_JUNCTIONCTRL, OnEventsJunctionCtrl)
	ON_COMMAND(ID_CFG_FAXEVENTINFO, OnCfgFaxeventinfo)
	ON_COMMAND(ID_CFG_FAXRECIPIENTS_ADDRBK, OnCfgFaxrecipientsAddrbk)
	ON_COMMAND(ID_CONFIGURATION_IRLABEL, OnCfgIRLabel)
	ON_COMMAND(ID_CONFIGURATION_VMSDEFAULTMESSAGE, OnConfigurationVmsdefaultmessage)
	ON_COMMAND(ID_CFG_USER_PROFIEL, OnCfgUserProfile)
	ON_COMMAND(ID_EVENTS_NEWFAX, OnEventsNewfax)
	ON_COMMAND(IDC_RELOADPROPERTYFILE, OnReloadpropertyfile)
	ON_WM_SIZE()
	ON_WM_TIMER()
	ON_COMMAND(ID_CFG_CHANGE_USER_PWD, OnCfgChangeUserPwd)
	ON_COMMAND(ID_EVENTS_NEWMESSAGE, OnEventsNewMessage)
	ON_COMMAND(ID_CFG_VMS_LIB_CONFIG, OnCfgVmsLibConfig)
	ON_COMMAND(ID_CFG_VMS_LIB_EXPORT, OnCfgVmsLibExport)
	ON_COMMAND(ID_CFG_VMS_LIB_IMPORT, OnCfgVmsLibImport)
	ON_UPDATE_COMMAND_UI(ID_CONFIGURATION_TTDTHRESHOLD, OnUpdateConfigurationTtdthreshold)
	ON_COMMAND(IDC_FORCE_LOGOUT, OnForceLogout)
	ON_UPDATE_COMMAND_UI(ID_CFG_USER_PROFIEL, OnUpdateCfgUserProfiel)
	ON_UPDATE_COMMAND_UI(ID_CFG_PICTOGRAM, OnUpdateCfgPictogram)
	ON_UPDATE_COMMAND_UI(ID_CONFIGURATION_AVALANCHE, OnUpdateConfigurationAvalanche)
	ON_UPDATE_COMMAND_UI(ID_CONFIGURATION_VMSDEFAULTMESSAGE, OnUpdateConfigurationVmsdefaultmessage)
	ON_UPDATE_COMMAND_UI(ID_CFG_PMCS_TAG, OnUpdateCfgPmcsTag)
	ON_UPDATE_COMMAND_UI(ID_CFG_VMS_LIB_CONFIG, OnUpdateCfgVmsLibConfig)
	ON_UPDATE_COMMAND_UI(ID_CFG_VMS_LIB_EXPORT, OnUpdateCfgVmsLibExport)
	ON_UPDATE_COMMAND_UI(ID_CFG_VMS_LIB_IMPORT, OnUpdateCfgVmsLibImport)
	ON_UPDATE_COMMAND_UI(ID_CONFIGURATION_IRLABEL, OnUpdateConfigurationIrlabel)
	ON_UPDATE_COMMAND_UI(ID_CFG_FAXEVENTINFO, OnUpdateCfgFaxeventinfo)
	ON_UPDATE_COMMAND_UI(ID_CFG_FAXRECIPIENTS_ADDRBK, OnUpdateCfgFaxrecipientsAddrbk)
	ON_UPDATE_COMMAND_UI(ID_CFG_FAXSERVERPROPERTIES, OnUpdateCfgFaxserverproperties)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ACTIONPLAN_PREDEFINEDPLAN, OnUpdateEventsActionplanPredefinedplan)
	ON_UPDATE_COMMAND_UI(ID_HIS_TECH_ALARM, OnUpdateHisTechAlarm)
	ON_UPDATE_COMMAND_UI(ID_HISTORY_OPERATORCOMMAND, OnUpdateHistoryOperatorcommand)
	ON_UPDATE_COMMAND_UI(ID_HISTORY_TRAFFICALERT, OnUpdateHistoryTrafficalert)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_TRAFFICALERT, OnUpdateEventsTrafficalert)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_TECHNICALALARM_TECHNICALALARM, OnUpdateEventsTechnicalalarmTechnicalalarm)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_TECHNICALALARM_READINGMEASURE, OnUpdateEventsTechnicalalarmReadingmeasure)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_NEWFAX, OnUpdateEventsNewfax)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_JUNCTIONCTRL, OnUpdateEventsJunctionctrl)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_EQUIPMENTCONTROL, OnUpdateEventsEquipmentcontrol)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_VIEWEDIT, OnUpdateEventsElsViewedit)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_WEATHER, OnUpdateEventsElsCreateWeather)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_VEHICLEBREAKDOWN, OnUpdateEventsElsCreateVehiclebreakdown)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_UNATTENDEDVEHICLE, OnUpdateEventsElsCreateUnattendedvehicle)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_SLOWTRAFFIC, OnUpdateEventsElsCreateSlowtraffic)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ROADWORKS, OnUpdateEventsElsCreateRoadworks)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ROADBLOCK, OnUpdateEventsElsCreateRoadblock)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_OBSTACLES, OnUpdateEventsElsCreateObstacles)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_MISCELLANEOUS, OnUpdateEventsElsCreateMiscellaneous)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_DIVERSION, OnUpdateEventsElsCreateDiversion)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ART_WEATHER, OnUpdateEventsElsCreateArtWeather)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ART_VEHICLEBREAKDOWN, OnUpdateEventsElsCreateArtVehiclebreakdown)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ART_UNATTENDEDVEHICLE, OnUpdateEventsElsCreateArtUnattendedvehicle)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ART_SLOWTRAFFIC, OnUpdateEventsElsCreateArtSlowtraffic)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ART_ROADWORKS, OnUpdateEventsElsCreateArtRoadworks)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ART_ROADBLOCK, OnUpdateEventsElsCreateArtRoadblock)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ART_OBSTACLES, OnUpdateEventsElsCreateArtObstacles)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ART_MISCELLANEOUS, OnUpdateEventsElsCreateArtMiscellaneous)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ART_DIVERSION, OnUpdateEventsElsCreateArtDiversion)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ART_ACCIDENT, OnUpdateEventsElsCreateArtAccident)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ELS_CREATE_ACCIDENT, OnUpdateEventsElsCreateAccident)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_ACTIONPLAN_IMPLEMENT, OnUpdateEventsActionplanImplement)
	ON_UPDATE_COMMAND_UI(IDC_FORCE_LOGOUT, OnUpdateForceLogout)
	ON_UPDATE_COMMAND_UI(IDC_RELOADPROPERTYFILE, OnUpdateReloadpropertyfile)
	ON_COMMAND(IDC_MODE_SWITCHING, OnModeSwitching)
	ON_UPDATE_COMMAND_UI(IDC_MODE_SWITCHING, OnUpdateModeSwitching)
	ON_UPDATE_COMMAND_UI(ID_HISTORY_IR, OnUpdateHistoryIr)
	ON_COMMAND(ID_HISTORY_IR, OnHistoryIr)
	ON_UPDATE_COMMAND_UI(ID_CFG_CHANGE_USER_PWD, OnUpdateCfgChangeUserPwd)
	ON_COMMAND(IDC_PCM_AUTO, OnPcmAuto)
	ON_UPDATE_COMMAND_UI(IDC_PCM_AUTO, OnUpdatePcmAuto)
	ON_COMMAND(IDC_PCM_MANUAL, OnPcmManual)
	ON_UPDATE_COMMAND_UI(IDC_PCM_MANUAL, OnUpdatePcmManual)
	ON_COMMAND(IDC_LAUNCH_GIS, OnLaunchGis)
	ON_UPDATE_COMMAND_UI(IDC_LAUNCH_GIS, OnUpdateLaunchGis)
	ON_COMMAND(IDC_TB_NE, OnTbNe)
	ON_UPDATE_COMMAND_UI(IDC_TB_NE, OnUpdateTbNe)
	ON_COMMAND(IDC_TB_NW, OnTbNw)
	ON_UPDATE_COMMAND_UI(IDC_TB_NW, OnUpdateTbNw)
	ON_COMMAND(IDC_TB_SE, OnTbSe)
	ON_UPDATE_COMMAND_UI(IDC_TB_SE, OnUpdateTbSe)
	ON_COMMAND(IDC_TB_SW, OnTbSw)
	ON_UPDATE_COMMAND_UI(IDC_TB_SW, OnUpdateTbSw)
	ON_UPDATE_COMMAND_UI(ID_EVENTS_NEWMESSAGE, OnUpdateEventsNewmessage)
	ON_COMMAND(IDC_TB_ALL, OnTbAll)
	ON_COMMAND(IDC_START_EX_AID, OnStartAid)
	ON_UPDATE_COMMAND_UI(IDC_START_EX_AID, OnUpdateStartAid)
	ON_COMMAND(ID_HISTORY_EQUIPMENT_STATUS, OnHistoryEquipmentStatus)
	ON_UPDATE_COMMAND_UI(ID_HISTORY_EQUIPMENT_STATUS, OnUpdateHistoryEquipmentStatus)
	ON_COMMAND(IDC_START_ART_AID, OnStartArtAid)
	ON_UPDATE_COMMAND_UI(IDC_START_ART_AID, OnUpdateStartArtAid)
	ON_COMMAND(ID_HIS_READ_ALARM, OnHisReadAlarm)
	ON_COMMAND(ID_FILE_PRINT_SCREEN, OnFilePrint)
	ON_COMMAND(ID_PRINT_ACTIVE_WINDOW, OnPrintActiveWindow)
	ON_COMMAND(ID_EVENTS_ELS_SEARCH, OnEventsElsSearch)
	ON_COMMAND(ID_CFG_UNBLOCK_USER, OnCfgUnblockUser)
	ON_UPDATE_COMMAND_UI(ID_CFG_UNBLOCK_USER, OnUpdateCfgUnblockUser)
	ON_COMMAND(ID_CFG_IW_PWD_POLICY, OnCfgIwPwdPolicy)
	ON_UPDATE_COMMAND_UI(ID_CFG_IW_PWD_POLICY, OnUpdateCfgIwPwdPolicy)
	ON_COMMAND(IDS_MENU_ITEM_PRT_WINDOW, OnMenuItemPrtWindow)
	ON_COMMAND(IDC_OPE_STATUS_VIEW, OnOpeStatusView)
	ON_COMMAND(IDC_OPE_STATUS_VIEW_KPE, OnOpeStatusViewKpe)
	ON_UPDATE_COMMAND_UI(IDC_OPE_STATUS_VIEW, OnUpdateOpeStatusView)
	ON_UPDATE_COMMAND_UI(IDC_OPE_STATUS_VIEW_KPE, OnUpdateOpeStatusViewKpe)
	ON_COMMAND(IDC_WORKORDER, OnWorkorder)
	ON_UPDATE_COMMAND_UI(IDC_WORKORDER, OnUpdateWorkorder)
	ON_COMMAND(IDC_72HOURWORKORDER, On72hourworkorder)
	ON_UPDATE_COMMAND_UI(IDC_72HOURWORKORDER, OnUpdate72hourworkorder)
	ON_COMMAND(IDC_HIST_WORK_ORDER, OnHistWorkOrder)
	ON_UPDATE_COMMAND_UI(IDC_HIST_WORK_ORDER, OnUpdateHistWorkOrder)
	ON_COMMAND(IDC_CREATE_UMH_EMAS_ALARM, OnCreateUmhEmasAlarm)
	ON_UPDATE_COMMAND_UI(IDC_CREATE_UMH_EMAS_ALARM, OnUpdateCreateUmhEmasAlarm)
	ON_COMMAND(IDC_CREATE_UMH_GLIDE_ALARM, OnCreateUmhGlideAlarm)
	ON_UPDATE_COMMAND_UI(IDC_CREATE_UMH_GLIDE_ALARM, OnUpdateCreateUmhGlideAlarm)
	ON_COMMAND(ID_PRINT_IR, OnPrintIr)
	ON_COMMAND(ID_PRINT_IR_PREVIEW, OnPrintIrPreview)
	ON_COMMAND(IDC_LAUNCH_SIMULATION, OnLaunchSimulation)
	ON_UPDATE_COMMAND_UI(IDC_LAUNCH_SIMULATION, OnUpdateLaunchSimulation)
	ON_COMMAND(IDC_CREATE_UMH_JEYE_ALARM, OnCreateUmhJeyeAlarm)
	ON_UPDATE_COMMAND_UI(IDC_CREATE_UMH_JEYE_ALARM, OnUpdateCreateUmhJeyeAlarm)
	ON_COMMAND(IDC_CREATE_UMH_FCT_ALARM, OnCreateUmhFctAlarm)
	ON_UPDATE_COMMAND_UI(IDC_CREATE_UMH_FCT_ALARM, OnUpdateCreateUmhFctAlarm)
	ON_COMMAND(ID_CFG_SEND_TS_LINK_STATUS, OnCfgSendTsLinkStatus)
	ON_UPDATE_COMMAND_UI(ID_CFG_SEND_TS_LINK_STATUS, OnUpdateCfgSendTsLinkStatus)
	ON_COMMAND(ID_CFG_SEND_JEYE_LINK_STATUS, OnCfgSendJeyeLinkStatus)
	ON_UPDATE_COMMAND_UI(ID_CFG_SEND_JEYE_LINK_STATUS, OnUpdateCfgSendJeyeLinkStatus)
	ON_COMMAND(ID_CFG_SEND_FCT_LINK_STATUS, OnCfgSendFctLinkStatus)
	ON_UPDATE_COMMAND_UI(ID_CFG_SEND_FCT_LINK_STATUS, OnUpdateCfgSendFctLinkStatus)
	ON_UPDATE_COMMAND_UI(ID_INDICATOR_CONNECTION,OnUpdateServerStatusPane)
	ON_UPDATE_COMMAND_UI(ID_EMAS_HEALTH_STATUS,OnUpdateEMASStatusPane)
	ON_UPDATE_COMMAND_UI(ID_EA_HEALTH_STATUS,OnUpdateEAStatusPane)
	ON_UPDATE_COMMAND_UI(ID_GLIDE_HEALTH_STATUS,OnUpdateGLIDEStatusPane)
	ON_UPDATE_COMMAND_UI(ID_UMH_STATUS,OnUpdateUMHStatusPane)
	ON_UPDATE_COMMAND_UI(ID_KPE_HEALTH_STATUS,OnUpdateKPEStatusPane) // 2007-09-11 by H.B. KPE Version
	ON_UPDATE_COMMAND_UI(ID_ST_STATUS,OnUpdateSTStatusPane)
	ON_COMMAND(ID_CFG_PICTOGRAM_EE, OnCfgPictogramEe)
	ON_UPDATE_COMMAND_UI(ID_CFG_PICTOGRAM_EE, OnUpdateCfgPictogramEe)
	ON_UPDATE_COMMAND_UI(ID_CFG_PICTOGRAM_ST_SVMS, OnUpdateCfgPictogramSTSVMS)
	ON_COMMAND(ID_CFG_PICTOGRAM_ST_SVMS, OnCfgPictogramSTSVMS)
	ON_UPDATE_COMMAND_UI(ID_CFG_PICTOGRAM_ST_BVMS, OnUpdateCfgPictogramSTBVMS)
	ON_COMMAND(ID_CFG_PICTOGRAM_ST_EVMS, OnCfgPictogramSTEVMS)     //WangDa WVT version
	ON_UPDATE_COMMAND_UI(ID_CFG_PICTOGRAM_ST_EVMS, OnUpdateCfgPictogramSTEVMS)
//	ON_COMMAND(ID_CFG_PICTOGRAM_ST_TSD, OnCfgPictogramSTTSD)     //WangDa WVT version
//	ON_UPDATE_COMMAND_UI(ID_CFG_PICTOGRAM_ST_TSD, OnUpdateCfgPictogramSTTSD)
	ON_COMMAND(ID_CFG_PICTOGRAM_ST_BVMS, OnCfgPictogramSTBVMS)
	ON_COMMAND(IDC_TB_FCT, OnTbFCT)
	ON_UPDATE_COMMAND_UI(IDC_TB_FCT, OnUpdateTbFCT)
	ON_COMMAND(IDC_CLEAR_FIRE_MSG, OnClearFirePlanMsg)
	ON_UPDATE_COMMAND_UI(IDC_CLEAR_FIRE_MSG, OnUpdateClearFirePlanMsg)
	ON_COMMAND(IDC_OPE_STATUS_VIEW_NORT, OnOpeStatusViewNoRT)
	ON_UPDATE_COMMAND_UI(IDC_OPE_STATUS_VIEW_NORT, OnUpdateOpeStatusViewNoRT)
	ON_COMMAND(ID_CFG_PICTOGRAM_EA, OnCfgPictogramEa)
	ON_COMMAND(ID_EA_OPE_STATUS, OnEaOpeStatus)
	ON_COMMAND(ID_EA_NO_RT_STATUS, OnEaNoRtStatus)
	ON_COMMAND(IDC_CREATE_UMH_EA_ALARM, OnCreateUmhEaAlarm)
	ON_UPDATE_COMMAND_UI(IDC_CREATE_UMH_EA_ALARM, OnUpdateCreateUmhEaAlarm)
	ON_COMMAND(IDC_CREATE_UMH_ITPT_ALARM, OnCreateUmhItptAlarm)
	ON_UPDATE_COMMAND_UI(IDC_CREATE_UMH_ITPT_ALARM, OnUpdateCreateUmhItptAlarm)
	ON_COMMAND(IDC_OPENMESSENGER, OnOpenMessenger)
	ON_UPDATE_COMMAND_UI(IDC_OPENMESSENGER, OnUpdateOpenMessenger)
	ON_COMMAND(ID_MESSENGER_MESSAGELOG, OnMessageLog)
	ON_UPDATE_COMMAND_UI(ID_MESSENGER_MESSAGELOG, OnUpdateMessageLog)
	ON_COMMAND(IDC_CREATE_UMH_WVT_ALARM, OnCreateUmhWvtAlarm)                                 //WangDa added for WVT version
	ON_COMMAND(IDC_CREATE_UMH_SGT_ALARM, OnCreateUmhSgtAlarm)                                 //Zhenbiao added for SGT version
	ON_UPDATE_COMMAND_UI(IDC_CREATE_UMH_WVT_ALARM, OnUpdateCreateUmhWvtAlarm)                 //WangDa added for WVT version
	ON_UPDATE_COMMAND_UI(IDC_CREATE_UMH_SGT_ALARM, OnUpdateCreateUmhSgtAlarm)                 //Zhenbiao added for SGT version
	ON_COMMAND(IDC_RESTART_VISINOTIFY, OnRestartVisinotify)									  //WangDa added for Visinotify Restart in IW
	ON_UPDATE_COMMAND_UI(IDC_RESTART_VISINOTIFY, OnUpdateRestartVisinotify)                   //WangDa added for Visinotify Restart in IW
	//}}AFX_MSG_MAP
	// Global help commands
	ON_MESSAGE(WM_KPE_HEALTH_STATUS, Kpe_Health_Status) //KPE status
	ON_MESSAGE(WM_ST_HEALTH_STATUS, ST_Health_Status) //ST status
	ON_MESSAGE(WM_SYS_HEATH_STATUS, SYS_Heath_Status)
	ON_MESSAGE(WM_EMAS_HEALTH_STATUS, Emas_Health_Status)
	ON_MESSAGE(WM_EA_HEALTH_STATUS, EA_Health_Status)
	ON_MESSAGE(WM_GLIDE_HEALTH_STATUS, Glide_Health_Status)
	ON_MESSAGE(WM_UMH_HEALTH_STATUS, Umh_Health_Status)
	ON_MESSAGE(WM_EQUIPMENT_TAGGED,EquipmentTagged)
	ON_MESSAGE(WM_UPDATE_ELS_ID1, UPDATE_ELS_ID1)
	ON_MESSAGE(WM_UPDATE_ELS_ID2, UPDATE_ELS_ID2)
	ON_MESSAGE(WM_FIRE_PROCESS, ShowActivationPlanStatus)
	ON_MESSAGE(WM_IR_TIME_UP, AnticipatedIRTimeUp)
	ON_MESSAGE(WM_OI_REPLY_PP_STATUS, OnReceivePPReply)
	ON_MESSAGE(WM_OI_REPLY_IP_STATUS, OnReceiveIPReply)
	ON_MESSAGE(WM_OI_REPLY_AP_STATUS, OnReceiveAPReply)

	ON_MESSAGE(WM_PP_TIMER_EXPIRED, OnPPTimerExpired)
	ON_MESSAGE(WM_JET_RUNNING_STATUS, OnJetFanRunningAlarm)
	ON_MESSAGE(WM_GIS_DOWN_MSG, GisDownMsg)
	ON_MESSAGE(WM_HOTKEY,OnHotKey)

	ON_MESSAGE(WM_MODE_SWITCHING,DoModeSwitching)
	ON_MESSAGE(WM_REFRESH_TOOLBAR,RefreshToolbar)
	ON_MESSAGE(WM_SHOW_T3_INFO, ShowT3Info)
	ON_MESSAGE(WM_CORBA_CONNECTION_STATUS,CORBA_Connection_Status)
	ON_MESSAGE(WM_AID_STATUS, SetCurrentAIDStatus)
	ON_MESSAGE(WM_AP_STATUS, AP_Status_Changed)
	ON_MESSAGE(WM_MANUAL_CONTROL, IR_Manual_Control)
	ON_MESSAGE(WM_UPDATE_ELS4D_IP_STATUS,UPDATE_ELS4D_IP_STATUS)
	ON_MESSAGE(WM_IFM_STATUS,Update_IFM_Status)
	ON_MESSAGE(WM_CLOSE_ACTIVE_IR_WINDOW, CLOSE_ACTIVE_IR_WINDOW)
ON_MESSAGE(WM_CURRENT_IFM_STATUS,CurrentIFMStatus)

	ON_MESSAGE(WM_UMH_DUPLICATE_ALARM, UMHDuplicateAlarm)
	ON_MESSAGE(WM_UMH_DUPLICATE_ALARM_LIST, UMHDuplicateAlarmList)
	ON_MESSAGE(WM_POWER_AC_MODE, PowerACMode)
	ON_MESSAGE(WM_POWER_UPS_MODE, PowerUPSMode)
ON_MESSAGE(WM_POWER_BATTERY_LOW, PowerBatteryLow)

	//	ON_COMMAND(ID_HELP_FINDER, CMDIFrameWnd::OnHelpFinder)
	//	ON_COMMAND(ID_HELP, CMDIFrameWnd::OnHelp)
	ON_COMMAND(ID_HELP_FINDER, OnIWHelp)
	ON_COMMAND(ID_HELP, OnIWHelp)
	ON_COMMAND(ID_CONTEXT_HELP, CMDIFrameWnd::OnContextHelp)
ON_COMMAND(ID_DEFAULT_HELP, CMDIFrameWnd::OnHelpFinder)

END_MESSAGE_MAP()

static UINT indicators[] =
{
	IDS_INDICATOR_CONNECTION, // 0
	ID_INDICATOR_CONNECTION, // 1
	IDS_EMAS_INDICATOR, //2
	ID_EMAS_HEALTH_STATUS, //3
	IDS_EA_INDICATOR, //4
	ID_EA_HEALTH_STATUS, //5
	IDS_GLIDE_INDICATOR, //6
	ID_GLIDE_HEALTH_STATUS, //7
	IDS_UMH_INDICATOR, //8
	IDS_UMH_STATUS,//9
	IDS_KPE_INDICATOR, //10
	ID_KPE_HEALTH_STATUS,//11
	IDS_ST_INDICATOR,//12
	ID_ST_STATUS,//13
//	IDS_MCE_INDICATOR,//14			WangDa added for MCE version
//	ID_MCE_HEALTH_STATUS,//15		WangDa added for MCE version
	IDS_INDICATOR_TAGGING, //16
	ID_INDICATOR_TAGGING,  //17
	IDS_FIRE_PLAN,  //18
	ID_INDICATOR_CAPS,
	ID_INDICATOR_NUM,
	ID_INDICATOR_SCRL,
};

static UINT tooltipIndicators[] =
{
	IDS_INDICATOR_CONNECTION, // 0
	ID_INDICATOR_CONNECTION, // 1
	IDS_EMAS, //2
	ID_EMAS_HEALTH_STATUS, //3
	IDS_EA, //4
	ID_EA_HEALTH_STATUS, //5
	IDS_GLIDE, //6
	ID_GLIDE_HEALTH_STATUS, //7
	IDS_UMH, //8
	IDS_UMH_STATUS,//9
	IDS_KPE, //10
	ID_KPE_HEALTH_STATUS,//11
	IDS_ST,//12
	ID_ST_STATUS,//13
//	IDS_MCE_INDICATOR,//14		WangDa added for MCE version
//	ID_MCE_HEALTH_STATUS,//15	WangDa added for MCE version
	IDS_INDICATOR_TAGGING, //16
	ID_INDICATOR_TAGGING,  //17
	IDS_FIRE_PLAN,  //18
	ID_INDICATOR_CAPS,
	ID_INDICATOR_NUM,
	ID_INDICATOR_SCRL,
};

/////////////////////////////////////////////////////////////////////////////
// CMainFrame construction/destruction
int CMainFrame::totalNumOfEventReceived = 0;
CTime CMainFrame::previousCheckintTime = CTime::GetCurrentTime().GetTime();
CTime CMainFrame::currentChecktingTime = CTime::GetCurrentTime().GetTime();
bool CMainFrame::hasInitCounter = false;
bool CMainFrame::toCheckVisiConnectionAfterUsrLogIn = false;
CMainFrame::CMainFrame()
{
	bIFMMenu = true;
	bEAIDMenu = true;
	bAAIDMenu = true;

	bCurrentAIDStatus = false;
	bCurArtAIDStatus = false;

	//	pHisReadingAlarmDlg = NULL;

	// default status for AP is true
	bAPStatus = true;

	bCurrentFirePlan_Status = false;
	pT3InfoDialog = NULL;
	m_ReceiveUDPThread = NULL;
	bStrategyStatus= FALSE;

	for (int c=0; c<5; c++){
		bTunnelBox[c] = FALSE;
	}
	bBeaconVisible = false;
	bMainFrameVisible = false;
	pEquipCtrlAllDlg = NULL;
	pEquipEditDlg    = NULL;

	pTaggingDlg = NULL;
	pAvalancheDlg = NULL;

	// 01/06/2006 Init status should be false;
	bCurrentEmas_Status = false;
	bCurrentEA_Status = false;
	bCurrentGlide_Status = false;
	bCurrentUMH_Status = false;
	bCurrentKpe_Status = false;
	bCurrentJeye_Status = false;

	bCurrentST_Status = false;
//	bCurrentMCE_Status = false;			//WangDa added for MCE version
	bCurrentERS_Status = false; /* ver ERS */

	//////////////////////////////////////////////

	m_pScatsAccessHandler = 0L;
	m_pScatsAccessHandler = new CScatsAccess;
	m_pScatsAccessHandler->Init();

	for (int j=0; j<100; j++)
	{
		m_pActionPlanView[j] = NULL;
	}

	m_NumOfActivePP = 0;
	m_MaxActivePP = 0;
	m_NumOfActiveJC = 0;

	m_pTrafficAlertView=NULL;
	//	m_pFaultListView=NULL;
	m_pReadingView=NULL;
	m_pTechAlarmView=NULL;

	m_pTrafficAlertHis = NULL;
	m_pTechAlarmHis    = NULL;

	m_pIRListView	   = NULL;
	m_pFaxTemplateForm = NULL;

	m_pIRHis		   = NULL;
	m_pEquipStatusHis  = NULL;
	m_pOprCmdHis	   = NULL;
	m_pReadingAlarmHis = NULL;

	// UMH
	m_pHistWorkOrderView = NULL;
	m_pOPEStatusView   = NULL;
	m_pEaOPEStatusView   = NULL;
	m_pWorkOrderView   = NULL;
	m_p72HourWorkOrderView = NULL;

	m_pOPEStatusViewKpe   = NULL;
	m_pOPEStatusViewNoRT   = NULL;

	for(int i=0; i<TOTAL_BEACON; i++)
		m_pBeaconDlg[i]= NULL;

	m_pConnectedSock=NULL;
	m_pSvrListenSock=NULL;

	m_pMessengerDlg = NULL;

	m_Globe.trafficAlertFilterCode_Cur = ALERT_VIEW_FILTER_ALL;
	m_Globe.trafficAlertFilterCode_His = ALERT_VIEW_FILTER_ALL;
	bHotKey_PrtScreen = FALSE;

	m_Globe.initUserZone=1;

	//	m_pOprCmdLogDlg = NULL;

	// Glide Control added by Leong HC on Sep2003
	for (int nRegion=0; nRegion<MAX_REGION; nRegion++) {
		m_RegionDetails[nRegion].RegionID.Format("0");
		m_RegionDetails[nRegion].NumOfSites	= 0;
		for (int nSite=0; nSite<MAX_SITE; nSite++) {
			m_RegionDetails[nRegion].SiteID[nSite]	= 0;
			m_RegionDetails[nRegion].SSID[nSite]	= 0;
		}
	}

	bFBCorbaReady  = false; // If Fallback Corba is ready or not
	bReceivedPort = true;   // if Receive IP & port from UDP broadcast port
	bIFMOnOff = true; // in platform mode, IFM is default on;

	//For OPE status view
	opeStatusITS = "EMAS";

	ready2UpdateIrId = true;

	m_sshIp = "";
	m_sshUserName = "";
	m_sshPassword = "";
	m_namingServerIp = "";
	m_namingServerPort = "";

	pApp = (CIWApp *) AfxGetApp();

	//tmplLoader = new VmsTemplateLoader();
	tmplLoader = new VmsTemplateLoaderDB();
	pGISWaiting = NULL;
}

CMainFrame::~CMainFrame()
{
	for(int i=0; i<TOTAL_BEACON; i++)
	{
		delete m_pBeaconDlg[i];
	}
	delete m_pConnectedSock;
	delete m_pSvrListenSock;

	// Leong HC - 14/10
	if (m_pScatsAccessHandler != NULL) {
		m_pScatsAccessHandler->FreeDde();
		delete m_pScatsAccessHandler;
	}

	//	if (m_pOprCmdLogDlg != NULL)
	//		delete 	m_pOprCmdLogDlg;

	//	if (pHisReadingAlarmDlg != NULL)
	//		delete pHisReadingAlarmDlg;

	if (m_ReceiveUDPThread != NULL){
		try{
			if(WaitForSingleObject(m_ReceiveUDPThread->m_hThread, 5000) != WAIT_OBJECT_0)
				TerminateThread(m_ReceiveUDPThread->m_hThread, 0);
		}

		catch(...)
		{
			log.InsertExceptionError(_T("CMainFrame::~CMainFrame()"), _T("Terminate Thread"));
		}

		m_ReceiveUDPThread = NULL;
	}

	delete tmplLoader;

	KillTimer(TIMER_RETRIEVE_OPE_ALARM);
	//	KillTimer(TIMER_PING_GIS);
	//	KillTimer(TIMER_PING_OIE);
	KillTimer(TIMER_GET_SYSTEM_STATUS);

	KillTimer(TIMER_CLEAR_ALERT);
	KillTimer(TIMER_CLEAR_TECH_ALARM);
	KillTimer(TIMER_CLEAR_READING_ALARM);
	KillTimer(TIMER_UPDATE_ELS_ID);

	log.InsertLog(_T("<<<<=====================IW CCM"),_T("instance"), _T("ended normally=====================>>>>"));
}

int CMainFrame::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	log.Trace("OnCreate()", "Starts");
	if (CMDIFrameWnd::OnCreate(lpCreateStruct) == -1)
		return -1;

	if (!m_wndToolBar.CreateEx(this, TBSTYLE_FLAT, WS_CHILD | WS_VISIBLE | CBRS_TOP
				| CBRS_GRIPPER | CBRS_TOOLTIPS | CBRS_FLYBY | CBRS_SIZE_DYNAMIC) ||
			!m_wndToolBar.LoadToolBar(IDR_MAINFRAME))
	{
		TRACE0("Failed to create toolbar\n");
		return -1;      // fail to create
	}

	if (!m_wndStatusBar.Create(this) ||
			!m_wndStatusBar.SetIndicators(indicators,
				sizeof(indicators)/sizeof(UINT),tooltipIndicators,NULL))
	{
		TRACE0("Failed to create status bar\n");
		return -1;      // fail to create
	}

	UINT nID, nStyle;
	int cxWidth;

	m_wndStatusBar.GetPaneInfo(TAGGING_STATUS_LOCATION, nID, nStyle, cxWidth);
	m_wndStatusBar.SetPaneInfo(TAGGING_STATUS_LOCATION, nID, SBPS_NORMAL, 35);

	m_wndStatusBar.GetPaneInfo(FIRE_PLAN_STATUS_LOCATION, nID, nStyle, cxWidth);
	m_wndStatusBar.SetPaneInfo(FIRE_PLAN_STATUS_LOCATION, nID, SBPS_NORMAL|SBPS_STRETCH, 300);

	m_wndToolBar.EnableDocking(CBRS_ALIGN_ANY);
	EnableDocking(CBRS_ALIGN_ANY);
	DockControlBar(&m_wndToolBar);

	m_pSvrListenSock=NULL;
	m_pConnectedSock=NULL;

	m_pUDPConnectedSock = NULL;

	m_Globe.wKStnId = pApp->GetCurrentIWName();

	// initialize the static critical seciton variable.

	//	SetTimer(10, 1 * 30 * 1000, ItemDelTimerProc);

	// SetTimer(TIMER_RETREIVE_EVENT, 1000, NULL);
	// Change trigger mechanism from Timer to thread to prevent method from being accessed by multiple threads.
	AfxBeginThread(RetrieveEventThread, NULL);

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			if (PlatformInitialize() == false)
				return FALSE;
			//		SetTimer(TIMER_PING_OIE, 30*1000,NULL); /* Every 30 secs, ping OIE */
			SetTimer(TIMER_GET_SYSTEM_STATUS, 15*1000, NULL);
			//		SetTimer(TIMER_PING_GIS, 15*1000, NULL);

			SetTimer(TIMER_RETRIEVE_OPE_ALARM, 1000*60*pApp->GetOPEAlarmInterval(), NULL);

			pApp->StartCorbaService();
			break;
		case FALLBACK_MODE:
			if (FallbackInitialize() == false)
				return FALSE;
			break;
	}

	SetTimer(TIMER_CLEAR_ALERT, 1000*pApp->GetClearAlertInterval() , NULL);
	SetTimer(TIMER_CLEAR_TECH_ALARM, 1000*pApp->GetClearTechAlarmInterval() , NULL);
	SetTimer(TIMER_CLEAR_READING_ALARM, 1000*pApp->GetClearReadingAlarmInterval() , NULL);
	SetTimer(TIMER_UPDATE_ELS_ID, 1000, NULL);
	SetTimer(TIMER_ASK_RESTART_CCM, 24*3600*1000, NULL);

	if(SvrListenSockListen()==FALSE)
		return FALSE;

	EA_Health_Status((WPARAM)(0),(LPARAM)(0));

	log.Trace("OnCreate()", "Ends");
	return 0;
}

BOOL CMainFrame::PreCreateWindow(CREATESTRUCT& cs)
{
	cs.style &= ~FWS_ADDTOTITLE;

	if( !CMDIFrameWnd::PreCreateWindow(cs) )
		return FALSE;
	//  the CREATESTRUCT cs

	m_Globe.stGisIrEcr.bReceived=FALSE;
	m_Globe.stGisPpFir.bReceived=FALSE;

	for(int i=0; i<TOTAL_BEACON; i++)
		m_pBeaconDlg[i]=NULL;

	bFixedSize= true;

	return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
// CMainFrame diagnostics

#ifdef _DEBUG
void CMainFrame::AssertValid() const
{
	CMDIFrameWnd::AssertValid();
}

void CMainFrame::Dump(CDumpContext& dc) const
{
	CMDIFrameWnd::Dump(dc);
}

#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CMainFrame message handlers

void CMainFrame::OnEventsElsViewEdit()
{
	if(m_pIRListView==NULL)
	{
		pApp->LaunchView("ElsListView");
	}
	else
	{
		MDIActivate(m_pIRListView);
		m_pIRListView->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnEqpCtlCamera()
{
	CWnd *pParent=GetActiveWindow();
}

void CMainFrame::OnButtonMap()
{
}

void CMainFrame::OnEventsElsCreateAccident()
{
	//pApp->LaunchElsAllView(ELS_Accident);
	//CEls3JunctionDlg dlg;
	//dlg.DoModal();
	CSvrConnectedSock sock;
	CString ea ="3|104003410|WOODLANDS AVENUE 3|1|0||110008110|WOODLANDS AVENUE 3/BKE|0|110008123|WOODLANDS AVENUE 3/WOODLANDS ROAD|0|71|55|55.02|3|20679.76|45804.01|21.02";
	sock.DecodeEACreateIR(ea);
	CString out;
	out.Format("%d", ea.GetLength());
	AfxMessageBox(out);
}

void CMainFrame::LaunchElsCreateAccident(unsigned int nType)
{
	pApp->LaunchElsAllView(nType);
}

void CMainFrame::OnEventsElsCreateUnattendedvehicle()
{
	pApp->LaunchElsAllView(ELS_UnattendedVeh);
}

void CMainFrame::OnEventsElsCreateVehiclebreakdown()
{
	pApp->LaunchElsAllView(ELS_VehBreakdown);
}

void CMainFrame::OnEventsElsCreateObstacles()
{
	pApp->LaunchElsAllView(ELS_Obstacles);
}

void CMainFrame::OnEventsElsCreateSlowtraffic()
{
	pApp->LaunchElsAllView(ELS_SlowTraffic);
}

void CMainFrame::OnEventsElsCreateRoadworks()
{
	pApp->LaunchElsAllView(ELS_Roadworks);
}

void CMainFrame::OnEventsElsCreateWeather()
{
	pApp->LaunchElsAllView(ELS_Weather);
}

void CMainFrame::OnEventsElsCreateRoadblock()
{
	pApp->LaunchElsAllView(ELS_RoadBlock);
}

void CMainFrame::OnEventsElsCreateMiscellaneous()
{
	pApp->LaunchElsAllView(ELS_Miscellaneous);
}

void CMainFrame::OnEventsElsCreateDiversion()
{
	pApp->LaunchElsAllView(ELS_Diversion);
}

void CMainFrame::OnEventsEquipmentControl()
{
	try
	{
		// CORBA connection already down.
		if (pApp->pCorbaIW->GetIWCorbaStatus() == true)
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Connection with the server is down, cannot proceed your request.";
			dlg.DoModal();
			return;
		}

		pEquipCtrlAllDlg = new CEquipControlAllDlg();
		pEquipCtrlAllDlg->strTitle = "Equipment Control";
		// version 6.26
		pEquipCtrlAllDlg->m_strITS = "ALL";

		pEquipCtrlAllDlg->EquipmentControll();
		int nResponse = pEquipCtrlAllDlg->DoModal();

		delete pEquipCtrlAllDlg;

		pEquipCtrlAllDlg = NULL;
	}
	catch (...)
	{
		log.InsertExceptionError("CMainFrame::OnEventsEquipmentControl", "Error occurred.");
	}
}

/**
 * @brief New equipment control commands are added to CEquipCtrlSubDlg::ppCmdList
 * 		  when pEquipCtrlAllDlg->DoModal() returns
 *
 * @param pWnd
 * @param strITS
 *
 * @return always return true!?
 */
bool CMainFrame::OnAddEquipmentControl(CWnd* pWnd, CString strITS)
{
	pEquipCtrlAllDlg = new CEquipControlAllDlg();
	pEquipCtrlAllDlg->strTitle = "Add Equipment Control To PP " + strITS;
	pEquipCtrlAllDlg->m_strITS = strITS;

	pEquipCtrlAllDlg->EquipmentAddtoPPlan();
	int nResponse = pEquipCtrlAllDlg->DoModal();

	delete pEquipCtrlAllDlg;
	return true;
}

bool CMainFrame::OnInsertEquipmentControlToIR(CWnd* pWnd, CString strITS)
{
	pEquipCtrlAllDlg = new CEquipControlAllDlg();
	CEquipCtrlSubDlg::ppCmdList.RemoveAll(); //Clear the Cmd buffer first before add in
	pEquipCtrlAllDlg->EquipmentAddtoPPlan();
	
	pEquipCtrlAllDlg->strTitle = "Insert Control to IR --- " + strITS;
	pEquipCtrlAllDlg->m_strITS = strITS;
	
	pEquipCtrlAllDlg->SetInferPlan(true);
	
	
	int nResponse = pEquipCtrlAllDlg->DoModal();
	
	delete pEquipCtrlAllDlg;
	return true;
}

void CMainFrame::OnEventsElsCreateArtAccident()
{
	pApp->LaunchElsAllView(ELS_Art_Accident);
}

void CMainFrame::OnEventsElsCreateArtVehiclebreakdown()
{
	pApp->LaunchElsAllView(ELS_Art_VehBreakdown);
}

void CMainFrame::OnEventsElsCreateArtUnattendedvehicle()
{
	pApp->LaunchElsAllView(ELS_Art_UnattendedVeh);
}

void CMainFrame::OnEventsElsCreateArtRoadworks()
{
	pApp->LaunchElsAllView(ELS_Art_Roadworks);
}

void CMainFrame::OnEventsElsCreateArtObstacles()
{
	pApp->LaunchElsAllView(ELS_Art_Obstacles);
}

void CMainFrame::OnEventsElsCreateArtSlowtraffic()
{
	pApp->LaunchElsAllView(ELS_Art_SlowTraffic);
}

void CMainFrame::OnEventsElsCreateArtWeather()
{
	pApp->LaunchElsAllView(ELS_Art_Weather);
}

void CMainFrame::OnEventsElsCreateArtRoadblock()
{
	pApp->LaunchElsAllView(ELS_Art_RoadBlock);
}

void CMainFrame::OnEventsElsCreateArtMiscellaneous()
{
	pApp->LaunchElsAllView(ELS_Art_Miscellaneous);
}

void CMainFrame::OnEventsElsCreateArtDiversion()
{
	pApp->LaunchElsAllView(ELS_Art_Diversion);
}

void CMainFrame::OnEventsTrafficalert()
{
	if(m_pTrafficAlertView== NULL)
	{
		pApp->LaunchView("TrafficAlertView");
	}
	else
	{
		MDIActivate(m_pTrafficAlertView);
		m_pTrafficAlertView->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnHistoryTrafficAlert()
{
	if(m_pTrafficAlertHis==NULL)
	{
		pApp->LaunchView("TrafficAlertHis");
	}
	else
	{
		MDIActivate(m_pTrafficAlertHis);
		m_pTrafficAlertHis->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnCfgPmcsTag()
{
	//CTaggingDlg taggingDlg;
	//int nResponse = taggingDlg.DoModal();

	pTaggingDlg = new CTaggingDlg();
	int nResponse = pTaggingDlg->DoModal();
	delete pTaggingDlg;

	pTaggingDlg = NULL;
}

void CMainFrame::OnCfgPictogram()
{
	CThumbnailDlg thumbnailDlg;
	thumbnailDlg.DoAction("EMAS", "VMS");
	thumbnailDlg.DoModal();
}

void CMainFrame::OnHistoryOperatorcommand()
{
	if(m_pOprCmdHis == NULL)
	{
		pApp->LaunchView("OprCmdHis");
	}
	else
	{
		MDIActivate(m_pOprCmdHis);
		m_pOprCmdHis->ShowWindow(SW_RESTORE);
	}
}

/*************************************************************************
 *
 * Login()
 *
 * Parameter :
 *
 *
 * Return Value:
 *
 *  BOOL    - true if successful ,false otherwise
 *
 * Description:
 *   	First, launch 2 Beacon in dual screen.
 *      Second, initialize and send profile data to GIS. make GIS initialized base on user profile
 ************************************************************************/
BOOL CMainFrame::Login()
{
	BOOL bReturn=FALSE;

	CFrontPageDlg frontPageDlg;
	//ShowWindow(SW_HIDE);		//*YL*

	for(int i=0; i<2; i++)
	{
		if(m_pBeaconDlg[i]!=NULL)
			m_pBeaconDlg[i]->ShowWindow(SW_HIDE);
	}

	int nResponse = frontPageDlg.DoModal();
	if (nResponse == IDOK)
	{
		ShowWindow(SW_SHOW);
		for(int i=0; i<TOTAL_BEACON; i++)
		{
			if(m_pBeaconDlg[i]!=NULL)
				m_pBeaconDlg[i]->ShowWindow(SW_SHOW);
		}
		bReturn=TRUE;

		//Added by Zhenbiao - to trigger the GISWating window
		pGISWaiting = new CGISWaitingPage(this);
		if (pGISWaiting!=NULL)
		{
			log.Message("GIS Waiting Page", "CMainFrame::Login() start.");
			pGISWaiting->Create(IDD_DLG_GISWAITING_PAGE, this);
			pGISWaiting->ShowWindow(SW_SHOW);
		}

		// Leong HC - 06/10
		/* Yinghe Added */

		CFunctionControl fnctl;

		BOOL bLayer = fnctl.IsFunctionValid("GIS_SELECT_LAYER");

		CString sValue;
		sValue = _T("");
		if (bLayer == TRUE){
			sValue = "1";
		}

		else{
			sValue = "0";
		}

		if(m_pConnectedSock!= NULL){
			m_pConnectedSock->SendUserProfileToGIS("TOC",sValue);
		}

		BOOL bHisData = fnctl.IsFunctionValid("GIS_VIEW_HIST_DATA");

		sValue = _T("");
		if (bHisData == TRUE){
			sValue = "1";
		}

		else{
			sValue = "0";
		}

		if(m_pConnectedSock!= NULL){
			m_pConnectedSock->SendUserProfileToGIS("HIS",sValue);
		}

		////////////////////////////////////////////////  08/08/2005 yxb
		//To enable or disable Predict Speed Func and Predict Volume Func
		BOOL bPredict = fnctl.IsFunctionValid("SIM_PREDICT");

		sValue = _T("");
		if (bPredict == TRUE){
			sValue = "1";
		}

		else{
			sValue = "0";
		}

		if(m_pConnectedSock!= NULL){
			m_pConnectedSock->SendUserProfileToGIS("PRE",sValue);
		}

		/* If operator is zone based, notify the GIS the logged in zone */

		if (fnctl.IsZoneBased() == TRUE)
		{
			if(m_pConnectedSock!= NULL)
				m_pConnectedSock->SendInitialize(m_Globe.stInitZone);
		}

		/* If operator is not zone based, notify the GIS all the zones */
		else
		{
			CString strZone;

			m_Globe.stInitZone.iTotalItems = NoOfZone;
			for (int i=0; i<NoOfZone; i++) {
// 				strZone.Format("%d", i);
// 				m_Globe.stInitZone.sZoneID[i] = strZone; // from 0 to 19?

				if (i == ZoneManager::PreProcessZone(TUNNEL_ZONE))
					strZone.Format("%d", TUNNEL_ZONE);
				else if (i == ZoneManager::PreProcessZone(FCT_ZONE))
					strZone.Format("%d", FCT_ZONE);
				else if (i == ZoneManager::PreProcessZone(WVT_ZONE))
					strZone.Format("%d", WVT_ZONE);
				else if (i == ZoneManager::PreProcessZone(SGT_ZONE))
					strZone.Format("%d", SGT_ZONE);
				else if ((i >= ZoneManager::PreProcessZone(EAC_50)) && (i <= ZoneManager::PreProcessZone(EAC_59)))
					strZone.Format("%d", (i+40));
				else
					strZone.Format("%d", i);

				m_Globe.stInitZone.sZoneID[i] = strZone;
			}

			if(m_pConnectedSock!= NULL)
				m_pConnectedSock->SendInitialize(m_Globe.stInitZone);
		}

		toCheckVisiConnectionAfterUsrLogIn = true;
	}
	else if (nResponse == IDCANCEL)
	{
		//  dismissed with Cancel
		PostMessage(WM_CLOSE);

		bReturn=FALSE;
	}

	return bReturn;
}

void CMainFrame::OnHisTechAlarm()
{
	if(m_pTechAlarmHis==NULL)
	{
		pApp->LaunchView("TechAlarmHis");
	}
	else
	{
		MDIActivate(m_pTechAlarmHis);
		m_pTechAlarmHis->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::SvrListenSockAccept()
{
	if (m_pConnectedSock != NULL)
	{
		try
		{
			log.InsertLog(_T("Socket"), _T("CMainFrame::SvrListenSockAccept() start"), _T("socket previous handle not null"));
			m_pConnectedSock->Close();
			log.InsertLog(_T("Socket"), _T("CMainFrame::SvrListenSockAccept() end"), _T("socket previous handle not null"));
		}

		catch(...)
		{
			log.InsertExceptionError(_T("CMainFrame::SvrListenSockAccept()"), _T("Exception occured when closing the socket!"));
		}
	}

	m_pConnectedSock = new CSvrConnectedSock();
	if (m_pSvrListenSock->Accept(*m_pConnectedSock))
	{
		log.InsertLog("Socket", "CMainFrame::SvrListenSockAccept", "socket connection accepted");
		bSocketConnected = true;

		if (bMainFrameVisible == false)
			return;

		/* Once received message from GIS socket, try to log in*/
		CFunctionControl fnctl;
		if (fnctl.IsZoneBased() == TRUE)
		{
			if (m_Globe.stInitZone.iTotalItems >= 0 && m_Globe.stInitZone.iTotalItems< NoOfZone)
			{
				if(m_pConnectedSock!= NULL)
					m_pConnectedSock->SendInitialize(m_Globe.stInitZone);
			}
		}

		/* If operator is not zone based, notify the GIS all the zones */
		else
		{
			CString strZone;
			m_Globe.stInitZone.iTotalItems = NoOfZone;

			for (int i=0; i< NoOfZone; i++) {
				//strZone.Format("%d", i);
				if (i == ZoneManager::PreProcessZone(TUNNEL_ZONE))
					strZone.Format("%d", TUNNEL_ZONE);
				else if (i == ZoneManager::PreProcessZone(FCT_ZONE))
					strZone.Format("%d", FCT_ZONE);
				else if (i == ZoneManager::PreProcessZone(WVT_ZONE))
					strZone.Format("%d", WVT_ZONE);
				else if (i == ZoneManager::PreProcessZone(SGT_ZONE))
					strZone.Format("%d", SGT_ZONE);
				else if ((i >= ZoneManager::PreProcessZone(EAC_50)) && (i <= ZoneManager::PreProcessZone(EAC_59)))
					strZone.Format("%d", (i+40));
				else
					strZone.Format("%d", i);

				m_Globe.stInitZone.sZoneID[i] = strZone;
			}

			if(m_pConnectedSock!= NULL)
				m_pConnectedSock->SendInitialize(m_Globe.stInitZone);
		}
	}
	else
	{
		delete m_pConnectedSock;
		m_pConnectedSock=NULL;
	}
}

BOOL CMainFrame::SvrListenSockListen()
{
	UINT nPort= pApp->nGisPort;

	log.InsertLog(_T("Socket"), _T("CMainFrame::SvrListenSockListen()"),  _T("create socket start"));
	m_pSvrListenSock = new CSvrListenSock();

	int iReturn;
	if (iReturn=m_pSvrListenSock->Create(nPort))
	{
		log.InsertLog(_T("Socket"), _T("CMainFrame::SvrListenSockListen()"),  _T("create socket end"));

		log.InsertLog(_T("Socket"), _T("CMainFrame::SvrListenSockListen()"),  _T("socket listen start"));
		if (m_pSvrListenSock->Listen())
		{
			log.InsertLog(_T("Socket"), _T("CMainFrame::SvrListenSockListen()"),  _T("socket listen end"));
			return TRUE;
		}
	}

	iReturn = GetLastError();
	CString sMsg;
	sMsg.Format("error code: %d", iReturn);
	log.InsertLog(_T("Socket"), _T("CMainFrame::SvrListenSockListen()"), sMsg);

	// if there is some socket error, then set the m_pConnectedSock to NULL,
	// this is to avoid the program still try to send msg to GIS.
	m_pConnectedSock = NULL;

	IWErrorMsgDlg dlg;
	dlg.m_sMsg = "Can't start server socket for GIS!";
	dlg.nType = 1;
	dlg.DoModal();

	return FALSE;
}

BOOL CMainFrame::OnCreateClient(LPCREATESTRUCT lpcs, CCreateContext* pContext)
{
	return CMDIFrameWnd::OnCreateClient(lpcs, pContext);
}

void CMainFrame::OnFileNew()
{
}

void CMainFrame::LaunchBeacon()
{
	CWnd *pParent=GetActiveWindow();

	for(int i=0; i<TOTAL_BEACON; i++)
	{
		m_pBeaconDlg[i]= new CBeaconDlg(pParent);
		if (m_pBeaconDlg[i]->Create(IDD_DLG_BEACON,pParent) == TRUE)
		{
			RECT rc;
			m_pBeaconDlg[i]->GetWindowRect(&rc);
			m_pBeaconDlg[i]->SetWindowPos(NULL, 1024+FRAME_DEFAULT_X*i, 10 , rc.right-rc.left, rc.bottom-rc.top,  SWP_SHOWWINDOW);
		}
		else
			m_pBeaconDlg[i]=NULL;
	}

	SetFocus();
	bBeaconVisible = true;

	CIWErrorLog Log;
	Log.Trace("CMainFrame::LaunchBeacon", "Beacon is created.");
}

void CMainFrame::OnMoving(UINT fwSide, LPRECT pRect)
{
	if(bFixedSize)
	{
		pRect->left=0;
		pRect->top=0;
		pRect->right=FRAME_DEFAULT_X;
		pRect-> bottom=FRAME_DEFAULT_Y;
	}

	//	CMDIFrameWnd::OnMoving(fwSide, pRect);
}

void CMainFrame::OnSizing(UINT fwSide, LPRECT pRect)
{
	if(bFixedSize)
	{
		pRect->left=0;
		pRect->top=0;
		pRect->right=FRAME_DEFAULT_X;
		pRect-> bottom=FRAME_DEFAULT_Y;
	}

	//	CMDIFrameWnd::OnSizing(fwSide, pRect);
}

/*
   Version 6.15 add function log start and end
   */
void CMainFrame::OnSessionLogout()
{
	bool bRes(false);
	int nRANGE ;
	CFrontPageDlg frontPageDlg;

	log.InsertLog(_T("CMainFrame::OnSessionLogout"), _T(""), "Start");

	bRes =ClearActiveWindows();

	time_t nSessionLogoutTime = CTime::GetCurrentTime().GetTime();
	long nLogoutHour = CTime::GetCurrentTime().GetHour() ;
	long nAppInterval= (nSessionLogoutTime - pApp->m_tAppStartTime);

	log.InsertLog(_T("CMainFrame::OnSessionLogout"), _T(""), "End");

	//////////////////////////////////////////////////// // OS restart yxb 08/08/2005

	if (bRes == true){
		if ( nAppInterval >= (pApp->m_TimeInterval)*60*60)
		{
			if (nLogoutHour >= pApp->m_TimeRestart)
			{
				////////////////////////////////Notify popup window /////////////////////////////////////////////
				nRANGE=40000;
				CProgressWnd wndProgress(this, "Integrated Workstation", TRUE);

				wndProgress.SetRange(0,nRANGE);
				wndProgress.SetText("Windows system will restart, please wait...\n\n"
						"Click cancel to stop restart");

				for (int i = 0; i < nRANGE; i++) {
					wndProgress.StepIt();
					wndProgress.PeekAndPump();

					if (wndProgress.Cancelled()) {
						log.InsertLog(_T("<<<<===================== Windows System Restart due to CCM logout "),_T("Cancel"), _T("=====================>>>>"));
						pApp->bStartService = FALSE;
						bBeaconVisible = false;
						bMainFrameVisible = false;
						pApp->SetLoginStatus(false);
						if (Login() == TRUE) InitViews();
						return;
					}
				}
				pApp->bStartService = FALSE;
				bBeaconVisible = false;
				bMainFrameVisible = false;
				pApp->SetLoginStatus(false);
				frontPageDlg.RestartOS();
				return;

				////////////////////////////////////Notify popup window ///////////////////////////////////////////////
			}
		}
	}
	//////////////////////////////////////////////////////////////
	if (bRes == true)
	{
		pApp->bStartService = FALSE;
		bBeaconVisible = false;
		bMainFrameVisible = false;
		pApp->SetLoginStatus(false);
		if (Login() == TRUE) InitViews();
	}
	pApp->pCorbaIW->ShutDown();		//WangDa added to fix Visinotify bug
}

void CMainFrame::OnEventsTechnicalalarmTechnicalalarm()
{
	if(m_pTechAlarmView==NULL)
	{
		pApp->LaunchView("TechAlarmView");
	}
	else
	{
		MDIActivate(m_pTechAlarmView);
		m_pTechAlarmView->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnEventsTechnicalalarmReadingmeasure()
{
	if(m_pReadingView==NULL)
	{
		pApp->LaunchView("ReadingView");
	}
	else
	{
		MDIActivate(m_pReadingView);
		m_pReadingView->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnEventsActionplanPredefinedplan()
{
	m_Globe.bImplementPlan = FALSE;
	m_Globe.bPPActivateByTimer = FALSE;
	pApp->LaunchView("ActionPlanView");
}

void CMainFrame::OnEventsActionplanImplement()
{
	m_Globe.bImplementPlan = TRUE;
	m_Globe.bPPActivateByTimer = FALSE;
	pApp->LaunchView("ActionPlanView");
}

void CMainFrame::OnConfigurationAvalanche()
{
	pAvalancheDlg = new CAvalancheDlg();
	int nResponse = pAvalancheDlg->DoModal();
	delete pAvalancheDlg;

	pAvalancheDlg = NULL;
}

void CMainFrame::OnConfigurationTtdthreshold()
{
	CTtdThresholdDlg ttdThresholdDlg;
	int nResponse = ttdThresholdDlg.DoModal();
}

void CMainFrame::SetFireMsg(bool bStatus, CString sLocation )
{
	if (IsBeaconVisible() == false)
		return;

	CWnd *pParent=GetActiveWindow();

	for(int i=0; i<TOTAL_BEACON; i++)
	{
		if (sLocation == "CTE" )
			m_pBeaconDlg[i]->m_bFireLocation[0]  = bStatus;

		if (sLocation == "FCT Tunnel" )
			m_pBeaconDlg[i]->m_bFireLocation[1]  = bStatus;

		if (sLocation == "FCT Plant" )
			m_pBeaconDlg[i]->m_bFireLocation[2]  = bStatus;

		if (sLocation == "WVT Tunnel" )						//WangDa added for WVT version
			m_pBeaconDlg[i]->m_bFireLocation[3]  = bStatus;
		
		if (sLocation == "WVT Plant" )
			m_pBeaconDlg[i]->m_bFireLocation[4]  = bStatus;

		if (sLocation == "SGT Tunnel" )						//Zhenbiao added for SGT version
			m_pBeaconDlg[i]->m_bFireLocation[5]  = bStatus;
		
		if (sLocation == "SGT Plant" )
			m_pBeaconDlg[i]->m_bFireLocation[6]  = bStatus;
	}
}

void CMainFrame::SetFire(bool bStatus)
{
	if (IsBeaconVisible() == false)
		return;

	CWnd *pParent=GetActiveWindow();
	CString test = "testing method";
	

	for(int i=0; i<TOTAL_BEACON; i++)
	{	
		m_pBeaconDlg[i]->m_bFire = bStatus;
		m_pBeaconDlg[i]->SetFireBeacon(test);
	}
}

void CMainFrame::SetAlarm(bool bStatus)
{
	if (IsBeaconVisible() == false)
		return;

	CWnd *pParent=GetActiveWindow();

	for(int i=0; i<TOTAL_BEACON; i++)
	{
		m_pBeaconDlg[i]->m_bAlarm = bStatus;
	}
}

void CMainFrame::SetAlert(bool bStatus)
{
	if (IsBeaconVisible() == false)
		return;

	CWnd *pParent=GetActiveWindow();

	for(int i=0; i<TOTAL_BEACON; i++)
	{
		m_pBeaconDlg[i]->m_bAlert = bStatus;
	}
}

void CMainFrame::SetFlood(bool bStatus)
{
	if (IsBeaconVisible() == false)
		return;
	
	CWnd *pParent=GetActiveWindow();
	
	for(int i=0; i<TOTAL_BEACON; i++)
	{
		m_pBeaconDlg[i]->m_bFlood = bStatus;
	}
}

void CMainFrame::LaunchView(CString sViewName)
{
	pApp->LaunchView(sViewName);
}

void CMainFrame::OnConfigrationModeManual()
{
	CString strTempTitle;
	strTempTitle = strOTitle +" ";
	strTempTitle = strTempTitle + ":";
	strTempTitle = strTempTitle +" Manual Mode";
	SetWindowText(strTempTitle);
}

void CMainFrame::OnUpdateConfigrationModeManual(CCmdUI* pCmdUI)
{
}

void CMainFrame::OnConfigrationModeAutomatic()
{
	CString strTempTitle;
	strTempTitle = strOTitle +" ";
	strTempTitle = strTempTitle + ":";
	strTempTitle = strTempTitle +" Automatic Mode";
	SetWindowText(strTempTitle);
}

void CMainFrame::OnUpdateConfigrationModeAutomatic(CCmdUI* pCmdUI)
{
	pCmdUI->SetCheck(TRUE);
}

void CMainFrame::OnConfigrationModeFallback()
{
	CString strTempTitle;
	strTempTitle = strOTitle +" ";
	strTempTitle = strTempTitle + ":";
	strTempTitle = strTempTitle +" Fall Back Mode";
	SetWindowText(strTempTitle);
}

void CMainFrame::OnUpdateConfigrationModeFallback(CCmdUI* pCmdUI)
{
}

void CMainFrame::OnCfgFaxrecipientsAddrbk()
{
	int nResponse = m_AddressBk.DoModal();
}

void CMainFrame::OnCfgFaxeventinfo()
{
	int nResponse = m_FaxEventInfo.DoModal();
}

void CMainFrame::OnCfgIRLabel()
{
	CIRLabelCfg labelDlg;
	labelDlg.DoModal();
}

/*************************************************************************
 *
 * CreateTimeStamp()
 *
 * Parameter :
 *
 * Return Value:
 *
 * CString    -  a Time Stamp as string type.
 *
 * Description:
 *  Create a Time Stamp.
 *
 ************************************************************************/
CString CMainFrame::CreateTimeStamp()
{
	struct _timeb tstruct;
	char *timeline;

	time_t ltime;
	time( &ltime );
	_ftime( &tstruct );
	timeline = ctime( & ( tstruct.time ) );
	CString str;

	// str.Format( "%.19s.%hu", timeline,  tstruct.millitm );
	str.Format( "%ld%hu", ltime, tstruct.millitm );

	return str;
}

// Leong HC - 18/11
void CMainFrame::OnEventsJunctionCtrl()
{
	//	CJunctionCtrlDlg junctionCtrlDlg;
	// CORBA connection already down.
	if (pApp->pCorbaIW->GetIWCorbaStatus() == true)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Connection with the server is down, cannot proceed your request.";
		dlg.DoModal();
		return;
	}

	CJunctionCtrlDlg *pDlg = new CJunctionCtrlDlg();

	if (pDlg == NULL)
		return;
	int nResponse(-1);

	if (m_NumOfActiveJC < 1) {
		m_NumOfActiveJC++;
		//	bCurrentGlide_Status = true;
		if (bCurrentGlide_Status)
			pDlg->DoAction("Control", "");
		else
			pDlg->DoAction("OffLine", "");

		nResponse = pDlg->DoModal();
	}
	if (nResponse == IDOK) {
		m_NumOfActiveJC--;
	}

	delete pDlg;
}

void CMainFrame::DeleteClosedAlerts() {
	try {
		TrafficAlertHandling::DeleteClosedAlerts();
	}
	catch(...)
	{
		//	  	log.InsertExceptionError(_T("CMainFrame::DeleteClosedAlerts()"), _T("Exception occur"));
	}
}

void CMainFrame::DeleteClosedTechAlarms() {
	try{
		CIWApp *pApp = (CIWApp*) AfxGetApp();

		if(pApp->pTechAlarmHandling !=  NULL)
			pApp->pTechAlarmHandling->DeleteClosedAlarms();
	}
	catch(...)
	{
	}
}

void CMainFrame::DeleteClosedReadingAlarms() {
	try{
		CIWApp *pApp = (CIWApp*) AfxGetApp();

		if(pApp->pReadingAlarmHandling != NULL)
			pApp->pReadingAlarmHandling->DeleteClosedReadingAlarms();
	}
	catch(...)
	{
	}
}

LRESULT CMainFrame::OnReceivePPReply(WPARAM wParam, LPARAM lParam)
{
	CString	*PPReplyMsg = (CString *) wParam;

	for (int i=0; i<m_MaxActivePP; i++) {
		if (m_pActionPlanView[i] != NULL) {
			((CActionPlanView*)m_pActionPlanView[i])->HandleImplementReply(*PPReplyMsg);
		}
	}

	delete PPReplyMsg;
	return 1L;
}

LRESULT CMainFrame::OnReceiveIPReply(WPARAM wParam, LPARAM lParam)
{
	CString	*IPReplyMsg = (CString *) wParam;

	try
	{
		log.InsertIPLog(_T("CMainFrame::OnReceiveIPReply"), *IPReplyMsg);

		int nSize = pApp->pIRHandling->active_ir_array.GetSize();
		HANDLE handle;

		for (int i=0; i<nSize; i++) {
			handle = pApp->pIRHandling->active_ir_array.ElementAt(i);

			((CElsAllView*)handle)->m_HandleImplementReply(*IPReplyMsg);
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CMainFrame::OnReceiveIPReply"), _T("failed"));
		throw;
	}

	delete IPReplyMsg;

	return 1L;
}

LRESULT CMainFrame::OnReceiveAPReply(WPARAM wParam, LPARAM lParam)
{
	CString	*APReplyMsg = (CString *) wParam;

	int nSize = pApp->pIRHandling->active_ir_array.GetSize();
	HANDLE handle;

	for (int i=0; i<nSize; i++) {
		handle = pApp->pIRHandling->active_ir_array.ElementAt(i);

		((CElsAllView*)handle)->m_HandleImplementReply(*APReplyMsg);
	}

	delete APReplyMsg;
	return 1L;
}

LRESULT CMainFrame::OnPPTimerExpired(WPARAM wParam, LPARAM lParam)
{
	if (bMainFrameVisible == false)
		return 1L;

	BOOL	m_bPPIDByTimerExist = FALSE;
	int		i, m_Position = 0;
	CArray	<long, long>	m_TempPPID;

	if (m_Globe.sCurrentUserID.Compare("") != 0) {
		if (m_PPIDByTimer.GetSize() > 0) {
			for (i=0; i<m_PPIDByTimer.GetSize(); i++) {
				if (m_PPIDByTimer[i] == (long)lParam)
					m_bPPIDByTimerExist = TRUE;
			}
		}

		if (m_bPPIDByTimerExist)
			return 1L;
		else
			m_PPIDByTimer.Add((long)lParam);

		// Leong HC - 21/11
		IWErrorMsgDlg	PromptMsgDlg;
		PromptMsgDlg.nType = 4;
		PromptMsgDlg.m_sTitle.Format("Alert");

		/*ver 6.36 - display description*/
		//PromptMsgDlg.m_sMsg.Format("Predefined Plan %d Schedule Timer Expired!\nDo you want to view the Plan?", lParam);
		CCorbaIwClient *pCorbaClient;
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

		CString desc = " ";
		::itransport::PrdPlanStruct_var	PP_CmdList;

		pCorbaClient->GetPrdPlan((long)lParam, PP_CmdList.out());
		desc = PP_CmdList->PP_HEADER.PP;

		PromptMsgDlg.m_sMsg.Format("Predefined Plan: %d [ %s ] \nSchedule Timer Expired! \nDo you want to view the Plan?", lParam, desc);

		/////////////////////////////////////////////////
		/////////////////////////////////////////////////

		if (PromptMsgDlg.DoModal() == IDYES) {
			m_Globe.bImplementPlan = TRUE;
			m_Globe.bPPActivateByTimer = TRUE;
			m_Globe.m_PPID_ByTimer = lParam;
			pApp->LaunchView("ActionPlanView");

			m_TempPPID.RemoveAll();
			for (i=0; i<m_PPIDByTimer.GetSize(); i++) {
				m_TempPPID.Add(m_PPIDByTimer[i]);
				if (m_PPIDByTimer[i] == (long)lParam)
					m_Position = i;
			}
			m_PPIDByTimer.RemoveAll();
			for (i=0; i<m_Position; i++)
				m_PPIDByTimer.Add(m_TempPPID[i]);
			for (i=(m_Position+1); i<m_TempPPID.GetSize(); i++)
				m_PPIDByTimer.Add(m_TempPPID[i]);
			m_TempPPID.RemoveAll();
		}
		else {
			m_TempPPID.RemoveAll();
			for (i=0; i<m_PPIDByTimer.GetSize(); i++) {
				m_TempPPID.Add(m_PPIDByTimer[i]);
				if (m_PPIDByTimer[i] == (long)lParam)
					m_Position = i;
			}
			m_PPIDByTimer.RemoveAll();
			for (i=0; i<m_Position; i++)
				m_PPIDByTimer.Add(m_TempPPID[i]);
			for (i=(m_Position+1); i<m_TempPPID.GetSize(); i++)
				m_PPIDByTimer.Add(m_TempPPID[i]);
			m_TempPPID.RemoveAll();
		}
	}

	return 1L;
}

LRESULT CMainFrame::OnJetFanRunningAlarm(WPARAM wParam, LPARAM lParam)
{
	if (bMainFrameVisible == false)
		return 1L;

	if (m_Globe.sCurrentUserID.Compare("") != 0) {
		CCorbaIwClient *pCorbaClient;
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

		::itransport::EMJetFanListSeq_var	JETFAN_List;
		
		pCorbaClient->GetJetFanList(JETFAN_List.out());

		CString sMsg = "";
		CString sMsgShowing = "";

		for (int i = 0; i < JETFAN_List->length(); i++) {
			CString sEquipID = (*JETFAN_List)[i].equipId;
			long sThreshold = (*JETFAN_List)[i].thresholdMax;

			sMsg.Format("Jet Fan: [%s] has been running for more than %d minutes", 
				sEquipID, sThreshold);

			AfxMessageBox(sMsg);

// 			if (i != 0)
// 			{
// 				sMsgShowing += "\n";
// 			}
// 
// 			sMsgShowing += sMsg;
		}
		
		
		//AfxMessageBox(sMsg);
	}

	return 1L;
}
/*************************************************************************
 *
 * SYS_Heath_Status()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   	Overall system health status, if any sub-system is down, then indicate at the statusbar,
 *	The function is triggered from Event Channel
 *
 ************************************************************************/
LRESULT CMainFrame::SYS_Heath_Status(WPARAM wParam, LPARAM lParam)
{
	static int icons[] = {IDI_SYSTME_OK, IDI_SYSTEM_ERROR};
	//	if(c_HeathStatusIcon.m_hWnd == NULL)
	//	{
	if (wParam == 0) // system link status is ok
	{
		c_HealthStatusIcon.DestroyWindow();

		c_HealthStatusIcon.Create(&m_wndStatusBar, ID_INDICATOR_SYS_HEATH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[0]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_HealthStatusIcon.SetIcon(icon);
	}

	if (wParam == 1) // system link satus is bad
	{
		c_HealthStatusIcon.DestroyWindow();
		c_HealthStatusIcon.Create(&m_wndStatusBar, ID_INDICATOR_SYS_HEATH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[1]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_HealthStatusIcon.SetIcon(icon);
	}

	//	}

	//	else
	//	{
	//		c_HeathStatusIcon.DestroyWindow();
	//	}

	return 1L;
}

/*************************************************************************
 *
 * Emas_Health_Status()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   	Indicate the Emas Health status at Statusbar, the icon in the statusbar shall indicate the changes,
 *	The function is triggered from Event Channel
 *
 ************************************************************************/
LRESULT CMainFrame::Emas_Health_Status(WPARAM wParam, LPARAM lParam)
{
	static int icons[] = {IDI_CONNECT, IDI_DISCONNECT};

	if (bCurrentEmas_Status == true)  // system link status is ok
	{
		c_EMASHealthStatusIcon.DestroyWindow();

		c_EMASHealthStatusIcon.Create(&m_wndStatusBar, ID_EMAS_HEALTH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[0]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_EMASHealthStatusIcon.SetIcon(icon);
		m_szEMASPaneTooltipText="EMAS Connection \nStatus: Connected";
	}
	else// system link satus is bad
	{
		c_EMASHealthStatusIcon.DestroyWindow();
		c_EMASHealthStatusIcon.Create(&m_wndStatusBar, ID_EMAS_HEALTH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[1]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_EMASHealthStatusIcon.SetIcon(icon);
		m_szEMASPaneTooltipText="EMAS Connection \nStatus: Disconnected";
	}

	return 1L;
}

/*************************************************************************
 *
 * EA_Health_Status()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   	Indicate the EA Health status at Statusbar, the icon in the statusbar shall indicate the changes,
 *	The function is triggered from Event Channel
 *
 ************************************************************************/
LRESULT CMainFrame::EA_Health_Status(WPARAM wParam, LPARAM lParam)
{
	static int icons[] = {IDI_CONNECT, IDI_DISCONNECT};

	if (bCurrentEA_Status == true)  // system link status is ok
	{
		c_EAHealthStatusIcon.DestroyWindow();

		c_EAHealthStatusIcon.Create(&m_wndStatusBar, ID_EA_HEALTH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[0]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_EAHealthStatusIcon.SetIcon(icon);
		m_szEAPaneTooltipText="EA Connection \nStatus: Connected";
	}
	else// system link status is bad
	{
		c_EAHealthStatusIcon.DestroyWindow();
		c_EAHealthStatusIcon.Create(&m_wndStatusBar, ID_EA_HEALTH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[1]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_EAHealthStatusIcon.SetIcon(icon);
		m_szEAPaneTooltipText="EA Connection \nStatus: Disconnected";
	}

	return 1L;
}

/*************************************************************************
 *
 * Kpe_Health_Status()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   	Indicate the KPE Health status at Statusbar, the icon in the statusbar shall indicate the changes,
 *	The function is triggered from Event Channel
 *
 ************************************************************************/
LRESULT CMainFrame::Kpe_Health_Status(WPARAM wParam, LPARAM lParam)
{
	/*
	   if (bCurrentKpe_Status == true) // system link status is ok
	   {
	   m_wndStatusBar.SetPaneText (KPE_STATUS_LOCATION, "Ok", TRUE);
	   }

	   else // system link lost
	   {
	   m_wndStatusBar.SetPaneText (KPE_STATUS_LOCATION, "Error", TRUE);
	   }
	   */

	static int icons[] = {IDI_CONNECT, IDI_DISCONNECT};

	if (bCurrentKpe_Status == true)  // system link status is ok
	{
		c_KPEHealthStatusIcon.DestroyWindow();

		c_KPEHealthStatusIcon.Create(&m_wndStatusBar, ID_KPE_HEALTH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[0]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_KPEHealthStatusIcon.SetIcon(icon);
		m_szKPEPaneTooltipText="KPE Connection \nStatus: Connected";
	}
	else// system link satus is bad
	{
		c_KPEHealthStatusIcon.DestroyWindow();
		c_KPEHealthStatusIcon.Create(&m_wndStatusBar, ID_KPE_HEALTH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);

		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[1]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_KPEHealthStatusIcon.SetIcon(icon);
		m_szKPEPaneTooltipText="KPE/MCE Connection \nStatus: Disconnected";
	}

	return 1L;
}

/*************************************************************************
 *
 * ST_Health_Status()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   Indicate the ST Health status at Statusbar, the icon in the statusbar shall indicate the changes,
 *	The function is triggered from Event Channel
 *
 ************************************************************************/
LRESULT CMainFrame::ST_Health_Status(WPARAM wParam, LPARAM lParam)
{
	static int icons[] = {IDI_CONNECT, IDI_DISCONNECT};

	if (bCurrentST_Status == true)  // system link status is ok
	{
		c_STHealthStatusIcon.DestroyWindow();

		c_STHealthStatusIcon.Create(&m_wndStatusBar, ID_ST_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[0]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_STHealthStatusIcon.SetIcon(icon);
		m_szSTPaneTooltipText="FCT/WVT/SGT Connection \nStatus: Connected"; //WangDa modified for WVT version //Zhenbiao modified for SGT version
	}
	else// system link satus is bad
	{
		c_STHealthStatusIcon.DestroyWindow();
		c_STHealthStatusIcon.Create(&m_wndStatusBar, ID_ST_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[1]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_STHealthStatusIcon.SetIcon(icon);
		m_szSTPaneTooltipText="FCT/WVT/SGT Connection \nStatus: Disconnected";
	}

	return 1L;
}

/*************************************************************************
 * WangDa added for MCE version
 * MCE_Health_Status()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   Indicate the GLlide Health status at Statusbar, the icon in the statusbar shall indicate the changes,
 *	The function is triggered from Event Channel
 *
 ************************************************************************/
/*LRESULT CMainFrame::MCE_Health_Status(WPARAM wParam, LPARAM lParam)
{
	static int icons[] = {IDI_CONNECT, IDI_DISCONNECT};

	if (bCurrentMCE_Status == true)  // system link status is ok
	{
		c_MCEHealtheStatusIcon.DestroyWindow();

		c_MCEHealtheStatusIcon.Create(&m_wndStatusBar, ID_GLIDE_HEALTH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[0]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_MCEHealtheStatusIcon.SetIcon(icon);
		m_szMCEPaneTooltipText="Marina Coastal Expressway Connection \nStatus: Connected";
	}
	else// system link satus is bad
	{
		c_MCEHealtheStatusIcon.DestroyWindow();
		c_MCEHealtheStatusIcon.Create(&m_wndStatusBar, ID_GLIDE_HEALTH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[1]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_MCEHealtheStatusIcon.SetIcon(icon);
		m_szMCEPaneTooltipText="Marina Coastal Expressway Connection \nStatus: Disconnected";
	}

	return 1L;
}
*/
/*************************************************************************
 *
 * Glide_Health_Status()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   Indicate the GLlide Health status at Statusbar, the icon in the statusbar shall indicate the changes,
 *	The function is triggered from Event Channel
 *
 ************************************************************************/
LRESULT CMainFrame::Glide_Health_Status(WPARAM wParam, LPARAM lParam)
{
	/*if (bCurrentGlide_Status == true) // system link status is ok
	  {
	  m_wndStatusBar.SetPaneText (GLIDE_STATUS_LOCATION, "Ok", TRUE);
	  }
	  else // system link satus is bad
	  {
	  m_wndStatusBar.SetPaneText (GLIDE_STATUS_LOCATION, "Error", TRUE);
	  }
	  */
	static int icons[] = {IDI_CONNECT, IDI_DISCONNECT};

	if (bCurrentGlide_Status == true)  // system link status is ok
	{
		c_GLIDEHealthStatusIcon.DestroyWindow();

		c_GLIDEHealthStatusIcon.Create(&m_wndStatusBar, ID_GLIDE_HEALTH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[0]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_GLIDEHealthStatusIcon.SetIcon(icon);
		m_szGLIDEPaneTooltipText="GLIDE Connection \nStatus: Connected";
	}
	else// system link satus is bad
	{
		c_GLIDEHealthStatusIcon.DestroyWindow();
		c_GLIDEHealthStatusIcon.Create(&m_wndStatusBar, ID_GLIDE_HEALTH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[1]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_GLIDEHealthStatusIcon.SetIcon(icon);
		m_szGLIDEPaneTooltipText="GLIDE Connection \nStatus: Disconnected";
	}

	return 1L;
}

/*************************************************************************
 *
 * EquipmentTagged()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   If any equipment is tagged, the icon in the statusbar shall indicate the changes,
 *	The function is triggered from Event Channel
 *
 ************************************************************************/
LRESULT CMainFrame::EquipmentTagged(WPARAM wParam, LPARAM lParam)
{
#if FALSE
#ifdef ENABLE_LOG
	CString sValue;
	sValue.Format("%d", wParam);
	log.InsertExceptionError("Tagged Value Received From OIE: ", sValue);
#endif
#endif

	if (wParam == 1)
	{
		m_wndStatusBar.SetPaneText (TAGGING_STATUS_LOCATION, "Yes", TRUE);
	}

	else
	{
		m_wndStatusBar.SetPaneText (TAGGING_STATUS_LOCATION, "No", TRUE);
	}

	return 1L;
}

/*************************************************************************
 *
 * CORBA_Connection_Status()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *	If CORBA conection status changed (Up/Down), the icon in the statusbar shall indicate the changes,
 *	The function is triggered from Event Channel
 *
 ************************************************************************/
LRESULT CMainFrame::CORBA_Connection_Status(WPARAM wParam, LPARAM lParam)
{
	static int icons[] = {IDI_SERVERCONNECT, IDI_SERVERDISCONNECT};
	if (wParam == 0) // system link status is ok
	{
		c_ServerHealthStatusIcon.DestroyWindow();

		c_ServerHealthStatusIcon.Create(&m_wndStatusBar,ID_INDICATOR_CONNECTION, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[0]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_ServerHealthStatusIcon.SetIcon(icon);
		m_szServerPaneTooltipText="i-Transport OIE Connection \nStatus: Connected";
	}

	if (wParam == 1) // system link satus is bad
	{
		c_ServerHealthStatusIcon.DestroyWindow();
		c_ServerHealthStatusIcon.Create(&m_wndStatusBar,ID_INDICATOR_CONNECTION, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[1]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_ServerHealthStatusIcon.SetIcon(icon);
		m_szServerPaneTooltipText="i-Transport OIE Connection \nStatus: Disconnected";
	}

	return 1L;
}

LRESULT CMainFrame::SetCurrentAIDStatus(WPARAM wParam, LPARAM lParam)
{
	if (wParam == 1) // expressway
	{
		switch(lParam)
		{
			case 0:
				bCurrentAIDStatus = true;
				bEAIDMenu = true;
				break;
			case 1:
				bCurrentAIDStatus = false;
				bEAIDMenu = true;
				break;
			case 2:
				bEAIDMenu = false;
				break;
		}
	}

	if (wParam == 0) // arterial road
	{
		switch(lParam)
		{
			case 0:
				bCurArtAIDStatus = true;
				bAAIDMenu = true;
				break;
			case 1:
				bCurArtAIDStatus = false;
				bAAIDMenu = true;
				break;
			case 2:
				bAAIDMenu = false;
				break;
		}
	}

	return 1L;
}

void CMainFrame::SelectAnticipatedIR(CString sIR_ID)
{
	CString sID;
	bool bOpen(false);
	int nSel(-1);
	char *sUserID;

	CCorbaIwClient *pIwClient = pApp->pCorbaIW->GetIwCorbaClient();
	CElsAllView * elsAllView= NULL;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			sID = sIR_ID;
			break;
		case FALLBACK_MODE:
			sUserID = strdup((LPCSTR)pApp->sUserID);
			sID.Format("%d",pIwClient->GetIRIDbyElsID(sUserID, atol(sID)));

			break;
	}

	elsAllView = pApp->pIRHandling->FindIRWindow(atol(sID));

	if (elsAllView == NULL)
		bOpen = false;
	else
		bOpen = true;

	if (bOpen == false) // IR not opened yet
	{
		pApp->pIRHandling->CO_Get_IR(atol(sID));
	}

	else // High light current IR
	{
		elsAllView->SetActiveWindow();
	}
}

/*************************************************************************
 *
 * AnticipatedIRTimeUp()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   When the Anticipate IR times up , A Message box will show. User choose can chosse Yes to view this IR.
 *
 ************************************************************************/
LRESULT CMainFrame::AnticipatedIRTimeUp(WPARAM wParam, LPARAM lParam)
{
	if (bMainFrameVisible == false)
		return 1L;

	try
	{
		//	CAnticipatedIRTimeUpDlg timeup_dialog;
		if (m_Globe.sCurrentUserID.Compare("") != 0) { // if operator hasn't logged in, do not show window
			IWErrorMsgDlg timeup_dialog;
			timeup_dialog.nType = 4;
			CString sIR_ID, sMsg;
			sIR_ID.Format("%d", wParam);
			sMsg = "Do you want to view IR "+ sIR_ID;
			sMsg = sMsg +"?";
			timeup_dialog.m_sTitle = "IW Message";
			timeup_dialog.m_sMsg = sMsg;

			//	timeup_dialog.IR_ID = wParam;
			//	timeup_dialog.Start_Time = lParam;

			if (timeup_dialog.DoModal() == IDYES)
			{
				OnEventsElsViewEdit();
				SelectAnticipatedIR(sIR_ID);
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CMainFrame::AnticipatedIRTimeUp"), _T("error"));
	}

	return 1L;
}

void CMainFrame::OnEventsNewfax()
{
	// Unset the new fax flag
	CFaxTemplateForm::m_FaxType = "NEW";
	CFaxTemplateForm::m_bDirectSend = false;

	if(m_pFaxTemplateForm==NULL)
	{
		pApp->LaunchView("FaxTemplate");
	}
	else
	{
		MDIActivate(m_pFaxTemplateForm);
		m_pFaxTemplateForm->ShowWindow(SW_RESTORE);
	}
}

/*
   Miscellaneous option, to let the OIE to reload the Property file
   */

void CMainFrame::OnReloadpropertyfile()
{
	CCorbaIwClient* pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	char *pUser = strdup((LPCSTR)m_Globe.sCurrentUserID);
	BOOL bRes = pCorbaClient->ReloadOIEPropertyFile(pUser);

	IWErrorMsgDlg dlg;

	if (bRes == TRUE)
	{
		dlg.nType = 3;
		dlg.m_sTitle ="IW Message";
		dlg.m_sMsg = "Successfully reloaded the OIE property file!";
	}
	else
	{
		dlg.nType = 1;
		dlg.m_sTitle = "IW Error";
		dlg.m_sMsg = "Failed in reloading the OIE property file.";
	}

	dlg.DoModal();
}

void CMainFrame::OnSize(UINT nType, int cx, int cy)
{
	CMDIFrameWnd::OnSize(nType, cx, cy);

	c_ServerHealthStatusIcon.Reposition();
	c_HealthStatusIcon.Reposition();
	c_EMASHealthStatusIcon.Reposition();
	c_EAHealthStatusIcon.Reposition();
	c_GLIDEHealthStatusIcon.Reposition();
	c_UMHHealthStatusIcon.Reposition();
	c_STHealthStatusIcon.Reposition();
	c_KPEHealthStatusIcon.Reposition();
}

void CMainFrame::OnTimer(UINT nIDEvent)
{
	if (pApp->pCorbaIW == NULL)
		return;

	// if corba failure is true
	if (pApp->pCorbaIW->GetIWCorbaStatus() == true)
		return;

	switch(nIDEvent)
	{
		case TIMER_GET_SYSTEM_STATUS:
			GetSystemStatus();
			break;
		case TIMER_RETRIEVE_OPE_ALARM:
			RetrieveOPEAlarm();
			RetrieveOPEAlarmKPE();
			break;
		case TIMER_CLEAR_ALERT:
			DeleteClosedAlerts();
			break;
		case TIMER_CLEAR_TECH_ALARM:
			DeleteClosedTechAlarms();
			break;
		case TIMER_CLEAR_READING_ALARM:
			DeleteClosedReadingAlarms();
			break;
		case TIMER_UPDATE_ELS_ID:
			UpdateELS_ID(m_updateIrIdQueue);
			break;
		case TIMER_ASK_RESTART_CCM:
			AskForRestart();
			break;
	}

	CMDIFrameWnd::OnTimer(nIDEvent);
}

/*************************************************************************
 *
 * GisTriggerEquipControl()
 *
 * Parameter :
 *
 * CString sEqtID -  Equipment ID
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   This function willtrigger Equip Control from GIS
 *
 *  Yang xiaobo modified 01/05/2006
 *   Modal Dialog Box Open memory leak bug fixed.
 *   Only one dialog box opened from GIS trigger at same time.
 *
 ************************************************************************/
void CMainFrame::GisTriggerEquipControl(CString sEqtID)
{
	bool bRes(false);

	if  (nGisTriggerEqCtl > 0 ) return;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			bRes = true;
			break;
		case FALLBACK_MODE:
			bRes = true;
			break;
	}

	if (bRes == false)
		return;

	pEquipEditDlg =  new CEquipEditCtrlDlg();
	CEquipCtrlSubDlg	equipCtrlSubDlg;

	CString strEqType;
	int iPos = sEqtID.Find("|");
	strEqType = sEqtID.Left(3);

	if (strEqType.CompareNoCase("CCT") == 0) {
		strEqType = "CCTC";
	}

	if (strEqType.CompareNoCase("FCT") == 0) {			//WangDa modified for WVT version
		strEqType = sEqtID.Left(iPos) ;
	}

	if (strEqType.CompareNoCase("WSV") == 0) {			//WangDa added for WVT version
		strEqType = sEqtID.Left(iPos) ;
		strEqType.Replace("WSV","WVT");
	}

	if (strEqType.CompareNoCase("SGT") == 0) {			//Zhenbiao added for SGT version
		strEqType = sEqtID.Left(iPos) ;
	}

	if (EquipIdParser::IsEAVms(sEqtID.Right(sEqtID.GetLength()-iPos-1)))
	{
		strEqType = EquipIdParser::GetEaEquipType(sEqtID.Right(sEqtID.GetLength()-iPos-1));
	}
	log.Trace("GisTriggerEquipControl()", "eqt type = " + strEqType);

	for (int i=0; i<(equipCtrlSubDlg.iTotalEquipmentCtl); i++) {
		if (strEqType.Compare(equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName) == 0) {
			//	pEquipEditDlg->sEqtType = equipCtrlSubDlg.stEquipmentCtl[i].sName;
			pEquipEditDlg->sEqtType = equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName;
			break;
		}
	}

	pEquipEditDlg->sEqtID = sEqtID;
	sEqtID.Replace("WSV","WVT");
	// GIS Equipment Control
	pEquipEditDlg->DoAction("GIS_EC", sEqtID);

	CEquipEditCtrlDlg::nDlgType = 1;
	int nRes = IDCANCEL;
	if (nGisTriggerEqCtl == 0)
	{
		nGisTriggerEqCtl = nGisTriggerEqCtl+1;
		nRes = pEquipEditDlg->DoModal();
	}

	if ( nRes == IDOK)
	{
		nGisTriggerEqCtl = nGisTriggerEqCtl -1;
		delete pEquipEditDlg;
		// close the single equipment control window
		pEquipEditDlg = NULL;
		return;
	}
}

/*************************************************************************
 *
 * ReSendEquipControl()
 *
 * Parameter :
 *
 * CString sEqtID - Equipment ID
 * CString sType  - Equipment Type
 * CString sCommand - Command
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   This function willtrigger Equip Control from No Attr List
 *
 *  Yang xiaobo
 *   Version 6.37
 *
 ************************************************************************/
void CMainFrame::ReSendEquipControl(CString sEqtID, CString sEqtType, CString sCommand)
{
	bool bRes(false);

	////////////// rerurn avoid memeory leak //////////////////////////
	if  (nReSendTriggerEqCtl > 0 ) return;
	///////////////////////////////////////////////////////////////////

	pEquipEditDlg =  new CEquipEditCtrlDlg();
	CEquipCtrlSubDlg	equipCtrlSubDlg;
	int nRes;

	for (int i=0; i<(equipCtrlSubDlg.iTotalEquipmentCtl); i++) {
		if (sEqtType.Compare(equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName) == 0) {
			pEquipEditDlg->sEqtType = equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName;
			break;
		}
	}

	pEquipEditDlg->sEqtID = sEqtID;
	pEquipEditDlg->DoAction("ReSendCommand", sCommand);

	CEquipEditCtrlDlg::nDlgType = 1;
	if (nReSendTriggerEqCtl == 0)
	{
		nReSendTriggerEqCtl = nReSendTriggerEqCtl+1;
		nRes = pEquipEditDlg->DoModal();
	}

	if ( nRes == IDOK)
	{
		nReSendTriggerEqCtl = nReSendTriggerEqCtl -1;
		delete pEquipEditDlg;
		// close the single equipment control window
		pEquipEditDlg = NULL;
		return;
	}
}

/*************************************************************************
 *
 * GisTriggerJunctionControl()
 *
 * Parameter :
 *
 * CString sEqtID -  Equipment ID
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   This function will trigger Junction Control from GIS
 *   Yang xiaobo modified 01/05/2006
 *   Only one dialog box opened from GIS trigger at same time.
 *
 ************************************************************************/
void CMainFrame::GisTriggerJunctionControl(CString sEqtID)
{
	if (nGisTriggerJunctionCtl > 0) return ;

	bool bRes(false);
	int nResponse;

	CJunctionCtrlDlg junctionCtrlDlg;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			bRes = true;
			break;
		case FALLBACK_MODE:
			bRes = true;
			break;
	}

	if (bRes == false)
		return;

	if (bCurrentGlide_Status)
		junctionCtrlDlg.DoAction("Control", sEqtID);
	else
		junctionCtrlDlg.DoAction("OffLine", "");

	if (nGisTriggerJunctionCtl == 0)
	{
		nGisTriggerJunctionCtl = nGisTriggerJunctionCtl+1;
		nResponse = junctionCtrlDlg.DoModal();
	}

	if ( nResponse == IDOK)
	{
		nGisTriggerJunctionCtl = nGisTriggerJunctionCtl -1 ;
		return;
	}
}

LRESULT CMainFrame::ShowActivationPlanStatus(WPARAM wParam, LPARAM lParam)
{
	CString sDesc;
	if (wParam == 1)
	{
		//	m_wndStatusBar.SetPaneText (FIRE_PLAN_TEXT_POS, "Activation Fire Plan in Progress", TRUE);
		sDesc.Format("Fire Zone %d Plan Activated", lParam);
		m_wndStatusBar.SetPaneText (FIRE_PLAN_STATUS_LOCATION, sDesc, TRUE);
		//	m_wndStatusBar.SetPaneText (FIRE_PLAN_STATUS_LOCATION, "Fire Plan in Progress", TRUE);
	}

	if (wParam == 2)
	{
		m_wndStatusBar.SetPaneText (FIRE_PLAN_STATUS_LOCATION, _T(""), TRUE);
	}

	return 1L;
}

//*YL*--------------------------------------------------------
void CMainFrame::OnConfigurationVmsdefaultmessage()
{
	CVmsDefaultDlg vmsDefaultDlg;
	int nResponse = vmsDefaultDlg.DoModal();
}

void CMainFrame::OnCfgUserProfile()
{
	CUserProfileDlg userProfileDlg;
	int nResponse = userProfileDlg.DoModal();
}

void CMainFrame::OnCfgChangeUserPwd()
{
	CChangeUserPwdDlg changeUserPwdDlg;
	int nResponse = changeUserPwdDlg.DoModal();
}

void CMainFrame::OnCfgVmsLibConfig()
{
	CVmsLibDlg vmsLibDlg;
	int nResponse = vmsLibDlg.DoModal();
}

void CMainFrame::OnCfgVmsLibExport()
{
	CVmsLibImport vmsLibImportDlg;
	vmsLibImportDlg.sMode = "Exp";
	int nResponse = vmsLibImportDlg.DoModal();
}

void CMainFrame::OnCfgVmsLibImport()
{
	CVmsLibImport vmsLibImportDlg;
	vmsLibImportDlg.sMode = "Imp";
	int nResponse = vmsLibImportDlg.DoModal();
}

/*************************************************************************
 *
 * InitViews()
 *
 * Parameter :
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   Initialize view layout when use login base on user profile.
 *   Initialize some other status
 *
 ************************************************************************/
//************************************
// Method:    InitViews
// FullName:  CMainFrame::InitViews
// Access:    public 
// Returns:   void
// Qualifier:
//************************************
void CMainFrame::InitViews()
{
	CFunctionControl funcCtrl;
	CString sUserTitle = funcCtrl.GetUserTitle();

	if (sUserTitle == "DO") {
		pApp->LaunchView("ElsListView");
		pApp->LaunchView("TechAlarmView");
		pApp->LaunchView("TrafficAlertView");
		pApp->LaunchView("ReadingView");
	}

	if (sUserTitle == "OPER(0)") {
		pApp->LaunchView("ElsListView");
		pApp->LaunchView("TechAlarmView");
		pApp->LaunchView("TrafficAlertView");
		pApp->LaunchView("ReadingView");
	}

	if (sUserTitle == "OPER(1)") {
		pApp->LaunchView("ElsListView");
		pApp->LaunchView("TechAlarmView");
		pApp->LaunchView("TrafficAlertView");
		pApp->LaunchView("ReadingView");
	}

	if (sUserTitle == "FC") {
		/////////////////////////////////////////////////// yxb 18/07/2005
		RECT rc;
		// To place work order view
		pApp->LaunchView("WorkOrderView");

		rc.top=0;
		rc.bottom=442+18;  //by yxb to resize the list view. 11/09/2005
		rc.left=0;
		rc.right=640;  	// *1.53226
		m_pWorkOrderView->SetWindowPos(NULL, rc.left, rc.top, rc.right, rc.bottom, SWP_SHOWWINDOW);

		// To place Tech alarm view
		pApp->LaunchView("TechAlarmView");

		// To place 72 hour work order view list
		pApp->LaunchView("72WorkOrderView");

		rc.top=442+18; //443+17;   //by yxb to resize the list view. 11/09/2005
		rc.bottom=442+18; //+34; // 1024-990   //by yxb to resize the list view. 11/09/2005
		rc.left=0;
		rc.right=640;  	// *1.53226
		m_p72HourWorkOrderView->SetWindowPos(NULL, rc.left, rc.top, rc.right, rc.bottom, SWP_SHOWWINDOW);

		// To place reading alarm view
		pApp->LaunchView("ReadingView");

		rc.top=442+18; //443+17;    //by yxb to resize the list view. 11/09/2005
		rc.bottom=442+18; //34; // 1024-990 //by yxb to resize the list view. 11/09/2005
		rc.left=640;
		rc.right=640;  	// *1.53226
		m_pReadingView->SetWindowPos(NULL, rc.left, rc.top, rc.right, rc.bottom, SWP_SHOWWINDOW);

		//////////////////////////////////////////////////////////////////////////////////////////////////////////
	}

	CIWErrorLog Log;
	Log.Trace("CMainFrame::InitViews", "Main frame is visible.");
	bMainFrameVisible = true;

	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("ccstg_ve1")), 0);
	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("ccstg_ve2")), 0);
	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("ccstg_ve3")), 0);
	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("ccstg_ve4")), 0);

	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("FCT")), 0);

	//	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("ccstg_ven")), 0);

	PostMessage(WM_CORBA_CONNECTION_STATUS, 0, 0);

	long nEAID(-1), nAAID(-1);// = GetCurrentAIDStatus(ART_AID_FLAG);

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			nEAID = GetCurrentAIDStatus(EWAY_AID_FLAG);
			nAAID = GetCurrentAIDStatus(ART_AID_FLAG);
			// Inteprete Expressway AID
			IntepreteAID(nEAID, bCurrentAIDStatus);
			// Inteprete Arterial Road AID
			IntepreteAID(nAAID, bCurArtAIDStatus);
			break;
		case FALLBACK_MODE:
			SetAIDMenu(false);
			break;
	}

	Get_Link_Send_Status();

	// The main window has been initialized, so show and update it.
}

void CMainFrame::OnUpdateConfigurationTtdthreshold(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	//	pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_TTD_THRESHOLD"));
	//  pCmdUI->Enable(FALSE);
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			//pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_TTD_THRESHOLD"));
			pCmdUI->Enable(FALSE);

			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateCfgUserProfiel(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_IW_USER"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateCfgPictogram(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			//pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_VMS_PICCODE"));
			pCmdUI->Enable(FALSE);
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateConfigurationAvalanche(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	BOOL bFlag1 = funcCtrl.IsFunctionValid("AVALANCHE_FILTER");
	BOOL bFlag2 = funcCtrl.IsZoneMatched(TUNNEL_ZONE);
	pCmdUI->Enable(bFlag1 && bFlag2);
}

void CMainFrame::OnUpdateConfigurationVmsdefaultmessage(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_VMS_DEF_MSG"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateCfgPmcsTag(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	BOOL bFlag1 = funcCtrl.IsFunctionValid("TAGGING");
	BOOL bFlag2 = funcCtrl.IsZoneMatched(TUNNEL_ZONE);
	pCmdUI->Enable(bFlag1 && bFlag2);
}

void CMainFrame::OnUpdateCfgVmsLibConfig(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_VMS_LIB"));	//*YL*
}

void CMainFrame::OnUpdateCfgVmsLibExport(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("IMP_EXP_VMS_LIB"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateCfgVmsLibImport(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("IMP_EXP_VMS_LIB"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateConfigurationIrlabel(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_IR_LABEL"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateCfgFaxeventinfo(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_FAX_TEMPL"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateCfgFaxrecipientsAddrbk(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_PARTNER"));	//*YL*
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateCfgFaxserverproperties(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_FAX_TEMPL"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsActionplanPredefinedplan(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_PP"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateHisTechAlarm(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_HIST_TECH_ALARM"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_HIST_TECH_ALARM"));
			//	pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateHistoryOperatorcommand(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_OPTR_CMD_LOG"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_OPTR_CMD_LOG"));
			//pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateHistoryTrafficalert(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_HIST_TRAFFIC_ALERT"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateEventsTrafficalert(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_TRAFFIC_ALERT"));
}

void CMainFrame::OnUpdateEventsTechnicalalarmTechnicalalarm(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_TECH_ALARM"));
}

void CMainFrame::OnUpdateEventsTechnicalalarmReadingmeasure(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_READING_ALARM"));
}

void CMainFrame::OnUpdateEventsTechnicalalarm48h(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_48HR_LIST"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateEventsNewfax(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	BOOL bIR = funcCtrl.IsFunctionValid("SEND_IR_FAX_PAGING");			//*YL*
	BOOL bTA = funcCtrl.IsFunctionValid("SEND_TA_FAX_PAGING");			//*YL*
	pCmdUI->Enable(bIR || bTA);													//*YL*
}

void CMainFrame::OnUpdateEventsJunctionctrl(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CTRL_GLIDE_SIGNAL"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CTRL_GLIDE_SIGNAL"));
			break;
	}
}

void CMainFrame::OnUpdateEventsEquipmentcontrol(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_EQT_STATUS"));
			break;
		case FALLBACK_MODE:
			break;
	}
}

void CMainFrame::OnUpdateEventsElsViewedit(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_IR"));
}

void CMainFrame::OnUpdateEventsElsCreateWeather(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
}

void CMainFrame::OnUpdateEventsElsCreateVehiclebreakdown(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
}

void CMainFrame::OnUpdateEventsElsCreateUnattendedvehicle(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
}

void CMainFrame::OnUpdateEventsElsCreateSlowtraffic(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
}

void CMainFrame::OnUpdateEventsElsCreateRoadworks(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
}

void CMainFrame::OnUpdateEventsElsCreateRoadblock(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
}

void CMainFrame::OnUpdateEventsElsCreateObstacles(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
}

void CMainFrame::OnUpdateEventsElsCreateMiscellaneous(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
}

void CMainFrame::OnUpdateEventsElsCreateDiversion(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
}

void CMainFrame::OnUpdateEventsElsCreateArtWeather(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsElsCreateArtVehiclebreakdown(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsElsCreateArtUnattendedvehicle(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsElsCreateArtSlowtraffic(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsElsCreateArtRoadworks(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsElsCreateArtRoadblock(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsElsCreateArtObstacles(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsElsCreateArtMiscellaneous(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsElsCreateArtDiversion(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsElsCreateArtAccident(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
	}
}

void CMainFrame::OnUpdateEventsElsCreateAccident(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_IR"));
}

void CMainFrame::OnUpdateEventsActionplanImplement(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("IMPLEMENT_PP"));
}

void CMainFrame::OnUpdateForceLogout(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("FORCE_LOGOUT"));
}

void CMainFrame::OnUpdateReloadpropertyfile(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("RELOAD_OIE_PROP"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateHistoryIr(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_HIST_IR"));
}

void CMainFrame::OnHistoryIr()
{
	if(m_pIRHis==NULL)
	{
		pApp->LaunchView("IRHis");
	}
	else
	{
		MDIActivate(m_pIRHis);
		m_pIRHis->ShowWindow(SW_RESTORE);
	}
}

LRESULT CMainFrame::GisDownMsg(WPARAM wParam, LPARAM lParam)
{
	if (bMainFrameVisible == false)
		return 1L;

	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "Notification";
	ErrorDlg.nType = 3;
	ErrorDlg.m_sMsg = "GIS database compression is under processing,\nGIS is shutting down ! ";
	ErrorDlg.DoModal();
	return 1L;
}
//*YL*--------------------------------------------------------

void CMainFrame::OnForceLogout()
{
	CForceUserLogout Dlg;

	Dlg.DoModal();
}

//////////////////////////////////////////////////////////////////////////
//    Kok Wee
//////////////////////////////////////////////////////////////////////////

void CMainFrame::OnEventsNewMessage()
{
	CMessagingSvcDlg dlg;
	CMessagingSvcDlg::m_MsgType = "NEW";
	dlg.DoModal();
}

LRESULT CMainFrame::UPDATE_ELS_ID1(WPARAM wParam, LPARAM lParam)
{
	return 1L;
}

LRESULT CMainFrame::UPDATE_ELS_ID2(WPARAM wParam, LPARAM lParam)
{
	long els_id1, els_id2;
	els_id1 = wParam;
	els_id2 = lParam;

	int nSize = pApp->pIRHandling->active_ir_array.GetSize();
	HANDLE handle;

	for (int i=0; i<nSize; i++) {
		handle = pApp->pIRHandling->active_ir_array.ElementAt(i);

		((CElsAllView*)handle)->UpdateElS_ID2(els_id1, els_id2);
	}

	return 1L;
}

/*************************************************************************
 *
 * PlatformInitialize()
 *
 * Parameter :
 *
 * Return Value:
 *
 *  bool  - True if successful ,false otherwise
 *
 * Description:
 *   Platform Initialize Load Platform Config File
 *
 ************************************************************************/
bool CMainFrame::PlatformInitialize()
{
	CString strTempTitle;
	GetWindowText(strOTitle);
	strTempTitle = strOTitle +" ";
	strTempTitle = strTempTitle + " ";
	strTempTitle = strTempTitle +" Mode: Platform/";
	SetWindowText(strTempTitle);

	if (!pApp->LoadPlatformConfig())
	{
		return false;
	}

	if (pApp->sLaunchGIS.CompareNoCase("Yes") == 0)
	{
		bSocketConnected = false;
		log.InsertLog("Socket", "CMainFrame::PlatformInitialize", "GIS socket connection OK.");
	}
	else
	{
		bSocketConnected = true;
		log.InsertLog("Socket", "CMainFrame::PlatformInitialize", "GIS socket connection NOT OK.");
	}

	//	pApp->LaunchIWCorba();

	return true;
}

static bool GetFallbackSSHCredentials(CString& username, CString& password)
{
	CConfigFile configFile;
	CString paramFile;
	_bstr_t sUsername, sPassword;
	paramFile.Format(CGlobeVar::CCM_PATH + "SettingFB.cfg");
	if (!configFile.SetConfigFile(paramFile))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Set Config File to " + paramFile;
		Dlg.DoModal();
		return false;
	}
	if (!configFile.GetTagValue("[SSH Username]", sUsername))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [SSH Username] field, please check the " + paramFile + " file.";
		Dlg.DoModal();
		return false;
	}
	if (!configFile.GetTagValue("[SSH Password]", sPassword))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [SSH Password] field, please check the " + paramFile + " file.";
		Dlg.DoModal();
		return false;
	}
	username = (char*)sUsername;
	password = (char*)sPassword;
	return true;
}

/*************************************************************************
 *
 * FallbackInitialize()
 *
 * Parameter :
 *
 * Return Value:
 *
 *  bool  - True if successful ,false otherwise
 *
 * Description:
 *   Fallback Initialize Load Platform Config File
 *
 ************************************************************************/
bool CMainFrame::FallbackInitialize()
{
	CString strTempTitle;
	GetWindowText(strOTitle);
	strTempTitle = strOTitle +" ";
	strTempTitle = strTempTitle + " ";
	strTempTitle = strTempTitle +" Mode: Fallback/";
	SetWindowText(strTempTitle);

	if (!pApp->LoadFallbackConfig())
	{
		return false;
	}

	/* if operator choose to start service, Start up the name server, and OIE */
	if (pApp->bStartService == TRUE)
	{
		CFBServerSelDlg dlg;
		if (dlg.DoModal() == IDOK)
		{
			//CUserCheckDlg m_UserCheckDlg;
			//m_UserCheckDlg.SetMode(SSH_LOGIN);
			//m_UserCheckDlg.DoModal();
			CString sIpAddress = dlg.GetIPAddress();
			//CString sUserID = m_UserCheckDlg.sLoginID;
			//CString sPassword = m_UserCheckDlg.sPassword;
			//AfxMessageBox("Starting fallback service at " + sIpAddress + " " + sUserID + " " + sPassword);
			CString sUserID, sPassword;
			if (!GetFallbackSSHCredentials(sUserID, sPassword))
				return false;

			StartupFallbackService(dlg.GetIPAddress(), sUserID, sPassword);
		}
		//StartupFallbackService();
		log.Trace("FallbackUDPListen()", "After StartupFallbackService()");
	}

	if (pApp->sLaunchGIS.CompareNoCase("Yes") == 0)
	{
		bSocketConnected = false;
		log.InsertLog("Socket", "CMainFrame::FallbackInitialize", "GIS socket connection OK.");
	}
	else
	{
		bSocketConnected = true;
		log.InsertLog("Socket", "CMainFrame::FallbackInitialize", "GIS socket connection OK.");
	}

	FallbackUDPListen(); //Start UDP listening socket

	/* Once received notification from OIE, start corba service */
	if (!(m_ReceiveUDPThread = AfxBeginThread(ReceiveUDPMsg, this)))
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg  = "Failed in running the UDP listen thread!";
		dlg.DoModal();
		return false;
	}
	/* Start Fallback Corba*/

	return true;
}

BOOL CMainFrame::FallbackUDPListen()
{
	log.Trace("FallbackUDPListen()", "Starts");
	UINT nPort= pApp->nUDPPort;
	//	UINT nPort=UDP_SOCKET_PORT;
	int iReturn;

	CString m_szError;
	CUDPConSock* pUDPSocket = new CUDPConSock();

	//	m_pUDPListenSock = new CUDPListenSock();
	if (iReturn=pUDPSocket->Create( nPort, SOCK_DGRAM )) /* Initialize the UDP socket*/
	{
		int rflag = 0, flag = 1, len = 0;

		//SetSockOpt or GetSockOpt isn't necessary if we don't want to send or receive broadcast
		if (!pUDPSocket->SetSockOpt(SO_BROADCAST, &flag, sizeof(int)))
		{
			m_szError.Format("SetSockOpt failed to set SO_BROADCAST:% d", pUDPSocket->GetLastError());
			delete pUDPSocket;
			pUDPSocket = NULL;
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = m_szError;
			Dlg.DoModal();
			return FALSE;
		}

		len = sizeof(rflag);

		if (!pUDPSocket->GetSockOpt(SO_BROADCAST, &rflag, &len) && rflag == 0)
		{
			m_szError.Format("GetSockOpt failed to get SO_BROADCAST:% d", pUDPSocket->GetLastError());
			delete pUDPSocket;
			pUDPSocket = NULL;
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg =m_szError;
			Dlg.DoModal();
			return FALSE;
		}

		log.Trace("FallbackUDPListen()", "Ends");
		return TRUE;
	}

	iReturn=GetLastError();

	IWErrorMsgDlg dlg;
	dlg.m_sMsg = "Can't start UDP server socket";
	dlg.nType = 1;
	dlg.DoModal();

	log.Trace("FallbackUDPListen()", "Ends");
	return FALSE;
}

/*************************************************************************
 *
 * DoModeSwitching()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   This function to do swithch mode
 *
 ************************************************************************/
LRESULT CMainFrame::DoModeSwitching(WPARAM wParam, LPARAM lParam)
{
	if (bMainFrameVisible == false)
		return 1L;

	if (wParam == 1)
	{
		System_Msg = "TI-Hub is down, ";
	}
	else if (wParam == 2)
	{
		System_Msg = "OIE-DB is down, ";
	}
	else
	{
		System_Msg = "OI Engine is down,";
	}

	IWErrorMsgDlg dlg;

	dlg.m_sTitle = "IW Error";
	dlg.m_sMsg = System_Msg +" IW Communication failure, approach DO.";
	dlg.nType = 1;
	dlg.DoModal();
	return 1L;
}

/**
  This Function will Make i-transport switch working Mode
  from Platform to Fallback or from Fallback to Platform

  Version 6.15  function log start and end
  */
void CMainFrame::OnModeSwitching()
{
	CConfirmModeSwitchDlg dlg;
	char *cur_user;

	if (dlg.DoModal() == IDOK)
	{
		bool bRet(false);

		bRet = VerifyOperatorValid();

		log.InsertLog(_T("CMainFrame::OnModeSwitching"), _T(""), "Start");

		switch(pApp->nCurrentWorkMode)
		{
			case PLATFORM_MODE:
				// Notify OIE to shutdown

				if (bRet) //only operator has authority to do the shut down OIE
				{
					try{
						cur_user = strdup((LPCSTR)pApp->sUserID);
						pApp->pMiscHandling->ShutdownOIM(cur_user);
					}
					catch(...)
					{
						log.InsertExceptionError(_T(""), "Failed in Shutting down OIE.");
					}
				}
				break;
			case FALLBACK_MODE:
				// Notify OIE to shutdown
				if (bRet) //only operator has authority to do the shut down OIE
				{
					try{
						cur_user = strdup((LPCSTR)pApp->sUserID);
						pApp->pMiscHandling->ShutdownOIM(cur_user);
					}
					catch(...)
					{
						log.InsertExceptionError(_T(""), "Failed in Shutting down OIE.");
					}
				}
				// Kill Fallback Interface
				if (pApp->bStartService == TRUE)
					KillFallbackService();
				break;
		}

		bRet =  ClearActiveWindows(); //Send Logout

		if (bRet == false) // if Clear Active Windows failed
			return;

		char buf[MAX_PATH];
		DWORD dRes = GetModuleFileName(NULL, buf, MAX_PATH); //size of buffer

		CString pAppName = buf;
		PROCESS_INFORMATION piProcInfo;
		STARTUPINFO siStartInfo;

		// Set up members of the PROCESS_INFORMATION structure.

		ZeroMemory( &piProcInfo, sizeof(PROCESS_INFORMATION) );

		// Set up members of the STARTUPINFO structure.

		ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
		siStartInfo.cb = sizeof(STARTUPINFO);

		pApp->WriteInstanceConfig(0);

		log.InsertLog(_T("CMainFrame::OnModeSwitching"), _T(""), "End");

		BOOL bRes =
			CreateProcess(pAppName,
					NULL,
					NULL,
					NULL,
					FALSE,
					0,             // creation flags
					NULL,          // use parent's environment
					NULL,          // use parent's current directory
					&siStartInfo,  // STARTUPINFO pointer
					&piProcInfo);  // receives PROCESS_INFORMATION );

		OnLaunchGis(); // Kill GIS

		m_pSvrListenSock->Close();
		//	if (bRet == true)
		PostMessage(WM_QUIT, NULL, NULL);
	}
}

void CMainFrame::OnUpdateModeSwitching(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	CString sUserID = m_Globe.sCurrentUserID;
	pCmdUI->Enable(funcCtrl.IsFCMModeUser(sUserID) &
			funcCtrl.IsPCMModeUser(sUserID));
}

UINT CMainFrame::ReceiveUDPMsg(LPVOID lParam)
{
	CMainFrame *pFrame = (CMainFrame *) lParam;
	if (pFrame == NULL)
		return 0;
	pFrame->log.Trace("ReceiveUDPMsg()", "Starts");

	pFrame->bReceivedPort = true;

	while(pFrame->bReceivedPort)
	{
		Sleep(100);
	}

	if (pFrame->pApp->bStartService == TRUE)
		pFrame->StartupFallbackEmas2();
	pFrame->pApp->StartCorbaService();
	pFrame->bFBCorbaReady = true;
	pFrame->SetTimer(TIMER_GET_SYSTEM_STATUS, 15*1000, NULL);
	pFrame->log.Trace("ReceiveUDPMsg()", "Ends");
	return 0;
}

/*************************************************************************
 *
 * ClearActiveWindows()
 *
 * Parameter :
 *
 * Return Value:
 *
 *  bool   -  True if successful ,false otherwise
 *
 * Description:
 *   This function will close GIS and all the Views opened when IW logout
 *
 ************************************************************************/
bool CMainFrame::ClearActiveWindows()
{
	bool bRes;

	bRes = IsActionPlanWindowOpen();

	if (bRes == true)
		return false;

	bRes = IsAnyIRWindowOpen();

	if (bRes == true)
		return false;

	pApp->pCorbaIW->GetIwCorbaClient()->Logout(m_Globe.sCurrentUserID,pApp->wKStnId);

	// notify the GIS to logout
	if (m_pConnectedSock !=NULL)
		m_pConnectedSock->SendLogout();

	// close windows
	//	if (m_pFaultListView != NULL) m_pFaultListView->DestroyWindow();
	if (m_pReadingView != NULL) m_pReadingView->DestroyWindow();
	if (m_pTechAlarmView != NULL) m_pTechAlarmView->DestroyWindow();
	if (m_pTrafficAlertView != NULL) m_pTrafficAlertView->DestroyWindow();
	if (m_pTrafficAlertHis != NULL) m_pTrafficAlertHis->DestroyWindow();
	if (m_pTechAlarmHis != NULL) m_pTechAlarmHis->DestroyWindow();
	if (m_pIRListView != NULL) m_pIRListView->DestroyWindow();
	if (m_pFaxTemplateForm != NULL) m_pFaxTemplateForm->DestroyWindow();
	if (m_pIRHis != NULL) m_pIRHis->DestroyWindow();
	if (m_pEquipStatusHis != NULL) m_pEquipStatusHis->DestroyWindow();
	if (m_pOprCmdHis != NULL) m_pOprCmdHis->DestroyWindow();
	if (m_pReadingAlarmHis != NULL) m_pReadingAlarmHis->DestroyWindow();

	if (m_pWorkOrderView != NULL)  m_pWorkOrderView->DestroyWindow();
	if (m_p72HourWorkOrderView != NULL) m_p72HourWorkOrderView->DestroyWindow();
	if (m_pOPEStatusView != NULL) m_pOPEStatusView->DestroyWindow();
	if (m_pEaOPEStatusView != NULL) m_pEaOPEStatusView->DestroyWindow();
	if (m_pHistWorkOrderView != NULL) m_pHistWorkOrderView->DestroyWindow();

	if (m_pOPEStatusViewKpe != NULL) m_pOPEStatusViewKpe->DestroyWindow();
	if (m_pOPEStatusViewNoRT != NULL) m_pOPEStatusViewNoRT->DestroyWindow();

	return true;
}

void CMainFrame::OnUpdateCfgChangeUserPwd(CCmdUI* pCmdUI)
{
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			// ToDo
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

//////////////////////////////////////////////////////////////////////////
// Platform KB status
//////////////////////////////////////////////////////////////////////////
void CMainFrame::OnPcmAuto()
{
	// Only DO has the permission to set inference to auto mode
	//	bIFMOnOff = true;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pApp->pMiscHandling->SwitchIFM(true);
			break;
		case FALLBACK_MODE:
			break;
	}
}

void CMainFrame::OnUpdatePcmAuto(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			if ( (bIFMMenu == false)
					||
					(funcCtrl.IsFunctionValid("SWITCH_IFM") == FALSE)
			   )
			{
				pCmdUI->Enable(FALSE);
				//	break;
			}
			else
			{
				pCmdUI->Enable(TRUE);
			}

			if (bIFMOnOff == true)
			{
				pCmdUI->SetCheck(1);
			}
			else
			{
				pCmdUI->SetCheck(0);
			}

			break;
		case FALLBACK_MODE:
			if (bAPStatus == true)
			{
				pCmdUI->SetCheck(TRUE);
			}

			break;
	}
}

void CMainFrame::OnPcmManual()
{
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pApp->pMiscHandling->SwitchIFM(false);
			break;
		case FALLBACK_MODE:
			break;
	}
}

void CMainFrame::OnUpdatePcmManual(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			if ( (bIFMMenu == false)
					||
					(funcCtrl.IsFunctionValid("SWITCH_IFM") == FALSE)
			   )
			{
				pCmdUI->Enable(FALSE);
			}

			else
			{
				pCmdUI->Enable(TRUE);
			}

			if (bIFMOnOff == false)
			{
				pCmdUI->SetCheck(1);
			}
			else
			{
				pCmdUI->SetCheck(0);
			}
			break;

		case FALLBACK_MODE:
			if (bAPStatus == false)
			{
				pCmdUI->SetCheck(TRUE);
			}
			break;
	}
}

//////////////////////////////////////////////////////////////////////////
// Fallback KB status
//////////////////////////////////////////////////////////////////////////
/*************************************************************************
 *
 * AP_Status_Changed()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   EMAS AP application down(1) or up(0)
 *
 ************************************************************************/
LRESULT CMainFrame::AP_Status_Changed(WPARAM wParam, LPARAM lParam)
{
	short status = lParam;
	if (status == 0)
	{
		bAPStatus = true;
	}
	else
	{
		bAPStatus = false;
	}

	return 1L;
}

void CMainFrame::OnLaunchGis()
{
	// TODO: Add your command handler code here
	if (bSocketConnected == true)  //GIS already connected,
		{
			/* Stop the GIS */
			pApp->pMiscHandling->Switch_IW_Gis(0, false);
		}

	else
	{
		pApp->pMiscHandling->Switch_IW_Gis(1, false);
		/* Start the GIS */
	}
}

void CMainFrame::OnUpdateLaunchGis(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	if (bSocketConnected == true)  //GIS already connected,
		{
			pCmdUI->SetText("Stop GIS");
		}

	else
	{
		pCmdUI->SetText("Start GIS");
	}

	pCmdUI->SetRadio(TRUE);
	pCmdUI->Enable(funcCtrl.IsFunctionValid("SWITCH_GIS"));	//*YL*
}

void CMainFrame::KillFallbackService()
{
	// Stop FB NameServer
	//if (pApp->hFBNameSever != NULL)
		//TerminateJobObject(pApp->hJobNameServer, 0);

	//Stop FB EMAS Interface 2
	if (pApp->hFBEmasInf2 != NULL)
		TerminateJobObject(pApp->hJobEMASIntf2, 0);

	//Stop FB monitoring application
	if (pApp->hFBMonitoring != NULL)
		TerminateJobObject(pApp->hJobMonitoring, 0);
}

void CMainFrame::ShowReadyMsg()
{
	if (pApp->bStartService == TRUE)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sTitle = "IW Message";
		dlg.m_sMsg = "Proceed to start the rest of IWs in fallback Mode";
		dlg.DoModal();
	}
}

bool CMainFrame::StartupFallbackEmas2()
{
	/* Run FB EMAS Interface II*/
	CWinThread *t;
	t = AfxBeginThread(pApp->LaunchFBEMASInf2, this);
	if (t != NULL)
	{
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL_2);
		if (rt == WAIT_TIMEOUT) {
			if (t != NULL) {
				TerminateThread(t->m_hThread, 0);
				CloseHandle(t->m_hThread);
			}

			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "IW Error";
			ErrorDlg.m_sMsg = "Start Up Fallback EMAS Interface 2 Time Out ! ";
			ErrorDlg.DoModal();
			return false;
		}
		if (iThreadRetVal == 0) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "IW Error";
			ErrorDlg.m_sMsg = "Start Up Fallback EMAS Interface 2 Failed ! ";
			ErrorDlg.DoModal();
			return false;
		}
		return true;
	}
	else
		return false;
}

bool CMainFrame::StartupFallbackService(CString ip, CString userName, CString password)
{
	m_sshIp = ip;
	m_sshUserName = userName;
	m_sshPassword = password;
	m_namingServerPort = "";
	CWinThread *t;
	DWORD rt;

	if (pApp->startFBinIW) {
		m_namingServerPort = pApp->namingServerPort;
		t = AfxBeginThread(pApp->LaunchFBNameServer, this);
		rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL_2);
		if (rt == WAIT_TIMEOUT) {
			if (t != NULL) {
				TerminateThread(t->m_hThread, 0);
				CloseHandle(t->m_hThread);
			}

			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "IW Error";
			ErrorDlg.m_sMsg = "Start Up Fallback Name Server Time Out ! ";
			ErrorDlg.DoModal();
			return false;
		}
		if (iThreadRetVal == 0) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "IW Error";
			ErrorDlg.m_sMsg = "Start Up Fallback Name Server Failed ! ";
			ErrorDlg.DoModal();
			return false;
		}
	}

	/* Run FB OIE */
	t = AfxBeginThread(pApp->LaunchFBOIE, this);
	rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL_2);
	if (rt == WAIT_TIMEOUT) {
		if (t != NULL) {
			TerminateThread(t->m_hThread, 0);
			CloseHandle(t->m_hThread);
		}

		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback OI Engine Time Out ! ";
		ErrorDlg.DoModal();
		return false;
	}
	if (iThreadRetVal == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback OI Engine Failed ! ";
		ErrorDlg.DoModal();
		return false;
	}

	return true;
}

bool CMainFrame::StartupFallbackService()
{
	/* Launch the name server, and OIE */
	CWinThread *t;

	t = AfxBeginThread(pApp->LaunchFBNameServer, this);
	DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL_2);
	if (rt == WAIT_TIMEOUT) {
		if (t != NULL) {
			TerminateThread(t->m_hThread, 0);
			CloseHandle(t->m_hThread);
		}

		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback Name Server Time Out ! ";
		ErrorDlg.DoModal();
		return false;
	}
	if (iThreadRetVal == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback Name Server Failed ! ";
		ErrorDlg.DoModal();
		return false;
	}

	/* Run FB OIE */
	t = AfxBeginThread(pApp->LaunchFBOIE, this);
	rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL_2);
	if (rt == WAIT_TIMEOUT) {
		if (t != NULL) {
			TerminateThread(t->m_hThread, 0);
			CloseHandle(t->m_hThread);
		}

		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback OI Engine Time Out ! ";
		ErrorDlg.DoModal();
		return false;
	}
	if (iThreadRetVal == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback OI Engine Failed ! ";
		ErrorDlg.DoModal();
		return false;
	}

	/* Run FB EMAS Interface I */
	t = AfxBeginThread(pApp->LaunchFBEMASInf, this);
	rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL_2);
	if (rt == WAIT_TIMEOUT) {
		if (t != NULL) {
			TerminateThread(t->m_hThread, 0);
			CloseHandle(t->m_hThread);
		}

		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback EMAS Interface Time Out ! ";
		ErrorDlg.DoModal();
		return false;
	}
	if (iThreadRetVal == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback EMAS Interface Failed ! ";
		ErrorDlg.DoModal();
		return false;
	}

	/* Run FB EMAS Interface II*/

	t = AfxBeginThread(pApp->LaunchFBEMASInf2, this);
	rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL_2);
	if (rt == WAIT_TIMEOUT) {
		if (t != NULL) {
			TerminateThread(t->m_hThread, 0);
			CloseHandle(t->m_hThread);
		}

		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback EMAS Interface 2 Time Out ! ";
		ErrorDlg.DoModal();
		return false;
	}
	if (iThreadRetVal == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback EMAS Interface 2 Failed ! ";
		ErrorDlg.DoModal();
		return false;
	}

	/* Run FB GLIDE Interface */
	t = AfxBeginThread(pApp->LaunchFBGLIDEInf, this);
	rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL_2);
	if (rt == WAIT_TIMEOUT) {
		if (t != NULL) {
			TerminateThread(t->m_hThread, 0);
			CloseHandle(t->m_hThread);
		}

		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback GLIDE Interface Time Out ! ";
		ErrorDlg.DoModal();
		return false;
	}
	if (iThreadRetVal == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback GLIDE Interface Failed ! ";
		ErrorDlg.DoModal();
		return false;
	}

	/* Run FB ST Interface */
	t = AfxBeginThread(pApp->LaunchFBSTInf, this);
	rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL_2);
	if (rt == WAIT_TIMEOUT) {
		if (t != NULL) {
			TerminateThread(t->m_hThread, 0);
			CloseHandle(t->m_hThread);
		}

		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback ST Interface Time Out ! ";
		ErrorDlg.DoModal();
		return false;
	}
	if (iThreadRetVal == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback ST Interface Failed ! ";
		ErrorDlg.DoModal();
		return false;
	}

	/* Run FB Monitoring Application */
	t = AfxBeginThread(pApp->LaunchFBMonitoring, this);
	rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL_2);
	if (rt == WAIT_TIMEOUT) {
		if (t != NULL) {
			TerminateThread(t->m_hThread, 0);
			CloseHandle(t->m_hThread);
		}

		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback Monitoring Application Time Out ! ";
		ErrorDlg.DoModal();
		return false;
	}
	if (iThreadRetVal == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Start Up Fallback Monitoring Application Failed ! ";
		ErrorDlg.DoModal();
		return false;
	}

	return true;
}

void CMainFrame::OnUpdateEventsNewmessage(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	BOOL bIR = funcCtrl.IsFunctionValid("SEND_IR_FAX_PAGING");
	BOOL bTA = funcCtrl.IsFunctionValid("SEND_TA_FAX_PAGING");
	pCmdUI->Enable(bIR || bTA);
}

void CMainFrame::OnTbNe()
{
	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("ccstg_ve1")), 0);

	CtrlTunnelBoxFromToolbar("ccstg_ve1",bTunnelBox[0]);
}

void CMainFrame::OnUpdateTbNe(CCmdUI* pCmdUI)
{
	CFunctionControl fnctl; //ver 6.30 COR

	if (bMainFrameVisible == false)
		return;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(fnctl.IsFunctionValid("CTRL_EMAS_VENT") ? TRUE:FALSE );
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnTbNw()
{
	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("ccstg_ve2")), 0);

	CtrlTunnelBoxFromToolbar("ccstg_ve2",bTunnelBox[1]);
}

void CMainFrame::OnUpdateTbNw(CCmdUI* pCmdUI)
{
	// pCmdUI->Enable(m_bNW);

	CFunctionControl fnctl; //ver 6.30COR

	if (bMainFrameVisible == false)
		return;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(fnctl.IsFunctionValid("CTRL_EMAS_VENT") ? TRUE:FALSE );
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnTbSe()
{
	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("ccstg_ve3")), 0);
	CtrlTunnelBoxFromToolbar("ccstg_ve3",bTunnelBox[2]);
}

void CMainFrame::OnUpdateTbSe(CCmdUI* pCmdUI)
{
	// pCmdUI->Enable(m_bSE);

	CFunctionControl fnctl; //ver 6.30 COR

	if (bMainFrameVisible == false)
		return;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(fnctl.IsFunctionValid("CTRL_EMAS_VENT") ? TRUE:FALSE );
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnTbSw()
{
	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("ccstg_ve4")), 0);
	CtrlTunnelBoxFromToolbar("ccstg_ve4",bTunnelBox[3]);
}

void CMainFrame::OnUpdateTbSw(CCmdUI* pCmdUI)
{
	// pCmdUI->Enable(m_bSW);

	CFunctionControl fnctl; //ver 6.30 COR

	if (bMainFrameVisible == false)
		return;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(fnctl.IsFunctionValid("CTRL_EMAS_VENT") ? TRUE:FALSE );
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnTbAll()
{
	//	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("ccstg_ven")), 0);
	//	CtrlTunnelBoxFromToolbar("ccstg_ven",bStrategyStatus);
}

LRESULT CMainFrame::RefreshToolbar(WPARAM wParam, LPARAM lParam)
{
	CString	*sEqtID = (CString *) wParam;
	ST_STG stCurStatus;
	CImageList* pImageList;
	CBitmap myBitmap1;
	CBitmap myBitmap2;
	CBitmap maskBitmap;

	pImageList =m_wndToolBar.GetToolBarCtrl().GetImageList();

	if ((*sEqtID).CompareNoCase("FCT") == 0) {
		//////////FCT///////////

		CGlobeVar::JFN_ST stJFN;

		pApp->pITSEquipCtrl->GetEquipStatus_ST("JFNG_00_00001", (void *)(&stJFN));

		if (stJFN.local_mode == "1")
			bTunnelBox[4] = TRUE;
		else
			bTunnelBox[4] = FALSE;

		myBitmap1.LoadBitmap(IDB_BITMAP_STRATEGY_FCT_ACTIVE);
		myBitmap2.LoadBitmap(IDB_BITMAP_STRATEGY_FCT_DEACTIVE);

		if (bTunnelBox[4])
			pImageList->Replace(VEN_FCT,&myBitmap1,NULL);
		else
			pImageList->Replace(VEN_FCT,&myBitmap2,NULL);

		///////////////////////
	}
	else {
		//////////////////////////////// EMAS /////////////////////////
		//Get Eqt Status,
		pApp->pITSEquipCtrl->GetEquipStatus(*sEqtID, (void *)(&stCurStatus));

		if ((*sEqtID).CompareNoCase("ccstg_ve1") == 0)
		{
			if (stCurStatus.sac == 0)
				bTunnelBox[0] = FALSE;
			else
				bTunnelBox[0] = TRUE;

			myBitmap1.LoadBitmap(IDB_BITMAP_STRATEGY_NE_ACTIVE);
			myBitmap2.LoadBitmap(IDB_BITMAP_STRATEGY_NE_DEACTIVE);
			maskBitmap.LoadBitmap(IDB_MASKBITMAP);

			if (bTunnelBox[0])
				//pImageList->Replace(VEN_NE,&myBitmap1,&maskBitmap);
				pImageList->Replace(VEN_NE,&myBitmap1,NULL);
			else
				//pImageList->Replace(VEN_NE,&myBitmap2,&maskBitmap);
				pImageList->Replace(VEN_NE,&myBitmap2,NULL);
		}

		if ((*sEqtID).CompareNoCase("ccstg_ve2") == 0)
		{
			if (stCurStatus.sac == 0)
				bTunnelBox[1] = FALSE;
			else
				bTunnelBox[1] = TRUE;

			myBitmap1.LoadBitmap(IDB_BITMAP_STRATEGY_NW_ACTIVE);
			myBitmap2.LoadBitmap(IDB_BITMAP_STRATEGY_NW_DEACTIVE);
			maskBitmap.LoadBitmap(IDB_MASKBITMAP);

			if (bTunnelBox[1])
				//	pImageList->Replace(VEN_NW,&myBitmap1,&maskBitmap);
				pImageList->Replace(VEN_NW,&myBitmap1,NULL);
			else
				//	pImageList->Replace(VEN_NW,&myBitmap2,&maskBitmap);
				pImageList->Replace(VEN_NW,&myBitmap2,NULL);
		}

		if ((*sEqtID).CompareNoCase("ccstg_ve3") == 0)
		{
			if (stCurStatus.sac == 0)
				bTunnelBox[2] = FALSE;
			else
				bTunnelBox[2] = TRUE;

			myBitmap1.LoadBitmap(IDB_BITMAP_STRATEGY_SE_ACTIVE);
			myBitmap2.LoadBitmap(IDB_BITMAP_STRATEGY_SE_DEACTIVE);
			maskBitmap.LoadBitmap(IDB_MASKBITMAP);

			if (bTunnelBox[2])
				//pImageList->Replace(VEN_SE,&myBitmap1,&maskBitmap);
				pImageList->Replace(VEN_SE,&myBitmap1,NULL);
			else
				//pImageList->Replace(VEN_SE,&myBitmap2,&maskBitmap);
				pImageList->Replace(VEN_SE,&myBitmap2,NULL);
		}

		if ((*sEqtID).CompareNoCase("ccstg_ve4") == 0)
		{
			if (stCurStatus.sac == 0)
				bTunnelBox[3] = FALSE;
			else
				bTunnelBox[3] = TRUE;

			myBitmap1.LoadBitmap(IDB_BITMAP_STRATEGY_SW_ACTIVE);
			myBitmap2.LoadBitmap(IDB_BITMAP_STRATEGY_SW_DEACTIVE);
			maskBitmap.LoadBitmap(IDB_MASKBITMAP);

			if (bTunnelBox[3])
				//pImageList->Replace(VEN_SW,&myBitmap1,&maskBitmap);
				pImageList->Replace(VEN_SW,&myBitmap1,NULL);
			else
				//pImageList->Replace(VEN_SW,&myBitmap2,&maskBitmap);
				pImageList->Replace(VEN_SW,&myBitmap2,NULL);
		}
	} // end of if else
	/////////////////////////////////////////////////////////

	m_wndToolBar.GetToolBarCtrl().SetImageList(pImageList);
	m_wndToolBar.Invalidate();

	delete sEqtID;
	return 1L;
}

/*************************************************************************
 *
 * CtrlTunnelBoxFromToolbar()
 *
 * Parameter :
 *
 * CString sEqtID   - Equipment ID
 * bool bCurStatus  - Current status True if active, Flase if de-active
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *   This function will control Tunnel Box from Toolbar icon .
 *
 ************************************************************************/
void CMainFrame::CtrlTunnelBoxFromToolbar(CString sEqtID, bool bCurStatus)
{
	IWErrorMsgDlg dlg;
	CString sTemp;
	sTemp = _T("");

	if (bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CFunctionControl funcCtrl;
	BOOL bRes = funcCtrl.IsFunctionValid("CTRL_EMAS_VENT");
	if (!bRes)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Current operator doesn't have the permission to do EMAS Ventilation Control.";
		dlg.DoModal();

		return;
	}

	if (sEqtID.CompareNoCase("ccstg_ven") == 0)
		sTemp = "strategy ventilation control?";
	if (sEqtID.CompareNoCase("ccstg_ve1") == 0)
		sTemp = "north east strategy ventilation control?";
	if (sEqtID.CompareNoCase("ccstg_ve2") == 0)
		sTemp = "north west strategy ventilation control?";
	if (sEqtID.CompareNoCase("ccstg_ve3") == 0)
		sTemp = "south east strategy ventilation control?";
	if (sEqtID.CompareNoCase("ccstg_ve4") == 0)
		sTemp = "south west strategy ventilation control?";

	if (bCurStatus == FALSE)
		dlg.m_sMsg = "Do you want to activate " +sTemp;
	else
		dlg.m_sMsg = "Do you want to deactivate " +sTemp;

	dlg.nType = QUESTION_DIALOG;
	dlg.m_sTitle = "Question";
	if (dlg.DoModal() == IDNO)
	{
		return;
	}

	CString sMsgValue;
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.UserID = m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEqtID;

	// if current status is deactivated, send activation command
	if (bCurStatus == FALSE){
		sMsgValue.Format("%d", 1);
	}
	else
	{
		sMsgValue.Format("%d",0);
	}
	emasRemoteCtrl.CtrlTypeCode = "cac";
	emasRemoteCtrl.NewValue = sMsgValue;
	emasRemoteCtrl.CmdID =CreateTimeStamp();

	pApp->pITSEquipCtrl->SendStrategyControl(emasRemoteCtrl);	//*YL*
}

LRESULT CMainFrame::ShowT3Info(WPARAM wParam, LPARAM lParam)
{
	BOOL ret(FALSE);

	CString str;
	str.Format("WPARAM: %d", wParam);
	log.InsertLog(_T("CMainFrame::ShowT3Info"), str,_T("start"));

	switch(wParam)
	{
		case 0:
			if (pT3InfoDialog!= NULL)
			{
				pT3InfoDialog->DestroySubDialog();
				pT3InfoDialog->DestroyWindow();
				pT3InfoDialog = NULL;
			}
			break;
		case 1:
			if (pT3InfoDialog == NULL)
			{
				pT3InfoDialog = new CT3InfoDlg();

				if(pT3InfoDialog != NULL)
				{
					ret	 = pT3InfoDialog->Create(IDD_DLG_T3_INFO,this);
					if(!ret){   //Create failed.
						AfxMessageBox("Error creating Dialog");
					}
					pT3InfoDialog->ShowWindow(SW_SHOW);
					pT3InfoDialog->BringWindowToTop();
				}
				else
				{
					AfxMessageBox("Error Creating Dialog Object");
				}
			}

			break;
	}

	log.InsertLog(_T("CMainFrame::ShowT3Info"), str,_T("end"));
	return 1L;
}

bool CMainFrame::VerifyOperatorValid()
{
	CFunctionControl funcCtrl;

	if (funcCtrl.IsFunctionValid("START_FCS") != TRUE) {
		return false;
	}

	return true;
}

/*
   Start the Expressway AID or stop the Expressway AID
   */

//return value: 0, success; 1, status equal; 2, cannot change; 3, IFM down
//ewayFlag: true, expressway; false, arterial road
//status: true, on; false, off

void CMainFrame::OnStartAid()
{
	try{
		pApp->pCorbaIW->GetIwCorbaClient()->Set_AID(pApp->sUserID, true, (!bCurrentAIDStatus));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("Set AID"), "Failed in setting AID status.");
		return;
	}
}

void CMainFrame::OnUpdateStartAid(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			if (bEAIDMenu == true)
			{
				pCmdUI->Enable(TRUE);
				if (bCurrentAIDStatus == true)
					pCmdUI->SetText("Stop Expressway AID");
				else
					pCmdUI->SetText("Start Expressway AID");
			}

			else
			{
				pCmdUI->Enable(FALSE);
			}

			if (funcCtrl.IsFunctionValid("SWITCH_IFM") == FALSE)
			{
				pCmdUI->Enable(FALSE);
			}

			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnStartArtAid()
{
	try{
		pApp->pCorbaIW->GetIwCorbaClient()->Set_AID(pApp->sUserID, false, (!bCurArtAIDStatus));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("Set AID"), "Failed in setting AID status.");
		return;
	}
}

void CMainFrame::OnUpdateStartArtAid(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			if (bAAIDMenu == true)
			{
				pCmdUI->Enable(TRUE);

				if (bCurArtAIDStatus == true)
					pCmdUI->SetText("Stop Arterial AID");
				else
					pCmdUI->SetText("Start Arterial AID");
			}

			else
			{
				pCmdUI->Enable(FALSE);
			}

			if (funcCtrl.IsFunctionValid("SWITCH_IFM") == FALSE)
			{
				pCmdUI->Enable(FALSE);
			}

			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

/*
   Get Expressway AID status
   */
long CMainFrame::GetCurrentAIDStatus(bool eway_flag)
{
	return pApp->pCorbaIW->GetIwCorbaClient()->Get_AID_Status(pApp->sUserID, eway_flag);
}

void CMainFrame::OnHistoryEquipmentStatus()
{
	if(m_pEquipStatusHis == NULL)
	{
		pApp->LaunchView("EquipmentStatusHis");
	}
	else
	{
		MDIActivate(m_pEquipStatusHis);
		m_pEquipStatusHis->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnUpdateHistoryEquipmentStatus(CCmdUI* pCmdUI)
{
	//pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_HIST_EQT_STATUS"));
	pCmdUI->Enable(TRUE);
}

/*************************************************************************
 *
 * EMAS_Status_Change()
 *
 * Parameter :
 *
 * itransport::Interface_Status_Seq emas_val   - System status sequence structure
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   	Got the Emas current status from the System status sequence structure passed from OIE.
 *  Yang xiaobo
 *  Modified 01/06/2006
 ************************************************************************/
void CMainFrame::EMAS_Status_Change(itransport::Interface_Status_Seq emas_val)
{
	CString sCtlType;
	short emas_status,emasi_status;
	bool bTriggerEvent(false);

	for (CORBA::ULong i=0; i< emas_val.length(); i++)
	{
		sCtlType = emas_val[i].system_id;
		if (sCtlType.CompareNoCase(_T("emas")) == 0)
			emas_status = emas_val[i].status;
		if (sCtlType.CompareNoCase(_T("emasi")) == 0)
			emasi_status = emas_val[i].status;
	}

	if (emas_status == 0 && emasi_status ==0 )
		bCurrentEmas_Status = true;
	else
		bCurrentEmas_Status = false;
	//bCurrentEmas_Status = true;

	m_qEMAS_Status_Que.push(bCurrentEmas_Status);
	int nSize = m_qEMAS_Status_Que.size();

	if (nSize >2)
		m_qEMAS_Status_Que.pop();

	nSize = m_qEMAS_Status_Que.size();

	if (nSize < 2) 	bTriggerEvent =true;

	if (nSize == 2)
	{
		bool bPreStatus = m_qEMAS_Status_Que.front();
		bool bCurStatus = m_qEMAS_Status_Que.back();

		if (bPreStatus != bCurStatus) // Trigger event
		{
			bTriggerEvent =true;
		}
	}

	// When EMAS Link down, or status changing, notify the IP
	if (bTriggerEvent)
	{
		PostMessage(WM_EMAS_HEALTH_STATUS, NULL,NULL);

		int nSize = pApp->pIRHandling->active_ir_array.GetSize();
		HANDLE handle;

		for (int i=0; i<nSize; i++) {
			handle = pApp->pIRHandling->active_ir_array.ElementAt(i);

			((CElsAllView*)handle)->m_pElsDlg4.SystemLinkdown("EMAS", bCurrentEmas_Status);
		}
	}
}

void CMainFrame::EA_Status_Change(itransport::Interface_Status_Seq ea_val)
{
	//log.Message("CMainFrame::EA_Status_Change() started", "");
	CString sCtlType;
	short ea_status, eai_status;
	bool bTriggerEvent(false);

	for (CORBA::ULong i=0; i< ea_val.length(); i++)
	{
		sCtlType = ea_val[i].system_id;

		if (sCtlType.CompareNoCase(_T("ea")) == 0)
		{
			ea_status = ea_val[i].status;
			CString stat = (ea_status == 0)?"Up":"Down";
			//log.Message("CMainFrame::EA_Status_Change() checking ", sCtlType + ", status = " + stat);
		}
		if (sCtlType.CompareNoCase(_T("eai")) == 0)
		{
			eai_status = ea_val[i].status;
			CString stat = (eai_status == 0)?"Up":"Down";
			//log.Message("CMainFrame::EA_Status_Change() checking ", sCtlType + ", status = " + stat);
		}
	}

	if ((ea_status == 0) && (eai_status ==0 ))
	//if (eai_status ==0 )
		bCurrentEA_Status = true;
	else
		bCurrentEA_Status = false;
		//bCurrentEA_Status = true;

	m_qEA_Status_Que.push(bCurrentEA_Status);
	int nSize = m_qEA_Status_Que.size();

	if (nSize >2)
		m_qEA_Status_Que.pop();

	nSize = m_qEA_Status_Que.size();

	if (nSize < 2) 	bTriggerEvent =true;

	if (nSize == 2)
	{
		bool bPreStatus = m_qEA_Status_Que.front();
		bool bCurStatus = m_qEA_Status_Que.back();

		if (bPreStatus != bCurStatus) // Trigger event
		{
			bTriggerEvent =true;
		}
	}

	// When EA Link down, or status changing, notify the IP
	if (bTriggerEvent)
	{
		PostMessage(WM_EA_HEALTH_STATUS, NULL, NULL);

		int nSize = pApp->pIRHandling->active_ir_array.GetSize();
		HANDLE handle;

		for (int i=0; i<nSize; i++) {
			handle = pApp->pIRHandling->active_ir_array.ElementAt(i);

			((CElsAllView*)handle)->m_pElsDlg4.SystemLinkdown("EA", bCurrentEA_Status);
		}
	}
	//log.Message("CMainFrame::EA_Status_Change() ended", "");
}

/*************************************************************************
 *
 * GLIDE_Status_Change()
 *
 * Parameter :
 *
 * itransport::Interface_Status_Seq glide_val   - System status sequence structure
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   	Got the GLIDE current status from the System status sequence structure passed from OIE.
 *
 ************************************************************************/
void CMainFrame::GLIDE_Status_Change(itransport::Interface_Status_Seq glide_val)
{
	CString sCtlType;
	short glide_status,glidei_status;

	for (CORBA::ULong i=0; i< glide_val.length(); i++)
	{
		sCtlType = glide_val[i].system_id;
		if (sCtlType.CompareNoCase(_T("glide")) == 0)
			glide_status = glide_val[i].status;
		if (sCtlType.CompareNoCase(_T("glidei")) == 0)
			glidei_status = glide_val[i].status;
	}

	if (glide_status == 0 && glidei_status ==0)
		bCurrentGlide_Status = true;
	else
		bCurrentGlide_Status = false;

	m_qGLIDE_Status_Que.push(bCurrentGlide_Status);
	int nSize = m_qGLIDE_Status_Que.size();

	if (nSize >2)
		m_qGLIDE_Status_Que.pop();

	nSize = m_qGLIDE_Status_Que.size();
	if (nSize == 2)
	{
		bool bPreStatus = m_qGLIDE_Status_Que.front();
		bool bCurStatus = m_qGLIDE_Status_Que.back();

		if (bPreStatus != bCurStatus) // Trigger event
		{
			PostMessage(WM_GLIDE_HEALTH_STATUS, NULL,NULL);

			// When GLIDE Link down, or status changing, notify the IP
			int nSize = pApp->pIRHandling->active_ir_array.GetSize();
			HANDLE handle;

			for (int i=0; i<nSize; i++) {
				handle = pApp->pIRHandling->active_ir_array.ElementAt(i);

				((CElsAllView*)handle)->m_pElsDlg4.SystemLinkdown("GLIDE", bCurrentGlide_Status);
			}
		}
	}
}

/*************************************************************************
 *
 * KPE_Status_Change()
 *
 * Parameter :
 *
 * itransport::Interface_Status_Seq kpe_val   - System status sequence structure
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   	Got the KPE current status from the System status sequence structure passed from OIE.
 *      KPE status 01/10/2005
 *      01/06/2006 Modified
 ************************************************************************/
void CMainFrame::KPE_Status_Change(itransport::Interface_Status_Seq kpe_val)
{
	CString sCtlType;
	short kpe_status,kpei_status;
	bool bTriggerEvent(false);

	for (CORBA::ULong i=0; i< kpe_val.length(); i++)
	{
		sCtlType = kpe_val[i].system_id;
		if (sCtlType.CompareNoCase(_T("kpe/mce")) == 0)			//WangDa modified for MCE version
			kpe_status = kpe_val[i].status;
		if (sCtlType.CompareNoCase(_T("kpei/mcei")) == 0)		//WangDa modified for MCE version
			kpei_status = kpe_val[i].status;
	}

	if (kpe_status == 0 && kpei_status ==0 )
		bCurrentKpe_Status = true;
	else
		bCurrentKpe_Status = false;

	m_qKPE_Status_Que.push(bCurrentKpe_Status);
	int nSize = m_qKPE_Status_Que.size();

	if (nSize >2)
		m_qKPE_Status_Que.pop();

	nSize = m_qKPE_Status_Que.size();

	if (nSize < 2 ) 	bTriggerEvent = true;

	if (nSize == 2)
	{
		bool bPreStatus = m_qKPE_Status_Que.front();
		bool bCurStatus = m_qKPE_Status_Que.back();

		if (bPreStatus != bCurStatus) // Trigger event
		{
			bTriggerEvent = true;
		}
	}

	if (bTriggerEvent)
	{
		PostMessage(WM_KPE_HEALTH_STATUS, NULL,NULL);
		// When KPE Link down, or status changing, notify the IP
		int nSize = pApp->pIRHandling->active_ir_array.GetSize();
		HANDLE handle;

		for (int i=0; i<nSize; i++) {
			handle = pApp->pIRHandling->active_ir_array.ElementAt(i);

			((CElsAllView*)handle)->m_pElsDlg4.SystemLinkdown("KPE", bCurrentKpe_Status);
		}
	}
}
//////////////////////////////////////////////

/*************************************************************************
 *
 * ST_Status_Change()
 *
 * Parameter :
 *
 * itransport::Interface_Status_Seq kpe_val   - System status sequence structure
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   	Got the ST current status from the System status sequence structure passed from OIE.
 *      ST status
 *
 ************************************************************************/
void CMainFrame::ST_Status_Change(itransport::Interface_Status_Seq st_val)
{
	CString sCtlType;
	short st_status,sti_status;
	bool bTriggerEvent(false);

	for (CORBA::ULong i=0; i< st_val.length(); i++)
	{
		sCtlType = st_val[i].system_id;
		if (sCtlType.CompareNoCase(_T("st")) == 0)
			st_status = st_val[i].status;
		if (sCtlType.CompareNoCase(_T("sti")) == 0)
			sti_status = st_val[i].status;
	}

	if (st_status == 0 && sti_status ==0 )
		bCurrentST_Status = true;
	else
		bCurrentST_Status = false;

	m_qST_Status_Que.push(bCurrentST_Status);
	int nSize = m_qST_Status_Que.size();

	if (nSize >2)
		m_qST_Status_Que.pop();

	nSize = m_qST_Status_Que.size();

	if (nSize < 2 ) 	bTriggerEvent = true;

	if (nSize == 2)
	{
		bool bPreStatus = m_qST_Status_Que.front();
		bool bCurStatus = m_qST_Status_Que.back();

		if (bPreStatus != bCurStatus) // Trigger event
		{
			bTriggerEvent = true;
		}
	}

	if (bTriggerEvent)
	{
		PostMessage(WM_ST_HEALTH_STATUS, NULL,NULL);
		// When ST Link down, or status changing, notify the IP
		int nSize = pApp->pIRHandling->active_ir_array.GetSize();
		HANDLE handle;

		for (int i=0; i<nSize; i++) {
			handle = pApp->pIRHandling->active_ir_array.ElementAt(i);

			((CElsAllView*)handle)->m_pElsDlg4.SystemLinkdown("ST", bCurrentST_Status);
		}
	}
}
//////////////////////////////////////////////

/*************************************************************************
 *
 * ERS_Status_Change()
 *
 * Parameter :  ver ERS
 *
 * itransport::Interface_Status_Seq kpe_val   - System status sequence structure
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   	Got the ERS current status from the System status sequence structure passed from OIE.
 *      ERS status
 *
 ************************************************************************/
void CMainFrame::ERS_Status_Change(itransport::Interface_Status_Seq ers_val)
{
	CString sCtlType;
	short ers,ersi;

	for (CORBA::ULong i=0; i< ers_val.length(); i++)
	{
		sCtlType = ers_val[i].system_id;
		if (sCtlType.CompareNoCase(_T("ers")) == 0)
			ers = ers_val[i].status;
		if (sCtlType.CompareNoCase(_T("ersi")) == 0)
			ersi = ers_val[i].status;
	}

	if (ers == 0 && ersi ==0 )
		bCurrentERS_Status = true;
	else
		bCurrentERS_Status = false;
}
//////////////////////////////////////////////

/*************************************************************************
 *
 * JEYE_Status_Change()
 *
 * Parameter :
 *
 * itransport::Interface_Status_Seq jeye_val   - System status sequence structure
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   	Got the Jeye3 current status from the System status sequence structure passed from OIE.
 *      Jeye status 01/12/2005
 ************************************************************************/
void CMainFrame::JEYE_Status_Change(itransport::Interface_Status_Seq jeye_val)
{
	CString sCtlType;
	short jeye_status,jeyei_status;

	for (CORBA::ULong i=0; i< jeye_val.length(); i++)
	{
		sCtlType = jeye_val[i].system_id;
		if (sCtlType.CompareNoCase(_T("jeye")) == 0)
			jeye_status = jeye_val[i].status;
		if (sCtlType.CompareNoCase(_T("jeyei")) == 0)
			jeyei_status = jeye_val[i].status;
	}

	if (jeye_status == 0 && jeyei_status ==0 )
		bCurrentJeye_Status = true;
	else
		bCurrentJeye_Status = false;

	//PostMessage(WM_JEYE_HEALTH_STATUS, NULL,NULL);
}

/*************************************************************************
 *
 * FIRE_Status_Change()
 *
 * Parameter :
 *
 * itransport::FireProcessStruct fire_progress   - fire progress from FireProcess Structure
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 *   	Got the FIRE status from the FIRE process structure passed from OIE.
 *
 ************************************************************************/
void CMainFrame::FIRE_Status_Change(itransport::FireProcessStruct fire_progress)
{
	long zone_id(0);

	zone_id = fire_progress.fire_zone;
	bCurrentFirePlan_Status = fire_progress.exits;

	if (bCurrentFirePlan_Status == true)
	{
		PostMessage(WM_FIRE_PROCESS, 1, zone_id);/* 1 to start */
	}
	else
	{
		PostMessage(WM_FIRE_PROCESS, 2, NULL); /* 2 to End */
	}
}

/*************************************************************************
 *
 * IsAnyIRWindowOpen()
 *
 * Parameter :
 *
 * Return Value:
 *
 *  bool  -  false if IR window is still active , true otherwise
 *
 * Description:
 * 	 indicator is there any IR window opened
 *
 ************************************************************************/
bool CMainFrame::IsAnyIRWindowOpen()
{
	int nIRNo = pApp->pIRHandling->active_ir_array.GetSize();

	if (nIRNo > 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Incident Record window(s) is (are) still active, please close it first.";
		dlg.nType = 1;
		dlg.DoModal();

		HANDLE handle;

		for (int i=0; i<nIRNo; i++) {
			handle = pApp->pIRHandling->active_ir_array.ElementAt(i);

			CMDIChildWnd *pElsAllViewParentFrame =(CMDIChildWnd *)(((CElsAllView*)handle)->GetParentFrame());
			MDIActivate(pElsAllViewParentFrame);
			pElsAllViewParentFrame->ShowWindow(SW_RESTORE);
		}

		return true;
	}

	return false;
}

/*************************************************************************
 *
 * IsActionPlanWindowOpen()
 *
 * Parameter :
 *
 * Return Value:
 *
 *  bool  -  false if Action Plan window is still active , true otherwise
 *
 * Description:
 * 	 indicator is there any Action Plan window opened
 *
 ************************************************************************/
bool CMainFrame::IsActionPlanWindowOpen()
{
	int nPPNo = m_NumOfActivePP;

	if (nPPNo> 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Action Plan window is still active, please close it first.";
		dlg.nType = 1;
		dlg.DoModal();

		for (int i=0; i< m_NumOfActivePP; i++)
		{
			if (m_pActionPlanView[i] != NULL)
			{
				CMDIChildWnd *pActinoPlanParentFrame =(CMDIChildWnd *)(((CActionPlanView*)m_pActionPlanView[i])->GetParentFrame());
				MDIActivate(pActinoPlanParentFrame);
				pActinoPlanParentFrame->ShowWindow(SW_RESTORE);
			}
		}

		return true;
	}

	return false;
}

void CMainFrame::OnHisReadAlarm()
{
	if(m_pReadingAlarmHis == NULL)
	{
		pApp->LaunchView("ReadingAlarmHis");
	}
	else
	{
		MDIActivate(m_pReadingAlarmHis);
		m_pReadingAlarmHis->ShowWindow(SW_RESTORE);
	}
	//*YL*---------------------------------------------------------------
}

LRESULT CMainFrame::IR_Manual_Control(WPARAM wParam, LPARAM lParam)
{
	return 1L;
}

LRESULT CMainFrame::CLOSE_ACTIVE_IR_WINDOW(WPARAM wParam, LPARAM lParam)
{
	return 1L;
}

// wParam -> ir id; lParam -> ip status
LRESULT CMainFrame::UPDATE_ELS4D_IP_STATUS(WPARAM wParam, LPARAM lParam)
{
	// When EMAS Link down, or status changing, notify the IP
	long ir_id = wParam;
	short ip_status = lParam;

	CElsAllView * elsAllView= NULL;

	try
	{
		elsAllView = pApp->pIRHandling->FindIRWindow(ir_id);

		if (elsAllView != NULL)
		{
			CString sInfo;
			sInfo.Format("ir id: %d, ip status: %d", ir_id, ip_status);
			log.InsertLog(sInfo, _T("CMainFrame::UPDATE_ELS4D_IP_STATUS m_pElsDlg4.SetIPStatus()"), _T("start"));
			elsAllView->m_pElsDlg4.SetIPStatus(ip_status);
			log.InsertLog(sInfo, _T("CMainFrame::UPDATE_ELS4D_IP_STATUS m_pElsDlg4.SetIPStatus()"), _T("end"));
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CMainFrame::UPDATE_ELS4D_IP_STATUS"), _T(""));
		return 0L;
	}

	return 1L;
}

/*************************************************************************
 *
 * IntepreteAID()
 *
 * Parameter :
 *  long AID - AID number
 *  bool &bStatus - 0, AID on; 1, AID off; 2, AID false (property file set to false); 3, IFM down
 *
 * Return Value:
 *
 *  void
 *
 * Description:
 * 	 Inteprete AID status
 *
 ************************************************************************/
void CMainFrame::IntepreteAID(long nAID, bool &bStatus)
{
	switch(nAID) {
		case 0:
			bStatus = true;
			SetAIDMenu(true);
			break;
		case 1:
			bStatus = false;
			break;
		case 2:
			SetAIDMenu(false);
			break;
		case 3:
			SetAIDMenu(false);
			// Manual Mode,
			bIFMOnOff = false;
			break;
		default:
			break;
	}
}

void CMainFrame::SetAIDMenu(bool bStatus)
{
	if (bStatus == false)
	{
		bEAIDMenu = false;
		bAAIDMenu = false;
	}

	else
	{
		bEAIDMenu = true;
		bAAIDMenu = true;
	}
}

// This function is used to update whether IFM is down or not,
// different from the IFM manual or auto switch,
// if this message is posted, this means that the IFM is faulty
// or recovered already

LRESULT CMainFrame::Update_IFM_Status(WPARAM wParam, LPARAM lParam)
{
	// enable or disable the aid status menu item
	short nStatus = wParam;

	//Set IFM to manual or auto
	if (nStatus == 0) // up
	{
		bIFMMenu = true;
		SetAIDMenu(true);
		bIFMOnOff = true;
	}
	else //down
	{
		bIFMMenu = false;
		SetAIDMenu(false);
		bIFMOnOff = false;
	}

	return 1L;
}

void CMainFrame::OnFilePrint()
{
	CPrntScreen * ScrCap;
	ScrCap = new CPrntScreen("Impossible to print!", "Error!");
	ScrCap->DoPrntScreen(0, 1, true, NULL);
	delete ScrCap;
	ScrCap = NULL;
}

void CMainFrame::OnPrintActiveWindow()
{
	CWnd *hWnd = this->MDIGetActive();

	//	CPrntScreen * ScrCap;
	//	ScrCap = new CPrntScreen("Impossible to print!", "Error!");
	//	ScrCap->DoPrntScreen(1, 1, true, hWnd);
	//	delete ScrCap;
	//	ScrCap = NULL;

	/////////////////////////ver 6.30 COR///////////////////////
	if(hWnd)
	{
		CPrntScreen * ScrCap;
		ScrCap = new CPrntScreen("Impossible to print!", "Error!");
		ScrCap->DoPrntScreen(1, 1, true, hWnd);
		delete ScrCap;
		ScrCap = NULL;
	}
	else
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "There are no active windows, open a window to print!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}
	/////////////////////////////////////////////////////////////////
}

LRESULT CMainFrame::OnHotKey(WPARAM wParam, LPARAM lParam)
{
	if ((bHotKey_PrtScreen == TRUE) && (wParam == HOTKEY_PRTSCREEN)) {
		OnFilePrint();
	}

	return 0;
}

/*************************************************************************
 *
 * CurrentIFMStatus()
 *
 * Parameter :
 *
 * WPARAM wParam  -  the parameter of a windows procedure , a polymorphic data type.
 * LPARAM lParam  -  the parameter of a windows procedure.
 *
 * Return Value:
 *
 *  LRESULT   - Type used for return value of window procedure
 *
 * Description:
 *   indicate whether IFM still alive, whether now manual or auto mode
 *
 ************************************************************************/
LRESULT CMainFrame::CurrentIFMStatus(WPARAM wParam, LPARAM lParam)
{
	//	bool bIFMStatus = lParam;
	short bIFMStatus = lParam;
	IWErrorMsgDlg dlg;
	CString sMsg;

	// if not log in, do not show the message box
	if (bMainFrameVisible == false)
		return 1L;

	// Now the inference is ok
	if (bIFMStatus == 0)
	{
		bIFMOnOff = true;
		sMsg = _T("Traffic Expert module now is available for use.");
		dlg.nType = SUCCESS_DIALOG;
		dlg.m_sMsg = sMsg;
		dlg.m_sTitle = _T("IW Info");
		//dlg.DoModal();
	}

	// Now the inference is disabled
	else
	{
		bIFMOnOff = false;
		sMsg = _T("Traffic Expert module is disabled, no IP is available for IR.");
		dlg.nType = SUCCESS_DIALOG;
		dlg.m_sMsg = sMsg;
		dlg.m_sTitle = _T("IW Info");
		dlg.DoModal();
	}
	return 1L;
}

void CMainFrame::OnIWHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
}

bool CMainFrame::IsMainFrameVisible()
{
	return bMainFrameVisible;
}

bool CMainFrame::IsBeaconVisible(){
	return bBeaconVisible;
}

void CMainFrame::OnEventsElsSearch()
{
	CELSID2IRID m_ELSID2IRID;
	m_ELSID2IRID.DoModal();
}

long CMainFrame::UpdateELS_ID(UpdateIrId& iridStruct)
{
	CElsAllView * elsAllView= NULL;
	elsAllView = pApp->pIRHandling->FindIRWindow(iridStruct.ir_id);

	if (elsAllView == NULL)
	{
		return 0L;
	}

	elsAllView->UpdateELS_ID1(iridStruct.ir_id, iridStruct.els_id1);
	elsAllView->UpdateElS_ID2(iridStruct.els_id1, iridStruct.els_id2);

	if (m_pIRListView == NULL)
	{
		return 0L;
	}

	CElsListView *pView = (CElsListView*) (m_pIRListView->GetActiveView());

	if(pView!=NULL)
	{
		try
		{
			pView->UpdateELS_ID(iridStruct.ir_id, iridStruct.els_id1);
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}
	return 1L;
}

long CMainFrame::UpdateELS_ID(std::queue<UpdateIrId>& iridQueue)
{
	if (ready2UpdateIrId)
	{
		UpdateIrId iridStruct;
		iridStruct.ir_id = 0;
		iridStruct.els_id1 = 0;
		iridStruct.els_id2 = 0;
		try
		{
			while (!iridQueue.empty())
			{
				iridStruct = iridQueue.front();
				iridQueue.pop();

				UpdateELS_ID(iridStruct);
			}
		}
		catch(...)
		{
			CString str;
			str.Format("IR ID: %d, ITS IR ID1: %d, ITS IR ID2: %d", iridStruct.ir_id, iridStruct.els_id1, iridStruct.els_id2);
			log.InsertExceptionError(_T("CMainFrame::UpdateELS_ID"), str);
		}
	}
	return 1L;
}

long CMainFrame::UpdateELS_ID(long ir_id, long els_id1, long els_id2)
{
	log.TraceFormat("CMainFrame::UpdateELS_ID()", "Start. IRID = %ld; ELS1 = %ld; ELS2 = %ld", ir_id, els_id1, els_id2);

	UpdateIrId updateIrIdStruct;
	updateIrIdStruct.ir_id = ir_id;
	updateIrIdStruct.els_id1 = els_id1;
	updateIrIdStruct.els_id2 = els_id2;

	if (ready2UpdateIrId)
		UpdateELS_ID(updateIrIdStruct);
	else //not ready, then push to queue to be updated later by timer
		m_updateIrIdQueue.push(updateIrIdStruct);

	return 1L;
}

void CMainFrame::OnCfgUnblockUser()
{
	CUnblockUserDlg m_UnblockUserDlg;
	int nResponse = m_UnblockUserDlg.DoModal();
}

void CMainFrame::OnUpdateCfgUnblockUser(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("UNBLOCK_IW_USER"));
}

void CMainFrame::OnCfgIwPwdPolicy()
{
	CIWPwdPolicyDlg m_IWPwdPolicyDlg;
	int nResponse = m_IWPwdPolicyDlg.DoModal();
}

void CMainFrame::OnUpdateCfgIwPwdPolicy(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_IW_USER"));
}

// this printing function is for IR window only

void CMainFrame::OnMenuItemPrtWindow()
{
	CMDIChildWnd *mdiChildWnd = MDIGetActive(NULL);

	////////////////////ver 6.30 COR////////////////////
	if(mdiChildWnd == NULL)
	{
		OnFilePrint();
		return;
	}

	CView *currentView = mdiChildWnd->GetActiveView();

	// if current window is IR, then do not use this function.
	if (currentView->IsKindOf(RUNTIME_CLASS(CElsAllView)))
	{
		CElsAllView *elsAllView = ((CElsAllView *)currentView);

		elsAllView->PrintWindow();
	}

	else
	{
		OnFilePrint();
	}
}

void CMainFrame::OnPrintIr()
{
	try
	{
		CMDIChildWnd *mdiChildWnd = MDIGetActive(NULL);
		CView *currentView = mdiChildWnd->GetActiveView();

		// if current window is IR, then do not use this function.
		if (currentView->IsKindOf(RUNTIME_CLASS(CElsAllView)))
		{
			CElsAllView *elsAllView = ((CElsAllView *)currentView);

			elsAllView->StartPrint();
		}
	}

	catch(...)
	{
		throw;
	}
}

void CMainFrame::OnPrintIrPreview()
{
	try
	{
		CMDIChildWnd *mdiChildWnd = MDIGetActive(NULL);
		CView *currentView = mdiChildWnd->GetActiveView();

		// if current window is IR, then do not use this function.
		if (currentView->IsKindOf(RUNTIME_CLASS(CElsAllView)))
		{
			CElsAllView *elsAllView = ((CElsAllView *)currentView);

			elsAllView->StartPrintPreview();
		}
	}

	catch(...)
	{
		throw;
	}
}

void CMainFrame::OnOpeStatusView()
{
	if(m_pOPEStatusView==NULL)
	{
		pApp->LaunchView("EMASOPEStatuView");
	}
	else
	{
		MDIActivate(m_pOPEStatusView);
		m_pOPEStatusView->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnUpdateOpeStatusView(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_OPE_STATUS"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

//01/10/2005 KPE OPE status
void CMainFrame::OnOpeStatusViewKpe()
{
	if(m_pOPEStatusViewKpe==NULL)
	{
		pApp->LaunchView("KPEOPEStatuView");
	}
	else
	{
		MDIActivate(m_pOPEStatusViewKpe);
		m_pOPEStatusViewKpe->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnUpdateOpeStatusViewKpe(CCmdUI* pCmdUI)
{
}

void CMainFrame::OnWorkorder()
{
	if(m_pWorkOrderView == NULL)
	{
		pApp->LaunchView("WorkOrderView");
	}
	else
	{
		MDIActivate(m_pWorkOrderView);
		m_pWorkOrderView->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnUpdateWorkorder(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_WO"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::On72hourworkorder()
{
	if(m_p72HourWorkOrderView == NULL)
	{
		pApp->LaunchView("72WorkOrderView");
	}
	else
	{
		MDIActivate(m_p72HourWorkOrderView);
		m_p72HourWorkOrderView->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnUpdate72hourworkorder(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_72HR_LIST"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnHistWorkOrder()
{
	if(m_pHistWorkOrderView == NULL)
	{
		pApp->LaunchView("HistWorkOrderView");
	}
	else
	{
		MDIActivate(m_pHistWorkOrderView);
		m_pHistWorkOrderView->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnUpdateHistWorkOrder(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("VIEW_HIST_WO"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnCreateUmhEmasAlarm()
{
	CUMHSelEquipment dlg;

	if (dlg.DoModal() == IDOK)
	{
		// then pop out the detail windows
		UMHCallInDlg *pdlg = new UMHCallInDlg(this);
		pdlg->SetType(CREATE_EMAS_ALARM);
		pdlg->sNewEMASEqtID = dlg.sEquipment_ID;
		//		alarm_dlg.DoModal();
		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);
	}
}

void CMainFrame::OnUpdateCreateUmhEmasAlarm(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_TECH_ALARM"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnCreateUmhGlideAlarm()
{
	CUMHSeleGLIDESiteID	dlg;

	if (dlg.DoModal() == IDOK)
	{
		UMHCallInDlg *pdlg = new UMHCallInDlg(this);
		pdlg->SetType(CREATE_GLIDE_ALARM);
		pdlg->sNewControlBoxID = dlg.sControlBoxID;
		pdlg->sNewSiteID = dlg.sSite_ID;
		pdlg->SetFailureClass(dlg.sFailureClass);
		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);
	}
}

void CMainFrame::OnUpdateCreateUmhGlideAlarm(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_TECH_ALARM"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

LRESULT CMainFrame::UMHDuplicateAlarm(WPARAM wParam, LPARAM lParam)
{
	CFunctionControl funcCtrl;
	if (bMainFrameVisible == FALSE)
		return 0L;

	log.InsertLog(_T("UMH"), _T("CMainFrame::UMHDuplicateAlarm"), _T("start"));
	BOOL bEnable(FALSE);
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			bEnable = funcCtrl.IsFunctionValid("MANAGE_TECH_ALARM");
			if (bEnable == FALSE)
			{
				log.InsertLog(_T("UMH"), _T("CMainFrame::UMHDuplicateAlarm"), _T("Platform mode: Operator without permission MANAGE_TECH_ALARM"));
				return 0L;
			}

			break;
		case FALLBACK_MODE:
			log.InsertLog(_T("UMH"), _T("CMainFrame::UMHDuplicateAlarm"), _T("Fallback Mode: do not process"));
			return 0L;
			break;
	}

	//	itransport::UMH_Dup_Alarm _alarm = pApp->pCorbaIW->GetIwCorbaServer()->GetDuplicateAlarm();

	CCM_UMH_DUP_AlARM* ptr = reinterpret_cast<CCM_UMH_DUP_AlARM*>(wParam) ;

	itransport::UMH_Dup_Alarm _alarm;
	_alarm.alarm = ptr->alarm;
	_alarm.wo_list = ptr->wo_list;

	CUMHDuplicateAlarmDlg dlg;
	dlg.SetDuplicateAlarm(_alarm);

	dlg.DoModal();

	log.InsertLog(_T("UMH"), _T("CMainFrame::UMHDuplicateAlarm"), _T("end"));

	delete ptr;
	return 1L;
}

LRESULT CMainFrame::UMHDuplicateAlarmList(WPARAM wParam, LPARAM lParam)
{
	CFunctionControl funcCtrl;
	if (bMainFrameVisible == FALSE)
		return 0L;

	log.InsertLog(_T("UMH"), _T("CMainFrame::UMHDuplicateAlarmList"), _T("start"));
	BOOL bEnable(FALSE);
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			bEnable = funcCtrl.IsFunctionValid("MANAGE_TECH_ALARM");
			if (bEnable == FALSE)
			{
				log.InsertLog(_T("UMH"), _T("CMainFrame::UMHDuplicateAlarmList"), _T("Platform mode: Operator without permission MANAGE_TECH_ALARM"));
				return 0L;
			}

			break;
		case FALLBACK_MODE:
			log.InsertLog(_T("UMH"), _T("CMainFrame::UMHDuplicateAlarmList"), _T("Fallback Mode: do not process"));
			return 0L;
			break;
	}

	itransport::UMH_Dup_Alarm_List _alarm_list = pApp->pCorbaIW->GetIwCorbaServer()->GetDuplicateAlarmList();

	for (CORBA::ULong i=0; i<_alarm_list.length(); i++)
	{
		CUMHDuplicateAlarmDlg dlg;
		dlg.SetDuplicateAlarm(_alarm_list[i]);

		dlg.DoModal();
	}

	log.InsertLog(_T("UMH"), _T("CMainFrame::UMHDuplicateAlarmList"), _T("end"));

	return 1L;
}
LRESULT CMainFrame::PowerACMode(WPARAM wParam, LPARAM lParam)
{
	CString sMsg;
	sMsg = "The system is now on AC mode.";
	IWErrorMsgDlg dlg;

	dlg.m_sTitle.Format("Power Status Update");
	dlg.m_sMsg = sMsg;
	dlg.DoModal();

	return 1L;
}

LRESULT CMainFrame::PowerUPSMode(WPARAM wParam, LPARAM lParam)
{
	CString sMsg;
	sMsg = "The system is now on UPS mode.";
	IWErrorMsgDlg dlg;
	dlg.m_sTitle.Format("Power Status Update");

	dlg.m_sMsg = sMsg;
	dlg.DoModal();

	return 1L;
}

LRESULT CMainFrame::PowerBatteryLow(WPARAM wParam, LPARAM lParam)
{
	CString sMsg;
	sMsg = "WARNING!!!\n\nUPS battery is low.\rSystem will shut down soon.\rPlease save your work and logout immediately.";
	IWErrorMsgDlg dlg;
	dlg.m_sTitle.Format("Power Status Update");

	dlg.m_sMsg = sMsg;
	dlg.DoModal();

	return 1L;
}

// UMH Status change.

// retrieve the latest ope alarm status, if the ope window now is open.
void CMainFrame::RetrieveOPEAlarm()
{
	if (m_pOPEStatusView == NULL)
		return;

	CEMASOPEStatuView *pView = (CEMASOPEStatuView*) (m_pOPEStatusView->GetActiveView());

	//	((CEMASOPEStatuView*)m_pOPEStatusView )->ReloadOPEAlarm();
	pView->PostMessage(WM_RELOAD_OPE_ALARM, NULL, NULL);
}

// retrieve the latest KPE ope alarm status, if the KPE ope window now is open.
void CMainFrame::RetrieveOPEAlarmKPE()
{
	if (m_pOPEStatusViewKpe == NULL)
		return;

	CKPEOPEStatuView *pView = (CKPEOPEStatuView*) (m_pOPEStatusViewKpe->GetActiveView());
	pView->PostMessage(WM_RELOAD_OPE_ALARM_KPE, NULL, NULL);
}

/*************************************************************************
 *
 * GetSystemStatus()
 *
 * Parameter :
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *   To get the system status information which will show in system status bar.
 ************************************************************************/
void CMainFrame::GetSystemStatus()
{
	bool bClientReady;
	try
	{
		itransport::System_Status_var _val = new itransport::System_Status;
		bClientReady = pApp->pCorbaIW->GetIwCorbaClient()->GetSystemStatus(pApp->wKStnId,  _val.out());

		if(bClientReady == false) return; // 01/03/2006

		if (bMainFrameVisible == false)
			return;

		//		log.InsertLog(_T("CMainFrame::GetSystemStatus()"), _T("WM_CORBA_CONNECTION_STATUS"),_T("start"));
		PostMessage(WM_CORBA_CONNECTION_STATUS, 0, 0);
		//		log.InsertLog(_T("CMainFrame::GetSystemStatus()"), _T("WM_CORBA_CONNECTION_STATUS"),_T("end"));
		// decode the System Status
		// UMH Status

		//		log.InsertLog(_T("CMainFrame::GetSystemStatus()"), _T("UMH Status change"),_T("start"));
		UMH_Status_Change(_val->status);
		//		log.InsertLog(_T("CMainFrame::GetSystemStatus()"), _T("UMH Status change"),_T("end"));

		//		log.InsertLog(_T("CMainFrame::GetSystemStatus()"), _T("EMAS_Status_Change"),_T("start"));
		// EMAS Status
		EMAS_Status_Change(_val->status);
		//		log.InsertLog(_T("CMainFrame::GetSystemStatus()"), _T("EMAS_Status_Change"),_T("end"));

		// EA Status
		EA_Status_Change(_val->status);

		// Get GLIDE Status
		//		log.InsertLog(_T("CMainFrame::GetSystemStatus()"), _T("GLIDE_Status_Change"),_T("start"));
		GLIDE_Status_Change(_val->status);
		//		log.InsertLog(_T("CMainFrame::GetSystemStatus()"), _T("GLIDE_Status_Change"),_T("end"));

		//Get KPE status
		KPE_Status_Change(_val->status);

		//Get ST status
		ST_Status_Change(_val->status);

		/* ver ERS */
		ERS_Status_Change(_val->status);

		//Get JEYE3 status
		JEYE_Status_Change(_val->status);

		// Get FirePlan Status
		//		log.InsertLog(_T("CMainFrame::GetSystemStatus()"), _T("FIRE_Status_Change"),_T("start"));
		FIRE_Status_Change(_val->fire_progress);
		//		log.InsertLog(_T("CMainFrame::GetSystemStatus()"), _T("FIRE_Status_Change"),_T("end"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CMainFrame::GetSystemStatus()"), _T(""));
	}
}

UINT CMainFrame::RetrieveEventThread(LPVOID pParam)
{
	// use thread to prevent method from being accessed by multiple threads.
	while (true)
	{
		try
		{
			CString timePassed = OkToCheckEventNumber();
			RetrieveEvent(timePassed);
			Sleep(100);
		}
		catch(...)
		{
			CIWErrorLog log;
			log.InsertExceptionError("CMainFrame::RetrieveEventThread", "RetrieveEvent error");
			Sleep(5000);
		}
	}

	return 0;
}

CString CMainFrame::OkToCheckEventNumber()
{
	CIWErrorLog log;
	
	currentChecktingTime = CTime::GetCurrentTime().GetTime();
	int tCurSec = currentChecktingTime.GetSecond();
	
	if (!hasInitCounter) {
		if (tCurSec == 0)
		{
			hasInitCounter = true;
			log.Message("CMainFrame::OkToCheckEventNumber","initialized");
			
			previousCheckintTime = currentChecktingTime;
		}
		
		return "";
	} else {
		int secInterval = currentChecktingTime.GetSecond() - previousCheckintTime.GetSecond();
		int minInterval = currentChecktingTime.GetMinute() - previousCheckintTime.GetMinute();
		
		minInterval = (minInterval>0?minInterval:(60+minInterval));
		
		CString sTempTime;
		sTempTime.Format("%d", minInterval);
		
// 		if((minInterval == 1) && (secInterval == 0))
// 		{
// 			previousCheckintTime = currentChecktingTime;
// 			
// 			return sTempTime;
// 		}
// 		else {
// 			return "";
// 		}

		// sometimes cannot get exact one minute interval
		if((minInterval == 1) && (secInterval >= 0))
		{
			if (secInterval > 0) {
				CString sTemp;
				sTemp.Format("%d", secInterval);
				
				log.Message("Interval is more than 60 seconds", sTemp);
			}
			
			CTimeSpan oneMin(0,0,1,0);
			previousCheckintTime = previousCheckintTime + oneMin;

			log.Message("CMainFrame::OkToCheckEventNumber", "Time to Check Event number");
			return sTempTime;
		}
		else {
			return "";
		}
	}
}

void CMainFrame::RetrieveEvent(CString min)
{
	// this condition is added disable the timer once the
	// the event channel is dead, then recover the timer until

	CIWErrorLog log;
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CCorbaIwClient * pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	CString EventTransferModel;
	EventTransferModel=pApp->m_Event_Transfer_Model; //////////20/08/2005 yxb Event Transfer Model

	//////////////////////////Pull Model ///////////////////////////////////////////
	if (EventTransferModel.CompareNoCase("Pull")==0){
		// dispatch the timer RT
		if (pApp->pCorbaIW->GetRTEventChannelStatus() == true)
			pApp->pCorbaIW->GetPullRT()->TimerTriggerDispatch();

		// restarting the CORBA services succssfully.
		if (pApp->pCorbaIW->GetEventChannelStatus() == true )
			pApp->pCorbaIW->GetPull()->TimerTriggerDispatch();

		// dispatch the Timer PMCS
		if (pApp->pCorbaIW->GetPMCSEventChannelStatus() == true)
			pApp->pCorbaIW->GetPullPMCS()->TimerTriggerDispatch();
	}

	////////////////////////////////////Push Model ////////////////////////////
	if (EventTransferModel.CompareNoCase("Push")==0){
		int numOfRTEvents = 0;
		int numOfNormalEvents = 0;
		int numOfPMCSEvents = 0;

		// dispatch the timer RT
		if (pApp->pCorbaIW->GetRTEventChannelStatus() == true)
			numOfRTEvents = pApp->pCorbaIW->GetPushRT()->TimerTriggerDispatch();

		// dispatch the timer channel
		if (pApp->pCorbaIW->GetEventChannelStatus() == true )
			numOfNormalEvents = pApp->pCorbaIW->GetPush()->TimerTriggerDispatch();

		// dispatch the Timer PMCS
		if (pApp->pCorbaIW->GetPMCSEventChannelStatus() == true)
			numOfPMCSEvents = pApp->pCorbaIW->GetPushPMCS()->TimerTriggerDispatch();

		totalNumOfEventReceived = totalNumOfEventReceived + numOfRTEvents + numOfNormalEvents + numOfPMCSEvents;
		
		CString sTempNum;
		sTempNum.Format("%d", totalNumOfEventReceived);

		if (min.CompareNoCase(_T("")) != 0){
			CString logStr= _T("Number of events received during last ") + min + _T(" minute is");

			pCorbaClient->UpdateEventCount(pApp->wKStnId,totalNumOfEventReceived);

			log.Message(logStr, sTempNum);

			if (toCheckVisiConnectionAfterUsrLogIn){
				if(totalNumOfEventReceived == 0) {
					log.Message("CMainFrame::RetrieveEvent","Detected 0 event after user log in!");
					pApp->pCorbaIW->SetCorbaFailureToRestart();
				}

				toCheckVisiConnectionAfterUsrLogIn =false;
			}

			totalNumOfEventReceived = 0;
		}
	}
}

void CMainFrame::UMH_Status_Change(itransport::Interface_Status_Seq umh_val)
{
	CString sCtlType;
	short umh_status,umhi_status;
	bool bTriggerEvent(false);
	bool bPreStatus,bCurStatus;

	for (CORBA::ULong i=0; i< umh_val.length(); i++)
	{
		sCtlType = umh_val[i].system_id;
		if (sCtlType.CompareNoCase(_T("umh")) == 0)
			umh_status = umh_val[i].status;
		if (sCtlType.CompareNoCase(_T("umhi")) == 0)
			umhi_status = umh_val[i].status;
	}

	if (umh_status == 0 && umhi_status == 0)
		bCurrentUMH_Status = true;
	else
		bCurrentUMH_Status = false;

	m_qUMH_Status_Que.push(bCurrentUMH_Status);
	int nSize = m_qUMH_Status_Que.size();

	if (nSize >2) m_qUMH_Status_Que.pop();

	nSize = m_qUMH_Status_Que.size();

	if (nSize < 2) bTriggerEvent= true;

	if (nSize == 2)
	{
		bPreStatus = m_qUMH_Status_Que.front();
		bCurStatus = m_qUMH_Status_Que.back();

		if (bPreStatus != bCurStatus) // Trigger event
		{
			bTriggerEvent= true;
		}
	}

	if (bTriggerEvent) PostMessage(WM_UMH_HEALTH_STATUS, NULL, NULL);

	if (m_pTechAlarmView == NULL)
		return;

	CTechAlarmView* view =
		(CTechAlarmView*)(m_pTechAlarmView->GetActiveView());

	if (view == NULL)
		return;

	if (bPreStatus == false && bCurStatus == true) // Status change from false to true
	{
		log.InsertLog(_T("UMH"),_T("CMainFrame::UMHStatus_Change() - Tech Alarm "), _T("status change from error to ok."));
		view->SetUMHFlag(_T("E"), _T("W"));
	}

	if (bPreStatus == true && bCurStatus == false) // Status change from false to true
	{
		log.InsertLog(_T("UMH"),_T("CMainFrame::UMHStatus_Change() - Tech Alarm "), _T("status change from ok to error."));
		view->SetUMHFlag(_T("W"), _T("E"));
	}

	if (m_pReadingView == NULL)
		return;

	CReadingView* reading_view =
		(CReadingView*)(m_pReadingView->GetActiveView());

	if (reading_view == NULL)
		return;

	if (bPreStatus == false && bCurStatus == true) // Status change from false to true
	{
		log.InsertLog(_T("UMH"),_T("CMainFrame::UMHStatus_Change() - Reading Alarm "), _T("status change from error to ok."));
		reading_view->SetUMHFlag(_T("E"), _T("W"));
	}

	if (bPreStatus == true && bCurStatus == false) // Status change from false to true
	{
		log.InsertLog(_T("UMH"),_T("CMainFrame::UMHStatus_Change() - Reading Alarm "), _T("status change from ok to error."));
		reading_view->SetUMHFlag(_T("W"), _T("E"));
	}
}

LRESULT CMainFrame::Umh_Health_Status(WPARAM wParam, LPARAM lParam)
{
	/*if (bCurrentUMH_Status == true) // umh system link status is ok
	  {
	  m_wndStatusBar.SetPaneText (UMH_STATUS_LOCATION, "Ok", TRUE);
	  }

	  else
	  {
	  m_wndStatusBar.SetPaneText (UMH_STATUS_LOCATION, "Error", TRUE);
	  }
	  */

	static int icons[] = {IDI_CONNECT, IDI_DISCONNECT};

	if (bCurrentUMH_Status == true)  // system link status is ok
	{
		c_UMHHealthStatusIcon.DestroyWindow();

		c_UMHHealthStatusIcon.Create(&m_wndStatusBar, IDS_UMH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[0]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_UMHHealthStatusIcon.SetIcon(icon);
		m_szUMHPaneTooltipText="UMH Connection \nStatus: Connected";
	}
	else// system link satus is bad
	{
		c_UMHHealthStatusIcon.DestroyWindow();
		c_UMHHealthStatusIcon.Create(&m_wndStatusBar, IDS_UMH_STATUS, WS_VISIBLE | SS_ICON | SS_CENTERIMAGE);
		HICON icon = (HICON)::LoadImage(AfxGetInstanceHandle(),
				MAKEINTRESOURCE(icons[1]),
				IMAGE_ICON, 16, 16, LR_SHARED);
		c_UMHHealthStatusIcon.SetIcon(icon);
		m_szUMHPaneTooltipText="UMH Connection \nStatus: Disconnected";
	}

	return 1L;
}

void CMainFrame::OnLaunchSimulation()
{
	//before MainFrame is shown up, launch the IW - GIS program
	PROCESS_INFORMATION piProcInfo;
	STARTUPINFO siStartInfo;
	char* pAppName;
	// Set up members of the PROCESS_INFORMATION structure.

	ZeroMemory( &piProcInfo, sizeof(PROCESS_INFORMATION) );

	// Set up members of the STARTUPINFO structure.

	ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	siStartInfo.cb = sizeof(STARTUPINFO);
	BOOL bRes (FALSE);

	pAppName=strdup((LPCSTR)SIMULATION_PATH); // new parameter to fix memory leak . yxb 20/08/2005

	bRes =
		CreateProcess(pAppName,
				"",
				NULL,
				NULL,
				FALSE,
				0,             // creation flags
				NULL,          // use parent's environment
				NULL,          // use parent's current directory
				&siStartInfo,  // STARTUPINFO pointer
				&piProcInfo);  // receives PROCESS_INFORMATION );

	free(pAppName);
}

void CMainFrame::OnUpdateLaunchSimulation(CCmdUI* pCmdUI)
{
	CFunctionControl fnctl;

	if (bMainFrameVisible == false)
		return;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			//	pCmdUI->Enable(funcCtrl.GetUserTitle()== "DO" ? TRUE:FALSE );
			pCmdUI->Enable(fnctl.IsFunctionValid("SIM_SIMULATE_AT_DIW") ? TRUE:FALSE );	  // 08/08/2005 yxb
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnCreateUmhJeyeAlarm()
{
	CUMHSelJeye dlg;

	if (dlg.DoModal() == IDOK)
	{
		// then pop out the detail windows
		UMHCallInDlg *pdlg = new UMHCallInDlg(this);
		pdlg->SetType(CREATE_JEYE_ALARM);
		pdlg->sNewJEYEEqtID = dlg.sEquipment_ID;
		pdlg->sNewJEYEEqtType = dlg.sEquipment_Type;
		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);
	}
}

void CMainFrame::OnUpdateCreateUmhJeyeAlarm(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_TECH_ALARM"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnCreateUmhFctAlarm()
{
	CUMHSelFCT dlg;

	if (dlg.DoModal() == IDOK)
	{
		// then pop out the detail windows
		UMHCallInDlg *pdlg = new UMHCallInDlg(this);
		pdlg->SetType(CREATE_ST_ALARM);
		pdlg->sNewSTEqtID = dlg.sEquipment_ID;
		pdlg->sNewSTEqtType = dlg.sEquipment_Type;
		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);
	}
}


void CMainFrame::OnUpdateCreateUmhFctAlarm(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_TECH_ALARM"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnCreateUmhWvtAlarm()   //WangDa created for WVT version
{
	CUMHSelWVI dlg;

	if (dlg.DoModal() == IDOK)
	{
		// then pop out the detail windows
		UMHCallInDlg *pdlg = new UMHCallInDlg(this);
		pdlg->SetType(CREATE_ST_ALARM);
		pdlg->sNewSTEqtID = dlg.sEquipment_ID;
		pdlg->sNewSTEqtType = dlg.sEquipment_Type;
		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);
	}
}

void CMainFrame::OnCreateUmhSgtAlarm()   //Zhenbiao created for SGT version
{
	CUMHSelSGT dlg;
	
	if (dlg.DoModal() == IDOK)
	{
		// then pop out the detail windows
		UMHCallInDlg *pdlg = new UMHCallInDlg(this);
		pdlg->SetType(CREATE_ST_ALARM);
		pdlg->sNewSTEqtID = dlg.sEquipment_ID;
		pdlg->sNewSTEqtType = dlg.sEquipment_Type;
		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);
	}
}

void CMainFrame::OnUpdateCreateUmhWvtAlarm(CCmdUI* pCmdUI) //WangDa created for WVT version
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_TECH_ALARM"));
		break;
	case FALLBACK_MODE:
		pCmdUI->Enable(FALSE);
		break;
	}
}

void CMainFrame::OnUpdateCreateUmhSgtAlarm(CCmdUI* pCmdUI) //Zhenbiao created for SGT version
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_TECH_ALARM"));
		break;
	case FALLBACK_MODE:
		pCmdUI->Enable(FALSE);
		break;
	}
}

void CMainFrame::OnCfgSendTsLinkStatus()
{
	m_Link_Send_Status.TS_Link_Status = !m_Link_Send_Status.TS_Link_Status;

	Config_Link_Send_Status_TS(m_Link_Send_Status.TS_Link_Status);
}

void CMainFrame::OnUpdateCfgSendTsLinkStatus(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_SEND_STATUS"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}

	pCmdUI->SetCheck(m_Link_Send_Status.TS_Link_Status);
}

void CMainFrame::OnCfgSendJeyeLinkStatus()
{
	m_Link_Send_Status.JEYE_Link_Status= !m_Link_Send_Status.JEYE_Link_Status;

	Config_Link_Send_Status_JEYE(m_Link_Send_Status.JEYE_Link_Status);
}

void CMainFrame::OnUpdateCfgSendJeyeLinkStatus(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_SEND_STATUS"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
	pCmdUI->SetCheck(m_Link_Send_Status.JEYE_Link_Status);
}

void CMainFrame::OnCfgSendFctLinkStatus()
{
	m_Link_Send_Status.FCT_Link_Status = !m_Link_Send_Status.FCT_Link_Status;

	Config_Link_Send_Status_FCT(m_Link_Send_Status.FCT_Link_Status);
}

void CMainFrame::OnUpdateCfgSendFctLinkStatus(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_SEND_STATUS"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
	pCmdUI->SetCheck(m_Link_Send_Status.FCT_Link_Status);
}

void CMainFrame::Get_Link_Send_Status()
{
	CString sCtlType;
	short link_status;
	bool ts_status,jeye_status,fct_status;
	bool bResult;

	itransport::Interface_Status_Seq_var link_val;

	bResult =pApp->pCorbaIW->GetIwCorbaClient()->GetLinkSendStatus(pApp->sUserID, link_val.out());

	if(bResult) {
		for (CORBA::ULong i=0; i< link_val->length(); i++)
		{
			sCtlType = link_val[i].system_id;
			if (sCtlType.CompareNoCase(_T("ts")) == 0)
				ts_status = link_val[i].status;

			if (sCtlType.CompareNoCase(_T("jeye")) == 0)
				jeye_status = link_val[i].status;

			if (sCtlType.CompareNoCase(_T("fct")) == 0)
				fct_status = link_val[i].status;
		}

		if (ts_status == 1)
			m_Link_Send_Status.TS_Link_Status = true ;
		else
			m_Link_Send_Status.TS_Link_Status = false ;

		if (jeye_status == 1)
			m_Link_Send_Status.JEYE_Link_Status =true ;
		else
			m_Link_Send_Status.JEYE_Link_Status =false;

		if (fct_status == 1)
			m_Link_Send_Status.FCT_Link_Status = true ;
		else
			m_Link_Send_Status.FCT_Link_Status = false ;
	}
	else
	{
		m_Link_Send_Status.TS_Link_Status = true ;
		m_Link_Send_Status.JEYE_Link_Status =true ;
		m_Link_Send_Status.FCT_Link_Status = true ;
	}
}

void CMainFrame::Config_Link_Send_Status_TS(bool ts_link_status)
{
	bool bResult;
	itransport::Interface_Status_var link_val =new itransport::Interface_Status ;

	link_val->system_id ="ts";
	link_val->status =ts_link_status ;

	try {
		bResult =pApp->pCorbaIW->GetIwCorbaClient()->ConfigLinkSendStatus(pApp->sUserID, link_val);

		if(!bResult) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "IW Error";
			ErrorDlg.m_sMsg = "Config Traffic Scan external link failed! ";
			ErrorDlg.DoModal();
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CMainFrame::Config_Link_Send_Status_TS"), _T(""));
	}
}

void CMainFrame::Config_Link_Send_Status_JEYE(bool jeye_link_status)
{
	bool bResult;
	itransport::Interface_Status_var link_val = new itransport::Interface_Status ;

	link_val->system_id ="jeye";
	link_val->status =jeye_link_status;

	try {
		bResult =pApp->pCorbaIW->GetIwCorbaClient()->ConfigLinkSendStatus(pApp->sUserID, link_val);

		if(!bResult) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "IW Error";
			ErrorDlg.m_sMsg = "Config JEYE external link failed! ";
			ErrorDlg.DoModal();
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CMainFrame::Config_Link_Send_Status_JEYE"), _T(""));
	}
}

void CMainFrame::Config_Link_Send_Status_FCT(bool fct_link_status)
{
	bool bResult;
	itransport::Interface_Status_var link_val =new itransport::Interface_Status ;

	link_val->system_id ="fct";
	link_val->status =fct_link_status;

	try {
		bResult =pApp->pCorbaIW->GetIwCorbaClient()->ConfigLinkSendStatus(pApp->sUserID, link_val);
		if(!bResult) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "IW Error";
			ErrorDlg.m_sMsg = "Config ST external link failed! ";
			ErrorDlg.DoModal();
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CMainFrame::Config_Link_Send_Status_FCT"), _T(""));
	}
}

void CMainFrame::Set_Link_Send_Status(itransport::Interface_Status interface_status)
{
	CString sCtlType;
	sCtlType = interface_status.system_id;

	if (sCtlType.CompareNoCase(_T("ts")) == 0)
		m_Link_Send_Status.TS_Link_Status = interface_status.status ;

	if (sCtlType.CompareNoCase(_T("jeye")) == 0)
		m_Link_Send_Status.JEYE_Link_Status = interface_status.status ;

	if (sCtlType.CompareNoCase(_T("fct")) == 0)
		m_Link_Send_Status.FCT_Link_Status = interface_status.status ;
}

void CMainFrame::OnUpdateServerStatusPane(CCmdUI* pCmdUI)
{
	//check if it is an Idle processing request
	BOOL bIsToolTipUpdate = FALSE;
	if(CCM_STATUS_PANE_UPDATE == (int)pCmdUI->m_pMenu)
		bIsToolTipUpdate = TRUE;//yes it is !!!

	CCCMStatusCmdUI* pStatusUI = (CCCMStatusCmdUI*)pCmdUI;

	// tooltips are dynamic , hence special case here
	if(bIsToolTipUpdate)
	{
		// pStatusUI->SetText(m_szShortTunnelPaneText);
		pStatusUI->SetToolTipText(m_szServerPaneTooltipText);
	}
	else
		pCmdUI->ContinueRouting();
}

void CMainFrame::OnUpdateEMASStatusPane(CCmdUI* pCmdUI)
{
	//check if it is an Idle processing request
	BOOL bIsToolTipUpdate = FALSE;
	if(CCM_STATUS_PANE_UPDATE == (int)pCmdUI->m_pMenu)
		bIsToolTipUpdate = TRUE;//yes it is !!!

	CCCMStatusCmdUI* pStatusUI = (CCCMStatusCmdUI*)pCmdUI;

	// tooltips are dynamic , hence special case here
	if(bIsToolTipUpdate)
	{
		// pStatusUI->SetText(m_szShortTunnelPaneText);
		pStatusUI->SetToolTipText(m_szEMASPaneTooltipText);
	}
	else
		pCmdUI->ContinueRouting();
}

void CMainFrame::OnUpdateEAStatusPane(CCmdUI* pCmdUI)
{
	//check if it is an Idle processing request
	BOOL bIsToolTipUpdate = FALSE;
	if(CCM_STATUS_PANE_UPDATE == (int)pCmdUI->m_pMenu)
		bIsToolTipUpdate = TRUE;//yes it is !!!

	CCCMStatusCmdUI* pStatusUI = (CCCMStatusCmdUI*)pCmdUI;

	// tooltips are dynamic , hence special case here
	if(bIsToolTipUpdate)
	{
		// pStatusUI->SetText(m_szShortTunnelPaneText);
		pStatusUI->SetToolTipText(m_szEAPaneTooltipText);
	}
	else
		pCmdUI->ContinueRouting();
}

void CMainFrame::OnUpdateGLIDEStatusPane(CCmdUI* pCmdUI)
{
	//check if it is an Idle processing request
	BOOL bIsToolTipUpdate = FALSE;
	if(CCM_STATUS_PANE_UPDATE == (int)pCmdUI->m_pMenu)
		bIsToolTipUpdate = TRUE;//yes it is !!!

	CCCMStatusCmdUI* pStatusUI = (CCCMStatusCmdUI*)pCmdUI;

	// tooltips are dynamic , hence special case here
	if(bIsToolTipUpdate)
	{
		// pStatusUI->SetText(m_szShortTunnelPaneText);
		pStatusUI->SetToolTipText(m_szGLIDEPaneTooltipText);
	}
	else
		pCmdUI->ContinueRouting();
}

void CMainFrame::OnUpdateUMHStatusPane(CCmdUI* pCmdUI)
{
	//check if it is an Idle processing request
	BOOL bIsToolTipUpdate = FALSE;
	if(CCM_STATUS_PANE_UPDATE == (int)pCmdUI->m_pMenu)
		bIsToolTipUpdate = TRUE;//yes it is !!!

	CCCMStatusCmdUI* pStatusUI = (CCCMStatusCmdUI*)pCmdUI;

	// tooltips are dynamic , hence special case here
	if(bIsToolTipUpdate)
	{
		// pStatusUI->SetText(m_szShortTunnelPaneText);
		pStatusUI->SetToolTipText(m_szUMHPaneTooltipText);
	}
	else
		pCmdUI->ContinueRouting();
}

// 2007-09-11 by H.B. KPE Version
void CMainFrame::OnUpdateKPEStatusPane(CCmdUI* pCmdUI)
{
	//check if it is an Idle processing request
	BOOL bIsToolTipUpdate = FALSE;
	if(CCM_STATUS_PANE_UPDATE == (int)pCmdUI->m_pMenu)
		bIsToolTipUpdate = TRUE;//yes it is !!!

	CCCMStatusCmdUI* pStatusUI = (CCCMStatusCmdUI*)pCmdUI;

	// tooltips are dynamic , hence special case here
	if(bIsToolTipUpdate)
	{
		// pStatusUI->SetText(m_szShortTunnelPaneText);
		pStatusUI->SetToolTipText(m_szKPEPaneTooltipText);
	}
	else
		pCmdUI->ContinueRouting();
}
/*------------WangDa added for MCE version------------------*/
/*void CMainFrame::OnUpdateMCEStatusPane(CCmdUI* pCmdUI)
{
	//check if it is an Idle processing request
	BOOL bIsToolTipUpdate = FALSE;
	if(CCM_STATUS_PANE_UPDATE == (int)pCmdUI->m_pMenu)
		bIsToolTipUpdate = TRUE;//yes it is !!!
	
	CCCMStatusCmdUI* pStatusUI = (CCCMStatusCmdUI*)pCmdUI;
	
	// tooltips are dynamic , hence special case here
	if(bIsToolTipUpdate)
	{
		// pStatusUI->SetText(m_szShortTunnelPaneText);
		pStatusUI->SetToolTipText(m_szMCEPaneTooltipText);
	}
	else
		pCmdUI->ContinueRouting();
}
*/
void CMainFrame::OnUpdateSTStatusPane(CCmdUI* pCmdUI)
{
	BOOL bIsToolTipUpdate = FALSE;
	if(CCM_STATUS_PANE_UPDATE == (int)pCmdUI->m_pMenu)
		bIsToolTipUpdate = TRUE;

	CCCMStatusCmdUI* pStatusUI = (CCCMStatusCmdUI*)pCmdUI;

	// tooltips are dynamic , hence special case here
	if(bIsToolTipUpdate)
	{
		// pStatusUI->SetText(m_szShortTunnelPaneText);
		pStatusUI->SetToolTipText(m_szSTPaneTooltipText);
	}
	else
		pCmdUI->ContinueRouting();
}

void CMainFrame::OnUpdateCfgPictogramEe(CCmdUI* pCmdUI) 
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_VMS_PICCODE"));
		break;
	case FALLBACK_MODE:
		pCmdUI->Enable(FALSE);
		break;
	}
}

void CMainFrame::OnUpdateCfgPictogramSTSVMS(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_VMS_PICCODE"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateCfgPictogramSTBVMS(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_VMS_PICCODE"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnUpdateCfgPictogramSTEVMS(CCmdUI* pCmdUI)     //WangDa created for WVT version
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		pCmdUI->Enable(funcCtrl.IsFunctionValid("CONFIG_VMS_PICCODE"));
		break;
	case FALLBACK_MODE:
		pCmdUI->Enable(FALSE);
		break;
	}
}

void CMainFrame::OnCfgPictogramEe() 
{
	CThumbnailDlg thumbnailDlg;
	
	thumbnailDlg.DoAction("EMAS", "FGVMS");
	thumbnailDlg.DoModal();	
}

void CMainFrame::OnCfgPictogramSTSVMS()
{
	CThumbnailDlg thumbnailDlg;

	thumbnailDlg.DoAction("ST", "SVMS");
	thumbnailDlg.DoModal();
}

void CMainFrame::OnCfgPictogramSTBVMS()
{
	CThumbnailDlg thumbnailDlg;

	thumbnailDlg.DoAction("ST", "BVMS");
	thumbnailDlg.DoModal();
}

void CMainFrame::OnCfgPictogramSTEVMS()    //WangDa added for WVT version
{
	CThumbnailDlg thumbnailDlg;
	
	thumbnailDlg.DoAction("ST", "EVMS");
	thumbnailDlg.DoModal();
}

void CMainFrame::OnTbFCT()
{
	PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("FCT")), 0);
	CtrlFCTBoxFromToolbar("JFNG_00_00001",bTunnelBox[4]);
}

void CMainFrame::OnUpdateTbFCT(CCmdUI* pCmdUI)
{
	CFunctionControl fnctl;

	if (bMainFrameVisible == false)
		return;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:

			pCmdUI->Enable(fnctl.IsFunctionValid("CTRL_FCT") ? TRUE:FALSE );
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnClearFirePlanMsg()
{
	bool bResult;

	CString m_sMsg = _T("Are you sure to clear Current Active Fire Plan? ");
	if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
	{
		try {
			bResult =pApp->pCorbaIW->GetIwCorbaClient()->CO_IR_ClearFirePlan(pApp->sUserID);

			if(!bResult) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "IW Error";
				ErrorDlg.m_sMsg = "Clear fire plan failed! ";
				ErrorDlg.DoModal();
			}
		}
		catch(...)
		{
			log.InsertExceptionError(_T("CMainFrame::OnClearFirePlanMsg"), _T(""));
		}
	}
}

void CMainFrame::OnUpdateClearFirePlanMsg(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	pCmdUI->Enable(funcCtrl.IsFunctionValid("CLEAR_FIRE_PLAN_MSG"));
}

/*************************************************************************
 *
 * CtrlFCTBoxFromToolbar()
 *
 * Parameter :
 *
 * CString sEqtID   - Equipment ID
 * bool bCurStatus  - Current status True if active, Flase if de-active
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *   This function will control FCT Tunnel Box from Toolbar icon .
 *
 ************************************************************************/
void CMainFrame::CtrlFCTBoxFromToolbar(CString sEqtID, bool bCurStatus)
{
	IWErrorMsgDlg dlg;
	CString sTemp;
	sTemp = _T("");

	if (bCurrentST_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Short Tunnel system link error, cannot send the remote control command";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CFunctionControl funcCtrl;
	BOOL bRes = funcCtrl.IsFunctionValid("CTRL_EMAS_VENT");
	if (!bRes)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Current operator doesn't have the permission to do EMAS Ventilation Control.";
		dlg.DoModal();

		return;
	}

	sTemp = "FCT ventilation auto working mode control?";

	if (bCurStatus == FALSE)
		dlg.m_sMsg = "Do you want to activate " + sTemp;
	else
		dlg.m_sMsg = "Do you want to deactivate " + sTemp;

	dlg.nType = QUESTION_DIALOG;
	dlg.m_sTitle = "Question";
	if (dlg.DoModal() == IDNO)
	{
		return;
	}

	CString sMsgValue;
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL RemoteCtrl;
	RemoteCtrl.UserID = m_Globe.sCurrentUserID;
	RemoteCtrl.EquipID = sEqtID;

	// if current status is deactivated, send activation command
	if (bCurStatus == FALSE){
		sMsgValue.Format("%d", 1);
	}
	else
	{
		sMsgValue.Format("%d", 2);
	}
	RemoteCtrl.CtrlTypeCode = "CTRL-MODE";
	RemoteCtrl.NewValue = sMsgValue;
	RemoteCtrl.CmdID = CreateTimeStamp();

	pApp->pITSEquipCtrl-> SendRemoteControl_ST(RemoteCtrl);
}

void CMainFrame::OnSysCommand(UINT nID, LPARAM lParam)
{
	if(nID==SC_CLOSE && lParam==0)
	{
		return;
	}

	CMDIFrameWnd::OnSysCommand(nID, lParam);
}

void CMainFrame::OnOpeStatusViewNoRT()
{
	if(m_pOPEStatusViewNoRT==NULL)
	{
		pApp->LaunchView("NoRTStatusView");
	}
	else
	{
		MDIActivate(m_pOPEStatusViewNoRT);
		m_pOPEStatusViewNoRT->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnUpdateOpeStatusViewNoRT(CCmdUI* pCmdUI)
{
}

void CMainFrame::OnCfgPictogramEa()
{
	CThumbnailDlg thumbnailDlg;
	thumbnailDlg.DoAction("EA", "VMS");
	thumbnailDlg.DoModal();
}

CString CMainFrame::GetCurrentUserID()
{
	return m_Globe.sCurrentUserID;
}

void CMainFrame::OnEaOpeStatus()
{
	if(m_pEaOPEStatusView==NULL)
	{
		pApp->LaunchView("EAOPEStatuView");
	}
	else
	{
		MDIActivate(m_pEaOPEStatusView);
		m_pEaOPEStatusView->ShowWindow(SW_RESTORE);
	}
}

void CMainFrame::OnEaNoRtStatus()
{
	// TODO: Add your command handler code here
}

void CMainFrame::OnCreateUmhEaAlarm()
{
	CUMHSelEA dlg;

	if (dlg.DoModal() == IDOK)
	{
		UMHCallInDlg *pdlg = new UMHCallInDlg(this);
		pdlg->SetType(CREATE_EA_ALARM);
		pdlg->sNewEAEqtID = dlg.sEquipment_ID;
		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);
	}
}

void CMainFrame::OnUpdateCreateUmhEaAlarm(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_TECH_ALARM"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CMainFrame::OnEventsTelnet()
{
	try {
		CTelnet telnet;
		telnet.Connect("10.66.1.190");
		telnet.WaitFor("login");
		telnet.SendLine("itptapp");
		telnet.WaitFor("password");
		telnet.SendLine("akt007$$");
		telnet.WaitFor("$");
		telnet.SendLine("exit");
	}
	catch (CTelnetException& e) {
		log.Error("OnEventsTelnet", e.GetMessage());
	}
}

void CMainFrame::OnEventsFbServer()
{
	CFBServerSelDlg dlg;
	if (dlg.DoModal() == IDOK)
		log.Message("","Fallback server IP address = " + dlg.GetIPAddress());
}

void CMainFrame::OnCreateUmhItptAlarm()
{
	CUMHSelItpt dlg;

	if (dlg.DoModal() == IDOK)
	{
		UMHCallInDlg *pdlg = new UMHCallInDlg(this);
		pdlg->SetType(CREATE_ITPT_ALARM);
		pdlg->sNewItptEqtID = dlg.sEquipment_ID;
		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);
	}
}

void CMainFrame::OnUpdateCreateUmhItptAlarm(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(funcCtrl.IsFunctionValid("MANAGE_TECH_ALARM"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

//WangDa added for Visinotify Restart in IW
void CMainFrame::OnRestartVisinotify()
{
	CFunctionControl funcCtrl;
	if(funcCtrl.IsFunctionValid("RESTART_VISINOTIFY")){
		pApp->pMiscHandling->RestartVisinotify(m_Globe.sCurrentUserID);
	}

}

//WangDa added for Visinotify Restart in IW
void CMainFrame::OnUpdateRestartVisinotify(CCmdUI* pCmdUI)
{
	CFunctionControl funcCtrl;
	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		pCmdUI->Enable(funcCtrl.IsFunctionValid("RESTART_VISINOTIFY"));
		break;
	case FALLBACK_MODE:
		pCmdUI->Enable(FALSE);
		break;
	}

}

void CMainFrame::OnOpenMessenger()
{
	if (m_pMessengerDlg) {
		m_pMessengerDlg->SetForegroundWindow();
	}
	else
	{
		m_pMessengerDlg = new CMessengerDlg(this); //auto delete itself
		m_pMessengerDlg->Create(CMessengerDlg::IDD);
		m_pMessengerDlg->ShowWindow(SW_SHOW);
	}
}

void CMainFrame::OnUpdateOpenMessenger(CCmdUI* pCmdUI)
{
	// TODO: Add your command update UI handler code here
}

void CMainFrame::OpenMessenger()
{
	OnOpenMessenger();
}

void CMainFrame::OnMessageLog()
{
	CMessageLogDlg dlg;
	dlg.DoModal();
}

void CMainFrame::OnUpdateMessageLog(CCmdUI* pCmdUI)
{
	// TODO: Add your command update UI handler code here
}

void CMainFrame::AskForRestart()
{
	log.Message("CMainFrame", "Ask for restart");
	AfxMessageBox("IW CCM has been running for 24 hours. Please restart CCM to ensure the system is up-to-date.");
}

