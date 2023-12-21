// IWRebootDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IWReboot.h"
#include "IWRebootDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


const int FRAME_DEFAULT_X = 1280 ;
const int FRAME_DEFAULT_Y = 1024 ;

/////////////////////////////////////////////////////////////////////////////
// CIWRebootDlg dialog

CIWRebootDlg::CIWRebootDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CIWRebootDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CIWRebootDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	// Note that LoadIcon does not require a subsequent DestroyIcon in Win32
	m_hIcon = AfxGetApp()->LoadIcon(IDR_MAINFRAME);
}

void CIWRebootDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CIWRebootDlg)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CIWRebootDlg, CDialog)
	//{{AFX_MSG_MAP(CIWRebootDlg)
	ON_WM_PAINT()
	ON_WM_QUERYDRAGICON()
	ON_WM_TIMER()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CIWRebootDlg message handlers

BOOL CIWRebootDlg::OnInitDialog()
{
	CDialog::OnInitDialog();
    
	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);
	

	// Set the icon for this dialog.  The framework does this automatically
	//  when the application's main window is not a dialog
	SetIcon(m_hIcon, TRUE);			// Set big icon
	SetIcon(m_hIcon, FALSE);		// Set small icon
	
	
	// TODO: Add extra initialization here
	m_nSecond=0;
	m_nSecondText=10;
	m_nTimer = SetTimer(1974614, 1000, 0);

	return TRUE;  // return TRUE  unless you set the focus to a control
}

// If you add a minimize button to your dialog, you will need the code below
//  to draw the icon.  For MFC applications using the document/view model,
//  this is automatically done for you by the framework.

void CIWRebootDlg::OnPaint() 
{
	if (IsIconic())
	{
		CPaintDC dc(this); // device context for painting

		SendMessage(WM_ICONERASEBKGND, (WPARAM) dc.GetSafeHdc(), 0);

		// Center icon in client rectangle
		int cxIcon = GetSystemMetrics(SM_CXICON);
		int cyIcon = GetSystemMetrics(SM_CYICON);
		CRect rect;
		GetClientRect(&rect);
		int x = (rect.Width() - cxIcon + 1) / 2;
		int y = (rect.Height() - cyIcon + 1) / 2;

		// Draw the icon
		dc.DrawIcon(x, y, m_hIcon);
	}
	else
	{
		CDialog::OnPaint();
	}
}




void CIWRebootDlg::setProgress(long nProgress)
{
    CProgressCtrl* pProgressCtrl = (CProgressCtrl *) GetDlgItem (IDC_PROGRESS_BAR);
    ASSERT (pProgressCtrl != NULL);
    CString strProgress;
    strProgress.Format ("%d", m_nSecondText);
    CWnd* pWnd = GetDlgItem (IDC_TEXT_REMAINING);
    ASSERT (pWnd != NULL);

	if ((nProgress >= 0) && (nProgress <= 100)) {
       pProgressCtrl->SetPos (nProgress);
       pWnd->SetWindowText (strProgress);
	}
}










// The system calls this to obtain the cursor to display while the user drags
//  the minimized window.
HCURSOR CIWRebootDlg::OnQueryDragIcon()
{
	return (HCURSOR) m_hIcon;
}

void CIWRebootDlg::OnTimer(UINT nIDEvent) 
{
	// TODO: Add your message handler code here and/or call default
	m_nSecond=m_nSecond + 9;
	setProgress(m_nSecond);
    
	m_nSecondText=m_nSecondText -1 ;
	CDialog::OnTimer(nIDEvent);

	if ( m_nSecondText < -1 )  {
	
        RestartOS();
	}
}


void CIWRebootDlg::RestartOS()  // restart OS . 
{

    
	HANDLE hToken;
	TOKEN_PRIVILEGES tkp;
	OpenProcessToken(GetCurrentProcess(),TOKEN_ADJUST_PRIVILEGES|TOKEN_QUERY,&hToken);
    LookupPrivilegeValue(NULL,SE_SHUTDOWN_NAME,&tkp.Privileges[0].Luid);
	tkp.PrivilegeCount=1;
    tkp.Privileges[0].Attributes=SE_PRIVILEGE_ENABLED;
	AdjustTokenPrivileges(hToken,FALSE,&tkp,0,(PTOKEN_PRIVILEGES)NULL,0);
	CDialog::OnCancel();
    ExitWindowsEx(EWX_REBOOT|EWX_FORCE,0); 

}


void CIWRebootDlg::OnOK() 
{
  // Don't allow user to end the app by pressing Enter
  return;
}

void CIWRebootDlg::OnCancel() 
{
  // Don't allow user to end the app by pressing Esc
  return;
}	

 ///////////////////////////////////////////////////////////////////////////////////


BOOL CIWRebootDlg::DestroyWindow() 
{
	// TODO: Add your specialized code here and/or call the base class
	KillTimer(m_nTimer);
	return CDialog::DestroyWindow();
}
