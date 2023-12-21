// ElsChildFrame.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "ElsChildFrame.h"
#include "MainFrm.h"
#include "ElsAllView.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CElsChildFrame

IMPLEMENT_DYNCREATE(CElsChildFrame, CChildFrame)

CElsChildFrame::CElsChildFrame()
{
}

CElsChildFrame::~CElsChildFrame()
{
}


BEGIN_MESSAGE_MAP(CElsChildFrame, CMDIChildWnd)
	//{{AFX_MSG_MAP(CElsChildFrame)
	ON_WM_SYSCOMMAND()
	ON_WM_CLOSE()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CElsChildFrame message handlers

BOOL CElsChildFrame::PreCreateWindow(CREATESTRUCT& cs) 
{
	// TODO: Add your specialized code here and/or call the base class
	
	cs.style &= ~WS_THICKFRAME;
    cs.style &= ~WS_MAXIMIZEBOX; 
	cs.style &= ~FWS_ADDTOTITLE;
		
	CMenu* pSysMenu = GetSystemMenu(FALSE);
		if (pSysMenu != NULL)
		{
			pSysMenu->AppendMenu(MF_SEPARATOR);
			pSysMenu->AppendMenu(MF_ENABLED|MF_STRING, ID_FILE_PRINT, _T("Print"));
			pSysMenu->AppendMenu(MF_ENABLED|MF_STRING, ID_FILE_PRINT_PREVIEW, _T("Print Preview"));
		}
		
	
	if( !CMDIChildWnd::PreCreateWindow(cs) )
		return FALSE;

	return TRUE;
}


void CElsChildFrame::OnSysCommand(UINT nID, LPARAM lParam) 
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();


	if (nID == ID_FILE_PRINT)
	{
	if(currentView != NULL) 
		((CElsAllView *)currentView)->StartPrint();
	}
	
	else if (nID == ID_FILE_PRINT_PREVIEW)
	{
		if(currentView != NULL) 
		((CElsAllView *)currentView)->StartPrintPreview();
	}

	else if (nID == IDS_MENU_ITEM_PRT_SCREEN)
	{
		if(currentView != NULL) 
		((CElsAllView *)currentView)->OnPrintActiveWindow();
	}

	else if (nID == IDS_MENU_ITEM_PRT_WINDOW)
	{
		if(currentView != NULL) 
		((CElsAllView *)currentView)->PrintWindow();
		
	}
	else 
	{
		CMDIChildWnd::OnSysCommand(nID, lParam);
	}
}
void CElsChildFrame::OnClose() 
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
