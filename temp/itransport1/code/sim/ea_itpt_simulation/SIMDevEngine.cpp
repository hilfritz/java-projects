// SIMDevEngine.cpp: implementation of the CSIMDevEngine class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "SIMDevEngine.h"
#include "SimPty.h"
#include "SimRequest.h"
#include <afxtempl.h>  //for CList,CMap
#include "CorbaSIM.h"
#include <process.h>
#include <afxsock.h> //For CSocket
#include "SocketServer.h"
#include "SocketReceiver.h"
#include "DBConnect.h"
#include "EngineControl.h" 

#include "SimIR.h"
#include "SimIP.h"
#include "IPAction.h" 
#include <afxtempl.h> //For CMap,CList
#include "GlideSite.h" 
#include "Math.h" 
#include <vector>
#include "LinkData.h" 
#include <direct.h>  //for _getcwd
#include <stdlib.h> //for _getcwd
#include <stdio.h> //for _getcwd
#include "EngineControl.h" 

using std::vector;


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//extern "C" __declspec(dllimport) int  test(int x, int y);

//////////////////////////////////////////////////////////////////////
//Static variables
//////////////////////////////////////////////////////////////////////
CCorbaSIM CSIMDevEngine::corbaSIM;
CSocketServer CSIMDevEngine::sockServer;
CList <CSimRequest, CSimRequest&>  CSIMDevEngine::sim_ReqQueue(1);  //Increase in chunks on 1 object
CMap <int,int,CSocketReceiver,CSocketReceiver&> CSIMDevEngine::socketMap(1);
//Method unused, REMOVE later
//CWinThread* CSIMDevEngine::sim_ReqThread;

CEngineControl* CSIMDevEngine::pEngineControl;


//////////////////////////////////////////////////////////////////////
//Global variables
//////////////////////////////////////////////////////////////////////
//CSocketReceiver sockReceiver;  //Old design, used to receive data from API at AWS


//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
CSIMDevEngine::CSIMDevEngine()
{
	try{
		//[A] Set general paramter, and Init Buffers
		initBuffer();

		//[B] For Calibration & Maint, No need start CORBA
		if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OFFLINE) {
			CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","constructor","Starting SDE for Calibration & Maintenance Tasks ...");
		}
		//[1b] Start Corba to wait for IFM requests.  AEI or SIP
		else if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV){
			bool bres=startCorba();	
		}
		else{
			throw exception("Wrong environment");
		}

		//IMPORTANT - change in design, not using sockets
		//[C] Start socket server to handle certain requests
//		sockServer.startSocketServer(CSimPty::SOCK_PRIPORT); 

	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","constructor",e.what());
	}
}//constructor

CSIMDevEngine::~CSIMDevEngine()
{
}

void CSIMDevEngine::initBuffer()
{
	try{
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","initBuffer","Called");
		//[1] Set general paramter, and Init Buffers 
		if(pEngineControl==NULL){
			pEngineControl=new CEngineControl();
		}
		pEngineControl->clearBuffers();
		
		//[2] Request Param.Set Dynamically , so do not set here

		//[3] Get GLIDE sites that require signal modelling
		pEngineControl->loadGlideSiteFromFile();
		pEngineControl->loadSiteRegionFromDB();
		//get offset from Files (for 4 time periods, 3 Cat)
		pEngineControl->loadOffsetFromFile();
		//Get Signal Timing.  Clears buffer b4 loading

//		pEngineControl->loadSitePlanStatusFromDB();  
		//IMPORTANT - for dev env DO NOT load from DB
		//Requires a list of frequently used SP based on time period of day (smtg like offset)
		pEngineControl->loadSitePlanStatusFromFile(); 

		//[4] Get VMS Action Map and values
		pEngineControl->loadSimActionMapFromDB();
		pEngineControl->loadSimActionValueFromDB();

		//[5] ERP timing
		pEngineControl->loadSimErpLocFromDB(); 
		//Change in design. Now load everything into buffer first, decide what to send later
		pEngineControl->loadErpRateFromDB();

		//[6] Eway Linkage.  
		pEngineControl->loadEwayKmLinkMappingFromDB();
		
		//[7] persistency IRIP.  No need to do for SimDevEngine
		//[8] OD Matcher. No need for DEV cos no current link data
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMDevEngine","initBuffer",e.what());
	}
}//end initBuffer

void CSIMDevEngine::terminateEngine(int reason)
{
	CString msg;
	bool bres=true;
	try{
		//[1] 
//		TRACE("[DBG][CSIMDevEngine][terminateEngine] Called\n");
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","terminateEngine","Called");
		sim_ReqQueue.RemoveAll();

		//[2] IMPORTANT - Do not call this method bcos unknown exception thrown
		//App will call destructor automatically if on exit.  Else chg of env etc must explicitly stop Corba
//		if(reason==CSimPty::TERM_ENV)
//			bres=stopCorba();

		//[3]
		pEngineControl->endDBConnect();
		pEngineControl->clearBuffers();
//		pEngineControl=NULL;
		delete pEngineControl; //prevent mem leak
	}
	catch(exception &e){
		msg.Format("[ERR][CSIMDevEngine][terminateEngine] %s\n",e.what());
		TRACE(msg);
//		CLogger::writeLog(CLogger::ERR,"CSIMDevEngine","terminateEngine",e.what());
	}
	TRACE("[DBG][CSIMDevEngine][terminateEngine] ok\n");
}//end terminateEngine

bool CSIMDevEngine::pauseEngine(int reason)
{
	bool bres=true;
	CString msg;
	if(reason==CSimPty::RELOAD_NS)
		msg.Format("#################### pauseEngine DueNSDown ####################");
	else if(reason==CSimPty::RELOAD_PTY)
		msg.Format("#################### pauseEngine DuePtyFile ####################");
	else if(reason==CSimPty::RELOAD_PWD)
		msg.Format("#################### pauseEngine DuePwdChange ####################");
	else if(reason==CSimPty::RELOAD_FTP)
		msg.Format("#################### pauseEngine DueFTP ####################");
	CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","pauseEngine",msg);

	//[1] Must stop Corba so that DEM cannot send anything over
	if(reason==CSimPty::RELOAD_NS || reason==CSimPty::RELOAD_PTY){
		bres=stopCorba(); 
	}

	//[2] IMPORTANT - must stop DB connections
	if(reason==CSimPty::RELOAD_PWD){
		pEngineControl->endDBConnect();
	}

	//[3] IMPORTANT  Once not receiving data from DEM, we shld stop simulation by setting unknown port
	//Reset port later when NS ok, then jobs can continue to be sent
	CSimPty::setCurrentPort(CSimPty::NA_SOCKPORT); //unknown port

	CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","pauseEngine","#################### Completed ####################");
	return bres;
}//pauseEngine

void CSIMDevEngine::restartEngine(int reason)
{
	CString msg;
	bool bres=true;
	try{
		if(reason==CSimPty::RELOAD_NS)
			msg.Format("#################### restartEngine DueNSDown ####################");
		else if(reason==CSimPty::RELOAD_PTY)
			msg.Format("#################### restartEngine DuePtyFile ####################");
		else if(reason==CSimPty::RELOAD_PWD)
			msg.Format("#################### restartEngine DuePwdChange ####################");
		else if(reason==CSimPty::RELOAD_FTP)
			msg.Format("#################### restartEngine DueFTP ####################");
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","restartEngine",msg);

		//Should not have died
		if(pEngineControl==NULL){
			pEngineControl=new CEngineControl();
			CLogger::writeLog(CLogger::WARN,"CSIMDevEngine","restartEngineDueNSOrPty","EngineControl was down although Engine is not terminated");
		}
		//IMPORTANT - DO NOT clear bcos engine was only paused not terminated
//		pEngineControl->clearBuffers();

		//[1] Better to do this first.  Then restart job
		if(reason==CSimPty::RELOAD_NS || reason==CSimPty::RELOAD_PTY){
			bres=startCorba();
		}

		//[2] Must restart DB
		if(reason==CSimPty::RELOAD_PWD){
			pEngineControl->startDBConnect();
		}

		//[3] IMPORTANT - need to reset port
		CSimPty::setCurrentPort(CSimPty::SOCK_PRIPORT); //always
		
		//[4] Request Param.Set Dynamically

		//[5] Get GLIDE sites that require signal modelling.  Need to redo bcos site filepaths may have changed in pty
		if(reason==CSimPty::RELOAD_PTY){
			pEngineControl->loadGlideSiteFromFile();
			pEngineControl->loadSiteRegionFromDB();
			//get offset from Files (for 4 time periods, 3 Cat)
			pEngineControl->loadOffsetFromFile();
			//Get Signal Timing.  Clears buffer b4 loading
			pEngineControl->loadSitePlanStatusFromFile();
		}

		//[6] Get VMS Action Map and values.  No need redo actually but provided for user triggered reload buffer
		if(reason==CSimPty::RELOAD_PTY){
			pEngineControl->loadSimActionMapFromDB();
			pEngineControl->loadSimActionValueFromDB();
		}

		//[7] ERP timing. Need to redo bcos VOT might have changed in pty file
		if(reason==CSimPty::RELOAD_PTY){
			pEngineControl->loadSimErpLocFromDB(); 
			pEngineControl->loadErpRateFromDB();
		}
		
		//[8] Eway Linkage.  No need redo actually but provided for user triggered reload buffer
		if(reason==CSimPty::RELOAD_PTY){
			pEngineControl->loadEwayKmLinkMappingFromDB();
		}

		//[9] persistency IRIP.  No need to do for SimDevEngine

		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","restartEngine","#################### Completed ####################");
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMDevEngine","restartEngineDueNSOrPty",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMDevEngine","restartEngineDueNSOrPty","Unknown exception");
	}
}//end restartEngineDueNSOrPty


//METHOD 1 : Worker thread
bool CSIMDevEngine::startThread()
{
	CWinThread *sim_ReqThread=NULL;
	CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","startThread","Starting thread .....");

	//Start Thread to wait for sim requests
	if (sim_ReqThread != NULL)//Thread already exists
	{
		if(!(sim_ReqThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","startThread","Failed in resuming thread");
			sim_ReqThread=NULL;
			return false;
		}
	}
	else{
		if(!(sim_ReqThread=AfxBeginThread(thread_HandleSimReq, this)))
		{
			CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","startThread","Failed in starting thread...");
			sim_ReqThread=NULL;
			return false;
		}
	}
	//Terminate properly
	sim_ReqThread=NULL;
	return true;
}//startThread


//Process in worker thread to handle sim requests
UINT CSIMDevEngine::thread_HandleSimReq(LPVOID pParameter)
{
	CString msg;
	int reqCount=0;
	CString reqType="";
	int currentPort=CSimPty::getCurrentPort();

	try{
		reqCount=sim_ReqQueue.GetCount();
		msg.Format(" ++++++++++++++++++ Enter Thread  NumReq=%d ++++++++++++++++++ ",reqCount);
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","thread_HandleSimReq",msg);

		if(reqCount>0 && currentPort==CSimPty::SOCK_PRIPORT){
			//[1] Get Request from queue
			CSimRequest req=sim_ReqQueue.GetHead();
			reqType=req.getReqType();
			msg.Format("NumReq=%d, Remove ReqID=%d from top of queue",reqCount, req.getReqID());
			CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","thread_HandleSimReq",msg);
		
			//[2a] Signal Timing. No need reload cos already loaded at init. Checking of daycat at writeSignalToFile
//			pEngineControl->loadSitePlanStatusFromFile();

			//[2b] Get ERP Rate.  No need to reload cos already loaded at init. Checking of erp times at writeERPToFile
//			pEngineControl->loadErpRateFromDB();


			//IMPORTANT - Need to write the simulation input file here
			pEngineControl->writeSimInputToFile(&req);

			//[2] Start AIMSUN to handle request
			//During this process, AIMSUN will seek a socket connection, receive data from SDE & send results to SDE 
			BOOL bres=startAIMSUN(&req);
		}
		else if(reqCount<=0){
			CLogger::writeLog(CLogger::WARN,"CSIMDevEngine","thread_HandleSimReq","No requests in queue, Should not be called, please check codes!");
		}
		else if(currentPort!=CSimPty::SOCK_PRIPORT){
			msg.Format("## Not Sending Job because Unknown PORT=%d",currentPort);
			CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","thread_HandleSimReq",msg);
		}

	}
	catch(...)
	{
		CLogger::writeLog(CLogger::ERR,"CSIMDevEngine","thread_HandleSimReq","Error with thread process");
		return 1;
	}
	
	//IMPORTANT - change in design, not using sockets
	//Regardless of whether request is handled sucessfully
	//[3] Remove socket connection
//	socketMap.RemoveKey(CSimPty::SOCK_PRIPORT);
//	msg.Format("Remove from SocketMap, Num of connected socket=%d",socketMap.GetCount());
//	CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","thread_HandleSimReq",msg);
		
	//[4] Remove request else buffer will grow
	sim_ReqQueue.RemoveHead(); //remove requests after handling it
	reqCount=sim_ReqQueue.GetCount();

	//[5] SimHo 20051118 Must clear IR and IP buffer at Engine Control also
	pEngineControl->clearIRBuffer();
	pEngineControl->clearIPBuffer();

	msg.Format(" ++++++++++++++++++ Exit Thread  NumReq=%d ++++++++++++++++++ ",reqCount);
	CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","thread_HandleSimReq",msg);
	return 0;
}//thread_HandleSimReq


//Here will pass in a copy of IR and IP
bool CSIMDevEngine::addReqToQueue(CSimRequest req,CList <CSimIR, CSimIR&> *vtr_SimIR,CList <CSimIP, CSimIP&> *vtr_SimIP)
{
	CString msg;
	int currentQueueSize=sim_ReqQueue.GetCount();
	
	//IMPORTANT - Need to control license bcos IFM can be installed anywhere and multiple requests can be sent
	//Need to check port bcos if NS down, will pause engine
	if(CSimPty::getCurrentPort()!=CSimPty::SOCK_PRIPORT){
		msg.Format("Unknown Port=%d, not sending job", CSimPty::getCurrentPort());
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","addReqToQueue",msg);
		return false;
	}
	else{//correct port
		if(currentQueueSize>=CSimPty::MAX_LICENSES){
			msg.Format("currentQueueSize=%d >= Max num of licenses=%d, not sending job", currentQueueSize,CSimPty::MAX_LICENSES);
			CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","addReqToQueue",msg);
			return false;
		}
		else{
			//[1] Add the request to queue.  IR and IP keep at buffer in CEngineControl
			sim_ReqQueue.AddTail(req);
			POSITION pos=vtr_SimIR->GetHeadPosition();
			for(int i=0;i<vtr_SimIR->GetCount();i++){
				CSimIR simir=vtr_SimIR->GetNext(pos);
				pEngineControl->addIRToQueue(req.getReqType(),&simir);
			}

			POSITION pos2=vtr_SimIP->GetHeadPosition();
			for(int j=0;j<vtr_SimIP->GetCount();j++){
				CSimIP simip=vtr_SimIP->GetNext(pos2);
				pEngineControl->addIPToQueue(req.getReqType(),&simip);  //WIll convert cmds to actions here
			}

			msg.Format("Add key=REQ_ID=%d, Type=%s, sim_ReqQueue Size=%d",req.getReqID(),req.getReqType(),sim_ReqQueue.GetCount());
			CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","addReqToQueue",msg);
		
			//[2] Start separate worker thread to handle this req. Don't hold up CORBA else will timeout
			startThread();
			//startThread(sim_ReqThread);
			CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","addReqToQueue","Exit so as not to delay CORBA return");
			return true;
		}//<max licenses
	}//correct Port
}//end addReqToQueue



bool CSIMDevEngine::startCorba()
{
	//Start SIM Corba Server for IFM
	CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","startCorba","Start SIM Corba Server to listen to requests from IFM ...");
	bool bres=corbaSIM.launchServerForIFM();
	return bres;
}//startCorba

bool CSIMDevEngine::stopCorba()
{
	CString msg;
	bool bres=true;
	try{
		//Start SIM Corba Server for IFM
		TRACE("[DBG][CSIMDevEngine][stopCorba] Stop SIM Corba Server to listen to requests from IFM ...\n");
	//	CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","stopCorba","Stop SIM Corba Server to listen to requests from IFM ...");
		bres=corbaSIM.stopServerForIFM();
	}
	catch(exception &e){
		msg.Format("[CSIMDevEngine][stopCorba] :Error=%s ...\n",e.what());
		TRACE(msg);
	}
	TRACE("[DBG][CSIMDevEngine][stopCorba] ok\n");
	return bres;
}//stopCorba

//Use Standard Process Call (CreateProcess) to call AIMSUN NG
//Then connect to socket started by DLL
BOOL CSIMDevEngine::startAIMSUN(CSimRequest *preq)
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
		CString reqType=preq->getReqType();
		int reqID=preq->getReqID();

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
//		sprintf(cur_dir,"%s", CSimPty::FN_AIMSUN); //set to be ntwk specific so that Python script is generic
		sprintf(cur_dir,"%s", CSimPty::FD_DEV_NETWKDIR); //set to be ntwk specific so that Python script is generic

		//2a For Calibration, Use Primary Network & param
		if(reqType.Compare(CSimPty::REQ_CAL)==0){
			if(CSimPty::FN_CALIB_CMD.Find("angserver")>=0){//use python script if call angserver.exe
				sprintf(command,"%s\\%s -script %s\\%s", 
					CSimPty::FN_AIMSUN,CSimPty::FN_CALIB_CMD, 
					CSimPty::FD_DEV_NETWKDIR,CSimPty::FN_CALIB_PY);
			}
			else{ //Using aimsun-ng.exe (GUI)
				sprintf(command,"%s\\%s %s\\%s", CSimPty::FN_AIMSUN,CSimPty::FN_CALIB_CMD, 
					CSimPty::FD_DEV_NETWKDIR,CSimPty::NETWORKNAME);
			}
		}//end calibration
		else if(reqType.Compare(CSimPty::REQ_AEI)==0 || 
					reqType.Compare(CSimPty::REQ_SIP)==0) {
			if(CSimPty::FN_DEV_CMD.Find("angserver")>=0){//use python script if call angserver.exe
				sprintf(command,"%s\\%s -script %s\\%s", 
					CSimPty::FN_AIMSUN,CSimPty::FN_DEV_CMD, 
					CSimPty::FD_DEV_NETWKDIR,CSimPty::FN_DEV_PY);
			}
			else{ //Using  aimsun-ng.exe (GUI)
				sprintf(command,"%s\\%s %s\\%s", CSimPty::FN_AIMSUN,CSimPty::FN_DEV_CMD, 
					CSimPty::FD_DEV_NETWKDIR,CSimPty::NETWORKNAME);
			}
		}//end AEI/SIP

		//[3] Call Standard Function
		msg.Format("Cmd for %s=%s",reqType,command);
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","startAIMSUN",msg);
		msg.Format("cur_dir=%s",cur_dir);
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","startAIMSUN",msg);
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

		//[4] IMPORTANT - Wait for Socket Client at AIMSUN to seek connection
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","startAIMSUN","Waiting for AIMSUN to complete simulation runs......");

		//[5] Must Wait for AIMSUN to close before proceeding
		//IMPORTANT - there is a time out for this wait
		int timeout=CSimPty::SIM_DURSEC*1000; //change to millised
		WaitForSingleObject(m_hProcess, timeout);
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","startAIMSUN","AIMSUN NG finish simulation run .... ");

		//[6] Compute Calibration Results
		if(reqType.Compare(CSimPty::REQ_CAL)==0){
			//Method 1 Compute TT err
//			((CSimulationApp*)AfxGetApp())->computeCalibErrorPathBased();
			//Method 2 Compute Vol Err
			((CSimulationApp*)AfxGetApp())->computeCalibErrorLinkBased();
		}//end calib req
		//IMPORTANT - not using sockets
		else if(reqType.Compare(CSimPty::REQ_AEI)==0 || reqType.Compare(CSimPty::REQ_SIP)==0){
			loadSimOutputFromFile(reqID);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMDevEngine","startAIMSUN",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMDevEngine","startAIMSUN","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//startAIMSUN()

//Called from CSocketServer OnAccept()
//Format and Send Simulation input e.g. IR, IP, OD matrix to AIMSUN
void CSIMDevEngine::sendInputDataToAIMSUN()
{
	CLogger::writeLog(CLogger::WARN,"CSIMDevEngine","sendInputDataToAIMSUN","No longer using sockets, pls check codes");
/* REMOVE later, change in design, no longer using sockets
	CString msg;
	CString strbuffer;				
	CString strIRIPbuffer;				
	try{
		CSimRequest simreq=sim_ReqQueue.GetHead(); //1 request should be 1 IR and 1 IP for now

		//[1] Process Requests to AIMSUN format (REQ, reqID, reqType, SDate,STime,EDate,ETime,Duration,Range,NumIR,NumIP)
		int numIRLinks=0; //Possible that IR span across multiple links, not just one downstream link id
		//IMPORTANT -IR is defined differently from AIMSUN incidents
		//>1 incident to represent 1 IR when a) >1 lane blocked b) >span across 1 link
		int numInc=0; 
		int numActions=0;

		//[2]Process IR to AIMSUN Format
		CArray<int, int> vtr_LanesBlk;
		CString strlaneblk;
		int lanenum;

		for(int i=0;i<simreq.getNumOfIR();i++){
			CSimIR simir=simreq.getSimIR(i);
			numIRLinks=simir.getNumLinkIDForIR();

			//2a Lane blockage
			strlaneblk=simir.getLaneBlockage();
			for(int m=5;m<strlaneblk.GetLength();m++){ //omit shoulder first
				if(strlaneblk[m]==CSimPty::IR_LANE_EVENT || strlaneblk[m]==CSimPty::IR_LANE_CLOSED_LTA || strlaneblk[m]==CSimPty::IR_LANE_CLOSED_EVENT){
					lanenum=strlaneblk.GetLength()-m;
					vtr_LanesBlk.Add(lanenum);
//					TRACE("Lane blocked=%d\n",lanenum);
				}
			}//run thru all lanes

			//2b IR StartTime & Duration
			//Run thru all links assoc with this IR, 1 link 1 inc since in AIMSUN cannot define inc across links
			for(int j=0;j<numIRLinks;j++){
				//Run thru all lanes blocked, 1 lane 1 inc
				for(int n=0;n<vtr_LanesBlk.GetSize();n++){
					msg.Format("IR,%ld,%ld,%d,%g,%g,%d,%d,",
							simir.getIRID(),
							simir.getLinkIDFromList(j),
							vtr_LanesBlk.GetAt(n),
							simir.getDistToUpnodeFromList(j),
							simir.getLengthFromList(j),		//missing length of inc
							simir.getStartTimeInSec(),
							(simir.getEndTimeInSec()-simir.getStartTimeInSec())
					);
	//				TRACE("2 %s",msg);
					strIRIPbuffer=strIRIPbuffer+msg;
					numInc++;
				}//run thru lanes
			}//run thru all downstream links
			vtr_LanesBlk.RemoveAll();
		}//run thru num of IR

		//[3] Process IP to AIMSUN Format
		for(int k=0;k<simreq.getNumOfIP();k++){ //IMPORTANT - run through to get All IP
			//outstanding - Assume correspond in index bcos unable to use CMap in CSimRequest
			CSimIP simip=simreq.getSimIP(k);
			CSimIR simir=simreq.getSimIR(k); 
			numIRLinks=simir.getNumLinkIDForIR();

			//Run thru all downstream links, 1 link 1 inc since in AIMSUN cannot define inc across links
			for(int m=0;m<numIRLinks;m++){
				//Run through all cmds inside IP, convert to AIMSUN actions
				for(int p=0;p<simip.getNumCmds();p++){
					CIPCmd ipcmd=simip.getIPCmd(p);
					//outstanding - Convert CmdParamList to AIMSUN Action type
					msg.Format("IP,%s,%ld,%ld,%g,%s,%g,",
							CSimPty::ACT_CHGSPD, //Action Type
							simir.getIRID(),
							simir.getLinkIDFromList(m),
							10.0, //OUSTANDING - reduction in speed
							"NULL", //Veh types
							100.0 //Compliance Level
					);
	//				TRACE("3 %s",msg);
					strIRIPbuffer=strIRIPbuffer+msg;
					numActions++;
				}//run thru cmds
			}//run thru all downstream links
		}//run thru IP

		//Put to last bcos need to count IR & IP Actions
		msg.Format("REQ,%d,%s,%d,%d,%d,%d,%d,%d,%d,%d,", 
				simreq.getReqID(),
				simreq.getReqType(),
				simreq.getStartDateInInt(),
				simreq.getStartTimeInSec(),
				simreq.getEndDateInInt(),
				simreq.getEndTimeInSec(),
				simreq.getDurationInSec(),
				simreq.getRange(),
				numInc,
				numActions
			);
//		TRACE("1 %s",msg);
		strbuffer=msg+strIRIPbuffer;		
		
		msg.Format(";\0"); //Add null to end
		strbuffer=strbuffer.Left(strbuffer.GetLength()-1)+msg;

		//[4] outstanding - process OD Matrix

		//[5] Accept socket connection from client and Send msg to AIMSUN
		sockServer.acceptSocketConn(&sockReceiver);  //outstanding - sockReceiver is global
		socketMap.SetAt(CSimPty::SOCK_PRIPORT,sockReceiver);
		msg.Format("Add to SocketMap, Num of connected sockets=%d,",socketMap.GetCount());
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","sendInputDataToAIMSUN",msg);
		//Send data to AIMSUN
		if(strbuffer.GetLength()<500)  //IMPORTANT - cannot TRACE when CString is too long
			CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","sendInputDataToAIMSUN",strbuffer);
		else
			CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","sendInputDataToAIMSUN","Not printing msg as buffer is too long for TRACE");

		sockReceiver.sendDataViaSocket(strbuffer);
	}
	catch(...){
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","sendInputDataToAIMSUN","Error encountered");
	}*/
}//end sendInputDataToAIMSUN

//Called by CSocketReceiver OnReceive when client sends smtg
void CSIMDevEngine::processResultsFromAIMSUN(CString buffermsg)
{
	CLogger::writeLog(CLogger::WARN,"CSIMDevEngine","processResultsFromAIMSUN","No longer using sockets, pls check codes");
/* REMOVE later, change in design, no longer using sockets
	CString msg;
	char seps[]   = ",";
	char *token;
	char *strInput;

	int reqID;
	CString reqType;
	CString strEndDate;
	int endTime;
	float spd=0.0;
	int delay=0;
	int density=0;
	int timerestorelos=65;

	CArray<CString, CString> rdList;
	CArray<float, float> qLength;
	float fTemp;
	fTemp = 1.5;
	qLength.Add(fTemp);
//			fTemp = 2.5;
//			qLength.Add(fTemp);
	CString sTemp; 
	sTemp = "BKE";
	rdList.Add(sTemp);
//			sTemp = "CTE";
//			rdList.Add(sTemp);

	try{
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","processResultsFromAIMSUN",buffermsg);

		//[1] - Format & Send to IFM via CORBA
		strInput=_strdup(LPCTSTR(buffermsg));
		token = strtok(strInput, seps );  //Header=REQ
		for(int i=0;i<8;i++){
//			TRACE("i=%d  %s\n",i,token);
			if(i==1) reqID=atoi(token); //get ReqID
			else if(i==2) reqType=LPCTSTR(token);
			else if(i==3) strEndDate=LPCTSTR(token);  //ddmmyyyy
			else if(i==4) endTime=atof(token); //in seconds
			else if(i==5) spd=atof(token);
			else if(i==6) delay=atoi(token);
			else if(i==7){
				density=atoi(token);
//				TRACE("ReqID=%d, Type=%s, density=%d,delay=%d \n",reqID,reqType,density,delay);
			}

			token = strtok( NULL, seps ); //get next token
		}//run thru all tokens
		free(strInput);
		int nYear=atoi(strEndDate.Mid(0,4)); //IMPORTANT - format is yyyyMMdd
		int nMonth=atoi(strEndDate.Mid(4,2));
		int nDay=atoi(strEndDate.Mid(6,2));
		int nHour=endTime/3600;
		int nMin=(endTime/60)-nHour*60;
		int nSec=endTime-nHour*3600-nMin*60;
		CTime endCTime( nYear, nMonth, nDay, nHour, nMin, nSec);

		//Any missing info from CSimRequest, Can search from sim_ReqQueue based on ReqID
//		CSimRequest simreq=sim_ReqQueue.GetHead();

		if(reqType.Compare(CSimPty::REQ_AEI)==0){
			corbaSIM.sendAEIResultsToIFM(reqID,endCTime,spd,delay,density,&rdList,&qLength);
		}
		else if(reqType.Compare(CSimPty::REQ_SIP)==0){
			corbaSIM.sendSIPResultsToIFM(reqID,endCTime,spd,delay,density,timerestorelos,&rdList);
		}	
	}
	catch(...){
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","processResultsFromAIMSUN","Error encountered");
	}*/
}//processResultsFromAIMSUN


//Called after simulation finish running
void CSIMDevEngine::loadSimOutputFromFile(int selectedReqID)
{
	CString msg;
	FILE *configFile;
	CString s1,s2;
	char *strInput;
	char* token;
	char seps[]=",";
	_TCHAR *chrComment=_strdup(LPCSTR(CSimPty::HDR_REQUEST)); //convert CString to char
	int n1;
	CString networkdir;
	int index=0;
	CString strFile;
	bool isResultFound=false;

	int reqID=0;
	CString reqType;
	CString strEndDate;
	int endTime=0;
	float spd=CSimPty::NA_LK_SPD;
	int delay=CSimPty::NA_LK_TTIME;
	int density=CSimPty::NA_LK_DENSITY;

	int timerestorelos=0;
	CArray<CString, CString> rdList;
	CArray<float, float> qLengthList;
	float qLength=0.0;
	CString rdName="";

	try{
		strFile.Format("%s\\SimOutput.txt",CSimPty::FD_DEV_NETWKDIR);
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","loadSimOutputFromFile",strFile);

		//[A] Read results from file. Open File
		if ((configFile = fopen(strFile, "r+")) == NULL)	{
			msg.Format("File not found: %s",strFile);
			CLogger::writeLog(CLogger::ERR,"CSIMDevEngine", "loadSimOutputFromFile",msg);
		}

		//2 String Tokenize
		while ( !feof(configFile)  && isResultFound==false) {//Not end of file yet
			fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
			s2=""+s1; //Must make a copy cos Find clears the contents
			n1=s2.Find(chrComment);

			if(n1>=0) { //Found the header
				int ctr=0;
				strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
				token = strtok(strInput, seps);
				while( token != NULL) 	// While there are tokens in "string"
				{
					//if(ctr==0) //no need do anything
					if(ctr==1){
						reqID=atoi(token);
						if(reqID==selectedReqID) isResultFound=true; 
						else break;//exit no need to read the rest of line
					}
					else if(ctr==2) reqType=token;
					else if(ctr==3) strEndDate=token;  //ddmmyyyy
					else if(ctr==4) endTime=atoi(token); //in seconds					
					else if(ctr==5) spd=atof(token);
					else if(ctr==6) delay=atoi(token);
					else if(ctr==7) density=atoi(token);
					else if(ctr==8 && isResultFound==true) {

						if(reqType.Compare(CSimPty::REQ_AEI)==0){
							int numRds=atoi(token);
							msg.Format("REQ=%d, Type=%s, AveSpd=%g, AveDelay=%d, AveDensity=%d, Num Of Affected Rds=%d",
								reqID,reqType,spd,delay,density,numRds);
							CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","loadSimOutputFromFile",msg);
							for(int r=0;r<numRds;r++){//get rds and q	
								rdName = strtok(NULL, seps); //Rdname
								rdList.Add(rdName); //Add to list

								qLength=atof(strtok(NULL, seps)); //next token
								qLengthList.Add(qLength); //Add to list
								//Remove printing these fields as not synch with IFM
//								msg.Format("  Ctr=%d, Rd=%s, MaxQueue=%g",r,rdName,qLength);
//								CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","loadSimOutputFromFile",msg);
								msg.Format("   Rd=%s",rdName);
								CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","loadSimOutputFromFile",msg);
							}
						}//end AEI
						else if(reqType.Compare(CSimPty::REQ_SIP)==0) {
							timerestorelos=atoi(token);  //Not required yet

							int numRds=atoi(strtok(NULL, seps)); //NextToken
							msg.Format("REQ=%d, Type=%s, AveSpd=%g, AveDelay=%d, AveDensity=%d, Num Of Affected Rds=%d",
								reqID,reqType,spd,delay,density,numRds);
							CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","loadSimOutputFromFile",msg);
							for(int r=0;r<numRds;r++){//get rds
								rdName = strtok(NULL, seps); //Rdname
								rdList.Add(rdName); //Add to list
								//Remove printing these fields as not synch with IFM
//								msg.Format("  Ctr=%d, Rd=%s, TimeRestoreLos=%d",r,rdName,timerestorelos);
//								CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","loadSimOutputFromFile",msg);
								msg.Format("  Rd=%s,",rdName);
								CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","loadSimOutputFromFile",msg);
							}								
						}//end SIP
					}//ctr8

					token = strtok(NULL, seps); //next token
					++ctr;
				}//while still have tokens
				free(strInput);
			}//found header
		}//not end of file
		if(isResultFound==true){
			//OUTSTANDING - should only clear the results we have retrieved from file an leave the rest behind
		
			//[B] aft reading file, format to send to IFM via CORBA
			int nYear=atoi(strEndDate.Mid(0,4)); //IMPORTANT - format is yyyyMMdd
			int nMonth=atoi(strEndDate.Mid(4,2));
			int nDay=atoi(strEndDate.Mid(6,2));
			int nHour=endTime/3600;
			int nMin=(endTime/60)-nHour*60;
			int nSec=endTime-nHour*3600-nMin*60;
			CTime endCTime( nYear, nMonth, nDay, nHour, nMin, nSec);

			if(reqType.Compare(CSimPty::REQ_AEI)==0){
				corbaSIM.sendAEIResultsToIFM(reqID,endCTime,spd,delay,density,&rdList,&qLengthList);
			}
			else if(reqType.Compare(CSimPty::REQ_SIP)==0){
				corbaSIM.sendSIPResultsToIFM(reqID,endCTime,spd,delay,density,timerestorelos,&rdList);
			}		
		}
		else{
			msg.Format("Result Not Found in file for ReqID=%d",selectedReqID);
			CLogger::writeLog(CLogger::WARN,"CSIMDevEngine","loadSimOutputFromFile",msg);
		}

		//4 Close File
		if (fclose(configFile) != 0){
			CLogger::writeLog(CLogger::ERR,"CSIMDevEngine","loadSimOutputFromFile","Cannot close File");
		}
		free(chrComment);
	}
	catch(exception &e)	{
		msg.Format("Error: %s ",e.what());
		CLogger::writeLog(CLogger::ERR,"CSIMDevEngine","loadSimOutputFromFile",msg);
	}
	catch(...)	{
		CLogger::writeLog(CLogger::ERR,"CSIMDevEngine","loadSimOutputFromFile","Error");
	}
}//loadSimOutputFromFile

void CSIMDevEngine::insertSimActionValueToDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction)
{
	CString msg;
	if(pEngineControl!=NULL){
		pEngineControl->insertSimActionValueToDB(eqtType,vtrIPAction);
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//end insertSimActionValueToDB

void CSIMDevEngine::getVtrIPAction(CString eqtType,CList<CIPAction,CIPAction&> *vtr_IPAction)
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
				CLogger::writeLog(CLogger::TEST,"CSIMDevEngine","getVtrIPAction",msg);
				vtr_IPAction->AddTail(ipact);
			}
		}
		msg.Format("Copied %d actions from Engine",vtr_IPAction->GetCount());
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","getVtrIPAction",msg);		
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//getVtrIPAction

void CSIMDevEngine::deleteSimActionValueFromDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction)
{
	CString msg;
	if(pEngineControl!=NULL){
		pEngineControl->deleteSimActionValueFromDB(eqtType,vtrIPAction);
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//deleteSimActionValueFromDB

void CSIMDevEngine::deleteSimActionMapFromDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap)
{
	CString msg;
	if(pEngineControl!=NULL){
		pEngineControl->deleteSimActionMapFromDB(eqtType,vtrIPActionMap);
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//deleteSimActionMapFromDB

void CSIMDevEngine::insertSimActionMapToDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap)
{
	CString msg;
	if(pEngineControl!=NULL){
		pEngineControl->insertSimActionMapToDB(eqtType,vtrIPActionMap);
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//end insertSimActionMapToDB

void CSIMDevEngine::getVtrIPActionMap(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtr_IPActionMap)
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
			
			if(actObjInMap.getEqtType()==eqtType && actObjInMap.getIsStoredInDB()==true){  //only get the required eqt type
				ipactmap.copyActionMap(&actObjInMap);

				//IMPORTANT there may be repeats in this CMap bcos the key is different 
				msg.Format("EqtType=%s, EqtID=%s, EqtLink=%ld, Rd=%s, Dir=%d, Loctype=%d, LocCode=%d, LocDet=%s, Flink=%ld, TLink=%ld",
							eqtType,ipactmap.getEqtID(),ipactmap.getEqtLink(),ipactmap.getIncRd(),
							ipactmap.getIncDir(),ipactmap.getIncLocType(),ipactmap.getIncLocCode(),
							ipactmap.getIncLocDetail(),ipactmap.getFLink(),ipactmap.getTLink());
				CLogger::writeLog(CLogger::TEST,"CSIMDevEngine","getVtrIPActionMap",msg);
				vtr_IPActionMap->AddTail(ipactmap);
			}
		}
		msg.Format("Copied %d actionMaps from Engine",vtr_IPActionMap->GetCount());
		CLogger::writeLog(CLogger::DBG,"CSIMDevEngine","getVtrIPActionMap",msg);		
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//getVtrIPActionMap


void CSIMDevEngine::writeNetworkUpdateInputToFile(CString method, CString newNetworkName, CString m_ListZoneAtt,int dayCat, CString controlPlanID){
	CString msg;
	char* strInput;
	char* token;
	char seps[]="|";  //IMPORTANT - special token to separate msg

	if(pEngineControl!=NULL){
		//Just pass in the a dummy sim request, we need the zone scenario parameters
		CSimRequest simRequest;
		CTime startTime=CSimPty::NA_IR_CTIME; //just pass in arbritary time

		if(method==CSimPty::FN_SETSIGNALCP_PY){//this requires Day Cat info
			CString strTimePeriod;
			int startHour=0;
			int endHour=0;
			POSITION pos=CSimPty::VTR_TIMEPERIOD.GetHeadPosition();
			for(int t=0;t<CSimPty::VTR_TIMEPERIOD.GetCount();t++){
				strTimePeriod=CSimPty::VTR_TIMEPERIOD.GetNext(pos);
				strInput=_strdup(LPCTSTR(strTimePeriod));
				token=strtok(strInput, seps);
				startHour=atoi(token); //Separate using "|"
				token = strtok(NULL, seps); //Next token
				endHour=atoi(token); //Separate using "|"

				if(t==0 || t==1 || t==5){
					if(dayCat==CSimPty::CAT_WKDAY_NIGHT || dayCat==CSimPty::CAT_SAT_NIGHT || dayCat==CSimPty::CAT_SUN_NIGHT){
						break;
					}
				}
				else if(t==2){
					if(dayCat==CSimPty::CAT_WKDAY_AM || dayCat==CSimPty::CAT_SAT_AM || dayCat==CSimPty::CAT_SUN_AM){
						break;
					}
				}
				else if(t==3){
					if(dayCat==CSimPty::CAT_WKDAY_INTER || dayCat==CSimPty::CAT_SAT_INTER || dayCat==CSimPty::CAT_SUN_INTER){
						break;
					}
				}
				else if(t==4){
					if(dayCat==CSimPty::CAT_WKDAY_PM || dayCat==CSimPty::CAT_SAT_PM || dayCat==CSimPty::CAT_SUN_PM){
						break;
					}
				}
				free(strInput);
			}//run thru periods to get start and end hour

			//Get the correct day of week
			if(dayCat==CSimPty::CAT_WKDAY_AM ||
					dayCat==CSimPty::CAT_WKDAY_INTER ||
					dayCat==CSimPty::CAT_WKDAY_PM ||
					dayCat==CSimPty::CAT_WKDAY_NIGHT ){
				startTime=CTime(1980,1,1,startHour,0,0);
			}
			else if(dayCat==CSimPty::CAT_SAT_AM ||
					dayCat==CSimPty::CAT_SAT_INTER ||
					dayCat==CSimPty::CAT_SAT_PM ||
					dayCat==CSimPty::CAT_SAT_NIGHT ){
				startTime=CTime(1980,1,5,startHour,0,0);
			}
			else if(dayCat==CSimPty::CAT_SUN_AM ||
					dayCat==CSimPty::CAT_SUN_INTER ||
					dayCat==CSimPty::CAT_SUN_PM ||
					dayCat==CSimPty::CAT_SUN_NIGHT ){
				startTime=CTime(1980,1,6,startHour,0,0);
			}
			else{
				throw new exception("Unknown Day Cat");
			}
		}//FN_SETSIGNALCP_PY
		//Set some dummy parameters
		simRequest.setReqID(CSimPty::SOCK_PRIPORT);
		simRequest.setReqCtr(1);
		simRequest.setReqType(CSimPty::REQ_CAL);
		simRequest.setRange(CSimPty::NA_REQ_RANGE); 
		simRequest.setStatisticsIntervalInSec(CSimPty::SIM_DURSEC); 
		simRequest.setDetectionIntervalInSec(0);
		//IMPORTANT -set start time will set day cat as well, then the corresponding signal timing will be written to file
		simRequest.setStartTime(startTime);

		pEngineControl->writeNetworkUpdateInputToFile(&simRequest,method,newNetworkName,m_ListZoneAtt,controlPlanID);
	}
	else{
		throw exception("EngineControl not instantiated yet, function unavailable");
	}
}//writeNetworkUpdateInputToFile
