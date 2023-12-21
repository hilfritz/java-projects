// UMHandling.h: interface for the CUMHandling class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_UMHANDLING_H__6EA33A04_0CD3_4480_B51B_A1D03F75A830__INCLUDED_)
#define AFX_UMHANDLING_H__6EA33A04_0CD3_4480_B51B_A1D03F75A830__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "CorbaIwClient.h"
#include <AFXTEMPL.H>

class CIWApp;
class CUMHandling  
{
public:
	static CString GetProblemDesc(CString sCode,CString sFailureClass);
	void InitBuffer();
	void Get72HourWorkOrder();
	void GetCurWorkOrder();

	void GetCurOpeStatus();
	CUMHandling();
	virtual ~CUMHandling();
	

	void NewUMHWorkOrder(itransport::UMH_ITPT_WO_var wk_order);
	void UpdateWorkOrder(itransport::UMH_ITPT_WO_var wk_order);
	void RemoveWorkOrder(itransport::UMH_ITPT_WO_var wk_order);
	
	void New72UMHWorkOrder(itransport::UMH_ITPT_WO_var wk_order);
	void Update72WorkOrder(itransport::UMH_ITPT_WO_var wk_order);
	void Remove72WorkOrder(itransport::UMH_ITPT_WO_var wk_order);
	
	void NewUMHOpeStatus(itransport::OPE_Status_var ope_status);


	void UMH_HistWorkOrder(long start_date, long end_date);
	void UMH_SendOPEAlarm(const char *user_id,itransport::ITPT_UMH_ITSAlarmOpen_var _val);

	CMap<long, long, itransport::GLIDE_Tech_Alarm_Desc, itransport::GLIDE_Tech_Alarm_Desc &> glide_tech_alarm_desc_map;
	CMap<CString, LPCSTR, itransport::OPE_Status,itransport::OPE_Status& > ope_status_map;
	CMap<CString, LPCSTR, itransport::UMH_ITPT_WO, itransport::UMH_ITPT_WO &> work_order_map; //current work order map
	CMap<CString, LPCSTR, itransport::UMH_ITPT_WO, itransport::UMH_ITPT_WO & > hour72_work_order_map; // 72 hour work order map
	CMap<CString, LPCSTR, itransport::UMH_ITPT_WO, itransport::UMH_ITPT_WO & > search_work_order_map; // historical work order map

	CMap<CString, LPCSTR, itransport::UMH_FailureClass, itransport::UMH_FailureClass &>  failure_class_map;
	CMap<CORBA::ULong, CORBA::ULong, itransport::UMH_ProblemCode, itransport::UMH_ProblemCode &>  problem_code_map;
	CMap<CString, LPCSTR, itransport::UMH_SignalInv, itransport::UMH_SignalInv &>  signalInv_map;
	CMap<CString, LPCSTR, itransport::UMH_LaborCode, itransport::UMH_LaborCode &>  laborcode_map;
	CMap<CString, LPCSTR, itransport::UMH_Contractor, itransport::UMH_Contractor &>  contractor_map;
	CMap<CString, LPCSTR, itransport::UMH_WO_Status, itransport::UMH_WO_Status &>  wo_status_map;
	CMap<long, long,itransport::UMH_WO_Priority, itransport::UMH_WO_Priority &>wo_priority_map;
	CMap<long, long,itransport::UMH_WO_Hierarchy, itransport::UMH_WO_Hierarchy &> wo_hierarchy_map;
	
	void ReloadWorkOrder();
private:
	CIWApp *pApp;
	CMainFrame *pFrame;
	void Get_GLIDE_Tech_Alarm_Desc();
	void Get_WO_Hierarchy();
	void Get_WO_Priority();
	void Get_WO_Status();
	void Get_Contractor();
	void Get_LaborCode();
	void Get_SignalInv();
	void Get_ProblemCode();
	void Get_FailureClass();
	
	static UINT Load72HourWorkOrderThread(LPVOID pParam);
	static UINT LoadWorkOrderThread(LPVOID pParam);
	static UINT LoadOPEStatusThread(LPVOID pParam);

	CIWErrorLog log;
	CWinThread *pOPEStatusThread;
	CWinThread *pWorkOrderThread;
	CWinThread *p72HourThread;
};

#endif // !defined(AFX_UMHANDLING_H__6EA33A04_0CD3_4480_B51B_A1D03F75A830__INCLUDED_)
