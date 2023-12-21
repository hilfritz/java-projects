// CvmsStatusDlg.cpp: implementation of the CCvmsStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "CvmsStatusDlg.h"
#include "VmsUtil.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CCvmsStatusDlg::CCvmsStatusDlg(CWnd* pParent /*=NULL*/)
	: CEaVmsStatus(CCvmsStatusDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCVMSControlDlg)
	//}}AFX_DATA_INIT
}

CString CCvmsStatusDlg::GetDefaultVms()
{
	return vms::getDefaultCVMS();
}

void CCvmsStatusDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CEaVmsStatus::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCvmsStatusDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CCvmsStatusDlg, CEaVmsStatus)
	//{{AFX_MSG_MAP(CCvmsStatusDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CCvmsStatusDlg::OnInitDialog() 
{
	CEaVmsStatus::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CCvmsStatusDlg::DoAction(CString sType, CString sCommand)
{
	CEaVmsStatus::DoAction(sType, sCommand);
}
