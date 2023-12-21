// MiscHandling.h: interface for the MiscHandling class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_MISCHANDLING_H__744A3740_729B_467E_BE16_C40845B5AB41__INCLUDED_)
#define AFX_MISCHANDLING_H__744A3740_729B_467E_BE16_C40845B5AB41__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "stdafx.h"

struct EmasSystemProblemStruct
{
    CString equipment_id;
    short STATUS;
    CString error_msg;
    short bad_sys_cnt;
    short NODE_CONN;
};

struct SystemProblemStruct 
{
	CString SYS_ID;
	short STATUS;
	CString error_msg;
	short bad_sys_cnt;
};


struct ZoneIwUserInfoStruct 
{
	::itransport::OctetList Zone;
       CString IW_ID;
       CString USER_ID;
};

class CIWApp;

class MiscHandling  
{
public:
	MiscHandling();
	virtual ~MiscHandling();

public:   // function
	long RefreshMapSpeed();
	long EquipmentTagged(short Tagged);
	long EMAS_System_Problem(itransport::EmasSystemProblemStruct sysProblem);
	long System_Problem(itransport::SystemProblemStruct);
	long UpdateEqtInfoGIS(const char *eqt_id,const CString nChannel);
	long PTZ_LOCK(const char *eqt_id, short lock_flag);
	long LoadUserList();
	long ForceLogout(CString super_id, CString user_id);
	long UpdateELS_ID(long ir_id, long els_id1, long els_id2);
	long FireProcessEnd(itransport::FireProcessStruct fire_process);
	long FireProcessStart(itransport::FireProcessStruct fire_process);

	long SwitchIFM(bool bOn);
	void UpdateSystemStatusOnStatusBar();

	long UpdateSiteLOCK(itransport::LockChangeStruct siteLock);
    long LoadEMASTunnelVMSEqtList();
	bool isEMASTunnelVMSEqt(CString EqtID);


   	void RefreshGISEqt_KPE(CString sEqtID);
	void RefreshGISEqt_FCT(CString sEqtID);
	void RefreshGISEqt_ERS(CString sEqtID); /* ver ERS */
	static long GetEndPointEACId(const char * road_name, float km_mark, short direction);
	long MiscHandling::RestartVisinotify(CString user_id);		//WangDa added for Restart Visinotify in IW

public:  // variable
	void RefreshGIS();
	void ShutdownOIM(const char * user_id);
	void Switch_IW_Gis_Dem(short rOnOff);
	void Switch_IW_Gis(short rOnOff,bool bFromEventChannel);
	CArray<ZoneIwUserInfoStruct, ZoneIwUserInfoStruct> ZoneIwUserInfoBuffer; // Use to store the IW User Info
    

private: // member variable
	int cur_glide;
	int cur_glide_i;
	int cur_emas;
	int cur_emas_i;
	int cur_ea, cur_ea_i;

	int cur_umh;
	int cur_umh_i;

    int cur_kpe;
	int cur_kpe_i;

	CWinThread *m_chkDEMThread;
    CArray<CString, CString> EMASTunnelVMSEqtList;

private: // function
	CIWErrorLog log;
	CIWApp *pApp;
	CMainFrame *pFrame;
	static UINT WaitToGetDEMStatus(LPVOID pParam);
	void DisplayDEMInfo();
	

};

#endif // !defined(AFX_MISCHANDLING_H__744A3740_729B_467E_BE16_C40845B5AB41__INCLUDED_)
