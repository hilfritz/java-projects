// ControllableDialog.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"	    

#include "ControllableDialog.h"
#include "PrntScreen.h"			//*YL*

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CControllableDialog dialog


//CControllableDialog::CControllableDialog(CWnd* pParent /*=NULL*/)
CControllableDialog::CControllableDialog(UINT nIDTemplate, CWnd* pParent /*=NULL*/)
	: CDialog(nIDTemplate, pParent)
{
	pResponseDlg=NULL;


	bAddEquipPPlan = FALSE;
	bEditViewPPlan = FALSE;
	bImplementPPlanView = FALSE;
	bEquipmentControl = FALSE;

	m_hIcon = AfxGetApp()->LoadIcon(IDR_IWTYPE);



	REPLY_STATE[0] = "Ok";
	for (int i = 1; i<99; i++)
	{
		REPLY_STATE[i] = "Fail";
	}

	REPLY_STATE[87] = _T("");
	REPLY_STATE[99] = "Time out";

	pApp = (CIWApp*)AfxGetApp();
    pFrame = (CMainFrame*)(pApp->m_pMainWnd);
	

	//{{AFX_DATA_INIT(CControllableDialog)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CControllableDialog::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CControllableDialog)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CControllableDialog, CDialog)
	//{{AFX_MSG_MAP(CControllableDialog)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CControllableDialog message handlers

void CControllableDialog::DoAction(CString sType, CString sCommand)
{
}

void CControllableDialog::InitResponseDialog(CControllableDialog *pDlg)
{
	pResponseDlg=pDlg;
}

void CControllableDialog::OnCancel() 
{
	// TODO: Add extra cleanup here
	
//	CDialog::OnCancel();
}

void CControllableDialog::OnOK() 
{
	// TODO: Add extra cleanup here
	
//	CDialog::OnOK();
}


void CControllableDialog::ShrinkDialog(CStatic * m_Mark)
{
	RECT rc1,rc2;
	m_Mark->GetWindowRect(&rc1);
	GetWindowRect(&rc2);
	SetWindowPos(NULL,6, 10, rc2.right-rc2.left,rc1.bottom-rc2.top ,SWP_SHOWWINDOW);
}


BOOL CControllableDialog::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	ModifyStyle(WS_MINIMIZEBOX|WS_MAXIMIZEBOX, WS_SYSMENU);

	CMenu* pSysMenu = GetSystemMenu(FALSE);
	if (pSysMenu != NULL)
	{
		int iSize = pSysMenu->GetMenuItemCount();
		for (int i = 0; i < iSize; i++) { 
			pSysMenu->RemoveMenu(0, MF_BYPOSITION);
		}
		pSysMenu->AppendMenu(MF_ENABLED|MF_STRING, SC_MOVE, _T("Move"));
		pSysMenu->AppendMenu(MF_SEPARATOR);
        pSysMenu->AppendMenu(MF_ENABLED|MF_STRING, IDS_MENU_ITEM_PRT_SCREEN, _T("Print Screen..."));
		pSysMenu->AppendMenu(MF_ENABLED|MF_STRING, IDS_MENU_ITEM_PRT_WINDOW, _T("Print Window..."));
	}

	SetIcon(m_hIcon, TRUE);			// Set big icon
	SetIcon(m_hIcon, FALSE);		// Set small icon
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CControllableDialog::OnSysCommand(UINT nID, LPARAM lParam) 
{
    if ((nID == IDS_MENU_ITEM_PRT_SCREEN) || (nID == IDS_MENU_ITEM_PRT_WINDOW)) {
		if (nID == IDS_MENU_ITEM_PRT_SCREEN) {
			CPrntScreen * ScrCap;
			ScrCap = new CPrntScreen("Impossible to print!", "Error!");
			ScrCap->DoPrntScreen(0, 2, true, NULL);
			delete ScrCap;
			ScrCap = NULL;	
		}
		if (nID == IDS_MENU_ITEM_PRT_WINDOW) { 
			CPrntScreen * ScrCap;
			ScrCap = new CPrntScreen("Impossible to print!", "Error!");
			ScrCap->DoPrntScreen(1, 2, true, NULL);
			delete ScrCap;
			ScrCap = NULL;
		}
	}
	else {
		CDialog::OnSysCommand(nID, lParam);
	}
}

BOOL CControllableDialog::PreTranslateMessage(MSG* pMsg) 
{
	// TODO: Add your specialized code here and/or call the base class
	if ( pMsg->message == WM_SYSKEYDOWN )
    {
        if ( pMsg->wParam == 0x4d)
        {
			if (GetKeyState(VK_SHIFT) >= 0) 
			{
			// Shift key not down
			// Supply general dialog level help
			OnCommandHelp(0, 0);
			
			return(TRUE);		// Eat it
			}
			
		}
	}

	return CDialog::PreTranslateMessage(pMsg);
}
