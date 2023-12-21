// T3ConfirmDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: T3ConfirmDlg.cpp
//
// Objective: Visual C++ CT3ConfirmDlg class implementation
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified :
//            Yang xiaobo 01/10/2005
//
// Remarks	:
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "T3ConfirmDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CT3ConfirmDlg dialog

CT3ConfirmDlg::CT3ConfirmDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CT3ConfirmDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CT3ConfirmDlg)
	m_sUserID = _T("");
	m_sPassword = _T("");
	//}}AFX_DATA_INIT
}

void CT3ConfirmDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CT3ConfirmDlg)
	DDX_Text(pDX, IDC_LOGINID, m_sUserID);
	DDX_Text(pDX, IDC_EDIT_PASSWORD, m_sPassword);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CT3ConfirmDlg, CDialog)
	//{{AFX_MSG_MAP(CT3ConfirmDlg)
	ON_BN_CLICKED(IDC_YES, OnYes)
	ON_BN_CLICKED(IDC_NO_ABORT, OnNo)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CT3ConfirmDlg message handlers

void CT3ConfirmDlg::OnYes()
{
	// Is Function valid
	if (IsUserValid() == false)
		return;

	CIWApp *pApp = (CIWApp*) AfxGetApp();
	pApp->pCorbaIW->GetIwCorbaClient()->StartT3(pApp->sUserID, true);

	CDialog::OnOK();
}

void CT3ConfirmDlg::OnNo()
{
	if (IsUserValid() == false)
		return;

	CIWApp *pApp = (CIWApp*) AfxGetApp();
	pApp->pCorbaIW->GetIwCorbaClient()->StartT3(pApp->sUserID, false);

	CDialog::OnOK();
}

/*************************************************************************
 *
 * IsUserValid()
 *
 * Parameter :
 *
 *
 * Return Value:
 *
 *  bool   - True if valid ,false otherwise
 *
 * Description:
 *   Checking is it a valid user in system, and whether this user belong to Duty Officer group.
 *
 ************************************************************************/
bool CT3ConfirmDlg::IsUserValid()
{
	UpdateData(TRUE);

	CIWApp *pIWApp = (CIWApp*) AfxGetApp();

	CLocDbHandler m_LocDbHandler;
	m_LocDbHandler.Db_Read_IWUser(&pIWApp->aUserList);
	m_LocDbHandler.Db_Read_IWFunc(&pIWApp->aFunctionList);
	m_LocDbHandler.Db_Read_IWUserProfile(&pIWApp->aProfileList);

	CString sUserID = m_sUserID;
	CString sPassword = m_sPassword;

	CFunctionControl m_FunctionControl;
	m_FunctionControl.iDataSource = 1;
	m_FunctionControl.sUserID = sUserID;
	if (m_FunctionControl.IsPasswordMatched(sUserID, sPassword) != TRUE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "User password is not correct !";
		ErrorDlg.DoModal();
		return false;
	}

	if (m_FunctionControl.GetUserTitle() != "DO") {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Current user is not a Duty Officer,\ncan not start control service !";
		ErrorDlg.DoModal();
		return false;
	}

	return true;
}

BOOL CT3ConfirmDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();		//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	// TODO: Add extra initialization here

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CT3ConfirmDlg::DestroyT3ConfirmDlg()
{
	CDialog::OnCancel();
}

void CT3ConfirmDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CT3ConfirmDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

