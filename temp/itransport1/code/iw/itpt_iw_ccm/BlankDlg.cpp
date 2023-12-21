// BlankDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "BlankDlg.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CBlankDlg dialog


CBlankDlg::CBlankDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CBlankDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CBlankDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CBlankDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CBlankDlg)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CBlankDlg, CDialog)
	//{{AFX_MSG_MAP(CBlankDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CBlankDlg message handlers
