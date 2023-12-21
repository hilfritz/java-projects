// IWMonitorDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IWMonitor.h"
#include "IWMonitorDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif




/////////////////////////////////////////////////////////////////////////////
// CAboutDlg dialog used for App About

class CAboutDlg : public CDialog
{
public:
	CAboutDlg();

// Dialog Data
	//{{AFX_DATA(CAboutDlg)
	enum { IDD = IDD_ABOUTBOX };
	//}}AFX_DATA

	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CAboutDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	//{{AFX_MSG(CAboutDlg)
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

CAboutDlg::CAboutDlg() : CDialog(CAboutDlg::IDD)
{
	//{{AFX_DATA_INIT(CAboutDlg)
	//}}AFX_DATA_INIT
}

void CAboutDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CAboutDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CAboutDlg, CDialog)
	//{{AFX_MSG_MAP(CAboutDlg)
		// No message handlers
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CIWMonitorDlg dialog

CIWMonitorDlg::CIWMonitorDlg(CWnd* pParent /*=NULL*/)
	: CTrayDialog(CIWMonitorDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CIWMonitorDlg)
	//}}AFX_DATA_INIT
	// Note that LoadIcon does not require a subsequent DestroyIcon in Win32
	m_hIcon = AfxGetApp()->LoadIcon(IDR_MAINFRAME);
        
  


}

void CIWMonitorDlg::DoDataExchange(CDataExchange* pDX)
{
	CTrayDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CIWMonitorDlg)
	DDX_Control(pDX, IDC_IW_STATUS, m_IWStatus);
	DDX_Control(pDX, IDC_LC_PROCESSES, m_lcProcesses);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CIWMonitorDlg, CTrayDialog)
	//{{AFX_MSG_MAP(CIWMonitorDlg)
	ON_WM_SYSCOMMAND()
	ON_WM_PAINT()
	ON_WM_QUERYDRAGICON()    
	ON_COMMAND(ID_EXIT, OnExit)
	ON_COMMAND(ID_ABOUT, OnAbout)

	ON_WM_TIMER()
	ON_WM_DESTROY()
	//}}AFX_MSG_MAP
  

END_MESSAGE_MAP()


/////////////////////////////////////////////////////////////////////////////
// CIWMonitorDlg message handlers

BOOL CIWMonitorDlg::OnInitDialog()
{
	CTrayDialog::OnInitDialog();
    PROCESSENTRY32  ProcessEntry = {0};

    int             nIndex = 0;
              
    CString         strText;
	CString         sProcessName;
    CString sExe;
	// Add "About..." menu item to system menu.

	// IDM_ABOUTBOX must be in the system command range.
	ASSERT((IDM_ABOUTBOX & 0xFFF0) == IDM_ABOUTBOX);
	ASSERT(IDM_ABOUTBOX < 0xF000);


 

////////////////////////////////////////////////////////////////////////////////////
	
    m_IWStatus.SetExtendedStyle(LVS_EX_FULLROWSELECT);
    m_IWStatus.InsertColumn(0, "IW Instance", LVCFMT_LEFT, 90);
    m_IWStatus.InsertColumn(1, "Status", LVCFMT_LEFT, 60);


    m_lcProcesses.SetExtendedStyle(LVS_EX_FULLROWSELECT);
    m_lcProcesses.InsertColumn(0, "Process", LVCFMT_LEFT, 125);
    m_lcProcesses.InsertColumn(1, "Process Id", LVCFMT_RIGHT, 100);






	CMenu* pSysMenu = GetSystemMenu(FALSE);
	if (pSysMenu != NULL)
	{
		CString strAboutMenu;
		strAboutMenu.LoadString(IDS_ABOUTBOX);
		if (!strAboutMenu.IsEmpty())
		{
			pSysMenu->AppendMenu(MF_SEPARATOR);
			pSysMenu->AppendMenu(MF_STRING, IDM_ABOUTBOX, strAboutMenu);
		}
	}




	// Set the icon for this dialog.  The framework does this automatically
	//  when the application's main window is not a dialog
	SetIcon(m_hIcon, TRUE);			// Set big icon
	SetIcon(m_hIcon, FALSE);		// Set small icon
	
	// TODO: Add extra initialization here
	
    TraySetIcon(IDR_MAINFRAME);
	TraySetToolTip("JxPP");
	TraySetMenu(IDR_MENU);
    PostMessage(WM_SYSCOMMAND, SC_MINIMIZE);
 
     //TraySetMinimizeToTray(FALSE);
	 //TrayShow();
    //ActiveProcess();
	SetTimer(1, 60000, NULL);  //// checking interval is 1 mintue.
    m_bCheckArcGIS=false;
    m_SMSSend_CCM = true;
	m_SMSSend_ArcGIS = true;
	return TRUE;  // return TRUE  unless you set the focus to a control
}

void CIWMonitorDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	if ((nID & 0xFFF0) == IDM_ABOUTBOX)
	{
		CAboutDlg dlgAbout;
		dlgAbout.DoModal();
	}
	else
	{
		CTrayDialog::OnSysCommand(nID, lParam);
	}
}

// If you add a minimize button to your dialog, you will need the code below
//  to draw the icon.  For MFC applications using the document/view model,
//  this is automatically done for you by the framework.

void CIWMonitorDlg::OnPaint() 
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
		CTrayDialog::OnPaint();
	}
}

// The system calls this to obtain the cursor to display while the user drags
//  the minimized window.
HCURSOR CIWMonitorDlg::OnQueryDragIcon()
{
	return (HCURSOR) m_hIcon;


}



void CIWMonitorDlg::OnExit() 
{
	// TODO: Add your command handler code here
	CString m_sMsg;
	
	m_sMsg = _T("Are you sure to exit IW Monitor ? ");
	if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
      CDialog::OnOK();

}

void CIWMonitorDlg::OnAbout() 
{
	// TODO: Add your command handler code here
	CAboutDlg dlgAbout;
    dlgAbout.DoModal();

}

void CIWMonitorDlg::OnTest() 
{
	// TODO: Add your control notification handler code here
 ActiveProcess();
	
}

void CIWMonitorDlg::ActiveProcess()
{

  	CTrayDialog::OnInitDialog();
    PROCESSENTRY32  ProcessEntry = {0};
    HANDLE          hProcessSnapshot;
    int             nIndex = 0,
                    nItem;
    CString         strText;
	CString         sProcessName;
    CString sExe;

	bool bCCM,bARC;

////////////////////////////////////////////////////////////////////////////////////
	
   // m_lcProcesses.SetExtendedStyle(LVS_EX_FULLROWSELECT);
   // m_lcProcesses.InsertColumn(0, "Process", LVCFMT_LEFT, 125);
   // m_lcProcesses.InsertColumn(1, "Process Id", LVCFMT_RIGHT, 100);

   m_IWStatus.DeleteAllItems();
  


   m_lcProcesses.DeleteAllItems();


   bCCM =false;
   bARC = false;


	hProcessSnapshot = CreateToolhelp32Snapshot(TH32CS_SNAPPROCESS, 0);
    if (INVALID_HANDLE_VALUE != hProcessSnapshot)
    {
        ProcessEntry.dwSize = sizeof(PROCESSENTRY32);

        if (Process32First(hProcessSnapshot, &ProcessEntry) == TRUE)
        {
            do
            {
                sProcessName = ProcessEntry.szExeFile ;
			
				/////////////////////// CCM instance Checking  ////////////////////////////
				if (sProcessName.CompareNoCase("IW.exe")==0 )  bCCM=true ;
               
                     
				//////////////////////////////////////////////////////////////////////////////

				/////////////////////// GIS instance Checking  ////////////////////////////
				if (sProcessName.CompareNoCase("ArcMap.exe")==0 )  { bARC=true; m_bCheckArcGIS =true;}
				//////////////////////////////////////////////////////////////////////////////

				nItem = m_lcProcesses.InsertItem(nIndex, ProcessEntry.szExeFile);

                strText.Format("%lu", ProcessEntry.th32ProcessID);
                
				m_lcProcesses.SetItemText(nItem, 1, strText);
                
                nIndex++;

            } while (Process32Next(hProcessSnapshot, &ProcessEntry) == TRUE);
        }

        CloseHandle(hProcessSnapshot);
    }  



	 PROCESS_INFORMATION piProcInfo; 
     STARTUPINFO siStartInfo; 
     BOOL bRes (FALSE);

	if (!bCCM) {

		        nItem = m_IWStatus.InsertItem(1, "CCM"); 
		        m_IWStatus.SetItemText(nItem, 1, "Down");

	      	     CIWMonitorApp *pApp = (CIWMonitorApp*) AfxGetApp();
	               CString sIWMonitorPath = pApp->GetCurrentIWPath(); 
	             //  sExe.Format("%s%\\ccm.bat", sIWMonitorPath);

                   
				     sExe= sIWMonitorPath + "\\trapgen.exe -f ccm.txt" ;
	              //long nRes = WinExec(sExe, SW_SHOW);

             
				 // Set up members of the PROCESS_INFORMATION structure. 
	
                   ZeroMemory( &piProcInfo, sizeof(PROCESS_INFORMATION) );
	
                	// Set up members of the STARTUPINFO structure. 
	
	               ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	               siStartInfo.cb = sizeof(STARTUPINFO); 
	               BOOL bRes (FALSE);
    
                   
                   if (m_SMSSend_CCM)
				   {bRes = 
	                      CreateProcess(NULL, 
		                  strdup((LPCSTR)sExe),
	                    	NULL, 
	                    	NULL, 
		                    FALSE,
		                    0,             // creation flags 
		                    NULL,          // use parent's environment 
		                    NULL,          // use parent's current directory 
		                    &siStartInfo,  // STARTUPINFO pointer 
		                    &piProcInfo);  // receives PROCESS_INFORMATION );
                           
				            m_SMSSend_CCM= false;   // Only one send SMS action 
				   }



	}
	else {
		 nItem = m_IWStatus.InsertItem(1, "CCM"); 
		 m_IWStatus.SetItemText(nItem, 1, "Active");
	}


	                   

	if (!bARC ) {
				    if(!m_bCheckArcGIS) { 
	                    nItem = m_IWStatus.InsertItem(2, "ArcGIS"); 
		                m_IWStatus.SetItemText(nItem, 1, "N.A.");
					}	
					else{ 
		                nItem = m_IWStatus.InsertItem(2, "ArcGIS"); 
		                m_IWStatus.SetItemText(nItem, 1, "Down");
					       
					

				   CIWMonitorApp *pApp = (CIWMonitorApp*) AfxGetApp();
	               CString sIWMonitorPath = pApp->GetCurrentIWPath(); 
	             //  sExe.Format("%s%\\arc.bat", sIWMonitorPath);


                   sExe= sIWMonitorPath + "\\trapgen.exe -f arcgis.txt" ;
	              
                   //AfxMessageBox("ArcGIS Application Down"); 
                   
	               // Set up members of the PROCESS_INFORMATION structure. 
	
                   ZeroMemory( &piProcInfo, sizeof(PROCESS_INFORMATION) );
	
                	// Set up members of the STARTUPINFO structure. 
	
	               ZeroMemory( &siStartInfo, sizeof(STARTUPINFO) );
	               siStartInfo.cb = sizeof(STARTUPINFO); 
	               BOOL bRes (FALSE);
    
                   
                     if (m_SMSSend_ArcGIS)     
					 {bRes = CreateProcess(NULL, 
		                    strdup((LPCSTR)sExe),
	                    	NULL, 
	                    	NULL, 
		                    FALSE,
	                          	0,             // creation flags 
	                       	NULL,          // use parent's environment 
	                      	NULL,          // use parent's current directory 
	                     	&siStartInfo,  // STARTUPINFO pointer 
		                    &piProcInfo);  // receives PROCESS_INFORMATION );

                        m_SMSSend_ArcGIS=false;   // Only one send SMS action 
					 }

					}

				}
	  	
	    else {
		 nItem = m_IWStatus.InsertItem(2, "ArcGIS"); 
		 m_IWStatus.SetItemText(nItem, 1, "Active");
		}
		

      
  


}

void CIWMonitorDlg::OnTimer(UINT nIDEvent) 
{
	// TODO: Add your message handler code here and/or call default
	ActiveProcess();
	CTrayDialog::OnTimer(nIDEvent);
}

void CIWMonitorDlg::OnDestroy() 
{
	CTrayDialog::OnDestroy();
		// TODO: Add your message handler code here
    
	KillTimer(1);
	
}

void CIWMonitorDlg::OnOK() 
{
  // Don't allow user to end the app by pressing Enter
  return;
}

void CIWMonitorDlg::OnCancel() 
{
  // Don't allow user to end the app by pressing Esc
  return;
}