// SIMOpeEngine.cpp: implementation of the CSIMOpeEngine class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "SIMOpeEngine.h"
#include "SimIR.h"
#include "SimIP.h"
#include "SimPty.h"
#include "CorbaSIM.h" 
#include "IPAction.h" 
//#include "GetExt.h" //Include this header if calling functions from DLL
#include <afxsock.h> //For CSocket
#include <afxtempl.h> //For CMap,CList
#include "SocketServer.h" 
#include "SocketReceiver.h" 
#include "GlideSite.h" 
#include "DBConnect.h" 
#include "Math.h" 
#include <vector>
#include "LinkData.h" 
#include "EngineControl.h" 

#include <direct.h>  //for _getcwd
#include <stdlib.h> //for _getcwd
#include <stdio.h> //for _getcwd

using std::vector;


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Static variables
//////////////////////////////////////////////////////////////////////
CCorbaSIM CSIMOpeEngine::corbaSIM;
CSimRequest CSIMOpeEngine::simRequest;
CEngineControl* CSIMOpeEngine::pEngineControl;
bool CSIMOpeEngine::isMainThreadTerminated;
bool CSIMOpeEngine::isPrevPSSJobComplete=true;
bool CSIMOpeEngine::isPrevSSSJobComplete=true;
bool CSIMOpeEngine::isCorbaStopped;
bool CSIMOpeEngine::isODMatchComplete=true;
bool CSIMOpeEngine::isSSSReloaded=false;

//-------Socket but no longer used
CMap <int,int,CSocketReceiver,CSocketReceiver&> CSIMOpeEngine::socketMap(1);
//CSocketServer CSIMOpeEngine::sockPriServer;  //unused
//CSocketServer CSIMOpeEngine::sockSecServer;  //unused

CSocketClient CSIMOpeEngine::sockClientOPEForODM;  //Socket Client to send OD Match requests and receive best matched OD ID from AIMSUN OD Matcher
CSocketClient CSIMOpeEngine::sockClientOPEForOSE;  //Socket Client to send requests and receive ack from OpeSecEngine
CSocketClient CSIMOpeEngine::sockClientOPEForOSEReload;  //Socket Client to send requests and receive ack from OpeSecEngine

int CSIMOpeEngine::ctrRunPSS;
int CSIMOpeEngine::ctrRunSSS;

//////////////////////////////////////////////////////////////////////
// Global Variables
//////////////////////////////////////////////////////////////////////
//CSocketReceiver sockPriReceiver;  //Old design used to receive data from AIMSUN API at PSS, Not required now
//CSocketReceiver sockSecReceiver;  //Old design used to receive data from AIMSUN API at SSS, Not required now
CSocketReceiver sockODReceiver; //Socket receiver at OpePriEngine to receive matched OD ID from AIMSUN 
int CONNECT_ODM_RETRYSEC=10000;
int CONNECT_SSSSOCKET_RETRYSEC=10000;
int NUM_ODMCONNECT_RETRY=3;
int NUM_SSSSOCKET_RETRY=9999;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
CSIMOpeEngine::CSIMOpeEngine()
{
	CString msg;
	try{		
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","constructor","Called");
		
		//[A] Set general paramter, and Init Buffers
		initBuffer();

		//SimHo 20051117 Change design: Start AIMSUN & connect on the fly
		//Method 1: Start AIMSUN only onceand hold it there, however this will lock up 1 license
		//[B] Start OD Matcher(to wait for requests) first. Take some to start up so do 1st
/*		if(CSimPty::getProperty("isODMatcherUsed")=="true"){
			startODMatcher();
		}*/

		//[C] Start Corba To wait for DEM data
		bool bres=startCorba();
		if(bres==true) isCorbaStopped=false;

		//[D] IMPORTANT - Change in design, not using sockets to talk to AIMSUN API SimHo 15052005
		//Start socket server to handle AIMSUN clients
/*		sockPriServer.startSocketServer(CSimPty::SOCK_PRIPORT); 
		sockSecServer.startSocketServer(CSimPty::SOCK_SECPORT); */

		//Change in design.  Client started and connect on the fly, so do not connect at the start
		//[D] SimHo 20050901. Start a Client to connect to SSS, SSS should be started first	
/*		if(CSimPty::getProperty("isUseSocketForSSS")=="true"){
			sockClientOPEForOSE.startSocketClient();
			BOOL bres3=connectToSSSSocketServer();  //This method has retries in case SSS not started yet
			if(bres3==FALSE)	{
				throw new exception("Unable to connect to SSS Socket Server ");
			}
		}*/

		//SimHo 20051117 Change design: Start AIMSUN & connect on the fly
		//[E] Method 1: AIMSUN always open for OD Matching. Not gd cos will lock up 1 license
/*		if(CSimPty::getProperty("isODMatcherUsed")=="true"){
			sockClientOPEForODM.startSocketClient();  //will throw exception if cannot start
			BOOL bres2=connectToODMatcher();  //This method will perform retries
			//If sucessfully connected
			if(bres2==TRUE)	{
				sendInitToODMatcher(); //this will set DB pwd etc
				sendCacheToODMatcher(CSimPty::OD_WEATHER_SUNNY); //this will load all Sunny and matrices corresponding to today into memory first
			}
		}*/

		//[F] METHOD 1
		//Start thread to control Hourly update OD, Signal Timings,ERP Charges, etc
		//The thread also control every 15 min call PSS and SSS alternatively
		startMainThread();
		
		//[F] METHOD 2. Not using this method anymore
		//Start Timer to call PSS and SSS
//		startTimerProcess(); 
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","constructor",e.what());
	}
}//end constructor

CSIMOpeEngine::~CSIMOpeEngine()
{
}


void CSIMOpeEngine::initBuffer()
{
	try{		
		CTime curTime=CTime::GetCurrentTime();
		int curDayCatHr=pEngineControl->deriveCatAndHourOfDay(curTime);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","initBuffer","Called");

		//[1] Set general paramter, and Init Buffers 
		if(pEngineControl==NULL){
			pEngineControl=new CEngineControl();
		}
		pEngineControl->clearBuffers();

		//[2] Request Param
		simRequest.setReqType(CSimPty::REQ_PDT);
		simRequest.setRange(CSimPty::NA_REQ_RANGE);  //Not relevant to PDT
		simRequest.setStatisticsIntervalInSec(CSimPty::SIM_DURSEC);  //IMPORTANT - for PDT, we only want to collect stats at the end of the sim period
		simRequest.setDetectionIntervalInSec(0); //No need to collect detection data for PDT

		//[3] Get GLIDE sites that require signal modelling
		pEngineControl->loadGlideSiteFromFile();
		pEngineControl->loadSiteRegionFromDB();
		//get offset from Files (for 4 time periods, 3 Cat)
		pEngineControl->loadOffsetFromFile();
		//Get Signal Timing.  Clears buffer b4 loading
		pEngineControl->loadSitePlanStatusFromDB(curDayCatHr); //Need to do at init so buffer is not empty

		//[4] Get VMS Action Map and values
		pEngineControl->loadSimActionMapFromDB();
		pEngineControl->loadSimActionValueFromDB();

		//[5] ERP timing
		pEngineControl->loadSimErpLocFromDB();
		//IMPORTANT - loads all rates into buffer. What to send decide at writeERPToFile
		pEngineControl->loadErpRateFromDB(); 

		//[6] Eway Linkage
		pEngineControl->loadEwayKmLinkMappingFromDB();

		//[7] persistency IRIP.  Better to be last, need simactionmap data
		if(CSimPty::getProperty("isIRIPPersistent")=="true"){
			pEngineControl->loadIRFromDB();
			pEngineControl->loadIPFromDB();
		}

		//[8] Mapping btw det and link.  To detemine links are used for OD Match
		if(CSimPty::getProperty("isODMatcherUsed")=="test"){
			pEngineControl->loadLinkIDForODMatchFromFile(CSimPty::FN_DETLINKMAP);
		}
		if(CSimPty::getProperty("isODMatcherUsed")=="true"){
			pEngineControl->loadLinkIDForODMatchFromFile(CSimPty::FN_DETLINKMAP);

			CTimeSpan offset_linkdb(0,0,CSimPty::OFFSET_LINKDB, 0);//must offset bcos TIH needs time to store all the link data in
			CTimeSpan ts_linkdataint(0,0,CSimPty::LINKUPDATE_FREQMIN, 0);//interval of link data for OD matching, e.g. every 15 minutes
			CTime lkdataEndTime=curTime-offset_linkdb;
			CTime lkdataStartTime=lkdataEndTime-ts_linkdataint;
			int numLkUpdateInterval=CSimPty::SIM_DURSEC/(CSimPty::LINKUPDATE_FREQMIN*60);
			int timeIndex=numLkUpdateInterval;
			for(int t=0;t<numLkUpdateInterval;t++){
				pEngineControl->loadHistLinkDataFromDB(lkdataStartTime,lkdataEndTime);
				pEngineControl->insertMatrixCurDataToDB(timeIndex);
				lkdataEndTime=lkdataStartTime;  //move back
				lkdataStartTime=lkdataEndTime-ts_linkdataint;
				--timeIndex;
			}
		}//end isODMatcherUsed=true

	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","initBuffer",e.what());
	}
}//end initBuffer

void CSIMOpeEngine::terminateEngine(int reason)
{
	CString msg;
	try{
		TRACE("[DBG][CSIMOpeEngine][terminateEngine] Called\n");
//		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","terminateEngine","Called");

		//[1] Kill OD Matcher if AIMSUN is opened for OD Matching
		if(CSimPty::getProperty("isODMatcherUsed")=="true" && isODMatchComplete==false){
			sendKillToODMatcher();
			//Have to close socket client if connecting on the fly.  Else the next connection will have problems
			sockClientOPEForODM.closeSocketConn();
		}

		//[2] IMPORTANT -  Stop Main thread
		isMainThreadTerminated=true;

		//[3] IMPORTANT - Do not call this method bcos unknown exception thrown
		//App will call destructor automatically if onexit.  if chg of env then need to call explicitly
//		if(reason==CSimPty::TERM_ENV)
//			isCorbaStopped=stopCorba();
//		if(isCorbaStopped==true) TRACE("stopCorba: ok");

		//[4] Stop EngineControl
		pEngineControl->endDBConnect();
		pEngineControl->clearBuffers();
		delete pEngineControl; //prevent mem leak

	}
	catch(exception &e){
		msg.Format("[ERR][CSIMOpeEngine][terminateEngine] %s\n",e.what());
		TRACE(msg);
//		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","terminateEngine",e.what());
	}
	TRACE("[DBG][CSIMOpeEngine][terminateEngine] ok\n");
}//end terminateEngine


bool CSIMOpeEngine::addIRToQueue(CSimIR simir)
{
	try{
		pEngineControl->addIRToQueue(simRequest.getReqType(), &simir);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","addIRToQueue","Error encountered");
		return false;
	}
	return true;  //Immediately return else DEM will wait
}//addIRToQueue

bool CSIMOpeEngine::addIPToQueue(CSimIP simip)
{
	try{
		//[1] Convert from IP Cmds to AIMSUN actions.  CSimIP stores both IPCmd and Action
		pEngineControl->addIPToQueue(simRequest.getReqType(), &simip);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","addIRToQueue","Error encountered");
		return false;
	}
	return true;  //Immediately return else DEM will wait
}//addIPToQueue

bool CSIMOpeEngine::updateIRIPQueueWhenIRFinish(long IRID)
{
	try{
		pEngineControl->updateIRIPQueueWhenIRFinish(IRID);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","updateIRIPQueueWhenIRFinish","Error encountered");
		return false;
	}
	return true;  //Immediately return else DEM will wait
}//end updateIRIPQueueWhenIRFinish

bool CSIMOpeEngine::startCorba()
{
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startCorba","Start SIM Corba Server to listen to data from DEM ...");
	bool bres=corbaSIM.launchServerForDEM();
	return bres;
}//startCorba

bool CSIMOpeEngine::stopCorba()
{
	bool bres=false;
	try{
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","stopCorba","Stop SIM Corba Server to listen to data from DEM ...");
		bres=corbaSIM.stopServerForDEM();
	}
	catch(exception &e){
		bres=false;
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","stopCorba",e.what());
	}
	return bres;
}//stopCorba

bool CSIMOpeEngine::pauseEngine(int reason)
{
	bool isPauseOk=true;
	CString msg;
	try{
		if(reason==CSimPty::RELOAD_NS)
			msg.Format("#################### pauseEngine DueNSDown ####################");
		else if(reason==CSimPty::RELOAD_PTY)
			msg.Format("#################### pauseEngine DuePtyFile ####################");
		else if(reason==CSimPty::RELOAD_PWD)
			msg.Format("#################### pauseEngine DuePwdChange ####################");
		else if(reason==CSimPty::RELOAD_FTP)
			msg.Format("#################### pauseEngine DueFTP ####################");
		else if(reason==CSimPty::RELOAD_DAILY)
			msg.Format("#################### pauseEngine DueDailyReload ####################");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","pauseEngine",msg);

		//[1] Must stop Corba so that DEM cannot send anything over
		if(reason==CSimPty::RELOAD_NS || reason==CSimPty::RELOAD_PTY){
			isCorbaStopped=stopCorba(); 
		}

		//[2] Stop DB Connect
		if(reason==CSimPty::RELOAD_PWD){
			pEngineControl->endDBConnect();
		}

		if(reason==CSimPty::RELOAD_FTP){
			if(isPrevPSSJobComplete==false){
				isPauseOk=false; //Cannot pause now cos still got job running
			}
		}

		if(isPauseOk==true){
			//[3] IMPORTANT  Once buffer contents not accurate, we shld stop simulation by setting unknown port
			//Reset port later when NS ok, then jobs can continue to be sent
			CSimPty::setCurrentPort(CSimPty::NA_SOCKPORT); //unknown port
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","pauseEngine","#################### Completed ####################");
		}

	}
	catch(...){
		isPauseOk=false;
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","pauseEngine","Error encountered");
	}	
	return isPauseOk;
}//pauseEngine


void CSIMOpeEngine::restartEngine(int reason){
	CString msg;
	CTime curTime=CTime::GetCurrentTime();
	try{
		if(reason==CSimPty::RELOAD_NS)
			msg.Format("#################### restartEngine DueNSDown ####################");
		else if(reason==CSimPty::RELOAD_PTY)
			msg.Format("#################### restartEngine DuePtyFile ####################");
		else if(reason==CSimPty::RELOAD_PWD)
			msg.Format("#################### restartEngine DuePwdChange ####################");
		else if(reason==CSimPty::RELOAD_FTP)
			msg.Format("#################### restartEngine DueFTP ####################");
		else if(reason==CSimPty::RELOAD_DAILY)
			msg.Format("#################### restartEngine DueDailyReload ####################");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","restartEngine",msg);

		
		//If really pEngineControl is down, need to restart, but should not be
		if(pEngineControl==NULL){
			pEngineControl=new CEngineControl();
			CLogger::writeLog(CLogger::WARN,"CSIMOpeEngine","restartEngine","EngineControl was down although Engine is not terminated");
		}
		//IMPORTANT - DO NOT clear bcos engine was only paused not terminated
//		pEngineControl->clearBuffers();
		
		//[1] Better to do this first.  Then restart job bcos CORBA got to be ready.  This will hold the rest of the tasks till ok
		//if(reason==CSimPty::RELOAD_NS || reason==CSimPty::RELOAD_PTY){
		if(isCorbaStopped==true){
			bool isStartOk=startCorba();
			if(isStartOk==true) isCorbaStopped=false;
		}

		//[2] Check which machine was processing the job b4 pausing engine. If known, restart to the other machine
		int prevPort=CSimPty::getPreviousPort(); //Before pausing
		if(prevPort==CSimPty::SOCK_PRIPORT){
			CSimPty::setCurrentPort(CSimPty::SOCK_PRIPORT); //Must set back to before pausing so that next job is sent to another server
		}
		else if(prevPort==CSimPty::SOCK_SECPORT){
			CSimPty::setCurrentPort(CSimPty::SOCK_SECPORT);
		}
		else{//Unknown port
			CSimPty::setCurrentPort(CSimPty::SOCK_SECPORT); //so that  start off with PSS
		}

		//[3] IMPORTANT - need to restart DB Connect
		if(reason==CSimPty::RELOAD_PWD){
			pEngineControl->startDBConnect();
		}

		//SimHo 20051117 Change design: Start AIMSUN & connect on the fly
		//[3] Restart AIMSUN daily which handles OD Matching. Helps to restart Socket Server this way too
/*		if(reason==CSimPty::RELOAD_DAILY){
			if(CSimPty::getProperty("isODMatcherUsed")=="true"){
				startODMatcher(); //this will restart socket server inside AIMSUN as well
			}
		}*/

		//[4] Request Param.  SIM_DURSEC could change with pty file
		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			simRequest.setReqType(CSimPty::REQ_PDT);
			simRequest.setRange(CSimPty::NA_REQ_RANGE);  //Not relevant to PDT
			simRequest.setStatisticsIntervalInSec(CSimPty::SIM_DURSEC);  //IMPORTANT - for PDT, we only want to collect stats at the end of the sim period
			simRequest.setDetectionIntervalInSec(0); //No need to collect detection data for PDT
		}

		//[5] Get GLIDE sites that require signal modelling. signal file path may have changed
		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			int curDayCatHr=pEngineControl->deriveCatAndHourOfDay(curTime);
			pEngineControl->loadGlideSiteFromFile();
			pEngineControl->loadSiteRegionFromDB();
			//get offset from Files (for 4 time periods, 3 Cat)
			pEngineControl->loadOffsetFromFile();
			//Get Signal Timing.  Clears buffer b4 loading
			pEngineControl->loadSitePlanStatusFromDB(curDayCatHr); 
		}

		//[6] Get VMS Action Map and values.  
		//Actually need not redo cos not affected by pty file but for full reload triggered by user do
		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			pEngineControl->loadSimActionMapFromDB();
			pEngineControl->loadSimActionValueFromDB();
		}

		//[7] ERP timing.  VOT values may have changed in pty file
		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			pEngineControl->loadSimErpLocFromDB();
			pEngineControl->loadErpRateFromDB();
		}

		//[8] Eway Linkage.  For user triggered full reload
		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			pEngineControl->loadEwayKmLinkMappingFromDB();
		}



		//[9] persistency IRIP.  No need reload cos DB may not be accurate as well if NS down
		//IR and IP buffer should be ok
//		if(CSimPty::getProperty("isIRIPPersistent")=="true"){
//			pEngineControl->loadIRFromDB();
//			pEngineControl->loadIPFromDB();
//		}

		//[10] Mapping btw det and link.  To detemine links are used for OD Match
		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			if(CSimPty::getProperty("isODMatcherUsed")=="true"){
				pEngineControl->loadLinkIDForODMatchFromFile(CSimPty::FN_DETLINKMAP);
				//[1] Get past 4 time interval's data
				CTimeSpan offset_linkdb(0,0,CSimPty::OFFSET_LINKDB, 0);//must offset bcos TIH needs time to store all the link data in
				CTimeSpan ts_linkdataint(0,0,CSimPty::LINKUPDATE_FREQMIN, 0);//interval of link data for OD matching, e.g. every 15 minutes
				CTime lkdataEndTime=curTime-offset_linkdb;
				CTime lkdataStartTime=lkdataEndTime-ts_linkdataint;
				int numLkUpdateInterval=60/CSimPty::LINKUPDATE_FREQMIN;
				int timeIndex=numLkUpdateInterval;
				for(int t=0;t<numLkUpdateInterval;t++){
					pEngineControl->loadHistLinkDataFromDB(lkdataStartTime,lkdataEndTime);
					pEngineControl->insertMatrixCurDataToDB(timeIndex);
					lkdataEndTime=lkdataStartTime;  //move back
					lkdataStartTime=lkdataEndTime-ts_linkdataint;
					--timeIndex;
				}
			}//isODMatcherUsed		
		}
		
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","restartEngine","#################### Completed ####################");
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","restartEngine",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","restartEngine","Unknown exception");
	}

}//end restartEngine

/*
//METHOD 2: Start Timer Using Standard Function Call (SetTimer)
void CSIMOpeEngine::startTimerProcess()
{
	CString msg;
	SetTimer(NULL, CSimPty::TIMERID, CSimPty::SIM_FREQMIN*60000, MyTimerProc); //Millisec
	msg.Format("Timer with ID=%d sucessfully started, TimeInterval=%d min ...",CSimPty::TIMERID,(CSimPty::SIM_FREQMIN));
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startTimerProcess",msg);
}//startTimerProcess*/

/*
//METHOD 2:   Define thread process to work with the Timer
//IMPORTANT - all functions called within this CALLBACK method will have blocking capability
//Means cannot proceed to nxt line of code till process is completed
VOID CALLBACK CSIMOpeEngine::MyTimerProc(HWND hwnd, UINT uMsg,UINT uIDEvent, DWORD dwTime)
{
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","MyTimerProc","++++++++++++++++++  Enter Thread ++++++++++++++++++ ");
	BOOL bres=FALSE;

	try{
		//Call AIMSUN & accept socket connection there.  Must have alternate behaviour here
		if(CURRENT_PORT==CSimPty::SOCK_SECPORT){
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","MyTimerProc","Run at PSS");
			setCurrentPort(CSimPty::SOCK_PRIPORT);
			bres=startAIMSUN(CSimPty::SOCK_PRIPORT);
		}
		else if(CURRENT_PORT==CSimPty::SOCK_PRIPORT){
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","MyTimerProc","Run at SSS");
			setCurrentPort(CSimPty::SOCK_SECPORT);
			bres=startAIMSUN(CSimPty::SOCK_SECPORT);
		}
		else{
			msg.Format("Unknown Current Port=%s",CURRENT_PORT);
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","MyTimerProc",msg);
		}
	}
	catch(exception &e)
	{
		msg.Format("Error with thread process: %s......",e.what());
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","MyTimerProc",msg);
	}
	catch(...)
	{
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","MyTimerProc","Error with thread process");
	}

	//Regardless of whether request is handled sucessfully.  But not necessary yet
	//[3] Remove socket connection
/*	if(CURRENT_PORT==CSimPty::SOCK_PRIPORT){
		socketMap.RemoveKey(CSimPty::SOCK_PRIPORT);
		msg.Format("Remove PSS socket from SocketMap, Num of connected socket=%d",socketMap.GetCount());
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","MyTimerProc",msg);
	}
	else if(CURRENT_PORT==CSimPty::SOCK_SECPORT){
		socketMap.RemoveKey(CSimPty::SOCK_SECPORT);
		msg.Format("Remove SSS socket from SocketMap, Num of connected socket=%d",socketMap.GetCount());
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","MyTimerProc",msg);
	}*/
//	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","MyTimerProc","++++++++++++++++++  Exit Thread ++++++++++++++++++ ");
//}//MyTimerProc

/*
//METHOD 2
void CSIMOpeEngine::stopTimerProcess()
{
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","stopTimerProcess","Called ...");
	KillTimer(NULL,CSimPty::TIMERID);
}*/


//Use Standard Process Call (CreateProcess) to call AIMSUN NG
//Then connect to socket started by DLL
BOOL CSIMOpeEngine::startAIMSUN(int sockPORT)
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on AIMSUN home dir
	CString networkdir="";
	int index=0;

	try{
		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle		= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength				= sizeof(sec_attrib);

		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
		//sprintf(cur_dir,"%s", CSimPty::FN_AIMSUN); //set to be ntwk specific so that Python script is generic
	
		//2a For PSS
		if(sockPORT==CSimPty::SOCK_PRIPORT){//combine path and cmd
			//IMPORTANT This will specify the current dir for the python script
			sprintf(cur_dir,"%s", CSimPty::FD_PRI_NETWKDIR);  

			//2a1 use python script if call angserver.exe
			if(CSimPty::FN_OPEPRI_CMD.Find("angserver")>=0){
				sprintf(command,"%s\\\\%s -script %s\\\\%s", CSimPty::FN_AIMSUN,CSimPty::FN_OPEPRI_CMD, 
					CSimPty::FD_PRI_NETWKDIR,CSimPty::FN_OPEPRI_PY);
			}
			//2a2 Use GUI
			else{
				sprintf(command,"%s\\%s %s\\%s", CSimPty::FN_AIMSUN,CSimPty::FN_OPEPRI_CMD,
					CSimPty::FD_PRI_NETWKDIR,CSimPty::NETWORKNAME);
			}
		}//PSS
		//2b For SSS
		else if(sockPORT==CSimPty::SOCK_SECPORT){
			//IMPORTANT This will specify the current dir for the python script
			sprintf(cur_dir,"%s", CSimPty::FD_SEC_NETWKDIR);

			//2b1 IMPORTANT - SSS python script is located at PSS PriNetwork folder
			if(CSimPty::FN_OPEPRI_CMD.Find("angdirectclient")>=0){
				sprintf(command,"%s\\%s -nogui -server %s:%d -script  %s\\%s",
					CSimPty::FN_AIMSUN,CSimPty::FN_OPESEC_CMD,
					CSimPty::SSS_ADD,CSimPty::SOCK_ANGSERVERPORT,
					CSimPty::FD_PRI_NETWKDIR,CSimPty::FN_OPESEC_PY); 
			}
			//2b2 Direct launch angserver for SSS job. This should not be called at PSS
			else if(CSimPty::FN_OPEPRI_CMD.Find("angserver")>=0){
				sprintf(command,"%s\\\\%s -script %s\\\\%s", CSimPty::FN_AIMSUN,
					CSimPty::FN_OPESEC_CMD,CSimPty::FD_SEC_NETWKDIR,CSimPty::FN_OPESEC_PY);
				msg.Format("Wrong Cmd Called: %s",command);
				throw new exception(msg);			
			}
			//2b3 Use GUI
			else{
				sprintf(command,"%s\\%s %s\\%s", CSimPty::FN_AIMSUN,CSimPty::FN_OPESEC_CMD,
					CSimPty::FD_SEC_NETWKDIR,CSimPty::NETWORKNAME);
			}
		}//SSS
	
		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startAIMSUN",msg);
		msg.Format("Set  cur_dir=%s",cur_dir);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startAIMSUN",msg);
		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir,					// pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		//METHOD 1:  If not called within Timer, no blocking behaviour.  Automatic call onAccept(), onReceive()
		if(sockPORT==CSimPty::SOCK_PRIPORT){//combine path and cmd
			msg.Format("## [D] Waiting for AIMSUN to finish PSS Job=%d......",simRequest.getReqCtr());
		}
		else if(sockPORT==CSimPty::SOCK_SECPORT){
			msg.Format("## [D] Waiting for AIMSUN to finish SSS Job=%d......",simRequest.getReqCtr());
		}
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startAIMSUN",msg);
		CTime jobStartTime=CTime::GetCurrentTime();
		// CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","getJobStartTime",jobStartTime);

		//METHOD 2 Timer Process got Blocking ability. Then must call Accept Socket here
/*		if(sockPORT==CSimPty::SOCK_PRIPORT){
			//4a Accept Client Connection
			sockPriServer.acceptSocketConn(&sockPriReceiver);
			socketMap.SetAt(CSimPty::SOCK_PRIPORT,sockPriReceiver);
			msg.Format("Add to SocketMap, Key=%d, NumSockets=%d",CSimPty::SOCK_PRIPORT,socketMap.GetCount());
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startAIMSUN",msg);
			//4b Send data to AIMSUN
			sendInputDataToAIMSUN(&sockPriReceiver,sockPORT);
			//4c Receive results from AIMSUN. Not very necessary cos AIMSUN should write directly to DB
			processResultsFromAIMSUN(&sockPriReceiver);
		}
		else if(sockPORT==CSimPty::SOCK_SECPORT){
			sockSecServer.acceptSocketConn(&sockSecReceiver);
			socketMap.SetAt(CSimPty::SOCK_SECPORT,sockSecReceiver);
			msg.Format("Add to SocketMap, Key=%d, NumSockets=%d",CSimPty::SOCK_SECPORT,socketMap.GetCount());
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startAIMSUN",msg);
			sendInputDataToAIMSUN(&sockSecReceiver,sockPORT);
			//4c Receive results from AIMSUN. Not very necessary cos AIMSUN should write directly to DB
			processResultsFromAIMSUN(&sockSecReceiver);
		}*/

		//[5] Must Wait for AIMSUN to close before proceeding
		int timeout=CSimPty::SIM_DURSEC*1000; //change to millised
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","getTimeOut",timeout);
		WaitForSingleObject(m_hProcess, timeout);
		//5a Check the duration of the job
		CTime jobEndTime=CTime::GetCurrentTime();
		// CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","getJobEndTime",jobEndTime);
		CTimeSpan jobDuration=jobEndTime-jobStartTime;  //check time difference
		// CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","getJobDuration",jobDuration);
		int jobDurInSec=jobDuration.GetTotalSeconds();
		msg.Format("PSS Job=%d, Duration=%d secs.....",simRequest.getReqCtr(),jobDurInSec);
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startAIMSUN_111",msg);

		
		if(jobDurInSec>=(timeout/1000)){

			if(sockPORT==CSimPty::SOCK_PRIPORT){	//For PSS
				msg.Format("## [D] TIMEOUT for PSS Job=%d.....",simRequest.getReqCtr());
				CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startAIMSUN_222",msg);
				killAIMSUNAtPSS();
			}
			else{
				msg.Format("## [D] TIMEOUT for SSS Job=%d.....",simRequest.getReqCtr());
				CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startAIMSUN_333",msg);
			}
		}
		
		// else if(jobDurInSec<=60){
		else if(jobDurInSec<=60){  //Anything less than 10 sec should be error
			if(sockPORT==CSimPty::SOCK_PRIPORT){	//For PSS

				msg.Format("## [D] TOO FAST AIMSUN did not run for PSS Job=%d......",simRequest.getReqCtr());
				CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startAIMSUN_444",msg);
				killAIMSUNAtPSS();
			}
			else{
				msg.Format("## [D] TOO FAST AIMSUN did not run for SSS Job=%d......",simRequest.getReqCtr());
				CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startAIMSUN_555",msg);
			}
		}
		else{
			if(sockPORT==CSimPty::SOCK_PRIPORT){//combine path and cmd
				msg.Format("## [D] AIMSUN finished PSS Job=%d......",simRequest.getReqCtr());
			}
			else if(sockPORT==CSimPty::SOCK_SECPORT){
				msg.Format("## [D] AIMSUN finished SSS Job=%d......",simRequest.getReqCtr());
			}
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startAIMSUN",msg);
		}

	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startAIMSUN_666",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startAIMSUN_777","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//startAIMSUN()

//IMPORTANT - This AIMSUN is started solely to perform OD Matching
BOOL CSIMOpeEngine::startODMatcher()
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on AIMSUN home dir

	try{
		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle		= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength				= sizeof(sec_attrib);

		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
		//IMPORTANT - This AIMSUN is started solely to perform OD Matching.  The PORT is different from a normal AIMSUN to run replication
		sprintf(cur_dir,"%s", CSimPty::FN_AIMSUN); //This will specify the current dir to execute the command
		sprintf(command,"%s\\%s -app -port %d", CSimPty::FN_AIMSUN,CSimPty::FN_OPEPRI_CMD, 
			CSimPty::SOCK_ODPORT);

		//IMPORTANT - if want to use more than 1 thread
//		sprintf(command,"%s\\%s -app -port %d -odmthn 2", CSimPty::FN_AIMSUN,CSimPty::FN_OPEPRI_CMD, 
//			CSimPty::SOCK_ODPORT);

		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startODMatcher",msg);
		msg.Format("cur_dir=%s",cur_dir);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startODMatcher",msg);


		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir,					// pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		//METHOD 1:  If not called within Timer, no blocking behaviour
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startODMatcher","Starting AIMSUN to wait for OD Match requests .....");

		//IMPORTANT - Cannot wait must proceed
		//[5] Must Wait for AIMSUN to close before proceeding
//		int timeout=CSimPty::SIM_DURSEC*1000; //, change to millised
//		WaitForSingleObject(m_hProcess, timeout);
//		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startODMatcher","AIMSUN finished matching OD .... ");
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startODMatcher",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startODMatcher","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//startODMatcher()


//REMOVE later Socket no longer used. Also AIMSUN should directly store results into SECTSTA in DB
//METHOD 2: Called from startAIMSUN() bcos there is blocking capability
/*void CSIMOpeEngine::processResultsFromAIMSUN(CSocketReceiver *sockRecv)
{
	CString msg;
	sockRecv->receiveDataViaSocket();  
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","processResultsFromAIMSUN",msg);
}//processResultsFromAIMSUN*/

void CSIMOpeEngine::processResultsFromODMatcher(CString receivedMsg)
{
	CString msg;
	char seps[]   = "\"";  //Use " as separator
	char *token;
	char *strInput;

	CString actionStr="";
	CString taskID="";  //contains the Zone and veh type
	int vehType=CSimPty::VEH_ALL;
	int zoneID=CSimPty::NA_ZONEID;
	int matrixID=0;
	float statisticalIndex=0.0;

	try{
//		TRACE(receivedMsg);
		//[1] - Tokenize
		strInput=_strdup(LPCTSTR(receivedMsg));
		token = strtok(strInput, seps );  
		token = strtok( NULL, seps ); //ANG ORDER=
		for(int i=0;i<4;i++){
			if(i==0) actionStr=LPCTSTR(token); //ODMatcher::result
			else if(i==1) taskID=token; 
			else if(i==2) matrixID=atoi(token); 
			else if(i==3) statisticalIndex=atof(token); 
			token = strtok( NULL, seps ); //Get closing "
			token = strtok( NULL, seps ); //get next token
		}//run thru all tokens
		free(strInput);

		if(statisticalIndex>=CSimPty::OD_MIN_SI){
			msg.Format("Msg=%s, TaskID=%s, MatrixID=%d, StatisticalIndex=%g",actionStr,taskID,matrixID,statisticalIndex);
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","processResultsFromODMatcher",msg);
			//IMPORTANT- need to decide which zone here
			if(taskID.GetLength()==2){
				zoneID=atoi(taskID.Mid(0,1));
				vehType=atoi(taskID.Mid(1,1));
			}
			else if(taskID.GetLength()==1){ //only got vehicle type
				zoneID=0; //Means Island
				vehType=atoi(taskID.Mid(0,1));
			}
			else{
				throw exception("Unable to decipher Zone ID and Vehtype from TaskID, Cannot use Matched OD");
			}
			simRequest.setMatchedODToList(zoneID,vehType,matrixID);
		}
		else{//Not statistically ok, cannot use Matrix
			msg.Format("Msg=%s, TaskID=%s, MatrixID=%d, StatisticalIndex=%g < Minimum=%g. Not using matrix",actionStr,taskID,matrixID,statisticalIndex,CSimPty::OD_MIN_SI);
			CLogger::writeLog(CLogger::WARN,"CSIMOpeEngine","processResultsFromODMatcher",msg);
		}
		//IMPORTANT - DO NOT Close Socket here cos you may receive results multiple times for different veh types
		//Meaning you can't be sure when to close the connection
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","processResultsFromODMatcher",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","processResultsFromODMatcher","Error encountered");
	}
}//processResultsFromODMatcher

//REMOVE later Socket no longer used. Also AIMSUN should directly store results into SECTSTA in DB
void CSIMOpeEngine::processResultsFromAIMSUN(CString receivedMsg)
{
	CString msg;
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","processResultsFromAIMSUN",receivedMsg);
}//processResultsFromAIMSUN

//Called when sockClientOPEForOSE::OnReceive
void CSIMOpeEngine::processJobCompleteFromSSS(CString receivedMsg)
{
	CString msg;
	char seps[]   = "=,";
	char *token;
	char *strInput;
	int reqID=0;
	int reqCtr=0;
	try{
		//REQ=8002,11,PDT,20060905,86161,20060906,3361,3600,0,Completed
		//[1] tokenize the msg
		strInput=_strdup(LPCTSTR(receivedMsg));
		token = strtok(strInput, seps);  //Header=REQ
		for(int i=0;i<3;i++){
//			TRACE("i=%d  %s\n",i,token);
			if(i==1) reqID=atoi(token); //get ReqID
			else if(i==2) reqCtr=atoi(token); 
			token = strtok( NULL, seps ); //get next token
		}//run thru all tokens
		free(strInput);

		msg.Format("## [D] AIMSUN finished SSS Job=%d, closing socket client connection ......",reqCtr);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","processJobCompleteFromSSS",msg);
		isPrevSSSJobComplete=true;  //must reset else nxt job won't continue
		//After getting data, close connection. Reconnect at next job
		sockClientOPEForOSE.closeSocketConn();
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","processJobCompleteFromSSS",e.what());
	}	
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","processJobCompleteFromSSS","Unknown error");
	}
}//processJobCompleteFromSSS

//REMOVE later Socket no longer used
//METHOD 2: Called from startAIMSUN() bcos there is blocking capability
//Format and Send Simulation input e.g. IR, IP, OD matrix to AIMSUN
/*void CSIMOpeEngine::sendInputDataToAIMSUN(CSocketReceiver *sockRecv)
{
	CString msg;
	CString strIRIPbuffer;				
	CString strbuffer;				
	try{
		//[1] Process Run param to AIMSUN format (REQ, reqID, reqType, SDate,STime,EDate,ETime,Duration,Range,NumIR,NumIP)
		CString csSockAddr;
		UINT reqID;  //Use the SockPort as the Request ID
		sockRecv->GetSockName(csSockAddr, reqID);
		CTime startct=CTime::GetCurrentTime(); //get start of hour
		CTimeSpan ts(0,0,0,CSimPty::SIM_DURSEC);//get duration in sec & into TimeSpan format
		CTime endct(startct);
		endct+=ts;//Add duration to end time
		int simStartdate=startct.GetYear()*10000+startct.GetMonth()*100+startct.GetDay(); //AIMSUN needs it in absolute seconds
		int simEnddate=endct.GetYear()*10000+endct.GetMonth()*100+endct.GetDay();
		int simStarttime=startct.GetHour()*3600+startct.GetMinute()*60+startct.GetSecond(); //AIMSUN needs it in absolute seconds
		int simEndtime=endct.GetHour()*3600+endct.GetMinute()*60+endct.GetSecond();
		int simDuration=CSimPty::SIM_DURSEC; //in sec
		int numIR=0;  //not the actual num of IR in sim_IRQueue. bcos IR with>1lane blocked will be split into separate IR
		int numIPActions=0;

		//[2]Process IR to AIMSUN Format
		CArray<int, int> vtr_LanesBlk;
		CString strlaneblk;
		int lanenum;
		CSimIR simir;
		long keyIRID;
		POSITION pos;
		if(sim_IRQueue.GetCount()>0){
			pos=sim_IRQueue.GetStartPosition();
			for(int i=0;i<sim_IRQueue.GetCount();i++){
				sim_IRQueue.GetNextAssoc(pos,keyIRID,simir);

				//2a Lane blockage
				strlaneblk=simir.getLaneBlockage();
				for(int m=5;m<strlaneblk.GetLength();m++){ //omit shoulder first
					if(strlaneblk[m]==CSimPty::IR_LANE_EVENT || strlaneblk[m]==CSimPty::IR_LANE_CLOSED_LTA || strlaneblk[m]==CSimPty::IR_LANE_CLOSED_EVENT){
						lanenum=strlaneblk.GetLength()-m;
						vtr_LanesBlk.Add(lanenum);
//						TRACE("Lane blocked=%d\n",lanenum);
					}
				}//run thru all links
				//2b IR StartTime & Duration
				startct=simir.getStartCTime(); //Simulation Start Time - change to sec
				endct=simir.getEndCTime();
				ts=endct-startct;
				int irStarttime=startct.GetHour()*3600+startct.GetMinute()*60+startct.GetSecond();
				long irDuration=ts.GetTotalSeconds(); 
				//If do not know endTime, Assume Inc will last throughout simulation duration
				if(irDuration<0) irDuration=CSimPty::SIM_DURSEC;
				float irlength =(simir.getQEndPoint()-simir.getDnPoint())*1000.0;
				if (irlength<=0) irlength=10.0; //Default inc length for Arterial Inc

				for(int n=0;n<vtr_LanesBlk.GetSize();n++){//Run thru all lanes blocked, 1 lane 1 inc
					msg.Format("IR,%ld,%ld,%d,%g,%g,%d,%d,",
							simir.getIRID(),
							simir.getDnLinkID(),
							vtr_LanesBlk.GetAt(n),
							simir.getDistToUpnode(),
							irlength,
							irStarttime,
							irDuration
						);
//					TRACE("%s\n",msg);
					strIRIPbuffer=strIRIPbuffer+msg;
					numIR++;
				}//run thru lanes
				vtr_LanesBlk.RemoveAll();
			}//run thru num of IR
		}//if num of IR in queue >0
	
		//[3] Process IP to AIMSUN Format
		int numCmds=0;
		CSimIP simip;
		POSITION pos2;
		if(sim_IPQueue.GetCount()>0){
			pos2=sim_IPQueue.GetStartPosition();
			for(int j=0;j<sim_IPQueue.GetCount();j++){ //IMPORTANT - run through to get All IP
				sim_IPQueue.GetNextAssoc(pos2,keyIRID,simip);
				sim_IRQueue.Lookup(keyIRID,simir);  //find the corresponding IR
				numCmds=simip.getNumCmds();
			
				for(int p=0;p<numCmds;p++){
					CIPCmd ipcmd=simip.getIPCmd(p);
					// Convert CmdParamList to AIMSUN Action type
					msg.Format("IP,%s,%ld,%ld,%g,%s,%g,",
							CSimPty::ACT_CHGSPD, //Action Type
							simir.getIRID(),
							simir.getDnLinkID(),
							10.0, //OUSTANDING - reduction in speed
							"NULL", //Veh types
							100.0 //Compliance Level
						);
//					TRACE("%s\n",msg);
					strIRIPbuffer=strIRIPbuffer+msg;
					numIPActions++;
				}//run thru cmds
			}//run thru IP
		}//if num of IP>0

		//Only do this at the end bcos need to count num of IR and IP
		msg.Format("REQ,%d,%s,%d,%d,%d,%d,%d,%d,%d,%d,", 
				reqID, //Same as Sock Port
				CSimPty::REQ_PDT,
				simStartdate,
				simStarttime,
				simEnddate,
				simEndtime,
				simDuration,
				0,  //Range not important
				numIR,
				numIPActions
			);
		strbuffer=msg+strIRIPbuffer;	
		msg.Format(";\0"); //Add null to end
		strbuffer=strbuffer.Left(strbuffer.GetLength()-1)+msg;

		//[4] process OD Matrix

		//[5] Send data to AIMSUN
		if(strbuffer.GetLength()<500)  //IMPORTANT - cannot TRACE when CString is too long
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInputDataToAIMSUN",strbuffer);
		else
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInputDataToAIMSUN","Not printing msg as buffer is too long for TRACE");

		sockRecv->sendDataViaSocket(strbuffer);
	}
	catch(...){
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInputDataToAIMSUN","Error encountered");
	}
}//end sendInputDataToAIMSUN*/

//METHOD 1:  Called from CSocketServer OnAccept()
//Format and Send Simulation input e.g. IR, IP, OD matrix to AIMSUN
void CSIMOpeEngine::sendInputDataToAIMSUN()
{
	CString msg;
	CString strNumBuffer,strBuffer;				
	CList<CString,LPCSTR> list_IRBuffer(1);				
	CList<CString,LPCSTR> list_IPBuffer(1);		
	int numMsg=0;

	try{
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendInputDataToAIMSUN","Method no longer used, please check codes");

/* REMOVE later Socket no longer used

		//[1] Process IR and IP into String buffer first.  
		//Bcos IR with>1lane blocked will be split into separate IR, so we won't know act num of IR or IP Actions
		formatSockMsgIR(&list_IRBuffer);
		formatSockMsgIP(&list_IPBuffer);
		//Must count num of msg sending to AIMSUN API.  1 for REQ
		numMsg=1+list_IRBuffer.GetCount()+list_IPBuffer.GetCount()+map_GlideSite.GetCount(); 
		if(vtr_LinkDataUDC.GetCount()>0){
			numMsg+=1; //For ERP
		}
		strNumBuffer.Format("%s,%d;\0",CSimPty::HDR_NUMMSG,numMsg);

		//[2] Accept the socket connection here when using METHOD 1
		if(CURRENT_PORT==CSimPty::SOCK_PRIPORT){
			//2a Accept Client Connection
			sockPriServer.acceptSocketConn(&sockPriReceiver);  //Global var
			socketMap.SetAt(CSimPty::SOCK_PRIPORT,sockPriReceiver);
			msg.Format("Add to SocketMap, Key=%d, NumSockets=%d",CSimPty::SOCK_PRIPORT,socketMap.GetCount());
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInputDataToAIMSUN",msg);
			
			//[3] Send 1st msg which says how many msg coming
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInputDataToAIMSUN",strNumBuffer);
			sockPriReceiver.sendDataViaSocket(strNumBuffer);
		}
		else if(CURRENT_PORT==CSimPty::SOCK_SECPORT){
			sockSecServer.acceptSocketConn(&sockSecReceiver); //Global var
			socketMap.SetAt(CSimPty::SOCK_SECPORT,sockSecReceiver);
			msg.Format("Add to SocketMap, Key=%d, NumSockets=%d",CSimPty::SOCK_SECPORT,socketMap.GetCount());
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInputDataToAIMSUN",msg);

			//[3] Send 1st msg which says how many msg coming
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInputDataToAIMSUN",strNumBuffer);
			sockSecReceiver.sendDataViaSocket(strNumBuffer);
		}

		//3a Req Param.  After formatting, immediately send			
		formatAndSendSockMsgReq();

		//3b Send IR. Looping 2nd time
		POSITION pos=list_IRBuffer.GetHeadPosition();
		for(int d=0;d<list_IRBuffer.GetCount();d++){
			strBuffer=list_IRBuffer.GetNext(pos);
			if(CURRENT_PORT==CSimPty::SOCK_PRIPORT)
				sockPriReceiver.sendDataViaSocket(strBuffer);
			else if(CURRENT_PORT==CSimPty::SOCK_SECPORT)
				sockSecReceiver.sendDataViaSocket(strBuffer);
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInputDataToAIMSUN",strBuffer);
		}
		//3c Send IP. Looping 2nd time
		pos=list_IPBuffer.GetHeadPosition();
		for(d=0;d<list_IPBuffer.GetCount();d++){
			strBuffer=list_IPBuffer.GetNext(pos);
			if(CURRENT_PORT==CSimPty::SOCK_PRIPORT)
				sockPriReceiver.sendDataViaSocket(strBuffer);
			else if(CURRENT_PORT==CSimPty::SOCK_SECPORT)
				sockSecReceiver.sendDataViaSocket(strBuffer);
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInputDataToAIMSUN",strBuffer);
		}

		//These msg no need to loop twice, send right after formatting
		//3d Format msg to send  Signal Timing
		//Inside method, will judge category and time period and send the corresponding offset
		formatAndSendSockMsgSignal();

		//3e Format msg to send ERP Costs
		formatAndSendSockMsgERP();

		//process OD Matrix
		//control plan for offset	*/		
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendInputDataToAIMSUN","Error encountered");
	}
}//end sendInputDataToAIMSUN

BOOL CSIMOpeEngine::connectToSSSSocketServer()
{
	CString msg;
	int numRetry=1;
	BOOL connectRes=FALSE;

	try{
		//IMPORTANT - must infinite retry.  Cos may be PSS started first before SSS can restart
		while(connectRes==FALSE && numRetry<=NUM_SSSSOCKET_RETRY){
			connectRes=sockClientOPEForOSE.connectToSocketServer(CSimPty::SSS_ADD,CSimPty::SOCK_SECPORT);
		
			if(connectRes==FALSE){
				msg.Format("Fail to connect, Num of tries=%d, Max Retries=%d",numRetry,CSimPty::NUM_CORBA_RETRY);
				CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","connectToSSSSocketServer",msg);
				++numRetry;
				Sleep(CONNECT_SSSSOCKET_RETRYSEC);
			}
		}//retry while connectRes==FALSE
	}
	catch(...){
		connectRes=FALSE;
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","connectToSSSSocketServer","Error encountered");
	}
	return connectRes;
}//end connectToSSSSocketServer

BOOL CSIMOpeEngine::connectToSSSSocketServerForReload()
{
	CString msg;
	int numRetry=1;
	BOOL connectRes=FALSE;

	try{
		//IMPORTANT - must infinite retry.  Cos may be PSS started first before SSS can restart
		while(connectRes==FALSE && numRetry<=NUM_SSSSOCKET_RETRY){
			connectRes=sockClientOPEForOSEReload.connectToSocketServer(CSimPty::SSS_ADD,CSimPty::SOCK_SECPORT);
		
			if(connectRes==FALSE){
				msg.Format("Fail to connect, Num of tries=%d, Max Retries=%d",numRetry,CSimPty::NUM_CORBA_RETRY);
				CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","connectToSSSSocketServerForReload",msg);
				++numRetry;
				Sleep(CONNECT_SSSSOCKET_RETRYSEC);
			}
		}//retry while connectRes==FALSE
	}
	catch(...){
		connectRes=FALSE;
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","connectToSSSSocketServerForReload","Error encountered");
	}
	return connectRes;
}//end connectToSSSSocketServerForReload


BOOL CSIMOpeEngine::connectToODMatcher()
{
	CString msg;
	int numRetry=1;
	BOOL connectRes=FALSE;

	try{
		while(connectRes==FALSE && numRetry<=NUM_ODMCONNECT_RETRY){
			connectRes=sockClientOPEForODM.connectToSocketServer(CSimPty::SOCK_ADD,CSimPty::SOCK_ODPORT);
		
			if(connectRes==FALSE){
				msg.Format("Fail to connect, Num of tries=%d, Max Retries=%d",numRetry,CSimPty::NUM_CORBA_RETRY);
				CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","connectToODMatcher",msg);
				++numRetry;
				Sleep(CONNECT_ODM_RETRYSEC);
			}
		}
	}
	catch(...){
		connectRes=FALSE;
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","connectToODMatcher","Error encountered");
	}
	return connectRes;
}//end connectToODMatcher

int CSIMOpeEngine::sendMatchToODMatcher(CString weather,CString season)
{
	CString msg;
	CString strBuffer;				
	CString dateFormat1="%Y-%m-%d";
	CString dateFormat2="%d/%m/%Y";
	CTime curTime=CTime::GetCurrentTime();
	CString eventdesc=CSimPty::OD_EVENT_NOEVENT;  //By default
	char seps[]=",";
	char* token;
	char *strInput;
	int ctrMatchReq=0;  //IMPORTANT - count how many requests to send out, so we know how many replies to receive
	vector<int> vtr_ZoneID;

	try{

		CString taskName=simRequest.getReqType();
		int taskID=CSimPty::VEH_ALL;
		int repID=CSimPty::NA_EXPID; 
		int ctype=CSimPty::VEH_ALL;
		//Get current date and time for doing the Match
		CString dateForMatch=curTime.Format(dateFormat1);  //follow AIMSUN
		int dayOfWk=curTime.GetDayOfWeek();
		CString dateForCheckPH=curTime.Format(dateFormat2);  //to check if Public Holiday
		//Get nearest hour cos all matrices start with nice hour
		int nearestTFrom=0;
		if(curTime.GetMinute()<=30){
			nearestTFrom=curTime.GetHour()*3600;
		}
		else{
			nearestTFrom=(curTime.GetHour()+1)*3600;
		}

		//For testing purposes
		if(CSimPty::getProperty("isODMatcherUsed")=="test"){
			nearestTFrom=28800;
			dateForMatch="2005-12-02";
		}

		//Either Use Expt ID or Zone ID list to determine whether to send OD Match
		CDayCatParam catParam;
		int dayCatHour=pEngineControl->deriveCatAndHourOfDay(curTime);
		int lookup=CSimPty::MAP_SIMREQCONFIG.Lookup(dayCatHour,catParam);
		//IMPORTANT - SimHo 20050824 Need to assume current port is correct to get the correct expt list		
		int curPort=CSimPty::getCurrentPort();
		CString exptList="";
		if(curPort==CSimPty::SOCK_PRIPORT)			
			exptList=catParam.getPDTPssExpIDList();
		else 
			exptList=catParam.getPDTSssExpIDList();

		//Initialize
		int zoneID=0; //Island is first one
		strInput=_strdup(LPCTSTR(exptList)); //Converting from CString to char*
		token = strtok(strInput, seps);	
		while(token!=NULL){ //Run thru zones
			int exptID=atoi(token);
//			msg.Format("exptID=%d",exptID);
//			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
		
			if(exptID!=CSimPty::NA_EXPID){//if valid ExptID, means running this zone, then ODMatch
					vtr_ZoneID.push_back(zoneID);
			}
			token = strtok(NULL, seps);	
			++zoneID;
		}//run thru Expt List to find out which zones need an OD Match
		exptList="";
		free(strInput);

		for(int z=0;z<vtr_ZoneID.size();z++){
				zoneID=vtr_ZoneID.at(z);
				for(int v=0;v<3;v++){//Run thru veh types
					if(v==0){
						ctype=CSimPty::VEH_CARTAXI;
						taskID=zoneID*10+CSimPty::VEH_CARTAXI;
						repID=CSimPty::OD_RID_CAR;
					}
					else if(v==1){
						ctype=CSimPty::VEH_LGV;
						taskID=zoneID*10+CSimPty::VEH_LGV;
						repID=CSimPty::OD_RID_LGV;
					}
					else if(v==2){
						ctype=CSimPty::VEH_HGVBUS;
						taskID=zoneID*10+CSimPty::VEH_HGVBUS;
						repID=CSimPty::OD_RID_HGV;
					}
					//IMPORTANT - cache matrix only for necessary veh types
					sendCacheToODMatcher(ctype,CSimPty::OD_WEATHER_SUNNY,season); 
					
					//1 Format Task Name and Task ID
					msg.Format("<ANG ORDER=\"ODMatcher::match\" TASK_NAME=\"%s\" TASK_ID=\"%d\">",taskName,taskID);
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
					strBuffer=msg+"\n";

					//IMPORTANT - not limiting the search to any day's matrix
					//2 Current link data's date and time
//					msg.Format("\t<LINK_DATA DATE=\"%s\" FROM=\"%d\" DURATION=\"%d\"/>",
//					     dateForMatch,nearestTFrom,CSimPty::SIM_DURSEC);
//					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
//					strBuffer=strBuffer+msg+"\n";

					msg.Format("\t<CTYPE ID=\"%d\"/>",ctype);  //added Sim Ho 20050111
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
					strBuffer=strBuffer+msg+"\n";
					
					//3 Replication ID for retrieving from SIM_MATRIXCURDATA
					msg.Format("\t<CURRENT_STATE ID=\"%d\"/>",repID);
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
					strBuffer=strBuffer+msg+"\n";
					
					//4 Filter Criteria for narrowing search range
					msg.Format("\t<FILTERS>");
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
					strBuffer=strBuffer+msg+"\n";
				
					//-------------------------------------------------- 4a Type of Day
					if(CSimPty::getProperty("isMatchByDay")=="true"){
						if(dayOfWk==1) 
							msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_SUN);
						else if(dayOfWk==7) 
							msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_SAT);
						else{//Currently all weekday are under Mon, no differentiation
								msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_MON);
	/*						else if(dayOfWk==2) 
								msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_MON);
							else if(dayOfWk==3) 
								msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_TUE);
							else if(dayOfWk==4) 
								msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_WED);
							else if(dayOfWk==5) 
								msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_THU);
							else if(dayOfWk==6) 
								msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_FRI);*/
						}
						CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
						strBuffer=strBuffer+msg+"\n";
					}//isMatchByDay


					//-------------------------------------------------- 4b Season.  All Year round summer no need to set
					if(CSimPty::getProperty("isMatchBySeason")=="true"){
						msg.Format("\t\t<FILTER TYPE=\"SEASON\" VALUE=\"%s\"/>", season);
						CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
						strBuffer=strBuffer+msg+"\n";
					}

					//-------------------------------------------------- 4c Weather.  
					if(CSimPty::getProperty("isMatchByWeather")=="true"){
						msg.Format("\t\t<FILTER TYPE=\"WEATHER\" VALUE=\"%s\"/>",weather);
						CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
						strBuffer=strBuffer+msg+"\n";
					}

					//-------------------------------------------------- 4d Public holiday, spcial events
					if(CSimPty::getProperty("isMatchByEvent")=="true"){
						int lookupres=CSimPty::MAP_PUBHOL.Lookup(dateForCheckPH,eventdesc);
						if(lookupres==0){//not found
							msg.Format("\t\t<FILTER TYPE=\"EVENT\" VALUE=\"%s\"/>",CSimPty::OD_EVENT_NOEVENT);
						}
						else{//PH
							msg.Format("\t\t<FILTER TYPE=\"EVENT\" VALUE=\"%s\"/>",eventdesc);
						}
						CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
						strBuffer=strBuffer+msg+"\n";
					}

					msg.Format("\t</FILTERS>");
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
					strBuffer=strBuffer+msg+"\n";
					
					msg.Format("</ANG>");
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendMatchToODMatcher",msg);
					strBuffer=strBuffer+msg+"\n";
					//If exception never thrown out below, will go to infinite loop
					sockClientOPEForODM.sendDataViaSocket(strBuffer);

					//OUTSTANDING - Careful blocking function. Need to take care of scenario where cannot get reply
					try{
						sockClientOPEForODM.receiveDataViaSocket();
					}catch(...){
						sockClientOPEForODM.closeSocketConn();
						CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendMatchToODMatcher","Socket Error encountered");
					}

					++ctrMatchReq;
				}//end loop thru 3 veh types
		}//run thru zones
	}
	catch(exception &e){
		sockClientOPEForODM.closeSocketConn();
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendMatchToODMatcher",e.what());
	}
	catch(...){
		sockClientOPEForODM.closeSocketConn();
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendMatchToODMatcher","Error encountered");
	}
	return ctrMatchReq;
}//end sendMatchToODMatcher

void CSIMOpeEngine::sendKillToODMatcher()
{
	CString msg;
	CString strBuffer;				

	try{
		msg.Format("<ANG ORDER=\"ANY::kill\">");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendKillToODMatcher",msg);
		strBuffer=msg+"\n";
		msg.Format("\t<NOW/>");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendKillToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
		msg.Format("</ANG>");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendKillToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
		sockClientOPEForODM.sendDataViaSocket(strBuffer);
		//After killing, AIMSUN will trigger OnClose() automatically. DO NOT close explicity, got exception
		//sockClientOPEForODM.closeSocketConn();
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendKillToODMatcher",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendKillToODMatcher","Error encountered");
	}
}//end sendKillToODMatcher

//Send a job start to OpeSecEngine's Socket Server
void CSIMOpeEngine::sendJobStartToOSESockServer()
{
	CString msg;
	CString strBuffer;				
	try{
		msg.Format("## [D] Waiting for AIMSUN to finish SSS Job=%d ......",simRequest.getReqCtr());
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendJobStartToOSESockServer",msg);

		msg.Format("%s=%d,%d,%s,%d,%d,%d,%d,%d,%d;", 
				CSimPty::HDR_REQUEST,
				simRequest.getReqID(),
				simRequest.getReqCtr(),
				simRequest.getReqType(),
				simRequest.getStartDateInInt(),
				simRequest.getStartTimeInSec(),
				simRequest.getEndDateInInt(),
				simRequest.getEndTimeInSec(),
				simRequest.getDurationInSec(),
				simRequest.getRange()
		);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendJobStartToOSESockServer",msg);
		strBuffer=msg+"\n";
		sockClientOPEForOSE.sendDataViaSocket(strBuffer);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendJobStartToOSESockServer",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendJobStartToOSESockServer","Error encountered");
	}
}//end sendJobStartToOSESockServer

//Send Daily reload to OpeSecEngine's Socket Server, so that can perform daily restart of socket server
//Have to be triggerred from here cos cant do it within OpeSecEngine's thread
void CSIMOpeEngine::sendReloadDailyToOSESockServer()
{
	CString msg;
	CString strBuffer;				
	try{
		//[1] Send msg
		msg.Format("%s=;",CSimPty::HDR_RELOAD_DAILY);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendReloadDailyToOSESockServer",msg);
		strBuffer=msg+"\n";
		sockClientOPEForOSEReload.sendDataViaSocket(strBuffer);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendReloadDailyToOSESockServer",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendReloadDailyToOSESockServer","Error encountered");
	}
}//end sendReloadDailyToOSESockServer


void CSIMOpeEngine::sendInitToODMatcher()
{
	CString msg;
	CString strBuffer;				
	int taskName=CSimPty::VEH_ALL;
	int taskId=CSimPty::NA_EXPID; 

	try{
		msg.Format("<ANG ORDER=\"ODMatcher::init\" TASK_NAME=\"%d\" TASK_ID=\"%d\">",taskName,taskId);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInitToODMatcher",msg);
		strBuffer=msg+"\n";
		msg.Format("\t<DBNAME>%s</DBNAME>",CSimPty::DSN_LIVE);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInitToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
		msg.Format("\t<USERNAME>%s</USERNAME>",CSimPty::DB_LIVEUSR);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInitToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
		msg.Format("\t<PASSWORD>%s</PASSWORD>",CSimPty::DB_LIVEPWD);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInitToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
		msg.Format("\t<HOSTNAME>%s</HOSTNAME>",CSimPty::DB_HOSTNAME);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInitToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
		msg.Format("</ANG>");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendInitToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
		sockClientOPEForODM.sendDataViaSocket(strBuffer);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendInitToODMatcher",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendInitToODMatcher","Error encountered");
	}
}//end sendInitToODMatcher

void CSIMOpeEngine::sendCacheToODMatcher(int vehType,CString weather,CString season)
{
	CString msg;
	CString strBuffer;
	CTime curTime=CTime::GetCurrentTime();
	CString dateFormat2="%d/%m/%Y";

	try{
		int dayOfWk=curTime.GetDayOfWeek();
		CString dateForCheckPH=curTime.Format(dateFormat2);  //to check if Public Holiday
		CString eventdesc=CSimPty::OD_EVENT_NOEVENT;

		msg.Format("<ANG ORDER=\"ODMatcher::cache\">");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
		strBuffer=msg+"\n";
		msg.Format("\t<DISCARD/>");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
		msg.Format("\t<FILTERS>");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";

		//---------------------------------------------- 1 Day type ----------------------------------------------
		if(CSimPty::getProperty("isMatchByDay")=="true"){
			if(dayOfWk==1) 
				msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_SUN);
			else if(dayOfWk==7) 
				msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_SAT);
			else{//OUTSTANDING - all weekdays now grouped under Mon, haven't separated the matrices by weekdays yet
				msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_MON);
	/*			else if(dayOfWk==2) 
					msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_MON);
				else if(dayOfWk==3) 
					msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_TUE);
				else if(dayOfWk==4) 
					msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_WED);
				else if(dayOfWk==5) 
					msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_THU);
				else if(dayOfWk==6) 
					msg.Format("\t\t<FILTER TYPE=\"WEEKDAY\" VALUE=\"%s\"/>",CSimPty::OD_WKDAY_FRI);*/		
			}
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
			strBuffer=strBuffer+msg+"\n";
		}//isMatchByDay

		//---------------------------------------------- 2 Weather ----------------------------------------------
		if(CSimPty::getProperty("isMatchByWeather")=="true"){
				msg.Format("\t\t<FILTER TYPE=\"WEATHER\" VALUE=\"%s\"/>",weather);
				CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
				strBuffer=strBuffer+msg+"\n";
		}//isMatchByWeather

		//---------------------------------------------- 3 Public holiday, spcial events ----------------------------------------------
		if(CSimPty::getProperty("isMatchByEvent")=="true"){
			int lookupres=CSimPty::MAP_PUBHOL.Lookup(dateForCheckPH,eventdesc);
			if(lookupres==0){//not found
				msg.Format("\t\t<FILTER TYPE=\"EVENT\" VALUE=\"%s\"/>",CSimPty::OD_EVENT_NOEVENT);
			}
			else{//PH
				msg.Format("\t\t<FILTER TYPE=\"EVENT\" VALUE=\"%s\"/>",eventdesc);
			}
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
			strBuffer=strBuffer+msg+"\n";
		}//isMatchByEvent
		
		//---------------------------------------------- 4 Season----------------------------------------------
		if(CSimPty::getProperty("isMatchBySeason")=="true"){
				msg.Format("\t\t<FILTER TYPE=\"SEASON\" VALUE=\"%s\"/>",season);
				CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
				strBuffer=strBuffer+msg+"\n";
		}//isMatchBySeason

		//---------------------------------------------- 5 Veh Type ----------------------------------------------
		if(vehType!=CSimPty::VEH_ALL){ //if ALL, means no need filter
			msg.Format("\t\t<FILTER TYPE=\"CTYPE\" VALUE=\"%d\"/>",vehType);
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
			strBuffer=strBuffer+msg+"\n";
		}

		//---------------------------------------------- 6 Time of Day ----------------------------------------------
		if(CSimPty::getProperty("isMatchByTfrom")=="true"){
			int nearestTFrom=0;
			if(curTime.GetMinute()<=30){
				nearestTFrom=curTime.GetHour()*3600;
			}
			else{
				nearestTFrom=(curTime.GetHour()+1)*3600;
			}
			msg.Format("\t\t<FILTER TYPE=\"TFROM\" VALUE=\"%d\"/>",nearestTFrom);
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
			strBuffer=strBuffer+msg+"\n";
		}

		//Filters that are not required yet
/*		
		msg.Format("\t\t<FILTER TYPE=\"SDATE\" VALUE=\"2005-12-02\"/>");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
*/

		msg.Format("\t</FILTERS>");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
		msg.Format("</ANG>");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","sendCacheToODMatcher",msg);
		strBuffer=strBuffer+msg+"\n";
		sockClientOPEForODM.sendDataViaSocket(strBuffer);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendCacheToODMatcher",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","sendCacheToODMatcher","Error encountered");
	}
}//end sendCacheToODMatcher



/*REMOVE later Socket no longer used
void CSIMOpeEngine::formatAndSendSockMsgSignal()
{
	CString keySiteID;
	CGlideSite siteobj;
	CString msg;
	int offset=0;

	try{
		POSITION pos=map_GlideSite.GetStartPosition();
		for(int i=0;i<map_GlideSite.GetCount();i++){
			map_GlideSite.GetNextAssoc(pos,keySiteID,siteobj);

			int catHr=simRequest.getCatAndHourOfDay();
			if(catHr==CSimPty::CAT_SUN_NIGHT) offset=siteobj.getSunNightOffset();
			else if(catHr==CSimPty::CAT_SUN_AM) offset=siteobj.getSunAMOffset();
			else if(catHr==CSimPty::CAT_SUN_INTER) offset=siteobj.getSunInterOffset();
			else if(catHr==CSimPty::CAT_SUN_PM) offset=siteobj.getSunPMOffset();

			else if(catHr==CSimPty::CAT_SAT_NIGHT) offset=siteobj.getSatNightOffset();
			else if(catHr==CSimPty::CAT_SAT_AM) offset=siteobj.getSatAMOffset();
			else if(catHr==CSimPty::CAT_SAT_INTER) offset=siteobj.getSatInterOffset();
			else if(catHr==CSimPty::CAT_SAT_PM) offset=siteobj.getSatPMOffset();

			else if(catHr==CSimPty::CAT_WKDAY_NIGHT) offset=siteobj.getWkdayNightOffset();
			else if(catHr==CSimPty::CAT_WKDAY_AM) offset=siteobj.getWkdayAMOffset();
			else if(catHr==CSimPty::CAT_WKDAY_INTER) offset=siteobj.getWkdayInterOffset();
			else if(catHr==CSimPty::CAT_WKDAY_PM) offset=siteobj.getWkdayPMOffset();

			if(catHr!=CSimPty::NA_CAT_DAYTIME){
				msg.Format("SITE,%d,%d,%d,%d,%d,%d,%d,%d,%d,%d,%d;\0",
					siteobj.getAimsunNodeID(),siteobj.getItptNodeID(),siteobj.getSiteID(),offset,
					siteobj.getPhaseA(),siteobj.getPhaseB(),siteobj.getPhaseC(),
					siteobj.getPhaseD(),siteobj.getPhaseE(),siteobj.getPhaseF(),siteobj.getPhaseG());
				if(CURRENT_PORT==CSimPty::SOCK_PRIPORT)
						sockPriReceiver.sendDataViaSocket(msg);
				else if(CURRENT_PORT==CSimPty::SOCK_SECPORT)
						sockSecReceiver.sendDataViaSocket(msg);
				CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatAndSendSockMsgSignal",msg);
			}
		}//end [4] signal timing
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","formatAndSendSockMsgSignal",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","formatAndSendSockMsgSignal","Error encountered");
	}
}//end formatAndSendSockMsgSignal*/

/*REMOVE later,socket no longer used
void CSIMOpeEngine::formatAndSendSockMsgERP()
{
	CString msg,strtmp;
	int erpCount=0;
	try{
		erpCount=vtr_LinkDataUDC.GetCount();
		if(erpCount>0){
			msg.Format("%s,%d,",CSimPty::HDR_ERP,erpCount);
			POSITION pos=vtr_LinkDataUDC.GetHeadPosition();
			for(int i=0;i<erpCount;i++){
				CLinkData linkdata=vtr_LinkDataUDC.GetNext(pos);
				strtmp.Format("%ld,%g,",linkdata.getExternalID(),linkdata.getUserDefCost());
				msg+=strtmp;
			}//end [4] signal timing
			strtmp.Format(";\0"); //Add null to end
			msg=msg.Left(msg.GetLength()-1)+strtmp;
			//Send via socket
			if(CURRENT_PORT==CSimPty::SOCK_PRIPORT)
					sockPriReceiver.sendDataViaSocket(msg);
			else if(CURRENT_PORT==CSimPty::SOCK_SECPORT)
					sockSecReceiver.sendDataViaSocket(msg);
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatAndSendSockMsgERP",msg);
		}//Got links to send
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","formatAndSendSockMsgERP",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","formatAndSendSockMsgERP","Error encountered");
	}
}//end formatAndSendSockMsgERP*/

/*REMOVE later,socket no longer used
void CSIMOpeEngine::formatAndSendSockMsgReq()
{
	CString msg;
	try{
		msg.Format("%s,%d,%s,%d,%d,%d,%d,%d,%d;\0", 
				CSimPty::HDR_REQUEST,
				simRequest.getReqID(),
				simRequest.getReqType(),
				simRequest.getStartDateInInt(),
				simRequest.getStartTimeInSec(),
				simRequest.getEndDateInInt(),
				simRequest.getEndTimeInSec(),
				simRequest.getDurationInSec(),
				simRequest.getRange()
		);
		if(CURRENT_PORT==CSimPty::SOCK_PRIPORT)
				sockPriReceiver.sendDataViaSocket(msg);
		else if(CURRENT_PORT==CSimPty::SOCK_SECPORT)
				sockSecReceiver.sendDataViaSocket(msg);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatAndSendSockMsgReq",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","formatAndSendSockMsgReq",e.what());
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","formatAndSendSockMsgReq",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","formatAndSendSockMsgReq","Error encountered");
	}
}//end formatAndSendSockMsgReq*/

/*REMOVE later,socket no longer used
void CSIMOpeEngine::formatSockMsgIR(CList<CString,LPCSTR>*list_IRBuffer)
{
	try{
		CArray<int, int> vtr_LanesBlk;
		CString strlaneblk;
		int lanenum;
		CSimIR simir;
		long keyIRID;
		CString msg;
		int incStartTimeInSec=0;
		int incEndTimeInSec=0;
		CTime incStartCTime;
		CTime incEndCTime;
		CTime simStartCTime;
		CTime simEndCTime;
		bool needToSim=true;
		vector<CSimIR> vtr_IR;

		//IRDESIGN 2 Simulate a progressive IR (e.g. Change in lane blk)
		if(sim_IRQueue.GetCount()>0){
			//[1] Loop thru IR
			POSITION pos=sim_IRQueue.GetStartPosition();
			for(int j=0;j<sim_IRQueue.GetCount();j++){ //IMPORTANT - run through to get All IR stages
				sim_IRQueue.GetNextAssoc(pos,keyIRID,vtr_IR); 

				//[1a] Loop thru all stages for this IR.  Each IR can have >1stage
				for(int k=0;k<vtr_IR.size();k++){
					simir=vtr_IR[k];

					incStartTimeInSec=simir.getStartTimeInSec();
					incEndTimeInSec=simir.getEndTimeInSec();
					incStartCTime=simir.getStartCTime(); //need to consider date as well
					incEndCTime=simir.getEndCTime();
					simStartCTime=simRequest.getStartCTime();
					simEndCTime=simRequest.getEndCTime();
					needToSim=true; //reset

					//1a Inc period already out of sim period, no need to simulate.  Will remove from buffer when IR over
					if(incStartCTime>simEndCTime){//inc starts only after sim period
						msg.Format("IR=%ld, StartTime=%s later than SimEnd=%s",
							simir.getIRID(),
							incStartCTime.Format("%d/%m/%Y %I:%M:%S"),
							simEndCTime.Format("%d/%m/%Y %I:%M:%S"));
						CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatSockMsgIR",msg);
						needToSim=false;
					}
					if(incEndCTime!=CSimPty::NA_IR_CTIME && incEndCTime<simStartCTime){ //inc ended before sim period
						msg.Format("IR=%ld, EndTime=%s earlier than SimStart=%s. No need simulate",
							simir.getIRID(),
							incEndCTime.Format("%d/%m/%Y %I:%M:%S"),
							simStartCTime.Format("%d/%m/%Y %I:%M:%S"));
						CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatSockMsgIR",msg);
						//should remove IR from buffer.
						//Reason for removing here instead of Finish bcos here we know sim period, and inc is def out of sim period
						needToSim=false;
					}
					
					//[2] After validation, need to format into IR msg
					if(needToSim==true){
						//2a IMPORTANT - If inc start time is earlier than sim start time, AIMSUN cannot simulate
						//Reset the inc to start to sim start time & adjust duration accordingly. Note dur can be longer than sim end time
						if(incStartCTime<simStartCTime){
							msg.Format("IR=%ld, Original StartTime=%d, Adjust StartTime=%d",simir.getIRID(),incStartTimeInSec,simRequest.getStartTimeInSec());
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatSockMsgIR",msg);
							incStartTimeInSec=simRequest.getStartTimeInSec();  //reset inc start time						
						}
						if(incEndCTime==CSimPty::NA_IR_CTIME){ //invalid end time, then set as request end time
							msg.Format("IR=%ld, Original EndTime=%d, Adjust EndTime=%d",simir.getIRID(),incEndTimeInSec,simRequest.getEndTimeInSec());
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatSockMsgIR",msg);
							incEndTimeInSec=simRequest.getEndTimeInSec();
						}

						//2b IMPORTANT - Lane blockage.  If there are >1 lane blocked, send as >1 incidents to AIMSUN
						strlaneblk=simir.getLaneBlockage();
						for(int m=5;m<strlaneblk.GetLength();m++){ //Omit shoulder because in AIMSUN network, no such lane
							if(strlaneblk[m]==CSimPty::IR_LANE_EVENT || strlaneblk[m]==CSimPty::IR_LANE_CLOSED_LTA || strlaneblk[m]==CSimPty::IR_LANE_CLOSED_EVENT){
								lanenum=strlaneblk.GetLength()-m;
								vtr_LanesBlk.Add(lanenum);  //Collect the number of lanes blocked
							}
						}//run thru all links

						//2c Format the IR msg
						for(int n=0;n<vtr_LanesBlk.GetSize();n++){//Run thru all lanes blocked, 1 lane 1 inc
							//For Socket							
//							msg.Format("IR,%ld,%ld,%d,%g,%g,%d,%ld;\0",
							//For Input File
							msg.Format("IR=%ld,%ld,%d,%g,%g,%d,%ld;\n",
									simir.getIRID(),
									simir.getDnLinkID(),
									vtr_LanesBlk.GetAt(n),
									simir.getDistToUpnode(),
									simir.computeTotLengthInMeter(),
									incStartTimeInSec,
									(incEndTimeInSec-incStartTimeInSec)
		//							simir.getStartTimeInSec(),  //use adjusted
		//							simir.getIncDurationInSec()  //use adjusted
								);
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatSockMsgIR",msg);
							list_IRBuffer->AddTail(msg);
						}//run thru lanes
						vtr_LanesBlk.RemoveAll();   //used for next IR
					}//need to simulate
				}//1a run thru all stages of each IR
			}//run thru num of IR
		}//[1] if num of IR in queue >0
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","formatSockMsgIR","Error encountered");
	}
}//end formatSockMsgIR*/

  
/*REMOVE later,socket no longer used
void CSIMOpeEngine::formatSockMsgIP(CList<CString,LPCSTR>*list_IPBuffer)
{
	try{
		CSimIR simir;
		CString msg;
		int lookupIR=0;
		int numCmds=0;
		int numActions=0;
		CSimIP simip;
		int actionStartTimeInSec=0;
		int actionEndTimeInSec=0;
		CTime actionStartCTime; //need to consider date as well
		CTime actionEndCTime;
		CTime simStartCTime;
		CTime simEndCTime;
		bool needToSim=true;
		long IRID;
		vector<CSimIP> vtr_IP;

		//Process IP to AIMSUN Format
		if(sim_IPQueue.GetCount()>0){
			//[1] Loop thru IP
			POSITION pos2=sim_IPQueue.GetStartPosition();
			for(int j=0;j<sim_IPQueue.GetCount();j++){ //IMPORTANT - run through to get All IP
				sim_IPQueue.GetNextAssoc(pos2,IRID,vtr_IP); 
				//IRDESIGN 2 May need to Look for IR in Buffer for validation check.  IMPORTANT - must get the correct stage of IR
				//[2] Loop thru IP for this IR.  Each IR can have >1IP
				for(int k=0;k<vtr_IP.size();k++){
					//IMPORTANT - Cmds and Actions are different.  Number may be different also
					simip=vtr_IP[k];
					numCmds=simip.getNumCmds();
					numActions=simip.getNumActions();
					needToSim=true; //reset

					//[3] Need to validate whether to simulate
					actionStartTimeInSec=simip.getStartTimeInSec();
					actionEndTimeInSec=simip.getEndTimeInSec(); 
					actionStartCTime=simip.getStartCTime(); //need to consider date as well
					actionEndCTime=simip.getEndCTime();
					simStartCTime=simRequest.getStartCTime();
					simEndCTime=simRequest.getEndCTime();

					//3a If IP period already out of sim period, no need to simulate.  Will remove from buffer when IR over
					if(actionStartCTime>simEndCTime){//inc starts only after sim period
						msg.Format("IR=%ld, IP=%ld, StartTime=%s later than SimEnd=%s",
							simir.getIRID(),simip.getIPID(),
							actionStartCTime.Format("%d/%m/%Y %I:%M:%S"),
							simEndCTime.Format("%d/%m/%Y %I:%M:%S"));
						CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatSockMsgIR",msg);
						needToSim=false;
					}
					if(actionEndCTime!=CSimPty::NA_IR_CTIME && actionEndCTime<simStartCTime){ //inc ended before sim period
						msg.Format("IR=%ld, IP=%ld, EndTime=%s earlier than SimStart=%s. No need simulate",
							simir.getIRID(),simip.getIPID(),
							actionEndCTime.Format("%d/%m/%Y %I:%M:%S"),
							simStartCTime.Format("%d/%m/%Y %I:%M:%S"));
						CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatSockMsgIR",msg);
						//should remove IP from buffer.
						//Reason for removing here instead of Finish bcos here we know sim period, and IP is def out of sim period
						needToSim=false;
					}

					//[4] Format msg
					if(needToSim==true){
						//4a IMPORTANT - If action start time is earlier than sim start time, AIMSUN cannot simulate
						//Reset action starttime to sim start time.  No need to adjust end time. Note dur can be longer than sim end time
						if(actionStartCTime<simStartCTime){
							msg.Format("IR=%ld, IP=%d, Original StartTime=%d, Adjust StartTime=%d",
								simip.getIRID(),simip.getIPID(),actionStartTimeInSec,simRequest.getStartTimeInSec());
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatSockMsgIR",msg);
							actionStartTimeInSec=simRequest.getStartTimeInSec();  //reset inc start time
						}
						//4b If IP has no valid action end time, reset to sim end time.  Usually this will occur for last IP for this IR
						if(actionEndCTime==CSimPty::NA_IR_CTIME){
							msg.Format("IR=%ld, IP=%d, Original EndTime=%d, Adjust EndTime=%d",
								simip.getIRID(),simip.getIPID(),actionEndTimeInSec,simRequest.getEndTimeInSec());
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatSockMsgIR",msg);
							actionEndTimeInSec=simRequest.getEndTimeInSec();
						}

						//[5] Loop thru actions in each IP
						for(int n=0;n<numActions;n++){
							CIPAction ipact=simip.getIPAction(n);
							//For Socket
							//msg.Format("IP,%s,%ld,%ld,%d,%d,%d,%ld,%ld,%d,%d,%g,%d,%d,%g;\0",
							//For Input file
							msg.Format("IP=%s,%ld,%ld,%d,%d,%d,%ld,%ld,%d,%d,%g,%d,%d,%g;\n",
								ipact.getActType(),
								simip.getIRID(),
								simip.getIPID(),
								n+1,
//								simip.getStartTimeInSec(), //IMPORTANT -Use adjusted
//								simip.getEndTimeInSec(),  //IMPORTANT -Use adjusted
								actionStartTimeInSec,
								actionEndTimeInSec,
								ipact.getFLink(),
								ipact.getTLink(),
								ipact.getOri(),
								ipact.getDes(),
								ipact.getSpdLimRed(),
								ipact.getFLane(),
								ipact.getVehType(),
								ipact.getCompLevel()
							);
							list_IPBuffer->AddTail(msg);
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","formatSockMsgIP",msg);
						}//[5] run thru cmds in each IP

					}//[4] need to sim=true
				}//[2] run thru all IP for this IR
			}//end [1] run thru all keys in buffer
		}//if num of IP>0
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","formatSockMsgIP","Error encountered");
	}
}//end formatSockMsgIP*/

//METHOD 1 : Worker thread
//IMPORTANT - no default blocking behaviour
bool CSIMOpeEngine::startMainThread()
{
	CWinThread *sim_MainThread=NULL;
	isMainThreadTerminated=false;
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startMainThread","Starting thread .....");

	//Start Thread to wait for sim requests
	if (sim_MainThread != NULL)//Thread already exists
	{
		if(!(sim_MainThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startMainThread","Failed in resuming thread");
			sim_MainThread=NULL;
			return false;
		}
	}
	else{
		if(!(sim_MainThread=AfxBeginThread(thread_MainProcess, this)))
		{
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","startMainThread","Failed in starting thread...");
			sim_MainThread=NULL;
			return false;
		}
	}
	//Terminate properly
	sim_MainThread=NULL;
	return true;
}//startMainThread


//SimHo 20050818 Using counters to solve bug of 00 minute always triggered job
//METHOD 1:  Process in worker thread. IMPORTANT - No Default Blocking Behaviour
//[1] At the start of hour -Do Data Update
//[2] At every 15 minutes, send job to PSS and SSS alternatively
UINT CSIMOpeEngine::thread_MainProcess(LPVOID pParameter)
{
	CString msg;
	int curhour=0;
	int curmin=0;
	int cursec=0;
	int curDate=0;
	CTime curTime;
	int curDayCatHr=CSimPty::NA_CAT_DAYTIME;
	int ctrMinSim=0; //For tracking Sim jobs
	int ctrMinData=0; //For Tracking data update
	int ctrMinLink=0; //For Tracking link data update
	int prevDate=0;
	BOOL bres=FALSE;
	ctrRunPSS=1;
	ctrRunSSS=1;


	//Jin Jing 040507: record starting time to 'monitor.txt' (PSS)
//	writeAlertFile();


	CTimeSpan offset_job(0,0,CSimPty::OFFSET_JOBTIME, 0); //Must offset job start time so that can put IR,IP in
	CTime jobStartTime;
	int currentPort=CSimPty::getCurrentPort();
	isPrevPSSJobComplete=true;  //tracks whether AIMSUN has finished prev job
	isPrevSSSJobComplete=true;
	int timeIndex=1;
	isODMatchComplete=true;  //tracks whether AIMSUN has finished OD Match
	CTimeSpan offset_linkdb(0,0,CSimPty::OFFSET_LINKDB, 0);//must offset bcos TIH needs time to store all the link data in
	CTimeSpan ts_linkdataint(0,0,CSimPty::LINKUPDATE_FREQMIN, 0);//interval of link data for OD matching, e.g. every 15 minutes
	CTime lkdataStartTime;
	CTime lkdataEndTime;
	int numLkUpdateInterval=CSimPty::SIM_DURSEC/(CSimPty::LINKUPDATE_FREQMIN*60);

	try{
		if(CSimPty::getProperty("isODMatcherUsed")=="true" && numLkUpdateInterval<=1){
			msg.Format("Num of LinkUpdateIntervals=%d<=1, Please adjust LINKUPDATE_FREQMIN<SIM_DURSEC in properties file",numLkUpdateInterval);
			throw exception(msg);
		}

		msg.Format(" ++++++++++++++++++ Enter Main SimOpeEng Thread ++++++++++++++++++\n");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
		//Init PrevMin 
		curTime=CTime::GetCurrentTime();
		prevDate=curTime.GetDay();
		ctrMinSim=CSimPty::SIM_FREQMIN-1 ; //For tracking Sim jobs.  Start first job immediately aft thread started
		ctrMinData=0; //For Tracking data update
		ctrMinLink=0; //For Tracking link data update

		while(isMainThreadTerminated==false){
			currentPort=CSimPty::getCurrentPort();  //everyone needs this info
			//Do all time processing here
			curTime=CTime::GetCurrentTime();

			if(curmin!=curTime.GetMinute()) {//new min, add ctr by 1
				++ctrMinSim;
				++ctrMinData;
				++ctrMinLink;
				msg.Format("$$$ New Minute:ctrMinSim=%d, ctrMinData=%d, ctrMinLink=%d",ctrMinSim,ctrMinData,ctrMinLink);
				CLogger::writeLog(CLogger::INFO,"CSIMOpeEngine","thread_MainProcess",msg);
			}
			curhour=curTime.GetHour();
			curmin=curTime.GetMinute();
			cursec=curTime.GetSecond();
			curDate=curTime.GetDay();

			//---------------------------- [A] Data Update (Hourly and Daily)----------------------------------------
			//---------------Do Data Update, say at start of hour.  Not totally accurate but very intensive to do data update at every job
			if( ctrMinData>=CSimPty::DATAUPDATE_FREQMIN){
				curDayCatHr=pEngineControl->deriveCatAndHourOfDay(curTime);
				if(currentPort==CSimPty::NA_SOCKPORT){//Port unknown, used to pause simulation
					msg.Format("## [A] Not doing DATA UPDATE because Unknown PORT=%d. Engine may have been paused",currentPort);
					CLogger::writeLog(CLogger::WARN,"CSIMOpeEngine","thread_MainProcess",msg);
				}
				else{
					if(curDayCatHr!=CSimPty::NA_CAT_DAYTIME){
						msg.Format("## [A] DATA UPDATE:  START=%s, ctrMinData=%d, curDayCatHr=%d",curTime.Format("%H:%M:%S"),ctrMinData,curDayCatHr);
						CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);

						//SimHo 20051117 Protect agst exception, notice temp netwk down can cause exception
						//We do not want this to affect the main thread
						try{ 
							//----A1  Get Signal Timing.  Clears buffer b4 loading. 
							//Note that all offset have been loaded into buffer, just make a judgement on category and time period
							pEngineControl->loadSitePlanStatusFromDB(curDayCatHr);

							//----A2  Also collects historical data such as CL and SP ID
							//IMPORTANT - must protect against ctrs growing indefinetly large
							if(CSimPty::getIsCollectSPData()==true){
								CTimeSpan timeDuration=CSimPty::getSPDataDuration();
								int numHours=timeDuration.GetTotalHours();
								if(numHours>=CSimPty::MAX_SPDATADUR){
									msg.Format("Num of SP Data Collection Hours=%d> Max=%d. Generating SP Files and resetting all counters.",numHours,CSimPty::MAX_SPDATADUR);
									CLogger::writeLog(CLogger::WARN,"CSIMOpeEngine","thread_MainProcess",msg);
									
									CSimPty::setIsCollectSPData(false); //stop to reset counters, cos too much data
									startSubGenerateSPFileThread();
								}
							}//end A2
							
							//-----A3  Load KPE equipment status so as to derive drivers' behaviour
							if(CSimPty::getProperty("isKPEInOperation")=="true") {
								pEngineControl->loadAndConvertKPEEquipmentStatusFromDB(curTime);
							}
							else{
								CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess","Not loading KPE eqt status because KPE not in operation yet. Please check property file to turn on KPE.");
							}//end A3
						}
						catch(exception &e){
							msg.Format("Error with loadSitePlanStatusFromDB(): %s ",e.what());
							CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_MainProcess",msg);
							//As remedy action, may want to load signal timing from file instead, just like DevEngine
//							pEngineControl->loadSitePlanStatusFromFile();
						}
						catch(...){
							CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_MainProcess","Error with loadSitePlanStatusFromDB()");
							//As remedy action, may want to load signal timing from file instead, just like DevEngine
//							pEngineControl->loadSitePlanStatusFromFile();
						}

					}
					else{//curDayCatHr==CSimPty::NA_CAT_DAYTIME 
						//---------------IMPORTANT - Do Daily Between 2am to 4am bcos contents don't change so often
						if(prevDate!=curDate){
							msg.Format("## [A] RELOAD DAILY:  START=%s, ctrMinData=%d, curDate=%d",curTime.Format("%H:%M:%S"),ctrMinData, curDate);
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);

							//A4  Corba will not be stopped. OD Matcher will be stopped and started
							pauseEngine(CSimPty::RELOAD_DAILY);

							//A5  In case Pty File change
							CSimPty::reloadPty();

							//A6  This will restart engine, Port will reset 
							restartEngine(CSimPty::RELOAD_DAILY); 

							//A7  IMPORTANT - trigger SSS to restart Socket Server daily.  
							//Inside this method will have start socket client, send data and close client
							if(CSimPty::getProperty("isUseSocketForSSS")=="true"){
								if(isPrevSSSJobComplete==true){
									msg.Format("## [A] RELOAD DAILY: Trigger SSS to reload daily.......");
									CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
									startSubSSSThreadToReloadDaily();
									isSSSReloaded=true;
								}
								else{
									msg.Format("## [A] RELOAD DAILY: Not triggering SSS to reload daily bcos SSS still running previous job");
									CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
									isSSSReloaded=false;
								}
							}

							//Reset once a day so that will not grow infinetly large
							ctrRunPSS=1;
							ctrRunSSS=1;
							prevDate=curDate; //only do once a day
						}
						else{
							msg.Format("## [A] Not doing DATAUPDATE because curDayCatHr=NA_CAT_DAYTIME and not a new day");
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);

							//if SSS was busy then have to retry here to reload
							if(CSimPty::getProperty("isUseSocketForSSS")=="true"){
								if(isSSSReloaded==false&& isPrevSSSJobComplete==true){
									msg.Format("## [A] RELOAD DAILY: Trigger SSS to reload daily.......");
									CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
									startSubSSSThreadToReloadDaily();
									isSSSReloaded=true;
								}
								else{
									msg.Format("## [A] Not doing RELOAD DAILY: Cannot trigger SSS to reload daily yet because SSS still running previous job");
									CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
								}
							}

						}
					}//NA_CT_DAYTIME
				}//known port
				ctrMinData=0;  //reset ctr
			}//----------------------------- end [A] Data Update (Hourly and Daily)-----------------------------------------------

			//----------------------------- IMPORTANT - Process input here again bcos may have undergone a change in pty file
			currentPort=CSimPty::getCurrentPort();  //everyone needs this info
			//IMPORTANT - Must backtrack job start time from current time bcos must put in the IR, IP etc
			//Have to reassign bcos you don't know when pty might change
			offset_job=CTimeSpan(0,0,CSimPty::OFFSET_JOBTIME, 0);
			jobStartTime=curTime-offset_job;
			//Offset bcos TIH needs time to store all the link data in
			offset_linkdb=CTimeSpan(0,0,CSimPty::OFFSET_LINKDB, 0);//must offset bcos TIH needs time to store all the link data in
			ts_linkdataint=CTimeSpan(0,0,CSimPty::LINKUPDATE_FREQMIN, 0);//interval of link data for OD matching, e.g. every 15 minutes
			lkdataEndTime=curTime-offset_linkdb;
			lkdataStartTime=lkdataEndTime-ts_linkdataint;
			//E.g. If sim dur =1hr and link update every 15 minutes, need to get link data for 4 intervals b4 can do 1 OD Match
			numLkUpdateInterval=CSimPty::SIM_DURSEC/(CSimPty::LINKUPDATE_FREQMIN*60);

			//--------------------------- [B] OD Matching (Link update every 15 minutes, OD Match after getting all data)---------------------------------------------------
			if(ctrMinLink>=CSimPty::LINKUPDATE_FREQMIN){
				curDayCatHr=pEngineControl->deriveCatAndHourOfDay(curTime);
				if(CSimPty::getProperty("isODMatcherUsed")=="false"){
					msg.Format("## [B] Not doing ODMATCH because option is turned off in pty file");
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
				}
				else if(currentPort==CSimPty::NA_SOCKPORT){ //Port unknown, used to pause simulation
					msg.Format("## [B] Not doing ODMATCH because Unknown PORT=%d, Engine may have been paused",currentPort);
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
				}//Port unknown
				else if(curDayCatHr==CSimPty::NA_CAT_DAYTIME){
					msg.Format("## [B] Not doing ODMATCH because curDayCatHr=NA_CAT_DAYTIME");
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
				}
				else if(CSimPty::getProperty("isODMatcherUsed")=="test"){
					if(isODMatchComplete==true){ //do only once
						msg.Format("## [B] Testing ODMATCH");
						CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);

						//Start a Thread to send OD match input to ODMatcher. 
						//Inside thread (1) Start ANG (2) Start SocketClient & connect (3) Send ODMatch Requests (4) wait for reply
						startSubODMatcherThread();
					}
				}
				else{
					msg.Format("## [B] ODMATCH:  START=%s, ctrMinLink=%d, timeIndex=%d",curTime.Format("%H:%M:%S"),ctrMinLink,timeIndex);
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);

					//1  Get from HIST_LINK_DATA, Store to SIM_MATRIXCURDATA.  The time used will be Current Time - Offset Link DB
					//SimHo 2005118 We do not want Main thread to die just bcos of error getting link data from DB, retry the next cycle
					try{
						pEngineControl->loadHistLinkDataFromDB(lkdataStartTime,lkdataEndTime);
						pEngineControl->insertMatrixCurDataToDB(timeIndex);
					}
					catch(exception &e){
						timeIndex=0; ////reset cos prob getting link data
						msg.Format("Error with loadHistLinkDataFromDB(): %s ",e.what());
						CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_MainProcess",msg);
					}
					catch(...){
						timeIndex=0; //reset cos prob getting link data
						CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_MainProcess","Error with loadHistLinkDataFromDB()");
					}

					//IMPORTANT - Method 2 Socket design is to start and close on the fly.
					//2  Last interval of data update, all link data stored into DB, ready to do OD Match
					if(timeIndex==numLkUpdateInterval) {
						if(isPrevPSSJobComplete==false){
							msg.Format("## [B] 	Not Sending ODMatch Job to AIMSUN because isPrevPSSJobComplete=false. Skip this round of OD Match");
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
						}
						else{
							//Start a Thread to send OD match input to ODMatcher. 
							//Inside thread (1) Start ANG (2) Start SocketClient & connect (3) Send ODMatch Requests (4) wait for reply
							startSubODMatcherThread();
						}
						timeIndex=0; //reset for next round
					}
					++timeIndex;
				}//Match
				ctrMinLink=0;  //Reset
			}//----------------------------------------------------- end [B] OD Match ---------------------------------------------------

			//--------------------------- [C] Send job to PSS and SSS at say 15 minutes interval---------------------------------------------------
			if( ctrMinSim>=CSimPty::SIM_FREQMIN ){
				if(currentPort==CSimPty::NA_SOCKPORT){ //Can be used to stop simulation
					msg.Format("## [C] Not Sending JOB because Unknown PORT=%d. Engine may have been paused",currentPort);
					CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
				}//unknown port
				else{ //Valid Port 
					//----------------------------------------------------- [C1] Send PSS ---------------------------------------------------
					if(currentPort==CSimPty::SOCK_SECPORT){
						//Following must be done regardless whether job is sent
						CSimPty::setCurrentPort(CSimPty::SOCK_PRIPORT);//Switch port 
						simRequest.setReqID(CSimPty::SOCK_PRIPORT);  //set Request ID same as Port num
						simRequest.setStartTime(jobStartTime); //Must set here so that accurate to the hour and minute
						simRequest.setDurationInSec(CSimPty::SIM_DURSEC); //Must do bcos this will reset End TIme
						simRequest.setReqCtr(ctrRunPSS);
						int jobDayCatHr=simRequest.getCatAndHourOfDay();  //IMPORTANT - must use job , not cur time

						if(ctrRunPSS>CSimPty::MAX_RUNPSS){
							msg.Format("## [C] Not sending JOB to PSS because MAX_RUNPSS=%d reached",CSimPty::MAX_RUNPSS);
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
						}
						else if(jobDayCatHr==CSimPty::NA_CAT_DAYTIME){
							msg.Format("## [C] Not sending JOB to PSS because catHr=NA_CAT_DAYTIME");
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
						}
						else if(isPrevPSSJobComplete==false){
							msg.Format("## [C] Not sending JOB to PSS because AIMSUN is still running prev job");
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
						}
						else if(isODMatchComplete==false){
							msg.Format("## [C] Not sending JOB to PSS because AIMSUN is still running OD Match Job");
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
						}
						else{
							msg.Format("## [C] Send JOB to PSS Job=%d, PORT=%d, CurMin=%d, ctrMinSim=%d, ",
								simRequest.getReqCtr(),simRequest.getReqID(),curmin,ctrMinSim);
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
							msg.Format("## [C] Send JOB to PSS:  START=%s %d, END=%s %d",
								simRequest.getStartCTime().Format("%H:%M:%S"),simRequest.getStartTimeInSec(),
								simRequest.getEndCTime().Format("%H:%M:%S"),simRequest.getEndTimeInSec());
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);

							startSubPSSThread();
							++ctrRunPSS;
						}


					}//end send PSS
					//----------------------------------------------------- [C2] Send SSS ---------------------------------------------------
					else if(currentPort==CSimPty::SOCK_PRIPORT){
						//Following must be done regardless whether job is sent
						CSimPty::setCurrentPort(CSimPty::SOCK_SECPORT);//Switch port
						simRequest.setReqID(CSimPty::SOCK_SECPORT);
						simRequest.setStartTime(jobStartTime);
						simRequest.setDurationInSec(CSimPty::SIM_DURSEC); //Must do bcos this will reset End TIme
						simRequest.setReqCtr(ctrRunSSS);
						int jobDayCatHr=simRequest.getCatAndHourOfDay();  //IMPORTANT - must use job , not cur time

						if(ctrRunSSS>CSimPty::MAX_RUNSSS){
							msg.Format("## [C] Not sending JOB to SSS because MAX_RUNSSS=%d reached",CSimPty::MAX_RUNSSS);
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
						}
						else if(jobDayCatHr==CSimPty::NA_CAT_DAYTIME){
							msg.Format("## [C] Not sending JOB to SSS because catHr=NA_CAT_DAYTIME");
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
						}
						else if(isPrevSSSJobComplete==false){
							msg.Format("## [C] Not sending JOB to SSS because because AIMSUN is still running prev job");
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
						}
						else{
							msg.Format("## [C] Send JOB to SSS Job=%d, PORT=%d, CurMin=%d, ctrMinSim=%d, ",
								simRequest.getReqCtr(),simRequest.getReqID(),curmin,ctrMinSim);
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
							msg.Format("## [C] Send JOB to SSS:  START=%s %d, END=%s %d",
								simRequest.getStartCTime().Format("%H:%M:%S"),simRequest.getStartTimeInSec(),
								simRequest.getEndCTime().Format("%H:%M:%S"),simRequest.getEndTimeInSec());
							CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);

							startSubSSSThread();

							++ctrRunSSS;
						}
					}//end send SSS
				}//Valid Port and Valid DayCat
				ctrMinSim=0; //Reset

			}//--------------------------- [C] Send job to PSS and SSS at say 15 minutes interval---------------------------------------------------

			//[3] IMPORTANT - Thread Pause for num of sec before next check. Must be <60s
			Sleep(3000);

		}//while MainThread not terminated

	}
	catch(exception &e){
		msg.Format("Error: %s ",e.what());
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_MainProcess",msg);
		isMainThreadTerminated=true;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_MainProcess","Error with thread process");
		isMainThreadTerminated=true;
	}
	
	//IMPORTANT - terminate properly
	if(isMainThreadTerminated==true){
		//Regardless of whether request is handled sucessfully
		//[3] Remove socket connection
	/*	socketMap.RemoveKey(CSimPty::SOCK_PRIPORT);
		socketMap.RemoveKey(CSimPty::SOCK_SECPORT);
		msg.Format("Remove from SocketMap, Num of connected socket=%d",socketMap.GetCount());
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);*/


		msg.Format(" ++++++++++++++++++ Exit Main SimOpeEng Thread  ++++++++++++++++++ ");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);

    		
		// Jin Jing 040507: delete 'monitor.txt' once PSS application completed

//		fileDelete ();

	}//end terminated thread
	return 0;
}//thread_MainProcess

//METHOD 1 : Worker thread
//IMPORTANT - no default blocking behaviour
bool CSIMOpeEngine::startSubPSSThread()
{
	CString msg;
	CWinThread *sim_SubThread=NULL;
	CLogger::writeLog(CLogger::TEST,"CSIMOpeEngine","startSubPSSThread","Starting thread .....");

	//Start Thread to wait for sim requests
	if (sim_SubThread != NULL)//Thread already exists
	{
		if(!(sim_SubThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubPSSThread","Failed in resuming thread");
			sim_SubThread=NULL;
			return false;
		}
	}
	else{
		if(!(sim_SubThread=AfxBeginThread(thread_SubPSSProcess,NULL)))
		{
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubPSSThread","Failed in starting thread...");
			sim_SubThread=NULL;
			return false;
		}
	}
	//Terminate properly
	sim_SubThread=NULL;
	return true;
}//startSubPSSThread


//METHOD 1:  Process in worker thread. IMPORTANT - No Default Blocking Behaviour
UINT CSIMOpeEngine::thread_SubPSSProcess(LPVOID pParameter)
{
	CString msg;
	BOOL bres=FALSE;

    
	//Jin Jing 160507: record sending job start time to 'monitor.txt' (PSS)
//vicky	writeMonitorFile();

	pEngineControl->writeMonitorFile();


	try{
		msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Enter Sub PSS Thread for Job=%d ^^^^^^^^^^^^^^^^^^^^^^^^^ ",(ctrRunPSS-1));
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubPSSProcess",msg);
		
		isPrevPSSJobComplete=false; //reset

		//Need to write the simulation input file here
		pEngineControl->writeSimInputToFile(&simRequest);

		//Process below waits for AIMSUN to complete run. 
		//But there is a Timeout within the process below, so thread won't dead lock
		bres=startAIMSUN(CSimPty::SOCK_PRIPORT);

		//At this point job is completed
		isPrevPSSJobComplete=true;
	}
	catch(...)
	{
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_SubPSSProcess","Error with thread process");
		return 1;
	}
	msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Exit Sub PSS Thread for Job=%d ^^^^^^^^^^^^^^^^^^^^^^^^^\n",(ctrRunPSS-1));
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubPSSProcess",msg);
	
	  // Jin Jing 160507: delete 'monitor.txt' once PSS application completed

//vicky	fileDelete ();

	pEngineControl->fileDelete();

	return 0;

  
}//thread_SubPSSProcess

//METHOD 1 : Worker thread
//IMPORTANT - no default blocking behaviour
bool CSIMOpeEngine::startSubSSSThread()
{
	CString msg;
	CWinThread *sim_SubThread=NULL;
	CLogger::writeLog(CLogger::TEST,"CSIMOpeEngine","startSubSSSThread","Starting thread .....");
	int ctrMinSSS=0;  //counts the minutes SSS takes to finish job. If too long, must time out

	//Start Thread to send job to SSS
	if (sim_SubThread != NULL)//Thread already exists
	{
		if(!(sim_SubThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubSSSThread","Failed in resuming thread");
			sim_SubThread=NULL;
			return false;
		}
	}
	else{
		sim_SubThread=AfxBeginThread(thread_SubSSSProcess,NULL);
		if(sim_SubThread==NULL){
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubSSSThread","Failed in starting thread...");
			sim_SubThread=NULL;

			return false;
		}
		//Can wait for Timeout here but will Main Thread will also wait
		//2nd problem is thread is not killed when timeout.  If timeout and AIMSUN still send smtg over, also v risky
/*		else{
			int timeout=5*1000; //change to millised
			DWORD rt=WaitForSingleObject(sim_SubThread->m_hThread, timeout);
			if(rt==WAIT_TIMEOUT){
				//end socket client
				sockClientOPEForOSE.closeSocketConn(); //Will have problems later when SSS still return with results and Client is dead

				CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubSSSThread","Thread timeout...");
				sim_SubThread=NULL;
				return false;
			}
		}*/
	}
	//Terminate properly
	sim_SubThread=NULL;
	return true;
}//startSubSSSThread

//METHOD 1 : Worker thread
//IMPORTANT - no default blocking behaviour
bool CSIMOpeEngine::startSubSSSThreadToReloadDaily()
{
	CString msg;
	CWinThread *sim_SubThread=NULL;
	CLogger::writeLog(CLogger::TEST,"CSIMOpeEngine","startSubSSSThreadToReloadDaily","Starting thread .....");
	int ctrMinSSS=0;  //counts the minutes SSS takes to finish job. If too long, must time out

	//Start Thread to send job to SSS
	if (sim_SubThread != NULL)//Thread already exists
	{
		if(!(sim_SubThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubSSSThreadToReloadDaily","Failed in resuming thread");
			sim_SubThread=NULL;
			return false;
		}
	}
	else{
		sim_SubThread=AfxBeginThread(thread_SubSSSReloadDailyProcess,NULL);
		if(sim_SubThread==NULL){
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubSSSThreadToReloadDaily","Failed in starting thread...");
			sim_SubThread=NULL;

			return false;
		}
		//Can wait for Timeout here but will Main Thread will also wait
		//2nd problem is thread is not killed when timeout.  If timeout and AIMSUN still send smtg over, also v risky
/*		else{
			int timeout=5*1000; //change to millised
			DWORD rt=WaitForSingleObject(sim_SubThread->m_hThread, timeout);
			if(rt==WAIT_TIMEOUT){
				//end socket client
				sockClientOPEForOSE.closeSocketConn(); //Will have problems later when SSS still return with results and Client is dead

				CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubSSSThreadToReloadDaily","Thread timeout...");
				sim_SubThread=NULL;
				return false;
			}
		}*/
	}
	//Terminate properly
	sim_SubThread=NULL;
	return true;
}//startSubSSSThreadToReloadDaily



//METHOD 1 : Worker thread
//IMPORTANT - no default blocking behaviour
bool CSIMOpeEngine::startSubODMatcherThread()
{
	CWinThread *sim_SubThread=NULL;
	CLogger::writeLog(CLogger::TEST,"CSIMOpeEngine","startSubODMatcherThread","Starting thread .....");

	//Start Thread to wait for sim requests
	if (sim_SubThread != NULL)//Thread already exists
	{
		if(!(sim_SubThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubODMatcherThread","Failed in resuming thread");
			sim_SubThread=NULL;
			return false;
		}
	}
	else{
		if(!(sim_SubThread=AfxBeginThread(thread_SubODMatchProcess,NULL)))
		{
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubODMatcherThread","Failed in starting thread...");
			sim_SubThread=NULL;
			return false;
		}
	}
	//Terminate properly
	sim_SubThread=NULL;
	return true;
}//startSubODMatcherThread

//METHOD 1:  Process in worker thread. IMPORTANT - No Default Blocking Behaviour
UINT CSIMOpeEngine::thread_SubSSSProcess(LPVOID pParameter)
{
	CString msg;
	BOOL bres=FALSE;
	try{
		msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Enter Sub SSS Thread for Job=%d ^^^^^^^^^^^^^^^^^^^^^^^^^ ",(ctrRunSSS-1));
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubSSSProcess",msg);

		isPrevSSSJobComplete=false; //reset

		//IMPORTANT - SimHo 20050901 New design use Socket to ask SSS to launch AIMSUN
		//Only start socket client when need to send smtg to SSSOpeEngine
		if(CSimPty::getProperty("isUseSocketForSSS")=="true"){
			//[1] Connect to Socket Server 1st cos take some time
			sockClientOPEForOSE.startSocketClient();
			BOOL bres3=connectToSSSSocketServer();  //This method has retries in case SSS not started yet

			//[2] Need to write the simulation input file here
			pEngineControl->writeSimInputToFile(&simRequest);

			if(bres3==FALSE)	{
				throw new exception("Unable to connect to SSS Socket Server ");
			}
			else{
				//[3] Send a start msg to SSS
				sendJobStartToOSESockServer();				
	
				//[4] IMPORTANT No blocking behaviour within thread.  If connect on the fly, 
				//Then need to call this socket method explicitly which contains a blocking function (Receive())
				//OUTSTANDING - This Sub thread will wait for socket msg to return before exiting. Be careful of exception, will hang thread
				sockClientOPEForOSE.receiveDataViaSocket();


			}//can connect to Socket Server at SSS
		}//Using socket design to comm with SSS

		//Original design - use AngDirectClient to send python script to SSS. AngServer must be launched in SSS waiting
		else{ //using ang direct client
			//[1] Need to write the simulation input file here
			pEngineControl->writeSimInputToFile(&simRequest);
			
			//[2] Start AIMSUN using AngDirectClient
			bres=startAIMSUN(CSimPty::SOCK_SECPORT);

			//[3] If using AngDirectClient, no way to know if job at SSS is complete.Assume complete here
			isPrevSSSJobComplete=true;
		} //using ang direct client
	}
	catch(exception &e)
	{
		sockClientOPEForOSE.closeSocketConn(); //usually OnClose. but on exception , better close to be safe
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_SubSSSProcess",e.what());
//		return 1;
		//IMPORTANT - SimHo 20050909 Debug for FF. Socket may have problem receiving data, still treat as Job done
		isPrevSSSJobComplete=true;
		return 0; //Don't let the thread give error
	}
	catch(...)
	{
		sockClientOPEForOSE.closeSocketConn(); //usually OnClose. but on exception , better close to be safe
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_SubSSSProcess","Error with thread process, closing socket client, exiting thread");
//		return 1;
		//IMPORTANT - SimHo 20050909 Debug for FF. Socket may have problem receiving data, still treat as Job done
		isPrevSSSJobComplete=true;
		return 0;  //Don't let the thread give error
	}
	msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Exit Sub SSS Thread for Job=%d ^^^^^^^^^^^^^^^^^^^^^^^^^\n",(ctrRunSSS-1));
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubSSSProcess",msg);
	return 0;
}//thread_SubSSSProcess



//METHOD 1:  Process in worker thread. IMPORTANT - No Default Blocking Behaviour
UINT CSIMOpeEngine::thread_SubSSSReloadDailyProcess(LPVOID pParameter)
{
	CString msg;
	BOOL bres=FALSE;
	try{
		msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Enter Sub SSS Thread To Reload Daily ^^^^^^^^^^^^^^^^^^^^^^^^^ ");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubSSSReloadDailyProcess",msg);

		//IMPORTANT - SimHo 20050901 New design use Socket to ask SSS to launch AIMSUN
		//Only start socket client when need to send smtg to SSSOpeEngine
		if(CSimPty::getProperty("isUseSocketForSSS")=="true"){

			//[1] Connect to Socket Server 1st cos take some time.  IMPORTANT - start a different socket client from the one that sends job
			sockClientOPEForOSEReload.startSocketClient();
			BOOL bres3=connectToSSSSocketServerForReload();  //This method has retries in case SSS not started yet

			if(bres3==FALSE)	{
				throw new exception("Unable to connect to SSS Socket Server ");
			}
			else{
				//[3] Send a start msg to SSS
				sendReloadDailyToOSESockServer();		
				
				//After sending msg, close connection. Reconnect at next job
				Sleep(CONNECT_SSSSOCKET_RETRYSEC);  //Don't immediately stop will have error
				sockClientOPEForOSEReload.closeSocketConn();

			}//can connect to Socket Server at SSS
		}//Using socket design to comm with SSS
	}
	catch(exception &e)
	{
		sockClientOPEForOSEReload.closeSocketConn(); //usually OnClose. but on exception , better close to be safe
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_SubSSSReloadDailyProcess",e.what());
		return 0; //Don't let the thread give error
	}
	catch(...)
	{
		sockClientOPEForOSEReload.closeSocketConn(); //usually OnClose. but on exception , better close to be safe
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_SubSSSReloadDailyProcess","Error with thread process, closing socket client, exiting thread");
		return 0;  //Don't let the thread give error
	}
	msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Exit Sub SSS Thread for Reload Daily ^^^^^^^^^^^^^^^^^^^^^^^^^\n");
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubSSSReloadDailyProcess",msg);
	return 0;
}//thread_SubSSSReloadDailyProcess


//METHOD 1:  Process in worker thread. IMPORTANT - No Default Blocking Behaviour
UINT CSIMOpeEngine::thread_SubODMatchProcess(LPVOID pParameter)
{
	CString msg;
	BOOL bres=FALSE;
	int numMatchRequests=0;
	
	try{
		msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Enter OD Match Thread ^^^^^^^^^^^^^^^^^^^^^^^^^ ");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubODMatchProcess",msg);

		//[1] Method 2: Start AIMSUN on the fly
		isODMatchComplete=false;
		startODMatcher();  //this will take some time

		//Method 1: DO NOT keep connecting
		//[1] IMPORTANT - DO NOT call here, Got problems connecting within thread.  OnConnect() is called if within thread
//		bres=TRUE;

		//[2] Method 2: Start SocketClient and connect on the fly. Socket Client will be closed after getting reply
		//if you want to connect on the fly must explicility call receive method
		sockClientOPEForODM.startSocketClient();  //will throw exception if cannot start
		bres=connectToODMatcher();  //This method will perform retries

		//[3] First Reset OD List inside SimRequest
		simRequest.resetODList();

		//[4] If sucessfully connected
		if(bres==TRUE)	{
			//4a Must init first to set DB pwd
			sendInitToODMatcher();

			
			//4b Have to Send Cache to ODMatcher else cannot match
			//Better to cache by veh type for faster spd, so do inside match
//			sendCacheToODMatcher(CSimPty::VEH_CARTAXI,CSimPty::OD_WEATHER_SUNNY,CSimPty::OD_PARAM_INTNOTSET);

			//OUTSTANDING - need to determine weather later. Season not set so ok
			//4b This method below will send 3 different match request for 3 veh type
			//IMPORTANT - Receive reply inside method after each send.  Careful receiveDataViaSocket() is blocking
			numMatchRequests=sendMatchToODMatcher(CSimPty::OD_WEATHER_SUNNY,CSimPty::OD_PARAM_INTNOTSET);

			//4c IMPORTANT - Close AIMSUN after all requests completed
			msg.Format("numMatchRequests=%d Completed, Closing AIMSUN ....",numMatchRequests);
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubODMatchProcess",msg);
			if(CSimPty::getProperty("isODMatcherUsed")!="test"){
				sendKillToODMatcher();

				//4d If connect on the fly, must close, else next connection got problem
				sockClientOPEForODM.closeSocketConn(); 
				isODMatchComplete=true;
			}
		}
		else{
			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubODMatchProcess","Not sending data to OD Matcher");
		}
	 }
	catch(exception &e)
	{
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_SubODMatchProcess",e.what());
		return 0;  //Don't give error to Main Thread
	}
	catch(...)
	{
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_SubODMatchProcess","Error with thread process");
		return 0;  //Don't give error to Main Thread
	}
	msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Exit OD Match Thread ^^^^^^^^^^^^^^^^^^^^^^^^^\n");
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubODMatchProcess",msg);
	return 0;
}//thread_SubODMatchProcess

void CSIMOpeEngine::insertSimActionValueToDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction)
{
	CString msg;
	if(pEngineControl!=NULL){
		pEngineControl->insertSimActionValueToDB(eqtType,vtrIPAction);
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//end insertSimActionValueToDB

void CSIMOpeEngine::getVtrIPAction(CString eqtType,CList<CIPAction,CIPAction&> *vtr_IPAction)
{
	CString msg;
	CIPAction actObjInMap;
	CIPAction ipact;
	int lookupres=0;
	if(pEngineControl!=NULL){

		vector<CIPAction> vtr_OriginalIPAction;
		lookupres=pEngineControl->map_SimActionValue.Lookup(eqtType,vtr_OriginalIPAction);
		if(lookupres!=0){  //Found key
			for(int i=0;i<vtr_OriginalIPAction.size();i++){
				actObjInMap=vtr_OriginalIPAction.at(i);

				//Copy the original actobj
				ipact.copyAction(&actObjInMap);
				msg.Format("EqtType=%s, ActType=%s, SpdLimRed=%g, CompLevel=%g",
							eqtType,ipact.getActType(),ipact.getSpdLimRed(),ipact.getCompLevel());
				CLogger::writeLog(CLogger::TEST,"CSIMOpeEngine","getVtrIPAction",msg);
				vtr_IPAction->AddTail(ipact);
			}
		}
		msg.Format("Copied %d actions from Engine",vtr_IPAction->GetCount());
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","getVtrIPAction",msg);		
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//getVtrIPAction

void CSIMOpeEngine::deleteSimActionValueFromDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction)
{
	CString msg;
	CIPAction actObjInMap;
	CIPAction ipact;
	if(pEngineControl!=NULL){
		pEngineControl->deleteSimActionValueFromDB(eqtType,vtrIPAction);
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//deleteSimActionValueFromDB

int CSIMOpeEngine::getCurCtrRunPSS(){
	return ctrRunPSS;
}

int CSIMOpeEngine::getCurCtrRunSSS(){
	return ctrRunSSS;
}


void CSIMOpeEngine::getVtrIPActionMap(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtr_IPActionMap)
{
	CString msg;
	CIPActionMap actObjInMap;
	CIPActionMap ipactmap;
	CString key;

	if(pEngineControl!=NULL){
		//Must loop thru all objects
		POSITION pos=pEngineControl->map_SimActionMap.GetStartPosition();
		while(pos!=NULL){
			pEngineControl->map_SimActionMap.GetNextAssoc(pos,key,actObjInMap);
			if(actObjInMap.getEqtType()==eqtType && actObjInMap.getIsStoredInDB()==true){
				ipactmap.copyActionMap(&actObjInMap);
				msg.Format("EqtType=%s, EqtID=%s, Flink=%ld, TLink=%ld",
								eqtType,ipactmap.getEqtID(),ipactmap.getFLink(),ipactmap.getTLink());
				CLogger::writeLog(CLogger::TEST,"CSIMOpeEngine","getVtrIPActionMap",msg);
				vtr_IPActionMap->AddTail(ipactmap);
			}
		}
		msg.Format("Copied %d actionMaps from Engine",vtr_IPActionMap->GetCount());
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","getVtrIPActionMap",msg);		
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//getVtrIPActionMap

void CSIMOpeEngine::insertSimActionMapToDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap)
{
	CString msg;
	if(pEngineControl!=NULL){
		pEngineControl->insertSimActionMapToDB(eqtType,vtrIPActionMap);
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//end insertSimActionMapToDB

void CSIMOpeEngine::deleteSimActionMapFromDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap)
{
	CString msg;
	if(pEngineControl!=NULL){
		pEngineControl->deleteSimActionMapFromDB(eqtType,vtrIPActionMap);
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//deleteSimActionMapFromDB

void CSIMOpeEngine::writeNetworkUpdateInputToFile(CString method, CString newNetworkName, CString m_ListZoneAtt,int dayCat, CString controlPlanID){
	CString msg;
	if(pEngineControl!=NULL){
		//IMPORTANT - no need to set day cat or CP ID, these are for devt env only

		//Need to pass in the string zone column attributes
		pEngineControl->writeNetworkUpdateInputToFile(&simRequest,method,newNetworkName,m_ListZoneAtt,controlPlanID);
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//writeNetworkUpdateInputToFile

//METHOD 1 : Worker thread
//IMPORTANT - no default blocking behaviour
bool CSIMOpeEngine::startSubGenerateSPFileThread()
{
	CString msg;
	CWinThread *sim_SubThread=NULL;
	CLogger::writeLog(CLogger::TEST,"CSIMOpeEngine","startSubGenerateSPFileThread","Starting thread .....");

	//Start Thread to wait for sim requests
	if (sim_SubThread != NULL)//Thread already exists
	{
		if(!(sim_SubThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubGenerateSPFileThread","Failed in resuming thread");
			sim_SubThread=NULL;
			return false;
		}
	}
	else{
		if(!(sim_SubThread=AfxBeginThread(thread_SubGenerateSPFileProcess,NULL)))
		{
			CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","startSubGenerateSPFileThread","Failed in starting thread...");
			sim_SubThread=NULL;
			return false;
		}
	}
	//Terminate properly
	sim_SubThread=NULL;
	return true;
}//startSubGenerateSPFileThread


//METHOD 1:  Process in worker thread. IMPORTANT - No Default Blocking Behaviour
UINT CSIMOpeEngine::thread_SubGenerateSPFileProcess(LPVOID pParameter)
{
	CString msg;
	try{
		msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Enter Sub Thread to Generate SP Files ^^^^^^^^^^^^^^^^^^^^^^^^^ ");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubGenerateSPFileProcess",msg);

		//Need to write the simulation input file here
		pEngineControl->writeHistoricalSPFilesBySite();

		pEngineControl->writeHistoricalLPFilesByRCSS();

		((CSimulationApp*)AfxGetApp())->finishGenerateSPFiles();
	}
	catch(...)
	{
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","thread_SubGenerateSPFileProcess","Error with thread process");
		return 1;
	}
	msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Exit Sub Thread to Generate SP Files ^^^^^^^^^^^^^^^^^^^^^^^^^\n");
	CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_SubGenerateSPFileProcess",msg);
	return 0;
}//thread_SubGenerateSPFileProcess

BOOL CSIMOpeEngine::killAIMSUNAtPSS()
{
	CString msg;
	HANDLE	m_hProcess=0L;
	HANDLE	m_hThread=0L;
	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;
	BOOL ret;
	char command[400];
	char cur_dir[400]; //IMPORTANT - must set the current directory for process. Has some effect on AIMSUN home dir

	try{
		//[1] Fill up the required information for process start-up
		if (m_hProcess) { //Close previous handles if any
			CloseHandle(m_hProcess);
			CloseHandle(m_hThread);
		}
		startupinfo.lpReserved	= 0;
		startupinfo.lpDesktop	= NULL;
		startupinfo.lpTitle		= NULL;
		startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
		startupinfo.wShowWindow	= SW_SHOW;
		startupinfo.cbReserved2 = 0;
		startupinfo.lpReserved2 = NULL;
		startupinfo.cb = sizeof(startupinfo);
		//Fill up security attributes
		sec_attrib.bInheritHandle		= TRUE;
		sec_attrib.lpSecurityDescriptor	= NULL;
		sec_attrib.nLength				= sizeof(sec_attrib);

		//[2] IMPORTANT - Fill in Current directory, (a) Executable filepath and (b) Command Line
		sprintf(cur_dir,"%s", CSimPty::FN_AIMSUN); //This will specify the current dir to execute the command

		//Either start a exe direct or bat. May be better to use bat so that it exits on exception 
		//instead of prompting a window that needs manual close
		//sprintf(command,"%s\\angs.bat", CSimPty::FN_AIMSUN);
		
		sprintf(command,"taskkill /f /im %s",CSimPty::FN_OPEPRI_CMD);

		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSimApp","killAIMSUNAtPSS",msg);

		ret = CreateProcess( 
			NULL, 
			command,				// pointer to command line string 
			&sec_attrib,			// process security attributes 
			&sec_attrib,			// thread security attributes 
			TRUE,					// handle inheritance flag 
			NORMAL_PRIORITY_CLASS,	// creation flags 
			NULL,					// pointer to new environment block 
			cur_dir,					// pointer to current directory name. Originally NULL
			&startupinfo,			// pointer to STARTUPINFO 
			&proc_info				// pointer to PROCESS_INFORMATION 
		);
		m_hProcess	= proc_info.hProcess;
		m_hThread	= proc_info.hThread;

		//[4] IMPORTANT - The following processes are blocked if called within a Timer process
		//METHOD 1:  If not called within Timer, no blocking behaviour
		CLogger::writeLog(CLogger::DBG,"CSimApp","killAIMSUNAtPSS","Killing AIMSUN process at PSS ......");

		//[5] Just timeout if unable to kill
		int timeout=100; //change to millisec
		WaitForSingleObject(m_hProcess, timeout);
		CLogger::writeLog(CLogger::DBG,"CSimApp","killAIMSUNAtPSS","AIMSUN process at PSS killed.... ");
				
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimApp","killAIMSUNAtPSS",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimApp","killAIMSUNAtPSS","Exception caught, unable to kill AIMSUN NG");
		return FALSE;
	}
	return ret;
}//killAIMSUNAtPSS()


//Jin Jing 030507: add function to write current time to the file

//vicky
/*
void CSIMOpeEngine::writeMonitorFile()
{	
	FILE *configFile;
	CString msg;
	
	//1 Open File
	CString filename="C:\\monitor.txt";  

	if ((configFile = fopen(filename, "w")) == NULL) {
		msg.Format("Cannot create file %s",filename);
		TRACE(msg);
	} 

	//2 Generate the password property file
	// Write the comments

	msg = "#done";
    fprintf(configFile, "%s\n", msg);
    // #Wed Apr 20 16:06:16 CST 2005
	CTime ct = CTime::GetCurrentTime();
	msg.Format("#%s", ct.Format("%A %B %d %H:%M:%S %Y"));
	fprintf(configFile, "%s\n", msg);

	TRACE(msg);

	//3 Close file
	if (fclose(configFile) != 0)
	{
	msg.Format("Cannot Close File %s",filename);
	TRACE(msg);
	
	}
    
	msg.Format("Monitor file %s is updated.\n",filename);
	TRACE(msg);
}


//Jin Jing 030507: Delete File function


int CSIMOpeEngine::fileDelete ()
{
	
  CString msg;
  CString filename="C:\\monitor.txt";  

  if( remove( "C:\\monitor.txt" ) != 0 ){  
//  perror( "Error deleting file" );

  msg.Format("Error deleting file\n",filename);
  TRACE(msg);
  }

  else
  
 // puts( "File successfully deleted" );
  msg.Format("File successfully deleted\n",filename);
  TRACE(msg);
  
  return 0;
}
*/