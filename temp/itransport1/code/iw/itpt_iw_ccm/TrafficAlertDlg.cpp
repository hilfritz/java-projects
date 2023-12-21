// TrafficAlertDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TrafficAlertDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertDlg dialog


CTrafficAlertDlg::CTrafficAlertDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CTrafficAlertDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTrafficAlertDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CTrafficAlertDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTrafficAlertDlg)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTrafficAlertDlg, CDialog)
	//{{AFX_MSG_MAP(CTrafficAlertDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertDlg message handlers
