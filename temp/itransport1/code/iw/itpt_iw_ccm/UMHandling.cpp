// UMHandling.cpp: implementation of the CUMHandling class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "UMHandling.h"
#include "MainFrm.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
const long TIMEOUT_INTERVAL = 300000;

CUMHandling::CUMHandling()
{
	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
}

CUMHandling::~CUMHandling()
{
	work_order_map.RemoveAll();
	hour72_work_order_map.RemoveAll();
	ope_status_map.RemoveAll();
	search_work_order_map.RemoveAll();

	failure_class_map.RemoveAll();
	problem_code_map.RemoveAll();
	signalInv_map.RemoveAll();
	laborcode_map.RemoveAll();
	contractor_map.RemoveAll();
	wo_status_map.RemoveAll();

	wo_priority_map.RemoveAll();
	wo_hierarchy_map.RemoveAll();
	glide_tech_alarm_desc_map.RemoveAll();
}

void CUMHandling::GetCurOpeStatus()
{
	pOPEStatusThread = AfxBeginThread(LoadOPEStatusThread, this);

	DWORD rt = WaitForSingleObject(pOPEStatusThread->m_hThread, TIMEOUT_INTERVAL);
	if (rt == WAIT_TIMEOUT)
	{
		log.InsertExceptionError(_T("Get Current OPE Status Thread Timeout"),_T(""));
	}
}

UINT CUMHandling::LoadOPEStatusThread(LPVOID pParam)
{
	CUMHandling *pThis = (CUMHandling *) pParam;

	BOOL bResult(FALSE);

	const char *user_id = pThis->pApp->sUserID;
	itransport::OPE_Status_List_var _val = new itransport::OPE_Status_List;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pThis->pApp->pCorbaIW->GetIwCorbaClient();
	pThis->ope_status_map.RemoveAll();

	try
	{
		bResult = pCorbaClient->UMH_CurrentOPEStatus(user_id, _val.out());

		if (bResult)
		{
			CIWErrorLog log;
			log.TraceFormat("CUMHandling::LoadOPEStatusThread", "Total number of OPE status retrieved: %d", _val->length());
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				pThis->ope_status_map[_val[i].equipID] = _val[i];
			}
		}
	}

	catch(...)
	{
		pThis->log.InsertExceptionError(_T(""), "Failed in loading operating status buffer.");
		return 0;
	}

	return 1;
}

void CUMHandling::GetCurWorkOrder()
{
	pWorkOrderThread = AfxBeginThread(LoadWorkOrderThread, this);

	DWORD rt = WaitForSingleObject(pWorkOrderThread->m_hThread, TIMEOUT_INTERVAL);
	if (rt == WAIT_TIMEOUT)
	{
		log.InsertExceptionError(_T("Get Current Work Order Thread Timeout"),_T(""));
	}
}

void CUMHandling::Get72HourWorkOrder()
{
	p72HourThread = AfxBeginThread(Load72HourWorkOrderThread, this);

	DWORD rt = WaitForSingleObject(p72HourThread->m_hThread, TIMEOUT_INTERVAL);
	if (rt == WAIT_TIMEOUT)
	{
		log.InsertExceptionError(_T("Get 72 Hour Work Order Thread Timeout"),_T(""));
	}
}

UINT CUMHandling::LoadWorkOrderThread(LPVOID pParam)
{
	CUMHandling *pThis = (CUMHandling *) pParam;

	BOOL bResult(FALSE);
	const char *user_id = pThis->pApp->sUserID;
	itransport::UMH_ITPT_WO_List_var _val = new itransport::UMH_ITPT_WO_List;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pThis->pApp->pCorbaIW->GetIwCorbaClient();

	pThis->work_order_map.RemoveAll();

	try
	{
		bResult = pCorbaClient->UMH_CurrentWorkOrder(user_id, _val.out());

		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				pThis->work_order_map[_val[i].Work_Order_ID] = _val[i];
			}
		}
	}

	catch(...)
	{
		pThis->log.InsertExceptionError(_T(""), "Failed in LoadWorkOrderThread.");
		return 0;
	}

	return 1;
}

UINT CUMHandling::Load72HourWorkOrderThread(LPVOID pParam)
{
	CUMHandling *pThis = (CUMHandling *) pParam;

	BOOL bResult(FALSE);
	const char *user_id = pThis->pApp->sUserID;
	itransport::UMH_ITPT_WO_List_var _val = new itransport::UMH_ITPT_WO_List;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pThis->pApp->pCorbaIW->GetIwCorbaClient();

	pThis->hour72_work_order_map.RemoveAll();

	try{
		bResult = pCorbaClient->UMH_72HourWorkOrder(user_id, _val.out());

		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				pThis->hour72_work_order_map[_val[i].Work_Order_ID] = _val[i];
			}
		}
	}

	catch(...)
	{
		pThis->log.InsertExceptionError(_T(""), "Failed in Load72HourWorkOrderThread.");
		return 0;
	}

	return 1;
}

void CUMHandling::UMH_SendOPEAlarm(const char *user_id,itransport::ITPT_UMH_ITSAlarmOpen_var _val)
{
	CCorbaIwClient *pCorbaClient;

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	pCorbaClient->UMH_SendOPEAlarm(user_id, _val);
}

void CUMHandling::NewUMHOpeStatus(itransport::OPE_Status_var ope_status)
{
//	equip_status tmpType;
//	ConvertOpeStatus(ope_status, tmpType);
//	ope_status_map[tmpType.eqt_id] = tmpType;
	//Insert a record
	CString sMsg;

	try{
		if (pFrame->m_pWorkOrderView!= NULL)
			((CEMASOPEStatuView *)(pFrame->m_pOPEStatusView->GetActiveView()))->InsertNewAlarm(ope_status);
	}

	catch  (...)
	{
	//	sMsg.Format("Alarm ID:\t%s\tWork Order ID:\t%s",tmpType.Alarm_ID, tmpType.Work_Order_ID);
		log.InsertExceptionError("NewUMHOpeStatus:  ", sMsg);
	}
}
/*
// Convert from CORBA type to MFC type
void CUMHandling::ConvertWorkOrder(itransport::UMH_ITPT_WO wk_order, work_order &res)
{
	res.Work_Order_ID = wk_order.Work_Order_ID;
	res.Parent_Work_Order_ID = wk_order.Parent_Work_Order_ID;
	res.Work_Order_Hierarchy =wk_order.Work_Order_Hierarchy;
	res.Status  = wk_order.Status;
	res.Status_Time = wk_order.Status_Time;
	res.Equipment_Code = wk_order.Equipment_Code;

	res.Location_Code = wk_order.Location_Code;
	res.Reported_Failure_Class = wk_order.Reported_Failure_Class;
	res.Reported_Problem_Code = wk_order.Reported_Problem_Code;

	res.Failure_Class = wk_order.Failure_Class;
	res.Problem_Code = wk_order.Problem_Code;
	res.WO_Description = wk_order.WO_Description;

	res.Alarm_ID = wk_order.Alarm_ID;
	res.Remarks = wk_order.Remarks;
	res.Problem_Occurred_Time = wk_order.Problem_Occurred_Time;

	res.Contractor_ID = wk_order.Contractor_ID;
	res.Work_Order_Priority = wk_order.Work_Order_Priority;
	res.Fault_Onsite_Indicator = wk_order.Fault_Onsite_Indicator;
}

// Convert OPE status from CORBA to MFC
void CUMHandling::ConvertOpeStatus(itransport::OPE_Status ope_status, equip_status &res)
{
	res.eqt_id =  ope_status.equipID;
	res.status = ope_status.opeValue;
	res.last_change_date = ope_status.detectTime/1000;
	res.opeValue =  ope_status.opeValue;
}
*/

void CUMHandling::UMH_HistWorkOrder(long start_date, long end_date)
{
	const char *user_id = pApp->sUserID;
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	BOOL bResult(FALSE);

	itransport::UMH_ITPT_WO_List_var _val = new itransport::UMH_ITPT_WO_List;
	search_work_order_map.RemoveAll();

	try{
		bResult = pCorbaClient->UMH_HistWorkOrder(user_id, start_date, end_date,_val.out());

		if (bResult)
		{
//			work_order tmpType;

				for (::CORBA::ULong i=0; i<_val->length(); i++)
				{
//					ConvertWorkOrder(_val[i], tmpType);
					search_work_order_map[_val[i].Work_Order_ID] = _val[i];
				}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in UMH_HistWorkOrder.");
		return ;
	}
}

void CUMHandling::Get_FailureClass()
{
	const char *user_id = pApp->wKStnId;// replace with the wk station id
	itransport::UMH_FailureClass_Seq_var _val;
	BOOL bResult(FALSE);

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	failure_class_map.RemoveAll();
	try
	{
		bResult = pCorbaClient->UMH_Get_FailureClass(user_id, _val.out());
		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				CString key;
				CString fClass = _val[i].FailureClass;
				CString sID = _val[i].source_id;
				
				key.Format("%s-%s", fClass, sID);
				failure_class_map[key] = _val[i];
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CUMHandling"), _T("Get_FailureClass()"));
		return ;
	}
}

void CUMHandling::Get_ProblemCode()
{
	const char *user_id = pApp->wKStnId;// replace with the wk station id
	itransport::UMH_ProblemCode_Seq_var _val;
	BOOL bResult(FALSE);

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	problem_code_map.RemoveAll();
	try
	{
		bResult = pCorbaClient->UMH_Get_ProblemCode(user_id, _val.out());
		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				problem_code_map[i] = _val[i];
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CUMHandling"), _T("Get_ProblemCode()"));
		return ;
	}
}

void CUMHandling::Get_SignalInv()
{
	const char *user_id = pApp->wKStnId;// replace with the wk station id
	itransport::UMH_SignalInv_Seq_var _val;
	BOOL bResult(FALSE);

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	signalInv_map.RemoveAll();
	try
	{
		bResult = pCorbaClient->UMH_Get_SignalInv(user_id, _val.out());
		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				signalInv_map[_val[i].Traffic_Signal_ID] = _val[i];
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CUMHandling"), _T("Get_SignalInv()"));
		return ;
	}
}

void CUMHandling::Get_LaborCode()
{
	const char *user_id = pApp->wKStnId; // replace with the wk station id
	itransport::UMH_LaborCode_Seq_var _val;
	BOOL bResult(FALSE);

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	laborcode_map.RemoveAll();
	try
	{
		bResult = pCorbaClient->UMH_Get_LaborCode(user_id, _val.out());
		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				laborcode_map[_val[i].Labor_Code] = _val[i];
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CUMHandling"), _T("Get_LaborCode()"));
		return ;
	}
}

void CUMHandling::Get_Contractor()
{
	const char *user_id = pApp->wKStnId;// replace with the wk station id
	itransport::UMH_Contractor_Seq_var _val;
	BOOL bResult(FALSE);

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	contractor_map.RemoveAll();
	try
	{
		bResult = pCorbaClient->UMH_Get_Contractor(user_id, _val.out());
		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				contractor_map[_val[i].Contractor_ID] = _val[i];
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CUMHandling"), _T("Get_Contractor()"));
		return ;
	}
}

void CUMHandling::Get_WO_Status()
{
	const char *user_id = pApp->wKStnId;// replace with the wk station id
	itransport::UMH_WO_Status_Seq_var _val;
	BOOL bResult(FALSE);

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	wo_status_map.RemoveAll();
	try
	{
		bResult = pCorbaClient->UMH_Get_WO_Status(user_id, _val.out());
		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				wo_status_map[_val[i].Status_Code] = _val[i];
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CUMHandling"), _T("Get_WO_Status()"));
		return ;
	}
}

void CUMHandling::InitBuffer()
{
	log.Message(_T("CUMHandling::InitBuffer()"), _T("start."));

	Get_FailureClass();
	Get_ProblemCode();
	Get_SignalInv();
	Get_LaborCode();
	Get_Contractor();
	Get_WO_Status();
	Get_WO_Priority();
	Get_WO_Hierarchy();
	Get_GLIDE_Tech_Alarm_Desc();

	log.Message(_T("CUMHandling::InitBuffer()"), _T("end."));
}

void CUMHandling::Get_WO_Priority()
{
	const char *user_id = pApp->wKStnId;// replace with the wk station id
	itransport::UMH_WO_Priority_Seq_var _val;
	BOOL bResult(FALSE);

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	wo_priority_map.RemoveAll();
	try
	{
		bResult = pCorbaClient->UMH_WO_Priority(user_id, _val.out());
		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				wo_priority_map[_val[i].priority_code] = _val[i];
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CUMHandling"), _T("Get_WO_Priority()"));
		return ;
	}
}

void CUMHandling::Get_WO_Hierarchy()
{
	const char *user_id = pApp->wKStnId;// replace with the wk station id
	itransport::UMH_WO_Hierarchy_Seq_var _val;
	BOOL bResult(FALSE);

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	wo_hierarchy_map.RemoveAll();
	try
	{
		bResult = pCorbaClient->UMH_WO_Hierarchy(user_id, _val.out());
		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				wo_hierarchy_map[_val[i].hierarchy_id] = _val[i];
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CUMHandling"), _T("Get_WO_Status()"));
		return ;
	}
}

// handle the new work order,
// add to buffer, display the new item
void CUMHandling::NewUMHWorkOrder(itransport::UMH_ITPT_WO_var wk_order)
{
//	work_order tmpType;
//	ConvertWorkOrder(wk_order, tmpType);
	work_order_map[wk_order->Work_Order_ID] = wk_order;
	//Insert a record
	CString sMsg;

	try{
		if (pFrame->m_pWorkOrderView!= NULL)
			((CWorkOrderView *)(pFrame->m_pWorkOrderView->GetActiveView()))->InsertNewAlarm(wk_order);
	}

	catch  (...)
	{
		sMsg.Format("Alarm ID:\t%s\tWork Order ID:\t%s",wk_order->Alarm_ID, wk_order->Work_Order_ID);
		log.InsertExceptionError("NewUMHWorkOrder:  ", sMsg);
	}
}

void CUMHandling::UpdateWorkOrder(itransport::UMH_ITPT_WO_var wk_order)
{
	CString sMsg;
	itransport::UMH_ITPT_WO_var tempWO = new itransport::UMH_ITPT_WO;
	try
	{
		CString wk_no = wk_order->Work_Order_ID;

		BOOL bFound = work_order_map.Lookup(wk_no, tempWO);

		if (bFound == TRUE) //remove from the current buffer
		{
			work_order_map[wk_no] = wk_order;
		}

		if (pFrame->m_pWorkOrderView!= NULL)
		 ((CWorkOrderView *)(pFrame->m_pWorkOrderView->GetActiveView()))->UpdateWorkOrder(wk_order);
	}

	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tWork Order ID:\t%s",wk_order->Alarm_ID, wk_order->Work_Order_ID);
		log.InsertExceptionError("UpdateWorkOrder:  ", sMsg);
	}
}

// remove the current work order
void CUMHandling::RemoveWorkOrder(itransport::UMH_ITPT_WO_var wk_order)
{
	CString sMsg;
	itransport::UMH_ITPT_WO_var tempWO = new itransport::UMH_ITPT_WO;

	try
	{
		CString wk_no = wk_order->Work_Order_ID;

		BOOL bFound = work_order_map.Lookup(wk_no, tempWO);

		if (bFound == TRUE) //remove from the current buffer
		{
			work_order_map.RemoveKey(wk_no);
		}

		if (pFrame->m_pWorkOrderView!= NULL)
		 ((CWorkOrderView *)(pFrame->m_pWorkOrderView->GetActiveView()))->RemoveWorkOrder(wk_order);
	}

	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tWork Order ID:\t%s",wk_order->Alarm_ID, wk_order->Work_Order_ID);
		log.InsertExceptionError("RemoveWorkOrder:  ", sMsg);
	}
}

/////////////////////////////////////////////////////////////////////////
// 72 hour work order
//
// Update the 72 Hour Work Order View
// Bug fixed by Yang xiaobo
// 01/07/2006
////////////////////////////////////////////////////////////////////////
// add to buffer, display the new item
void CUMHandling::New72UMHWorkOrder(itransport::UMH_ITPT_WO_var wk_order)
{
//	work_order tmpType;
//	ConvertWorkOrder(wk_order, tmpType);
	hour72_work_order_map[wk_order->Work_Order_ID] = wk_order;
	//Insert a record
	CString sMsg;

	try{
        if (pFrame->m_p72HourWorkOrderView!= NULL)
			((C72HourWorkOrderView *)(pFrame->m_p72HourWorkOrderView->GetActiveView()))->InsertNewAlarm(wk_order);
	}

	catch  (...)
	{
		sMsg.Format("Alarm ID:\t%s\tWork Order ID:\t%s",wk_order->Alarm_ID, wk_order->Work_Order_ID);
		log.InsertExceptionError("New72UMHWorkOrder:  ", sMsg);
	}
}

void CUMHandling::Update72WorkOrder(itransport::UMH_ITPT_WO_var wk_order)
{
	CString sMsg;

	itransport::UMH_ITPT_WO_var tempWO = new itransport::UMH_ITPT_WO;

	try
	{
		CString wk_no = wk_order->Work_Order_ID;

		BOOL bFound = hour72_work_order_map.Lookup(wk_no, tempWO);

		if (bFound == TRUE) //remove from the current buffer
		{
			hour72_work_order_map[wk_no] = wk_order;
			if (pFrame->m_pWorkOrderView!= NULL)
				((C72HourWorkOrderView *)(pFrame->m_p72HourWorkOrderView->GetActiveView()))->UpdateWorkOrder(wk_order);
		}
	}

	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tWork Order ID:\t%s", wk_order->Alarm_ID, wk_order->Work_Order_ID);
		log.InsertExceptionError("Update72WorkOrder:  ", sMsg);
	}
}

// remove the 72 hour work order
void CUMHandling::Remove72WorkOrder(itransport::UMH_ITPT_WO_var wk_order)
{
	itransport::UMH_ITPT_WO_var tempWO = new itransport::UMH_ITPT_WO;
	CString sMsg;

	try
	{
		CString wk_no = wk_order->Work_Order_ID;

		BOOL bFound = hour72_work_order_map.Lookup(wk_no, tempWO);

		if (bFound == TRUE) //remove from the current buffer
		{
			hour72_work_order_map.RemoveKey(wk_no);
			if (pFrame->m_p72HourWorkOrderView!= NULL)
				((C72HourWorkOrderView *)(pFrame->m_p72HourWorkOrderView->GetActiveView()))->RemoveWorkOrder(wk_order);
		}
	}

	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tWork Order ID:\t%s",wk_order->Alarm_ID, wk_order->Work_Order_ID);
		log.InsertExceptionError("Remove72WorkOrder:  ", sMsg);
	}
}

void CUMHandling::Get_GLIDE_Tech_Alarm_Desc()
{
	const char *iw_id = pApp->wKStnId;
	itransport::GLIDE_Tech_Alarm_Desc_Seq_var _val;
	BOOL bResult(FALSE);

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	glide_tech_alarm_desc_map.RemoveAll();
	try
	{
		bResult = pCorbaClient->Get_GLIDE_Tech_Alarm_Desc(iw_id, _val.out());
		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				glide_tech_alarm_desc_map[_val[i].alarm_code] = _val[i];
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CUMHandling"), _T("Get_GLIDE_Tech_Alarm_Desc()"));
		return ;
	}
}

CString CUMHandling::GetProblemDesc(CString sCode, CString sFailureClass)
{
	CString m_sProbCodeDesc;
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	POSITION pos = pApp->pUMHandling->problem_code_map.GetStartPosition();
	CORBA::ULong nKey;

	CString sTemp, sTempFC;
	itransport::UMH_ProblemCode_var _val = new itransport::UMH_ProblemCode;

	while (pos != NULL)
	{
		pApp->pUMHandling->problem_code_map.GetNextAssoc(pos, nKey, _val);
		{
			sTemp = _val->Problem_Code;
			sTempFC = _val->FailureClass;
			if(( sCode.CompareNoCase(sTemp) == 0) &&
					(sFailureClass.CompareNoCase(sTempFC) == 0))
			{
				m_sProbCodeDesc = _val->desc;
				break;
			}
		}
	}

	return m_sProbCodeDesc;
}

void CUMHandling::ReloadWorkOrder()
{
	try
	{
		if (pFrame->m_pWorkOrderView!= NULL)
		{
			((CWorkOrderView*)((pFrame->m_pWorkOrderView)->GetActiveView()))
				->GetWorkOrder();
		}

		if (pFrame->m_p72HourWorkOrderView!= NULL)
		{
			((CWorkOrderView*)((pFrame->m_p72HourWorkOrderView)->GetActiveView()))
				->GetWorkOrder();
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CUMHandling::ReLoadWorkOrde()"), _T(""));
	}
}
