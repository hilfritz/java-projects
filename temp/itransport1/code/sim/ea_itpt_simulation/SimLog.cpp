// SimLog.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "SimLog.h"
#include "SimPty.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSimLog dialog


CSimLog::CSimLog(CWnd* pParent /*=NULL*/)
	: CDialog(CSimLog::IDD, pParent)
{
	m_bInit = FALSE;
	//{{AFX_DATA_INIT(CSimLog)
	m_TextArea = _T("");
	//}}AFX_DATA_INIT
}


void CSimLog::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSimLog)
	DDX_Control(pDX, IDC_EDIT1, m_EditLog);
	DDX_Text(pDX, IDC_EDIT1, m_TextArea);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSimLog, CDialog)
	//{{AFX_MSG_MAP(CSimLog)
	ON_WM_SIZE()
	//}}AFX_MSG_MAP
	ON_MESSAGE(WM_DISPLAY_CONTENT, DisplayContents)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSimLog message handlers

void CSimLog::OnSize(UINT nType, int cx, int cy) 
{
	CDialog::OnSize(nType, cx, cy);

	if (!m_bInit)
		return;

	CRect sz;
	GetClientRect(sz);
	m_EditLog.MoveWindow(sz);
}



BOOL CSimLog::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
/*	
	int cx, cy; 
    HDC dc = ::GetDC(NULL); 
    cx = GetDeviceCaps(dc,HORZRES) + 
        GetSystemMetrics(SM_CXBORDER); 
    cy = GetDeviceCaps(dc,VERTRES) +
        GetSystemMetrics(SM_CYBORDER); 
    ::ReleaseDC(0,dc); 

    // Remove caption and border
    //SetWindowLong(m_hWnd, GWL_STYLE, 
    //    GetWindowLong(m_hWnd, GWL_STYLE) & 
    //(~(WS_CAPTION | WS_BORDER))); 

    // Put window on top and expand it to fill screen
    //::SetWindowPos(m_hWnd, HWND_TOPMOST, 

    //    -(GetSystemMetrics(SM_CXBORDER)+1), 
    //    -(GetSystemMetrics(SM_CYBORDER)+1), 
    //    (cx+1)/2,(cy+1)/2, SWP_NOZORDER); //SWP_SHOWWINDOW);

    ::SetWindowPos(m_hWnd, HWND_TOPMOST,
        (GetSystemMetrics(SM_CXBORDER)+1), 
        (GetSystemMetrics(SM_CYBORDER)+1), 
        (cx+1)/2,(cy+1)/2, SWP_NOZORDER); //SWP_SHOWWINDOW);

*/

	CRect sz;
	GetClientRect(sz);
	sz.DeflateRect(5,5);
	m_bInit = TRUE;
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE

}


void CSimLog::DisplayContent(CString str)
{
	//fault function

	//str = str+"\r\n";
	//m_TextArea = str;
	//UpdateData(FALSE);
	
}

//Yongwei 24052005 - To flush out contents when exceed max num of lines to display on screen
LRESULT CSimLog::DisplayContents(WPARAM wParam, LPARAM lParam)
{

	CString *pStr = (CString * ) wParam;

	CString str = *pStr;
	str = str.Left(str.GetLength()-1);
	str = str+"\r\n";	

	// Scroll the vertical scrollbar at the bottum of the m_EditLog 
	// And clear m_TextArea buffer if maximum line is encountered 
	int lineCount = m_EditLog.SendMessage(EM_GETLINECOUNT, 0, 0);
	
	if (lineCount < (CSimPty::MAX_LOGLINES - 1)) {
		m_TextArea += str;
		UpdateData(FALSE);
    	m_EditLog.SendMessage(EM_LINESCROLL, 1, lineCount);
	}
	else {
    	m_TextArea = str;
        UpdateData(FALSE);
		m_EditLog.SendMessage(EM_LINESCROLL, 1, 0);
	}    
	
	delete pStr;	
	return 1L;
}