// ChosePlanDialog.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: ChosePlanDialog.cpp 
//
// Objective: Visual C++ CChosePlanDialog class implementation
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : 
//            Yang xiaobo 01/10/2005
//
// Remarks	: 
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "ChosePlanDialog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CChosePlanDialog dialog


CChosePlanDialog::CChosePlanDialog(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CChosePlanDialog::IDD, pParent)
{
	//{{AFX_DATA_INIT(CChosePlanDialog)
	m_nType = -1;
	//}}AFX_DATA_INIT
}


void CChosePlanDialog::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CChosePlanDialog)
	DDX_Radio(pDX, IDC_PP, m_nType);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CChosePlanDialog, CDialog)
	//{{AFX_MSG_MAP(CChosePlanDialog)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CChosePlanDialog message handlers

BOOL CChosePlanDialog::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();		//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);
	
	// TODO: Add extra initialization here
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CChosePlanDialog::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}


void CChosePlanDialog::OnCancel() 
{	
	CDialog::OnCancel();		//*YL*
}


void CChosePlanDialog::OnOK() 
{	
	CDialog::OnOK();			//*YL*
}
