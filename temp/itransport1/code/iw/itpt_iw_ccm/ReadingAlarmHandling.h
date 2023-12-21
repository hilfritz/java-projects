// ReadingAlarmHandling.h: interface for the CReadingAlarmHandling class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_READINGALARMHANDLING_H__A0F3CD2B_39F2_4094_9790_2A8A68659543__INCLUDED_)
#define AFX_READINGALARMHANDLING_H__A0F3CD2B_39F2_4094_9790_2A8A68659543__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class CReadingAlarmHandling  
{
public:
	CReadingAlarmHandling();
	virtual ~CReadingAlarmHandling();

	long DeleteClosedReadingAlarms();

	long NewTechnicalAlarm(itransport::Reading_Alarm_Fire _alarm);
	long NewTechnicalAlarm(itransport::Reading_Alarm_PMCS _alarm);

	long CloseAlarm(itransport::Reading_Alarm_Fire _alarm);
	long CloseAlarm(itransport::Reading_Alarm_PMCS _alarm);

	long ReceiveReadingAlarmFireAck(const char* _alarm_id, long ack_date,const char * status);
	long ReceiveReadingAlarmPMCSAck(const char* _alarm_id, long ack_date,const char * status);

	long ReplaceReadingAlarmFire(itransport::Reading_Alarm_Fire _alarm);
	long ReplaceReadingAlarmPMCS(itransport::Reading_Alarm_PMCS _alarm);

	long ReceiveReadingAlarmPMCSWithoutAck(const char* _alarm_id, long clear_date,const char * status);
	long ReceiveReadingAlarmFireWithoutAck(const char* _alarm_id, long clear_date,const char * status);

	void StoreToBuffer(itransport::Reading_Alarm_Fire _alarm);
	void StoreToBuffer(itransport::Reading_Alarm_PMCS _alarm);


	void StoreToHisBuffer(itransport::Reading_Alarm_PMCS _alarm);
	void StoreToHisBuffer(itransport::Reading_Alarm_Fire _alarm);


	long SendAckReadingAlarm(const char *alarmID);
	long ClearReadingAlarm(const char *alarmID);

	long GetCurrentReadingAlarm();
	long GetHistReadingAlarm(long StartTime, long EndTime);

	void RefreshGISEqt(CString sEqtID);
	void RefreshGISEqt_ST(CString sEqtID);

	CArray <Reading_Alarm_Fire, Reading_Alarm_Fire> sReadingAlarmFireBuffer;
	CArray <Reading_Alarm_PMCS, Reading_Alarm_PMCS> sReadingAlarmPMCSBuffer;

	CArray <Reading_Alarm_Fire, Reading_Alarm_Fire> sHisReadingAlarmFireBuffer;
	CArray <Reading_Alarm_PMCS, Reading_Alarm_PMCS> sHisReadingAlarmPMCSBuffer;

	void UMH_Send_ReadingAlarmPMCS_Success(itransport::String_Array_var _val);
    void UpdatePMCSBufferFromUMH(CString alarm_id, CString sState);
    void UpdateReadingAlarmListFromUMH(CString alarm_id, CString sState);
     
	void UMH_Send_ReadingAlarmFire_Success(itransport::String_Array_var _val);
    void UpdateFireBufferFromUMH(CString alarm_id, CString sState);

    ///////ST Function /////
	CArray <Reading_Alarm_ST, Reading_Alarm_ST> sReadingAlarmSTBuffer;
	CArray <Reading_Alarm_ST, Reading_Alarm_ST> sHisReadingAlarmSTBuffer;
	long NewTechnicalAlarm(itransport::Reading_Alarm_ST _alarm);
	long CloseAlarm(itransport::Reading_Alarm_ST _alarm);	
	long ReceiveReadingAlarmSTAck(const char* _alarm_id, long ack_date,const char * status);	
	long ReplaceReadingAlarmST(itransport::Reading_Alarm_ST _alarm);
	long ReceiveReadingAlarmSTWithoutAck(const char* _alarm_id, long clear_date,const char * status);
	void StoreToBuffer(itransport::Reading_Alarm_ST _alarm);
	void StoreToHisBuffer(itransport::Reading_Alarm_ST _alarm);
	void UMH_Send_ReadingAlarmST_Success(itransport::String_Array_var _val);
    void UpdateSTBufferFromUMH(CString alarm_id, CString sState);     
    bool isFCTTunnelFireAlarm(CString sEquipmentId, CString sAlarmCode);
	bool isFCTESSFireAlarm(CString sEquipmentId, CString sAlarmCode);
	bool isWVTTunnelFireAlarm(CString sEquipmentId, CString sAlarmCode);			//WangDa added for WVT version
	bool isWVTESSFireAlarm(CString sEquipmentId, CString sAlarmCode);				//WangDa added for WVT version
	bool isSGTTunnelFireAlarm(CString sEquipmentId, CString sAlarmCode);			//Zhenbiao added for SGT version
	bool isSGTESSFireAlarm(CString sEquipmentId, CString sAlarmCode);				//Zhenbiao added for SGT version
	bool isFloodAlarm(CString sEquipmentId, CString sAlarmCode);
	bool isFloodAlarm(CString sAlarmId);
	//////////////////////////////////////////////////////////	
	bool SearchOpenFireAlarmBuffer(); //ver 6.31 - fire alarm

     
private:
	 CCorbaIwClient *pCorbaClient;
	 CMainFrame *pFrame;
	 CIWApp *pApp;
	 CIWErrorLog log;



};

#endif // !defined(AFX_READINGALARMHANDLING_H__A0F3CD2B_39F2_4094_9790_2A8A68659543__INCLUDED_)
