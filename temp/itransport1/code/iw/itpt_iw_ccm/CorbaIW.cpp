// CorbaIW.cpp: implementation of the CCorbaIW class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "CorbaIW.h"
#include "MainFrm.h"
#include "IWErrorLog.h"
#include "TrafficAlertHandling.h"
#include "MiscHandling.h"
#include "TechnicalAlarmHandling.h"
#include <typeinfo>

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
CString CCorbaIW::handle_exception(const CORBA::Exception& e);

CCorbaIW::CCorbaIW():m_mutex(FALSE, NULL)
{
	pull = NULL;
	pull_pmcs = NULL;
	pull_rt = NULL;

	m_PushRT = NULL;
	m_PushPMCS = NULL;
	m_PushChannel = NULL;

	bIsEventChannelLive = true;
	bIsRTEventChannelLive = true;
	bIsPMCSEventChannelLive = true;

	bFailure = true;
	m_pCorbaClientThread = NULL;
	m_pCorbaChannelThread = NULL;

	pApp = (CIWApp*) AfxGetApp();
	StartIWCorba();
}

CCorbaIW::~CCorbaIW()
{
	try {
		// terminate the corba monitoring thread
		if (m_pCorbaClientThread != NULL){
		if(WaitForSingleObject(m_pCorbaClientThread->m_hThread, 5000) != WAIT_OBJECT_0)
			TerminateThread(m_pCorbaClientThread->m_hThread, 0);

			m_pCorbaClientThread = NULL;
		}

		// terminate the corba event channel thread
		if (m_pCorbaChannelThread != NULL){
		if(WaitForSingleObject(m_pCorbaChannelThread->m_hThread, 5000) != WAIT_OBJECT_0)
			TerminateThread(m_pCorbaChannelThread->m_hThread, 0);

			m_pCorbaChannelThread = NULL;
		}

		if (m_PushRT != NULL)
			delete m_PushRT;

		if (m_PushPMCS != NULL)
			delete m_PushPMCS;

		if (m_PushChannel != NULL)
			delete m_PushChannel;

		if (pull != NULL){
			pull->stopService();
			//		Sleep(300);
			delete pull;
		}

		if (pull_pmcs != NULL){
			pull_pmcs->stopService();
			//		Sleep(300);
			delete pull_pmcs;
		}

		if (pull_rt != NULL){
			pull_rt->stopService();
			//		Sleep(300);
			delete pull_rt;
		}
	}
	catch(...){
		//just in case some errors
	}
}

// launch iw corba server
bool CCorbaIW::LaunchServer()
{
	log.InsertLog("Corba", "CCorbaIW::LaunchServer", "start.");
	BOOL bServerReady (FALSE);
	int nServer(0);
	CString sTemp;
	sTemp = _T("");

	while(!bServerReady)
	{
		corbaIwServer.Stop();

		bServerReady = corbaIwServer.Start();
		if (!bServerReady)
		{
			nServer++;
			sTemp.Format("Retried %d times", nServer);
			log.InsertExceptionError(_T("Start Corba Server Failed"), sTemp);
			Sleep(10000);
		}

		else
		{
			corbaIwClient.NotifyOIE(pApp->wKStnId, _T("iw corba server is ok"));
			log.InsertLog(_T("iw corba"), _T("Start Corba Server Success"), _T(""));
		}
	}

	log.InsertLog("Corba", "CCorbaIW::LaunchServer", "end.");
	return true;
}

// launch iw corba client
void CCorbaIW::LaunchClient()
{
	log.InsertLog("Corba", "CCorbaIW::LaunchClient", "start.");
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	BOOL bClientReady (FALSE);

	CString sTemp;
	sTemp = _T("");

	int nClient(0);

	long nStartTime = CTime::GetCurrentTime().GetTime();

	while(!bClientReady)
	{
		corbaIwClient.Shutdown();

		bClientReady = corbaIwClient.Start();

		sIWID.MakeLower();
		try{
			if (bClientReady == TRUE) // sucessfully started
			//	bClientReady = corbaIwClient.Ping_OIE(pApp->wKStnId);
			{
				itransport::System_Status_var _val = new itransport::System_Status;
				bClientReady = corbaIwClient.GetSystemStatus(pApp->wKStnId, _val.out());
			}
		}

		catch(...){
			log.InsertExceptionError(_T(""), "Failed in Ping OIE.");
		}

		if (bClientReady == FALSE)
		{
			sTemp.Format("Retried %d times", nClient);
			log.InsertExceptionError(_T("Start Corba Client Failed"), sTemp);
			// Retry after two mins, configurable by property file.
			//					if (nClient == (pApp->nCorbaRetryTimeInterval)*12 )
			long nCurTime = CTime::GetCurrentTime().GetTime();

			if  (
				( (nCurTime - nStartTime) > pApp->nCorbaRetryTimeInterval*60)
				&&
				( (nCurTime - nStartTime) < pApp->nCorbaRetryTimeInterval*60+10)
				)

			{
				if (pFrame != NULL)
				{
					// trigger once
					pFrame->PostMessage(WM_MODE_SWITCHING, 3,0);
				}
			}

			Sleep(5000); /* Retry after 5 s*/
			nClient++;
		}

		else
		{
			corbaIwClient.NotifyOIE(pApp->wKStnId, _T("iw corba client is ok"));
			log.InsertLog(_T("iw corba"),_T("Start Corba Client Success"), _T(""));
		}
	}

	log.InsertLog("Corba", "CCorbaIW::LaunchClient", "end.");
}

CString CCorbaIW::handle_exception(const CORBA::Exception& e)
{
	CIWApp* pApp = (CIWApp*) AfxGetApp();
	const CORBA::SystemException *se;

	if (se = CORBA::BAD_CONTEXT::_downcast(&e))
	{
		return _T("BAD_CONTEXT");
	}

	else if (se = CORBA::BAD_INV_ORDER::_downcast(&e))
	{
		return _T("BAD_INV_ORDER");
	}

	else if (se = CORBA::BAD_OPERATION::_downcast(&e))
	{
		return _T("BAD_INV_ORDER");
	}

	else if (se = CORBA::BAD_PARAM::_downcast(&e))
	{
		return _T("BAD_PARAM");
	}

	else if (se = CORBA::BAD_TYPECODE::_downcast(&e))
	{
		return _T("BAD_TYPECODE");
	}

	else if (se = CORBA::COMM_FAILURE::_downcast(&e)) /* Special handle */
	{
		if (pApp->pCorbaIW != NULL)
			pApp->pCorbaIW->CorbaFailure();
		return _T("COMM_FAILURE");
	}

	else if (se = CORBA::DATA_CONVERSION::_downcast(&e))
	{
		return _T("DATA_CONVERSION");
	}

	else if (se = CORBA::FREE_MEM::_downcast(&e))
	{
		return _T("FREE_MEM");
	}

	else if (se = CORBA::IMP_LIMIT::_downcast(&e))
	{
		return _T("IMP_LIMIT");
	}

	else if (se = CORBA::INITIALIZE::_downcast(&e))
	{
		return _T("INITIALIZE");
	}

	else if (se = CORBA::INTERNAL::_downcast(&e))
	{
		return _T("INTERNAL");
	}

	else if (se = CORBA::INTF_REPOS::_downcast(&e))
	{
		return _T("INTF_REPOS");
	}

	else if (se = CORBA::INVALID_TRANSACTION::_downcast(&e))
	{
		return _T("INVALID_TRANSACTION");
	}

	else if (se = CORBA::INV_FLAG::_downcast(&e))
	{
		return _T("INV_FLAG");
	}

	else if (se = CORBA::INV_IDENT::_downcast(&e))
	{
		return _T("INV_IDENT");
	}

	else if (se = CORBA::INV_OBJREF::_downcast(&e))
	{
		return _T("INV_OBJREF");
	}

	else if (se = CORBA::INV_POLICY::_downcast(&e))
	{
		return _T("INV_POLICY");
	}

	else if (se = CORBA::MARSHAL::_downcast(&e))
	{
		return _T("MARSHAL");
	}

	else if (se = CORBA::NO_IMPLEMENT::_downcast(&e))
	{
		return _T("NO_IMPLEMENT");
	}

	else if (se = CORBA::NO_MEMORY::_downcast(&e))
	{
		return _T("NO_MEMORY");
	}

	else if (se = CORBA::NO_PERMISSION::_downcast(&e))
	{
		return _T("NO_PERMISSION");
	}

	else if (se = CORBA::NO_RESOURCES::_downcast(&e))
	{
		return _T("NO_RESOURCES");
	}

	else if (se = CORBA::NO_RESPONSE::_downcast(&e))
	{
		return _T("NO_RESPONSE");
	}

	else if (se = CORBA::OBJECT_NOT_EXIST::_downcast(&e)) /* Special handle */
	{
		if (pApp->pCorbaIW != NULL)
			pApp->pCorbaIW->CorbaFailure();

		return _T("OBJECT_NOT_EXIST");
	}

	else if (se = CORBA::OBJ_ADAPTER::_downcast(&e))
	{
		return _T("OBJ_ADAPTER");
	}

	else if (se = CORBA::PERSIST_STORE::_downcast(&e))
	{
		return _T("PERSIST_STORE");
	}

	else if (se = CORBA::TRANSACTION_REQUIRED::_downcast(&e))
	{
		return _T("TRANSACTION_REQUIRED");
	}

	else if (se = CORBA::TRANSACTION_ROLLEDBACK::_downcast(&e))
	{
		return _T("TRANSACTION_ROLLEDBACK");
	}

	else if (se = CORBA::TRANSIENT::_downcast(&e))
	{
		if (pApp->pCorbaIW != NULL)
			pApp->pCorbaIW->CorbaFailure();
		return _T("TRANSIENT");
	}

	else if (se = CORBA::UNKNOWN::_downcast(&e))
	{
		return _T("UNKNOWN");
	}

	else
	{
		return _T("NON_SYSTEM_EXCEPTION");
	}
}

bool CCorbaIW::StartIWCorba()
{
	if ( (m_pCorbaClientThread == NULL) &&
		!(m_pCorbaClientThread = AfxBeginThread(StartIWCorbaThread, this))
		)

	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = "Failed in starting corba client!";
		ErrorDlg.DoModal();
		return false;
	}

	return true;
}

UINT CCorbaIW::StartIWCorbaThread(LPVOID lParam)
{
	CCorbaIW *pCorba = (CCorbaIW *) lParam;
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CIWErrorLog log;

	CString sTemp,EventTransferModel;
	sTemp = _T("");

	EventTransferModel=pApp->m_Event_Transfer_Model;

	TRACE("Start IW Corba Thread\n");
	while (1)
	{
		TRACE("In the While Loop\n");
		while(pCorba->GetIWCorbaStatus() == true)
		{
			log.InsertLog(_T("Corba"), _T("CCorbaIW::StartIWCorbaThread"), _T("establish corba connection."));
			//first launch the corba client
			TRACE("Before Launch CORBA Client\n");
			pCorba->LaunchClient();
			TRACE("After Launch CORBA Client\n");

			//second launch the corba server
			pCorba->LaunchServer();

			//third launch the corba event channel
			pCorba->LaunchEventChannel(EventTransferModel);

			//forth launch the pmcs corba event channel
			pCorba->LaunchPMCSEventChannel(EventTransferModel);

			//fifth launch the rt corba event channel
			pCorba->LaunchRTEventChannel(EventTransferModel);

			//notify oie that all the corba connection is ok
			pCorba->corbaIwClient.NotifyOIE(pApp->wKStnId, _T("all the corba services started successfully"));

			// Initialize Buffer and Pointer  01/01/2006
			pApp->LoadLabelData();
			pApp->GetMiddleClassPointer();
			pApp->pUMHandling->InitBuffer();

			CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
			pFrame->tmplLoader->LoadTemplates();
			// version 6.16
			pApp->pMiscHandling->LoadEMASTunnelVMSEqtList();
			///////////////////////////////////////

			//try to re-login
			if (pApp->bLogin) pCorba->LoginIW();

			pCorba->bFailure = false;
			log.InsertLog(_T("Corba"), _T("CCorbaIW::StartIWCorbaThread"),_T("set Corba status to OK."));
		}

		//Sleep(30000); // ITPT TODO: Check why?
		Sleep(3000);
	}

	return 1L;
}

void CCorbaIW::SetCorbaFailureToRestart()
{
	// Set the IW CORBA Status
	bFailure = true;
	log.InsertLog(_T("Corba"), _T("CCorbaIW::SetCorbaFailureToRestart"), _T("set Corba status to failed to trigger restarting Corba."));
	
	training_flag = pApp->training_flag;
	nZoneNo = pApp->nZoneNo;
	sIWID = pApp->wKStnId;
	sUserID = pApp->sUserID;
	sUserProfile = pApp->sUserProfile;
	sProfileDesc = pApp->sProfileDesc;
}

void CCorbaIW::CorbaFailure()
{
	CMainFrame *pFrame=(CMainFrame*)pApp->m_pMainWnd;
	if (pFrame == NULL)
	{
		return;
	}

	{
		// lock the code within the scope.
		// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
		CSingleLock sLock(&m_mutex);
		if (!sLock.Lock(5000))
		{
			log.InsertExceptionError("CCorbaIW::CorbaFailure ",_T("Lock Failed."));
		}

		// Set the IW CORBA Status
		bFailure = true;
		log.InsertExceptionError("CCorbaIW::CorbaFailure ",_T("set Corba status to failed."));
		
		training_flag = pApp->training_flag;
		nZoneNo = pApp->nZoneNo;
		sIWID = pApp->wKStnId;
		sUserID = pApp->sUserID;
		sUserProfile = pApp->sUserProfile;
		sProfileDesc = pApp->sProfileDesc;

		/*
		  Corba Failure to notify the statusbar to refresh to reflect
		  current Emas & Glide status  and Kpe 01/10/2005
		*/

		pFrame->bCurrentEmas_Status = false;
		pFrame->bCurrentGlide_Status = false;
		pFrame->bCurrentKpe_Status = false;
		pFrame->bCurrentJeye_Status = false;
		pFrame->bCurrentUMH_Status = false;

		pFrame->bCurrentST_Status = false;
		pFrame->bCurrentERS_Status = false; /* ver ERS */

		if (!sLock.Unlock())
		{
			log.InsertExceptionError("CCorbaIW::CorbaFailure ",_T("UnLock Failed."));
		}
	}

	try
	{
		if (pApp->pMiscHandling != NULL)
		{
			pApp->pMiscHandling->UpdateSystemStatusOnStatusBar();
		}

		pFrame->PostMessage(WM_CORBA_CONNECTION_STATUS,1, 0 );
	}
	catch(...)
	{
		log.InsertExceptionError("Corba Failure", " Update System Status on  Status Bar");
		return;
	}
}

// set event channel status
void CCorbaIW::SetEventChannelStatus(bool bIsAlive)
{
	bIsEventChannelLive = bIsAlive;
}

// set event channel status
void CCorbaIW::SetRTEventChannelStatus(bool bIsAlive)
{
	bIsRTEventChannelLive = bIsAlive;
}

// set event channel status
void CCorbaIW::SetPMCSEventChannelStatus(bool bIsAlive)
{
	bIsPMCSEventChannelLive = bIsAlive;
}

// get event channel status
const bool CCorbaIW::GetEventChannelStatus()
{
	return bIsEventChannelLive;
}

const bool CCorbaIW::GetRTEventChannelStatus()
{
	return bIsRTEventChannelLive;
}

const bool CCorbaIW::GetPMCSEventChannelStatus()
{
	return bIsPMCSEventChannelLive;
}

void CCorbaIW::LaunchEventChannel(CString Model)
{
	log.InsertLog("Corba", "CCorbaIW::LaunchEventChannel", "start.");
	/////////////////////////////Pull Model ////////////////////////
	if (Model.CompareNoCase("Pull")==0){
		try
		{
			if(pull == NULL)
				pull = new PullView();
			SetEventChannelStatus(true);
		}

		catch(...)
		{
			SetEventChannelStatus(false);
			log.InsertExceptionError(_T("PullView"), _T("Launch Event Channel exception"));
		}
	}

	////////////////////////////////Push Model///////////////////////////
	if (Model.CompareNoCase("Push")==0){
		try
		{
			if(m_PushChannel == NULL)
		 		m_PushChannel = new PushView();

			m_PushChannel->startService(false);
			SetEventChannelStatus(true);
		}

		catch(...)
		{
			SetEventChannelStatus(false);
			log.InsertExceptionError(_T("PushView"), _T("Launch Event Channel exception"));
		}
	}

	log.InsertLog("Corba", "CCorbaIW::LaunchEventChannel", "end.");
}

void CCorbaIW::LaunchPMCSEventChannel(CString Model)
{
	log.InsertLog("Corba", "CCorbaIW::LaunchPMCSEventChannel", "start.");
	/////////////////Pull Model ///////////////////////////
	if (Model.CompareNoCase("Pull")==0){
		try
		{
			if (pull_pmcs == NULL)
				pull_pmcs = new PullView_PMCS();
			SetPMCSEventChannelStatus(true);
		}
		catch(...)
		{
			SetPMCSEventChannelStatus(false);
			log.InsertExceptionError(_T("PullView_PMCS"), _T("Launch PMCS Event Channel exception"));
		}
	}

	/////////////////Push Model ///////////////////////////
	if (Model.CompareNoCase("Push")==0){
		try
		{
			if (m_PushPMCS == NULL)
				m_PushPMCS = new PushView_PMCS();

			m_PushPMCS->startService(false);
			SetPMCSEventChannelStatus(true);
		}
		catch(...)
		{
			SetPMCSEventChannelStatus(false);
			log.InsertExceptionError(_T("PushView_PMCS"), _T("Launch PMCS Event Channel exception"));
		}
	}

	log.InsertLog("Corba", "CCorbaIW::LaunchPMCSEventChannel", "end.");
}

void CCorbaIW::ShutDown()				//WangDa added for WVT version
{
	try
	{
		if (m_pushViewBase == NULL)
			m_pushViewBase = new PushViewBase();

		m_pushViewBase->Shutdown();
		log.InsertLog(_T("PushViewBase"),_T("ShutDown"),_T("Successful"));
	}

	catch (...)
	{
		log.InsertLog(_T("PushViewBase"),_T("ShutDown"),_T("Shutdown Exception"));
	}
}

void CCorbaIW::LaunchRTEventChannel(CString Model)
{
	log.InsertLog("Corba", "CCorbaIW::LaunchRTEventChannel", "start.");
	/////////////////Pull Model ///////////////////////////
	if (Model.CompareNoCase("Pull")==0){
		try
		{
			if (pull_rt == NULL)
				pull_rt = new PullView_RT();

			SetRTEventChannelStatus(true);
		}

		catch(...)
		{
			SetRTEventChannelStatus(false);
			log.InsertExceptionError(_T("PullView_RT"), _T("Launch RT Event Channel exception"));
		}
	}

	/////////////////Push Model ///////////////////////////
	if (Model.CompareNoCase("Push")==0){
		try
		{
			if (m_PushRT == NULL)
				m_PushRT = new PushView_RT();

			m_PushRT->startService(false);
			SetRTEventChannelStatus(true);
		}

		catch(...)
		{
			SetRTEventChannelStatus(false);
			log.InsertExceptionError(_T("PushView_RT"), _T("Launch RT Event Channel exception"));
		}
	}

	log.InsertLog("Corba", "CCorbaIW::LaunchRTEventChannel", "end.");
}



void CCorbaIW::LoginIW()
{
	log.Message("CCorbaIW::LoginIW", "start.");
	BOOL bLoginReady(FALSE);
	int nLogin(0);

	while (bLoginReady == FALSE)
	{
		sUserID.TrimLeft();
		sUserID.TrimRight();

		if (sUserID.GetLength() == 0)
			break;

		log.InsertLog(_T("iw corba"),_T("before login "),sUserID);

		bLoginReady =
			corbaIwClient.Login(
			sUserID,
			sIWID,
			CLogin::m_bZone,
			nZoneNo,
			sUserProfile,
			sProfileDesc,
			training_flag
			);

		if (bLoginReady == FALSE)
		{
			nLogin++;
			CString sTemp;
			sTemp = _T("");
			sTemp.Format("Retried %d times", nLogin);
			log.InsertExceptionError(_T("User Login Failed"), sTemp);
			Sleep(30000); // 01/01/2006; change 1000 to 30000 ;
		}

		else
		{
			log.InsertLog(_T("iw corba"), _T("User:" + sUserID +" Login in Success"), _T(""));

			// once the log in success,

			////////////////////////////////////////
			// reload the IR list,
			// reload traffice alert
			// reload technical alarm
			log.InsertLog(_T("iw corba"), _T("pApp->pIRHandling->ReloadIRList"), _T("start"));
			pApp->pIRHandling->ReloadIRList();
			log.InsertLog(_T("iw corba"), _T("pApp->pIRHandling->ReloadIRList"), _T("end"));

			log.InsertLog(_T("iw corba"), _T("TrafficAlertHandling::ReloadTrafficAlert"), _T("start"));
			TrafficAlertHandling::ReloadTrafficAlert();
			log.InsertLog(_T("iw corba"), _T("TrafficAlertHandling::ReloadTrafficAlert"), _T("end"));

			log.InsertLog(_T("iw corba"), _T("pApp->pTechAlarmHandling->ReloadTechAlarm"), _T("start"));
			pApp->pTechAlarmHandling->ReloadTechAlarm();
			log.InsertLog(_T("iw corba"), _T("pApp->pTechAlarmHandling->ReloadTechAlarm"), _T("end"));

			log.InsertLog(_T("iw corba"), _T("pApp->pUMHandling->ReloadWorkOrder"), _T("start"));
			pApp->pUMHandling->ReloadWorkOrder();
			log.InsertLog(_T("iw corba"), _T("pApp->pUMHandling->ReloadWorkOrder"), _T("end"));
		}
	}

	log.Message("CCorbaIW::LoginIW", "end.");
}

const bool CCorbaIW::GetIWCorbaStatus()
{
	return bFailure;
}

// retreive the handle of the iw corba server
CCorbaIwServer* CCorbaIW::GetIwCorbaServer()
{
	return &corbaIwServer;
}

// retreive the handle of the iw corba client
CCorbaIwClient* CCorbaIW::GetIwCorbaClient()
{
	return &corbaIwClient;
}

PullView* CCorbaIW::GetPull()
{
	return pull;
}

PullView_PMCS * CCorbaIW::GetPullPMCS()
{
	return pull_pmcs;
}

PullView_RT * CCorbaIW::GetPullRT()
{
	return pull_rt;
}

// retreive the handle of the iw corba event channel
PushView* CCorbaIW::GetPush()
{
	return m_PushChannel;
}

// retreive the handle of the iw corba pmcs event channel
PushView_PMCS * CCorbaIW::GetPushPMCS()
{
	return m_PushPMCS;
}

// retreive the handle of the iw corba rt event channel
PushView_RT* CCorbaIW::GetPushRT()
{
	return m_PushRT;
}

/**
 *WangDa implemented to test for fix for Visinotify
 */
void CCorbaIW::ReInit(){
	ShutDown();
	StartIWCorba();

	pApp->pCorbaIW->GetIwCorbaClient()->Shutdown();
	pApp->pCorbaIW->GetIwCorbaClient()->Start();
	log.InsertLog(_T("iw corba"), _T("User:" + sUserID +" Login in Success"), _T(""));
	
	// once the log in success,
	
	////////////////////////////////////////
	// reload the IR list,
	// reload traffice alert
	// reload technical alarm
	log.InsertLog(_T("iw corba"), _T("pApp->pIRHandling->ReloadIRList"), _T("start"));
	pApp->pIRHandling->ReloadIRList();
	log.InsertLog(_T("iw corba"), _T("pApp->pIRHandling->ReloadIRList"), _T("end"));
	
	log.InsertLog(_T("iw corba"), _T("TrafficAlertHandling::ReloadTrafficAlert"), _T("start"));
	TrafficAlertHandling::ReloadTrafficAlert();
	log.InsertLog(_T("iw corba"), _T("TrafficAlertHandling::ReloadTrafficAlert"), _T("end"));
	
	log.InsertLog(_T("iw corba"), _T("pApp->pTechAlarmHandling->ReloadTechAlarm"), _T("start"));
	pApp->pTechAlarmHandling->ReloadTechAlarm();
	log.InsertLog(_T("iw corba"), _T("pApp->pTechAlarmHandling->ReloadTechAlarm"), _T("end"));
	
	log.InsertLog(_T("iw corba"), _T("pApp->pUMHandling->ReloadWorkOrder"), _T("start"));
	pApp->pUMHandling->ReloadWorkOrder();
	log.InsertLog(_T("iw corba"), _T("pApp->pUMHandling->ReloadWorkOrder"), _T("end"));
}

void CCorbaIW::ReInitPushEventChannel(){
	log.InsertLog(_T("iw corba"), _T("CCorbaIW::ReInitPushEventChannel"), _T("start"));
	
	log.InsertLog(_T("iw corba"), _T("CCorbaIW::SetCorbaFailureToRestart"), _T("start"));
	SetCorbaFailureToRestart();
	log.InsertLog(_T("iw corba"), _T("CCorbaIW::SetCorbaFailureToRestart"), _T("end"));

// 	log.InsertLog(_T("iw corba"), _T("ReInitEventChannel"), _T("start"));
// 	ReInitEventChannel();
// 	log.InsertLog(_T("iw corba"), _T("ReInitEventChannel"), _T("end"));
// 
// 	log.InsertLog(_T("iw corba"), _T("ReInitPMCSEventChannel"), _T("start"));
// 	ReInitPMCSEventChannel();
// 	log.InsertLog(_T("iw corba"), _T("ReInitPMCSEventChannel"), _T("end"));
// 
// 	log.InsertLog(_T("iw corba"), _T("ReInitRTEventChannel"), _T("start"));
// 	ReInitRTEventChannel();
// 	log.InsertLog(_T("iw corba"), _T("ReInitRTEventChannel"), _T("end"));
// 
// 
// 	log.InsertLog(_T("iw corba"), _T("pApp->pIRHandling->ReloadIRList"), _T("start"));
// 	pApp->pIRHandling->ReloadIRList();
// 	log.InsertLog(_T("iw corba"), _T("pApp->pIRHandling->ReloadIRList"), _T("end"));
// 	
// 	log.InsertLog(_T("iw corba"), _T("TrafficAlertHandling::ReloadTrafficAlert"), _T("start"));
// 	TrafficAlertHandling::ReloadTrafficAlert();
// 	log.InsertLog(_T("iw corba"), _T("TrafficAlertHandling::ReloadTrafficAlert"), _T("end"));
// 	
// 	log.InsertLog(_T("iw corba"), _T("pApp->pTechAlarmHandling->ReloadTechAlarm"), _T("start"));
// 	pApp->pTechAlarmHandling->ReloadTechAlarm();
// 	log.InsertLog(_T("iw corba"), _T("pApp->pTechAlarmHandling->ReloadTechAlarm"), _T("end"));
// 	
// 	log.InsertLog(_T("iw corba"), _T("pApp->pUMHandling->ReloadWorkOrder"), _T("start"));
// 	pApp->pUMHandling->ReloadWorkOrder();
// 	log.InsertLog(_T("iw corba"), _T("pApp->pUMHandling->ReloadWorkOrder"), _T("end"));

	log.InsertLog(_T("iw corba"), _T("CCorbaIW::ReInitPushEventChannel"), _T("end"));
}

void CCorbaIW::ReInitEventChannel()
{
	try
	{
		SetEventChannelStatus(false);
		m_PushChannel->startService(true);
		SetEventChannelStatus(true);
	}
	catch (...)
	{
		SetEventChannelStatus(false);
		log.InsertExceptionError(_T("PushView"), _T("ReInit Event Channel exception"));		
	}
}

void CCorbaIW::ReInitPMCSEventChannel()
{
	try
	{
		SetPMCSEventChannelStatus(false); 		
		m_PushPMCS->startService(true);		
		SetEventChannelStatus(true);
	}
	catch (...)
	{
		SetPMCSEventChannelStatus(false);
		log.InsertExceptionError(_T("PushView"), _T("ReInit PMCS Event Channel exception"));		
	}
}

void CCorbaIW::ReInitRTEventChannel()
{
	try
	{
		SetRTEventChannelStatus(false);
		m_PushRT->startService(true);
		SetRTEventChannelStatus(true);
	}
	catch (...)
	{
		SetRTEventChannelStatus(false);
		log.InsertExceptionError(_T("PushView"), _T("ReInit RT Event Channel exception"));		
	}
}