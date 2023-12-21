// TSControlDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TSControlDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTSControlDlg dialog


CTSControlDlg::CTSControlDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CTSControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTSControlDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CTSControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTSControlDlg)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTSControlDlg, CDialog)
	//{{AFX_MSG_MAP(CTSControlDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTSControlDlg message handlers
