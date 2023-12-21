// SIMOpeSecEngine.cpp: implementation of the CSIMOpeSecEngine class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "SIMOpeSecEngine.h"

#include "SimIR.h"
#include "SimIP.h"
#include "SimPty.h"
#include "CorbaSIM.h" 
#include "IPAction.h" 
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
#include "SocketAsyncServer.h" 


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
CSimRequest CSIMOpeSecEngine::simRequest;

//-------Socket but no longer used
CMap <int,int,CSocketReceiver,CSocketReceiver&> CSIMOpeSecEngine::socketMap(1);
CSocketServer CSIMOpeSecEngine::sockSecServer;
bool CSIMOpeSecEngine::isMainThreadTerminated;
bool CSIMOpeSecEngine::isCurSSSJobComplete;  //tracks whether AIMSUN has finished prev job
bool CSIMOpeSecEngine::isSocketServerClose=true;  //tracks whether socket server has started
CEngineControl* CSIMOpeSecEngine::pEngineControl;

//Not used cos CAsyncSocket is non blocking
//CSocketAsyncServer CSIMOpeSecEngine::sockSecServer2;

//////////////////////////////////////////////////////////////////////
// Global Variables
//////////////////////////////////////////////////////////////////////
CSocketReceiver sockReceiverOSEFromOPE;  //Socket receiver at OpeSecEngine to job requests from OpePriEngine
CSocketReceiver sockReceiver2OSEFromOPE;  //For receiving reload daily requests when first socket receiver is busy with job requests


//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CSIMOpeSecEngine::CSIMOpeSecEngine()
{
	CString msg;
	try{		
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","constructor","Called");

		initBuffer();  //nothing much done inside. dummy request started

				
		//METHOD 1 (NoThread+CSocket)
		//[1] - Start socket server to listen to PSS requests. If called here, will call client will call OnAccept automatically
		if(CSimPty::getProperty("isUseSocketForSSS")=="true"){
			startSocketServer(); //this will start socket server
		}
		//METHOD 2 (Thread+CSocket) - Not working bcos of CSocket blocking behaviour
		//Comment the above code and Start socket server WITHIN thread
		//Then stop socket server within thread during daily reload

		//[2]  Start thread to control Hourly update OD, Signal Timings,ERP Charges, etc
		//The thread also control every 15 min call PSS and SSS alternatively
		startMainThread();
		
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","constructor",e.what());
	}
}//end Constructor

CSIMOpeSecEngine::~CSIMOpeSecEngine()
{

}//end destructor

void CSIMOpeSecEngine::initBuffer()
{
	try{		
		CTime curTime=CTime::GetCurrentTime();
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","initBuffer","Called");

		//[1] Set general paramter, and Init Buffers 
		if(pEngineControl==NULL){
			pEngineControl=new CEngineControl();
		}
		pEngineControl->clearBuffers();

		//[2] Request Param. Not very Important to Sec Engine, just init to store recieved param via socket
		simRequest.setReqType(CSimPty::REQ_PDT);
		simRequest.setRange(CSimPty::NA_REQ_RANGE);  //Not relevant to PDT
		simRequest.setStatisticsIntervalInSec(CSimPty::SIM_DURSEC);  //IMPORTANT - for PDT, we only want to collect stats at the end of the sim period
		simRequest.setDetectionIntervalInSec(0); //No need to collect detection data for PDT

		//[3] Get GLIDE sites that require signal modelling
//		pEngineControl->loadGlideSiteFromFile();
//		pEngineControl->loadSiteRegionFromDB();
		//get offset from Files (for 4 time periods, 3 Cat)
//		pEngineControl->loadOffsetFromFile();
		//Get Signal Timing.  Clears buffer b4 loading
//		pEngineControl->loadSitePlanStatusFromDB(); //Need to do at init so buffer is not empty

		//[4] Get VMS Action Map and values
//		pEngineControl->loadSimActionMapFromDB();
//		pEngineControl->loadSimActionValueFromDB();

		//[5] ERP timing
//		pEngineControl->loadSimErpLocFromDB();
		//IMPORTANT - loads all rates into buffer. What to send decide at writeERPToFile
//		pEngineControl->loadErpRateFromDB(); 

		//[6] Eway Linkage
//		pEngineControl->loadEwayKmLinkMappingFromDB();

		//[7] persistency IRIP.  Better to be last, need simactionmap data
/*		if(CSimPty::getProperty("isIRIPPersistent")=="true"){
			pEngineControl->loadIRFromDB();
			pEngineControl->loadIPFromDB();
		}*/

		//[8] Mapping btw det and link.  To detemine links are used for OD Match
/*		if(CSimPty::getProperty("isODMatcherUsed")=="true"){
			pEngineControl->loadLinkIDForODMatchFromFile(CSimPty::FN_DETLINKMAP);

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
		}//end isODMatcherUsed=true*/
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","initBuffer",e.what());
	}
}//end initBuffer

//Auto Called when OnAccept for socket not within thread
void CSIMOpeSecEngine::associateReceiverWithServer(){
	try{
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","associateReceiverWithServer","Passing SocketReceiver to SocketServer ...");
		sockSecServer.acceptSocketConn(&sockReceiverOSEFromOPE);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","associateReceiverWithServer",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","associateReceiverWithServer","Unknown error");
		throw;
	}
}//end associateReceiverWithServer

//Auto Called when OnAccept for socket not within thread
void CSIMOpeSecEngine::associateReceiver2WithServer(){
	try{
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","associateReceiver2WithServer","Passing SocketReceiver to SocketServer ...");
		sockSecServer.acceptSocketConn(&sockReceiver2OSEFromOPE);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","associateReceiver2WithServer",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","associateReceiver2WithServer","Unknown error");
		throw;
	}
}//end associateReceiver2WithServer


//Not used cos CAsyncSocket is non blocking
/*
//Auto Called when OnAccept for socket not within thread
void CSIMOpeSecEngine::associateReceiverWithServer2(){
	try{
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","associateReceiverWithServer2","Passing SocketReceiver to SocketServer ...");
		sockSecServer2.acceptSocketConn(&sockReceiverOSEFromOPE);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","associateReceiverWithServer2",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","associateReceiverWithServer2","Unknown error");
		throw;
	}
}//end associateReceiverWithServer2
*/

//Called when CSocketReceiver:OnReceive
void CSIMOpeSecEngine::receiveAndStartAIMSUN(CString receivedMsg){
	CString msg;
	char seps[]   = "=,";
	char *token;
	char *strInput;

	int reqID=CSimPty::NA_REQID;
	int reqCtr=0;
	int duration=CSimPty::NA_REQ_DUR;
	int range=CSimPty::NA_REQ_RANGE;
	int startTimeInSec=0;
	int endTimeInSec=0;
	CString reqType="";
	CString startDate="";
	CString endDate="";
	int year=0;
	int month=0;
	int day=0;

	try{
		msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Enter Job at SSS ^^^^^^^^^^^^^^^^^^^^^^^^^ ");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","receiveAndStartAIMSUN",msg);

		pEngineControl->writeMonitorFile();

		isCurSSSJobComplete=false;  //reset

//		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","receiveAndStartAIMSUN",receivedMsg);
		//[1] tokenize the msg
		strInput=_strdup(LPCTSTR(receivedMsg));
		token = strtok(strInput, seps );  //Header=REQ
		for(int i=0;i<10;i++){
//			TRACE("i=%d  %s\n",i,token);
			if(i==1) reqID=atoi(token); //get ReqID
			else if(i==2) reqCtr=atoi(token); 
			else if(i==3) reqType=LPCTSTR(token);
			else if(i==4) startDate=LPCTSTR(token); 
			else if(i==5) startTimeInSec=atoi(token); 
			else if(i==6) endDate=LPCTSTR(token); 
			else if(i==7) endTimeInSec=atoi(token); 
			else if(i==8) duration=atoi(token); 
			else if(i==9) range=atoi(token); 
			token = strtok( NULL, seps ); //get next token
		}//run thru all tokens
		free(strInput);
		msg.Format("Req=%d, Job=%d, Type=%s, StartDate=%s, StartTime=%d, EndDate=%s, EndTime=%d, Dur=%d, Range=%d",
			reqID,reqCtr,reqType,startDate,startTimeInSec,endDate,endTimeInSec,duration,range);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","receiveAndStartAIMSUN",msg);

		//Validity Check
		if(reqID==CSimPty::NA_SOCKPORT){//smtg wrong, PSS won't send this
			msg.Format("Unknown Port=%d, probably due to Socket Error. Not starting job at SSS",reqID);
			CLogger::writeLog(CLogger::WARN,"CSIMOpeSecEngine","receiveAndStartAIMSUN",msg);
		}
		else{
			year=atoi(startDate.Mid(0,4));
			month=atoi(startDate.Mid(4,2));
			day=atoi(startDate.Mid(6,2));
			CTime startCTime=CTime(year,month,day,0,0,startTimeInSec);
			
			simRequest.setReqID(reqID);
			simRequest.setReqCtr(reqCtr);
			simRequest.setReqType(reqType);
			simRequest.setStartTime(startCTime);
			simRequest.setDurationInSec(duration);
			simRequest.setRange(range);

			//IMPORTANT - start a separate thread for the job in case AIMSUN hangs, shld not affect Main Engine
			startSubSSSThread();
		}
	}
	catch(exception &e){//no thread started
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","receiveAndStartAIMSUN",e.what());
	}
	catch(...){//no thread started
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","receiveAndStartAIMSUN","unknown error");
	}
}//receiveAndStartAIMSUN


BOOL CSIMOpeSecEngine::startAIMSUN(){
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
//		sprintf(cur_dir,"%s", CSimPty::FN_AIMSUN); //set to be ntwk specific so that Python script is generic
		sprintf(cur_dir,"%s", CSimPty::FD_SEC_NETWKDIR);

		//2a Use AngDirectClient method. SSS python script is located at PSS PriNetwork folder.
		//IMPORTANT - this should never be called in this class bcos this should be called at PSS
		if(CSimPty::FN_OPESEC_CMD.Find("angdirectclient")>=0){
			sprintf(command,"%s\\%s -nogui -server %s:%d -script  %s\\%s",
				CSimPty::FN_AIMSUN,CSimPty::FN_OPESEC_CMD,
				CSimPty::SSS_ADD,CSimPty::SOCK_ANGSERVERPORT,
				CSimPty::FD_PRI_NETWKDIR,CSimPty::FN_OPESEC_PY);
			msg.Format("Wrong Cmd Called: %s",command);
			throw new exception(msg);
		}
		//2b Use AngServer method, SSS python script is located at SSS SecNetwork folder
		else if(CSimPty::FN_OPESEC_CMD.Find("angserver")>=0){
			sprintf(command,"%s\\%s -script %s\\%s", CSimPty::FN_AIMSUN,
				CSimPty::FN_OPESEC_CMD,CSimPty::FD_SEC_NETWKDIR,
				CSimPty::FN_OPESEC_PY);
		}
		//2c Using aimsun_ng.exe (GUI)
		else{
			sprintf(command,"%s\\%s %s\\%s", CSimPty::FN_AIMSUN,CSimPty::FN_OPESEC_CMD,
				CSimPty::FD_SEC_NETWKDIR,CSimPty::NETWORKNAME);
		}	
	
		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","startAIMSUN",msg);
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
		msg.Format("## Waiting for AIMSUN to finish SSS Job=%d......",simRequest.getReqCtr());
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","startAIMSUN",msg);
		CTime jobStartTime=CTime::GetCurrentTime();

		//[5] Must Wait for AIMSUN to close before proceeding
		int timeout=CSimPty::SIM_DURSEC*1000; //change to millised
		WaitForSingleObject(m_hProcess, timeout);
		//5a Check the duration of the job
		CTime jobEndTime=CTime::GetCurrentTime();
		CTimeSpan jobDuration=jobEndTime-jobStartTime;  //check time difference
		

		int jobDurInSec=jobDuration.GetTotalSeconds();


		msg.Format("SSS Job=%d, Duration=%d secs.....",simRequest.getReqCtr(),jobDurInSec);
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startAIMSUN",msg);

		if(jobDurInSec>=(timeout/1000)){
			msg.Format("## TIMEOUT for SSS Job=%d.....",simRequest.getReqCtr());
			CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startAIMSUN",msg);
			killAIMSUNAtSSS();
		}
		else if(jobDurInSec<=60){  //Anything less than 60 sec should be error
			msg.Format("## TOO FAST AIMSUN did not run for SSS Job=%d......",simRequest.getReqCtr());
			CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startAIMSUN",msg);
			killAIMSUNAtSSS();
		}
		else{
			msg.Format("## AIMSUN finished SSS Job=%d......",simRequest.getReqCtr());
			CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","startAIMSUN",msg);
		}

		pEngineControl->fileDelete();

	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startAIMSUN",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startAIMSUN","Exception caught, unable to start AIMSUN NG");
		return FALSE;
	}
	return ret;
}//end startAIMSUN

void CSIMOpeSecEngine::sendJobEndToPSSSocketClient()
{
	CString msg;
	CString strBuffer;				
	try{
		isCurSSSJobComplete=true;  //reset

		msg.Format("%s=%d,%d,%s,%d,%d,%d,%d,%d,%d,Completed;", 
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
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","sendJobEndToPSSSocketClient",msg);
		strBuffer=msg+"\n";
		sockReceiverOSEFromOPE.sendDataViaSocket(strBuffer);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","sendJobEndToPSSSocketClient",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","sendJobEndToPSSSocketClient","Error encountered");
		throw;
	}
}//end sendJobEndToPSSSocketClient


//METHOD 1 : Worker thread
//IMPORTANT - no default blocking behaviour
bool CSIMOpeSecEngine::startSubSSSThread()
{
	CWinThread *sim_SubThread=NULL;
	CLogger::writeLog(CLogger::TEST,"CSIMOpeSecEngine","startSubSSSThread","Starting thread .....");

	//Start Thread to wait for sim requests
	if (sim_SubThread != NULL)//Thread already exists
	{
		if(!(sim_SubThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startSubSSSThread","Failed in resuming thread");
			sim_SubThread=NULL;
			return false;
		}
	}
	else{
		if(!(sim_SubThread=AfxBeginThread(thread_SubSSSProcess,NULL)))
		{
			CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startSubSSSThread","Failed in starting thread...");
			sim_SubThread=NULL;
			return false;
		}
	}
	//Terminate properly
	sim_SubThread=NULL;
	return true;
}//startSubSSSThread

//METHOD 1:  Process in worker thread. IMPORTANT - No Default Blocking Behaviour
UINT CSIMOpeSecEngine::thread_SubSSSProcess(LPVOID pParameter)
{
	CString msg;
	BOOL bres=FALSE;

	try{
//		msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Enter Sub SSS Thread for Job=%d ^^^^^^^^^^^^^^^^^^^^^^^^^ ",simRequest.getReqCtr());
//		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","thread_SubSSSProcess",msg);

		//[1] Start the software.  IMPORTANT - this method below has a timeout process
		//so that if AIMSUN take too long, SSS will still send job complete to PSS
		startAIMSUN();

		//[2] After finish job , must send ack to PSS. Careful, the method below is blocking
		sendJobEndToPSSSocketClient();
	}
	catch(...)
	{
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","thread_SubSSSProcess","Error with thread process, exiting thread");
		return 0; //do not cause error
	}
	msg.Format(" ^^^^^^^^^^^^^^^^^^^^^^^^^ Exit Sub SSS Thread for Job=%d ^^^^^^^^^^^^^^^^^^^^^^^^^",simRequest.getReqCtr());
	CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","thread_SubSSSProcess",msg);
	return 0;
}//thread_SubSSSProcess

int CSIMOpeSecEngine::getCurrentReqCtr(){
	int reqCtr=0;
	try{
		reqCtr=simRequest.getReqCtr();
	}
	catch(...)
	{
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","getCurrentReqCtr","Error");
		return reqCtr;
	}
	return reqCtr;
}//end getCurrentReqCtr

//SimHo 20050818 Using counters to solve bug of 00 minute always triggered job
//METHOD 1:  Process in worker thread. IMPORTANT - No Default Blocking Behaviour
//[1] At the start of hour -Do Data Update
//[2] At every 15 minutes, send job to PSS and SSS alternatively
UINT CSIMOpeSecEngine::thread_MainProcess(LPVOID pParameter)
{
	CString msg;
	int curhour=0;
	int curmin=0;
	int cursec=0;
	int curDate=0;
	CTime curTime;
	int curDayCatHr=CSimPty::NA_CAT_DAYTIME;
//	int ctrMinSim=0; //For tracking Sim jobs
	int ctrMinData=0; //For Tracking data update
//	int ctrMinLink=0; //For Tracking link data update
//	int prevHour=-1;
	int prevDate=0;
	BOOL bres=FALSE;
//	ctrRunPSS=1;
//	ctrRunSSS=1;

	CTimeSpan offset_job(0,0,CSimPty::OFFSET_JOBTIME, 0); //Must offset job start time so that can put IR,IP in
	CTime jobStartTime;
	int currentPort=CSimPty::getCurrentPort();
	isCurSSSJobComplete=true;  //tracks whether AIMSUN has finished prev job
//	isPrevSSSJobComplete=true;
	int timeIndex=1;
//	isODMatchComplete=false;  //tracks whether AIMSUN has finished OD Match
	CTimeSpan offset_linkdb(0,0,CSimPty::OFFSET_LINKDB, 0);//must offset bcos TIH needs time to store all the link data in
	CTimeSpan ts_linkdataint(0,0,CSimPty::LINKUPDATE_FREQMIN, 0);//interval of link data for OD matching, e.g. every 15 minutes
	CTime lkdataStartTime;
	CTime lkdataEndTime;
//	int numLkUpdateInterval=60/CSimPty::LINKUPDATE_FREQMIN;
	try{
		msg.Format(" ++++++++++++++++++ Enter Main CSIMOpeSecEngine Thread ++++++++++++++++++\n");
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","thread_MainProcess",msg);
		//Init PrevMin and PrevHour
		curTime=CTime::GetCurrentTime();
//		prevHour=curTime.GetHour();
		prevDate=curTime.GetDay();
//		ctrMinSim=CSimPty::SIM_FREQMIN-1 ; //For tracking Sim jobs.  Start first job immediately aft thread started
		ctrMinData=0; //For Tracking data update
//		ctrMinLink=0; //For Tracking link data update

		//METHOD 2 (Thread+CSocket) Cannot work cos CSocket is non-blocking within Thread, Callback like OnReceive and OnAccept not working
		//will have to explicitly call accept and receive, but we do not know how many times to call 
		//---------------------------- IMPORTANT Start socket server HERE bcos later stopping within thread during daily reload ----------------------------------------
/*		if(CSimPty::getProperty("isUseSocketForSSS")=="true"){
			startSocketServer(); //this will start socket server
			associateReceiverWithServer();
			sockReceiverOSEFromOPE.receiveDataViaSocket();  //how many times to call this??
		}*/

		while(isMainThreadTerminated==false){
			currentPort=CSimPty::getCurrentPort();  //everyone needs this info
			//Do all time processing here
			curTime=CTime::GetCurrentTime();
			if(curmin!=curTime.GetMinute()) {//new min, add ctr by 1
//				++ctrMinSim;
				++ctrMinData;
//				++ctrMinLink;
				msg.Format("$$$ New Minute: ctrMinData=%d",ctrMinData);
				CLogger::writeLog(CLogger::TEST,"CSIMOpeSecEngine","thread_MainProcess",msg);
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
					//CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","thread_MainProcess",msg);
				}
				else{
					if(curDayCatHr!=CSimPty::NA_CAT_DAYTIME){
						msg.Format("## [A] DATA UPDATE:  START=%s, ctrMinData=%d",curTime.Format("%H:%M:%S"),ctrMinData);
						//CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","thread_MainProcess",msg);
						//1 Get Signal Timing.  Clears buffer b4 loading
						//Note that all offset have been loaded into buffer, just make a judgement on category and time period
//						pEngineControl->loadSitePlanStatusFromDB();
					}
					else{//curDayCatHr==CSimPty::NA_CAT_DAYTIME 
						//---------------IMPORTANT - Do Daily Between 2am to 4am bcos contents don't change so often
						if(prevDate!=curDate){
							msg.Format("## [A] RELOAD DAILY:  START=%s, ctrMinData=%d, curDate=%d",curTime.Format("%H:%M:%S"),ctrMinData, curDate);
							//CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","thread_MainProcess",msg);

							//METHOD 2 (Thread+CSocket) Cannot work cos CSocket is non-blocking within Thread, Callback like OnReceive and OnAccept not working
/*							//IMPORTANT - Socket Server will be stopped
							pauseEngine(CSimPty::RELOAD_PTY);
							//In case Pty File change
							CSimPty::reloadPty();						
							//This will restart engine, Socket Server restarted
							restartEngine(CSimPty::RELOAD_DAILY); 
*/

							//Reset once a day so that will not grow infinetly large
//							ctrRunPSS=1;
//							ctrRunSSS=1;
							prevDate=curDate; //only do once a day
						}
						else{
							msg.Format("## [A] Not doing DATAUPDATE because curDayCatHr=NA_CAT_DAYTIME and not a new day");
							//CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","thread_MainProcess",msg);
						}
					}//NA_CT_DAYTIME
				}//known port
				ctrMinData=0;  //reset ctr
			}//----------------------------- end [A] Data Update (Hourly and Daily)-----------------------------------------------
			//[3] IMPORTANT - Thread Pause for num of sec before next check. Must be <60s
			Sleep(3000);
			//----------------------------- IMPORTANT - Process input here again bcos may have undergone a change in pty file
			currentPort=CSimPty::getCurrentPort();  //everyone needs this info

		}//while MainThread not terminated

	}
	catch(exception &e)	{
		msg.Format("Error: %s ",e.what());
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","thread_MainProcess",msg);
		return 1;
	}
	catch(...)	{
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","thread_MainProcess","Error with thread process");
		return 1;
	}		
	//IMPORTANT - terminate properly
	if(isMainThreadTerminated==true){
		//Regardless of whether request is handled sucessfully
		//[3] Remove socket connection
	/*	socketMap.RemoveKey(CSimPty::SOCK_PRIPORT);
		socketMap.RemoveKey(CSimPty::SOCK_SECPORT);
		msg.Format("Remove from SocketMap, Num of connected socket=%d",socketMap.GetCount());
		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);*/


//			msg.Format(" ++++++++++++++++++ Exit Main SimOpeEng Thread  ++++++++++++++++++ ");
//			CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","thread_MainProcess",msg);
		TRACE(" ++++++++++++++++++ Exit Main CSIMOpeSecEngine Thread  ++++++++++++++++++ ");
	}//end terminated thread
	return 0;
}//thread_MainProcess

//METHOD 1 : Worker thread
//IMPORTANT - no default blocking behaviour
bool CSIMOpeSecEngine::startMainThread()
{
	CWinThread *sim_MainThread=NULL;
	isMainThreadTerminated=false;
	CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","startMainThread","Starting thread .....");

	//Start Thread to wait for sim requests
	if (sim_MainThread != NULL)//Thread already exists
	{
		if(!(sim_MainThread->ResumeThread()))
		{
			CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","startMainThread","Failed in resuming thread");
			sim_MainThread=NULL;
			return false;
		}
	}
	else{
		if(!(sim_MainThread=AfxBeginThread(thread_MainProcess, this)))
		{
			CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","startMainThread","Failed in starting thread...");
			sim_MainThread=NULL;
			return false;
		}
	}
	//Terminate properly
	sim_MainThread=NULL;
	return true;
}//startMainThread

void CSIMOpeSecEngine::restartEngine(int reason){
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
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","restartEngine",msg);

		
		//If really pEngineControl is down, need to restart, but should not be
		if(pEngineControl==NULL){
			pEngineControl=new CEngineControl();
			CLogger::writeLog(CLogger::WARN,"CSIMOpeSecEngine","restartEngine","EngineControl was down although Engine is not terminated");
		}
		//IMPORTANT - DO NOT clear bcos engine was only paused not terminated
//		pEngineControl->clearBuffers();
		
		//[1] No Corba at SSS
/*		if(isCorbaStopped==true){
			bool isStartOk=startCorba();
			if(isStartOk==true) isCorbaStopped=false;
		}*/

		//[2] Check which machine was processing the job b4 pausing engine. If known, restart to the other machine
		//Definite set to Sec Port
		CSimPty::setCurrentPort(CSimPty::SOCK_SECPORT);

		//[3] IMPORTANT - need to restart DB Connect
		//if(reason==CSimPty::RELOAD_PWD){
		//	pEngineControl->startDBConnect();
		//}

		//[3] Restart AIMSUN which handles OD Matching. Helps to restart Socket Server this way too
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
/*		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			pEngineControl->loadGlideSiteFromFile();
			pEngineControl->loadSiteRegionFromDB();
			//get offset from Files (for 4 time periods, 3 Cat)
			pEngineControl->loadOffsetFromFile();
			//Get Signal Timing.  Clears buffer b4 loading
			pEngineControl->loadSitePlanStatusFromDB(); 
		}*/

		//[6] Get VMS Action Map and values.  
		//Actually need not redo cos not affected by pty file but for full reload triggered by user do
/*		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			pEngineControl->loadSimActionMapFromDB();
			pEngineControl->loadSimActionValueFromDB();
		}*/

		//[7] ERP timing.  VOT values may have changed in pty file
/*		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			pEngineControl->loadSimErpLocFromDB();
			pEngineControl->loadErpRateFromDB();
		}*/

		//[8] Eway Linkage.  For user triggered full reload
/*		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			pEngineControl->loadEwayKmLinkMappingFromDB();
		}*/

		//[9] persistency IRIP.  No need reload cos DB may not be accurate as well if NS down
		//IR and IP buffer should be ok
//		if(CSimPty::getProperty("isIRIPPersistent")=="true"){
//			pEngineControl->loadIRFromDB();
//			pEngineControl->loadIPFromDB();
//		}

		//[10] Mapping btw det and link.  To detemine links are used for OD Match
/*		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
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

				//[2] The next best thing to Connect on the fly is to restart daily
				sockClientOPEForODM.startSocketClient();  //will throw exception if cannot start
				BOOL bres2=connectToODMatcher();  //This method will perform retries
				//If sucessfully connected
				if(bres2==TRUE)	{
					sendInitToODMatcher(); //this will set DB pwd etc
					sendCacheToODMatcher(CSimPty::OD_WEATHER_SUNNY); //this will load all Sunny and matrices corresponding to today into memory first
				}
				//DO NOT call the method below if not connecting on the fly
				//sockClientOPEForODM.closeSocketConn();
			}//isODMatcherUsed		
		}*/

		//[11]  Restart Socket Server
		if(reason==CSimPty::RELOAD_PTY || reason==CSimPty::RELOAD_DAILY){
			if(CSimPty::getProperty("isUseSocketForSSS")=="true"){
				startSocketServer(); //this will restart socket server
			}
		}
		
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","restartEngine","#################### Completed ####################");
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","restartEngine",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","restartEngine","Unknown exception");
	}
}//end restartEngine

void CSIMOpeSecEngine::terminateEngine(int reason)
{
	CString msg;
	try{
		TRACE("[DBG][CSIMOpeSecEngine][terminateEngine] Called\n");
//		CLogger::writeLog(CLogger::DBG,"CSIMOpeEngine","terminateEngine","Called");

		//[1] Kill Socket Server
		if(CSimPty::getProperty("isUseSocketForSSS")=="true"){
			stopSocketServer();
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
		msg.Format("[ERR][CSIMOpeSecEngine][terminateEngine] %s\n",e.what());
		TRACE(msg);
//		CLogger::writeLog(CLogger::ERR,"CSIMOpeEngine","terminateEngine",e.what());
	}
	TRACE("[DBG][CSIMOpeSecEngine][terminateEngine] ok\n");
}//end terminateEngine

bool CSIMOpeSecEngine::pauseEngine(int reason)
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
		CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","pauseEngine",msg);

		//[1] No Corba to stop at SSS
/*		if(reason==CSimPty::RELOAD_NS || reason==CSimPty::RELOAD_PTY){
			isCorbaStopped=stopCorba(); 
		}*/

		//[1] Stop Socket server first bcos takes some time
		if(reason==CSimPty::RELOAD_DAILY || reason==CSimPty::RELOAD_PTY){
			if(CSimPty::getProperty("isUseSocketForSSS")=="true"){
				stopSocketServer();
			}
		}

		//[2] Stop DB Connect
		if(reason==CSimPty::RELOAD_PWD){
			pEngineControl->endDBConnect();
		}

		if(reason==CSimPty::RELOAD_FTP){
			if(isCurSSSJobComplete==false){
				isPauseOk=false; //Cannot pause now cos still got job running
			}
		}

		if(isPauseOk==true){
			//[3] IMPORTANT  Once buffer contents not accurate, we shld stop simulation by setting unknown port
			//Reset port later when NS ok, then jobs can continue to be sent
			CSimPty::setCurrentPort(CSimPty::NA_SOCKPORT); //unknown port
			CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","pauseEngine","#################### Completed ####################");
		}
	}
	catch(exception &e){
		isPauseOk=false;
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","pauseEngine",e.what());
	}	
	catch(...){
		isPauseOk=false;
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","pauseEngine","Error encountered");
	}	
	return isPauseOk;
}//pauseEngine

void CSIMOpeSecEngine::startSocketServer()
{
	CString msg;
	try{
		if(isSocketServerClose==true){
			CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","startSocketServer","Called");
			sockSecServer.startSocketServer(CSimPty::SOCK_SECPORT); 
		}
		isSocketServerClose=false;
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startSocketServer",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startSocketServer","Unknown Error");
		throw;
	}
}//end startSocketServer

//Not used cos CAsyncSocket is non blocking
/*
void CSIMOpeSecEngine::startSocketServer2()
{
	CString msg;
	try{
		if(isSocketServerClose==true){
			CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","startSocketServer2","Called");
			sockSecServer2.startSocketServer(CSimPty::SOCK_SECPORT); 
		}
		isSocketServerClose=false;
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startSocketServer2",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","startSocketServer2","Unknown Error");
		throw;
	}
}//end startSocketServer2
*/

void CSIMOpeSecEngine::stopSocketServer()
{
	CString msg;
	try{
		if(isSocketServerClose==false){
			CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","stopSocketServer","Called");
			sockSecServer.closeSocketConn(); 
		}
		isSocketServerClose=true;
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","stopSocketServer",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","stopSocketServer","Unknown Error");
		throw;
	}
}//end stopSocketServer

//Not used cos CAsyncSocket is non blocking
/*
void CSIMOpeSecEngine::stopSocketServer2()
{
	CString msg;
	try{
		if(isSocketServerClose==false){
			CLogger::writeLog(CLogger::DBG,"CSIMOpeSecEngine","stopSocketServer2","Called");
			sockSecServer2.closeSocketConn();  
		}
		isSocketServerClose=true;
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","stopSocketServer2",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSIMOpeSecEngine","stopSocketServer2","Unknown Error");
		throw;
	}
}//end stopSocketServer2
*/

BOOL CSIMOpeSecEngine::killAIMSUNAtSSS()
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
		
		sprintf(command,"taskkill /f /im %s",CSimPty::FN_OPESEC_CMD);

		//[3] Call Standard Function
		msg.Format("Cmd=%s",command);
		CLogger::writeLog(CLogger::DBG,"CSimApp","killAIMSUNAtSSS",msg);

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
		CLogger::writeLog(CLogger::DBG,"CSimApp","killAIMSUNAtSSS","Killing AIMSUN process at SSS ......");

		//[5] Just timeout if unable to kill
		int timeout=100; //change to millisec
		WaitForSingleObject(m_hProcess, timeout);
		CLogger::writeLog(CLogger::DBG,"CSimApp","killAIMSUNAtSSS","AIMSUN process at SSS killed.... ");
				
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimApp","killAIMSUNAtSSS",e.what());
		return FALSE;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSimApp","killAIMSUNAtSSS","Exception caught, unable to kill AIMSUN NG");
		return FALSE;
	}
	return ret;
}//killAIMSUNAtSSS()




