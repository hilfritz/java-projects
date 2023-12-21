// TestMainWnd.cpp : implementation file
//

#include "stdafx.h"
#include "TestMainWnd.h"
#include "ElsArterialBaseDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTestMainWnd

CTestMainWnd::CTestMainWnd()
{
	Create(NULL, _T("IW testing application"));
	m_elsArtDlg = new CElsArterialBaseDlg(this);
	m_Globe.stGisIrAcr.bReceived = TRUE;
	m_elsArtDlg->DoModal();

}

CTestMainWnd::~CTestMainWnd()
{
	delete m_elsArtDlg;
}


BEGIN_MESSAGE_MAP(CTestMainWnd, CWnd)
	//{{AFX_MSG_MAP(CTestMainWnd)
		// NOTE - the ClassWizard will add and remove mapping macros here.
	//}}AFX_MSG_MAP
	ON_WM_PAINT()
END_MESSAGE_MAP()


/////////////////////////////////////////////////////////////////////////////
// CTestMainWnd message handlers
