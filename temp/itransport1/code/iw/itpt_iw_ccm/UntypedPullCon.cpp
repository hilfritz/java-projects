// UntypedPullCon.cpp: implementation of the CUntypedPullCon class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "UntypedPullCon.h"

#include "MainFrm.h"
#include "OIUserProfileCfg.h"	//*YL*
#include "SvrConnectedSock.h"	//*YL*

#include "TrafficAlertHandling.h"

#include "TechnicalAlarmHandling.h"


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif


CArray<itransport::OIEventObject,itransport::OIEventObject> eventQueue;
CArray<itransport::OIEventObject,itransport::OIEventObject> tempQueue;


//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CUntypedPullCon::CUntypedPullCon():m_mutex(FALSE, NULL)
{
	pApp = (CIWApp*) AfxGetApp();

	eventQueue.RemoveAll();
	tempQueue.RemoveAll();
}

CUntypedPullCon::~CUntypedPullCon()
{

}

void CUntypedPullCon::disconnect()
{
	_supplier->disconnect_pull_supplier();
}


void CUntypedPullCon::DispatchMessageQue(itransport::OIEventObject _val)
{

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IW_USER_ADD) {
		itransport::IWUserConfigStruct _user;
		itransport::_extract_from_any(_val.Detail, _user);
		COIUserProfileCfg::Evn_Add_IWUser(_user);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IW_USER_MODIFY) {
		itransport::IWUserConfigStruct _user;
		itransport::_extract_from_any(_val.Detail, _user);
		COIUserProfileCfg::Evn_Modify_IWUser(_user);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IW_USER_DELETE) {
		CORBA::String _user_id;
		_val.Detail >>= _user_id;
		COIUserProfileCfg::Evn_Delete_IWUser(_user_id);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IW_USER_PROFILE_ADD) {
		itransport::IWUserProfileConfigStruct _profile;
		itransport::_extract_from_any(_val.Detail, _profile);
		COIUserProfileCfg::Evn_Add_IWUserProfile(_profile);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IW_USER_PROFILE_MODIFY) {
		itransport::IWUserProfileConfigStruct _profile;
		itransport::_extract_from_any(_val.Detail, _profile);
		COIUserProfileCfg::Evn_Modify_IWUserProfile(_profile);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IW_USER_PROFILE_DELETE) {
		::CORBA::String _profile_id;
		_val.Detail >>= _profile_id;
		COIUserProfileCfg::Evn_Delete_IWUserProfile(_profile_id);
		return;
	}
	//Configuration: Pictogram
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::PIC_CODE_ADD) {
		itransport::PicCodeStruct _pic_code_struct;
		itransport::_extract_from_any(_val.Detail, _pic_code_struct);
		
		pFrame = (CMainFrame *)(pApp->m_pMainWnd);
		pFrame->m_OIPictogramCfg.Evn_PIC_CODE_ADD(_pic_code_struct);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::PIC_CODE_MODIFY) {
		itransport::PicCodeStruct _pic_code_struct;
		itransport::_extract_from_any(_val.Detail, _pic_code_struct);
		pFrame = (CMainFrame *)(pApp->m_pMainWnd);
		pFrame->m_OIPictogramCfg.Evn_PIC_CODE_MODIFY(_pic_code_struct);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::PIC_CODE_DELETE) {
		::CORBA::Short _id;
		_val.Detail >>= _id;
		pFrame = (CMainFrame *)(pApp->m_pMainWnd);
		pFrame->m_OIPictogramCfg.Evn_PIC_CODE_DELETE(_id);
		return;
	}
	//Traffic Alert Handling
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_NEW_EMAS) {
		itransport::Traffic_Alert_EMAS _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		_alert.ackDate = 0;
		TrafficAlertHandling::NewTrafficAlertEMAS(_alert, "cur");
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_ACK_EMAS) {
		itransport::Traffic_Alert_EMAS _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		TrafficAlertHandling::UponReceiptOfAck(_alert.alert_id, _alert.ackDate / 1000, _alert.qualif);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_UPDATE_EMAS) {
		itransport::Traffic_Alert_EMAS _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		TrafficAlertHandling::UpdateTrafficAlertEMAS(_alert);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_NEW_GLIDE) {
		itransport::Traffic_Alert_GLIDE _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		_alert.ackDate = 0;
		TrafficAlertHandling::NewTrafficAlertGLIDE(_alert, "cur");
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_ACK_GLIDE) {
		itransport::Traffic_Alert_GLIDE _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		TrafficAlertHandling::UponReceiptOfAck(_alert.alert_id, _alert.ackDate / 1000, _alert.qualif);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_UPDATE_GLIDE) {
		itransport::Traffic_Alert_GLIDE _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		TrafficAlertHandling::UpdateTrafficAlertGLIDE(_alert);
		return;
	}
	
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_NEW_AID) {
		itransport::Traffic_Alert_Inference _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		_alert.ackDate = 0;
		TrafficAlertHandling::NewTrafficAlertInference(_alert, "cur");
		return;
	}
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_ACK_AID) {
		itransport::Traffic_Alert_Inference _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		TrafficAlertHandling::UponReceiptOfAck(_alert.alert_id, _alert.ackDate / 1000, _alert.qualif);
		return;
	}
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_UPDATE_AID) {
		itransport::Traffic_Alert_Inference _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		TrafficAlertHandling::UpdateTrafficAlertInference(_alert);
		return;
	}
	

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_ALERT_LIST) {
		TrafficAlertHandling::ReloadTrafficAlert();
		return;
	}

	//Configuration: VMS message library
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::VMS_LIB_CATE_CHANGE) {
		itransport::VMSMsgCateStructSeq _cate;
		itransport::_extract_from_any(_val.Detail, _cate);
		pFrame = (CMainFrame *)(pApp->m_pMainWnd);
		pFrame->m_OIVmsLibConfig.Evn_UpdateVmsCate(_cate);
		return;
	}		
	// Miscellaneous - GIS switch on/off from OIE
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::SWITCH_IW_GIS) {
			::CORBA::Short rOnOff;
			_val.Detail >>= rOnOff;		
			/* Move to the miscellaneous class */
			pApp->pMiscHandling->Switch_IW_Gis(rOnOff, true);
		return;
	}		

	// Miscellaneous - GIS switch on/off from DEM
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::SWITCH_IW_GIS_DEM) {
			::CORBA::Short rOnOff;
			_val.Detail >>= rOnOff;			
			/* Move to the miscellaneous class */
			pApp->pMiscHandling->Switch_IW_Gis_Dem(rOnOff);
		return;
	}		
	//*YL*-----------------------------------------------------------------------

	
	
	
	// ------------------TSM Fault Handling start---------------------------------------
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TSM_FAULT_NEW) {
		itransport::TSMFault _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TSM_FAULT_RECTIFY) {
		itransport::TSMFault _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->RectifyTSMFault(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TSM_FAULT_CLOSE) {
		itransport::TSMFault _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->CloseTSMFault(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TSM_FAULT_NEW_TLMT) {
		itransport::TSMFault _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TSM_FAULT_UPDATE) {
		itransport::TSMFault _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->UpdateTSMFault(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TSM_STATIC_DATA_CHANGE) {
		char* table_name;
		_val.Detail>>= table_name;
		pApp->pTechAlarmHandling->TsmStaticDataChange(table_name);
		return;
	}
	
	//////////////////////////////////////////////////////////////////////////
	// ---------------Technical Alarm ----------------------------------
	//////////////////////////////////////////////////////////////////////////
	
	//1. New
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_EMAS) {
		itransport::Tech_Alarm_EMAS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_GLIDE) {
		itransport::Tech_Alarm_GLIDE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_JEYE) {
		itransport::Tech_Alarm_JEYE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}
	
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_EMAS) {//TODO-->Done
		itransport::Tech_Alarm_EMAS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pTechAlarmHandling->ReplaceEMASTechnicalAlarm(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_GLIDE) {//TODO-->Done
		itransport::Tech_Alarm_GLIDE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceGlideTechnicalAlarm(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_JEYE) {//TODO
		itransport::Tech_Alarm_JEYE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceJEYETechnicalAlarm(_alarm);
		return;
	}
	
	//2. Ack
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_EMAS) {
		
		itransport::Tech_Alarm_EMAS _alarm;
		try
		{
			itransport::_extract_from_any(_val.Detail, _alarm);
//			WriteLog(_alarm);
			pApp->pTechAlarmHandling->ReceiveTechAlarmEmasAck(_alarm.alarm_id, _alarm.ackDate/1000, _alarm.status);
		}

		catch(...)
		{
			CIWErrorLog log;
			log.InsertExceptionError(_T("TECH_ALARM_ACK_EMAS"), (LPCSTR)(_alarm.alarm_id));
		}
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_GLIDE) {
		
		itransport::Tech_Alarm_GLIDE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmGlideAck(_alarm.alarm_id, _alarm.ackDate/1000, _alarm.status);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_JEYE) {
		
		itransport::Tech_Alarm_JEYE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmJeyeAck(_alarm.alarm_id, _alarm.ackDate/1000, _alarm.status);
		return;
	}
	
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_UPDATE_GLIDE) {//TODO-->Done
		
		itransport::Tech_Alarm_GLIDE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceGlideTechnicalAlarm(_alarm);
		return;
	}
	
	 if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_EMAS){
		itransport::Tech_Alarm_EMAS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pTechAlarmHandling->CloseAlarm(_alarm);
		
		return;
	}
	
	 if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_GLIDE){
		itransport::Tech_Alarm_GLIDE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pTechAlarmHandling->CloseAlarm(_alarm);
		
		return;
	}
	
	 if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_JEYE){ //TODO
		itransport::Tech_Alarm_JEYE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->CloseAlarm(_alarm);
		
		return;
	}
	
	 if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_FALSE){
		 char *  _alarm_id;
		 try
		 {
			 _val.Detail >>= _alarm_id;
		 }
		 catch(...)
		 {
			 log.InsertExceptionError(_T("Dispatch Message::TECH_ALARM_FALSE"), _T(""));
		 }
		 //	itransport::_extract_from_any(_val.Detail, _alarm);
		 pApp->pTechAlarmHandling->DeleteFalseAlarm(_alarm_id);
		 
		 return;
	 }
	 
	
	// 3. --------------------WITHOUT ACK Start -----------------
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_EMAS_WITHOUT_ACK){
		itransport::Tech_Alarm_EMAS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmEmasWithoutAck(_alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_GLIDE_WITHOUT_ACK){
		itransport::Tech_Alarm_GLIDE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmGlideWithoutAck(_alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_JEYE_WITHOUT_ACK){
		itransport::Tech_Alarm_JEYE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmJeyeWithoutAck(_alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_TTDTHRESHOLD_WITHOUT_ACK){
		itransport::Tech_Alarm_TTDThreshold _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmTTDThresholdWithoutAck(_alarm.alarm_id, _alarm.clearDate/1000,_alarm.status);
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_TTDTHRESHOLD) {
		itransport::Tech_Alarm_TTDThreshold _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_TTDTHRESHOLD) {
		
		itransport::Tech_Alarm_TTDThreshold _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmTTDAck(_alarm);
//		pApp->pTechAlarmHandling->ReceiveTechAlarmTTDAck(_alarm.alarm_id, _alarm.ackTime/1000, _alarm.status);
		return;
	}
	
	 if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_TTDTHRESHOLD){
		itransport::Tech_Alarm_TTDThreshold _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->CloseAlarm(_alarm);
		
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::	TECH_ALARM_REPLACE_TTDTHRESHOLD) {
		
		itransport::Tech_Alarm_TTDThreshold _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceTTDThreshold(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::	NOTIFY_ALARM_LIST) {
		pApp->pTechAlarmHandling->ReloadTechAlarm();
		return;
	}
	
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_NEW) {
		itransport::Reading_Alarm_Fire _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_NEW) {
		itransport::Reading_Alarm_PMCS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pReadingAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}
	
	//1. New End
	
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_ACK) {
		
		itransport::Reading_Alarm_Fire _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->ReceiveReadingAlarmFireAck(_alarm.alarm_id, _alarm.ackTime/1000, _alarm.status);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_ACK) {
		
		itransport::Reading_Alarm_PMCS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pReadingAlarmHandling->ReceiveReadingAlarmPMCSAck(_alarm.alarm_id, _alarm.ackTime/1000, _alarm.status);
		return;
	}
	
	
	 if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_CLOSE){
		itransport::Reading_Alarm_Fire _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->CloseAlarm(_alarm);
		
		return;
	}
	
	 if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_CLOSE){
		itransport::Reading_Alarm_PMCS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pReadingAlarmHandling->CloseAlarm(_alarm);
		
		return;
	}
	
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_CLOSE_WITHOUT_ACK) {
		
		itransport::Reading_Alarm_Fire _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->ReceiveReadingAlarmFireWithoutAck(_alarm.alarm_id, _alarm.clearTime/1000, _alarm.status);
		return;
	}
	
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_CLOSE_WITHOUT_ACK) {
		
		itransport::Reading_Alarm_PMCS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pReadingAlarmHandling->ReceiveReadingAlarmPMCSWithoutAck(_alarm.alarm_id, _alarm.clearTime/1000, _alarm.status);
		return;
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_REPLACE) {
		
		itransport::Reading_Alarm_Fire _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->ReplaceReadingAlarmFire(_alarm);
		return;
	}
	
	
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_REPLACE) {
		
		itransport::Reading_Alarm_PMCS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
//		WriteLog(_alarm);
		pApp->pReadingAlarmHandling->ReplaceReadingAlarmPMCS(_alarm);
		return;
	}
	
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IR_KEY){
		itransport::IRKeyStruct irKey;
		itransport::_extract_from_any(_val.Detail, irKey);
		pApp->pIRHandling->InsertIRKey(irKey);
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IR_CLOSURE){
		 itransport::IRKeyStruct irKey;
		 try
		 {
			 itransport::_extract_from_any(_val.Detail, irKey);
		 }
		 catch(...)
		 {
			log.InsertExceptionError(_T("Dispatch Message::IR_CLOSURE"), _T(""));
		 }
	
//		 CIRHandling::InsertIRKey(irKey);
		 pApp->pIRHandling->ClosureIR(irKey);
		 return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IR_FINISH){
		
		itransport::IRKeyStruct irKey;
		try{
			itransport::_extract_from_any(_val.Detail, irKey);
			pApp->pIRHandling->ClearIR_FromList(irKey);
		}
		catch(...)
		{
			log.InsertExceptionError(_T("IR_FINISH"), _T(""));
		}
		
		
		return;
		
		//	long ir_id;
		//	_val.Detail>>= ir_id;
		//	CIRHandling::ClearIR_FromList(ir_id);
		//	return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IR_ANTICIPATED_TIMER){
		itransport::IRKeyStruct irKey;
		itransport::_extract_from_any(_val.Detail, irKey);
		pApp->pIRHandling->AnticipatedTimer(irKey);
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UPDATE_IR_LABELS){
		itransport::IrLabelGeneralStruct ir_gen;
		itransport::_extract_from_any(_val.Detail, ir_gen);
		pApp->pIRHandling->ReloadIRLabelBuffer(ir_gen);
		
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::HIS_IR_COMMENTS_UPDATE){
		itransport::HistIRCommentsStruct ir_comment;
		itransport::_extract_from_any(_val.Detail, ir_comment);
		pApp->pIRHandling->UpdateHistIRComment(ir_comment);
		
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_IR_LIST){
		pApp->pIRHandling->ReloadIRList();
		return;
	}
	
	//////////////////////////////////////////////////////////////////////////
	// Miscellaneous Event.
	//////////////////////////////////////////////////////////////////////////
	// Whether IFM is manual or auto mode 
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::SWITCH_IFM){
//		CORBA::Boolean ifm_status = 0;
		 CORBA::Short ifm_status = 0;
//		_val.Detail >>=CORBA::Any::to_short(ifm_status);
		_val.Detail >>= ifm_status;
//		bool bIFMStatus = ifm_status;
		if (pApp->GetLoginStatus() == true)
		{
			pFrame = (CMainFrame *)(pApp->m_pMainWnd);
			pFrame->PostMessage(WM_CURRENT_IFM_STATUS, 0, ifm_status);
		}

		return;
	}
	 
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::REFRESH_GIS){
		pApp->pMiscHandling->RefreshGIS();
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IRELSID){
		itransport::IRELSIDStruct ir_els_id;
		itransport::_extract_from_any(_val.Detail, ir_els_id);
		
		pApp->pMiscHandling->UpdateELS_ID(ir_els_id.ir_id, ir_els_id.els_id1, ir_els_id.els_id2);
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::FIRE_PROCESS_BEGIN){
		itransport::FireProcessStruct fire_process;
		itransport::_extract_from_any(_val.Detail, fire_process);
		
		pApp->pMiscHandling->FireProcessStart(fire_process);
		return;
		
	}
	
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::FIRE_PROCESS_END){
		itransport::FireProcessStruct fire_process;
		
		itransport::_extract_from_any(_val.Detail, fire_process);
		
		pApp->pMiscHandling->FireProcessEnd(fire_process);
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TAGGED_EQT_EXISTENCE){
		short Tagged;
		_val.Detail>>= Tagged;
		
		pApp->pMiscHandling->EquipmentTagged(Tagged);
		return;
		
	}
	
	// if there is any system problem, from glide or system internal error 
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::SYSTEM_PROBLEM){
		itransport::SystemProblemStruct sysProblem;
		itransport::_extract_from_any(_val.Detail, sysProblem);
		
		pApp->pMiscHandling->System_Problem(sysProblem);
		return;
		
	}
	
	// emas system problem
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::EMAS_SYSTEM_PROBLEM){
		itransport::EmasSystemProblemStruct sysProblem;
		itransport::_extract_from_any(_val.Detail, sysProblem);
		
		pApp->pMiscHandling->EMAS_System_Problem(sysProblem);
		return;
		
	}
	
	// Traffic Measure, new event
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::EMAS_TRAFFIC_MEASURE){
		pApp->pMiscHandling->RefreshMapSpeed();
		return;
	}


	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFICE_MEASURE_FUSED_NOTIFY){
		pApp->pMiscHandling->RefreshMapSpeed();
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::PTZ_LOCK){
		itransport::PTZLockStruct ptz_lock;
		itransport::_extract_from_any(_val.Detail, ptz_lock);
		//short LOCK_FLAG; // 1 - locked, 0 - not locked
		pApp->pMiscHandling->PTZ_LOCK(ptz_lock.EQT_ID, ptz_lock.LOCK_FLAG);
		return;
		
	}
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TTD_THRESHOLD_UPDATE){
		itransport::TTDThresholdStruct ttd_threshold;
		itransport::_extract_from_any(_val.Detail, ttd_threshold);
		//	pApp->pMiscHandling->PTZ_LOCK(ptz_lock.EQT_ID, ptz_lock.LOCK_FLAG);
		return;
		
	}
	
	// NULL, Notify IW that T3 about to start
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_T3_TO_BEGIN){
		 log.InsertLog(_T("PushView::DispatchMessageQue"), _T("NOTIFY_T3_TO_BEGIN"),_T("start"));

		 if (pApp->GetLoginStatus() == true)
		 {
			 	pFrame = (CMainFrame *)(pApp->m_pMainWnd);
				pFrame->PostMessage(WM_SHOW_T3_INFO, 1, 0);
		 }
		 
		 log.InsertLog(_T("PushView::DispatchMessageQue"), _T("NOTIFY_T3_TO_BEGIN"),_T("end"));
		return;
		
	}
	
	// boolean , Notify IW that T3 ended (true: executed, false:not executed)
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_T3_ENDED){
		CORBA::Boolean eqt_id = 0;
		_val.Detail >>=CORBA::Any::to_boolean(eqt_id);

		bool bExeRes = eqt_id;
		log.InsertLog(_T("PushView::DispatchMessageQue"), _T("NOTIFY_T3_ENDED"),_T("start"));
		
		if (pApp->GetLoginStatus() == true)
		{
			pFrame = (CMainFrame *)(pApp->m_pMainWnd);
			pFrame->PostMessage(WM_SHOW_T3_INFO, 0, bExeRes);
		}


		log.InsertLog(_T("PushView::DispatchMessageQue"), _T("NOTIFY_T3_ENDED"),_T("end"));
		return;
		
	}

	// boolean , // boolean ,true: need, false:not need
	
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_AID_STATUS_CHANGED){
		 itransport::AIDStatusStruct aid_struct;
		 itransport::_extract_from_any(_val.Detail, aid_struct);
		
		 if (pApp->GetLoginStatus() == true)
		 {
		 	pFrame = (CMainFrame *)(pApp->m_pMainWnd);
			pFrame->PostMessage(WM_AID_STATUS, aid_struct.ewayFlag, aid_struct.status);
		 }

		return;
		
	}

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::PP_SCHEDULE_TIMER) {
		 itransport::SchedulePrdPlanStruct SchPrdPlan;
		 itransport::_extract_from_any(_val.Detail, SchPrdPlan);
		 
		 if (pApp->GetLoginStatus() == true)
		 {
			pFrame = (CMainFrame *)(pApp->m_pMainWnd);
			pFrame->PostMessage(WM_PP_TIMER_EXPIRED, 0, SchPrdPlan.PP_ID);
		 }

		 
		 return;
	 }
	 
	 
	//////////////////////////////////////////////////////////////////////////
	// Platform mode, Manual Control, OIE notify the IR
	//////////////////////////////////////////////////////////////////////////
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_IP_MANUAL) {
		 itransport::IP_Manul_Switch IF_Switch;
		 itransport::_extract_from_any(_val.Detail, IF_Switch);
		 
		 if (pApp->GetLoginStatus() == true)
		 {
			pFrame = (CMainFrame *)(pApp->m_pMainWnd);
			pFrame->PostMessage(WM_MANUAL_CONTROL, IF_Switch.manual, IF_Switch.ir_id);
		 }
		 
		 return;
	 }

	//////////////////////////////////////////////////////////////////////////
	// Fallback mode, OIE notify the AP Status changed
	// short, EMAS AP application down(1) or up(0)
	//////////////////////////////////////////////////////////////////////////
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_AP_MANUAL) {
		
		CORBA::Short AP_down;
		_val.Detail >>= AP_down;
		
		if (pApp->GetLoginStatus() == true)
		{
			pFrame = (CMainFrame *)(pApp->m_pMainWnd);
			pFrame->PostMessage(WM_AP_STATUS, 0, AP_down);
		}
		 
		 return;
	 }

	 // If IP comes with glide command control, then update the IR list
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_IP_WithGlideCmd) {
		
		 itransport::IP_WithGlideCmd ip_withGlide; 
		 itransport::_extract_from_any(_val.Detail, ip_withGlide);
		 pApp->pIRHandling->IPWithGlideCmd(ip_withGlide);
		 return;
	 }
	 
	
	 //--------UMH related event -----------------------

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_NEW) {//data structure UMH_ITPT_WO
		 
		 itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO; 
		 itransport::_extract_from_any(_val.Detail, wk_order);
		 pApp->pUMHandling->NewUMHWorkOrder(wk_order);
		 return;
	 }

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_UPDATE) {//data structure UMH_ITPT_WO
		 
		 itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO; 
		 itransport::_extract_from_any(_val.Detail, wk_order);
		 pApp->pUMHandling->UpdateWorkOrder(wk_order);
		 return;
	 }

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_REMOVE) {//data structure UMH_ITPT_WO
		 
		 itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO; 
		 itransport::_extract_from_any(_val.Detail, wk_order);
		 pApp->pUMHandling->RemoveWorkOrder(wk_order);
		 return;
	 }	 

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_72hr_NEW) {//data structure UMH_ITPT_WO
		 
		itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO; 
		 itransport::_extract_from_any(_val.Detail, wk_order);
		 pApp->pUMHandling->New72UMHWorkOrder(wk_order);
		 return;
	 }	 

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_72hr_UPDATE) {//data structure UMH_ITPT_WO
		 
		itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO; 
		 itransport::_extract_from_any(_val.Detail, wk_order);
		 pApp->pUMHandling->Update72WorkOrder(wk_order);
		 return;
	 }	 
	 
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_WORK_ORDER_72hr_REMOVE) {//data structure UMH_ITPT_WO
		 log.InsertLog(_T("UMH"), _T("event id: UMH_WORK_ORDER_72hr_REMOVE"), _T("start"));
		 itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO; 
		 itransport::_extract_from_any(_val.Detail, wk_order);
		 pApp->pUMHandling->Remove72WorkOrder(wk_order);
		 log.InsertLog(_T("UMH"), _T("event id: UMH_WORK_ORDER_72hr_REMOVE"), _T("end"));
		 return;
	 }	 
	 
	 // this event  is ignored temporary
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_OPE_STATUS) {//data structure OPE_Status
		
		 itransport::OPE_Status ope_status; 
		 itransport::_extract_from_any(_val.Detail, ope_status);
		 return;
	 }

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_EMAS) {//String_Array of alarm ID

		 itransport::String_Array_var str_array = new itransport::String_Array;
		 itransport::_extract_from_any(_val.Detail, str_array);
		 pApp->pTechAlarmHandling->UMH_Send_EMAS_Success(str_array);

		 return;
	 }

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_GLIDE) {//String_Array of alarm ID

		 itransport::String_Array_var str_array = new itransport::String_Array;
		 itransport::_extract_from_any(_val.Detail, str_array);
		 pApp->pTechAlarmHandling->UMH_Send_GLIDE_Success(str_array);

		 return;
	 }
/*
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_FAILED_EMAS) {//String_Array of alarm ID

		 itransport::String_Array_var str_array = new itransport::String_Array;
		 itransport::_extract_from_any(_val.Detail, str_array);
		 pApp->pTechAlarmHandling->UMH_Send_EMAS_Failed(str_array);		 
		 return;
	 }

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_FAILED_GLIDE) {//String_Array of alarm ID

		 itransport::String_Array_var str_array = new itransport::String_Array;
		 itransport::_extract_from_any(_val.Detail, str_array);
		 pApp->pTechAlarmHandling->UMH_Send_GLIDE_Failed(str_array);		 
		 return;
	 }


	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_WAIT_EMAS) {//alarm id as string
		 char* alarm_id;
		 _val.Detail>>= alarm_id;
		 pApp->pTechAlarmHandling->UMH_Send_Wait(alarm_id);		 
		 
		 return;
	 }

	 // when the remove sending button is pressed, status change from e->n
 	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_CANCEL) {//alarm id as string
		 char* alarm_id;
		 _val.Detail>>= alarm_id;
		 pApp->pTechAlarmHandling->UMH_Alarm_Send_Cancel(alarm_id);		 
		 
		 return;
	 }
*/
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_EMASCALLIN_NEW) {//data structure Technical Alarm EMAS
		 itransport::Tech_Alarm_EMAS emas_alarm;
		 itransport::_extract_from_any(_val.Detail, emas_alarm);

		 pApp->pTechAlarmHandling->NewTechnicalAlarm(emas_alarm);
		 
		 return;
	 }

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_GLIDECALLIN_NEW) {//data structure Technical Alarm GLIDE
		 itransport::Tech_Alarm_GLIDE glide_alarm;
		 itransport::_extract_from_any(_val.Detail, glide_alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(glide_alarm);		 
		 return;
	 }

	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_EMASCALLIN_UPDATE) {//data structure Technical Alarm EMAS
		 itransport::Tech_Alarm_EMAS emas_alarm;
		 itransport::_extract_from_any(_val.Detail, emas_alarm);
		 
		 pApp->pTechAlarmHandling->ReplaceEMASTechnicalAlarm(emas_alarm);		 
		 return;
	 }
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_GLIDECALLIN_UPDATE) {//data structure Technical Alarm GLIDE
		 itransport::Tech_Alarm_GLIDE glide_alarm;
		 itransport::_extract_from_any(_val.Detail, glide_alarm);
		
		 pApp->pTechAlarmHandling->ReplaceGlideTechnicalAlarm(glide_alarm);		 
		 return;
	 }


	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_STATIC_DATA_CHANGED) {//alarm id as string
		 
		 
		 pApp->pUMHandling->InitBuffer();
		 
		 return;
	 }

	 

	 
}

void CUntypedPullCon::Start()
{

restart:

  CString sService("NameService=iioploc://");
  sService = sService + pApp->sIP+":"+pApp->sPort+"/NameService";
  
  char *pService; //= new char[100];  yxb 20/08/2005 memory leak 
  pService = strdup((LPCSTR)sService);

	try 
	{
		// Initialize the ORB.

		int argc=3;
		char *argv[]=
					{	"PushView",
						"-ORBInitRef",
						pService
					};

	CORBA::ORB_var orb = NULL;
		
	if (orb == NULL)
		orb = CORBA::ORB_init(argc, argv);


	CosNaming::Name fullname;

	fullname.length(3);
	fullname[0].id = (const char *) "ITRANSPORT";//project name
	fullname[0].kind = (const char *) "";

	fullname[1].id = (const char *) "EVENT_CHANNEL";//module namev  //OI
	fullname[1].kind = (const char *) "";

	fullname[2].id = (const char *) "oi_iw";//interface name  //iw_oi
	fullname[2].kind = (const char *) "";

	// get service reference
	CosNaming::NamingContext_var rootContext =
		CosNaming::NamingContext::_narrow(orb->resolve_initial_references("NameService"));

	CORBA::Object_var obj = rootContext->resolve(fullname);



	CosNotifyChannelAdmin::EventChannel_var channel
		= CosNotifyChannelAdmin::EventChannel::_narrow(obj);

	
	// get its default consumer admin
	CosNotifyChannelAdmin::ConsumerAdmin_var admin= channel->default_consumer_admin();

	CosNotifyChannelAdmin::ProxyID	proxy_id;

	// create a proxy
	CosNotifyChannelAdmin::ProxySupplier_var proxy
		= admin->obtain_notification_pull_supplier(
			CosNotifyChannelAdmin::ANY_EVENT, proxy_id);

	_supplier = CosNotifyChannelAdmin::ProxyPullSupplier::_narrow(proxy);

	// connect the consumer to the supplier proxy 
	_supplier->connect_any_pull_consumer(NULL);


	while (true)
	{
		
		try{
			itransport::OIEventObject _val;
			CORBA::Any_var  data;
			
			data = _supplier->pull();
			
			itransport::_extract_from_any(data, _val);
			WriteToBuffer(_val);
		}
		
		catch(CORBA::Exception& e) {
			log.InsertExceptionError("caught exception:","error");
			Sleep(1000);
			free(pService);
			goto restart;
		}
	}
	}

	catch (const CORBA::Exception& e) {
			log.InsertExceptionError(_T("PushView::InitialORB()"), CCorbaIW::handle_exception(e));
			//delete [] pService;
			free(pService);
			goto restart;
	}

	//delete [] pService;
	free(pService);
}

void CUntypedPullCon::TimerTriggerDispatch()
{
	////////////////////////////////////
	// access the event buffer 
	/////////////////////////////////////
	tempQueue.RemoveAll();
	CSingleLock sLock(&m_mutex);   
				
	itransport::OIEventObject tempObj;

	sLock.Lock();
	if (eventQueue.GetSize() > 0)
	{
		try
		{
			tempQueue.Copy(eventQueue);
		}
		
		catch(...)
		{
			CString sTemp;
			sTemp.Format("Copy from eventQue to tempQueue failed");  
			log.InsertEventChannel(sTemp);
			
		}
		eventQueue.RemoveAll();
	}

	sLock.Unlock();
	

	////////////////////////////////////////////////////////////////////
	// dispatch the event buffer
	//////////////////////////////////////////////////////////////////
	int nQueSize = tempQueue.GetSize();
	
	if (nQueSize <= 0)
	{
//		CheckEventChannelStatus();
		return; 
	}


	int i (-1);
	try {
		
		for ( i=0; i<nQueSize; i++)
		{
			CString sTemp;
			
			try{
//				log.InsertLog(_T("PushView:TimerTriggerDispatch"), _T("tempObj"), _T("start"));
				tempObj = tempQueue.ElementAt(i);
//				log.InsertLog(_T("PushView::TimerTriggerDispatch"), _T("tempObj"), _T("end"));

//				log.InsertLog(_T("PushView:TimerTriggerDispatch"), _T("DispatchMessageQue"), _T("start"));
				DispatchMessageQue(tempObj);
//				log.InsertLog(_T("PushView:TimerTriggerDispatch"), _T("DispatchMessageQue"), _T("end"));
			}
			
			catch(...)
			{
				CString sTemp;
				sTemp.Format("Event ID: %ld, QueSize: %d, index: %d", tempObj.EventNo, nQueSize, i);
				log.InsertExceptionError("Loop Failed\t", sTemp);
				
			}
	
		}
	}
	catch(...)
	{
		CString sTemp;
		sTemp.Format("Event ID: %ld, QueSize: %d, index: %d", tempObj.EventNo, nQueSize, i);
		log.InsertExceptionError("PushView:: TimerTriggerDispatch Failed ", sTemp);
	}
	
	tempQueue.RemoveAll();
}



VOID CUntypedPullCon::WriteToBuffer(itransport::OIEventObject _val) 
{
	CString str, sDesc;
	CSingleLock sLock(&m_mutex);   
	// Write to the shared buffer.
	BOOL bLockRes(FALSE), bUnLockRes(FALSE);
	bLockRes = sLock.Lock();
	if (!bLockRes)
	{ 
		log.InsertExceptionError("PushView:: WriteToBuffer ",_T("Lock Failed."));
           // Error exit.
    } 

	
//	eventMap.Lookup(_val.EventNo, sDesc);
//	str.Format("%d", _val.EventNo);
//	log.InsertLog(_T("EventChannel"), str, _T("\n"));
	
	eventQueue.Add(_val);
	bUnLockRes = sLock.Unlock();

	if (!bUnLockRes)
	{ 
		log.InsertExceptionError("PushView:: WriteToBuffer ",_T("UnLock Failed."));
           // Error exit.
    } 


}


