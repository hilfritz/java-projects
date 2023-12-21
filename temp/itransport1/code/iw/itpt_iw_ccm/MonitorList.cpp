// MonitorList.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "MonitorList.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CMonitorList dialog


CMonitorList::CMonitorList(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CMonitorList::IDD, pParent)
{
	//{{AFX_DATA_INIT(CMonitorList)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CMonitorList::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CMonitorList)
	DDX_Control(pDX, IDOK, m_BtnOK);
	DDX_Control(pDX, IDC_MONITOR_LIST, m_MonitorList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CMonitorList, CDialog)
	//{{AFX_MSG_MAP(CMonitorList)
	ON_NOTIFY(NM_CLICK, IDC_MONITOR_LIST, OnClickMonitorList)
	ON_NOTIFY(NM_DBLCLK, IDC_MONITOR_LIST, OnDblclkMonitorList)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CMonitorList message handlers


//*YL*------------------------------------------------------------------------
BOOL CMonitorList::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	m_BtnOK.EnableWindow(FALSE);
	
	CReportCtrl *pList = &m_MonitorList;
	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("Monitor ID, 100; Monitor Name, 118; Description, 200"));
  	
	GetMonitorInfo();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CMonitorList::GetMonitorInfo()
{
	CReportCtrl *pList = &m_MonitorList;
	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	// read data from OIE via corba
	if (pApp->pITSEquipCtrl->Get_VideoMonitorList(&aVideoMonitorInfo) == FALSE) 
	{	
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Monitor List";
		ErrorDlg.m_sMsg = "Monitor list load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		int i, iSize = aVideoMonitorInfo.GetSize();
		for (i = 0; i < iSize; i++) {
			pList->InsertItem(i, aVideoMonitorInfo[i].sEQT_ID, 
								 aVideoMonitorInfo[i].sEQT_NAME,
								 aVideoMonitorInfo[i].sLOC_DESC);
			if (aVideoMonitorInfo[i].sLOC_DESC.CompareNoCase(pFrame->m_Globe.wKStnId) == 0) {
				pList->SetItemState(i, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED);
				pList->EnsureVisible(i, TRUE); 
			}
		}
		
		if (pList->GetSelectedItemCount() > 0) {
			m_BtnOK.EnableWindow(TRUE);
		}
		else {
			m_BtnOK.EnableWindow(FALSE);
		}
	}
}


void CMonitorList::OnOK() 
{
	CReportCtrl *pList = &m_MonitorList;

	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel >= 0) {
		*pEqt_ID = pList->GetItemText(nSel, 0);
	}
	else {
		OnCancel();
	}
			
	CDialog::OnOK();
}


void CMonitorList::OnClickMonitorList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	CReportCtrl *pList = &m_MonitorList;

	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel >= 0) {
		m_BtnOK.EnableWindow(TRUE);
	}
	else {
		m_BtnOK.EnableWindow(FALSE);
	}

	*pResult = 0;
}


void CMonitorList::OnDblclkMonitorList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	CMonitorList::OnOK();
	*pResult = 0;
}


void CMonitorList::OnCancel() 
{	
	CDialog::OnCancel();
}


void CMonitorList::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);
}
//*YL*------------------------------------------------------------------------
