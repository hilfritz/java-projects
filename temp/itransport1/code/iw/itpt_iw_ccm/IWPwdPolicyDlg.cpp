// IWPwdPolicyDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "IWPwdPolicyDlg.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CIWPwdPolicyDlg dialog


CIWPwdPolicyDlg::CIWPwdPolicyDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CIWPwdPolicyDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CIWPwdPolicyDlg)
	m_Expiry = 0;
	m_Reminder = 0;
	m_Retry = 0;
	//}}AFX_DATA_INIT
}


void CIWPwdPolicyDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CIWPwdPolicyDlg)
	DDX_Text(pDX, IDC_EDIT_RETRY, m_Retry);
	DDX_Text(pDX, IDC_EDIT_EXPIRY, m_Expiry);
	DDX_Text(pDX, IDC_EDIT_REMINDER, m_Reminder);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CIWPwdPolicyDlg, CDialog)
	//{{AFX_MSG_MAP(CIWPwdPolicyDlg)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CIWPwdPolicyDlg message handlers


BOOL CIWPwdPolicyDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CGlobeVar::ST_PwdPolicy stTmp;
	long lPasswordExpiryDays;						
	long lPasswordExpiryDaysW;						
	long lLoginRetryLimitation;						

	if (pApp->m_OIUserProfileCfg.GetIWPwdPolicy(&stTmp) != TRUE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Password Policy";
		ErrorDlg.m_sMsg = "Password policy load failed !";
		ErrorDlg.DoModal();			

		lPasswordExpiryDays = PASSWORD_EXPIRY_DAYS;	
		lPasswordExpiryDaysW = PASSWORD_EXPIRY_DAYS_W;
		lLoginRetryLimitation = LOGIN_RETRY_LIMITATION;
	}
	else {
		lPasswordExpiryDays = stTmp.lPasswordExpiryDays;	
		lPasswordExpiryDaysW = stTmp.lPasswordExpiryDaysW;
		lLoginRetryLimitation = stTmp.lLoginRetryLimitation;
	}
	
	m_Expiry = lPasswordExpiryDays;
	m_Reminder = lPasswordExpiryDaysW;
	m_Retry = lLoginRetryLimitation;
	
	UpdateData(FALSE);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CIWPwdPolicyDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{
	CControllableDialog::OnSysCommand(nID, lParam);
}


void CIWPwdPolicyDlg::OnCancel() 
{
	CDialog::OnCancel();
}


void CIWPwdPolicyDlg::OnOK() 
{
	if (UpdateData(TRUE) == FALSE) return;
	
	if (m_Retry <= 0) {
		ErrMsg();
		GetDlgItem(IDC_EDIT_RETRY)->SetFocus();
		return;
	}

	if (m_Expiry <= 0) {
		ErrMsg();
		GetDlgItem(IDC_EDIT_EXPIRY)->SetFocus();
		return;
	}
	
	if ((m_Reminder <= 0) || (m_Reminder > m_Expiry)) {
		ErrMsg();
		GetDlgItem(IDC_EDIT_REMINDER)->SetFocus();
		return;
	}

	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pIWApp->m_pMainWnd);
	CString sUserID = pFrame->m_Globe.sCurrentUserID;

	if (pIWApp->m_OIUserProfileCfg.WriteIWPwdPolicy(sUserID, m_Expiry, m_Reminder, m_Retry) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Password Policy";
		ErrorDlg.m_sMsg = "Password policy modify failed ! ";
		ErrorDlg.DoModal();		
	}
	else {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Password Policy";
		ErrorDlg.m_sMsg = "Password policy modify successful ! ";
		ErrorDlg.DoModal();	
	}
	
	CDialog::OnOK();
}


void CIWPwdPolicyDlg::ErrMsg() 
{
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "Password Policy";
	ErrorDlg.m_sMsg = "The entered value is invalid !";
	ErrorDlg.DoModal();	
}

