// IWMonitor.cpp : Defines the class behaviors for the application.
//

#include "stdafx.h"
#include "IWMonitor.h"
#include "IWMonitorDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CIWMonitorApp

BEGIN_MESSAGE_MAP(CIWMonitorApp, CWinApp)
	//{{AFX_MSG_MAP(CIWMonitorApp)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG
	ON_COMMAND(ID_HELP, CWinApp::OnHelp)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CIWMonitorApp construction

CIWMonitorApp::CIWMonitorApp()
{
	// TODO: add construction code here,
	// Place all significant initialization in InitInstance
}

/////////////////////////////////////////////////////////////////////////////
// The one and only CIWMonitorApp object

CIWMonitorApp theApp;

/////////////////////////////////////////////////////////////////////////////
// CIWMonitorApp initialization

BOOL CIWMonitorApp::InitInstance()
{
	
	
	AfxEnableControlContainer();

    HANDLE mMutex = CreateMutex(NULL, FALSE, "IWMonitor");
    if (mMutex == NULL)
    {
        // Failure
		AfxMessageBox("Initialize failed!");
		return FALSE;
    }
    else if (GetLastError() == ERROR_ALREADY_EXISTS)
    {
		AfxMessageBox("The program already exist!");
		return FALSE;
    }
	///////////////////////////////////////
	
	


	// Standard initialization
	// If you are not using these features and wish to reduce the size
	//  of your final executable, you should remove from the following
	//  the specific initialization routines you do not need.

#ifdef _AFXDLL
	Enable3dControls();			// Call this when using MFC in a shared DLL
#else
	Enable3dControlsStatic();	// Call this when linking to MFC statically
#endif

	CIWMonitorDlg dlg;
	m_pMainWnd = &dlg;
	int nResponse = dlg.DoModal();
	if (nResponse == IDOK)
	{
		// TODO: Place code here to handle when the dialog is
		//  dismissed with OK
	}
	else if (nResponse == IDCANCEL)
	{
		// TODO: Place code here to handle when the dialog is
		//  dismissed with Cancel
	}

	// Since the dialog has been closed, return FALSE so that we exit the
	//  application, rather than start the application's message pump.
	return FALSE;
}


CString CIWMonitorApp::GetCurrentIWPath()
{
	char buf[MAX_PATH];
	CString sPath;
	DWORD dRes = GetModuleFileName(NULL, buf, MAX_PATH);         // size of buffer
	sPath = buf;
	
	
	int nPos = sPath.ReverseFind('\\');
	sPath = sPath.Left(nPos);



	return sPath;
	
}
