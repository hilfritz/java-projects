// T3InfoDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: T3InfoDlg.cpp
//
// Objective: Visual C++ CT3InfoDlg class implementation
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified :
//            Yang xiaobo 01/10/2005
//
// Remarks	:
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "T3InfoDlg.h"
#include "T3ConfirmDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CT3InfoDlg dialog

CT3InfoDlg::CT3InfoDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CT3InfoDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CT3InfoDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT

	pDialog = NULL;
}

void CT3InfoDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CT3InfoDlg)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CT3InfoDlg, CDialog)
	//{{AFX_MSG_MAP(CT3InfoDlg)
	ON_BN_CLICKED(IDC_NEXT, OnNext)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CT3InfoDlg message handlers

void CT3InfoDlg::OnNext()
{
	if (pDialog == NULL)
		pDialog = new CT3ConfirmDlg();
	pDialog->DoModal();
//	dlg.DoModal();
	// TODO: Add your control notification handler code here
}

BOOL CT3InfoDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();	//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	// TODO: Add extra initialization here

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CT3InfoDlg::DestroySubDialog()
{
	if (pDialog != NULL)
	{
		pDialog->DestroyT3ConfirmDlg();
		pDialog = NULL;
	}
}

void CT3InfoDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}
