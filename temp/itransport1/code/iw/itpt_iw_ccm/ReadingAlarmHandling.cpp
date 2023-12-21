// ReadingAlarmHandling.cpp: implementation of the CReadingAlarmHandling class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TechAlarmData.h"
#include "ReadingAlarmHandling.h"
#include "ReadingView.h"
#include "Mainfrm.h"
#include "SvrConnectedSock.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CReadingAlarmHandling::CReadingAlarmHandling()
{
	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame*)(pApp->m_pMainWnd);

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
}

CReadingAlarmHandling::~CReadingAlarmHandling()
{
	sReadingAlarmFireBuffer.RemoveAll();
	sReadingAlarmPMCSBuffer.RemoveAll();

	sHisReadingAlarmPMCSBuffer.RemoveAll();
	sHisReadingAlarmFireBuffer.RemoveAll();
}

long CReadingAlarmHandling::NewTechnicalAlarm(itransport::Reading_Alarm_Fire _alarm)
{
	CString str,sAlarmCode;
		// Trigger Beacon
	CString alarmID = _alarm.alarm_id;
	//log.Message("CReadingAlarmHandling::Reading_Alarm_Fire", alarmCode);
	
	StoreToBuffer(_alarm);
	str = _alarm.equipmentId;
	sAlarmCode = _alarm.alarmCode;
	log.Message("CReadingAlarmHandling::Reading_Alarm_Fire_New", "Alarm ID = " + alarmID +"; Alarm Code = " + sAlarmCode);
	if (sAlarmCode.Left(2).CompareNoCase("ds") != 0)
		RefreshGISEqt(str);


	pFrame->SetFire(true);
	pFrame->SetFireMsg(true, "CTE");

	return 1;
}

long CReadingAlarmHandling::NewTechnicalAlarm(itransport::Reading_Alarm_PMCS _alarm)
{
	CString alarmCode = _alarm.alarmCode;
	CString alarmID = _alarm.alarm_id;
	//log.Message("CReadingAlarmHandling::NewReadingAlarm_PMCS", alarmCode);
	log.Message("CReadingAlarmHandling::NewReadingAlarm_PMCS", "Alarm ID = " + alarmID +"; Alarm Code = " + alarmCode);
	
	Reading_Alarm_PMCS stReadingAlarmPMCS;
	
	stReadingAlarmPMCS.ackTime = _alarm.ackTime/1000;
	stReadingAlarmPMCS.detectDate = _alarm.detectDate/1000;
	stReadingAlarmPMCS.clearTime = _alarm.clearTime/1000;
	stReadingAlarmPMCS.alarm_id = _alarm.alarm_id;
	stReadingAlarmPMCS.alarmCode = _alarm.alarmCode;
	stReadingAlarmPMCS.userId = _alarm.userId;
	stReadingAlarmPMCS.status = _alarm.status;
	stReadingAlarmPMCS.equipmentId = _alarm.equipmentId;
	stReadingAlarmPMCS.alarm_description = _alarm.alarm_description;
	stReadingAlarmPMCS.zoneId = _alarm.zoneId;
	
	stReadingAlarmPMCS.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmPMCS.report_time = _alarm.report_time;
	stReadingAlarmPMCS.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmPMCS.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmPMCS.remarks = _alarm.remarks;
	stReadingAlarmPMCS.reported_by = _alarm.reported_by;
	
	stReadingAlarmPMCS.caller_name = _alarm.caller_name;
	stReadingAlarmPMCS.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmPMCS.caller_time = _alarm.caller_time/1000;
	stReadingAlarmPMCS.cso_name = _alarm.cso_name;
	
	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmPMCS.sDup     =  _T("D");
	else
		stReadingAlarmPMCS.sDup     =  _T("");
	
	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmPMCS.caller_origin = _alarm.caller_Origin;

	CString str, sAlarmCode;
	StoreToBuffer(_alarm);
	str = _alarm.equipmentId;
	sAlarmCode = _alarm.alarmCode;

	if (sAlarmCode.Left(2).CompareNoCase("ds") != 0)
		RefreshGISEqt(str);

	// Trigger Beacon
	CIWErrorLog Log;
	CString msg;
	msg.Format("EquptId=%s, AlarmCode=%s", str, sAlarmCode);
	Log.Trace("CReadingAlarmHandling::NewTechnicalAlarm", msg);
	if(isFloodAlarm(str, sAlarmCode)){
		pFrame->SetFlood(true);
	}

	if (pFrame->m_pReadingView !=NULL)
	{
// 		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
// 			->SetEMASEqtFlag();
// 		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
// 			->DisplayFilterResult();

		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
			->InsertRecord(stReadingAlarmPMCS);
	}

	return 1;
}

long CReadingAlarmHandling::CloseAlarm(itransport::Reading_Alarm_PMCS _alarm)
{
	try{
		if (pFrame->m_pReadingView ==NULL) return -1;

		int nBufSize = sReadingAlarmPMCSBuffer.GetSize();
		for (int i=0; i<nBufSize; i++)
		{
			if (sReadingAlarmPMCSBuffer[i].alarm_id == _alarm.alarm_id)
			{
				sReadingAlarmPMCSBuffer[i].clearTime = _alarm.clearTime/1000;
				sReadingAlarmPMCSBuffer[i].status   = _alarm.status;
				break;
			}
		}

		// Deactivate beacon if no more alarm for flood
		bool bFlood(false);
		for (int j=0; j<nBufSize; j++)
		{
			CString alarmId = sReadingAlarmPMCSBuffer[j].alarm_id;
			CString status = sReadingAlarmPMCSBuffer[j].status;
			CIWErrorLog Log;
			CString msg;
			msg.Format("AlarmId=%s, Status=%s", alarmId, status);
			Log.Trace("CReadingAlarmHandling::CloseAlarm", msg);
			if (isFloodAlarm(alarmId) && status.CompareNoCase("OPEN") ==0) // there is any un-ack alarm
			{
				bFlood = true;
				break;
			}
		}
		
		pFrame->SetFlood(bFlood);

		if (pFrame->m_pReadingView == NULL)
			return -1;

		CReadingView* view =
			(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

		view->StatusToClose( _alarm.alarm_id, _alarm.clearTime/1000, _alarm.status);

		CString str,sAlarmCode;
		str =  _alarm.equipmentId;
		sAlarmCode = _alarm.alarmCode;

		if (sAlarmCode.Left(2).CompareNoCase("ds") != 0)
			RefreshGISEqt(str);

		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearTime/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CReadingAlarmHandling::CloseAlarm"), sMsg);
	}

	return -1;
}

long CReadingAlarmHandling::CloseAlarm(itransport::Reading_Alarm_Fire _alarm)
{
	log.Message("CReadingAlarmHandling::Reading_CloseAlarm_Fire", "Alarm ID = " + _alarm.alarm_id +"; Alarm Code = " + _alarm.alarmCode);
	try
	{
	/*ver 6.31*/
	//if (pFrame->m_pReadingView ==NULL)
	//		return -1;
	///////////////////////////////////////////

		BOOL bFireAlarm = FALSE;	//*YL*
		CString sStatus = "";		//*YL*

		int nBufSize = sReadingAlarmFireBuffer.GetSize();
		for (int i=0; i<nBufSize; i++)
		{
			if (sReadingAlarmFireBuffer[i].alarm_id == _alarm.alarm_id)
			{
				sReadingAlarmFireBuffer[i].clearTime = _alarm.clearTime/1000;
				sReadingAlarmFireBuffer[i].status = _alarm.status;
				//break;									//*YL*
			}

			sStatus = sReadingAlarmFireBuffer[i].status;	//*YL*
			if (sStatus.CompareNoCase("CLOSED") != 0) {		//*YL*
				bFireAlarm = TRUE;							//*YL*
			}												//*YL*
		}
		
		/*ver 6.31*/
		pFrame->SetFire(SearchOpenFireAlarmBuffer());
		pFrame->SetFireMsg(false, "CTE");
		////////////////////////////////////////////////////////////////

		if (pFrame->m_pReadingView == NULL)
			return -1;

		CReadingView* view =
			(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

		CString str, sAlarmCode;
		str =  _alarm.equipmentId;
		sAlarmCode = _alarm.alarmCode;

		if (sAlarmCode.Left(2).CompareNoCase("ds") != 0)
			RefreshGISEqt(str);

		view->StatusToClose( _alarm.alarm_id, _alarm.clearTime/1000, _alarm.status);

		/*ver 6.31*/
		//pFrame->SetFire(view->SearchOpenFireAlarmBuffer());
		//pFrame->SetFireMsg(false, "CTE");
		/////////////////////////////////////////

		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearTime/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CReadingAlarmHandling::CloseAlarm"), sMsg);
	}

	return -1;
}

long CReadingAlarmHandling::ReceiveReadingAlarmFireAck(const char* _alarm_id, long ack_date,const char * status)
{

	if (pFrame->m_pReadingView ==NULL) return -1;

	int nArrayCount = sReadingAlarmFireBuffer.GetSize();

	for (int i=0; i<nArrayCount; i++)
	{
		if (sReadingAlarmFireBuffer[i].alarm_id == _alarm_id)
		{
			log.Message("ReceiveReadingAlarmFireAck"," Alarm ID = " + sReadingAlarmFireBuffer[i].alarm_id);
			sReadingAlarmFireBuffer[i].ackTime = ack_date;
			sReadingAlarmFireBuffer[i].status = status;
			break;
		}
	}

	if (pFrame->m_pReadingView == NULL)
			return -1;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());
	
	view->StatusToAck( _alarm_id, ack_date, status);

	/*
	#ifdef _CCMST
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());
		pFrame->SetFire(false, "CTE");
	#else
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());
	#endif
	*/
	//2007-09-13 by H.B. ver 6.28///////////////////////
	pFrame->SetFire(view->SearchOpenFireAlarmBuffer());
	pFrame->SetFireMsg(false, "CTE");
	///////////////////////////////////

	return 1;
}

long CReadingAlarmHandling::ReceiveReadingAlarmPMCSAck(const char* _alarm_id, long ack_date,const char * status)
{
	if (pFrame->m_pReadingView ==NULL)
		return -1;

	int nArrayCount = sReadingAlarmPMCSBuffer.GetSize();

	for (int i=0; i<nArrayCount; i++)
	{
		if (sReadingAlarmPMCSBuffer[i].alarm_id == _alarm_id)
		{
			sReadingAlarmPMCSBuffer[i].ackTime = ack_date;
			sReadingAlarmPMCSBuffer[i].status = status;
			break;
		}
	}
	
	// Deactivate beacon if no more alarm for flood
	bool bFlood(false);
	for (int j=0; j<nArrayCount; j++)
	{
		CString alarmId = sReadingAlarmPMCSBuffer[j].alarm_id;
		CString status = sReadingAlarmPMCSBuffer[j].status;
		CIWErrorLog Log;
		CString msg;
		msg.Format("AlarmId=%s, Status=%s", alarmId, status);
		Log.Trace("CReadingAlarmHandling::ReceiveReadingAlarmPMCSAck", msg);
		if (isFloodAlarm(alarmId) && status.CompareNoCase("OPEN") ==0) // there is any un-ack alarm
		{
			bFlood = true;
			break;
		}
	}
	
	pFrame->SetFlood(bFlood);

	if (pFrame->m_pReadingView == NULL)
		return -1;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

	view->StatusToAck( _alarm_id, ack_date, status);
//	pFrame->SetAlarm(view->SearchOpenPMCSAlarmBuffer());

	return 1;
}

long CReadingAlarmHandling::ReceiveReadingAlarmPMCSWithoutAck(const char* _alarm_id, long clear_date,const char * status)
{
	if (pFrame->m_pReadingView ==NULL)
		return -1;

	int nArrayCount = sReadingAlarmPMCSBuffer.GetSize();

	for (int i=0; i<nArrayCount; i++)
	{
		if (sReadingAlarmPMCSBuffer[i].alarm_id == _alarm_id)
		{
			sReadingAlarmPMCSBuffer[i].clearTime = clear_date;
			sReadingAlarmPMCSBuffer[i].status = status;
			break;
		}
	}

	if (pFrame->m_pReadingView == NULL)
		return -1;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

	view->StatusToWithoutAck( _alarm_id, clear_date, status);

	return 1;
}

long CReadingAlarmHandling::ReceiveReadingAlarmFireWithoutAck(const char* _alarm_id, long clear_date,const char * status)
{
	if (pFrame->m_pReadingView ==NULL)
		return -1;

	int nArrayCount = sReadingAlarmFireBuffer.GetSize();

	for (int i=0; i<nArrayCount; i++)
	{
		if (sReadingAlarmFireBuffer[i].alarm_id == _alarm_id)
		{
			sReadingAlarmFireBuffer[i].clearTime = clear_date;
			sReadingAlarmFireBuffer[i].status = status;
			break;
		}
	}

	if (pFrame->m_pReadingView == NULL)
		return -1;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

	view->StatusToWithoutAck( _alarm_id, clear_date, status);
	return 1;
}

long CReadingAlarmHandling::ReplaceReadingAlarmFire(itransport::Reading_Alarm_Fire _alarm)
{
	Reading_Alarm_Fire stReadingAlarmFire;

	stReadingAlarmFire.ackTime = _alarm.ackTime/1000;
	stReadingAlarmFire.detectDate = _alarm.detectDate/1000;
	stReadingAlarmFire.clearTime = _alarm.clearTime/1000;
	stReadingAlarmFire.alarm_id = _alarm.alarm_id;
	stReadingAlarmFire.alarmCode = _alarm.alarmCode;
	stReadingAlarmFire.userId = _alarm.userId;
	stReadingAlarmFire.status = _alarm.status;
	stReadingAlarmFire.equipmentId = _alarm.equipmentId;
	stReadingAlarmFire.alarm_description = _alarm.alarm_description;
    stReadingAlarmFire.zoneId = _alarm.zoneId;

	stReadingAlarmFire.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmFire.report_time = _alarm.report_time;
	stReadingAlarmFire.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmFire.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmFire.remarks = _alarm.remarks;
	stReadingAlarmFire.reported_by = _alarm.reported_by;

	stReadingAlarmFire.caller_name = _alarm.caller_name;
	stReadingAlarmFire.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmFire.caller_time = _alarm.caller_time/1000;
	stReadingAlarmFire.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stReadingAlarmFire.zoneId >= 157) && (stReadingAlarmFire.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stReadingAlarmFire.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmFire.sDup     =  _T("D");
	else
	    stReadingAlarmFire.sDup     =  _T("");

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmFire.caller_origin = _alarm.caller_Origin;

	int nSize = sReadingAlarmFireBuffer.GetSize();

	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (sReadingAlarmFireBuffer[i].alarm_id == stReadingAlarmFire.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	if (nSel >= 0)
	{
		sReadingAlarmFireBuffer.SetAt(nSel,stReadingAlarmFire);

		if (pFrame->m_pReadingView !=NULL)
		{
			((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
				->InsertRecord(stReadingAlarmFire);
		}
	}

	CString str,sAlarmCode;
	str = _alarm.equipmentId;
	sAlarmCode = _alarm.alarmCode;

	if (sAlarmCode.Left(2).CompareNoCase("ds") != 0)
	{
		RefreshGISEqt(str);
	}

	return 1;
}

long CReadingAlarmHandling::ReplaceReadingAlarmPMCS(itransport::Reading_Alarm_PMCS _alarm)
{
	Reading_Alarm_PMCS stReadingAlarmPMCS;

	stReadingAlarmPMCS.ackTime = _alarm.ackTime/1000;
	stReadingAlarmPMCS.detectDate = _alarm.detectDate/1000;
	stReadingAlarmPMCS.clearTime = _alarm.clearTime/1000;
	stReadingAlarmPMCS.alarm_id = _alarm.alarm_id;
	stReadingAlarmPMCS.alarmCode = _alarm.alarmCode;
	stReadingAlarmPMCS.userId = _alarm.userId;
	stReadingAlarmPMCS.status = _alarm.status;
	stReadingAlarmPMCS.equipmentId = _alarm.equipmentId;
	stReadingAlarmPMCS.alarm_description = _alarm.alarm_description;
	stReadingAlarmPMCS.zoneId = _alarm.zoneId;

	stReadingAlarmPMCS.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmPMCS.report_time = _alarm.report_time;
	stReadingAlarmPMCS.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmPMCS.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmPMCS.remarks = _alarm.remarks;
	stReadingAlarmPMCS.reported_by = _alarm.reported_by;

	stReadingAlarmPMCS.caller_name = _alarm.caller_name;
	stReadingAlarmPMCS.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmPMCS.caller_time = _alarm.caller_time/1000;
	stReadingAlarmPMCS.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stReadingAlarmPMCS.zoneId >= 157) && (stReadingAlarmPMCS.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stReadingAlarmPMCS.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmPMCS.sDup     =  _T("D");
	else
	    stReadingAlarmPMCS.sDup     =  _T("");

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmPMCS.caller_origin = _alarm.caller_Origin;

	int nSize = sReadingAlarmPMCSBuffer.GetSize();

	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (sReadingAlarmPMCSBuffer[i].alarm_id == stReadingAlarmPMCS.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	if (nSel >= 0)
	{
//		sReadingAlarmPMCSBuffer.RemoveAt(nSel);
//		sReadingAlarmPMCSBuffer.SetAtGrow(nSel,stReadingAlarmPMCS);
		sReadingAlarmPMCSBuffer.SetAt(nSel,stReadingAlarmPMCS);

		if (pFrame->m_pReadingView !=NULL)
		{
// 		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
// 			->SetEMASEqtFlag();
// 		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
// 			->DisplayFilterResult();
		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
		->InsertRecord(stReadingAlarmPMCS);
		}
	}

	CString str,sAlarmCode;
	str = _alarm.equipmentId;
	sAlarmCode = _alarm.alarmCode;

	if (sAlarmCode.Left(2).CompareNoCase("ds") != 0)
	{
		RefreshGISEqt(str);
	}

	return 1;
}

///////////////////////////////////////////////////////////////////
/* This is testing for visual source safe, Yinghe modified*/

void CReadingAlarmHandling::StoreToBuffer(itransport::Reading_Alarm_PMCS _alarm)
{
	Reading_Alarm_PMCS stReadingAlarmPMCS;

	stReadingAlarmPMCS.ackTime = _alarm.ackTime/1000;
	stReadingAlarmPMCS.detectDate = _alarm.detectDate/1000;
	stReadingAlarmPMCS.clearTime = _alarm.clearTime/1000;
	stReadingAlarmPMCS.alarm_id = _alarm.alarm_id;
	stReadingAlarmPMCS.alarmCode = _alarm.alarmCode;
	stReadingAlarmPMCS.userId = _alarm.userId;
	stReadingAlarmPMCS.status = _alarm.status;
	stReadingAlarmPMCS.equipmentId = _alarm.equipmentId;
	stReadingAlarmPMCS.freeText = _alarm.freeText;
	stReadingAlarmPMCS.alarm_description = _alarm.alarm_description;
    stReadingAlarmPMCS.zoneId = _alarm.zoneId;

	stReadingAlarmPMCS.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmPMCS.report_time = _alarm.report_time;
	stReadingAlarmPMCS.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmPMCS.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmPMCS.remarks = _alarm.remarks;
	stReadingAlarmPMCS.reported_by = _alarm.reported_by;

	stReadingAlarmPMCS.caller_name = _alarm.caller_name;
	stReadingAlarmPMCS.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmPMCS.caller_time = _alarm.caller_time/1000;
	stReadingAlarmPMCS.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stReadingAlarmPMCS.zoneId >= 157) && (stReadingAlarmPMCS.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stReadingAlarmPMCS.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmPMCS.sDup     =  _T("D");
	else
	    stReadingAlarmPMCS.sDup     =  _T("");

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmPMCS.caller_origin = _alarm.caller_Origin;

	sReadingAlarmPMCSBuffer.Add(stReadingAlarmPMCS);
}

void CReadingAlarmHandling::StoreToBuffer(itransport::Reading_Alarm_Fire _alarm)
{
	Reading_Alarm_Fire stReadingAlarmFire;

	stReadingAlarmFire.ackTime = _alarm.ackTime/1000;
	stReadingAlarmFire.detectDate = _alarm.detectDate/1000;
	stReadingAlarmFire.clearTime = _alarm.clearTime/1000;
	stReadingAlarmFire.alarm_id = _alarm.alarm_id;
	stReadingAlarmFire.alarmCode = _alarm.alarmCode;
	stReadingAlarmFire.userId = _alarm.userId;
	stReadingAlarmFire.status = _alarm.status;
	stReadingAlarmFire.equipmentId = _alarm.equipmentId;
	stReadingAlarmFire.freeText = _alarm.freeText;
	stReadingAlarmFire.alarm_description = _alarm.alarm_description;
	stReadingAlarmFire.zoneId = _alarm.zoneId;

	stReadingAlarmFire.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmFire.report_time = _alarm.report_time;
	stReadingAlarmFire.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmFire.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmFire.remarks = _alarm.remarks;
	stReadingAlarmFire.reported_by = _alarm.reported_by;

	stReadingAlarmFire.caller_name = _alarm.caller_name;
	stReadingAlarmFire.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmFire.caller_time = _alarm.caller_time/1000;
	stReadingAlarmFire.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stReadingAlarmFire.zoneId >= 157) && (stReadingAlarmFire.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stReadingAlarmFire.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmFire.sDup     =  _T("D");
	else
	    stReadingAlarmFire.sDup     =  _T("");

/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmFire.caller_origin = _alarm.caller_Origin;

	sReadingAlarmFireBuffer.Add(stReadingAlarmFire);

	if (pFrame->m_pReadingView !=NULL)
	{
		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
			->InsertRecord(stReadingAlarmFire);
	}
}

void CReadingAlarmHandling::RefreshGISEqt(CString sEqtID)
{
	sEqtID.TrimRight();

	try {
	if (sEqtID.GetLength() == 0) // No Eqt ID
	{
		return;
	}

	GisProtocol::SendGisEqtRefresh stSendGisRefresh;
	stSendGisRefresh.sEqtID = sEqtID;
	if ( pFrame->m_pConnectedSock != NULL)
		pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisRefresh,"");
   	}

	catch(...)/// yxb 08/08/2005   to avoid applcation crash
	{
		log.InsertExceptionError(_T(" CReadingAlarmHandling::RefreshGISEqt\t"), sEqtID);
	}
}

void CReadingAlarmHandling::RefreshGISEqt_ST(CString sEqtID)
{
	sEqtID.TrimRight();

	try {
	if (sEqtID.GetLength() == 0) // No Eqt ID
	{
		return;
	}

	GisProtocol::SendGisEqtRefresh stSendGisRefresh;
	stSendGisRefresh.sEqtID = sEqtID;
	if ( pFrame->m_pConnectedSock != NULL)
		pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisRefresh,"FCT_Channel");
		pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisRefresh,"WVT_Channel");
		pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisRefresh,"SGT_Channel"); //Zhenbiao added for SGT version		
   	}

	catch(...)/// yxb 08/08/2005   to avoid applcation crash
	{
		log.InsertExceptionError(_T(" CReadingAlarmHandling::RefreshGISEqt_ST\t"), sEqtID);
	}
}

//-----------------------Acknowledge Reading Alarm ------------------------
long CReadingAlarmHandling::SendAckReadingAlarm(const char *alarmID)
{
	char *pUserID; //= new char[100];  yxb 20/08/2005 memory leak
	if (pFrame->m_pReadingView ==NULL) return -1;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

	itransport::Reading_Alarm_Seq_var Alarm_List;

	BOOL bResult(FALSE);

	pUserID = strdup((LPCSTR)pFrame->m_Globe.sCurrentUserID);

	bResult = pCorbaClient->Reading_Alarm_Ack(pUserID, alarmID);
	if (bResult == FALSE)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Failed to send the ACK Tech Alarm to Server, Please try to refresh Alarm List.";
		Dlg.nType = 1;
		Dlg.DoModal();

		free(pUserID);
		return -1;
	}

    free(pUserID);
	return 1;
}

long CReadingAlarmHandling::ClearReadingAlarm(const char *alarmID)
{
	char *pUserID;

	if (pFrame->m_pReadingView ==NULL) return -1;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

	itransport::Reading_Alarm_Seq_var Alarm_List;

	BOOL bResult(FALSE);

	pUserID = strdup((LPCSTR)pFrame->m_Globe.sCurrentUserID);

	bResult = pCorbaClient->ClearReadingAlarm(pUserID, alarmID);
	if (bResult == FALSE)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Failed to send the Clear Tech Alarm to Server, Please try to refresh Alarm List.";
		Dlg.nType = 1;
		Dlg.DoModal();
		free(pUserID);
		return 1;
	}

    free(pUserID);

	return -1;
}

//////////////////////////////////////////////////////////////////////////
//				Get Current Reading Alarm								//
//////////////////////////////////////////////////////////////////////////

long CReadingAlarmHandling::GetCurrentReadingAlarm()
{
	if (pFrame->m_pReadingView ==NULL)
		return -1;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

	itransport::Reading_Alarm_Seq_var Alarm_List;

	sReadingAlarmFireBuffer.RemoveAll();
	sReadingAlarmPMCSBuffer.RemoveAll();

	sReadingAlarmSTBuffer.RemoveAll();

	BOOL bResult(FALSE);
	long tm_in_sec;
	long nCount(0);
	itransport::Reading_Alarm_Fire _Fireval;
	itransport::Reading_Alarm_PMCS _PMCSval;
	itransport::Reading_Alarm_ST   _STval;

	bResult = pCorbaClient->GetCurrentReadingAlarm(Alarm_List.out());

	nCount = Alarm_List->length();
	if (bResult)
	{
		for (::CORBA::ULong i = 0; i < nCount; i++)
		{
			int alarm_type = Alarm_List[i].class_id;
			switch(alarm_type)
			{
			// TTD Threshold
			case 0:
				break;
			// Fire
			case 1:
				itransport::_extract_from_any(Alarm_List[i].reading_alarm_value, _Fireval);
				StoreToBuffer(_Fireval);
				break;

			// PMCS Alarm
			case 2:
				itransport::_extract_from_any(Alarm_List[i].reading_alarm_value, _PMCSval);
				StoreToBuffer(_PMCSval);
				break;

			 // Fire Call in
			case 3:
				itransport::_extract_from_any(Alarm_List[i].reading_alarm_value, _Fireval);
				StoreToBuffer(_Fireval);
				break;

			// PMCS Alarm Call in
			case 4:
				itransport::_extract_from_any(Alarm_List[i].reading_alarm_value, _PMCSval);
				StoreToBuffer(_PMCSval);
                	break;

           	// ST Alarm
			case 5:
				itransport::_extract_from_any(Alarm_List[i].reading_alarm_value, _STval);
				StoreToBuffer(_STval);
				break;

           // ST Alarm Call in
			case 6:
				itransport::_extract_from_any(Alarm_List[i].reading_alarm_value, _STval);
				StoreToBuffer(_STval);
                	break;
			}
		}
	}

	if (pFrame->m_pReadingView !=NULL)
	{
		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
			->SetEMASEqtFlag();
		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
			->DisplayFilterResult();

		//	((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
		//		->InsertRecord(stReadingAlarmPMCS);
	}

	return nCount;
}

//////////////////////////////////////////////////////////////////////////
//				Get Historical Reading Alarm							//
//////////////////////////////////////////////////////////////////////////
long CReadingAlarmHandling::GetHistReadingAlarm(long StartTime, long EndTime)
{
	itransport::Reading_Alarm_Seq_var Alarm_List;

	BOOL bResult(FALSE);
	long tm_in_sec;
	itransport::Reading_Alarm_Fire _Fireval;
	itransport::Reading_Alarm_PMCS _PMCSval;

	itransport::Reading_Alarm_ST   _STval;

	CORBA::LongLong start_time, end_time;

	start_time = StartTime;
	start_time = start_time *1000;

	end_time = EndTime;
	end_time = end_time *1000;
	sHisReadingAlarmPMCSBuffer.RemoveAll();
	sHisReadingAlarmFireBuffer.RemoveAll();

	sHisReadingAlarmSTBuffer.RemoveAll();

	bResult = pCorbaClient->GetHistReadingAlarm(start_time, end_time, Alarm_List.out());

	if (bResult)
	{
		for (::CORBA::ULong i = 0; i < Alarm_List->length(); i++)
		{
			int alarm_type = Alarm_List[i].class_id;
			switch(alarm_type)
			{
			// TTD Threshold
			case 0:
				break;

					// Fire
			case 1:
			case 3:
				itransport::_extract_from_any(Alarm_List[i].reading_alarm_value, _Fireval);
				StoreToHisBuffer(_Fireval);
				break;

			// PMCS Alarm
			case 2:
            case 4:
				itransport::_extract_from_any(Alarm_List[i].reading_alarm_value, _PMCSval);
				StoreToHisBuffer(_PMCSval);

				break;

           // ST Alarm
			case 5:
				itransport::_extract_from_any(Alarm_List[i].reading_alarm_value, _STval);
				StoreToHisBuffer(_STval);
				break;

           // ST Alarm Call in
			case 6:
				itransport::_extract_from_any(Alarm_List[i].reading_alarm_value, _STval);
				StoreToHisBuffer(_STval);
                	break;
			}
		}
	}

	return 1;
}

long CReadingAlarmHandling::DeleteClosedReadingAlarms()
{
 try{
	if (pFrame->m_pReadingView == NULL) return -1;

	((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
			->DeleteClosedReadingAlarms();
 }
 catch(...)
	{
		log.InsertExceptionError(_T("CReadingAlarmHandling::DeleteClosedReadingAlarms()"), _T("Exception occur"));
	}

	return 1;
}

void CReadingAlarmHandling::StoreToHisBuffer(itransport::Reading_Alarm_PMCS _alarm)
{
    Reading_Alarm_PMCS stReadingAlarmPMCS;

	stReadingAlarmPMCS.ackTime = _alarm.ackTime/1000;
	stReadingAlarmPMCS.detectDate = _alarm.detectDate/1000;
	stReadingAlarmPMCS.clearTime = _alarm.clearTime/1000;
	stReadingAlarmPMCS.alarm_id = _alarm.alarm_id;
	stReadingAlarmPMCS.alarmCode = _alarm.alarmCode;
	stReadingAlarmPMCS.userId = _alarm.userId;
	stReadingAlarmPMCS.status = _alarm.status;
	stReadingAlarmPMCS.equipmentId = _alarm.equipmentId;
	stReadingAlarmPMCS.freeText = _alarm.freeText;
	stReadingAlarmPMCS.alarm_description = _alarm.alarm_description;
    stReadingAlarmPMCS.zoneId = _alarm.zoneId;

	stReadingAlarmPMCS.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmPMCS.report_time = _alarm.report_time;
	stReadingAlarmPMCS.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmPMCS.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmPMCS.remarks = _alarm.remarks;
	stReadingAlarmPMCS.reported_by = _alarm.reported_by;

	stReadingAlarmPMCS.caller_name = _alarm.caller_name;
	stReadingAlarmPMCS.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmPMCS.caller_time = _alarm.caller_time/1000;
	stReadingAlarmPMCS.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stReadingAlarmPMCS.zoneId >= 157) && (stReadingAlarmPMCS.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stReadingAlarmPMCS.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmPMCS.sDup     =  _T("D");
	else
	    stReadingAlarmPMCS.sDup     =  _T("");

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmPMCS.caller_origin = _alarm.caller_Origin;

	sHisReadingAlarmPMCSBuffer.Add(stReadingAlarmPMCS);
}

void CReadingAlarmHandling::StoreToHisBuffer(itransport::Reading_Alarm_Fire _alarm)
{
	Reading_Alarm_Fire stReadingAlarmFire;

	stReadingAlarmFire.ackTime = _alarm.ackTime/1000;
	stReadingAlarmFire.detectDate = _alarm.detectDate/1000;
	stReadingAlarmFire.clearTime = _alarm.clearTime/1000;
	stReadingAlarmFire.alarm_id = _alarm.alarm_id;
	stReadingAlarmFire.alarmCode = _alarm.alarmCode;
	stReadingAlarmFire.userId = _alarm.userId;
	stReadingAlarmFire.status = _alarm.status;
	stReadingAlarmFire.equipmentId = _alarm.equipmentId;
	stReadingAlarmFire.freeText = _alarm.freeText;
	stReadingAlarmFire.alarm_description = _alarm.alarm_description;
    stReadingAlarmFire.zoneId = _alarm.zoneId;

	stReadingAlarmFire.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmFire.report_time = _alarm.report_time;
	stReadingAlarmFire.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmFire.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmFire.remarks = _alarm.remarks;
	stReadingAlarmFire.reported_by = _alarm.reported_by;

	stReadingAlarmFire.caller_name = _alarm.caller_name;
	stReadingAlarmFire.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmFire.caller_time = _alarm.caller_time/1000;
	stReadingAlarmFire.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stReadingAlarmFire.zoneId >= 157) && (stReadingAlarmFire.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stReadingAlarmFire.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmFire.sDup     =  _T("D");
	else
	    stReadingAlarmFire.sDup     =  _T("");

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmFire.caller_origin = _alarm.caller_Origin;

	sHisReadingAlarmFireBuffer.Add(stReadingAlarmFire);
}

// If UMH Alarm Sent successfully,
void CReadingAlarmHandling::UMH_Send_ReadingAlarmPMCS_Success(itransport::String_Array_var _val)
{
	//step 1, update the buffer first.
	if (_val == NULL)
		return;

	try{
		int nLen = _val->length();
		CString alarm_id;

		for (CORBA::ULong i=0; i<nLen; i++)
		{
			alarm_id = _val[i];
			UpdatePMCSBufferFromUMH(alarm_id, _T("S"));
		}

	//step 2, update the GUI.
		    UpdateReadingAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CReadingAlarmHandling::UMH_Send_ReadingAlarmPMCS_Success"), "");
		return;
	}
}

// Update the PMCS Buffer from UMH
void CReadingAlarmHandling::UpdatePMCSBufferFromUMH(CString alarm_id, CString sState)
{
	int nSize = sReadingAlarmPMCSBuffer.GetSize();

	for (int i=0; i<nSize;i++)
	{
		if (sReadingAlarmPMCSBuffer.ElementAt(i).alarm_id == alarm_id)
		{
			sReadingAlarmPMCSBuffer.ElementAt(i).UMH_send_flag = sState;

			break;
		}
	}
}

void CReadingAlarmHandling::UpdateReadingAlarmListFromUMH(CString alarm_id, CString sState)
{
	if (pFrame->m_pReadingView ==NULL)
		return ;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

	view->UpdateReadingAlarmListFromUMH(alarm_id, sState);
}

// If UMH Alarm Sent successfully,
void CReadingAlarmHandling::UMH_Send_ReadingAlarmFire_Success(itransport::String_Array_var _val)
{
	//step 1, update the buffer first.
	if (_val == NULL)
		return;

	try{
		int nLen = _val->length();
		CString alarm_id;

		for (CORBA::ULong i=0; i<nLen; i++)
		{
			alarm_id = _val[i];
			UpdateFireBufferFromUMH(alarm_id, _T("S"));
		}

	//step 2, update the GUI.
		    UpdateReadingAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CReadingAlarmHandling::UMH_Send_ReadingAlarmFire_Success"), "");
		return;
	}
}

// Update the Fire Buffer from UMH
void CReadingAlarmHandling::UpdateFireBufferFromUMH(CString alarm_id, CString sState)
{
	int nSize = sReadingAlarmFireBuffer.GetSize();

	for (int i=0; i<nSize;i++)
	{
		if (sReadingAlarmFireBuffer.ElementAt(i).alarm_id == alarm_id)
		{
			sReadingAlarmFireBuffer.ElementAt(i).UMH_send_flag = sState;

			break;
		}
	}
}

long CReadingAlarmHandling::NewTechnicalAlarm(itransport::Reading_Alarm_ST _alarm)
{
	CString alarmCode = _alarm.alarmCode;
	CString alarmID = _alarm.alarm_id;
	//log.Message("CReadingAlarmHandling::NewReadingAlarm_ST", alarmCode);
	log.Message("CReadingAlarmHandling::NewReadingAlarm_ST", "Alarm ID = " + alarmID +"; Alarm Code = " + alarmCode);
	
	Reading_Alarm_ST stReadingAlarmST;
	
	stReadingAlarmST.ackTime = _alarm.ackTime/1000;
	stReadingAlarmST.detectDate = _alarm.detectDate/1000;
	stReadingAlarmST.clearTime = _alarm.clearTime/1000;
	stReadingAlarmST.alarm_id = _alarm.alarm_id;
	stReadingAlarmST.alarmCode = _alarm.alarmCode;
	stReadingAlarmST.userId = _alarm.userId;
	stReadingAlarmST.status = _alarm.status;
	stReadingAlarmST.equipmentId = _alarm.equipmentId;
	stReadingAlarmST.freeText = _alarm.freeText;
	stReadingAlarmST.alarm_description = _alarm.alarm_description;
    stReadingAlarmST.zoneId = _alarm.zoneId;
	
	stReadingAlarmST.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmST.report_time = _alarm.report_time;
	stReadingAlarmST.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmST.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmST.remarks = _alarm.remarks;
	stReadingAlarmST.reported_by = _alarm.reported_by;
	
	stReadingAlarmST.caller_name = _alarm.caller_name;
	stReadingAlarmST.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmST.caller_time = _alarm.caller_time/1000;
	stReadingAlarmST.cso_name = _alarm.cso_name;
	
	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmST.sDup     =  _T("D");
	else
		stReadingAlarmST.sDup     =  _T("");
	
	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmST.caller_origin = _alarm.caller_Origin;

	CString str, sAlarmCode;
	StoreToBuffer(_alarm);
	str = _alarm.equipmentId;
	sAlarmCode = _alarm.alarmCode;

    if(isFCTESSFireAlarm(str,sAlarmCode)){
		pFrame->SetFire(true);
		pFrame->SetFireMsg(true, "FCT Plant");		
	}
	if(isWVTESSFireAlarm(str,sAlarmCode)){		//WangDa added for WVT version
		pFrame->SetFire(true);
		pFrame->SetFireMsg(true,"WVT Plant");
	}
	if(isSGTESSFireAlarm(str,sAlarmCode)){		//Zhenbiao added for SGT version
		pFrame->SetFire(true);
		pFrame->SetFireMsg(true,"SGT Plant");
	}
	if(isFCTTunnelFireAlarm(str, sAlarmCode)){
	    pFrame->SetFire(true);
		pFrame->SetFireMsg(true, "FCT Tunnel");			
    }
	if(isWVTTunnelFireAlarm(str, sAlarmCode)){	//WangDa added for WVT version
		pFrame->SetFire(true);
		pFrame->SetFireMsg(true,"WVT Tunnel");
	}
	if(isSGTTunnelFireAlarm(str, sAlarmCode)){	//Zhenbiao added for SGT version
		pFrame->SetFire(true);
		pFrame->SetFireMsg(true,"SGT Tunnel");
	}
	if (pFrame->m_pReadingView !=NULL)
	{
// 		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
// 			->SetEMASEqtFlag();
// 		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
// 			->DisplayFilterResult();
		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
			->InsertRecord(stReadingAlarmST);
	}

	RefreshGISEqt_ST(str);

	return 1;
}

long CReadingAlarmHandling::CloseAlarm(itransport::Reading_Alarm_ST _alarm)
{
	try{
		/*ver 6.31 - fire alarm */
		//if (pFrame->m_pReadingView ==NULL) return -1;

		int nBufSize = sReadingAlarmSTBuffer.GetSize();
		for (int i=0; i<nBufSize; i++)
		{
			if (sReadingAlarmSTBuffer[i].alarm_id == _alarm.alarm_id)
			{
				sReadingAlarmSTBuffer[i].clearTime = _alarm.clearTime/1000;
				sReadingAlarmSTBuffer[i].status   = _alarm.status;
				break;
			}
		}

		/* ver 6.31 - fire alarm*/
		CString str,sAlarmCode;
		str =  _alarm.equipmentId;
		sAlarmCode = _alarm.alarmCode;
	
		if (pFrame->m_pReadingView == NULL)
			return -1;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());   

	if(isFCTESSFireAlarm(str,sAlarmCode)){
	    pFrame->SetFire(view->SearchOpenFireAlarmBuffer());	
		pFrame->SetFireMsg(false, "FCT Plant");		     
	}
	if(isWVTESSFireAlarm(str,sAlarmCode)){			//WangDa added for WVT version
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());	
		pFrame->SetFireMsg(false,"WVT Plant");
	}
	if(isSGTESSFireAlarm(str,sAlarmCode)){			//Zhenbiao added for SGT version
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());	
		pFrame->SetFireMsg(false,"SGT Plant");
	}
	if(isFCTTunnelFireAlarm(str, sAlarmCode)){
	    pFrame->SetFire(view->SearchOpenFireAlarmBuffer());	
		pFrame->SetFireMsg(false, "FCT Tunnel");			
    }
	if(isWVTTunnelFireAlarm(str, sAlarmCode)){		//WangDa added for WVT version
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());	
		pFrame->SetFireMsg(false,"WVT tunnel");
	}
	if(isSGTTunnelFireAlarm(str, sAlarmCode)){		//Zhenbiao added for SGT version
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());	
		pFrame->SetFireMsg(false,"SGT tunnel");
	}
		/////////////////////////////////////////////


		view->StatusToClose( _alarm.alarm_id, _alarm.clearTime/1000, _alarm.status);

		/* ver 6.31 - fire alarm*/
		//CString str,sAlarmCode;
		//str =  _alarm.equipmentId;
		//////////////////////////////////

	//	if (sAlarmCode.Left(2).CompareNoCase("ds") != 0)
		RefreshGISEqt_ST(str);

	/* ver 6.31 - fire alarm*/
	/*
	if(isFCTESSFireAlarm(str, sAlarmCode))
	{
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());
		pFrame->SetFireMsg(false, "FCT Plant");
    }

	if(isFCTTunnelFireAlarm(str, sAlarmCode))
	{
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());
		pFrame->SetFireMsg(false, "FCT Tunnel");
    }
	*/

		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearTime/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CReadingAlarmHandling::CloseAlarm"), sMsg);
	}

	return -1;
}

long CReadingAlarmHandling::ReceiveReadingAlarmSTAck(const char* _alarm_id, long ack_date,const char * status)
{
	CString sAlarmCode, sEquipmentId;
	if (pFrame->m_pReadingView ==NULL)
		return -1;

	int nArrayCount = sReadingAlarmSTBuffer.GetSize();

	for (int i=0; i<nArrayCount; i++)
	{
		if (sReadingAlarmSTBuffer[i].alarm_id == _alarm_id)
		{
			sReadingAlarmSTBuffer[i].ackTime = ack_date;
			sReadingAlarmSTBuffer[i].status = status;
			sAlarmCode = sReadingAlarmSTBuffer[i].alarmCode;
			sEquipmentId = sReadingAlarmSTBuffer[i].equipmentId;
			break;
		}
	}

	if (pFrame->m_pReadingView == NULL)
		return -1;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

	view->StatusToAck( _alarm_id, ack_date, status);

	if(isFCTESSFireAlarm(sEquipmentId, sAlarmCode))
	{
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());					
		pFrame->SetFireMsg(true, "FCT Plant");
    }
	if(isWVTESSFireAlarm(sEquipmentId, sAlarmCode))
	{
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());				
		pFrame->SetFireMsg(true, "WVT Plant");
    }
	if(isSGTESSFireAlarm(sEquipmentId, sAlarmCode))  //Zhenbiao added for SGT version
	{
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());				
		pFrame->SetFireMsg(true, "SGT Plant");
    }
	if(isFCTTunnelFireAlarm(sEquipmentId,sAlarmCode))
	{
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());						
		pFrame->SetFireMsg(true, "FCT Tunnel");
    }
	if(isWVTTunnelFireAlarm(sEquipmentId,sAlarmCode))
	{
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());						
		pFrame->SetFireMsg(true, "WVT Tunnel");
    }
	if(isSGTTunnelFireAlarm(sEquipmentId,sAlarmCode))//Zhenbiao added for SGT version
	{
		pFrame->SetFire(view->SearchOpenFireAlarmBuffer());						
		pFrame->SetFireMsg(true, "SGT Tunnel");
    }
	return 1;
}

long CReadingAlarmHandling::ReceiveReadingAlarmSTWithoutAck(const char* _alarm_id, long clear_date,const char * status)
{
	if (pFrame->m_pReadingView ==NULL)
		return -1;

	int nArrayCount = sReadingAlarmSTBuffer.GetSize();

	for (int i=0; i<nArrayCount; i++)
	{
		if (sReadingAlarmSTBuffer[i].alarm_id == _alarm_id)
		{
			sReadingAlarmSTBuffer[i].clearTime = clear_date;
			sReadingAlarmSTBuffer[i].status = status;
			break;
		}
	}

	if (pFrame->m_pReadingView == NULL)
		return -1;

	CReadingView* view =
		(CReadingView*)((pFrame->m_pReadingView)->GetActiveView());

	view->StatusToWithoutAck( _alarm_id, clear_date, status);

	return 1;
}

long CReadingAlarmHandling::ReplaceReadingAlarmST(itransport::Reading_Alarm_ST _alarm)
{
	CString alarmCode = _alarm.alarmCode;
	log.Message("CReadingAlarmHandling::ReplaceReadingAlarmST", alarmCode);

	Reading_Alarm_ST stReadingAlarmST;

	stReadingAlarmST.ackTime = _alarm.ackTime/1000;
	stReadingAlarmST.detectDate = _alarm.detectDate/1000;
	stReadingAlarmST.clearTime = _alarm.clearTime/1000;
	stReadingAlarmST.alarm_id = _alarm.alarm_id;
	stReadingAlarmST.alarmCode = _alarm.alarmCode;
	stReadingAlarmST.userId = _alarm.userId;
	stReadingAlarmST.status = _alarm.status;
	stReadingAlarmST.equipmentId = _alarm.equipmentId;
	stReadingAlarmST.alarm_description = _alarm.alarm_description;
	stReadingAlarmST.zoneId = _alarm.zoneId;

	stReadingAlarmST.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmST.report_time = _alarm.report_time;
	stReadingAlarmST.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmST.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmST.remarks = _alarm.remarks;
	stReadingAlarmST.reported_by = _alarm.reported_by;

	stReadingAlarmST.caller_name = _alarm.caller_name;
	stReadingAlarmST.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmST.caller_time = _alarm.caller_time/1000;
	stReadingAlarmST.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stReadingAlarmST.zoneId >= 157) && (stReadingAlarmST.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stReadingAlarmST.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmST.sDup     =  _T("D");
	else
	    stReadingAlarmST.sDup     =  _T("");

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmST.caller_origin = _alarm.caller_Origin;

	int nSize = sReadingAlarmSTBuffer.GetSize();

	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (sReadingAlarmSTBuffer[i].alarm_id == stReadingAlarmST.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	if (nSel >= 0)
	{
		sReadingAlarmSTBuffer.SetAt(nSel,stReadingAlarmST);

		if (pFrame->m_pReadingView !=NULL)
		{
// 		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
// 			->SetEMASEqtFlag();
// 		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
// 			->DisplayFilterResult();
		((CReadingView*)((pFrame->m_pReadingView)->GetActiveView()))
		->InsertRecord(stReadingAlarmST);
		}
	}

    CString str = _alarm.equipmentId;
	RefreshGISEqt_ST(str);

	return 1;
}

void CReadingAlarmHandling::StoreToBuffer(itransport::Reading_Alarm_ST _alarm)
{
	Reading_Alarm_ST stReadingAlarmST;

	stReadingAlarmST.ackTime = _alarm.ackTime/1000;
	stReadingAlarmST.detectDate = _alarm.detectDate/1000;
	stReadingAlarmST.clearTime = _alarm.clearTime/1000;
	stReadingAlarmST.alarm_id = _alarm.alarm_id;
	stReadingAlarmST.alarmCode = _alarm.alarmCode;
	stReadingAlarmST.userId = _alarm.userId;
	stReadingAlarmST.status = _alarm.status;
	stReadingAlarmST.equipmentId = _alarm.equipmentId;
	stReadingAlarmST.freeText = _alarm.freeText;
	stReadingAlarmST.alarm_description = _alarm.alarm_description;
    stReadingAlarmST.zoneId = _alarm.zoneId;

	stReadingAlarmST.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmST.report_time = _alarm.report_time;
	stReadingAlarmST.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmST.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmST.remarks = _alarm.remarks;
	stReadingAlarmST.reported_by = _alarm.reported_by;

	stReadingAlarmST.caller_name = _alarm.caller_name;
	stReadingAlarmST.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmST.caller_time = _alarm.caller_time/1000;
	stReadingAlarmST.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stReadingAlarmST.zoneId >= 157) && (stReadingAlarmST.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stReadingAlarmST.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmST.sDup     =  _T("D");
	else
	    stReadingAlarmST.sDup     =  _T("");

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmST.caller_origin = _alarm.caller_Origin;

	sReadingAlarmSTBuffer.Add(stReadingAlarmST);
}

void CReadingAlarmHandling::StoreToHisBuffer(itransport::Reading_Alarm_ST _alarm)
{
    Reading_Alarm_ST stReadingAlarmST;

	stReadingAlarmST.ackTime = _alarm.ackTime/1000;
	stReadingAlarmST.detectDate = _alarm.detectDate/1000;
	stReadingAlarmST.clearTime = _alarm.clearTime/1000;
	stReadingAlarmST.alarm_id = _alarm.alarm_id;
	stReadingAlarmST.alarmCode = _alarm.alarmCode;
	stReadingAlarmST.userId = _alarm.userId;
	stReadingAlarmST.status = _alarm.status;
	stReadingAlarmST.equipmentId = _alarm.equipmentId;
	stReadingAlarmST.freeText = _alarm.freeText;
	stReadingAlarmST.alarm_description = _alarm.alarm_description;
    stReadingAlarmST.zoneId = _alarm.zoneId;

	stReadingAlarmST.UMH_send_flag = _alarm.UMH_send_flag;
	stReadingAlarmST.report_time = _alarm.report_time;
	stReadingAlarmST.work_order_priority = _alarm.work_order_priority;
	stReadingAlarmST.reported_failure_class = _alarm.reported_failure_class;
	stReadingAlarmST.remarks = _alarm.remarks;
	stReadingAlarmST.reported_by = _alarm.reported_by;

	stReadingAlarmST.caller_name = _alarm.caller_name;
	stReadingAlarmST.caller_contact_no = _alarm.caller_contact_no;
	stReadingAlarmST.caller_time = _alarm.caller_time/1000;
	stReadingAlarmST.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stReadingAlarmST.zoneId >= 157) && (stReadingAlarmST.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stReadingAlarmST.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stReadingAlarmST.sDup     =  _T("D");
	else
	    stReadingAlarmST.sDup     =  _T("");

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stReadingAlarmST.caller_origin = _alarm.caller_Origin;

	sHisReadingAlarmSTBuffer.Add(stReadingAlarmST);
}

void CReadingAlarmHandling::UMH_Send_ReadingAlarmST_Success(itransport::String_Array_var _val)
{
	//step 1, update the buffer first.
	if (_val == NULL)
		return;

	try{
		int nLen = _val->length();
		CString alarm_id;

		for (CORBA::ULong i=0; i<nLen; i++)
		{
			alarm_id = _val[i];
			UpdateSTBufferFromUMH(alarm_id, _T("S"));
		}

	//step 2, update the GUI.
		    UpdateReadingAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CReadingAlarmHandling::UMH_Send_ReadingAlarmST_Success"), "");
		return;
	}
}

void CReadingAlarmHandling::UpdateSTBufferFromUMH(CString alarm_id, CString sState)
{
	int nSize = sReadingAlarmSTBuffer.GetSize();

	for (int i=0; i<nSize;i++)
	{
		if (sReadingAlarmSTBuffer.ElementAt(i).alarm_id == alarm_id)
		{
			sReadingAlarmSTBuffer.ElementAt(i).UMH_send_flag = sState;

			break;
		}
	}
}

bool CReadingAlarmHandling::isFCTTunnelFireAlarm(CString sEquipmentId, CString sAlarmCode)
{
	CString sEqType;
	int iPos = sEquipmentId.Find('_');

    sEqType = sEquipmentId.Left(iPos);

	if(sEqType.CompareNoCase("FAST")==0 && (sAlarmCode.CompareNoCase("FIRE-ALM") == 0 || sAlarmCode.CompareNoCase("FIRE-ALARM") == 0 )) return true;
	return false;
}

bool CReadingAlarmHandling::isFCTESSFireAlarm(CString sEquipmentId, CString sAlarmCode)
{
    CString sEqType;
	int iPos = sEquipmentId.Find('_');

    sEqType = sEquipmentId.Left(iPos);

	if(sEqType.CompareNoCase("FAS")==0 && (sAlarmCode.CompareNoCase("FIRE-ALM") == 0 || sAlarmCode.CompareNoCase("FIRE-ALARM") == 0)) return true;
	return false;
}

bool CReadingAlarmHandling::isWVTTunnelFireAlarm(CString sEquipmentId, CString sAlarmCode)				//WangDa added for WVT version
{
	CString sEqType;
	int iPos = sEquipmentId.Find('_');
	
    sEqType = sEquipmentId.Left(iPos);
	
	if(sEqType.CompareNoCase("FMC")==0 && (sAlarmCode.CompareNoCase("FIRE-MAN-CALLP") == 0 || sAlarmCode.CompareNoCase("FIRE-ALARM") == 0 || sAlarmCode.CompareNoCase("FIRE-ALM") == 0)) return true;
	return false;
}

bool CReadingAlarmHandling::isWVTESSFireAlarm(CString sEquipmentId, CString sAlarmCode)					//WangDa added for WVT version
{
    CString sEqType;
	int iPos = sEquipmentId.Find('_');
	
    sEqType = sEquipmentId.Left(iPos);
	
	if(sEqType.CompareNoCase("FAZ")==0 && (sAlarmCode.CompareNoCase("FIRE-ALM") == 0 || sAlarmCode.CompareNoCase("FIRE-ALARM") == 0)) return true;

	return false;
}

bool CReadingAlarmHandling::isSGTTunnelFireAlarm(CString sEquipmentId, CString sAlarmCode)				//Zhenbiao added for SGT version
{
	CString sEqType;
	int iPos = sEquipmentId.Find('_');
	
    sEqType = sEquipmentId.Left(iPos);
	
	if(sEqType.CompareNoCase("FMC")==0 && (sAlarmCode.CompareNoCase("FIRE-MAN-CALLP") == 0 || sAlarmCode.CompareNoCase("FIRE-ALARM") == 0 || sAlarmCode.CompareNoCase("FIRE-ALM") == 0)) return true;
	return false;
}

bool CReadingAlarmHandling::isSGTESSFireAlarm(CString sEquipmentId, CString sAlarmCode)					//Zhenbiao added for SGT version
{
    CString sEqType;
	int iPos = sEquipmentId.Find('_');
	
    sEqType = sEquipmentId.Left(iPos);
	
	if(sEqType.CompareNoCase("FAZ")==0 && (sAlarmCode.CompareNoCase("FIRE-ALM") == 0 || sAlarmCode.CompareNoCase("FIRE-ALARM") == 0)) return true;
	
	return false;
}

bool CReadingAlarmHandling::isFloodAlarm(CString sEquipmentId, CString sAlarmCode){
    sEquipmentId.MakeUpper();
    return (sEquipmentId.Find("AXTMS") >= 0) && (sAlarmCode.Left(3).CompareNoCase("dsb") ==0);
}

bool CReadingAlarmHandling::isFloodAlarm(CString sAlarmId){
    sAlarmId.MakeUpper();
    return (sAlarmId.Find("AXTMS") >= 0 && sAlarmId.Find("DSB") >=0);
}

// ver 6.31 - fire alarm beacon fixed
bool CReadingAlarmHandling::SearchOpenFireAlarmBuffer()
{
	bool bSearchRes(false);
	int nSize = sReadingAlarmFireBuffer.GetSize();
	CString sEquipmentId, sAlarmCode;
	int i;

	for (i=0; i<nSize; i++)
	{
		if (sReadingAlarmFireBuffer.ElementAt(i).status.CompareNoCase("OPEN") == 0)
		{
			bSearchRes = true;
			break;
		}
	}

	int nSizeST = sReadingAlarmSTBuffer.GetSize();
    for (i=0; i<nSizeST; i++)
	{
		if (sReadingAlarmSTBuffer.ElementAt(i).status.CompareNoCase("OPEN") == 0)
		{
			sAlarmCode = sReadingAlarmSTBuffer.ElementAt(i).alarmCode;
			sEquipmentId = sReadingAlarmSTBuffer.ElementAt(i).equipmentId; 
			if (isFCTESSFireAlarm(sEquipmentId,sAlarmCode)                //Zhenbiao added for SGT version
				|| isFCTTunnelFireAlarm(sEquipmentId,sAlarmCode)
				|| isWVTESSFireAlarm(sEquipmentId,sAlarmCode)
				|| isWVTTunnelFireAlarm(sEquipmentId,sAlarmCode)
				|| isSGTESSFireAlarm(sEquipmentId,sAlarmCode)
				|| isSGTTunnelFireAlarm(sEquipmentId,sAlarmCode)) {
			    bSearchRes = true;
			    break;
			}
		}
	}

	return bSearchRes;
}
