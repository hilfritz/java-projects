// GlideBlank.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "GlideBlank.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGlideBlank dialog


CGlideBlank::CGlideBlank(CWnd* pParent /*=NULL*/)
	: CGlideDlg(CGlideBlank::IDD, pParent)
{
	//{{AFX_DATA_INIT(CGlideBlank)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CGlideBlank::DoDataExchange(CDataExchange* pDX)
{
	CGlideDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CGlideBlank)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CGlideBlank, CGlideDlg)
	//{{AFX_MSG_MAP(CGlideBlank)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGlideBlank message handlers
