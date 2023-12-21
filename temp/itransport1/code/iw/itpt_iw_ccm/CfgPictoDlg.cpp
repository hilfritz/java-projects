// CfgPictoDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "CfgPictoDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CCfgPictoDlg dialog


CCfgPictoDlg::CCfgPictoDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CCfgPictoDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCfgPictoDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CCfgPictoDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCfgPictoDlg)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CCfgPictoDlg, CDialog)
	//{{AFX_MSG_MAP(CCfgPictoDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CCfgPictoDlg message handlers
