// TrafficAlertHandling.cpp: implementation of the TrafficAlertHandling class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"

#include "TrafficAlertView.h"
#include "TrafficAlertHandling.h"
//#include "oi_iw_data_c.h"
#include <time.h>
#include "IWErrorLog.h"
#include "MappingBuffer.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//WSJ

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

TrafficAlertHandling::TrafficAlertHandling()
{
}

TrafficAlertHandling::~TrafficAlertHandling()
{
}

long TrafficAlertHandling::GetCurrentTrafficAlerts()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	if (pFrame == NULL)
		return -1;

	if (pFrame->m_pTrafficAlertView ==NULL)
		return -1;

	CTrafficAlertView* view =
		(CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView());

	if (view == NULL)
		return -1;

	itransport::Traffic_Alert_Seq_var Alert_List;
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	if (pCorbaClient->GetCurrentTrafficAlerts(Alert_List.out()) == TRUE) {
		CGlobeVar::ST_TrafficAlertData alert_item;

		CIWErrorLog log;
		log.TraceFormat("TrafficAlertHandling::GetCurrentTrafficAlerts", "list length - [%d]", Alert_List->length());

		for (::CORBA::ULong i = 0; i < Alert_List->length(); i++) {
			int alert_type = Alert_List[i].class_id;

			if (alert_type == 1) {
				itransport::Traffic_Alert_EMAS _val;
				itransport::_extract_from_any(Alert_List[i].traffic_alert_value, _val);
				NewTrafficAlertEMAS(_val, "cur");
			}
			else if (alert_type == 2) {
				itransport::Traffic_Alert_GLIDE _val;
				itransport::_extract_from_any(Alert_List[i].traffic_alert_value, _val);
				NewTrafficAlertGLIDE(_val, "cur");
			}
			else if (alert_type == 3) {
				itransport::Traffic_Alert_Inference _val;
				itransport::_extract_from_any(Alert_List[i].traffic_alert_value, _val);
				NewTrafficAlertInference(_val, "cur");
			}

         	else if (alert_type == 4) {
				itransport::Traffic_Alert_ST _val;
				itransport::_extract_from_any(Alert_List[i].traffic_alert_value, _val);
				NewTrafficAlertST(_val, "cur");
			}

         	else if (alert_type == 5) {
				itransport::Traffic_Alert_EA _val;
				itransport::_extract_from_any(Alert_List[i].traffic_alert_value, _val);
				NewTrafficAlertEA(_val, "cur");
			}

			else {
				log.TraceFormat("TrafficAlertHandling::GetCurrentTrafficAlerts", "Alert type - [%d]", alert_type);
				continue;
			}
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

long TrafficAlertHandling::TrafficAlert_Ack(const char* alert_id, char cAckType)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	if (pCorbaClient == NULL) return -1;

	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	if (pCorbaClient->TrafficAlert_Ack(pFrame->m_Globe.sCurrentUserID, CString(alert_id), cAckType) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

long TrafficAlertHandling::UponReceiptOfAck(const char* alert_id, long ack_date, char qualif)
{
	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	if (pFrame->m_pTrafficAlertView == NULL) return -1;

	((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
			->UponReceiptOfAck(alert_id, ack_date, qualif);

	return 1;
}

long TrafficAlertHandling::NewTrafficAlertEMAS(itransport::Traffic_Alert_EMAS alert, CString sCaller)
{
	CIWErrorLog log;
	CString sMsg;

	try
	{
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*)(pApp->m_pMainWnd);

		CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct;
		CString sTmp;
		CString sStatus;
		BOOL bNewAlert = FALSE;
		if (sCaller == "his") sStatus = GetStatus(alert.qualif);

		trafficAlertInputStruct.lAckDate = alert.ackDate / 1000;
		if (trafficAlertInputStruct.lAckDate == 0) bNewAlert = TRUE;

		long tm_in_sec = alert.detectDate / 1000;
		trafficAlertInputStruct.sDateTime = CMappingBuffer::ConvertTimeToString(tm_in_sec);
		(trafficAlertInputStruct.sDateTime).TrimRight();
		trafficAlertInputStruct.sAlertID = alert.alert_id;
		trafficAlertInputStruct.sSource = getSource(alert.equipmentId);
		trafficAlertInputStruct.sZone = CMappingBuffer::GetZoneDesc(alert.zoneId);
		trafficAlertInputStruct.cQualif = alert.qualif;
		trafficAlertInputStruct.sStatus = (trafficAlertInputStruct.lAckDate > 0) ? "ACK" : "OPEN";
		if (trafficAlertInputStruct.lAckDate > 0) {
			if (trafficAlertInputStruct.cQualif == 'T') trafficAlertInputStruct.sStatus = "TRUE";
			if (trafficAlertInputStruct.cQualif == 'F') trafficAlertInputStruct.sStatus = "FALSE";
			if (trafficAlertInputStruct.cQualif == 'U') trafficAlertInputStruct.sStatus = "UNVERIFIED";
		}
		if (trafficAlertInputStruct.sSource == "SOS") sTmp = "Ring";
		if (trafficAlertInputStruct.sSource == "DET") {
			CString sCode = alert.alertCode;
			if (sCode == "ta1") sTmp = "Presence Incident";
			if (sCode == "ta4") sTmp = "Occupancy Too High";
			if (sCode == "ta5") sTmp = "Delay Exceeded";
			if (sCode == "ta6") sTmp = "Queue Length Exceeded";
		}
		if (trafficAlertInputStruct.sSource == "DTT") {
			CString sCode = alert.alertCode;
			if (sCode == "ta1") sTmp = "Stopped vehicle";
			if (sCode == "ta2") sTmp = "Inverse direction";
			if (sCode == "ta3") sTmp = "Congestion";
			if (sCode == "ta4") sTmp = "Congestion Clear";
			if (sCode == "ta5") sTmp = "Smoke Detection";
			if (sCode == "ta6") sTmp = "Smoke Detection Clear";
		}
		if (trafficAlertInputStruct.sSource == "WCS") sTmp = "";
		trafficAlertInputStruct.sDescription = sTmp;
		trafficAlertInputStruct.sRoadname = alert.roadname;
		(trafficAlertInputStruct.sFrom).Format("%.2f", alert.km_mark);
		(trafficAlertInputStruct.sTo).Format("%.2f", alert.km_mark);
		trafficAlertInputStruct.sEqtID = alert.equipmentId;
		trafficAlertInputStruct.sImageFileName = alert.imageFilename;

		if (sCaller == "cur") {
			if (pFrame->m_pTrafficAlertView != NULL) {
				((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
					->InsertRecord(trafficAlertInputStruct);
			}
			// Trigger Beacon, blink to notify operator
			if (bNewAlert == TRUE) pFrame->SetAlert(true);
		}

		if (sCaller == "his") {
			trafficAlertInputStruct.sStatus = sStatus;
			if (pFrame->m_pTrafficAlertHis != NULL)
				((CTrafficAlertHis*)((pFrame->m_pTrafficAlertHis)->GetActiveView()))
					->InsertRecord(trafficAlertInputStruct);
		}
	}

	catch(...)
	{
		sMsg.Format("Alert ID:\t%s\tStatus:\t%s",alert.alert_id, alert.alertDescription);
		log.InsertExceptionError("NewTrafficAlertEMAS(itransport::Traffic_Alert_EMAS alert, CString sCaller) ", sMsg);
	}
	return 1;
}

long TrafficAlertHandling::NewTrafficAlertEA(itransport::Traffic_Alert_EA alert, CString sCaller)
{
	try
	{
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*)(pApp->m_pMainWnd);

		CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct;
		CIWErrorLog log;
		BOOL bNewAlert = FALSE;

		//Data for new traffic alert
		trafficAlertInputStruct.sAlertID = alert.alertID;
		long tm_in_sec = alert.detTime / 1000;
		trafficAlertInputStruct.sDateTime = CMappingBuffer::ConvertTimeToString(tm_in_sec);
		trafficAlertInputStruct.sEqtID = alert.equipID;
		trafficAlertInputStruct.laneAffected = alert.laneAffected;
		CString incidentType = alert.incidentType;
		trafficAlertInputStruct.sDescription = GetIncidentType(incidentType);

		trafficAlertInputStruct.sRoadname = alert.roadname;
		trafficAlertInputStruct.sFrom.Format("%.2f", alert.kmMark);
		trafficAlertInputStruct.sTo.Format("%.2f", alert.kmMark);
		//trafficAlertInputStruct.sZone.Format("Zone %d", alert.zoneId);
		trafficAlertInputStruct.sZone = CMappingBuffer::GetZoneDesc(alert.zoneId);;
		trafficAlertInputStruct.sSource = getSource_EA(alert.equipID);

		//Data for historical traffic alert
		trafficAlertInputStruct.cQualif = alert.qualif;
		trafficAlertInputStruct.lAckDate = alert.ackTime / 1000;
		if (trafficAlertInputStruct.lAckDate == 0) bNewAlert = TRUE;
		trafficAlertInputStruct.sStatus = (trafficAlertInputStruct.lAckDate > 0) ? "ACK" : "OPEN";
		if (trafficAlertInputStruct.lAckDate > 0) {
			trafficAlertInputStruct.sStatus = GetStatus(alert.qualif);
		}
		log.Message("New EA traffic alert: \n", trafficAlertInputStruct.toString());

		if (sCaller == "cur") {
			if (pFrame->m_pTrafficAlertView != NULL) {
				((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
					->InsertRecord(trafficAlertInputStruct);
			}
			if (bNewAlert == TRUE) pFrame->SetAlert(true);
		}

		if (sCaller == "his") {
			trafficAlertInputStruct.sStatus = GetStatus(alert.qualif);
			if (pFrame->m_pTrafficAlertHis != NULL)
				((CTrafficAlertHis*)((pFrame->m_pTrafficAlertHis)->GetActiveView()))
					->InsertRecord(trafficAlertInputStruct);
		}
	}
	catch(...)
	{
		CString sMsg;
		CString incidentType = alert.incidentType;
		sMsg.Format("Alert ID:\t%s\tStatus:\t%s",alert.alertID, GetIncidentType(incidentType));
		CIWErrorLog log;
		log.InsertExceptionError("NewTrafficAlertEA(itransport::Traffic_Alert_EMAS alert, CString sCaller) ", sMsg);
	}

	return 1;
}

long TrafficAlertHandling::NewTrafficAlertGLIDE(itransport::Traffic_Alert_GLIDE alert, CString sCaller)
{
	CIWErrorLog log;
	CString sMsg;

	try
	{
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*)(pApp->m_pMainWnd);

		CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct;
		BOOL bNewAlert = FALSE;
		CString sStatus;
		if (sCaller == "his") sStatus = GetStatus(alert.qualif);

		trafficAlertInputStruct.lAckDate = alert.ackDate / 1000;
		if (trafficAlertInputStruct.lAckDate == 0) bNewAlert = TRUE;

		long tm_in_sec = alert.detectDate / 1000;
		trafficAlertInputStruct.sDateTime = CMappingBuffer::ConvertTimeToString(tm_in_sec);
		(trafficAlertInputStruct.sDateTime).TrimRight();
		trafficAlertInputStruct.sAlertID = alert.alert_id;
		trafficAlertInputStruct.sSource = "UCD";
		//(trafficAlertInputStruct.sZone).Format("%d", alert.zoneId);
		trafficAlertInputStruct.sZone = CMappingBuffer::GetZoneDesc(alert.zoneId);
		trafficAlertInputStruct.cQualif = alert.qualif;
		trafficAlertInputStruct.sStatus = (trafficAlertInputStruct.lAckDate > 0) ? "ACK" : "OPEN";
		if (trafficAlertInputStruct.lAckDate > 0) {
			if (trafficAlertInputStruct.cQualif == 'T') trafficAlertInputStruct.sStatus = "TRUE";
			if (trafficAlertInputStruct.cQualif == 'F') trafficAlertInputStruct.sStatus = "FALSE";
			if (trafficAlertInputStruct.cQualif == 'U') trafficAlertInputStruct.sStatus = "UNVERIFIED";
		}
		(trafficAlertInputStruct.sDescription).Format("%d", alert.site_Id);
		trafficAlertInputStruct.sRoadname = alert.roadname;
		trafficAlertInputStruct.sFrom = "";
		trafficAlertInputStruct.sTo = "";
		(trafficAlertInputStruct.sLinkID).Format("%d", alert.link_id);

		if (sCaller == "cur") {
			if (pFrame->m_pTrafficAlertView != NULL) {
				((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
					->InsertRecord(trafficAlertInputStruct);
			}
			// Trigger Beacon, blink to notify operator
			if (bNewAlert == TRUE)
			{
				pFrame->SetAlert(true);
			}
		}

		if (sCaller == "his") {
			trafficAlertInputStruct.sStatus = sStatus;
			if (pFrame->m_pTrafficAlertHis == NULL)
				return -1;

			((CTrafficAlertHis*)((pFrame->m_pTrafficAlertHis)->GetActiveView()))
				->InsertRecord(trafficAlertInputStruct);
		}
	}

	catch(...)
	{
		sMsg.Format("Alert ID:\t%s\tStatus:\t%s",alert.alert_id, alert.minutes_Flag);
		log.InsertExceptionError("NewTrafficAlertGLIDE(itransport::Traffic_Alert_GLIDE alert, CString sCaller)", sMsg);
	}
	return 1;
}

long TrafficAlertHandling::NewTrafficAlertInference(itransport::Traffic_Alert_Inference alert, CString sCaller)
{
	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct;
	BOOL bNewAlert = FALSE;
	CString sStatus;
	if (sCaller == "his") sStatus = GetStatus(alert.qualif);

	trafficAlertInputStruct.lAckDate = alert.ackDate / 1000;
	if (trafficAlertInputStruct.lAckDate == 0) bNewAlert = TRUE;

	long tm_in_sec = alert.detectDate / 1000;
	trafficAlertInputStruct.sDateTime = CMappingBuffer::ConvertTimeToString(tm_in_sec);
	(trafficAlertInputStruct.sDateTime).TrimRight();
	trafficAlertInputStruct.sAlertID = alert.alert_id;
	trafficAlertInputStruct.sSource = "AID";
	//(trafficAlertInputStruct.sZone).Format("%d", alert.zoneId);
	trafficAlertInputStruct.sZone = CMappingBuffer::GetZoneDesc(alert.zoneId);
	trafficAlertInputStruct.cQualif = alert.qualif;
	trafficAlertInputStruct.sStatus = (trafficAlertInputStruct.lAckDate > 0) ? "ACK" : "OPEN";
	if (trafficAlertInputStruct.lAckDate > 0) {
		if (trafficAlertInputStruct.cQualif == 'T') trafficAlertInputStruct.sStatus = "TRUE";
		if (trafficAlertInputStruct.cQualif == 'F') trafficAlertInputStruct.sStatus = "FALSE";
		if (trafficAlertInputStruct.cQualif == 'U') trafficAlertInputStruct.sStatus = "UNVERIFIED";
	}

	//trafficAlertInputStruct.sDescription = "";
	////////////////////////////////////////////////// 08/08/2005 yxb Fot AID Traffic Alert Description equal to Direction
    CString sDIR,sEwayName,sDirDesc;
	sDIR=_T("");
	sDirDesc=_T("");

    sDIR.Format("%d",alert.eway_dir);
    sEwayName=alert.roadname;
	sDirDesc= pApp->pIRHandling->GetDirDesc(sDIR, sEwayName);
    trafficAlertInputStruct.sDescription=sDirDesc;
    ////////////////////////////////////////////////////////////

	trafficAlertInputStruct.sRoadname = alert.roadname;
	if (alert.eway_Flag == TRUE) {
		(trafficAlertInputStruct.sFrom).Format("%.2f", alert.start_km_mark);
		(trafficAlertInputStruct.sTo).Format("%.2f", alert.end_km_mark);
	}
	else {
		trafficAlertInputStruct.sFrom = alert.start_point_desc;
		trafficAlertInputStruct.sTo = alert.end_point_desc;
	}
	(trafficAlertInputStruct.sSegmentID).Format("%d", alert.segment_id);

	if (sCaller == "cur") {
		if (pFrame->m_pTrafficAlertView != NULL) {
			((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
				->InsertRecord(trafficAlertInputStruct);
		}
		// Trigger Beacon, blink to notify operator
		if (bNewAlert == TRUE) pFrame->SetAlert(true);
	}

	if (sCaller == "his") {
		trafficAlertInputStruct.sStatus = sStatus;
	if (pFrame->m_pTrafficAlertHis == NULL)
		return -1;

		((CTrafficAlertHis*)((pFrame->m_pTrafficAlertHis)->GetActiveView()))
			->InsertRecord(trafficAlertInputStruct);
	}

	return 1;
}

long TrafficAlertHandling::UpdateTrafficAlertEMAS(itransport::Traffic_Alert_EMAS alert)
{
	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	CString sID = alert.alert_id;
	if (pFrame->m_pTrafficAlertView == NULL)
		return -1;

	if (((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
			->IsUpdateNeeded(sID) == TRUE) NewTrafficAlertEMAS(alert, "cur");
	return 1;
}

long TrafficAlertHandling::UpdateTrafficAlertEA(itransport::Traffic_Alert_EA alert)
{
	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	CString sID = alert.alertID;
	if (pFrame->m_pTrafficAlertView == NULL)
		return -1;

	if (((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
			->IsUpdateNeeded(sID) == TRUE) NewTrafficAlertEA(alert, "cur");
	return 1;
}

long TrafficAlertHandling::UpdateTrafficAlertGLIDE(itransport::Traffic_Alert_GLIDE alert)
{
	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	CString sID = alert.alert_id;
	if (pFrame->m_pTrafficAlertView == NULL)
		return -1;

	if (((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
			->IsUpdateNeeded(sID) == TRUE) NewTrafficAlertGLIDE(alert, "cur");
	return 1;
}

long TrafficAlertHandling::UpdateTrafficAlertInference(itransport::Traffic_Alert_Inference alert)
{
	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	CString sID = alert.alert_id;

	if (pFrame->m_pTrafficAlertView == NULL)
		return -1;

	if (((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
			->IsUpdateNeeded(sID) == TRUE) NewTrafficAlertInference(alert, "cur");
	return 1;
}

long TrafficAlertHandling::ViewTrafficAlert(CString userID, CString alertID, CString monitorID)
{
	long lRes(-1);
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	if (pCorbaClient == NULL) return FALSE;

	lRes = pCorbaClient->ViewTrafficAlert(userID, alertID, monitorID);

	return lRes;
}

long TrafficAlertHandling::GetHistTrafficAlerts(CString AlertSource,
												::CORBA::LongLong StartDate,
												::CORBA::LongLong EndDate)
{
	itransport::Traffic_Alert_Seq_var Alert_List;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetHistTrafficAlerts(AlertSource, StartDate * 1000, EndDate * 1000, Alert_List.out()) == TRUE) {
		CGlobeVar::ST_TrafficAlertData alert_item;

		for (::CORBA::ULong i = 0; i < Alert_List->length(); i++) {
			int alert_type = Alert_List[i].class_id;

			if (alert_type == 1) {
				itransport::Traffic_Alert_EMAS _val;
				itransport::_extract_from_any(Alert_List[i].traffic_alert_value, _val);
				NewTrafficAlertEMAS(_val, "his");
			}
			else if (alert_type == 2) {
				itransport::Traffic_Alert_GLIDE _val;
				itransport::_extract_from_any(Alert_List[i].traffic_alert_value, _val);
				NewTrafficAlertGLIDE(_val, "his");
			}
			else if (alert_type == 3) {
				itransport::Traffic_Alert_Inference _val;
				itransport::_extract_from_any(Alert_List[i].traffic_alert_value, _val);
				NewTrafficAlertInference(_val, "his");
			}

			else if (alert_type == 4) {
				itransport::Traffic_Alert_ST _val;
				itransport::_extract_from_any(Alert_List[i].traffic_alert_value, _val);
				NewTrafficAlertST(_val, "his");
			}
			else if (alert_type == 5) {
				itransport::Traffic_Alert_EA _val;
				itransport::_extract_from_any(Alert_List[i].traffic_alert_value, _val);
				NewTrafficAlertEA(_val, "his");
			}

			else {
				continue;
			}
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

CString TrafficAlertHandling::getSource(::CORBA::String_var eqtID)
{
	CIWErrorLog log;
	CString tmp = eqtID, res;
	tmp = tmp.Mid(2, 3);
	log.TraceFormat("TrafficAlertHandling::getSource", "EqupId - [%s], Type - [%s]", eqtID._retn(), tmp);

	if (tmp.Compare("sos") == 0) res = "SOS";
	else if (tmp.Compare("det") == 0) res = "DET";
	else if (tmp.Compare("wcs") == 0) res = "WCS";
	else if (tmp.CompareNoCase("dtt") == 0) res = "DTT";
	else res = "";

	return res;
}

CString TrafficAlertHandling::getSource_ST(::CORBA::String_var eqtID)
{
	CString tmp = eqtID, res;

	int i = tmp.Find("_");
	tmp = tmp.Left(i);
	if (tmp.Compare("DET") == 0) res = "FCTDET";
	else res = "";

	return res;
}

CString TrafficAlertHandling::getSource_EA(::CORBA::String_var eqtID)
{
	CString tmp = eqtID;
	CString res = "";

	int i = tmp.Find("_");
	if (i != -1)
	{
		tmp = tmp.Left(i);
		if (tmp.Compare("DET") == 0) res = "EADET";
		else res = "EA";
	}

	return res;
}

CString TrafficAlertHandling::GetStatus(char cQualif)
{
	CString sRet = "???";
	if (cQualif == 'T') sRet = "True";
	if (cQualif == 'F') sRet = "False";
	if (cQualif == 'U') sRet = "Unverified";
	if (cQualif == 'D') sRet = "Duplicate"; 
	return sRet;
}

long TrafficAlertHandling::DeleteClosedAlerts()
{
	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);
    CIWErrorLog log;
try
{
	if (pFrame->m_pTrafficAlertView == NULL) return -1;

	((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
			->DeleteClosedAlerts();
}
catch(...)
	{
		log.InsertExceptionError(_T("TrafficAlertHandling::DeleteClosedAlerts()"), _T("Exception occur"));
	}
	return 1;
}

void TrafficAlertHandling::ReloadTrafficAlert()
{
	try{
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

		if (pFrame->m_pTrafficAlertView == NULL)
			return;

		((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
			->ReloadTrafficAlert();
	}
	catch(...)
	{
		CIWErrorLog LOG;
		LOG.InsertExceptionError(_T("TrafficAlertHandling::ReloadTrafficAlert()"), _T(""));
	}
}

 long TrafficAlertHandling::NewTrafficAlertST(itransport::Traffic_Alert_ST alert, CString sCaller)
{
	CIWErrorLog log;
	CString sMsg;

	try
	{
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*)(pApp->m_pMainWnd);

		CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct;
		CString sTmp;
		CString sStatus;
		BOOL bNewAlert = FALSE;
		if (sCaller == "his") sStatus = GetStatus(alert.qualif);

		trafficAlertInputStruct.lAckDate = alert.ackDate / 1000;
		if (trafficAlertInputStruct.lAckDate == 0) bNewAlert = TRUE;

		long tm_in_sec = alert.detectDate / 1000;
		trafficAlertInputStruct.sDateTime = CMappingBuffer::ConvertTimeToString(tm_in_sec);
		(trafficAlertInputStruct.sDateTime).TrimRight();
		trafficAlertInputStruct.sAlertID = alert.alert_id;
		trafficAlertInputStruct.sSource = getSource_ST(alert.equipmentId);
		//(trafficAlertInputStruct.sZone).Format("%d", alert.zoneId);

		trafficAlertInputStruct.sZone = CMappingBuffer::GetZoneDesc(alert.zoneId);
		trafficAlertInputStruct.cQualif = alert.qualif;
		trafficAlertInputStruct.sStatus = (trafficAlertInputStruct.lAckDate > 0) ? "ACK" : "OPEN";
		if (trafficAlertInputStruct.lAckDate > 0) {
			if (trafficAlertInputStruct.cQualif == 'T') trafficAlertInputStruct.sStatus = "TRUE";
			if (trafficAlertInputStruct.cQualif == 'F') trafficAlertInputStruct.sStatus = "FALSE";
			if (trafficAlertInputStruct.cQualif == 'U') trafficAlertInputStruct.sStatus = "UNVERIFIED";
		}
	//	if (trafficAlertInputStruct.sSource == "SOS") sTmp = "Ring";
	//	if (trafficAlertInputStruct.sSource == "DET") {
			CString sCode = alert.incidentType;
		/*********************** ver 6.31 *****************************
				if (sCode == "ta1") sTmp = "Presence Incident";
				if (sCode == "ta4") sTmp = "Occupancy Too High";
				if (sCode == "ta5") sTmp = "Delay Exceeded";
				if (sCode == "ta6") sTmp = "Queue Length Exceeded";
		********************************************************************/
			//sTmp = " Short Tunnel AID" ;
	//	}
	//	if (trafficAlertInputStruct.sSource == "WCS") sTmp = "";
	//	trafficAlertInputStruct.sDescription = sTmp; // ver 6.31
		trafficAlertInputStruct.sDescription = alert.alertDescription; // ver 6.31
		trafficAlertInputStruct.sRoadname = alert.roadName;

		(trafficAlertInputStruct.sFrom).Format("%.2f", alert.km_mark);
		(trafficAlertInputStruct.sTo).Format("%.2f", alert.km_mark);

		trafficAlertInputStruct.sEqtID = alert.equipmentId;

		//Temp implementation for SGT ISAT testing to filter SGT alarm for OCC
		//if (alert.zoneId != 83) {
			if (sCaller == "cur") {
				if (pFrame->m_pTrafficAlertView != NULL) {
					((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
						->InsertRecord(trafficAlertInputStruct);
				}
				// Trigger Beacon, blink to notify operator
				if (bNewAlert == TRUE) pFrame->SetAlert(true);
			}
			
			if (sCaller == "his") {
				trafficAlertInputStruct.sStatus = sStatus;
				if (pFrame->m_pTrafficAlertHis != NULL)
					((CTrafficAlertHis*)((pFrame->m_pTrafficAlertHis)->GetActiveView()))
					->InsertRecord(trafficAlertInputStruct);
			}
// 		} else {
// 			//log.Message("TrafficAlertHandling::InsertRecord-ignore", trafficAlertInputStruct.sEqtID);
// 		}

// 		if (sCaller == "cur") {
// 			if (pFrame->m_pTrafficAlertView != NULL) {
// 				((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
// 					->InsertRecord(trafficAlertInputStruct);
// 			}
// 			// Trigger Beacon, blink to notify operator
// 			if (bNewAlert == TRUE) pFrame->SetAlert(true);
// 		}
// 
// 		if (sCaller == "his") {
// 			trafficAlertInputStruct.sStatus = sStatus;
// 			if (pFrame->m_pTrafficAlertHis != NULL)
// 				((CTrafficAlertHis*)((pFrame->m_pTrafficAlertHis)->GetActiveView()))
// 					->InsertRecord(trafficAlertInputStruct);
// 		}
	}

	catch(...)
	{
		sMsg.Format("Alert ID:\t%s\tStatus:\t%s",alert.alert_id, alert.alertDescription);
		log.InsertExceptionError("NewTrafficAlertST(itransport::Traffic_Alert_ST alert, CString sCaller) ", sMsg);
	}
	return 1;
}

 long TrafficAlertHandling::UpdateTrafficAlertST(itransport::Traffic_Alert_ST alert)
{
	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	CString sID = alert.alert_id;
	if (pFrame->m_pTrafficAlertView == NULL)
		return -1;

	if (((CTrafficAlertView*)((pFrame->m_pTrafficAlertView)->GetActiveView()))
			->IsUpdateNeeded(sID) == TRUE) NewTrafficAlertST(alert, "cur");
	return 1;
}

/*static*/ long TrafficAlertHandling::GetSnapshot(CString alertId)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	if (pCorbaClient == NULL) return -1;

	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	return pCorbaClient->GetAlertSnapshot(pFrame->m_Globe.sCurrentUserID, alertId);
}

/*static*/ ::itransport::byteSeq TrafficAlertHandling::GetEmasSnapshot(CString alertId)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	if (pCorbaClient == NULL) return -1;

	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	::itransport::byteSeq_var file_var;
	pCorbaClient->GetEmasAlertSnapshot(pFrame->m_Globe.sCurrentUserID, alertId, file_var.out());
	::itransport::byteSeq file = *(file_var._retn());

	CIWErrorLog log;
	log.TraceFormat("TrafficAlertHandling::GetEmasSnapshot", "length - [%s]", StringUtil::toString((long)file.length()));
	return file;
}

/*static*/ CString TrafficAlertHandling::GetIncidentType(CString incidentType)
{
	incidentType.TrimLeft();
	incidentType.TrimRight();
	if (incidentType == "1")
		return "Stopped vehicle";
	else if (incidentType == "2")
		return "Inverse direction";
	else if (incidentType == "3")
		return "Slow speed";
	else if (incidentType == "4")
		return "Congestion";

	/************************************************************************/
	/* WangDa added for Change Request                                      */
	/************************************************************************/
	else if (incidentType == "5")
		return "Congestion Clear";
	else
		return "Unknown";
}
