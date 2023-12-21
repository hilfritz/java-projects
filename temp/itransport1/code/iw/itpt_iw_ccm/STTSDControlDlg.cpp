// STTSDControlDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "STTSDControlDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSTTSDControlDlg dialog


CSTTSDControlDlg::CSTTSDControlDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CSTTSDControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTTSDControlDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}

CSTTSDControlDlg::~CSTTSDControlDlg()
{

}

void CSTTSDControlDlg::DoAction(CString sType, CString sCommand)
{

}

void CSTTSDControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTTSDControlDlg)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSTTSDControlDlg, CDialog)
	//{{AFX_MSG_MAP(CSTTSDControlDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSTTSDControlDlg message handlers
