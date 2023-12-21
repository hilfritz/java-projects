// Simulation.cpp : Defines the class behaviors for the application.
//

#include "stdafx.h"
#include "Simulation.h"

#include "MainFrm.h"
#include "ChildFrm.h"
#include "SimulationDoc.h"
#include "SimulationView.h"
#include "DBDlg.h"
#include "SimPty.h"
#include "LinkDataCalib.h"
#include "DBConnect.h"
#include "Calibration.h"
#include "DataForOD.h"
#include "DataForCalib.h"
#include "GetOffset.h"
#include "ChgPasswd.h"
#include "Crypto.h"
#include "SimEnv.h"
#include "afx.h"
#include "AddActionValue.h"
#include "DlgActionValue.h"
#include "DlgMainActionMap.h"
#include "DlgFilterCentroids.h"
#include "DlgSetSignalCP.h"
#include "DlgUpdateNetwork.h"
#include "SocketServer.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

//////////////////////////////////////////////////////////////////////
//Static variables
//////////////////////////////////////////////////////////////////////
CSIMDevEngine* CSimulationApp::pDevEngine;
CSIMOpeEngine* CSimulationApp::pOpeEngine;
CSIMOpeSecEngine* CSimulationApp::pOpeSecEngine;
CLinkDataCalib* CSimulationApp::pLinkDataCalib;
CList<int,int> CSimulationApp::vtr_RealRepID_(1);
CList<int,int> CSimulationApp::vtr_SimRepID_(1);
CSimPty* CSimulationApp::pSimPty;

CTime CSimulationApp::dataStartTime_;
CTime CSimulationApp::dataEndTime_;
int CSimulationApp::sectDataInt_;
int CSimulationApp::pathDataInt_;
int CSimulationApp::detDataInt_;
int CSimulationApp::simResultID_;
int CSimulationApp::realResultID_;
int CSimulationApp::reqID_;
bool CSimulationApp::isMonitorAngThreadTerminated;

/////////////////////////////////////////////////////////////////////////////
// CSimulationApp

BEGIN_MESSAGE_MAP(CSimulationApp, CWinApp)
	//{{AFX_MSG_MAP(CSimulationApp)
	ON_COMMAND(ID_APP_ABOUT, OnAppAbout)
	ON_COMMAND(ID_RUNCALIB, OnRunCalib)
	ON_COMMAND(ID_DATAFOROD, OnDataForOD)
    ON_COMMAND(ID_DATAFORCALIB, OnDataForCalib)
	ON_COMMAND(ID_EXIT, OnExit)
	ON_COMMAND(ID_GETOFFSET, OnGetoffset)
	ON_COMMAND(IDD_RELOADPTY, OnReloadpty)
	ON_COMMAND(IDD_CHGPWD, OnChgPwd)
	ON_COMMAND(ID_OPERATION_UPDATENETWORK, OnOpeUpdateNetwork)
	ON_COMMAND(ID_OPERATION_ADDVMSACTION_IRTYPE, OnOperationAddvmsactionIrtype)
	ON_COMMAND(ID_OPERATION_ADDVMSACTION_IRVISIBILITY, OnOperationAddvmsactionIrvisibility)
	ON_COMMAND(ID_OPERATION_ADDVMSACTION_LUS, OnOperationAddvmsactionLus)
	ON_COMMAND(ID_OPERATION_ADDVMSACTION_TED, OnOperationAddvmsactionTed)
	ON_COMMAND(ID_OPERATION_ADDVMSACTION_TTD, OnOperationAddvmsactionTtd)
	ON_COMMAND(ID_DEVELOPMENT_ADDVMSACTION_IRTYPE, OnDevelopmentAddvmsactionIrtype)
	ON_COMMAND(ID_DEVELOPMENT_ADDVMSACTION_IRVISIBILITY, OnDevelopmentAddvmsactionIrvisibility)
	ON_COMMAND(ID_DEVELOPMENT_ADDVMSACTION_LUS, OnDevelopmentAddvmsactionLus)
	ON_COMMAND(ID_DEVELOPMENT_ADDVMSACTION_TED, OnDevelopmentAddvmsactionTed)
	ON_COMMAND(ID_DEVELOPMENT_ADDVMSACTION_TTD, OnDevelopmentAddvmsactionTtd)
	ON_COMMAND(ID_DEVELOPMENT_ADDVMSACTION_TID, OnDevelopmentAddvmsactionTid)
	ON_COMMAND(ID_DEVELOPMENT_ADDVMSACTION_TMD, OnDevelopmentAddvmsactionTmd)
	ON_COMMAND(ID_OPERATION_ADDVMSACTION_TID, OnOperationAddvmsactionTid)
	ON_COMMAND(ID_OPERATION_ADDVMSACTION_TMD, OnOperationAddvmsactionTmd)
	ON_COMMAND(ID_DEVELOPMENT_GETVMSASSOCLINKS, OnDevelopmentGetvmsassoclinks)
	ON_COMMAND(ID_DEVELOPMENT_EDITVMSACTIONMAP_LUS, OnDevelopmentEditvmsactionmapLus)
	ON_COMMAND(ID_DEVELOPMENT_EDITVMSACTIONMAP_TED, OnDevelopmentEditvmsactionmapTed)
	ON_COMMAND(ID_DEVELOPMENT_EDITVMSACTIONMAP_TID, OnDevelopmentEditvmsactionmapTid)
	ON_COMMAND(ID_DEVELOPMENT_EDITVMSACTIONMAP_TMD, OnDevelopmentEditvmsactionmapTmd)
	ON_COMMAND(ID_DEVELOPMENT_EDITVMSACTIONMAP_TTD, OnDevelopmentEditvmsactionmapTtd)
	ON_COMMAND(ID_OPERATION_EDITVMSACTIONMAP_LUS, OnOperationEditvmsactionmapLus)
	ON_COMMAND(ID_OPERATION_EDITVMSACTIONMAP_TED, OnOperationEditvmsactionmapTed)
	ON_COMMAND(ID_OPERATION_EDITVMSACTIONMAP_TID, OnOperationEditvmsactionmapTid)
	ON_COMMAND(ID_OPERATION_EDITVMSACTIONMAP_TMD, OnOperationEditvmsactionmapTmd)
	ON_COMMAND(ID_OPERATION_EDITVMSACTIONMAP_TTD, OnOperationEditvmsactionmapTtd)
	ON_COMMAND(ID_DEVELOPMENT_FILTERANDAGGREGATECENTROIDS, OnDevtFilterCentroids)
	ON_COMMAND(ID_DEVELOPMENT_UPDATENETWORK, OnDevelopmentUpdatenetwork)
	ON_COMMAND(ID_GENERATELPFILES, OnGenLPFiles)
	ON_COMMAND(ID_DEVT_SETSIGNALCONTROLPLANS, OnDevtSetSignalControlPlans)
	ON_COMMAND(ID_OPE_COLLECTHISTORICALSPDATA, OnOpeCollecthistoricalspdata)
	ON_COMMAND(ID_OPERATION_COMPUTEHISTORICALSP, OnOpeGenerateSPFiles)
	ON_COMMAND(ID_DEVT_EDITVMSACTION_AVMS, OnDevtEditvmsactionAvms)
	ON_COMMAND(ID_DEVT_EDITVMSACTION_EVMS, OnDevtEditvmsactionEvms)
	ON_COMMAND(ID_DEVT_EDITVMSACTION_TVMS, OnDevtEditvmsactionTvms)
	ON_COMMAND(ID_DEVT_EDITVMSACTION_VSL, OnDevtEditvmsactionVsl)
	ON_COMMAND(ID_DEVT_EDITVMSACTION_KPETID, OnDevtEditvmsactionKpetid)
	ON_COMMAND(ID_DEVT_EDITVMSASSOCLINKS_AVMSKPE, OnDevtEditvmsMapAvmskpe)
	ON_COMMAND(ID_DEVT_EDITVMSASSOCLINKS_EVMSKPE, OnDevtEditvmsMapEvmskpe)
	ON_COMMAND(ID_DEVT_EDITVMSASSOCLINKS_TIDKPE, OnDevtEditvmsMapTidkpe)
	ON_COMMAND(ID_DEVT_EDITVMSASSOCLINKS_TVMSKPE, OnDevtEditvmsMapTvmskpe)
	ON_COMMAND(ID_DEVT_EDITVMSASSOCLINKS_VSLKPE, OnDevtEditvmsMapVslkpe)
	ON_COMMAND(ID_OPE_EDITVMSACTION_AVMSKPE, OnOpeEditvmsactionAvmskpe)
	ON_COMMAND(ID_OPE_EDITVMSACTION_EVMSKPE, OnOpeEditvmsactionEvmskpe)
	ON_COMMAND(ID_OPE_EDITVMSACTION_TIDKPE, OnOpeEditvmsactionTidkpe)
	ON_COMMAND(ID_OPE_EDITVMSACTION_TVMSKPE, OnOpeEditvmsactionTvmskpe)
	ON_COMMAND(ID_OPE_EDITVMSACTION_VSLKPE, OnOpeEditvmsactionVslkpe)
	ON_COMMAND(ID_OPE_EDITVMSASSOCLINKS_AVMSKPE, OnOpeEditvmsMapAvmskpe)
	ON_COMMAND(ID_OPE_EDITVMSASSOCLINKS_EVMSKPE, OnOpeEditvmsMapEvmskpe)
	ON_COMMAND(ID_OPE_EDITVMSASSOCLINKS_TIDKPE, OnOpeEditvmsMapTidkpe)
	ON_COMMAND(ID_OPE_EDITVMSASSOCLINKS_TVMSKPE, OnOpeEditvmsMapTvmskpe)
	ON_COMMAND(ID_OPE_EDITVMSASSOCLINKS_VSLKPE, OnOpeEditvmsMapVslkpe)
	ON_COMMAND(ID_DEVT_EDITVMSASSOCLINKS_TFSKPE, OnDevtEditvmsassoclinksTfskpe)
	ON_COMMAND(ID_DEVT_EDITVMSASSOCLINKS_BARRIERKPE, OnDevtEditvmsassoclinksBarrierkpe)
	ON_COMMAND(ID_DEVT_EDITVMSASSOCLINKS_TLEDKPE, OnDevtEditvmsassoclinksTledkpe)
	ON_COMMAND(ID_DEVT_EDITVMSACTION_TLEDKPE, OnDevtEditvmsactionTledkpe)
	ON_COMMAND(ID_DEVT_EDITVMSACTION_TFSKPE, OnDevtEditvmsactionTfskpe)
	ON_COMMAND(ID_DEVT_EDITVMSACTION_BARRIERKPE, OnDevtEditvmsactionBarrierkpe)
	ON_COMMAND(ID_DEVT_EDITVMSASSOCLINKS_LUSKPE, OnDevtEditvmsassoclinksLuskpe)
	ON_COMMAND(ID_DEVT_EDITVMSACTION_LUSKPE, OnDevtEditvmsactionLuskpe)
	ON_COMMAND(ID_ABOUT, OnAppAbout)
	ON_COMMAND(ID_OPE_COLLECTHISTORICALSPDATA, OnOpeCollecthistoricalspdata)
	//}}AFX_MSG_MAP
	// Standard file based document commands
	ON_COMMAND(ID_FILE_NEW, CWinApp::OnFileNew)
	ON_COMMAND(ID_FILE_OPEN, CWinApp::OnFileOpen)
	// Standard print setup command
	ON_COMMAND(ID_FILE_PRINT_SETUP, CWinApp::OnFilePrintSetup)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSimulationApp construction

CSimulationApp::CSimulationApp()
{
	// TODO: add construction code here,
	// Place all significant initialization in InitInstance
}

/////////////////////////////////////////////////////////////////////////////
// The one and only CSimulationApp object

CSimulationApp theApp; // The one and only CSimulationApp object

/////////////////////////////////////////////////////////////////////////////
// CSimulationApp initialization

BOOL CSimulationApp::InitInstance()
{
	try{
	if (!InitATL())
		return FALSE;
	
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

	// Change the registry key under which our settings are stored.
	// TODO: You should modify this string to be something appropriate
	// such as the name of your company or organization.
	SetRegistryKey(_T("Local AppWizard-Generated Applications"));

	LoadStdProfileSettings();  // Load standard INI file options (including MRU)

	// Register the application's document templates.  Document templates
	//  serve as the connection between documents, frame windows and views.

	CMultiDocTemplate* pDocTemplate;
/*
	pDocTemplate = new CMultiDocTemplate(
		IDR_MAINFRAME,
		RUNTIME_CLASS(CSimulationDoc),
		RUNTIME_CLASS(CChildFrame), // custom MDI child frame
		RUNTIME_CLASS(CSimulationView));
*/
	pDocTemplate = new CMultiDocTemplate(
		IDR_SIMMENU,
		RUNTIME_CLASS(CSimulationDoc),
		RUNTIME_CLASS(CChildFrame), // custom MDI child frame
		RUNTIME_CLASS(CSimulationView));

	AddDocTemplate(pDocTemplate);

	// create main MDI Frame window
	CMainFrame* pMainFrame = new CMainFrame;
	//if (!pMainFrame->LoadFrame(IDR_MAINFRAME))
	
	if (!pMainFrame->LoadFrame(IDR_SIMMENU))
		return FALSE;
		
	pMainFrame->CreateLogWindow();
	m_pMainWnd = pMainFrame;

	// Parse command line for standard shell commands, DDE, file open
	CCommandLineInfo cmdInfo;
	cmdInfo.m_nShellCommand=CCommandLineInfo::FileNothing;

	ParseCommandLine(cmdInfo);

	// Dispatch commands specified on the command line
	if (!ProcessShellCommand(cmdInfo))
		return FALSE;
	
	// The main window has been initialized, so show and update it.
	pMainFrame->ShowWindow(m_nCmdShow);
	pMainFrame->UpdateWindow();	
	m_pMainWnd->SetWindowText("ITransport Simulation Module");

	//IMPORTANT - Must Init Sim Pty first, else cannot log msg
	pSimPty=new CSimPty();
	CLogger::writeLog(CLogger::DBG,"SimulationApp","InitInstance","Called...");
	//Must set to NA values so that we know this is the first time setting and not a change of env
	CSimPty::setCurrentSimEnv(CSimPty::NA_SIMENV);
	CSimPty::setCurrentPort(CSimPty::NA_SOCKPORT);

	//Set Sim Env
	CSimEnv simEnvDialog;
	simEnvDialog.DoModal();

	}
	catch(exception &e){
		TRACE(e.what());
		return FALSE;
	}
	catch(...){
		TRACE("Unknown error at InitInstance()");
		return FALSE;
	}
	return TRUE;
}//end InitInstance


/**
 * <p>Title: CAboutDlg/p>
 * <p>Description: Dialog showing Information About Simulation</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CAboutDlg : public CDialog
{
public:
	CAboutDlg();

// Dialog Data
	//{{AFX_DATA(CAboutDlg)
	enum { IDD = IDD_ABOUTBOX };
	//}}AFX_DATA

	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CAboutDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	//{{AFX_MSG(CAboutDlg)
		// No message handlers
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

CAboutDlg::CAboutDlg() : CDialog(CAboutDlg::IDD)
{
	//{{AFX_DATA_INIT(CAboutDlg)
	//}}AFX_DATA_INIT
}

void CAboutDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CAboutDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CAboutDlg, CDialog)
	//{{AFX_MSG_MAP(CAboutDlg)
		// No message handlers
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

// App command to run the dialog
void CSimulationApp::OnAppAbout()
{
	CAboutDlg aboutDlg;
	aboutDlg.DoModal();
}

// App command to run the dialog
void CSimulationApp::OnRunCalib()
{
	CCalibration calibDlg;
	calibDlg.DoModal();
}

void CSimulationApp::OnDataForOD()
{
	//Change in design, now users have choice of getting data from DB for OD adjust, not just from TM files
//	CDataForOD ODDataDlg;
//	ODDataDlg.DoModal();
	int option=AfxMessageBox("Do you wish to get link data from database for OD adjustment?\nIf not, link data will be retrieved from TM data files.",MB_ICONQUESTION|MB_YESNO);
	if(option==IDYES){
		bool isForCalib=false;
		CDataForCalib calibDataDlg;
		calibDataDlg.setGUIEnv(isForCalib);
		calibDataDlg.DoModal();
	}
	else{
		CDataForOD ODDataDlg;
		ODDataDlg.DoModal();
	}
}//end OnDataForOD

void CSimulationApp::OnDataForCalib()
{
	bool isForCalib=true;
	CDataForCalib calibDataDlg;
	calibDataDlg.setGUIEnv(isForCalib);
	calibDataDlg.DoModal();
}//OnDataForCalib


BOOL CSimulationApp::InitATL()
{
	m_bATLInited = TRUE;

	HRESULT hRes = ::CoInitialize(NULL);
	
    if(FAILED(hRes)) 
        return FALSE; 

	return TRUE;

}

/////////////////////////////////////////////////////////////////////////////
// CSimulationApp message handlers

//1 Set window title
//2 Disable the functions not applicable to this env
//3 Launch the appropriate Engines
void CSimulationApp::setupSimEnvironment(){
	CString msg;
	try{
		int curEnv=CSimPty::getCurrentSimEnv(); //Must be previously set at CSimEnv
		int startingPort=CSimPty::getStartingPort();
		CMenu* pMenu = m_pMainWnd->GetMenu();
		if (pMenu == NULL || pMenu->GetMenuItemCount() <= 0){
			throw exception("Unable to get MenuBar to set environment");
		}
		
		if(curEnv==CSimPty::ENV_OPE){
			if(startingPort==CSimPty::SOCK_SECPORT){//PSS
				m_pMainWnd->SetWindowText("Simulation Operation Engine (Primary Simulation Server)");
				msg.Format("For PSS:  Env=%d, Port=%d, launching SimOpeEngine ...",curEnv,startingPort);
				CLogger::writeLog(CLogger::DBG,"CSimulationApp","setupSimEnvironment",msg);
				
				//Enable/Disable functions.  Get the main window's menu
				pMenu->EnableMenuItem(0,MF_BYPOSITION|MF_ENABLED); //File
				pMenu->EnableMenuItem(1,MF_BYPOSITION|MF_ENABLED); //View
				pMenu->EnableMenuItem(2,MF_BYPOSITION|MF_ENABLED); //General
				pMenu->EnableMenuItem(3,MF_BYPOSITION|MF_ENABLED); //Operation
				pMenu->EnableMenuItem(4,MF_BYPOSITION|MF_DISABLED|MF_GRAYED); //Devt
				pMenu->EnableMenuItem(5,MF_BYPOSITION|MF_ENABLED); //Help
				// force a redraw of the menu bar
				m_pMainWnd->DrawMenuBar();

				launchSIMOpeEngine();
			}//PSS
			else if(startingPort==CSimPty::SOCK_PRIPORT){//SSS
				m_pMainWnd->SetWindowText("Simulation Operation Engine (Secondary Simulation Server)");
			
				//Enable/Disable functions.  Get the main window's menu
				pMenu->EnableMenuItem(0,MF_BYPOSITION|MF_ENABLED); //File
				pMenu->EnableMenuItem(1,MF_BYPOSITION|MF_ENABLED); //View
				pMenu->EnableMenuItem(2,MF_BYPOSITION|MF_ENABLED); //General
				pMenu->EnableMenuItem(3,MF_BYPOSITION|MF_ENABLED); //Operation enabled except the below sub items
				CMenu* subOpeMenu=pMenu->GetSubMenu(3);
				subOpeMenu->EnableMenuItem(0,MF_BYPOSITION|MF_DISABLED|MF_GRAYED); //Ope->Add VMS Action		
				subOpeMenu->EnableMenuItem(1,MF_BYPOSITION|MF_DISABLED|MF_GRAYED); //Ope->Edit VMS Action Map		
				subOpeMenu->EnableMenuItem(ID_OPE_COLLECTHISTORICALSPDATA,MF_BYCOMMAND  | MF_GRAYED); //Ope->Collect hist SP		
				subOpeMenu->EnableMenuItem(ID_OPERATION_COMPUTEHISTORICALSP,MF_BYCOMMAND | MF_GRAYED); //Ope->Generate SP files		
		
				pMenu->EnableMenuItem(4,MF_BYPOSITION|MF_DISABLED|MF_GRAYED); //Devt
				pMenu->EnableMenuItem(5,MF_BYPOSITION|MF_ENABLED); //Help
				// force a redraw of the menu bar
				m_pMainWnd->DrawMenuBar();

				//IMPORTANT - SimHo 20050901 2 designs.  First use socket to communcate
				if(CSimPty::getProperty("isUseSocketForSSS")=="true"){
					launchSIMOpeSecEngine();
				}
				else{//This one uses AngDirectClient to talk to SSS
					msg.Format("For SSS:  Env=%d, Port=%d, no need launch SimOpeSSSEngine ...",curEnv,startingPort);
					CLogger::writeLog(CLogger::DBG,"CSimulationApp","setupSimEnvironment",msg);
					//1 Start up the angserver  to be ready to receive jobs from PSS via AngDirectClient and python
					//2 Start a thread to monitor angserver status. If angserver is closed, restart
					startMonitorAngServerThread();
				}

			}// SSS
		}//OPE
		else if (curEnv==CSimPty::ENV_DEV){
			m_pMainWnd->SetWindowText("Simulation Development Engine (Online)");
			msg.Format("For AWS(Online):  Env=%d, Port=%d, launching SimDevEngine ...",curEnv,startingPort);
			CLogger::writeLog(CLogger::DBG,"CSimulationApp","setupSimEnvironment",msg);
			
			//Enable/Disable functions.  Get the main window's menu
			pMenu->EnableMenuItem(0,MF_BYPOSITION|MF_ENABLED); //File
			pMenu->EnableMenuItem(1,MF_BYPOSITION|MF_ENABLED); //View
			pMenu->EnableMenuItem(2,MF_BYPOSITION|MF_ENABLED); //General
			pMenu->EnableMenuItem(3,MF_BYPOSITION|MF_DISABLED|MF_GRAYED); //Operation
			pMenu->EnableMenuItem(4,MF_BYPOSITION|MF_ENABLED); //Devt
			pMenu->EnableMenuItem(5,MF_BYPOSITION|MF_ENABLED); //Help
			// force a redraw of the menu bar
			m_pMainWnd->DrawMenuBar();

			launchSIMDevEngine();
		}
		else if (curEnv==CSimPty::ENV_OFFLINE){
			m_pMainWnd->SetWindowText("Simulation Development Engine (Offline)");
			msg.Format("For AWS (Offline): Env=%d, Port=%d, no need launch SIM/IFM Corba interface ...",curEnv,startingPort);
			CLogger::writeLog(CLogger::DBG,"CSimulationApp","setupSimEnvironment",msg);

			//Enable/Disable functions.  Get the main window's menu
			pMenu->EnableMenuItem(0,MF_BYPOSITION|MF_ENABLED); //File
			pMenu->EnableMenuItem(1,MF_BYPOSITION|MF_ENABLED); //View
			pMenu->EnableMenuItem(2,MF_BYPOSITION|MF_ENABLED); //General
			pMenu->EnableMenuItem(3,MF_BYPOSITION|MF_DISABLED|MF_GRAYED); //Operation
			pMenu->EnableMenuItem(4,MF_BYPOSITION|MF_ENABLED); //Devt

//SimHo 20051125 Not working very well, Do not really need this anyway
//			CMenu* subDevMenu=pMenu->GetSubMenu(4);
//			subDevMenu->EnableMenuItem(5,MF_BYPOSITION|MF_DISABLED|MF_GRAYED); //Devt->Edit VMS Action		
//			subDevMenu->EnableMenuItem(6,MF_BYPOSITION|MF_DISABLED|MF_GRAYED); //Devt->Get VMS Assoc	
//			subDevMenu->EnableMenuItem(7,MF_BYPOSITION|MF_DISABLED|MF_GRAYED); //Devt->Edit VMS Action Map
			
			pMenu->EnableMenuItem(5,MF_BYPOSITION|MF_ENABLED); //Help
			// force a redraw of the menu bar
			m_pMainWnd->DrawMenuBar();

			//Can launch SDE but without the Corba interface
			launchSIMDevEngine();
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimApp","setupSimEnvironment",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimApp","setupSimEnvironment","Unknown exception");
	}
}//end setupSimEnvironment

//METHOD 1 : Worker thread
//IMPORTANT - no default blocking behaviour
bool CSimulationApp::startMonitorAngServerThread()
{
	CWinThread *sim_MainThread=NULL;
	isMonitorAngThreadTerminated=false;
	CLogger::writeLog(CLogger::DBG,"CSimApp","startMonitorAngServerThread","Starting thread .....");

	//Start Thread to wait for sim requests
	if (sim_MainThread != NULL)//Thread already exists
	{
		if(!(sim_MainThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::DBG,"CSimApp","startMonitorAngServerThread","Failed in resuming thread");
			sim_MainThread=NULL;
			return false;
		}
	}
	else{
		if(!(sim_MainThread=AfxBeginThread(thread_MonitorAngServer, NULL)))
		{
			CLogger::writeLog(CLogger::DBG,"CSimApp","startMonitorAngServerThread","Failed in starting thread...");
			sim_MainThread=NULL;
			return false;
		}
	}
	//Terminate properly
	sim_MainThread=NULL;
	return true;
}//startMonitorAngServerThread

//METHOD 1:  Process in worker thread. IMPORTANT - No Default Blocking Behaviour
UINT CSimulationApp::thread_MonitorAngServer(LPVOID pParameter)
{
	CString msg;
	BOOL bres=FALSE;

	while(isMonitorAngThreadTerminated==false){
		try{
			msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Enter Monitor AngServer Thread ^^^^^^^^^^^^^^^^^^^^^^^^^ ");
			CLogger::writeLog(CLogger::DBG,"CSimApp","thread_MonitorAngServer",msg);
			bres=startAngServerAtSSS();
		}
		catch(...)
		{
			CLogger::writeLog(CLogger::ERR,"CSimApp","thread_MonitorAngServer","Error with thread process");
			return 1;
		}
		//IMPORTANT - if angserver at SSS exits, must restart it
		msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Exit Monitor AngServerThread ^^^^^^^^^^^^^^^^^^^^^^^^^ ");
		CLogger::writeLog(CLogger::DBG,"CSimApp","thread_MonitorAngServer",msg);
	}//while thread not terminated

	//OUTSTANDING - good to kill angserver at this point, else got to do manually
	if(isMonitorAngThreadTerminated==true){
		msg.Format("Terminate Monitor AngServerThread ....... ");
		CLogger::writeLog(CLogger::DBG,"CSimApp","thread_MonitorAngServer",msg);
	}

	return 0;
}//thread_MonitorAngServer


BOOL CSimulationApp::startAngServerAtSSS()
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on AIMSUN home dir

	try{
		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle		= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength				= sizeof(sec_attrib);

		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
//		sprintf(cur_dir,"%s", CSimPty::FN_AIMSUN); //set to be ntwk specific so that Python script is generic
		sprintf(cur_dir,"%s", CSimPty::FD_SEC_NETWKDIR); //This will specify the current dir to execute the command

		//Either start a exe direct or bat. May be better to use bat so that it exits on exception 
		//instead of prompting a window that needs manual close
		//sprintf(command,"%s\\%s -app -port %d", CSimPty::FN_AIMSUN,CSimPty::FN_OPEPRI_CMD,SOCK_ANGSERVERPORT);
		sprintf(command,"%s\\angs.bat", CSimPty::FN_AIMSUN);

		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSimApp","startAngServerAtSSS",msg);

		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir,					// pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		//METHOD 1:  If not called within Timer, no blocking behaviour
		CLogger::writeLog(CLogger::DBG,"CSimApp","startAngServerAtSSS","Starting AIMSUN Server at SSS, wait for requests from PSS .....");

		//IMPORTANT - do not Timeout while waiting for Angserver to exit.  Must monitor infinetly
		//[5] Must Wait for AIMSUN to close before proceeding
//		int timeout=CSimPty::SIM_DURSEC*1000; //change to millised
		WaitForSingleObject(m_hProcess, INFINITE);
		CLogger::writeLog(CLogger::DBG,"CSimApp","startAngServerAtSSS","AIMSUN Server at SSS exited .... ");
				
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimApp","startAngServerAtSSS",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimApp","startAngServerAtSSS","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//startAngServerAtSSS()

/*REMOVE
void CSimulationApp::OnReadDb() 
{
// TODO: Add your command handler code here
 	CDBDlg dlg;
 	dlg.DoModal();	
}*/

//IMPORTANT - SIm Env set previously
void CSimulationApp::launchSIMOpeEngine()
{
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchSIMOpeEngine","Called...");
	pOpeEngine = new CSIMOpeEngine(); 
}//end launchSIMOpeEngine

//IMPORTANT - SIm Env set previously
void CSimulationApp::launchSIMOpeSecEngine()
{
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchSIMOpeSecEngine","Called...");
	pOpeSecEngine = new CSIMOpeSecEngine(); 
}//end launchSIMOpeSecEngine

//IMPORTANT - SIm Env set previously
void CSimulationApp::launchSIMDevEngine()
{
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchSIMDevEngine","Called...");
	pDevEngine = new CSIMDevEngine();
}

//Use Standard Process Call (CreateProcess) to launch FTP app
BOOL CSimulationApp::launchSecureFTPApplication()
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on AIMSUN home dir

	try{

		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength= sizeof(sec_attrib);



		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
		//IMPORTANT - must use starting port to judge bcos this is a user defined choice
		if(CSimPty::getStartingPort()==CSimPty::SOCK_SECPORT){  //PSS
//			sprintf(cur_dir,NULL);  //Can be NULL, will just be default dir of Simulation.exe
			int lastIndex=CSimPty::FN_FTP_PSS.ReverseFind('\\');
			sprintf(cur_dir,CSimPty::FN_FTP_PSS.Left(lastIndex+1));

			sprintf(command,CSimPty::FN_FTP_PSS);
		}
		else if(CSimPty::getStartingPort()==CSimPty::SOCK_PRIPORT){ //SSS
//			sprintf(cur_dir,NULL);  //Can be NULL, will just be default dir of Simulation.exe
			int lastIndex=CSimPty::FN_FTP_SSS.ReverseFind('\\');
			sprintf(cur_dir,CSimPty::FN_FTP_SSS.Left(lastIndex+1));

			sprintf(command,CSimPty::FN_FTP_SSS);
		}
		else{
			msg.Format("Unknown Port, cannot launch secureFTP.");
			CLogger::writeLog(CLogger::ERR,"CSimulationApp","launchSecureFTPApplication",msg);
			throw exception(msg);
		}
	
		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchSecureFTPApplication",msg);
		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir,	// pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		//METHOD 1:  If not called within Timer, no blocking behaviour
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchSecureFTPApplication","Waiting for FTP to complete......");

		//[5] Must Wait for AIMSUN to close before proceeding
		int timeout=CSimPty::FTPTIMEOUT*1000; //change to millised
		WaitForSingleObject(m_hProcess, timeout);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchSecureFTPApplication","FTP process completed.... ");
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","launchSecureFTPApplication",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","launchSecureFTPApplication","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//launchSecureFTPApplication()

//Use Standard Process Call (CreateProcess) to launch FTP app
BOOL CSimulationApp::launchGetVMSAssocLinks()
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on AIMSUN home dir

	try{

		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength= sizeof(sec_attrib);

//		sprintf(cur_dir,NULL);  //Can be NULL, will just be default dir of Simulation.exe
		int lastIndex=CSimPty::FN_GETVMSASSOCLINKS.ReverseFind('\\');
		sprintf(cur_dir,CSimPty::FN_GETVMSASSOCLINKS.Left(lastIndex+1));

		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
		//IMPORTANT - must use starting port to judge bcos this is a user defined choice
		sprintf(command,CSimPty::FN_GETVMSASSOCLINKS);
	
		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchGetVMSAssocLinks",msg);
		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir,	// pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		//METHOD 1:  If not called within Timer, no blocking behaviour
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchGetVMSAssocLinks","Waiting for GetVMSAssocLinks to complete......");

		//[5] Must Wait for Application to finish before proceeding
		int timeout=CSimPty::FTPTIMEOUT*3*1000; //change to millised
		WaitForSingleObject(m_hProcess, timeout);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchGetVMSAssocLinks","GetVMSAssocLinks completed.... ");
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","launchGetVMSAssocLinks",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","launchGetVMSAssocLinks","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//launchGetVMSAssocLinks()

//Use Standard Process Call (CreateProcess) to launch Simulation Stub: GlideSMDataGen
BOOL CSimulationApp::launchGlideSMDataGen()
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on home dir of bat file

	try{

		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength= sizeof(sec_attrib);

//		sprintf(cur_dir,NULL);  //Can be NULL, will just be default dir of Simulation.exe
		int lastIndex=CSimPty::FN_GLIDESMDATAGEN.ReverseFind('\\');
		sprintf(cur_dir,CSimPty::FN_GLIDESMDATAGEN.Left(lastIndex+1));
//		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchGlideSMDataGen",cur_dir);

		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
		//IMPORTANT - must use starting port to judge bcos this is a user defined choice
		sprintf(command,CSimPty::FN_GLIDESMDATAGEN);
	
		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchGlideSMDataGen",msg);
		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir, // pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		//METHOD 1:  If not called within Timer, no blocking behaviour
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchGlideSMDataGen","Waiting for process to complete......");

		//[5] Must Wait for Application to finish before proceeding
//		int timeout=CSimPty::FTPTIMEOUT*3*1000; //change to millised
		WaitForSingleObject(m_hProcess, INFINITE);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchGlideSMDataGen","Process completed.... ");
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","launchGlideSMDataGen",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","launchGlideSMDataGen","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//launchGlideSMDataGen()



/*REMOVE later
//After simulation run completed, compute error based on values stored in DB
void CSimulationApp::computeCalibErrorPathBased()
{	
	CString msg;
	try{
		msg.Format("StartDt=%s, EndDt=%s, SectDataInt=%d",dataStartTime_.Format("%d/%m/%Y %I:%M:%S"),dataEndTime_.Format("%d/%m/%Y %I:%M:%S"),sectDataInt_);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchSIMOpeEngine",msg);

		pLinkDataCalib->computeAveTTErrorPathBased(dataStartTime_,dataEndTime_,pathDataInt_,&vtr_SimRepID_,&vtr_RealRepID_);
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","computeCalibErrorPathBased",msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","computeCalibErrorPathBased",msg);
	}
	
}//end computeCalibErrorPathBased*/


int CSimulationApp::ExitInstance() 
{
	CString msg;
	try{
		if (pOpeEngine!=NULL){
			TRACE("[DBG][CSimulationApp][ExitInstance] Called to terminate SimOpeEngine\n");
//			msg.Format("Called to terminate SimOpeEngine");
//			CLogger::writeLog(CLogger::DBG,"CSimulationApp","ExitInstance",msg);
			pOpeEngine->terminateEngine(CSimPty::TERM_EXIT);
			delete pOpeEngine; //to prevent memory leak
		}
		if (pOpeSecEngine!=NULL){
			TRACE("[DBG][CSimulationApp][ExitInstance] Called to terminate SimOpeSecEngine\n");
//			msg.Format("Called to terminate SimOpeEngine");
//			CLogger::writeLog(CLogger::DBG,"CSimulationApp","ExitInstance",msg);
			pOpeSecEngine->terminateEngine(CSimPty::TERM_EXIT);
			delete pOpeSecEngine; //to prevent memory leak
		}
		if (pDevEngine!=NULL){
			TRACE("[DBG][CSimulationApp][ExitInstance] Called to terminate SimDevEngine\n");
//			msg.Format("Called to terminate SimDevEngine");
//			CLogger::writeLog(CLogger::DBG,"CSimulationApp","ExitInstance",msg);
			pDevEngine->terminateEngine(CSimPty::TERM_EXIT);
//			pDevEngine=NULL;  //Doesn't free up memory
			delete pDevEngine; //to prevent memory leak
		}
		if (pLinkDataCalib!=NULL){
			TRACE("[DBG][CSimulationApp][ExitInstance] Called to terminate pLinkDataCalib\n");
//			msg.Format("Called to terminate pLinkDataCalib");
//			CLogger::writeLog(CLogger::DBG,"CSimulationApp","ExitInstance",msg);
			pLinkDataCalib->endDBConnect();
			pLinkDataCalib->clearBuffer();
			pLinkDataCalib=NULL;
		}
		if(pSimPty!=NULL){
			pSimPty->clearBuffer();
//			pSimPty=NULL; 
			delete pSimPty; //to prevent memory leak
		}

		//IMPORTANT - detect memory leaks and print a statistics report
//		_CrtDumpMemoryLeaks();
	}
	catch(exception &e){
		msg.Format("Exception at CSimulationApp::ExitInstance(): %s\n",e.what());
		TRACE(msg);
		throw exception(msg);
		return 1;
	}
	catch(...){
		msg.Format("Exception at CSimulationApp::ExitInstance()\n");
		TRACE(msg);
		throw exception(msg);
		return 1;
	}
	TRACE("[CSimulationApp][ExitInstance] ok\n");
	return 0;
}//ExitInstance

void CSimulationApp::OnExit() 
{
	try{
		isMonitorAngThreadTerminated=true;
//taki For Memory Check
		#ifdef _DEBUG
			CMemoryState oldMemState, newMemState, diffMemState;
			oldMemState.Checkpoint();
		#endif		

		// TODO: Add your command handler code here
		int ret=AfxMessageBox("Do you want to exit?",MB_ICONQUESTION|MB_OKCANCEL);		
		if (ret==IDOK){
			ExitInstance();
			TRACE("[DBG][CSimulationApp][OnExit] EXIT_SUCCESS\n");
			#ifdef _DEBUG
				newMemState.Checkpoint();
				if( diffMemState.Difference( oldMemState, newMemState ) )
				{
					TRACE( "      Memory leaked OnExit!\n" );
					diffMemState.DumpAllObjectsSince();
				}
			#endif

			exit(EXIT_SUCCESS);
		}
	}
	catch(exception &e){
		TRACE(e.what());
		TRACE("[DBG][CSimulationApp][OnExit] EXIT_FAILURE\n");
		exit(EXIT_FAILURE);
	}
}//end OnExit


/* REMOVE later
//Method 1 Getting data for calibration based on path selection
//Can be used to compute Scale Factor
void CSimulationApp::getRealLinkDataForCalibPathBased(CString file_PopularOD,CTime dataStartTime,CTime dataEndTime,int nRepID,int nSectDataInt,int nDetDataInt,int nPathDataInt)
{
	CString msg;
	try{
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","getRealLinkDataForCalibPathBased","Called...");
		pLinkDataCalib = new CLinkDataCalib();

		vtr_RealRepID_.AddTail(nRepID); //1 replication at a time
		dataStartTime_=dataStartTime;
		dataEndTime_=dataEndTime;
		sectDataInt_=nSectDataInt;
		pathDataInt_=nPathDataInt;
		detDataInt_=nDetDataInt;

		//[1] Get the path ids for each OD pair and replication
		//Then get the link IDs in these paths
		pLinkDataCalib->loadODPathMapLinkIDFromFile(&vtr_RealRepID_,&vtr_SimRepID_, file_PopularOD);

		//[2] Get Link Data from i-transport DB (HIST_LINK_DATA)
		pLinkDataCalib->loadLinkDataFromDBPathBased(dataStartTime,dataEndTime,nSectDataInt);

		//[3] Write To DB (SECTSTA & PATHSTA)
		//There is only 1 replication ID so GetHead()
		pLinkDataCalib->writeITPTLinkDataToDB(CLinkDataCalib::FUNC_SCALE,nRepID,dataStartTime,dataEndTime,nSectDataInt,nPathDataInt,nDetDataInt);

		AfxMessageBox("Completed getting data for Calibration",MB_ICONINFORMATION|MB_OK);

		//Clear vectors for next round
		vtr_RealRepID_.RemoveAll();
		vtr_SimRepID_.RemoveAll();
		pLinkDataCalib->clearBuffer();
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","getRealLinkDataForCalibPathBased",msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","getRealLinkDataForCalibPathBased",msg);
	}
}//getRealLinkDataForCalibPathBased*/

void CSimulationApp::getRealLinkDataFromTMFiles(CString file_StationMapLink,
												CString dataFolder,
												CTime dataStartTime,
												CTime dataEndTime,
												int nRepID,
												int nSectDataInt,
												int nDetDataInt,
												int nPathDataInt)
{
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","getRealLinkDataFromTMFiles","Called...");
	pLinkDataCalib = new CLinkDataCalib();
	dataStartTime_=dataStartTime;
	dataEndTime_=dataEndTime;
	sectDataInt_=nSectDataInt;
	pathDataInt_=nPathDataInt;
	detDataInt_=nDetDataInt;

	try{
		if(sectDataInt_!=detDataInt_) //Using the same interval to process data into SECSTA and DETECMEA
			throw new exception("SectDataInt not equal to DetDataInt");

		//[1] Get the link ids mapped to screenline
		pLinkDataCalib->loadTMStationMapLinkIDFromFile(file_StationMapLink);
		
		//[2] Get TM count data from file. Store into vtr_LinkData & vtrDetData. 
		//Both will share freq of sectDataInt
		pLinkDataCalib->loadTMStationDataFromFile(dataStartTime,
												  dataEndTime,
												  nSectDataInt,
												  dataFolder);
		
		//[3] Write To DB (SECTSTA & DETECTMEA)
		pLinkDataCalib->writeITPTLinkDataToDB(CLinkDataCalib::FUNC_ODADJUST,
											  nRepID,
											  dataStartTime,
											  dataEndTime,
											  nSectDataInt,
											  nPathDataInt,
											  nDetDataInt);

		//[4] Write To DB (SIM_MATRIXPROFILE) for OD matching later
		//IMPORTANT - this data must match that in SIM_MATRIXCURDATA else matched SSI will be low
		bool isWriteLinkData=true; //Cur Data only contains link data
		bool isWriteDetData=false;
		pLinkDataCalib->writeITPTLinkDataForODMatch(nRepID,
											  dataStartTime,
											  dataEndTime,
											  nDetDataInt,
											  isWriteDetData,
											  isWriteLinkData);
		
		AfxMessageBox("Completed getting data for OD Adjust",MB_ICONINFORMATION|MB_OK);
		//Clear vectors for next round
		vtr_RealRepID_.RemoveAll();
		vtr_SimRepID_.RemoveAll();
		pLinkDataCalib->clearBuffer();
	}
	catch(exception &e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","getRealLinkDataFromTMFiles",msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","getRealLinkDataFromTMFiles",msg);
	}
}//getRealLinkDataFromTMFiles

//Method 2 Getting calibration data based on Link Selection (where TM stations are located)
//Cannot be used to compute Scale Factor
void CSimulationApp::getRealLinkDataFromDB(
											 CString file_StationMapLink,
											  CTime dataStartTime,
											  CTime dataEndTime,
											  int nRepID,
											  int nSectDataInt,
											  int nDetDataInt,
											  int nPathDataInt,
											  int nODAdjustRepID)
{
	CString msg;
	try{
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","getRealLinkDataFromDB","Called...");
		pLinkDataCalib = new CLinkDataCalib();
		vtr_RealRepID_.AddTail(nRepID); //1 replication at a time 
		dataStartTime_=dataStartTime;
		dataEndTime_=dataEndTime;
		sectDataInt_=nSectDataInt;
		pathDataInt_=nPathDataInt;
		detDataInt_=nDetDataInt;

		if(sectDataInt_!=detDataInt_) //Using the same interval to process data into SECSTA and DETECMEA
			throw new exception("SectDataInt not equal to DetDataInt");

		//[1] Get the link ids mapped to TM screenline.  Selected links are stored in map_StationLinkID	
		pLinkDataCalib->loadTMStationMapLinkIDFromFile(file_StationMapLink);

		//[2] Based on selected links, Get Link Data from i-transport DB (HIST_LINK_DATA, 5 min collection data interval)
		pLinkDataCalib->loadLinkDataFromDBLinkBased(dataStartTime,dataEndTime,nSectDataInt);
		
		//[3] If cannot find link data in HIST_LINK_DATA, search from SECTSTA (15 min data collection interval) instead		
		//Using RID, EXTERNALID, TFROM, TTO.  nODAdjustRepID needs to be obtained from User GUI
		//Remember to search for 5 min data from a 15 min data interval
		if(nODAdjustRepID!=CSimPty::NA_RID){
			pLinkDataCalib->dataCheckAndLoadFromAIMSUNSectSta(nODAdjustRepID, nSectDataInt);
		}

		//[4] Write To DB (SECTSTA & DETECMEA)
		//There is only 1 replication ID so GetHead()
		pLinkDataCalib->writeITPTLinkDataToDB(CLinkDataCalib::FUNC_CALIB,
											  nRepID,dataStartTime,dataEndTime,
											  nSectDataInt, nPathDataInt,nDetDataInt);

		//[5] Expand Count of all veh types to individual type with estimated veh type population
		//This is not necessary if user only wants to work with all Veh Types.  Comment if don't want
		pLinkDataCalib->splitAllVehTypeDataInDB(nRepID,dataStartTime,dataEndTime);

		AfxMessageBox("Completed getting data for Calibration",MB_ICONINFORMATION|MB_OK);
		//Clear vectors for next round
		vtr_RealRepID_.RemoveAll();
		vtr_SimRepID_.RemoveAll();
		pLinkDataCalib->clearBuffer();
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","getRealLinkDataFromDB",msg);
		AfxMessageBox(msg,MB_ICONSTOP|MB_OK);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","getRealLinkDataFromDB",msg);
		AfxMessageBox(msg,MB_ICONSTOP|MB_OK);
	}
}//getRealLinkDataFromDB

void CSimulationApp::launchSDEForCalibLinkBased(CString file_StationMapLink,CString strRealRepID,CString strSimRepID,CString exptIDList,CTime simStartTime,
			int durationInMin,int rangeInMeter,int detDataInt,int sectDataInt,int realResultID,int simResultID,CString strODList,CString strZoneList)
{
	CString msg;
	char *strInput;
	char* token;
	char seps[]=",";
	CList <CSimIR, CSimIR&> vtr_SimIR;
	CList <CSimIP, CSimIP&> vtr_SimIP;
	try{
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchSDEForCalibLinkBased","Called...");

		//Tokenize the replication ID
		strInput=_strdup(LPCTSTR(strRealRepID)); //Converting from CString to char*
		token = strtok(strInput, seps);
		while( token != NULL ) 	// While there are tokens in "string"
		{
			vtr_RealRepID_.AddTail(atoi(token));
			token = strtok(NULL, seps); //next token
		}
		free(strInput);
		strInput=_strdup(LPCTSTR(strSimRepID)); //Converting from CString to char*
		token = strtok(strInput, seps);
		while( token != NULL ) 	// While there are tokens in "string"
		{
			vtr_SimRepID_.AddTail(atoi(token));
			token = strtok(NULL, seps); //next token
		}
		free(strInput);
		CTimeSpan ts(durationInMin*60); //in sec
		dataStartTime_=simStartTime;
		dataEndTime_=simStartTime+ts;
		sectDataInt_=sectDataInt;
		detDataInt_=detDataInt;
		realResultID_=realResultID;
		simResultID_=simResultID;
		//Get Request ID fro exptIDList
//		reqID_=experimentID;
		strInput=_strdup(LPCTSTR(exptIDList)); //Converting from CString to char*
		token = strtok(strInput, seps);
		while( token != NULL ) 	// While there are tokens in "string"
		{
			reqID_=atoi(token);
			if(reqID_>0) break;  //Use the first non negative ExptID as ReqID
			token = strtok(NULL, seps); //next token
		}
		free(strInput);

		//[1] Load Path Config into buffer 1st so we know which paths are required for calibration
		if(pLinkDataCalib!=NULL)
			pLinkDataCalib = new CLinkDataCalib();
		//[1] Get the link ids mapped to TM screenline.  Selected links are stored in map_StationLinkID	
		pLinkDataCalib->loadTMStationMapLinkIDFromFile(file_StationMapLink);

		//[2] Starting SDE for calibration 
		pDevEngine = new CSIMDevEngine();  
		//Formulate Sim request		//Each expt has 3 replications.  IMPORTANT - for REQ_CTR use 1 always
		CSimRequest req(reqID_,1,CSimPty::REQ_CAL,simStartTime,durationInMin,rangeInMeter,strZoneList,detDataInt_,sectDataInt_);
		//Special only for Calibration, user sets their own OD and experiment List
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","launchSDEForCalibLinkBased",exptIDList);
		req.setExptIDListForCalib(exptIDList);
		req.setODListForCalib(strODList);

		pDevEngine->addReqToQueue(req,&vtr_SimIR,&vtr_SimIP); //Thread process will not hang other applications

		//For Quick Testing without running simulation
//		computeCalibErrorLinkBased();

	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","launchSDEForCalibLinkBased",msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","launchSDEForCalibLinkBased",msg);
	}

	//IMPORTANT - Put at computeCalibErrorLinkBased() so that will wait for everything to finish
	//Clear vectors for next round
//	AfxMessageBox("Completed Calibration Run",MB_ICONINFORMATION|MB_OK);
//	vtr_RealRepID_.RemoveAll();
//	vtr_SimRepID_.RemoveAll();
//	pLinkDataCalib->clearBuffer();
}//launchSDEForCalibLinkBased

//After simulation run completed, compute error based on values stored in DB
void CSimulationApp::computeCalibErrorLinkBased()
{	
	CString msg;

	try{
		msg.Format("StartDt=%s, EndDt=%s, SectDataInt=%d, DetDatInt=%d",dataStartTime_.Format("%d/%m/%Y %I:%M:%S"),dataEndTime_.Format("%d/%m/%Y %I:%M:%S"),sectDataInt_,detDataInt_);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","computeCalibErrorLinkBased",msg);

		//Method 1 Paired T-Test, Using data in SECTSTA
/*		//1 If using AIMSUN to compute Result, then no need this method
		pLinkDataCalib->writeAveResultToSectsta(dataStartTime_,dataEndTime_,sectDataInt_,&vtr_SimRepID_,&vtr_RealRepID_,simResultID_,realResultID_);
		//2 Compute error based on sectsta
		pLinkDataCalib->computePairedTTestLinkBased(dataStartTime_,dataEndTime_,sectDataInt_,simResultID_,realResultID_);
*/

		//Method 2 Ave Relative Err, Using data in DETECMEA
		//Note that SimAveResult already computed by python, hence vtr_SimRepID_ will be empty
		//Just need to compute average for REAL data
		pLinkDataCalib->writeAveResultToDetecmea(dataStartTime_,dataEndTime_,detDataInt_,&vtr_SimRepID_,&vtr_RealRepID_,simResultID_,realResultID_);
		
		//Compute the relative error between 2 results
		pLinkDataCalib->computeAveRelErrDetBased(reqID_,dataStartTime_,dataEndTime_,detDataInt_,simResultID_,realResultID_);
		
		//Clear vectors for next round
		AfxMessageBox("Completed Calibration Run",MB_ICONINFORMATION|MB_OK);
		vtr_RealRepID_.RemoveAll();
		vtr_SimRepID_.RemoveAll();
		pLinkDataCalib->clearBuffer();
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","computeCalibErrorLinkBased",msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","computeCalibErrorLinkBased",msg);
	}	
}//end computeCalibErrorLinkBased

//Offline function to determine Offset Values for sites
void CSimulationApp::computeOffsetFromDB(CString datafolder,CString datelist,CString LPCat, CString outputFolder,CString rcList)
{
	CString msg;
	char* strDate;
	char* token;
	char seps[]=",";
	CList<CString,LPCSTR> vtr_DateList(1);
	char* strRC;
	CList<CString,LPCSTR> vtr_RCList(1);

	try{
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","computeOffsetFromDB","Called...");
		pLinkDataCalib = new CLinkDataCalib();

		//Tokenize the dates and store in vector.  These are the files to load
		if(datelist.GetLength()>0){
			strDate=_strdup(LPCTSTR(datelist)); //Converting from CString to char*
			token = strtok(strDate, seps);
			while( token != NULL ) 	// While there are tokens in "string"
			{
				vtr_DateList.AddTail(token);
				token = strtok(NULL, seps); //next token
			}
			free(strDate);
		}

		//Tokenize the dates and store in vector.  These are the files to load
		if(rcList.GetLength()>0){
			strRC=_strdup(LPCTSTR(rcList)); //Converting from CString to char*
			token = strtok(strRC, seps);
			while( token != NULL ) 	// While there are tokens in "string"
			{
				vtr_RCList.AddTail(token);
				token = strtok(NULL, seps); //next token
			}
			free(strRC);
		}

		//IMPORTANT - due to memory constraints, need to do RC by RC
		//[1] Load LP of different days from files, find the most frequently used LP across days and write to file
		if(datelist.GetLength()>0){
			pLinkDataCalib->loadMostFrequentLPFromFileByDate(datafolder,&vtr_DateList,LPCat,rcList);
		}
		else{//No dates, already summarized data
			pLinkDataCalib->loadMostFrequentLPFromFile(datafolder,LPCat,rcList);
		}

		//[2] Load signal configuration from REGION, SS_OFFSET_PLAN, SS_LINK_PLAN
		pLinkDataCalib->loadSiteRegionFromDB(); //Ok to load all RC
		pLinkDataCalib->loadOffsetCycleLengthFromDB(datafolder,LPCat); //Loop from map_MostFrequentLP
		pLinkDataCalib->loadMasterIntersectionFromDB(); //Loop from map_MostFrequentLP
		pLinkDataCalib->loadOffsetRelationshipsFromDB(); //Loop from map_MostFrequentLP

		//[3] Chain up the sites and write the offset to File
		pLinkDataCalib->chainAndComputeOffsetValues(datafolder,LPCat);

		//Clear vectors for next round
		vtr_RealRepID_.RemoveAll();
		vtr_SimRepID_.RemoveAll();
		pLinkDataCalib->clearBuffer();
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","computeOffsetFromDB","Completed computing offset relationships");
		AfxMessageBox("Completed computing offset relationships",MB_ICONINFORMATION|MB_OK);
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","computeOffsetFromDB",msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","computeOffsetFromDB",msg);
	}
}//computeOffsetFromDB


void CSimulationApp::OnGetoffset() 
{
	int option1=AfxMessageBox("Do you have LP data collected from OPE DB?\nIf not, data will have to be obtained from GLIDE instead.",MB_ICONQUESTION|MB_YESNO);
	if(option1==IDYES){
		// TODO: Add your command handler code here
		CGetOffset getOffsetDlg;
		getOffsetDlg.setIsDataFromDB(true);
		getOffsetDlg.DoModal();
	}
	else{
		CGetOffset getOffsetDlg;
		getOffsetDlg.setIsDataFromDB(false);
		getOffsetDlg.DoModal();
	}
}

void CSimulationApp::OnReloadpty() 
{
	// TODO: Add your command handler code here
	CString msg;
	try{
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","OnReloadpty","Called");

		//[1] Includes stop Corba, pause sending jobs
		if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeEngine!=NULL){
			pOpeEngine->pauseEngine(CSimPty::RELOAD_PTY);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeSecEngine!=NULL){
			pOpeSecEngine->pauseEngine(CSimPty::RELOAD_PTY);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV && pDevEngine!=NULL){
			pDevEngine->pauseEngine(CSimPty::RELOAD_PTY);
		}

		//[2] Reload Pty
		CSimPty::reloadPty();	

		//[3] Restart Engines
		if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeEngine!=NULL){
			//Within this method, will start Corba and set port so that jobs can continue
			pOpeEngine->restartEngine(CSimPty::RELOAD_PTY);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeSecEngine!=NULL){
			//Within this method, will start Corba and set port so that jobs can continue
			pOpeSecEngine->restartEngine(CSimPty::RELOAD_PTY);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV && pDevEngine!=NULL){
			pDevEngine->restartEngine(CSimPty::RELOAD_PTY);
		}
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","OnReloadpty",msg);
	}
}//end OnReloadpty

//IMPORTANT - SIm Env set previously
void CSimulationApp::pretendToReloadPty()
{
	CString msg;
	try{
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","OnReloadpty","Called");

		//[1] Includes stop Corba, pause sending jobs
		if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeEngine!=NULL){
			pOpeEngine->pauseEngine(CSimPty::RELOAD_PTY);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeSecEngine!=NULL){
			pOpeSecEngine->pauseEngine(CSimPty::RELOAD_PTY);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV && pDevEngine!=NULL){
			pDevEngine->pauseEngine(CSimPty::RELOAD_PTY);
		}

		//[2] Reload Pty
		CSimPty::reloadPty();	

		//[3] Restart Engines
		if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeEngine!=NULL){
			//Within this method, will start Corba and set port so that jobs can continue
			pOpeEngine->restartEngine(CSimPty::RELOAD_PTY);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeSecEngine!=NULL){
			//Within this method, will start Corba and set port so that jobs can continue
			pOpeSecEngine->restartEngine(CSimPty::RELOAD_PTY);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV && pDevEngine!=NULL){
			pDevEngine->restartEngine(CSimPty::RELOAD_PTY);
		}
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","OnReloadpty",msg);
	}
}//pretendToReloadPty


void CSimulationApp::OnChgPwd() 
{
	CString msg;

	//Yongwei - To launch a GUI Dialog for user to change DB_LIVEPWD and DB_HISTPWD
	//Encrpyt and store into password.properties
	try{
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","OnChgPwd","Called");
		//Dialog for user to chg pwd
		CChgPasswd chgPasswdDlg;
		chgPasswdDlg.DoModal();
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","OnChgPwd",msg);
	}	
}//OnChgPwd

//Called form chg pwd dialog
void CSimulationApp::pauseAndRestartEngineForPwdChg() 
{
	CString msg;
	try{
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","pauseAndRestartEngineForPwdChg","Called");
		//IMPORTANT - depending on env, must update DB connections
		if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeEngine!=NULL){
			//Within this method, will start Corba and set port so that jobs can continue
			pOpeEngine->pauseEngine(CSimPty::RELOAD_PWD);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeSecEngine!=NULL){
			//Within this method, will start Corba and set port so that jobs can continue
			pOpeSecEngine->pauseEngine(CSimPty::RELOAD_PWD);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV && pDevEngine!=NULL){
			pDevEngine->pauseEngine(CSimPty::RELOAD_PWD);
		}

		//IMPORTANT - Restart Engine
		if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeEngine!=NULL){
			//Within this method, will start Corba and set port so that jobs can continue
			pOpeEngine->restartEngine(CSimPty::RELOAD_PWD);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE && pOpeSecEngine!=NULL){
			//Within this method, will start Corba and set port so that jobs can continue
			pOpeSecEngine->restartEngine(CSimPty::RELOAD_PWD);
		}
		else if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV && pDevEngine!=NULL){
			pDevEngine->restartEngine(CSimPty::RELOAD_PWD);
		}
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","pauseAndRestartEngineForPwdChg",msg);
	}	
}//pauseAndRestartEngineForPwdChg




void CSimulationApp::OnOpeUpdateNetwork() 
{
	// TODO: Add your command handler code here

	if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE ){
		if(CSimPty::getStartingPort()==CSimPty::SOCK_PRIPORT){ //SSS
			//if SSS, no need to ask the user for the following parameters, just immediately go to steps
			CString m_NewNetworkName="";
			CString m_CPID="";
			CString m_ListZoneAtt="";
			updateSimNetwork(m_NewNetworkName,m_CPID,m_ListZoneAtt);
		}
		else if(CSimPty::getStartingPort()==CSimPty::SOCK_SECPORT){ //PSS
			CDlgUpdateNetwork dlgUpdateNetwork;
			dlgUpdateNetwork.DoModal();
		}
	}
	else{//DEV or OFFLINE
		CDlgUpdateNetwork dlgUpdateNetwork;
		dlgUpdateNetwork.DoModal();
	}
}//OnOpeUpdateNetwork

void CSimulationApp::updateSimNetwork(CString newNetwork, CString m_CPID, CString m_ListZoneAtt) 
{
	// TODO: Add your command handler code here
	CString msg;
	bool isPauseOk=false;
	try{
		//Note that env is already set at first dialog prompted to user
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","updateSimNetwork","Called");

		//=====================================   OPE Env ===========================
		if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
			if(CSimPty::getStartingPort()==CSimPty::SOCK_SECPORT){//PSS
				if(pOpeEngine!=NULL) {
					int option1=AfxMessageBox("Step 1: Do you wish to pause the PriSimEngine for network update?",MB_ICONQUESTION|MB_OKCANCEL);
					if(option1==IDOK){
						//[2] Pause Engine. Includes stop Corba, pause sending jobs
						isPauseOk=pOpeEngine->pauseEngine(CSimPty::RELOAD_FTP);
					}
					else{
						throw new exception("Step 1: Network update cancelled as user does not wish to pause PriSimEngine");
					}
				}				
				
				if(isPauseOk==false){//cannot pause
					throw new exception("Step 1: Unable to Pause PriSimEngine for FTP.\nEngine is probably running a job, please try later.");
				}
				else{
					//[4] SimHo 20051121 Run python script to GetSiteID to file
					int option2=AfxMessageBox("Step 2: Do you wish to update the list of simulated sites for SimApp?",MB_ICONQUESTION|MB_OKCANCEL);
					if(option2==IDOK){
						pOpeEngine->writeNetworkUpdateInputToFile(CSimPty::FN_GETSITEID_PY,newNetwork,m_ListZoneAtt,CSimPty::NA_CAT_DAYTIME,m_CPID); //No need day cat info
						runPythonGetSiteIDToFile();
					}
					//[5] SimHo 20051121  Run python script to GetSectID to file
					int option3=AfxMessageBox("Step 3: Do you wish to update the list of sections for SimApp?\nThe sections to collect statistics will be assigned to the corresponding scenario",MB_ICONQUESTION|MB_OKCANCEL);
					if(option3==IDOK){
						pOpeEngine->writeNetworkUpdateInputToFile(CSimPty::FN_GETSECTID_PY,newNetwork,m_ListZoneAtt,CSimPty::NA_CAT_DAYTIME,m_CPID); //No need day cat info
						runPythonGetSectIDToFile();
					}

					int option4=AfxMessageBox("Step 4: Do you wish to rename and copy the network into the PriNetwork Folder?",MB_ICONQUESTION|MB_OKCANCEL);
					if(option4==IDOK){
						pOpeEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SAVENETWORK_PY,newNetwork,m_ListZoneAtt,CSimPty::NA_CAT_DAYTIME,m_CPID); //No need day cat info
						//[5] SimHo 20051121  Run python script to GetSectID to file
						runPythonSaveNetworkToFolder();

						//If never update network in PriFolder no need to upload cos FTP is configured to take the network from that folder
						int option5=AfxMessageBox("Step 5: Do you wish to upload the network to Staging Server and GIS AWS for other users?",MB_ICONQUESTION|MB_OKCANCEL);
						if(option5==IDOK){
							//[3] Put the most updated network to StagingServer & GIS AWS
							launchSecureFTPApplication();
						}
					}//else does not constitute an error

					//[6] Within this method, will start Corba and set port so that jobs can continue
					AfxMessageBox("Step 6: SimApp will now restart PriSimEngine",MB_ICONINFORMATION|MB_OK);
					pOpeEngine->restartEngine(CSimPty::RELOAD_FTP);
					AfxMessageBox("Completed updating network for PSS",MB_ICONINFORMATION|MB_OK);
				}
			}//PSS
			else if(CSimPty::getStartingPort()==CSimPty::SOCK_PRIPORT){ //SSS
				//[1] Pause Engine. Includes pause sending jobs
				if(pOpeSecEngine!=NULL) {
					int option1=AfxMessageBox("Step 1: Do you wish to pause the SecSimEngine for network update?",MB_ICONQUESTION|MB_OKCANCEL);
					if(option1==IDOK){
						isPauseOk=pOpeSecEngine->pauseEngine(CSimPty::RELOAD_FTP);
					}
					else{
						throw new exception("Step 1: Network update cancelled as user does not wish to pause SecSimEngine");
					}
				}

				if(isPauseOk==false){//cannot pause
					throw new exception("Step 1: Unable to Pause SecSimEngine for FTP.\nEngine is probably running a job, please try later.");
				}
				else{
					int option2=AfxMessageBox("Step 2: Do you wish to download the updated network from GIS AWS?",MB_ICONQUESTION|MB_OKCANCEL);
					if(option2==IDOK){
						//[2] Get the most updated network from GIS AWS
						launchSecureFTPApplication();
					}

					//[3] Within this method, set port so that jobs can continue
					AfxMessageBox("Step 3: SimApp will now restart SecSimEngine",MB_ICONINFORMATION|MB_OK);
					pOpeSecEngine->restartEngine(CSimPty::RELOAD_FTP);
					AfxMessageBox("Completed updating network for SSS",MB_ICONINFORMATION|MB_OK);
				}
			}//SSS
		}//OPE env

		//=====================================   DEV Env ===========================
		if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV || CSimPty::getCurrentSimEnv()==CSimPty::ENV_OFFLINE){
			//[1] Pause Engine. Includes stop Corba, pause sending jobs
			if(pDevEngine!=NULL) {
				int option1=AfxMessageBox("Step 1: Do you wish to pause the SimDevEngine for network update?",MB_ICONQUESTION|MB_OKCANCEL);
				if(option1==IDOK){
					//[2] Pause Engine. Includes stop Corba, pause sending jobs
					isPauseOk=pDevEngine->pauseEngine(CSimPty::RELOAD_FTP);
				}
				else{
					throw new exception("Step 1: Network update cancelled as user does not wish to pause SimDevEngine");
				}
			}
				
			if(isPauseOk==false){
				throw new exception("Step 1: Unable to Pause SimDevEngine for FTP.\nEngine is probably running a job, please try later.");
			}
			else{
				//FTP is only for OPE env
				int option2=AfxMessageBox("Step 2: Do you wish to update the list of simulated sites for SimApp?",MB_ICONQUESTION|MB_OKCANCEL);
				if(option2==IDOK){
					//write some input parameters into file for the python script
					pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_GETSITEID_PY,newNetwork,m_ListZoneAtt,CSimPty::NA_CAT_DAYTIME,m_CPID); //No need day cat info
					//[3] SimHo 20051121 Run python script to GetSiteID to file
					runPythonGetSiteIDToFile();
				}//else does not constitute an error
				int option3=AfxMessageBox("Step 3: Do you wish to update the list of sections for SimApp?\nThe sections to collect statistics will be assigned to the corresponding scenario",MB_ICONQUESTION|MB_OKCANCEL);
				if(option3==IDOK){
					pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_GETSECTID_PY,newNetwork,m_ListZoneAtt,CSimPty::NA_CAT_DAYTIME,m_CPID); //No need day cat info
					//[4] SimHo 20051121  Run python script to GetSectID to file
					runPythonGetSectIDToFile();
				}//else does not constitute an error

				int option4=AfxMessageBox("Step 4: Do you wish to rename and copy the network into the DevNetwork Folder?",MB_ICONQUESTION|MB_OKCANCEL);
				if(option4==IDOK){
					pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SAVENETWORK_PY,newNetwork,m_ListZoneAtt,CSimPty::NA_CAT_DAYTIME,m_CPID); //No need day cat info
					//[5] SimHo 20051121  Run python script to GetSectID to file
					runPythonSaveNetworkToFolder();
				}//else does not constitute an error

				//[6] Within this method, will start Corba and set port so that jobs can continue
				AfxMessageBox("Step 5: SimApp will now restart SimDevEngine",MB_ICONINFORMATION|MB_OK);
				pDevEngine->restartEngine(CSimPty::RELOAD_FTP);
				AfxMessageBox("Completed updating network for DW1",MB_ICONINFORMATION|MB_OK);
			}
		}//DEV Environment
		else{
			throw new exception("Unknown environment");
		}
	}
	catch(exception e){
		msg.Format("%s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","updateSimNetwork",msg);
		AfxMessageBox(e.what(),MB_ICONSTOP|MB_OK);
	}	
	catch(...){
		msg.Format("Unknown exception");
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","updateSimNetwork",msg);
		AfxMessageBox(msg,MB_ICONSTOP|MB_OK);
	}	
}//updateSimNetwork

void CSimulationApp::insertSimActionValueToDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction)
{
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","insertSimActionValueToDB","Called");
	try{
		int curEnv=CSimPty::getCurrentSimEnv(); //Must be previously set at CSimEnv

		if(curEnv==CSimPty::ENV_OPE){
			if (pOpeEngine!=NULL){ //IMPORTANT - engines must be launched first
				pOpeEngine->insertSimActionValueToDB(eqtType,vtrIPAction);
			}
			else if (pOpeSecEngine!=NULL){ //IMPORTANT - engines must be launched first
				throw exception("Function unavailable at SSS");
			}
			else{
				throw exception("SimOpeEngine not launched yet, function unavailable");
			}
		}
		else if(curEnv==CSimPty::ENV_DEV || curEnv==CSimPty::ENV_OFFLINE){
			if (pDevEngine!=NULL){
				pDevEngine->insertSimActionValueToDB(eqtType,vtrIPAction);
			}
			else{
				throw exception("SimOpeEngine not launched yet, function unavailable");
			}
		}
		else{
			msg.Format("Unknown environment=%d, function not available",curEnv);
			throw exception(msg);
		}
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","insertSimActionValueToDB",msg);
	}
}//end insertSimActionValueToDB


void CSimulationApp::OnOperationAddvmsactionIrtype() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::HDR_IRTYPE);
	actionValueDlg.DoModal();
	
}//end OnOperationAddvmsactionIrtype

void CSimulationApp::OnOperationAddvmsactionIrvisibility() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::HDR_IRVIS);
	actionValueDlg.DoModal();
}//end OnOperationAddvmsactionIrvisibility

void CSimulationApp::OnOperationAddvmsactionLus() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_LUS);
	actionValueDlg.DoModal();
}//end 

void CSimulationApp::OnOperationAddvmsactionTed() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TED);
	actionValueDlg.DoModal();
}

void CSimulationApp::OnOperationAddvmsactionTtd() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TTD);
	actionValueDlg.DoModal();
}

void CSimulationApp::getVtrIPAction(CString eqtType,CList<CIPAction,CIPAction&> *vtr_IPAction){
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","getVtrIPAction","Called");
	try{
		int curEnv=CSimPty::getCurrentSimEnv(); //Must be previously set at CSimEnv

		if(curEnv==CSimPty::ENV_OPE){
			if (pOpeEngine!=NULL){ //IMPORTANT - engines must be launched first
				pOpeEngine->getVtrIPAction(eqtType,vtr_IPAction);
			}
			else if (pOpeSecEngine!=NULL){ //IMPORTANT - engines must be launched first
				throw exception("Function unavailable at SSS");
			}
			else{
				throw exception("SimOpeEngine not launched yet, function unavailable");
			}
		}
		else if(curEnv==CSimPty::ENV_DEV || curEnv==CSimPty::ENV_OFFLINE){
			if (pDevEngine!=NULL){
				pDevEngine->getVtrIPAction(eqtType,vtr_IPAction);
			}
			else{
				throw exception("SimDevEngine not launched yet, function unavailable");
			}
		}
		else{
			msg.Format("Unknown environment=%d, function not available",curEnv);
			throw exception(msg);
		}
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","getVtrIPAction",msg);
	}
}//end getVtrIPAction

void CSimulationApp::getVtrIPActionMap(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtr_IPActionMap){
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","getVtrIPActionMap","Called");
	try{
		int curEnv=CSimPty::getCurrentSimEnv(); //Must be previously set at CSimEnv

		if(curEnv==CSimPty::ENV_OPE){
			if (pOpeEngine!=NULL){ //IMPORTANT - engines must be launched first
				pOpeEngine->getVtrIPActionMap(eqtType,vtr_IPActionMap);
			}
			else if (pOpeSecEngine!=NULL){ //IMPORTANT - engines must be launched first
				throw exception("Function unavailable at SSS");
			}
			else{
				throw exception("SimOpeEngine not launched yet, function unavailable");
			}
		}
		else if(curEnv==CSimPty::ENV_DEV || curEnv==CSimPty::ENV_OFFLINE){
			if (pDevEngine!=NULL){
				pDevEngine->getVtrIPActionMap(eqtType,vtr_IPActionMap);
			}
			else{
				throw exception("SimDevEngine not launched yet, function unavailable");
			}
		}
		else{
			msg.Format("Unknown environment=%d, function not available",curEnv);
			throw exception(msg);
		}
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","getVtrIPActionMap",msg);
	}
}//end getVtrIPActionMap

void CSimulationApp::OnDevelopmentAddvmsactionIrtype() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::HDR_IRTYPE);
	actionValueDlg.DoModal();
}

void CSimulationApp::OnDevelopmentAddvmsactionIrvisibility() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::HDR_IRVIS);
	actionValueDlg.DoModal();	
}

void CSimulationApp::OnDevelopmentAddvmsactionLus() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_LUS);
	actionValueDlg.DoModal();	
}

void CSimulationApp::OnDevelopmentAddvmsactionTed() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TED);
	actionValueDlg.DoModal();		
}

void CSimulationApp::OnDevelopmentAddvmsactionTtd() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TTD);
	actionValueDlg.DoModal();	
}

void CSimulationApp::deleteSimActionValueFromDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction)
{
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","deleteSimActionValueFromDB","Called");
	try{
		int curEnv=CSimPty::getCurrentSimEnv(); //Must be previously set at CSimEnv

		if(curEnv==CSimPty::ENV_OPE){
			if (pOpeEngine!=NULL){ //IMPORTANT - engines must be launched first
				pOpeEngine->deleteSimActionValueFromDB(eqtType,vtrIPAction);
			}
			else if (pOpeSecEngine!=NULL){ //IMPORTANT - engines must be launched first
				throw exception("Function unavailable at SSS");
			}
			else{
				throw exception("SimOpeEngine not launched yet, function unavailable");
			}
		}
		else if(curEnv==CSimPty::ENV_DEV || curEnv==CSimPty::ENV_OFFLINE){
			if (pDevEngine!=NULL){
				pDevEngine->deleteSimActionValueFromDB(eqtType,vtrIPAction);
			}
			else{
				throw exception("SimOpeEngine not launched yet, function unavailable");
			}
		}
		else{
			msg.Format("Unknown environment=%d, function not available",curEnv);
			throw exception(msg);
		}
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","deleteSimActionValueFromDB",msg);
	}
}//end deleteSimActionValueFromDB

void CSimulationApp::OnDevelopmentAddvmsactionTid() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TID);
	actionValueDlg.DoModal();
}

void CSimulationApp::OnDevelopmentAddvmsactionTmd() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TMD);
	actionValueDlg.DoModal();
}

void CSimulationApp::OnOperationAddvmsactionTid() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TID);
	actionValueDlg.DoModal();
}

void CSimulationApp::OnOperationAddvmsactionTmd() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TMD);
	actionValueDlg.DoModal();
	
}

void CSimulationApp::OnDevelopmentGetvmsassoclinks() 
{
	// TODO: Add your command handler code here
	CString msg;
	try{
		//Note that env is already set at first dialog prompted to user
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","OnDevtGetvmsassoclinks","Called");
		//No need ask bcos Java App wil ask
//		if (CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV || CSimPty::getCurrentSimEnv()==CSimPty::ENV_OFFLINE){
//			int option=AfxMessageBox("Are you sure you want to map VMS to associated links? All previous entries in database will be deleted.",MB_ICONQUESTION|MB_OKCANCEL);
//			if(option==IDOK){
				launchGetVMSAssocLinks();
//			}
//			else{
//				CLogger::writeLog(CLogger::DBG,"CSimulationApp","OnDevtGetvmsassoclinks","User cancelled.");
//			}
//		}
//		else{
//			AfxMessageBox("This function is only available for Development Enviroment.",MB_ICONSTOP|MB_OK);
//		}
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","OnDevtGetvmsassoclinks",msg);
	}		
}//OnDevtGetvmsassoclinks

void CSimulationApp::deleteSimActionMapFromDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap)
{
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","deleteSimActionMapFromDB","Called");
	try{
		int curEnv=CSimPty::getCurrentSimEnv(); //Must be previously set at CSimEnv

		if(curEnv==CSimPty::ENV_OPE){
			if (pOpeEngine!=NULL){ //IMPORTANT - engines must be launched first
				pOpeEngine->deleteSimActionMapFromDB(eqtType,vtrIPActionMap);
			}
			else if (pOpeSecEngine!=NULL){ //IMPORTANT - engines must be launched first
				throw exception("Function unavailable at SSS");
			}
			else{
				throw exception("SimOpeEngine not launched yet, function unavailable");
			}
		}
		else if(curEnv==CSimPty::ENV_DEV || curEnv==CSimPty::ENV_OFFLINE){
			if (pDevEngine!=NULL){
				pDevEngine->deleteSimActionMapFromDB(eqtType,vtrIPActionMap);
			}
			else{
				throw exception("SimOpeEngine not launched yet, function unavailable");
			}
		}
		else{
			msg.Format("Unknown environment=%d, function not available",curEnv);
			throw exception(msg);
		}
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","deleteSimActionMapFromDB",msg);
	}
}//end deleteSimActionMapFromDB

void CSimulationApp::insertSimActionMapToDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap)
{
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","insertSimActionMapToDB","Called");
	try{
		int curEnv=CSimPty::getCurrentSimEnv(); //Must be previously set at CSimEnv

		if(curEnv==CSimPty::ENV_OPE){
			if (pOpeEngine!=NULL){ //IMPORTANT - engines must be launched first
				pOpeEngine->insertSimActionMapToDB(eqtType,vtrIPActionMap);
			}
			else if (pOpeSecEngine!=NULL){ //IMPORTANT - engines must be launched first
				throw exception("Function unavailable at SSS");
			}
			else{
				throw exception("SimOpeEngine not launched yet, function unavailable");
			}
		}
		else if(curEnv==CSimPty::ENV_DEV || curEnv==CSimPty::ENV_OFFLINE){
			if (pDevEngine!=NULL){
				pDevEngine->insertSimActionMapToDB(eqtType,vtrIPActionMap);
			}
			else{
				throw exception("SimOpeEngine not launched yet, function unavailable");
			}
		}
		else{
			msg.Format("Unknown environment=%d, function not available",curEnv);
			throw exception(msg);
		}
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","insertSimActionMapToDB",msg);
	}
}//end insertSimActionMapToDB

void CSimulationApp::OnDevelopmentEditvmsactionmapLus() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_LUS);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnDevelopmentEditvmsactionmapTed() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TED);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnDevelopmentEditvmsactionmapTid() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TID);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnDevelopmentEditvmsactionmapTmd() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TMD);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnDevelopmentEditvmsactionmapTtd() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TTD);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnOperationEditvmsactionmapLus() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_LUS);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnOperationEditvmsactionmapTed() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TED);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnOperationEditvmsactionmapTid() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TID);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnOperationEditvmsactionmapTmd() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TMD);
	actionMapDlg.DoModal();	

}

void CSimulationApp::OnOperationEditvmsactionmapTtd() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_TTD);
	actionMapDlg.DoModal();	
}

void CSimulationApp::filterCentroidAndMatrices(CString file_PlanningCentroids,
												CString file_URAMapLTAZones,
												CString matrixFolder,					
												CString determiningPeriod,
												float deleteMinPcu,
												float aggregateMinPcu,
												CString outputFolder)
{
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CSimulationApp","filterCentroidAndMatrices","Called...");
	pLinkDataCalib = new CLinkDataCalib();

	try{
		//[1] Get the centroid coordinates
		pLinkDataCalib->loadCentroidCoordFromFile(file_PlanningCentroids);
		
		//[2] Get the mapping between URA to LTA
		pLinkDataCalib->loadURAMapLTAZonesFromFile(file_URAMapLTAZones);

		//[3] Load Matrix from file
		pLinkDataCalib->loadPlanningMatrixFromFile(matrixFolder);

		//[4] Find Centroids to Delete
		pLinkDataCalib->filterCentroids(determiningPeriod,deleteMinPcu);

		//[5] Find Centroids to Aggregate
		pLinkDataCalib->aggregateCentroids(determiningPeriod,aggregateMinPcu);
		
		//[6] Write output to file
		pLinkDataCalib->writeBaseCentroidsAndMatricesToFile(outputFolder);

		AfxMessageBox("Completed filtering and aggregating centroids",MB_ICONINFORMATION|MB_OK);
		//Clear vectors for next round
		pLinkDataCalib->clearBuffer();
	}
	catch(exception &e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","filterCentroidAndMatrices",msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","filterCentroidAndMatrices",msg);
	}
}//filterCentroidAndMatrices

void CSimulationApp::OnDevtFilterCentroids() 
{
	// TODO: Add your command handler code here
	CDlgFilterCentroids filterCentroidsDlg;
	filterCentroidsDlg.DoModal();
}//end OnDevtFilterCentroids

//Use Standard Process Call (CreateProcess) to call AIMSUN NG
BOOL CSimulationApp::runPythonGetSiteIDToFile()
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on AIMSUN home dir
	CString networkdir="";
	int index=0;

	try{
		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle		= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength				= sizeof(sec_attrib);

		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
//		sprintf(cur_dir,"%s", CSimPty::FN_AIMSUN); //set to be ntwk specific so that Python script is generic
		//Use python script
		if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
			sprintf(cur_dir,"%s", CSimPty::FD_PRI_NETWKDIR); //This will specify the current dir to execute the command
			sprintf(command,"%s\\angserver.exe -script %s\\%s", CSimPty::FN_AIMSUN, 
				CSimPty::FD_PRI_NETWKDIR,CSimPty::FN_GETSITEID_PY);
		}
		else{//Dev
			sprintf(cur_dir,"%s", CSimPty::FD_DEV_NETWKDIR); //This will specify the current dir to execute the command
			sprintf(command,"%s\\angserver.exe -script %s\\%s", CSimPty::FN_AIMSUN, 
				CSimPty::FD_DEV_NETWKDIR,CSimPty::FN_GETSITEID_PY);
		}

		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonGetSiteIDToFile",msg);
		msg.Format("cur_dir=%s",cur_dir);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonGetSiteIDToFile",msg);

		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir,					// pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		msg.Format("Waiting for AIMSUN to get site ID of simulated sites......");
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonGetSiteIDToFile",msg);

		//[5] Must Wait for AIMSUN to close before proceeding
		int timeout=CSimPty::SIM_DURSEC*1000; //change to millised
		WaitForSingleObject(m_hProcess, timeout);
		
		msg.Format("AIMSUN completed gettting site ID of simulated sites......");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","runPythonGetSiteIDToFile",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","runPythonGetSiteIDToFile",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","runPythonGetSiteIDToFile","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//runPythonGetSiteIDToFile()

//Use Standard Process Call (CreateProcess) to call AIMSUN NG
//Then connect to socket started by DLL
BOOL CSimulationApp::runPythonGetSectIDToFile()
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on AIMSUN home dir
	CString networkdir="";
	int index=0;

	try{
		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle		= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength				= sizeof(sec_attrib);

		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
//		sprintf(cur_dir,"%s", CSimPty::FN_AIMSUN); //set to be ntwk specific so that Python script is generic
		//Use python script
		if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
			sprintf(cur_dir,"%s", CSimPty::FD_PRI_NETWKDIR); 
			sprintf(command,"%s\\angserver.exe -script %s\\%s", CSimPty::FN_AIMSUN, 
				CSimPty::FD_PRI_NETWKDIR,CSimPty::FN_GETSECTID_PY);
		}
		else{//Dev
			sprintf(cur_dir,"%s", CSimPty::FD_DEV_NETWKDIR); 
			sprintf(command,"%s\\angserver.exe -script %s\\%s", CSimPty::FN_AIMSUN, 
				CSimPty::FD_DEV_NETWKDIR,CSimPty::FN_GETSECTID_PY);
		}

		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonGetSectIDToFile",msg);
		msg.Format("cur_dir=%s",cur_dir);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonGetSectIDToFile",msg);
		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir,					// pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		msg.Format("Waiting for AIMSUN to get Section ID of links......");
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonGetSectIDToFile",msg);

		//[5] Must Wait for AIMSUN to close before proceeding
		int timeout=CSimPty::SIM_DURSEC*1000; //change to millised
		WaitForSingleObject(m_hProcess, timeout);
		
		msg.Format("AIMSUN completed gettting Section ID of links......");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","runPythonGetSectIDToFile",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","runPythonGetSectIDToFile",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","runPythonGetSectIDToFile","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//runPythonGetSectIDToFile()


void CSimulationApp::OnDevelopmentUpdatenetwork() 
{
	// TODO: Add your command handler code here
	CDlgUpdateNetwork dlgUpdateNetwork;
	dlgUpdateNetwork.DoModal();
}//OnDevelopmentUpdatenetwork



void CSimulationApp::OnGenLPFiles() 
{
	// TODO: Add your command handler code here
	CString msg;
	try{
		//Note that env is already set at first dialog prompted to user
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","OnGenLPFiles","Called");
		launchGlideSMDataGen();
		AfxMessageBox("Completed generating historical LP files",MB_ICONINFORMATION|MB_OK);
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","OnGenLPFiles",msg);
	}			
}//end OnGenLPFiles

void CSimulationApp::OnDevtSetSignalControlPlans() 
{
	// TODO: Add your command handler code here
	CDlgSetSignalCP setSignalCPDlg;
	setSignalCPDlg.DoModal();
}//end OnDevtSetSignalControlPlans

void CSimulationApp::setSignalControlPlanToAIMSUN(CString newNetwork,CString m_SPFilename,CString m_CPID_Am,CString m_CPID_Inter,CString m_CPID_Pm,CString m_CPID_Night)
{ 
	CString msg;
	bool isPauseOk=false;
	CString m_ListZoneAtt=""; //just pass in blank string
	try{
		//Note that env is already set at first dialog prompted to user
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","setSgnalControlPlanToAIMSUN","Called");
		//[1] Pause Engine. Includes stop Corba, pause sending jobs
		if(pDevEngine==NULL) {
			throw new exception("SDE not launched yet, cannot perform function ...");
		}
		else{
			int option1=AfxMessageBox("Step 1: Do you wish to pause the SimDevEngine for network update?",MB_ICONQUESTION|MB_OKCANCEL);
			if(option1==IDOK){
				isPauseOk=pDevEngine->pauseEngine(CSimPty::RELOAD_FTP);  //considered a network change
			}
			else{
				throw new exception("Step 1: Process cancelled because user does not wish to pause engine");
			}

			if(isPauseOk==false){
				throw new exception("Step 1: Unable to Pause Engine for FTP, Engine is probably running a job, please try later.");
			}
			else{
				AfxMessageBox("Step 2: Setting signal phase timing from files to simulation network",MB_ICONINFORMATION|MB_OK);
				for(int t=0;t<4;t++){
					//before that need to write some input parameters into file for the python script
					//taki find better way
					if(m_SPFilename.Find("Weekday")>=0 || m_SPFilename.Find("Wkday")>=0){
						if(t==0 && m_CPID_Am.GetLength()>0){
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_WKDAY_AM,m_CPID_Am); //No need day cat info
							//[2] SimHo 20051121 Run python script to GetSiteID to file
							runPythonSetSignalControlPlan();
						}
						if(t==1 && m_CPID_Inter.GetLength()>0) {
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_WKDAY_INTER,m_CPID_Inter); //No need day cat info
							runPythonSetSignalControlPlan();
						}
						if(t==2 && m_CPID_Pm.GetLength()>0) {
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_WKDAY_PM,m_CPID_Pm); //No need day cat info
							runPythonSetSignalControlPlan();
						}
						if(t==3 && m_CPID_Night.GetLength()>0) {
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_WKDAY_NIGHT,m_CPID_Night); //No need day cat info
							runPythonSetSignalControlPlan();
						}
					}
					else if(m_SPFilename.Find("Saturday")>=0 || m_SPFilename.Find("Sat")>=0){
						if(t==0 && m_CPID_Am.GetLength()>0) {
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_SAT_AM,m_CPID_Am); //No need day cat info
							runPythonSetSignalControlPlan();
						}
						if(t==1 && m_CPID_Inter.GetLength()>0) {
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_SAT_INTER,m_CPID_Inter); //No need day cat info
							runPythonSetSignalControlPlan();
						}
						if(t==2 && m_CPID_Pm.GetLength()>0){ 
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_SAT_PM,m_CPID_Pm); //No need day cat info
							runPythonSetSignalControlPlan();
						}
						if(t==3 && m_CPID_Night.GetLength()>0){ 
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_SAT_NIGHT,m_CPID_Night); //No need day cat info
							runPythonSetSignalControlPlan();
						}
					}
					else if(m_SPFilename.Find("Sunday")>=0 || m_SPFilename.Find("Sun")>=0){
						if(t==0 && m_CPID_Am.GetLength()>0){ 
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_SUN_AM,m_CPID_Am); //No need day cat info
							runPythonSetSignalControlPlan();
						}
						if(t==1 && m_CPID_Inter.GetLength()>0){ 
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_SUN_INTER,m_CPID_Inter); //No need day cat info
							runPythonSetSignalControlPlan();
						}
						if(t==2 && m_CPID_Pm.GetLength()>0) {
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_SUN_PM,m_CPID_Pm); //No need day cat info
							runPythonSetSignalControlPlan();
						}
						if(t==3 && m_CPID_Night.GetLength()>0) {
							pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SETSIGNALCP_PY,newNetwork,m_ListZoneAtt,CSimPty::CAT_SUN_NIGHT,m_CPID_Night); //No need day cat info
							runPythonSetSignalControlPlan();
						}
					}
					else{
						throw new exception("Unknown day category");
					}					
				}//run thru 4 time periods

				int option3=AfxMessageBox("Step 3: Do you wish to rename and copy the network into the DevNetwork Folder?",MB_ICONQUESTION|MB_OKCANCEL);
				if(option3==IDOK){
					pDevEngine->writeNetworkUpdateInputToFile(CSimPty::FN_SAVENETWORK_PY,newNetwork,m_ListZoneAtt,CSimPty::NA_CAT_DAYTIME,CSimPty::DUMMY_CP); //No need day cat info
					//[5] SimHo 20051121  Run python script to GetSectID to file
					runPythonSaveNetworkToFolder();
				}//else does not constitute an error

				//[6] Within this method, will start Corba and set port so that jobs can continue
				AfxMessageBox("Step 4: SimApp will now restart SimDevEngine",MB_ICONINFORMATION|MB_OK);
				//Within this method, will start Corba and set port so that jobs can continue
				pDevEngine->restartEngine(CSimPty::RELOAD_FTP);

				AfxMessageBox("Completed setting control plans to network",MB_ICONINFORMATION|MB_OK);
			}//isPauseOk=ok
		}//SDE not null
	}
	catch(exception e){
		AfxMessageBox(e.what(),MB_ICONSTOP|MB_OK);
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","setSgnalControlPlanToAIMSUN",msg);
	}			
}//end setSgnalControlPlanToAIMSUN


BOOL CSimulationApp::runPythonSetSignalControlPlan()
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on AIMSUN home dir
	CString networkdir="";
	int index=0;

	try{
		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle		= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength				= sizeof(sec_attrib);

		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
//		sprintf(cur_dir,"%s", CSimPty::FN_AIMSUN); //set to be ntwk specific so that Python script is generic
		//Use python script
		if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
			sprintf(cur_dir,"%s", CSimPty::FD_PRI_NETWKDIR); 
			sprintf(command,"%s\\angserver.exe -script %s\\%s", CSimPty::FN_AIMSUN, 
				CSimPty::FD_PRI_NETWKDIR,CSimPty::FN_SETSIGNALCP_PY);
		}
		else{//Dev
			sprintf(cur_dir,"%s", CSimPty::FD_DEV_NETWKDIR); 
			sprintf(command,"%s\\angserver.exe -script %s\\%s", CSimPty::FN_AIMSUN, 
				CSimPty::FD_DEV_NETWKDIR,CSimPty::FN_SETSIGNALCP_PY);
		}

		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonSetSignalControlPlan",msg);
		msg.Format("cur_dir=%s",cur_dir);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonSetSignalControlPlan",msg);

		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir,					// pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		msg.Format("Waiting for AIMSUN to set signal control plan ......");
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonSetSignalControlPlan",msg);

		//[5] Must Wait for AIMSUN to close before proceeding
		int timeout=CSimPty::SIM_DURSEC*1000; //change to millised
		WaitForSingleObject(m_hProcess, timeout);
		
		msg.Format("AIMSUN completed setting signal control plan ......");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","runPythonSetSignalControlPlan",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","runPythonSetSignalControlPlan",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","runPythonGetSectIDToFile","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//runPythonSetSignalControlPlan()

BOOL CSimulationApp::runPythonSaveNetworkToFolder()
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on AIMSUN home dir
	CString networkdir="";
	int index=0;

	try{
		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle		= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength				= sizeof(sec_attrib);

		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
		//Use python script
		if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
			sprintf(cur_dir,"%s", CSimPty::FD_PRI_NETWKDIR); 
			sprintf(command,"%s\\angserver.exe -script %s\\%s", CSimPty::FN_AIMSUN, 
				CSimPty::FD_PRI_NETWKDIR,CSimPty::FN_SAVENETWORK_PY);
		}
		else{//Dev
			sprintf(cur_dir,"%s", CSimPty::FD_DEV_NETWKDIR); 
			sprintf(command,"%s\\angserver.exe -script %s\\%s", CSimPty::FN_AIMSUN, 
				CSimPty::FD_DEV_NETWKDIR,CSimPty::FN_SAVENETWORK_PY);
		}

		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonSaveNetworkToFolder",msg);
		msg.Format("cur_dir=%s",cur_dir);
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonSaveNetworkToFolder",msg);

		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir,					// pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		msg.Format("Waiting for AIMSUN to update network to folder ......");
		CLogger::writeLog(CLogger::DBG,"CSimulationApp","runPythonSaveNetworkToFolder",msg);

		//[5] Must Wait for AIMSUN to close before proceeding
		int timeout=CSimPty::SIM_DURSEC*1000; //change to millised
		WaitForSingleObject(m_hProcess, timeout);
		
		msg.Format("AIMSUN completed saving network to correct folder ......");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","runPythonSaveNetworkToFolder",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","runPythonSaveNetworkToFolder",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","runPythonSaveNetworkToFolder","Unknown exception");
		return FALSE;
	}
	return ret;
}//runPythonSaveNetworkToFolder()

void CSimulationApp::OnOpeCollecthistoricalspdata() 
{
	if(CSimPty::getStartingPort()==CSimPty::SOCK_SECPORT){//PSS only. Double protection
		if(CSimPty::getIsCollectSPData()==false){
			// TODO: Add your command handler code here
			CSimPty::setIsCollectSPData(true);  //once true, start time for SP Data collection is also set. Used to track the amt of data collected
			CSimPty::setIsGenerateSPFile(false); //reset to not wrting data yet
	
			AfxMessageBox("SimApp will now start to collect historical SP data.",MB_ICONINFORMATION|MB_OK);
		}
		else{
			AfxMessageBox("SimApp already collecting historical SP data.",MB_ICONINFORMATION|MB_OK);
		}
	}//PSS
}//OnOpeCollecthistoricalspdata

//Called from SimOpeEngine when finish generating files
void CSimulationApp::finishGenerateSPFiles() 
{
	CString msg;
	try{
		// TODO: Add your command handler code here
		if(CSimPty::getStartingPort()==CSimPty::SOCK_SECPORT){//PSS. Double protection
			CSimPty::setIsGenerateSPFile(false); //stop writing file
			//no need to set stop collecting data cos maybe user wants to continue collecting data

			//Cannot call this cos will blk processes if user is not around to click ok
			//AfxMessageBox("Completed generating historical SP Files",MB_ICONINFORMATION|MB_OK);
			msg.Format("Completed generating historical SP Files.");
			CLogger::writeLog(CLogger::DBG,"CSimulationApp","finishGenerateSPFiles",msg);

		}//PSS
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","finishGenerateSPFiles",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","finishGenerateSPFiles","Unknown exception");
	}
}//finishGenerateSPFiles

void CSimulationApp::OnOpeGenerateSPFiles() 
{
	CString msg;
	try{
		// TODO: Add your command handler code here
		if(CSimPty::getStartingPort()==CSimPty::SOCK_SECPORT){//PSS. Double protection
			if(CSimPty::getIsCollectSPData()==false){
				AfxMessageBox("No data has been collected. Unable to generate historical SP files.",MB_ICONINFORMATION|MB_OK);
			}
			else if(CSimPty::getIsGenerateSPFile()==true){			
				AfxMessageBox("SimApp already generating historical SP files.",MB_ICONINFORMATION|MB_OK);
			}
			else{			
				CTimeSpan timeDuration=CSimPty::getSPDataDuration();
				int numHours=timeDuration.GetTotalHours();
				msg.Format("Num of hours of data=%d. Do you wish to generate SP files based on this amount of data?",numHours);
				int option1=AfxMessageBox(msg,MB_ICONQUESTION|MB_OKCANCEL);
				
				if(option1==IDOK){
					msg.Format("Do you wish to stop data collection after file generation?\nIf not, data will continue to be added after file generation");
					int option2=AfxMessageBox(msg,MB_ICONQUESTION|MB_YESNO);
					if(option2==IDYES){//write file, stop data
						CSimPty::setIsCollectSPData(false);  //stop data collection
						CSimPty::setIsGenerateSPFile(true); //start writing file
					}
					else{ //write file but continue data collection
						CSimPty::setIsCollectSPData(true);  
						CSimPty::setIsGenerateSPFile(true); //start writing file
					}
					if(pOpeEngine!=NULL){
						msg.Format("Num of hours of data=%d. User selected to generate SP Files",numHours);
						CLogger::writeLog(CLogger::DBG,"CSimulationApp","OnOpeGenerateSPFiles",msg);
						
						//use a thread bcos do not want to hang other processes in SimOpeEngine
						pOpeEngine->startSubGenerateSPFileThread();
					}
				}
				else{
					msg.Format("Num of hours of data=%d. User cancelled request to generate SP Files",numHours);
					CLogger::writeLog(CLogger::DBG,"CSimulationApp","OnOpeGenerateSPFiles",msg);
				}
			}
		}//PSS
		//SSS already blocked at menu level
	}
		catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","OnOpeGenerateSPFiles",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimulationApp","OnOpeGenerateSPFiles","Unknown exception");
	}	
}//OnOpeGenerateSPFiles

void CSimulationApp::OnDevtEditvmsactionAvms() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEAVMS);
	actionValueDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsactionEvms() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEEVMS);
	actionValueDlg.DoModal();	
	
}

void CSimulationApp::OnDevtEditvmsactionTvms() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETVMS);
	actionValueDlg.DoModal();		
}

void CSimulationApp::OnDevtEditvmsactionVsl() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEVSL);
	actionValueDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsactionKpetid() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETID);
	actionValueDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsMapAvmskpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEAVMS);
	actionMapDlg.DoModal();		
}

void CSimulationApp::OnDevtEditvmsMapEvmskpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEEVMS);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsMapTidkpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETID);
	actionMapDlg.DoModal();	
	
}

void CSimulationApp::OnDevtEditvmsMapTvmskpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETVMS);
	actionMapDlg.DoModal();	
	
}

void CSimulationApp::OnDevtEditvmsMapVslkpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEVSL);
	actionMapDlg.DoModal();	

}

void CSimulationApp::OnOpeEditvmsactionAvmskpe() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEAVMS);
	actionValueDlg.DoModal();
}

void CSimulationApp::OnOpeEditvmsactionEvmskpe() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEEVMS);
	actionValueDlg.DoModal();
}

void CSimulationApp::OnOpeEditvmsactionTidkpe() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETID);
	actionValueDlg.DoModal();
}

void CSimulationApp::OnOpeEditvmsactionTvmskpe() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETVMS);
	actionValueDlg.DoModal();
}

void CSimulationApp::OnOpeEditvmsactionVslkpe() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEVSL);
	actionValueDlg.DoModal();
}

void CSimulationApp::OnOpeEditvmsMapAvmskpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEAVMS);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnOpeEditvmsMapEvmskpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEEVMS);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnOpeEditvmsMapTidkpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETID);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnOpeEditvmsMapTvmskpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETVMS);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnOpeEditvmsMapVslkpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEVSL);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsassoclinksTfskpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETFS);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsassoclinksBarrierkpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEBARRIER);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsassoclinksTledkpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETLED);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsactionTledkpe() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETLED);
	actionValueDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsactionTfskpe() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPETFS);
	actionValueDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsactionBarrierkpe() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPEBARRIER);
	actionValueDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsassoclinksLuskpe() 
{
	// TODO: Add your command handler code here
	CDlgMainActionMap actionMapDlg;
	actionMapDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPELUS);
	actionMapDlg.DoModal();	
}

void CSimulationApp::OnDevtEditvmsactionLuskpe() 
{
	// TODO: Add your command handler code here
	CDlgActionValue actionValueDlg;
	actionValueDlg.setEqtTypeForGUIEnv(CSimPty::IP_CTR_KPELUS);
	actionValueDlg.DoModal();	
}

