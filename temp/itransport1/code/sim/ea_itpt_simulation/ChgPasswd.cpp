// ChgPasswd.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "ChgPasswd.h"
#include "Crypto.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CChgPasswd dialog


CChgPasswd::CChgPasswd(CWnd* pParent /*=NULL*/)
	: CDialog(CChgPasswd::IDD, pParent)
{
	//{{AFX_DATA_INIT(CChgPasswd)
	m_DBLivePwdValue = _T("");
	m_DBHistPwdValue = _T("");
	//}}AFX_DATA_INIT
}


void CChgPasswd::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CChgPasswd)
	DDX_Control(pDX, IDC_CHECK2, m_DBLivePwd);
	DDX_Control(pDX, IDC_CHECK1, m_DBHistPwd);
	DDX_Text(pDX, IDC_EDIT1, m_DBLivePwdValue);
	DDX_Text(pDX, IDC_EDIT2, m_DBHistPwdValue);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CChgPasswd, CDialog)
	//{{AFX_MSG_MAP(CChgPasswd)
	ON_BN_CLICKED(IDC_CHECK2, OnDBLivePwd)
	ON_BN_CLICKED(IDC_CHECK1, OnDBHistPwd)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CChgPasswd message handlers

void CChgPasswd::OnDBLivePwd() 
{
	// TODO: Add your control notification handler code here
	
}

void CChgPasswd::OnDBHistPwd() 
{
	// TODO: Add your control notification handler code here
	
}

void CChgPasswd::OnOK() 
{
	// TODO: Add extra validation here
	CCrypto m_Crypto;
	CString sReturnStr;
    CString variable;
	CString dbLivePwdValue; // user newly updated password for LIVE DB
	CString dbHistPwdValue; // user newly updated password for HIST DB

	UpdateData(TRUE);

	// encrypt DB_LIVEPWD 
	if (m_DBLivePwd.GetCheck() == 1) {
		dbLivePwdValue = m_DBLivePwdValue;

		m_Crypto.pData = &m_DBLivePwdValue;
	    sReturnStr = m_Crypto.EncryptStr();
		if (sReturnStr != "OK") {
			CLogger::writeLog(CLogger::ERR,"CSimPty","loadFromPwdFile", "Failed to decrypt password for DB_LIVEPWD");
		}
	    // update CSimPty::DB_LIVEPWD
		CSimPty::assignPassword("DB_LIVEPWD", dbLivePwdValue);
	    // Create CSimPty::DB_ENCRYPTLIVEPWD for output encrypt password into file.
		CSimPty::assignPassword("DB_ENCRYPTLIVEPWD", m_DBLivePwdValue);
	}
	
	// encrypt DB_HISTPWD 
	if (m_DBHistPwd.GetCheck() == 1) {
		dbHistPwdValue = m_DBHistPwdValue;

		m_Crypto.pData = &m_DBHistPwdValue;
	    sReturnStr = m_Crypto.EncryptStr();
		if (sReturnStr != "OK") {
			CLogger::writeLog(CLogger::ERR,"CSimPty","loadFromPwdFile", "Failed to decrypt password for DB_HISTPWD");
		}

	    // update CSimPty::DB_HISTPWD
		CSimPty::assignPassword("DB_HISTPWD", dbHistPwdValue);
	    // Create CSimPty::DB_ENCRYPTHISTPWD for output encrypt password into file.
		CSimPty::assignPassword("DB_ENCRYPTHISTPWD", m_DBHistPwdValue);

	}

	// output the encrypted passwords into password.properties
	if ((m_DBLivePwd.GetCheck() == 1) || (m_DBHistPwd.GetCheck() == 1)){
		CSimPty::writePasswordFile();
	}
	//Sim Ho 20051221
	((CSimulationApp*)AfxGetApp())->pauseAndRestartEngineForPwdChg();

	CDialog::OnOK();
}//OnOK

BOOL CChgPasswd::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	m_DBHistPwd.SetCheck(0);
	m_DBLivePwd.SetCheck(0);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}
