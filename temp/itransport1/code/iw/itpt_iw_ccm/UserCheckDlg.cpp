// UserCheckDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UserCheckDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CUserCheckDlg dialog

CUserCheckDlg::CUserCheckDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CUserCheckDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUserCheckDlg)
	m_sPassword = _T("");
	m_sLoginID = _T("");
	//}}AFX_DATA_INIT
}

void CUserCheckDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUserCheckDlg)
	DDX_Control(pDX, IDOK, m_Ok);
	DDX_Control(pDX, IDCANCEL, m_cancel);
	DDX_Control(pDX, IDC_EDIT_LOGIN_ID, m_cLoginID);
	DDX_Text(pDX, IDC_EDIT_PASSWORD, m_sPassword);
	DDX_Text(pDX, IDC_EDIT_LOGIN_ID, m_sLoginID);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CUserCheckDlg, CDialog)
	//{{AFX_MSG_MAP(CUserCheckDlg)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUserCheckDlg message handlers

void CUserCheckDlg::OnOK()
{
	UpdateData(TRUE);
	sLoginID = m_sLoginID;
	sPassword = m_sPassword;

	CDialog::OnOK();
}

BOOL CUserCheckDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();

	if (m_mode == USER_CHECK)
	{
		SetWindowText("User Authorization Check");
		m_cancel.EnableWindow(TRUE);
		m_cLoginID.ModifyStyle(0, ES_UPPERCASE);
	}

	if (m_mode == SSH_LOGIN)
	{
		SetWindowText("SSH Credentials");
		m_cancel.EnableWindow(FALSE);
		m_cLoginID.ModifyStyle(ES_UPPERCASE, 0);
	}
	m_cLoginID.SetFocus();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CUserCheckDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CUserCheckDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}
