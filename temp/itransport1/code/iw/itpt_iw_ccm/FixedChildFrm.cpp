// FixedChildFrm.cpp : implementation of the CFixedChildFrame class
//

#include "stdafx.h"
#include "IW.h"
#include "MainFrm.h"
#include "FixedChildFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CFixedChildFrame

IMPLEMENT_DYNCREATE(CFixedChildFrame, CMDIChildWnd)

BEGIN_MESSAGE_MAP(CFixedChildFrame, CMDIChildWnd)
	//{{AFX_MSG_MAP(CFixedChildFrame)
	ON_WM_CLOSE()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CFixedChildFrame construction/destruction

CFixedChildFrame::CFixedChildFrame()
{
	// TODO: add member initialization code here
	
}

CFixedChildFrame::~CFixedChildFrame()
{
}

BOOL CFixedChildFrame::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

    cs.style &= ~WS_THICKFRAME;
    cs.style &= ~WS_MAXIMIZEBOX; 
    cs.style &= ~FWS_ADDTOTITLE;
   

	//cs.style &= ~WS_SYSMENU;
		// append the system menu to the current window

	if( !CMDIChildWnd::PreCreateWindow(cs) )
		return FALSE;

	return TRUE;
	
}



/////////////////////////////////////////////////////////////////////////////
// CFixedChildFrame diagnostics

#ifdef _DEBUG
void CFixedChildFrame::AssertValid() const
{
	CMDIChildWnd::AssertValid();
}

void CFixedChildFrame::Dump(CDumpContext& dc) const
{
	CMDIChildWnd::Dump(dc);
}

#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CFixedChildFrame message handlers

