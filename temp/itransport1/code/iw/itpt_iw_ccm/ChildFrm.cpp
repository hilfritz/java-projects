// ChildFrm.cpp : implementation of the CChildFrame class
//

#include "stdafx.h"
#include "IW.h"
#include "MainFrm.h"
#include "ChildFrm.h"
#include "ElsAllView.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CChildFrame

IMPLEMENT_DYNCREATE(CChildFrame, CMDIChildWnd)

BEGIN_MESSAGE_MAP(CChildFrame, CMDIChildWnd)
	//{{AFX_MSG_MAP(CChildFrame)
	ON_WM_CLOSE()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CChildFrame construction/destruction

CChildFrame::CChildFrame()
{
	// TODO: add member initialization code here
}

CChildFrame::~CChildFrame()
{
}

BOOL CChildFrame::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

    //cs.style &= ~WS_THICKFRAME;
    //cs.style &= ~WS_MAXIMIZEBOX;
    cs.style &= ~FWS_ADDTOTITLE;

	//cs.style &= ~WS_SYSMENU;
		// append the system menu to the current window

	if( !CMDIChildWnd::PreCreateWindow(cs) )
		return FALSE;

	return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
// CChildFrame diagnostics

#ifdef _DEBUG
void CChildFrame::AssertValid() const
{
	CMDIChildWnd::AssertValid();
}

void CChildFrame::Dump(CDumpContext& dc) const
{
	CMDIChildWnd::Dump(dc);
}

#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CChildFrame message handlers

void CChildFrame::OnClose()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView))) {
				bool bRes = ((CElsAllView *)currentView)->CloseIRWindow();
				if (bRes == false)
				{
					return;
				}
			}
		}

		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	CMDIChildWnd::OnClose();
}

