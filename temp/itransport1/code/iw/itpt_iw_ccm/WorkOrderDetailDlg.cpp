// WorkOrderDetailDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "WorkOrderDetailDlg.h"
#include "UMHandling.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CWorkOrderDetailDlg dialog

enum LIST_POS{
	Status_Date_Time_POS =0,
	WONUM_POS,
	Description_POS,
	Status_POS,
	Rpt_Failure_Class_POS,
	Rpt_Problem_Code_POS,
	Alarm_Start_Date_Time_POS,
	Priority_POS,
	Hierarchy_POS
};

CWorkOrderDetailDlg::CWorkOrderDetailDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CWorkOrderDetailDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CWorkOrderDetailDlg)
	m_sCallerContactNo = _T("");
	m_sCallerName = _T("");
	m_sCSOName = _T("");
	m_sAlarmID = _T("");
	m_sActFailClass = _T("");
	m_sActProbCode = _T("");
	m_sActProbeCodeDesc = _T("");
	m_sAlarmStartTime = _T("");
	m_sContractorCO = _T("");
	m_sContractorFax = _T("");
	m_sContractorID = _T("");
	m_sContractorTel = _T("");
	m_sDesc = _T("");
	m_sEqptCode = _T("");
	m_sFaultOnSite = _T("");
	m_sLocCode = _T("");
	m_sParentWONum = _T("");
	m_sRemarks = _T("");
	m_sRptFailClass = _T("");
	m_sRptProbCode = _T("");
	m_sRptProbCodeDesc = _T("");
	m_sStatus = _T("");
	m_sStatusDateTime = _T("");
	m_sType = _T("");
	m_sWONum = _T("");
	m_sWOPriority = _T("");
	m_sCallInTime = _T("");
	m_sAlarmCloseTime = _T("");
	//}}AFX_DATA_INIT

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	m_pParentView=NULL;
}


CWorkOrderDetailDlg::CWorkOrderDetailDlg(CFormView* pParentView)
	
{
	//{{AFX_DATA_INIT(CWorkOrderDetailDlg)
	m_sCallerContactNo = _T("");
	m_sCallerName = _T("");
	m_sCSOName = _T("");
	m_sAlarmID = _T("");
	m_sActFailClass = _T("");
	m_sActProbCode = _T("");
	m_sActProbeCodeDesc = _T("");
	m_sAlarmStartTime = _T("");
	m_sContractorCO = _T("");
	m_sContractorFax = _T("");
	m_sContractorID = _T("");
	m_sContractorTel = _T("");
	m_sDesc = _T("");
	m_sEqptCode = _T("");
	m_sFaultOnSite = _T("");
	m_sLocCode = _T("");
	m_sParentWONum = _T("");
	m_sRemarks = _T("");
	m_sRptFailClass = _T("");
	m_sRptProbCode = _T("");
	m_sRptProbCodeDesc = _T("");
	m_sStatus = _T("");
	m_sStatusDateTime = _T("");
	m_sType = _T("");
	m_sWONum = _T("");
	m_sWOPriority = _T("");
	m_sCallInTime = _T("");
	m_sAlarmCloseTime = _T("");
	//}}AFX_DATA_INIT

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	m_pParentView=pParentView;
}



void CWorkOrderDetailDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CWorkOrderDetailDlg)
	DDX_Control(pDX, IDC_TECH_ALARM_LIST, m_List);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO, m_sCallerContactNo);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_CALLERNAME, m_sCallerName);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_CSONAME, m_sCSOName);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_ALARMID, m_sAlarmID);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_ACTFAILCLASS, m_sActFailClass);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_ACTPROBCODE, m_sActProbCode);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_ACTPROBCODEDESC, m_sActProbeCodeDesc);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_ALARMSTARTTIME, m_sAlarmStartTime);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_CONTRACTORCO, m_sContractorCO);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_CONTRACTORFAX, m_sContractorFax);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_CONTRACTORID, m_sContractorID);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_CONTRACTORTEL, m_sContractorTel);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_DESC, m_sDesc);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_EQPTCODE, m_sEqptCode);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_FAULTONSITE, m_sFaultOnSite);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_LOCCODE, m_sLocCode);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_PARENTWONUM, m_sParentWONum);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_REMARKS, m_sRemarks);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_RPTFAILCLASS, m_sRptFailClass);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_RPTPROBCODE, m_sRptProbCode);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_RPTPROBCODEDESC, m_sRptProbCodeDesc);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_STATUS, m_sStatus);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_STATUSDATETIME, m_sStatusDateTime);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_TYPE, m_sType);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_WONUM, m_sWONum);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_WOPRIORITY, m_sWOPriority);
	DDX_Text(pDX, IDC_CALL_IN_START_TIME, m_sCallInTime);
	DDX_Text(pDX, IDC_EDIT_WO_DETAILS_ALARMSTOPTIME, m_sAlarmCloseTime);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CWorkOrderDetailDlg, CDialog)
	//{{AFX_MSG_MAP(CWorkOrderDetailDlg)
	ON_NOTIFY(NM_DBLCLK, IDC_TECH_ALARM_LIST, OnDblclkTechAlarmList)
	ON_BN_CLICKED(IDC_BUTTON_WO_DETAILS_CLOSE, OnButtonWoDetailsClose)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CWorkOrderDetailDlg message handlers

BOOL CWorkOrderDetailDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	ShowWorkOrderDetail();
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CWorkOrderDetailDlg::ShowWorkOrderDetail()
{
	
	m_sType = GetHierarchyDesc(_wk_order->Work_Order_Hierarchy);
	m_sWOPriority.Format("%ld", _wk_order->Work_Order_Priority);
	m_sWONum = _wk_order->Work_Order_ID;
	m_sParentWONum = _wk_order->Parent_Work_Order_ID;
	m_sDesc = _wk_order->WO_Description;

	m_sStatus = _wk_order->Status;	
	m_sStatusDateTime = CMappingBuffer::ConvertTimeToString(_wk_order->Status_Time/1000);
	m_sFaultOnSite.Format("%ld",_wk_order->Fault_Onsite_Indicator);

	m_sAlarmID = _wk_order->Alarm_ID;
	m_sAlarmStartTime = CMappingBuffer::ConvertTimeToString(_wk_order->Problem_Occurred_Time/1000);
	m_sAlarmCloseTime = CMappingBuffer::ConvertTimeToString(_wk_order->Alarm_Close_Time/1000);
	m_sEqptCode = _wk_order->Equipment_Code;
	m_sLocCode = _wk_order->Location_Code;

	m_sRptFailClass = _wk_order->Reported_Failure_Class;
	m_sRptProbCode = _wk_order->Reported_Problem_Code;
	m_sRptProbCodeDesc = CUMHandling::GetProblemDesc(m_sRptProbCode,m_sRptFailClass);

	m_sActFailClass = _wk_order->Failure_Class;
	m_sActProbCode = _wk_order->Problem_Code;
	m_sActProbeCodeDesc = CUMHandling::GetProblemDesc(m_sActProbCode,m_sActFailClass);

	m_sContractorID = _wk_order->Contractor_ID;

	Contractor ctor;
	GetContractorInfo(m_sContractorID, ctor);
	m_sContractorTel = ctor.sTel;
	m_sContractorFax = ctor.sFax;
	m_sContractorCO = ctor.sCompany;

	m_sRemarks = _wk_order->Remarks;
	
	m_sCallerName = _wk_order->Caller_Name;
	m_sCallerContactNo = _wk_order->Caller_Contact_No;
	m_sCSOName = _wk_order->CSO_Name;
	m_sCallInTime = CMappingBuffer::ConvertTimeToString(_wk_order->Caller_Time/1000);
	
	m_List.SetGridLines(TRUE);
	m_List.SetHeadings(("Status Date/Time,100;   WONUM,100;  Description,150; Status,90; Rpt Failure Class, 100; Rpt Problem Code,100;Alarm Start Date/Time,100; Priority,100; Hierarchy,100 "));

	UpdateData(FALSE);


	GetChildrenWo(m_sWONum);

	UpdateCount();
}

void CWorkOrderDetailDlg::OnDblclkTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	// TODO: Add your control notification handler code here

	// if there is a child work order in the list, when double clicking
	// open it.

 	int nSel= m_List.GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0){
		return ;
	}

	CString wk_no = m_List.GetItemText(nSel,WONUM_POS);


	//search the current buffer
	//here depends on the wo status, if closed, shall go to the historical buffer

	// search current work order buffer.
	if (SearchCurWorkOrderBuffer(wk_no) == TRUE)
	{
		return;
	}
	
	// search 72 hour work order buffer
	if (Search72HrWorkOrderBuffer(wk_no) == TRUE)
	{
		return;
	}

	// if neither found

	itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO;
	BOOL bRes = pApp->pCorbaIW->GetIwCorbaClient()->UMH_AnyWorkOrder(pApp->sUserID, wk_no, wk_order.out());

	if (bRes == FALSE)
		return;
	OpenNewWorkOrderWindow(wk_order);

	
	*pResult = 0;
}


void CWorkOrderDetailDlg::GetContractorInfo(CString sID, Contractor &contractor)
{
	CString m_sProbCodeDesc;
	Contractor ct;		
	itransport::UMH_Contractor_var _val= new itransport::UMH_Contractor;
	
	BOOL bRes = pApp->pUMHandling->contractor_map.Lookup(sID, _val);

	if (bRes == TRUE)
	{
		contractor.sCompany = _val->Company_Name;
		contractor.sFax = _val->Fax_No;
		contractor.sTel = _val->Tel_No;
	}
	 
	
}

void CWorkOrderDetailDlg::GetChildrenWo(CString sWoNum)
{
	itransport::UMH_ITPT_WO_List_var _list = new itransport::UMH_ITPT_WO_List;
		
	pApp->pCorbaIW->GetIwCorbaClient()->UMH_WorkOrderChildren(pApp->sUserID,sWoNum, _list.out());
	
	if (_list == NULL)
		return; 

	CORBA::ULong nSize = _list->length();

	for (CORBA::ULong i=0; i<nSize; i++){
		itransport::UMH_ITPT_WO_var _val= new itransport::UMH_ITPT_WO;
		_val = &(_list[i]);
		InsertNewAlarm(_val);
		_val._retn();
		
	}
}


void CWorkOrderDetailDlg::InsertNewAlarm(itransport::UMH_ITPT_WO_var wk_order)
{

	CString   sPriority; 
	sPriority.Format("%d", wk_order->Work_Order_Priority);

	CString sHi = GetHierarchyDesc(wk_order->Work_Order_Hierarchy);
	CString sID = wk_order->Work_Order_ID;
	CString sDesc = wk_order->WO_Description;
	CString sStatus = wk_order->Status;
	CString sFC = wk_order->Reported_Failure_Class;
	CString sPC = wk_order->Reported_Problem_Code;
	m_List.InsertItem(0,
		CMappingBuffer::ConvertTimeToString(wk_order->Status_Time/1000),
		sID,
		sDesc,
		sStatus,
		sFC,
		sPC,
		CMappingBuffer::ConvertTimeToString(wk_order->Problem_Occurred_Time/1000),
		sPriority,
		sHi);
}

CString CWorkOrderDetailDlg::GetHierarchyDesc(long nID)
{

	itransport::UMH_WO_Hierarchy_var _val = new itransport::UMH_WO_Hierarchy;
	BOOL res = pApp->pUMHandling->wo_hierarchy_map.Lookup(nID, _val);

	if (res == TRUE)
	{
		return _val->work_order_type;
	}

	else
	{
		CIWErrorLog log;
		CString sMsg;
		sMsg.Format("hierarchy id: %d", nID);
		log.InsertExceptionError(_T("CWorkOrderView::GetHierarchyDesc"), sMsg);
		return _T("");
	}
}

void CWorkOrderDetailDlg::OnButtonWoDetailsClose() 
{  
	if (m_pParentView != NULL) {  // yxb 20/08/2005 memory leak  modeless case -- do not call base class OnOK
		UpdateData(TRUE);
		DestroyWindow();
	}
	else {
		CDialog::OnOK(); // modal case
	}	
}

BOOL CWorkOrderDetailDlg::SearchCurWorkOrderBuffer(CString wk_no)
{
	itransport::UMH_ITPT_WO_var _val = new itransport::UMH_ITPT_WO; 
	BOOL bFound = pApp->pUMHandling->work_order_map.Lookup(wk_no, _val);

	if (bFound)
		OpenNewWorkOrderWindow(_val);
	return bFound;

}

BOOL CWorkOrderDetailDlg::Search72HrWorkOrderBuffer(CString wk_no)
{
	itransport::UMH_ITPT_WO_var _val = new itransport::UMH_ITPT_WO; 
	BOOL bFound = pApp->pUMHandling->hour72_work_order_map.Lookup(wk_no, _val);

	if (bFound)
		OpenNewWorkOrderWindow(_val);

	return bFound;

}

void CWorkOrderDetailDlg::OpenNewWorkOrderWindow(itransport::UMH_ITPT_WO_var _val)
{
	CWorkOrderDetailDlg *pWkDlg = new CWorkOrderDetailDlg(this);
	pWkDlg->_wk_order = _val; 
	
	pWkDlg->Create(IDD_WODETAILSGUI_DIALOG,this);
	
	pWkDlg->ShowWindow(SW_SHOW);
	
}

void CWorkOrderDetailDlg::UpdateCount()
{
	int nSize = m_List.GetItemCount();
	CString str;
	str.Format("%d", nSize);
	GetDlgItem(IDC_STATIC_WO_DETAILS_RECCNT)->SetWindowText(str);
}

void CWorkOrderDetailDlg::OnCancel()  // not really a message handler  yxb 20/08/2005 memory leak
{
	 if (m_pParentView != NULL) {
		// modeless case -- do not call base class OnOK
		UpdateData(TRUE);
		DestroyWindow();
	}
	else {
		CDialog::OnOK(); // modal case
	}
}
