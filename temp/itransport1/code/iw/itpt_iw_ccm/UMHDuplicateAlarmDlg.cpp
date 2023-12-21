// UMHDuplicateAlarmDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UMHDuplicateAlarmDlg.h"
#include "WorkOrderDetailDlg.h"




#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CUMHDuplicateAlarmDlg dialog


CUMHDuplicateAlarmDlg::CUMHDuplicateAlarmDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CUMHDuplicateAlarmDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUMHDuplicateAlarmDlg)
	m_sAlarmID = _T("");
	m_sWO_Num1 = _T("");
	m_sWO_Num2 = _T("");
	//}}AFX_DATA_INIT
}


void CUMHDuplicateAlarmDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUMHDuplicateAlarmDlg)
	DDX_Control(pDX, IDC_WO_LIST, m_List);
	DDX_Text(pDX, IDC_ALARM_ID, m_sAlarmID);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CUMHDuplicateAlarmDlg, CDialog)
	//{{AFX_MSG_MAP(CUMHDuplicateAlarmDlg)
	ON_BN_CLICKED(IDYES, OnYes)
	ON_NOTIFY(NM_DBLCLK, IDC_WO_LIST, OnDblclkWoList)
	ON_BN_CLICKED(IDNO, OnNo)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUMHDuplicateAlarmDlg message handlers

BOOL CUMHDuplicateAlarmDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);
	
	m_List.SetHeadings("Work Order List, 100");
	m_List.SetGridLines(TRUE);

	LoadData();
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CUMHDuplicateAlarmDlg::SetDuplicateAlarm(itransport::UMH_Dup_Alarm dup_alarm)
{
	_alarm = dup_alarm;

}

void CUMHDuplicateAlarmDlg::LoadData()
{
	m_sAlarmID = _alarm.alarm.Alarm_ID;

	int nSize = _alarm.wo_list.length();

	for (CORBA::ULong i=0; i<nSize; i++){
		m_List.InsertItem(0,_alarm.wo_list[i]);
	}

	
	
	UpdateData(FALSE);
}

void CUMHDuplicateAlarmDlg::OnDblclkWoList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	int nSel = m_List.GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
	{
		return;
	}

	CString sWoNumber = m_List.GetItemText(nSel,0);

	// Get Work Order 
	CIWApp *pApp = (CIWApp*) AfxGetApp();

	itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO;
	BOOL bRes = pApp->pCorbaIW->GetIwCorbaClient()->UMH_AnyWorkOrder(pApp->sUserID, sWoNumber, wk_order.out());


	if (bRes == FALSE)
		return;

	CWorkOrderDetailDlg *pWkDlg = new CWorkOrderDetailDlg(this);
	pWkDlg->_wk_order = wk_order; 
		
	pWkDlg->Create(IDD_WODETAILSGUI_DIALOG,this);
		
	pWkDlg->ShowWindow(SW_SHOW);

	*pResult = 0;
}


void CUMHDuplicateAlarmDlg::OnYes() 
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	try
	{
//		itransport::UMH_Dup_Alarm _alarm = pApp->pCorbaIW->GetIwCorbaServer()->GetDuplicateAlarm();
		long unique_id = _alarm.alarm.unique_id;
		pClient->ConfirmDuplicate_Alarm(pApp->sUserID, unique_id, true);
	}

	catch(...)
	{
		CIWErrorLog log;
		log.InsertExceptionError(_T("CUMHDuplicateAlarmDlg"),_T("OnYes()"));
	}

	CDialog::OnOK();
}


void CUMHDuplicateAlarmDlg::OnNo() 
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();
	try
	{
//		itransport::UMH_Dup_Alarm _alarm = pApp->pCorbaIW->GetIwCorbaServer()->GetDuplicateAlarm();
		long unique_id = _alarm.alarm.unique_id;
		pClient->ConfirmDuplicate_Alarm(pApp->sUserID, unique_id, false);
	}

	catch(...)
	{
		CIWErrorLog log;
		log.InsertExceptionError(_T("CUMHDuplicateAlarmDlg"),_T("OnNo()"));
	}
	CDialog::OnOK();

}
