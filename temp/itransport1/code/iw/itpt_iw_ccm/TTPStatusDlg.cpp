// TTPStatusDlg.cpp: implementation of the CTTPStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TTPStatusDlg.h"
#include "VmsUtil.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CTTPStatusDlg::CTTPStatusDlg(CWnd* pParent /*=NULL*/)
: CEmasVmsStatus(CTTPStatusDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTTPStatusDlg)
	//}}AFX_DATA_INIT
}

CString CTTPStatusDlg::GetDefaultVms()
{
	return vms::getDefaultTTP();
}

CString CTTPStatusDlg::GetDefaultVmsPage()
{
	return vms::getDefaultTTPPage();
}

void CTTPStatusDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CEmasVmsStatus::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTTPStatusDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTTPStatusDlg, CEmasVmsStatus)
//{{AFX_MSG_MAP(CTTPStatusDlg)
//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTTPStatusDlg::OnInitDialog() 
{
	CEmasVmsStatus::OnInitDialog();
	
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CTTPStatusDlg::DoAction(CString sType, CString sCommand)
{
	CEmasVmsStatus::DoAction(sType, sCommand);
}
