// WorkOrderView.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "WorkOrderView.h"
#include "MainFrm.h"
#include "UMHandling.h"
#include "WorkOrderFilterDlg.h"
#include "WorkOrderDetailDlg.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CWorkOrderView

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

IMPLEMENT_DYNCREATE(CWorkOrderView, CResizableFormView)

CWorkOrderView::CWorkOrderView()
	: CResizableFormView(CWorkOrderView::IDD)
{
	//{{AFX_DATA_INIT(CWorkOrderView)
	//}}AFX_DATA_INIT

	m_filter.call_in = true;
	m_filter.emas = true;
	m_filter.jeye = true;
	m_filter.trafficscan = true;
	m_filter.umh = true;
	m_filter.all = true;
	m_filter.glide = true;
    
	m_filter.fct = true;

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);	

//	ptrDlgArray.RemoveAll();

}

CWorkOrderView::~CWorkOrderView()
{
}

void CWorkOrderView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CWorkOrderView)
	DDX_Control(pDX, IDC_TECH_ALARM_LIST, m_List);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CWorkOrderView, CResizableFormView)
	//{{AFX_MSG_MAP(CWorkOrderView)
	ON_WM_DESTROY()
	ON_WM_CREATE()
	ON_BN_CLICKED(IDC_BUTTON_WO_FILTER, OnButtonWoFilter)
	ON_NOTIFY(NM_DBLCLK, IDC_TECH_ALARM_LIST, OnDblclkTechAlarmList)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CWorkOrderView diagnostics

#ifdef _DEBUG
void CWorkOrderView::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CWorkOrderView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CWorkOrderView message handlers

void CWorkOrderView::OnDestroy() 
{
	CResizableFormView::OnDestroy();
	
	pFrame->m_pWorkOrderView = NULL;
	
}

int CWorkOrderView::OnCreate(LPCREATESTRUCT lpCreateStruct) 
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;
	
	pParentFrame=(CMDIChildWnd *)GetParentFrame();
	
	return 0;
}

void CWorkOrderView::OnInitialUpdate() 
{
	AddResizedControl(IDC_TECH_ALARM_LIST, TOP_LEFT, BOTTOM_RIGHT);
	
	AddResizedControl(IDC_GROUP_BOX, BOTTOM_LEFT, BOTTOM_RIGHT);

	
	AddResizedControl(IDC_STATIC_TEXT, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);
	

    AddResizedControl(IDC_BUTTON_WO_FILTER, BOTTOM_LEFT, BOTTOM_LEFT);

	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();
	
    

    ResizeParentToFit(); 
	AnchorControls();

   

     //////////////////////////////////////////////////

	
	RECT rc;

	rc.top=0;
	rc.bottom=442+18; //by yxb to resize the list view. 11/09/2005
	rc.left=640;
	rc.right=640;  	// *1.53226
//	rc.right=800;  	// *1.53226

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Work Order List");
	
	pFrame->m_pWorkOrderView = pParentFrame;
	InitList();

	m_List.SetRedraw(FALSE);

	//Get Current Work order list
	GetWorkOrder();
	
	m_List.SetRedraw(TRUE);

}

void CWorkOrderView::OnButtonWoFilter() 
{
	CWorkOrderFilterDlg dlg;
	dlg.SetFilter(m_filter);
	if (dlg.DoModal() == IDOK)
	{
		m_filter = dlg.m_Filter;
		FilterWorkOrder();
	}
	
	UpdateCount();

}

void CWorkOrderView::InitList()
{
	CReportCtrl *pList=&m_List;
	pList->SetGridLines(TRUE);
	pList->SetHeadings(("Status Date/Time,100;WONUM,100;Description,150;Status,90;Rpt Failure Class,100; Rpt Problem Code,100;Alarm Start Date/Time,100; Priority,100;Hierarchy,100 "));

}

void CWorkOrderView::FilterWorkOrder()
{
	m_List.SetRedraw(FALSE);
	m_List.DeleteAllItems();
	
   POSITION pos = pApp->pUMHandling->work_order_map.GetStartPosition();
   CString   sKey;
   itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO;

   CString sTemp;
   while (pos != NULL)
   {
      pApp->pUMHandling->work_order_map.GetNextAssoc( pos, sKey, wk_order);
	  InsertNewAlarm(wk_order);

   }

   m_List.SetRedraw(TRUE);

   m_List.Sort(0, TRUE);
}

void CWorkOrderView::GetWorkOrder()
{
	// load the buffer from OIE
	m_List.DeleteAllItems();
	pApp->pUMHandling->GetCurWorkOrder();

   POSITION pos = pApp->pUMHandling->work_order_map.GetStartPosition();
   CString   sKey;
//   CCM_UMH_ITPT_WO wk_order;
   itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO;

   while (pos != NULL)
   {
      pApp->pUMHandling->work_order_map.GetNextAssoc( pos, sKey, wk_order);

	  InsertNewAlarm(wk_order);

   }

   m_List.Sort(0, TRUE);
}

void CWorkOrderView::OnDblclkTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	const int WONUM_POS = 1; 
	int nSel= m_List.GetNextItem(-1, LVNI_SELECTED);
	if (nSel < 0)
	{
		return ;
	}

	CString sWO_NUM;
	sWO_NUM = m_List.GetItemText(nSel, WONUM_POS);

	itransport::UMH_ITPT_WO_var _val = new itransport::UMH_ITPT_WO; 
	BOOL bFound = pApp->pUMHandling->work_order_map.Lookup(sWO_NUM, _val);

	if (bFound)
	{
		CWorkOrderDetailDlg *pWkDlg = new CWorkOrderDetailDlg(this);

		pWkDlg->_wk_order = _val; 
		
		pWkDlg->Create(IDD_WODETAILSGUI_DIALOG,this);
		
		pWkDlg->ShowWindow(SW_SHOW);
	}

	*pResult = 0;
}

void CWorkOrderView::InsertNewAlarm(itransport::UMH_ITPT_WO_var wk_order)
{
	CString sTemp = wk_order->Work_Order_ID;			//WangDa added for WVT version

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

	UpdateCount();		
}

void CWorkOrderView::UpdateWorkOrder(itransport::UMH_ITPT_WO_var wk_order)
{
	CString sTemp = wk_order->Work_Order_ID;				//WangDa added for WVT version
	if ( IsInsertItem(sTemp) == false)
		return; 

	CString   sPriority; 
	sPriority.Format("%d", wk_order->Work_Order_Priority);

	CString sWkOrder;

	CString sTempWON = wk_order->Work_Order_ID;
	// find the item in the list 
	int nSize = m_List.GetItemCount();
	if (nSize <= 0)
		return; 

	bool bFound(false);

	for (int i=0; i<nSize; i++)
	{
		sWkOrder = m_List.GetItemText(i, WONUM_POS);
		if (sWkOrder.CompareNoCase(sTempWON) == 0)
		{
			bFound = true;
			break;
		}
	}

	if (bFound == false)
		return; 

	m_List.SetItemText(i,Status_Date_Time_POS,
			CMappingBuffer::ConvertTimeToString(wk_order->Status_Time/1000));
	m_List.SetItemText(i,WONUM_POS,wk_order->Work_Order_ID);
	m_List.SetItemText(i, Description_POS,wk_order->WO_Description);
	m_List.SetItemText(i, Status_POS,wk_order->Status);
	m_List.SetItemText(i,
			Rpt_Failure_Class_POS,wk_order->Reported_Failure_Class);
	m_List.SetItemText(i,
			Rpt_Problem_Code_POS,wk_order->Reported_Problem_Code);
	m_List.SetItemText(i,
			Alarm_Start_Date_Time_POS,
			CMappingBuffer::ConvertTimeToString(wk_order->
				Problem_Occurred_Time/1000));
	m_List.SetItemText(i, Priority_POS, sPriority);
}

void CWorkOrderView::RemoveWorkOrder(itransport::UMH_ITPT_WO_var wk_order)
{
	CString sTemp = wk_order->Work_Order_ID;			//WangDa added for WVT version
	if ( IsInsertItem(sTemp) == false)
		return; 

	CString sWkOrder;
	CString sTempWON = wk_order->Work_Order_ID;
	
	// find the item in the list 
	int nSize = m_List.GetItemCount();
	if (nSize <= 0)
		return; 

	bool bFound(false);

	for (int i=0; i<nSize; i++)
	{
		sWkOrder = m_List.GetItemText(i, WONUM_POS);
		if (sWkOrder.CompareNoCase(sTempWON) == 0)
		{
			bFound = true;
			break;
		}
	}

	if (bFound == false)
		return; 

	m_List.DeleteItem(i);

	UpdateCount();
}

bool CWorkOrderView::IsInsertItem(CString sAlarmID)
{
	CString sFirstTwoChars; 
	bool result =  false;

	sFirstTwoChars = sAlarmID.Left(2);

	if (m_filter.all == true)
		result = true;
	
	else if (sFirstTwoChars.CompareNoCase("CI") == 0) // call in alarm
	{
		if (m_filter.call_in == true)
			result = true;
	}

	else if(sFirstTwoChars.CompareNoCase("EM") == 0)
	{
		if  (m_filter.emas == true)
			result = true;
	}

	else if	(sFirstTwoChars.CompareNoCase("GL") == 0)
	{
		if(m_filter.glide == true) 
			result = true;
	}


	else if (sFirstTwoChars.CompareNoCase("JE") == 0)
	{
		if (m_filter.jeye == true)// not confirmed yet
			result = true;
	}

	else if (sFirstTwoChars.CompareNoCase("TS") == 0)
	{
		if (m_filter.trafficscan == true) // not confirmed yet
			result = true;
	}

    else if (sFirstTwoChars.CompareNoCase("FT") == 0 || sFirstTwoChars.CompareNoCase("WV") == 0 || sFirstTwoChars.CompareNoCase("SG") == 0)			//WangDa modified for WVT version
	{
		if (m_filter.fct == true) 
			result = true;
	}

	else 
	{
		if  (m_filter.umh == true)// not confirmed yet
			result = true;
	}

	return result;
}

CString CWorkOrderView::GetHierarchyDesc(long nID)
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

void CWorkOrderView::UpdateCount()
{
	int nSize = m_List.GetItemCount();
	CString str;
	str.Format("%d", nSize);
	GetDlgItem(IDC_COUNT)->SetWindowText(str);
}
