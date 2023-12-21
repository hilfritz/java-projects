// TestWnd.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "TestWnd.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTestWnd

CTestWnd::CTestWnd()
{
}

CTestWnd::~CTestWnd()
{
}


BEGIN_MESSAGE_MAP(CTestWnd, CWnd)
	//{{AFX_MSG_MAP(CTestWnd)
	ON_WM_PAINT()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()


/////////////////////////////////////////////////////////////////////////////
// CTestWnd message handlers

void CTestWnd::OnPaint() 
{
	CPaintDC dc(this); // device context for painting
	
	// TODO: Add your message handler code here
	CPen pen (PS_SOLID, 3, RGB (255, 0, 0));
	dc.SelectObject(&pen);
	dc.Rectangle(10,10,100,100);
	// Do not call CWnd::OnPaint() for painting messages
}
