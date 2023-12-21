// ELSID2IRID.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "ELSID2IRID.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CELSID2IRID dialog


CELSID2IRID::CELSID2IRID(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CELSID2IRID::IDD, pParent)
{
	//{{AFX_DATA_INIT(CELSID2IRID)
	m_lELSID = 0;
	m_lIRID = 0;
	m_ITS = ELS;
	m_SearchbyELSID = -1;
	//}}AFX_DATA_INIT
	m_SearchbyELSID = 0;
	m_bSearchbyELSID =true;
}


void CELSID2IRID::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CELSID2IRID)
	DDX_Text(pDX, IDC_EDIT_ELSID, m_lELSID);
	DDX_Text(pDX, IDC_EDIT_IRID, m_lIRID);
	DDX_Radio(pDX, IDC_RADIO_ELS, m_SearchbyELSID);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CELSID2IRID, CDialog)
	//{{AFX_MSG_MAP(CELSID2IRID)
	ON_WM_SYSCOMMAND()
	ON_BN_CLICKED(IDC_RADIO_ELS, OnRadioEls)
	ON_BN_CLICKED(IDC_RADIO_KPE, OnRadioKpe)
	ON_BN_CLICKED(IDC_RADIO_EA, OnRadioEA)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CELSID2IRID message handlers


BOOL CELSID2IRID::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CELSID2IRID::OnCancel() 
{	
	CDialog::OnCancel();
}



void CELSID2IRID::OnOK() 
{
	//CDialog::OnOK();
	
	BeginWaitCursor(); 
	GetDlgItem(IDOK)->EnableWindow(FALSE);
	GetDlgItem(IDCANCEL)->EnableWindow(FALSE);

	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CString sUserID = pFrame->m_Globe.sCurrentUserID;

	UpdateData(TRUE);
	
	CCorbaIwClient *pIwClient = pApp->pCorbaIW->GetIwCorbaClient();	
	
	if (pIwClient == NULL) return ;

	if (m_ITS == ELS) {
       m_lIRID = 0; 
	   m_lIRID = pIwClient->GetIRIDbyElsID(sUserID, m_lELSID);	
	   }
	else if (m_ITS == KPE) {
       m_lIRID = 0;
       m_lIRID = pIwClient->GetIRIDbyKPEIRID(sUserID, m_lELSID);
	} 
	else if (m_ITS == EA) {
       m_lIRID = 0;
       m_lIRID = pIwClient->GetIRIDbyEAIRID(sUserID, m_lELSID);
	}
	UpdateData(FALSE); 

	GetDlgItem(IDOK)->EnableWindow(TRUE);
	GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
	EndWaitCursor(); 

}


void CELSID2IRID::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);
}

void CELSID2IRID::OnRadioEls() 
{
	m_bSearchbyELSID =true;
	m_ITS = ELS;
}

void CELSID2IRID::OnRadioKpe() 
{
	m_bSearchbyELSID =false;
	m_ITS = KPE;
}

void CELSID2IRID::OnRadioEA() 
{
	m_ITS = EA;
}
