// FBServerSelDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "FBServerSelDlg.h"
#include "Telnet.h"
#include "IWErrorLog.h"
#include "ConfigFile.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog log;
static enum { OIM1, OIM2, TIM1, TIM2, TEM1, TEM2 };
static const int dlgServerItem[] = { IDC_OIM1, IDC_OIM2, IDC_TIM1, IDC_TIM2, IDC_TEM1, IDC_TEM2 };

static const char* serverList[] = {
	"OIM1",
	"OIM2",
	"TIM1",
	"TIM2",
	"TEM1",
	"TEM2"
};

/////////////////////////////////////////////////////////////////////////////
// CFBServerSelDlg dialog

CFBServerSelDlg::CFBServerSelDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CFBServerSelDlg::IDD, pParent), m_server(OIM1), m_ipAddress("")
{
	//{{AFX_DATA_INIT(CFBServerSelDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}

void CFBServerSelDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CFBServerSelDlg)
	DDX_Control(pDX, IDC_STATUS, m_status);
	DDX_Control(pDX, IDC_OIM1, m_oim1);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CFBServerSelDlg, CDialog)
	//{{AFX_MSG_MAP(CFBServerSelDlg)
	ON_BN_CLICKED(IDC_OIM1, OnOim1)
	ON_BN_CLICKED(IDC_OIM2, OnOim2)
	ON_BN_CLICKED(IDC_TIM1, OnTim1)
	ON_BN_CLICKED(IDC_TIM2, OnTim2)
	ON_BN_CLICKED(IDC_TEM1, OnTem1)
	ON_BN_CLICKED(IDC_TEM2, OnTem2)
	ON_BN_CLICKED(IDC_REFRESH, OnRefresh)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CFBServerSelDlg message handlers

void CFBServerSelDlg::OnOK()
{
	m_ipAddress = ipAddressList[m_server];
	//try {
		//CTelnet telnet;
		//telnet.Connect(ipAddressList[m_server]);
	//}
	//catch (CTelnetException& ex) {
		//log.InsertExceptionError("Telnet exception", ex.GetMessage());
		//m_status.SetWindowText(CString("Status: Failed to connect to ") + serverList[m_server] + " server");
	//}
	CDialog::OnOK();
}

void CFBServerSelDlg::OnOim1()
{
	m_server = OIM1;
}

void CFBServerSelDlg::OnOim2()
{
	m_server = OIM2;
}

void CFBServerSelDlg::OnTim1()
{
	m_server = TIM1;
}

void CFBServerSelDlg::OnTim2()
{
	m_server = TIM2;
}

void CFBServerSelDlg::OnTem1()
{
	m_server = TEM1;
}

void CFBServerSelDlg::OnTem2()
{
	m_server = TEM2;
}

void CFBServerSelDlg::OnRefresh()
{
	m_status.SetWindowText("Status: Loading fallback servers' IP address from config file...");
	LoadIPAddress();
	m_status.SetWindowText("Status: Attepmt to connect to fallback servers...");
	CTelnet telnet;
	for (int i = 0; i < NO_OF_SERVER; ++i)
	{
		if (listedServer[i])
		{
			try {
				m_status.SetWindowText(CString("Status: Connecting to ") + CString(serverList[i]) + " server");
				telnet.LazyConnect(ipAddressList[i], SSH_PORT);
			}
			catch (CTelnetException& ex)
			{
				log.InsertExceptionError("Telnet exception", ex.GetMessage());
				m_status.SetWindowText(CString("Status: Failed to connect to ") + serverList[i] + " server");
				GetDlgItem(dlgServerItem[i])->EnableWindow(FALSE);
				GetDlgItem(dlgServerItem[i])->SetWindowText(CString(serverList[i]) + " (Offline)");
				continue;
			}
			m_status.SetWindowText(CString("Status: Successfully connected to ") + serverList[i] + " server");
			GetDlgItem(dlgServerItem[i])->EnableWindow(TRUE);
			GetDlgItem(dlgServerItem[i])->SetWindowText(CString(serverList[i]) + " (Online)");
		}
	}
	m_status.SetWindowText("Status: Ready");
}

void CFBServerSelDlg::LoadIPAddress()
{
	CIWApp* pApp = (CIWApp*) AfxGetApp();

	CString paramFile;
	paramFile.Format(CGlobeVar::CCM_PATH + "SettingFB.cfg");

	if (!pApp->m_pConfigFile->SetConfigFile(paramFile))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Load Fallback Config File, please check the SettingFB.cfg file.";
		Dlg.DoModal();

		for (int i = 0; i < NO_OF_SERVER; ++i)
		{
			GetDlgItem(dlgServerItem[i])->EnableWindow(FALSE);
			listedServer[i] = false;
		}
		return;
	}

	for (int i = 0; i < NO_OF_SERVER; ++i)
	{
		_bstr_t ip = "";
		if(!pApp->m_pConfigFile->GetTagValue(CString("[") + serverList[i] + "]", ip))
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = CString("Cannot Get ") + serverList[i] 
				+ " Field, please check the SettingFB.cfg file.";
			Dlg.DoModal();
			listedServer[i] = false;
		}
		else
			listedServer[i] = true;

		ipAddressList[i] = (char *)ip;
	}

	for (i = 0; i < NO_OF_SERVER; ++i)
	{
		if (!listedServer[i])
			GetDlgItem(dlgServerItem[i])->EnableWindow(FALSE);
		else
			GetDlgItem(dlgServerItem[i])->EnableWindow(TRUE);
	}
}

BOOL CFBServerSelDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	OnRefresh();
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CFBServerSelDlg::OnCancel() 
{
	// TODO: Add extra cleanup here
	
	CDialog::OnCancel();
}
