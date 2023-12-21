// HistWorkOrderView.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "HistWorkOrderView.h"
#include "MainFrm.h"
#include "WorkOrderFilterDlg.h"
#include "WorkOrderDetailDlg.h"
#include <Process.h>


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

const long TIME_RANGE_THRESHOLD = 30*24*3600;
/////////////////////////////////////////////////////////////////////////////
// CHistWorkOrderView

IMPLEMENT_DYNCREATE(CHistWorkOrderView, CResizableFormView)

CHistWorkOrderView::CHistWorkOrderView()
	: CResizableFormView(CHistWorkOrderView::IDD)
{
	//{{AFX_DATA_INIT(CHistWorkOrderView)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT

	m_filter.call_in = true;
	m_filter.emas = true;
	m_filter.jeye = true;
	m_filter.trafficscan = true;
	m_filter.umh = true;
	m_filter.all = true;
	m_filter.glide = true;

//	ptrDlgArray.RemoveAll();


}

CHistWorkOrderView::~CHistWorkOrderView()
{

/*	int nSize = ptrDlgArray.GetSize();

	for (int i=0;i<nSize;i++)
	{
		if (ptrDlgArray.ElementAt(i) != NULL)
		{
			((CWorkOrderDetailDlg*)ptrDlgArray.ElementAt(i))->SendMessage(WM_CLOSE);

			delete ((CWorkOrderDetailDlg*)ptrDlgArray.ElementAt(i));

		}
	}

	ptrDlgArray.RemoveAll();
*/

}

void CHistWorkOrderView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CHistWorkOrderView)
	DDX_Control(pDX, IDC_SEARCH_COUNT, m_cCount);
	DDX_Control(pDX, IDC_EN_TME, m_IrEndTime);
	DDX_Control(pDX, IDC_SRT_TIME, m_IrStartTime);
	DDX_Control(pDX, IDC_BTN_STIME, m_BtnEt);
	DDX_Control(pDX, IDC_BTN_ETIME, m_BtnSt);
	DDX_Control(pDX, IDC_HIS_LIST, m_List);
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CHistWorkOrderView, CResizableFormView)
	//{{AFX_MSG_MAP(CHistWorkOrderView)
	ON_BN_CLICKED(IDC_SRT_TIME, OnSrtTime)
	ON_BN_CLICKED(IDC_BTN_STIME, OnBtnStime)
	ON_BN_CLICKED(IDC_EN_TME, OnEnTme)
	ON_BN_CLICKED(IDC_BTN_ETIME, OnBtnEtime)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_FILTER, OnFilter)
	ON_NOTIFY(NM_DBLCLK, IDC_HIS_LIST, OnDblclkHisList)
	ON_BN_CLICKED(IDC_SEARCH, OnSearch)
	ON_BN_CLICKED(IDC_CLOSE, OnClose)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CHistWorkOrderView diagnostics

#ifdef _DEBUG
void CHistWorkOrderView::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CHistWorkOrderView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CHistWorkOrderView message handlers

void CHistWorkOrderView::OnInitialUpdate() 
{
	 /////////////////////////////////////////////////////
	AddResizedControl(IDC_HIS_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, TOP_LEFT, TOP_LEFT);
	
	AddResizedControl(IDC_STATIC_FROM, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_STATIC_TO, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_SRT_TIME, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_EN_TME, TOP_LEFT, TOP_LEFT);

    AddResizedControl(IDC_BTN_STIME, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_BTN_ETIME, TOP_LEFT, TOP_LEFT);

    AddResizedControl(IDC_SEARCH, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_SEARCH_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);
	
	AddResizedControl(IDC_FILTER, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_CLOSE, BOTTOM_RIGHT, BOTTOM_RIGHT);


	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();
	

  
    ResizeParentToFit(); 
	AnchorControls();

  
   /////////////////////////////////////////////////////////////////////////
	
	RECT rc;
	rc.top=0;
	rc.bottom=665;
	rc.left=0;
	rc.right=1090;  	// *1.53226


	lStart_Time_In_Secs = 0;
	lEnd_Time_In_Secs = 0;

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Work Order History List");


	InitList();
	if (!m_BtnSt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_BtnEt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pFrame->m_pHistWorkOrderView = pParentFrame;

	
	
}

void CHistWorkOrderView::InitList()
{
	// Define heading for command log list
	m_List.SetGridLines(TRUE);
	m_List.SetHeadings(("Status Date/Time,100;   WONUM,100;  Description,150; Status,90; Rpt Failure Class, 100; Rpt Problem Code,100;Alarm Start Date/Time,100; Priority,100; Hierarchy,100 "));

}

void CHistWorkOrderView::OnSrtTime() 
{
	// TODO: Add your control notification handler code here
	CTime myTime = lStart_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();	
	if (nResponse == IDOK) 
	{
		//display new date 
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lStart_Time_In_Secs = myTime.GetTime(); // time in second
	}		
}

void CHistWorkOrderView::OnBtnStime() 
{
	// TODO: Add your control notification handler code here
	// TODO: Add your control notification handler code here
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_IrStartTime.SetWindowText(strDate);
	//store date
	lStart_Time_In_Secs = myTime.GetTime(); // time in second	
}

void CHistWorkOrderView::OnEnTme() 
{
	// TODO: Add your control notification handler code here
	CTime myTime = lEnd_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;
	
	int nResponse = setTimeDlg.DoModal();	
	if (nResponse == IDOK) {
		//display new date 
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		m_IrEndTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lEnd_Time_In_Secs = myTime.GetTime(); // time in second
	}		
}

void CHistWorkOrderView::OnBtnEtime() 
{
	// TODO: Add your control notification handler code here
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_IrEndTime.SetWindowText(strDate);
	//store date
	lEnd_Time_In_Secs = myTime.GetTime(); // time in second	
}

int CHistWorkOrderView::OnCreate(LPCREATESTRUCT lpCreateStruct) 
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;
	
	pParentFrame = (CMDIChildWnd *)GetParentFrame();
	// TODO: Add your specialized creation code here
	
	return 0;
}

void CHistWorkOrderView::OnDestroy() 
{
	CResizableFormView::OnDestroy();
	
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pFrame->m_pHistWorkOrderView = NULL;	
	
}

void CHistWorkOrderView::OnOK() 
{

}

void CHistWorkOrderView::OnFilter() 
{
	// TODO: Add your control notification handler code here
	// TODO: Add your control notification handler code here
	CWorkOrderFilterDlg dlg;
	dlg.SetFilter(m_filter);
	if (dlg.DoModal() == IDOK)
	{
		m_filter = dlg.m_Filter;
		FilterWorkOrder();
	}	


}

void CHistWorkOrderView::FilterWorkOrder()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	m_List.SetRedraw(FALSE);
	m_List.DeleteAllItems();
	
   POSITION pos = pApp->pUMHandling->search_work_order_map.GetStartPosition();
   CString   sKey;
   itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO;

   CString sTemp;
   while (pos != NULL)
   {
      pApp->pUMHandling->search_work_order_map.GetNextAssoc( pos, sKey, wk_order);

	  sTemp = wk_order->Alarm_ID;
	  if ( IsInsertItem(sTemp) == true)
		InsertNewAlarm(wk_order);

   }

   m_List.SetRedraw(TRUE);
   m_List.Sort(0, TRUE);

   CString str;
   str.Format("Records: %d", m_List.GetItemCount());
   m_cCount.SetWindowText(str);

   UpdateData(FALSE);
   
}





void CHistWorkOrderView::InsertNewAlarm(itransport::UMH_ITPT_WO_var wk_order)
{
	CString sTemp = wk_order->Alarm_ID;

	if ( IsInsertItem(sTemp) == false)
		return; 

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

void CHistWorkOrderView::OnDblclkHisList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	// TODO: Add your control notification handler code here
	const int WONUM_POS = 1; 
	int nSel= m_List.GetNextItem(-1, LVNI_SELECTED);
	if (nSel < 0)
	{
		return ;
	}

	CString sWO_NUM;
	sWO_NUM = m_List.GetItemText(nSel, WONUM_POS);

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	itransport::UMH_ITPT_WO_var _val = new itransport::UMH_ITPT_WO; 
	BOOL bFound = pApp->pUMHandling->search_work_order_map.Lookup(sWO_NUM, _val);

	if (bFound)
	{
		CWorkOrderDetailDlg *pWkDlg = new CWorkOrderDetailDlg(this);

//		ptrDlgArray.Add((void*) pWkDlg);

		pWkDlg->_wk_order = _val; 
		pWkDlg->Create(IDD_WODETAILSGUI_DIALOG,this);
		pWkDlg->ShowWindow(SW_SHOW);
	}

	*pResult = 0;
}

bool CHistWorkOrderView::IsInsertItem(CString sAlarmID)
{
	CString sFirstTwoChars; 

	sFirstTwoChars = sAlarmID.Left(2);

	if (m_filter.all == true)
		return true;
	
	else if (sFirstTwoChars.CompareNoCase("CI") == 0) // call in alarm
	{
		if (m_filter.call_in == true)
			return true;
	}

	else if(sFirstTwoChars.CompareNoCase("EM") == 0)
	{
		if  (m_filter.emas == true)
			return true;
	}

	else if	(sFirstTwoChars.CompareNoCase("GL") == 0)
	{
		if(m_filter.glide == true) 
			return true;
	}


	else if (sFirstTwoChars.CompareNoCase("JE") == 0)
	{
		if (m_filter.jeye == true)// not confirmed yet
			return true;
	}

	else if (sFirstTwoChars.CompareNoCase("TS") == 0)
	{
		if (m_filter.trafficscan == true) // not confirmed yet
			return true; 
	}

	else if (sFirstTwoChars.CompareNoCase("FT") == 0)
	{
		if (m_filter.fct  == true) 
			return true; 
	}

	else 
	{
		if  (m_filter.umh == true)// not confirmed yet
			return true;
	}

	//if(sFirstTwoChars.CompareNoCase("") != 0)
//	{

//	}


	return false;
}

CString CHistWorkOrderView::GetHierarchyDesc(long nID)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();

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
		log.InsertExceptionError(_T("CHistWorkOrderView::GetHierarchyDesc"), sMsg);
		return _T("");
	}
}


/*
 Get a data by start a worker thread 
 Yang xiaobo 
 01/07/2006

*/
void CHistWorkOrderView::OnSearch() 
{
	// TODO: Add your control notification handler code here

	UpdateData(TRUE);
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	
	m_List.SetRedraw(FALSE);
	
	m_List.DeleteAllItems();
	if (lStart_Time_In_Secs <= 0 || lEnd_Time_In_Secs <= 0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.nType = 1;
		Dlg.m_sMsg = "Start time error or end time error, please choose the start time again!";
		Dlg.DoModal();
		return;
	}
	
	// Get Criteria here
	long lTimeFrame = lEnd_Time_In_Secs - lStart_Time_In_Secs;
	
	if (lTimeFrame > TIME_RANGE_THRESHOLD) {	
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Historical Reading Alarm";
		ErrorDlg.m_sMsg = "Date range selected exceed 30 days, searching cannot proceed, please select the date again! ";
		ErrorDlg.DoModal();		
		return;
	}
	
	m_List.SetRedraw(FALSE);
	m_List.DeleteAllItems();
	m_List.SetRedraw(TRUE);

	GetDlgItem(IDC_SEARCH)->EnableWindow(FALSE);

	//_beginthread(GetHistWOThread,0, this);
	 	
	CWinThread* pWinThread  = AfxBeginThread(GetHistWOThread, this);
}


/*
  Thread function of getting history work order

  Yang xiaobo
  01/07/2006 modifed

*/
UINT CHistWorkOrderView::GetHistWOThread(LPVOID pParam)
{
	CHistWorkOrderView *pThis = (CHistWorkOrderView*) pParam;
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	
    CIWErrorLog log;

	if (pFrame->m_pHistWorkOrderView == NULL){
	//	_endthread();
		return 0;
	}
		
	pApp->pUMHandling->UMH_HistWorkOrder(pThis->lStart_Time_In_Secs,pThis->lEnd_Time_In_Secs);
	


	try
	{
		CString str;

		str.Format("Searching in progress, please wait...");
		pThis->m_cCount.SetWindowText(str);

		int nSize = pApp->pUMHandling->search_work_order_map.GetCount();
	
		if (pFrame->m_pHistWorkOrderView != NULL)
		{
			pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(TRUE);
			pThis->FilterWorkOrder();
			
			pThis->m_List.SetRedraw(TRUE);
		}

	}
	
	catch(...)
	{
		log.InsertExceptionError(_T("GetHistWOThread"), _T(""));		
	}
	//_endthread();

	return 1;

}

void CHistWorkOrderView::OnClose() 
{
	// TODO: Add your control notification handler code here
	pParentFrame = (CMDIChildWnd *)GetParentFrame();	
	pParentFrame->PostMessage(WM_CLOSE,0,0);	
}
