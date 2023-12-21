// MainFrm.cpp : implementation of the CMainFrame class
//

#include "stdafx.h"
#include "Simulation.h"

#include "MainFrm.h"
#include "DBDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CMainFrame

IMPLEMENT_DYNAMIC(CMainFrame, CMDIFrameWnd)

BEGIN_MESSAGE_MAP(CMainFrame, CMDIFrameWnd)
	//{{AFX_MSG_MAP(CMainFrame)
	ON_WM_CREATE()
	ON_COMMAND(ID_VIEW_LOG, OnViewLog)
	ON_UPDATE_COMMAND_UI(ID_VIEW_LOG, OnUpdateViewLog)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

static UINT indicators[] =
{
	ID_SEPARATOR,           // status line indicator
	ID_INDICATOR_CAPS,
	ID_INDICATOR_NUM,
	ID_INDICATOR_SCRL,
};

/////////////////////////////////////////////////////////////////////////////
// CMainFrame construction/destruction

CMainFrame::CMainFrame()
{
	// TODO: add member initialization code here
	bReady = false;
}

CMainFrame::~CMainFrame()
{
}

int CMainFrame::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CMDIFrameWnd::OnCreate(lpCreateStruct) == -1)
		return -1;
	
	if (!m_wndToolBar.CreateEx(this, TBSTYLE_FLAT, WS_CHILD | WS_VISIBLE | CBRS_TOP
		| CBRS_GRIPPER | CBRS_TOOLTIPS | CBRS_FLYBY | CBRS_SIZE_DYNAMIC) ||
		!m_wndToolBar.LoadToolBar(IDR_MAINFRAME))
	{
		TRACE0("Failed to create toolbar\n");
		return -1;      // fail to create
	}

	if (!m_wndStatusBar.Create(this) ||
		!m_wndStatusBar.SetIndicators(indicators,
		  sizeof(indicators)/sizeof(UINT)))
	{
		TRACE0("Failed to create status bar\n");
		return -1;      // fail to create
	}

	// TODO: Delete these three lines if you don't want the toolbar to
	//  be dockable
	m_wndToolBar.EnableDocking(CBRS_ALIGN_ANY);
	EnableDocking(CBRS_ALIGN_ANY);
	DockControlBar(&m_wndToolBar);
	
	return 0;
}

BOOL CMainFrame::PreCreateWindow(CREATESTRUCT& cs)
{
	if( !CMDIFrameWnd::PreCreateWindow(cs) )
		return FALSE;
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
// CMainFrame diagnostics

#ifdef _DEBUG
void CMainFrame::AssertValid() const
{
	CMDIFrameWnd::AssertValid();
}

void CMainFrame::Dump(CDumpContext& dc) const
{
	CMDIFrameWnd::Dump(dc);
}

#endif //_DEBUG


void CMainFrame::OnViewLog() 
{
	// TODO: Add your command handler code here

	CMenu *menu = GetMenu();
	if(menu->GetMenuState(ID_VIEW_LOG, MF_BYCOMMAND) & MF_CHECKED)
	{
		ShowControlBar(&m_wndDialogBar, FALSE, FALSE);
	}
	else
	{
		ShowControlBar(&m_wndDialogBar, TRUE, FALSE);
	}
}

void CMainFrame::CreateLogWindow()
{
	if(::IsWindow(m_wndDialogBar))
	{
		ShowControlBar(&m_wndDialogBar, TRUE, FALSE);
		return;
	}

	if (!m_wndDialogBar.Create(this, &m_cLog, CString("Simulation Log Info"), IDD_LOG))
	{
		TRACE0("Failed to create dialogbar\n");
		return;      // fail to create
	}

    m_wndDialogBar.SetBarStyle(m_wndDialogBar.GetBarStyle()|CBRS_TOOLTIPS|CBRS_FLYBY|CBRS_SIZE_DYNAMIC);
	m_wndDialogBar.EnableDocking(CBRS_ALIGN_ANY);
	DockControlBar(&m_wndDialogBar);

	TextAreaCreated(true);

}

void CMainFrame::OnUpdateViewLog(CCmdUI* pCmdUI) 
{

	if(m_wndDialogBar.IsVisible())
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

void CMainFrame::WriteToTextArea(CString str)
{
	if (IsTextAreaReady()){
		//m_cLog.DisplayContent(str);//	
		//m_cLog.PostMessage(WM_DISPLAY_CONTENT, (WPARAM)(new CString(str)), NULL);

		//Yongwei 24052005 - Change from PostMessage to SendMessage
		m_cLog.SendMessage(WM_DISPLAY_CONTENT, (WPARAM)(new CString(str)), NULL);
	}
}

void CMainFrame::TextAreaCreated(bool bFlag)
{
	bReady = bFlag;
}

bool CMainFrame::IsTextAreaReady() const
{
	return bReady;
}
