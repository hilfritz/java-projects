// TEPStatusDlg.cpp: implementation of the CTEPStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TEPStatusDlg.h"
#include "VmsUtil.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CTEPStatusDlg::CTEPStatusDlg(CWnd* pParent /*=NULL*/)
: CEmasVmsStatus(CTEPStatusDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTEPStatusDlg)
	//}}AFX_DATA_INIT
}

CString CTEPStatusDlg::GetDefaultVms()
{
	return vms::getDefaultTEP();
}

CString CTEPStatusDlg::GetDefaultVmsPage()
{
	return vms::getDefaultTEPPage();
}

void CTEPStatusDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CEmasVmsStatus::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTEPStatusDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTEPStatusDlg, CEmasVmsStatus)
//{{AFX_MSG_MAP(CTEPStatusDlg)
//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTEPStatusDlg::OnInitDialog() 
{
	CEmasVmsStatus::OnInitDialog();
	
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CTEPStatusDlg::DoAction(CString sType, CString sCommand)
{
	CEmasVmsStatus::DoAction(sType, sCommand);
}
