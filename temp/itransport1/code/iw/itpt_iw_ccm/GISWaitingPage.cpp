// GISWaitingPage.cpp : implementation file
/********************************************************************
created:	2014/05/19
created:	19:05:2014   15:20
filename: 	C:\IW\GISWaitingPage.cpp
file path:	C:\IW
file base:	GISWaitingPage
file ext:	cpp
author:		Zhenbiao

purpose:	Decople CCM from GIS to allow IW login first to save time.		
			iTransport pic will be shown on the GIS monitor and 
			disappear once GIS is ready.
 *********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "GISWaitingPage.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGISWaitingPage dialog


CGISWaitingPage::CGISWaitingPage(CWnd* pParent /*=NULL*/)
	: CDialog(CGISWaitingPage::IDD, pParent)
{
	m_pParentView= pParent;
}

void CGISWaitingPage::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CGISWaitingPage)
	DDX_Control(pDX, IDC_BKGROUND, m_BackGround1);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CGISWaitingPage, CDialog)
	//{{AFX_MSG_MAP(CGISWaitingPage)
	ON_WM_TIMER()
	ON_WM_CLOSE()
	ON_WM_PAINT()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGISWaitingPage message handlers

BOOL CGISWaitingPage::OnInitDialog() 
{
	CDialog::OnInitDialog();

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL, FRAME_DEFAULT_X,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2, rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	CString sBackgroundBmp1;
	sBackgroundBmp1.Format(CGlobeVar::CCM_PATH + "iTransport2.bmp");//, sIWPath);
	
	m_BackGround1.SetWindowPos(&wndBottom, 0, 0, FRAME_DEFAULT_X, FRAME_DEFAULT_Y, SWP_SHOWWINDOW);
	m_BackGround1.SetWindowText(sBackgroundBmp1);
	
 	SetTimer(CHK_GIS, 1000, NULL);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CGISWaitingPage::OnOK() 
{	
	CDialog::OnOK();
}

void CGISWaitingPage::OnTimer(UINT nIDEvent) 
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CString sMsg;
	
	CDialog::OnTimer(nIDEvent);

	if (nIDEvent == CHK_GIS)
	{
		if (pFrame->bSocketConnected)
		{
			KillTimer(CHK_GIS);
			if (m_pParentView != NULL) 
			{
				UpdateData(TRUE);
				DestroyWindow();
			}
			else 
			{
				CDialog::OnOK();
			}// modal case
		}
	}
}

void CGISWaitingPage::OnPaint() 
{
	CPaintDC dc(this); // device context for painting
	
	m_BackGround1.Redraw();
}

void CGISWaitingPage::PostNcDestroy()
{
	CDialog::PostNcDestroy();

	if(m_pParentView)
	{		
		((CMainFrame*)m_pParentView)->pGISWaiting = NULL;		
	}

	delete this;
}