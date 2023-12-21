// ProfileConfig.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "ProfileConfig.h"
#include "UserProfileDlg.h"
#include "FunctionControl.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CProfileConfig dialog


CProfileConfig::CProfileConfig(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CProfileConfig::IDD, pParent)
{
	//{{AFX_DATA_INIT(CProfileConfig)
	m_StrEditProfileID = _T("");
	m_StrEditProfileDesc = _T("");
	//}}AFX_DATA_INIT
}


void CProfileConfig::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CProfileConfig)
	DDX_Control(pDX, IDC_CHK_ZONE_BASED, m_ChkZoneBased);
	DDX_Control(pDX, IDC_RAD_PLATFORM, m_RadPlatform);
	DDX_Control(pDX, IDC_RAD_FALLBACK, m_RadFallback);
	DDX_Control(pDX, IDC_RAD_BOTH, m_RadBoth);
	DDX_Control(pDX, IDC_CHK_TRAINING_FLAG, m_ChkTrainingFlag);
	DDX_Control(pDX, IDC_FUNCTION_LIST, m_FunctionList);
	DDX_Control(pDX, IDC_EDIT_PROFILE_ID, m_EditProfileID);
	DDX_Control(pDX, IDC_EDIT_PROFILE_DESCRIPTION, m_EditProfileDesc);
	DDX_Text(pDX, IDC_EDIT_PROFILE_ID, m_StrEditProfileID);
	DDV_MaxChars(pDX, m_StrEditProfileID, 10);
	DDX_Text(pDX, IDC_EDIT_PROFILE_DESCRIPTION, m_StrEditProfileDesc);
	DDV_MaxChars(pDX, m_StrEditProfileDesc, 50);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CProfileConfig, CDialog)
	//{{AFX_MSG_MAP(CProfileConfig)
	ON_BN_CLICKED(IDC_BTN_UNCHECK_ALL, OnBtnUncheckAll)
	ON_BN_CLICKED(IDC_BTN_CHECK_SEL_FUNC, OnBtnCheckSelFunc)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CProfileConfig message handlers

BOOL CProfileConfig::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	CUserProfileDlg *pParentWnd = (CUserProfileDlg*)this->GetParent();

	CReportCtrl *pFunctionList = &m_FunctionList;
	pFunctionList->SetGridLines(TRUE);
	pFunctionList->SetCheckboxes(TRUE);
	pFunctionList->SetHeadings(_T("Function ID, 200; Description, 366"));
	
	//display function list
	int i, iSize = pParentWnd->aFunctionList.GetSize(); 
	for ( i = 0; i < iSize; i++) {
		pFunctionList->InsertItem(i, pParentWnd->aFunctionList[i].sFUNC_ID, 
									 pParentWnd->aFunctionList[i].sFUNC_DESC); 			
	}
	pFunctionList->Sort(0, TRUE);

	if (sOpMode == "New") {
		m_EditProfileID.SetWindowText(""); 
		m_EditProfileDesc.SetWindowText(""); 
		m_RadBoth.SetCheck(1);
		m_RadPlatform.SetCheck(0);
		m_RadFallback.SetCheck(0);
		m_ChkTrainingFlag.SetCheck(0);

		int j, k = pFunctionList->GetItemCount(); 
		for (j = 0; j < k; j++) { 	
			pFunctionList->SetCheck(j, FALSE);
		}
	}

	if (sOpMode == "Mod") {
		m_EditProfileID.SetWindowText(stIWUserProfileConfig.sPROFILE_ID); 
		m_EditProfileDesc.SetWindowText(stIWUserProfileConfig.sPROFILE_DESC); 
		if (stIWUserProfileConfig.rZONE_BASED == 0) {
			m_ChkZoneBased.SetCheck(0);
		}
		else {
			m_ChkZoneBased.SetCheck(1);
		}
		if (stIWUserProfileConfig.rTRAINING_FLAG == 0) {
			m_ChkTrainingFlag.SetCheck(0);
		}
		else {
			m_ChkTrainingFlag.SetCheck(1);
		}
		if (stIWUserProfileConfig.sCONTROL_MODE == "FCM") {
			m_RadBoth.SetCheck(0);
			m_RadPlatform.SetCheck(0);
			m_RadFallback.SetCheck(1);
		}
		else if (stIWUserProfileConfig.sCONTROL_MODE == "PCM") {
			m_RadBoth.SetCheck(0);
			m_RadPlatform.SetCheck(1);
			m_RadFallback.SetCheck(0);
		}
		else {
			m_RadBoth.SetCheck(1);
			m_RadPlatform.SetCheck(0);
			m_RadFallback.SetCheck(0);
		}

		int i, j;
		int k = pFunctionList->GetItemCount(); 
		int l = stIWUserProfileConfig.iItemCount;
		for (i = 0; i < l; i++) {
			for (j = 0; j < k; j++) { 
				if (stIWUserProfileConfig.aFUNC_LIST[i].sFUNC_ID == pFunctionList->GetItemText(j, COL_FUNCTION_ID)) {
					pFunctionList->SetCheck(j, TRUE);
					break;
				}
			}
		}
		m_EditProfileID.EnableWindow(FALSE); 
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CProfileConfig::OnOK() 
{
	CString str;
	int i, k, iSize;
	CUserProfileDlg *pParentWnd = (CUserProfileDlg*)this->GetParent();
	BOOL bThisProfileBelongsToAUser = FALSE;
	BOOL bThisProfileHas_CONFIG_IW_USER = FALSE;
	BOOL bOtherUserHas_CONFIG_IW_USER = FALSE;

	//profile id
	m_EditProfileID.GetWindowText(str); 
	str.TrimLeft(); 
	str.TrimRight(); 
	if (str.GetLength() == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Profile Configuration";
		ErrorDlg.m_sMsg = "Please fill in data ! ";
		ErrorDlg.DoModal();
		m_EditProfileID.SetFocus();
		return;
	}
	else {
		str.MakeUpper();
		stIWUserProfileConfig.sPROFILE_ID = str;
	}

	//profile description
	m_EditProfileDesc.GetWindowText(str); 
	str.TrimLeft(); 
	str.TrimRight(); 
	if (str.GetLength() == 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Profile Configuration";
		ErrorDlg.m_sMsg = "Please fill in data ! ";
		ErrorDlg.DoModal();	
		m_EditProfileDesc.SetFocus();
		return;
	}
	else {
		stIWUserProfileConfig.sPROFILE_DESC = str;
	}

	//zone based
	stIWUserProfileConfig.rZONE_BASED = 0;
	if (m_ChkZoneBased.GetCheck() == 1) stIWUserProfileConfig.rZONE_BASED = 1;

	//training flag
	stIWUserProfileConfig.rTRAINING_FLAG = 0;
	if (m_ChkTrainingFlag.GetCheck() == 1) stIWUserProfileConfig.rTRAINING_FLAG = 1;

	//control mode
	stIWUserProfileConfig.sCONTROL_MODE = "BOTH";
	if (m_RadPlatform.GetCheck() == 1) stIWUserProfileConfig.sCONTROL_MODE = "PCM";
	if (m_RadFallback.GetCheck() == 1) stIWUserProfileConfig.sCONTROL_MODE = "FCM";
	
	//function list
	CReportCtrl *pFunctionList = &m_FunctionList;
	stIWUserProfileConfig.iItemCount = pFunctionList->GetCheckedItemCount(); 

	k = 0;
	iSize = pFunctionList->GetItemCount();
	for (i = 0; i < iSize; i++) {
		if (pFunctionList->IsItemChecked(i) == TRUE) {
			stIWUserProfileConfig.aFUNC_LIST[k].sFUNC_ID = pFunctionList->GetItemText(i, COL_FUNCTION_ID);
			stIWUserProfileConfig.aFUNC_LIST[k].sFUNC_DESC = pFunctionList->GetItemText(i, COL_FUNCTION_DESC);
			if (stIWUserProfileConfig.aFUNC_LIST[k].sFUNC_ID == "CONFIG_IW_USER") bThisProfileHas_CONFIG_IW_USER = TRUE;
			k++;
		}
	}

	//check at least one user can do CONFIG_IW_USER
	if (sOpMode == "Mod") {
		CFunctionControl m_FunctionControl;
		int i, iSize = pParentWnd->aUserList.GetSize();

		for (i = 0; i < iSize; i++) {
			if (pParentWnd->aUserList[i].sPROFILE_ID == stIWUserProfileConfig.sPROFILE_ID) {
				bThisProfileBelongsToAUser = TRUE;
			}
			else {
				if (m_FunctionControl.IsFunctionValid_User(pParentWnd->aUserList[i].sUSER_ID, "CONFIG_IW_USER") == TRUE) {
					bOtherUserHas_CONFIG_IW_USER = TRUE;
					break;
				}
			}
		}

		if ((bOtherUserHas_CONFIG_IW_USER == FALSE) 
			&& (bThisProfileBelongsToAUser == TRUE) 
			&& (bThisProfileHas_CONFIG_IW_USER == FALSE)) {
			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "User & Profile Configuration";
			ErrorDlg.m_sMsg = "This modification can not be approved! At least one user should have CONFIG_IW_USER function.";
			ErrorDlg.DoModal();	
			return;

		}
	}

	//check duplicated profile id
	if (sOpMode == "New") {
		iSize = pParentWnd->aProfileList.GetSize();
		for (i = 0; i < iSize; i++) {
			if (stIWUserProfileConfig.sPROFILE_ID == pParentWnd->aProfileList[i].sPROFILE_ID) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Profile Configuration";
				ErrorDlg.m_sMsg = "The Profile ID exists already ! ";
				ErrorDlg.DoModal();	
				m_EditProfileID.SetFocus();
				return;
			}
		}
	}

	//ok
	pParentWnd->stIWUserProfileConfig = stIWUserProfileConfig;
	
	CDialog::OnOK();
}


void CProfileConfig::OnBtnUncheckAll() 
{
	CReportCtrl *pFunctionList = &m_FunctionList;
	pFunctionList->UnCheckAllItems();	
}


void CProfileConfig::OnBtnCheckSelFunc() 
{
	CReportCtrl *pFunctionList = &m_FunctionList;
	int iSelListIdx, iSize = pFunctionList->GetSelectedItemCount();
	if (iSize > 0) {
		if (iSize == 1) {
			iSelListIdx = pFunctionList->GetSelectionMark();
			pFunctionList->CheckItem(iSelListIdx);
		}
		else {
			POSITION pos = pFunctionList->GetFirstSelectedItemPosition();
			while (pos) {
				iSelListIdx = pFunctionList->GetNextSelectedItem(pos);
				pFunctionList->CheckItem(iSelListIdx);
			}
		}
	}
	pFunctionList->UnSelectAllItems();
}


void CProfileConfig::OnSysCommand(UINT nID, LPARAM lParam) 
{
	CControllableDialog::OnSysCommand(nID, lParam);
}


void CProfileConfig::OnCancel() 
{	
	CDialog::OnCancel();
}
