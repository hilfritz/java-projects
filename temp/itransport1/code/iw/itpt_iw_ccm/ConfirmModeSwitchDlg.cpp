// ConfirmModeSwitchDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: ConfirmModeSwitchDlg.cpp
//
// Objective: Visual C++ CConfirmModeSwitchDlg class implementation
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : 
//            Yang xiaobo 01/10/2005
//
// Remarks	: 
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "ConfirmModeSwitchDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CConfirmModeSwitchDlg dialog


CConfirmModeSwitchDlg::CConfirmModeSwitchDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CConfirmModeSwitchDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CConfirmModeSwitchDlg)
	m_bShutdownOIE = FALSE;
	//}}AFX_DATA_INIT
}


void CConfirmModeSwitchDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CConfirmModeSwitchDlg)
	DDX_Check(pDX, IDC_CHECK_SHUTDOWN_OIE, m_bShutdownOIE);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CConfirmModeSwitchDlg, CDialog)
	//{{AFX_MSG_MAP(CConfirmModeSwitchDlg)
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()	
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CConfirmModeSwitchDlg message handlers


void CConfirmModeSwitchDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}


BOOL CConfirmModeSwitchDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();				//*YL*
		
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CConfirmModeSwitchDlg::OnCancel() 
{	
	CDialog::OnCancel();		//*YL*
}


void CConfirmModeSwitchDlg::OnOK() 
{	
	CDialog::OnOK();			//*YL*
}

BOOL CConfirmModeSwitchDlg::OnHelpInfo(HELPINFO* pHelpInfo) 
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH,
			HH_DISPLAY_TOPIC,
			NULL);
		hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/Miscellaneous/Mode Switch.htm",		
			HH_DISPLAY_TOPIC,
			NULL) ;		
	}
	
	return(TRUE);
}
