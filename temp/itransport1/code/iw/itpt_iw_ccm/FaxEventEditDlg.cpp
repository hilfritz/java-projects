/******************************************************************************************/
/* 								FaxEventEditDlg.cpp										  */
/*----------------------------------------------------------------------------------------*/ 
/*	This class is to implement IW Fax template event edit dialog						  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 20/08/2003														  */
/* Last modified	: 20/08/2003														  */
/******************************************************************************************/
#include "stdafx.h"
#include "iw.h"
#include "MainFrm.h"
#include "FaxEventEditDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CFaxEventEditDlg dialog


/******************************************************************************************/
/* 										Constructor										  */
/******************************************************************************************/
CFaxEventEditDlg::CFaxEventEditDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CFaxEventEditDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CFaxEventEditDlg)
	m_EventValue = _T("");
	m_EventLabel = _T("");
	//}}AFX_DATA_INIT
}


/******************************************************************************************/
/* 										DoDataExchange									  */
/******************************************************************************************/
void CFaxEventEditDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CFaxEventEditDlg)
	DDX_Text(pDX, IDC_EAXEVENTVALUE_EDIT, m_EventValue);
	DDX_Text(pDX, IDC_FAXEVENTLABEL_EDIT, m_EventLabel);
	DDV_MaxChars(pDX, m_EventLabel, 50);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CFaxEventEditDlg, CDialog)
	//{{AFX_MSG_MAP(CFaxEventEditDlg)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CFaxEventEditDlg message handlers

/******************************************************************************************/
/* 										OnInitDialog									  */
/******************************************************************************************/
BOOL CFaxEventEditDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();		//*YL*
	
	// TODO: Add extra initialization here
	//Set dialog position
	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


//*YL*-----------------------------------------------
void CFaxEventEditDlg::OnCancel() 
{	
	CDialog::OnCancel();
}


void CFaxEventEditDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);
}


void CFaxEventEditDlg::OnOK() 
{	
	CDialog::OnOK();
}
//*YL*-----------------------------------------------

