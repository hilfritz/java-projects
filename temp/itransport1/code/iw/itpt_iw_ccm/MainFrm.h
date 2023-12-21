// MainFrm.h : interface of the CMainFrame class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_MAINFRM_H__4E1196DF_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
#define AFX_MAINFRM_H__4E1196DF_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#define ELS_TYPE_DEF

#define TOTAL_BEACON 2
#define FRAME_DEFAULT_X 1280
//#define FRAME_DEFAULT_Y 990
#define FRAME_DEFAULT_Y 1024
#define HOTKEY_PRTSCREEN 0x1234		//*YL*

#include <afxtempl.h>
#include <queue>
#include	"CameraListDlg.h"
#include	"TrafficAlertHis.h"
#include	"VmsLibDlg.h"
#include	"TaggingDlg.h"
#include	"Login.h"
#include	"TechAlarmHis.h"
#include	"ReportCtrl.h"
#include	"FrontPageDlg.h"
#include	"BeaconDlg.h"
#include	"SetTimeDlg.h"
#include	"EquipControlAllDlg.h"
#include	"JunctionCtrlDlg.h"
#include	"ActionPlanView.h"		// Leong HC - 14/10
#include	"ScatsAccess.h"		// Leong HC - 14/10

#include	"thumbnailDlg.h"
#include	"OIPictogramCfg.h"
#include	"OIVmsLibConfig.h"
#include	"OIAvalancheFilterCfg.h"
#include	"OITtdThresholdCfg.h"
#include	"VMSDefaultDlg.h"
#include	"UserProfileDlg.h"
#include	"ChangeUserPwdDlg.h"
#include	"VmsLibImport.h"
#include	"FunctionControl.h"

#include	"UDPConSock.h"
#include	"T3InfoDlg.h"
#include	"GlobeVar.h"

#include	"TtdThresholdDlg.h"
#include	"FaxRecipientAddrBkDlg.h"
#include	"FaxEventInfoDlg.h"
#include	"AvalancheDlg.h"

#include    "EMASOPEStatuView.h"
#include    "WorkOrderView.h"
#include    "72HourWorkOrderView.h"
#include    "HistWorkOrderView.h"
#include	"IWErrorLog.h"	

#include    "KPEOPEStatuView.h"
#include    "NoRTStatusView.h" // ver 6.37 - No RT Monitoring

#include "VmsTemplateLoader.h"
#include "GISWaitingPage.h"

class	CSvrListenSock;
class	CSvrConnectedSock;

#include ".\src\gui\ccmstatusbar.h"

//////////////////////////////////////////////////////////////////////////
//					user defined message							    //
//////////////////////////////////////////////////////////////////////////

#define WM_LUS_GROUP_SEL			WM_USER+602
#define WM_SYS_HEATH_STATUS			WM_USER+603
#define WM_IR_TIME_UP				WM_USER+604
#define	WM_OI_REPLY_PP_STATUS		WM_USER+605 // Leong HC - 14/10
#define	WM_PP_TIMER_EXPIRED			WM_USER+606 // Leong HC - 14/10
#define WM_CLOSE_EQT_WINDOW			WM_USER+607
#define WM_EMAS_HEALTH_STATUS		WM_USER+608
#define WM_GLIDE_HEALTH_STATUS		WM_USER+609
#define WM_SELECT_IR				WM_USER+610
#define WM_UPDATE_ELS_ID1			WM_USER+611
#define WM_UPDATE_ELS_ID2			WM_USER+612
#define WM_EQUIPMENT_TAGGED			WM_USER+613
#define WM_FIRE_PROCESS				WM_USER+614
#define WM_GIS_DOWN_MSG				WM_USER+615
#define WM_MODE_SWITCHING			WM_USER+616
#define WM_REFRESH_TOOLBAR			WM_USER+617
#define WM_SHOW_T3_INFO				WM_USER+618
#define WM_CORBA_CONNECTION_STATUS	WM_USER+619
#define WM_AID_STATUS				WM_USER+620
#define WM_OI_REPLY_IP_STATUS		WM_USER+621
#define WM_OI_REPLY_AP_STATUS		WM_USER+622
#define WM_MANUAL_CONTROL			WM_USER+623
#define WM_AP_STATUS				WM_USER+624
#define WM_UPDATE_ELS4D_IP_STATUS	WM_USER+625
#define WM_IFM_STATUS               WM_USER+626
#define WM_CLOSE_ACTIVE_IR_WINDOW   WM_USER+627
#define WM_CURRENT_IFM_STATUS		WM_USER+628

#define WM_UMH_HEALTH_STATUS        WM_USER+629
#define WM_UMH_DUPLICATE_ALARM      WM_USER+630
#define WM_POWER_AC_MODE            WM_USER+631
#define WM_POWER_UPS_MODE           WM_USER+632
#define WM_POWER_BATTERY_LOW        WM_USER+633
#define WM_UMH_DUPLICATE_ALARM_LIST WM_USER+634

//KPE status
#define WM_KPE_HEALTH_STATUS		WM_USER+635

#define WM_ST_HEALTH_STATUS		    WM_USER+636

//EA status
#define WM_EA_HEALTH_STATUS		    WM_USER+637
//WangDa added for MCE version
//#define WM_MCE_HEALTH_STATUS		    WM_USER+638

//VMS control status

#define WM_JET_RUNNING_STATUS		WM_USER+638

struct Link_Send_Status
{
	bool TS_Link_Status;
	bool JEYE_Link_Status;
	bool FCT_Link_Status;
};

class CMessengerDlg;
class CIWApp;
class CMainFrame : public CMDIFrameWnd
{
	DECLARE_DYNAMIC(CMainFrame)
	public:
		CMainFrame();

		// Attributes
	public:
		void OnIWHelp();

		void LaunchElsCreateAccident(unsigned int nType);
		void LaunchView(CString sViewName);
		void OpenMessenger();

		// user defined message
		//	LRESULT DuplicateTSMFault(WPARAM, LPARAM);
		LRESULT SYS_Heath_Status(WPARAM, LPARAM);
		LRESULT Emas_Health_Status(WPARAM, LPARAM);
		LRESULT EA_Health_Status(WPARAM, LPARAM);
		LRESULT Glide_Health_Status(WPARAM, LPARAM);
		LRESULT Umh_Health_Status(WPARAM, LPARAM);

		LRESULT Kpe_Health_Status(WPARAM, LPARAM);

		LRESULT ST_Health_Status(WPARAM, LPARAM);
//		LRESULT MCE_Health_Status(WPARAM, LPARAM);			//WangDa added for MCE version
		LRESULT UPDATE_ELS_ID1(WPARAM, LPARAM);
		LRESULT UPDATE_ELS_ID2(WPARAM, LPARAM);
		LRESULT EquipmentTagged(WPARAM wParam, LPARAM lParam);

		LRESULT ShowActivationPlanStatus(WPARAM wParam, LPARAM lParam);
		LRESULT AnticipatedIRTimeUp(WPARAM, LPARAM);
		LRESULT DoModeSwitching(WPARAM, LPARAM);
		LRESULT RefreshToolbar(WPARAM, LPARAM);
		LRESULT ShowT3Info(WPARAM, LPARAM);
		LRESULT CORBA_Connection_Status(WPARAM, LPARAM);
		LRESULT SetCurrentAIDStatus(WPARAM, LPARAM);
		LRESULT	OnReceivePPReply(WPARAM, LPARAM);	// Leong HC - 14/10

		LRESULT OnReceiveIPReply(WPARAM, LPARAM);
		LRESULT OnReceiveAPReply(WPARAM, LPARAM);
		LRESULT	OnPPTimerExpired(WPARAM, LPARAM);	// Leong HC - 14/10
		LRESULT	OnJetFanRunningAlarm(WPARAM, LPARAM);	// Zhenbiao - 15/05
		LRESULT GisDownMsg(WPARAM wParam, LPARAM lParam);

		LRESULT AP_Status_Changed(WPARAM, LPARAM);
		LRESULT IR_Manual_Control(WPARAM, LPARAM);
		LRESULT UPDATE_ELS4D_IP_STATUS(WPARAM, LPARAM);
		LRESULT Update_IFM_Status(WPARAM, LPARAM);
		LRESULT CLOSE_ACTIVE_IR_WINDOW(WPARAM, LPARAM);
		LRESULT CurrentIFMStatus(WPARAM, LPARAM);

		LRESULT UMHDuplicateAlarmList(WPARAM,LPARAM);
		LRESULT UMHDuplicateAlarm(WPARAM, LPARAM);
		LRESULT PowerACMode(WPARAM, LPARAM);
		LRESULT PowerUPSMode(WPARAM, LPARAM);
		LRESULT PowerBatteryLow(WPARAM, LPARAM);

		LRESULT OnHotKey(WPARAM wParam, LPARAM lParam);		//*YL*

		void InitViews() ;
		void SelectAnticipatedIR(CString sIR_ID);
		void SvrListenSockAccept();
		BOOL SvrListenSockListen();
		BOOL Login();

		void LaunchBeacon();
		void SetAlert(bool bStatus);
		void SetAlarm(bool bStatus);
		void SetFlood(bool bStatus);

		void SetFireMsg(bool bStatus, CString sLocation);
		void SetFire(bool bStatus);

		CString CreateTimeStamp();

		static UINT ReceiveUDPMsg(LPVOID lParam);
		bool OnAddEquipmentControl(CWnd* pWnd, CString strITS);
		bool OnInsertEquipmentControlToIR(CWnd* pWnd, CString strITS);
		void GisTriggerEquipControl(CString sEqtID);
		void GisTriggerJunctionControl(CString sEqtID);
		void ReSendEquipControl(CString sEqtID, CString sEqtType, CString sCommand);

		CString GetCurrentUserID();

		Link_Send_Status m_Link_Send_Status;

		static CTime previousCheckintTime;
		static CTime currentChecktingTime;
		static int totalNumOfEventReceived;
		static bool hasInitCounter;
		static bool toCheckVisiConnectionAfterUsrLogIn;
		//public variables
	public:
		CString m_sshIp, m_sshUserName, m_sshPassword, m_namingServerIp, m_namingServerPort;
		bool bMainFrameVisible, bBeaconVisible;
		CScatsAccess	*m_pScatsAccessHandler; // Leong HC - 14/10
		CIWApp          *pApp;
		//View
		//	CMDIChildWnd		*m_pFaultListView;
		CMDIChildWnd		*m_pReadingView;
		CMDIChildWnd		*m_pTechAlarmView;
		CMDIChildWnd		*m_pTrafficAlertView;
		CMDIChildWnd		*m_pIRListView;
		CMDIChildWnd        *m_pFaxTemplateForm;

		CMDIChildWnd        *m_pTrafficAlertHis;
		CMDIChildWnd        *m_pTechAlarmHis;
		CMDIChildWnd        *m_pIRHis;
		CMDIChildWnd        *m_pEquipStatusHis;
		CMDIChildWnd        *m_pOprCmdHis;
		CMDIChildWnd        *m_pReadingAlarmHis;
		CMDIChildWnd        *m_pHistWorkOrderView;

		// UMH
		CMDIChildWnd        *m_pOPEStatusView;
		CMDIChildWnd        *m_pEaOPEStatusView;
		CMDIChildWnd        *m_pWorkOrderView;
		CMDIChildWnd        *m_p72HourWorkOrderView;
		CMDIChildWnd        *m_pOPEStatusViewKpe;

		CMDIChildWnd        *m_pOPEStatusViewNoRT; //ver 6.37 - No RT Monitoring

		CLogin	*m_pLoginDlg;

		CUDPConSock* m_pUDPConnectedSock;
		CSvrListenSock* m_pSvrListenSock;
		CSvrConnectedSock* m_pConnectedSock;

		CEquipControlAllDlg *pEquipCtrlAllDlg;
		CEquipEditCtrlDlg	*pEquipEditDlg;
		BOOL bFixedSize;
		CBeaconDlg *m_pBeaconDlg[TOTAL_BEACON];
		CMessengerDlg* m_pMessengerDlg;

		HWND gAllHwnd;
		int  eElsType;

		bool bSocketConnected;
		CGlobeVar m_Globe;
		CString			m_PPReplyMsg;						// Leong HC - 14/10

		CView			*m_pActionPlanView[100];

		int				m_NumOfActivePP;					// Leong HC - 14/10
		int				m_MaxActivePP;						// Leong HC - 14/10
		int				m_NumOfActiveJC;					// Leong HC - 18/11

		CArray	<long, long>	m_PPIDByTimer;				// Leong HC - 21/11

		COIVmsLibConfig			m_OIVmsLibConfig;
		COIPictogramCfg			m_OIPictogramCfg;
		COIAvalancheFilterCfg	m_COIAvalancheFilterCfg;
		COITtdThresholdCfg		m_COITtdThresholdCfg;

		CFunctionControl m_FunctionControl;
		CTaggingDlg	*pTaggingDlg;
		CAvalancheDlg *pAvalancheDlg;

		GlideRegionStruct	m_RegionDetails[MAX_REGION];

		int iThreadRetVal;
		bool bFBCorbaReady;

		bool bReceivedPort;
		CString strOTitle;

		bool bCurrentGlide_Status;
		bool bCurrentEmas_Status;
		bool bCurrentEA_Status;
		bool bCurrentUMH_Status;
		bool bCurrentKpe_Status;
		bool bCurrentJeye_Status;
		bool bCurrentST_Status;
//		bool bCurrentMCE_Status;			//WangDa added for MCE version
		bool bCurrentERS_Status; /* ver ERS */
		BOOL bHotKey_PrtScreen;		//*YL*

		CString opeStatusITS;
		VmsTemplateLoader* tmplLoader;
		bool ready2UpdateIrId;

		CGISWaitingPage *pGISWaiting;    //Zhenbiao added for decoupling CCM from GIS

		// Operations
	public:

		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CMainFrame)
	public:
		virtual BOOL PreCreateWindow(CREATESTRUCT& cs);
	protected:
		virtual BOOL OnCreateClient(LPCREATESTRUCT lpcs, CCreateContext* pContext);
		//}}AFX_VIRTUAL

		// Implementation
	public:
		void Set_Link_Send_Status(itransport::Interface_Status interface_status);
		long UpdateELS_ID(long ir_id, long els_id1, long els_id2);
		void AskForRestart();
		bool IsMainFrameVisible();
		bool IsBeaconVisible();
		virtual ~CMainFrame();

#ifdef _DEBUG
		virtual void AssertValid() const;
		virtual void Dump(CDumpContext& dc) const;
#endif

	protected:  // control bar embedded members
		//	CStatusBar  m_wndStatusBar;
		CCCMStatusBar m_wndStatusBar;

		CString m_szServerPaneTooltipText;
		CString m_szEMASPaneTooltipText;
		CString m_szEAPaneTooltipText;
		CString m_szGLIDEPaneTooltipText;
		CString m_szUMHPaneTooltipText;
		CString m_szKPEPaneTooltipText; //2007-09-11 by H.B. KPE Version
		CString m_szSTPaneTooltipText;
//		CString m_szMCEPaneTooltipText;			//WangDa added for MCE version

		CToolBar    m_wndToolBar;

		// Generated message map functions
	protected:

		//{{AFX_MSG(CMainFrame)
		afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
		afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
		afx_msg void OnEventsElsCreateAccident();
		afx_msg void OnEventsElsViewEdit();
		afx_msg void OnEqpCtlCamera();
		afx_msg void OnButtonMap();
		afx_msg void OnEventsElsCreateUnattendedvehicle();
		afx_msg void OnEventsElsCreateVehiclebreakdown();
		afx_msg void OnEventsElsCreateObstacles();
		afx_msg void OnEventsElsCreateSlowtraffic();
		afx_msg void OnEventsElsCreateRoadworks();
		afx_msg void OnEventsElsCreateWeather();
		afx_msg void OnEventsElsCreateRoadblock();
		afx_msg void OnEventsElsCreateMiscellaneous();
		afx_msg void OnEventsElsCreateDiversion();
		afx_msg void OnEventsEquipmentControl();
		afx_msg void OnEventsElsCreateArtAccident();
		afx_msg void OnEventsElsCreateArtVehiclebreakdown();
		afx_msg void OnEventsElsCreateArtUnattendedvehicle();
		afx_msg void OnEventsElsCreateArtRoadworks();
		afx_msg void OnEventsElsCreateArtObstacles();
		afx_msg void OnEventsElsCreateArtSlowtraffic();
		afx_msg void OnEventsElsCreateArtWeather();
		afx_msg void OnEventsElsCreateArtRoadblock();
		afx_msg void OnEventsElsCreateArtMiscellaneous();
		afx_msg void OnEventsElsCreateArtDiversion();
		afx_msg void OnEventsTrafficalert();
		afx_msg void OnHistoryTrafficAlert();
		afx_msg void OnCfgPmcsTag();
		afx_msg void OnCfgPictogram();
		afx_msg void OnHistoryOperatorcommand();
		afx_msg void OnHisTechAlarm();
		afx_msg void OnFileNew();
		afx_msg void OnMoving(UINT fwSide, LPRECT pRect);
		afx_msg void OnSizing(UINT fwSide, LPRECT pRect);
		afx_msg void OnSessionLogout();
		afx_msg void OnEventsTechnicalalarmTechnicalalarm();
		afx_msg void OnEventsTechnicalalarmReadingmeasure();
		afx_msg void OnEventsActionplanPredefinedplan();
		afx_msg void OnEventsActionplanImplement();
		afx_msg void OnConfigurationAvalanche();
		afx_msg void OnConfigurationTtdthreshold();
		afx_msg void OnConfigrationModeManual();
		afx_msg void OnUpdateConfigrationModeManual(CCmdUI* pCmdUI);
		afx_msg void OnConfigrationModeAutomatic();
		afx_msg void OnUpdateConfigrationModeAutomatic(CCmdUI* pCmdUI);
		afx_msg void OnConfigrationModeFallback();
		afx_msg void OnUpdateConfigrationModeFallback(CCmdUI* pCmdUI);
		afx_msg void OnEventsJunctionCtrl();
		afx_msg void OnCfgFaxeventinfo();
		afx_msg void OnCfgFaxrecipientsAddrbk();
		afx_msg void OnCfgIRLabel();
		afx_msg void OnConfigurationVmsdefaultmessage();
		afx_msg void OnCfgUserProfile();
		afx_msg void OnEventsNewfax();
		afx_msg void OnReloadpropertyfile();
		afx_msg void OnSize(UINT nType, int cx, int cy);
		afx_msg void OnTimer(UINT nIDEvent);
		afx_msg void OnCfgChangeUserPwd();
		afx_msg void OnEventsNewMessage();
		afx_msg void OnCfgVmsLibConfig();
		afx_msg void OnCfgVmsLibExport();
		afx_msg void OnCfgVmsLibImport();
		afx_msg void OnUpdateConfigurationTtdthreshold(CCmdUI* pCmdUI);
		afx_msg void OnForceLogout();
		afx_msg void OnUpdateCfgUserProfiel(CCmdUI* pCmdUI);
		afx_msg void OnUpdateCfgPictogram(CCmdUI* pCmdUI);
		afx_msg void OnUpdateConfigurationAvalanche(CCmdUI* pCmdUI);
		afx_msg void OnUpdateConfigurationVmsdefaultmessage(CCmdUI* pCmdUI);
		afx_msg void OnUpdateCfgPmcsTag(CCmdUI* pCmdUI);
		afx_msg void OnUpdateCfgVmsLibConfig(CCmdUI* pCmdUI);
		afx_msg void OnUpdateCfgVmsLibExport(CCmdUI* pCmdUI);
		afx_msg void OnUpdateCfgVmsLibImport(CCmdUI* pCmdUI);
		afx_msg void OnUpdateConfigurationIrlabel(CCmdUI* pCmdUI);
		afx_msg void OnUpdateCfgFaxeventinfo(CCmdUI* pCmdUI);
		afx_msg void OnUpdateCfgFaxrecipientsAddrbk(CCmdUI* pCmdUI);
		afx_msg void OnUpdateCfgFaxserverproperties(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsActionplanPredefinedplan(CCmdUI* pCmdUI);
		afx_msg void OnUpdateHisTechAlarm(CCmdUI* pCmdUI);
		afx_msg void OnUpdateHistoryOperatorcommand(CCmdUI* pCmdUI);
		afx_msg void OnUpdateHistoryTrafficalert(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsTrafficalert(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsTechnicalalarmTechnicalalarm(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsTechnicalalarmReadingmeasure(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsTechnicalalarm48h(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsNewfax(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsJunctionctrl(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsEquipmentcontrol(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsViewedit(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateWeather(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateVehiclebreakdown(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateUnattendedvehicle(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateSlowtraffic(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateRoadworks(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateRoadblock(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateObstacles(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateMiscellaneous(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateDiversion(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateArtWeather(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateArtVehiclebreakdown(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateArtUnattendedvehicle(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateArtSlowtraffic(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateArtRoadworks(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateArtRoadblock(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateArtObstacles(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateArtMiscellaneous(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateArtDiversion(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateArtAccident(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsElsCreateAccident(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsActionplanImplement(CCmdUI* pCmdUI);
		afx_msg void OnUpdateForceLogout(CCmdUI* pCmdUI);
		afx_msg void OnUpdateReloadpropertyfile(CCmdUI* pCmdUI);
		afx_msg void OnModeSwitching();
		afx_msg void OnUpdateModeSwitching(CCmdUI* pCmdUI);
		afx_msg void OnUpdateHistoryIr(CCmdUI* pCmdUI);
		afx_msg void OnHistoryIr();
		afx_msg void OnUpdateCfgChangeUserPwd(CCmdUI* pCmdUI);
		afx_msg void OnPcmAuto();
		afx_msg void OnUpdatePcmAuto(CCmdUI* pCmdUI);
		afx_msg void OnPcmManual();
		afx_msg void OnUpdatePcmManual(CCmdUI* pCmdUI);
		afx_msg void OnLaunchGis();
		afx_msg void OnUpdateLaunchGis(CCmdUI* pCmdUI);
		afx_msg void OnTbNe();
		afx_msg void OnUpdateTbNe(CCmdUI* pCmdUI);
		afx_msg void OnTbNw();
		afx_msg void OnUpdateTbNw(CCmdUI* pCmdUI);
		afx_msg void OnTbSe();
		afx_msg void OnUpdateTbSe(CCmdUI* pCmdUI);
		afx_msg void OnTbSw();
		afx_msg void OnUpdateTbSw(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEventsNewmessage(CCmdUI* pCmdUI);
		afx_msg void OnTbAll();
		afx_msg void OnStartAid();
		afx_msg void OnUpdateStartAid(CCmdUI* pCmdUI);
		afx_msg void OnHistoryEquipmentStatus();
		afx_msg void OnUpdateHistoryEquipmentStatus(CCmdUI* pCmdUI);
		afx_msg void OnStartArtAid();
		afx_msg void OnUpdateStartArtAid(CCmdUI* pCmdUI);
		afx_msg void OnHisReadAlarm();
		afx_msg void OnFilePrint();
		afx_msg void OnPrintActiveWindow();
		afx_msg void OnEventsElsSearch();
		afx_msg void OnCfgUnblockUser();
		afx_msg void OnUpdateCfgUnblockUser(CCmdUI* pCmdUI);
		afx_msg void OnCfgIwPwdPolicy();
		afx_msg void OnUpdateCfgIwPwdPolicy(CCmdUI* pCmdUI);
		afx_msg void OnMenuItemPrtWindow();
		afx_msg void OnOpeStatusView();
		afx_msg void OnOpeStatusViewKpe();
		afx_msg void OnUpdateOpeStatusView(CCmdUI* pCmdUI);
		afx_msg void OnUpdateOpeStatusViewKpe(CCmdUI* pCmdUI);
		afx_msg void OnWorkorder();
		afx_msg void OnUpdateWorkorder(CCmdUI* pCmdUI);
		afx_msg void On72hourworkorder();
		afx_msg void OnUpdate72hourworkorder(CCmdUI* pCmdUI);
		afx_msg void OnHistWorkOrder();
		afx_msg void OnUpdateHistWorkOrder(CCmdUI* pCmdUI);
		afx_msg void OnCreateUmhEmasAlarm();
		afx_msg void OnUpdateCreateUmhEmasAlarm(CCmdUI* pCmdUI);
		afx_msg void OnCreateUmhGlideAlarm();
		afx_msg void OnUpdateCreateUmhGlideAlarm(CCmdUI* pCmdUI);
		afx_msg void OnPrintIr();
		afx_msg void OnPrintIrPreview();
		afx_msg void OnLaunchSimulation();
		afx_msg void OnUpdateLaunchSimulation(CCmdUI* pCmdUI);
		afx_msg void OnCfgIwRestart();
		afx_msg void OnCreateUmhJeyeAlarm();
		afx_msg void OnUpdateCreateUmhJeyeAlarm(CCmdUI* pCmdUI);
		afx_msg void OnCreateUmhFctAlarm();
		afx_msg void OnUpdateCreateUmhFctAlarm(CCmdUI* pCmdUI);
		afx_msg void OnCfgSendTsLinkStatus();
		afx_msg void OnUpdateCfgSendTsLinkStatus(CCmdUI* pCmdUI);
		afx_msg void OnCfgSendJeyeLinkStatus();
		afx_msg void OnUpdateCfgSendJeyeLinkStatus(CCmdUI* pCmdUI);
		afx_msg void OnCfgSendFctLinkStatus();
		afx_msg void OnUpdateCfgSendFctLinkStatus(CCmdUI* pCmdUI);
		afx_msg void OnUpdateServerStatusPane(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEMASStatusPane(CCmdUI* pCmdUI);
		afx_msg void OnUpdateEAStatusPane(CCmdUI* pCmdUI);
		afx_msg void OnUpdateGLIDEStatusPane(CCmdUI* pCmdUI);
		afx_msg void OnUpdateUMHStatusPane(CCmdUI* pCmdUI);
		afx_msg void OnUpdateKPEStatusPane(CCmdUI* pCmdUI); //2007-09-11 by H.B. KPE version
		afx_msg void OnUpdateSTStatusPane(CCmdUI* pCmdUI);
//		afx_msg void OnUpdateMCEStatusPane(CCmdUI* pCmdUI);			//WangDa added for MCE version
		afx_msg void OnUpdateCfgPictogramSTSVMS(CCmdUI* pCmdUI);
		afx_msg void OnCfgPictogramSTSVMS();
		afx_msg void OnUpdateCfgPictogramSTBVMS(CCmdUI* pCmdUI);
		afx_msg void OnCfgPictogramSTBVMS();
		afx_msg void OnUpdateCfgPictogramSTEVMS(CCmdUI* pCmdUI);  //WangDa WVT version
		afx_msg void OnCfgPictogramSTEVMS();
//		afx_msg void OnUpdateCfgPictogramSTTSD(CCmdUI* pCmdUI);  //WangDa WVT version
//		afx_msg void OnCfgPictogramSTTSD();
		afx_msg void OnTbFCT();
		afx_msg void OnUpdateTbFCT(CCmdUI* pCmdUI);
		afx_msg void OnClearFirePlanMsg();
		afx_msg void OnUpdateClearFirePlanMsg(CCmdUI* pCmdUI);
		afx_msg void OnOpeStatusViewNoRT();
		afx_msg void OnUpdateOpeStatusViewNoRT(CCmdUI* pCmdUI);
		afx_msg void OnCfgPictogramEa();
		afx_msg void OnRestartVisinotify();							//WangDa added for Visinotify Restart in IW
		afx_msg void OnUpdateRestartVisinotify(CCmdUI* pCmdUI);		//WangDa added for Visinotify Restart in IW
	afx_msg void OnEaOpeStatus();
	afx_msg void OnEaNoRtStatus();
	afx_msg void OnCreateUmhEaAlarm();
	afx_msg void OnUpdateCreateUmhEaAlarm(CCmdUI* pCmdUI);
	afx_msg void OnEventsTelnet();
	afx_msg void OnEventsFbServer();
	afx_msg void OnCreateUmhItptAlarm();
	afx_msg void OnUpdateCreateUmhItptAlarm(CCmdUI* pCmdUI);
	afx_msg void OnOpenMessenger();
	afx_msg void OnUpdateOpenMessenger(CCmdUI* pCmdUI);
	afx_msg void OnMessageLog();
	afx_msg void OnUpdateMessageLog(CCmdUI* pCmdUI);
	afx_msg void OnCreateUmhWvtAlarm();
	afx_msg void OnCreateUmhSgtAlarm();							//Zhenbiao added for SGT version
	afx_msg void OnUpdateCreateUmhWvtAlarm(CCmdUI* pCmdUI);		//Zhenbiao added for SGT version
	afx_msg void OnUpdateCreateUmhSgtAlarm(CCmdUI* pCmdUI);
	afx_msg void OnCfgPictogramEe();
	afx_msg void OnUpdateCfgPictogramEe(CCmdUI* pCmdUI);
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()

			// private functions
	private:
			long GetCurrentAIDStatus(bool GetCurrentAIDStatus);

			bool VerifyOperatorValid();
			void CtrlTunnelBoxFromToolbar(CString sEqtID,bool bCurStatus);
			void CtrlFCTBoxFromToolbar(CString sEqtID,bool bCurStatus);
			bool StartupFallbackService();
			bool StartupFallbackEmas2();
			bool StartupFallbackService(CString ip, CString userName, CString password);
			void ShowReadyMsg();
			void KillFallbackService();
			bool ClearActiveWindows();

			BOOL FallbackUDPListen();
			bool FallbackInitialize();
			bool PlatformInitialize();

			bool IsActionPlanWindowOpen();
			bool IsAnyIRWindowOpen();

			void FIRE_Status_Change(itransport::FireProcessStruct fire_progress);

			// private variables
	private:

			//11/09/2005 by yxb : System Status now use an sequence array
			void UMH_Status_Change(itransport::Interface_Status_Seq umh_val);
			void GLIDE_Status_Change(itransport::Interface_Status_Seq glide_val);
			void EMAS_Status_Change(itransport::Interface_Status_Seq emas_val);
			void EA_Status_Change(itransport::Interface_Status_Seq ea_val);
			////////////////////////////////////////////////////////

			//KPE status 01/10/2005
			void KPE_Status_Change(itransport::Interface_Status_Seq kpe_val);
			//Jeye3 status 01/12/2005
			void JEYE_Status_Change(itransport::Interface_Status_Seq jeye_val);

			void ST_Status_Change(itransport::Interface_Status_Seq st_val);

			/* ver ERS */
			void ERS_Status_Change(itransport::Interface_Status_Seq ers_val);

			//	void PingGis();
			static UINT RetrieveEventThread(LPVOID pParam);
			static void RetrieveEvent(CString min);
			static CString OkToCheckEventNumber();
			void GetSystemStatus();
			CIWErrorLog log;
			void RetrieveOPEAlarm();
			void RetrieveOPEAlarmKPE();
			bool bIFMMenu;
			bool bAAIDMenu;
			bool bEAIDMenu;
			void SetAIDMenu(bool bStatus);
			void IntepreteAID(long nAID, bool &bStatus);
			bool bAPStatus;

			// Histrical Reading Alarm
			//	CHisReadingAlarm *pHisReadingAlarmDlg;
			CWinThread * m_ReceiveUDPThread;

			bool bCurrentFirePlan_Status;
			CT3InfoDlg * pT3InfoDialog;
			BOOL bTunnelBox[5];

			bool bCurrentAIDStatus;
			bool bCurArtAIDStatus;

			BOOL bStrategyStatus;
			CString System_Msg;

			bool bIFMOnOff;

			CFaxEventInfoDlg		m_FaxEventInfo;
			CFaxRecipientAddrBkDlg	m_AddressBk;

			struct UpdateIrId
			{
				long ir_id;
				long els_id1;
				long els_id2;
			};
			std::queue<UpdateIrId> m_updateIrIdQueue;
			long UpdateELS_ID(std::queue<UpdateIrId>& iridQueue);
			long UpdateELS_ID(UpdateIrId& iridStruct);

			typedef std::queue<bool> STATUS_QUE;
			STATUS_QUE m_qEMAS_Status_Que;
			STATUS_QUE m_qEA_Status_Que;
			STATUS_QUE m_qGLIDE_Status_Que;
			STATUS_QUE m_qUMH_Status_Que;
			STATUS_QUE m_qKPE_Status_Que;

			STATUS_QUE m_qST_Status_Que;
			STATUS_QUE m_qERS_Status_Que; /* ver ERS */

			void Get_Link_Send_Status();
			void Config_Link_Send_Status(Link_Send_Status link_status);
			void Config_Link_Send_Status_FCT(bool fct_link_status);
			void Config_Link_Send_Status_TS(bool ts_link_status);
			void Config_Link_Send_Status_JEYE(bool jeye_link_status);

			void DeleteClosedAlerts();
			void DeleteClosedTechAlarms();
			void DeleteClosedReadingAlarms();

};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_MAINFRM_H__4E1196DF_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
