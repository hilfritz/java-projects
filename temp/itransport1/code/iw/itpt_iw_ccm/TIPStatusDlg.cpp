// TIPStatusDlg.cpp: implementation of the CTIPStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TIPStatusDlg.h"
#include "VmsUtil.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CTIPStatusDlg::CTIPStatusDlg(CWnd* pParent /*=NULL*/)
	: CEmasVmsStatus(CTIPStatusDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTIPStatusDlg)
	//}}AFX_DATA_INIT
}

CString CTIPStatusDlg::GetDefaultVms()
{
	return vms::getDefaultTIP();
}

CString CTIPStatusDlg::GetDefaultVmsPage()
{
	return vms::getDefaultTIPPage();
}

void CTIPStatusDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CEmasVmsStatus::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTIPStatusDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTIPStatusDlg, CEmasVmsStatus)
//{{AFX_MSG_MAP(CTIPStatusDlg)
//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTIPStatusDlg::OnInitDialog() 
{
	CEmasVmsStatus::OnInitDialog();
	
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CTIPStatusDlg::DoAction(CString sType, CString sCommand)
{
	CEmasVmsStatus::DoAction(sType, sCommand);
}
