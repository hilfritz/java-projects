// SimEnv.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "SimEnv.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

int CSimEnv::simulationEnv_=0;
int CSimEnv::startingPort_=0;

/////////////////////////////////////////////////////////////////////////////
// CSimEnv dialog


CSimEnv::CSimEnv(CWnd* pParent /*=NULL*/)
	: CDialog(CSimEnv::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSimEnv)
	//}}AFX_DATA_INIT
}


void CSimEnv::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSimEnv)
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSimEnv, CDialog)
	//{{AFX_MSG_MAP(CSimEnv)
	ON_BN_CLICKED(IDC_OPE_SSS, OnOpeSss)
	ON_BN_CLICKED(IDC_OPE_PSS, OnOpePss)
	ON_BN_CLICKED(IDC_OFFLINE, OnOffline)
	ON_BN_CLICKED(IDC_DEV, OnDev)
	ON_WM_CANCELMODE()
	ON_WM_CAPTURECHANGED()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSimEnv message handlers

//IMPORTANT - Set the environment for entire system
void CSimEnv::OnOK() 
{
	CDialog::OnOK(); //Contains default behaviour, e.g. close window after use
	// TODO: Add extra validation here
	CString msg;
	UpdateData(true);
	CLogger::writeLog(CLogger::DBG,"CSimEnv","OnOK","Called ...");
	CSimPty::setCurrentSimEnv(simulationEnv_); //fixed variable
	CSimPty::setStartingPort(startingPort_);  //fixed variable
	CSimPty::setCurrentPort(startingPort_);

	((CSimulationApp*)AfxGetApp())->setupSimEnvironment();
}//end OnOK

void CSimEnv::OnOpeSss() 
{
	// TODO: Add your control notification handler code here
//	CheckRadioButton( IDC_OPE_PSS, IDC_OFFLINE, IDC_OPE_SSS);

	CLogger::writeLog(CLogger::INFO,"CSimEnv","OnOpeSss","Called");
	simulationEnv_=CSimPty::ENV_OPE;
	startingPort_=CSimPty::SOCK_PRIPORT; //opposite effect so that start with PRIPORT
}

void CSimEnv::OnOpePss() 
{
	// TODO: Add your control notification handler code here
	CLogger::writeLog(CLogger::INFO,"CSimEnv","OnOpePss","Called");
//	CheckRadioButton( IDC_OPE_SSS, IDC_OFFLINE, IDC_OPE_PSS);

	simulationEnv_=CSimPty::ENV_OPE;
	startingPort_=CSimPty::SOCK_SECPORT; //opposite effect so that start with PRIPORT
}

void CSimEnv::OnOffline() 
{
	// TODO: Add your control notification handler code here
	CLogger::writeLog(CLogger::INFO,"CSimEnv","OnOffline","Called");
	simulationEnv_=CSimPty::ENV_OFFLINE; //Special, no need to launch Corba intf with IFM
	startingPort_=CSimPty::SOCK_PRIPORT;  //Devt always Priport
}

void CSimEnv::OnDev() 
{
	// TODO: Add your control notification handler code here
	CLogger::writeLog(CLogger::INFO,"CSimEnv","OnDev","Called");
	simulationEnv_=CSimPty::ENV_DEV;
	startingPort_=CSimPty::SOCK_PRIPORT;   //Devt always Priport
}

void CSimEnv::OnCancel() 
{
	CLogger::writeLog(CLogger::DBG,"CSimEnv","OnCancel","Called");
	// TODO: Add extra cleanup here
	CDialog::OnCancel();
	((CSimulationApp*)AfxGetApp())->OnExit();
}

void CSimEnv::OnCancelMode() 
{
	CDialog::OnCancelMode();
	
	// TODO: Add your message handler code here
	
}

