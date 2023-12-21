// UserProfileDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UserProfileDlg.h"
#include "MainFrm.h"
#include "FunctionControl.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CUserProfileDlg dialog


CUserProfileDlg::CUserProfileDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CUserProfileDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUserProfileDlg)
	//}}AFX_DATA_INIT
}


void CUserProfileDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUserProfileDlg)
	DDX_Control(pDX, IDC_STATIC_USER_CONFIG, m_FrmUserConfig);
	DDX_Control(pDX, IDC_STATIC_PROFILE_CONFIG, m_FrmProfileConfig);
	DDX_Control(pDX, IDC_PROFILE_LIST, m_ProfileList);
	DDX_Control(pDX, IDC_FUNCTION_LIST, m_FunctionList);
	DDX_Control(pDX, IDC_BUTTON_MODIFY_USER, m_BtnModifyUser);
	DDX_Control(pDX, IDC_BUTTON_MODIFY_PROFILE, m_BtnModifyProfile);
	DDX_Control(pDX, IDC_BUTTON_DELETE_USER, m_BtnDeleteUser);
	DDX_Control(pDX, IDC_BUTTON_DELETE_PROFILE, m_BtnDeleteProfile);
	DDX_Control(pDX, IDC_BUTTON_ADD_USER, m_BtnAddUser);
	DDX_Control(pDX, IDC_BUTTON_ADD_PROFILE, m_BtnAddProfile);
	DDX_Control(pDX, IDC_USER_LIST, m_UserList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CUserProfileDlg, CDialog)
	//{{AFX_MSG_MAP(CUserProfileDlg)
	ON_BN_CLICKED(IDC_BUTTON_ADD_USER, OnButtonAddUser)
	ON_NOTIFY(NM_CLICK, IDC_USER_LIST, OnClickUserList)
	ON_NOTIFY(NM_CLICK, IDC_PROFILE_LIST, OnClickProfileList)
	ON_BN_CLICKED(IDC_BUTTON_ADD_PROFILE, OnButtonAddProfile)
	ON_BN_CLICKED(IDC_BUTTON_MODIFY_USER, OnButtonModifyUser)
	ON_BN_CLICKED(IDC_BUTTON_DELETE_USER, OnButtonDeleteUser)
	ON_BN_CLICKED(IDC_BUTTON_MODIFY_PROFILE, OnButtonModifyProfile)
	ON_BN_CLICKED(IDC_BUTTON_DELETE_PROFILE, OnButtonDeleteProfile)
	ON_COMMAND(ID_HELP, OnHelp)
	ON_COMMAND(ID_HELP_FINDER, OnHelpFinder)
	ON_WM_HELPINFO()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUserProfileDlg message handlers

BOOL CUserProfileDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	

	sUserID = pFrame->m_Globe.sCurrentUserID;

	CReportCtrl *pUserList = &m_UserList;
	pUserList->SetGridLines(TRUE);
	pUserList->SetHeadings(_T("User ID, 80; User Name, 120; Description, 150; Profile ID, 105"));

	CReportCtrl *pProfileList = &m_ProfileList;
	pProfileList->SetGridLines(TRUE);
	pProfileList->SetHeadings(_T("Profile ID, 80; Description, 150; Zone Based, 65; Training Flag, 65; Control Mode, 95"));

	CReportCtrl *pFunctionList = &m_FunctionList;
	pFunctionList->SetGridLines(TRUE);
	pFunctionList->SetHeadings(_T("Function ID, 200; Description, 366"));

	GetUserList();
	GetProfileList();
	GetFunctionList();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CUserProfileDlg::GetUserList()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	

	CReportCtrl *pUserList = &m_UserList;

	aUserList.RemoveAll(); 
	pUserList->DeleteAllItems(); 

	m_BtnModifyUser.EnableWindow(FALSE);
	m_BtnDeleteUser.EnableWindow(FALSE);

	if (pApp->m_OIUserProfileCfg.GetConfig_IWUser(&aUserList) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "User & Profile Configuration";
		ErrorDlg.m_sMsg = "User list load failed ! ";
		ErrorDlg.DoModal();
		aUserList.Copy(pFrame->m_Globe.aUserList);
	}
	
	//display user list
	int i, iSize = aUserList.GetSize();
	for (i = 0; i < iSize; i++) {
		pUserList->InsertItem(i, aUserList[i].sUSER_ID, 
								 aUserList[i].sUSER_NAME, 
								 aUserList[i].sUSER_DESC, 
								 aUserList[i].sPROFILE_ID); 			
	}
	pUserList->Sort(0, TRUE);

	pFrame->m_Globe.aUserList.Copy(aUserList);
}


void CUserProfileDlg::GetProfileList()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	

	CReportCtrl *pProfileList = &m_ProfileList;
	CReportCtrl *pFunctionList = &m_FunctionList;

	pProfileList->SetRedraw(FALSE);
	pFunctionList->SetRedraw(FALSE);
	
	aProfileList.RemoveAll(); 
	pProfileList->DeleteAllItems(); 
	pFunctionList->DeleteAllItems();
		
	m_BtnModifyProfile.EnableWindow(FALSE);
	m_BtnDeleteProfile.EnableWindow(FALSE);

	if (pApp->m_OIUserProfileCfg.GetConfig_IWUserProfile(&aProfileList) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "User & Profile Configuration";
		ErrorDlg.m_sMsg = "Profile list load failed ! ";
		ErrorDlg.DoModal();
		aProfileList.Copy(pFrame->m_Globe.aProfileList);
	}
	
	//display profile list
	CString sZoneBasedFlg = "";
	CString sTrnFlg = "";
	int i, iSize = aProfileList.GetSize();
	for (i = 0; i < iSize; i++) {
		sZoneBasedFlg = "No";
		if (aProfileList[i].rZONE_BASED == 1) sZoneBasedFlg = "Yes";
		sTrnFlg = "No";
		if (aProfileList[i].rTRAINING_FLAG == 1) sTrnFlg = "Yes";
		pProfileList->InsertItem(i, aProfileList[i].sPROFILE_ID, 
									aProfileList[i].sPROFILE_DESC,
									sZoneBasedFlg,
									sTrnFlg,
									aProfileList[i].sCONTROL_MODE); 			
	}
	pProfileList->Sort(0, TRUE);
		
	pFrame->m_Globe.aProfileList.Copy(aProfileList);

	pProfileList->SetRedraw(TRUE);
	pFunctionList->SetRedraw(TRUE);

}


void CUserProfileDlg::GetFunctionList()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	


	if (pApp->m_OIUserProfileCfg.GetConfig_IWFunc(&aFunctionList) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "User & Profile Configuration";
		ErrorDlg.m_sMsg = "Function list load failed ! ";
		ErrorDlg.DoModal();
		aFunctionList.Copy(pFrame->m_Globe.aFunctionList);
	}
	
	pFrame->m_Globe.aFunctionList.Copy(aFunctionList);
}


void CUserProfileDlg::OnClickUserList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	CReportCtrl *pList = &m_UserList;

	m_BtnModifyUser.EnableWindow(FALSE);
	m_BtnDeleteUser.EnableWindow(FALSE);

	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel >= 0) {
		m_BtnModifyUser.EnableWindow(TRUE);
		m_BtnDeleteUser.EnableWindow(TRUE);
	}
	
	*pResult = 0;
}


void CUserProfileDlg::OnClickProfileList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	CReportCtrl *pProfileList = &m_ProfileList;
	CReportCtrl *pFunctionList = &m_FunctionList;

	m_BtnModifyProfile.EnableWindow(FALSE);
	m_BtnDeleteProfile.EnableWindow(FALSE);
	pFunctionList->DeleteAllItems();

	int nSel = pProfileList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel >= 0) {
		m_BtnModifyProfile.EnableWindow(TRUE);
		m_BtnDeleteProfile.EnableWindow(TRUE);

		int i, iSize = aProfileList.GetSize();
		for (i = 0; i < iSize; i++) {
			if (pProfileList->GetItemText(nSel, COL_PROFILE_ID) == aProfileList[i].sPROFILE_ID) {
				//display function list
				int j, k = aProfileList[i].iItemCount;
				for (j = 0; j < k; j++) {
					pFunctionList->InsertItem(j, aProfileList[i].aFUNC_LIST[j].sFUNC_ID, 
												 aProfileList[i].aFUNC_LIST[j].sFUNC_DESC); 
					pFunctionList->EnableItem(j, FALSE); 
				}
				pFunctionList->Sort(0, TRUE);
				break;
			}
		}
	}
	
	*pResult = 0;
}


void CUserProfileDlg::OnButtonAddUser() 
{
	CUserConfig m_UserConfig;
	m_UserConfig.sOpMode = "New";
	int iRet = m_UserConfig.DoModal(); 
	if (iRet == IDOK) {
		CIWApp *pApp = (CIWApp*) AfxGetApp();
		if (pApp->m_OIUserProfileCfg.Add_IWUser(sUserID, &stIWUserConfig) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "User & Profile Configuration";
			ErrorDlg.m_sMsg = "New user create failed ! ";
			ErrorDlg.DoModal();	
		}
		else {
			GetUserList();
		}
	}	
}


void CUserProfileDlg::OnButtonModifyUser() 
{
	CReportCtrl *pList = &m_UserList;
	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel >= 0) {

		CUserConfig m_UserConfig;
		m_UserConfig.sOpMode = "Mod";

		int i, iSize = aUserList.GetSize();
		for (i = 0; i < iSize; i++) {
			if (pList->GetItemText(nSel, COL_USER_ID) == aUserList[i].sUSER_ID) {
				m_UserConfig.stIWUserConfig = aUserList[i];
				break;
			}
		}

		short prevBlockStatus = m_UserConfig.stIWUserConfig.rBlocked;

		int iRet = m_UserConfig.DoModal(); 
		if (iRet == IDOK) {
			CIWApp *pApp = (CIWApp*) AfxGetApp();
			if (pApp->m_OIUserProfileCfg.Modify_IWUser(sUserID, &stIWUserConfig) == FALSE) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "User & Profile Configuration";
				ErrorDlg.m_sMsg = "User information modify failed ! ";
				ErrorDlg.DoModal();	
			}
			else {
				GetUserList();

				if ((prevBlockStatus==1) && (m_UserConfig.stIWUserConfig.rBlocked == 0))
				{
					CString msg = "The user account ";
					msg += m_UserConfig.stIWUserConfig.sUSER_ID;
					msg += " has been unblocked! Please ask the user to login IW.";
					AfxMessageBox(msg);
				}
			}
		}		
	}
}


void CUserProfileDlg::OnButtonDeleteUser() 
{
	CReportCtrl *pList = &m_UserList;
	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	BOOL bCurrentUser = FALSE;

	if (nSel >= 0) {
		CIWApp *pApp = (CIWApp*) AfxGetApp();
		CFunctionControl m_FunctionControl;
	
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "User & Profile Configuration";
		ErrorDlg.m_sMsg = "This action will delete the selected user! Continue? ";
		ErrorDlg.nType = 2;
		int iAnswer = ErrorDlg.DoModal();

		if (iAnswer == IDYES) {
			//check at least one user can do CONFIG_IW_USER
			int i, iSize = aUserList.GetSize();
			int iCount = 0;
			for (i = 0; i < iSize; i++) {
				if (m_FunctionControl.IsFunctionValid_User(aUserList[i].sUSER_ID, "CONFIG_IW_USER") == TRUE) {
					iCount++;
					if (aUserList[i].sUSER_ID == pList->GetItemText(nSel, COL_USER_ID)) bCurrentUser = TRUE;
					if (iCount > 1) break;
				}
			}

			if ((iCount > 1) || ((iCount == 1) && (bCurrentUser == FALSE))) {
				if (pApp->m_OIUserProfileCfg.Delete_IWUser(sUserID, pList->GetItemText(nSel, COL_USER_ID)) == FALSE) {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "User & Profile Configuration";
					ErrorDlg.m_sMsg = "User information delete failed ! ";
					ErrorDlg.DoModal();	
				}
				else {
					GetUserList();
				}
			}
			else {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "User & Profile Configuration";
				ErrorDlg.m_sMsg = "This user can not be deleted ! At least one user should have CONFIG_IW_USER function.";
				ErrorDlg.DoModal();	
			}
		}
	}	
}


void CUserProfileDlg::OnButtonAddProfile() 
{
	CProfileConfig m_ProfileConfig;
	m_ProfileConfig.sOpMode = "New";
	int iRet = m_ProfileConfig.DoModal(); 	

	if (iRet == IDOK) {
		CIWApp *pApp = (CIWApp*) AfxGetApp();
		if (pApp->m_OIUserProfileCfg.Add_IWUserProfile(sUserID, &stIWUserProfileConfig) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "User & Profile Configuration";
			ErrorDlg.m_sMsg = "New profile create failed ! ";
			ErrorDlg.DoModal();	
		}
		else {
			GetProfileList();
		}
	}	
}


void CUserProfileDlg::OnButtonModifyProfile() 
{
	CReportCtrl *pList = &m_ProfileList;
	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel >= 0) {

		CProfileConfig m_ProfileConfig;
		m_ProfileConfig.sOpMode = "Mod";

		int i, iSize = aProfileList.GetSize();
		for (i = 0; i < iSize; i++) {
			if (pList->GetItemText(nSel, COL_FUNCTION_ID) == aProfileList[i].sPROFILE_ID) {
				m_ProfileConfig.stIWUserProfileConfig = aProfileList[i];
				break;
			}
		}

		int iRet = m_ProfileConfig.DoModal(); 	
		if (iRet == IDOK) {
			CIWApp *pApp = (CIWApp*) AfxGetApp();
			if (pApp->m_OIUserProfileCfg.Modify_IWUserProfile(sUserID, &stIWUserProfileConfig) == FALSE) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "User & Profile Configuration";
				ErrorDlg.m_sMsg = "Profile modify failed ! ";
				ErrorDlg.DoModal();	
			}
			else {
				GetProfileList();
			}
		}		
	}	
}


void CUserProfileDlg::OnButtonDeleteProfile() 
{
	CReportCtrl *pList = &m_ProfileList;
	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel >= 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "User & Profile Configuration";
		ErrorDlg.m_sMsg = "This action will delete the selected profile! Continue? ";
		ErrorDlg.nType = 2;
		int iAnswer = ErrorDlg.DoModal();

		if (iAnswer == IDYES) {
			CIWApp *pApp = (CIWApp*) AfxGetApp();
			CString sProfileID = pList->GetItemText(nSel, COL_FUNCTION_ID);

			int i, iSize = aUserList.GetSize();
			for (i = 0; i < iSize; i++) {
				if (aUserList[i].sPROFILE_ID == sProfileID) {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "User & Profile Configuration";
					ErrorDlg.m_sMsg = "This profile is using by " + aUserList[i].sUSER_ID +", can not be deleted ! ";
					ErrorDlg.DoModal();				
					return;
				}
			}

			if (pApp->m_OIUserProfileCfg.Delete_IWUserProfile(sUserID, sProfileID) == FALSE) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "User & Profile Configuration";
				ErrorDlg.m_sMsg = "Profile delete failed ! ";
				ErrorDlg.DoModal();	
			}
			else {
				GetProfileList();
			}
		}
	}		
}


void CUserProfileDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);
}


void CUserProfileDlg::OnCancel() 
{	
	CDialog::OnCancel();
}

void CUserProfileDlg::OnHelp() 
{
	HWND hwnd = 
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	hwnd = 
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/User profiles/User profiles.htm",		
				HH_DISPLAY_TOPIC,
				NULL) ;		
	
}

void CUserProfileDlg::OnHelpFinder() 
{

	OnHelp();
}



BOOL CUserProfileDlg::OnHelpInfo(HELPINFO* pHelpInfo) 
{
	// TODO: Add your message handler code here and/or call default
	//TRACE("CHelpDlg::OnHelpInfo iCtrlId = %x hItemHandle = %x dwContextId = %x\n", pHelpInfo->iCtrlId, pHelpInfo->hItemHandle, pHelpInfo->dwContextId);
	
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		OnHelp();
	//	AfxGetApp()->WinHelp(pHelpInfo->dwContextId, HELP_CONTEXTPOPUP);
	}

	return(TRUE);
}
