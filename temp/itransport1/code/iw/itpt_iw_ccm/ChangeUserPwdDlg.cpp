// ChangeUserPwdDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: ChangeUserPwdDlg.cpp 
//
// Objective: Visual C++ CChangeUserPwdDlg class implementation
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : 
//            Yang xiaobo 01/10/2005
//
// Remarks	: This class is to implement change user password functionality.
// ------------------------------------------------------------------------- //
#include "stdafx.h"
#include "iw.h"
#include "ChangeUserPwdDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CChangeUserPwdDlg dialog


CChangeUserPwdDlg::CChangeUserPwdDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CChangeUserPwdDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CChangeUserPwdDlg)
	//}}AFX_DATA_INIT
}


void CChangeUserPwdDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CChangeUserPwdDlg)
	DDX_Control(pDX, IDC_EDIT_OLD_PWD, m_OldPassword);
	DDX_Control(pDX, IDC_EDIT_NEW_PWD2, m_NewPassword2);
	DDX_Control(pDX, IDC_EDIT_NEW_PWD, m_NewPassword);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CChangeUserPwdDlg, CDialog)
	//{{AFX_MSG_MAP(CChangeUserPwdDlg)
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CChangeUserPwdDlg message handlers

BOOL CChangeUserPwdDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	idx = -1;

	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	sCurrentUserID = pFrame->m_Globe.sCurrentUserID;

	int i, iSize = pFrame->m_Globe.aUserList.GetSize();
	for (i = 0; i < iSize; i++) {
		stIWUserConfig = pFrame->m_Globe.aUserList[i];
		if (stIWUserConfig.sUSER_ID == sCurrentUserID) {
			idx = i;
			sOldPassword = stIWUserConfig.sPASSWORD;
			sCurrentUserName = stIWUserConfig.sUSER_NAME;
			m_Crypto.pData = &sOldPassword;
			CString sRetStr = m_Crypto.DecryptStr();
			if (sRetStr != "OK") {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Change User Password";
				ErrorDlg.m_sMsg = "Password decrypt failed!\n" + sRetStr;
				ErrorDlg.DoModal();
				sOldPassword = "";
			}
			break;
		}
	}

	m_OldPassword.SetFocus();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

BOOL CChangeUserPwdDlg::isPWDValid_Upper(CString pwdStr)
{
	for (int i=0; i<pwdStr.GetLength();i++)
	{
		if (isalpha(pwdStr[i]) && isupper(pwdStr[i]))
		{
			return TRUE;;
		} 
	}

	return FALSE;
}

BOOL CChangeUserPwdDlg::isPWDValid_Lower(CString pwdStr)
{
	for (int i=0; i<pwdStr.GetLength();i++)
	{
		if (isalpha(pwdStr[i]) && islower(pwdStr[i]))
		{
			return TRUE;;
		} 
	}
	
	return FALSE;
}

BOOL CChangeUserPwdDlg::isPWDValid_Number(CString pwdStr)
{
	for (int i=0; i<pwdStr.GetLength();i++)
	{
		if (isdigit(pwdStr[i]))
		{
			return TRUE;;
		} 
	}
	
	return FALSE;
}

BOOL CChangeUserPwdDlg::isPWDValid_Punct(CString pwdStr)
{
	for (int i=0; i<pwdStr.GetLength();i++)
	{
		// All punctuation marks in C programming are:
		// ! " # $ % & ' ( ) * + , - . / : ; < = > ? @ [ \ ] ^ _ ` { | } ~
		if (ispunct(pwdStr[i])) 
		{
			return TRUE;;
		} 
	}
	
	return FALSE;
}

BOOL CChangeUserPwdDlg::isPWDValid(CString pwdStr) 
{
	return (pwdStr.GetLength()>=MIN_PW_CHAR) 
		&& (pwdStr.GetLength()<=MAX_PW_CHAR) 
		&& isPWDValid_Lower(pwdStr) 
		&& isPWDValid_Upper(pwdStr) 
		&& isPWDValid_Number(pwdStr)
		&& isPWDValid_Punct(pwdStr); //Special Character
}


void CChangeUserPwdDlg::OnOK() 
{
	CString str;

	if (idx == -1) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Change User Password";
		ErrorDlg.m_sMsg = "Can not find current user information ! ";
		ErrorDlg.DoModal();		
		m_OldPassword.SetFocus();		
		return;
	}

	//old password
	m_OldPassword.GetWindowText(str); 
	str.TrimLeft(); 
	str.TrimRight(); 
	if (str.GetLength() == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Change User Password";
		ErrorDlg.m_sMsg = "Please fill in data ! ";
		ErrorDlg.DoModal();		
		m_OldPassword.SetFocus();
		return;
	}
	else {
		if (str != sOldPassword) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Change User Password";
			ErrorDlg.m_sMsg = "Old password is not correct ! ";
			ErrorDlg.DoModal();	
			return;
		}
	}
	
	//new password
	m_NewPassword.GetWindowText(str); 
	str.TrimLeft(); 
	str.TrimRight(); 
	if (str.GetLength() == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Change User Password";
		ErrorDlg.m_sMsg = "Please fill in data ! ";
		ErrorDlg.DoModal();		
		m_NewPassword.SetFocus();
		return;
	}
	else {
		if (str == sOldPassword) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Change User Password";
			ErrorDlg.m_sMsg = "You still use the old password,\nplease choose a new one ! ";
			ErrorDlg.DoModal();		
			m_NewPassword.SetFocus();
			return;
		}
		else if ( str.CompareNoCase(sCurrentUserID) == 0
			     || str.CompareNoCase(sCurrentUserName) == 0 )
		{
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Change User Password";
			ErrorDlg.m_sMsg = "Password cannot be the same as the User ID / User Name, please choose a new one ! ";
			ErrorDlg.DoModal();		
			m_NewPassword.SetFocus();
			return;
		}
		else {
			stIWUserConfig.sPASSWORD = str;
		}
	}

	CString pwdWarningMessage;
	pwdWarningMessage.Format("The password must has at least %d characters but not more than %d characters, and at least one lowercase letter, one uppercase letter, one number and one special character.", MIN_PW_CHAR, MAX_PW_CHAR);
	pwdWarningMessage += " Please choose a new one!";

	//new password2
	m_NewPassword2.GetWindowText(str); 
	str.TrimLeft(); 
	str.TrimRight(); 
	if (str.GetLength() == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Change User Password";
		ErrorDlg.m_sMsg = "Please fill in data ! ";
		ErrorDlg.DoModal();		
		m_NewPassword2.SetFocus();
		return;
	}
	else if (str != stIWUserConfig.sPASSWORD) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Change User Password";
			ErrorDlg.m_sMsg = "The repeated password is not correct ! ";
			ErrorDlg.DoModal();
			m_NewPassword2.SetWindowText("");
			m_NewPassword2.SetFocus(); 
			return;
	} else if (!isPWDValid(str)) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Change User Password";
		ErrorDlg.m_sMsg = pwdWarningMessage;
		ErrorDlg.DoModal();		
		m_NewPassword.SetFocus();
		return;
	} 
	
	//encrypt password
	CCrypto m_Crypto;
	m_Crypto.pData = &stIWUserConfig.sPASSWORD;
	CString sRetStr = m_Crypto.EncryptStr();
	if ( sRetStr != "OK") {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Change User Password";
		ErrorDlg.m_sMsg = "Password encrypt failed !\n" + sRetStr;
		ErrorDlg.DoModal();
		return;		
	}

	//last password date
	CTime myTime = CTime::GetCurrentTime();
	stIWUserConfig.lLAST_PWD_DATE = myTime.GetTime(); // time in second	

	//save to database
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	if (pIWApp->m_OIUserProfileCfg.Modify_IWUser(sCurrentUserID, &stIWUserConfig) == FALSE) {
	    IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Change User Password";
		ErrorDlg.m_sMsg = "User Password change failed ! ";
		ErrorDlg.DoModal();
	}
	else {
	    IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 3;
		ErrorDlg.m_sTitle = "Change User Password";
		ErrorDlg.m_sMsg = "User Password change successful ! ";
		ErrorDlg.DoModal();

		//update GloveVar
		CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		pFrame->m_Globe.aUserList[idx] = stIWUserConfig;
	}
		
	CDialog::OnOK();
}


void CChangeUserPwdDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);
}


void CChangeUserPwdDlg::OnCancel() 
{
	CDialog::OnCancel();
}

BOOL CChangeUserPwdDlg::OnHelpInfo(HELPINFO* pHelpInfo) 
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH,
			HH_DISPLAY_TOPIC,
			NULL);
		hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/Fax/Change password.htm",		
			HH_DISPLAY_TOPIC,
			NULL) ;		
	}
	
	return(TRUE);
}
