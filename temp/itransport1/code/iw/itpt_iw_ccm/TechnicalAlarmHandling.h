// TechnicalAlarmHandling.h: interface for the CTechnicalAlarmHandling class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TECHNICALALARMHANDLING_H__216B5F39_1396_4752_AB0E_1DC14FC1F152__INCLUDED_)
#define AFX_TECHNICALALARMHANDLING_H__216B5F39_1396_4752_AB0E_1DC14FC1F152__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "stdafx.h"
#include "TechAlarmData.h"
//#include "oi_glide_data_c.h"	// Added by ClassView

enum ALARM_ACTION{
	ALARM_NEW	= 0,
	ALARM_REPLACE,
	ALARM_DELETE
};

class CTechnicalAlarmHandling  
{
	public:
		void UMH_Alarm_Send_Cancel(CString alarm_id);
		void UMHCallinFalse(CString alarm_id);
		void UMH_Send_Wait(CString alarm_id);
		void UMH_Send_EMAS_Success(itransport::String_Array_var _val);
		void UMH_Send_EA_Success(itransport::String_Array_var _val);
		void UMH_Send_GLIDE_Success(itransport::String_Array_var _val);
		void UMH_Send_JEYE_Success(itransport::String_Array_var _val);


		void UMH_Send_Failed(itransport::String_Array_var _val);

		void ClearHisBuffer();
		void ReloadTechAlarm();
		void RefreshGISEqt(CString sEqtID);

		long DeleteClosedAlarms();
		CTechnicalAlarmHandling();
		virtual ~CTechnicalAlarmHandling();

		long GetCurrentTechnicalAlarm();
		long NewTechnicalAlarm(itransport::Tech_Alarm_EMAS _alarm);
		long NewTechnicalAlarm(itransport::Tech_Alarm_GLIDE _alarm);
		long NewTechnicalAlarm(itransport::Tech_Alarm_JEYE _alarm);
		long NewTechnicalAlarm(itransport::Tech_Alarm_TTDThreshold _alarm);
		long NewTechnicalAlarm(itransport::Tech_Alarm_EA _alarm);
		long NewTechnicalAlarm(itransport::Tech_Alarm_Itpt _alarm);

		long SendAckTechAlarm(const char *alarmID);
		long ClearTechnicalAlarm(const char *alarmID);
		long TechAlarm_False(const char *alarmID);
		long DeleteFalseAlarm(const char * _alarm_id);

		long GetHistTechAlarms(CString AlarmSource, long StartDate, long EndDate);

		long CloseAlarm(itransport::Tech_Alarm_EMAS _alarm);
		long CloseAlarm(itransport::Tech_Alarm_EA _alarm);
		long CloseAlarm(itransport::Tech_Alarm_Itpt _alarm);
		long CloseAlarm(itransport::Tech_Alarm_TTDThreshold _alarm);
		long CloseAlarm(itransport::Tech_Alarm_GLIDE _alarm);
		long CloseAlarm(itransport::Tech_Alarm_JEYE _alarm);


		long ReceiveTechAlarmEmasAck(const char* _alarm_id, long ack_date,
				const char* status);
		long ReceiveTechAlarmEaAck(const char* _alarm_id, long ack_date,
				short status);
		long ReceiveTechAlarmItptAck(const char* _alarm_id, long ack_date,
				const char* status);
		long ReceiveTechAlarmGlideAck(const char* _alarm_id, long ack_date,
				const char* status);
		long ReceiveTechAlarmTTDAck(itransport::Tech_Alarm_TTDThreshold
				_alarm);
		long ReceiveTechAlarmJeyeAck(const char* _alarm_id, long ack_date,
				const char* status);

		long ReplaceEMASTechnicalAlarm(itransport::Tech_Alarm_EMAS _alarm);
		long ReplaceEATechnicalAlarm(itransport::Tech_Alarm_EA _alarm);
		long ReplaceItptTechnicalAlarm(itransport::Tech_Alarm_Itpt _alarm);
		long ReplaceGlideTechnicalAlarm(itransport::Tech_Alarm_GLIDE _alarm);
		long ReplaceTTDThreshold(itransport::Tech_Alarm_TTDThreshold _alarm);
		long ReplaceJEYETechnicalAlarm(itransport::Tech_Alarm_JEYE _alarm);

		// without ack 	
		long ReceiveTechAlarmEmasWithoutAck(const char* _alarm_id, long clear_date, const char * status);
		long ReceiveTechAlarmEaWithoutAck(const char* _alarm_id, long clear_date, short status);
		long ReceiveTechAlarmGlideWithoutAck(const char* _alarm_id, long clear_date, const char * status);
		long ReceiveTechAlarmTTDThresholdWithoutAck(const char* _alarm_id, long clear_date, const char* status);
		long ReceiveTechAlarmJeyeWithoutAck(const char* _alarm_id, long clear_date, const char * status);

		// Fault Handling
		void UMH_Send_TTDThreshold_Success(itransport::String_Array_var _val);
		void UpdateTTDThresholdBufferFromUMH(CString alarm_id,  CString sState);

		CCM_Tech_Alarm_EMAS StoreToBuffer(itransport::Tech_Alarm_EMAS _alarm);
		CCM_Tech_Alarm_EA StoreToBuffer(itransport::Tech_Alarm_EA _alarm);
		CCM_Tech_Alarm_Itpt StoreToBuffer(itransport::Tech_Alarm_Itpt _alarm);
		CCM_Tech_Alarm_GLIDE StoreToBuffer(itransport::Tech_Alarm_GLIDE _alarm);
		CCM_Tech_Alarm_TTDThreshold StoreToBuffer(itransport::Tech_Alarm_TTDThreshold _alarm);
		CCM_Tech_Alarm_JEYE StoreToBuffer(itransport::Tech_Alarm_JEYE _alarm);


		void StoreToHisBuffer(itransport::Tech_Alarm_EMAS _alarm);
		void StoreToHisBuffer(itransport::Tech_Alarm_EA _alarm);
		void StoreToHisBuffer(itransport::Tech_Alarm_GLIDE _alarm);
		void StoreToHisBuffer(itransport::Tech_Alarm_TTDThreshold _alarm);
		void StoreToHisBuffer(itransport::Tech_Alarm_JEYE _alarm);


		//	template <class T> void StoreToHisBuffer(T &_alarm);

		CArray <CCM_Tech_Alarm_EMAS, CCM_Tech_Alarm_EMAS> sTechAlarmEmasBuffer;
		CArray <CCM_Tech_Alarm_EA, CCM_Tech_Alarm_EA> sTechAlarmEaBuffer;
		CArray <CCM_Tech_Alarm_Itpt, CCM_Tech_Alarm_Itpt> sTechAlarmItptBuffer;
		CArray<CCM_Tech_Alarm_GLIDE, CCM_Tech_Alarm_GLIDE> sTechAlarmGlideBuffer;
		CArray <CCM_Tech_Alarm_TTDThreshold,CCM_Tech_Alarm_TTDThreshold> sTechAlarmTTDThresholdBuffer;
		CArray<CCM_Tech_Alarm_JEYE, CCM_Tech_Alarm_JEYE> sTechAlarmJeyeBuffer;	


		CArray<CCM_Tech_Alarm_EMAS, CCM_Tech_Alarm_EMAS> sHisTechAlarmEmasBuffer;
		CArray<CCM_Tech_Alarm_EA, CCM_Tech_Alarm_EA> sHisTechAlarmEaBuffer;
		CArray<CCM_Tech_Alarm_Itpt, CCM_Tech_Alarm_Itpt> sHisTechAlarmItptBuffer;
		CArray<CCM_Tech_Alarm_GLIDE, CCM_Tech_Alarm_GLIDE> sHisTechAlarmGlideBuffer;
		CArray <CCM_Tech_Alarm_TTDThreshold,CCM_Tech_Alarm_TTDThreshold> sHisTechAlarmTTDThresholdBuffer;
		CArray<CCM_Tech_Alarm_JEYE, CCM_Tech_Alarm_JEYE> sHisTechAlarmJeyeBuffer;


		void UMH_Send_ST_Success(itransport::String_Array_var _val);
		long NewTechnicalAlarm(itransport::Tech_Alarm_ST _alarm);
		long CloseAlarm(itransport::Tech_Alarm_ST _alarm);
		long ReceiveTechAlarmSTAck(const char* _alarm_id, long ack_date, const char* status);
		long ReplaceSTTechnicalAlarm(itransport::Tech_Alarm_ST _alarm);
		long ReceiveTechAlarmSTWithoutAck(const char* _alarm_id, long clear_date, const char * status);
		CCM_Tech_Alarm_ST StoreToBuffer(itransport::Tech_Alarm_ST _alarm);
		void StoreToHisBuffer(itransport::Tech_Alarm_ST _alarm);
		CArray<CCM_Tech_Alarm_ST, CCM_Tech_Alarm_ST> sTechAlarmSTBuffer;
		CArray<CCM_Tech_Alarm_ST, CCM_Tech_Alarm_ST> sHisTechAlarmSTBuffer;
		void RefreshGISEqt_ST(itransport::Tech_Alarm_ST _alarm); 

		/* ver ERS */
		long NewTechnicalAlarm(itransport::Tech_Alarm_ERS _alarm);
		long CloseAlarm(itransport::Tech_Alarm_ERS _alarm);
		long ReceiveTechAlarmERSAck(const char* _alarm_id, long ack_date, const char* status);
		long ReplaceERSTechnicalAlarm(itransport::Tech_Alarm_ERS _alarm);
		long ReceiveTechAlarmERSWithoutAck(const char* _alarm_id, long clear_date, const char * status);
		CCM_Tech_Alarm_ERS StoreToBuffer(itransport::Tech_Alarm_ERS _alarm);
		void StoreToHisBuffer(itransport::Tech_Alarm_ERS _alarm);
		CArray<CCM_Tech_Alarm_ERS, CCM_Tech_Alarm_ERS> sTechAlarmERSBuffer;
		CArray<CCM_Tech_Alarm_ERS, CCM_Tech_Alarm_ERS> sHisTechAlarmERSBuffer;
		void RefreshGISEqt_ERS(itransport::Tech_Alarm_ERS _alarm); 

		void ReloadNoRTAttrBuffer(); /* ver 6.37 - No RT Monitoirng*/

	private:
		int FindAlarmInBuffer(CCM_Tech_Alarm_EMAS _alarm);
		int FindAlarmInBuffer(CCM_Tech_Alarm_EA _alarm);
		int FindAlarmInBuffer(CCM_Tech_Alarm_Itpt _alarm);
		int FindAlarmInBuffer(CCM_Tech_Alarm_GLIDE _alarm);
		int FindAlarmInBuffer(CCM_Tech_Alarm_TTDThreshold _alarm); 
		int FindAlarmInBuffer(CCM_Tech_Alarm_JEYE _alarm);

		int FindAlarmInBuffer(CCM_Tech_Alarm_ST _alarm);
		void UpdateSTBufferFromUMH(CString alarm_id,  CString sState);
		CCM_Tech_Alarm_ST  ConvertSTTechAlarm(itransport::Tech_Alarm_ST _alarm);

		///////////ver ERS ////////////////////////
		int FindAlarmInBuffer(CCM_Tech_Alarm_ERS _alarm);
		CCM_Tech_Alarm_ERS  ConvertERSTechAlarm(itransport::Tech_Alarm_ERS _alarm);
		///////////////////////////////////////////


		CIWApp *pApp;
		CMainFrame *pFrame;
		CCorbaIwClient *pCorbaClient;
		CIWErrorLog log;
		void UMHCallinClose(CString alarm_id);

		void UpdateTechAlarmListFromUMH(CString alarm_id, CString sState);
		void UpdateEMASBufferFromUMH(CString alarm_id,  CString sState);
		void UpdateEABufferFromUMH(CString alarm_id,  CString sState);
		void UpdateGLIDEBufferFromUMH(CString alarm_id, CString sState);
		void UpdateJEYEBufferFromUMH(CString alarm_id,  CString sState);


		CCM_Tech_Alarm_TTDThreshold UpdateTTDBuffer(itransport::Tech_Alarm_TTDThreshold _alarm, ALARM_ACTION action);

		CCM_Tech_Alarm_GLIDE ConvertGlideTechAlarm(itransport::Tech_Alarm_GLIDE _alarm);
		CCM_Tech_Alarm_EMAS  ConvertEMASTechAlarm(itransport::Tech_Alarm_EMAS _alarm);
		CCM_Tech_Alarm_EA  ConvertEATechAlarm(itransport::Tech_Alarm_EA _alarm);
		CCM_Tech_Alarm_Itpt  ConvertItptTechAlarm(itransport::Tech_Alarm_Itpt _alarm);

		CCM_Tech_Alarm_TTDThreshold ConvertTTDThresholdTechAlarm(itransport::Tech_Alarm_TTDThreshold _alarm);
		CCM_Tech_Alarm_JEYE  ConvertJEYETechAlarm(itransport::Tech_Alarm_JEYE _alarm);


		//	CMainFrame *pFrame;
};

#endif // !defined(AFX_TECHNICALALARMHANDLING_H__216B5F39_1396_4752_AB0E_1DC14FC1F152__INCLUDED_)
