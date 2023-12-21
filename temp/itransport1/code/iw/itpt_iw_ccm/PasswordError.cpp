// PasswordError.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "PasswordError.h"
#include "FrontPageDlg.h"
#include "MainFrm.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CPasswordError dialog


CPasswordError::CPasswordError(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CPasswordError::IDD, pParent)
{
	//{{AFX_DATA_INIT(CPasswordError)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CPasswordError::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CPasswordError)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CPasswordError, CDialog)
	//{{AFX_MSG_MAP(CPasswordError)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CPasswordError message handlers

void CPasswordError::OnOK() 
{
	// TODO: Add extra validation here
	CDialog::OnOK();
}


BOOL CPasswordError::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();	//*YL*
	
	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CPasswordError::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}

