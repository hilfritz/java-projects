// PushView.cpp: implementation of the PushView class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "PushView.h"
#include "string.h"
#include "strstrea.h"
#include "MainFrm.h"
#include "IWErrorLog.h"
#include "VmsHandling.h"

#include "OIUserProfileCfg.h"
#include "SvrConnectedSock.h"
#include "TrafficAlertHandling.h"
#include "TechnicalAlarmHandling.h"
#include "ReadingAlarmHandling.h"
#include "MiscHandling.h"
#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

static CIWErrorLog Log;
PushView::PushView()
{
	setChannelName("oi_iw");
	setClassName("PushView");
	setPOAName("event_service_poa");
}

PushView::~PushView()
{
}

void PushView::DispatchMessageQue(itransport::OIEventObject _val)
{
	CString msg;
	msg.Format("EventNo=%d", _val.EventNo);
	Log.Trace("PushView::DispatchMessageQue", msg);

	//Configuration: User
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

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_NEW_EA) {
		itransport::Traffic_Alert_EA _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		_alert.ackTime = 0;
		TrafficAlertHandling::NewTrafficAlertEA(_alert, "cur");
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_ACK_EA) {
		itransport::Traffic_Alert_EA _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		TrafficAlertHandling::UponReceiptOfAck(_alert.alertID, _alert.ackTime / 1000, _alert.qualif);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_UPDATE_EA) {
		itransport::Traffic_Alert_EA _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		TrafficAlertHandling::UpdateTrafficAlertEA(_alert);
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

	if (_val.EventNo ==
			itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_EA)
	{
		Log.Trace("PushView::TECH_ALARM_NEW_EA", "starts");
		itransport::Tech_Alarm_EA _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		short status = _alarm.status;
		Log.Trace("PushView" ,"alarm status = " + StringUtil::toString(_alarm.status));
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		Log.Trace("PushView::TECH_ALARM_NEW_EA", "ends");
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

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_EMAS) {
		itransport::Tech_Alarm_EMAS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceEMASTechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_EA) {
		itransport::Tech_Alarm_EA _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceEATechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_GLIDE) {
		itransport::Tech_Alarm_GLIDE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceGlideTechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_REPLACE_JEYE) {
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
			pApp->pTechAlarmHandling->ReceiveTechAlarmEmasAck(_alarm.alarm_id, _alarm.ackDate/1000, _alarm.status);
		}
		catch(...)
		{
			Log.InsertExceptionError(_T("TECH_ALARM_ACK_EMAS"), (LPCSTR)(_alarm.alarm_id));
		}
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_EA) {
		itransport::Tech_Alarm_EA _alarm;
		try
		{
			itransport::_extract_from_any(_val.Detail, _alarm);
			pApp->pTechAlarmHandling->ReceiveTechAlarmEaAck(_alarm.alarmID, _alarm.ackDate/1000, _alarm.status);
		}
		catch(...)
		{
			log.InsertExceptionError(_T("TECH_ALARM_ACK_EA"), (LPCSTR)(_alarm.alarmID));
		}
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ITPTCALLIN_ACK) {
		itransport::Tech_Alarm_Itpt _alarm;
		try
		{
			itransport::_extract_from_any(_val.Detail, _alarm);
			pApp->pTechAlarmHandling->ReceiveTechAlarmItptAck(_alarm.alarmID, _alarm.ackDate/1000, _alarm.status);
		}
		catch(...)
		{
			log.InsertExceptionError(_T("TECH_ALARM_ITPTCALLIN_ACK"), (LPCSTR)(_alarm.alarmID));
		}
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_GLIDE) {
		itransport::Tech_Alarm_GLIDE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmGlideAck(_alarm.alarm_id, _alarm.ackDate/1000, _alarm.status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_JEYE) {
		itransport::Tech_Alarm_JEYE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmJeyeAck(_alarm.alarm_id, _alarm.ackDate/1000, _alarm.status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_UPDATE_GLIDE) {
		itransport::Tech_Alarm_GLIDE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceGlideTechnicalAlarm(_alarm);
		return;
	}

	if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_EMAS){
		itransport::Tech_Alarm_EMAS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->CloseAlarm(_alarm);

		return;
	}

	if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_EA){
		itransport::Tech_Alarm_EA _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->CloseAlarm(_alarm);

		return;
	}

	if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ITPTCALLIN_CLOSE){
		itransport::Tech_Alarm_Itpt _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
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

	if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_JEYE){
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
			Log.InsertExceptionError(_T("Dispatch Message::TECH_ALARM_FALSE"), _T(""));
		}
		//	itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->DeleteFalseAlarm(_alarm_id);

		return;
	}

	/////////////////////////// ST Technical Alarm Handling ///////////////////////////

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_ST) {
		itransport::Tech_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_UPDATE_ST) {
		itransport::Tech_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceSTTechnicalAlarm(_alarm);
		return;
	}

	if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_ST){
		itransport::Tech_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->CloseAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_ST) {
		itransport::Tech_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmSTAck(_alarm.alarm_id, _alarm.ackDate/1000, _alarm.status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_ST_WITHOUT_ACK){
		itransport::Tech_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmSTWithoutAck(_alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_ST) {
		itransport::String_Array_var str_array = new itransport::String_Array;
		itransport::_extract_from_any(_val.Detail, str_array);
		pApp->pTechAlarmHandling->UMH_Send_ST_Success(str_array);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_STCALLIN_NEW) {
		itransport::Tech_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event:: TECH_ALARM_STCALLIN_UPDATE) {
		itransport::Tech_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceSTTechnicalAlarm(_alarm);
		return;
	}

	/* ver ERS - ERS Technical Alarm Handling */

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_NEW_ERS) {
		itransport::Tech_Alarm_ERS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_UPDATE_ERS) {
		itransport::Tech_Alarm_ERS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceERSTechnicalAlarm(_alarm);
		return;
	}

	if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_ERS){
		itransport::Tech_Alarm_ERS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->CloseAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ACK_ERS) {
		itransport::Tech_Alarm_ERS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmERSAck(_alarm.alarm_id, _alarm.ackDate/1000, _alarm.status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_ERS_WITHOUT_ACK){
		itransport::Tech_Alarm_ERS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmERSWithoutAck(_alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);
		return;
	}

	/////////////////////////////////////////////////////////////////////////////////////////////

	//Traffic Alert Handling
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_NEW_ST) {
		itransport::Traffic_Alert_ST _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		_alert.ackDate = 0;
		TrafficAlertHandling::NewTrafficAlertST(_alert, "cur");
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_ACK_ST) {
		itransport::Traffic_Alert_ST _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		TrafficAlertHandling::UponReceiptOfAck(_alert.alert_id, _alert.ackDate / 1000, _alert.qualif);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TRAFFIC_ALERT_UPDATE_ST) {
		itransport::Traffic_Alert_ST _alert;
		itransport::_extract_from_any(_val.Detail, _alert);
		TrafficAlertHandling::UpdateTrafficAlertST(_alert);
		return;
	}

	//Configuration: Pictogram
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::ITS_PIC_CODE_ADD) {
		itransport::ITSPicCodeStruct _pic_code_struct;
		itransport::_extract_from_any(_val.Detail, _pic_code_struct);

		pFrame = (CMainFrame *)(pApp->m_pMainWnd);
		pFrame->m_OIPictogramCfg.Evn_ITSPIC_CODE_ADD(_pic_code_struct);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::ITS_PIC_CODE_MODIFY) {
		itransport::ITSPicCodeStruct _pic_code_struct;
		itransport::_extract_from_any(_val.Detail, _pic_code_struct);

		pFrame = (CMainFrame *)(pApp->m_pMainWnd);
		pFrame->m_OIPictogramCfg.Evn_ITSPIC_CODE_MODIFY(_pic_code_struct);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::ITS_PIC_CODE_DELETE) {
		itransport::ITSPicCodeStruct _pic_code_struct;
		itransport::_extract_from_any(_val.Detail, _pic_code_struct);

		pFrame = (CMainFrame *)(pApp->m_pMainWnd);
		pFrame->m_OIPictogramCfg.Evn_ITSPIC_CODE_DELETE(_pic_code_struct);
		return;
	}

	// 3. --------------------WITHOUT ACK Start -----------------
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_EMAS_WITHOUT_ACK){
		itransport::Tech_Alarm_EMAS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmEmasWithoutAck(_alarm.alarm_id, _alarm.clearDate/1000, _alarm.status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_EA_WITHOUT_ACK){
		itransport::Tech_Alarm_EA _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReceiveTechAlarmEaWithoutAck(_alarm.alarmID, _alarm.clearDate/1000, _alarm.status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_CLOSE_GLIDE_WITHOUT_ACK){
		itransport::Tech_Alarm_GLIDE _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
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
		pApp->pReadingAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}

	//1. New End

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCSCALLIN_NEW) {
		itransport::Reading_Alarm_PMCS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCSCALLIN_UPDATE) {
		itransport::Reading_Alarm_PMCS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->ReplaceReadingAlarmPMCS(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRECALLIN_NEW) {
		itransport::Reading_Alarm_Fire _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRECALLIN_UPDATE) {
		itransport::Reading_Alarm_Fire _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->ReplaceReadingAlarmFire(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRE_ACK) {
		itransport::Reading_Alarm_Fire _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->ReceiveReadingAlarmFireAck(_alarm.alarm_id, _alarm.ackTime/1000, _alarm.status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCS_ACK) {
		itransport::Reading_Alarm_PMCS _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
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
		pApp->pReadingAlarmHandling->ReplaceReadingAlarmPMCS(_alarm);
		return;
	}

	//////////// Reading Alarm from ST Start/////////////////////////

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_ST_NEW) {
		itransport::Reading_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_STCALLIN_NEW) {
		itransport::Reading_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_STCALLIN_UPDATE) {
		itransport::Reading_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->ReplaceReadingAlarmST(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_ST_ACK) {
		itransport::Reading_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->ReceiveReadingAlarmSTAck(_alarm.alarm_id, _alarm.ackTime/1000, _alarm.status);
		return;
	}

	if  (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_ST_CLOSE){
		itransport::Reading_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->CloseAlarm(_alarm);

		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_ST_CLOSE_WITHOUT_ACK) {
		itransport::Reading_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->ReceiveReadingAlarmSTWithoutAck(_alarm.alarm_id, _alarm.clearTime/1000, _alarm.status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_ST_REPLACE) {
		itransport::Reading_Alarm_ST _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pReadingAlarmHandling->ReplaceReadingAlarmST(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_READING_ALARM_SEND_SUCCESS_ST) {
		itransport::String_Array_var str_array = new itransport::String_Array;
		itransport::_extract_from_any(_val.Detail, str_array);
		pApp->pReadingAlarmHandling ->UMH_Send_ReadingAlarmST_Success(str_array);
		return;
	}
	/////////////////////Reading Alarm from ST End //////////////////////////////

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
			Log.InsertExceptionError(_T("Dispatch Message::IR_CLOSURE"), _T(""));
		}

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
			Log.InsertExceptionError(_T("IR_FINISH"), _T(""));
		}

		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IR_SPEED)
	{
		itransport::IRSpeedSeq irSpeedList;
		itransport::_extract_from_any(_val.Detail, irSpeedList);
		int nSize = irSpeedList.length();
		pApp->pIRHandling->UpdateIRSpeed(irSpeedList);

		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::IR_ANTICIPATED_TIMER) {
		itransport::IRKeyStruct irKey;
		itransport::_extract_from_any(_val.Detail, irKey);
		pApp->pIRHandling->AnticipatedTimer(irKey);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UPDATE_IR_LABELS) {
		itransport::IrLabelGeneralStruct ir_gen;
		itransport::_extract_from_any(_val.Detail, ir_gen);
		pApp->pIRHandling->ReloadIRLabelBuffer(ir_gen);

		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::HIS_IR_COMMENTS_UPDATE) {
		itransport::HistIRCommentsStruct ir_comment;
		itransport::_extract_from_any(_val.Detail, ir_comment);
		pApp->pIRHandling->UpdateHistIRComment(ir_comment);

		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_IR_LIST){
		Log.Trace("PushView","NOTIFY_IR_LIST event starts");
		pApp->pIRHandling->ReloadIRList();
		Log.Trace("PushView","NOTIFY_IR_LIST event ends");
		return;
	}

	//////////////////////////////////////////////////////////////////////////
	// Miscellaneous Event.
	//////////////////////////////////////////////////////////////////////////
	// Whether IFM is manual or auto mode
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::SWITCH_TEM){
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

		Log.Trace(_T("Event IRELSID"), _T("starts"));
		pApp->pMiscHandling->UpdateELS_ID(ir_els_id.ir_id, ir_els_id.els_id1, ir_els_id.els_id2);
		Log.Trace(_T("Event IRELSID"), _T("ends"));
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
		Log.InsertLog(_T("PushView::DispatchMessageQue"), _T("NOTIFY_T3_TO_BEGIN"),_T("start"));

		if (pApp->GetLoginStatus() == true)
		{
			pFrame = (CMainFrame *)(pApp->m_pMainWnd);
			pFrame->PostMessage(WM_SHOW_T3_INFO, 1, 0);
		}

		Log.InsertLog(_T("PushView::DispatchMessageQue"), _T("NOTIFY_T3_TO_BEGIN"),_T("end"));
		return;
	}

	// boolean , Notify IW that T3 ended (true: executed, false:not executed)
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_T3_ENDED){
		CORBA::Boolean eqt_id = 0;
		_val.Detail >>=CORBA::Any::to_boolean(eqt_id);

		bool bExeRes = eqt_id;
		Log.InsertLog(_T("PushView::DispatchMessageQue"), _T("NOTIFY_T3_ENDED"),_T("start"));

		if (pApp->GetLoginStatus() == true)
		{
			pFrame = (CMainFrame *)(pApp->m_pMainWnd);
			pFrame->PostMessage(WM_SHOW_T3_INFO, 0, bExeRes);
		}

		Log.InsertLog(_T("PushView::DispatchMessageQue"), _T("NOTIFY_T3_ENDED"),_T("end"));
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
			CCorbaIwClient *pCorbaClient;
			pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

			int	nResult(-1);
			::itransport::PrdPlanStruct_var	PP_CmdList;

			nResult = pCorbaClient->GetPrdPlan(SchPrdPlan.PP_ID, PP_CmdList.out());
			int zone;
			if (nResult == 0) {
				zone = PP_CmdList->PP_HEADER.ZONE_ID;
			}

			CFunctionControl m_FunctionControl;
			if(zone == -1 || m_FunctionControl.IsZoneMatched(zone) == TRUE){
				pFrame = (CMainFrame *)(pApp->m_pMainWnd);
				pFrame->PostMessage(WM_PP_TIMER_EXPIRED, 0, SchPrdPlan.PP_ID);
			}
		}

		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::NOTIFY_JET_FAN_THRESHOLD) {
		itransport::EMJetFanList JetFanList;
		itransport::_extract_from_any(_val.Detail, JetFanList);
		
		if (pApp->GetLoginStatus() == true)
		{
			pFrame = (CMainFrame *)(pApp->m_pMainWnd);
			pFrame->PostMessage(WM_JET_RUNNING_STATUS, 0, JetFanList.thresholdMax);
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
		Log.InsertLog(_T("UMH"), _T("event id: UMH_WORK_ORDER_72hr_REMOVE"), _T("start"));
		itransport::UMH_ITPT_WO_var wk_order = new itransport::UMH_ITPT_WO;
		itransport::_extract_from_any(_val.Detail, wk_order);
		pApp->pUMHandling->Remove72WorkOrder(wk_order);
		Log.InsertLog(_T("UMH"), _T("event id: UMH_WORK_ORDER_72hr_REMOVE"), _T("end"));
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

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_EA) {//String_Array of alarm ID

		itransport::String_Array_var str_array = new itransport::String_Array;
		itransport::_extract_from_any(_val.Detail, str_array);
		pApp->pTechAlarmHandling->UMH_Send_EA_Success(str_array);

		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_GLIDE) {//String_Array of alarm ID

		itransport::String_Array_var str_array = new itransport::String_Array;
		itransport::_extract_from_any(_val.Detail, str_array);
		pApp->pTechAlarmHandling->UMH_Send_GLIDE_Success(str_array);

		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_JEYE) {
		itransport::String_Array_var str_array = new itransport::String_Array;
		itransport::_extract_from_any(_val.Detail, str_array);
		pApp->pTechAlarmHandling->UMH_Send_JEYE_Success(str_array);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_THRESHOLD) {
		itransport::String_Array_var str_array = new itransport::String_Array;
		itransport::_extract_from_any(_val.Detail, str_array);
		pApp->pTechAlarmHandling->UMH_Send_TTDThreshold_Success(str_array);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_PMCS) {
		itransport::String_Array_var str_array = new itransport::String_Array;
		itransport::_extract_from_any(_val.Detail, str_array);
		pApp->pReadingAlarmHandling ->UMH_Send_ReadingAlarmPMCS_Success(str_array);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_ALARM_SEND_SUCCESS_FIRE) {
		itransport::String_Array_var str_array = new itransport::String_Array;
		itransport::_extract_from_any(_val.Detail, str_array);
		pApp->pReadingAlarmHandling ->UMH_Send_ReadingAlarmFire_Success(str_array);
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

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_EACALLIN_NEW) {//data structure Technical Alarm EA
		itransport::Tech_Alarm_EA ea_alarm;
		itransport::_extract_from_any(_val.Detail, ea_alarm);

		pApp->pTechAlarmHandling->NewTechnicalAlarm(ea_alarm);

		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ITPTCALLIN_NEW) {
		itransport::Tech_Alarm_Itpt itpt_alarm;
		itransport::_extract_from_any(_val.Detail, itpt_alarm);

		pApp->pTechAlarmHandling->NewTechnicalAlarm(itpt_alarm);

		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_GLIDECALLIN_NEW) {//data structure Technical Alarm GLIDE
		itransport::Tech_Alarm_GLIDE glide_alarm;
		itransport::_extract_from_any(_val.Detail, glide_alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(glide_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UPDATE_SEND_EXT_LINK) {
		itransport::Interface_Status _interface_status;
		itransport::_extract_from_any(_val.Detail, _interface_status);

		pFrame = (CMainFrame *)(pApp->m_pMainWnd);
		if (pFrame != NULL)
			pFrame-> Set_Link_Send_Status(_interface_status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_JEYECALLIN_NEW) {
		itransport::Tech_Alarm_JEYE jeye_alarm;
		itransport::_extract_from_any(_val.Detail, jeye_alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(jeye_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event:: TECH_ALARM_JEYECALLIN_UPDATE) {
		itransport::Tech_Alarm_JEYE jeye_alarm;
		itransport::_extract_from_any(_val.Detail, jeye_alarm);
		pApp->pTechAlarmHandling->ReplaceJEYETechnicalAlarm(jeye_alarm);
		return;
	}

	//////////////////////// 01/06/2006 /////////////////////////////////////
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UPDATE_SITE_LOCKLIST){
		itransport::LockChangeStruct  lock;
		itransport::_extract_from_any(_val.Detail, lock);
		pApp->pMiscHandling->UpdateSiteLOCK(lock);
		return;
	}
	//////////////////////////////////////////////////////////////////////////////

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_THRESHOLDCALLIN_NEW) {
		itransport::Tech_Alarm_TTDThreshold  _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->NewTechnicalAlarm(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_THRESHOLDCALLIN_UPDATE) {
		itransport::Tech_Alarm_TTDThreshold  _alarm;
		itransport::_extract_from_any(_val.Detail, _alarm);
		pApp->pTechAlarmHandling->ReplaceTTDThreshold(_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCSCALLIN_NEW) {
		itransport::Reading_Alarm_PMCS  reading_pmcs_alarm;
		itransport::_extract_from_any(_val.Detail, reading_pmcs_alarm);
		pApp->pReadingAlarmHandling->NewTechnicalAlarm( reading_pmcs_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_PMCSCALLIN_UPDATE) {
		itransport::Reading_Alarm_PMCS  reading_pmcs_alarm;
		itransport::_extract_from_any(_val.Detail, reading_pmcs_alarm);
		pApp->pReadingAlarmHandling->ReplaceReadingAlarmPMCS(reading_pmcs_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRECALLIN_NEW) {
		itransport::Reading_Alarm_Fire  reading_fire_alarm;
		itransport::_extract_from_any(_val.Detail, reading_fire_alarm);
		pApp->pReadingAlarmHandling->NewTechnicalAlarm(reading_fire_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::READING_ALARM_FIRECALLIN_UPDATE) {
		itransport::Reading_Alarm_Fire  reading_fire_alarm;
		itransport::_extract_from_any(_val.Detail, reading_fire_alarm);
		pApp->pReadingAlarmHandling->ReplaceReadingAlarmFire(reading_fire_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_EMASCALLIN_UPDATE) {//data structure Technical Alarm EMAS
		itransport::Tech_Alarm_EMAS emas_alarm;
		itransport::_extract_from_any(_val.Detail, emas_alarm);

		pApp->pTechAlarmHandling->ReplaceEMASTechnicalAlarm(emas_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_EACALLIN_UPDATE) {//data structure Technical Alarm EA
		itransport::Tech_Alarm_EA ea_alarm;
		itransport::_extract_from_any(_val.Detail, ea_alarm);

		pApp->pTechAlarmHandling->ReplaceEATechnicalAlarm(ea_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_ITPTCALLIN_UPDATE) {//data structure Technical Alarm EA
		itransport::Tech_Alarm_Itpt itpt_alarm;
		itransport::_extract_from_any(_val.Detail, itpt_alarm);

		pApp->pTechAlarmHandling->ReplaceItptTechnicalAlarm(itpt_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_GLIDECALLIN_UPDATE) {//data structure Technical Alarm GLIDE
		itransport::Tech_Alarm_GLIDE glide_alarm;
		itransport::_extract_from_any(_val.Detail, glide_alarm);

		pApp->pTechAlarmHandling->ReplaceGlideTechnicalAlarm(glide_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::TECH_ALARM_JEYECALLIN_UPDATE) {
		itransport::Tech_Alarm_JEYE jeye_alarm;
		itransport::_extract_from_any(_val.Detail, jeye_alarm);
		pApp->pTechAlarmHandling->ReplaceJEYETechnicalAlarm(jeye_alarm);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::UMH_STATIC_DATA_CHANGED) {//alarm id as string

		pApp->pUMHandling->InitBuffer();
		return;
	}

	// for KPE IR by yxb 01/10/2005   KPE_IR_OPEN=530;//data structure IR ID as long
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::KPE_IR_OPEN){
		::CORBA::Long _ir_id;
		_val.Detail >>= _ir_id;

		pApp->pIRHandling->UpdateIROpen(_ir_id) ;
		return;
	}

	// for KPE Equipment by yxb 01/10/2005   KPE_Equipment_Refresh=531;//data structure Equipment ID as String
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::KPE_Equipment_Refresh){
		::CORBA::String _sEqtID;
		_val.Detail >>= _sEqtID;
		pApp->pMiscHandling->RefreshGISEqt_KPE(_sEqtID);
		return;
	}

	//WangDa modified for Visinotify enhancement
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::ST_Equipment_Refresh){
		itransport::String_Array _sEqtID;
		itransport::_extract_from_any(_val.Detail, _sEqtID);
		for (int i = 0;i < _sEqtID.length();i++){
			CString EqtID = _sEqtID[i];
			pApp->pMiscHandling->RefreshGISEqt_FCT(EqtID);
		}
		return;
	}

	/* ver ERS */
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::ERS_Equipment_Refresh){
		::CORBA::String _sEqtID;
		_val.Detail >>= _sEqtID;
		pApp->pMiscHandling->RefreshGISEqt_ERS(_sEqtID);
		return;
	}

	/*ver 6.37 - */
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::EMAS_NO_RT_NEW){
		pApp->pTechAlarmHandling->ReloadNoRTAttrBuffer();
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::VMS_MESSAGE_UPDATE_CVMS){
		itransport::CVMS_Detail_Seq _status;
		itransport::_extract_from_any(_val.Detail, _status);
		pApp->pVmsHandling->UpdateCvms(_status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::VMS_MESSAGE_UPDATE_RVMS){
		itransport::RVMS_Detail_Seq _status;
		itransport::_extract_from_any(_val.Detail, _status);
		pApp->pVmsHandling->UpdateRvms(_status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::VMS_MESSAGE_UPDATE_VMS1){
		itransport::VMS1_Detail_Seq _status;
		itransport::_extract_from_any(_val.Detail, _status);
		pApp->pVmsHandling->UpdateVms1(_status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::VMS_MESSAGE_UPDATE_VMS2){
		itransport::VMS2_Detail_Seq _status;
		itransport::_extract_from_any(_val.Detail, _status);
		pApp->pVmsHandling->UpdateVms2(_status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::MCE_SIGNBOARD_IMAGE){		//WangDa added for MCE version
		itransport::MceSignboardImage _status;
		itransport::_extract_from_any(_val.Detail, _status);
		pApp->pVmsHandling->UpdateMCEVMSImage(_status);
		CString eqtid = _status.equipmentId;
		pApp->pMiscHandling->RefreshGISEqt_KPE(eqtid);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::EMAS_VMS_UPDATE){
		itransport::EMAS_VMS_Detail _status;
		itransport::_extract_from_any(_val.Detail, _status);
		pApp->pVmsHandling->UpdateEmasVms(_status);
		return;
	}

	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::ST_COLOR_VMS_UPDATE){
		CIWErrorLog log;
		log.Message("DispatchMessageQue", "ST_COLOR_VMS_UPDATE");

		itransport::VMS_Status_ST  _status;
		itransport::_extract_from_any(_val.Detail, _status);

		CGlobeVar::ST_COLORVMS tmpPtr;

		tmpPtr.eqt_id = _status.equipId;
		tmpPtr.defaultColor = _status.defaultColor;
		tmpPtr.alarm= (const char*)_status.alarm;
		tmpPtr.type = _status.type;
		tmpPtr.flash_mode = _status.flash_mode;
		tmpPtr.dim_level = _status.dim_level;
		tmpPtr.dim_mode = _status.dim_mode;
		tmpPtr.page_flag = _status.page_flag;
		tmpPtr.page_msg = _status.page_msg;
		
		tmpPtr.tagging = _status.tagging;
		tmpPtr.comments = _status.comments;
		
		log.Message("DispatchMessageQue", "Generate vms pictures");
 		pApp->pVmsHandling->UpdateSGTColorVms(tmpPtr);

		log.Message("DispatchMessageQue", "Trigger GIS updates");
		pApp->pMiscHandling->UpdateEqtInfoGIS(tmpPtr.eqt_id,"SGT_Channel");

		return;
	}
}
