// CorbaSIM.cpp: implementation of the CCorbaSIM class.
// Main thread for all SIM corba functions
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "CorbaSIM.h"
#include "Logger.h"
#include "SimIR.h"
#include "SimIP.h"
#include "SimPty.h"
#include "SimRequest.h"
#include "SIMDevEngine.h"
#include <exception>
#include "CorbaClientSIM.h"


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//Static Variables
CCorbaClientSIM CCorbaSIM::corbaClientSIM;
bool CCorbaSIM::isNSThreadTerminated=false;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
CCorbaSIM::CCorbaSIM()
{

}


CCorbaSIM::~CCorbaSIM()
{
	if (m_pCorbaClientThread != NULL){
		TerminateThread(m_pCorbaClientThread->m_hThread, 0); 
		CloseHandle(m_pCorbaClientThread->m_hThread);
		
		m_pCorbaClientThread = NULL;
	}
	//Better not ,destructor is called
	//corbaServerIFM.stop();
	//corbaServerDEM.stop();
}

bool CCorbaSIM::stopServerForDEM()
{
	if (m_pCorbaClientThread != NULL){
		TerminateThread(m_pCorbaClientThread->m_hThread, 0); 
		CloseHandle(m_pCorbaClientThread->m_hThread);
		
		m_pCorbaClientThread = NULL;
	}
	isNSThreadTerminated=true;
	corbaServerDEM.stop();
	CLogger::writeLog(CLogger::DBG,"CCorbaSIM","stopServerForDEM","Completed ...");
	return true;
}//stopServerForDEM

bool CCorbaSIM::stopServerForIFM()
{
	if (m_pCorbaClientThread != NULL){
		TerminateThread(m_pCorbaClientThread->m_hThread, 0); 
		CloseHandle(m_pCorbaClientThread->m_hThread);
		
		m_pCorbaClientThread = NULL;
	}
	corbaServerIFM.stop();
	CLogger::writeLog(CLogger::DBG,"CCorbaSIM","stopServerForIFM","Completed ...");
	return true;
}

bool CCorbaSIM::launchServerForIFM()
{
	CString msg;
	bFailure = false;
	m_pCorbaClientThread = NULL;
	CLogger::writeLog(CLogger::DBG,"CCorbaSIM","launchServerForIFM","called...");

	BOOL bLoop (FALSE);
	int numOfTries=1;
	
	//No need limit number of tries. we must start up
	//while(!bLoop && numOfTries<=CSimPty::NUM_CORBA_RETRY)
	while(!bLoop) //Do not limit number of tries, keep trying
	{
		bLoop = corbaServerIFM.start();
		if (!bLoop){  //if IFM Server not ready, keep trying with sleep interval of 10 s
			msg.Format("Falied to launch server, Retry=%d",numOfTries);
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","launchServerForIFM",msg);
			numOfTries++;

			corbaServerIFM.stop();  //IMPORTANT - must stop b4 restart, else cannot succeed
			Sleep(CSimPty::CORBA_RETRY_CYCLE);
		}
	}
	if(bLoop==TRUE) {//IMPORTANT - After sucessful init of SIM Corba Server, start a thread to monitor NS		
//		startNSMonitorThread();  //Currently no need to monitor, Not working unless class created to pretend to be IFM
		return true;
	}
	else{
		return false;
	}
}//launchServerForIFM

bool CCorbaSIM::launchServerForDEM()
{
	CString msg;
	bFailure = false;
	m_pCorbaClientThread = NULL;
	CLogger::writeLog(CLogger::DBG,"CCorbaSIM","launchServerForDEM","called...");

	BOOL bLoop (FALSE);
	int numOfTries=1;
	
//	while(!bLoop && numOfTries<=CSimPty::NUM_CORBA_RETRY) //limit number of tries
	while(!bLoop) //Do not limit number of tries, keep trying
	{
		bLoop = corbaServerDEM.start();
		if (!bLoop){  //if DEM Server not ready or NS down, keep trying with sleep interval of 10 s
			msg.Format("Falied to launch SIM Corba server, Retry=%d",numOfTries);
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","launchServerForDEM",msg);
			numOfTries++;

			corbaServerDEM.stop();  //IMPORTANT - must stop b4 restart, else cannot succeed
			Sleep(CSimPty::CORBA_RETRY_CYCLE);
		}
	}
	if(bLoop==TRUE) {//IMPORTANT - Here is the point of  sucessful init of SIM Corba Server
		//start a thread to monitor NS
		startNSMonitorThread();
		return true;
	}
	else{
		return false;
	}
}//end launchServerForDEM

//METHOD 1 : Worker thread
//IMPORTANT - no default blocking behaviour
bool CCorbaSIM::startNSMonitorThread()
{
	CWinThread *nsMonitorThread=NULL;
	CLogger::writeLog(CLogger::TEST,"CCorbaSIM","startNSMonitorThread","Starting thread .....");

	//Start Thread to monitor NS status
	if (nsMonitorThread != NULL)//Thread already exists
	{
		if(!(nsMonitorThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::ERR,"CCorbaSIM","startNSMonitorThread","Failed in resuming thread");
			nsMonitorThread=NULL;
			return false;
		}
	}
	else{
		if(!(nsMonitorThread=AfxBeginThread(thread_MonitorNS,NULL)))
		{
			CLogger::writeLog(CLogger::ERR,"CCorbaSIM","startNSMonitorThread","Failed in starting thread...");
			nsMonitorThread=NULL;
			return false;
		}
		else{//thread started
			isNSThreadTerminated=false; //reset
		}
	}
	//Terminate properly
	nsMonitorThread=NULL;
	return true;
}//startNSMonitorThread

//METHOD 1:  Process in worker thread. IMPORTANT - No Default Blocking Behaviour
//Thread will keep launching a Dummy DEM to check SIm Corba status through DS_Ping
//If fail, either SIM is down or NS down, must restart SIM Corba server
UINT CCorbaSIM::thread_MonitorNS(LPVOID pParameter)
{
	CString msg;
	bool bres=false;

	try{
		
		if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV || CSimPty::getCurrentSimEnv()==CSimPty::ENV_OFFLINE){//DEV
			msg.Format("Not necessary to monitor in DEV env because IFM and SIM will retry if NS is down");
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","thread_MonitorNS",msg);
		}
		else if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
			msg.Format(" ++++++++++++++++++ Enter Monitor NS Thread ++++++++++++++++++ ");
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","thread_MonitorNS",msg);
				
			while(isNSThreadTerminated==false){
				//Pretend to be DEM. Now launching a Client to connect to SIM Server
				//Will throw exception if cannot launch. Retry a few times to confirm NS failure
				//if no exception then stop client
				bres=launchClientForSIM(); 

				//IMPORTANT - don' really need to DS_PING to know NS is down cos launching client will already have thrown error
				//DO NOT ping so that we know it is the "real" DEM that is pinging
//				bres=corbaClientSIM.p_corbaClient->DS_Ping();
			
				if(bres==true){
//					msg.Format("==================== DS_Ping ok ====================");
//					CLogger::writeLog(CLogger::TEST,"CCorbaSIM","thread_MonitorNS",msg);
					corbaClientSIM.stop(); //If ok, stop
				}
				else{
//					msg.Format("==================== DS_Ping Not Ok ====================");
//					CLogger::writeLog(CLogger::ERR,"CCorbaSIM","thread_MonitorNS",msg);
//					throw new exception("DS_Ping Not Ok");
					
					corbaClientSIM.stop(); //If not ok, also shld stop

					isNSThreadTerminated=true; //terminate this thread
					throw exception("Error with launchClientForSIM()");
				}
				//Interval for checking NS status.  IMPORTANT do not set this to too high or else have error
				Sleep(CSimPty::CORBA_RETRY_CYCLE);
			}//while isNSThreadTerminated==false

			if(isNSThreadTerminated==true){
				msg.Format(" ++++++++++++++++++ Exit Monitor NS Thread  ++++++++++++++++++ ");
				CLogger::writeLog(CLogger::DBG,"CCorbaSIM","thread_MonitorNS",msg);
				return 0;
			}
		}//do only in OPE env
	}
	catch(exception &e)	{
		msg.Format("%s. NS may be down, restarting SIM Corba Server..... ",e.what());
		CLogger::writeLog(CLogger::ERR,"CCorbaSIM","thread_MonitorNS",msg);
		//Have to keep on trying to restart SIM Corba Server
		bool bres2=false;
		//IMPORTANT - inform SimOpeEngine to stop corba server and simulation first before starting retry attempts
		bres2=((CSIMOpeEngine*)AfxGetApp())->pauseEngine(CSimPty::RELOAD_NS);
		//Do 2 things - start corba and after sucess, reset port
		//no need to keep looping here, launchServerForDEM() will do that
		((CSIMOpeEngine*)AfxGetApp())->restartEngine(CSimPty::RELOAD_NS); 

		if(bres2==true) return 0;
		else return 1;
	}
	catch(...)	{
		msg.Format(" NS may be down, restarting SIM Corba Server..... ");
		CLogger::writeLog(CLogger::ERR,"CCorbaSIM","thread_MonitorNS",msg);
		//Have to keep on trying to restart SIM Corba Server
		bool bres2=false;
		//IMPORTANT - inform SimOpeEngine to stop corba server and simulation first before starting retry attempts
		bres=((CSIMOpeEngine*)AfxGetApp())->pauseEngine(CSimPty::RELOAD_NS);
		//Do 2 things - start corba and after sucess, reset port
		//no need to keep looping here, launchServerForDEM() will do that
		((CSIMOpeEngine*)AfxGetApp())->restartEngine(CSimPty::RELOAD_NS); 

		if(bres2==true) return 0;
		else return 1;
	}
	return 0;
}//thread_MonitorNS


void CCorbaSIM::launchClientForIFM()
{
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CCorbaSIM","launchClientForIFM","called...");
	BOOL bLoop (FALSE);
	int numOfTries=1;
	
	//Cannot keep trying to send data to IFM and hang
	while(!bLoop && numOfTries<=CSimPty::NUM_CORBA_RETRY) //limit number of tries
//	while(!bLoop) //Do not limit number of tries, keep trying
	{
		bLoop = corbaClientIFM.start();
		if (!bLoop){  //if IFM Server not ready, keep trying with sleep interval of 10 s
			msg.Format("Falied to launch client, Retry=%d",numOfTries);
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","launchClientForIFM",msg);
			numOfTries++;
			Sleep(CSimPty::CORBA_RETRY_CYCLE);
		}
	}
	if(bLoop==FALSE) throw exception("Unable to launchClientForIFM() ...");
}//end launchClientForIFM

//Pretend to be DEM, launch client for SIM to test NS
bool CCorbaSIM::launchClientForSIM()
{
	CString msg;
	try{
		BOOL bLoop=FALSE;
		int numOfTries=1;
		
		//If launching a client fail here, should be bcos of NS down.  Need to restart SIM Corba Server also. 

		//SimHo 20051118 Network will strangely disconnect and cause error here
		//Try to launch client a few timesbefore confirming it is a NS failure
		while(bLoop==FALSE && numOfTries<=CSimPty::NUM_CORBA_RETRY) //limit number of tries to 3
//		while(bLoop==FALSE && numOfTries<=1) //limit number of tries to only 1
		{
			bLoop = corbaClientSIM.start();

			if (bLoop==FALSE){  //if NS or SIM still not ready, keep trying with sleep interval of 10 s
				msg.Format("Falied to launch Dummy DEM client, Retry=%d",numOfTries);
				CLogger::writeLog(CLogger::WARN,"CCorbaSIM","launchClientForSIM",msg);
				numOfTries++;
				Sleep(CSimPty::CORBA_RETRY_CYCLE);
			}
			else{  //Launch ok, exit
				return true;
			}
		}//retry a few times to start Corba client b4 confirming it is an NS failure

		if(bLoop==FALSE) {
			throw exception("Unable to launchClientForSIM() after maximum number of retries.");
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CCorbaSIM","launchClientForSIM",e.what());
		return false;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CCorbaSIM","launchClientForSIM","Unknown error");
		return false;
	}
	return true;
}//end launchClientForSIM

CCorbaServerIFM* CCorbaSIM::getCorbaServerIFM()
{
	return &corbaServerIFM;
}

CCorbaClientIFM* CCorbaSIM::getCorbaClientIFM()
{
	return &corbaClientIFM;
}

CCorbaServerDEM* CCorbaSIM::getCorbaServerDEM()
{
	return &corbaServerDEM;
}

CString CCorbaSIM::handleException(const CORBA::Exception& e)
{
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
//		CSIMDevEngine *pApp = (CSIMDevEngine *) AfxGetApp();
//		pApp->pCorbaSIM->bFailure=true;
//		pApp->pCorbaSIM->retryCorba();
		CSIMDevEngine::corbaSIM.bFailure=true;
		CSIMDevEngine::corbaSIM.retryCorba();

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
//		CSIMDevEngine *pApp = (CSIMDevEngine *) AfxGetApp();
//		pApp->pCorbaSIM->bFailure=true;
//		pApp->pCorbaSIM->retryCorba();
		CSIMDevEngine::corbaSIM.bFailure=true;
		CSIMDevEngine::corbaSIM.retryCorba();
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
//		CSIMDevEngine *pApp = (CSIMDevEngine *) AfxGetApp();
//		pApp->pCorbaSIM->bFailure=true;
//		pApp->pCorbaSIM->retryCorba();
		CSIMDevEngine::corbaSIM.bFailure=true;
		CSIMDevEngine::corbaSIM.retryCorba();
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
}//end handleException


bool CCorbaSIM::retryCorba()
{
	if ( (m_pCorbaClientThread == NULL) && !(m_pCorbaClientThread = AfxBeginThread(retryCorbaThread, this))	)
	{
		CLogger::writeLog(CLogger::ERR,"CCorbaSIM","retryCorba","Failed in starting corba client");
		return false;
	}
	return true;
}//end retryCorba


//Current only for Server & Client for IFM
UINT CCorbaSIM::retryCorbaThread(LPVOID lParam)
{
	CCorbaSIM *pCorba = (CCorbaSIM *) lParam;
	
	BOOL bClientReady (FALSE);
	BOOL bServerReady (FALSE);
	CString sTemp;
	sTemp = _T("");
	
	while (1)
	{
	
		while(pCorba->bFailure == true)
		{
			bClientReady = FALSE;
			bServerReady = FALSE;
			int nClient(0), nServer(0), nEventChannel(0), nLogin(0);
		  
			while(!bClientReady)
			{
				pCorba->corbaClientIFM.stop();

				bClientReady = pCorba->corbaClientIFM.start();
				if (bClientReady == FALSE)
				{
					sTemp.Format("Retried starting Client %d times", nClient);
					CLogger::writeLog(CLogger::DBG,"CCorbaSIM","retryCorbaThread",sTemp);
					// Retry after two mins, configurable by property file.
//					if (nClient == (pApp->nCorbaRetryTimeInterval)*12 ){
//						pFrame->PostMessage(WM_MODE_SWITCHING, 3,0);
//					}				
					Sleep(CSimPty::CORBA_RETRY_CYCLE); // Retry after 3 s
					nClient++;
				}

				else
				{
					CLogger::writeLog(CLogger::DBG,"CCorbaSIM","retryCorbaThread","Start Corba Client Success");
				}
			}
			
		
			if (bClientReady == TRUE) //&& (bLoop2 == TRUE))// && (bLoop3 == TRUE))
			{
				while(!bServerReady)
				{
					pCorba->corbaServerIFM.stop();

					bServerReady = pCorba->launchServerForIFM();
					if (!bServerReady)
					{
						nServer++;
						sTemp.Format("Retried starting Server %d times", nServer);
						CLogger::writeLog(CLogger::DBG,"CCorbaSIM","retryCorbaThread",sTemp);
						Sleep(10000);
					}

					else
					{
						CLogger::writeLog(CLogger::DBG,"CCorbaSIM","retryCorbaThread","Start Corba Server Success");
					}
				}
			}			
		}
		
		sTemp = _T("");
		pCorba->corbaClientIFM.nCorbaExceptionTime = 0;  //Reset the time
	
		Sleep(60);
	}
	return 1L;
}//end retryCorbaThread

///////////////////////////////////////////////////////////////////////////////////////////////////
//   IFM to SIM functions
///////////////////////////////////////////////////////////////////////////////////////////////////
//Pass Sim Request(Single IR & IP)  to Simulation Dev Engine (IFM to SIM)
BOOL CCorbaSIM::addSIMRequestToSDE(CORBA::Long _req_id, 
												const char* _req_type,
												CORBA::LongLong _start_time,
												CORBA::Long _duration,
												CORBA::Long _range_length,
												const char* _linkid_list,
												const char* _irlength_list,
												const char* _disttoupnode_list,
												const char* _zoneid_list,
												const itransport::structSIMIR& _inc,
												const itransport::IPCmdList& _ifm_ip)
{
	CString msg,msg1;
	bool bres;
	CString dtFormat("%d/%m/%Y %H:%M:%S");
	CList <CSimIR, CSimIR&> vtr_SimIR;
	CList <CSimIP, CSimIP&> vtr_SimIP;
	int statDataInterval=0; //No need to store DB
	int detDataInterval=0; //No need to store DB

	//1 Convert CORBA obj into SIM Objects.  Any exception in conversion, return Failure to IFM 
	try{
		//1a Convert request param
		int intReqID=(int)(_req_id);
		CTime startCtime(_start_time/1000); //IMPORTANT - divide bcos conversion from CORBA:LongLong
		int intDuration=(int)(_duration);
		int intRange=(int)(_range_length);

		if(strcmp(_req_type,CSimPty::REQ_AEI)==0){ //AEI request.  
			CSimRequest aeiReq(intReqID, intReqID,_req_type,startCtime,intDuration, intRange,_zoneid_list,detDataInterval,statDataInterval);

			//Print Req
			msg.Format(" ReqID=%d, ReqType=%s, StartTime=%s",aeiReq.getReqID(),aeiReq.getReqType(),aeiReq.getStartCTime().Format(dtFormat));
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMRequestToSDE",msg);
			msg.Format(" Duration=%d sec, Range=%d m",aeiReq.getDurationInSec(),aeiReq.getRange());
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMRequestToSDE",msg);
			for(int z=0;z<aeiReq.getNumZoneIDInList();z++){
				if(z==0) msg.Format(" ZoneID=%d",aeiReq.getZoneIDFromList(z));
				else {
					msg1.Format(" ,%d",aeiReq.getZoneIDFromList(z));
					msg=msg+msg1;
				}
			}
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMRequestToSDE",msg);
			
			//1b Convert to SimIR
			CSimIR simIR(_inc);
			//IMPORTANT - must set separately.  only for IFM, can no need to derive chainage
			simIR.setListLinkID(_linkid_list);
			simIR.setListIRLength(_irlength_list);
			simIR.setListDistToUpnode(_disttoupnode_list);
			simIR.printAttributes();//Print IR

			//2 Activate a separate thread to process Simulation Request, else CORBA will wait.  Send an empty IP vtr
			vtr_SimIR.AddTail(simIR);
			bres=((CSIMDevEngine*)AfxGetApp())->addReqToQueue(aeiReq,&vtr_SimIR,&vtr_SimIP);
		}
		else if(strcmp(_req_type,CSimPty::REQ_SIP)==0){ //SIP Request
			CSimRequest sipReq(intReqID, intReqID,_req_type,startCtime,intDuration, intRange,_zoneid_list,detDataInterval,statDataInterval);
		
			//Print Req
			msg.Format(" ReqID=%d, ReqType=%s, StartTime=%s",sipReq.getReqID(),sipReq.getReqType(),sipReq.getStartCTime().Format("%d/%m/%Y %I:%M %p"));
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMRequestToSDE",msg);
			msg.Format(" Duration=%d sec, Range=%d m",sipReq.getDurationInSec(),sipReq.getRange());
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMRequestToSDE",msg);
			for(int z=0;z<sipReq.getNumZoneIDInList();z++){
				if(z==0) msg.Format(" ZoneID=%d ",sipReq.getZoneIDFromList(z));
				else {
					msg1.Format(" ,%d ",sipReq.getZoneIDFromList(z));
					msg=msg+msg1;
				}
			}
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMRequestToSDE",msg);

			//1b Convert to SimIR
			CSimIR simIR(_inc);
			//IMPORTANT - must set separately.  only for IFM, can no need to derive chainage
			simIR.setListLinkID(_linkid_list);
			simIR.setListIRLength(_irlength_list);
			simIR.setListDistToUpnode(_disttoupnode_list);
			simIR.printAttributes();  //Print IR

			//1c Convert to SimIP if req is SIP
			long longIPID=1L;  	//IPID not very important for AEI/SIP
			CSimIP simIP(simIR.getIRID(),longIPID,startCtime,_ifm_ip); //IMPORTANT - startTime of IP=StartTIme of IR
			//Print IP
			msg.Format(" IRID=%ld, IPID=%ld, ActTime=%s, EndTime=%s",
				simIP.getIRID(),simIP.getIPID(),simIP.getStartCTime().Format(dtFormat),simIP.getEndCTime().Format(dtFormat));
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMRequestToSDE",msg);
			simIP.printAllCmds();
			
			//[2] Activate a separate thread to process Simulation Request, else CORBA will wait
			vtr_SimIR.AddTail(simIR);
			vtr_SimIP.AddTail(simIP);
			bres=((CSIMDevEngine*)AfxGetApp())->addReqToQueue(sipReq,&vtr_SimIR,&vtr_SimIP);
		}
	}
	catch(exception &e){
		msg.Format("Problem with request paramters, cannot process request: %s",e.what());
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMRequestToSDE",msg);
		return FALSE;
	}
	return bres;  //IMPORTANT - must return asap bcos IFM still watiting for reply
}//end addSIMRequestToSDE

//Pass Sim Request(Multiple IR & IP)  to Simulation Dev Engine (IFM to SIM)
BOOL CCorbaSIM::addSIMMRequestToSDE(
												CORBA::Long _req_id, 
												const char* _req_type,
												CORBA::LongLong _start_time,
												CORBA::Long _duration,
												CORBA::Long _range_length,
												const char* _linkid_list_MutipleIR,
												const char* _irlength_list_MutipleIR,
												const char* _disttoupnode_list_MutipleIR,
												const char* _zoneid_list,
												const itransport::sim::SIMIRList& _inc_list, //IMPORTANT - to have sim
												const itransport::sim::SIMIRIPList& _ifm_ip_list) //IMPORTANT - to have sim
{
	CString msg,msg1;
	bool bres;
	CString dtFormat("%d/%m/%Y %H:%M:%S");
	CList <CSimIR, CSimIR&> vtr_SimIR;
	CList <CSimIP, CSimIP&> vtr_SimIP;
	int statDataInterval=0; //No need to store DB
	int detDataInterval=0; //No need to store DB
	char seps[]="|";
	char* token;
	char *strInput;	
	CList <CString, LPCTSTR> vtr_linkidList;
	CList <CString, LPCTSTR> vtr_irlengthList;
	CList <CString, LPCTSTR> vtr_distList;

	//1 Convert CORBA obj into SIM Objects.  Any exception in conversion, return Failure to IFM 
	try{
		//1a Convert request param
		int intReqID=(int)(_req_id);
		CTime startCtime(_start_time/1000); //IMPORTANT - divide bcos conversion from CORBA:LongLong
		int intDuration=(int)(_duration);
		int intRange=(int)(_range_length);
		//Separate the lists for diff IR first
		strInput=_strdup(_linkid_list_MutipleIR); //Converting from CString to char*
		token = strtok(strInput, seps);
		while(token!=NULL){
			vtr_linkidList.AddTail(token);
			token = strtok(NULL, seps);
		}
		strInput=_strdup(_irlength_list_MutipleIR); //Converting from CString to char*
		token = strtok(strInput, seps);
		while(token!=NULL){
			vtr_irlengthList.AddTail(token);
			token = strtok(NULL, seps);
		}
		strInput=_strdup(_disttoupnode_list_MutipleIR); //Converting from CString to char*
		token = strtok(strInput, seps);
		while(token!=NULL){
			vtr_distList.AddTail(token);
			token = strtok(NULL, seps);
		}

		if(strcmp(_req_type,CSimPty::REQ_AEI)==0){ //AEI request.  
			CSimRequest aeiReq(intReqID, intReqID,_req_type,startCtime,intDuration, intRange,_zoneid_list,detDataInterval,statDataInterval);

			//Print Req
			msg.Format(" ReqID=%d, ReqType=%s, StartTime=%s",aeiReq.getReqID(),aeiReq.getReqType(),aeiReq.getStartCTime().Format(dtFormat));
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMMRequestToSDE",msg);
			msg.Format(" Duration=%d sec, Range=%d m",aeiReq.getDurationInSec(),aeiReq.getRange());
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMMRequestToSDE",msg);
			for(int z=0;z<aeiReq.getNumZoneIDInList();z++){
				if(z==0) msg.Format(" ZoneID=%d",aeiReq.getZoneIDFromList(z));
				else {
					msg1.Format(" ,%d",aeiReq.getZoneIDFromList(z));
					msg=msg+msg1;
				}
			}
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMMRequestToSDE",msg);

			//1b Convert to SimIR
			for(int i=0;i<_inc_list.length();i++){
				itransport::structSIMIR _inc=_inc_list[i];

				CSimIR simIR(_inc);
				//IMPORTANT - must set separately.  only for IFM, can no need to derive chainage
				simIR.setListLinkID(vtr_linkidList.GetAt(vtr_linkidList.FindIndex(i)));
				simIR.setListIRLength(vtr_irlengthList.GetAt(vtr_irlengthList.FindIndex(i)));
				simIR.setListDistToUpnode(vtr_distList.GetAt(vtr_distList.FindIndex(i)));
				simIR.printAttributes();  //Print IR

				//2 Activate a separate thread to process Simulation Request, else CORBA will wait.  Send an empty IP vtr
				vtr_SimIR.AddTail(simIR);
			}//loop thru all IR

			//Send to SDE
			bres=((CSIMDevEngine*)AfxGetApp())->addReqToQueue(aeiReq,&vtr_SimIR,&vtr_SimIP);
		}
		else if(strcmp(_req_type,CSimPty::REQ_SIP)==0){ //SIP Request
			CSimRequest sipReq(intReqID, intReqID,_req_type,startCtime,intDuration, intRange,_zoneid_list,detDataInterval,statDataInterval);
		
			//Print Req
			msg.Format(" ReqID=%d, ReqType=%s, StartTime=%s",sipReq.getReqID(),sipReq.getReqType(),sipReq.getStartCTime().Format("%d/%m/%Y %I:%M %p"));
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMMRequestToSDE",msg);
			msg.Format(" Duration=%d sec, Range=%d m",sipReq.getDurationInSec(),sipReq.getRange());
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMMRequestToSDE",msg);
			for(int z=0;z<sipReq.getNumZoneIDInList();z++){
				if(z==0) msg.Format(" ZoneID=%d ",sipReq.getZoneIDFromList(z));
				else {
					msg1.Format(" ,%d ",sipReq.getZoneIDFromList(z));
					msg=msg+msg1;
				}
			}
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMMRequestToSDE",msg);

			//1b Convert to SimIR
			for(int i=0;i<_inc_list.length();i++){
				itransport::structSIMIR _inc=_inc_list[i];
				CSimIR simIR(_inc);
				//IMPORTANT - must set separately.  only for IFM, can no need to derive chainage
				simIR.setListLinkID(vtr_linkidList.GetAt(vtr_linkidList.FindIndex(i)));
				simIR.setListIRLength(vtr_irlengthList.GetAt(vtr_irlengthList.FindIndex(i)));
				simIR.setListDistToUpnode(vtr_distList.GetAt(vtr_distList.FindIndex(i)));
				simIR.printAttributes();  //Print IR

				//2 Activate a separate thread to process Simulation Request, else CORBA will wait.  Send an empty IP vtr
				vtr_SimIR.AddTail(simIR);
			}//loop thru all IR

			//1c Convert to SimIP if req is SIP
			for(int j=0;j<_ifm_ip_list.length();j++){
				itransport::sim::structSIMIRIP strucIRIP=_ifm_ip_list[j];
				itransport::IPCmdList _ifm_ip=strucIRIP.ifm_ip;
				long longIRID=strucIRIP.ir_id;

				long longIPID=j;  	//IPID not very important for AEI/SIP
				CSimIP simIP(longIRID,longIPID,startCtime,_ifm_ip); //IMPORTANT - startTime of IP=StartTIme of IR
				//Print IP
				msg.Format(" IRID=%ld, IPID=%ld, ActTime=%s, EndTime=%s",
					simIP.getIRID(),simIP.getIPID(),simIP.getStartCTime().Format(dtFormat),simIP.getEndCTime().Format(dtFormat));
				CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMMRequestToSDE",msg);
				simIP.printAllCmds();

				vtr_SimIP.AddTail(simIP);
			}//loop thru all IP
			
			//[2] Activate a separate thread to process Simulation Request, else CORBA will wait
			bres=((CSIMDevEngine*)AfxGetApp())->addReqToQueue(sipReq,&vtr_SimIR,&vtr_SimIP);
		}
	}
	catch(exception &e){
		msg.Format("Problem with request paramters, cannot process request: %s",e.what());
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMMRequestToSDE",msg);
		return FALSE;
	}
	return bres;  //IMPORTANT - must return asap bcos IFM still watiting for reply
}//end addSIMMRequestToSDE


///////////////////////////////////////////////////////////////////////////////////////////////////
//   SIM to IFM functions
///////////////////////////////////////////////////////////////////////////////////////////////////
void CCorbaSIM::sendAEIResultsToIFM(int reqID,
													CTime simEndTime,
													float aveSpeed,
													int aveDelay,
													int aveDensity,
													CArray<CString,CString> *rdList,
													CArray<float,float> *queueLengthList)
{
	CString msg;
	msg.Format("==================== sendAEIResultsToIFM() ====================");
	CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendAEIResultsToIFM",msg);

	try{

		//1 Dynamically get client cos IFM Maint GUI is started on the fly
		launchClientForIFM(); //Will throw exception if cannot launch. Retry 3 times

		//2a Convert SIM Objects into CORBA obj .  Any exception in conversion, return Failure to IFM 
		CORBA::Long corReqID=reqID;
		//IMPORTANT - Mutliply CTime values by 1000 (after assigning to CORBA::LongLong or else overflow)
		CORBA::LongLong corEndTime=simEndTime.GetTime();
		corEndTime*=1000;
		CORBA::Float corAveSpeed=aveSpeed;
		CORBA::Long  corAveDelay=aveDelay;
		CORBA::Long  corAveDensity=aveDensity;
		//Print for checking
		CTime ctime(corEndTime/1000); //IMPORTANT - divide bcos conversion from CORBA:LongLong
		msg.Format(" ReqID=%ld, EndTime=%s",corReqID,ctime.Format("%d/%m/%Y %I:%M %p"));
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendAEIResultsToIFM",msg);
		msg.Format(" AveSpd=%g km/h",corAveSpeed);
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendAEIResultsToIFM",msg);
		msg.Format(" AveDelay=%ld s",corAveDelay);
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendAEIResultsToIFM",msg);
		msg.Format(" AveDensity=%ld veh/km",corAveDensity);
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendAEIResultsToIFM",msg);

		//2b Convert CArray
		CORBA::ULong nSize = (CORBA::ULong) rdList->GetSize();
		::itransport::StringList_var p_corRdList =new ::itransport::StringList; //MUST use var, not object itself
		::itransport::FloatList_var p_corQList = new ::itransport::FloatList;
		p_corRdList->length(nSize);  //IMPORTANT - initialize the StringList with the right size
		p_corQList->length(nSize);

		msg.Format(" Num Of Affected Rds=%d",nSize);
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendAEIResultsToIFM",msg);
		for (CORBA::ULong i=0; i<nSize; i++)
		{
 			(*p_corRdList)[i] = strdup((LPCSTR) rdList->ElementAt(i));		//Deref the pointer
			(*p_corQList)[i]  = queueLengthList->ElementAt(i);
			//Remove display of these fields cos not synch with IFM
//			msg.Format(" Road=%s, Qlength=%g",rdList->ElementAt(i),queueLengthList->ElementAt(i));
//			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendAEIResultsToIFM",msg);
			msg.Format(" Road=%s",rdList->ElementAt(i));
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendAEIResultsToIFM",msg);
		}

		//3 Send to IFM through corbaClientIFM. IMPORTANT - must send var pointer
		bool bres=corbaClientIFM.p_corbaClient->SI_EventImpact(corReqID,corEndTime,corAveSpeed,corAveDelay,corAveDensity, p_corRdList, p_corQList);
		p_corRdList._retn();  //MUST call this method else pointer error
		p_corQList._retn();
		
		if(bres==true){
			msg.Format("==================== end sendAEIResultsToIFM() ====================");
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendAEIResultsToIFM",msg);
		}
		else{
			msg.Format("Error in sendEventImpact()");
			CLogger::writeLog(CLogger::ERR,"CCorbaSIM","sendAEIResultsToIFM",msg);
		}
	}
	catch(exception &e){
		msg.Format("Exception: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CCorbaSIM","sendAEIResultsToIFM",msg);
	}
	catch(...){
		msg.Format("Unknown exception");
		CLogger::writeLog(CLogger::ERR,"CCorbaSIM","sendAEIResultsToIFM",msg);
	}
	//4 Stop Client & clean up
	corbaClientIFM.stop();
}//end sendAEIResultsToIFM

void CCorbaSIM::sendSIPResultsToIFM(int reqID,
													CTime simEndTime,
													float aveSpeed,
													int aveDelay,
													int aveDensity,
													int timeToRestoreLOS,
													CArray<CString,CString> *rdList)
{
	CString msg;
	msg.Format("==================== sendSIPResultsToIFM() ====================");
	CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendSIPResultsToIFM",msg);

	try{
		//1 Dynamically get client cos IFM Maint GUI is started on the fly
		launchClientForIFM(); //Will throw exception if cannot launch. Retry 3 times

		//2 Convert SIM Objects into CORBA obj .  Any exception in conversion, return Failure to IFM 
		CORBA::Long corReqID=reqID;
		//IMPORTANT - Mutliply CTime values by 1000 (after assigning to CORBA::LongLong or else overflow)
		CORBA::LongLong corEndTime=simEndTime.GetTime();
		corEndTime*=1000;
		CORBA::Float corAveSpeed=aveSpeed;
		CORBA::Long  corAveDelay=aveDelay;
		CORBA::Long  corAveDensity=aveDensity;
		CORBA::Long  corTimeRestoreLOS=timeToRestoreLOS;
		//Print for checking
		CTime ctime(corEndTime/1000); //IMPORTANT - divide bcos conversion from CORBA:LongLong
		msg.Format(" ReqID=%ld, EndTime=%s",corReqID,ctime.Format("%d/%m/%Y %I:%M %p"));
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendSIPResultsToIFM",msg);
		msg.Format(" AveSpd=%g km/h",corAveSpeed);
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendSIPResultsToIFM",msg);
		msg.Format(" AveDelay=%ld s",corAveDelay);
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendSIPResultsToIFM",msg);
		msg.Format(" AveDensity=%ld veh/km",corAveDensity);
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendSIPResultsToIFM",msg);
		//Remove these fields bcos not synch with IFM
//		msg.Format(" TimeRestoreLOS=%ld",corTimeRestoreLOS);
//		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendSIPResultsToIFM",msg);

		//2b Convert CArray
		CORBA::ULong nSize = (CORBA::ULong) rdList->GetSize();
		::itransport::StringList_var p_corRdList =new ::itransport::StringList; //MUST use var, not object itself
		p_corRdList->length(nSize);  //IMPORTANT - initialize the StringList with the right size
		
		msg.Format(" Num Of Affected Rds=%d",nSize);
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendAEIResultsToIFM",msg);
		for (CORBA::ULong i=0; i<nSize; i++)
		{
 			(*p_corRdList)[i] = strdup((LPCSTR) rdList->ElementAt(i));		//Deref the pointer
			msg.Format("  Road=%s",rdList->ElementAt(i));
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendSIPResultsToIFM",msg);
		}

		//3 Send to IFM. 
		//SimHo 20050609. Change in Corba Design - add field
//		bool bres=corbaClientIFM.p_corbaClient->SI_ActionPlanMOE(corReqID,corEndTime,corAveSpeed,corAveDelay,corAveDensity,corTimeRestoreLOS);
		bool bres=corbaClientIFM.p_corbaClient->SI_ActionPlanMOE(corReqID,corEndTime,corAveSpeed,corAveDelay,corAveDensity,corTimeRestoreLOS,p_corRdList);
		p_corRdList._retn();  //MUST call this method else pointer error
		
		if(bres==true){
			msg.Format("==================== end sendSIPResultsToIFM() ====================");
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","sendSIPResultsToIFM",msg);
		}
		else{
			msg.Format("Error in sendEventImpact()");
			CLogger::writeLog(CLogger::ERR,"CCorbaSIM","sendSIPResultsToIFM",msg);
		}
	}
	catch(exception &e){
		msg.Format("Problem sending: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CCorbaSIM","sendSIPResultsToIFM",msg);
	}
	catch(...){
		msg.Format("Unknown exception");
		CLogger::writeLog(CLogger::ERR,"CCorbaSIM","sendSIPResultsToIFM",msg);
	}
	//4 Stop Client & clean up
	corbaClientIFM.stop();

}//end sendSIPResultsToIFM

///////////////////////////////////////////////////////////////////////////////////////////////////
//   DEM to SIM functions
///////////////////////////////////////////////////////////////////////////////////////////////////
BOOL CCorbaSIM::addSIMIRToSimOpeEngine(const itransport::structSIMIR& _inc)
{
	CString msg;
	bool bres=true;
	float irLength=CSimPty::NA_IR_KM;
	CString strLinkList="";
	CString strLengthList="";
	CString strDistToUpnodeList="";

	//1 Convert CORBA obj into SIM Objects.  Any exception in conversion, return Failure to IFM 
	try{
		//Have not set LinkID, Length and Dist to Upnode in this constructor
		CSimIR simIR(_inc);	
		//IMPORTANT - need to derive based on eway chainage
		CEngineControl::deriveIRLinkChainage(_inc.dn_link_id,_inc.up_link_id,_inc.dist_to_link_upnode,&simIR);
		
		simIR.printAttributes();

		//IMPORTANT - Convert and Add the IR to a Queue in SimOpeEngine
		//Perform Validity Check there cos easier to work with CSimIR
		//Quickly process IR else CORBA will wait
		bres=((CSIMOpeEngine*)AfxGetApp())->addIRToQueue(simIR);
	}
	catch(exception &e){
		msg.Format("Problem with constructing CSimIR: %s",e.what());
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMIRToSimOpeEngine",msg);
		return FALSE;
	}
	catch(...){
		msg.Format("Unknown exception");
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMIRToSimOpeEngine",msg);
		return FALSE;
	}

	//Design 1, telll DEM about outcome of validity checks
//	if(bres==true) return TRUE;
//	else return FALSE;

	//Design 2 dont' tell DEM
	return TRUE;  //IMPORTANT - must return asap bcos DEM still watiting for reply
}//end addSIMIRToSimOpeEngine


BOOL CCorbaSIM::addSIMIPToSimOpeEngine(CORBA::Long _ir_id, 
												CORBA::Long _ip_id,
												CORBA::LongLong _activated_date,
												const itransport::IPCmdList& _ap_list)
{
	CString msg;
	bool bres;
	CString dtFormat("%d/%m/%Y %H:%M:%S");

	//1 Convert CORBA obj into SIM Objects.  Any exception in conversion, return Failure to IFM 
	try{
		long longIRID=_ir_id;
		long longIPID=_ip_id;
		CTime startCTime(_activated_date/1000); //IMPORTANT - divide bcos conversion from CORBA:LongLong
		CSimIP simIP(longIRID,longIPID,startCTime,_ap_list);

		msg.Format(" IRID=%ld, IPID=%ld, ActTime=%s, EndTime=%s",
			simIP.getIRID(),simIP.getIPID(),simIP.getStartCTime().Format(dtFormat),simIP.getEndCTime().Format(dtFormat));
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMIPToSimOpeEngine",msg);
		simIP.printAllCmds();
		//Quickly add , else CORBA will wait. Validity check inside
		bres=((CSIMOpeEngine*)AfxGetApp())->addIPToQueue(simIP);
	}
	catch(exception &e){
		msg.Format("Problem with constructing CSimIP: %s",e.what());
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","addSIMIPToSimOpeEngine",msg);
		return FALSE;
	}
	return bres;  //IMPORTANT - must return asap bcos DEM still watiting for reply
}//end addSIMIPToSimOpeEngine

BOOL CCorbaSIM::handleIRFinishSimOpeEngine(CORBA::Long _ir_id)
{
	CString msg;
	bool bres;

	//1 Convert CORBA obj into SIM Objects.  Any exception in conversion, return Failure to IFM 
	try{
		long longIRID=_ir_id;		
		msg.Format("  IRID=%ld finished",longIRID);
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","handleIRFinishSimOpeEngine",msg);
		//Quickly add , else CORBA will wait
		bres=((CSIMOpeEngine*)AfxGetApp())->updateIRIPQueueWhenIRFinish(longIRID);
	}
	catch(exception &e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::DBG,"CCorbaSIM","handleIRFinishSimOpeEngine",msg);
		return FALSE;
	}
	return bres;  //IMPORTANT - must return asap bcos DEM still watiting for reply
}//end handleIRFinishSimOpeEngine