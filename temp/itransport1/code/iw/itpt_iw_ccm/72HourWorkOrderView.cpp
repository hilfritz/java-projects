// 72HourWorkOrderView.cpp : implementation file
//
/********************************************************************
	created:	2004/01/28
	created:	28:10:2003   18:14
	filename: 	C:\IW\72HourWorkOrderView.cpp
	file path:	C:\IW
	file base:	72HourWorkOrderView
	file ext:	cpp
	author:		Yinghe
	purpose:
	Yang xiaobo  Change to resizable Form View
*********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "72HourWorkOrderView.h"

#include "MainFrm.h"
#include "WorkOrderFilterDlg.h"
#include "WorkOrderDetailDlg.h"
#include "UMHandling.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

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

/////////////////////////////////////////////////////////////////////////////
// C72HourWorkOrderView

IMPLEMENT_DYNCREATE(C72HourWorkOrderView, CResizableFormView)

C72HourWorkOrderView::C72HourWorkOrderView()
	: CResizableFormView(C72HourWorkOrderView::IDD)
{
	//{{AFX_DATA_INIT(C72HourWorkOrderView)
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
}

C72HourWorkOrderView::~C72HourWorkOrderView()
{
}

void C72HourWorkOrderView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(C72HourWorkOrderView)
	DDX_Control(pDX, IDC_TECH_ALARM_LIST, m_List);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(C72HourWorkOrderView, CResizableFormView)
	//{{AFX_MSG_MAP(C72HourWorkOrderView)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_BUTTON_WO_FILTER, OnButtonWoFilter)
	ON_NOTIFY(NM_DBLCLK, IDC_TECH_ALARM_LIST, OnDblclkTechAlarmList)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// C72HourWorkOrderView diagnostics

#ifdef _DEBUG
void C72HourWorkOrderView::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void C72HourWorkOrderView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// C72HourWorkOrderView message handlers

int C72HourWorkOrderView::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	pParentFrame=(CMDIChildWnd *)GetParentFrame();
	return 0;
}

void C72HourWorkOrderView::OnDestroy()
{
	CResizableFormView::OnDestroy();

	pFrame->m_p72HourWorkOrderView = NULL;
}

void C72HourWorkOrderView::OnInitialUpdate()
{
     AddResizedControl(IDC_TECH_ALARM_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, BOTTOM_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_STATIC_TEXT, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_BUTTON_WO_FILTER, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_CAMERA, BOTTOM_LEFT, BOTTOM_LEFT);

	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();

    ResizeParentToFit();
	AnchorControls();

	RECT rc;

	rc.top=0;
	rc.bottom= 442 +17 ;   //by yxb to resize the list view. 11/09/2005
 	rc.left=0;
	rc.right=640;  	// *1.53226

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("72 Hour Closed/Cancelled Work Order List");

	pFrame->m_p72HourWorkOrderView = pParentFrame;

	InitList();

	m_List.SetRedraw(FALSE);
	//Get Current Work order list
	GetWorkOrder();
	m_List.SetRedraw(TRUE);
}

void C72HourWorkOrderView::OnButtonWoFilter()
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

void C72HourWorkOrderView::FilterWorkOrder()
{
	m_List.SetRedraw(FALSE);
	m_List.DeleteAllItems();

   POSITION pos = pApp->pUMHandling->hour72_work_order_map.GetStartPosition();
   CString   sKey;
   itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO;

   while (pos != NULL)
   {
      pApp->pUMHandling->hour72_work_order_map.GetNextAssoc( pos, sKey, wk_order);
      InsertNewAlarm(wk_order);
   }

   m_List.SetRedraw(TRUE);
   m_List.Sort(0, TRUE);
}

void C72HourWorkOrderView::InitList()
{
	m_List.SetGridLines(TRUE);
	m_List.SetHeadings(("Status Date/Time,100;   WONUM,100;  Description,150; Status,90; Rpt Failure Class, 100; Rpt Problem Code,100;Alarm Start Date/Time,100; Priority,100 ;Hierarchy,100 "));
}

void C72HourWorkOrderView::GetWorkOrder()
{
	// load the buffer from OIE
	m_List.DeleteAllItems();
	pApp->pUMHandling->Get72HourWorkOrder();

   POSITION pos = pApp->pUMHandling->hour72_work_order_map.GetStartPosition();
   CString   sKey, sPriority;
   itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO;
   while (pos != NULL)
   {
      pApp->pUMHandling->hour72_work_order_map.GetNextAssoc( pos, sKey, wk_order);

	  InsertNewAlarm(wk_order);
   }

   m_List.Sort(0, TRUE);
}

void C72HourWorkOrderView::OnDblclkTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult)
{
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

	BOOL bFound = pApp->pUMHandling->hour72_work_order_map.Lookup(sWO_NUM, _val);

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

void C72HourWorkOrderView::InsertNewAlarm(itransport::UMH_ITPT_WO_var wk_order)
{
	CString sTemp = wk_order->Work_Order_ID;			//WangDa modified for WVT version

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

void C72HourWorkOrderView::UpdateWorkOrder(itransport::UMH_ITPT_WO_var wk_order)
{
	CString sTemp = wk_order->Work_Order_ID;			//WangDa modified for WVT version
	if ( IsInsertItem(sTemp) == false)
		return;

	CString   sPriority;
	sPriority.Format("%d", wk_order->Work_Order_Priority);

	CString sWkOrder;
	// find the item in the list

	CString sTempWON = wk_order->Work_Order_ID;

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

	m_List.SetItemText(i,Status_Date_Time_POS,CMappingBuffer::ConvertTimeToString(wk_order->Status_Time/1000));
	m_List.SetItemText(i,WONUM_POS,wk_order->Work_Order_ID);
	m_List.SetItemText(i, Description_POS,wk_order->WO_Description);
	m_List.SetItemText(i, Status_POS,wk_order->Status);
	m_List.SetItemText(i, Rpt_Failure_Class_POS,wk_order->Reported_Failure_Class);
	m_List.SetItemText(i, Rpt_Problem_Code_POS,wk_order->Reported_Problem_Code);
	m_List.SetItemText(i, Alarm_Start_Date_Time_POS,CMappingBuffer::ConvertTimeToString(wk_order->Problem_Occurred_Time/1000));
	m_List.SetItemText(i, Priority_POS, sPriority);
}

void C72HourWorkOrderView::RemoveWorkOrder(itransport::UMH_ITPT_WO_var wk_order)
{
	CString sTemp = wk_order->Work_Order_ID;			//WangDa modified for WVT version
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

	m_List.DeleteItem(i);
	UpdateCount();
}

bool C72HourWorkOrderView::IsInsertItem(CString sAlarmID)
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

    else if (sFirstTwoChars.CompareNoCase("FT") == 0 || sFirstTwoChars.CompareNoCase("WV")== 0 || sFirstTwoChars.CompareNoCase("SG")== 0)				//WangDa modified for WVT version//Zhenbiao modified for SGT version
	{
		if (m_filter.fct == true)
			return true;
	}

	else
	{
		if  (m_filter.umh == true)// not confirmed yet
			return true;
	}

	return false;
}

CString C72HourWorkOrderView::GetHierarchyDesc(long nID)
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
		log.InsertExceptionError(_T("C72HourWorkOrderView::GetHierarchyDesc"), sMsg);
		return _T("");
	}
}

void C72HourWorkOrderView::UpdateCount()
{
	int nSize = m_List.GetItemCount();
	CString str;
	str.Format("%d", nSize);
	GetDlgItem(IDC_COUNT)->SetWindowText(str);
}
