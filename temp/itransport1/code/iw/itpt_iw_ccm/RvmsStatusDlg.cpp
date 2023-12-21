// RvmsStatusDlg.cpp: implementation of the CRvmsStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "RvmsStatusDlg.h"
#include "VmsUtil.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CRvmsStatusDlg::CRvmsStatusDlg(CWnd* pParent /*=NULL*/)
	: CEaVmsStatus(CRvmsStatusDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CRVMSControlDlg)
	//}}AFX_DATA_INIT
}

CString CRvmsStatusDlg::GetDefaultVms()
{
	return vms::getDefaultRVMS();
}

void CRvmsStatusDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CEaVmsStatus::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CRvmsStatusDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CRvmsStatusDlg, CEaVmsStatus)
	//{{AFX_MSG_MAP(CRvmsStatusDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CRvmsStatusDlg::OnInitDialog() 
{
	CEaVmsStatus::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CRvmsStatusDlg::DoAction(CString sType, CString sCommand)
{
	CEaVmsStatus::DoAction(sType, sCommand);
}
