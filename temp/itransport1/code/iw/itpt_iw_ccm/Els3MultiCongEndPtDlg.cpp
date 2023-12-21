// Els3MultiCongEndPtDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "Els3MultiCongEndPtDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEls3MultiCongEndPtDlg dialog


CEls3MultiCongEndPtDlg::CEls3MultiCongEndPtDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CEls3MultiCongEndPtDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls3MultiCongEndPtDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CEls3MultiCongEndPtDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls3MultiCongEndPtDlg)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls3MultiCongEndPtDlg, CDialog)
	//{{AFX_MSG_MAP(CEls3MultiCongEndPtDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls3MultiCongEndPtDlg message handlers
