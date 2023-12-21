// CorbaIW.h: interface for the CCorbaIW class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_CORBAIW_H__3AEBCC5C_8BC9_4DBD_AD61_0903B0A93D1F__INCLUDED_)
#define AFX_CORBAIW_H__3AEBCC5C_8BC9_4DBD_AD61_0903B0A93D1F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "CorbaIwClient.h"
#include "CorbaIwServer.h"
#include "PushView.h"
#include "PushView_PMCS.h"
#include "PushViewBase.h"
#include "PushView_RT.h"
#include "FunctionControl.h"
#include "CosEventComm_s.hh"

#include "PullView.h"
#include "PullView_PMCS.h"
#include "PullView_RT.h"
//class CCorbaIwClient;
//class CCorbaIwServer;
//class PushView;
class CCorbaIW  
{
public:
//	void LaunchEventChannel();
	CCorbaIW();
	virtual ~CCorbaIW();
	// Implementation
	
private:
	bool bFailure;
	void LoginIW();

	bool bIsEventChannelLive;
	bool bIsRTEventChannelLive;
	bool bIsPMCSEventChannelLive;
	CCorbaIwServer	corbaIwServer;
	CCorbaIwClient	corbaIwClient;


	CWinThread      *m_pCorbaClientThread;
	CWinThread      *m_pCorbaChannelThread;
	CString			sUserProfile;
	CString			sProfileDesc;
	CString			sUserID;
	CString			sIWID;
	CFunctionControl func_ctl; // get user desc, profile id,

	int				nZoneNo;
	short			training_flag;
	CMutex			m_mutex;

    PullView *pull;
	PullView_PMCS *pull_pmcs;
	PullView_RT *pull_rt;
	PushView    	*m_PushChannel;
	PushView_PMCS   *m_PushPMCS;
	PushView_RT     *m_PushRT;
	PushViewBase	*m_pushViewBase;		//WangDa added for WVT version

public:
	PullView_RT * GetPullRT();
	PullView_PMCS * GetPullPMCS();
	PullView* GetPull();
	
	PushView* GetPush();
	PushView_RT* GetPushRT();
	PushView_PMCS * GetPushPMCS();
	void ShutDown();						//WangDa added for WVT version


	//static UINT StartIWCorbaChannelThread(LPVOID lParam);
	//void StartAllChannels();
	const bool GetIWCorbaStatus();
	const bool GetEventChannelStatus();
	const bool GetRTEventChannelStatus();
	const bool GetPMCSEventChannelStatus();
	CCorbaIwServer* GetIwCorbaServer();
	CCorbaIwClient* GetIwCorbaClient();
	void LaunchRTEventChannel(CString Model);
	void LaunchPMCSEventChannel(CString Model);
	void LaunchEventChannel(CString Model);

	void ReInitPushEventChannel();
	void ReInitPMCSEventChannel();
	void ReInitEventChannel();
	void ReInitRTEventChannel();

	
	//PushView* GetIwEventChannel();
	//PushView_RT* GetIwEventChannel_RT();
	//PushView_PMCS * GetIwEventChannel_PMCS();
	
	void SetEventChannelStatus(bool bIsAlive);
	void SetRTEventChannelStatus(bool bIsAlive);
	void SetPMCSEventChannelStatus(bool bIsAlive);

	void CorbaFailure();
	void SetCorbaFailureToRestart();
	static UINT StartIWCorbaThread(LPVOID lParam);
	bool StartIWCorba();
	static CString handle_exception(const CORBA::Exception& e);
	void ReInit();




protected:
	void LaunchClient();
	bool LaunchServer();

private:
	CIWErrorLog log;
	CIWApp* pApp;
};

#endif // !defined(AFX_CORBAIW_H__3AEBCC5C_8BC9_4DBD_AD61_0903B0A93D1F__INCLUDED_)
