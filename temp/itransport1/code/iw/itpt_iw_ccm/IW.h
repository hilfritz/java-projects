// IW.h : main header file for the IW application
//

#if !defined(AFX_IW_H__4E1196DB_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
#define AFX_IW_H__4E1196DB_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"       // main symbols
#include "CorbaIW.h"
#include <HtmlHelp.h>

#include "OIVmsDefaultCfg.h"
#include "OIUserProfileCfg.h"
#include "LocDbHandler.h"
#include "OIDataBackup.h"
#include "OIPtzCameraLock.h"
#include "OIExtPartner.h"
#include "ActionPlanOIInterface.h"

#include "MappingBuffer.h"

#include "IWErrorLog.h"	// Added by ClassView
#include "UseUntypedPull.h"

#define NEW_FAX_SMS
/////////////////////////////////////////////////////////////////////////////
// CIWApp:
// See IW.cpp for the implementation of this class
//
enum WORKING_MODE 
{
	PLATFORM_MODE,
	FALLBACK_MODE
};

enum WORKING_TYPE
{	
	FALLBACK_EMAS,
	FALLBACK_GLIDE
};

const int FRAME_DEFAULT_X = 1280 ;
//const int FRAME_DEFAULT_Y = 990 ;
const int FRAME_DEFAULT_Y = 1024 ;


class CConfigFile;
class CIRHandling;
class VmsHandling;
class MiscHandling;
class CTechnicalAlarmHandling;
class CReadingAlarmHandling;
class CGlideHandling;
class CUMHandling;
class CITSEquipCtrl;
class CIWApp : public CWinApp
{
	public:
		HANDLE  m_mutexCCM;
		bool m_mutexCheck;
		bool startFBinIW;
		CString namingServerPort;


		void LaunchIWCorba();
		CIWApp();
		void LaunchElsAllView(INT iElsType);
		void LaunchView(CString sViewName);

		BOOL InitMainFrame(CMDIFrameWnd* pMainFrame);


		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CIWApp)
	public:
		virtual BOOL InitInstance();
		virtual int ExitInstance();
		//}}AFX_VIRTUAL

		// Load Configure file
		CConfigFile* m_pConfigFile;
		unsigned int nCurrentWorkMode;
		unsigned int nCurrentWorkType;
		BOOL  bStartService;
		CString sIP;
		CString sPort;
		CString logLevel;
		CString sTestMode;
		CString sLaunchGIS;
		CString wKStnId;
		//	int iClrTimeInterval;	//*YL*
		BOOL bPrintingDialog;	//*YL*

		long m_TimeInterval;
		long m_TimeRestart;

		CString m_Event_Transfer_Model; // Push or Pull
		CString m_sLineLightingDimmingLevel_Day;
		CString m_sLineLightingDimmingLevel_Night;


		int nGisPort;
		int nUDPPort;
		COleTemplateServer m_server;
		// Server object for document creation
		//{{AFX_MSG(CIWApp)
		afx_msg void OnAppAbout();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()

	public:
			time_t m_tAppStartTime;
			CString m_sIWPath; 

			UseUntypedPull *pull;
			bool GetLoginStatus() const;
			void SetLoginStatus(bool bFlag);
			bool GetSendMsgToGIS() const;
			int GetOPEAlarmInterval();
			int GetMaximumTechAlarmSel();
			CString GetCurrentIWPath();
			CORBA::ORB_var orb;
			void StartCorbaService();
			CString pFBInterface2Dir;
			CString sProfileDesc;
			CString sUserProfile;
			CString sUserID;
			int nZoneNo;
			short training_flag;
			int nCorbaRetryTimeInterval;
			bool bLogin;

			std::vector<CString> vRoadsForShoulder;

			HANDLE hFBEmasInf;
			HANDLE hFBEmasInf2;
			HANDLE hFBNameSever;
			HANDLE hFBOIE;
			HANDLE hFBGlideInf;

			HANDLE hFBSTInf;

			HANDLE hFBMonitoring;

			HANDLE hJobEMASIntf;
			HANDLE hJobEMASIntf2;
			HANDLE hJobNameServer;
			HANDLE hJobOIE;
			HANDLE hJobGLIDEIntf;
			HANDLE hJobSTIntf;

			HANDLE hJobMonitoring;

			HANDLE hGlideInf;
			PROCESS_INFORMATION FBNameServerpiProcInfo; 
			PROCESS_INFORMATION FBEMASIntfpiProcInfo; 
			PROCESS_INFORMATION FBEMASIntf2piProcInfo; 
			PROCESS_INFORMATION FBOIEpiProcInfo; 
			PROCESS_INFORMATION FBGLIDEIntfpiProcInfo; 
			PROCESS_INFORMATION FBSTIntfpiProcInfo; 

			PROCESS_INFORMATION FBMonitoringfpiProcInfo; 

			static UINT LaunchFBNameServer(LPVOID pParam);
			static UINT LaunchFBOIE(LPVOID pParam);
			static UINT LaunchFBGLIDEInf(LPVOID pParam);
			static UINT LaunchFBEMASInf2(LPVOID pParam);
			static UINT LaunchFBEMASInf(LPVOID pParam);
			static UINT LaunchFBSTInf(LPVOID pParam);

			static UINT LaunchFBMonitoring(LPVOID pParam);

			bool LoadPlatformConfig();
			bool LoadFallbackConfig();
			void LoadLabelData();
			void LoadVMSFullStatus();
			void LoadRoadsForShoulder();
			void LoadSTColorVMSFullStatus();
			CString GetCurrentIWName();
			BOOL LaunchGIS();
			bool ModeSwitchSelection();
			void GetMiddleClassPointer();

			CCorbaIW *pCorbaIW;
			CIRHandling *pIRHandling;
			VmsHandling *pVmsHandling;
			CITSEquipCtrl *pITSEquipCtrl;

			CTechnicalAlarmHandling *pTechAlarmHandling;
			CReadingAlarmHandling   *pReadingAlarmHandling;
			CGlideHandling          *pGlideHandling;
			MiscHandling            *pMiscHandling;

			CUMHandling             *pUMHandling;

			COIVmsDefaultCfg m_OIVmsDefaultCfg;
			COIUserProfileCfg m_OIUserProfileCfg;
			CLocDbHandler m_LocDbHandler;
			void InitLocDbData();

			CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> aUserList;				
			CArray <CGlobeVar::ST_IWFuncConfig, CGlobeVar::ST_IWFuncConfig> aFunctionList;			
			CArray <CGlobeVar::ST_IWUserProfileConfig, CGlobeVar::ST_IWUserProfileConfig> aProfileList;

			CArray<PPCommandStruct, PPCommandStruct>	m_PPCmdDetail;

			void WriteInstanceConfig(int nInstance);
			int  ReadInstanceConfig();

			int GetClearAlertInterval();
			int GetClearTechAlarmInterval();
			int GetClearReadingAlarmInterval();
			int GetApplyInterval();
			CIWApp          *pApp;				//WangDa added for WVT version

	private:
			void InitPictogram(CString its, CString eqtType);
			void InitIRSpeedPictogram();
			void InitIRSpeedBand();
			bool bSendMsgToGIS;
			void SetSendMsgToGIS(bool bFlag);
			void KillGIS();
			CIWErrorLog log;
			void CompactAccessDB();
			void WritePrevModeConfig(int nMode);
			int ReadPrevModeConfig();
			CString pOIE_EMAS_Path_Prev;
			int nPreMode;
			CString pGISLayer;
			CString pGISAppName;
			void LoadBackgroundBMP();
			CString pNameServerPath;// = "C:/I-Transport/fbnameserver.bat";
			CString pOIE_EMAS_Path;// = "C:/I-Transport/OIEngine/fboiengine.bat";
			CString pFBEMASInf_Path;
			CString pFBEMASInf2_Path;
			CString pFBGLIDEInf_Path;
			CString pFBSTInf_Path;

			CString pFBMonitoring_Path;

			int iMaximumTechAlarm;
			int iOPEAlarmInterval;

			int iClearTechAlarmInterval; 
			int iClearAlertInterval; 
			int iClearReadingAlarmInterval;
			int iApplyInterval;
			GdiplusStartupInput gdiplusStartupInput;
			ULONG_PTR gdiplusToken;	
};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IW_H__4E1196DB_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
