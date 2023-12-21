// ForceUserLogout.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: ForceUserLogout.cpp
//
// Objective: Visual C++ CForceUserLogout implementation
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : 
//            Yang xiaobo 01/10/2005
//
// Remarks	: 
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "ForceUserLogout.h"
#include "MainFrm.h"
#include "MiscHandling.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CForceUserLogout dialog


CForceUserLogout::CForceUserLogout(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CForceUserLogout::IDD, pParent)
{
	//{{AFX_DATA_INIT(CForceUserLogout)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CForceUserLogout::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CForceUserLogout)
	DDX_Control(pDX, IDC_OPERATOR_LIST, m_UserList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CForceUserLogout, CDialog)
	//{{AFX_MSG_MAP(CForceUserLogout)
	ON_BN_CLICKED(IDC_FORCE_LOGOUT, OnForceLogout)
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CForceUserLogout message handlers

BOOL CForceUserLogout::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();	//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);
	
	InitList();
	// TODO: Add extra initialization here
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CForceUserLogout::InitList()
{
	CReportCtrl *pList=&m_UserList;
	pList->SetGridLines(TRUE);
	pList->SetHeadings("User ID,120;   IW ID,120;   Owned Zone,120;");

	pList->DeleteAllItems();
	((CIWApp*)AfxGetApp())->pMiscHandling->ZoneIwUserInfoBuffer.RemoveAll();
	((CIWApp*)AfxGetApp())->pMiscHandling->LoadUserList();
	
	
	int nSize = ((CIWApp*)AfxGetApp())->pMiscHandling->ZoneIwUserInfoBuffer.GetSize();
	int nZoneSize;
	CString ZoneDesc, sZone;
	for (int i=0; i<nSize; i++)
	{
		sZone = _T("");
		ZoneDesc = _T("");
		
		nZoneSize = ((CIWApp*)AfxGetApp())->pMiscHandling->ZoneIwUserInfoBuffer[i].Zone.length();
		for (int k=0; k<nZoneSize; k++)
		{
			ZoneDesc.Format("%d/",((CIWApp*)AfxGetApp())->pMiscHandling->ZoneIwUserInfoBuffer[i].Zone[k]);
			sZone = sZone+ZoneDesc;
			
		}
		pList->InsertItem(i, RGB(0,0,0), 
			((CIWApp*)AfxGetApp())->pMiscHandling->ZoneIwUserInfoBuffer[i].USER_ID,
			((CIWApp*)AfxGetApp())->pMiscHandling->ZoneIwUserInfoBuffer[i].IW_ID,
			sZone
			);

	}
}

void CForceUserLogout::OnForceLogout() 
{
		CReportCtrl *pList=&m_UserList;

		CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);


		CString super_user;

		super_user = pFrame->m_Globe.sCurrentUserID;

		CString sUserID;
		int nSel = pList->GetFirstSelectedItem();

		if (nSel < 0)
		{
			return;
		}
		else
		{
			sUserID = pList->GetItemText(nSel, 0);
			if (super_user == sUserID)
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg = "Cannot force logout current operator!";
				Dlg.DoModal();

				return;
			}

			long nRes = ((CIWApp*)AfxGetApp())->pMiscHandling->ForceLogout(super_user, sUserID);
			if (nRes == 1) // force logout successfully
				pList->DeleteItem(nSel,FALSE);
		}
		// TODO: Add your control notification handler code here
	
}

//*YL*--------------------------------------------------------
void CForceUserLogout::OnCancel() 
{	
	CDialog::OnCancel();
}


void CForceUserLogout::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);
}
//*YL*--------------------------------------------------------


BOOL CForceUserLogout::OnHelpInfo(HELPINFO* pHelpInfo) 
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH,
			HH_DISPLAY_TOPIC,
			NULL);
		hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/Miscellaneous/Force Logout.htm",		
			HH_DISPLAY_TOPIC,
			NULL) ;		
	}
	
	return(TRUE);
}
