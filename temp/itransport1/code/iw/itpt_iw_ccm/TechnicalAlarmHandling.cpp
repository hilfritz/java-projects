/******************************************************************************************/
/* 								TechnicalAlarmHandling.cpp												  */
/*----------------------------------------------------------------------------------------*/
/*			This class is to implement Technical Alarm Handling functions								  */
/*----------------------------------------------------------------------------------------*/
//Authors : Yinghe
//Modified: Yinghe
//Modifed time: 28/8/2003, 15:30
//Modified: Yang xiaobo
//Modifed time: 2005 - 2006
//Company Name: CET Technologies Pte, Ltd
/******************************************************************************************/
// TechnicalAlarmHandling.cpp: implementation of the CTechnicalAlarmHandling class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TechnicalAlarmHandling.h"
#include "TechAlarmView.h"
//#include "FaultListView.h"
#include "Mainfrm.h"
#include "SvrConnectedSock.h"
//#include "TechAlarmDetailDlg.h"
#include "ReadingView.h"
#include "IWErrorLog.h"
#include "EquipIdParser.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

static CString ConvertEaStatus(short status)
{
	if (status == 0)
		return "ACK";
	else if (status == 1)
		return "OPEN";
	else if (status == 2)
		return "CLOSED";
	else
		return "UNKNOWN";
}

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

// number shall be base on OIE settting
enum TECH_ALARM_TYPE{
	TECH_ALARM_EMAS = 1,
	//public static final int TECH_ALARM_EMAS_EQUIP = 2;
	TECH_ALARM_GLIDE = 3,
	TECH_ALARM_JEyes = 4,
	//TECH_ALARM_TSM_FAULT_CALLIN,  5
	//TECH_ALARM_TSM_FAULT_RIMS,  6
	//TECH_ALARM_TSM_FAULT_GLIDE, 7
	TECH_ALARM_THRESHOLD = 8,
	TECH_ALARM_CALLIN_EMAS,
	TECH_ALARM_CALLIN_GLIDE,
	TECH_ALARM_EMAS_OPE,
	TECH_ALARM_EMAS_TAC,
    TECH_ALARM_EMAS_APP,
	TECH_ALARM_CALLIN_JEYE ,
	TECH_ALARM_CALLIN_TTD,

	TECH_ALARM_ST = 20,
	TECH_ALARM_CALLIN_ST =21,

	TECH_ALARM_ERS = 25, /* ver ERS */
	TECH_ALARM_EA = 26,
	TECH_ALARM_CALLIN_EA = 27,
	TECH_ALARM_CALLIN_ITPT = 28
};

CTechnicalAlarmHandling::CTechnicalAlarmHandling()
{
	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame*)(pApp->m_pMainWnd);
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
}

CTechnicalAlarmHandling::~CTechnicalAlarmHandling()
{
	ClearHisBuffer();

	sTechAlarmERSBuffer.RemoveAll(); /* ver ERS */

	sTechAlarmSTBuffer.RemoveAll();

	sTechAlarmEmasBuffer.RemoveAll();
	sTechAlarmEaBuffer.RemoveAll();
	sTechAlarmItptBuffer.RemoveAll();
	sTechAlarmGlideBuffer.RemoveAll();

	sTechAlarmTTDThresholdBuffer.RemoveAll();
    sTechAlarmJeyeBuffer.RemoveAll();
}

// New EMAS Technical Alarm, shown in Technical Alarm list
long CTechnicalAlarmHandling::NewTechnicalAlarm(itransport::Tech_Alarm_EMAS _alarm)
{
	CString sMsg;

	try{
		CString str, sAlarmCode;
		CCM_Tech_Alarm_EMAS stTechAlarmEMAS;

		try{
			stTechAlarmEMAS = StoreToBuffer(_alarm);
		}
		catch  (...)
		{
			sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
			log.InsertExceptionError("StoreToBuffer:  ", sMsg);
		}

		str=_alarm.equipmentId;
		sAlarmCode = _alarm.alarmCode;
		if (sAlarmCode.Left(2).CompareNoCase("ds") != 0)
		{
			RefreshGISEqt(str);
		}

		// Trigger Beacon
		pFrame->SetAlarm(true);
		if (pFrame->m_pTechAlarmView!= NULL)
		{
			try{
				((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))->FilterEMASItem(stTechAlarmEMAS);
			}
			catch  (...)
			{
				sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
				log.InsertExceptionError("FilterEMASItem:  ", sMsg);
			}
		}
	}
	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
		log.InsertExceptionError("NewTechnicalAlarm(itransport::Tech_Alarm_EMAS _alarm) ",sMsg);
	}
	return 1;
}

long CTechnicalAlarmHandling::NewTechnicalAlarm(itransport::Tech_Alarm_EA _alarm)
{
	log.Trace("CTechnicalAlarmHandling::NewTechnicalAlarm() starts", "");
	CString sMsg;
	CString str;

	CCM_Tech_Alarm_EA stTechAlarmEa;
	try{
		try{
			stTechAlarmEa = StoreToBuffer(_alarm);
			CString alarmId = _alarm.alarmID;
			short status = _alarm.status;
			log.Message("StoreToBuffer:  ", "AlarmId = " + alarmId +"; status = " + StringUtil::toString(status) + "problem code = " + stTechAlarmEa.problem_code);
		}
		catch  (...)
		{
			sMsg.Format("Alarm ID:\t%s\tStatus:\t%d",_alarm.alarmID, _alarm.status);
			log.InsertExceptionError("StoreToBuffer:  ", sMsg);
		}

		// Trigger Beacon
		pFrame->SetAlarm(true);

		if (pFrame->m_pTechAlarmView!= NULL)
		{
			try{
				((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))		->FilterEAItem(stTechAlarmEa);
			}
			catch(...)
			{
				sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarmID, _alarm.status);
				log.InsertExceptionError("FilterEAItem:  ", sMsg);
			}
		}
	}

	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarmID, _alarm.status);
		log.InsertExceptionError("NewTechnicalAlarm(itransport::Tech_Alarm_EA _alarm) ",sMsg);
	}

	log.Trace("CTechnicalAlarmHandling::NewTechnicalAlarm() ends", "");
	return 1;
}

long CTechnicalAlarmHandling::NewTechnicalAlarm(itransport::Tech_Alarm_Itpt _alarm)
{
	log.Trace("CTechnicalAlarmHandling::NewTechnicalAlarm(Itpt) starts", "");
	CString sMsg;
	CString str;

	CCM_Tech_Alarm_Itpt stTechAlarmItpt;
	try{
		try{
			stTechAlarmItpt = StoreToBuffer(_alarm);
			CString alarmId = _alarm.alarmID;
			CString status = _alarm.status;
			log.Message("StoreToBuffer:  ", "AlarmId = " + alarmId +"; status = " + status + "problem code = " + stTechAlarmItpt.problem_code);
		}
		catch  (...)
		{
			sMsg.Format("Alarm ID:\t%s\tStatus:\t%d",_alarm.alarmID, _alarm.status);
			log.InsertExceptionError("StoreToBuffer:  ", sMsg);
		}

		// Trigger Beacon
		pFrame->SetAlarm(true);

		if (pFrame->m_pTechAlarmView!= NULL)
		{
			try{
				((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))->FilterItptItem(stTechAlarmItpt);
			}
			catch(...)
			{
				sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarmID, _alarm.status);
				log.InsertExceptionError("FilterItptItem:  ", sMsg);
			}
		}
	}

	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarmID, _alarm.status);
		log.InsertExceptionError("NewTechnicalAlarm(itransport::Tech_Alarm_Itpt _alarm) ",sMsg);
	}

	log.Trace("CTechnicalAlarmHandling::NewTechnicalAlarm() ends", "");
	return 1;
}

long CTechnicalAlarmHandling::NewTechnicalAlarm(itransport::Tech_Alarm_GLIDE _alarm)
{
	CString sMsg;
	CString str;

	CCM_Tech_Alarm_GLIDE stTechAlarmGlide;
	try{
		try{
			stTechAlarmGlide = StoreToBuffer(_alarm);
		}
		catch  (...)
		{
			sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
			log.InsertExceptionError("StoreToBuffer:  ", sMsg);
		}

		str.Format("%d", _alarm.source_id);

		RefreshGISEqt(str);
		// Trigger Beacon
		pFrame->SetAlarm(true);

		if (pFrame->m_pTechAlarmView!= NULL)
		{
			try{
				((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))	//*YL*
					->FilterGLIDEItem(stTechAlarmGlide);
			}
			catch(...)
			{
				sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
				log.InsertExceptionError("FilterGLIDEItem:  ", sMsg);
			}
		}
	}

	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
		log.InsertExceptionError("NewTechnicalAlarm(itransport::Tech_Alarm_GLIDE _alarm) ",sMsg);
	}

	return 1;
}

// New TTD Threshold Technical Alarm, shown in Technical Alarm list  by yxb 11/09/2005
long CTechnicalAlarmHandling::NewTechnicalAlarm(itransport::Tech_Alarm_TTDThreshold _alarm)
{
	// Trigger Beacon
	CString sMsg;

	try{
		CString str;
		CCM_Tech_Alarm_TTDThreshold stTechAlarmTTDThreshold;
		try{
			stTechAlarmTTDThreshold = StoreToBuffer(_alarm);
		}

		catch  (...)
		{
			sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
			log.InsertExceptionError("StoreToBuffer:  ", sMsg);
		}
		str=_alarm.equipmentId;

		RefreshGISEqt(str);

		pFrame->SetAlarm(true);

		if (pFrame->m_pTechAlarmView!= NULL)
		{
			try {
				((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterTTDThresholdItem(stTechAlarmTTDThreshold);
			}
			catch  (...)
			{
				sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
				log.InsertExceptionError("FilterTTDThresholdItem:  ", sMsg);
			}
		}
	}
	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
		log.InsertExceptionError("NewTechnicalAlarm(itransport::Tech_Alarm_TTDThreshold) ",sMsg);
	}
	return 1;
}

long CTechnicalAlarmHandling::NewTechnicalAlarm(itransport::Tech_Alarm_JEYE _alarm)
{
	// Trigger Beacon
	CString sMsg;

	try{
		CString str;
		CCM_Tech_Alarm_JEYE stTechAlarmJEYE;
		try{
			stTechAlarmJEYE = StoreToBuffer(_alarm);
		}

		catch  (...)
		{
			sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
			log.InsertExceptionError("StoreToBuffer:  ", sMsg);
		}
		str=_alarm.equipment_code;

		RefreshGISEqt(str);

		pFrame->SetAlarm(true);
		if (pFrame->m_pTechAlarmView!= NULL)
		{
			try {
				((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterJEYEItem(stTechAlarmJEYE);
			}
			catch  (...)
			{
				sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
				log.InsertExceptionError("FilterJEYEItem:  ", sMsg);
			}
		}
	}
	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
		log.InsertExceptionError("NewTechnicalAlarm(itransport::Tech_Alarm_JEYE _alarm) ",sMsg);
	}
	return 1;
}

long CTechnicalAlarmHandling::GetCurrentTechnicalAlarm()
{
	if (pFrame->m_pTechAlarmView ==NULL)
		return -1;

	CTechAlarmView* view =
		(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

	// Clear all the Buffer
	sTechAlarmEmasBuffer.RemoveAll();
	sTechAlarmEaBuffer.RemoveAll();
	sTechAlarmItptBuffer.RemoveAll();
	sTechAlarmGlideBuffer.RemoveAll();
	sTechAlarmJeyeBuffer.RemoveAll();
	sTechAlarmTTDThresholdBuffer.RemoveAll();

	itransport::Tech_Alarm_ST _STval;
	sTechAlarmSTBuffer.RemoveAll();

	/* ver ERS */
	itransport::Tech_Alarm_ERS _ERSval;
	sTechAlarmERSBuffer.RemoveAll();

	itransport::Tech_Alarm_Seq_var Alarm_List;

	BOOL bResult(FALSE);
	itransport::Tech_Alarm_EMAS _EMASval;
	itransport::Tech_Alarm_EA _EAval;
	itransport::Tech_Alarm_Itpt _Itptval;
	itransport::Tech_Alarm_JEYE _JEYEval;
	itransport::Tech_Alarm_GLIDE _GLIDEval;
	itransport::Tech_Alarm_TTDThreshold _TTTval;

	bResult = pCorbaClient->GetCurrentTechAlarm(Alarm_List.out());
	if (bResult)
	{
	    long tt =Alarm_List->length();
		log.Trace("CTechnicalAlarmHandling::GetCurrentTechnicalAlarm()", "list length = " + StringUtil::toString(tt));
		for (::CORBA::ULong i = 0; i < Alarm_List->length(); i++)
		{
			int alarm_type = Alarm_List[i].class_id;
			switch(alarm_type)
			{
			/* EMAS Tech Alarm */
			case TECH_ALARM_EMAS:
			case TECH_ALARM_CALLIN_EMAS:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_EMASval);
				StoreToBuffer(_EMASval);
				break;

			/* EA Tech Alarm */
			case TECH_ALARM_EA:
			case TECH_ALARM_CALLIN_EA:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_EAval);
				StoreToBuffer(_EAval);
				break;
				break;

			case TECH_ALARM_CALLIN_ITPT:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_Itptval);
				StoreToBuffer(_Itptval);
				break;
			/* Glide Tech Alarm */

			case TECH_ALARM_GLIDE:
			case TECH_ALARM_CALLIN_GLIDE:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_GLIDEval);
				StoreToBuffer(_GLIDEval);
				break;

			/* ST Tech Alarm */

			case TECH_ALARM_ST:
            case TECH_ALARM_CALLIN_ST:
			    itransport::_extract_from_any(Alarm_List[i].tech_alarm_value, _STval);
				StoreToBuffer(_STval);
				break;

			/* TTD Call in Tech Alarm */
            case TECH_ALARM_CALLIN_TTD:
			  	itransport::_extract_from_any(Alarm_List[i].tech_alarm_value, _TTTval);
				StoreToBuffer(_TTTval);
				break;

           /*  OPE alarm will be discarded. */
			case TECH_ALARM_EMAS_OPE:
			    break;

			/* ver ERS - ERS Tech Alarm */
			case TECH_ALARM_ERS:
				//log.InsertExceptionError(_T("-------------------"), _T(TECH_ALARM_ERS));
			    itransport::_extract_from_any(Alarm_List[i].tech_alarm_value, _ERSval);
				StoreToBuffer(_ERSval);
				break;

			/* Jeye Tech Alarm */
			case TECH_ALARM_JEyes:
            case TECH_ALARM_CALLIN_JEYE:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value, _JEYEval);
				StoreToBuffer(_JEYEval);
				break;

			/* TTD Threshold Tech Alarm */
			case TECH_ALARM_THRESHOLD:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value, _TTTval);
				StoreToBuffer(_TTTval);
				break;
			}
		}
	}

	// Get Current Technical Alarm failed
	else
	{
		log.InsertExceptionError(_T("pCorbaClient->GetCurrentTechAlarm"), _T("Failed"));
		return -1;
	}

	((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))->OnFilterTechAlarm();

	return 1;
}

long CTechnicalAlarmHandling::SendAckTechAlarm(const char *alarmID)
{
	if (pFrame->m_pTechAlarmView ==NULL)
		return -1;

	CTechAlarmView* view =
		(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

	BOOL bResult(FALSE);

	CString userId = pFrame->m_Globe.sCurrentUserID;

	bResult = pCorbaClient->AckTechAlarm(userId, alarmID);
	if (bResult == FALSE)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Failed to send the ACK Tech Alarm to Server, Please try to refresh Alarm List.";
		Dlg.nType = 1;
		Dlg.DoModal();

		return 1;
	}
	else
	{
		CIWErrorLog log;
		log.Message("CTechnicalAlarmHandling::SendAckTechAlarm() successful", "");
	}

	return -1;
}

long CTechnicalAlarmHandling::ClearTechnicalAlarm(const char *alarmID)
{
	char *pUserID; // = new char[100];  yxb 20/08/2005 memory leak

	if (pFrame->m_pTechAlarmView ==NULL)
		return -1;

	CTechAlarmView* view =
		(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

	itransport::Tech_Alarm_Seq_var Alarm_List;

	BOOL bResult(FALSE);

	pUserID = strdup((LPCSTR)pFrame->m_Globe.sCurrentUserID);

	bResult = pCorbaClient->ClearTechAlarm(pUserID, alarmID);
	if (bResult == FALSE)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Failed to send the Clear Tech Alarm to Server, Please try to refresh Alarm List.";
		Dlg.nType = 1;
		Dlg.DoModal();
		free(pUserID);
		return 1;
	}

	//delete [] pUserID;
	free(pUserID);
	return -1;
}

long CTechnicalAlarmHandling::TechAlarm_False(const char *alarmID)
{
	char *pUserID;

	if (pFrame->m_pTechAlarmView ==NULL)
		return -1;

	CTechAlarmView* view =
		(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

	itransport::Tech_Alarm_Seq_var Alarm_List;

	BOOL bResult(FALSE);

	pUserID = strdup((LPCSTR)pFrame->m_Globe.sCurrentUserID);

	bResult = pCorbaClient->TechAlarm_False(pUserID, alarmID);
	if (bResult == FALSE)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Failed to send the False Tech Alarm to Server, Please try to refresh Alarm List.";
		Dlg.nType = 1;
		Dlg.DoModal();

		free(pUserID);
		return 1;
	}

	free(pUserID);
	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmEmasAck(const char* _alarm_id,
		long ack_date, const char * status)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		// Find the Alarm in the buffer, and give the ack date value.
		int nArrayCount =sTechAlarmEmasBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmEmasBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmEmasBuffer[i].ackDate = ack_date;
				sTechAlarmEmasBuffer[i].status = status;
				break;
			}
		}

		if(pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToAck( _alarm_id, ack_date,status);
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Ack Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(ack_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmEmasAck"), sMsg);
	}
	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmEaAck(const char* _alarm_id,
		long ack_date, short status)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		// Find the Alarm in the buffer, and give the ack date value.
		int nArrayCount = sTechAlarmEaBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmEaBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmEaBuffer[i].ackDate = ack_date;
				sTechAlarmEaBuffer[i].status = ConvertEaStatus(status);
				break;
			}
		}

		if(pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToAck( _alarm_id, ack_date, ConvertEaStatus(status));
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Ack Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(ack_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmEaAck"), sMsg);
	}
	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmItptAck(const char* _alarm_id,
		long ack_date, const char* status)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		// Find the Alarm in the buffer, and give the ack date value.
		int nArrayCount = sTechAlarmItptBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmItptBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmItptBuffer[i].ackDate = ack_date;
				sTechAlarmItptBuffer[i].status = status;
				break;
			}
		}

		if(pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToAck( _alarm_id, ack_date, status);
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Ack Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(ack_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmItptAck"), sMsg);
	}
	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmJeyeAck(const char* _alarm_id, long ack_date, const char * status)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		// Find the Alarm in the buffer, and give the ack date value.
		int nArrayCount =sTechAlarmJeyeBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmJeyeBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmJeyeBuffer[i].ackDate = ack_date;
				sTechAlarmJeyeBuffer[i].status = status;
				break;
			}
		}

		if(pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToAck( _alarm_id, ack_date,status);
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Ack Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(ack_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmJeyeAck"), sMsg);
	}
	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmGlideAck(const char* _alarm_id, long ack_date, const char * status)
{
	try{
		int nArrayCount =sTechAlarmGlideBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmGlideBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmGlideBuffer[i].ackDate = ack_date;
				sTechAlarmGlideBuffer[i].status  = status;
				break;
			}
		}

		if (pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToAck( _alarm_id, ack_date, status);
		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Ack Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(ack_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmGlideAck"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmEmasWithoutAck(const char* _alarm_id, long clear_date, const char* status)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		int nArrayCount =sTechAlarmEmasBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmEmasBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmEmasBuffer[i].clearDate = clear_date;
				break;
			}
		}

		if (pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusWithoutAck( _alarm_id, clear_date, status);
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(clear_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmEmasWithoutAck"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmEaWithoutAck(const char* _alarm_id, long clear_date, short status)
{
try{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		int nArrayCount = sTechAlarmEaBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmEaBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmEaBuffer[i].clearDate = clear_date;
				break;
			}
		}

		if (pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusWithoutAck( _alarm_id, clear_date, ConvertEaStatus(status));
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(clear_date),
			ConvertEaStatus(status));
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmEaWithoutAck"), sMsg);
	}

	return -1;
}

// Jeye3 01/12/2005
long CTechnicalAlarmHandling::ReceiveTechAlarmJeyeWithoutAck(const char* _alarm_id, long clear_date, const char* status)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		int nArrayCount =sTechAlarmJeyeBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmJeyeBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmJeyeBuffer[i].clearDate = clear_date;
				break;
			}
		}

		if (pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusWithoutAck( _alarm_id, clear_date, status);
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(clear_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmJeyeWithoutAck"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmGlideWithoutAck(const char* _alarm_id, long clear_date, const char * status)
{
	try{
	if (pFrame->m_pTechAlarmView ==NULL) return -1;

		int nArrayCount =sTechAlarmGlideBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmGlideBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmGlideBuffer[i].clearDate = clear_date;
				break;
			}
		}

		if(pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusWithoutAck( _alarm_id, clear_date, status);
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(clear_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmGlideWithoutAck"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmTTDThresholdWithoutAck(const char* _alarm_id, long clear_date, const char * status)
{
	if (pFrame->m_pTechAlarmView ==NULL)
		return -1;

	int nArrayCount =sTechAlarmTTDThresholdBuffer.GetSize();

	for (int i=0; i<nArrayCount; i++)
	{
		if (sTechAlarmTTDThresholdBuffer[i].alarm_id == _alarm_id)
		{
			sTechAlarmTTDThresholdBuffer[i].clearDate = clear_date;
			break;
		}
	}

	CTechAlarmView* view =
		(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

	view->StatusWithoutAck( _alarm_id, clear_date, status);
	return 1;
}

long CTechnicalAlarmHandling::ReplaceGlideTechnicalAlarm(itransport::Tech_Alarm_GLIDE _alarm)
{
	try{
		CCM_Tech_Alarm_GLIDE stTechAlarmGLIDE;
		stTechAlarmGLIDE = ConvertGlideTechAlarm(_alarm);
		int res = FindAlarmInBuffer(stTechAlarmGLIDE);

		if (res >= 0) // found in the buffer
			sTechAlarmGlideBuffer.SetAt(res,stTechAlarmGLIDE);
		else
			sTechAlarmGlideBuffer.Add(stTechAlarmGLIDE);

		if (pFrame->m_pTechAlarmView !=NULL)
			((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterGLIDEItem(stTechAlarmGLIDE);

		CString str;
		str.Format("%d", _alarm.source_id);
		RefreshGISEqt(str);

		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Ack Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.ackDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReplaceGlideTechnicalAlarm"), sMsg);
	}
	return -1;
}

long CTechnicalAlarmHandling::ReplaceEMASTechnicalAlarm(itransport::Tech_Alarm_EMAS _alarm)
{
	try
	{
		CCM_Tech_Alarm_EMAS stTechAlarmEMAS;

		stTechAlarmEMAS = ConvertEMASTechAlarm(_alarm);
		int res = FindAlarmInBuffer(stTechAlarmEMAS);
		if (res >= 0) // found
			sTechAlarmEmasBuffer.SetAt(res,stTechAlarmEMAS);
		else
			sTechAlarmEmasBuffer.Add(stTechAlarmEMAS);

		if (pFrame->m_pTechAlarmView!= NULL)
			((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterEMASItem(stTechAlarmEMAS);

		CString str,sAlarmCode;
		str=_alarm.equipmentId;
		sAlarmCode = _alarm.alarmCode;

		if (sAlarmCode.Left(2).CompareNoCase("ds") != 0)
			RefreshGISEqt(str);

		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReplaceEMASTechnicalAlarm"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::ReplaceEATechnicalAlarm(itransport::Tech_Alarm_EA _alarm)
{
	try
	{
		CCM_Tech_Alarm_EA stTechAlarmEA;

		stTechAlarmEA = ConvertEATechAlarm(_alarm);
		int res = FindAlarmInBuffer(stTechAlarmEA);
		if (res >= 0) // found
			sTechAlarmEaBuffer.SetAt(res,stTechAlarmEA);
		else
			sTechAlarmEaBuffer.Add(stTechAlarmEA);

		if (pFrame->m_pTechAlarmView!= NULL)
			((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterEAItem(stTechAlarmEA);

		CString str,sAlarmCode;
		str=_alarm.equipID;
		sAlarmCode = _alarm.alarmCode;

		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarmID,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReplaceEATechnicalAlarm"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::ReplaceItptTechnicalAlarm(itransport::Tech_Alarm_Itpt _alarm)
{
	try
	{
		CCM_Tech_Alarm_Itpt stTechAlarmItpt;

		stTechAlarmItpt = ConvertItptTechAlarm(_alarm);
		int res = FindAlarmInBuffer(stTechAlarmItpt);
		if (res >= 0) // found
			sTechAlarmItptBuffer.SetAt(res,stTechAlarmItpt);
		else
			sTechAlarmItptBuffer.Add(stTechAlarmItpt);

		if (pFrame->m_pTechAlarmView!= NULL)
			((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterItptItem(stTechAlarmItpt);

		CString str,sAlarmCode;
		str=_alarm.equipID;
		sAlarmCode = _alarm.alarmCode;

		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarmID,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReplaceEATechnicalAlarm"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::ReplaceJEYETechnicalAlarm(itransport::Tech_Alarm_JEYE _alarm)
{
	try
	{
		CCM_Tech_Alarm_JEYE stTechAlarmJEYE;

		stTechAlarmJEYE = ConvertJEYETechAlarm(_alarm);
		int res = FindAlarmInBuffer(stTechAlarmJEYE);
		if (res >= 0) // found
			sTechAlarmJeyeBuffer.SetAt(res,stTechAlarmJEYE);
		else
			sTechAlarmJeyeBuffer.Add(stTechAlarmJEYE);

		if (pFrame->m_pTechAlarmView!= NULL)
			((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterJEYEItem(stTechAlarmJEYE);

		CString str;
		str=_alarm.equipment_code;

		RefreshGISEqt(str);

		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReplaceJEYETechnicalAlarm"), sMsg);
	}

	return -1;
}

/*
   Close Glide Alarm
   version 6.15
*/
long CTechnicalAlarmHandling::CloseAlarm(itransport::Tech_Alarm_GLIDE _alarm)
{
	try
	{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		int nSel(-1);
		int nBufSize = sTechAlarmGlideBuffer.GetSize();
		for (int i=0; i<nBufSize; i++)
		{
			if (sTechAlarmGlideBuffer[i].alarm_id == _alarm.alarm_id)
			{
				sTechAlarmGlideBuffer[i].clearDate = _alarm.clearDate/1000;
				sTechAlarmGlideBuffer[i].status  = _alarm.status;
				nSel = i;
				break;
			}
		}

		if (pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToClose( _alarm.alarm_id,_alarm.clearDate/1000,  _alarm.status);

		/* Notify GIS to refresh the equipment status */
		CString str;
		str.Format("%d", _alarm.source_id);
		RefreshGISEqt(str);

		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T(" CTechnicalAlarmHandling::CloseAlarm"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::DeleteFalseAlarm(const char * _alarm_id)
{
	try
	{
	if (pFrame->m_pTechAlarmView ==NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->DeleteFalseAlarm(_alarm_id);

		CString sAlarm_id, sTemp;
		sAlarm_id = _alarm_id;

		if (sAlarm_id.Left(2).CompareNoCase("GL") == 0) //if Glide Tech Alarm
		{
			sTemp = sAlarm_id.Right(sAlarm_id.GetLength() -3); // remove "GL_"

			int nPos = sTemp.Find("_");

			sTemp = sTemp.Left(nPos);   // Site ID

			RefreshGISEqt(sTemp);
		}

		if (sAlarm_id.Left(2).CompareNoCase("EM") == 0) // if EMAS Tech Alarm
		{
			sTemp = sAlarm_id.Right(sAlarm_id.GetLength() -3); // remove "EM_"
			int nPos = sTemp.ReverseFind('_');

			sTemp = sTemp.Left(nPos);
			RefreshGISEqt(sTemp);
		}

		if (sAlarm_id.Left(2).CompareNoCase("JE") == 0) // if JEYE Tech Alarm
		{
			sTemp = sAlarm_id.Right(sAlarm_id.GetLength() -3);
			int nPos = sTemp.ReverseFind('_');

			sTemp = sTemp.Left(nPos);
            nPos = sTemp.ReverseFind('_');
            sTemp = sTemp.Left(nPos);
			RefreshGISEqt(sTemp);
		}

		if (sAlarm_id.Left(3).CompareNoCase("FCT") == 0) // if ST Tech Alarm
		{
			sTemp = sAlarm_id.Right(sAlarm_id.GetLength() -3);
			int nPos = sTemp.ReverseFind('_');

			sTemp = sTemp.Left(nPos);
            nPos = sTemp.ReverseFind('_');
            sTemp = sTemp.Left(nPos);
			RefreshGISEqt(sTemp);
		}
		
		if (sAlarm_id.Left(3).CompareNoCase("WVT") == 0) // WangDa added for WVT version
		{
			sTemp = sAlarm_id.Right(sAlarm_id.GetLength() -3);
			int nPos = sTemp.ReverseFind('_');
			
			sTemp = sTemp.Left(nPos);
            nPos = sTemp.ReverseFind('_');
            sTemp = sTemp.Left(nPos);
			RefreshGISEqt(sTemp);
		}

		if (sAlarm_id.Left(3).CompareNoCase("SGT") == 0) // Zhenbiao added for SGT version
		{
			sTemp = sAlarm_id.Right(sAlarm_id.GetLength() -3);
			int nPos = sTemp.ReverseFind('_');
			
			sTemp = sTemp.Left(nPos);
            nPos = sTemp.ReverseFind('_');
            sTemp = sTemp.Left(nPos);
			RefreshGISEqt(sTemp);
		}
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("alarm id: %s", _alarm_id);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::DeleteFalseAlarm"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::CloseAlarm(itransport::Tech_Alarm_EMAS _alarm)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL)
			return -1;

		int nBufSize = sTechAlarmEmasBuffer.GetSize();

		for (int i=0; i<nBufSize; i++)
		{
			if (sTechAlarmEmasBuffer[i].alarm_id == _alarm.alarm_id)
			{
				sTechAlarmEmasBuffer[i].clearDate = _alarm.clearDate/1000;
				sTechAlarmEmasBuffer[i].status  = _alarm.status;
				break;
			}
		}

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToClose( _alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);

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
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T(" CTechnicalAlarmHandling::CloseAlarm"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::CloseAlarm(itransport::Tech_Alarm_EA _alarm)
{
	log.Trace("CTechnicalAlarmHandling::CloseAlarm() starts", "Alarm ID = " + CString(_alarm.alarmID));
	try{
		if (pFrame->m_pTechAlarmView ==NULL)
			return -1;

		int nBufSize = sTechAlarmEaBuffer.GetSize();

		for (int i=0; i<nBufSize; i++)
		{
			if (sTechAlarmEaBuffer[i].alarm_id == _alarm.alarmID)
			{
				sTechAlarmEaBuffer[i].clearDate = _alarm.clearDate/1000;
				sTechAlarmEaBuffer[i].status  = ConvertEaStatus(_alarm.status);
				break;
			}
		}

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToClose(_alarm.alarmID, _alarm.clearDate/1000, ConvertEaStatus(_alarm.status));

		CString str,sAlarmCode;
		str =  _alarm.equipID;
		sAlarmCode = _alarm.alarmCode;

		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarmID,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T(" CTechnicalAlarmHandling::CloseAlarm"), sMsg);
	}

	log.Trace("CTechnicalAlarmHandling::CloseAlarm() ends", "");
	return -1;
}

long CTechnicalAlarmHandling::CloseAlarm(itransport::Tech_Alarm_Itpt _alarm)
{
	log.Trace("CTechnicalAlarmHandling::CloseAlarm() starts", "Alarm ID = " + CString(_alarm.alarmID));
	try{
		if (pFrame->m_pTechAlarmView ==NULL)
			return -1;

		int nBufSize = sTechAlarmItptBuffer.GetSize();

		for (int i=0; i<nBufSize; i++)
		{
			if (sTechAlarmItptBuffer[i].alarm_id == _alarm.alarmID)
			{
				sTechAlarmItptBuffer[i].clearDate = _alarm.clearDate/1000;
				sTechAlarmItptBuffer[i].status  = _alarm.status;
				break;
			}
		}

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToClose(_alarm.alarmID, _alarm.clearDate/1000, _alarm.status);

		CString str,sAlarmCode;
		str =  _alarm.equipID;
		sAlarmCode = _alarm.alarmCode;

		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarmID,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T(" CTechnicalAlarmHandling::CloseAlarm"), sMsg);
	}

	log.Trace("CTechnicalAlarmHandling::CloseAlarm() ends", "");
	return -1;
}

long CTechnicalAlarmHandling::CloseAlarm(itransport::Tech_Alarm_JEYE _alarm)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL)
			return -1;

		int nBufSize = sTechAlarmJeyeBuffer.GetSize();

		for (int i=0; i<nBufSize; i++)
		{
			if (sTechAlarmJeyeBuffer[i].alarm_id == _alarm.alarm_id)
			{
				sTechAlarmJeyeBuffer[i].clearDate = _alarm.clearDate/1000;
				sTechAlarmJeyeBuffer[i].status  = _alarm.status;
				break;
			}
		}

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToClose( _alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);

		CString str;
		str =  _alarm.equipment_code;

		RefreshGISEqt(str); 	/* Notify GIS to refresh the equipment status */

		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T(" CTechnicalAlarmHandling::CloseAlarm"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::CloseAlarm(itransport::Tech_Alarm_TTDThreshold _alarm)
{
	try
	{
		UpdateTTDBuffer(_alarm, ALARM_REPLACE);

		if(pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
				(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		if (view != NULL)
			view->StatusToClose( _alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);

		CString str;
		str =  _alarm.equipmentId;
		RefreshGISEqt(str);

		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T(" CTechnicalAlarmHandling::CloseAlarm"), sMsg);
	}

	return -1;
}

// by yxb 11/09/2005
long CTechnicalAlarmHandling::ReplaceTTDThreshold(itransport::Tech_Alarm_TTDThreshold _alarm)
{
	try
	{
		CCM_Tech_Alarm_TTDThreshold stTechAlarmTTDThreshold;

		stTechAlarmTTDThreshold = ConvertTTDThresholdTechAlarm(_alarm);
		int res = FindAlarmInBuffer(stTechAlarmTTDThreshold);
		if (res >= 0) // found
			sTechAlarmTTDThresholdBuffer.SetAt(res,stTechAlarmTTDThreshold);
		else
			sTechAlarmTTDThresholdBuffer.Add(stTechAlarmTTDThreshold);

		if (pFrame->m_pTechAlarmView!= NULL)
			((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterTTDThresholdItem(stTechAlarmTTDThreshold);

		CString str,sAlarmCode;
		str=_alarm.equipmentId;

		RefreshGISEqt(str);

		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReplaceTTDThreshold"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmTTDAck(itransport::Tech_Alarm_TTDThreshold _alarm)
{
	CCM_Tech_Alarm_TTDThreshold threshold = UpdateTTDBuffer(_alarm, ALARM_REPLACE);

	if (pFrame->m_pTechAlarmView ==NULL)
		return -1;

	CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

	if (view != NULL)
		view->StatusToAck(threshold.alarm_id, threshold.ackTime, threshold.status);

	return 1;
}

CCM_Tech_Alarm_EMAS CTechnicalAlarmHandling::StoreToBuffer(itransport::Tech_Alarm_EMAS _alarm)
{
	CCM_Tech_Alarm_EMAS stTechAlarmEMAS;

	stTechAlarmEMAS = ConvertEMASTechAlarm(_alarm);

	int res = FindAlarmInBuffer(stTechAlarmEMAS);
	if (res >= 0) // found
		sTechAlarmEmasBuffer.SetAt(res,stTechAlarmEMAS);
	else
		sTechAlarmEmasBuffer.Add(stTechAlarmEMAS);

	return stTechAlarmEMAS;
}

CCM_Tech_Alarm_EA CTechnicalAlarmHandling::StoreToBuffer(itransport::Tech_Alarm_EA _alarm)
{
	CCM_Tech_Alarm_EA stTechAlarmEA;

	stTechAlarmEA = ConvertEATechAlarm(_alarm);

	int res = FindAlarmInBuffer(stTechAlarmEA);
	if (res >= 0)
		sTechAlarmEaBuffer.SetAt(res,stTechAlarmEA);
	else
		sTechAlarmEaBuffer.Add(stTechAlarmEA);

	return stTechAlarmEA;
}

CCM_Tech_Alarm_Itpt CTechnicalAlarmHandling::StoreToBuffer(itransport::Tech_Alarm_Itpt _alarm)
{
	CCM_Tech_Alarm_Itpt stTechAlarmItpt;

	stTechAlarmItpt = ConvertItptTechAlarm(_alarm);

	int res = FindAlarmInBuffer(stTechAlarmItpt);
	if (res >= 0)
		sTechAlarmItptBuffer.SetAt(res,stTechAlarmItpt);
	else
		sTechAlarmItptBuffer.Add(stTechAlarmItpt);

	return stTechAlarmItpt;
}

CCM_Tech_Alarm_JEYE CTechnicalAlarmHandling::StoreToBuffer(itransport::Tech_Alarm_JEYE _alarm)
{
	CCM_Tech_Alarm_JEYE stTechAlarmJEYE;

	stTechAlarmJEYE = ConvertJEYETechAlarm(_alarm);

	int res = FindAlarmInBuffer(stTechAlarmJEYE);

	if (res >= 0) // found
			sTechAlarmJeyeBuffer.SetAt(res,stTechAlarmJEYE);
	 else
			sTechAlarmJeyeBuffer.Add(stTechAlarmJEYE);

     ///////////////////////////////////////////

	return stTechAlarmJEYE;
}

CCM_Tech_Alarm_GLIDE CTechnicalAlarmHandling::StoreToBuffer(itransport::Tech_Alarm_GLIDE _alarm)
{
	CCM_Tech_Alarm_GLIDE stTechAlarmGLIDE;

	stTechAlarmGLIDE = ConvertGlideTechAlarm(_alarm);
//	sTechAlarmGlideBuffer.Add(stTechAlarmGLIDE);
	int res = FindAlarmInBuffer(stTechAlarmGLIDE);

	if (res >= 0) // found in the buffer
			sTechAlarmGlideBuffer.SetAt(res,stTechAlarmGLIDE);
	else
			sTechAlarmGlideBuffer.Add(stTechAlarmGLIDE);

	return stTechAlarmGLIDE;
}

// Version 6.15, bug fixed
CCM_Tech_Alarm_TTDThreshold CTechnicalAlarmHandling::StoreToBuffer(itransport::Tech_Alarm_TTDThreshold _alarm)
{
	//UpdateTTDBuffer(_alarm, ALARM_NEW);  //yxb 11/09/2005
    CCM_Tech_Alarm_TTDThreshold stTechAlarmTTDThreshold;

	stTechAlarmTTDThreshold = ConvertTTDThresholdTechAlarm(_alarm);

//	sTechAlarmTTDThresholdBuffer.Add(stTechAlarmTTDThreshold);

	int res = FindAlarmInBuffer(stTechAlarmTTDThreshold);
		if (res >= 0) // found
			sTechAlarmTTDThresholdBuffer.SetAt(res,stTechAlarmTTDThreshold);
		else
			sTechAlarmTTDThresholdBuffer.Add(stTechAlarmTTDThreshold);

	return stTechAlarmTTDThreshold;
}

long CTechnicalAlarmHandling::GetHistTechAlarms(CString AlarmSource, long StartDate, long EndDate)
{
	if (pFrame->m_pTechAlarmHis ==NULL) return -1;

	CTechAlarmHis* view =
		(CTechAlarmHis*)((pFrame->m_pTechAlarmHis)->GetActiveView());

	itransport::Tech_Alarm_Seq_var Alarm_List;
	itransport::Tech_Alarm_EMAS _EMASval;
	itransport::Tech_Alarm_EA _EAval;
	itransport::Tech_Alarm_JEYE _JEYEval;
	itransport::Tech_Alarm_GLIDE _GLIDEval;
	itransport::Tech_Alarm_TTDThreshold _TTDThresholdval;

	itransport::Tech_Alarm_ST _STval;
	itransport::Tech_Alarm_ERS _ERSval; /* ver ERS */

	BOOL bResult(FALSE);

	CORBA::LongLong startTime, endTime;
	startTime = StartDate;
	startTime = startTime*1000;
	endTime = EndDate;
	endTime = endTime*1000;

	bResult = pCorbaClient->GetHisTechAlarm(AlarmSource, startTime, endTime,Alarm_List.out());

	long nSize = Alarm_List->length();

	if (bResult)
	{
		for (::CORBA::ULong i = 0; i < Alarm_List->length(); i++)
		{
			int alarm_type = Alarm_List[i].class_id;
			switch(alarm_type)
			{
			// emas structure
			case TECH_ALARM_EMAS:
			case TECH_ALARM_CALLIN_EMAS:
			case TECH_ALARM_EMAS_OPE:
			case TECH_ALARM_EMAS_TAC:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_EMASval);
				StoreToHisBuffer(_EMASval);
				break;

			case TECH_ALARM_EA:
			case TECH_ALARM_CALLIN_EA:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_EAval);
				StoreToHisBuffer(_EAval);
				break;

			// glide structure
			case TECH_ALARM_GLIDE:
			case TECH_ALARM_CALLIN_GLIDE:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_GLIDEval);
				StoreToHisBuffer(_GLIDEval);
				break;

          	// ST  structure
			case TECH_ALARM_ST:
            case TECH_ALARM_CALLIN_ST:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_STval);
                StoreToHisBuffer(_STval);
				break;

			/* ver ERS */
			case TECH_ALARM_ERS:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_ERSval);
                StoreToHisBuffer(_ERSval);
				break;

			case TECH_ALARM_CALLIN_TTD:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_TTDThresholdval);
				StoreToHisBuffer(_TTDThresholdval);
				break;

			// JEye  structure, later
			case TECH_ALARM_JEyes:
            case TECH_ALARM_CALLIN_JEYE:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_JEYEval);
				StoreToHisBuffer(_JEYEval);
				break;

			case TECH_ALARM_THRESHOLD:
				itransport::_extract_from_any(Alarm_List[i].tech_alarm_value,
						_TTDThresholdval);
				StoreToHisBuffer(_TTDThresholdval);
			}
		}
	}

	return nSize;
}

void CTechnicalAlarmHandling::StoreToHisBuffer(itransport::Tech_Alarm_EMAS _alarm)
{
	CCM_Tech_Alarm_EMAS stTechAlarmEMAS;

	stTechAlarmEMAS = ConvertEMASTechAlarm(_alarm);

	sHisTechAlarmEmasBuffer.Add(stTechAlarmEMAS);
}

void CTechnicalAlarmHandling::StoreToHisBuffer(itransport::Tech_Alarm_EA _alarm)
{
	CCM_Tech_Alarm_EA stTechAlarmEA;

	stTechAlarmEA = ConvertEATechAlarm(_alarm);

	sHisTechAlarmEaBuffer.Add(stTechAlarmEA);
}

void CTechnicalAlarmHandling::StoreToHisBuffer(itransport::Tech_Alarm_JEYE _alarm)
{
	CCM_Tech_Alarm_JEYE stTechAlarmJEYE;

	stTechAlarmJEYE = ConvertJEYETechAlarm(_alarm);

	sHisTechAlarmJeyeBuffer.Add(stTechAlarmJEYE);
}

void CTechnicalAlarmHandling::StoreToHisBuffer(itransport::Tech_Alarm_GLIDE _alarm)
{
	CCM_Tech_Alarm_GLIDE stTechAlarmGLIDE;

	stTechAlarmGLIDE = ConvertGlideTechAlarm(_alarm);
	sHisTechAlarmGlideBuffer.Add(stTechAlarmGLIDE);
}

void CTechnicalAlarmHandling::StoreToHisBuffer(itransport::Tech_Alarm_TTDThreshold _alarm)
{
	CCM_Tech_Alarm_TTDThreshold iw_alarm;

	iw_alarm = ConvertTTDThresholdTechAlarm(_alarm);

	sHisTechAlarmTTDThresholdBuffer.Add(iw_alarm);
}

long CTechnicalAlarmHandling::DeleteClosedAlarms()
{
	try {
	if (pFrame->m_pTechAlarmView == NULL) return -1;

	((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
			->DeleteClosedAlarms();
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::DeleteClosedAlarms()"), _T("Exception occur"));
	}

	return 1;
}

void CTechnicalAlarmHandling::RefreshGISEqt(CString sEqtID)
{
	sEqtID.TrimRight();

	try
	{
		if (sEqtID.GetLength() == 0) // No Eqt ID
		{
			return;
		}

		GisProtocol::SendGisEqtRefresh stSendGisRefresh;
		stSendGisRefresh.sEqtID = sEqtID;

		if ( pFrame->m_pConnectedSock != NULL)
			pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisRefresh,"");
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::RefreshGISEqt\t"), sEqtID);
	}
}

CCM_Tech_Alarm_GLIDE CTechnicalAlarmHandling::ConvertGlideTechAlarm(itransport::Tech_Alarm_GLIDE _alarm)
{
	CCM_Tech_Alarm_GLIDE stTechAlarmGLIDE;

	stTechAlarmGLIDE.ackDate = _alarm.ackDate/1000;
	stTechAlarmGLIDE.detectDate = _alarm.detectDate/1000;
	stTechAlarmGLIDE.clearDate = _alarm.clearDate/1000;
	stTechAlarmGLIDE.alarm_id = _alarm.alarm_id;
	stTechAlarmGLIDE.alarm_type = _alarm.alarm_type;
	stTechAlarmGLIDE.source_id = _alarm.source_id;
	stTechAlarmGLIDE.node_id = _alarm.node_id;

	stTechAlarmGLIDE.zoneId = _alarm.zoneId;
	stTechAlarmGLIDE.status = _alarm.status;
	stTechAlarmGLIDE.count = _alarm.count;
	stTechAlarmGLIDE.userId = _alarm.userId;
	stTechAlarmGLIDE.glid_userid = _alarm.glid_userid;
	stTechAlarmGLIDE.raw_alarm_id = _alarm.raw_alarm_id;

	stTechAlarmGLIDE.remarks = _alarm.remarks;
	stTechAlarmGLIDE.desc   = _alarm.desc;

	stTechAlarmGLIDE.UMH_send_flag = _alarm.UMH_send_flag;
	stTechAlarmGLIDE.report_time = _alarm.report_time;
	stTechAlarmGLIDE.work_order_priority = _alarm.work_order_priority;
	stTechAlarmGLIDE.reported_failure_class = _alarm.reported_failure_class;
	stTechAlarmGLIDE.UMH_remarks = _alarm.UMH_remarks;
	stTechAlarmGLIDE.reported_by = _alarm.reported_by;

	stTechAlarmGLIDE.caller_name = _alarm.caller_name;
	stTechAlarmGLIDE.caller_contact_no = _alarm.caller_contact_no;
	stTechAlarmGLIDE.caller_time = _alarm.caller_time/1000;
	stTechAlarmGLIDE.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stTechAlarmGLIDE.zoneId >= 157) && (stTechAlarmGLIDE.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stTechAlarmGLIDE.zoneId);
	}

	bool dup = _alarm.dup;
	if (dup == true)
		stTechAlarmGLIDE.sDup     =  _T("D");
	else
		stTechAlarmGLIDE.sDup     =  _T("");

	stTechAlarmGLIDE.frn = _alarm.frn;

	stTechAlarmGLIDE.caller_origin = _alarm.caller_Origin;

	return stTechAlarmGLIDE;
}

// convert the ttd threshold technical
CCM_Tech_Alarm_TTDThreshold CTechnicalAlarmHandling::ConvertTTDThresholdTechAlarm(itransport::Tech_Alarm_TTDThreshold _alarm)
{
	CCM_Tech_Alarm_TTDThreshold stTechAlarmThreshold;

	stTechAlarmThreshold.ackTime = _alarm.ackTime/1000;
	stTechAlarmThreshold.detectDate = _alarm.detectDate/1000;
	stTechAlarmThreshold.clearDate = _alarm.clearDate/1000;
	stTechAlarmThreshold.alarm_id = _alarm.alarm_id;
	stTechAlarmThreshold.userId = _alarm.userId;
	stTechAlarmThreshold.status = _alarm.status;
	stTechAlarmThreshold.equipmentId = _alarm.equipmentId;
	stTechAlarmThreshold.destination = _alarm.destination;
	stTechAlarmThreshold.travelTime = _alarm.travelTime;
	stTechAlarmThreshold.thresholdTime = _alarm.thresholdTime;
    stTechAlarmThreshold.zoneId = _alarm.zoneId;

    stTechAlarmThreshold.UMH_send_flag = _alarm.UMH_send_flag;
	stTechAlarmThreshold.report_time = _alarm.report_time;
	stTechAlarmThreshold.work_order_priority = _alarm.work_order_priority;
	stTechAlarmThreshold.reported_failure_class = _alarm.reported_failure_class;
	stTechAlarmThreshold.remarks = _alarm.remarks;
	stTechAlarmThreshold.reported_by = _alarm.reported_by;

	stTechAlarmThreshold.caller_name = _alarm.caller_name;
	stTechAlarmThreshold.caller_contact_no = _alarm.caller_contact_no;
	stTechAlarmThreshold.caller_time = _alarm.caller_time/1000;
	stTechAlarmThreshold.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stTechAlarmThreshold.zoneId >= 157) && (stTechAlarmThreshold.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stTechAlarmThreshold.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stTechAlarmThreshold.sDup     =  _T("D");
	else
		stTechAlarmThreshold.sDup     =  _T("");

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	stTechAlarmThreshold.caller_origin = _alarm.caller_Origin;

	return stTechAlarmThreshold;
}

CCM_Tech_Alarm_EMAS  CTechnicalAlarmHandling::ConvertEMASTechAlarm(itransport::Tech_Alarm_EMAS _alarm)
{
	CCM_Tech_Alarm_EMAS stTechAlarmEMAS;
	stTechAlarmEMAS.ackDate = _alarm.ackDate/1000;
	stTechAlarmEMAS.detectDate = _alarm.detectDate/1000;
	stTechAlarmEMAS.clearDate = _alarm.clearDate/1000;
	stTechAlarmEMAS.alarm_id = _alarm.alarm_id;
	stTechAlarmEMAS.alarmCode = _alarm.alarmCode;
	stTechAlarmEMAS.userId = _alarm.userId;
	stTechAlarmEMAS.zoneId = _alarm.zoneId;
	stTechAlarmEMAS.status = _alarm.status;
	stTechAlarmEMAS.equipmentId = _alarm.equipmentId;
	stTechAlarmEMAS.freeText = _alarm.freeText;
	stTechAlarmEMAS.desc     = _alarm.desc;

	stTechAlarmEMAS.UMH_send_flag = _alarm.UMH_send_flag;
	stTechAlarmEMAS.report_time = _alarm.report_time;
	stTechAlarmEMAS.work_order_priority = _alarm.work_order_priority;
	stTechAlarmEMAS.reported_failure_class = _alarm.reported_failure_class;
	stTechAlarmEMAS.remarks = _alarm.remarks;
	stTechAlarmEMAS.reported_by = _alarm.reported_by;

	stTechAlarmEMAS.caller_name = _alarm.caller_name;
	stTechAlarmEMAS.caller_contact_no = _alarm.caller_contact_no;
	stTechAlarmEMAS.caller_time = _alarm.caller_time/1000;
	stTechAlarmEMAS.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stTechAlarmEMAS.zoneId >= 157) && (stTechAlarmEMAS.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stTechAlarmEMAS.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stTechAlarmEMAS.sDup     =  _T("D");
	else
		stTechAlarmEMAS.sDup     =  _T("");

	stTechAlarmEMAS.caller_origin = _alarm.caller_Origin;

	return stTechAlarmEMAS;
}

CCM_Tech_Alarm_EA  CTechnicalAlarmHandling::ConvertEATechAlarm(itransport::Tech_Alarm_EA _alarm)
{
	CCM_Tech_Alarm_EA stTechAlarmEa;
	stTechAlarmEa.alarm_id    = _alarm.alarmID;
	stTechAlarmEa.equipmentId = _alarm.equipID;
	stTechAlarmEa.alarmCode   = StringUtil::toString(_alarm.alarmCode);
	stTechAlarmEa.detectDate  = _alarm.detTime/1000;
	stTechAlarmEa.ackDate     = _alarm.ackDate/1000;
	stTechAlarmEa.clearDate   = _alarm.clearDate/1000;
	stTechAlarmEa.status      = ConvertEaStatus((short)_alarm.status);
	stTechAlarmEa.desc        = _alarm.desc;
	//stTechAlarmEa.reported_failure_class = EquipIdParser::GetEaEquipType(stTechAlarmEa.equipmentId);
	stTechAlarmEa.zoneId = _alarm.zoneId;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stTechAlarmEa.zoneId >= 157) && (stTechAlarmEa.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stTechAlarmEa.zoneId);
	}

	//For UMH use
	stTechAlarmEa.reported_failure_class = _alarm.reported_failure_class;
	stTechAlarmEa.problem_code = _alarm.problem_code;
	stTechAlarmEa.UMH_send_flag       = _alarm.UMH_send_flag;
	stTechAlarmEa.report_time         = _alarm.report_time;
	stTechAlarmEa.work_order_priority = _alarm.work_order_priority;

	stTechAlarmEa.remarks     = _alarm.remarks;
	stTechAlarmEa.reported_by = _alarm.reported_by;

	stTechAlarmEa.caller_name       = _alarm.caller_name;
	stTechAlarmEa.caller_contact_no = _alarm.caller_contact_no;
	stTechAlarmEa.caller_time       = _alarm.caller_time/1000;
	stTechAlarmEa.cso_name          = _alarm.cso_name;

	return stTechAlarmEa;
}

CCM_Tech_Alarm_Itpt  CTechnicalAlarmHandling::ConvertItptTechAlarm(itransport::Tech_Alarm_Itpt _alarm)
{
	CCM_Tech_Alarm_Itpt stTechAlarmItpt;
	stTechAlarmItpt.alarm_id    = _alarm.alarmID;
	stTechAlarmItpt.equipmentId = _alarm.equipID;
	stTechAlarmItpt.alarmCode   = StringUtil::toString(_alarm.alarmCode);
	stTechAlarmItpt.detectDate  = _alarm.detTime/1000;
	stTechAlarmItpt.ackDate     = _alarm.ackDate/1000;
	stTechAlarmItpt.clearDate   = _alarm.clearDate/1000;
	stTechAlarmItpt.status      = _alarm.status;
	stTechAlarmItpt.desc        = _alarm.desc;
	stTechAlarmItpt.zoneId = _alarm.zoneId;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stTechAlarmItpt.zoneId >= 157) && (stTechAlarmItpt.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stTechAlarmItpt.zoneId);
	}

	//For UMH use
	stTechAlarmItpt.reported_failure_class = _alarm.reported_failure_class;
	stTechAlarmItpt.problem_code = _alarm.problem_code;
	stTechAlarmItpt.UMH_send_flag       = _alarm.UMH_send_flag;
	stTechAlarmItpt.report_time         = _alarm.report_time;
	stTechAlarmItpt.work_order_priority = _alarm.work_order_priority;

	stTechAlarmItpt.remarks     = _alarm.remarks;
	stTechAlarmItpt.reported_by = _alarm.reported_by;

	stTechAlarmItpt.caller_name       = _alarm.caller_name;
	stTechAlarmItpt.caller_contact_no = _alarm.caller_contact_no;
	stTechAlarmItpt.caller_time       = _alarm.caller_time/1000;
	stTechAlarmItpt.cso_name          = _alarm.cso_name;

	return stTechAlarmItpt;
}

CCM_Tech_Alarm_JEYE  CTechnicalAlarmHandling::ConvertJEYETechAlarm(itransport::Tech_Alarm_JEYE _alarm)
{
	CCM_Tech_Alarm_JEYE stTechAlarmJEYE;
	stTechAlarmJEYE.ackDate = _alarm.ackDate/1000;
	stTechAlarmJEYE.detectDate = _alarm.detectDate/1000;
	stTechAlarmJEYE.clearDate = _alarm.clearDate/1000;
	stTechAlarmJEYE.alarm_id = _alarm.alarm_id;

	stTechAlarmJEYE.userId = _alarm.userId;
	stTechAlarmJEYE.zoneId = _alarm.zoneId;
	stTechAlarmJEYE.status = _alarm.status;
	stTechAlarmJEYE.equipmentId = _alarm.equipment_code;

	stTechAlarmJEYE.desc     = _alarm.desc;

	stTechAlarmJEYE.failure_class =_alarm.failure_class;
    stTechAlarmJEYE.problem_code = _alarm.problem_code;
    stTechAlarmJEYE.eqt_attribute = _alarm.eqt_attribute;

	stTechAlarmJEYE.UMH_send_flag = _alarm.UMH_send_flag;
	stTechAlarmJEYE.report_time = _alarm.report_time;
	stTechAlarmJEYE.work_order_priority = _alarm.work_order_priority;
	stTechAlarmJEYE.reported_failure_class = _alarm.reported_failure_class;
	stTechAlarmJEYE.remarks = _alarm.remarks;
	stTechAlarmJEYE.reported_by = _alarm.reported_by;

	stTechAlarmJEYE.caller_name = _alarm.caller_name;
	stTechAlarmJEYE.caller_contact_no = _alarm.caller_contact_no;
	stTechAlarmJEYE.caller_time = _alarm.caller_time/1000;
	stTechAlarmJEYE.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stTechAlarmJEYE.zoneId >= 157) && (stTechAlarmJEYE.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stTechAlarmJEYE.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stTechAlarmJEYE.sDup     =  _T("D");
	else
		stTechAlarmJEYE.sDup     =  _T("");

	stTechAlarmJEYE.caller_origin = _alarm.caller_Origin;

	return stTechAlarmJEYE;
}

void CTechnicalAlarmHandling::ReloadTechAlarm()
{
	try
	{
		if (pFrame->m_pTechAlarmView != NULL)
		{
			((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
				->ReloadTechAlarm();
		}

		if (pFrame->m_pReadingView != NULL)
		{
			((CReadingView*) ((pFrame->m_pReadingView)->GetActiveView()))
				->ReloadReadingAlarm();
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReloadTechAlarm()"), _T(""));
	}
}

void CTechnicalAlarmHandling::ClearHisBuffer()
{
	sHisTechAlarmSTBuffer.RemoveAll();
	sHisTechAlarmERSBuffer.RemoveAll();
	sHisTechAlarmGlideBuffer.RemoveAll();
	sHisTechAlarmEmasBuffer.RemoveAll();
	sHisTechAlarmEaBuffer.RemoveAll();
	sHisTechAlarmItptBuffer.RemoveAll();
	sHisTechAlarmTTDThresholdBuffer.RemoveAll();
    sHisTechAlarmJeyeBuffer.RemoveAll();
}

CCM_Tech_Alarm_TTDThreshold CTechnicalAlarmHandling::UpdateTTDBuffer(itransport::Tech_Alarm_TTDThreshold _alarm, ALARM_ACTION action)
{
	CCM_Tech_Alarm_TTDThreshold stTechAlarmThreshold;

	stTechAlarmThreshold = ConvertTTDThresholdTechAlarm(_alarm);

	int nSize = sTechAlarmTTDThresholdBuffer.GetSize();
	int i(-1);

	switch(action)
	{
	case ALARM_NEW:
		sTechAlarmTTDThresholdBuffer.Add(stTechAlarmThreshold);
		break;
	case ALARM_REPLACE:
		for (i=0; i<nSize; i++)
		{
			if (sTechAlarmTTDThresholdBuffer[i].alarm_id == stTechAlarmThreshold.alarm_id)
			{
				sTechAlarmTTDThresholdBuffer.SetAt(i,stTechAlarmThreshold);
				break;
			}
		}
		break;
	case ALARM_DELETE:
		for (i=0; i<nSize; i++)
		{
			if (sTechAlarmTTDThresholdBuffer[i].alarm_id == stTechAlarmThreshold.alarm_id)
			{
				sTechAlarmTTDThresholdBuffer.RemoveAt(i);
				break;
			}
		}

		break;
	}

	return stTechAlarmThreshold;
}

// If UMH Alarm Sent successfully,
void CTechnicalAlarmHandling::UMH_Send_EMAS_Success(itransport::String_Array_var _val)
{
	//step 1, update the buffer first.
	if (_val == NULL)
		return;

	try {
		int nLen = _val->length();
		CString alarm_id;

		for (CORBA::ULong i=0; i<nLen; i++)
		{
			alarm_id = _val[i];
			UpdateEMASBufferFromUMH(alarm_id, _T("S"));
		}

	//step 2, update the GUI.
		    UpdateTechAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::UMH_Send_JEYE_Success"), "");
		return;
	}
}

void CTechnicalAlarmHandling::UMH_Send_EA_Success(itransport::String_Array_var _val)
{
	//step 1, update the buffer first.
	if (_val == NULL)
		return;

	try {
		int nLen = _val->length();
		CString alarm_id;

		for (CORBA::ULong i=0; i<nLen; i++)
		{
			alarm_id = _val[i];
			UpdateEABufferFromUMH(alarm_id, _T("S"));
		}

	//step 2, update the GUI.
		    UpdateTechAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::UMH_Send_JEYE_Success"), "");
		return;
	}
}

void CTechnicalAlarmHandling::UMH_Send_JEYE_Success(itransport::String_Array_var _val)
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
			UpdateJEYEBufferFromUMH(alarm_id, _T("S"));
		}

	//step 2, update the GUI.
		    UpdateTechAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::UMH_Send_JEYE_Success"), "");
		return;
	}
}

void CTechnicalAlarmHandling::UMH_Send_GLIDE_Success(itransport::String_Array_var _val)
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
			UpdateGLIDEBufferFromUMH(alarm_id, _T("S"));
		}

	//step 2, update the GUI.
		UpdateTechAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::UMH_Send_GLIDE_Success"), "");
		return;
	}
}

void CTechnicalAlarmHandling::UMH_Send_Failed(itransport::String_Array_var _val)
{
	//step 1, update the buffer first.
	if (_val == NULL)
		return;

	try{
		int nLen = _val->length();
		CString alarm_id, first_two_chars;

		for (CORBA::ULong i=0; i<nLen; i++)
		{
			alarm_id = _val[i];
			first_two_chars = alarm_id.Left(2);

			if (first_two_chars.CompareNoCase("EM") == 0) // EMAS alarm
				//Update EMAS Alarm Buffer
			{
				UpdateEMASBufferFromUMH(alarm_id, _T("F"));
			}
			if (first_two_chars.CompareNoCase("GL") == 0) // GLIDE alarm
				//Update GLIDE Alarm Buffer
			{
				UpdateGLIDEBufferFromUMH(alarm_id, _T("F"));
			}

         	if (first_two_chars.CompareNoCase("JE") == 0) // JEYE alarm
				//Update JEYE Alarm Buffer
			{
				UpdateJEYEBufferFromUMH(alarm_id, _T("F"));
			}

			if (first_two_chars.CompareNoCase("CI") == 0) // Call in
			{
				UpdateEMASBufferFromUMH(alarm_id, _T("S"));
				UpdateGLIDEBufferFromUMH(alarm_id, _T("S"));

                UpdateJEYEBufferFromUMH(alarm_id, _T("S"));
			}
		}

	//step 2, update the GUI.
		UpdateTechAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::UMH_Send_Failed"), "");
		return;
	}
}

void CTechnicalAlarmHandling::UMH_Send_Wait(CString alarm_id)
{
	try{
		CString first_two_chars;

		first_two_chars = alarm_id.Left(2);

		if (first_two_chars.CompareNoCase("EM") == 0) // EMAS alarm
		{
			UpdateEMASBufferFromUMH(alarm_id, _T("F"));
		}

		if (first_two_chars.CompareNoCase("EA") == 0) // EA alarm
		{
			UpdateEABufferFromUMH(alarm_id, _T("F"));
		}

		if (first_two_chars.CompareNoCase("GL") == 0) // GLIDE alarm
		{
			UpdateGLIDEBufferFromUMH(alarm_id, _T("F"));
		}

		if (first_two_chars.CompareNoCase("JE") == 0) // JEYE alarm
		{
			UpdateJEYEBufferFromUMH(alarm_id, _T("F"));
		}

		if (first_two_chars.CompareNoCase("CI") == 0) // Call in
		{
			UpdateEMASBufferFromUMH(alarm_id, _T("S"));
			UpdateGLIDEBufferFromUMH(alarm_id, _T("S"));

            UpdateJEYEBufferFromUMH(alarm_id, _T("S"));
		}

		//step 2, update the GUI.
		UpdateTechAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::UMH_Send_Wait"), "");
		return;
	}
}

// Update the EMAS Buffer from UMH
void CTechnicalAlarmHandling::UpdateEMASBufferFromUMH(CString alarm_id, CString sState)
{
	int nSize = sTechAlarmEmasBuffer.GetSize();

	for (int i=0; i<nSize;i++)
	{
		if (sTechAlarmEmasBuffer.ElementAt(i).alarm_id == alarm_id)
		{
			sTechAlarmEmasBuffer.ElementAt(i).UMH_send_flag = sState;
			break;
		}
	}
}

void CTechnicalAlarmHandling::UpdateEABufferFromUMH(CString alarm_id, CString sState)
{
	int nSize = sTechAlarmEaBuffer.GetSize();

	for (int i=0; i<nSize;i++)
	{
		if (sTechAlarmEaBuffer.ElementAt(i).alarm_id == alarm_id)
		{
			sTechAlarmEaBuffer.ElementAt(i).UMH_send_flag = sState;
			break;
		}
	}
}

// Update the Jeye Buffer from UMH  Jeye3 01/12/2005
void CTechnicalAlarmHandling::UpdateJEYEBufferFromUMH(CString alarm_id, CString sState)
{
	int nSize = sTechAlarmJeyeBuffer.GetSize();

	for (int i=0; i<nSize;i++)
	{
		if (sTechAlarmJeyeBuffer.ElementAt(i).alarm_id == alarm_id)
		{
			sTechAlarmJeyeBuffer.ElementAt(i).UMH_send_flag = sState;
			break;
		}
	}
}

//Update the GLIDE Buffer from UMH
void CTechnicalAlarmHandling::UpdateGLIDEBufferFromUMH(CString alarm_id, CString sState)
{
	int nSize = sTechAlarmGlideBuffer.GetSize();

	for (int i=0; i<nSize;i++)
	{
		if (sTechAlarmGlideBuffer.ElementAt(i).alarm_id == alarm_id)
		{
			sTechAlarmGlideBuffer.ElementAt(i).UMH_send_flag = sState;
			break;
		}
	}
}

void CTechnicalAlarmHandling::UpdateTechAlarmListFromUMH(CString alarm_id, CString sState)
{
	if (pFrame->m_pTechAlarmView ==NULL)
		return ;

	CTechAlarmView* view =
		(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

	view->UpdateTechAlarmListFromUMH(alarm_id, sState);
}

// duplicate method, no need any more
void CTechnicalAlarmHandling::UMHCallinFalse(CString alarm_id)
{
}

// duplicate method, no need any more
void CTechnicalAlarmHandling::UMHCallinClose(CString alarm_id)
{
}

// set the alarm status from e->n
void CTechnicalAlarmHandling::UMH_Alarm_Send_Cancel(CString alarm_id)
{
	try{
		CString first_two_chars;

		first_two_chars = alarm_id.Left(2);
        CString first_3_chars = alarm_id.Left(3);

		if (first_two_chars.CompareNoCase("EM") == 0) // EMAS alarm
		{
			UpdateEMASBufferFromUMH(alarm_id, _T("N"));
		}
		if (first_two_chars.CompareNoCase("EA") == 0) // EA alarm
		{
			UpdateEABufferFromUMH(alarm_id, _T("N"));
		}
		if (first_two_chars.CompareNoCase("GL") == 0) // GLIDE alarm
		{
			UpdateGLIDEBufferFromUMH(alarm_id, _T("N"));
		}

		if (first_two_chars.CompareNoCase("JE") == 0) // JEYE alarm
		{
			UpdateJEYEBufferFromUMH(alarm_id, _T("N"));
		}

		if (first_3_chars.CompareNoCase("FCT") == 0) // ST alarm
		{
			UpdateSTBufferFromUMH(alarm_id, _T("N"));
		}
		if (first_3_chars.CompareNoCase("WVT") == 0) // WVT alarm    WangDa added for WVT version
		{
			UpdateSTBufferFromUMH(alarm_id, _T("N"));
		}
		if (first_3_chars.CompareNoCase("SGT") == 0) // SGT alarm    Zhenbiao added for SGT version
		{
			UpdateSTBufferFromUMH(alarm_id, _T("N"));
		}
		if (first_two_chars.CompareNoCase("CI") == 0) // Call in
		{
			UpdateEMASBufferFromUMH(alarm_id, _T("N"));
			UpdateEABufferFromUMH(alarm_id, _T("N"));
			UpdateGLIDEBufferFromUMH(alarm_id, _T("N"));
            UpdateJEYEBufferFromUMH(alarm_id, _T("N"));
			UpdateSTBufferFromUMH(alarm_id, _T("N"));
		}

		//step 2, update the GUI.
		UpdateTechAlarmListFromUMH(alarm_id, _T("N"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::UMH_Send_Success"), "");
		return;
	}
}

int CTechnicalAlarmHandling::FindAlarmInBuffer(CCM_Tech_Alarm_GLIDE _alarm)
{
	int nSize = sTechAlarmGlideBuffer.GetSize();

	int nSel(-1);

	for (int i=0; i<nSize; i++)
	{
		if (sTechAlarmGlideBuffer[i].alarm_id == _alarm.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	return nSel;
}

int CTechnicalAlarmHandling::FindAlarmInBuffer(CCM_Tech_Alarm_EMAS _alarm)
{
	int nSize = sTechAlarmEmasBuffer.GetSize();

	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (sTechAlarmEmasBuffer[i].alarm_id == _alarm.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	return nSel;
}

int CTechnicalAlarmHandling::FindAlarmInBuffer(CCM_Tech_Alarm_EA _alarm)
{
	int nSize = sTechAlarmEaBuffer.GetSize();

	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (sTechAlarmEaBuffer[i].alarm_id == _alarm.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	return nSel;
}

int CTechnicalAlarmHandling::FindAlarmInBuffer(CCM_Tech_Alarm_Itpt _alarm)
{
	int nSize = sTechAlarmItptBuffer.GetSize();

	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (sTechAlarmItptBuffer[i].alarm_id == _alarm.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	return nSel;
}

int CTechnicalAlarmHandling::FindAlarmInBuffer(CCM_Tech_Alarm_JEYE _alarm)
{
	int nSize = sTechAlarmJeyeBuffer.GetSize();

	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (sTechAlarmJeyeBuffer[i].alarm_id == _alarm.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	return nSel;
}

int CTechnicalAlarmHandling::FindAlarmInBuffer(CCM_Tech_Alarm_TTDThreshold _alarm)
{
	int nSize = sTechAlarmTTDThresholdBuffer.GetSize();

	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (sTechAlarmTTDThresholdBuffer[i].alarm_id == _alarm.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	return nSel;
}

void CTechnicalAlarmHandling::UpdateTTDThresholdBufferFromUMH(CString alarm_id, CString sState)
{
	int nSize = sTechAlarmTTDThresholdBuffer.GetSize();

	for (int i=0; i<nSize;i++)
	{
		if (sTechAlarmTTDThresholdBuffer.ElementAt(i).alarm_id == alarm_id)
		{
			sTechAlarmTTDThresholdBuffer.ElementAt(i).UMH_send_flag = sState;
			break;
		}
	}
}

//////////////////////New Short Tunnel  Function  Start/////////////////////////////////////////////////////////////////////////
void CTechnicalAlarmHandling::RefreshGISEqt_ST(itransport::Tech_Alarm_ST _alarm)
{
	CString sEqtID =_alarm.equipmentId;
	CString sAlarmCode = _alarm.alarmCode;
	try
	{
		if (sEqtID.GetLength() == 0) // No Eqt ID
		{
			return;
		}

		GisProtocol::SendGisEqtRefresh stSendGisRefresh;
		stSendGisRefresh.sEqtID = sEqtID;

		 // 0-NODE, 1-CONN
		if (sAlarmCode.CompareNoCase("NMS-COM-ERR") == 0)
	    	stSendGisRefresh.sNode = "1";
		else
            stSendGisRefresh.sNode = "0";

		if ( pFrame->m_pConnectedSock != NULL)
			pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisRefresh,"FCT_Channel");
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::RefreshGISEqt_ST\t"), sEqtID);
	}
}

long CTechnicalAlarmHandling::NewTechnicalAlarm(itransport::Tech_Alarm_ST _alarm)
{
	// Trigger Beacon
	CIWErrorLog log;
	CString sMsg;

	try{
		CString str;
		CCM_Tech_Alarm_ST stTechAlarmST;
		try{
			stTechAlarmST = StoreToBuffer(_alarm);
			log.InsertLog("NewTechnicalAlarm","StoreToBuffer","Success");
		}

		catch  (...)
		{
			sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
			log.InsertExceptionError("StoreToBuffer:  ", sMsg);
		}
		str=_alarm.equipmentId;

		RefreshGISEqt_ST(_alarm);

		pFrame->SetAlarm(true);
		if (pFrame->m_pTechAlarmView!= NULL)
		{
			try{
				log.InsertLog("NewTechnicalAlarm","FilterSTItem","Success");
				((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterSTItem(stTechAlarmST);
			}

			catch  (...)
			{
				sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
				log.InsertExceptionError("FilterSTItem:  ", sMsg);
			}
		}
	}

	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
		log.InsertExceptionError("NewTechnicalAlarm(itransport::Tech_Alarm_ST _alarm) ",sMsg);
	}
	return 1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmSTAck(const char* _alarm_id, long ack_date, const char * status)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		// Find the Alarm in the buffer, and give the ack date value.
		int nArrayCount =sTechAlarmSTBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmSTBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmSTBuffer[i].ackDate = ack_date;
				sTechAlarmSTBuffer[i].status = status;
				break;
			}
		}

		if(pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToAck( _alarm_id, ack_date,status);
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Ack Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(ack_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmSTAck"), sMsg);
	}
	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmSTWithoutAck(const char* _alarm_id, long clear_date, const char* status)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		int nArrayCount =sTechAlarmSTBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmSTBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmSTBuffer[i].clearDate = clear_date;
				break;
			}
		}

		if (pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusWithoutAck( _alarm_id, clear_date, status);
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(clear_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmSTWithoutAck"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::ReplaceSTTechnicalAlarm(itransport::Tech_Alarm_ST _alarm)
{
	try
	{
		CCM_Tech_Alarm_ST stTechAlarmST;

		stTechAlarmST = ConvertSTTechAlarm(_alarm);
		int res = FindAlarmInBuffer(stTechAlarmST);
		if (res >= 0) // found
			sTechAlarmSTBuffer.SetAt(res,stTechAlarmST);
		else
			sTechAlarmSTBuffer.Add(stTechAlarmST);

		if (pFrame->m_pTechAlarmView!= NULL)
			((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterSTItem(stTechAlarmST);

		CString str;
		str=_alarm.equipmentId;

		RefreshGISEqt_ST(_alarm);

		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReplaceSTTechnicalAlarm"), sMsg);
	}

	return -1;
}

//version 6.15 bug fixed
CCM_Tech_Alarm_ST CTechnicalAlarmHandling::StoreToBuffer(itransport::Tech_Alarm_ST _alarm)
{
	CCM_Tech_Alarm_ST stTechAlarmST;

	stTechAlarmST = ConvertSTTechAlarm(_alarm);

	//sTechAlarmSTBuffer.Add(stTechAlarmST);

	int res = FindAlarmInBuffer(stTechAlarmST);
		if (res >= 0) // found
			sTechAlarmSTBuffer.SetAt(res,stTechAlarmST);
		else
			sTechAlarmSTBuffer.Add(stTechAlarmST);
     /////////////////////

	return stTechAlarmST;
}

void CTechnicalAlarmHandling::StoreToHisBuffer(itransport::Tech_Alarm_ST _alarm)
{
	CCM_Tech_Alarm_ST stTechAlarmST;
	
	stTechAlarmST = ConvertSTTechAlarm(_alarm);

	sHisTechAlarmSTBuffer.Add(stTechAlarmST);
}

CCM_Tech_Alarm_ST  CTechnicalAlarmHandling::ConvertSTTechAlarm(itransport::Tech_Alarm_ST _alarm)
{
	CCM_Tech_Alarm_ST stTechAlarmST;
	stTechAlarmST.ackDate = _alarm.ackDate/1000;
	stTechAlarmST.detectDate = _alarm.detectDate/1000;
	stTechAlarmST.clearDate = _alarm.clearDate/1000;
	stTechAlarmST.alarm_id = _alarm.alarm_id;
	stTechAlarmST.source = "ST";
	stTechAlarmST.userId = _alarm.userId;
	stTechAlarmST.zoneId = _alarm.zoneId;
	stTechAlarmST.status = _alarm.status;
	stTechAlarmST.equipmentId = _alarm.equipmentId;
	stTechAlarmST.alarmCode = _alarm.alarmCode;

	stTechAlarmST.desc     = _alarm.desc;

	stTechAlarmST.failure_class =_alarm.failure_class;
    stTechAlarmST.problem_code = _alarm.problem_code;

	stTechAlarmST.UMH_send_flag = _alarm.UMH_send_flag;
	stTechAlarmST.report_time = _alarm.report_time;
	stTechAlarmST.work_order_priority = _alarm.work_order_priority;
	stTechAlarmST.reported_failure_class = _alarm.reported_failure_class;
	stTechAlarmST.remarks = _alarm.remarks;
	stTechAlarmST.reported_by = _alarm.reported_by;

	stTechAlarmST.caller_name = _alarm.caller_name;
	stTechAlarmST.caller_contact_no = _alarm.caller_contact_no;
	stTechAlarmST.caller_time = _alarm.caller_time/1000;
	stTechAlarmST.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stTechAlarmST.zoneId >= 157) && (stTechAlarmST.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stTechAlarmST.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stTechAlarmST.sDup     =  _T("D");
	else
		stTechAlarmST.sDup     =  _T("");

	stTechAlarmST.caller_origin = _alarm.caller_Origin;

	return stTechAlarmST;
}

void CTechnicalAlarmHandling::UMH_Send_ST_Success(itransport::String_Array_var _val)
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
		    UpdateTechAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::UMH_Send_ST_Success"), "");
		return;
	}
}

void CTechnicalAlarmHandling::UMH_Send_TTDThreshold_Success(itransport::String_Array_var _val)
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
			UpdateTTDThresholdBufferFromUMH(alarm_id, _T("S"));
		}

	//step 2, update the GUI.
		    UpdateTechAlarmListFromUMH(alarm_id, _T("S"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::UMH_Send_TTD_Success"), "");
		return;
	}
}

void CTechnicalAlarmHandling::UpdateSTBufferFromUMH(CString alarm_id, CString sState)
{
	int nSize = sTechAlarmSTBuffer.GetSize();

	for (int i=0; i<nSize;i++)
	{
		if (sTechAlarmSTBuffer.ElementAt(i).alarm_id == alarm_id)
		{
			sTechAlarmSTBuffer.ElementAt(i).UMH_send_flag = sState;
			break;
		}
	}
}

int CTechnicalAlarmHandling::FindAlarmInBuffer(CCM_Tech_Alarm_ST _alarm)
{
	int nSize = sTechAlarmSTBuffer.GetSize();

	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (sTechAlarmSTBuffer[i].alarm_id == _alarm.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	return nSel;
}

long CTechnicalAlarmHandling::CloseAlarm(itransport::Tech_Alarm_ST _alarm)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL)
			return -1;

		int nBufSize = sTechAlarmSTBuffer.GetSize();

		for (int i=0; i<nBufSize; i++)
		{
			if (sTechAlarmSTBuffer[i].alarm_id == _alarm.alarm_id)
			{
				sTechAlarmSTBuffer[i].clearDate = _alarm.clearDate/1000;
				sTechAlarmSTBuffer[i].status  = _alarm.status;
				break;
			}
		}

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToClose( _alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);

		CString str;
		str =  _alarm.equipmentId;

		RefreshGISEqt_ST(_alarm); 	/* Notify GIS to refresh the equipment status */

		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T(" CTechnicalAlarmHandling::CloseAlarm"), sMsg);
	}

	return -1;
}

//////////////////////New Short Tunnel  Function  End//////////////////////////////////////////////////////

////////////////////////////////////////////////////////////////////////////////////
//                     ver ERS - ERS Technical Alarm Function                     //
////////////////////////////////////////////////////////////////////////////////////

void CTechnicalAlarmHandling::RefreshGISEqt_ERS(itransport::Tech_Alarm_ERS _alarm)
{
	CString sEqtID =_alarm.equipmentId;
	CString sAlarmCode = _alarm.alarmCode;
	try
	{
		if (sEqtID.GetLength() == 0) // No Eqt ID
		{
			return;
		}

		GisProtocol::SendGisEqtRefresh stSendGisRefresh;
		stSendGisRefresh.sEqtID = sEqtID;

		if ( pFrame->m_pConnectedSock != NULL)
			pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisRefresh,"ERS_Channel");
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::RefreshGISEqt_ERS\t"), sEqtID);
	}
}

long CTechnicalAlarmHandling::NewTechnicalAlarm(itransport::Tech_Alarm_ERS _alarm)
{
	// Trigger Beacon
	CString sMsg;

	try{
		CString str;
		CCM_Tech_Alarm_ERS stTechAlarmERS;
		try{
			stTechAlarmERS = StoreToBuffer(_alarm);
		}

		catch  (...)
		{
			sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
			log.InsertExceptionError("StoreToBuffer:  ", sMsg);
		}
		str=_alarm.equipmentId;

		RefreshGISEqt(str);//

		pFrame->SetAlarm(true);
		if (pFrame->m_pTechAlarmView!= NULL)
		{
			try{
				((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterERSItem(stTechAlarmERS);
			}

			catch  (...)
			{
				sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
				log.InsertExceptionError("FilterERSItem:  ", sMsg);
			}
		}
	}

	catch(...)
	{
		sMsg.Format("Alarm ID:\t%s\tStatus:\t%s",_alarm.alarm_id, _alarm.status);
		log.InsertExceptionError("NewTechnicalAlarm(itransport::Tech_Alarm_ERS _alarm) ",sMsg);
	}
	return 1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmERSAck(const char* _alarm_id, long ack_date, const char * status)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL) return -1;

		// Find the Alarm in the buffer, and give the ack date value.
		int nArrayCount =sTechAlarmERSBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmERSBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmERSBuffer[i].ackDate = ack_date;
				sTechAlarmERSBuffer[i].status = status;
				break;
			}
		}

		if(pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToAck( _alarm_id, ack_date,status);
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Ack Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(ack_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmERSAck"), sMsg);
	}
	return -1;
}

long CTechnicalAlarmHandling::ReplaceERSTechnicalAlarm(itransport::Tech_Alarm_ERS _alarm)
{
	try
	{
		CCM_Tech_Alarm_ERS stTechAlarmERS;

		stTechAlarmERS = ConvertERSTechAlarm(_alarm);
		int res = FindAlarmInBuffer(stTechAlarmERS);
		if (res >= 0) // found
			sTechAlarmERSBuffer.SetAt(res,stTechAlarmERS);
		else
			sTechAlarmERSBuffer.Add(stTechAlarmERS);

		if (pFrame->m_pTechAlarmView!= NULL)
			((CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView()))
					->FilterERSItem(stTechAlarmERS);

		CString str;
		str=_alarm.equipmentId;

		RefreshGISEqt_ERS(_alarm); /* Notify GIS to refresh the equipment status */

		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReplaceERSTechnicalAlarm"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::ReceiveTechAlarmERSWithoutAck(const char* _alarm_id, long clear_date, const char* status)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL)
			return -1;

		int nArrayCount =sTechAlarmERSBuffer.GetSize();

		for (int i=0; i<nArrayCount; i++)
		{
			if (sTechAlarmERSBuffer[i].alarm_id == _alarm_id)
			{
				sTechAlarmERSBuffer[i].clearDate = clear_date;
				break;
			}
		}

		if (pFrame->m_pTechAlarmView == NULL)
			return -1;

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusWithoutAck( _alarm_id, clear_date, status);
		return 1;
	}
	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm_id,
			CMappingBuffer::ConvertIRTimeToString(clear_date),
			status);
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReceiveTechAlarmERSWithoutAck"), sMsg);
	}

	return -1;
}

long CTechnicalAlarmHandling::CloseAlarm(itransport::Tech_Alarm_ERS _alarm)
{
	try{
		if (pFrame->m_pTechAlarmView ==NULL)
			return -1;

		int nBufSize = sTechAlarmERSBuffer.GetSize();

		for (int i=0; i<nBufSize; i++)
		{
			if (sTechAlarmERSBuffer[i].alarm_id == _alarm.alarm_id)
			{
				sTechAlarmERSBuffer[i].clearDate = _alarm.clearDate/1000;
				sTechAlarmERSBuffer[i].status  = _alarm.status;
				break;
			}
		}

		CTechAlarmView* view =
			(CTechAlarmView*)((pFrame->m_pTechAlarmView)->GetActiveView());

		view->StatusToClose( _alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);

		CString str;
		str =  _alarm.equipmentId;

	    RefreshGISEqt_ERS(_alarm); 	/* Notify GIS to refresh the equipment status */

		return 1;
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("Alarm ID: %s, Clear Time: %s, Status: %s", _alarm.alarm_id,
			CMappingBuffer::ConvertIRTimeToString(_alarm.clearDate/1000),
			_alarm.status);
		log.InsertExceptionError(_T(" CTechnicalAlarmHandling::CloseAlarm(ERS)"), sMsg);
	}

	return -1;
}

CCM_Tech_Alarm_ERS  CTechnicalAlarmHandling::ConvertERSTechAlarm(itransport::Tech_Alarm_ERS _alarm)
{
	CCM_Tech_Alarm_ERS stTechAlarmERS;
	stTechAlarmERS.ackDate = _alarm.ackDate/1000;
	stTechAlarmERS.detectDate = _alarm.detectDate/1000;
	stTechAlarmERS.clearDate = _alarm.clearDate/1000;
	stTechAlarmERS.alarm_id = _alarm.alarm_id;

	stTechAlarmERS.userId = _alarm.userId;
	stTechAlarmERS.zoneId = _alarm.zoneId;
	stTechAlarmERS.status = _alarm.status;
	stTechAlarmERS.equipmentId = _alarm.equipmentId;
	stTechAlarmERS.alarmCode = _alarm.alarmCode;

	stTechAlarmERS.desc     = _alarm.desc;

	stTechAlarmERS.failure_class =_alarm.failure_class;
    stTechAlarmERS.problem_code = _alarm.problem_code;
//    stTechAlarmST.eqt_attribute = _alarm.eqt_attribute;

	stTechAlarmERS.UMH_send_flag = _alarm.UMH_send_flag;
	stTechAlarmERS.report_time = _alarm.report_time;
	stTechAlarmERS.work_order_priority = _alarm.work_order_priority;
	stTechAlarmERS.reported_failure_class = _alarm.reported_failure_class;
	stTechAlarmERS.remarks = _alarm.remarks;
	stTechAlarmERS.reported_by = _alarm.reported_by;

	stTechAlarmERS.caller_name = _alarm.caller_name;
	stTechAlarmERS.caller_contact_no = _alarm.caller_contact_no;
	stTechAlarmERS.caller_time = _alarm.caller_time/1000;
	stTechAlarmERS.cso_name = _alarm.cso_name;

	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((stTechAlarmERS.zoneId >= 157) && (stTechAlarmERS.zoneId <= 246))
	{
		// For IR on CN between two EACs
		// The zone id will be like -89 (58-59)
		// So, choose login zone id which either 58 or 59
		
		vms::getConnectingEACZone(stTechAlarmERS.zoneId);
	}

	bool dup = _alarm.dup;
	if ( dup == true)
		stTechAlarmERS.sDup     =  _T("D");
	else
		stTechAlarmERS.sDup     =  _T("");

	return stTechAlarmERS;
}

int CTechnicalAlarmHandling::FindAlarmInBuffer(CCM_Tech_Alarm_ERS _alarm)
{
	int nSize = sTechAlarmERSBuffer.GetSize();

	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (sTechAlarmERSBuffer[i].alarm_id == _alarm.alarm_id)
		{
			nSel = i;
			break;
		}
	}

	return nSel;
}

CCM_Tech_Alarm_ERS CTechnicalAlarmHandling::StoreToBuffer(itransport::Tech_Alarm_ERS _alarm)
{
	CCM_Tech_Alarm_ERS stTechAlarmERS;
	stTechAlarmERS = ConvertERSTechAlarm(_alarm);

	int res = FindAlarmInBuffer(stTechAlarmERS);
		if (res >= 0) // found
			sTechAlarmERSBuffer.SetAt(res,stTechAlarmERS);
		else
			sTechAlarmERSBuffer.Add(stTechAlarmERS);

	return stTechAlarmERS;
}

void CTechnicalAlarmHandling::StoreToHisBuffer(itransport::Tech_Alarm_ERS _alarm)
{
	CCM_Tech_Alarm_ERS stTechAlarmERS;
	stTechAlarmERS = ConvertERSTechAlarm(_alarm);
	sHisTechAlarmERSBuffer.Add(stTechAlarmERS);
}

void CTechnicalAlarmHandling::ReloadNoRTAttrBuffer()
{
	try
	{
		if (pFrame->m_pOPEStatusViewNoRT != NULL)
		{
			CNoRTStatusView* view =
				(CNoRTStatusView*)((pFrame->m_pOPEStatusViewNoRT)->GetActiveView());
			view->GetCurrentNoAttrList();
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CTechnicalAlarmHandling::ReloadNoRTAttrBuffer()"), _T(""));
	}
}

