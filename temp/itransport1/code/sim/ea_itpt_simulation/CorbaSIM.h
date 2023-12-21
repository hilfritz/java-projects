#if !defined(AFX_CORBASIM_H__A0D294D1_7DEA_4245_B002_6E99241EA3B3__INCLUDED_)
#define AFX_CORBASIM_H__A0D294D1_7DEA_4245_B002_6E99241EA3B3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "CorbaClientIFM.h"
#include "CorbaServerIFM.h"
#include "CorbaServerDEM.h"
#include "CorbaClientSIM.h"
#include <afxtempl.h>

/**
 * <p>Title: CorbaSIM/p>
 * <p>Description: Control class for all Corba operations</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CCorbaSIM  
{
public:
	CCorbaSIM();
	virtual ~CCorbaSIM();
	//Variables
	bool bFailure;
	//IFM to SIM Functions
	static BOOL addSIMRequestToSDE(CORBA::Long _req_id, 
												const char* _req_type,
												CORBA::LongLong _start_time,
												CORBA::Long _duration,
												CORBA::Long _range_length,
												const char* _linkid_list,
												const char* _irlength_list,
												const char* _disttoupnode_list,
												const char* _zoneid_list,
												const itransport::structSIMIR& _inc,
												const itransport::IPCmdList& _ifm_ip);
	static BOOL addSIMMRequestToSDE(CORBA::Long _req_id, 
												const char* _req_type,
												CORBA::LongLong _start_time,
												CORBA::Long _duration,
												CORBA::Long _range_length,
												const char* _linkid_list_MutipleIR,
												const char* _irlength_list_MutipleIR,
												const char* _disttoupnode_list_MutipleIR,
												const char* _zoneid_list,
												const itransport::sim::SIMIRList& _inc_list,
												const itransport::sim::SIMIRIPList& _ifm_ip_list);
	//SIM to IFM
	void sendAEIResultsToIFM(int reqID,
													CTime simEndTime,
													float aveSpeed,
													int aveDelay,
													int aveDensity,
													CArray<CString,CString> *rdList,
													CArray<float,float> *queueLengthList);
	void sendSIPResultsToIFM(int reqID,
													CTime simEndTime,
													float aveSpeed,
													int aveDelay,
													int aveDensity,
													int timeToRestoreLOS,
													CArray<CString,CString> *rdList);
	//DEM to IFM
	static BOOL addSIMIRToSimOpeEngine(const itransport::structSIMIR& _inc);
	static BOOL addSIMIPToSimOpeEngine(CORBA::Long _ir_id, 
													CORBA::Long _ip_id,
													CORBA::LongLong _activated_date,
													const itransport::IPCmdList& _ap_list);
	static BOOL handleIRFinishSimOpeEngine(CORBA::Long _ir_id);

	static UINT retryCorbaThread(LPVOID lParam);
	bool retryCorba();
	CCorbaClientIFM* getCorbaClientIFM();
	CCorbaServerIFM* getCorbaServerIFM();
	CCorbaServerDEM* getCorbaServerDEM();

	void launchClientForIFM();
	bool launchServerForIFM();
	bool launchServerForDEM();
	bool stopServerForDEM();
	bool stopServerForIFM();
	static bool launchClientForSIM(); //Have to be static bcos within thread
	static CString handleException(const CORBA::Exception& e);
private:
	CCorbaServerIFM	corbaServerIFM;
	CCorbaClientIFM	corbaClientIFM;
	CCorbaServerDEM	corbaServerDEM;
	static CCorbaClientSIM	corbaClientSIM;
	CWinThread *m_pCorbaClientThread;
	static UINT thread_MonitorNS(LPVOID pParameter);
	static bool startNSMonitorThread();
	static bool isNSThreadTerminated;

};

#endif // !defined(AFX_CORBASIM_H__A0D294D1_7DEA_4245_B002_6E99241EA3B3__INCLUDED_)
