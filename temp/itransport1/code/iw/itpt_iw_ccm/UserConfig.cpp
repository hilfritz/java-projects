// UserConfig.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UserConfig.h"
#include "UserProfileDlg.h"
#include "Crypto.h"
#include "FunctionControl.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CUserConfig dialog


CUserConfig::CUserConfig(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CUserConfig::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUserConfig)
	m_StrEditUserID = _T("");
	m_StrEditUserName = _T("");
	m_StrEditUserPassword = _T("");
	m_StrEditUserPassword2 = _T("");
	m_StrEditUserDesc = _T("");
	//}}AFX_DATA_INIT
}


void CUserConfig::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUserConfig)
	DDX_Control(pDX, IDC_CHK_BLOCKED, m_ChkBlocked);
	DDX_Control(pDX, IDC_EDIT_USER_PASSWORD2, m_EditUserPassword2);
	DDX_Control(pDX, IDC_EDIT_USER_PASSWORD, m_EditUserPassword);
	DDX_Control(pDX, IDC_EDIT_USER_NAME, m_EditUserName);
	DDX_Control(pDX, IDC_EDIT_USER_ID, m_EditUserID);
	DDX_Control(pDX, IDC_EDIT_USER_DESCRIPTION, m_EditUserDesc);
	DDX_Control(pDX, IDC_COMBO_PROFILE_ID, m_CboProfileID);
	DDX_Text(pDX, IDC_EDIT_USER_ID, m_StrEditUserID);
	DDV_MaxChars(pDX, m_StrEditUserID, 10);
	DDX_Text(pDX, IDC_EDIT_USER_NAME, m_StrEditUserName);
	DDV_MaxChars(pDX, m_StrEditUserName, 50);
	DDX_Text(pDX, IDC_EDIT_USER_PASSWORD, m_StrEditUserPassword);
	DDV_MaxChars(pDX, m_StrEditUserPassword, 100);
	DDX_Text(pDX, IDC_EDIT_USER_PASSWORD2, m_StrEditUserPassword2);
	DDV_MaxChars(pDX, m_StrEditUserPassword2, 100);
	DDX_Text(pDX, IDC_EDIT_USER_DESCRIPTION, m_StrEditUserDesc);
	DDV_MaxChars(pDX, m_StrEditUserDesc, 50);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CUserConfig, CDialog)
	//{{AFX_MSG_MAP(CUserConfig)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUserConfig message handlers


BOOL CUserConfig::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	CUserProfileDlg *pParentWnd = (CUserProfileDlg*)this->GetParent();
		
	// add into dropdown list
	m_CboProfileID.ResetContent();
	int i, iSize = pParentWnd->aProfileList.GetSize();
	for (i = 0; i < iSize; i++) {
		m_CboProfileID.AddString(pParentWnd->aProfileList[i].sPROFILE_ID);
	}
		
	if (sOpMode == "New") {
		m_EditUserID.SetWindowText(""); 
		m_EditUserName.SetWindowText(""); 
		m_EditUserPassword.SetWindowText(""); 
		m_EditUserPassword2.SetWindowText(""); 
		m_EditUserDesc.SetWindowText(""); 
		m_CboProfileID.SetWindowText(""); 
		m_ChkBlocked.SetCheck(0);
	}

	if (sOpMode == "Mod") {
		m_EditUserID.SetWindowText(stIWUserConfig.sUSER_ID); 
		m_EditUserName.SetWindowText(stIWUserConfig.sUSER_NAME); 
		
		//decrypt password
		CCrypto m_Crypto;
		m_Crypto.pData = &stIWUserConfig.sPASSWORD;
		CString sRetStr = m_Crypto.DecryptStr();
		if (sRetStr != "OK") {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "User Configuration";
			ErrorDlg.m_sMsg = "Password decrypt failed !\n" + sRetStr;
			ErrorDlg.DoModal();	
			stIWUserConfig.sPASSWORD = "";
		}

		sOldPassword = stIWUserConfig.sPASSWORD;	//record old password
		int l, iLen = stIWUserConfig.sPASSWORD.GetLength();
		if (iLen < 20) {
			for (l = 0; l < 20 - iLen; l++) {
				stIWUserConfig.sPASSWORD += " ";
			}
		}
		m_EditUserPassword.SetWindowText(stIWUserConfig.sPASSWORD); 
		m_EditUserPassword2.SetWindowText(stIWUserConfig.sPASSWORD); 
		m_EditUserDesc.SetWindowText(stIWUserConfig.sUSER_DESC); 
		CString str;
		for (int i = 0; i < m_CboProfileID.GetCount(); i++) {
			m_CboProfileID.GetLBText(i, str);
			if (str == stIWUserConfig.sPROFILE_ID) {
				m_CboProfileID.SetCurSel(i);
				break;
			}
		}
		if (stIWUserConfig.rBlocked != 0) {
			m_ChkBlocked.SetCheck(1);
		}
		else {
			m_ChkBlocked.SetCheck(0);
		}
		m_EditUserID.EnableWindow(FALSE); 
	}
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CUserConfig::ErrMsg()
{
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "User Configuration";
	ErrorDlg.m_sMsg = "Please fill in data ! ";
	ErrorDlg.DoModal();	
}

BOOL CUserConfig::isPWDValid_Upper(CString pwdStr)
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

BOOL CUserConfig::isPWDValid_Lower(CString pwdStr)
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

BOOL CUserConfig::isPWDValid_Number(CString pwdStr)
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

BOOL CUserConfig::isPWDValid_Punct(CString pwdStr)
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

BOOL CUserConfig::isPWDValid(CString pwdStr) 
{
	return (pwdStr.GetLength()>=MIN_PW_CHAR) 
		&& (pwdStr.GetLength()<=MAX_PW_CHAR) 
		&& isPWDValid_Lower(pwdStr) 
		&& isPWDValid_Upper(pwdStr) 
		&& isPWDValid_Number(pwdStr)
		&& isPWDValid_Punct(pwdStr);
}

void CUserConfig::OnOK() 
{
	CString str;
	int idx, i, iSize;
	CUserProfileDlg *pParentWnd = (CUserProfileDlg*)this->GetParent();
	BOOL bThisUserCan_CONFIG_IW_USER = FALSE;
	BOOL bOtherUserCan_CONFIG_IW_USER = FALSE;

	//user id
	m_EditUserID.GetWindowText(str); 
	str.TrimLeft(); 
	str.TrimRight(); 
	if (str.GetLength() == 0) {
		ErrMsg();	
		m_EditUserID.SetFocus();
		return;
	}
	else {
		str.MakeUpper();
		stIWUserConfig.sUSER_ID = str;
	}

	//user name
	m_EditUserName.GetWindowText(str); 
	str.TrimLeft(); 
	str.TrimRight(); 
	if (str.GetLength() == 0) {
		ErrMsg();	
		m_EditUserName.SetFocus();
		return;
	}
	else {
		stIWUserConfig.sUSER_NAME = str;
	}

	//check duplicated user id first
	if (sOpMode == "New") {
		iSize = pParentWnd->aUserList.GetSize();
		for (i = 0; i < iSize; i++) {
			if (stIWUserConfig.sUSER_ID == pParentWnd->aUserList[i].sUSER_ID) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "User Configuration";
				ErrorDlg.m_sMsg = "The User ID exists already ! ";
				ErrorDlg.DoModal();	
				m_EditUserID.SetFocus();
				return;
			}
		}
	}

	//password
	m_EditUserPassword.GetWindowText(str); 
	str.TrimLeft(); 
	str.TrimRight(); 
	if (str.GetLength() == 0) {
		ErrMsg();	
		m_EditUserPassword.SetFocus();
		return;
	}
	else if( str.CompareNoCase(stIWUserConfig.sUSER_ID) == 0 ||
		str.CompareNoCase(stIWUserConfig.sUSER_NAME) == 0 )
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "User Configuration";
		ErrorDlg.m_sMsg = "Password cannot be the same as the User ID / User Name!";
		ErrorDlg.DoModal();
		m_EditUserPassword.SetWindowText("");
		m_EditUserPassword2.SetWindowText("");
		m_EditUserPassword.SetFocus();
		return;
	}
// 	if (str.GetLength() > 20) {
// 		IWErrorMsgDlg ErrorDlg;
// 		ErrorDlg.m_sTitle = "User Configuration";
// 		ErrorDlg.m_sMsg = "The maximal password length is 20 characters ! ";
// 		ErrorDlg.DoModal();	
// 		m_EditUserPassword.SetFocus();
// 		return;
// 	}
// 	else {
// 		stIWUserConfig.sPASSWORD = str;
// 	}

	stIWUserConfig.sPASSWORD = str;

	//password2
	m_EditUserPassword2.GetWindowText(str); 
	str.TrimLeft(); 
	str.TrimRight(); 
	if (str.GetLength() == 0) {
		ErrMsg();	
		m_EditUserPassword2.SetFocus();
		return;
	}
	else {
		if (str != stIWUserConfig.sPASSWORD) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "User Configuration";
			ErrorDlg.m_sMsg = "The repeated password is not correct ! ";
			ErrorDlg.DoModal();	
			m_EditUserPassword2.SetWindowText("");
			m_EditUserPassword2.SetFocus(); 
			return;
		}
	}

	sNewPassword = stIWUserConfig.sPASSWORD;	//record new password

	if ((sOpMode == "New") || (sOldPassword != sNewPassword))
	{
		CString pwdWarningMessage;
		pwdWarningMessage.Format("The password must has at least %d characters but not more than %d characters, and at least one lowercase letter, one uppercase letter, one number and one special character.", MIN_PW_CHAR, MAX_PW_CHAR);
		pwdWarningMessage += " Please choose a new one!";

		if (!isPWDValid(sNewPassword)) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "User Password";
			ErrorDlg.m_sMsg = pwdWarningMessage;
			ErrorDlg.DoModal();		

			return;
		} 
	}

	//encrypt password
	CCrypto m_Crypto;
	m_Crypto.pData = &stIWUserConfig.sPASSWORD;
	CString sRetStr = m_Crypto.EncryptStr();
	if ( sRetStr != "OK") {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "User Configuration";
		ErrorDlg.m_sMsg = "Password encrypt failed !\n" + sRetStr;
		ErrorDlg.DoModal();	
		return;
	}

	//description
	m_EditUserDesc.GetWindowText(str); 
	str.TrimLeft(); 
	str.TrimRight(); 
	if (str.GetLength() == 0) {
		ErrMsg();	
		m_EditUserDesc.SetFocus();
		return;
	}
	else {
		stIWUserConfig.sUSER_DESC = str;
	}

	//profile id
	idx = m_CboProfileID.GetCurSel();
	if (idx >= 0) {
		m_CboProfileID.GetLBText(idx, str);
		stIWUserConfig.sPROFILE_ID = str;
	}
	else {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "User Configuration";
		ErrorDlg.m_sMsg = "Please choose a profile ! ";
		ErrorDlg.DoModal();	
		m_CboProfileID.SetFocus();
		return;
	}

	//last password date
	if ((sOpMode == "New") || (sOldPassword != sNewPassword)) {
		CTime myTime = CTime::GetCurrentTime();
		stIWUserConfig.lLAST_PWD_DATE = myTime.GetTime(); // time in second	
	}

	//Block status
	if (m_ChkBlocked.GetCheck() != 0) {
		stIWUserConfig.rBlocked = 1;
	}
	else {
		stIWUserConfig.rBlocked = 0;
	}

	//check at least one user can do CONFIG_IW_USER
	if (sOpMode == "Mod") {
		CFunctionControl m_FunctionControl;
		int i, iSize = pParentWnd->aUserList.GetSize();

		if (m_FunctionControl.IsFunctionValid_Profile(stIWUserConfig.sPROFILE_ID, "CONFIG_IW_USER") == TRUE) {	
			bThisUserCan_CONFIG_IW_USER = TRUE;
		}
		else {
			for (i = 0; i < iSize; i++) {
				if (pParentWnd->aUserList[i].sUSER_ID != stIWUserConfig.sUSER_ID) {
					if (m_FunctionControl.IsFunctionValid_Profile(pParentWnd->aUserList[i].sPROFILE_ID, "CONFIG_IW_USER") == TRUE) {	
						bOtherUserCan_CONFIG_IW_USER = TRUE;
						break;
					}
				}
			}
		}

		if ((bOtherUserCan_CONFIG_IW_USER == FALSE) && (bThisUserCan_CONFIG_IW_USER == FALSE)) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "User & Profile Configuration";
			ErrorDlg.m_sMsg = "This modification can not be approved! At least one user should have CONFIG_IW_USER function.";
			ErrorDlg.DoModal();	
			return;
		}
	}

	//ok
	pParentWnd->stIWUserConfig = stIWUserConfig;

	CDialog::OnOK();
}


void CUserConfig::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);
}


void CUserConfig::OnCancel() 
{	
	CDialog::OnCancel();
}
