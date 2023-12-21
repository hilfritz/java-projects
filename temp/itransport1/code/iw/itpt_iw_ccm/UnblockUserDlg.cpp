// UnblockUserDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UnblockUserDlg.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CUnblockUserDlg dialog


CUnblockUserDlg::CUnblockUserDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CUnblockUserDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUnblockUserDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CUnblockUserDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUnblockUserDlg)
	DDX_Control(pDX, IDC_BLOCKED_USER_LIST, m_BlockedUserList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CUnblockUserDlg, CDialog)
	//{{AFX_MSG_MAP(CUnblockUserDlg)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUnblockUserDlg message handlers

BOOL CUnblockUserDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	
	CMainFrame *pParentWnd = (CMainFrame*)this->GetParent();

	CReportCtrl *pList = &m_BlockedUserList;
	pList->SetGridLines(TRUE);
	pList->SetCheckboxes(TRUE);
	pList->SetHeadings(_T("Blocked User ID, 185; User Name, 185; Description, 200"));
	
	GetUserList();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CUnblockUserDlg::GetUserList()
{
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pIWApp->m_pMainWnd);	

	CReportCtrl *pList = &m_BlockedUserList;

	aUserList.RemoveAll(); 
	pList->DeleteAllItems(); 

	if (pIWApp->m_OIUserProfileCfg.GetConfig_IWUser(&aUserList) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Unblock User";
		ErrorDlg.m_sMsg = "User list load failed ! ";
		ErrorDlg.DoModal();
		aUserList.Copy(pFrame->m_Globe.aUserList);
	}
	
	//display user list
	int i, iSize = aUserList.GetSize(); 
	for (i = 0; i < iSize; i++) {
		if (aUserList[i].rBlocked == 1) {
			pList->InsertItem(0, aUserList[i].sUSER_ID, aUserList[i].sUSER_NAME, aUserList[i].sUSER_DESC);
			pList->CheckItem(0);
		}
	}
	pList->Sort(0, TRUE);

	pFrame->m_Globe.aUserList.Copy(aUserList);
}


void CUnblockUserDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{
	CControllableDialog::OnSysCommand(nID, lParam);
}


void CUnblockUserDlg::OnCancel() 
{
	CDialog::OnCancel();
}


void CUnblockUserDlg::OnOK() 
{
	int iRet = 0;
	CReportCtrl *pList = &m_BlockedUserList;
	int i, iSize = pList->GetItemCount();
	for (i = 0; i < iSize; i++) {
		if (pList->IsItemChecked(i) == FALSE) {
			iRet += UnblockUser(pList->GetItemText(i, 0));
		}
	}
	
	if (iRet > 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Unblock User";
		ErrorDlg.m_sMsg = "Unblock user failed ! ";
		ErrorDlg.DoModal();	
	}

	CDialog::OnOK();
}


int CUnblockUserDlg::UnblockUser(CString sUserID)
{
	int iRet = 0;
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pIWApp->m_pMainWnd);
	CString sCurrentUserID = pFrame->m_Globe.sCurrentUserID;

	int i, iSize = aUserList.GetSize();
	for (i = 0; i < iSize; i++) {
		if (aUserList[i].sUSER_ID == sUserID) {
			stIWUserConfig = aUserList[i];		
			stIWUserConfig.rBlocked = 0;	// unblock the user
			if (pIWApp->m_OIUserProfileCfg.Modify_IWUser(sCurrentUserID, &stIWUserConfig) == FALSE) {
				iRet = 1;
			}
			else {
				iRet = 0;	
			}
			break;
		}
	}
	return iRet;
}


