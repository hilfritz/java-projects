/*********************************************************************************************
  * Software Name:              IW Command and Control Module
  * Software Version:           7.0.2
  * Software Description:  		This module allows LTA operator to monitor and control Singapore
  * 							traffic
  * Software Author:           	Chen Yinghe (STE)
  * 							Yang xiaobo (STE)
  * 							Zhou Liang (STE)
  * 							Leong HC (STE)
  * 							Dinh Khac Thanh (Steria Asia)
  *								Wang Da	(Steria Asia)
  * Software Creation:         	September, 2003
  * Software History:      
            Date            Developer 			Information
        10/01/2004          Yinghe          	Distinguish between zone base and non-zone 
												based operator
        10/01/2004          Yang xiaobo    	 
		06/01/2011 			Dinh Khac Thanh 	New fallback implementation complete
		06/10/2011 			Dinh Khac Thanh 	Add UMH i-tranpsort equipment
		06/27/2011 			Dinh Khac Thanh 	Add IW Messaging function
		01/09/2011			WangDa				Add functions for WVT version
  *********************************************************************************************/

#include "stdafx.h"
#include "IW.h"
#include <afxcview.h>
#include <Tlhelp32.h>
#include "MainFrm.h"
#include "ChildFrm.h"
#include "IpFrame.h"
#include "IWDoc.h"
#include "IWView.h"
#include <gdiplus.h>
#include "ElsAllView.h"
#include "TrafficAlertView.h"
#include "TechAlarmView.h"
#include "ReadingView.h"
#include "FaxTemplateForm.h"
#include "FaxTemplateDoc.h"
#include "ModeSwitchDialog.h"
#include "IRHis.h"				
#include "EquipmentStatusHis.h"	
#include "OprCmdHis.h"			
#include "ReadingAlarmHis.h"	
#include "ElsChildFrame.h"

// UMH
#include "EMASOPEStatuView.h"
#include "EAOPEStatuView.h"
#include "WorkOrderView.h"
#include "72HourWorkOrderView.h"
#include "HistWorkOrderView.h"

#include "KPEOPEStatuView.h"
#include "NoRTStatusView.h" //ver 6.37 - No RT Monitoring

#include "UseUntypedPull.h"
#include "SvrConnectedSock.h"

#include "FixedChildFrm.h"
#include "VmsHandling.h"
#include "TechnicalAlarmHandling.h"
#include "ReadingAlarmHandling.h"
#include "GlideHandling.h"
#include "MiscHandling.h"

#include "CongestionEndPtDlg.h"
#include "EquipmentControlUtil.h"

#ifdef _TESTING
#pragma comment(lib, "cppunit.lib")
#pragma comment(lib, "testrunner.lib")
#include <cppunit/ui/mfc/TestRunner.h>
#include <cppunit/extensions/TestFactoryRegistry.h>
#endif

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#import "C:\PROGRAM FILES (x86)\COMMON FILES\System\ado\Msado26.tlb" no_namespace rename ("EOF","adoEOF")
#import "C:\PROGRAM FILES (x86)\COMMON FILES\System\ado\MSJRO.DLL"

BOOL afxTraceEnabled = TRUE;


//Fallback parameter
BEGIN_MESSAGE_MAP(CIWApp, CWinApp)

	//{{AFX_MSG_MAP(CIWApp)
ON_COMMAND(ID_APP_ABOUT, OnAppAbout)
	//}}AFX_MSG_MAP
	// Standard file based document commands
	ON_COMMAND(ID_FILE_NEW, CWinApp::OnFileNew)
ON_COMMAND(ID_FILE_OPEN, CWinApp::OnFileOpen)
	// Standard print setup command
	ON_COMMAND(ID_FILE_PRINT_SETUP, CWinApp::OnFilePrintSetup)
END_MESSAGE_MAP()

	HBITMAP hBmp;

	// old wnd proc
	WNDPROC pfnOldWndProc;

	// new one

LRESULT CALLBACK pfnNewWndProc(HWND hwnd, UINT uMsg, WPARAM wParam,LPARAM lParam)
{
	HDC hdc = (HDC)wParam;
	//	HDC hdc;
	HDC hcompdc;
	RECT rect;

	switch (uMsg)	{
		case WM_SIZE :
			SendMessage(hwnd, WM_ERASEBKGND, (WPARAM)GetDC(hwnd), 0);

			return 1;
		case WM_ERASEBKGND :
			//		CallWindowProc(pfnOldWndProc, hwnd, uMsg, wParam, lParam);
			//		hdc = GetWindowDC( hwnd );
			hcompdc = CreateCompatibleDC(hdc);
			SelectObject(hcompdc, hBmp);
			GetClientRect(hwnd, &rect);

			// bitmap dimensions are static for better performance (I assume
			// background image is statically loaded)
			StretchBlt(hdc, rect.left, rect.top, rect.right, rect.bottom,
						hcompdc, 0, 0, 800, 600, SRCCOPY);

			DeleteDC(hcompdc);
			return 1;
		default :
			return CallWindowProc(pfnOldWndProc, hwnd, uMsg, wParam, lParam);
	}
}

/////////////////////////////////////////////////////////////////////////////
// CIWApp construction

CIWApp::CIWApp()
{
	m_sIWPath = GetCurrentIWPath();  // yxb 20/08/2005
	m_mutexCheck= true;

	pull = NULL;
	hFBEmasInf = NULL;
	hFBEmasInf2 = NULL;
	hFBNameSever = NULL;
	hFBOIE = NULL;
	hFBGlideInf = NULL;
	hFBMonitoring = NULL;

	hJobNameServer = NULL;
	hJobOIE = NULL;
	hJobEMASIntf = NULL;
	hJobEMASIntf2 = NULL;
	hJobGLIDEIntf = NULL;

	hJobSTIntf = NULL;

	hJobMonitoring = NULL;
	orb = NULL;

	nCorbaRetryTimeInterval = 0;

	bLogin = false; // initally not login.
	SetSendMsgToGIS(true);

	m_pConfigFile = new CConfigFile();
	m_sIWPath = GetCurrentIWPath();
	pApp = (CIWApp *) AfxGetApp();         //WangDa added for WVT version
}

/////////////////////////////////////////////////////////////////////////////
// The one and only CIWApp object
CIWApp theApp;

// This identifier was generated to be statistically unique for your app.
// You may change it if you prefer to choose a specific identifier.

// {4E1196D8-01D5-11D7-8CE2-00B0D0A11347}
static const CLSID clsid =
{ 0x4e1196d8, 0x1d5, 0x11d7, { 0x8c, 0xe2, 0x0, 0xb0, 0xd0, 0xa1, 0x13, 0x47 } };

/////////////////////////////////////////////////////////////////////////////
// CIWApp initialization

BOOL CIWApp::InitInstance()
{
#ifndef _TESTING
	//CString strText;

	// Change the registry key under which our settings are stored.
	// TODO: You should modify this string to be something appropriate
	// such as the name of your company or organization.
	//SetRegistryKey(_T("Local AppWizard-Generated Applications"));

	//	SetRegistryKey("ST Electronics (Info-Comm Systems) Pte Ltd");

	LoadStdProfileSettings();  // Load standard INI file options (including MRU)

	//    strText = GetProfileString(s_profileHeading,s_profileInstance);

	//// ------------------ 01/03/2006
	int nInstance(-1);
	nInstance = ReadInstanceConfig();

	if (nInstance == 1)
	{
		if (m_mutexCheck)
		{
			// only one Instance of IW is available// yxb 20/08/2005
			m_mutexCCM = CreateMutex(NULL, FALSE, "IWCCM");
			if (m_mutexCCM == NULL)
			{
				// Failure
				AfxMessageBox("Initialize failed!");
				CloseHandle(m_mutexCCM);
				return FALSE;
			}
			else if (GetLastError() == ERROR_ALREADY_EXISTS)
			{
				//AfxMessageBox("The program already exist!");
				CloseHandle(m_mutexCCM);
				return FALSE;
			}
		}
	}
	///////////////////////////////////////
	// Initialize GDI+.
	GdiplusStartup(&gdiplusToken, &gdiplusStartupInput, NULL);

	//	 WriteProfileString(s_profileHeading,s_profileInstance, "Yes");
	WriteInstanceConfig(1);

	/* Pop out the dialog box, to let the operator to choose Mode, Type */
	// Run a script to kill the GIS, if it still in the memory

	GetCurrentIWName();
	CIWErrorLog::InitlizeCCMCriticalSection();
	CElsAllView::InitlizeCCMCriticalSection();

	m_tAppStartTime = CTime::GetCurrentTime().GetTime();   // get the app start time . yxb  18/07/2005
	log.InsertLog(_T("<<<<=====================IW CCM"),_T("instance"), _T("started=====================>>>>"));

	KillGIS();

	CompactAccessDB();

	//Start the mode switch dialog
	if (ModeSwitchSelection() == false) /*either Platform mode or Fallback mode */
	{
		return FALSE; /* if operator choose to cancel, then exit the whole program */
	}

	//VmsViewerCtrl vmsCtrl;

	{	// BLOCK: doc template registration 1
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_ACTIONPLAN_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CFixedChildFrame),		// fixed frame class
				RUNTIME_CLASS(CActionPlanView));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	{	// BLOCK: doc template registration 2
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_ELSLISTVIEW_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CElsListView));		// view class
		AddDocTemplate(pNewDocTemplate);
	}

	{	// BLOCK: doc template registration 3
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_READINGVIEW_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CReadingView));		// view class
		AddDocTemplate(pNewDocTemplate);
	}

	/*	{	// BLOCK: doc template registration
	// Register the document template.  Document templates serve
	// as the connection between documents, frame windows and views.
	// Attach this form to another document or frame window by changing
	// the document or frame class in the constructor below.
	CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
	IDR_FAULTLISTVIEW_TMPL,
	RUNTIME_CLASS(CIWDoc),		// document class
	RUNTIME_CLASS(CChildFrame),		// frame class
	RUNTIME_CLASS(CFaultListView));		// view class
	AddDocTemplate(pNewDocTemplate);
	}
	*/

	{	// BLOCK: doc template registration 4
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_TECHALARMVIEW_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CTechAlarmView));		// view class
		AddDocTemplate(pNewDocTemplate);
	}

	{	// BLOCK: doc template registration 5
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_TRAFFICALERTVIEW_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CTrafficAlertView));		// view class
		AddDocTemplate(pNewDocTemplate);
	}

	{	// BLOCK: doc template registration 6
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.

		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_ELSALLVIEW_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CElsChildFrame),		// ELS frame class
				RUNTIME_CLASS(CElsAllView));		// view class
		AddDocTemplate(pNewDocTemplate);
	}

	// Traffic Alert History
	{	// BLOCK: doc template registration  7
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_TRAFFICALERTHIS_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CTrafficAlertHis));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	// Tech Alarm History
	{	// BLOCK: doc template registration 8
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_TECHALARMHIS_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CTechAlarmHis));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	//*YL*----------------------------------------------------------------------
	// IR History View
	{	// BLOCK: doc template registration 9
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_IR_HIS_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CIRHis));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	// Equipment Status History View
	{	// BLOCK: doc template registration 10
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_EQUIPMENTSTATUSHIS_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CEquipmentStatusHis));		// view class
		AddDocTemplate(pNewDocTemplate);
	}

	{	// BLOCK: doc template registration 11
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_OPRCMDHIS_TMPL,
				RUNTIME_CLASS(CIWDoc),					// document class
				RUNTIME_CLASS(CChildFrame),				// frame class
				RUNTIME_CLASS(COprCmdHis));				// view class
		AddDocTemplate(pNewDocTemplate);
	}

	{	// BLOCK: doc template registration 12
		// Register the document template.  Document templates serve
		// as the connection between documents, frame windows and views.
		// Attach this form to another document or frame window by changing
		// the document or frame class in the constructor below.
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_READINGALARMHIS_TMPL,
				RUNTIME_CLASS(CIWDoc),					// document class
				RUNTIME_CLASS(CChildFrame),				// frame class
				RUNTIME_CLASS(CReadingAlarmHis));		// view class
		AddDocTemplate(pNewDocTemplate);
	}

	/* 01/04/2006   Yang xiaobo mark duo to double view.
	// IR List View
	{
	CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
	IDR_IRLIST_TMPL,
	RUNTIME_CLASS(CIWDoc),		// document class
	RUNTIME_CLASS(CChildFrame),		// frame class
	RUNTIME_CLASS(CElsListView));// view class
	AddDocTemplate(pNewDocTemplate);
	}
	*/
	// Fax Template View                 13
	{
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_FAXTEMPLATE_TMPL,
				RUNTIME_CLASS(CFaxTemplateDoc),		// document class
				RUNTIME_CLASS(CFixedChildFrame),		// Fixed frame class
				RUNTIME_CLASS(CFaxTemplateForm));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	// EMAS Equipment Ope status View      14
	{
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_OPESTATUS_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CEMASOPEStatuView));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	// EA Equipment Ope status View
	{
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_OPESTATUS_EA_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CEAOPEStatuView));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	// KPE Equipment Ope status View 01/10/2005   15
	{
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_OPESTATUS_KPE_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CKPEOPEStatuView));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	// Work Order View                  16
	{
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_WORKORDER_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CWorkOrderView));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	// 72 Work Order View         17
	{
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_72HOURWORKORDERVIEW_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(C72HourWorkOrderView));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	// History Work Order View        18
	{
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_HISTWORKORDERVIEW_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CHistWorkOrderView));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	// No RT View      19 ver 6.37
	{
		CMultiDocTemplate* pNewDocTemplate = new CMultiDocTemplate(
				IDR_OPESTATUS_NORT_TMPL,
				RUNTIME_CLASS(CIWDoc),		// document class
				RUNTIME_CLASS(CChildFrame),		// frame class
				RUNTIME_CLASS(CNoRTStatusView));// view class
		AddDocTemplate(pNewDocTemplate);
	}

	//Initialize socket
	if (!AfxSocketInit())
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = IDP_SOCKETS_INIT_FAILED;
		Dlg.DoModal();
		return FALSE;
	}

	// Initialize OLE libraries
	if (!AfxOleInit())
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = IDP_OLE_INIT_FAILED;
		Dlg.DoModal();

		return FALSE;
	}

	AfxEnableControlContainer();

	// Standard initialization
	// If you are not using these features and wish to reduce the size
	//  of your final executable, you should remove from the following
	//  the specific initialization routines you do not need.

#ifdef _AFXDLL
	Enable3dControls();			// Call this when using MFC in a shared DLL
#else
	Enable3dControlsStatic();	// Call this when linking to MFC statically
#endif

	// Register the application's document templates.  Document templates
	//  serve as the connection between documents, frame windows and views.

	CMultiDocTemplate* pDocTemplate;

	pDocTemplate = new CMultiDocTemplate(
			IDR_IWTYPE,
			RUNTIME_CLASS(CIWDoc),
			RUNTIME_CLASS(CChildFrame), // custom MDI child frame
			RUNTIME_CLASS(CIWView)
			);

	pDocTemplate->SetContainerInfo(IDR_IWTYPE_CNTR_IP);
	pDocTemplate->SetServerInfo(
			IDR_IWTYPE_SRVR_EMB, IDR_IWTYPE_SRVR_IP,
			RUNTIME_CLASS(CInPlaceFrame));
	AddDocTemplate(pDocTemplate);

	// Connect the COleTemplateServer to the document template.
	//  The COleTemplateServer creates new documents on behalf
	//  of requesting OLE containers by using information
	//  specified in the document template.
	m_server.ConnectTemplate(clsid, pDocTemplate, FALSE);

	// Register all OLE server factories as running.  This enables the
	//  OLE libraries to create objects from other applications.
	COleTemplateServer::RegisterAll();
	// Note: MDI applications register all server objects without regard
	//  to the /Embedding or /Automation on the command line.

	// create main MDI Frame window
	CMainFrame* pMainFrame = new CMainFrame;

	if (!pMainFrame->LoadFrame(IDR_MAINFRAME))
		return FALSE;

	m_pMainWnd = pMainFrame;

	// Parse command line for standard shell commands, DDE, file open
	CCommandLineInfo cmdInfo;
	ParseCommandLine(cmdInfo);

	// Check to see if launched as OLE server
	if (cmdInfo.m_bRunEmbedded || cmdInfo.m_bRunAutomated)
	{
		// Application was run with /Embedding or /Automation.  Don't show the
		//					main window in this case.
		return TRUE;
	}

	// When a server application is launched stand-alone, it is a good idea
	//		to update the system registry in case it has been damaged.
	m_server.UpdateRegistry(OAT_INPLACE_SERVER);

	LoadBackgroundBMP();

	return InitMainFrame(pMainFrame);
#endif
#ifdef _TESTING
	CppUnit::MfcUi::TestRunner runner;
    runner.addTest( CppUnit::TestFactoryRegistry::getRegistry().makeTest() );
    runner.run();    

    return TRUE;
#endif
	//	return TRUE;
}

/*************************************************************************
 *
 * InitLocDbData()
 *
 * Parameters:
 * CMDIFrameWnd* pMdiMainFrame  - MDI Frame windows handle pointer
 *
 * Return Value:
 *
 * BOOL                         - Ture if success,false otherwise
 *
 * Description:
 * this function initialized Mainframe structure beacon ; GUI VIEW
 *
 ************************************************************************/
BOOL CIWApp::InitMainFrame(CMDIFrameWnd* pMdiMainFrame)
{
	CMainFrame* pMainFrame=(CMainFrame*)pMdiMainFrame;

	//init hot key for printing screen	//*YL*
	bPrintingDialog = FALSE;
	if (pMainFrame->bHotKey_PrtScreen != TRUE) {
		pMainFrame->bHotKey_PrtScreen = RegisterHotKey(pMainFrame->m_hWnd, HOTKEY_PRTSCREEN, MOD_CONTROL, 'P');
	}

	if( !pMainFrame->Login())
		return FALSE;

	if(pMainFrame->bFixedSize)
	{
		pMainFrame->SetWindowPos(NULL, 0, 0 , FRAME_DEFAULT_X, FRAME_DEFAULT_Y,  SWP_SHOWWINDOW);
		pMainFrame->ModifyStyle(WS_MAXIMIZEBOX|WS_MINIMIZEBOX|WS_SYSMENU,0);
	}
	else
		pMainFrame->ShowWindow(SW_SHOWMAXIMIZED);

	pMainFrame->LaunchBeacon();
	pMainFrame->InitViews();

	return TRUE;
}
/////////////////////////////////////////////////////////////////////////////
// CAboutDlg dialog used for App About

class CAboutDlg : public CControllableDialog
{
	public:
		CAboutDlg();

		// Dialog Data
		//{{AFX_DATA(CAboutDlg)
		enum { IDD = IDD_ABOUTBOX };
		//}}AFX_DATA

		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CAboutDlg)
	public:
		virtual BOOL DestroyWindow();
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:
		CWnd* m_pElapsedTime ;
		CWnd* m_pRestartInfo;
		VmsViewerCtrl m_ctrl;

		int m_nTimer;
		void CheckElapsedTime();
		//{{AFX_MSG(CAboutDlg)
		virtual BOOL OnInitDialog();
		afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
		virtual void OnOK();
		afx_msg void OnTimer(UINT nIDEvent);
	afx_msg void OnTestCongEnd();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

CAboutDlg::CAboutDlg() : CControllableDialog(CAboutDlg::IDD)
{
	//{{AFX_DATA_INIT(CAboutDlg)
	//}}AFX_DATA_INIT
	AfxTrace("About dlg ctor");
}

void CAboutDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CAboutDlg)
	//DDX_Control(pDX, IDC_CUSTOM1, m_ctrl);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CAboutDlg, CDialog)
	//{{AFX_MSG_MAP(CAboutDlg)
	ON_WM_SYSCOMMAND()
ON_WM_TIMER()
	ON_BN_CLICKED(IDC_BUTTON1, OnTestCongEnd)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	// App command to run the dialog
void CIWApp::OnAppAbout()
{
	CAboutDlg aboutDlg;
	int nRet = aboutDlg.DoModal();
}


/*************************************************************************
 *
 * LaunchElsAllView()
 *
 * Parameters:
 * INT iElsType        - the enum type number of view
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *  This function will launch all kind of type View in CCM.
 *
 ************************************************************************/
void CIWApp::LaunchElsAllView(INT iElsType)
{
	CFunctionControl m_FunctionControl;

	if (m_FunctionControl.IsFunctionValid("VIEW_IR") != TRUE) {
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "You do not have permission to view IR!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	// Searches template list for a document type
	// containing the "Bounce" string
	if (pIRHandling->GetNoOpenIrWindow() >= MAXIMUM_IR_WINDOW)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Maximum 10 IR Windows reached, please close some before proceed.";
		Dlg.DoModal();
		return;
	}

	POSITION curTemplatePos = GetFirstDocTemplatePosition();

	while(curTemplatePos != NULL)
	{
		CDocTemplate* curTemplate =
			GetNextDocTemplate(curTemplatePos);
		CString str;
		curTemplate->GetDocString(str, CDocTemplate::docName);
		if(str == _T("ElsAllView"))
		{
			//curTemplate->OpenDocumentFile(NULL);
			((CMainFrame*)AfxGetMainWnd())->eElsType=iElsType;
			curTemplate->OpenDocumentFile(NULL);
			return;
		}
	}

	IWErrorMsgDlg dlg;
	dlg.m_sMsg = "No ElsAll form found";
	dlg.nType = 1;
	dlg.DoModal();
}

/*************************************************************************
 *
 * LaunchView()
 *
 * Parameters:
 * CString sViewName        - View Name
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *  This function will launch the view, which name given.
 *
 ************************************************************************/
void CIWApp::LaunchView(CString sViewName)
{
	CString sTemp;

	POSITION curTemplatePos = GetFirstDocTemplatePosition();

	while(curTemplatePos != NULL)
	{
		CDocTemplate* curTemplate =
			GetNextDocTemplate(curTemplatePos);
		CString str;
		curTemplate->GetDocString(str, CDocTemplate::docName);
		if(str==sViewName)
		{
			curTemplate->OpenDocumentFile(NULL);
			return;
		}
	}

	sTemp=sViewName;
	sTemp +=" form object not found";
	AfxMessageBox(sTemp);
}

BOOL CAboutDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();		//*YL*
	CIWApp* pApp = (CIWApp*) AfxGetApp();

	m_nTimer = SetTimer(1974, 1000, 0);
	m_pElapsedTime = GetDlgItem (IDC_ELAPSED_TIME);
	m_pRestartInfo = GetDlgItem (IDC_RESTART_INFO);
	//ASSERT (pWnd != NULL);
	CheckElapsedTime();

	CWnd* sEventTransferMode=GetDlgItem (IDC_EVENT_TRANSFER_MODEL);
	sEventTransferMode->SetWindowText (pApp->m_Event_Transfer_Model);

	return TRUE;  
}

/*************************************************************************
 *
 * LaunchIWCorba()
 *
 * Parameters:
 *
 * Return Value:
 *
 * void
 *
 * Description: This initialized Corba class pointer
 *
 ************************************************************************/
void CIWApp::LaunchIWCorba()
{
	pCorbaIW = new CCorbaIW();
}

/*************************************************************************
 *
 * ExitInstance()
 *
 * Parameters:
 *
 * Return Value:
 *
 * int             - TRUE if , FALSE otherwise
 *
 * Description: This function will Exit application instance
 *
 *
 ************************************************************************/
int CIWApp::ExitInstance()
{
	CMainFrame * pMainFrame = (CMainFrame*) AfxGetMainWnd();
	if (pMainFrame!=NULL)
		pMainFrame->KillTimer(10);

	delete pTechAlarmHandling;
	delete pReadingAlarmHandling;
	delete pCorbaIW;
	delete pIRHandling;
	delete pVmsHandling; pVmsHandling = NULL;
	delete pGlideHandling;
	delete pITSEquipCtrl;

	delete pMiscHandling;
	delete m_pConfigFile;
	CloseHandle(m_mutexCCM);
	//yxb 20/08/2005  memory leak
	////////////////////////////////////////////////
	
	delete pUMHandling;
	GdiplusShutdown(gdiplusToken);
	pApp->pCorbaIW->ShutDown();
	return CWinApp::ExitInstance();
}

/*************************************************************************
 *
 * LoadLabelData()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * void             - TRUE if DIB was drawn, FALSE otherwise
 *
 * Description:
 *   This function shall initialize pointer of CIRHandling, load label data
 *
 ************************************************************************/

void CIWApp::LoadLabelData()
{
	log.InsertLog("Corba", "CIWApp::LoadLabelData", "start.");

	pIRHandling = new CIRHandling();

	if (pIRHandling != NULL) // Allocated successfully
	{
		pIRHandling->GetIRLabelData();
	}

	log.InsertLog("Corba", "CIWApp::LoadLabelData", "end.");
}

/*************************************************************************
 *
 * LoadVMSFullStatus() - Zhenbiao
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *   This function load status of 21 vms full graphic equipments
 *
 ************************************************************************/

void CIWApp::LoadVMSFullStatus()
{
	log.Message("CIWApp::LoadVMSFullStatus", "start.");

	CIWErrorLog log;
	CString textLine;
	CString vmslistFile = "C:\\tt0103\\CCM\\VMSEqtList.txt";
	vector<CString> vmslistVector;
	CGlobeVar::ST_EMASVMS_Ctrl stEmasVms;
	CString sMsg;
	int iNumofSaveImg = 0;

	CStdioFile m_file;
	vmslistVector.clear();

	if (!m_file.Open(vmslistFile, CFile::modeRead)) {
		AfxMessageBox("Failed to load VMS Equipments list");
		log.Error("CIWApp::LoadVMSFullStatus()", "Failed to load " + vmslistFile);
	}
	else
	{
		while (m_file.ReadString(textLine))
		{
			vmslistVector.push_back(textLine);
		}	
		m_file.Close();
		
		sMsg.Format("%d Equipment IDs loaded", vmslistVector.size());
		log.Message("CIWApp::LoadVMSFullStatus()", sMsg);
		
		for (int i=0;i<vmslistVector.size();i++)
		{
			bool res = pApp->pITSEquipCtrl->GetEquipStatus_EMAS(vmslistVector[i], (void *)(&stEmasVms), false);

			if (res)
				iNumofSaveImg++;
		}

		
		sMsg.Format("%d Full Graphic Images (total %d) have been saved", iNumofSaveImg, vmslistVector.size());
		log.Message("CIWApp::LoadVMSFullStatus()", sMsg);
	}


	log.Message("CIWApp::LoadVMSFullStatus", "end.");
}

void CIWApp::LoadSTColorVMSFullStatus()
{
	log.Message("CIWApp::LoadSTColorVMSFullStatus", "start.");
	
	CIWErrorLog log;
	CString textLine;
	CString vmslistFile = "C:\\tt0103\\CCM\\STColorVMSEqtList.txt";
	vector<CString> vmslistVector;
	CGlobeVar::ST_COLORVMS stColorVms;
	CString sMsg;
	int iNumofSaveImg = 0;

	CStdioFile m_file;
	vmslistVector.clear();
	
	try {
		if (!m_file.Open(vmslistFile, CFile::modeRead)) {
			AfxMessageBox("Failed to load VMS Equipments list");
			log.Error("CIWApp::LoadSTColorVMSFullStatus()", "Failed to load " + vmslistFile);
		}
		else
		{
			while (m_file.ReadString(textLine))
			{
				vmslistVector.push_back(textLine);
			}	
			m_file.Close();
			
			sMsg.Format("%d Equipment IDs loaded", vmslistVector.size());
			log.Message("CIWApp::LoadVMSFullStatus()", sMsg);
			
			for (int i=0;i<vmslistVector.size();i++)
			{
				pApp->pITSEquipCtrl->GetEquipStatus_ST(vmslistVector[i], (void *)(&stColorVms));
				
				iNumofSaveImg++;
			}
			
			
			sMsg.Format("%d ST Color VMS Images (total %d) have been saved", iNumofSaveImg, vmslistVector.size());
			log.Message("CIWApp::LoadSTColorVMSFullStatus()", sMsg);
		}
	}
	catch (...) {
		AfxMessageBox("Failed to Load STColorVMSFullStatus()");
		log.Error("CIWApp", "Failed to Load STColorVMSFullStatus()");
	}
	
	
	log.Message("CIWApp::LoadSTColorVMSFullStatus", "end.");
}

/*************************************************************************
 *
 * LoadRoadsForShoulder() - Zhenbiao
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *   This function load road name for enabling shoulder (EAC IR or Junction IR)
 *
 ************************************************************************/

void CIWApp::LoadRoadsForShoulder()
{
	log.Message("CIWApp::LoadRoadsForShoulder", "start.");

	CIWErrorLog log;
	CString textLine;
	CString roadlistFile = "C:\\tt0103\\CCM\\RoadShoulderList.txt";
	CString sMsg;

	CStdioFile m_file;
	vRoadsForShoulder.clear();

	if (!m_file.Open(roadlistFile, CFile::modeRead)) {
		AfxMessageBox("Failed to load road list for displaying shoulder");
		log.Error("CIWApp::LoadRoadsForShoulder()", "Failed to load " + roadlistFile);
	}
	else
	{
		while (m_file.ReadString(textLine))
		{
			vRoadsForShoulder.push_back(textLine);
		}	
		m_file.Close();
		
		sMsg.Format("%d roads loaded", vRoadsForShoulder.size());
		log.Message("CIWApp::LoadRoadsForShoulder()", sMsg);
	}


	log.Message("CIWApp::LoadRoadsForShoulder", "end.");
}

/*************************************************************************
 *
 * LoadPlatformConfig()
 *
 * Parameters:
 *
 * Return Value:
 *
 * BOOL             - TRUE if load Platform config file successfully, FALSE otherwise
 *
 * Description:
 *  This function will load the Platform config file
 *
 ************************************************************************/
bool CIWApp::LoadPlatformConfig()
{
	_bstr_t m_sIP, m_sPort, m_GIS, m_FBNameServer, m_FBOIE;
	_bstr_t m_sArcMap, m_sMapLayer, m_GISPort, sTimeterval,sTimeRestart,sEvent_Model,sDimmingDay,sDimmingNight;

	//CString sIWPath = GetCurrentIWPath();
	CString sIWPath = m_sIWPath;

	CString m_ParamFile;
	m_ParamFile.Format(CGlobeVar::CCM_PATH + "Setting.cfg");// sIWPath);

	if (!m_pConfigFile->SetConfigFile(m_ParamFile))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Set Setting.cfg Config File";
		Dlg.DoModal();
		return false;
	}

	if (!m_pConfigFile->GetTagValue("[IP Address]", m_sIP))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get IP Address,please check the Setting.cfg file.";
		Dlg.DoModal();
		return false;
	}

	sIP = (char*) m_sIP;
	// determine the socket port that needs to be opened.
	if (!m_pConfigFile->GetTagValue("[Port]", m_sPort))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Port Value,please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}

	sPort = (char*) m_sPort;

	_bstr_t m_sTestMode;
	if (!m_pConfigFile->GetTagValue("[Test mode]", m_sTestMode))
	{
		sTestMode = "";
	}
	else
	{
		sTestMode = (char*) m_sTestMode;
	}

	log.MessageFormat("CIWApp::LoadPlatformConfig()", "IW test mode - [%s].", sTestMode);

	_bstr_t logLvl;
	if (!m_pConfigFile->GetTagValue("[Log level]", logLvl))
	{
		CIWErrorLog log;
		log.Message("CIWApp::LoadPlatformConfig()", "Cannot get log level from configuration file. Log level is set to default value.");
	}
	else
	{
		CIWErrorLog log;
		logLevel = (char*)	logLvl;
		CIWErrorLog::SetCurrentLogLevel(logLevel);
		log.Message("CIWApp::LoadPlatformConfig()", "Log level set to " + CIWErrorLog::GetCurrentLogLevelStr());
	}

	if(!m_pConfigFile->GetTagValue("[Launch GIS]", m_GIS))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Launch GIS Field, please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}

	sLaunchGIS = (char*) m_GIS;

	if(!m_pConfigFile->GetTagValue("[GIS Port]", m_GISPort))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [GIS Port] Field, please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}

	nGisPort = atoi((char*) m_GISPort);

	// ArcMap Path

	if(!m_pConfigFile->GetTagValue("[Arc GIS Path]", m_sArcMap))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Arc GIS Path field, please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pGISAppName = (char*) m_sArcMap;

	// ArcMap Layer
	if(!m_pConfigFile->GetTagValue("[Map Layer Path]", m_sMapLayer))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Platform Map Layer Path Field, please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pGISLayer = (char*) m_sMapLayer;

	//*YL*-------------------------------------------------------------------------
	/*  obsolete version 6.16
	// get Clear Alert Interval
	_bstr_t m_Clr_Alert_Interval;
	if(!m_pConfigFile->GetTagValue("[Clear Alert Interval]", m_Clr_Alert_Interval))
	{
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = "Cannot Get Clear Alert Interval, 	please check the Setting.cfg file.";
	Dlg.DoModal();

	return false;
	}
	iClrTimeInterval = atoi((char*) m_Clr_Alert_Interval);
	//*YL*-------------------------------------------------------------------------
	*/

	_bstr_t sClr_Interval;
	if(!m_pConfigFile->GetTagValue("[CORBA Retry Interval]", sClr_Interval))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get CORBA Retry Interval, please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}

	nCorbaRetryTimeInterval = atoi((char*) sClr_Interval);

	//////////////////////////////////yxb 18/07/2005 //////////////////////////////
	if(!m_pConfigFile->GetTagValue("[RESTART TIME INTERVAL]", sTimeterval))
	{
		sTimeterval="23";    //default is 23 hours if value not found in Cfg file.
	}

	m_TimeInterval = atoi(sTimeterval) ;

	//////////////////////////////////yxb 18/07/2005 //////////////////////////////
	if(!m_pConfigFile->GetTagValue("[RESTART TIME]", sTimeRestart))
	{
		sTimeRestart="19";  //default is 19 o'clock if not value found in Cfg file.
	}

	m_TimeRestart=atoi(sTimeRestart);

	//////////////////////////////////yxb 20/08/2005 //////////////////////////////
	if(!m_pConfigFile->GetTagValue("[Event Transfer Model]", sEvent_Model))
	{
		sEvent_Model="Push";  //default is Push Model if value not found
	}

	m_Event_Transfer_Model = (char*) sEvent_Model;

	////////////////////////////////////////////////////////////////////////////////

	//////////////////////////////////Version 6.14 //////////////////////////////
	if(!m_pConfigFile->GetTagValue("[Line Lighting Dimming Level for Day]", sDimmingDay))
	{
		sDimmingDay="50";  // 50% if no default value
	}

	m_sLineLightingDimmingLevel_Day = (char*) sDimmingDay;

	if(!m_pConfigFile->GetTagValue("[Line Lighting Dimming Level for Night]", sDimmingNight))
	{
		sDimmingNight="30";  // 30% if no default value
	}

	m_sLineLightingDimmingLevel_Night = (char*) sDimmingNight;

	////////////////////////////////////////////////////////////////////////////////

	// get the maximum selection of technical alarm per time
	_bstr_t m_tech_alarm_number;
	if(!m_pConfigFile->GetTagValue("[MAXIMUM TECH ALARM]", m_tech_alarm_number))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [MAXIMUM TECH ALARM] field , please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}
	iMaximumTechAlarm = atoi((char*) m_tech_alarm_number);

	// get the time interval of retrieving the ope alarm, in mins.
	_bstr_t ope_alarm_interval;
	if(!m_pConfigFile->GetTagValue("[RETRIEVE OPE ALARM INTERVAL]", ope_alarm_interval))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [RETRIEVE OPE ALARM INTERVAL] field , please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}
	iOPEAlarmInterval = atoi((char*) ope_alarm_interval);

	/////////////////////////////////// version 6.16  //////////////////////////////////////

	_bstr_t sClearAlert;
	if(!m_pConfigFile->GetTagValue("[Clear Alert Interval]", sClearAlert))
	{
		//IWErrorMsgDlg Dlg;
		//Dlg.m_sMsg = "Cannot Get Clear Alert Interval, 	please check the Setting.cfg file.";
		//Dlg.DoModal();

		sClearAlert ="30";
	}
	iClearAlertInterval = atoi((char*) sClearAlert);

	_bstr_t sTechAlarm;
	if(!m_pConfigFile->GetTagValue("[Clear Closed Technical Alarm Interval]", sTechAlarm))
	{
		//IWErrorMsgDlg Dlg;
		//Dlg.m_sMsg = "Cannot Get Clear Closed Technical Alarm Interval, 	please check the Setting.cfg file.";
		//Dlg.DoModal();

		sTechAlarm ="30";
	}
	iClearTechAlarmInterval = atoi((char*) sTechAlarm);

	_bstr_t sClearReadingAlarm;
	if(!m_pConfigFile->GetTagValue("[Clear Closed Reading Alarm Interval]", sClearReadingAlarm))
	{
		//IWErrorMsgDlg Dlg;
		//Dlg.m_sMsg = "Cannot Get Clear Closed Reading Alarm Interval, 	please check the Setting.cfg file.";
		//Dlg.DoModal();

		sClearReadingAlarm = "30";
	}
	iClearReadingAlarmInterval = atoi((char*) sClearReadingAlarm);

	///////////////////////////////////////////////////////////////////////////

	/////////////// version 6.40 ////////////////////////
	_bstr_t sApplyInterval;
	if(!m_pConfigFile->GetTagValue("[APPLY ACTION INTERVAL]", sApplyInterval))
	{
		sApplyInterval = "3";
	}
	iApplyInterval = atoi((char*) sApplyInterval);

	///////////////////////////////////////////////////////////////////////////

	/*
	// determine if send the messagees to GIS
	if(!m_pConfigFile->GetTagValue("[Send Message To GIS]", m_GIS))
	{
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = "Cannot [Send Message To GIS] Field, please check the Setting.cfg file.";
	Dlg.DoModal();

	return false;
	}

	CString sTemp = (char*) m_GIS;
	if (sTemp.CompareNoCase(_T("Yes")) == 0)
	SetSendMsgToGIS(true);
	else
	SetSendMsgToGIS(false);
	*/

	return true;
}

/*************************************************************************
 *
 * LoadFallbackConfig()
 *
 * Parameters:
 *
 * Return Value:
 *
 * BOOL             - TRUE if load Fallback config file successfully, FALSE otherwise
 *
 * Description:
 *  This function will load the Fallback config file
 *
 ************************************************************************/
bool CIWApp::LoadFallbackConfig()
{
	_bstr_t m_GIS, m_FBNameServer, m_FBOIE;
	_bstr_t _startFBinIW, nameServerPort;
	_bstr_t m_FBEInf,m_FBEInf2, m_FBGInf, m_FBSTInf;
	_bstr_t m_sArcMap, m_sMapLayer;
	_bstr_t m_UDPPort,m_GISPort;
	_bstr_t sTimeterval,sTimeRestart,sEvent_Model,sDimmingDay,sDimmingNight;;

	//CString sIWPath = GetCurrentIWPath();
	CString sIWPath = m_sIWPath;

	CString m_ParamFile;
	m_ParamFile.Format(CGlobeVar::CCM_PATH + "SettingFB.cfg");//, sIWPath);

	if (!m_pConfigFile->SetConfigFile(m_ParamFile))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Set Fallback Config File, please check the SettingFB.cfg file.";
		Dlg.DoModal();
		return false;
	}

	_bstr_t logLvl;
	//Load log level
	if (!m_pConfigFile->GetTagValue("[Log level]", logLvl))
	{
		CIWErrorLog log;
		log.Message("CIWApp::LoadPlatformConfig()", "Cannot get log level from configuration file. Log level is set to default value.");
	}
	else
	{
		CIWErrorLog log;
		logLevel = (char*)	logLvl;
		CIWErrorLog::SetCurrentLogLevel(logLevel);
		log.Message("CIWApp::LoadPlatformConfig()", "Log level set to " + CIWErrorLog::GetCurrentLogLevelStr());
	}

	// determine if launch GIS
	if(!m_pConfigFile->GetTagValue("[Launch GIS]", m_GIS))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Launch GIS Field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	sLaunchGIS = (char*) m_GIS;

	// GIS Port
	if(!m_pConfigFile->GetTagValue("[GIS Port]", m_GISPort))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [GIS Port] Field, please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}

	nGisPort = atoi((char*) m_GISPort);

	// UDP broadcast port

	if(!m_pConfigFile->GetTagValue("[UDP broadcast port]", m_UDPPort))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get UDP broadcast port Field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	nUDPPort = (atoi((char*)m_UDPPort));

	// ArcMap Path

	if(!m_pConfigFile->GetTagValue("[Arc GIS Path]", m_sArcMap))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Arc GIS Path field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pGISAppName = (char*) m_sArcMap;

	// ArcMap Layer
	if(!m_pConfigFile->GetTagValue("[Map Layer Path]", m_sMapLayer))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Platform Map Layer Path Field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pGISLayer = (char*) m_sMapLayer;

	if(!m_pConfigFile->GetTagValue("[Start FB in IW]", _startFBinIW))
	{
		CIWErrorLog log;
		log.Error("CIWApp::LoadFallbackConfig()", "Failed to load [Start FB in IW] field");
		startFBinIW = false;
	}
	else
	{
		CString sStartFBinIW = (char*) _startFBinIW;
		if (sStartFBinIW.CompareNoCase("Yes") == 0)
			startFBinIW = true;
		else
			startFBinIW = false;
	}

	namingServerPort = "";
	if (startFBinIW)
	{
		if(!m_pConfigFile->GetTagValue("[Name Server Port]", nameServerPort))
		{
			CIWErrorLog log;
			log.Error("CIWApp::LoadFallbackConfig()", "Failed to load [Name Server Port] field");
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Naming Server is configured to be started in IW, but no name server port specified.";
			Dlg.DoModal();

			return false;
		}
		else
		{
			namingServerPort = (char*) nameServerPort;
		}
	}

	if(!m_pConfigFile->GetTagValue("[FB Name Server]", m_FBNameServer))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Fallback Name Server Field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pNameServerPath = (char*) m_FBNameServer;

	if(!m_pConfigFile->GetTagValue("[FB OIE Pre Mode: Platform]", m_FBOIE))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Fallback OI Engine Field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pOIE_EMAS_Path = (char*) m_FBOIE;

	if(!m_pConfigFile->GetTagValue("[FB OIE Pre Mode: Fallback]", m_FBOIE))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Fallback OI Engine Field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pOIE_EMAS_Path_Prev = (char*) m_FBOIE;

	//////////////////////////////////////////////////////////////////////////
	if(!m_pConfigFile->GetTagValue("[FB EMAS Interface]", m_FBEInf))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Fallback EMAS Interface Field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pFBEMASInf_Path = (char*) m_FBEInf;

	if(!m_pConfigFile->GetTagValue("[FB EMAS Interface 2]", m_FBEInf2))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Fallback EMAS Interface 2 Field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pFBEMASInf2_Path = (char*) m_FBEInf2;

	int nDirPos = pFBEMASInf2_Path.ReverseFind('/');
	pFBInterface2Dir = pFBEMASInf2_Path.Left(pFBEMASInf2_Path.GetLength()- nDirPos);

	if(!m_pConfigFile->GetTagValue("[FB GLIDE Interface]", m_FBGInf))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Fallback GLIDE Interface Field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pFBGLIDEInf_Path = (char*) m_FBGInf;

	if(!m_pConfigFile->GetTagValue("[FB ST Interface]", m_FBSTInf))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Fallback Short Tunnel Interface Field, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pFBSTInf_Path = (char*) m_FBSTInf;

	_bstr_t m_FBMonitoring;
	if(!m_pConfigFile->GetTagValue("[FB Monitoring]", m_FBMonitoring))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get FB Monitoring, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		return false;
	}

	pFBMonitoring_Path = (char*) m_FBMonitoring;

	_bstr_t sClr_Interval;
	if(!m_pConfigFile->GetTagValue("[CORBA Retry Interval]", sClr_Interval))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get CORBA Retry Interval, please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}

	nCorbaRetryTimeInterval = atoi((char*) sClr_Interval);

	if(!m_pConfigFile->GetTagValue("[RESTART TIME INTERVAL]", sTimeterval))
	{
		sTimeterval="23";  //default is 23 hours if value not found in Cfg file.
	}

	m_TimeInterval = atoi(sTimeterval) ;

	//////////////////////////////////yxb 20/08/2005 //////////////////////////////
	if(!m_pConfigFile->GetTagValue("[RESTART TIME]", sTimeRestart))
	{
		sTimeRestart="19";  //default is 19 o'clock if not value found in Cfg file.
	}

	m_TimeRestart=atoi(sTimeRestart);

	//////////////////////////////////yxb 20/08/2005 //////////////////////////////
	if(!m_pConfigFile->GetTagValue("[Event Transfer Model]", sEvent_Model))
	{
		sEvent_Model="Push"; //default is Push Model if value not found
	}

	m_Event_Transfer_Model = (char*) sEvent_Model;

	//////////////////////////////////Version 6.14 //////////////////////////////
	if(!m_pConfigFile->GetTagValue("[Line Lighting Dimming Level for Day]", sDimmingDay))
	{
		sDimmingDay="50";  // 50% if no default value
	}

	m_sLineLightingDimmingLevel_Day = (char*) sDimmingDay;

	if(!m_pConfigFile->GetTagValue("[Line Lighting Dimming Level for Night]", sDimmingNight))
	{
		sDimmingNight="30";  // 30% if no default value
	}

	m_sLineLightingDimmingLevel_Night = (char*) sDimmingNight;

	////////////////////////////////////////////////////////////////////////////////

	// get the maximum selection of technical alarm per time
	_bstr_t m_tech_alarm_number;
	if(!m_pConfigFile->GetTagValue("[MAXIMUM TECH ALARM]", m_tech_alarm_number))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [MAXIMUM TECH ALARM] field , please check the Setting.cfg file.";
		Dlg.DoModal();

		return false;
	}
	iMaximumTechAlarm = atoi((char*) m_tech_alarm_number);

	/////////////////////////////////// version 6.16  //////////////////////////////////////

	_bstr_t sClearAlert;
	if(!m_pConfigFile->GetTagValue("[Clear Alert Interval]", sClearAlert))
	{
		//IWErrorMsgDlg Dlg;
		//Dlg.m_sMsg = "Cannot Get Clear Traffic Alert Interval, 	please check the Setting.cfg file.";
		//Dlg.DoModal();

		sClearAlert ="30";
	}
	iClearAlertInterval = atoi((char*) sClearAlert);

	_bstr_t sTechAlarm;
	if(!m_pConfigFile->GetTagValue("[Clear Technical Alarm Interval]", sTechAlarm))
	{
		//IWErrorMsgDlg Dlg;
		//Dlg.m_sMsg = "Cannot Get Clear Technical Alarm Interval, 	please check the Setting.cfg file.";
		//Dlg.DoModal();

		sTechAlarm ="30";
	}
	iClearTechAlarmInterval = atoi((char*) sTechAlarm);

	_bstr_t sClearReadingAlarm;
	if(!m_pConfigFile->GetTagValue("[Clear Reading Alarm Interval]", sClearReadingAlarm))
	{
		//IWErrorMsgDlg Dlg;
		//Dlg.m_sMsg = "Cannot Get Clear Reading Alarm Interval, 	please check the Setting.cfg file.";
		//Dlg.DoModal();

		sClearReadingAlarm = "30";
	}
	iClearReadingAlarmInterval = atoi((char*) sClearReadingAlarm);

	_bstr_t sApplyInterval;
	if(!m_pConfigFile->GetTagValue("[APPLY ACTION INTERVAL]", sApplyInterval))
	{
		sApplyInterval = "5";
	}
	iApplyInterval = atoi((char*) sApplyInterval);

	return true;
}

/*************************************************************************
 *
 * LaunchGIS()
 *
 * Parameters:
 *
 * Return Value:
 *
 * BOOL             - TRUE if launch GIS successfully, FALSE otherwise
 *
 * Description:
 *  This is function launch ARC GIS
 *
 ************************************************************************/
BOOL CIWApp::LaunchGIS()
{
	//before MainFrame is shown up, launch the IW - GIS program
	PROCESS_INFORMATION piProcInfo;
	STARTUPINFO siStartInfo;
	char *pAppName,*pLayer;
	// Set up members of the PROCESS_INFORMATION structure.

	ZeroMemory( &piProcInfo, sizeof(PROCESS_INFORMATION) );

	// Set up members of the STARTUPINFO structure.

	ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	siStartInfo.cb = sizeof(STARTUPINFO);
	BOOL bRes (FALSE);

	pAppName=strdup((LPCSTR)pGISAppName);  //yxb 20/08/2005 new parameter for fix memory leak
	pLayer=strdup((LPCSTR)pGISLayer);

	bRes =
		CreateProcess(pAppName,
				pLayer,
				NULL,
				NULL,
				FALSE,
				0,             // creation flags
				NULL,          // use parent's environment
				NULL,          // use parent's current directory
				&siStartInfo,  // STARTUPINFO pointer
				&piProcInfo);  // receives PROCESS_INFORMATION );

	free(pAppName);
	free(pLayer);

	return bRes;
}

/*************************************************************************
 *
 * InitLocDbData()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * void
 *
 * Description:
 * this function initialized local access db data
 *
 ************************************************************************/
void CIWApp::InitLocDbData()
{
	CIWErrorLog Log;
	CMainFrame *pFrame = (CMainFrame*)m_pMainWnd;
	//	CMainFrame *pFrame = (CMainFrame*)AfxGetMainWnd();

	// read IW User Info <IWUSER_CONFIG>
	//CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> aUserList;
	if (m_OIUserProfileCfg.GetConfig_IWUser(&aUserList) == FALSE) {
		//	IWErrorMsgDlg ErrorDlg;
		//	ErrorDlg.m_sTitle = "Data Preload";
		//	ErrorDlg.m_sMsg = "IW user info load failed ! ";
		//	ErrorDlg.DoModal();
	}
	else {
		pFrame->m_Globe.aUserList.RemoveAll();
		pFrame->m_Globe.aUserList.FreeExtra();
		pFrame->m_Globe.aUserList.Copy(aUserList);
		// store to local database
		m_LocDbHandler.Db_Reload_All_IWUser();
	}

	// read IW Function List Info <IWFUNC_CONFIG>
	//CArray <CGlobeVar::ST_IWFuncConfig, CGlobeVar::ST_IWFuncConfig> aFunctionList;
	if (m_OIUserProfileCfg.GetConfig_IWFunc(&aFunctionList) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Data Preload";
		ErrorDlg.m_sMsg = "IW function list load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		pFrame->m_Globe.aFunctionList.RemoveAll();
		pFrame->m_Globe.aFunctionList.FreeExtra();
		pFrame->m_Globe.aFunctionList.Copy(aFunctionList);
		// store to local database
		m_LocDbHandler.Db_Reload_All_IWFunc();
	}

	// read IW User Profile Info <IWUSER_PROFILE_CONFIG>
	//CArray <CGlobeVar::ST_IWUserProfileConfig, CGlobeVar::ST_IWUserProfileConfig> aProfileList;
	if (m_OIUserProfileCfg.GetConfig_IWUserProfile(&aProfileList) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Data Preload";
		ErrorDlg.m_sMsg = "IW user profile load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		pFrame->m_Globe.aProfileList.RemoveAll();
		pFrame->m_Globe.aProfileList.FreeExtra();
		pFrame->m_Globe.aProfileList.Copy(aProfileList);
		// store to local database
		m_LocDbHandler.Db_Reload_All_IWUserProfile();
	}

	// store to local database
	//m_LocDbHandler.Db_ReloadAllUserInfoTable();

	// read pictogram icons from database via OIE <PIC_CODE>
	InitPictogram("EMAS", "VMS");
	InitPictogram("EMAS", "FGVMS");
	InitPictogram("ST", "SVMS");
	InitPictogram("ST", "BVMS");
	InitPictogram("ST" , "EVMS");			//WangDa added for WVT version
	InitPictogram("EA", "VMS");
	//InitIRSpeedPictogram();
	InitIRSpeedBand();

	// Initialize a EquipmentControlUtil to load the toggle duration map
	EquipmentControlUtil util;

	COIDataBackup m_OIDataBackup;
	CArray <CGlobeVar::ST_ZoneCoverage, CGlobeVar::ST_ZoneCoverage> aZoneCoverageList;
	if (m_OIDataBackup.GetConfig_ZoneCoverage(&aZoneCoverageList) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Data Preload";
		ErrorDlg.m_sMsg = "ZoneCoverage list load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		pFrame->m_Globe.aZoneCoverageList.Copy(aZoneCoverageList);
	}
}

void CIWApp::InitPictogram(CString its, CString eqtType)
{
	CIWErrorLog Log;
	CMainFrame *pFrame = (CMainFrame*)m_pMainWnd;
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;
	if (pFrame->m_OIPictogramCfg.GetConfig_ITSPicCode(its, eqtType, &aPictogramData) == FALSE) {
		Log.ErrorFormat("CIWApp::InitPictogram", "Pictogram icons load failed. ITS - [%s], Type - [%s]", its, eqtType);
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Data Preload";
		ErrorDlg.m_sMsg = "Pictogram icons load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		//insert a 'no picture' item
		CGlobeVar::ST_PICTOGRAM stTemp;
		stTemp.rID = 0;
		stTemp.sDescription = "No Picture";
		stTemp.sFileName = " ";
		stTemp.sPath = " ";
		aPictogramData.InsertAt(0, stTemp);

		//CString out1, out2;
		//CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM>* p = NULL;
		//p = pFrame->m_Globe.RetrievePictogramData(its, eqtType);
		//out1.Format("aPictogramData's addr = %p; size = %d", p, sizeof(CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM>));
		//out2.Format("m_FunctionControl's addr = %p; size = %d", &(pFrame->m_FunctionControl), sizeof(pFrame->m_FunctionControl));
		//Log.Trace(out1, out2);
		pFrame->m_Globe.RetrievePictogramData(its, eqtType)->Copy(aPictogramData);
		Log.TraceFormat("CIWApp::InitPictogram", "ITS - [%s], Type - [%s], Picto count - [%d]", its, eqtType, aPictogramData.GetSize());
	}
}

void CIWApp::InitIRSpeedBand()
{
	CIWErrorLog Log;
	CMainFrame *pFrame = (CMainFrame*)m_pMainWnd;
	CArray <CGlobeVar::IR_SPEEDBAND, CGlobeVar::IR_SPEEDBAND> aIRSpeedBandData;
	if (pFrame->m_OIPictogramCfg.GetConfig_IRSpeedBand(&aIRSpeedBandData) == FALSE) {
		Log.Error("CIWApp::InitIRSpeedBand", "IR Speed Band load failed.");
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Data Preload";
		ErrorDlg.m_sMsg = "IR Speed Band load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		pFrame->m_Globe.RetrieveIRSpeedBandData()->Copy(aIRSpeedBandData);
		Log.TraceFormat("CIWApp::InitIRSpeedBand", "IR Speed Band count - [%d]", aIRSpeedBandData.GetSize());
	}
}

void CIWApp::InitIRSpeedPictogram()
{
	CIWErrorLog Log;
	CMainFrame *pFrame = (CMainFrame*)m_pMainWnd;
	CArray <CGlobeVar::IR_PICTOGRAM, CGlobeVar::IR_PICTOGRAM> aIRPictogramData;
	if (pFrame->m_OIPictogramCfg.GetConfig_IRSpeedPicCode(&aIRPictogramData) == FALSE) {
		Log.Error("CIWApp::InitIRSpeedPictogram", "IR Speed Pictogram icons load failed.");
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Data Preload";
		ErrorDlg.m_sMsg = "IR Speed Pictogram icons load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		CGlobeVar::IR_PICTOGRAM stTemp;
		stTemp.sID = "";
		stTemp.sDescription = "Default Picture";
		stTemp.sFileName = "White.bmp";
		stTemp.sPath = CGlobeVar::CCM_PATH + "IRicons\\" + stTemp.sFileName;;
		aIRPictogramData.InsertAt(0, stTemp);

		CString tempt;
		for (int i=0;i<aIRPictogramData.GetSize();i++)
		{
			tempt.Format("%d", i);
			Log.Message("CIWApp::InitIRSpeedPictogram", tempt+" "+aIRPictogramData.GetAt(i).sID+" "+aIRPictogramData.GetAt(i).sDescription);
		}
		
		pFrame->m_Globe.RetrieveIRPictogramData()->Copy(aIRPictogramData);
		Log.TraceFormat("CIWApp::InitIRSpeedPictogram", "IR Speed Picto count - [%d]", aIRPictogramData.GetSize());
	}
}

/*************************************************************************
 *
 * ModeSwitchSelection()
 *
 * Parameters:
 *
 * Return Value:
 *
 * BOOL             - TRUE if Mode Switch successfully, FALSE otherwise
 *
 * Description:
 *  This function will Switch mode between Platform and Fallback
 *
 ************************************************************************/
bool CIWApp::ModeSwitchSelection()
{
	CModeSwitchDialog dlg;
	nPreMode = 	ReadPrevModeConfig();
	dlg.m_nPreMode = nPreMode;

	if (dlg.DoModal() == IDOK)
	{
		switch(dlg.m_nMode)
		{
			case 0:
				nCurrentWorkMode = PLATFORM_MODE;
				break;
			case 1:
				nCurrentWorkMode = FALLBACK_MODE;
				break;
			default:
				nCurrentWorkMode = PLATFORM_MODE;
				break;
		}

		if (nCurrentWorkMode == FALLBACK_MODE)
		{
			if (dlg.m_nType == 0) /* FALLBACK EMAS */
				nCurrentWorkType = FALLBACK_EMAS;
			if (dlg.m_nType == 1) /* GLIDE FALLBACK */
				nCurrentWorkType = FALLBACK_GLIDE;

			if (dlg.m_bStartService == TRUE){
				bStartService = TRUE;
			}
			else{
				bStartService = FALSE;
			}
		}

		nPreMode = dlg.m_nPreMode;
		WritePrevModeConfig(dlg.m_nMode);
		return true;
	}

	return false;
}

/*************************************************************************
 *
 * GetMiddleClassPointer()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *  This function to initialized the Middle Class Pointer of CCM
 *
 ************************************************************************/
void CIWApp::GetMiddleClassPointer()
{
	log.InsertLog("Corba", "CIWApp::GetMiddleClassPointer", "start.");
	/* Obtain the ITS remote control Pointer*/
	pITSEquipCtrl     = new CITSEquipCtrl();
	/* Obtain the Technical Alarm Handling pointer*/
	pTechAlarmHandling = new CTechnicalAlarmHandling();
	/* Obtain the Reading Alarm handling pointer */
	pReadingAlarmHandling = new CReadingAlarmHandling();
	/* Obtain the Glide Handling pointer, TSM buffer */
	pGlideHandling     = new CGlideHandling();

	/* Obtain the Miscellaneous handling pointer, like System Heather status,
	   RT attribute, etc */
	pMiscHandling      = new MiscHandling();

	m_PPCmdDetail.RemoveAll();	//lhc - 22/09

	pUMHandling      =  new CUMHandling();

	pVmsHandling = VmsHandling::getInstance();
	log.InsertLog("Corba", "CIWApp::GetMiddleClassPointer", "end.");
}

/*************************************************************************
 *
 * GetCurrentIWName()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * Cstring             - Current IW Name
 *
 * Description:
 *  This function to get the current IW Name (Computer Name)
 *
 ************************************************************************/
CString CIWApp::GetCurrentIWName()
{
	char machineName[100];
	unsigned long machineNameSize = 100;
	::GetComputerName(machineName, &machineNameSize);
	wKStnId = machineName;

	wKStnId.MakeLower();
	return wKStnId;
}

/*************************************************************************
 *
 * LoadBackgroundBMP()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *  This function will load Backgorund BMP file.
 *
 ************************************************************************/
void CIWApp::LoadBackgroundBMP()
{
	hBmp = LoadBitmap(AfxGetInstanceHandle(), MAKEINTRESOURCE(IDB_BM_IW_BACKGROUD));
	if (hBmp == NULL)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Bitmap could not be loaded !";
		Dlg.m_sTitle ="Error";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	HWND hMain = m_pMainWnd->GetWindow(GW_CHILD)->GetSafeHwnd();
	pfnOldWndProc = (WNDPROC)GetWindowLong(hMain, GWL_WNDPROC);
	LONG lLong=SetWindowLong(hMain, GWL_WNDPROC, (long)pfnNewWndProc);
}

/*************************************************************************
 *
 * LaunchFBNameServer()
 *
 * Parameters:
 *
 * LPVOID pParam     - A 32-bit pointer to a unspcified type
 *
 * Return Value:
 *
 * UNIT              - Thread return value 1 success, 0:failed
 *
 * Description:
 *  This function launch Fallback Name server
 *
 ************************************************************************/
UINT CIWApp::LaunchFBNameServer(LPVOID pParam)
{
	char szFilePath[MAX_DIRECTORYNAME];

	CMainFrame *pThis = (CMainFrame *) pParam;
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	//before MainFrame is shown up, launch the IW - GIS program
	STARTUPINFO siStartInfo;

	pApp->hJobNameServer = CreateJobObject(NULL,"NameServer");

	int nDirPos = pApp->pNameServerPath.ReverseFind('/');
	CString pFBNameServerDir = pApp->pNameServerPath.Left(pApp->pNameServerPath.GetLength()- nDirPos);
	CString sCmdLine = pApp->pNameServerPath + " " + pThis->m_namingServerPort;

	GetCurrentDirectory(MAX_DIRECTORYNAME, szFilePath);

	SetCurrentDirectory(pFBNameServerDir);

	// Set up members of the PROCESS_INFORMATION structure.

	ZeroMemory( &(pApp->FBNameServerpiProcInfo), sizeof(PROCESS_INFORMATION) );

	// Set up members of the STARTUPINFO structure.

	ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	siStartInfo.cb = sizeof(STARTUPINFO);
	CIWErrorLog log;
	log.Trace("LaunchFBNameServer", sCmdLine);

	BOOL bRes =
		CreateProcess(pApp->pNameServerPath,
				sCmdLine.GetBuffer(256),
				NULL,
				NULL,
				FALSE,
				0,             // creation flags
				NULL,          // use parent's environment
				NULL,          // use parent's current directory
				&siStartInfo,  // STARTUPINFO pointer
				&(pApp->FBNameServerpiProcInfo));  // receives PROCESS_INFORMATION );

	if (bRes == TRUE)
	{
		pThis->iThreadRetVal = 1;
		pApp->hFBNameSever = pApp->FBNameServerpiProcInfo.hProcess;

		AssignProcessToJobObject(pApp->hJobNameServer,pApp->hFBNameSever);
	}
	else
	{
		int err_no = GetLastError();
		pThis->iThreadRetVal = 0;
	}

	SetCurrentDirectory(szFilePath);

	return pThis->iThreadRetVal;
}

/*************************************************************************
 *
 * LaunchFBOIE()
 *
 * Parameters:
 *
 * LPVOID pParam     - A 32-bit pointer to a unspcified type
 *
 * Return Value:
 *
 * UNIT              - Thread return value 1 success, 0:failed
 *
 * Description:
 *  This function launch Fallback OIE
 *
 ************************************************************************/
UINT CIWApp::LaunchFBOIE(LPVOID pParam)
{
	char szFilePath[MAX_DIRECTORYNAME];

	//before MainFrame is shown up, launch the IW - GIS program
	CMainFrame *pThis = (CMainFrame *) pParam;
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	CString sFBOIEPath, sCmdLine;
	sFBOIEPath = _T("");
	sCmdLine = "";
	bool hasIp = false;

	switch(pApp->nPreMode)
	{
		case PLATFORM_MODE:
			sFBOIEPath = pApp->pOIE_EMAS_Path;
			break;
		case FALLBACK_MODE:
			sFBOIEPath = pApp->pOIE_EMAS_Path_Prev;
			break;
	}

	STARTUPINFO siStartInfo;

	pApp->hJobOIE = CreateJobObject(NULL,"OIE");

	int nDirPos = sFBOIEPath.ReverseFind('/');
	CString pFBOIEDir = sFBOIEPath.Left(sFBOIEPath.GetLength()- nDirPos);
	/*****************************/
	//new fallback
	if (pThis->m_sshIp != "")
	{
		hasIp = true;
		sCmdLine = sFBOIEPath + " " + pThis->m_sshIp + " " + pThis->m_sshUserName + " " + pThis->m_sshPassword + " " + pThis->m_namingServerPort;
	}
	/*****************************/
 
	GetCurrentDirectory(MAX_DIRECTORYNAME, szFilePath);

	SetCurrentDirectory(pFBOIEDir);

	// Set up members of the PROCESS_INFORMATION structure.

	ZeroMemory( &(pApp->FBOIEpiProcInfo), sizeof(PROCESS_INFORMATION) );

	// Set up members of the STARTUPINFO structure.

	ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	siStartInfo.cb = sizeof(STARTUPINFO);

	BOOL bRes =
		CreateProcess(sFBOIEPath,
				hasIp?sCmdLine.GetBuffer(256):NULL,
				NULL,
				NULL,
				FALSE,
				0,             // creation flags
				NULL,          // use parent's environment
				NULL,          // use parent's current directory
				&siStartInfo,  // STARTUPINFO pointer
				&(pApp->FBOIEpiProcInfo));  // receives PROCESS_INFORMATION );

	if (bRes == TRUE)
	{
		pThis->iThreadRetVal = 1;
		pApp->hFBOIE = pApp->FBOIEpiProcInfo.hProcess;

		AssignProcessToJobObject(pApp->hJobOIE,pApp->hFBOIE);
	}
	else
	{
		pThis->iThreadRetVal = 0;
		int err_no = GetLastError();
	}

	SetCurrentDirectory(szFilePath);

	return pThis->iThreadRetVal;
}

/*************************************************************************
 *
 * LaunchFBEMASInf()
 *
 * Parameters:
 *
 * LPVOID pParam     - A 32-bit pointer to a unspcified type
 *
 * Return Value:
 *
 * UNIT              - Thread return value 1 success, 0:failed
 *
 * Description:
 *  This function launch Fallback Emas
 *
 ************************************************************************/
UINT CIWApp::LaunchFBEMASInf(LPVOID pParam)
{
	char		szFilePath[MAX_DIRECTORYNAME];

	CMainFrame *pThis = (CMainFrame *) pParam;
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	//before MainFrame is shown up, launch the IW - GIS program
	STARTUPINFO siStartInfo;

	// Set up members of the PROCESS_INFORMATION structure.
	pApp->hJobEMASIntf = CreateJobObject(NULL,"EMASIntf");

	int nDirPos = pApp->pFBEMASInf_Path.ReverseFind('/');
	CString pFBEMASInfDir = pApp->pFBEMASInf_Path.Left(pApp->pFBEMASInf_Path.GetLength()- nDirPos);

	GetCurrentDirectory(MAX_DIRECTORYNAME, szFilePath);
	SetCurrentDirectory(pFBEMASInfDir);

	ZeroMemory( &(pApp->FBEMASIntfpiProcInfo), sizeof(PROCESS_INFORMATION) );

	// Set up members of the STARTUPINFO structure.

	ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	siStartInfo.cb = sizeof(STARTUPINFO);

	BOOL bRes =
		CreateProcess(pApp->pFBEMASInf_Path,
				NULL,
				NULL,
				NULL,
				FALSE,
				0,             // creation flags
				NULL,          // use parent's environment
				NULL,          // use parent's current directory
				&siStartInfo,  // STARTUPINFO pointer
				&(pApp->FBEMASIntfpiProcInfo));  // receives PROCESS_INFORMATION );

	if (bRes == TRUE)
	{
		pThis->iThreadRetVal = 1;
		pApp->hFBEmasInf = pApp->FBEMASIntfpiProcInfo.hProcess;

		AssignProcessToJobObject(pApp->hJobEMASIntf,pApp->hFBEmasInf);
	}
	else
	{
		pThis->iThreadRetVal = 0;
		int err_no = GetLastError();
	}

	SetCurrentDirectory(szFilePath);

	return pThis->iThreadRetVal;
}

/*************************************************************************
 *
 * LaunchFBEMASInf2()
 *
 * Parameters:
 *
 * LPVOID pParam     - A 32-bit pointer to a unspcified type
 *
 * Return Value:
 *
 * UNIT              - Thread return value 1 success, 0:failed
 *
 * Description:
 *  This function launch Fallback Emas 2
 *
 ************************************************************************/
UINT CIWApp::LaunchFBEMASInf2(LPVOID pParam)
{
	CMainFrame *pThis = (CMainFrame *) pParam;
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	char		szFilePath[MAX_DIRECTORYNAME];

	//before MainFrame is shown up, launch the IW - GIS program
	STARTUPINFO siStartInfo;

	// Set up members of the PROCESS_INFORMATION structure.
	pApp->hJobEMASIntf2 = CreateJobObject(NULL,"EMASIntf2");

	GetCurrentDirectory(MAX_DIRECTORYNAME, szFilePath);
	SetCurrentDirectory(pApp->pFBInterface2Dir);

	ZeroMemory( &(pApp->FBEMASIntf2piProcInfo), sizeof(PROCESS_INFORMATION) );

	// Set up members of the STARTUPINFO structure.

	ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	siStartInfo.cb = sizeof(STARTUPINFO);
	//set the flags to tell application to use the startup info
	siStartInfo.dwFlags = STARTF_USESHOWWINDOW;
	//set the window hide options.
	siStartInfo.wShowWindow = SW_HIDE;

	/*****************************/
	//new fallback
	CString sCmdLine = pApp->pFBEMASInf2_Path + " " + pThis->m_namingServerIp + ":" + pThis->m_namingServerPort;
	/*****************************/

	BOOL bRes =
		CreateProcess(pApp->pFBEMASInf2_Path,
				sCmdLine.GetBuffer(256),
				NULL,
				NULL,
				FALSE,
				0,             // creation flags
				NULL,          // use parent's environment
				NULL,          // use parent's current directory
				&siStartInfo,  // STARTUPINFO pointer
				&(pApp->FBEMASIntf2piProcInfo));  // receives PROCESS_INFORMATION );

	if (bRes == TRUE)
	{
		pThis->iThreadRetVal = 1;
		pApp->hFBEmasInf2 = pApp->FBEMASIntf2piProcInfo.hProcess;

		AssignProcessToJobObject(pApp->hJobEMASIntf2,pApp->hFBEmasInf2);
	}
	else
	{
		pThis->iThreadRetVal = 0;
		int err_no = GetLastError();
	}

	SetCurrentDirectory(szFilePath);

	return pThis->iThreadRetVal;
}

/*************************************************************************
 *
 * LaunchFBGLIDEInf()
 *
 * Parameters:
 *
 * LPVOID pParam     - A 32-bit pointer to a unspcified type
 *
 * Return Value:
 *
 * UNIT              - Thread return value 1 success, 0:failed
 *
 * Description:
 *  This function launch Fallback GLIDE
 *
 ************************************************************************/
UINT CIWApp::LaunchFBGLIDEInf(LPVOID pParam)
{
	char szFilePath[MAX_DIRECTORYNAME];

	CMainFrame *pThis = (CMainFrame *) pParam;
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	//before MainFrame is shown up, launch the IW - GIS program
	STARTUPINFO siStartInfo;

	pApp->hJobGLIDEIntf = CreateJobObject(NULL,"GLIDEIntf");
	// Set up members of the PROCESS_INFORMATION structure.

	int nDirPos = pApp->pFBGLIDEInf_Path.ReverseFind('/');
	CString pFBGlideDir = pApp->pFBGLIDEInf_Path.Left(pApp->pFBGLIDEInf_Path.GetLength()- nDirPos);

	GetCurrentDirectory(MAX_DIRECTORYNAME, szFilePath);

	SetCurrentDirectory(pFBGlideDir);

	ZeroMemory( &(pApp->FBGLIDEIntfpiProcInfo), sizeof(PROCESS_INFORMATION) );

	// Set up members of the STARTUPINFO structure.

	ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	siStartInfo.cb = sizeof(STARTUPINFO);

	BOOL bRes =
		CreateProcess(pApp->pFBGLIDEInf_Path,
				NULL,
				NULL,
				NULL,
				FALSE,
				0,             // creation flags
				NULL,          // use parent's environment
				NULL,          // use parent's current directory
				&siStartInfo,  // STARTUPINFO pointer
				&(pApp->FBGLIDEIntfpiProcInfo));  // receives PROCESS_INFORMATION );

	if (bRes == TRUE)
	{
		pThis->iThreadRetVal = 1;
		pApp->hFBGlideInf = pApp->FBGLIDEIntfpiProcInfo.hProcess;

		AssignProcessToJobObject(pApp->hJobGLIDEIntf,pApp->hFBGlideInf);
	}
	else
	{
		pThis->iThreadRetVal = 0;
		int err_no = GetLastError();
	}

	SetCurrentDirectory(szFilePath);

	return pThis->iThreadRetVal;
}

/*************************************************************************
 *
 * LaunchFBSTInf()
 *
 * Parameters:
 *
 * LPVOID pParam     - A 32-bit pointer to a unspcified type
 *
 * Return Value:
 *
 * UNIT              - Thread return value 1 success, 0:failed
 *
 * Description:
 *  This function launch Fallback ST
 *
 ************************************************************************/
UINT CIWApp::LaunchFBSTInf(LPVOID pParam)
{
	char		szFilePath[MAX_DIRECTORYNAME];

	CMainFrame *pThis = (CMainFrame *) pParam;
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	//before MainFrame is shown up, launch the IW - GIS program
	STARTUPINFO siStartInfo;

	pApp->hJobSTIntf = CreateJobObject(NULL,"STIntf");
	// Set up members of the PROCESS_INFORMATION structure.

	int nDirPos = pApp->pFBSTInf_Path.ReverseFind('/');
	CString pFBSTDir = pApp->pFBSTInf_Path.Left(pApp->pFBSTInf_Path.GetLength()- nDirPos);

	GetCurrentDirectory(MAX_DIRECTORYNAME, szFilePath);

	SetCurrentDirectory(pFBSTDir);

	ZeroMemory( &(pApp->FBSTIntfpiProcInfo), sizeof(PROCESS_INFORMATION) );

	// Set up members of the STARTUPINFO structure.

	ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	siStartInfo.cb = sizeof(STARTUPINFO);

	BOOL bRes =
		CreateProcess(pApp->pFBSTInf_Path,
				NULL,
				NULL,
				NULL,
				FALSE,
				0,             // creation flags
				NULL,          // use parent's environment
				NULL,          // use parent's current directory
				&siStartInfo,  // STARTUPINFO pointer
				&(pApp->FBSTIntfpiProcInfo));  // receives PROCESS_INFORMATION );

	if (bRes == TRUE)
	{
		pThis->iThreadRetVal = 1;
		pApp->hFBSTInf = pApp->FBSTIntfpiProcInfo.hProcess;

		AssignProcessToJobObject(pApp->hJobSTIntf,pApp->hFBSTInf);
	}
	else
	{
		pThis->iThreadRetVal = 0;
		int err_no = GetLastError();
	}

	SetCurrentDirectory(szFilePath);

	return pThis->iThreadRetVal;
}

/*************************************************************************
 *
 * LaunchFBMonitoring()
 *
 * Parameters:
 *
 * LPVOID pParam     - A 32-bit pointer to a unspcified type
 *
 * Return Value:
 *
 * UNIT              - Thread return value 1 success, 0:failed
 *
 * Description:
 *  This function launch Fallback Monitoring
 *
 ************************************************************************/
UINT CIWApp::LaunchFBMonitoring(LPVOID pParam)
{
	char szFilePath[MAX_DIRECTORYNAME];

	CMainFrame *pThis = (CMainFrame *) pParam;
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	//before MainFrame is shown up, launch the IW - GIS program
	STARTUPINFO siStartInfo;

	pApp->hJobMonitoring = CreateJobObject(NULL,"Monitoring");
	// Set up members of the PROCESS_INFORMATION structure.

	int nDirPos = pApp->pFBMonitoring_Path.ReverseFind('/');
	CString pFBMonDir = pApp->pFBMonitoring_Path.Left(pApp->pFBGLIDEInf_Path.GetLength()- nDirPos);

	GetCurrentDirectory(MAX_DIRECTORYNAME, szFilePath);

	SetCurrentDirectory(pFBMonDir);

	ZeroMemory( &(pApp->FBMonitoringfpiProcInfo), sizeof(PROCESS_INFORMATION) );

	// Set up members of the STARTUPINFO structure.

	ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	siStartInfo.cb = sizeof(STARTUPINFO);

	BOOL bRes =
		CreateProcess(pApp->pFBMonitoring_Path,
				NULL,
				NULL,
				NULL,
				FALSE,
				0,             // creation flags
				NULL,          // use parent's environment
				NULL,          // use parent's current directory
				&siStartInfo,  // STARTUPINFO pointer
				&(pApp->FBMonitoringfpiProcInfo));  // receives PROCESS_INFORMATION );

	if (bRes == TRUE)
	{
		pThis->iThreadRetVal = 1;
		pApp->hFBMonitoring = pApp->FBMonitoringfpiProcInfo.hProcess;

		AssignProcessToJobObject(pApp->hJobMonitoring,pApp->hFBMonitoring);
	}
	else
	{
		pThis->iThreadRetVal = 0;
		int err_no = GetLastError();
	}

	SetCurrentDirectory(szFilePath);

	return pThis->iThreadRetVal;
}

/*************************************************************************
 *
 * StartCorbaService()
 *
 * Parameters:
 *
 * Return Value:
 *
 *
 * Description:
 *  This function will start Corba service and launch GIS
 *
 ************************************************************************/
void CIWApp::StartCorbaService()
{
	if (sLaunchGIS.CompareNoCase("Yes") == 0)
	{
		LaunchGIS();
	}

	LaunchIWCorba();
	// Load IR Label Data
	//	LoadLabelData();
	//	GetMiddleClassPointer();
	//	InitLocDbData();
}

/*************************************************************************
 *
 * ReadPrevModeConfig()
 *
 * Parameters:
 *
 * Return Value:
 *
 * int             - 0 if prev mode is Platform , 1 otherwise
 *
 * Description:
 *   This function open and read the Prev-Mode config file
 *
 ************************************************************************/
int CIWApp::ReadPrevModeConfig()
{
	CConfigFile m_PreModeConfigFile;
	_bstr_t m_sPreviousMode;
	CString		strFile, sTemp, sPrevMode;

	CString m_ParamFile = "PrevMode.cfg";

	if (!m_PreModeConfigFile.SetConfigFile(m_ParamFile))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Set [PrevMode.cfg] Config File";
		Dlg.DoModal();
		return false;
	}

	if (!m_PreModeConfigFile.GetTagValue("[Previous Mode]", m_sPreviousMode))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [Previous Mode],please check the PrevMode.cfg file.";
		Dlg.DoModal();
		return false;
	}

	sPrevMode = (char*) m_sPreviousMode;

	sTemp = sPrevMode;
	sTemp.TrimRight();
	if (sTemp.CompareNoCase("Platform") == 0)
		return 0;
	else
		return 1;
}

/*************************************************************************
 *
 * WritePrevModeConfig()
 *
 * Parameters:
 *
 * int   nMode          - 0 if prev mode is Platform , 1 otherwise
 * Return Value:
 *
 *
 * Description:
 *   This function open and write the Prev-Mode config file
 *
 ************************************************************************/
void CIWApp::WritePrevModeConfig(int nMode)
{
	CConfigFile m_PreModeConfigFile;
	_bstr_t m_sPreviousMode;
	CString		strFile, sTemp, sPrevMode;

	if (nMode == 0){
		sPrevMode = "Platform";
	}
	else{
		sPrevMode = "Fallback";
	}

	CString m_ParamFile = "PrevMode.cfg";

	if (!m_PreModeConfigFile.SetConfigFile(m_ParamFile))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Set <PrevMode.cfg> Config File";
		Dlg.DoModal();
		return;
	}

	if (!m_PreModeConfigFile.SetTagValue("[Previous Mode]", sPrevMode))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [Previous Mode] value,please check whether the <PrevMode.cfg> file exists.";
		Dlg.DoModal();
		return;
	}
}

void CAboutDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}

void CAboutDlg::OnOK()
{
	// TODO: Add extra validation here
	CDialog::OnOK();
}

/*************************************************************************
 *
 * GetCurrentIWPath()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * Cstring             - Current IW path
 *
 * Description:
 *  This function to get the current IW Path
 *
 ************************************************************************/
CString CIWApp::GetCurrentIWPath()
{
	char buf[MAX_PATH];
	CString sPath;
	DWORD dRes = GetModuleFileName(NULL, buf, MAX_PATH);         // size of buffer
	sPath = buf;

	int nPos = sPath.ReverseFind('\\');
	sPath = sPath.Left(nPos);

	CString sLogPath = sPath +"\\Log";
	CreateDirectory(sLogPath, NULL);

	return sPath;
}

/*************************************************************************
 *
 * GetMaximumTechAlarmSel()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * int             - Maximum number  TechAlarm selected
 *
 * Description:
 *  This function to get the Maximum number  TechAlarm selected.
 *
 ************************************************************************/
int CIWApp::GetMaximumTechAlarmSel()
{
	return iMaximumTechAlarm;
}

/*************************************************************************
 *
 * GetOPEAlarmInterval()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * int             - Interval of Alarm operation
 *
 * Description:
 *  This function to get the Interval of Alarm operation
 *
 ************************************************************************/
int CIWApp::GetOPEAlarmInterval()
{
	return iOPEAlarmInterval;
}

/*************************************************************************
 *
 * CompactAccessDB()
 *
 * Parameters:
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *  This function will compact a MS access DB when current mode is Fallback
 *
 ************************************************************************/

void CIWApp::CompactAccessDB()
{
	try
	{
		CString csSourceConnection;
		CString csDestConnection;

		CString m_csPassWd,m_csSourcePath, m_csTempPath;
		m_csPassWd = "tt0103";
		m_csSourcePath = CGlobeVar::CCM_PATH + "Fallback_Conf.mdb";
		m_csTempPath = CGlobeVar::CCM_PATH + "Temp.mdb";
		CoInitialize(0);

		csSourceConnection.Format("Provider=Microsoft.Jet.OLEDB.4.0;Data Source=%s;Jet OLEDB:Database password=%s",m_csSourcePath,m_csPassWd);

		if(m_csSourcePath.IsEmpty())
		{
			//	MessageBox("Please provide valid access data source path","Compact Access Database",MB_ICONINFORMATION);
			return;
		}
		csDestConnection.Format("Provider=Microsoft.Jet.OLEDB.4.0;Data Source=%s;Jet OLEDB:Database password=%s",m_csTempPath,m_csPassWd);

		JRO::IJetEnginePtr jet(__uuidof(JRO::JetEngine));

		BeginWaitCursor();
		jet->CompactDatabase(csSourceConnection.AllocSysString(),csDestConnection.AllocSysString());
		EndWaitCursor();

		BOOL res = DeleteFile(m_csSourcePath);
		if (res == FALSE)
		{
			CString sMsg;
			sMsg.Format("Delete File, Error Code : %d", GetLastError());
			log.InsertExceptionError(_T("CIWApp::CompactAccessDB()"), sMsg);
		}

		res = CopyFile(m_csTempPath, m_csSourcePath, FALSE); //overwrite the file
		if (res == FALSE)
		{
			CString sMsg;
			sMsg.Format("Copy File, Error Code : %d", GetLastError());
			log.InsertExceptionError(_T("CIWApp::CompactAccessDB()"), sMsg);
		}

		res  = DeleteFile(m_csTempPath);
		if (res == FALSE)
		{
			CString sMsg;
			sMsg.Format("Copy File, Error Code : %d", GetLastError());
			log.InsertExceptionError(_T("CIWApp::CompactAccessDB()"), sMsg);
		}
		CoUninitialize();
	}
	catch(_com_error &e)
	{
		CString csError;
		csError =(LPCTSTR) e.Description();
	}
}

/*************************************************************************
 *
 * KillGIS()
 *
 * Parameters:
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *  This function will call KillGis.bat to  kill ArcGis process from system
 *
 ************************************************************************/
void CIWApp::KillGIS()
{
	//CString sIWPath = GetCurrentIWPath();
	CString sIWPath = m_sIWPath;
	CString sExe;
	sExe.Format("%s%\\KillGis.bat", sIWPath);
	long nRes = WinExec(sExe, SW_HIDE);
	//	if (nRes <=31)
	//		WriteLog();
}

/*************************************************************************
 *
 * SetSendMsgToGIS()
 *
 * Parameters:
 *
 * bool bFlag:        -True if need to send , false not to do otherwise
 *
 * Return Value:
 *
 * void
 *
 * Description:
 * This function set the flag,
 * whether send rt attribute, pmcs, los, speed to gis
 *
 ************************************************************************/
void CIWApp::SetSendMsgToGIS(bool bFlag)
{
	bSendMsgToGIS = bFlag;
}

/*************************************************************************
 *
 * GetSendMsgToGIS()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * bool           - True if need to send , false not to do otherwise
 *
 * Description:
 * this function get the flag,
 * whether send rt attribute, pmcs, los, speed to gis
 *
 ************************************************************************/
bool CIWApp::GetSendMsgToGIS() const
{
	return bSendMsgToGIS;
}

/*************************************************************************
 *
 * SetLoginStatus()
 *
 * Parameters:
 *
 * bool bFlag:        -True if login , false logour
 *
 * Return Value:
 *
 * void
 *
 * Description:
 * if user login, set log in status to true
 * else user logout,set log in status to false
 *
 ************************************************************************/
void CIWApp::SetLoginStatus(bool bFlag)
{
	bLogin = bFlag;
}

/*************************************************************************
 *
 * GetLoginStatus()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * bool           -True if login , false otherwise
 *
 * Description:
 * return true means user already login
 * return false means user log out or does not log in
 *
 ************************************************************************/
bool CIWApp::GetLoginStatus() const
{
	return bLogin;
}

/*************************************************************************
 *
 * ReadInstanceConfig()
 *
 * Parameters:
 *
 * Return Value:
 *
 * int             - 1 if need instance control , 0 otherwise
 *
 * Description:
 *   This function open and read the instance config file
 *   01/03/2006
 ************************************************************************/
int CIWApp::ReadInstanceConfig()
{
	CConfigFile cfgInstanceConfigFile;
	_bstr_t _sInstance;
	CString		strFile, sTemp, s_Instance;

	CString s_ParamFile ;
	s_ParamFile.Format(CGlobeVar::CCM_PATH + "IWInstance.cfg");;

	if (!cfgInstanceConfigFile.SetConfigFile(s_ParamFile))
	{
		//IWErrorMsgDlg Dlg;
		//Dlg.m_sMsg = "Cannot read [IWInstance.cfg] Config File";
		//Dlg.DoModal();
		return false;
	}

	if (!cfgInstanceConfigFile.GetTagValue("[IW Instance]", _sInstance))
	{
		//IWErrorMsgDlg Dlg;
		//Dlg.m_sMsg = "Cannot Get [IW Instance],please check the IWInstance.cfg file.";
		//Dlg.DoModal();
		return false;
	}

	s_Instance = (char*) _sInstance;

	sTemp = s_Instance;
	sTemp.TrimRight();
	if (sTemp.CompareNoCase("0") == 0)
		return 0;
	else
		return 1;
}

/*************************************************************************
 *
 * WriteInstanceConfig()
 *
 * Parameters:
 *
 * int   nInstance         - 1 if need instance control , 0 otherwise
 * Return Value:
 *
 *
 * Description:
 *   This function  write the IW Instance  config file
 *   01/03/2006
 ************************************************************************/
void CIWApp::WriteInstanceConfig(int nInstance)
{
	CConfigFile cfgInstanceConfigFile;;

	CString		s_Instance;

	if (nInstance == 0){
		s_Instance = "0";
	}
	else{
		s_Instance = "1";
	}

	CString s_ParamFile ;
	s_ParamFile.Format(CGlobeVar::CCM_PATH + "IWInstance.cfg");

	if (!cfgInstanceConfigFile.SetConfigFile(s_ParamFile))
	{
		//IWErrorMsgDlg Dlg;
		//Dlg.m_sMsg = "Cannot Set <IWInstance.cfg> Config File";
		//Dlg.DoModal();
		return;
	}

	if (!cfgInstanceConfigFile.SetTagValue("[IW Instance]", s_Instance))
	{
		//IWErrorMsgDlg Dlg;
		//Dlg.m_sMsg = "Cannot Get [IW Instance] value,please check whether the <IWInstance.cfg> file exists.";
		//Dlg.DoModal();
		return;
	}
}

int CIWApp::GetClearAlertInterval()
{
	return iClearAlertInterval;
}

int CIWApp::GetClearTechAlarmInterval()
{
	return iClearTechAlarmInterval;
}

int CIWApp::GetClearReadingAlarmInterval()
{
	return iClearReadingAlarmInterval;
}

int CIWApp::GetApplyInterval()
{
	return iApplyInterval;
}

/*************************************************************************
 *
 * CheckElapsedTiem()
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *
 * This function calculate the IW application running elapsed time and make it show
 * in dialog
 *
 ************************************************************************/
void CAboutDlg::CheckElapsedTime()
{
	CIWApp* pApp = (CIWApp*) AfxGetApp();
	CString strElapsed;
	CString sMsg;
	time_t tCurrentTime = CTime::GetCurrentTime().GetTime();
	long nTimeInterval;
	nTimeInterval = (long) tCurrentTime - (long) (pApp->m_tAppStartTime) ;

	long nHours = nTimeInterval / 3600;
	long nMinutes = nTimeInterval / 60 - (nHours * 60);
	long nSeconds = nTimeInterval % 60;

	strElapsed.Format ("%d:%02d:%02d", nHours, nMinutes, nSeconds);

	m_pElapsedTime->SetWindowText (strElapsed);

	long nLogoutHour = CTime::GetCurrentTime().GetHour() ;

	sMsg=_T("Windows System will NOT restart if you logout session now") ;

	if ( nTimeInterval >= (pApp->m_TimeInterval)*60*60)
	{
		if (nLogoutHour >= pApp->m_TimeRestart)
			sMsg=_T("Windows system will restart if you logout session now") ;
	}

	m_pRestartInfo->SetWindowText (sMsg);
}

void CAboutDlg::OnTimer(UINT nIDEvent)
{
	CheckElapsedTime();
	CDialog::OnTimer(nIDEvent);
}

BOOL CAboutDlg::DestroyWindow()
{
	KillTimer(m_nTimer);
	return CDialog::DestroyWindow();
}

void CAboutDlg::OnTestCongEnd() 
{
	CCongestionEndPtDlg dlg;
	dlg.DoModal();
}
