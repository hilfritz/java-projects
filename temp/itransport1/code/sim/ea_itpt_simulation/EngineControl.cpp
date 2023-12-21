// EngineControl.cpp: implementation of the CEngineControl class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "EngineControl.h"

#include "SimPty.h"
#include "SimRequest.h"
#include "SimIR.h"
#include "SimIP.h"
#include "IPAction.h" 
#include "GlideSite.h" 
#include "LinkData.h" 
#include "DBConnect.h" 
#include "ErpZone.h"
#include "IPActionMap.h" 

#include <vector>
#include <afxtempl.h>
#include <afxsock.h> 
#include <direct.h>  //for _getcwd
#include <stdlib.h> //for _getcwd
#include <stdio.h> //for _getcwd
#include "Math.h"  //for pow

#define PDATETIME 1
#define PDATE 2
#define PTIME 3

using std::vector;


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Static 
//////////////////////////////////////////////////////////////////////
CMap < CString, LPCSTR, CGlideSite, CGlideSite&>CEngineControl::map_GlideSite; //key=SIteID, obj=CGlideSIte
CMap < CString, LPCSTR, CGlideSite, CGlideSite&>CEngineControl::map_HistGlideSite; //key=SIteID, obj=CGlideSIte
CMap <CString, LPCSTR, CIPActionMap,CIPActionMap&>CEngineControl::map_SimActionMap(1);  //key=EqtID|LocType|LocCode|Dir|Rd, obj=CIPActionMap
CMap < CString, LPCSTR, vector<CIPAction>, vector<CIPAction>&>CEngineControl::map_SimActionValue; //key=EqtType, obj=vtr of CIPAction
CMap < CString, LPCSTR, vector<long>, vector<long>&>CEngineControl::map_SimErpLoc; //key=ZoneID, obj=vtr of LinkID
CMap < CString, LPCSTR,vector<CErpZone>, vector<CErpZone>&>CEngineControl::map_SimErpRates; //key=startTimeInSec|EndtimeInSec, obj=vtr of CErpZone
_ConnectionPtr CEngineControl::m_pLiveConnection; //IMPORTANT - make static bcos of thread process
_ConnectionPtr CEngineControl::m_pLiveConnection2; //IMPORTANT - make static bcos of thread process
_ConnectionPtr CEngineControl::m_pHistConnection; //IMPORTANT - make static bcos of thread process
_ConnectionPtr CEngineControl::m_pHistConnection2; //IMPORTANT - make static bcos of thread process
CMap <long,long,vector<CSimIR>, vector<CSimIR>& > CEngineControl::sim_IRQueue(1);  //Key=IRID, obj=vtr of CSimIR (progressive)
CMap <long,long,vector<CSimIP>, vector<CSimIP>& > CEngineControl::sim_IPQueue(1);  //Increase in chunks on 1 object. Key=IRID|IPID, obj=vtr of CSimIP
CMap < CString, LPCSTR,vector<CLinkData>, vector<CLinkData>&>CEngineControl::map_EwayLinkMap; //key=Rd|Dir, obj=vtr of CLinKData
CMap< long,long, CLinkData,CLinkData& > CEngineControl::map_LinkData; //Key=linkID, obj=CLinkData
CMap <long,long,vector<CSimIP>, vector<CSimIP>&>CEngineControl::map_KPEIP; //key=IRID, obj=vtr of CSimIP with IPCmd (Eqt Status stored as IP Cmd)

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CEngineControl::CEngineControl()
{
	CString msg;
	try{
		CLogger::writeLog(CLogger::DBG,"CEngCtrl","constructor","Called");

		startDBConnect();
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","constructor",e.what());
	}
}//end constructor

CEngineControl::~CEngineControl()
{
}

void CEngineControl::endDBConnect(){
	try{
		if(m_pLiveConnection!=NULL) {
			CDBConnect::endLiveConnect(m_pLiveConnection);
			m_pLiveConnection=NULL;
		}
		if(m_pLiveConnection2!=NULL) {
			CDBConnect::endLiveConnect(m_pLiveConnection2);
			m_pLiveConnection2=NULL;
		}
		if(m_pHistConnection!=NULL) {
			CDBConnect::endHistConnect(m_pHistConnection);
			m_pHistConnection=NULL;
		}
		if(m_pHistConnection2!=NULL) {
			CDBConnect::endHistConnect(m_pHistConnection2);
			m_pHistConnection2=NULL;
		}
	}
	catch(...){
		TRACE("[ERR][CEngCtrl][endDBConnect]");
	}
}

void CEngineControl::startDBConnect(){
	try{
		//Start a DB connection.  IMPORTANT - we want to connect to OPE DB bcos we need real time info such as signal timing, erp rates etc
		if(m_pLiveConnection==NULL) {
			m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would caught exception within CDBConnect
		}
		if(m_pLiveConnection2==NULL) {
			m_pLiveConnection2=CDBConnect::getLiveConnect(); //Any problems would caught exception within CDBConnect
		}
		if(m_pHistConnection==NULL) {
			m_pHistConnection=CDBConnect::getHistConnect(); //Any problems would caught exception within CDBConnect
		}
		if(m_pHistConnection2==NULL) {
			m_pHistConnection2=CDBConnect::getHistConnect(); //Any problems would caught exception within CDBConnect
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","startDBConnect",e.what());
		endDBConnect();
	}
}

//Perform all IR validity checks here
bool CEngineControl::addIRToQueue(CString reqType,CSimIR* simir)
{
	CString msg;
	vector <CSimIR> vtr_IR;
	int lookupres=0;
	long keyIRID=0;
	CTime prevStageEndTime;
	int stageID=0;
	int curVeriState=CSimPty::IR_VERI_NOTIFY;;

	try{
		//[1] Get param
		keyIRID=simir->getIRID();
		curVeriState=simir->getVeriState();
		lookupres=sim_IRQueue.Lookup(keyIRID,vtr_IR); //Get the original list of IR

		//[2] Convert from IR to associated AIMSUN actions if not over.  Stored in CSimIR
		if(curVeriState!=CSimPty::IR_VERI_OVER){
			convertIRToActions(simir);
			//IMPORTANT - this is the closest time we have of  the IR updatng time. This will be used to set prevState End time and current Stage start time
			prevStageEndTime=CTime::GetCurrentTime(); 
		}
		else{//Over IR, DO NOT have assoc actions and prev stage shld end at IR Over time
			msg.Format(" IR=%ld is over.  No need to convert IR to associated actions",keyIRID);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);
			//IMPORTANT do not use updating time, use the IR End time to terminate the previous stage more exact
			prevStageEndTime=simir->getEndCTime();
		}

		//[3] IMPORTANT - adjusting of ir stages not valid for AEI/SIP 
		if(reqType.Compare(CSimPty::REQ_PDT)==0){
			//IRDESIGN 1 Just simulate the most updated IR
	/*		sim_IRQueue.SetAt(simir.getIRID(),simir); //Will override if same ID
			msg.Format("Add key=IR_ID=%ld, sim_IRQueue Size=%d",simir.getIRID(),sim_IRQueue.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);
	*/

			// IRDESIGN 2 Simulate a progressive IR (e.g. Change in lane blk)
			//Got previous IR, Must set end time to last stage of IR in list.  As though different stages of IR are different incident
			//Ok if this is an over IR, Will have its own End Time and no more subsequent updates should come (DEM should block OVER and OVer
			if(lookupres!=0){
				stageID=vtr_IR.size(); //Get the last element	
				CSimIR prevIRStage=vtr_IR[stageID-1];  
			
				//[3a]  DO NOT add  OVER and OVER  IR to buffer.  Such IR only have comments updated. Already blocked at OIE
				//Also cannot override end time of an OVER IR, this is set by Operator
				if(prevIRStage.getVeriState()==CSimPty::IR_VERI_OVER){
					msg.Format(" IR=%ld already OVER in previous stage=%d, not adding to buffer",keyIRID,stageID);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","addIRToQueue",msg);
					return false;
				}
				//[3b] Not a previously OVER IR
				else{
					//[4a]  IMPORTANT - set prev stage to end now since IR is updated with new info
					if(prevStageEndTime<prevIRStage.getStartCTime()){//Unsync clock
						int timeinsec=prevStageEndTime.GetHour()*3600+prevStageEndTime.GetMinute()*60+prevStageEndTime.GetSecond();

						msg.Format("!! IR=%ld updated, But CurUpdatingTime=%s %d earlier than PrevStageStartTime=%s %d. PSS clock not synchronised with itpt system.",
								keyIRID,printCtime(prevStageEndTime,PDATETIME),
								timeinsec,printCtime(prevIRStage.getStartCTime(),PDATETIME),prevIRStage.getStartTimeInSec());
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","addIRToQueue",msg);

						//Just Set the dur to 0 so that not simulated
						prevIRStage.setEndCTime(prevIRStage.getStartCTime()); 
						vtr_IR[stageID-1]=prevIRStage; //set back to vtr
						msg.Format("  Previous Stage=%d, Set Stage End Time=%s, InSec=%d same as PrevStageStartTime to terminate this stage",
							stageID,printCtime(prevIRStage.getEndCTime(),PDATETIME), prevIRStage.getEndTimeInSec());
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);

						//[4b] IMPORTANT set the current stage to start at PrevStageStartTime
						simir->setStartCTime(prevIRStage.getStartCTime()); 
						msg.Format("  Current Stage=%d, Set Stage Start Time=%s, InSec=%d same as previous StageEndTime",
							(stageID+1),printCtime(simir->getStartCTime(),PDATETIME),simir->getStartTimeInSec());
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);
						vtr_IR.push_back(*simir); //Add current updated IR
						sim_IRQueue.SetAt(keyIRID,vtr_IR); //put bck to CMap
						msg.Format("Old key=%ld, NumIRStages=%d, sim_IRQueue Size=%d",
							keyIRID, vtr_IR.size(),sim_IRQueue.GetCount());
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);
					}//unsyn clock
					else{
						//End Prev Stage with current updating time or IR End Time
						prevIRStage.setEndCTime(prevStageEndTime); 
						vtr_IR[stageID-1]=prevIRStage; //set back to vtr
						msg.Format("IR=%ld updated, Prev Stage=%d, Set Stage End Time=%s, InSec=%d to terminate this stage",
							keyIRID,stageID,printCtime(prevIRStage.getEndCTime(),PDATETIME), prevIRStage.getEndTimeInSec());
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);
				
						//[3b] IMPORTANT set the current stage to start now
						simir->setStartCTime(prevStageEndTime); 
						msg.Format("IR=%ld updated, Cur  Stage=%d, Set Stage Start Time=%s, InSec=%d same as previous StageEndTime",
							keyIRID,(stageID+1),printCtime(simir->getStartCTime(),PDATETIME),simir->getStartTimeInSec());
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);
						vtr_IR.push_back(*simir); //Add current updated IR
						sim_IRQueue.SetAt(keyIRID,vtr_IR); //put bck to CMap
						msg.Format("Old key=%ld, NumIRStages=%d, sim_IRQueue Size=%d",
							keyIRID, vtr_IR.size(),sim_IRQueue.GetCount());
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);
					}
				}
			}//Found previous IR stages
			else{//[4]  Totally new IR
				//4a NEW and OVER. Additional protection, should be blked at OIE
				if(simir->getVeriState()==CSimPty::IR_VERI_OVER){
//					msg.Format("IR=%ld NEW and OVER, not adding to buffer",keyIRID);
//					CLogger::writeLog(CLogger::WARN,"CEngCtrl","addIRToQueue",msg);
//					return false;

					//IMPORTANT - Still need to add bcos of IR persistency
					vtr_IR.push_back(*simir); //Add current IR
					sim_IRQueue.SetAt(keyIRID,vtr_IR); //put bck to CMap
					msg.Format("New key=%ld, NumIRStages=%d, sim_IRQueue Size=%d",keyIRID, vtr_IR.size(),sim_IRQueue.GetCount());
					CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);
				}
				else{//4b new IR
					vtr_IR.push_back(*simir); //Add current IR
					sim_IRQueue.SetAt(keyIRID,vtr_IR); //put bck to CMap
					msg.Format("New key=%ld, NumIRStages=%d, sim_IRQueue Size=%d",keyIRID, vtr_IR.size(),sim_IRQueue.GetCount());
					CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);
				}
			}//new ir in buffer
		}//PDT
		else{ //AEI/SIP
			vtr_IR.clear();  //Clear previous IR (if any)
			vtr_IR.push_back(*simir); //Add current IR
			sim_IRQueue.SetAt(keyIRID,vtr_IR); //put bck to CMap
			msg.Format("New key=%ld, NumIRStages=%d, sim_IRQueue Size=%d",keyIRID, vtr_IR.size(),sim_IRQueue.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIRToQueue",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","addIRToQueue",e.what());
		return false;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","addIRToQueue","Unknown Error");
		return false;
	}
	return true;  //Immediately return else DEM will wait
}//addIRToQueue

bool CEngineControl::addIPToQueue(CString reqType,CSimIP* simip)
{
	CString msg;
	vector <CSimIP> vtr_IP;
	int lookupres=0;
	int lookupres2=0;
	long keyIRID=0;
	int stageID=0;
	try{
		keyIRID=simip->getIRID();
		lookupres=sim_IPQueue.Lookup(keyIRID,vtr_IP); //Get IP

		//[1] Convert from IP Cmds to AIMSUN actions.  CSimIP stores both IPCmd and Action
		convertIPCmdsToActions(simip);

		//IMPORTANT - adjusting of ip stages not valid for AEI/SIP !!!
		if(reqType.Compare(CSimPty::REQ_PDT)==0){
			//[2] IMPORTANT - 1 IR can have >1IP, must simulate progresssive action
			//Got previous IP, Must set end time to last IP in list
			//Note that this design helps to take care of revert cmds by setting an end time to prev IP actions.  Revert cmds no need to convert
			if(lookupres!=0){ 
				stageID=vtr_IP.size();//Get the last element			
				CSimIP prevIP=vtr_IP[stageID-1];  //Get the last element			
				prevIP.setEndCTime(simip->getStartCTime()); //Implementation time of Current IP
				vtr_IP[stageID-1]=prevIP;
				msg.Format("IR=%ld, PrevIPID=%ld, Set End Time=%s to terminate actions of previous IP",
					keyIRID,prevIP.getIPID(), printCtime(prevIP.getEndCTime(),PDATETIME));
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIPToQueue",msg);

				vtr_IP.push_back(*simip); //Add current IP. Current IP has its own start time (activated time) no need set
				sim_IPQueue.SetAt(keyIRID,vtr_IP); //put bck to CMap
				msg.Format("Old key=%ld, Add IPID=%ld, NumIP=%d, sim_IPQueue Size=%d",
					keyIRID,simip->getIPID(), vtr_IP.size(),sim_IPQueue.GetCount());
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIPToQueue",msg);
			}
			else{//first IP for this IR
				vtr_IP.push_back(*simip); //Add current IP
				sim_IPQueue.SetAt(keyIRID,vtr_IP); //put bck to CMap
				msg.Format("New key=%ld, Add IPID=%ld, NumIP=%d, sim_IPQueue Size=%d",keyIRID,simip->getIPID(), vtr_IP.size(),sim_IPQueue.GetCount());
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIPToQueue",msg);
			}


		}//PDT
		else{//AEI/SIP
			vtr_IP.clear();
			vtr_IP.push_back(*simip); //Add current IP
			sim_IPQueue.SetAt(keyIRID,vtr_IP); //put bck to CMap
			msg.Format("New key=%ld, Add IPID=%ld, NumIP=%d, sim_IPQueue Size=%d",keyIRID,simip->getIPID(), vtr_IP.size(),sim_IPQueue.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","addIPToQueue",msg);
		}
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","addIRToQueue","Error encountered");
		return false;
	}
	return true;  //Immediately return else DEM will wait
}//addIPToQueue

void CEngineControl::writeSimInputToFile(CSimRequest* simRequest)
{
	CString msg;
	try{
		CFile inputFile;
		CFileException e;
		CString networkdir;
		CString	strFile,strMsg;
		CString trafficDemand;
		int index=0;
		int index2=0;
		CTime ct = CTime::GetCurrentTime();	
		int curPort=CSimPty::getCurrentPort();

		//[A] Parameters for Python
		//Determine the InputFile location
		if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
			if(curPort==CSimPty::SOCK_PRIPORT){
				networkdir=CSimPty::FD_PRI_NETWKDIR;
				strFile.Format("%s\\SimInput.txt",CSimPty::FD_PRI_NETWKDIR);
			}
			else if (curPort==CSimPty::SOCK_SECPORT){
				//REMOVE later.  PSS=SSS only during testing
				if(CSimPty::SSS_ADD==CSimPty::SOCK_ADD){
					networkdir=CSimPty::FD_SEC_NETWKDIR;
					strFile.Format("%s\\SimInput.txt",CSimPty::FD_SEC_NETWKDIR);
				}
				else{
					networkdir=CSimPty::FD_SEC_NETWKDIR;
					index=networkdir.Find( '\\\\' ); //Get rid of 1st component of path=C Drive
					int length=networkdir.GetLength();
					//No need to use map drive, just get the IP of SSS
					strFile.Format("\\\\%s\\%s\\SimInput.txt",CSimPty::SSS_ADD,networkdir.Right(length-index-1));
				}
			}
		}
		else{ //Dev or offline
			networkdir=CSimPty::FD_DEV_NETWKDIR;
			strFile.Format("%s\\SimInput.txt",CSimPty::FD_DEV_NETWKDIR);
		}

		//Open File.  IMPORTANT - we do not want to append to this file so remove CFile::modeNoTruncate
//		inputFile.Open (strFile, CFile::modeCreate | CFile::modeWrite|CFile::modeNoTruncate,&e);
		BOOL isOpenOk=inputFile.Open (strFile, CFile::modeCreate | CFile::modeWrite,&e);
		if(isOpenOk!=1){
			msg.Format("Unable to Open File:%s",strFile);
			CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeSimInputToFile",msg);
		}
		else{
			msg.Format("Opened File:%s",strFile);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeSimInputToFile",msg);

			inputFile.SeekToEnd();
			//Print to File
			strMsg.Format("# Simulation Input Parameters For Python\n");
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("LOG_LEVEL=%d\n",CSimPty::LOG_LEVEL);
			inputFile.Write(strMsg,strlen(strMsg));
			//Get Current Working Directory to formulate Log File path
			if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
				if(curPort==CSimPty::SOCK_PRIPORT){ //PSS
	//				char buffer[500];
	//				_getcwd(buffer, 500);  //Get current working dir
	//				strFile.Format("%s\\Log\\SimLog_PSS_%s.txt", buffer,ct.Format("%Y%m%d"));
					//Change design SimHo 20050923 for consistency
					strFile.Format("%s\\Log\\SimLog_PSS_Aimsun_%s.txt",CSimPty::FD_PRI_NETWKDIR,ct.Format("%Y%m%d"));
					strMsg.Format("FD_LOGFILE=%s\n",strFile);
					inputFile.Write(strMsg,strlen(strMsg));	
				}
				else if(curPort==CSimPty::SOCK_SECPORT){ //SSS , must put the log file in a local dir
					strFile.Format("%s\\Log\\SimLog_SSS_Aimsun_%s.txt",CSimPty::FD_SEC_NETWKDIR,ct.Format("%Y%m%d"));
					strMsg.Format("FD_LOGFILE=%s\n",strFile);
					inputFile.Write(strMsg,strlen(strMsg));	
				}
			}
			else{ //Dev or offline
				strFile.Format("%s\\Log\\SimLog_DW1_Aimsun_%s.txt",CSimPty::FD_DEV_NETWKDIR,ct.Format("%Y%m%d"));
				strMsg.Format("FD_LOGFILE=%s\n",strFile);
				inputFile.Write(strMsg,strlen(strMsg));	
			}

			//Dummy IDs, put in ppties file for easier synchronisation
			strMsg.Format("%s=%s\n",CSimPty::HDR_NETWORKNAME,CSimPty::NETWORKNAME);
			inputFile.Write(strMsg,strlen(strMsg));	

			strMsg.Format("%s=%s\n",CSimPty::HDR_DB_HOSTNAME,CSimPty::DB_HOSTNAME);
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("%s=%s\n",CSimPty::HDR_DSN_LIVE,CSimPty::DSN_LIVE);
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("%s=%s\n",CSimPty::HDR_DB_LIVEUSR,CSimPty::DB_LIVEUSR);
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("%s=%s\n",CSimPty::HDR_DB_LIVEPWD,CSimPty::DB_LIVEPWD);
			inputFile.Write(strMsg,strlen(strMsg));				
			
			strMsg.Format("%s=%s\n",CSimPty::HDR_ZONE_SCENARIO,simRequest->getZoneScenarioList());
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("%s=%s\n",CSimPty::HDR_ZONE_PROBNET,simRequest->getZoneProblemNetList());
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("%s=%s\n",CSimPty::HDR_DUMMY_DEMAND,CSimPty::DUMMY_DEMAND);
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("%s=%s\n",CSimPty::HDR_DUMMY_OD,CSimPty::DUMMY_OD);
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("%s=%s\n",CSimPty::HDR_DUMMY_CP,CSimPty::DUMMY_CP);
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("%s=%s\n",CSimPty::HDR_DUMMY_MCP,CSimPty::DUMMY_MCP);
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("%s=%s\n",CSimPty::HDR_IS_SAVENETWORK,CSimPty::IS_SAVENETWORK);
			inputFile.Write(strMsg,strlen(strMsg));	
			
			//[1] Experiment ID
			strMsg.Format("%s=%s\n",CSimPty::HDR_EXPTID,simRequest->deriveExptIDList());
			inputFile.Write(strMsg,strlen(strMsg));	

			//[2] Traffic Demand.
			strMsg.Format("%s=%s\n",CSimPty::HDR_OD,simRequest->deriveODList());
			inputFile.Write(strMsg,strlen(strMsg));	

			//[3] Set Stats Collection Interval
			strMsg.Format("%s=%d\n",CSimPty::HDR_STATINT,simRequest->getStatisticsIntervalInSec());
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("%s=%d\n",CSimPty::HDR_DETINT,simRequest->getDetectionIntervalInSec());
			inputFile.Write(strMsg,strlen(strMsg));	

			//[B] Parameters for API
			strMsg.Format("# Simulation Input Parameters For API\n");
			inputFile.Write(strMsg,strlen(strMsg));		

			strMsg.Format("%s=%d\n",CSimPty::HDR_SOCK_PRIPORT,CSimPty::SOCK_PRIPORT);
			inputFile.Write(strMsg,strlen(strMsg));
			strMsg.Format("%s=%d\n",CSimPty::HDR_SOCK_SECPORT,CSimPty::SOCK_SECPORT);
			inputFile.Write(strMsg,strlen(strMsg));
			strMsg.Format("%s=%d\n",CSimPty::HDR_CUR_PORT,curPort);
			inputFile.Write(strMsg,strlen(strMsg));
			strMsg.Format("%s=%s\n",CSimPty::HDR_SOCK_ADD,CSimPty::SOCK_ADD);
			inputFile.Write(strMsg,strlen(strMsg));
			strMsg.Format("%s=%s\n",CSimPty::HDR_FN_DEV_CMD,CSimPty::FN_DEV_CMD);
			inputFile.Write(strMsg,strlen(strMsg));
			strMsg.Format("%s=%s\n",CSimPty::HDR_FN_OPEPRI_CMD,CSimPty::FN_OPEPRI_CMD);
			inputFile.Write(strMsg,strlen(strMsg));
			strMsg.Format("%s=%s\n",CSimPty::HDR_FN_OPESEC_CMD,CSimPty::FN_OPESEC_CMD);
			inputFile.Write(strMsg,strlen(strMsg));

			//[C] Parameters For Sim Input, Originally sent using Socket
			//3a Req Param.  After formatting, immediately send			
			writeReqToInputFile(&inputFile,simRequest);
			writeIRToInputFile(&inputFile,simRequest);
			writeIPToInputFile(&inputFile,simRequest);

			//These msg no need to loop twice, send right after formatting
			//3d Format msg to send  Signal Timing
			//Inside method, will judge category and time period and send the corresponding offset
			writeSignalToInputFile(&inputFile,simRequest);

			//3e Format msg to send ERP Costs.  Only write when there is cost
			writeERPToInputFile(&inputFile,simRequest);

			inputFile.Close ();
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeSimInputToFile",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeSimInputToFile","Error");
	}
}//end writeSimInputToFile


void CEngineControl::writeMonitorFile()
{	
	FILE *configFile;
	CString msg;
	
	//1 Open File
	CString filename="";
	try{

		//Determine the InputFile location
		if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
			if(CSimPty::getStartingPort()==CSimPty::SOCK_SECPORT){ //PSS
				filename="C:\\monitor.txt";

			}
			else if (CSimPty::getStartingPort()==CSimPty::SOCK_PRIPORT){//SSS
				filename="C:\\monitor.txt";
			}
		}
		else{ //Dev or offline
			throw exception("Method should not be used");
		}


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
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeMonitorFile","Error encountered");
	}

}//end writeMonitorFile


int CEngineControl::fileDelete ()
{
	
  CString msg;
  CString filename="";  

  try{

	//Determine the InputFile location
	if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
		if(CSimPty::getStartingPort()==CSimPty::SOCK_SECPORT){ //PSS
			filename="C:\\monitor.txt";

		}
		else if (CSimPty::getStartingPort()==CSimPty::SOCK_PRIPORT){//SSS
			filename="C:\\monitor.txt";
		}
	}
	else{ //Dev or offline
		throw exception("Method should not be used");
	}



	  if( remove( filename) != 0 ){  
	//  perror( "Error deleting file" );
		msg.Format("Error deleting file\n",filename);
		TRACE(msg);
	  }
	  else{
		// puts( "File successfully deleted" );
		msg.Format("File successfully deleted\n",filename);
		TRACE(msg);
	  }

	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","fileDelete","Error encountered");
	}
  
  return 0;
}//end fileDelete


void CEngineControl::writeReqToInputFile(CFile* inputFile,CSimRequest* simRequest)
{
	CString msg;
	CString filestr;
	try{
		filestr.Format("%s=%d,%d,%s,%d,%d,%d,%d,%d,%d\n", 
				CSimPty::HDR_REQUEST,
				simRequest->getReqID(),
				simRequest->getReqCtr(),
				simRequest->getReqType(),
				simRequest->getStartDateInInt(),
				simRequest->getStartTimeInSec(),
				simRequest->getEndDateInInt(),
				simRequest->getEndTimeInSec(),
				simRequest->getDurationInSec(),
				simRequest->getRange()
		);
		inputFile->Write(filestr,strlen(filestr));
		CLogger::writeLog(CLogger::INFO,"CEngCtrl","writeReqToInputFile",filestr);
		//Print for checking
		msg.Format("%s=%d, Job=%d, Type=%s, StartDate=%d, StartTime=%d, EndDate=%d, EndTime=%d, Dur=%d, Range=%d",
				CSimPty::HDR_REQUEST,
				simRequest->getReqID(),
				simRequest->getReqCtr(),
				simRequest->getReqType(),
				simRequest->getStartDateInInt(),
				simRequest->getStartTimeInSec(),
				simRequest->getEndDateInInt(),
				simRequest->getEndTimeInSec(),
				simRequest->getDurationInSec(),
				simRequest->getRange()
		);
		CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeReqToInputFile",msg);

	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeReqToInputFile","Error encountered");
	}
}//end writeReqToInputFile


void CEngineControl::writeSignalToInputFile(CFile* inputFile,CSimRequest* simRequest)
{
	CString keySiteID;
	CGlideSite siteobj;
	CString msg;
	CString filestr;
	int offset=0;
	int ptA=CSimPty::NA_PHASETIME;
	int ptB=CSimPty::NA_PHASETIME;
	int ptC=CSimPty::NA_PHASETIME;
	int ptD=CSimPty::NA_PHASETIME;
	int ptE=CSimPty::NA_PHASETIME;
	int ptF=CSimPty::NA_PHASETIME;
	int ptG=CSimPty::NA_PHASETIME;
	int sumAllPhases=CSimPty::NA_PHASETIME;
	CString reqType=simRequest->getReqType();
	int currentEnv=CSimPty::getCurrentSimEnv();

	try{
		POSITION pos=map_GlideSite.GetStartPosition();
		while(pos!=NULL){
			map_GlideSite.GetNextAssoc(pos,keySiteID,siteobj);
			//Get the default first . Valid for OPE env
			ptA=siteobj.getPhaseA();
			ptB=siteobj.getPhaseB();
			ptC=siteobj.getPhaseC();
			ptD=siteobj.getPhaseD();
			ptE=siteobj.getPhaseE();
			ptF=siteobj.getPhaseF();
			ptG=siteobj.getPhaseG();
			sumAllPhases=CSimPty::NA_PHASETIME;

			int catHr=simRequest->getCatAndHourOfDay();
			offset=siteobj.getStaticOffsetValue(catHr);  //Get the offset based on time of day
			//IMPORTANT - if in Dev Env - then must use Static timing
			if(currentEnv==CSimPty::ENV_DEV || currentEnv==CSimPty::ENV_OFFLINE){ //AEI, SIP,CALIB
				ptA=siteobj.getStaticSignalPhaseTiming(catHr,0);
				ptB=siteobj.getStaticSignalPhaseTiming(catHr,1);
				ptC=siteobj.getStaticSignalPhaseTiming(catHr,2);
				ptD=siteobj.getStaticSignalPhaseTiming(catHr,3);
				ptE=siteobj.getStaticSignalPhaseTiming(catHr,4);
				ptF=siteobj.getStaticSignalPhaseTiming(catHr,5);
				ptG=siteobj.getStaticSignalPhaseTiming(catHr,6);
			}		

			//---------------------------- Sun
			if(catHr==CSimPty::CAT_SUN_NIGHT) {
				msg.Format("## CAT_SUN_NIGHT: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			else if(catHr==CSimPty::CAT_SUN_AM) {
				msg.Format("## CAT_SUN_AM: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			else if(catHr==CSimPty::CAT_SUN_INTER) {
				msg.Format("## CAT_SUN_INTER: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			else if(catHr==CSimPty::CAT_SUN_PM) {
				msg.Format("## CAT_SUN_PM: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			//---------------------------- Sat
			else if(catHr==CSimPty::CAT_SAT_NIGHT) {
				msg.Format("## CAT_SAT_NIGHT: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			else if(catHr==CSimPty::CAT_SAT_AM) {
				msg.Format("## CAT_SAT_AM: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			else if(catHr==CSimPty::CAT_SAT_INTER){
				msg.Format("## CAT_SAT_INTER: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			else if(catHr==CSimPty::CAT_SAT_PM) {
				msg.Format("## CAT_SAT_PM: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			//---------------------------- Wkday
			else if(catHr==CSimPty::CAT_WKDAY_NIGHT) {
				msg.Format("## CAT_WKDAY_NIGHT: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			else if(catHr==CSimPty::CAT_WKDAY_AM) {
				msg.Format("## CAT_WKDAY_AM: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			else if(catHr==CSimPty::CAT_WKDAY_INTER) {
				msg.Format("## CAT_WKDAY_INTER: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}
			else if(catHr==CSimPty::CAT_WKDAY_PM) {
				msg.Format("## CAT_WKDAY_PM: Site=%d, Get Offset=%d",siteobj.getSiteID(),offset);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
			}

			if(catHr!=CSimPty::NA_CAT_DAYTIME){
				//Final validation check. If no valid timing no need to send to AIMSUN
				sumAllPhases=ptA+ptB+ptC+ptD+ptE+ptF+ptG;
				if(sumAllPhases<=-7 && offset==CSimPty::NA_OFFSET){
					msg.Format("SITE: AimsunNode=%d, ItptNode=%d, Site=%d, Offset=%d, AllPhases=%d.  Not writing to input file",
						siteobj.getAimsunNodeID(),siteobj.getItptNodeID(),siteobj.getSiteID(),offset,sumAllPhases);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
				}
				else{
					filestr.Format("SITE=%d,%d,%d,%d,%d,%d,%d,%d,%d,%d,%d\n",
						siteobj.getAimsunNodeID(),siteobj.getItptNodeID(),siteobj.getSiteID(),
						offset,ptA,ptB,ptC,ptD,ptE,ptF,ptG);
					inputFile->Write(filestr,strlen(filestr));
//					CLogger::writeLog(CLogger::INFO,"CEngCtrl","writeSignalToInputFile",filestr);

					msg.Format("SITE: AimsunNode=%d, ItptNode=%d, Site=%d, Offset=%d, A=%d, B=%d, C=%d, D=%d, E=%d, F=%d, G=%d",
						siteobj.getAimsunNodeID(),siteobj.getItptNodeID(),siteobj.getSiteID(),
						offset,ptA,ptB,ptC,ptD,ptE,ptF,ptG);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeSignalToInputFile",msg);
				}//valid timing
			}//valid Cat hr
		}//end [4] signal timing

		msg.Format(" Num of Sites with Timing=%d",map_GlideSite.GetCount());
		CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeSignalToInputFile",msg);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeSignalToInputFile","Error encountered");
	}
}//end writeSignalToInputFile

void CEngineControl::writeERPToInputFile(CFile* inputFile,CSimRequest* simRequest)
{
	CString msg;
	CString filestr;
	CString keyStartTimeEndTime="";
	CString zoneID="";
	vector<CErpZone> vtr_ErpZone;
	vector<long> vtr_LinkIDInZone;
	int lookupRes=0;
	long linkID=0;
	float aveUDC=0.0;
	int erpStartTimeInSec=0;
	int erpEndTimeInSec=0;
	CTime erpStartCTime;
	CTime erpEndCTime;
	char *strInput;
	char* token;
	char seps[]="|";
	try{
		int simStartTimeInSec=simRequest->getStartTimeInSec();
		int simEndTimeInSec=simRequest->getEndTimeInSec();
		CTime simStartCTime=simRequest->getStartCTime();
		CTime simEndCTime=simRequest->getEndCTime();

		//[1] Loop thru Rates to find if any costs within job period
		POSITION pos=map_SimErpRates.GetStartPosition();
		while(pos != NULL){ //Have to loop thru all because keys are not sorted, cannot break
			map_SimErpRates.GetNextAssoc(pos,keyStartTimeEndTime,vtr_ErpZone);

			strInput=_strdup(LPCTSTR(keyStartTimeEndTime)); //Converting from CString to char*
			token=strtok(strInput, seps);
			int keyStartTimeInSec=atoi(token);
			token= strtok(NULL, seps);
			int keyEndTimeInSec=atoi(token);
		
			//OUTSTANDING - ERP should not have minight cross, so design below did not take care
			if(keyStartTimeInSec<simEndTimeInSec && keyEndTimeInSec>=simStartTimeInSec){
				msg.Format("## key=%s  : Within SimStart=%d and SimEnd=%d, NumZones=%d",
					keyStartTimeEndTime,simStartTimeInSec,simEndTimeInSec,vtr_ErpZone.size());
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeERPToInputFile",msg);
				//[2] If found need to apply rates, loop thru zones
				for(int i=0;i<vtr_ErpZone.size();i++){ //Loop thru all zones with rates in this timeframe
					CErpZone erpZone=vtr_ErpZone.at(i);
					zoneID=erpZone.getZoneID();
					aveUDC=erpZone.computeAveUserDefCost();
					erpStartTimeInSec=erpZone.getStartTimeInSec();
					erpEndTimeInSec=erpZone.getEndTimeInSec();
					erpStartCTime=erpZone.getStartCTime();  //IMPORTANT - No date component in this CTime
					erpEndCTime=erpZone.getEndCTime();

					//[2a] Adjust Start Time. IMPORTANT - no date component cannot compare CTime direct. But shld not have midnight cross
					if(erpStartTimeInSec<simStartTimeInSec) {
						msg.Format("  (a) Adjust: ErpStartTime=%s %d earlier than SimStartTime. Set to %s %d, same as SimStartTime",
							printCtime(erpStartCTime,PTIME),erpStartTimeInSec,
							printCtime(simStartCTime,PTIME),simStartTimeInSec);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeERPToInputFile",msg);
						erpStartTimeInSec=simStartTimeInSec;
					}
					//[2b] Adjust end time.  Not so critical so long as network is not saved
					if(erpEndTimeInSec>simEndTimeInSec){
						CTime closeSimEndTime=simEndCTime;
						CTimeSpan ts(1); //1 sec
						closeSimEndTime=closeSimEndTime-ts;
						int closeSimEndTimeInSec=closeSimEndTime.GetHour()*3600+closeSimEndTime.GetMinute()*60+closeSimEndTime.GetSecond();

						msg.Format("  (b) Adjust: ErpEndTime=%s %d later than SimEndTime. Set to %s %d, near to SimEndTime",
							printCtime(erpEndCTime,PTIME),erpEndTimeInSec,
							printCtime(closeSimEndTime,PTIME),closeSimEndTimeInSec);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeERPToInputFile",msg);
						erpEndTimeInSec=closeSimEndTimeInSec;  //IMPORTANT - Subtract 1 sec so that got chance to remove UDC
					}

					if(aveUDC>CSimPty::NA_LK_UDC){ //got cost then send
						lookupRes=map_SimErpLoc.Lookup(zoneID,vtr_LinkIDInZone);
						if(lookupRes!=0){//key found
							//[3] Loop thru links within each zone
							for(int j=0;j<vtr_LinkIDInZone.size();j++){ //Loop thru all zones with rates in this timeframe
								linkID=vtr_LinkIDInZone.at(j);
								filestr.Format("%s=%ld,%d,%d,%g\n",
									CSimPty::HDR_ERP,linkID,erpStartTimeInSec,erpEndTimeInSec,aveUDC);
								inputFile->Write(filestr,strlen(filestr));
								CLogger::writeLog(CLogger::INFO,"CEngCtrl","writeERPToInputFile",filestr);

								//Just for printing
								msg.Format("\t\t%s: Link=%ld, StartTime=%d, EndTime=%d, UDC=%g",CSimPty::HDR_ERP,linkID,erpStartTimeInSec,erpEndTimeInSec,aveUDC);
								CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeERPToInputFile",msg);
							}//end [3] end loop thru links in each zone
						}
						else{
							msg.Format(" Unknown zone=%s, unable to find links in this zone to simulate. Please reload buffer.",zoneID);
							CLogger::writeLog(CLogger::WARN,"CEngCtrl","writeERPToInputFile",msg);
						}
					}//got cost
					else{
						msg.Format(" NoNeedSimulate: Zone=%s, Cost=%g < NA_LK_UDC",zoneID,aveUDC);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeERPToInputFile",msg);
					}
				}//[2]
			}//need to apply rates
			else{
				msg.Format("## NoNeedSimulate: key=%s, keyStartTime=%d: Not Within SimStart=%d and SimEnd=%d",keyStartTimeEndTime,simStartTimeInSec,simEndTimeInSec);
				CLogger::writeLog(CLogger::INFO,"CEngCtrl","writeERPToInputFile",msg);
			}
			free(strInput);

		}//end [1] loop thru rates
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeERPToInputFile","Error encountered");
	}
}//end writeERPToInputFile

void CEngineControl::writeIRToInputFile(CFile* inputFile,CSimRequest* simRequest)
{
	try{
		int lanenum;
		CSimIR simir;
		long keyIRID;
		CString msg;
		CString filestr;
		int incStartTimeInSec=0;
		int incEndTimeInSec=0;
		CTime incStartCTime;
		CTime incEndCTime;
		CTime simStartCTime;
		CTime simEndCTime;
		int simStartTimeInSec=0;
		int simEndTimeInSec=0;
		bool needToSimIR=true;  //check entire IR
		bool needToSimIRStage=true; //check IR stage by stage
		bool needToSimIRAct=true; //check if assoc actions needed
		vector<CSimIR> vtr_IR;
		int numIRLinks=0;
		int incDuration=0;
		int numActions=0;
		CString strLaneBlkList="";

		simStartCTime=simRequest->getStartCTime();
		simEndCTime=simRequest->getEndCTime();
		simStartTimeInSec=simRequest->getStartTimeInSec(); //Careful of midnight cross over
		simEndTimeInSec=simRequest->getEndTimeInSec(); //Careful of midnight cross over

		//IRDESIGN 1 Just simulate the most updated IR
		//[1] Run thru IR buffer with validation checks
/*		POSITION pos=sim_IRQueue.GetStartPosition();
		for(int i=0;i<sim_IRQueue.GetCount();i++){
			sim_IRQueue.GetNextAssoc(pos,keyIRID,simir);
*/
		//IRDESIGN 2 Simulate a progressive IR (e.g. Change in lane blk)
		//Loop thru all IR
		POSITION pos=sim_IRQueue.GetStartPosition();
		while(pos != NULL){ //Use this better cos removing from buffer on the fly
			sim_IRQueue.GetNextAssoc(pos,keyIRID,vtr_IR);  //run through to vtr get All IR stages

			//---------------------------------------- [1] Adjust entire IR's start and end time --------------------------------------
			//Each IR can have >1stage.  Get  true start and end time(set by operator) for checking against sim period
			CSimIR simirFirstStage=vtr_IR[0];   //first element. 
			CSimIR simirLastStage=vtr_IR[vtr_IR.size()-1]; //last element, if over, will contain a valid CTIme

			incStartTimeInSec=simirFirstStage.getStartTimeInSec();  //Careful of midnight cross over
			incEndTimeInSec=simirLastStage.getEndTimeInSec();  //Careful of midnight cross over
			incStartCTime=simirFirstStage.getStartCTime(); //need to consider date as well
			incEndCTime=simirLastStage.getEndCTime();
			needToSimIR=true; //reset

			//1a Inc starts only after sim period.  
			if(incStartCTime>simEndCTime){//inc starts only after sim period
				msg.Format("## NoNeedSimulate: IR=%ld, IR Original StartTime=%s %d later than SimEnd=%s %d",
					keyIRID,printCtime(incStartCTime,PDATETIME),incStartTimeInSec,
					printCtime(simEndCTime,PDATETIME),simEndTimeInSec);
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);
				needToSimIR=false;
			}
			//1b inc ended before sim period. Remove from buffer
			if(incEndCTime!=CSimPty::NA_IR_CTIME && incEndCTime<simStartCTime){
				msg.Format("## NoNeedSimulate: IR=%ld, IR Original EndTime=%s %d earlier than SimStart=%s %d",
					keyIRID,printCtime(incEndCTime,PDATETIME),incEndTimeInSec,
					printCtime(simStartCTime,PDATETIME),simStartTimeInSec);
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);
				needToSimIR=false;

				//IMPORTANT - should remove IR from buffer. Reason for removing here instead of IR Finish 
				//bcos here we know sim period, and inc is def out of sim period and all subsequent jobs
				BOOL remres=sim_IRQueue.RemoveKey(keyIRID); //Don't even need to simulate prev stages
				if(remres==TRUE){
					msg.Format("  IR=%ld removed from buffer",keyIRID);
					CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);
				}
				else{
					msg.Format("  IR=%ld cannot be removed from buffer, please check codes",keyIRID);
					CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeIRToInputFile",msg);
				}
			}//-------------------------------------- [1] end Adjust entire IR's start and end time ------------------------------------


			//--------------------------------------- [2] Adjust IR's start and end time stage by stage----------------------------------
			if(needToSimIR==true){
				for(int k=0;k<vtr_IR.size();k++){ //loop thru stages
					simir=vtr_IR[k];
					//Now get the times in stages to adjust if necessary
					incStartTimeInSec=simir.getStartTimeInSec();  //Careful of midnight cross over
					incEndTimeInSec=simir.getEndTimeInSec();  //Careful of midnight cross over
					incStartCTime=simir.getStartCTime(); //need to consider date as well
					incEndCTime=simir.getEndCTime();
					numIRLinks=simir.getNumLinkIDInList();  //1 link, 1 inc
					numActions=simir.getNumActions();  //1 IR can have >1 action

					needToSimIRStage=true; //reset for 2nd round check
					needToSimIRAct=true; //reset for 2nd round check
					msg.Format("## Stage=%d, IR=%ld, Original StageStartTime=%s %d s,    Original StageEndTime=%s %d s", 
							(k+1),simir.getIRID(),printCtime(incStartCTime,PDATETIME),incStartTimeInSec,
							printCtime(incEndCTime,PDATETIME),incEndTimeInSec);
					CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);

					//2a IMPORTANT - If inc start time is earlier than sim start time, AIMSUN cannot simulate
					//Reset the inc to start to sim start time & adjust duration accordingly. Note dur can be longer than sim end time
					if(incStartCTime<simStartCTime){
						msg.Format("  Adjust: StageStartTime earlier than SimStartTime. Set to same as SimStartTime=%s %d",
							printCtime(simStartCTime,PDATETIME),simStartTimeInSec);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);
						incStartTimeInSec=simStartTimeInSec;  //reset inc start time
						incStartCTime=simStartCTime;  //reset CTime also to take care of midnight cross
					}//2a

					if(incEndCTime==CSimPty::NA_IR_CTIME){ //2b Invalid end time, then set as request end time
						msg.Format("  Adjust: No StageEndTime yet bcos IR not over. Set to same as SimEndTime=%s %d",
							printCtime(simEndCTime,PDATETIME),simEndTimeInSec);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);
						incEndTimeInSec=simEndTimeInSec;
						incEndCTime=simEndCTime;  //reset CTime also to take care of midnight cross
					}//2b
					//------------------------------- [2] end Time adjustment ---------------------------------------

					//--------------------------------------- [3] Validation Checks ----------------------------------
					//3a Valid end time , then check against sim start time. end time earlier than sim start time, actually no need to simulate
					if(incEndCTime!=CSimPty::NA_IR_CTIME && incEndCTime<simStartCTime){
						msg.Format("  NoNeedSimulate: StageEndTime=%s %d earlier than SimStartTime=%s %d",
							printCtime(incEndCTime,PDATETIME),incEndTimeInSec,
							printCtime(simStartCTime,PDATETIME),simStartTimeInSec);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);
						needToSimIRStage=false;
						needToSimIRAct=false; 
					}
					else{
						//3b Check duration, can be negative if IW clock and PSS clock not synch.  
						//Updating Time (set at PSS) is earlier than Start Time of IR (set at IW)					
						CTimeSpan ts=incEndCTime-incStartCTime;  	//IMPORTANT SimHo 20050909 - Better to use CTime to compute cos may cross at midnight
						incDuration=ts.GetTotalSeconds();
						if(incDuration<=0){
							msg.Format("  NoNeedSimulate: Dur=%d.  IR may be over or system clocks not synchronised",incDuration);
							CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);
							needToSimIRStage=false;
							needToSimIRAct=false; 
						}
						else{
							//3c IMPORTANT - Lane blockage.  If there are >1 lane blocked, simulate as >1 incidents in AIMSUN
							//If no lane blk, no need to insert IR obj but STILL need IR assoc action
							strLaneBlkList=simir.getLanesBlockInString();
							if(strLaneBlkList.GetLength()<=0) {
								msg.Format("  NoNeedSimulate: No lane blocked.  IR may be SlowTraffic, Diversion, Weather. But still need to simulate IRAct");
								CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);
								needToSimIRStage=false;
								needToSimIRAct=true; 
							}//end 3c if all passed means need to simulate IR and IRAct
						}//end 3b
					}//end 3a
					//------------------------------- [3] end Validation ---------------------------------------

					//------------------------------- [4] Process IR ---------------------------------------
					if(needToSimIRStage==true){
						//4a Run thru all links assoc with this IR, 1 link 1 inc since in AIMSUN cannot define inc across links
						//Method will throw exception if the vtrs are not equal in size
						CList<CString, LPCSTR>vtr_List;
						simir.getLinkLengthDistListInString(&vtr_List);
						CString strLinkList=vtr_List.GetAt(vtr_List.FindIndex(0));
						CString strDistToUpnodeList=vtr_List.GetAt(vtr_List.FindIndex(1));
						CString strIRLengthList=vtr_List.GetAt(vtr_List.FindIndex(2));

//						filestr.Format("IR,%ld,%s,%s,%s,%s,%d,%d\;\0", //For Socket
						//For Input File
						filestr.Format("%s=%ld,%d,%s,%s,%s,%s,%d,%d\n",
										CSimPty::HDR_IR,
										simir.getIRID(),
										(k+1),
										strLinkList,
										strLaneBlkList,
										strDistToUpnodeList,
										strIRLengthList,
										incStartTimeInSec,  //IMPORTANT - use adjusted
										incDuration  //IMPORTANT - use adjusted
						);
						inputFile->Write(filestr,strlen(filestr));	
						CLogger::writeLog(CLogger::INFO,"CEngCtrl","writeIRToInputFile",filestr);
						//Print for checking
						msg.Format("   %s=%ld, Stage=%d, LinkList=%s, LaneList=%s, DistToUpnodeList=%s, LengthList=%s, StartTime=%d, Dur=%d",
								CSimPty::HDR_IR,
								simir.getIRID(),
								(k+1),
								strLinkList,
								strLaneBlkList,
								strDistToUpnodeList,
								strIRLengthList,
								incStartTimeInSec,
								incDuration);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);
					}//needToSimIRStage==true

					//------------------------------- [5] Process IR Assoc Actions ---------------------------------------
					if(needToSimIRAct==true){
						for(int n=0;n<numActions;n++){
							CIPAction ipact=simir.getIPAction(n);
							//For Socket
							//filestr.Format("IP,%s,%ld,%ld,%d,%d,%d,%ld,%ld,%d,%d,%g,%d,%d,%g;\0",
							//For Input file
							filestr.Format("%s=%s,%ld,%ld,%d,%s,%d,%d,%ld,%ld,%d,%d,%g,%d,%d,%d,%g\n",
								CSimPty::HDR_IP,
								ipact.getActType(),
								simir.getIRID(),
								k+1,  //Stage to replace IP id
								n+1,  //Action id to replace cmd ID
								ipact.getEqtSiteID(),
								incStartTimeInSec, //IMPORTANT -Use adjusted
//								incEndTimeInSec,  //IMPORTANT - better to use dur to avoid midnight cross
								incDuration,  //IMPORTANT -Use adjusted
								ipact.getFLink(),
								ipact.getTLink(),
								ipact.getOri(),
								ipact.getDes(),
								ipact.getSpdLimRed(),
								ipact.getRampStatus(),
								ipact.getFLane(),
								ipact.getVehType(),
								ipact.getCompLevel()
							);

							inputFile->Write(filestr,strlen(filestr));	
							CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeIPToInputFile",filestr);
							//Print for easier checking 
							msg.Format("   IR=%ld, Stage=%ld, Cmd=%d, ActType=%s, Dur=%d, EndTime=%d, Flink=%ld, Tlink=%ld, Ori=%d, Des=%d, SpdLimRed=%g, Flane=%d, VehType=%d, CompLevel=%g",
								simir.getIRID(),
								k+1, //stage
								n+1, //action id
								ipact.getActType(),
								incStartTimeInSec,
//								incEndTimeInSec,  //IMPORTANT - better to use dur to avoid midnight cross
								incDuration,
								ipact.getFLink(),
								ipact.getTLink(),
								ipact.getOri(),
								ipact.getDes(),
								ipact.getSpdLimRed(),
								ipact.getFLane(),
								ipact.getVehType(),
								ipact.getCompLevel()
							);
							CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile",msg);
						}//[4] run thru cmds in each IP
					}//nneedToSimIRAct==true

				}//1a run thru all stages of each IR
			}//needToSimIR=true

		}//run thru num of IR
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeIRToInputFile",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeIRToInputFile","Error encountered");
	}
	CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIRToInputFile","## Completed");
}//end writeIRToInputFile

void CEngineControl::writeIPToInputFile(CFile* inputFile,CSimRequest* simRequest)
{
	try{
		CString msg;
		CString filestr;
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
		int simStartTimeInSec=0;
		int simEndTimeInSec=0;
		int actionDuration=0;

		bool needToSimIPForThisIR=true;
		bool needToSimIP=true;
		long keyIRID;
		vector<CSimIP> vtr_IP;
		simStartCTime=simRequest->getStartCTime();
		simEndCTime=simRequest->getEndCTime();
		simStartTimeInSec=simRequest->getStartTimeInSec();
		simEndTimeInSec=simRequest->getEndTimeInSec();

		//IMPORTANT - SimHo 20050203 Add all KPE IP into the itransport IP queue
		if(CSimPty::getProperty("isKPEInOperation")=="true"){
			POSITION pos=map_KPEIP.GetStartPosition();
			while(pos!=NULL){//IMPORTANT - dummy KPE IRID(=1) cannot conflict with itransport IRID
				map_KPEIP.GetNextAssoc(pos,keyIRID,vtr_IP); 
				sim_IPQueue.SetAt(keyIRID,vtr_IP);
			}
		}

		//Process IP to AIMSUN Format
		if(sim_IPQueue.GetCount()>0){
			//----------------------------------------------- [1] Loop thru IP
			POSITION pos2=sim_IPQueue.GetStartPosition();
			while(pos2!=NULL){
				sim_IPQueue.GetNextAssoc(pos2,keyIRID,vtr_IP); 
				//IRDESIGN 1 May need to Look for IR in Buffer for validation check
/*				lookupIR=sim_IRQueue.Lookup(simip.getIRID(),simir);  //find the corresponding IR
				if(lookupIR!=0){//found
				}
				else{//IR not found not in buffer (Finished), Remove IP of IRID=xxx from sim_IPQueue " after last simulation of revert IP
				}*/
				//IRDESIGN 2 May need to Look for IR in Buffer for validation check.  IMPORTANT - must get the correct stage of IR

				//------------------------------------------------- [2] Need to validate whether to simulate IP for this IR
				CSimIP simipFirst=vtr_IP[0];
				CSimIP simipLast=vtr_IP[vtr_IP.size()-1];  //Only if >1
				actionStartTimeInSec=simipFirst.getStartTimeInSec();
				actionEndTimeInSec=simipLast.getEndTimeInSec(); 
				actionStartCTime=simipFirst.getStartCTime(); //need to consider date as well
				actionEndCTime=simipLast.getEndCTime();
				needToSimIPForThisIR=true; //reset				

				//2a If IP period already out of sim period, no need to simulate.  Will remove from buffer when IR over
				if(actionStartCTime>simEndCTime){//inc starts only after sim period
					msg.Format("## NoNeedSimulate: IR=%ld, IP=%ld, IPStartTime=%s %d later than SimEnd=%s %d",
						simipFirst.getIRID(),simipFirst.getIPID(),
						printCtime(actionStartCTime,PDATETIME),actionStartTimeInSec,
						printCtime(simEndCTime,PDATETIME),simEndTimeInSec);
					CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIPToInputFile",msg);
					needToSimIPForThisIR=false;
				}
				//2b IP ended before sim period
				if(actionEndCTime!=CSimPty::NA_IR_CTIME && actionEndCTime<simStartCTime){ 
					msg.Format("## NoNeedSimulate: IR=%ld, IP=%ld, IPEndTime=%s %d earlier than SimStart=%s %d",
						simipLast.getIRID(),simipLast.getIPID(),
						printCtime(actionEndCTime,PDATETIME),actionEndTimeInSec,
						printCtime(simStartCTime,PDATETIME),simStartTimeInSec);
					CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIPToInputFile",msg);
					needToSimIPForThisIR=false;

					//IMPORTANT - should remove IP from buffer. Reason for removing here instead of IR Finish 
					//bcos here we know sim period, and ip is def out of sim period and all subsequent jobs
					BOOL remres=sim_IPQueue.RemoveKey(keyIRID); //Don't even need to simulate prev stages
					if(remres==TRUE){
						msg.Format("  IP for IR=%ld removed from buffer",keyIRID);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIPToInputFile",msg);
						needToSimIPForThisIR=false;
						//SimHo 20050729 SATR0 Debug - Not to break, else will not loop thru other IR
//						break; //no longer need to loop thru rest of the IP for this IR
					}
					else{
						msg.Format("  IP for IR=%ld cannot be removed from buffer, please check codes",keyIRID);
						CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeIPToInputFile",msg);
					}
				}//Got IP End TIme (IR finished) and IP End Time is earlier than SimStart

				//------------------------------------------------- [3] Loop thru IP for this IR.  Each IR can have >1IP
				if(needToSimIPForThisIR==true){
					for(int k=0;k<vtr_IP.size();k++){
						//IMPORTANT - Cmds and Actions are different.  Number may be different also
						simip=vtr_IP[k];
						numCmds=simip.getNumCmds();
						numActions=simip.getNumActions();
						needToSimIP=true; //reset for second round check

						actionStartTimeInSec=simip.getStartTimeInSec();
						actionEndTimeInSec=simip.getEndTimeInSec(); 
						actionStartCTime=simip.getStartCTime(); //need to consider date as well
						actionEndCTime=simip.getEndCTime();
						msg.Format("## IR=%ld, IP=%d, Original StartTime=%s %d s,    Original EndTime=%s %d s", 
								simip.getIRID(),simip.getIPID(),
								printCtime(actionStartCTime,PDATETIME),actionStartTimeInSec,
								printCtime(actionEndCTime,PDATETIME),actionEndTimeInSec);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIPToInputFile",msg);

						//3a If action start time is earlier than sim start time, AIMSUN cannot simulate
						//Reset action starttime to sim start time.  No need to adjust end time. Note dur can be longer than sim end time
						if(actionStartCTime<simStartCTime){
							msg.Format("    Adjust: IPStartTime earlier than SimStartTime. Set to same as SimStartTime=%d",simStartTimeInSec);
							CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIPToInputFile",msg);
							actionStartTimeInSec=simStartTimeInSec;  //reset inc start time
							actionStartCTime=simStartCTime;  //reset CTime also
						}
						//3b If IP has no valid action end time, reset to sim end time.  Usually this will occur for last IP for this IR
						if(actionEndCTime==CSimPty::NA_IR_CTIME){
							msg.Format("   Adjust: No IPEndTime yet. Set IPEndTime same as SimEndTime=%d",simEndTimeInSec);
							CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIPToInputFile",msg);
							actionEndTimeInSec=simEndTimeInSec;
							actionEndCTime=simEndCTime;
						}

						//------------------------------------------------- [4] Validate
						//4a Valid end time. Check end time earlier than sim start time, actually no need to simulate 
						if(actionEndCTime!=CSimPty::NA_IR_CTIME && actionEndCTime<simStartCTime){
							msg.Format("   NoNeedSimulate: IPEndTime=%d earlier than SimStartTime=%d",actionEndTimeInSec,simStartTimeInSec);
							CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIPToInputFile",msg);
							needToSimIP=false;
						}
						else{
							//4b Check for positive duration							
							CTimeSpan ts=actionEndCTime-actionStartCTime; //IMPORTANT SimHo 20050909 - Better to use CTime to compute cos may cross at midnight
							actionDuration=ts.GetTotalSeconds();
							if(actionDuration<=0){
								msg.Format("   NoNeedSimulate: Dur=%d.  Problem with IP or system clocks not synchronised",actionDuration);
								CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIPToInputFile",msg);
								needToSimIP=false; 
							}//ed 4b
						}//end 4a

						if(needToSimIP==true){
							//[5] Loop thru actions in each IP
			/*				for(int p=0;p<numCmds;p++){ //If need to get anything from ommands
								CIPCmd ipcmd=simip.getIPCmd(p);
							}*/
							for(int n=0;n<numActions;n++){
								CIPAction ipact=simip.getIPAction(n);
								//For Socket
								//filestr.Format("IP,%s,%ld,%ld,%d,%d,%d,%ld,%ld,%d,%d,%g,%d,%d,%g;\0",
								//For Input file
								filestr.Format("%s=%s,%ld,%ld,%d,%s,%d,%d,%ld,%ld,%d,%d,%g,%d,%d,%d,%g\n",
									CSimPty::HDR_IP,
									ipact.getActType(),
									simip.getIRID(),
									simip.getIPID(),
									n+1,
									ipact.getEqtSiteID(),
	//								simip.getStartTimeInSec(), //IMPORTANT -Use adjusted
	//								simip.getEndTimeInSec(),  //IMPORTANT -Use adjusted
									actionStartTimeInSec,
	//								actionEndTimeInSec,
									actionDuration,  //IMPORTANT - better to use duration to avoid midnight cross
									ipact.getFLink(),
									ipact.getTLink(),
									ipact.getOri(),
									ipact.getDes(),
									ipact.getSpdLimRed(),
									ipact.getRampStatus(),
									ipact.getFLane(),
									ipact.getVehType(),
									ipact.getCompLevel()
								);
								inputFile->Write(filestr,strlen(filestr));	
								CLogger::writeLog(CLogger::INFO,"CEngCtrl","writeIPToInputFile",filestr);
								//Print for easier checking 
								msg.Format("   IR=%ld, IP=%ld, Cmd=%d, Eqt=%s, ActType=%s, StartTime=%d, Dur=%d, Flink=%ld, Tlink=%ld, Ori=%d, Des=%d, SpdLimRed=%g, RampStatus=%d, Flane=%d, VehType=%d, CompLevel=%g",
									simip.getIRID(),
									simip.getIPID(),
									n+1,
									ipact.getEqtSiteID(),
									ipact.getActType(),
									actionStartTimeInSec,
//									actionEndTimeInSec,
									actionDuration,  //IMPORTANT - better to use duration to avoid midnight cross
									ipact.getFLink(),
									ipact.getTLink(),
									ipact.getOri(),
									ipact.getDes(),
									ipact.getSpdLimRed(),
									ipact.getRampStatus(),
									ipact.getFLane(),
									ipact.getVehType(),
									ipact.getCompLevel()
								);
								CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIPToInputFile",msg);

							}//run thru cmds in each IP
						}//[5] needToSimIP=true

					}//[3] run thru all IP for this IR
				}//[3] needToSimIPForThisIR=true

			}//end [1] run thru all keys in buffer (loop thru all IR in this buffer)
		}//if num of IP>0
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeIPToInputFile",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeIPToInputFile","Error encountered");
	}
	CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeIPToInputFile","## Completed ");
}//end writeIPToInputFile

void CEngineControl::deriveIRLinkChainage(long downstreamLink,long upstreamLink,float distToUpnode,CSimIR* simir)
{
	CString msg;
	float totLength=CSimPty::DEF_IR_LENGTH;
	float irlength=CSimPty::DEF_IR_LENGTH;
	CString strLinkList="";
	CString strLengthList="";
	CString strDistToUpnodeList="";
	CString key="";
	int lookup=0;
	vector<CLinkData> vtrLinkData;
	CString strtmp="";
	bool isFirstLinkFound=false;
	bool isLastLinkFound=false;

	try{
		totLength=simir->computeTotLengthInMeter();

		//[1] If same Link ID, not a problem, just compute the length as difference btw uppt and dnpt
		if(upstreamLink==downstreamLink){
			if(upstreamLink==CSimPty::NA_LINKID){//both are NA link ID, smtg very wrong
				throw exception("Both upstreamLink and downstreamLink are NA values, cannot derive");
			}
			isFirstLinkFound=true;
			isLastLinkFound=true;
			strLinkList.Format("%ld",downstreamLink);
			strLengthList.Format("%g",totLength);
			strDistToUpnodeList.Format("%g",distToUpnode);  //get the first element
		}
		else{//[2] Different Links
			//2a Only know link chainage if Eway or Tun Main
			if((simir->getLocType()==CSimPty::IR_LOCTYPE_EWAY && simir->getLocCode()==CSimPty::IR_LOCCODE_MAIN) ||
				(simir->getLocType()==CSimPty::IR_LOCTYPE_TUN && simir->getLocCode()==CSimPty::IR_LOCCODE_MAIN) ||
				(simir->getLocType()==CSimPty::IR_LOCTYPE_EA && simir->getLocCode()==CSimPty::IR_LOCCODE_MAIN)){
				
				key.Format("%s|%d",simir->getRoadname(),simir->getDir());
				lookup=map_EwayLinkMap.Lookup(key,vtrLinkData);
				if(lookup!=0){ //Can find
					//[3] Loop thru to find link chainage along this rd and dir.  IMPORTANT - always from Dnstream to Upstream
					for(int i=0;i<vtrLinkData.size();i++){
						CLinkData lkdata=vtrLinkData.at(i);

						//3a Found 1st link in series
						if(isFirstLinkFound==false && downstreamLink==lkdata.getExternalID()){
							strLinkList.Format("%ld",lkdata.getExternalID());
							//IMPORTANT - derive later at API where we can access link length
							strDistToUpnodeList.Format("%g",distToUpnode);
							strLengthList.Format("%g",totLength); //Put in the total length first
							isFirstLinkFound=true;
						}//found first link

						//3b Found subsequent links
						else if(isFirstLinkFound==true){
							strtmp.Format(",%ld",lkdata.getExternalID());
							strLinkList=strLinkList+strtmp;
							//IMPORTANT - Derive length later in API where we can access link length
							strtmp.Format(",%g",CSimPty::NA_IR_DISTTOUPNODE);
							strDistToUpnodeList=strDistToUpnodeList+strtmp;
							strtmp.Format(",%g",CSimPty::NA_LK_LENGTH);
							strLengthList=strLengthList+strtmp;

							if(upstreamLink==lkdata.getExternalID()){
								isLastLinkFound=true;
								break; //found last link already
							}
						}//end 3b
					}//3 loop thru all links
				}//found rd|dir in CMap
			}//2a Eway or Tun Main
			//2b Arterial or Eway exits/ent, No way to get linkage
			else{
				isFirstLinkFound=true;
				isLastLinkFound=true;
				strLinkList.Format("%ld,%ld",downstreamLink,upstreamLink);
				strLengthList.Format("%g,%g",totLength,CSimPty::NA_LK_LENGTH);
				strDistToUpnodeList.Format("%g,%g",distToUpnode,CSimPty::NA_IR_DISTTOUPNODE); 
			}
		}//Different up and dn link

		//IMPORTANT - must synchronise with SimDevEngine - these are in lists
		if(isFirstLinkFound==true &&  isLastLinkFound==true){  //Both found
			msg.Format("key=%s--> Found LinkList=%s   LengthList=%s   DistToUpnodeList=%s",key,strLinkList,strLengthList,strDistToUpnodeList);
			CLogger::writeLog(CLogger::TEST,"CEngCtrl","deriveIRLinkChainage",msg);
		}
		else{
			if(isFirstLinkFound==false)
				msg.Format("Cannot find DownstreamLink=%ld for key=%s. Assume no chainage",downstreamLink,key);
			if(isLastLinkFound==false)
				msg.Format("Cannot find UpstreamLink=%ld for key=%s. Assume no chainage",upstreamLink,key);
			CLogger::writeLog(CLogger::WARN,"CEngCtrl","deriveIRLinkChainage",msg);

			//Handle same as arterial, no chainage
//			isFirstLinkFound=true; //not needed
//			isLastLinkFound=true; //not needed
			strLinkList.Format("%ld,%ld",downstreamLink,upstreamLink);
			strLengthList.Format("%g,%g",totLength,CSimPty::NA_LK_LENGTH);
			strDistToUpnodeList.Format("%g,%g",distToUpnode,CSimPty::NA_IR_DISTTOUPNODE);
		}
		simir->setListLinkID(strLinkList);
		simir->setListIRLength(strLengthList);
		simir->setListDistToUpnode(strDistToUpnodeList);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","deriveIRLinkChainage",e.what());
		throw; //Throw out again to prevent adding this IR to queue
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","deriveIRLinkChainage","Error encountered");
		throw;
	}
}//end deriveIRLinkChainage


void CEngineControl::convertIRToActions(CSimIR* simir)
{
	CString msg;
	CString keyCmdList;
	CString actType;
	CIPAction actObjInMap; //original object in Map
	int ctrMatchType=0;
	int ctrMatchVisi=0;

	long irID=simir->getIRID();
	int irDir=CSimPty::NA_IR_DIR;
	CString irRoadname="";
	CString irLocDetail="";
	int irLocType=CSimPty::NA_IR_LOCTYPE;
	int irLocCode=CSimPty::NA_IR_LOCCODE;
	int irType=CSimPty::NA_IR_TYPE;
	int irVisi=CSimPty::NA_IR_VISI;

	try{
		//--------------------- 1a For every IR, also have an associated action -CHGSPD
		irDir=simir->getDir();
		irRoadname=simir->getRoadname();
		irLocDetail=simir->getLocDetail();
		irLocType=simir->getLocType();
		irLocCode=simir->getLocCode();
		irType=simir->getType();
		irVisi=simir->getVisibility();
		ctrMatchType=0; //reset
		ctrMatchVisi=0; //reset
		int lookupres=0;
		vector<CIPAction> vtrIPAction;

		////////////////////////// IRVIS /////////////////////////////////
		lookupres=map_SimActionValue.Lookup(CSimPty::HDR_IRVIS,vtrIPAction);
		if(lookupres!=0){ //found key
			for(int i=0;i<vtrIPAction.size();i++){
				actObjInMap=vtrIPAction.at(i);
				keyCmdList=actObjInMap.getCmdList();

				if(irVisi==atoi(keyCmdList)){
					actType=actObjInMap.getActType();
					//Copy the original actobj
					CIPAction ipact;
					ipact.copyAction(&actObjInMap);
					msg.Format("## (a) IR=%ld, Visi=%d -->Match key=%s, ActType=%s, SpdLimRed=%g, CompLevel=%g",
							irID,irVisi,keyCmdList,ipact.getActType(),ipact.getSpdLimRed(),ipact.getCompLevel());
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIRToActions",msg);

					//1b Set The link for spd chg
					if(actType.Compare(CSimPty::IP_ACT_CHGSPD)==0){
						//IMPORTANT - All links for this IR will have associated actions
						for(int j=0;j<simir->getNumLinkIDInList();j++){
							long affectedLink=simir->getLinkIDFromList(j);
							ipact.setFLink(affectedLink);  //IMPORTANT - downstream link id has spd reduction
							ipact.setTLink(CSimPty::NA_LINKID);  //not required
							simir->addIPAction(ipact); //Add to CSimIR
	//						index=simir->getNumActions()-1;
	//						simir->printAction(index);
							msg.Format("\t(b) IR=%ld, Flink=%ld -->Ok, Add action to SimIP",irID,affectedLink);
							CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIRToActions",msg);
							++ctrMatchVisi;
						}
					}
					else{
						msg.Format("\t(b) IR=%ld, actType=%s -->Unknown location for this act type, cannot convert",irID,actType);
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","convertIRToActions",msg);
					}
	//				break; //IMPORTANT DO NOT break cos may have >1 action
				}//found match in visi value
			}//loop thru all IRVIS actions
		}//found key
		if(ctrMatchVisi==0 &&  irVisi!=CSimPty::IR_VISI_NORM){
			msg.Format("## (a) IR=%ld, Visi=%d -->No match for visibility, cannot convert. Check DB table for completeness",irID,irVisi);
			CLogger::writeLog(CLogger::WARN,"CEngCtrl","convertIRToActions",msg);
		}

		////////////////////////// IRTYPE /////////////////////////////////
		vtrIPAction.clear();
		lookupres=map_SimActionValue.Lookup(CSimPty::HDR_IRTYPE, vtrIPAction);
		if(lookupres!=0){ //found key
			for(int i=0;i<vtrIPAction.size();i++){
				actObjInMap=vtrIPAction.at(i);
				keyCmdList=actObjInMap.getCmdList();

				if(irType==atoi(keyCmdList)){
					actType=actObjInMap.getActType();
					//Copy the original actobj
					CIPAction ipact;
					ipact.copyAction(&actObjInMap);
					msg.Format("## (a) IR=%ld, Type=%d -->Match key=%s, ActType=%s, SpdLimRed=%g, CompLevel=%g",
							irID,irType,keyCmdList,ipact.getActType(),ipact.getSpdLimRed(),ipact.getCompLevel());
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIRToActions",msg);

					//1b Set The link for spd chg
					if(actType.Compare(CSimPty::IP_ACT_CHGSPD)==0){
						//IMPORTANT - All links for this IR will have associated actions
						for(int j=0;j<simir->getNumLinkIDInList();j++){
							long affectedLink=simir->getLinkIDFromList(j);
							ipact.setFLink(affectedLink);  //IMPORTANT - downstream link id has spd reduction
							ipact.setTLink(CSimPty::NA_LINKID);  //not required
							simir->addIPAction(ipact); //Add to CSimIR
	//						index=simir->getNumActions()-1;
	//						simir->printAction(index);
							msg.Format("\t(b) IR=%ld, Flink=%ld -->Ok, Add action to SimIP",irID,affectedLink);
							CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIRToActions",msg);
							++ctrMatchType;
						}
					}
					else{
						msg.Format("\t(b) IR=%ld, actType=%s -->Unknown location for this act type, cannot convert",irID,actType);
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","convertIRToActions",msg);
					}
	//				break; //IMPORTANT DO NOT break cos may have >1 action
				}
			}//end run thru all possible IR actions
		}//found key
		if(ctrMatchType==0){
			msg.Format("## (a) IR=%ld, Type=%d -->No match for type, cannot convert. Check DB table for completeness",irID,irType);
			CLogger::writeLog(CLogger::WARN,"CEngCtrl","convertIRToActions",msg);
		}

		//Print to check
		simir->printAllActions();
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","convertIRToActions",e.what());
		throw new exception(e.what());
	}
}//convertIRToActions

void CEngineControl::convertIPCmdsToActions(CSimIP* simip)
{
	CString msg;
	CString keyCmdList;
	CString cmdList;
	CString cmdEqtType;
	CString cmdEqtID;
	CString cmdStatus;
	CString searchKey;
	CSimIR simir;
	CString actType;
	int isIRFound=0;
	int lookupLinks=0;  //Found assoc links
	CIPAction actObjInMap; //original object in Map
	CIPAction ipact; //after conversion, for inserting to CSimIP
	int index=0; //for printing
	int ctrMatchType;

	char* strInput;
	char* token;
	char seps[]="%"; //IMPORTANT - special token to separate msg
	seps[0]=CSimPty::IP_CMD_WILDCARD.GetAt(0);  //IMPORTANT - special token to separate msg
	int ctrTokens=0;
	int ctrMatchTokens=0;

	int irDir=CSimPty::NA_IR_DIR;
	CString irRoadname="";
	CString irLocDetail="";
	int irLocType=CSimPty::NA_IR_LOCTYPE;
	int irLocCode=CSimPty::NA_IR_LOCCODE;
	int irType=CSimPty::NA_IR_TYPE;
	long irID=simip->getIRID();
	int irDnLink=CSimPty::NA_LINKID;

	try{
		//IRDESIGN 1 [1] Get the corresponding IR for this IP, Need to formulate the search String
//		isIRFound=sim_IRQueue.Lookup(simip->getIRID(),simir);  

		//IRDESIGN 2 [1] Get the corresponding IR for this IP, Need to formulate the search String
		vector<CSimIR> vtr_IR;
		isIRFound=sim_IRQueue.Lookup(irID,vtr_IR);  

		//--------------------- 1a Get the IR to seach for assoc links
		if(isIRFound!=0){
			//To simplify, get the most recent IR for IP action conversion.  Assume location info is correct bcos it is the most impt search key
			simir=vtr_IR[vtr_IR.size()-1];  //Get the last element
			
			irDir=simir.getDir();
			irRoadname=simir.getRoadname();
			irLocDetail=simir.getLocDetail();
			irLocType=simir.getLocType();
			irLocCode=simir.getLocCode();
			irType=simir.getType();
			irDnLink=simir.getLinkIDFromList(0); //Dn link is always the first element
			ctrMatchType=0; //reset

			//--------------------- 2 IP Actions ---------------------
			int numCmds=simip->getNumCmds();			
			for(int p=0;p<numCmds;p++){	//Run thru IPCmds.  Must convert from cmds to actions
				CList < CIPAction, CIPAction&>tmpvtr_IPAction;  //Note that 1 cmd can be converted to >1 actions
				CIPCmd ipcmd=simip->getIPCmd(p);
				cmdList=ipcmd.getCmdParam();
				cmdEqtID=ipcmd.getEqtSiteID();
				cmdEqtID.TrimRight();
				cmdEqtType=ipcmd.getEqtCtrType();
				cmdStatus=(ipcmd.getCmdStatus()).Right(1);  //Get 2nd char
				ctrMatchType=0; //reset
				int lookupres=0;
				vector<CIPAction> vtrIPActionInMap;

				//[2] IMPORTANT - Only do for implemented cmds
				if(cmdStatus.Compare(CSimPty::IP_CMD_ACCEPT)==0 || cmdStatus.Compare(CSimPty::IP_CMD_DUPLICATE)==0){
					msg.Format("## (2) CmdID=%d, Eqt=%s,  Type=%s, CmdList=%s, CmdStatus=%s --> Implemented cmd, start conversion.",
						(p+1),cmdEqtID,cmdEqtType,cmdList,cmdStatus);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);

					//[3] Depending on eqt type, try to find corresponding actions
					lookupres=map_SimActionValue.Lookup(cmdEqtType,vtrIPActionInMap);
					if(lookupres!=0){ //found key
						for(int i=0;i<vtrIPActionInMap.size();i++){
							actObjInMap=vtrIPActionInMap.at(i);
							keyCmdList=actObjInMap.getCmdList();
		//					msg.Format("keyCmdList=%s, CmdList=%s",keyCmdList,cmdList);
		//					CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertIPCmdsToActions",msg);
					
							ctrTokens=0; //reset
							ctrMatchTokens=0;
							strInput=_strdup(LPCTSTR(keyCmdList));
							token = strtok(strInput, seps); //Separate using %, multiple sub strings to match
							while( token != NULL ) {	// While there are tokens in "string"
								++ctrTokens;
								if(cmdList.Find(token)>=0){
									++ctrMatchTokens;
		//							msg.Format("!! Contains Substring=%s, ctrMatch=%d,ctrTokens=%d",token,ctrMatch,ctrTokens);
		//							CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertIPCmdsToActions",msg);
								}
								else{
		//							msg.Format("!! Does not contain Substring=%s, ctrMatch=%d,ctrTokens=%d",token,ctrMatch,ctrTokens);
		//							CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertIPCmdsToActions",msg);
									break;  //no match, can quit
								}
								token = strtok(NULL, seps); //Next token
							}//end tokenizing
							free(strInput);

							if(ctrMatchTokens==ctrTokens){//then exact match
								actType=actObjInMap.getActType();
								//Copy the original actobj
								ipact.copyAction(&actObjInMap);
								ipact.setEqtSiteID(cmdEqtID);
								//Print different things for diff matcj
								if(actType.Compare(CSimPty::IP_ACT_CHGSPD)==0){
									msg.Format("\t(3a) CmdList -->Match key=%s, ActType=%s, SpdLimRed=%g, CompLevel=%g",keyCmdList,ipact.getActType(),ipact.getSpdLimRed(),ipact.getCompLevel());
								}
								else if(actType.Compare(CSimPty::IP_ACT_LANECLOSE)==0){
									msg.Format("\t(3a) CmdList -->Match key=%s, ActType=%s, Flane=%d, Tlane=%d",keyCmdList,ipact.getActType(),ipact.getFLane(),ipact.getTLane());
								}
								else if(actType.Compare(CSimPty::IP_ACT_FORCETURN)==0){
									msg.Format("\t(3a) CmdList -->Match key=%s, ActType=%s, CompLevel=%g, Ori=%d, Des=%d",keyCmdList,ipact.getActType(),ipact.getCompLevel(),ipact.getOri(),ipact.getDes());
								}				
								CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
								tmpvtr_IPAction.AddTail(ipact); //need more processing later to get assoc links
								++ctrMatchType;
		//						break;  //IMPORTANT - DO NOT break, there may >1 action
							}
						}//loop thru all actions
						if(ctrMatchType==0){
							msg.Format("\t(3a) No Match for CmdList=%s. Cannot find ActType, not converting",cmdList);
							CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
						}
					}//found eqt type
					//--------------------- Unknown eqt type
					else{
						msg.Format("\t(3) EqtType=%s --> Unknown EqtType, cannot convert.",cmdEqtType);
						CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
					}

					//[4] Formuate a new CIPAction, so as to add to CSimIP
					//4a Find the associated links. //IMPORTANT - need to loop cos 1 cmd may be converted >1action
					if(tmpvtr_IPAction.GetCount()>0){  //Found type then find assoc links
						POSITION pos2=tmpvtr_IPAction.GetHeadPosition(); 
						for(int k=0;k<tmpvtr_IPAction.GetCount();k++){ 
							ipact=tmpvtr_IPAction.GetNext(pos2);
							actType=ipact.getActType();  //IMPORTANT - diff act type in 1 cmd

							lookupLinks=0; //reset
							CIPActionMap ipActionMap;
							//Need to try a few combinations to get assoc links
							for (int m=1;m<=3;m++){
								if(m==1){
									if(irLocCode==CSimPty::IR_LOCCODE_MAIN)
										searchKey.Format("%s|%d|%d|%d|%s",cmdEqtID,irLocType,irLocCode,irDir,irRoadname);
									else //Exi or Ent
										searchKey.Format("%s|%d|%d|%d|%s",cmdEqtID,irLocType,irLocCode,irDir,irLocDetail);
								}
								else if(m==2){//regardless of loccode, try with locdetail
									searchKey.Format("%s|%d|%d|%d|%s",cmdEqtID,irLocType,irLocCode,irDir,irLocDetail);
								}
								else if(m==3){//try with blank rd name
									searchKey.Format("%s|%d|%d|%d| ",cmdEqtID,irLocType,irLocCode,irDir);
								}

								lookupLinks=map_SimActionMap.Lookup(searchKey,ipActionMap);
								if(lookupLinks!=0){ //Found key
									msg.Format("\t(4) Try=%d, Key=%s -->Match FLink=%ld, TLink=%ld, EqtLink=%ld",m,searchKey,ipActionMap.getFLink(),ipActionMap.getTLink(),ipActionMap.getEqtLink());
									CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
									break;
								}
								else{	//4b Did not find key, try again
									msg.Format("\t(4) Try=%d, Key=%s -->No match for assoc links, retrying ...",m,searchKey);
									CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
								}

							}//[4] End of tries to get assoc links

							//5 Found the assoc links, then formulate object and add acton
							if(lookupLinks!=0){
								//Last Check for invalid links. Each act type sets its Flink and Tlink differently
								if(actType.Compare(CSimPty::IP_ACT_CHGSPD)==0){
									if(ipActionMap.getEqtLink()==CSimPty::NA_LINKID){
										msg.Format("\t(5) CmdID=%d, FLink=%ld --> Invalid Flink for CHGSPD, not converting.",(p+1),ipActionMap.getEqtLink());
										CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
									}
									else{
										ipact.setFLink(ipActionMap.getEqtLink());  //For CHGSPD, affected section is Eqt link
										ipact.setTLink(CSimPty::NA_LINKID);  //not required
										simip->addIPAction(ipact); //Add to CSimIP
										msg.Format("\t(5) CmdID=%d, FLink=%ld --> Ok, add action to SimIP.",(p+1),ipact.getFLink());
										CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
									}
								}//end ACT_CHGSPD
								else if(actType.Compare(CSimPty::IP_ACT_FORCETURN)==0){
									if(ipActionMap.getFLink()==CSimPty::NA_LINKID || ipActionMap.getTLink()==CSimPty::NA_LINKID){
										msg.Format("\t(5) CmdID=%d, FLink=%ld, TLink=%ld --> Invalid Flink for FORCETURN, not converting.",(p+1),ipActionMap.getFLink(),ipActionMap.getTLink());
										CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
									}
									else{
										ipact.setFLink(ipActionMap.getFLink());  //The 1st element is the FromLink
										ipact.setTLink(ipActionMap.getTLink());  //The 2nd element is the To Link
										simip->addIPAction(ipact); //Add to CSimIP
										msg.Format("\t(5) CmdID=%d, FLink=%ld, Tlink=%ld --> Ok, add action to SimIP.",(p+1),ipact.getFLink(),ipact.getTLink());
										CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
									}
								}//end ACT_FORCETURN
								else if(actType.Compare(CSimPty::IP_ACT_LANECLOSE)==0){
									if(ipActionMap.getEqtLink()==CSimPty::NA_LINKID){
										msg.Format("\t(5) CmdID=%d, FLink=%ld --> Invalid Flink for LANECLOSE, not converting.",(p+1),ipActionMap.getEqtLink());
										CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
									}
									else{//Flink ok, then check FLane and TLane
										ipact.setFLink(ipActionMap.getEqtLink());  //The 3rd element is the Eqt link
										ipact.setTLink(CSimPty::NA_LINKID);  //not required
										//Get the Lane to close through Eqt ID (Must be LUS)
										if(cmdEqtType.Compare(CSimPty::IP_CTR_LUS)==0){
											int flane=atoi(cmdEqtID.Right(1));
											ipact.setFLane(flane);  //OUTSTANDING - close from 1 lane to the same lane now
											ipact.setTLane(flane);
											simip->addIPAction(ipact); //Add to CSimIP
											msg.Format("\t(5) CmdID=%d, FLink=%ld, Flane=%d, Tlane=%d --> Ok, add action to SimIP.",
												(p+1),ipact.getFLink(),ipact.getFLane(),ipact.getTLane());
											CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
										}
										else{
											msg.Format("\t(5) CmdID=%d, Eqt=%s,  Type=%s --> Cannot derive Flane & Tlane for LANECLOSE bcos EqtType is not LUS with lane info.",(p+1),cmdEqtID,cmdEqtType);
											CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
										}
									}//checked Flink ok
								}//end ACT_LANECLOSE

							}//end 5
						}//end looping thru all actions for this cmd
					}//4a got actions converted for this cmd
					else{//No Match a) Unknownmsg struct b) Revert Cmds
						msg.Format("\t(4) No converted action for Cmd=%d. Not simulating bcos unknown msg struc or revert cmd",(p+1));
						CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
					}

				}//only for accepted cmds
				else{
					msg.Format("## (2)  CmdID=%d, Eqt=%s,  Type=%s, CmdList=%s, CmdStatus=%s --> Not implemented Cmd, not converting",(p+1),cmdEqtID,cmdEqtType,cmdList,cmdStatus);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","convertIPCmdsToActions",msg);
				}
			}//end [2] running thru all cmds in SimIP
		}
		else{
			msg.Format("IR=%ld -->Not found in buffer, may have been removed due finished.  No location info to do action conversion",irID);
			CLogger::writeLog(CLogger::WARN,"CEngCtrl","convertIPCmdsToActions",msg);
		}//end IR associated actions

		//Print to check
		if(simip->getNumActions()>0){
			simip->printAllActions();
		}
		else{
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertIPCmdsToActions","No converted actions to print, IP received is probably a revert IP");
		}
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","convertIPCmdsToActions","Error");
	}
}//end convertIPCmdsToActions


void CEngineControl::loadGlideSiteFromFile()
{
/*	#ifdef _DEBUG
		CMemoryState oldMemState, newMemState, diffMemState;
		oldMemState.Checkpoint();
	#endif*/		

	FILE *configFile;
	CString msg;
	CString s1,s2;
	char* strInput;
	char* token;
	char seps[]=",";
	_TCHAR *chrComment= _T("#");
	int n1;
	CString strSiteID;
	int angNodeID=CSimPty::NA_NODEID;
	int itptNodeID=CSimPty::NA_NODEID;
	int siteID=CSimPty::NA_NODEID;
	int status=0;
	CString region=""; //This will be filled in later
	int ss=0;  //filled in later
	try{
		//1 Open File
		if ((configFile = fopen(CSimPty::FN_SITEID, "r")) == NULL)
		{
			msg.Format("File not found: %s",CSimPty::FN_SITEID);
			CLogger::writeLog(CLogger::ERR,"CEngCtrl", "loadGlideSiteFromFile",msg);
		}
		//IMPORTANT - in case reload pty
		map_GlideSite.RemoveAll();
		if(CSimPty::getIsCollectSPData()==false){
			map_HistGlideSite.RemoveAll();
		}

		//2 String Tokenize
		while (!feof(configFile)) //Not end of file yet
		{
			s1.Empty();
			s2.Empty();
			fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
			s2=""+s1; //Must make a copy cos Find clears the contents
			n1=s2.Find(chrComment);

			if(n1<0) { //Not a commented line
				int ctr=0;
				strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
				token = strtok(strInput, seps);
				while( token != NULL ) 	// While there are tokens in "string"
				{
					//if(ctr==0) //not reqd
					if(ctr==1) {
						angNodeID=atoi(token); 
					}
					else if(ctr==2) {
						itptNodeID=atoi(token); 
					}
					else if(ctr==3) { //SiteID
						strSiteID=token; 
						siteID=atoi(strSiteID); 
					}
					else if(ctr==4) { //Whether this site is simulated
						status=atoi(token); 
						if(status==CSimPty::SITE_SIMULATED){
							//Some values like region and ss, offset will be filled in later
							CGlideSite siteObj(siteID,itptNodeID,angNodeID,region,ss,CSimPty::NA_OFFSET,CSimPty::NA_OFFSET);
							map_GlideSite.SetAt(strSiteID,siteObj);
							msg.Format("  Key=%s, AngNode=%d, ItptNode=%d, Site=%d",strSiteID,angNodeID,itptNodeID,siteID);
							CLogger::writeLog(CLogger::INFO,"CEngCtrl","loadGlideSiteFromFile",msg);

							//For doing study. Must always set up this buffer first
							//But if in the process of collecting data, DO NOT allow to flush away this buffer.
							if(CSimPty::getIsCollectSPData()==false){
								CGlideSite histsiteObj(siteID,itptNodeID,angNodeID,region,ss,CSimPty::NA_OFFSET,CSimPty::NA_OFFSET);
								map_HistGlideSite.SetAt(strSiteID,histsiteObj);
							}
						}
					}
					token = strtok(NULL, seps); //next token
					ctr++;
				}//while still have tokens
				free(strInput);
			}//not commented line

			//Reset
			angNodeID=CSimPty::NA_NODEID;
			itptNodeID=CSimPty::NA_NODEID;
			siteID=CSimPty::NA_NODEID;
			status=0;
		}//not end of file

		//4 Close File
		fflush(configFile);
		if (fclose(configFile) != 0)
		{
			CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadGlideSiteFromFile","Cannot close File");
		}
		msg.Format(" Num of Simulated Sites From File=%d",map_GlideSite.GetCount());
		CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadGlideSiteFromFile",msg);
		if(CSimPty::getIsCollectSPData()==false){
			msg.Format(" Num of Simulated Sites For doing Hist Study=%d",map_HistGlideSite.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadGlideSiteFromFile",msg);
		}
	}
	catch(exception &e)	{
		msg.Format("Error: %s ",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadOffsetFromFile",msg);
	}
	catch(...)	{
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadOffsetFromFile","Error");
	}
	int num=_flushall();
//	msg.Format("Aft Close File: Numflushed=%d",num);
//	CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadGlideSiteFromFile",msg);
/*	#ifdef _DEBUG
		newMemState.Checkpoint();
		if( diffMemState.Difference( oldMemState, newMemState ) )
		{
			TRACE( "      Memory leaked loadGlideSiteFromFile!\n" );
			diffMemState.DumpAllObjectsSince();
		}
		else{
			TRACE( "      No Memory leaked loadGlideSiteFromFile!\n" );
		}
	#endif*/
}//end loadGlideSiteFromFile


void CEngineControl::loadOffsetFromFile()
{
	FILE *configFile;
	CString msg;
	CString s1,s2;
	char *strInput;
	char* token;
	char seps[]=",";
	_TCHAR *chrComment= _T("#");
	int n1;
	CString region="";
	int ss=0;
	CString filename="";
	int siteID=CSimPty::NA_NODEID;
	CString strSiteID;
	int lookupres=0;
	CGlideSite siteObj;
	int offset=CSimPty::NA_OFFSET;
	int ctrOffset=0;
	int lookupres2=0;
	CGlideSite histsiteObj;

	try{
		for(int c=0;c<3;c++){ //Run thru 3 day categories
			for(int p=0;p<4;p++){ //run thru 4 time periods
				//1 Open File
				//IMPORTANT - naming convention of file must be fixed
				if(c==0) {
					if(p==0) filename.Format("%sLP_Weekday_AMOffset.csv",CSimPty::FN_OFFSET);
					else if(p==1) filename.Format("%sLP_Weekday_InterOffset.csv",CSimPty::FN_OFFSET);
					else if(p==2) filename.Format("%sLP_Weekday_PMOffset.csv",CSimPty::FN_OFFSET);
					else if(p==3) filename.Format("%sLP_Weekday_NightOffset.csv",CSimPty::FN_OFFSET);
				}
				else if(c==1){
					if(p==0) filename.Format("%sLP_Saturday_AMOffset.csv",CSimPty::FN_OFFSET);
					else if(p==1) filename.Format("%sLP_Saturday_InterOffset.csv",CSimPty::FN_OFFSET);
					else if(p==2) filename.Format("%sLP_Saturday_PMOffset.csv",CSimPty::FN_OFFSET);
					else if(p==3) filename.Format("%sLP_Saturday_NightOffset.csv",CSimPty::FN_OFFSET);
				}
				else if(c==2) {
					if(p==0) filename.Format("%sLP_Sunday_AMOffset.csv",CSimPty::FN_OFFSET);
					else if(p==1) filename.Format("%sLP_Sunday_InterOffset.csv",CSimPty::FN_OFFSET);
					else if(p==2) filename.Format("%sLP_Sunday_PMOffset.csv",CSimPty::FN_OFFSET);
					else if(p==3) filename.Format("%sLP_Sunday_NightOffset.csv",CSimPty::FN_OFFSET);
				}
				
				if ((configFile = fopen(filename, "r")) == NULL)
				{
					msg.Format("File not found: %s",filename);
					CLogger::writeLog(CLogger::ERR,"CEngCtrl", "loadOffsetFromFile",msg);
				}
				else{
					msg.Format("Opened: %s",filename);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl", "loadOffsetFromFile",msg);
				}

				//2 String Tokenize
				while (!feof(configFile)) //Not end of file yet
				{
					fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
					s2=""+s1; //Must make a copy cos Find clears the contents
					n1=s2.Find(chrComment);

					if(n1<0) { //Not a commented line
						int ctr=0;
						strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
						token = strtok(strInput, seps);
						while( token != NULL ) 	// While there are tokens in "string"
						{
							if(ctr==0) {
								region=token;  //May not be accurate in file, but we don't really need this field for simulation, just save
							}
							if(ctr==1) {
								ss=atoi(token); 
							}
							else if(ctr==2) {
								strSiteID=token; 
								siteID=atoi(strSiteID); 
								lookupres=map_GlideSite.Lookup(strSiteID,siteObj);  //Check whether it is a simulated site
								lookupres2=map_HistGlideSite.Lookup(strSiteID,histsiteObj);  //Check whether it is a simulated site
							}
//							else if(ctr==3) //Rawoffset not required
//							else if(ctr==4) //CL not required
							else if(ctr==5 && lookupres!=0) { //SiteID
								offset=atoi(token); 
								int dayCat=CSimPty::NA_CAT_DAYTIME;

								if(c==0) {
									if(p==0) dayCat=CSimPty::CAT_WKDAY_AM;
									else if(p==1) dayCat=CSimPty::CAT_WKDAY_INTER;
									else if(p==2) dayCat=CSimPty::CAT_WKDAY_PM;
									else if(p==3) dayCat=CSimPty::CAT_WKDAY_NIGHT;
								}
								else if(c==1){
									if(p==0) dayCat=CSimPty::CAT_SAT_AM;
									else if(p==1) dayCat=CSimPty::CAT_SAT_INTER;
									else if(p==2) dayCat=CSimPty::CAT_SAT_PM;
									else if(p==3) dayCat=CSimPty::CAT_SAT_NIGHT;
								}
								else if(c==2) {
									if(p==0) dayCat=CSimPty::CAT_SUN_AM;
									else if(p==1) dayCat=CSimPty::CAT_SUN_INTER;
									else if(p==2) dayCat=CSimPty::CAT_SUN_PM;
									else if(p==3) dayCat=CSimPty::CAT_SUN_NIGHT;
								}
								siteObj.setStaticOffsetValue(dayCat,offset);
								map_GlideSite.SetAt(strSiteID,siteObj);  //set back
								
								if(lookupres2!=0){
									histsiteObj.setStaticOffsetValue(dayCat,offset);
									map_HistGlideSite.SetAt(strSiteID,histsiteObj);  //set back
								}

								++ctrOffset;
								msg.Format("  Key=%s, Offset=%d",strSiteID,offset);
								CLogger::writeLog(CLogger::INFO,"CEngCtrl","loadOffsetFromFile",msg);
							}
							token = strtok(NULL, seps); //next token
							ctr++;
						}//while still have tokens
						free(strInput);
					}//not commented line
					//Reset
					strSiteID="";
					siteID=CSimPty::NA_NODEID;
					offset=CSimPty::NA_OFFSET;
					lookupres=0;
				}//not end of file

				//4 Close File
				fflush(configFile);
				if (fclose(configFile) != 0)
				{
					CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadOffsetFromFile","Cannot close File");
				}
			}//loop thru period
		}//loop thru category
		if(ctrOffset!=(map_GlideSite.GetCount()*12)){  //3 cat, 4 time periods
			msg.Format(" Expected Num of OffsetValues(3 DayCats, 4 TimePeriods)=%d",
				map_GlideSite.GetCount()*12);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadOffsetFromFile",msg);
			msg.Format("  Num Of OffsetValues From File=%d.  Assume default offset for some sites.",
				ctrOffset);
			CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadOffsetFromFile",msg);
		}
		else{
			msg.Format(" Num of Offset Values From File=%d",ctrOffset);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadOffsetFromFile",msg);
		}
	}
	catch(exception &e)	{
		msg.Format("Error: %s ",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadOffsetFromFile",msg);
	}
	catch(...)	{
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadOffsetFromFile","Error");
	}
	int num=_flushall();
//	msg.Format("Num flushed=%d",num);
//	CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadOffsetFromFile",msg);
}//end loadOffsetFromFile

//IMPORTANT - for Dev env where not possible to get live signal timing from Glide Interface
void CEngineControl::loadSitePlanStatusFromFile()
{
	FILE *configFile;
	CString msg;
	CString s1,s2;
	char *strInput;
	char* token;
	char seps[]=",";
	_TCHAR *chrComment= _T("#");
	int n1;
	CString filename="";
	int siteID=CSimPty::NA_NODEID;
	CString strSiteID;
	int lookupres=0;
	CGlideSite siteObj;
	int ctrSite=0;

	CString keySiteID;
	int spNo=CSimPty::NA_SPNO;
	int ptA=CSimPty::NA_PHASETIME;
	int ptB=CSimPty::NA_PHASETIME;
	int ptC=CSimPty::NA_PHASETIME;
	int ptD=CSimPty::NA_PHASETIME;
	int ptE=CSimPty::NA_PHASETIME;
	int ptF=CSimPty::NA_PHASETIME;
	int ptG=CSimPty::NA_PHASETIME;
	int cycleLength=0;
	int dayCat=CSimPty::NA_CAT_DAYTIME;

	try{
		for(int c=0;c<3;c++){ //Run thru 3 day types
			//1 Open File
			//IMPORTANT - naming convention of file must be fixed
			if(c==0) {
				 filename.Format("%sSP_Weekday.csv",CSimPty::FN_OFFSET);
			}
			else if(c==1){
				filename.Format("%sSP_Saturday.csv",CSimPty::FN_OFFSET);
			}
			else if(c==2) {
				filename.Format("%sSP_Sunday.csv",CSimPty::FN_OFFSET);
			}
			
			if ((configFile = fopen(filename, "r")) == NULL)
			{
				msg.Format("File not found: %s",filename);
				CLogger::writeLog(CLogger::ERR,"CEngCtrl", "loadSitePlanStatusFromFile",msg);
			}
			else{
				msg.Format("Opened: %s",filename);
				CLogger::writeLog(CLogger::DBG,"CEngCtrl", "loadSitePlanStatusFromFile",msg);
			}

			//2 String Tokenize
			while (!feof(configFile)) //Not end of file yet
			{
				fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
				s2=""+s1; //Must make a copy cos Find clears the contents
				n1=s2.Find(chrComment);

				if(n1<0) { //Not a commented line
					int ctr=0;
					strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
					token = strtok(strInput, seps);
					while( token != NULL ) 	// While there are tokens in "string"
					{
						if(ctr==0) { //Node ID, no need
						}
						if(ctr==1) {
							strSiteID=token; 
							siteID=atoi(strSiteID); 
							lookupres=map_GlideSite.Lookup(strSiteID,siteObj);  //Check whether it is a simulated site
//							msg.Format("Found: SiteID=%s, lookupres=%d",strSiteID,lookupres);
//							CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadSitePlanStatusFromFile",msg);
						}
						else if(ctr==2 && lookupres!=0) { //AM
							spNo=atoi(token); 
							token = strtok(NULL, seps); //Immediately get the next value which is CL
							cycleLength=atoi(token);
							msg.Format("AM:\tSiteID=%s, spNo=%d, cycleLength=%d",strSiteID,spNo,cycleLength);
							CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSitePlanStatusFromFile",msg);
							//get the split plan values
							loadSiteSplitPlanFromDB(&siteObj,spNo);
							//Need to process
							processSignalPhaseTiming(&siteObj,cycleLength);
							//Special set the timing for varous time periods
							if(c==0) dayCat=CSimPty::CAT_WKDAY_AM;
							else if(c==1) dayCat=CSimPty::CAT_SAT_AM;
							else if(c==2) dayCat=CSimPty::CAT_SUN_AM;
							siteObj.setStaticPhaseTiming(dayCat,siteObj.getPhaseA(),siteObj.getPhaseB(),siteObj.getPhaseC(),siteObj.getPhaseD(),siteObj.getPhaseE(),siteObj.getPhaseF(),siteObj.getPhaseG());
						}
						else if(ctr==3 && lookupres!=0) { //Inter
							spNo=atoi(token); 
							token = strtok(NULL, seps); //Immediately get the next value which is CL
							cycleLength=atoi(token);
							msg.Format("Inter:\tSiteID=%s, spNo=%d, cycleLength=%d",strSiteID,spNo,cycleLength);
							CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSitePlanStatusFromFile",msg);
							//get the split plan values
							loadSiteSplitPlanFromDB(&siteObj,spNo);
							//Need to process
							processSignalPhaseTiming(&siteObj,cycleLength);
							//Special set the timing for varous time periods
							if(c==0) dayCat=CSimPty::CAT_WKDAY_INTER;
							else if(c==1) dayCat=CSimPty::CAT_SAT_INTER;
							else if(c==2) dayCat=CSimPty::CAT_SUN_INTER;
							siteObj.setStaticPhaseTiming(dayCat,siteObj.getPhaseA(),siteObj.getPhaseB(),siteObj.getPhaseC(),siteObj.getPhaseD(),siteObj.getPhaseE(),siteObj.getPhaseF(),siteObj.getPhaseG());
						}	
						else if(ctr==4 && lookupres!=0) { //PM
							spNo=atoi(token); 
							token = strtok(NULL, seps); //Immediately get the next value which is CL
							cycleLength=atoi(token);
							msg.Format("PM:\tSiteID=%s, spNo=%d, cycleLength=%d",strSiteID,spNo,cycleLength);
							CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSitePlanStatusFromFile",msg);
							//get the split plan values
							loadSiteSplitPlanFromDB(&siteObj,spNo);
							//Need to process
							processSignalPhaseTiming(&siteObj,cycleLength);
							//Special set the timing for varous time periods
							if(c==0) dayCat=CSimPty::CAT_WKDAY_PM;
							else if(c==1) dayCat=CSimPty::CAT_SAT_PM;
							else if(c==2) dayCat=CSimPty::CAT_SUN_PM;
							siteObj.setStaticPhaseTiming(dayCat,siteObj.getPhaseA(),siteObj.getPhaseB(),siteObj.getPhaseC(),siteObj.getPhaseD(),siteObj.getPhaseE(),siteObj.getPhaseF(),siteObj.getPhaseG());
						}
						else if(ctr==5 && lookupres!=0) { //Night
							spNo=atoi(token); 
							token = strtok(NULL, seps); //Immediately get the next value which is CL
							cycleLength=atoi(token);
							msg.Format("Night:\tSiteID=%s, spNo=%d, cycleLength=%d",strSiteID,spNo,cycleLength);
							CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSitePlanStatusFromFile",msg);
							//get the split plan values
							loadSiteSplitPlanFromDB(&siteObj,spNo);
							//Need to process
							processSignalPhaseTiming(&siteObj,cycleLength);
							//Special set the timing for varous time periods
							if(c==0) dayCat=CSimPty::CAT_WKDAY_NIGHT;
							else if(c==1) dayCat=CSimPty::CAT_SAT_NIGHT;
							else if(c==2) dayCat=CSimPty::CAT_SUN_NIGHT;
							siteObj.setStaticPhaseTiming(dayCat,siteObj.getPhaseA(),siteObj.getPhaseB(),siteObj.getPhaseC(),siteObj.getPhaseD(),siteObj.getPhaseE(),siteObj.getPhaseF(),siteObj.getPhaseG());

							//Finally then print
							if(c==0) siteObj.printStaticSignalTimingWkday();
							if(c==1) siteObj.printStaticSignalTimingSat();
							if(c==2) siteObj.printStaticSignalTimingSun();
							map_GlideSite.SetAt(strSiteID,siteObj);  //set back
							++ctrSite;
						}
						token = strtok(NULL, seps); //next token
						++ctr;
						spNo=0; //reset
						cycleLength=0;
					}//while still have tokens
					free(strInput);
				}//not commented line.  end of row
				//Reset
				strSiteID="";
				siteID=CSimPty::NA_NODEID;
				lookupres=0;
			}//not end of file

			//4 Close File
			if (fclose(configFile) != 0)
			{
				CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSitePlanStatusFromFile","Cannot close File");
			}
		}//loop thru category
		if(ctrSite!=(map_GlideSite.GetCount()*3)){  //3 cat, 4 time periods
			msg.Format(" Num of SimSites From File=%d not equal to Num of Signals With Timing=%d.  Assume default timing for some sites",
				map_GlideSite.GetCount(),ctrSite);
			CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSitePlanStatusFromFile",msg);
		}
		else{
			msg.Format(" Num of Signals with Timing From File=%d\n",ctrSite);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadSitePlanStatusFromFile",msg);
		}
	}
	catch(exception &e)	{
		msg.Format("Error: %s ",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSitePlanStatusFromFile",msg);
	}
	catch(...)	{
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSitePlanStatusFromFile","Error");
	}
}//end loadSitePlanStatusFromFile


//IMPORTANT - For OPE env where we can get live signal time from GLIDE interface
void CEngineControl::loadSitePlanStatusFromDB(int dayCatHr)
{
	CString msg; //For printing
	CString sqlQuery;

	CString keySiteID;
	int spNo=CSimPty::NA_SPNO;
	int ptA=CSimPty::NA_PHASETIME;
	int ptB=CSimPty::NA_PHASETIME;
	int ptC=CSimPty::NA_PHASETIME;
	int ptD=CSimPty::NA_PHASETIME;
	int ptE=CSimPty::NA_PHASETIME;
	int ptF=CSimPty::NA_PHASETIME;
	int ptG=CSimPty::NA_PHASETIME;
	int cycleLength=0;
	int lpNo=CSimPty::NA_SPNO;
	int opNo=CSimPty::NA_SPNO;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 

			//[1] Loop thru map_MostFrequentLP
			POSITION pos=map_GlideSite.GetStartPosition();
			while(pos!=NULL){
				CGlideSite siteObj;
				int sumAllPhase=0;
				map_GlideSite.GetNextAssoc(pos,keySiteID,siteObj);			

				//[2] Format SQL
				sqlQuery.Format("SELECT * FROM %s WHERE SITE_ID=%s",CDBConnect::TB_SITE_PLAN_STATUS,keySiteID);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSitePlanStatusFromDB",sqlQuery);
				m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
				m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

				_bstr_t recordvalue;  //To get values of record		
				//IMPORTANT - SATR0 Debugging 20050804.  must reset timing to NA value even if no record in DB
				if(m_pRecordset->adoEOF){ //No record in DB
						//Set to object
						spNo=CSimPty::NA_SPNO;
						cycleLength=0;
						siteObj.setPhaseA(CSimPty::NA_PHASETIME);
						siteObj.setPhaseB(CSimPty::NA_PHASETIME);
						siteObj.setPhaseC(CSimPty::NA_PHASETIME);
						siteObj.setPhaseD(CSimPty::NA_PHASETIME);
						siteObj.setPhaseE(CSimPty::NA_PHASETIME);
						siteObj.setPhaseF(CSimPty::NA_PHASETIME);
						siteObj.setPhaseG(CSimPty::NA_PHASETIME);

						map_GlideSite.SetAt(keySiteID,siteObj);
						
						msg.Format("  NoRecordInDB:  siteID=%d, CL=%d, SP=%d, PTA=%d, PTB=%d,PTC=%d,PTD=%d, PTE=%d, PTF=%d,PTG=%d",
							siteObj.getSiteID(), cycleLength,spNo, siteObj.getPhaseA(), siteObj.getPhaseB(), siteObj.getPhaseC(), siteObj.getPhaseD(),
							siteObj.getPhaseE(),siteObj.getPhaseF(),siteObj.getPhaseG());
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSitePlanStatusFromDB",msg);
				}
				else{
					while(!m_pRecordset->adoEOF) {//[4] Run through rows
						try{
							recordvalue = m_pRecordset->Fields->GetItem("SPLIT_PLAN_NO")->Value ;
							spNo=atoi((LPCSTR) recordvalue);
							recordvalue = m_pRecordset->Fields->GetItem("OFFSET_PLAN_NO")->Value ;
							opNo=atoi((LPCSTR) recordvalue);
							recordvalue = m_pRecordset->Fields->GetItem("LINK_PLAN_NO")->Value ;
							lpNo=atoi((LPCSTR) recordvalue);
							recordvalue = m_pRecordset->Fields->GetItem("CYCLE_TIME")->Value ;
							cycleLength=atoi((LPCSTR) recordvalue);

							if(cycleLength>0){//Can only do if CL is positive value. Otherwise use Default timing in AIMSUN
								if(spNo==0){ //2a Running active plan, then must get respective phase values
									recordvalue = m_pRecordset->Fields->GetItem("PT_A")->Value ;
									ptA=atoi((LPCSTR) recordvalue);
									recordvalue = m_pRecordset->Fields->GetItem("PT_B")->Value ;
									ptB=atoi((LPCSTR) recordvalue);
									recordvalue = m_pRecordset->Fields->GetItem("PT_C")->Value ;
									ptC=atoi((LPCSTR) recordvalue);
									recordvalue = m_pRecordset->Fields->GetItem("PT_D")->Value ;
									ptD=atoi((LPCSTR) recordvalue);
									recordvalue = m_pRecordset->Fields->GetItem("PT_E")->Value ;
									ptE=atoi((LPCSTR) recordvalue);
									recordvalue = m_pRecordset->Fields->GetItem("PT_F")->Value ;
									ptF=atoi((LPCSTR) recordvalue);
									recordvalue = m_pRecordset->Fields->GetItem("PT_G")->Value ;
									ptG=atoi((LPCSTR) recordvalue);
									//Additional protection in case all phases -1, do not add to socket msg
									sumAllPhase=ptA+ptB+ptC+ptD+ptE+ptF+ptG;
									if(sumAllPhase==-7){
										loadSiteSplitPlanFromDB(&siteObj,spNo);
									}
									else{
										//Set to object
										siteObj.setPhaseA(ptA);
										siteObj.setPhaseB(ptB);
										siteObj.setPhaseC(ptC);
										siteObj.setPhaseD(ptD);
										siteObj.setPhaseE(ptE);
										siteObj.setPhaseF(ptF);
										siteObj.setPhaseG(ptG);
										msg.Format("  DB:  siteID=%d, CL=%d, SP=%d, PTA=%d, PTB=%d, PTC=%d, PTD=%d, PTE=%d, PTF=%d,PTG=%d",
											siteObj.getSiteID(), cycleLength,spNo, siteObj.getPhaseA(), siteObj.getPhaseB(), siteObj.getPhaseC(), siteObj.getPhaseD(),
											siteObj.getPhaseE(),siteObj.getPhaseF(),siteObj.getPhaseG());
										CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSitePlanStatusFromDB",msg);
									}
								}
								else{//2b If not running active plan, load from SITE_SPLIT_PLAN
									loadSiteSplitPlanFromDB(&siteObj,spNo);
								}

								//[3] Decipher the code in the phase time values
								processSignalPhaseTiming(&siteObj,cycleLength);

								map_GlideSite.SetAt(keySiteID,siteObj);
								msg.Format("  Processed:  siteID=%d, CL=%d, SP=%d, PTA=%d, PTB=%d, PTC=%d, PTD=%d, PTE=%d, PTF=%d, PTG=%d",
									siteObj.getSiteID(), cycleLength, spNo,siteObj.getPhaseA(), siteObj.getPhaseB(), siteObj.getPhaseC(), siteObj.getPhaseD(),
									siteObj.getPhaseE(),siteObj.getPhaseF(),siteObj.getPhaseG());
								CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSitePlanStatusFromDB",msg);

								//IMPORTANT - for doing historical study to get most frequently used SP,LP and CL
								if(dayCatHr!=CSimPty::NA_CAT_DAYTIME 
											&& CSimPty::getIsCollectSPData()==true
											&& CSimPty::getIsGenerateSPFile()==false){ //do not add data while writing to file, will cause confusion
									CGlideSite histSiteObj;
									BOOL lookup=map_HistGlideSite.Lookup(keySiteID,histSiteObj);
									if(lookup!=0){
										msg.Format("  Historical:  siteID=%d, adding CL=%d and SP=%d",histSiteObj.getSiteID(),cycleLength,spNo);
										CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSitePlanStatusFromDB",msg);
										histSiteObj.addCumCycleLength(dayCatHr,cycleLength);
										histSiteObj.addSplitPlanCtr(dayCatHr,spNo);	
										histSiteObj.addLinkPlanCtr(dayCatHr,lpNo);
										histSiteObj.addOffsetPlanCtr(dayCatHr,opNo);
										map_HistGlideSite.SetAt(keySiteID,histSiteObj);
									}
									else{
										msg.Format("  Historical:  siteID=%s not found",keySiteID);
										CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSitePlanStatusFromDB",msg);
									}
								}
							}//CL >0
						}
						catch(exception &e2){ //Empty record in DB
							msg.Format("No data for Site=%s: %s",keySiteID,e2.what());
							CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSitePlanStatusFromDB",msg);
						}
						catch(...){
							msg.Format("No data for Site=%s",keySiteID);
							CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSitePlanStatusFromDB",msg);
						}
						m_pRecordset->MoveNext(); //Move to next row
					}//end[4]  rows
				}//got record in DB
				//Reset
				spNo=CSimPty::NA_SPNO;
				lpNo=CSimPty::NA_SPNO;
				opNo=CSimPty::NA_SPNO;
				ptA=CSimPty::NA_PHASETIME;
				ptB=CSimPty::NA_PHASETIME;
				ptC=CSimPty::NA_PHASETIME;
				ptD=CSimPty::NA_PHASETIME;
				ptE=CSimPty::NA_PHASETIME;
				ptF=CSimPty::NA_PHASETIME;
				ptG=CSimPty::NA_PHASETIME;
				cycleLength=0;

				m_pRecordset->Close();
			}//end [1] end looping thru sites
			msg.Format("  End getting signal timing for sites in map_GlideSite=%d",map_GlideSite.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadSitePlanStatusFromDB",msg);
			if(dayCatHr!=CSimPty::NA_CAT_DAYTIME && CSimPty::getIsCollectSPData()==true
				&& CSimPty::getIsGenerateSPFile()==false){
				msg.Format("  End getting SP and CL for sites in map_HistGlideSite=%d",map_HistGlideSite.GetCount());
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadSitePlanStatusFromDB",msg);
			}
		}//if connection not null

	}
	catch(exception e){
		msg.Format("Error loading SPLIT_PLAN_STATUS, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSitePlanStatusFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
	}
	catch(...){
		msg.Format("Error loading SPLIT_PLAN_STATUS");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSitePlanStatusFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
	}
}//end loadSitePlanStatusFromDB

//Take care of bit value
void CEngineControl::processSignalPhaseTiming(CGlideSite* siteObj,int cycleLength){
	CString msg;
	int ptA=CSimPty::NA_PHASETIME;
	int ptB=CSimPty::NA_PHASETIME;
	int ptC=CSimPty::NA_PHASETIME;
	int ptD=CSimPty::NA_PHASETIME;
	int ptE=CSimPty::NA_PHASETIME;
	int ptF=CSimPty::NA_PHASETIME;
	int ptG=CSimPty::NA_PHASETIME;
	int sumNonStretchPhase=0;
	int stretchPhase=0;
	try{
		//[3] Decipher the code in the phase time values
		ptA=siteObj->getPhaseA();
		ptB=siteObj->getPhaseB();
		ptC=siteObj->getPhaseC();
		ptD=siteObj->getPhaseD();
		ptE=siteObj->getPhaseE();
		ptF=siteObj->getPhaseF();
		ptG=siteObj->getPhaseG();
		//3a Positive and not Skipped Phase(1 means skipped phase), Convert from % of CL to seconds
		if(ptA>0 && ptA!=1) {
			ptA=ptA*cycleLength/100;
			msg.Format("PostiveValue,Convert PTA=%d percent to %d sec based on CL=%d",siteObj->getPhaseA(),ptA,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptB>0 &&  ptB!=1) {
			ptB=ptB*cycleLength/100;
			msg.Format("PostiveValue,Convert PTB=%d percent to %d sec based on CL=%d",siteObj->getPhaseB(),ptB,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptC>0 &&  ptC!=1) {
			ptC=ptC*cycleLength/100;
			msg.Format("PostiveValue,Convert PTC=%d percent to %d sec based on CL=%d",siteObj->getPhaseC(),ptC,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptD>0 &&  ptD!=1) {
			ptD=ptD*cycleLength/100;
			msg.Format("PostiveValue,Convert PTD=%d percent to %d sec based on CL=%d",siteObj->getPhaseD(),ptD,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptE>0 &&  ptE!=1) {
			ptE=ptE*cycleLength/100;
			msg.Format("PostiveValue,Convert PTE=%d percent to %d sec based on CL=%d",siteObj->getPhaseE(),ptE,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptF>0 &&  ptF!=1) {
			ptF=ptF*cycleLength/100;
			msg.Format("PostiveValue,Convert PTF=%d percent to %d sec based on CL=%d",siteObj->getPhaseF(),ptF,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptG>0 &&  ptG!=1) {
			ptG=ptG*cycleLength/100;
			msg.Format("PostiveValue,Convert PTG=%d percent to %d sec based on CL=%d",siteObj->getPhaseG(),ptG,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}

		//3b  Negative and not -1 (-1 means NA phase time, no such phase). Convert from Bit16 to seconds
		//Note Leftmost 1st bit denotes 1=sec,0=%
		unsigned mask=pow(2,15);  //1000 0000 0000 0000 
		unsigned value;
		if(ptA<-1) {
			value=ptA^mask;
			msg.Format("%hd",value);
			ptA=atoi(msg);
			msg.Format("NegativeValue, Convert Bit16 to PTA= %d sec, Decoded=%hd",ptA,value);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptB<-1) {
			value=ptB^mask;
			msg.Format("%hd",value);
			ptB=atoi(msg);
			msg.Format("NegativeValue, Convert Bit16 to PTB= %d sec, Decoded=%hd",ptB,value);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptC<-1) {
			value=ptC^mask;
			msg.Format("%hd",value);
			ptC=atoi(msg);
			msg.Format("NegativeValue, Convert Bit16 to PTC= %d sec, Decoded=%hd",ptC,value);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptD<-1) {
			value=ptD^mask;
			msg.Format("%hd",value);
			ptD=atoi(msg);
			msg.Format("NegativeValue, Convert Bit16 to PTD= %d sec, Decoded=%hd",ptD,value);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptE<-1){
			value=ptE^mask;
			msg.Format("%hd",value);
			ptE=atoi(msg);
			msg.Format("NegativeValue, Convert Bit16 to PTE= %d sec, Decoded=%hd",ptE,value);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptF<-1) {
			value=ptF^mask;
			msg.Format("%hd",value);
			ptF=atoi(msg);
			msg.Format("NegativeValue, Convert Bit16 to PTF= %d sec, Decoded=%hd",ptF,value);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		if(ptG<-1) {
			value=ptG^mask;
			msg.Format("%hd",value);
			ptG=atoi(msg);
			msg.Format("NegativeValue, Convert Bit16 to PTG= %d sec, Decoded=%hd",ptG,value);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}

		//3c Value=0, stretch phase.  At this point shld all be converted to sec except the stretch phase
		//Get the sum of non-stretch phase, remember to exclude no such phase
/*		if(ptA!=-1) sumNonStretchPhase+=ptA;
		if(ptB!=-1) sumNonStretchPhase+=ptB;
		if(ptC!=-1) sumNonStretchPhase+=ptC;
		if(ptD!=-1) sumNonStretchPhase+=ptD;
		if(ptE!=-1) sumNonStretchPhase+=ptE;
		if(ptF!=-1) sumNonStretchPhase+=ptF;
		if(ptG!=-1) sumNonStretchPhase+=ptG;*/
		stretchPhase=cycleLength-sumNonStretchPhase;
		//Debugging SimHo 20051114
		if(ptA>0) sumNonStretchPhase+=ptA;
		if(ptB>0) sumNonStretchPhase+=ptB;
		if(ptC>0) sumNonStretchPhase+=ptC;
		if(ptD>0) sumNonStretchPhase+=ptD;
		if(ptE>0) sumNonStretchPhase+=ptE;
		if(ptF>0) sumNonStretchPhase+=ptF;
		if(ptG>0) sumNonStretchPhase+=ptG;
		if(cycleLength>=sumNonStretchPhase) //Added protection
			stretchPhase=cycleLength-sumNonStretchPhase;  
		else
			stretchPhase=0;  //Not enough for stretch phase

		//Zero values means Stretch Phase.  Can only have 1 stretch phase, so else if
		if(ptA==0) {
			ptA=stretchPhase;
			msg.Format("StretchPhase: PTA=%d, NonStretch=%d, CL=%d",ptA,sumNonStretchPhase,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptB==0) {
			ptB=stretchPhase;
			msg.Format("StretchPhase: PTB=%d, NonStretch=%d, CL=%d",ptB,sumNonStretchPhase,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptC==0) {
			ptC=stretchPhase;
			msg.Format("StretchPhase: PTC=%d, NonStretch=%d, CL=%d",ptC,sumNonStretchPhase,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptD==0) {
			ptD=stretchPhase;
			msg.Format("StretchPhase: PTD=%d, NonStretch=%d, CL=%d",ptD,sumNonStretchPhase,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptE==0) {
			ptE=stretchPhase;
			msg.Format("StretchPhase: PTE=%d, NonStretch=%d, CL=%d",ptE,sumNonStretchPhase,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptF==0) {
			ptF=stretchPhase;
			msg.Format("StretchPhase: PTF=%d, NonStretch=%d, CL=%d",ptF,sumNonStretchPhase,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptG==0) {
			ptG=stretchPhase;
			msg.Format("StretchPhase: PTG=%d, NonStretch=%d, CL=%d",ptG,sumNonStretchPhase,cycleLength);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}

		//2d Value=1 means Skipped Phase.  Set phase time to 0 to set in AIMSUN
		if(ptA==1) {
			ptA=0;
			msg.Format("SkipPhase, Set: PTA=%d",ptA);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptB==1) {
			ptB=0;
			msg.Format("SkipPhase, Set: PTB=%d",ptB);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptC==1) {
			ptC=0;
			msg.Format("SkipPhase, Set: PTC=%d",ptC);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptD==1) {
			ptD=0;
			msg.Format("SkipPhase, Set: PTD=%d",ptD);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptE==1) {
			ptE=0;
			msg.Format("SkipPhase, Set: PTE=%d",ptE);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptF==1) {
			ptF=0;
			msg.Format("SkipPhase, Set: PTF=%d",ptF);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}
		else if(ptG==1) {
			ptG=0;
			msg.Format("SkipPhase, Set: PTG=%d",ptG);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","processSignalPhaseTiming",msg);
		}

		//Set back to object
		siteObj->setPhaseA(ptA);
		siteObj->setPhaseB(ptB);
		siteObj->setPhaseC(ptC);
		siteObj->setPhaseD(ptD);
		siteObj->setPhaseE(ptE);
		siteObj->setPhaseF(ptF);
		siteObj->setPhaseG(ptG);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","processSignalPhaseTiming",e.what());
	}
}//end processSignalPhaseTiming

void CEngineControl::loadSiteSplitPlanFromDB(CGlideSite* siteObj,int spNo)
{
	CString msg; //For printing
	CString sqlQuery;

	CString keySiteID;
	CString phaseID;
	int ptA=CSimPty::NA_PHASETIME;
	int ptB=CSimPty::NA_PHASETIME;
	int ptC=CSimPty::NA_PHASETIME;
	int ptD=CSimPty::NA_PHASETIME;
	int ptE=CSimPty::NA_PHASETIME;
	int ptF=CSimPty::NA_PHASETIME;
	int ptG=CSimPty::NA_PHASETIME;

	try{
		//Query within query, so must use 2 connections
		if(m_pLiveConnection2==NULL){
			m_pLiveConnection2=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection2!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			sqlQuery.Format("SELECT * FROM %s WHERE SITE_ID=%d AND SPLIT_PLAN_NO=%d ORDER BY PHASE_ID",
				CDBConnect::TB_SITE_SPLIT_PLAN,siteObj->getSiteID(),spNo);
			CLogger::writeLog(CLogger::INFO,"CEngCtrl","loadSiteSplitPlanFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection2->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection2,adOpenDynamic,adLockPessimistic,adCmdText);

			_bstr_t recordvalue;  //To get values of record		
			while(!m_pRecordset->adoEOF) //[4] Run through rows.  Each row is 1 phase in this plan
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("PHASE_ID")->Value ;
					phaseID=(LPCSTR) recordvalue;
					recordvalue = m_pRecordset->Fields->GetItem("SPLIT_VAL")->Value ;

					if(strcmp(phaseID,"A")==0){ 
						ptA=atoi((LPCSTR) recordvalue);
					}
					else if(strcmp(phaseID,"B")==0){ 
						ptB=atoi((LPCSTR) recordvalue);
					}
					else if(strcmp(phaseID,"C")==0){ 
						ptC=atoi((LPCSTR) recordvalue);
					}
					else if(strcmp(phaseID,"D")==0){ 
						ptD=atoi((LPCSTR) recordvalue);
					}
					else if(strcmp(phaseID,"E")==0){ 
						ptE=atoi((LPCSTR) recordvalue);
					}
					else if(strcmp(phaseID,"F")==0){ 
						ptF=atoi((LPCSTR) recordvalue);
					}
					else if(strcmp(phaseID,"G")==0){ 
						ptG=atoi((LPCSTR) recordvalue);
					}
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("No data for Site=%d: %s",siteObj->getSiteID(),e2.what());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSiteSplitPlanFromDB",msg);
				}
				catch(...){
					msg.Format("No data for Site=%d",siteObj->getSiteID());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSiteSplitPlanFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows
			m_pRecordset->Close(); //Close
			siteObj->setPhaseA(ptA);
			siteObj->setPhaseB(ptB);
			siteObj->setPhaseC(ptC);
			siteObj->setPhaseD(ptD);
			siteObj->setPhaseE(ptE);
			siteObj->setPhaseF(ptF);
			siteObj->setPhaseG(ptG);
			msg.Format("  DB:  siteID=%d, SP=%d, PTA=%d, PTB=%d, PTC=%d, PTD=%d, PTE=%d, PTF=%d, PTG=%d",
				siteObj->getSiteID(), spNo,siteObj->getPhaseA(), siteObj->getPhaseB(), siteObj->getPhaseC(), siteObj->getPhaseD()
				, siteObj->getPhaseE(), siteObj->getPhaseF(), siteObj->getPhaseG());
			CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSiteSplitPlanFromDB",msg);
			//Reset
			ptA=CSimPty::NA_PHASETIME;
			ptB=CSimPty::NA_PHASETIME;
			ptC=CSimPty::NA_PHASETIME;
			ptD=CSimPty::NA_PHASETIME;
			ptE=CSimPty::NA_PHASETIME;
			ptF=CSimPty::NA_PHASETIME;
			ptG=CSimPty::NA_PHASETIME;
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading SITE_SPLIT_PLAN, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSiteSplitPlanFromDB",msg);
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading SITE_SPLIT_PLAN");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSiteSplitPlanFromDB",msg);
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}
}//loadSiteSplitPlanFromDB

void CEngineControl::loadSimActionMapFromDB()
{
	CString msg; //For printing
	CString sqlQuery;
	CString key1,key2;
	CString eqtID=_T("");
	int irLocType=CSimPty::NA_IR_LOCTYPE;
	int irLocCode=CSimPty::NA_IR_LOCCODE;
	int irDir=CSimPty::NA_IR_DIR;
	CString irLocDetail=_T(" "); //at least blank space
	CString irRd=_T(" ");
	long eqtLinkID=CSimPty::NA_LINKID;
	long fLinkID=CSimPty::NA_LINKID;
	long tLinkID=CSimPty::NA_LINKID;
	int ctrKey1=0;
	int ctrKey2=0;
	int lookupRes=0;
	float kmMark=CSimPty::NA_IR_KM;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			//IMPORTANT - gd to clear first
			map_SimActionMap.RemoveAll();

			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			sqlQuery.Format("SELECT * FROM %s ORDER BY EQUIP_ID,INC_LOCTYPE,INC_LOCCODE,INC_DIR,INC_RD",
				CDBConnect::TB_SIM_ACTION_MAP);
			CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSimActionMapFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
			_bstr_t recordvalue;  //To get values of record
			while(!m_pRecordset->adoEOF) //[4] Run through rows.  Each row is 1 phase in this plan
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("EQUIP_ID")->Value ;
					eqtID=(LPCSTR) recordvalue;
					recordvalue = m_pRecordset->Fields->GetItem("KM_MARK")->Value ;
					kmMark=atof((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("INC_LOCTYPE")->Value ;
					irLocType=atoi((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("INC_LOCCODE")->Value ;
					irLocCode=atoi((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("INC_DIR")->Value ;
					irDir=atoi((LPCSTR) recordvalue);
					try{
						recordvalue = m_pRecordset->Fields->GetItem("INC_RD")->Value ;
						if(recordvalue.length()>0)
							irRd=(LPCSTR) recordvalue;
					}catch(...){
						msg.Format("No Rd for Eqt=%s, Assume blank",eqtID);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadSimActionMapFromDB",msg);
						irRd=_T(" ");
					}
					recordvalue = m_pRecordset->Fields->GetItem("LINK_ID")->Value ;
					eqtLinkID=atol((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("FLINK")->Value ;
					fLinkID=atol((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("TLINK")->Value ;
					tLinkID=atol((LPCSTR) recordvalue);
					
					try{
						recordvalue = m_pRecordset->Fields->GetItem("INC_LOCDETAIL")->Value ; 
						if(recordvalue.length()>0)
							irLocDetail=(LPCSTR) recordvalue;
					}catch(...){
						msg.Format("No LocDetail for Eqt=%s, Assume blank",eqtID);
						CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSimActionMapFromDB",msg);
						irLocDetail=_T(" ");
					}					
					//recordvalue = m_pRecordset->Fields->GetItem("KM_MARK")->Value ;//Not in Use yet

					//IMPORTANT - Depending on IR loc code, will use either IR Rd or IR loc det as search key
					if(irLocCode==CSimPty::IR_LOCCODE_MAIN){
						key1.Format("%s|%d|%d|%d|%s",eqtID,irLocType,irLocCode,irDir,irRd);
					}
					else if(irLocCode==CSimPty::IR_LOCCODE_EXI || irLocCode==CSimPty::IR_LOCCODE_ENT
						|| irLocCode==CSimPty::IR_LOCCODE_JUNC|| irLocCode==CSimPty::IR_LOCCODE_ENT_TO_EAC
						|| irLocCode==CSimPty::IR_LOCCODE_EXI_FROM_EAC|| irLocCode==CSimPty::IR_LOCCODE_FLYOVER
						|| irLocCode==CSimPty::IR_LOCCODE_UNDERPASS){
						key1.Format("%s|%d|%d|%d|%s",eqtID,irLocType,irLocCode,irDir,irLocDetail);
					}

					CIPActionMap ipActionMap;
					//IMPORTANT - CMap can only support unique keys
					lookupRes=map_SimActionMap.Lookup(key1,ipActionMap);
					if(lookupRes!=0){//found.  This is not ok, must check DB
						msg.Format("Key1 not unique=%s, not adding to map. Please check DB",key1);
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSimActionMapFromDB",msg);
					}
					else{
						ipActionMap.setEqtID(eqtID);
						ipActionMap.setKmMark(kmMark);
						ipActionMap.setIncRd(irRd);
						ipActionMap.setIncDir(irDir);
						ipActionMap.setIncLocType(irLocType);
						ipActionMap.setIncLocCode(irLocCode);
						ipActionMap.setIncLocDetail(irLocDetail);
						ipActionMap.setFLink(fLinkID);
						ipActionMap.setTLink(tLinkID);
						ipActionMap.setEqtLink(eqtLinkID);
						ipActionMap.setIsStoredInDB(true);
						++ctrKey1;
						map_SimActionMap.SetAt(key1,ipActionMap); //Original key
						msg.Format("  DB:  key1=%s, Flink=%ld, TLink=%ld, EqtLink=%ld",key1,ipActionMap.getFLink(),ipActionMap.getTLink(),ipActionMap.getEqtLink());
						CLogger::writeLog(CLogger::INFO,"CEngCtrl","loadSimActionMapFromDB",msg);
					}

					//IMPORTANT -  Repeat key without rdname/locdetail.  This key does not specify Rdname
					//In case IR is on adjoining eway or IR is on a faraway Exi or Ent, we won't know rdname

					key2.Format("%s|%d|%d|%d| ",eqtID,irLocType,irLocCode,irDir);
					ipActionMap.setIsStoredInDB(false);  //to differentiate btw the 2 types
					lookupRes=map_SimActionMap.Lookup(key2,ipActionMap);
					if(lookupRes!=0){ //This is ok, cos only a backup key, not unique, don't add
						msg.Format("Key2 not unique=%s, not adding to map",key2);
						CLogger::writeLog(CLogger::INFO,"CEngCtrl","loadSimActionMapFromDB",msg);
					}
					else{
						++ctrKey2;
						map_SimActionMap.SetAt(key2,ipActionMap);
						msg.Format("  DB:  key2=%s, Flink=%ld, TLink=%ld, EqtLink=%ld",key2,ipActionMap.getFLink(),ipActionMap.getTLink(),ipActionMap.getEqtLink());
						CLogger::writeLog(CLogger::INFO,"CEngCtrl","loadSimActionMapFromDB",msg);
					}
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("No data for Eqt=%s: %s",eqtID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSimActionMapFromDB",msg);
				}
				catch(...){
					msg.Format("No data for Eqt=%s",eqtID);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSimActionMapFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
				//Reset
				eqtID=_T("");
				irLocType=CSimPty::NA_IR_LOCTYPE;
				irLocCode=CSimPty::NA_IR_LOCCODE;
				irDir=CSimPty::NA_IR_DIR;
				irLocDetail=_T(" ");
				irRd=_T(" ");
				eqtLinkID=CSimPty::NA_LINKID;
				fLinkID=CSimPty::NA_LINKID;
				tLinkID=CSimPty::NA_LINKID;
			}//end[4]  rows
			m_pRecordset->Close(); //Close
			msg.Format("NumOfKey1=%d, NumOfKey2=%d, Size of map_SimActionMap=%d ",ctrKey1,ctrKey2,map_SimActionMap.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadSimActionMapFromDB",msg);
		}//if connection not null
	}
	catch(_com_error &e2){
		msg.Format("_com_error, %s",e2.Description(),e2.ErrorMessage());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSimActionMapFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(exception e){
		msg.Format("Error loading SIM_ACTION_MAP, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSimActionMapFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading SIM_ACTION_MAP");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSimActionMapFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//loadSimActionMapFromDB

void CEngineControl::loadSimActionValueFromDB()
{
	CString msg; //For printing
	CString sqlQuery;
	CString eqtType=_T("");
	CString cmdList=_T("");
	CString actType=_T("");
	int fLane=CSimPty::NA_IR_LANEID;
	int tLane=CSimPty::NA_IR_LANEID;
	int vehType=CSimPty::VEH_ALL;
	float spdLim=CSimPty::NA_LK_SPD;
	float compLevel=CSimPty::NA_ACT_COMPLEVEL;
	int ori=CSimPty::DEF_ACT_CENTROID;
	int des=CSimPty::DEF_ACT_CENTROID;
	int irType=CSimPty::NA_IR_TYPE;  //IMPORTANT -f or certain actions to be different for diff IR types
	int irVisi=CSimPty::NA_IR_VISI; 
	int rampStatus=CSimPty::KPE_RAMP_OPEN;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			map_SimActionValue.RemoveAll();

			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			sqlQuery.Format("SELECT * FROM %s ORDER BY EQT_TYPE",CDBConnect::TB_SIM_ACTION_VALUE);
			CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSimActionValueFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
			_bstr_t recordvalue;  //To get values of record		
			while(!m_pRecordset->adoEOF) //[4] Run through rows.  Each row is 1 phase in this plan
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("EQT_TYPE")->Value ;
					eqtType=(LPCSTR) recordvalue;
					recordvalue = m_pRecordset->Fields->GetItem("CHG_TYPE")->Value ;
					actType=(LPCSTR) recordvalue;
					recordvalue = m_pRecordset->Fields->GetItem("VEH_CLASS")->Value ;
					vehType=atoi((LPCSTR) recordvalue);

					recordvalue = m_pRecordset->Fields->GetItem("CMD_LIST")->Value ;
					if(eqtType.Compare(CSimPty::HDR_IRTYPE)==0) { //"IRTYPE"
						cmdList=(LPCSTR) recordvalue;  //this will be key
						irType=atoi(cmdList); 
					}
					else if(eqtType.Compare(CSimPty::HDR_IRVIS)==0) { //"IRVIS"
						cmdList=(LPCSTR) recordvalue;  //this will be key
						irVisi=atoi(cmdList); 
					}					
					else
						cmdList=(LPCSTR) recordvalue;

					//This field has 2 meanings depending on CHG_TYPE
					recordvalue = m_pRecordset->Fields->GetItem("FLANE")->Value ; 
					if(actType.Compare(CSimPty::IP_ACT_LANECLOSE)==0)
						fLane=atoi((LPCSTR) recordvalue); //Could be NA_IR_LANEID value as well if change does not require to set the FLANE
					else if(actType.Compare(CSimPty::IP_ACT_FORCETURN)==0)
						ori=atoi((LPCSTR) recordvalue);

					//This field has 2 meanings depending on CHG_TYPE
					recordvalue = m_pRecordset->Fields->GetItem("TLANE")->Value ;
					if(actType.Compare(CSimPty::IP_ACT_LANECLOSE)==0)
						tLane=atoi((LPCSTR) recordvalue);
					else if(actType.Compare(CSimPty::IP_ACT_FORCETURN)==0)
						des=atoi((LPCSTR) recordvalue);

					recordvalue = m_pRecordset->Fields->GetItem("NEW_VALUE")->Value ;
					if(actType.Compare(CSimPty::IP_ACT_CHGSPD)==0) //additional protection just in case DB values not synch
						spdLim=atof((LPCSTR) recordvalue);
					else if(actType.Compare(CSimPty::IP_ACT_GREENRAMP)==0) {
						rampStatus=atoi((LPCSTR) recordvalue);
					}
					else if(actType.Compare(CSimPty::IP_ACT_FLOWRAMP)==0) {//taki
						rampStatus=atoi((LPCSTR) recordvalue); //Maybe need this value to be Flow value instead
					}
					else if(actType.Compare(CSimPty::IP_ACT_FORCETURN)==0){
						irType=atoi((LPCSTR) recordvalue);  //IMPORTANT -for certain actions to be different for diff IR types
					}

					//Compliance Level only applies to 2 action types, LANECLOSE has no Comp level
					recordvalue = m_pRecordset->Fields->GetItem("COMP_LEVEL")->Value ;
					if(actType.Compare(CSimPty::IP_ACT_CHGSPD)==0 ||  
						actType.Compare(CSimPty::IP_ACT_FORCETURN)==0 ||
						actType.Compare(CSimPty::IP_ACT_GREENRAMP)==0 ||
						actType.Compare(CSimPty::IP_ACT_FLOWRAMP)==0 )  //additional protection just in case DB values not synch
						compLevel=atof((LPCSTR) recordvalue);

					//Formulate object
					CIPAction actObj;
					actObj.setActType(actType);
					actObj.setCmdList(cmdList);
					actObj.setVehType(vehType);
					actObj.setFLane(fLane);
					actObj.setTLane(tLane);
					actObj.setOri(ori);
					actObj.setDes(des);
					actObj.setSpdLimRed(spdLim);
					actObj.setRampStatus(rampStatus); 
					actObj.setCompLevel(compLevel);
					actObj.setIRType(irType); 
					actObj.setIRVisibility(irVisi);
					//Set some default first, this will be set later when IP received
					actObj.setFLink(CSimPty::NA_LINKID);
					actObj.setTLink(CSimPty::NA_LINKID);
					actObj.setEqtSiteID(CSimPty::NA_IP_EQTID);

					//add to relevant vtr
					vector <CIPAction> vtr_IPAction;
					int lookupres=map_SimActionValue.Lookup(eqtType,vtr_IPAction);
					vtr_IPAction.push_back(actObj); //Add obj to vtr
					map_SimActionValue.SetAt(eqtType,vtr_IPAction);	 //set bck to CMap

					msg.Format("  DB:  eqtType=%s, actType=%s, vehType=%d, fLane=%d, tLane=%d,ori=%d, des=%d, spdLim=%g, compLevel=%g",
						eqtType,actObj.getActType(),actObj.getVehType(),actObj.getFLane(),actObj.getTLane(),
						actObj.getOri(),actObj.getDes(),actObj.getSpdLimRed(),actObj.getCompLevel());
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSimActionValueFromDB",msg);
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("No data for EqtType=%s,CmdList=%s: %s",eqtType,cmdList,e2.what());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSimActionValueFromDB",msg);
				}
				catch(...){
					msg.Format("No data for EqtType=%s,CmdList=%s",eqtType,cmdList);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSimActionValueFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
				//Reset
				eqtType=_T("");
				cmdList=_T("");
				actType=_T("");
				fLane=CSimPty::NA_IR_LANEID;
				tLane=CSimPty::NA_IR_LANEID;
				vehType=CSimPty::VEH_ALL;
				spdLim=CSimPty::NA_LK_SPD;
				compLevel=CSimPty::NA_ACT_COMPLEVEL;
				ori=CSimPty::DEF_ACT_CENTROID;
				des=CSimPty::DEF_ACT_CENTROID;
				irType=CSimPty::NA_IR_TYPE;
				irVisi=CSimPty::NA_IR_VISI;
				rampStatus=CSimPty::KPE_RAMP_OPEN;
			}//end[4]  rows
			m_pRecordset->Close(); //Close

			//Print for checking
			POSITION pos=map_SimActionValue.GetStartPosition();
			while(pos!=NULL){
				vector <CIPAction> vtr_IPAction;
				CString strKey;
				map_SimActionValue.GetNextAssoc(pos,strKey,vtr_IPAction);
				msg.Format("EqtType=%s, NumOfAction=%d",strKey,vtr_IPAction.size());
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadSimActionValueFromDB",msg);
			}
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading SIM_ACTION_VALUE, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSimActionValueFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading SIM_ACTION_VALUE");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSimActionValueFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}

}//loadSimActionValueFromDB

void CEngineControl::loadSimErpLocFromDB()
{
	CString msg; //For printing
	CString sqlQuery;
	CString zoneID=_T("");
	int eqtID=0;
	long linkID=CSimPty::NA_LINKID;
	int lookupres=0;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			map_SimErpLoc.RemoveAll();

			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			sqlQuery.Format("SELECT ZONE,LINK_ID,EQT_ID FROM %s ORDER BY ZONE",CDBConnect::TB_SIM_ERP_LOC);
			CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSimErpLocFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
			_bstr_t recordvalue;  //To get values of record		
			while(!m_pRecordset->adoEOF) //[4] Run through rows.  Each row is 1 phase in this plan
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("ZONE")->Value ;
					zoneID=(LPCSTR) recordvalue;
					recordvalue = m_pRecordset->Fields->GetItem("LINK_ID")->Value ;
					linkID=atol((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("EQT_ID")->Value ;
					eqtID=atoi((LPCSTR) recordvalue);

					vector<long> vtr_linkID;
					lookupres=map_SimErpLoc.Lookup(zoneID,vtr_linkID);

					if(lookupres!=0){//found
						vtr_linkID.push_back(linkID);
						map_SimErpLoc.SetAt(zoneID,vtr_linkID);
						msg.Format("Zone Found=%s, Adding link=%ld to vtr, Size=%d",zoneID,linkID,vtr_linkID.size());
						CLogger::writeLog(CLogger::INFO,"CEngCtrl","loadSimErpLocFromDB",msg);
					}
					else{
						vtr_linkID.push_back(linkID);
						map_SimErpLoc.SetAt(zoneID,vtr_linkID);
						msg.Format("New Zone=%s, Adding link=%ld to vtr, Size=%d",zoneID,linkID,vtr_linkID.size());
						CLogger::writeLog(CLogger::INFO,"CEngCtrl","loadSimErpLocFromDB",msg);
					}
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("No data for Zone=%s: %s",zoneID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSimErpLocFromDB",msg);
				}
				catch(...){
					msg.Format("No data for Zone=%s",zoneID);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSimErpLocFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
				//Reset
				zoneID=_T("");
				linkID=CSimPty::NA_LINKID;
				eqtID=0;
			}//end[4]  rows
			m_pRecordset->Close(); //Close
			msg.Format("Num of zones in  map_SimErpLoc=%d",	map_SimErpLoc.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadSimErpLocFromDB",msg);
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading SIM_ERP_LOC, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSimErpLocFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading SIM_ERP_LOC");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSimErpLocFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//loadSimErpLocFromDB

void CEngineControl::loadErpRateFromDB()
{
	CString msg; //For printing
	CString sqlQuery,sqlQuery1;
	CString strDate;
	int dayTypeVC,dayTypeDB;
	CString zoneID=_T("");
	CString strtemp="";
	CTime startCTime;
	CTime endCTime;
	int startTimeInSec=0;
	int endTimeInSec=0;
	CString keyStartEndTime="";
	int lookupRes=0;

	int erpVehClass=0;
	float chgCar=0.0;
	float chgLGV=0.0;
	float chgHGV=0.0;
	CTime curTime=CTime::GetCurrentTime();  //Need this for effective date checking and to determine day type

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			//IMPORTANT - remove previous entries
			map_SimErpRates.RemoveAll();
	
			strDate=curTime.Format("%d/%m/%Y"); //To check for public holiday
			if(CSimPty::MAP_PUBHOL.Lookup(strDate,strtemp)!=0){//Public Holiday
				dayTypeDB=CSimPty::ERPDAY_PUBHOL;
			}
			else if(CSimPty::MAP_EVEPUBHOL.Lookup(strDate,strtemp)!=0){//Eve of Public Holiday
				dayTypeDB=CSimPty::ERPDAY_EVEPUBHOL;
			}
			else{//Not a Public Holiday or Eve
				dayTypeVC=curTime.GetDayOfWeek();
				if(dayTypeVC==7) dayTypeDB=CSimPty::ERPDAY_SAT; //Sat
				else if(dayTypeVC==1) dayTypeDB=CSimPty::ERPDAY_SUN; //Sun
				else   dayTypeDB=CSimPty::ERPDAY_WKDAY;//Wkdays
			}

			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset));
			//[3] Get all the possible ERP start times as key to CMap, regardless of zone
			//IMPORTANT use Car as the basis of time keys
			sqlQuery.Format("SELECT DISTINCT(START_TIME),END_TIME,ZONE FROM %s WHERE ",CDBConnect::TB_ERP_RATE);
			sqlQuery1.Format("VCC=%d AND DAY_TYPE_ID=%d ORDER BY START_TIME,END_TIME,ZONE",CSimPty::ERPVEH_CAR,dayTypeDB);
			sqlQuery+=sqlQuery1;
			CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadErpRateFromDB",sqlQuery);

			//Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
			_bstr_t recordvalue;  //To get values of record		
			while(!m_pRecordset->adoEOF) //[4] Run through rows.  Each row is 1 VCC
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("START_TIME")->Value ;
					strtemp=(LPCSTR) recordvalue;
					startCTime=convertCStringToCTime(strtemp);
					recordvalue = m_pRecordset->Fields->GetItem("END_TIME")->Value ;
					strtemp=(LPCSTR) recordvalue;
					endCTime=convertCStringToCTime(strtemp);
					recordvalue = m_pRecordset->Fields->GetItem("ZONE")->Value ;
					zoneID=(LPCSTR) recordvalue;
					//Add to buffer.  Set some default values first
					vector <CErpZone> vtr_ErpZone;
					CErpZone erpZone(zoneID,startCTime,endCTime,CSimPty::NA_LK_UDC,CSimPty::NA_LK_UDC,CSimPty::NA_LK_UDC);
					startTimeInSec=erpZone.getStartTimeInSec();
					endTimeInSec=erpZone.getEndTimeInSec();
					keyStartEndTime.Format("%d|%d",startTimeInSec,endTimeInSec);

					//IMPORTANT - CMap can only support unique keys
					lookupRes=map_SimErpRates.Lookup(keyStartEndTime,vtr_ErpZone);
					if(lookupRes!=0){//key found. 
						vtr_ErpZone.push_back(erpZone);
						map_SimErpRates.SetAt(keyStartEndTime,vtr_ErpZone); 
						msg.Format("Old Key=%s Adding Zone=%s, StartTime=%s, EndTime=%s .vtrSize=%d, mapSize=%d",
							keyStartEndTime,erpZone.getZoneID(),							
							printCtime(erpZone.getStartCTime(),PDATETIME),
							printCtime(erpZone.getEndCTime(),PDATETIME),
							vtr_ErpZone.size(),map_SimErpRates.GetCount());
					}
					else{
						vtr_ErpZone.push_back(erpZone);
						map_SimErpRates.SetAt(keyStartEndTime,vtr_ErpZone);
						msg.Format("New Key=%s Adding Zone=%s, StartTime=%s, EndTime=%s .vtrSize=%d, mapSize=%d",
							keyStartEndTime,erpZone.getZoneID(),							
							printCtime(erpZone.getStartCTime(),PDATETIME),
							printCtime(erpZone.getEndCTime(),PDATETIME),
							vtr_ErpZone.size(),map_SimErpRates.GetCount());
					}
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadErpRateFromDB",msg);
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("  No data for Zone=%s: %s",zoneID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadErpRateFromDB",msg);
				}
				catch(...){
					msg.Format("  No data for Zone=%s",zoneID);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadErpRateFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
				//Reset
				zoneID="";
				startCTime=CSimPty::NA_IR_CTIME;
				endCTime=CSimPty::NA_IR_CTIME;
			}//end[3]  running thru all possible start times
			m_pRecordset->Close(); //Close
			msg.Format("Num of startTimeKeys in map_SimErpRates=%d",map_SimErpRates.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadErpRateFromDB",msg);

			//[4a] Loop through CMap and fill in the charges
			vector <CErpZone> vtr_ErpZone;
			POSITION pos=map_SimErpRates.GetStartPosition();
			while(pos != NULL){ //Use this better cos removing from buffer on the fly
				map_SimErpRates.GetNextAssoc(pos,keyStartEndTime,vtr_ErpZone);
				//[4b]  Each start time can have diff zones
				for(int i=0;i<vtr_ErpZone.size();i++){
					CErpZone erpZone=vtr_ErpZone.at(i);
					
					sqlQuery.Format("SELECT ZONE,VCC,START_TIME,END_TIME,CHRG_AMT FROM %s WHERE ",CDBConnect::TB_ERP_RATE);
					sqlQuery1.Format("VCC IN(%d,%d,%d) AND DAY_TYPE_ID=%d AND ZONE='%s'  AND ",
								CSimPty::ERPVEH_CAR,CSimPty::ERPVEH_LGV,CSimPty::ERPVEH_HGV,dayTypeDB,erpZone.getZoneID());
					sqlQuery+=sqlQuery1;
					sqlQuery1.Format("START_TIME = to_date('%s','YYYY-MM-DD HH24-MI-SS')  AND ",erpZone.getStartCTime().Format("%Y-%m-%d %H-%M-%S"));
					sqlQuery+=sqlQuery1;
					sqlQuery1.Format("END_TIME = to_date('%s','YYYY-MM-DD HH24-MI-SS')  AND ",erpZone.getEndCTime().Format("%Y-%m-%d %H-%M-%S"));
					sqlQuery+=sqlQuery1;
					sqlQuery1.Format("EFF_START_DATE <= to_date('%s','YYYY-MM-DD') ORDER BY VCC",curTime.Format("%Y-%m-%d"));
					sqlQuery+=sqlQuery1;
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadErpRateFromDB",sqlQuery);

					//Execute Query
					m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
					m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
					_bstr_t recordvalue;  //To get values of record		
					while(!m_pRecordset->adoEOF) //[4c] Run through rows.  Each row is 1 VCC
					{
						try{
							recordvalue = m_pRecordset->Fields->GetItem("ZONE")->Value ;
							zoneID=(LPCSTR) recordvalue;
							recordvalue = m_pRecordset->Fields->GetItem("VCC")->Value ;
							erpVehClass=atoi((LPCSTR) recordvalue);

/*							recordvalue = m_pRecordset->Fields->GetItem("START_TIME")->Value ;
							strtemp=(LPCSTR) recordvalue;
							startCTime=convertCStringToCTime(strtemp);
							recordvalue = m_pRecordset->Fields->GetItem("END_TIME")->Value ;
							if(erpVehClass==CSimPty::ERPVEH_CAR){  //IMPORTANT - only follow the Car's time 
								strtemp=(LPCSTR) recordvalue;
								endCTime=convertCStringToCTime(strtemp);
							}*/

							recordvalue = m_pRecordset->Fields->GetItem("CHRG_AMT")->Value ;
							if(erpVehClass==CSimPty::ERPVEH_CAR)
								chgCar=atof((LPCSTR) recordvalue);
							else if(erpVehClass==CSimPty::ERPVEH_LGV)
								chgLGV=atof((LPCSTR) recordvalue);
							else if(erpVehClass==CSimPty::ERPVEH_HGV)
								chgHGV=atof((LPCSTR) recordvalue);
						}
						catch(exception &e2){ //Empty record in DB
							msg.Format("  No data for Zone=%s: %s",zoneID,e2.what());
							CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadErpRateFromDB",msg);
						}
						catch(...){
							msg.Format("  No data for Zone=%s",zoneID);
							CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadErpRateFromDB",msg);
						}
						m_pRecordset->MoveNext(); //Move to next row
						//Reset
						erpVehClass=0;
					}//end 4c running thru all veh type for this zone and starttime
					m_pRecordset->Close(); //Close
					//IMPORTANT - Set charges
					erpZone.setChgCar(chgCar);
					erpZone.setChgLgv(chgLGV);
					erpZone.setChgHgv(chgHGV);
					msg.Format("   DB: Zone=%s, StartTime=%s %d, EndTime=%s %d",
						erpZone.getZoneID(),
						printCtime(erpZone.getStartCTime(),PDATETIME),erpZone.getStartTimeInSec(),
						printCtime(erpZone.getEndCTime(),PDATETIME),erpZone.getEndTimeInSec());
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadErpRateFromDB",msg);
					erpZone.computeAveUserDefCost();
					vtr_ErpZone[i]=erpZone; //set back to vtr
					keyStartEndTime.Format("%d|%d",erpZone.getStartTimeInSec(),erpZone.getEndTimeInSec());
					map_SimErpRates.SetAt(keyStartEndTime,vtr_ErpZone); //Original key

					//reset
					chgCar=CSimPty::NA_LK_UDC;
					chgLGV=CSimPty::NA_LK_UDC;
					chgHGV=CSimPty::NA_LK_UDC;
				}//4b end loop thru zones in this StartTime

			}//4a end loop thru all keys(Starttimes)
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading ERP_RATE, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadErpRateFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading ERP_RATE");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadErpRateFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//loadErpRateFromDB

void CEngineControl::clearBuffers(){
	TRACE("[DBG][CEngCtrl][clearBuffers] Called\n");
	//CLogger::writeLog(CLogger::DBG,"CEngCtrl","clearBuffers","Called");

	//Must first delete the object inside.  Then delete the reference to the object
	POSITION pos = map_SimActionValue.GetStartPosition();
	while( pos != NULL ){
		CString key;
		vector<CIPAction> vtrObj;
		map_SimActionValue.GetNextAssoc( pos,key,vtrObj );
		key.Empty();
		vtrObj.clear();
		map_SimActionValue.RemoveKey(key);
	}
	map_SimActionValue.RemoveAll();
/*taki for checking memory
	#ifdef _DEBUG
		CMemoryState oldMemState, newMemState, diffMemState;
		oldMemState.Checkpoint();
	#endif		
*/
	POSITION pos2 = map_GlideSite.GetStartPosition();
	while( pos2 != NULL ){
		CString key;
		CGlideSite obj;
		map_GlideSite.GetNextAssoc( pos2,key,obj );
		key.Empty();
		map_GlideSite.RemoveKey(key);
	}
	map_GlideSite.RemoveAll();
/*taki disable memory checking
	#ifdef _DEBUG
		newMemState.Checkpoint();
		if( diffMemState.Difference( oldMemState, newMemState ) )
		{
			TRACE( "      Memory leaked clearBuffers!\n" );
			diffMemState.DumpAllObjectsSince();
		}
		else{
			TRACE( "      No Memory leaked clearBuffers!\n" );
		}
	#endif
*/
	pos2 = map_SimActionMap.GetStartPosition();
	while( pos2 != NULL ){
		CString key;
		CIPActionMap obj;
		map_SimActionMap.GetNextAssoc( pos2,key,obj );
		map_SimActionMap.RemoveKey(key);
	}
	map_SimActionMap.RemoveAll();

	pos2 = map_SimErpLoc.GetStartPosition();
	while( pos2 != NULL ){
		CString key;
		vector<long> obj;
		map_SimErpLoc.GetNextAssoc( pos2,key,obj );
		map_SimErpLoc.RemoveKey(key);
	}
	map_SimErpLoc.RemoveAll();

	pos2 = map_SimErpRates.GetStartPosition();
	while( pos2 != NULL ){
		CString key;
		vector<CErpZone> obj;
		map_SimErpRates.GetNextAssoc( pos2,key,obj );
		map_SimErpRates.RemoveKey(key);
	}
	map_SimErpRates.RemoveAll();

	pos2 = sim_IRQueue.GetStartPosition();
	while( pos2 != NULL ){
		long key;
		vector<CSimIR> obj;
		sim_IRQueue.GetNextAssoc( pos2,key,obj );
		sim_IRQueue.RemoveKey(key);
	}
	sim_IRQueue.RemoveAll();

	pos2 = sim_IPQueue.GetStartPosition();
	while( pos2 != NULL ){
		long key;
		vector<CSimIP> obj;
		sim_IPQueue.GetNextAssoc( pos2,key,obj );
		sim_IPQueue.RemoveKey(key);
	}
	sim_IPQueue.RemoveAll();

	pos2 = map_EwayLinkMap.GetStartPosition();
	while( pos2 != NULL ){
		CString key;
		vector<CLinkData> obj;
		map_EwayLinkMap.GetNextAssoc( pos2,key,obj );
		map_EwayLinkMap.RemoveKey(key);
	}
	map_EwayLinkMap.RemoveAll();

	pos2 = map_LinkData.GetStartPosition();
	while( pos2 != NULL ){
		long key;
		CLinkData obj;
		map_LinkData.GetNextAssoc( pos2,key,obj );
		map_LinkData.RemoveKey(key);
	}
	map_LinkData.RemoveAll();
	

	TRACE("[DBG][CEngCtrl][clearBuffers] Ok\n");
}//end	clearBuffers

//SimHo 20051118 Provided more for SDE to clear after each AEI/SIP request
void CEngineControl::clearIRBuffer(){
	POSITION pos2 = sim_IRQueue.GetStartPosition();
	while( pos2 != NULL ){
		long key;
		vector<CSimIR> obj;
		sim_IRQueue.GetNextAssoc( pos2,key,obj );
		sim_IRQueue.RemoveKey(key);
	}
	sim_IRQueue.RemoveAll();
}//clearIRBuffer

//SimHo 20051118 Provided more for SDE to clear after each AEI/SIP request
void CEngineControl::clearIPBuffer(){
	POSITION pos2 = sim_IPQueue.GetStartPosition();
	while( pos2 != NULL ){
		long key;
		vector<CSimIP> obj;
		sim_IPQueue.GetNextAssoc( pos2,key,obj );
		sim_IPQueue.RemoveKey(key);
	}
	sim_IPQueue.RemoveAll();
}//clearIPBuffer

bool CEngineControl::updateIRIPQueueWhenIRFinish(long keyIRID)
{
	CString msg;
	int removeres=0;
	int lookupres=0;
	vector <CSimIP> vtr_IP;
	CTime curCTime=CTime::GetCurrentTime();
	try{
		//IMPORTANT - DO NOT Remove here bcos IR duration may still be within job timeframe
		//For DESIGN 2 , IR will be removed when IR end time already out of job period
/*		removeres=sim_IRQueue.RemoveKey(keyIRID);
		if(removeres==0){ //Error
			msg.Format("(a) IR_ID=%ld previously removed from buffer, sim_IRQueue Size=%d",keyIRID,sim_IRQueue.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","updateIRIPQueueWhenIRFinish",msg);
		}
		else{
			msg.Format("(a) Removed  IR for IR_ID=%ld, sim_IRQueue Size=%d",keyIRID,sim_IRQueue.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","updateIRIPQueueWhenIRFinish",msg);
		}*/

		//IMPORTANT - For IP, will use IR finished time to set end time for the last IP for this IR.
		lookupres=sim_IPQueue.Lookup(keyIRID,vtr_IP); //Get IP
		if(lookupres!=0){
			if(vtr_IP.size()>0){ //Protect agst negative index
				CSimIP lastIP=vtr_IP[vtr_IP.size()-1]; //last element
				lastIP.setEndCTime(curCTime);
				
				vtr_IP[vtr_IP.size()-1]=lastIP;
				sim_IPQueue.SetAt(keyIRID,vtr_IP); //put bck to CMap

				msg.Format(" Last IP=%ld for IR_ID=%ld, Set IPEndTime=%s since IR already finished",
					lastIP.getIPID(),keyIRID,printCtime(lastIP.getEndCTime(),PDATETIME));
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","updateIRIPQueueWhenIRFinish",msg);
			}
		}
		else{
			msg.Format(" No IP found for IR_ID=%ld. No need to set IPEndTime",keyIRID);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","updateIRIPQueueWhenIRFinish",msg);
		}
		//IMPORTANT - after setting IP End time, IP will be removed later after IPEndTime out of job period
		//In any case, revert cmds are not converted, no actions are sent
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","updateIRIPQueueWhenIRFinish",e.what());
		return false;
	}
	return true;  //Immediately return else DEM will wait
}//end updateIRIPQueueWhenIRFinish

int CEngineControl::getNumOfIR(){
	return sim_IRQueue.GetCount();
}

int CEngineControl::getIRLastVeriState(long keyIRID){
	vector <CSimIR> vtr_IR;
	int veriState=CSimPty::IR_VERI_OVER;
	try{
		//Check whether Last IR is over
		int lookupres2=sim_IRQueue.Lookup(keyIRID,vtr_IR); //Get IR

		if(lookupres2!=0){
			CSimIR simirLastStage=vtr_IR[vtr_IR.size()-1]; //last element
			veriState=simirLastStage.getVeriState();
		}
		//else no longer in buffer, should be over and finished
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","getIRLastVeriState","Error encountered");
	}
	return veriState;
}//getIRLastVeriState


int CEngineControl::getNumOfIP(){
	return sim_IPQueue.GetCount();
}

void CEngineControl::loadIRFromDB()
{
	CString msg; //For printing
	CString sqlQuery;
	CString sqlCriteria;
	long irID=CSimPty::NA_IRID;
	int ipStatus=-999; //purposely so that exception is thrown from constructor
	int type=CSimPty::NA_IR_TYPE;
	CTime startDate;
	CString rdName=" ";
	float upPt=CSimPty::NA_IR_KM;
	float dnPt=CSimPty::NA_IR_KM;
	long upLink=CSimPty::NA_LINKID;
	long dnLink=CSimPty::NA_LINKID;
	float distToUpnode=CSimPty::NA_IR_KM;
	int locType=CSimPty::NA_IR_LOCTYPE;
	int locCode=CSimPty::NA_IR_LOCCODE;
	int veriState=-999; //purposely so that exception is thrown from constructor
	CString laneBlk=" ";
	CTime endDate;
	int dir=CSimPty::NA_IR_DIR;
	long causeIR=CSimPty::NA_IRID;
	CString locDetail=" ";
	long upNode=CSimPty::NA_NODEID;
	long dnNode=CSimPty::NA_NODEID;
	int congtStatus=CSimPty::IR_CONGT_NO;
	CTime congtStartDate;
	CTime congtEndDate;
	float qEndPt=CSimPty::NA_IR_KM;
	int visibility=CSimPty::IR_VISI_NORM; //Currently this is not stored in DB, assume normal
	int typeDetail=CSimPty::NA_IR_TYPEDET; //don't need this field
	CTime timeToRemove(CSimPty::NA_IR_CTIME); //Do not need this field
	CString strtemp;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			//IMPORTANT - clear in case of reload pty
			sim_IRQueue.RemoveAll();

			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			sqlQuery.Format("SELECT * FROM %s WHERE",CDBConnect::TB_LIVE_IR);

			sqlCriteria.Format("TYPE IN(");
			POSITION pos=CSimPty.VTR_SIM_IRTYPE.GetHeadPosition();
			while(pos!=NULL){
				int irType=CSimPty.VTR_SIM_IRTYPE.GetNext(pos);
				msg.Format("%d,",irType);
				sqlCriteria+=msg;
			}
			sqlCriteria=sqlCriteria.Left(sqlCriteria.GetLength()-1)+")"; //get rid of comma
			sqlQuery=sqlQuery+" "+sqlCriteria;

			//IMPORTANT - over also must simulate cos could be just over and within sim period
			sqlCriteria.Format("AND VERI_STATE IN(%d,%d,%d)",CSimPty::IR_VERI_CONFIRM,CSimPty::IR_VERI_PROGRESS,CSimPty::IR_VERI_OVER);
			sqlQuery=sqlQuery+" "+sqlCriteria;

			sqlQuery=sqlQuery+" ORDER BY IR_ID";
			CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadIRFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
			_bstr_t recordvalue;  //To get values of record		
			while(!m_pRecordset->adoEOF) //[4] Run through rows.  Each row is 1 phase in this plan
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("IR_ID")->Value ;
					irID=atol((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("IFM_AP_STATUS")->Value ;
					ipStatus=atoi((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("TYPE")->Value ;
					type=atoi((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("START_TIME")->Value ;
					strtemp=(LPCSTR) recordvalue;
					startDate=convertCStringToCTime(strtemp);
					recordvalue = m_pRecordset->Fields->GetItem("ROAD_NAME")->Value ;
					rdName=(LPCSTR) recordvalue;
					recordvalue = m_pRecordset->Fields->GetItem("UP_POINT")->Value ;
					upPt=atof((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("DN_POINT")->Value ;
					dnPt=atof((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("UP_LINK_ID")->Value ;
					upLink=atol((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("DN_LINK_ID")->Value ;
					dnLink=atol((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("DIST_TO_LINK_UPNODE")->Value ;
					distToUpnode=atof((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("LOC_TYPE")->Value ;
					locType=atoi((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("LOC_CODE")->Value ;
					locCode=atoi((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("VERI_STATE")->Value ;
					veriState=atoi((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("LANE_BLOCKAGE")->Value ;
					laneBlk=(LPCSTR) recordvalue;
					recordvalue = m_pRecordset->Fields->GetItem("END_TIME")->Value ;
					strtemp=(LPCSTR) recordvalue;
					endDate=convertCStringToCTime(strtemp);
					recordvalue = m_pRecordset->Fields->GetItem("DIR")->Value ;
					dir=atoi((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("CAUSE")->Value ;
					causeIR=atol((LPCSTR) recordvalue);
					try{
						recordvalue = m_pRecordset->Fields->GetItem("LOC_DETAIL")->Value ;
						locDetail=(LPCSTR) recordvalue;
					}
					catch(...){
//						msg.Format("No LOC_DETAIL for IRID=%ld: %s",irID);
//						CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadIRFromDB",msg);
						locDetail="";
					}
					recordvalue = m_pRecordset->Fields->GetItem("UP_NODE_ID")->Value ;
					upNode=atol((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("DN_NODE_ID")->Value ;
					dnNode=atol((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("CONGT_STATUS")->Value ;
					congtStatus=atoi((LPCSTR) recordvalue);
					recordvalue = m_pRecordset->Fields->GetItem("CONGT_START_TIME")->Value ;
					strtemp=(LPCSTR) recordvalue;
					congtStartDate=convertCStringToCTime(strtemp);
					recordvalue = m_pRecordset->Fields->GetItem("CONGT_END_TIME")->Value ;
					strtemp=(LPCSTR) recordvalue;
					congtEndDate=convertCStringToCTime(strtemp);
					recordvalue = m_pRecordset->Fields->GetItem("Q_END_POINT")->Value ;
					qEndPt=atof((LPCSTR) recordvalue);

					//Formulate object
					CSimIR simir;
					simir.setCause(causeIR);
					simir.setCongtEndCTime(congtEndDate);
					simir.setCongtStartCTime(congtStartDate);
					simir.setCongtStatus(congtStatus);
					simir.setDir(dir);
					simir.setDnNodeID(dnNode);
					simir.setDnPoint(dnPt);
					simir.setEndCTime(endDate);
					simir.setIRID(irID);
					simir.setLaneBlockage(laneBlk);
					simir.setLocCode(locCode);
					simir.setLocDetail(locDetail);
					simir.setLocType(locType);
					simir.setQEndPoint(qEndPt);
					simir.setRoadname(rdName);
					simir.setStartCTime(startDate);
					simir.setCTimeOfRemoval(timeToRemove);
					simir.setType(type);
					simir.setTypeDetail(typeDetail);
					simir.setUpNodeID(upNode);
					simir.setUpPoint(upPt);
					simir.setVeriState(veriState);
					simir.setVisibility(visibility);
					msg.Format("DB: IRID=%ld, Type=%d, Rd=%s, IPStatus=%d",simir.getIRID(),simir.getType(),simir.getRoadname(),ipStatus);
					CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadIRFromDB",msg);					
					//IMPORTANT - must derive the chainage. Cannot direct set
					CEngineControl::deriveIRLinkChainage(dnLink,upLink,distToUpnode,&simir);
				
					//Special - do not want to print all this info
					if(CSimPty::LOG_LEVEL==CLogger::TEST){
						simir.printAttributes();
					}

					//Add to buffer
					if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
						addIRToQueue(CSimPty::REQ_PDT,&simir);
					}
					else{ //CSimPty::ENV_DEV or CSimPty::ENV_OFFLINE
						//should not be called
					}
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("No data for IRID=%ld: %s",irID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadIRFromDB",msg);
				}
				catch(...){
					msg.Format("No data for  IRID=%ld",irID);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadIRFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
				//Reset
				irID=CSimPty::NA_IRID;
				ipStatus=-999; //purposely so that exception is thrown from constructor
				type=CSimPty::NA_IR_TYPE;
				rdName=" ";
				upPt=CSimPty::NA_IR_KM;
				dnPt=CSimPty::NA_IR_KM;
				upLink=CSimPty::NA_LINKID;
				dnLink=CSimPty::NA_LINKID;
				distToUpnode=CSimPty::NA_IR_KM;
				locType=CSimPty::NA_IR_LOCTYPE;
				locCode=CSimPty::NA_IR_LOCCODE;
				veriState=-999; //purposely so that exception is thrown from constructor
				laneBlk=" ";
				dir=CSimPty::NA_IR_DIR;
				causeIR=CSimPty::NA_IRID;
				locDetail=" ";
				upNode=CSimPty::NA_NODEID;
				dnNode=CSimPty::NA_NODEID;
				congtStatus=CSimPty::IR_CONGT_NO;
				qEndPt=CSimPty::NA_IR_KM;
				visibility=CSimPty::IR_VISI_NORM;
		
			}//end[4]  rows
			m_pRecordset->Close(); //Close
			msg.Format("Num of IR =%d",sim_IRQueue.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadIRFromDB",msg);
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading DBO.IR, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadIRFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading DBO.IR");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadIRFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//loadIRFromDB

void CEngineControl::loadIPFromDB()
{
	CString msg; //For printing
	CString sqlQuery,sqlQuery2;
	CString sqlCriteria,sqlCriteria2;
	CString strtemp;
	//CSimIP
	long keyIRID;
	vector<CSimIR> vtr_IR;
	long ipID=CSimPty::NA_IPID;
	CTime ipActDate;
	//IPCmd
	int cmdID=CSimPty::NA_IP_CMDID;
	CString sysID="";
	CString eqtCtrlType="";
	CString eqtSiteID="";
	CString cmdList="";				
	CString cmdStatus="";						
	long ack=CSimPty::NA_IP_ACK;

	try{
		if(m_pHistConnection==NULL){
			m_pHistConnection=CDBConnect::getHistConnect();
		}
		if(m_pHistConnection2==NULL){
			m_pHistConnection2=CDBConnect::getHistConnect();
		}

		if(m_pHistConnection!=NULL && m_pHistConnection2!=NULL){
			//IMPORTANT - clear in case of reload pty
			sim_IPQueue.RemoveAll();

			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			_RecordsetPtr m_pRecordset2; //to receive data
			m_pRecordset2.CreateInstance(__uuidof(Recordset)); 
			
			//[1] Run through IR in buffer
			POSITION pos=sim_IRQueue.GetStartPosition();
			while(pos!=NULL){
				sim_IRQueue.GetNextAssoc(pos,keyIRID,vtr_IR);  //run through to vtr get All IR stages

				CSimIR simir=vtr_IR[0];   //first element. 
				//[2] Format SQL to get IP general fields
				sqlQuery.Format("SELECT IR_ID,IP_ID,ACTIVATED_DATE  FROM %s WHERE",CDBConnect::TB_HIST_ACTIP);
				sqlCriteria.Format("IR_ID=%ld AND ACTIVATED_DATE=",keyIRID);
				sqlQuery=sqlQuery+" "+sqlCriteria;
				//2a Get most recent IP only to simplify design
				sqlCriteria.Format("SELECT MAX(ACTIVATED_DATE)  FROM %s WHERE IR_ID=%ld",CDBConnect::TB_HIST_ACTIP,keyIRID);
				sqlQuery=sqlQuery+"("+sqlCriteria+")";
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadIPFromDB",sqlQuery);

				//Execute Query
				m_pHistConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
				m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pHistConnection,adOpenDynamic,adLockPessimistic,adCmdText);
				_bstr_t recordvalue;  //To get values of record		
				while(!m_pRecordset->adoEOF) //[2b] Run through rows.  Each row is 1 phase in this plan
				{
					try{
						recordvalue = m_pRecordset->Fields->GetItem("IP_ID")->Value ;
						ipID=atol((LPCSTR) recordvalue);
						recordvalue = m_pRecordset->Fields->GetItem("ACTIVATED_DATE")->Value ;
						strtemp=(LPCSTR) recordvalue;
						ipActDate=convertCStringToCTime(strtemp);
						//Formulate object
						CSimIP simip;
						simip.setIRID(keyIRID);
						simip.setIPID(ipID);
						simip.setStartCTime(ipActDate);
						simip.setEndCTime(CSimPty::NA_IR_CTIME);

						msg.Format("DB: IRID=%ld, IPID=%ld, ActDate=%s, EndDate=%s",
							simip.getIRID(),simip.getIPID(), printCtime(simip.getStartCTime(),PDATETIME),printCtime(simip.getEndCTime(),PDATETIME));
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadIPFromDB",msg);
						
						//[3] No exception thrown continue to get nested
						sqlQuery2.Format("SELECT * FROM TABLE(SELECT ACTIVATED_IP  FROM %s WHERE",CDBConnect::TB_HIST_ACTIP);
						sqlCriteria2.Format("IR_ID=%ld AND ACTIVATED_DATE=",keyIRID);
						sqlQuery2=sqlQuery2+" "+sqlCriteria2;
						//3aGet most ^recent IP only to simplify design
						sqlCriteria2.Format("SELECT MAX(ACTIVATED_DATE)  FROM %s WHERE IR_ID=%ld",CDBConnect::TB_HIST_ACTIP,keyIRID);
						sqlQuery2=sqlQuery2+"("+sqlCriteria2+")) ORDER BY CMD_ID";
						CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadIPFromDB",sqlQuery2);

						//Execute Query
						m_pHistConnection2->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
						m_pRecordset2->Open((LPCTSTR) sqlQuery2,(IDispatch*)m_pHistConnection2,adOpenDynamic,adLockPessimistic,adCmdText);
						_bstr_t recordvalue2;  //To get values of record		
						while(!m_pRecordset2->adoEOF) //[4] Run through rows.  Each row is 1 phase in this plan
						{
							try{
								recordvalue2 = m_pRecordset2->Fields->GetItem("CMD_ID")->Value ;
								cmdID=atoi((LPCSTR) recordvalue2);
								recordvalue2 = m_pRecordset2->Fields->GetItem("SYS_ID")->Value ;
								sysID=(LPCSTR) recordvalue2;
								recordvalue2 = m_pRecordset2->Fields->GetItem("EQT_CTRL_TYPE")->Value ;
								eqtCtrlType=(LPCSTR) recordvalue2;
								recordvalue2 = m_pRecordset2->Fields->GetItem("EQT_SITE_ID")->Value ;
								eqtSiteID=(LPCSTR) recordvalue2;
								recordvalue2 = m_pRecordset2->Fields->GetItem("CMD_LIST")->Value ;
								cmdList=(LPCSTR) recordvalue2;							
								recordvalue2 = m_pRecordset2->Fields->GetItem("CMD_STATUS")->Value ;
								cmdStatus=(LPCSTR) recordvalue2;							
								recordvalue2 = m_pRecordset2->Fields->GetItem("ACK")->Value ;
								ack=atoi((LPCSTR) recordvalue2);

								CIPCmd ipcmd;
								ipcmd.setCmdID(cmdID);
								ipcmd.setSysID(sysID);
								ipcmd.setEqtCtrType(eqtCtrlType);
								ipcmd.setEqtSiteID(eqtSiteID);
								ipcmd.setCmdParam(cmdList);
								ipcmd.setCmdStatus(cmdStatus);
								ipcmd.setAck(ack);
								ipcmd.setOpeStatus(CSimPty::NA_IP_OPESTATUS);
								ipcmd.setTaggingStatus(CSimPty::NA_IP_TAGSTATUS);

								simip.addIPCmd(ipcmd);
							}
							catch(exception &e2){ //Empty record in DB
								msg.Format("No cmd data for IRID=%ld, IP=%ld, Cmd=%d: %s",keyIRID,ipID,cmdID,e2.what());
								CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadIPFromDB",msg);
							}
							catch(...){
								msg.Format("No cmd data for  IRID=%ld, IP=%ld, Cmd=%d",keyIRID,ipID,cmdID);
								CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadIPFromDB",msg);
							}
							m_pRecordset2->MoveNext(); //Move to next row
							//Reset
							cmdID=CSimPty::NA_IP_CMDID;
							sysID="";
							eqtCtrlType="";
							eqtSiteID="";
							cmdList="";				
							cmdStatus="";						
							ack=CSimPty::NA_IP_ACK;
						}//end[3]  cmds
						m_pRecordset2->Close(); //Close
						if(CSimPty::LOG_LEVEL==CLogger::TEST){ //To prevent too much printing
							simip.printAllCmds();
						}

						//[4] Add to buffer
						if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
							addIPToQueue(CSimPty::REQ_PDT,&simip);
						}
						else{//CSimPty::ENV_DEV or CSimPty::ENV_OFFLINE
							//should not be called
						}
					}
					catch(exception &e2){ //Empty record in DB
						msg.Format("No data for IRID=%ld, IPID=%ld: %s",keyIRID,ipID,e2.what());
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadIPFromDB",msg);
					}
					catch(...){
						msg.Format("No data for  IRID=%ld, IPID=%ld",keyIRID,ipID);
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadIPFromDB",msg);
					}
					m_pRecordset->MoveNext(); //Move to next row
					//Reset
					ipID=CSimPty::NA_IPID;
				}//end[2]  IP row
				m_pRecordset->Close(); //Close
			}//end all IR

			msg.Format("Num of IP =%d",sim_IPQueue.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadIPFromDB",msg);
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading DBO.HIST_ACTIVATED_IP, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadIPFromDB",msg);
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		if(m_pHistConnection2!=NULL) CDBConnect::endHistConnect(m_pHistConnection2);
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading DBO.HIST_ACTIVATED_IP");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadIPFromDB",msg);
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		if(m_pHistConnection2!=NULL) CDBConnect::endHistConnect(m_pHistConnection2);
		m_pHistConnection2=NULL;
		throw new exception(msg);
	}
}//loadIPFromDB


int CEngineControl::deriveCatAndHourOfDay(CTime startCTime)
{
	CString msg;
	int dayOfWeek=startCTime.GetDayOfWeek();
	int hour=startCTime.GetHour();
	int DAYCAT_HROFDAY=CSimPty::NA_CAT_DAYTIME; //set a default
	CString strdate=startCTime.Format("%d/%m/%Y");

	try{
		char* strInput;
		char* token;
		char seps[]="|";  //IMPORTANT - special token to separate msg
		int indexHour=-1;

		//IMPORTANT - need to identify time period and category so we know which offset to use
		CString strTimePeriod;
		POSITION pos=CSimPty::VTR_TIMEPERIOD.GetHeadPosition();
		for(int t=0;t<CSimPty::VTR_TIMEPERIOD.GetCount();t++){
			strTimePeriod=CSimPty::VTR_TIMEPERIOD.GetNext(pos);
			strInput=_strdup(LPCTSTR(strTimePeriod));
			token=strtok(strInput, seps);
			int startHour=atoi(token); //Separate using "|"
			token = strtok(NULL, seps); //Next token
			int endHour=atoi(token); //Separate using "|"
			if(hour>=startHour && hour<endHour){
				indexHour=t;
				msg.Format("Found index=%d for hour=%d",indexHour, hour);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","deriveCatAndHourOfDay",msg);
				break; //IMPORTANT - only can break if sorted in order
			}
			free(strInput);
		}

		//Public Holidays, treat as Sun
		if(CSimPty::MAP_PUBHOL.Lookup(strdate,msg)!=0){
			if(indexHour==0 || indexHour==1 || indexHour==5) {
				DAYCAT_HROFDAY=CSimPty::CAT_SUN_NIGHT;
				msg.Format("CTime=%s:  PublicHol=%s, indexHour=%d->CAT_SUN_NIGHT ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),strdate,indexHour);
			}
			else if(indexHour==2) {
				DAYCAT_HROFDAY=CSimPty::CAT_SUN_AM;
				msg.Format("CTime=%s:  PublicHol=%s, indexHour=%d->CAT_SUN_AM ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),strdate,indexHour);
			}
			else if(indexHour==3) {
				DAYCAT_HROFDAY=CSimPty::CAT_SUN_INTER;
				msg.Format("CTime=%s:  PublicHol=%s, indexHour=%d->CAT_SUN_INTER ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),strdate,indexHour);
			}
			else if(indexHour==4) {
				DAYCAT_HROFDAY=CSimPty::CAT_SUN_PM;
				msg.Format("CTime=%s:  PublicHol=%s, indexHour=%d->CAT_SUN_PM ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),strdate,indexHour);
			}
		}//PH
		else{//Not public holiday
			if(dayOfWeek==1){ //Sunday
				if(indexHour==0 || indexHour==1 || indexHour==5) {
					DAYCAT_HROFDAY=CSimPty::CAT_SUN_NIGHT;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_NIGHT ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==2) {
					DAYCAT_HROFDAY=CSimPty::CAT_SUN_AM;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_AM ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==3) {
					DAYCAT_HROFDAY=CSimPty::CAT_SUN_INTER;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_INTER ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==4) {
					DAYCAT_HROFDAY=CSimPty::CAT_SUN_PM;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_PM ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
			}
			else if(dayOfWeek==7){ //Saturday
				if(indexHour==0 || indexHour==1 || indexHour==5) {
					DAYCAT_HROFDAY=CSimPty::CAT_SAT_NIGHT;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SAT_NIGHT ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==2) {
					DAYCAT_HROFDAY=CSimPty::CAT_SAT_AM;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SAT_AM ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==3) {
					DAYCAT_HROFDAY=CSimPty::CAT_SAT_INTER;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SAT_INTER ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==4) {
					DAYCAT_HROFDAY=CSimPty::CAT_SAT_PM;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SAT_PM ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
			}
			else{//Wkday
				if(indexHour==0 || indexHour==1 || indexHour==5) {
					DAYCAT_HROFDAY=CSimPty::CAT_WKDAY_NIGHT;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_WKDAY_NIGHT ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==2) {
					DAYCAT_HROFDAY=CSimPty::CAT_WKDAY_AM;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_WKDAY_AM ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==3) {
					DAYCAT_HROFDAY=CSimPty::CAT_WKDAY_INTER;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_WKDAY_INTER ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==4) {
					DAYCAT_HROFDAY=CSimPty::CAT_WKDAY_PM;
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_WKDAY_PM ",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
			}//end wkday

			if(DAYCAT_HROFDAY==CSimPty::NA_CAT_DAYTIME){
					msg.Format("CTime=%s:  dayOfWeek=%d, indexHour=%d->NA_CAT_DAYTIME",startCTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","deriveCatAndHourOfDay",msg);
			}
			else{
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","deriveCatAndHourOfDay",msg);
			}
		}//not PH
	}
	catch(...){
		msg.Format("Unable to categorise Day Cat =%d and Hour of Day=%d",dayOfWeek, hour);
		CLogger::writeLog(CLogger::WARN,"CEngCtrl","deriveCatAndHourOfDay",msg);
		throw exception(msg);
	}
	return DAYCAT_HROFDAY;
}//end deriveCatAndHourOfDay

CTime CEngineControl::convertCStringToCTime(CString strDatetime)
{
	CString msg;
	char *strInput;
	char* token;
	char sepsSpace[]=" ";
	char sepsDate[]="//";
	char sepsTime[]=":";
	int addHour=0;
	CString datePart="";
	CString timePart="";
	CString AmOrPM="";
	int month=0;
	int day=0;
	int year=0;
	int hour=0;
	int minute=0;
	int second=0;
	CTime constructTime;

	try{
		strInput=_strdup(LPCTSTR(strDatetime)); //Converting from CString to char*
		token = strtok(strInput, sepsSpace);
		datePart=token;
		token = strtok(NULL, sepsSpace);
		timePart=token;
		token = strtok(NULL, sepsSpace);
		AmOrPM=token;
		free(strInput);

		//Tokenize Date
		strInput=_strdup(LPCTSTR(datePart)); //Converting from CString to char*
		token = strtok(strInput, sepsDate);
		month=atoi(token);
		token = strtok(NULL, sepsDate);
		day=atoi(token);
		token = strtok(NULL, sepsDate);
		year=atoi(token);
		free(strInput);

		//Tokenize Time
		strInput=_strdup(LPCTSTR(timePart)); //Converting from CString to char*
		token = strtok(strInput, sepsTime);
		hour=atoi(token);
		token = strtok(NULL, sepsTime);
		minute=atoi(token);
		token = strtok(NULL, sepsTime);
		second=atoi(token);
		free(strInput);

		//Check AM/PM
		if(AmOrPM.Find("PM")>=0 && hour!=12) {//12 pm(noon) do not add
			hour=hour+12;
		}
		if(AmOrPM.Find("AM")>=0 && hour==12) {//12 am is midnight
			hour=0;
		}

		//IMPORTANT - debug version will do Assert for CTime construction, unable to catch exception
		if(year<CSimPty::NA_IR_CTIME.GetYear()){
			msg.Format("Invalid Time=%s",strDatetime);
			throw exception(msg);
		}
		else if(year==CSimPty::NA_IR_CTIME.GetYear()){//NA Year
			if(month<CSimPty::NA_IR_CTIME.GetMonth()){
				msg.Format("Invalid Time=%s",strDatetime);
				throw exception(msg);
			}
			else if(month==CSimPty::NA_IR_CTIME.GetMonth()){ //NA month
				if(day<CSimPty::NA_IR_CTIME.GetDay()){
					msg.Format("Invalid Time=%s",strDatetime);
					throw exception(msg);
				}
				else if(day==CSimPty::NA_IR_CTIME.GetDay()){//NA day
					//As long as date and hour earlier that 1/1/1970 08:00:00, smtg is wrong
					if(hour<CSimPty::NA_IR_CTIME.GetHour()){ //NA_IR_CTIME hour =8
						msg.Format("Invalid Time=%s",strDatetime);
						throw exception(msg);
					}
				}				
			}
		}//NA Year
		//else larger than 1970,sure ok
		constructTime=CTime(year,month,day,hour,minute,second);

		msg.Format("String=%s: year=%d, month=%d, day=%d,  hour=%d, minute=%d, sec=%d --> Converted=%s",
			strDatetime,year,month,day,hour,minute,second,printCtime(constructTime,PDATETIME));
		CLogger::writeLog(CLogger::INFO,"CEngCtrl","convertCStringToCTime",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","convertCStringToCTime",e.what());
		throw exception(e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","convertCStringToCTime","Unknown error");
		throw;
	}
	return constructTime;
}//convertCStringToCTime

CString CEngineControl::printCtime(CTime ctime,int printCode)
{
	CString msg;
	if(printCode==PDATETIME){
		msg.Format("%s",ctime.Format("%d/%m/%Y %I:%M:%S %p"));
	}
	else if(printCode==PDATE){
		msg.Format("%s",ctime.Format("%d/%m/%Y"));
	}
	else{//Time only
		msg.Format("%s",ctime.Format("%I:%M:%S %p"));
	}
	return msg;
}//printCtime

void CEngineControl::loadEwayKmLinkMappingFromDB()
{
	CString msg; //For printing
	CString sqlQuery;
	CString key;
	long externalID=CSimPty::NA_LINKID;
	float lklength=CSimPty::NA_LK_LENGTH;
	int numlane=CSimPty::NA_IR_LANEID;
	int dir=CSimPty::NA_IR_DIR;
	CString ewayname=_T("");
	int lookupRes=0;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			//IMPORTANT - gd to clear first
			map_EwayLinkMap.RemoveAll();

			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			for(int d=1;d<=2;d++){
				//IMPORTANT - Must in order of downstream to upstream
				if(d==1){
					sqlQuery.Format("SELECT * FROM %s WHERE DIR=1 ORDER BY EWAY_NAME,KM_MARK DESC",
						CDBConnect::TB_EWAYKMLINKMAP);
				}
				else{
					sqlQuery.Format("SELECT * FROM %s WHERE DIR=2 ORDER BY EWAY_NAME,KM_MARK ASC",
						CDBConnect::TB_EWAYKMLINKMAP);
				}
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadEwayKmLinkMappingFromDB",sqlQuery);

				//[3] Execute Query
				m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
				m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
				_bstr_t recordvalue;  //To get values of record
				while(!m_pRecordset->adoEOF) //[4] Run through rows.  Each row is 1 phase in this plan
				{
					try{
						recordvalue = m_pRecordset->Fields->GetItem("EWAY_NAME")->Value ;
						ewayname=(LPCSTR) recordvalue;
						recordvalue = m_pRecordset->Fields->GetItem("DIR")->Value ;
						dir=atoi((LPCSTR) recordvalue);
						recordvalue = m_pRecordset->Fields->GetItem("LINK_ID")->Value ;
						externalID=atol((LPCSTR) recordvalue);
						recordvalue = m_pRecordset->Fields->GetItem("NO_OF_LANE")->Value ;
						numlane=atoi((LPCSTR) recordvalue);
						//recordvalue = m_pRecordset->Fields->GetItem("KM_MARK")->Value ;//Not in Use yet

						//IMPORTANT - DO Not get the link length from GIS_CARRIAGEWAY as this is different from AIMSUN length also
//						lklength=getLinkLengthFromDB(externalID);
						lklength=CSimPty::NA_LK_LENGTH;

						key.Format("%s|%d",ewayname,dir);						
						vector <CLinkData> vtrLinkData;
						//IMPORTANT - CMap can only support unique keys
						lookupRes=map_EwayLinkMap.Lookup(key,vtrLinkData);

						CLinkData lkdata(CSimPty::NA_LINKID,externalID,lklength,CSimPty::VEH_ALL,
							CSimPty::NA_IR_CTIME,CSimPty::NA_IR_CTIME,CSimPty::NA_LK_SPD,CSimPty::NA_LK_VOL,CSimPty::NA_LK_TTIME);
						lkdata.setNumLane(numlane);

						vtrLinkData.push_back(lkdata);
						map_EwayLinkMap.SetAt(key,vtrLinkData); //Original key
						if(lookupRes!=0){//found.  This is not ok, must check DB
							msg.Format("  DB:  OldKey=%s, Link=%ld, Length=%g, NumLane=%d",key,externalID,lklength,numlane);
							CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadEwayKmLinkMappingFromDB",msg);
						}
						else{
							msg.Format("  DB:  NewKey=%s, Link=%ld, Length=%g, NumLane=%d",key,externalID,lklength,numlane);
							CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadEwayKmLinkMappingFromDB",msg);
						}
					}
					catch(exception &e2){ //Empty record in DB
						msg.Format("No data for Link=%ld: %s",externalID,e2.what());
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadEwayKmLinkMappingFromDB",msg);
					}
					catch(...){
						msg.Format("No data for Link=%ld",externalID);
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadEwayKmLinkMappingFromDB",msg);
					}
					m_pRecordset->MoveNext(); //Move to next row
					//Reset
					ewayname="";
					externalID=CSimPty::NA_LINKID;
					lklength=CSimPty::NA_LK_LENGTH;
					numlane=CSimPty::NA_IR_LANEID;
					dir=CSimPty::NA_IR_DIR;
				}//end[4]  rows
				m_pRecordset->Close(); //Close
			}//end 2 dir
			msg.Format("Size of map_EwayLinkMap=%d ",map_EwayLinkMap.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadEwayKmLinkMappingFromDB",msg);
		}//if connection not null
	}
	catch(_com_error &e2){
		msg.Format("_com_error, %s",e2.Description(),e2.ErrorMessage());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadEwayKmLinkMappingFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(exception e){
		msg.Format("Error loading SIM_ACTION_MAP, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadEwayKmLinkMappingFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading SIM_ACTION_MAP");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadEwayKmLinkMappingFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//loadEwayKmLinkMappingFromDB

float CEngineControl::getLinkLengthFromDB(long externalLinkID)
{
	CString msg; //For printing
	CString sqlQuery;
	float lklength=CSimPty::NA_LK_LENGTH;
	CString layerName;

	try{
		if(m_pLiveConnection2==NULL){
			m_pLiveConnection2=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			//IMPORTANT - Field no longer available
/*			sqlQuery.Format("SELECT LENGTH FROM %s WHERE LINK_ID=%ld",
				CDBConnect::TB_GISCARRIAGEWAY,externalLinkID);
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getLinkLengthFromDB",sqlQuery);
*/

			//2a Get the Layer name
			sqlQuery.Format("SELECT LAYER_ID FROM %s WHERE TABLE_NAME = 'GIS_CARRIAGEWAY' ",CDBConnect::TB_SDELAYERS);
			CLogger::writeLog(CLogger::TEST,"CEngCtrl","getLinkLengthFromDB",sqlQuery);
			//[3] Execute Query
			m_pLiveConnection2->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection2,adOpenDynamic,adLockPessimistic,adCmdText);

			_bstr_t recordvalue;  //To get values of record		
			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("LAYER_ID")->Value ;
					layerName.Format("f%s", (LPCSTR) recordvalue);
//					msg.Format("  layerName=%s",layerName);
//					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getLinkLengthFromDB",msg);
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("Cannot find layer name, not using this Link=%ld: %s",externalLinkID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","getLinkLengthFromDB",msg);
				}
				catch(...){
					msg.Format("Cannot find layer name not using this Link=%ld",externalLinkID);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","getLinkLengthFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows
			m_pRecordset->Close();


			//2b Get link length by joining 2 tables 
			sqlQuery.Format("SELECT ta.LEN,tb.LINK_ID FROM GISDBO.%s ta, %s tb WHERE ta.FID=tb.SHAPE AND tb.LINK_ID=%ld"
				,layerName,CDBConnect::TB_GISCARRIAGEWAY,externalLinkID);
			CLogger::writeLog(CLogger::TEST,"CEngCtrl","getLinkLengthFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection2->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection2,adOpenDynamic,adLockPessimistic,adCmdText);

			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("LEN")->Value ;
					if(recordvalue.length()>0)
						lklength=atof((LPCSTR) recordvalue);
					else{
						lklength=CSimPty::NA_LK_LENGTH;
					}
					msg.Format("  LinkID=%ld, Length=%g",externalLinkID, lklength);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","getLinkLengthFromDB",msg);
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("Cannot find link length, not using this Link=%ld: %s",externalLinkID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","getLinkLengthFromDB",msg);
				}
				catch(...){
					msg.Format("Cannot find link length, not using this Link=%ld",externalLinkID);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","getLinkLengthFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows

			m_pRecordset->Close();
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Cannot find link length for Link=%ld, %s",externalLinkID,e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","getLinkLengthFromDB",msg);
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Cannot find link length for Link=%ld",externalLinkID);
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","getLinkLengthFromDB",msg);
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}
	return lklength;
}//getLinkLengthFromDB

void CEngineControl::insertMatrixCurDataToDB(int timeIndex)
{
	CString msg;
	try{
		CString sqlDelete,sqlInsert,sqlValues;
		long keyLinkID=CSimPty::NA_LINKID;
		int replicationID=0;
		int deriveVol=CSimPty::NA_LK_VOL;
		int ctype=CSimPty::VEH_ALL;

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		//[1] Delete from table
		sqlDelete.Format("DELETE FROM %s WHERE TIMEINDEX=%d AND RID IN(%d,%d,%d)",CDBConnect::TB_SIM_MATRIXCURDATA,timeIndex, CSimPty::OD_RID_CAR,CSimPty::OD_RID_LGV,CSimPty::OD_RID_HGV);
		CLogger::writeLog(CLogger::TEST,"CEngCtrl","insertMatrixCurDataToDB",sqlDelete);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);

		//[2] run thru veh types
		for(int v=0;v<3;v++){
			if(v==0) replicationID=CSimPty::OD_RID_CAR;
			else if(v==1) replicationID=CSimPty::OD_RID_LGV;
			else if(v==2) replicationID=CSimPty::OD_RID_HGV;

			//Insert to SECTSTA by runnin thru all links
			POSITION pos=map_LinkData.GetStartPosition();
			while(pos!=NULL){
				CLinkData linkdata;
				map_LinkData.GetNextAssoc(pos,keyLinkID,linkdata);

				if(linkdata.getVolume()==CSimPty::NA_LK_VOL){
					msg.Format(" RID=%d, TimeIndex=%d, LinkID=%ld, ctype=%d. NoVol, not inserting",
						replicationID,timeIndex,linkdata.getExternalID(),v);
					CLogger::writeLog(CLogger::INFO,"CEngCtrl","insertMatrixCurDataToDB",msg);
				}
				else{//only insert links with valid volume into DB
					if(v==0) {
						deriveVol=(int) (CSimPty::RATIO_CARTAXI*linkdata.getVolume());
						ctype=CSimPty::VEH_CARTAXI;
					}
					else if(v==1) {
						deriveVol=(int) (CSimPty::RATIO_LGV*linkdata.getVolume());
						ctype=CSimPty::VEH_LGV;
					}
					else if(v==2) {
						deriveVol=(int) (CSimPty::RATIO_HGVBUS*linkdata.getVolume());
						ctype=CSimPty::VEH_HGVBUS;
					}
		
					sqlInsert.Format("INSERT INTO %s (RID,TIMEINDEX,EXTERNALID,FLOW1,CTYPE) ",CDBConnect::TB_SIM_MATRIXCURDATA);
					sqlValues.Format("VALUES(%d,%d,%ld,%d,%d)",
							replicationID,
							timeIndex,
							keyLinkID, //itransport LinkID
							deriveVol,
							ctype
					);
					sqlInsert+=sqlValues;
					if(v==0){
						msg.Format(" CAR: RID=%d, TimeIndex=%d, LinkID=%ld, ctype=%d, OriginalVol=%d, DerivedVol=%d",
							replicationID,timeIndex,linkdata.getExternalID(),v,linkdata.getVolume(),deriveVol);
					}
					else if(v==1){
						msg.Format(" LGV: RID=%d, TimeIndex=%d, LinkID=%ld, ctype=%d, OriginalVol=%d, DerivedVol=%d",
							replicationID,timeIndex,linkdata.getExternalID(),v,linkdata.getVolume(),deriveVol);
					}
					else if(v==2){
						msg.Format(" HGV: RID=%d, TimeIndex=%d, LinkID=%ld, ctype=%d, OriginalVol=%d, DerivedVol=%d",
							replicationID,timeIndex,linkdata.getExternalID(),v,linkdata.getVolume(),deriveVol);
					}
					CLogger::writeLog(CLogger::DBG,"CEngCtrl","insertMatrixCurDataToDB",msg);
					m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);

					deriveVol=CSimPty::NA_LK_VOL; //Reset to count for new link
				}//valid vol
			}//end all links
		}//end all veh types
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","insertMatrixCurDataToDB",e.what());
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","insertMatrixCurDataToDB","Unknown error");
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//end insertMatrixCurDataToDB

//Load the links with detectors used for calibration
//These are also links which will be used to get best matched OD
void CEngineControl::loadLinkIDForODMatchFromFile(CString mapFilename)
{
	FILE *configFile;
	CString msg;
	CString s1,s2;
	char *strInput;
	char* token;
	char seps[]=",";
	_TCHAR *chrComment= _T("#");
	int n1;
	long externalID_1=CSimPty::NA_LINKID;
	long externalID_2=CSimPty::NA_LINKID;
	long sectID_1=CSimPty::NA_LINKID;
	long sectID_2=CSimPty::NA_LINKID;

	//1 Open File
	if ((configFile = fopen(mapFilename, "r")) == NULL)	{
		CLogger::writeLog(CLogger::ERR,"CEngCtrl", "loadLinkIDForODMatchFromFile","File not found");
	}
	else{
		//2 String Tokenize
		while (!feof(configFile)){ //Not end of file yet
			fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
			s2=""+s1; //Must make a copy cos Find clears the contents
			n1=s2.Find(chrComment);

			if(n1<0) { //Not a commented line
				int ctr=0;
				strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
				token = strtok(strInput, seps);
				while( token != NULL ) 	// While there are tokens in "string"
				{
//					if(ctr==0) station_id=token;
					if(ctr==1) {//Dir=1
						externalID_1=atol(token);
					}
					if(ctr==2) {//Dir=2
						if(strcmp(token,"0")!=0){ //Dir 2 may or may not exist
							externalID_2=atol(token);
						}
					}
					if(ctr==3) { //AIMSUN section ID, dir=1
						sectID_1=atol(token);
					}
					if(ctr==4) { //AIMSUN section ID, dir=2
						if(strcmp(token,"0")!=0){ //Dir 2 may or may not exist
							sectID_2=atol(token);
						}
					}					
					token = strtok(NULL, seps); //next token
					ctr++;
				}//while still have tokens
				free(strInput);

				if(externalID_1!=CSimPty::NA_LINKID){
					CLinkData lkdata1(sectID_1,externalID_1,CSimPty::NA_LK_LENGTH,CSimPty::VEH_ALL,CSimPty::NA_IR_CTIME,CSimPty::NA_IR_CTIME,CSimPty::NA_LK_SPD,CSimPty::NA_LK_VOL,CSimPty::NA_LK_TTIME);
					map_LinkData.SetAt(externalID_1,lkdata1);
				}
				if(externalID_2!=CSimPty::NA_LINKID){
					CLinkData lkdata2(sectID_2,externalID_2,CSimPty::NA_LK_LENGTH,CSimPty::VEH_ALL,CSimPty::NA_IR_CTIME,CSimPty::NA_IR_CTIME,CSimPty::NA_LK_SPD,CSimPty::NA_LK_VOL,CSimPty::NA_LK_TTIME);
					map_LinkData.SetAt(externalID_2,lkdata2);
				}

				//reset
				externalID_1=CSimPty::NA_LINKID;
				externalID_2=CSimPty::NA_LINKID;
				sectID_1=CSimPty::NA_LINKID;
				sectID_2=CSimPty::NA_LINKID;
			}//not commented line
		}//not end of file

		//4 Close File
		if (fclose(configFile) != 0){
			CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadLinkIDForODMatchFromFile","Cannot close File");
		}
	}
	msg.Format(" Num of LinkID From File=%d",map_LinkData.GetCount());
	CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadLinkIDForODMatchFromFile",msg);
}//end loadLinkIDForODMatchFromFile

void CEngineControl::loadHistLinkDataFromDB(CTime startCTime,CTime endCTime)
{	
	CString msg; //For printing
	CString sqlQuery1, sqlQuery2;
	long externalID = CSimPty::NA_LINKID;
	int ctrValidVol=0;
	int volume = CSimPty::NA_LK_VOL;

	try{
		//[1] Connect to DB
		if(m_pHistConnection==NULL)
			m_pHistConnection=CDBConnect::getHistConnect(); //Any problems would have thrown exception
	
		if(m_pHistConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 

			//[2] Run thru num of links and get all the link ID into sql list			
			POSITION pos=map_LinkData.GetStartPosition();
			int ctr=0;
			while(pos!=NULL){
				CLinkData lkdata;
				map_LinkData.GetNextAssoc(pos, externalID, lkdata);	//key=external link ID
				if(ctr==0)
					sqlQuery2.Format("%ld",externalID);
				else{
					msg.Format(",%ld",externalID);
					sqlQuery2+=msg;
				}

				//IMPORTANT - At the same time, reset the lk data to NA values
				lkdata.setInitialCTime(CSimPty::NA_IR_CTIME);
				lkdata.setEndCTime(CSimPty::NA_IR_CTIME);
				lkdata.setVolume(CSimPty::NA_LK_VOL);  //reset
				map_LinkData.SetAt(externalID, lkdata);
				++ctr;
			}

			//[3] Get Average values e.g. itpt data at freq of 5 min but we want sectdata at 15 min, Must find ave
			sqlQuery1.Format("SELECT LINK_ID,AVG(VOL) FROM %s WHERE ",CDBConnect::TB_HIST_LINKDATA);
			sqlQuery1+="DATE_TIME BETWEEN TO_DATE('" + startCTime.Format("%Y-%m-%d : %H-%M-%S")+"','YYYY-MM-DD HH24-MI-SS') ";
			sqlQuery1+="AND TO_DATE('" + endCTime.Format("%Y-%m-%d : %H-%M-%S")+"','YYYY-MM-DD HH24-MI-SS') ";
			sqlQuery1+="AND LINK_ID IN("+sqlQuery2+")";
			sqlQuery1+="GROUP BY LINK_ID";  
			CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadHistLinkDataFromDB", sqlQuery1);

			//Execute Query						
			m_pHistConnection->Execute((LPCTSTR) sqlQuery1,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery1,(IDispatch*)m_pHistConnection,adOpenDynamic,adLockPessimistic,adCmdText);
			_bstr_t recordValue;  //To get values of record					
						
			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordValue = m_pRecordset->Fields->GetItem("LINK_ID")->Value ;
					externalID=atol((LPCSTR)recordValue);

					try{ //IMPORTANT - Could have empty values in DB, will throw exception
						recordValue = m_pRecordset->Fields->GetItem("AVG(VOL)")->Value ;
						if(recordValue.length()>0) volume = atoi((LPCSTR)recordValue);												
					}
					catch(...){
						volume=CSimPty::NA_LK_VOL;
						msg.Format("  EmptyVol: Link=%ld, Vol=%d",externalID, volume);
						CLogger::writeLog(CLogger::TEST, "CEngCtrl","loadHistLinkDataFromDB",msg);
					}
										
					CLinkData linkdata;
					int lookup=map_LinkData.Lookup(externalID, linkdata);	//key=external link ID
					if(lookup!=0){//found
						//if(volume>CSimPty::MIN_LK_VOL) //may want to perform check here
						linkdata.setVolume(volume);  
						linkdata.setInitialCTime(startCTime);
						linkdata.setEndCTime(endCTime);
						map_LinkData.SetAt(externalID, linkdata);  //set bck to CMap
						msg.Format(" LinkID=%ld, Vol=%d, InitTime=%s, EndTime=%s",
												linkdata.getExternalID(), linkdata.getVolume(),
												printCtime(linkdata.getInitialCTime(), PTIME),
												printCtime(linkdata.getEndCTime(), PTIME)
						);
						CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadHistLinkDataFromDB",msg);
						if(volume!=CSimPty::NA_LK_VOL) ++ctrValidVol;
					}//found
				}
				catch(exception &e2){
					msg.Format(" InvalidData: Link=%ld, Vol=%d: %s",externalID, volume, e2.what());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadHistLinkDataFromDB",msg);
				}
				catch(...){
					msg.Format(" InvalidData:Link=%ld, Vol=%d",externalID, volume);
					CLogger::writeLog(CLogger::WARN, "CEngCtrl","loadHistLinkDataFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
				//reset
				externalID=CSimPty::NA_LINKID;
				volume = CSimPty::NA_LK_VOL;
			}//end all links
			m_pRecordset->Close();		
		} //if connection not null

		msg.Format("  StartTime=%s, EndTime=%s, Num of Links=%d, CtrValidHistVol=%d",printCtime(startCTime,PDATETIME),printCtime(endCTime,PDATETIME),map_LinkData.GetCount(), ctrValidVol);
		CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadHistLinkDataFromDB",msg);
	}
	catch(_com_error e)
	{
		msg.Format("DBCom error: %s",(LPCSTR)e.Description());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadHistLinkDataFromDB",msg);
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw exception(msg);
	}
	catch(exception e){
		msg.Format("Error: %s", e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadHistLinkDataFromDB",msg);
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw exception(msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadHistLinkDataFromDB",msg);
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw exception(msg);
	}

}//loadHistLinkDataFromDB

void CEngineControl::insertSimActionValueToDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction)
{
	try{
		CString msg,sqlInsert,sqlValues;
		CIPAction ipact;
		int FLaneInDB;  //diff values for diff act type
		int TLaneInDB;
		float newValueInDB;

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		POSITION pos=vtrIPAction->GetHeadPosition();
		while (pos!=NULL){
			ipact=vtrIPAction->GetNext(pos);
			//[2] Insert to SIM_ACTION_VALUE
			sqlInsert.Format("INSERT INTO %s (CHG_TYPE,VEH_CLASS,FLANE,TLANE,NEW_VALUE,COMP_LEVEL,CMD_LIST,EQT_TYPE) ",CDBConnect::TB_SIM_ACTION_VALUE);
			if(ipact.getActType()==CSimPty::IP_ACT_FORCETURN){//IMPORTANT ori, des and new value have diff meaning
				FLaneInDB=ipact.getOri();
				TLaneInDB=ipact.getDes();
				newValueInDB=(float) ipact.getIRType();
			}
			else if(ipact.getActType()==CSimPty::IP_ACT_CHGSPD){
				FLaneInDB=ipact.getFLane();
				TLaneInDB=ipact.getTLane();
				newValueInDB=ipact.getSpdLimRed();
			}
			else if(ipact.getActType()==CSimPty::IP_ACT_LANECLOSE){
				FLaneInDB=ipact.getFLane();
				TLaneInDB=ipact.getTLane();
				newValueInDB=(float) ipact.getIRType();
			}
			else if(ipact.getActType()==CSimPty::IP_ACT_GREENRAMP ||
						ipact.getActType()==CSimPty::IP_ACT_FLOWRAMP){
				FLaneInDB=ipact.getFLane();
				TLaneInDB=ipact.getTLane();
				newValueInDB=ipact.getRampStatus();
			}
			sqlValues.Format("VALUES('%s',%d,%d,%d,%g,%g,'%s','%s')",
					ipact.getActType(),ipact.getVehType(),FLaneInDB,TLaneInDB,
					newValueInDB,ipact.getCompLevel(),ipact.getCmdList(),eqtType);
			sqlInsert+=sqlValues;			
			msg.Format("Insert EqtType=%s, ActType=%s, Cmd=%s, Veh=%d, Flane=%d, Tlane=%d, NewValue=%g, CL=%g",
					eqtType,ipact.getActType(),ipact.getCmdList(),ipact.getVehType(),FLaneInDB,TLaneInDB,newValueInDB,ipact.getCompLevel());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","insertSimActionValueToDB",msg);
			//Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);
		}
		msg.Format("eqtType=%s, Num of VMS Actions inserted=%d",eqtType,vtrIPAction->GetCount());
		CLogger::writeLog(CLogger::DBG,"CEngCtrl","insertSimActionValueToDB",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","insertSimActionValueToDB",e.what());
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
	catch(...){
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//end insertSimActionValueToDB

void CEngineControl::deleteSimActionValueFromDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction)
{
	try{
		CString msg,sqlDelete,sqlValues;
		CIPAction ipact;
		float newValueInDB;

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		POSITION pos=vtrIPAction->GetHeadPosition();
		while (pos!=NULL){
			ipact=vtrIPAction->GetNext(pos);
			//[1] Delete this replication if any from REPLICAT
			sqlDelete.Format("DELETE FROM %s WHERE ",CDBConnect::TB_SIM_ACTION_VALUE);
			if(ipact.getActType()==CSimPty::IP_ACT_FORCETURN){
				newValueInDB=(float) ipact.getIRType();
			}
			else if(ipact.getActType()==CSimPty::IP_ACT_LANECLOSE){
				newValueInDB=(float) ipact.getIRType();
			}
			else if(ipact.getActType()==CSimPty::IP_ACT_CHGSPD){
				newValueInDB=ipact.getSpdLimRed();
			}
			else if(ipact.getActType()==CSimPty::IP_ACT_GREENRAMP || ipact.getActType()==CSimPty::IP_ACT_FLOWRAMP){
				newValueInDB=ipact.getRampStatus();
			}
			sqlValues.Format("EQT_TYPE='%s' AND CHG_TYPE='%s' AND VEH_CLASS=%d AND CMD_LIST='%s' AND COMP_LEVEL=%g AND NEW_VALUE=%g",
							eqtType,ipact.getActType(),ipact.getVehType(),ipact.getCmdList(),
							ipact.getCompLevel(),newValueInDB);
			sqlDelete+=sqlValues;
			msg.Format("Delete EqtType=%s, ActType=%s, Veh=%d, Cmd=%s, NewValue=%g, CL=%g",
					eqtType,ipact.getActType(),ipact.getVehType(),ipact.getCmdList(),newValueInDB,ipact.getCompLevel());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","deleteSimActionValueFromDB",msg);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","deleteSimActionValueFromDB",sqlDelete);
			m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);
		}//finish loop thru vtr
		msg.Format("eqtType=%s, Num of VMS Actions deleted=%d",eqtType,vtrIPAction->GetCount());
		CLogger::writeLog(CLogger::DBG,"CEngCtrl","deleteSimActionValueFromDB",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","deleteSimActionValueFromDB",e.what());
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
	catch(...){
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//deleteSimActionValueFromDB

void CEngineControl::deleteSimActionMapFromDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap)
{
	try{
		CString msg,sqlDelete,sqlValues;
		CIPActionMap ipactmap;

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		POSITION pos=vtrIPActionMap->GetHeadPosition();
		while (pos!=NULL){
			ipactmap=vtrIPActionMap->GetNext(pos);
			//[1] Delete this replication if any from REPLICAT
			sqlDelete.Format("DELETE FROM %s WHERE ",CDBConnect::TB_SIM_ACTION_MAP);
			sqlValues.Format("EQUIP_ID='%s' AND INC_RD='%s' AND INC_DIR=%d AND INC_LOCTYPE=%d AND INC_LOCCODE=%d AND INC_LOCDETAIL='%s'",
							ipactmap.getEqtID(),ipactmap.getIncRd(),ipactmap.getIncDir(),
							ipactmap.getIncLocType(),ipactmap.getIncLocCode(),ipactmap.getIncLocDetail());
			sqlDelete+=sqlValues;
			msg.Format("Delete EqtID=%s, Rd=%s, Dir=%d, LocType=%d, LocCode=%d, LocDet=%s",
							ipactmap.getEqtID(),ipactmap.getIncRd(),ipactmap.getIncDir(),ipactmap.getIncLocType(),ipactmap.getIncLocCode(),ipactmap.getIncLocDetail());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","deleteSimActionMapFromDB",msg);
//			CLogger::writeLog(CLogger::DBG,"CEngCtrl","deleteSimActionMapFromDB",sqlDelete);
			m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);
		}//finish loop thru vtr
		msg.Format("eqtType=%s, Num of VMS Action Map deleted=%d",eqtType,vtrIPActionMap->GetCount());
		CLogger::writeLog(CLogger::DBG,"CEngCtrl","deleteSimActionMapFromDB",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","deleteSimActionMapFromDB",e.what());
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
	catch(...){
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//deleteSimActionMapFromDB

void CEngineControl::insertSimActionMapToDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap)
{
	try{
		CString msg,sqlInsert,sqlValues;
		CIPActionMap ipactmap;

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		POSITION pos=vtrIPActionMap->GetHeadPosition();
		while (pos!=NULL){
			ipactmap=vtrIPActionMap->GetNext(pos);
			//[2] Insert to SIM_ACTION_MAP
			sqlInsert.Format("INSERT INTO %s (EQUIP_ID,KM_MARK,LINK_ID,INC_LOCTYPE,INC_LOCCODE,FLINK,TLINK,INC_RD,INC_DIR,INC_LOCDETAIL) ",CDBConnect::TB_SIM_ACTION_MAP);
			sqlValues.Format("VALUES('%s',%g,%ld,%d,%d,%ld,%ld,'%s',%d,'%s')",
					ipactmap.getEqtID(),ipactmap.getKmMark(),ipactmap.getEqtLink(),
					ipactmap.getIncLocType(),
					ipactmap.getIncLocCode(),ipactmap.getFLink(),ipactmap.getTLink(),
					ipactmap.getIncRd(),ipactmap.getIncDir(),ipactmap.getIncLocDetail());
			sqlInsert+=sqlValues;			
			msg.Format("Insert EqtID=%s, Km=%g, EqtLink=%ld, LocType=%d, LocCode=%d, FLink=%ld, TLink=%ld, Rd=%s, Dir=%d, LocDet=%s",
					ipactmap.getEqtID(),ipactmap.getKmMark(),ipactmap.getEqtLink(),ipactmap.getIncLocType,
					ipactmap.getIncLocCode(),ipactmap.getFLink(),ipactmap.getTLink(),
					ipactmap.getIncRd(),ipactmap.getIncDir(),ipactmap.getIncLocDetail());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","insertSimActionMapToDB",msg);
			//Execute Query
//			CLogger::writeLog(CLogger::DBG,"CEngCtrl","insertSimActionMapToDB",sqlInsert);
			m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);
		}
		msg.Format("eqtType=%s, Num of VMS Action Maps inserted=%d",eqtType,vtrIPActionMap->GetCount());
		CLogger::writeLog(CLogger::DBG,"CEngCtrl","insertSimActionMapToDB",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","insertSimActionMapToDB",e.what());
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
	catch(...){
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//end insertSimActionMapToDB

void CEngineControl::writeNetworkUpdateInputToFile(CSimRequest* simRequest,CString method,CString newNetworkName,CString m_ListZoneAtt,CString controlPlanID)
{
	CString msg;
	try{
		CFile inputFile;
		CFileException e;
		CString networkdir;
		CString	strFile,strMsg;
		CString trafficDemand;
		int index=0;
		int index2=0;
		CTime ct = CTime::GetCurrentTime();	

		//[A] Parameters for Python
		//Determine the InputFile location
		if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
			if(CSimPty::getStartingPort()==CSimPty::SOCK_SECPORT){ //PSS
				networkdir=CSimPty::FD_PRI_NETWKDIR;
				strFile.Format("%s\\NetworkUpdateInput.txt",CSimPty::FD_PRI_NETWKDIR);
			}
			else if (CSimPty::getStartingPort()==CSimPty::SOCK_PRIPORT){//SSS
				networkdir=CSimPty::FD_SEC_NETWKDIR;
				strFile.Format("%s\\NetworkUpdateInput.txt",CSimPty::FD_SEC_NETWKDIR);
			}
		}
		else{ //Dev or offline
			networkdir=CSimPty::FD_DEV_NETWKDIR;
			strFile.Format("%s\\NetworkUpdateInput.txt",CSimPty::FD_DEV_NETWKDIR);
		}

		//Open File.  IMPORTANT - we do not want to append to this file so remove CFile::modeNoTruncate
//		inputFile.Open (strFile, CFile::modeCreate | CFile::modeWrite|CFile::modeNoTruncate,&e);
		BOOL isOpenOk=inputFile.Open (strFile, CFile::modeCreate | CFile::modeWrite,&e);
		if(isOpenOk!=1){
			msg.Format("Unable to Open File:%s",strFile);
			CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeNetworkUpdateInputToFile",msg);
		}
		else{
			msg.Format("Opened File:%s",strFile);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeNetworkUpdateInputToFile",msg);

			inputFile.SeekToEnd();
			//Print to File
			strMsg.Format("# Simulation Input Parameters For Python\n");
			inputFile.Write(strMsg,strlen(strMsg));	
			strMsg.Format("LOG_LEVEL=%d\n",CSimPty::LOG_LEVEL);
			inputFile.Write(strMsg,strlen(strMsg));
			//Get Current Working Directory to formulate Log File path
			if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
				if(CSimPty::getStartingPort()==CSimPty::SOCK_SECPORT){ //PSS
					strFile.Format("%s\\Log\\SimLog_PSS_Aimsun_%s.txt",CSimPty::FD_PRI_NETWKDIR,ct.Format("%Y%m%d"));
					strMsg.Format("FD_LOGFILE=%s\n",strFile);
					inputFile.Write(strMsg,strlen(strMsg));	
				}
				else if(CSimPty::getStartingPort()==CSimPty::SOCK_PRIPORT){ //SSS , must put the log file in a local dir
					strFile.Format("%s\\Log\\SimLog_SSS_Aimsun_%s.txt",CSimPty::FD_SEC_NETWKDIR,ct.Format("%Y%m%d"));
					strMsg.Format("FD_LOGFILE=%s\n",strFile);
					inputFile.Write(strMsg,strlen(strMsg));	
				}
			}
			else{ //Dev or offline
				strFile.Format("%s\\Log\\SimLog_DW1_Aimsun_%s.txt",CSimPty::FD_DEV_NETWKDIR,ct.Format("%Y%m%d"));
				strMsg.Format("FD_LOGFILE=%s\n",strFile);
				inputFile.Write(strMsg,strlen(strMsg));	
			}

			//This is the newest network to be updated
			strMsg.Format("%s=%s\n",CSimPty::HDR_NEWNETWORKNAME,newNetworkName);
			inputFile.Write(strMsg,strlen(strMsg));	
			//This is the network name to be overriden
			strMsg.Format("%s=%s\n",CSimPty::HDR_NETWORKNAME,CSimPty::NETWORKNAME);
			inputFile.Write(strMsg,strlen(strMsg));	

			//No matter what the property file says, must save the network for changes to take effect
			strMsg.Format("%s=true\n",CSimPty::HDR_IS_SAVENETWORK);
			inputFile.Write(strMsg,strlen(strMsg));	

			if(method==CSimPty::FN_GETSITEID_PY){
				strMsg.Format("%s=%s\n",CSimPty::HDR_DUMMY_CP,controlPlanID);
				inputFile.Write(strMsg,strlen(strMsg));	
				char buffer[500];
				_getcwd(buffer, 500);  //Get current working dir
				strFile.Format("%s%s", buffer,CSimPty::FN_SITEID.Right(CSimPty::FN_SITEID.GetLength()-1));
				strMsg.Format("%s=%s\n",CSimPty::HDR_FN_SITEID,strFile);
				//Change in desgin
				//strMsg.Format("%s=%s\n",CSimPty::HDR_FN_SITEID,CSimPty::FN_SITEID);
				inputFile.Write(strMsg,strlen(strMsg));	
			}//FN_GETSITEID_PY
			else if(method==CSimPty::FN_GETSECTID_PY){
				strMsg.Format("%s=%s\n",CSimPty::HDR_ZONE_SCENARIO,simRequest->getZoneScenarioList());
				inputFile.Write(strMsg,strlen(strMsg));	
				char buffer[500];
				_getcwd(buffer, 500);  //Get current working dir
				strFile.Format("%s%s", buffer,CSimPty::FN_SITEID.Right(CSimPty::FN_SITEID.GetLength()-1));
				strMsg.Format("%s=%s\n",CSimPty::HDR_FN_SITEID,strFile);
				//Change in desgin
//				strMsg.Format("%s=%s\n",CSimPty::HDR_FN_SITEID,CSimPty::FN_SITEID);
				inputFile.Write(strMsg,strlen(strMsg));	
				strMsg.Format("%s=%d\n",CSimPty::HDR_STATINT,simRequest->getStatisticsIntervalInSec());
				inputFile.Write(strMsg,strlen(strMsg));	
				strMsg.Format("%s=%d\n",CSimPty::HDR_DETINT,simRequest->getDetectionIntervalInSec());
				inputFile.Write(strMsg,strlen(strMsg));	
				strMsg.Format("%s=%s\n",CSimPty::HDR_LISTZONEATT,m_ListZoneAtt);
				inputFile.Write(strMsg,strlen(strMsg));	
			}//FN_GETSECTID_PY
			else if(method==CSimPty::FN_SAVENETWORK_PY){
				//ntg to add
			}//FN_SAVENETWORK_PY
			else if(method==CSimPty::FN_SETSIGNALCP_PY){
				strMsg.Format("%s=%s\n",CSimPty::HDR_DUMMY_CP,controlPlanID);
				inputFile.Write(strMsg,strlen(strMsg));	
				//Write signal phase timing for setting signal control plan
				if(simRequest->getCatAndHourOfDay()!=CSimPty::NA_CAT_DAYTIME &&
					simRequest->getStartCTime()!=CSimPty::NA_IR_CTIME){
					writeSignalToInputFile(&inputFile,simRequest);
				}
			}//FN_SETSIGNALCP_PY
			inputFile.Close ();
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeNetworkUpdateInputToFile",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeNetworkUpdateInputToFile","Error");
	}
}//end writeNetworkUpdateInputToFile

void CEngineControl::writeHistoricalSPFilesBySite()
{
	CString keySiteID;
	CGlideSite histsiteobj;
	CString msg;
	CString strFile="";
	CString fileName="";
	int aveCL_AM=0;
	int aveCL_Inter=0;
	int aveCL_PM=0;
	int aveCL_Night=0;
	int mostFrequentSP_AM=0;
	int mostFrequentSP_Inter=0;
	int mostFrequentSP_PM=0;
	int mostFrequentSP_Night=0;
	CFile inputFile;
	CFileException e;
/*	Change in design - Write LP out as RC|SS
	CString strFile2="";
	CString fileName2="";
	CFile inputFile2;
	CFileException e2;
	int mostFrequentLP_AM=0;
	int mostFrequentLP_Inter=0;
	int mostFrequentLP_PM=0;
	int mostFrequentLP_Night=0;
	int mostFrequentOP_AM=0;
	int mostFrequentOP_Inter=0;
	int mostFrequentOP_PM=0;
	int mostFrequentOP_Night=0;
*/

	try{
		for(int c=0;c<3;c++){
			if(c==0){
				fileName.Format("%sSP_Weekday.csv",CSimPty::FN_OFFSET);
//				fileName2.Format("%sLP_Weekday.csv",CSimPty::FN_OFFSET);
		}
			else if(c==1) {
				fileName.Format("%sSP_Saturday.csv",CSimPty::FN_OFFSET);
//				fileName2.Format("%sLP_Saturday.csv",CSimPty::FN_OFFSET);
			}
			else if(c==2) {
				fileName.Format("%sSP_Sunday.csv",CSimPty::FN_OFFSET);
//				fileName2.Format("%sLP_Sunday.csv",CSimPty::FN_OFFSET);
			}
			
			BOOL isOpenOk=inputFile.Open (fileName, CFile::modeCreate | CFile::modeWrite,&e);
			if(isOpenOk!=1){
				msg.Format("Unable to Open File:%s",fileName);
				throw new exception(msg);
			}
			//Open file
			msg.Format("Opened File:%s",fileName);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeHistoricalSPFilesBySite",msg);
			inputFile.SeekToEnd();
			//Write headers
			strFile.Format("#NodeID,SiteID,SP_AM,CL_AM,SP_Inter,CL_Inter,SP_PM,CL_PM,SP_Night,CL_Night\n");
			inputFile.Write(strFile,strlen(strFile));

/*  Change in design - Write LP out as RC|SS
			BOOL isOpenOk2=inputFile2.Open (fileName2, CFile::modeCreate | CFile::modeWrite,&e2);
			if(isOpenOk2!=1){
				msg.Format("Unable to Open File:%s",fileName2);
				throw new exception(msg);
			}
			msg.Format("Opened File:%s",fileName2);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeHistoricalSPFilesBySite",msg);
			inputFile2.SeekToEnd();
			strFile2.Format("#NodeID,SiteID,LP_AM,OP_AM,LP_Inter,OP_Inter,LP_PM,OP_PM,LP_Night,OP_Night\n");
			inputFile2.Write(strFile2,strlen(strFile2));
*/

			POSITION pos=map_HistGlideSite.GetStartPosition();
			while(pos!=NULL){
				map_HistGlideSite.GetNextAssoc(pos,keySiteID,histsiteobj);

				if(c==0){ //weekday
					mostFrequentSP_AM=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_WKDAY_AM);
					aveCL_AM=histsiteobj.computeAveCycleLength(CSimPty::CAT_WKDAY_AM);
//					mostFrequentLP_AM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_WKDAY_AM);
//					mostFrequentOP_AM=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_WKDAY_AM);
					mostFrequentSP_Inter=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_WKDAY_INTER);
					aveCL_Inter=histsiteobj.computeAveCycleLength(CSimPty::CAT_WKDAY_INTER);
//					mostFrequentLP_Inter=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_WKDAY_INTER);
//					mostFrequentOP_Inter=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_WKDAY_INTER);
					mostFrequentSP_PM=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_WKDAY_PM);
					aveCL_PM=histsiteobj.computeAveCycleLength(CSimPty::CAT_WKDAY_PM);
//					mostFrequentLP_PM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_WKDAY_PM);
//					mostFrequentOP_PM=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_WKDAY_PM);
					mostFrequentSP_Night=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_WKDAY_NIGHT);
					aveCL_Night=histsiteobj.computeAveCycleLength(CSimPty::CAT_WKDAY_NIGHT);
//					mostFrequentLP_Night=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_WKDAY_NIGHT);
//					mostFrequentOP_Night=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_WKDAY_NIGHT);
				}
				else if(c==1){//Sat
					mostFrequentSP_AM=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_SAT_AM);
					aveCL_AM=histsiteobj.computeAveCycleLength(CSimPty::CAT_SAT_AM);
//					mostFrequentLP_AM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SAT_AM);
//					mostFrequentOP_AM=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_SAT_AM);
					mostFrequentSP_Inter=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_SAT_INTER);
					aveCL_Inter=histsiteobj.computeAveCycleLength(CSimPty::CAT_SAT_INTER);
//					mostFrequentLP_Inter=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SAT_INTER);
//					mostFrequentOP_Inter=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_SAT_INTER);
					mostFrequentSP_PM=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_SAT_PM);
					aveCL_PM=histsiteobj.computeAveCycleLength(CSimPty::CAT_SAT_PM);
//					mostFrequentLP_PM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SAT_PM);
//					mostFrequentOP_PM=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_SAT_PM);
					mostFrequentSP_Night=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_SAT_NIGHT);
					aveCL_Night=histsiteobj.computeAveCycleLength(CSimPty::CAT_SAT_NIGHT);
//					mostFrequentLP_Night=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SAT_NIGHT);
//					mostFrequentOP_Night=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_WKDAY_NIGHT);
				}
				else if(c==2){//Sun
					mostFrequentSP_AM=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_SUN_AM);
					aveCL_AM=histsiteobj.computeAveCycleLength(CSimPty::CAT_SUN_AM);
//					mostFrequentLP_AM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SUN_AM);
//					mostFrequentOP_AM=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_SUN_AM);
					mostFrequentSP_Inter=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_SUN_INTER);
					aveCL_Inter=histsiteobj.computeAveCycleLength(CSimPty::CAT_SUN_INTER);
//					mostFrequentLP_Inter=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SUN_INTER);
//					mostFrequentOP_Inter=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_SUN_INTER);
					mostFrequentSP_PM=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_SUN_PM);
					aveCL_PM=histsiteobj.computeAveCycleLength(CSimPty::CAT_SUN_PM);
//					mostFrequentLP_PM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SUN_PM);
//					mostFrequentOP_PM=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_SUN_PM);
					mostFrequentSP_Night=histsiteobj.computeMostFrequentSPID(CSimPty::CAT_SUN_NIGHT);
					aveCL_Night=histsiteobj.computeAveCycleLength(CSimPty::CAT_SUN_NIGHT);
//					mostFrequentLP_Night=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SUN_NIGHT);
//					mostFrequentOP_Night=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_SUN_NIGHT);
					
					//After writing to file, clear the counter. Do not let it grow indefinetly
					if(CSimPty::getIsCollectSPData()==false){//if true, must continue to collect data
						msg.Format(" Resetting ctr for Site=%d",histsiteobj.getSiteID());
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeHistoricalSPFilesBySite",msg);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_WKDAY_AM);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_WKDAY_AM);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_WKDAY_AM);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_WKDAY_AM);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_WKDAY_INTER);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_WKDAY_INTER);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_WKDAY_INTER);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_WKDAY_INTER);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_WKDAY_PM);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_WKDAY_PM);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_WKDAY_PM);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_WKDAY_PM);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_WKDAY_NIGHT);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_WKDAY_NIGHT);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_WKDAY_NIGHT);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_WKDAY_NIGHT);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_SUN_AM);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_SUN_AM);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SUN_AM);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SUN_AM);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_SUN_INTER);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_SUN_INTER);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SUN_INTER);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SUN_INTER);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_SUN_PM);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_SUN_PM);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SUN_PM);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SUN_PM);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_SUN_NIGHT);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_SUN_NIGHT);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SUN_NIGHT);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SUN_NIGHT);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_SAT_AM);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_SAT_AM);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SAT_AM);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SAT_AM);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_SAT_INTER);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_SAT_INTER);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SAT_INTER);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SAT_INTER);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_SAT_PM);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_SAT_PM);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SAT_PM);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SAT_PM);
						histsiteobj.resetCumCycleLength(CSimPty::CAT_SAT_NIGHT);
						histsiteobj.resetSplitPlanCtr(CSimPty::CAT_SAT_NIGHT);
//						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SAT_NIGHT);
//						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SAT_NIGHT);
					}
				}

				if(c==0){
					msg.Format("Weekday: SiteID=%d\tAM: SP=%d, CL=%d\tInter: SP=%d, CL=%d\tPM: SP=%d, CL=%d\tNight: SP=%d, CL=%d",
						histsiteobj.getSiteID(),mostFrequentSP_AM,aveCL_AM,
						mostFrequentSP_Inter,aveCL_Inter,mostFrequentSP_PM,aveCL_PM,
						mostFrequentSP_Night,aveCL_Night);
				}
				else if(c==1){
					msg.Format("Sat: SiteID=%d\tAM: SP=%d, CL=%d\tInter: SP=%d, CL=%d\tPM: SP=%d, CL=%d\tNight: SP=%d, CL=%d",
						histsiteobj.getSiteID(),mostFrequentSP_AM,aveCL_AM,
						mostFrequentSP_Inter,aveCL_Inter,mostFrequentSP_PM,aveCL_PM,
						mostFrequentSP_Night,aveCL_Night);
				}
				else if(c==2){
					msg.Format("Sun: SiteID=%d\tAM: SP=%d, CL=%d\tInter: SP=%d, CL=%d\tPM: SP=%d, CL=%d\tNight: SP=%d, CL=%d",
						histsiteobj.getSiteID(),mostFrequentSP_AM,aveCL_AM,
						mostFrequentSP_Inter,aveCL_Inter,mostFrequentSP_PM,aveCL_PM,
						mostFrequentSP_Night,aveCL_Night);
				}
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeHistoricalSPFilesBySite",msg);

				strFile.Format("%d,%d,%d,%d,%d,%d,%d,%d,%d,%d\n",
						histsiteobj.getItptNodeID(),histsiteobj.getSiteID(),
						mostFrequentSP_AM,aveCL_AM,mostFrequentSP_Inter,aveCL_Inter,
						mostFrequentSP_PM,aveCL_PM,mostFrequentSP_Night,aveCL_Night);
				inputFile.Write(strFile,strlen(strFile));

//				strFile2.Format("%d,%d,%d,%d,%d,%d,%d,%d,%d,%d\n",
//						histsiteobj.getItptNodeID(),histsiteobj.getSiteID(),
//						mostFrequentLP_AM,mostFrequentOP_AM,mostFrequentLP_Inter,mostFrequentOP_Inter,
//						mostFrequentLP_PM,mostFrequentOP_PM,mostFrequentLP_Night,mostFrequentOP_Night);
//				inputFile2.Write(strFile2,strlen(strFile2));

				map_HistGlideSite.SetAt(keySiteID,histsiteobj);
			}//loop thru all sites
			msg.Format(" Writing %d sites to file=%s",map_HistGlideSite.GetCount(),fileName);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeHistoricalSPFilesBySite",msg);
			inputFile.Close();
//			msg.Format(" Writing %d sites to file=%s",map_HistGlideSite.GetCount(),fileName2);
//			CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeHistoricalSPFilesBySite",msg);
//			inputFile2.Close();
		}//loop thru 3 day cat

	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeHistoricalSPFilesBySite","Error encountered");
	}
}//end writeHistoricalSPFilesBySite

void CEngineControl::writeHistoricalLPFilesByRCSS()
{
	CString keySiteID;
	CGlideSite histsiteobj;
	CString msg;
	CString strFile2="";
	CString fileName2="";
	int mostFrequentLP_AM=0;
	int mostFrequentLP_Inter=0;
	int mostFrequentLP_PM=0;
	int mostFrequentLP_Night=0;
	int mostFrequentOP_AM=0;
	int mostFrequentOP_Inter=0;
	int mostFrequentOP_PM=0;
	int mostFrequentOP_Night=0;
	CMap < CString, LPCSTR, vector<int>, vector<int>&>tempmap_LP_AM; //key=RC|SS, obj=vector of num of times each LP is selected
	CMap < CString, LPCSTR, vector<int>, vector<int>&>tempmap_LP_Inter; //key=RC|SS, obj=vector of num of times each LP is selected
	CMap < CString, LPCSTR, vector<int>, vector<int>&>tempmap_LP_PM; //key=RC|SS, obj=vector of num of times each LP is selected
	CMap < CString, LPCSTR, vector<int>, vector<int>&>tempmap_LP_Night; //key=RC|SS, obj=vector of num of times each LP is selected
	CFile inputFile2;
	CFileException e2;
	CString keyRCSS;
	int MAXLPID=16;
	char *strInput;
	char *token;
	char seps[]="|";

	try{
		for(int c=0;c<3;c++){
			tempmap_LP_AM.RemoveAll();
			tempmap_LP_Inter.RemoveAll();
			tempmap_LP_PM.RemoveAll();
			tempmap_LP_Night.RemoveAll();

			if(c==0) fileName2.Format("%sLP_Weekday.csv",CSimPty::FN_OFFSET);
			else if(c==1) fileName2.Format("%sLP_Saturday.csv",CSimPty::FN_OFFSET);
			else if(c==2) fileName2.Format("%sLP_Sunday.csv",CSimPty::FN_OFFSET);
			
			BOOL isOpenOk2=inputFile2.Open (fileName2, CFile::modeCreate | CFile::modeWrite,&e2);
			if(isOpenOk2!=1){
				msg.Format("Unable to Open File:%s",fileName2);
				throw new exception(msg);
			}
			msg.Format("Opened File:%s",fileName2);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
			inputFile2.SeekToEnd();
			strFile2.Format("#RC,SS,LP_AM,LP_Inter,LP_PM,LP_Night\n");
			inputFile2.Write(strFile2,strlen(strFile2));

			POSITION pos=map_HistGlideSite.GetStartPosition();
			while(pos!=NULL){
				map_HistGlideSite.GetNextAssoc(pos,keySiteID,histsiteobj);
				keyRCSS.Format("%s|%d",histsiteobj.getRegionName(),histsiteobj.getSSNo());
				
				if(c==0){ //weekday
					mostFrequentLP_AM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_WKDAY_AM);
//					mostFrequentOP_AM=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_WKDAY_AM);
					mostFrequentLP_Inter=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_WKDAY_INTER);
//					mostFrequentOP_Inter=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_WKDAY_INTER);
					mostFrequentLP_PM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_WKDAY_PM);
//					mostFrequentOP_PM=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_WKDAY_PM);
					mostFrequentLP_Night=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_WKDAY_NIGHT);
//					mostFrequentOP_Night=histsiteobj.computeMostFrequentOPID(CSimPty::CAT_WKDAY_NIGHT);
				}
				else if(c==1){//Sat
					mostFrequentLP_AM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SAT_AM);
					mostFrequentLP_Inter=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SAT_INTER);
					mostFrequentLP_PM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SAT_PM);
					mostFrequentLP_Night=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SAT_NIGHT);
				}
				else if(c==2){//Sun
					mostFrequentLP_AM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SUN_AM);
					mostFrequentLP_Inter=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SUN_INTER);
					mostFrequentLP_PM=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SUN_PM);
					mostFrequentLP_Night=histsiteobj.computeMostFrequentLPID(CSimPty::CAT_SUN_NIGHT);
					
					//After writing to file, clear the counter. Do not let it grow indefinetly
					if(CSimPty::getIsCollectSPData()==false){//if true, must continue to collect data
						msg.Format(" Resetting ctr for Site=%d",histsiteobj.getSiteID());
						CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_WKDAY_AM);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_WKDAY_AM);
						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_WKDAY_INTER);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_WKDAY_INTER);
						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_WKDAY_PM);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_WKDAY_PM);
						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_WKDAY_NIGHT);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_WKDAY_NIGHT);

						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SUN_AM);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SUN_AM);
						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SUN_INTER);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SUN_INTER);
						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SUN_PM);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SUN_PM);
						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SUN_NIGHT);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SUN_NIGHT);

						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SAT_AM);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SAT_AM);
						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SAT_INTER);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SAT_INTER);
						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SAT_PM);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SAT_PM);
						histsiteobj.resetLinkPlanCtr(CSimPty::CAT_SAT_NIGHT);
						histsiteobj.resetOffsetPlanCtr(CSimPty::CAT_SAT_NIGHT);
					}
				}
				//IMPORTANT - need to consolidate from individual sites to most frequent LP in this RC|SS
				//==================== AM
				vector<int> vtr_LPCtr_AM;  //Indexed by LP ID
				int lookup=tempmap_LP_AM.Lookup(keyRCSS,vtr_LPCtr_AM);
				if(lookup==0){  //not found, new RC|SS
					for(int i=0;i<=MAXLPID;i++){
						vtr_LPCtr_AM.push_back(0);
					}
				}
				if(mostFrequentLP_AM<=MAXLPID){
					vtr_LPCtr_AM[mostFrequentLP_AM]=vtr_LPCtr_AM[mostFrequentLP_AM]+1;
					msg.Format("Site=%d, RC=%s, mostFrequentLP_AM=%d, ctr=%d",histsiteobj.getSiteID(),keyRCSS,mostFrequentLP_AM,vtr_LPCtr_AM[mostFrequentLP_AM]);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
				}
				else{
					msg.Format("mostFrequentLP_AM=%d > max value allowed",mostFrequentLP_AM);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
				}
				tempmap_LP_AM.SetAt(keyRCSS,vtr_LPCtr_AM);
				//==================== Inter
				vector<int> vtr_LPCtr_Inter;  //Indexed by LP ID
				lookup=tempmap_LP_Inter.Lookup(keyRCSS,vtr_LPCtr_Inter);
				if(lookup==0){  //not found, new RC|SS
					for(int i=0;i<=MAXLPID;i++){
						vtr_LPCtr_Inter.push_back(0);
					}
				}
				if(mostFrequentLP_Inter<=MAXLPID){
					vtr_LPCtr_Inter[mostFrequentLP_Inter]=vtr_LPCtr_Inter[mostFrequentLP_Inter]+1;
					msg.Format("Site=%d, RC=%s, mostFrequentLP_Inter=%d, ctr=%d",histsiteobj.getSiteID(),keyRCSS,mostFrequentLP_Inter,vtr_LPCtr_Inter[mostFrequentLP_Inter]);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
				}
				else{
					msg.Format("mostFrequentLP_Inter=%d > max value allowed",mostFrequentLP_Inter);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
				}
				tempmap_LP_Inter.SetAt(keyRCSS,vtr_LPCtr_Inter);
				//==================== PM
				vector<int> vtr_LPCtr_PM;  //Indexed by LP ID
				lookup=tempmap_LP_PM.Lookup(keyRCSS,vtr_LPCtr_PM);
				if(lookup==0){  //not found, new RC|SS
					for(int i=0;i<=MAXLPID;i++){
						vtr_LPCtr_PM.push_back(0);
					}
				}
				if(mostFrequentLP_PM<=MAXLPID){
					vtr_LPCtr_PM[mostFrequentLP_PM]=vtr_LPCtr_PM[mostFrequentLP_PM]+1;
					msg.Format("Site=%d, RC=%s, mostFrequentLP_PM=%d, ctr=%d",histsiteobj.getSiteID(),keyRCSS,mostFrequentLP_PM,vtr_LPCtr_PM[mostFrequentLP_PM]);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
				}
				else{
					msg.Format("mostFrequentLP_PM=%d > max value allowed",mostFrequentLP_PM);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
				}
				tempmap_LP_PM.SetAt(keyRCSS,vtr_LPCtr_PM);				
				//==================== Night
				vector<int> vtr_LPCtr_Night;  //Indexed by LP ID
				lookup=tempmap_LP_Night.Lookup(keyRCSS,vtr_LPCtr_Night);
				if(lookup==0){  //not found, new RC|SS
					for(int i=0;i<=MAXLPID;i++){
						vtr_LPCtr_Night.push_back(0);
					}
				}
				if(mostFrequentLP_Night<=MAXLPID){
					vtr_LPCtr_Night[mostFrequentLP_Night]=vtr_LPCtr_Night[mostFrequentLP_Night]+1;
					msg.Format("Site=%d, RC=%s, mostFrequentLP_Night=%d, ctr=%d",histsiteobj.getSiteID(),keyRCSS,mostFrequentLP_Night,vtr_LPCtr_Night[mostFrequentLP_Night]);
					CLogger::writeLog(CLogger::TEST,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
				}
				else{
					msg.Format("mostFrequentLP_Night=%d > max value allowed",mostFrequentLP_Night);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
				}
				tempmap_LP_Night.SetAt(keyRCSS,vtr_LPCtr_Night);

				map_HistGlideSite.SetAt(keySiteID,histsiteobj);
			}//loop thru all sites

			//All sites have been looped for 1 day cat
			POSITION pos2=tempmap_LP_AM.GetStartPosition();
			while(pos2!=NULL){
				vector<int> vtr_LPCtr_AM;  //Indexed by LP ID
				tempmap_LP_AM.GetNextAssoc(pos2,keyRCSS,vtr_LPCtr_AM);
				int max_AMLP=0;
				int maxctr=0;
				for(int k=0;k<vtr_LPCtr_AM.size();k++){
					if(vtr_LPCtr_AM[k]>maxctr){
						maxctr=vtr_LPCtr_AM[k];
						max_AMLP=k;
					}
				}
				msg.Format("RC=%s, maxctr=%d, max_AMLP=%d",keyRCSS,maxctr,max_AMLP);
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
				
				vector<int> vtr_LPCtr_Inter;  //Indexed by LP ID
				int lookup2=tempmap_LP_Inter.Lookup(keyRCSS,vtr_LPCtr_Inter);
				maxctr=0;
				int max_InterLP=0;
				if(lookup2!=0){//found. Loop thru to get most frequent LP
					for(int m=0;m<vtr_LPCtr_Inter.size();m++){
						if(vtr_LPCtr_Inter[m]>maxctr){
							maxctr=vtr_LPCtr_Inter[m];
							max_InterLP=m;
						}
					}
				}
				else{
					max_InterLP=CSimPty::NA_SPNO;
				}
				msg.Format("RC=%s, maxctr=%d, max_InterLP=%d",keyRCSS,maxctr,max_InterLP);
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);

				vector<int> vtr_LPCtr_PM;  //Indexed by LP ID
				lookup2=tempmap_LP_PM.Lookup(keyRCSS,vtr_LPCtr_PM);
				maxctr=0;
				int max_PMLP=0;
				if(lookup2!=0){//found. Loop thru to get most frequent LP
					for(int m=0;m<vtr_LPCtr_PM.size();m++){
						if(vtr_LPCtr_PM[m]>maxctr){
							maxctr=vtr_LPCtr_PM[m];
							max_PMLP=m;
						}
					}
				}
				else{
					max_PMLP=CSimPty::NA_SPNO;
				}

				vector<int> vtr_LPCtr_Night;  //Indexed by LP ID
				lookup2=tempmap_LP_Night.Lookup(keyRCSS,vtr_LPCtr_Night);
				maxctr=0;
				int max_NightLP=0;
				if(lookup2!=0){//found. Loop thru to get most frequent LP
					for(int m=0;m<vtr_LPCtr_Night.size();m++){
						if(vtr_LPCtr_Night[m]>maxctr){
							maxctr=vtr_LPCtr_Night[m];
							max_NightLP=m;
						}
					}
				}
				else{
					max_NightLP=CSimPty::NA_SPNO;
				}

				strInput=_strdup(LPCTSTR(keyRCSS));
				token = strtok(strInput, seps);
				CString strRC=token;
				token = strtok(NULL, seps); //next token
				CString strSS=token;

				strFile2.Format("%s,%s,%d,%d,%d,%d\n",
						strRC,strSS,max_AMLP,max_InterLP,max_PMLP,max_NightLP);
				inputFile2.Write(strFile2,strlen(strFile2));
			}//run thru all RC|SS for a day type

			msg.Format("  Writing %d sites to file=%s",map_HistGlideSite.GetCount(),fileName2);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","writeHistoricalLPFilesByRCSS",msg);
			inputFile2.Close();
		}//loop thru 3 day cat
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","writeHistoricalLPFilesByRCSS","Error encountered");
	}
}//end writeHistoricalLPFilesByRCSS

void CEngineControl::loadSiteRegionFromDB()
{
	CString msg; //For printing
	CString sqlQuery;
	CString strRC;
	int intSS;
	CString keySiteID;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[1] Loop thru map_GlideSite
			POSITION pos=map_GlideSite.GetStartPosition();
			while(pos!=NULL){
				CGlideSite siteObj;
				map_GlideSite.GetNextAssoc(pos,keySiteID,siteObj);
			
				//[2] Format SQL
				sqlQuery.Format("SELECT * FROM %s WHERE SITE_ID=%s",
					CDBConnect::TB_REGION,keySiteID);
				CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSiteRegionFromDB",sqlQuery);

				//[3] Execute Query
				m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
				m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

				_bstr_t recordvalue;  //To get values of record		

				while(!m_pRecordset->adoEOF) //[4] Run through rows
				{
					try{
						recordvalue = m_pRecordset->Fields->GetItem("REGION_NAME")->Value ;
						strRC=(LPCSTR) recordvalue;

						recordvalue = m_pRecordset->Fields->GetItem("SS_NO")->Value ;
						intSS=atoi((LPCSTR) recordvalue);

						siteObj.setSSNo(intSS);
						siteObj.setRegionName(strRC);
						map_GlideSite.SetAt(keySiteID,siteObj);
						msg.Format("SiteID=%d Region=%s, SS=%d",siteObj.getSiteID(),siteObj.getRegionName(),siteObj.getSSNo());
						CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadSiteRegionFromDB",msg);

						CGlideSite histobj;
						int lookup=map_HistGlideSite.Lookup(keySiteID,histobj);
						if(lookup!=0){
							histobj.setSSNo(intSS);
							histobj.setRegionName(strRC);
							map_HistGlideSite.SetAt(keySiteID,histobj);
						}
						else{
							msg.Format("Hist: Cannot find SiteID=%s",keySiteID);
							CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSiteRegionFromDB",msg);
						}
					}
					catch(exception &e2){ //Empty record in DB
						msg.Format("Problem with REGION: %s",e2.what());
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSiteRegionFromDB",msg);
					}
					catch(...){
						msg.Format("Problem with REGION");
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadSiteRegionFromDB",msg);
					}
					m_pRecordset->MoveNext(); //Move to next row
				}//end[4]  rows
				m_pRecordset->Close();
			}//end  all sites
			msg.Format("  End getting Region and SS data for map_GlideSite=%d",map_GlideSite.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadSiteRegionFromDB",msg);


		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading Region, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSiteRegionFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading Region");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadSiteRegionFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//loadSiteRegionFromDB

void CEngineControl::loadAndConvertKPEEquipmentStatusFromDB(CTime curTime)
{
	CString msg;
	CSimIP simip;
	vector<CSimIP> vtr_IP;
	int	keyIRID=1; //Arbitrarily set
	int stageID=0;
	try{
		//[1] Create a new IP
		simip.setIRID(keyIRID);  //Arbitrarily set
		simip.setIPID(1);
		simip.setStartCTime(curTime);
		//IMPORTANT - must set a Default End Time first.  Next Time eqt status is updated, the end time will be set
		simip.setEndCTime(CSimPty::NA_IR_CTIME);
		msg.Format("Set IRID=%d, IPID=%d, StartTime=%s",simip.getIRID(),simip.getIPID(), printCtime(simip.getStartCTime(),PDATETIME));
		CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadKPEEquipmentStatusFromDB",msg);

		//[2] load all different types of eqt's status into buffer
		loadKPEEqtStatusFromDB(&simip, CSimPty::IP_CTR_KPELUS);
		loadKPEEqtStatusFromDB(&simip, CSimPty::IP_CTR_KPETID);
		loadKPEEqtStatusFromDB(&simip, CSimPty::IP_CTR_KPEAVMS);
		loadKPEEqtStatusFromDB(&simip, CSimPty::IP_CTR_KPEEVMS);
		loadKPEEqtStatusFromDB(&simip, CSimPty::IP_CTR_KPETVMS);
		loadKPEEqtStatusFromDB(&simip, CSimPty::IP_CTR_KPEVSL);
		loadKPEEqtStatusFromDB(&simip, CSimPty::IP_CTR_KPETLED);
		//taki - Pending design confirmation.  Simulated as Flow ramp meter. Unable to get status from DB
		if(CSimPty::getProperty("isGetTFSStatusFromDB")=="true") {
			loadKPEEqtStatusFromDB(&simip, CSimPty::IP_CTR_KPETFS); 
		}
		//Simulated as Green ramp meter. But not advisable to get timing from DB as not regular enough
		if(CSimPty::getProperty("isGetBarrierStatusFromDB")=="true") {
			loadKPEEqtStatusFromDB(&simip, CSimPty::IP_CTR_KPEBARRIER);
		}

		//[3] Map the status to drivers' actions
		convertKPEEqtStatusToActions(&simip);

		//[4] Set Prev IP (if any) to end
		BOOL lookupres=map_KPEIP.Lookup(simip.getIRID(),vtr_IP);
		if(lookupres!=0){ 
			stageID=vtr_IP.size();//Get the last element			
			CSimIP prevIP=vtr_IP[stageID-1];  //Get the last element			
			prevIP.setEndCTime(simip.getStartCTime()); //Implementation time of Current IP
			vtr_IP[stageID-1]=prevIP;
			msg.Format("IR=%ld, PrevIPID=%ld, Set End Time=%s to terminate actions of previous IP",
				keyIRID,prevIP.getIPID(), printCtime(prevIP.getEndCTime(),PDATETIME));
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadKPEEquipmentStatusFromDB",msg);

			vtr_IP.push_back(simip); //Add current IP. Current IP has its own start time (activated time) no need set
			map_KPEIP.SetAt(keyIRID,vtr_IP); //put bck to CMap
			msg.Format("Old key=%ld, Add IPID=%ld, NumIP=%d, map_KPEIP Size=%d",
				keyIRID,simip.getIPID(), vtr_IP.size(),map_KPEIP.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadKPEEquipmentStatusFromDB",msg);
		}
		else{//first IP for this IR
			vtr_IP.push_back(simip); //Add current IP
			map_KPEIP.SetAt(keyIRID,vtr_IP); //put bck to CMap
			msg.Format("New key=%ld, Add IPID=%ld, NumIP=%d, sim_IPQueue Size=%d",
				keyIRID,simip.getIPID(), vtr_IP.size(),map_KPEIP.GetCount());
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadKPEEquipmentStatusFromDB",msg);
		}

	}
	catch(exception e){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadKPEEquipmentStatusFromDB",e.what());
	}
	catch(...){
		msg.Format("Error loading KPE Equipment Status");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadKPEEquipmentStatusFromDB",msg);
	}
}//end loadKPEEquipmentStatusFromDB


void CEngineControl::loadKPEEqtStatusFromDB(CSimIP* simip,CString eqtType)
{
	CString msg; //For printing
	CString sqlQuery;
	CString strEqtID;
	CString cmdParam;
	int cmdID=0;
	CString defaultBlank=" ";
	CString tableName="";
	CString colEqtID="";
	CString colPicCode="";
	int irDir=CSimPty::NA_IR_DIR;
	int irLocType=CSimPty::NA_IR_LOCTYPE;
	int irLocCode=CSimPty::NA_IR_LOCCODE;
	CString irRdname=" ";
	CString slipRd=" ";
	float irRef;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			if(eqtType==CSimPty::IP_CTR_KPELUS) tableName=CDBConnect::TB_KPE_LUS;
			else if(eqtType==CSimPty::IP_CTR_KPETID) tableName=CDBConnect::TB_KPE_TID;
			else if(eqtType==CSimPty::IP_CTR_KPEAVMS) tableName=CDBConnect::TB_KPE_AVMS;
			else if(eqtType==CSimPty::IP_CTR_KPEEVMS) tableName=CDBConnect::TB_KPE_EVMS;
			else if(eqtType==CSimPty::IP_CTR_KPETVMS) tableName=CDBConnect::TB_KPE_TVMS;
			else if(eqtType==CSimPty::IP_CTR_KPETLED) tableName=CDBConnect::TB_KPE_TLED;
			else if(eqtType==CSimPty::IP_CTR_KPEBARRIER) tableName=CDBConnect::TB_KPE_BARRIER;
			else if(eqtType==CSimPty::IP_CTR_KPETFS) tableName=CDBConnect::TB_KPE_TFS;
			else if(eqtType==CSimPty::IP_CTR_KPEVSL) tableName=CDBConnect::TB_KPE_VSL;
			
				//[2] Format SQL. Only select healthy eqt
				if(eqtType==CSimPty::IP_CTR_KPEBARRIER){
					sqlQuery.Format("SELECT * FROM %s WHERE NOT(STATUS=%d)",tableName,CSimPty::KPE_BARRIER_FAILURE);
				}
				else{
					sqlQuery.Format("SELECT * FROM %s WHERE STATUS=%d",tableName,CSimPty::KPE_EQT_STATUS_ON);
				}
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadKPEEqtStatusFromDB",sqlQuery);

				//[3] Execute Query
				m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
				m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

				_bstr_t recordvalue;  //To get values of record		

				while(!m_pRecordset->adoEOF) //[4] Run through rows
				{
					try{
						recordvalue = m_pRecordset->Fields->GetItem("EQT_ID")->Value ;
						strEqtID=(LPCSTR) recordvalue;
						recordvalue = m_pRecordset->Fields->GetItem("DIR")->Value ;
						irDir=atoi((LPCSTR) recordvalue);

						recordvalue = m_pRecordset->Fields->GetItem("SLIP_ROAD")->Value ;
						slipRd=(LPCSTR) recordvalue;
						if(slipRd.Find("--")>=0 || slipRd.Find("main")>=0){
							irLocType=CSimPty::IR_LOCTYPE_EWAY;
							irLocCode=CSimPty::IR_LOCCODE_MAIN;
							irRdname="KPE";
//							msg.Format(" Main=%s --> irLocType=%d,  irLocCode=%d, irRdname=%s",
//									slipRd,irLocType,irLocCode,irRdname);
//							CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadKPEEqtStatusFromDB",msg);
						}
						else{//Exit or Ent
							if(eqtType==CSimPty::IP_CTR_KPELUS){
								recordvalue = m_pRecordset->Fields->GetItem("DST_KM")->Value ;
								irRef=atof((LPCSTR) recordvalue);
							}//LUS
							else{
								recordvalue = m_pRecordset->Fields->GetItem("DST_METERS")->Value ;
								irRef=atof((LPCSTR) recordvalue)/1000.0;
							}

							irRdname=getNextEntExiDescFromDB("KPE",irDir,irRef);  //in this case, it is a slip rd
							if(irRdname.Find("exi_")>=0){
								irLocType=CSimPty::IR_LOCTYPE_EWAY;
								irLocCode=CSimPty::IR_LOCCODE_EXI;
							}
							else{
								irLocType=CSimPty::IR_LOCTYPE_EWAY;
								irLocCode=CSimPty::IR_LOCCODE_ENT;
							}
//							msg.Format("Slip=%s, irDir=%d,  irRef=%f -> irRdname=%s, irLocCode=%d",
//								slipRd,irDir,irRef,irRdname,irLocCode);
//							CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadKPEEqtStatusFromDB",msg);
						}//exit or ent

						if(eqtType==CSimPty::IP_CTR_KPELUS || eqtType==CSimPty::IP_CTR_KPETFS){
							recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE")->Value ;
							cmdParam=(LPCSTR) recordvalue;
						}//LUS
						else if(eqtType==CSimPty::IP_CTR_KPEVSL){
							for(int c=1;c<=10;c++){
								try{
									if(c==1) recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE1")->Value ;
									else if(c==2) recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE2")->Value ;
									else if(c==3) recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE3")->Value ;
									else if(c==4) recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE4")->Value ;
									else if(c==5) recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE5")->Value ;
									else if(c==6) recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE6")->Value ;
									else if(c==7) recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE7")->Value ;
									else if(c==8) recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE8")->Value ;
									else if(c==9) recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE9")->Value ;
									else if(c==10) recordvalue = m_pRecordset->Fields->GetItem("GRAPHIC_CODE10")->Value ;
								}
								catch(...){ //blank field
									recordvalue=" ";
									msg.Format("Empty value for Col=%d, assume a blank field",c);
									CLogger::writeLog(CLogger::INFO,"CEngCtrl","loadKPEEqtStatusFromDB",msg);
								}
								if(c==1) cmdParam=(LPCSTR) recordvalue;
								else cmdParam+=CSimPty::IP_CMD_TOGGLEDELIM+(LPCSTR) recordvalue;
							}//loop thru 10 times
						}//VSL
						else if(eqtType==CSimPty::IP_CTR_KPETID ||
							eqtType==CSimPty::IP_CTR_KPEAVMS ||
							eqtType==CSimPty::IP_CTR_KPEEVMS ||
							eqtType==CSimPty::IP_CTR_KPETVMS){

							for(int c=1;c<=10;c++){
								try{
									if(c==1) recordvalue = m_pRecordset->Fields->GetItem("MSG01")->Value ;
									else if(c==2) recordvalue = m_pRecordset->Fields->GetItem("MSG02")->Value ;
									else if(c==3) recordvalue = m_pRecordset->Fields->GetItem("MSG03")->Value ;
									else if(c==4) recordvalue = m_pRecordset->Fields->GetItem("MSG04")->Value ;
									else if(c==5) recordvalue = m_pRecordset->Fields->GetItem("MSG05")->Value ;
									else if(c==6) recordvalue = m_pRecordset->Fields->GetItem("MSG06")->Value ;
									else if(c==7) recordvalue = m_pRecordset->Fields->GetItem("MSG07")->Value ;
									else if(c==8) recordvalue = m_pRecordset->Fields->GetItem("MSG08")->Value ;
									else if(c==9) recordvalue = m_pRecordset->Fields->GetItem("MSG09")->Value ;
									else if(c==10) recordvalue = m_pRecordset->Fields->GetItem("MSG10")->Value ;
								}
								catch(...){ //blank field
									recordvalue=" ";
									msg.Format("Empty value for Col=%d, assume a blank field",c);
									CLogger::writeLog(CLogger::INFO,"CEngCtrl","loadKPEEqtStatusFromDB",msg);
								}
								if(c==1) cmdParam=(LPCSTR) recordvalue;
								else cmdParam+=CSimPty::IP_CMD_TOGGLEDELIM+(LPCSTR) recordvalue;
							}//loop thru 10 times
//							msg.Format(" cmdParam=%s",cmdParam);
//							CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadKPEEqtStatusFromDB",msg);
						}//TID, AVMS, EVMS, TVMS
						else if(eqtType==CSimPty::IP_CTR_KPETLED){
							recordvalue = m_pRecordset->Fields->GetItem("TEXT_LINE")->Value ;
							cmdParam=(LPCSTR) recordvalue;
						}//TLED
						else if(eqtType==CSimPty::IP_CTR_KPEBARRIER){ //For barrier, it's just status, no text
							//IMPORTANT - KPE_EQT_STATUS_ON=1
							//For barrier 0=Open, 1=Closed, 2=Failure. 
							recordvalue = m_pRecordset->Fields->GetItem("STATUS")->Value ;
							cmdParam=(LPCSTR) recordvalue;
						}//Barrier

						++cmdID;

						CIPCmd ipcmd;
						ipcmd.setSysID(CSimPty::IP_SYS_KPE);
						ipcmd.setCmdID(cmdID);
						ipcmd.setEqtSiteID(strEqtID);
						ipcmd.setCmdParam(cmdParam);
						ipcmd.setEqtCtrType(eqtType);
						ipcmd.setCmdStatus(CSimPty::IP_CMD_ACCEPT);						
						ipcmd.setOpeStatus(defaultBlank);
						ipcmd.setTaggingStatus(defaultBlank);
						ipcmd.setAck(1);
						ipcmd.setLocType(irLocType);
						ipcmd.setLocCode(irLocCode);
						ipcmd.setDir(irDir);
						ipcmd.setRdname(irRdname);

						simip->addIPCmd(ipcmd);
						msg.Format("Type=%s, EqtID=%s, LocCode=%d, Dir=%d, Rd=%s, Cmd=%s",
							ipcmd.getEqtCtrType(),ipcmd.getEqtSiteID(),ipcmd.getLocCode(),ipcmd.getDir(),ipcmd.getRdname(),ipcmd.getCmdParam());
						CLogger::writeLog(CLogger::TEST,"CEngCtrl","loadKPEEqtStatusFromDB",msg);
					}
					catch(exception &e2){ //Empty record in DB
						msg.Format("Problem with %s: %s",tableName,e2.what());
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadKPEEqtStatusFromDB",msg);
					}
					catch(...){
						msg.Format("Problem with %s",tableName);
						CLogger::writeLog(CLogger::WARN,"CEngCtrl","loadKPEEqtStatusFromDB",msg);
					}
					m_pRecordset->MoveNext(); //Move to next row
					irDir=CSimPty::NA_IR_DIR;  //reset
					irLocType=CSimPty::NA_IR_LOCTYPE;
					irLocCode=CSimPty::NA_IR_LOCCODE;
					irRdname=" ";
					strEqtID="";
					cmdParam="";
					slipRd=" ";
				}
				m_pRecordset->Close();
				msg.Format("Table=%s, EqtType=%s, Num=%d, Num of Cmds in SimIP=%d ",tableName,eqtType,cmdID,simip->getNumCmds());
				CLogger::writeLog(CLogger::DBG,"CEngCtrl","loadKPEEqtStatusFromDB",msg);

		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading %s, %s",tableName,e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadKPEEqtStatusFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
//		throw new exception(msg);  //let the other eqt type continue to load from DB even if exception
	}
	catch(...){
		msg.Format("Error loading %s",tableName);
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","loadKPEEqtStatusFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
//		throw new exception(msg);
	}
}//loadKPEEqtStatusFromDB

CString CEngineControl::deriveEqtTypeBasedOnEqtID(CString eqtID)
{
	CString msg;
	CString eqtType="";
	try{
		if(eqtID.Find(CSimPty::EQTSUFFIX_KPELUS)>=0) eqtType=CSimPty::IP_CTR_KPELUS;
 		else if(eqtID.Find(CSimPty::EQTSUFFIX_KPETID)>=0) eqtType=CSimPty::IP_CTR_KPETID;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_KPEAVMS)>=0) eqtType=CSimPty::IP_CTR_KPEAVMS;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_KPEEVMS)>=0) eqtType=CSimPty::IP_CTR_KPEEVMS;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_KPETVMS)>=0) eqtType=CSimPty::IP_CTR_KPETVMS;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_KPETLED)>=0) eqtType=CSimPty::IP_CTR_KPETLED;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_KPETFS)>=0) eqtType=CSimPty::IP_CTR_KPETFS;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_KPEVSL)>=0) eqtType=CSimPty::IP_CTR_KPEVSL;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_KPEBARRIER)>=0) eqtType=CSimPty::IP_CTR_KPEBARRIER;

		else if(eqtID.Find(CSimPty::EQTSUFFIX_LUS)>=0) eqtType=CSimPty::IP_CTR_LUS;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_TED)>=0) eqtType=CSimPty::IP_CTR_TED;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_TID)>=0) eqtType=CSimPty::IP_CTR_TID;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_TMD)>=0) eqtType=CSimPty::IP_CTR_TMD;
		else if(eqtID.Find(CSimPty::EQTSUFFIX_TTD)>=0) eqtType=CSimPty::IP_CTR_TTD;

	}
	catch(exception e){
		msg.Format("Error loading GIS_KPE_LUS, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","deriveEqtTypeBasedOnEqtID",msg);
	}
	catch(...){
		msg.Format("Error loading GIS_KPE_LUS");
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","deriveEqtTypeBasedOnEqtID",msg);
	}
	return eqtType;
}//deriveEqtTypeBasedOnEqtID

void CEngineControl::convertKPEEqtStatusToActions(CSimIP* simip)
{
	CString msg;
	CString keyCmdList;
	CString cmdList;
	CString cmdEqtType;
	CString cmdEqtID;
	CString cmdStatus;
	CString searchKey;
//	CSimIR simir;
	CString actType;
	int isIRFound=1;  //Assume IR found
	int lookupLinks=0;  //Found assoc links
	CIPAction actObjInMap; //original object in Map
	CIPAction ipact; //after conversion, for inserting to CSimIP
	int index=0; //for printing
	int ctrMatchType;

	char* strInput;
	char* token;
	char seps[]="%"; //IMPORTANT - special token to separate msg
	seps[0]=CSimPty::IP_CMD_WILDCARD.GetAt(0);  //IMPORTANT - special token to separate msg
	int ctrTokens=0;
	int ctrMatchTokens=0;

	//IMPORTANT - Unable to associate which KPE IR is implementing these eqt cmds
	//Therefore we will assume some IR values to search for associated links
	int irDir=CSimPty::IR_DIR_FT;
	CString irRoadname=" ";
	CString irLocDetail=" ";
	int irLocType=CSimPty::IR_LOCTYPE_EWAY;
	int irLocCode=CSimPty::IR_LOCCODE_MAIN;
	int irType=0;
	long irID=simip->getIRID();
//	int irDnLink=CSimPty::NA_LINKID;

	try{
		//IMPORTANT - Unable to associate KPE IR with eqt status. No need to get IR
		//IRDESIGN 2 [1] Get the corresponding IR for this IP, Need to formulate the search String
//		vector<CSimIR> vtr_IR;
//		isIRFound=sim_IRQueue.Lookup(irID,vtr_IR);  

		//--------------------- 1a For every IR, also have an associated action -CHGSPD
		if(isIRFound!=0){
			//To simplify, get the most recent IR for IP action conversion.  Assume location info is correct bcos it is the most impt search key
//			simir=vtr_IR[vtr_IR.size()-1];  //Get the last element
			
/*			irDir=simir.getDir();
			irRoadname=simir.getRoadname();
			irLocDetail=simir.getLocDetail();
			irLocType=simir.getLocType();
			irLocCode=simir.getLocCode();
			irType=simir.getType();
			irDnLink=simir.getLinkIDFromList(0); //Dn link is always the first element*/

			ctrMatchType=0; //reset

			//--------------------- 2 IP Actions ---------------------
			int numCmds=simip->getNumCmds();			
			msg.Format("## (2) Number of Cmds to Convert=%d",numCmds);
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
			for(int p=0;p<numCmds;p++){	//Run thru IPCmds.  Must convert from cmds to actions
				CList < CIPAction, CIPAction&>tmpvtr_IPAction;  //Note that 1 cmd can be converted to >1 actions
				CIPCmd ipcmd=simip->getIPCmd(p);
				cmdList=ipcmd.getCmdParam();
				cmdEqtID=ipcmd.getEqtSiteID();
				cmdEqtID.TrimRight();
				cmdEqtType=ipcmd.getEqtCtrType();
				cmdStatus=(ipcmd.getCmdStatus()).Right(1);  //Get 2nd char
				ctrMatchType=0; //reset
				int lookupres=0;
				vector<CIPAction> vtrIPActionInMap;

				//Workaround solution for KPE eqt.  Derive from GISDBO tables and EWAY_ENT_EXI_DESC when loading status
				irDir=ipcmd.getDir();
				irLocType=ipcmd.getLocType();
				irLocCode=ipcmd.getLocCode();
				if(irLocCode==CSimPty::IR_LOCCODE_MAIN){
					irRoadname=ipcmd.getRdname();
					irLocDetail="";
				}
				else{//Exi or Ent
					irRoadname="KPE";
					irLocDetail=ipcmd.getRdname();
				}

				//[2] IMPORTANT - Only do for implemented cmds
				if(cmdStatus.Compare(CSimPty::IP_CMD_ACCEPT)==0 || cmdStatus.Compare(CSimPty::IP_CMD_DUPLICATE)==0){
					msg.Format("## (2) CmdID=%d, Eqt=%s,  Type=%s, CmdList=%s, CmdStatus=%s --> Implemented cmd, start conversion.",
						(p+1),cmdEqtID,cmdEqtType,cmdList,cmdStatus);
					CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);

					//[3] Depending on eqt type, try to find corresponding actions
					lookupres=map_SimActionValue.Lookup(cmdEqtType,vtrIPActionInMap);
					if(lookupres!=0){ //found key
						for(int i=0;i<vtrIPActionInMap.size();i++){
							actObjInMap=vtrIPActionInMap.at(i);
							keyCmdList=actObjInMap.getCmdList();
//							msg.Format("keyCmdList=%s, CmdList=%s",keyCmdList,cmdList);
//							CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
					
							ctrTokens=0; //reset
							ctrMatchTokens=0;
							strInput=_strdup(LPCTSTR(keyCmdList));
							token = strtok(strInput, seps); //Separate using %, multiple sub strings to match
							while( token != NULL ) {	// While there are tokens in "string"
								++ctrTokens;
								if(cmdList.Find(token)>=0){
									++ctrMatchTokens;
//									msg.Format("!! Contains Substring=%s, ctrMatch=%d,ctrTokens=%d",token,ctrMatchTokens,ctrTokens);
//									CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
								}
								else{
//									msg.Format("!! Does not contain Substring=%s, ctrMatch=%d,ctrTokens=%d",token,ctrMatchTokens,ctrTokens);
//									CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
									break;  //no match, can quit
								}
								token = strtok(NULL, seps); //Next token
							}//end tokenizing
							free(strInput);

							if(ctrMatchTokens==ctrTokens){//then exact match
								actType=actObjInMap.getActType();
								//Copy the original actobj
								ipact.copyAction(&actObjInMap);
								ipact.setEqtSiteID(cmdEqtID);
								//Print different things for diff matcj
								if(actType.Compare(CSimPty::IP_ACT_CHGSPD)==0){
									msg.Format("\t(3a) CmdList -->Match key=%s, ActType=%s, SpdLimRed=%g, CompLevel=%g",keyCmdList,ipact.getActType(),ipact.getSpdLimRed(),ipact.getCompLevel());
								}
								else if(actType.Compare(CSimPty::IP_ACT_LANECLOSE)==0){
									msg.Format("\t(3a) CmdList -->Match key=%s, ActType=%s, Flane=%d, Tlane=%d",keyCmdList,ipact.getActType(),ipact.getFLane(),ipact.getTLane());
								}
								else if(actType.Compare(CSimPty::IP_ACT_FORCETURN)==0){
									msg.Format("\t(3a) CmdList -->Match key=%s, ActType=%s, CompLevel=%g, Ori=%d, Des=%d",keyCmdList,ipact.getActType(),ipact.getCompLevel(),ipact.getOri(),ipact.getDes());
								}				
								else if(actType.Compare(CSimPty::IP_ACT_GREENRAMP)==0){//Status 0=open, 1=close
									if(ipact.getRampStatus()==CSimPty::KPE_RAMP_OPEN)
										msg.Format("\t(3a) CmdList -->Match key=%s, ActType=%s, Status=OPEN, CompLevel=%g",keyCmdList,ipact.getActType(),ipact.getCompLevel());
									else
										msg.Format("\t(3a) CmdList -->Match key=%s, ActType=%s, Status=CLOSE, CompLevel=%g",keyCmdList,ipact.getActType(),ipact.getCompLevel());
								}				
								else if(actType.Compare(CSimPty::IP_ACT_FLOWRAMP)==0){//Status 0=open, 1=close
									msg.Format("\t(3a) CmdList -->Match key=%s, ActType=%s. OUTSTANDING - not yet fully defined",keyCmdList,ipact.getActType());
								}
								CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
								tmpvtr_IPAction.AddTail(ipact); //need more processing later to get assoc links
								++ctrMatchType;
		//						break;  //IMPORTANT - DO NOT break, there may >1 action
							}
						}//loop thru all actions
						if(ctrMatchType==0){
							msg.Format("\t(3a) No Match for CmdList=%s. Cannot find ActType, not converting",cmdList);
							CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
						}
					}//found eqt type
					//--------------------- Unknown eqt type
					else{
						msg.Format("\t(3) EqtType=%s --> Unknown EqtType, cannot convert.",cmdEqtType);
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
					}

					//[4] Formuate a new CIPAction, so as to add to CSimIP
					//4a Find the associated links. //IMPORTANT - need to loop cos 1 cmd may be converted >1action
					if(tmpvtr_IPAction.GetCount()>0){  //Found type then find assoc links
						POSITION pos2=tmpvtr_IPAction.GetHeadPosition(); 
						for(int k=0;k<tmpvtr_IPAction.GetCount();k++){ 
							ipact=tmpvtr_IPAction.GetNext(pos2);
							actType=ipact.getActType();  //IMPORTANT - diff act type in 1 cmd

							lookupLinks=0; //reset
							CIPActionMap ipActionMap;

							//IMPORTANT - For KPE Eqt, no IR to help search assoc links. Must try all possible combinations
							for(int m=1;m<=3;m++){
								if(m==1){
									if(irLocCode==CSimPty::IR_LOCCODE_MAIN)
										searchKey.Format("%s|%d|%d|%d|%s",cmdEqtID,irLocType,irLocCode,irDir,irRoadname);
									else //Exi or Ent
										searchKey.Format("%s|%d|%d|%d|%s",cmdEqtID,irLocType,irLocCode,irDir,irLocDetail);
								}
								else if(m==2){//regardless of loccode, try with locdetail
									searchKey.Format("%s|%d|%d|%d|%s",cmdEqtID,irLocType,irLocCode,irDir,irLocDetail);
								}
								else if(m==3){//try with blank rd name
									searchKey.Format("%s|%d|%d|%d| ",cmdEqtID,irLocType,irLocCode,irDir);
								}
								lookupLinks=map_SimActionMap.Lookup(searchKey,ipActionMap);
								if(lookupLinks!=0){ //Found key 1st try
									msg.Format("\t(4) Try=%d, Key=%s -->Match FLink=%ld, TLink=%ld, EqtLink=%ld",m,searchKey,ipActionMap.getFLink(),ipActionMap.getTLink(),ipActionMap.getEqtLink());
									CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
									break;  //if found break out of loop
								}
								else{	//4b Did not find key,  try again
									msg.Format("\t(4) Try=%d, Key=%s -->No match for assoc links, retrying ...",m,searchKey);
									CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
								}
							}//[4] loop thru all possiblities
							
							//5 Found the assoc links, then formulate object and add acton
							if(lookupLinks!=0){
								//Last Check for invalid links. Each act type sets its Flink and Tlink differently
								if(actType.Compare(CSimPty::IP_ACT_CHGSPD)==0){
									if(ipActionMap.getEqtLink()==CSimPty::NA_LINKID){
										msg.Format("\t(5) CmdID=%d, FLink=%ld --> Invalid Flink for CHGSPD, not converting.",(p+1),ipActionMap.getEqtLink());
										CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
									}
									else{
										ipact.setFLink(ipActionMap.getEqtLink());  //For CHGSPD, affected section is Eqt link
										ipact.setTLink(CSimPty::NA_LINKID);  //not required
										simip->addIPAction(ipact); //Add to CSimIP
										msg.Format("\t(5) CmdID=%d, FLink=%ld --> Ok, add action to SimIP.",(p+1),ipact.getFLink());
										CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
									}
								}//end ACT_CHGSPD
								else if(actType.Compare(CSimPty::IP_ACT_FORCETURN)==0){
									if(ipActionMap.getFLink()==CSimPty::NA_LINKID || ipActionMap.getTLink()==CSimPty::NA_LINKID){
										msg.Format("\t(5) CmdID=%d, FLink=%ld, TLink=%ld --> Invalid Flink for FORCETURN, not converting.",(p+1),ipActionMap.getFLink(),ipActionMap.getTLink());
										CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
									}
									else{
										ipact.setFLink(ipActionMap.getFLink());  //The 1st element is the FromLink
										ipact.setTLink(ipActionMap.getTLink());  //The 2nd element is the To Link
										simip->addIPAction(ipact); //Add to CSimIP
										msg.Format("\t(5) CmdID=%d, FLink=%ld, Tlink=%ld --> Ok, add action to SimIP.",(p+1),ipact.getFLink(),ipact.getTLink());
										CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
									}
								}//end ACT_FORCETURN
								else if(actType.Compare(CSimPty::IP_ACT_LANECLOSE)==0){
									if(ipActionMap.getEqtLink()==CSimPty::NA_LINKID){
										msg.Format("\t(5) CmdID=%d, FLink=%ld --> Invalid Flink for LANECLOSE, not converting.",(p+1),ipActionMap.getEqtLink());
										CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
									}
									else{//Flink ok, then check FLane and TLane
										ipact.setFLink(ipActionMap.getEqtLink());  //The 3rd element is the Eqt link
										ipact.setTLink(CSimPty::NA_LINKID);  //not required
										//Get the Lane to close through Eqt ID (Must be LUS)
										if(cmdEqtType.Compare(CSimPty::IP_CTR_KPELUS)==0){
											int flane=atoi(cmdEqtID.Right(1));
											ipact.setFLane(flane);  //OUTSTANDING - close from 1 lane to the same lane now
											ipact.setTLane(flane);
											simip->addIPAction(ipact); //Add to CSimIP
											msg.Format("\t(5) CmdID=%d, FLink=%ld, Flane=%d, Tlane=%d --> Ok, add action to SimIP.",
												(p+1),ipact.getFLink(),ipact.getFLane(),ipact.getTLane());
											CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
										}
										else{
											msg.Format("\t(5) CmdID=%d, Eqt=%s,  Type=%s --> Cannot derive Flane & Tlane for LANECLOSE bcos EqtType is not LUS with lane info.",(p+1),cmdEqtID,cmdEqtType);
											CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
										}
									}//checked Flink ok
								}//end ACT_LANECLOSE
								else if(actType.Compare(CSimPty::IP_ACT_GREENRAMP)==0 || 
									        actType.Compare(CSimPty::IP_ACT_FLOWRAMP)==0){
									if(ipActionMap.getEqtLink()==CSimPty::NA_LINKID){
										msg.Format("\t(5) CmdID=%d, FLink=%ld --> Invalid Flink for RAMPMETER, not converting.",(p+1),ipActionMap.getEqtLink());
										CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertIPCmdsToActions",msg);
									}
									else{
										ipact.setFLink(ipActionMap.getEqtLink());  //For Ramps, affected section is Eqt link only
										ipact.setTLink(CSimPty::NA_LINKID);  //not required
										simip->addIPAction(ipact); //Add to CSimIP
										msg.Format("\t(5) CmdID=%d, FLink=%ld --> Ok, add action to SimIP.",(p+1),ipact.getFLink());
										CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertIPCmdsToActions",msg);
									}
								}//end IP_ACT_GREENRAMP or IP_ACT_FLOWRAMP

							}//end 5
						}//end looping thru all actions for this cmd
					}//4a got actions converted for this cmd
					else{//No Match a) Unknownmsg struct b) Revert Cmds
						msg.Format("\t(4) No converted action for Cmd=%d. Not simulating bcos unknown msg struc or revert cmd",(p+1));
						CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
					}

				}//only for accepted cmds
				else{
					msg.Format("## (2)  CmdID=%d, Eqt=%s,  Type=%s, CmdList=%s, CmdStatus=%s --> Not implemented Cmd, not converting",(p+1),cmdEqtID,cmdEqtType,cmdList,cmdStatus);
					CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions",msg);
				}
			}//end [2] running thru all cmds in SimIP
		}
		else{
			msg.Format("IR=%ld -->Not found in buffer, may have been removed due finished.  No location info to do action conversion",irID);
			CLogger::writeLog(CLogger::WARN,"CEngCtrl","convertKPEEqtStatusToActions",msg);
		}//end IR associated actions

		//Print to check
		if(simip->getNumActions()>0){
			simip->printAllActions();
		}
		else{
			CLogger::writeLog(CLogger::DBG,"CEngCtrl","convertKPEEqtStatusToActions","No converted actions to print, IP received is probably a revert IP");
		}
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","convertKPEEqtStatusToActions","Error");
	}
}//convertKPEEqtStatusToActions

CString CEngineControl::getNextEntExiDescFromDB(CString ewayName, int dir, float refPt)
{
	CString msg; //For printing
	CString sqlQuery;
	CString slipRdDesc=" ";

	try{
		if(m_pLiveConnection2==NULL){
			m_pLiveConnection2=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			//IMPORTANT - Field no longer available
			sqlQuery.Format("SELECT OBJ_ID FROM %s WHERE EWAY_NAME='%s' AND DIR=%d ",
				CDBConnect::TB_EWAY_ENT_EXT_DESC,ewayName,dir);
			if(dir==1) {
				msg.Format("AND REF_POINT>=%f ORDER BY REF_POINT ASC",refPt);
			}
			else {
				msg.Format("AND REF_POINT<=%f ORDER BY REF_POINT DESC",refPt);
			}
			sqlQuery+=msg;
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getNextEntExiDescFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection2->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection2,adOpenDynamic,adLockPessimistic,adCmdText);

			_bstr_t recordvalue;  //To get values of record		
			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("OBJ_ID")->Value ;
					slipRdDesc=(LPCSTR) recordvalue;
					if(slipRdDesc.Find("kb_")>=0){
						msg=slipRdDesc.Mid(3);
						slipRdDesc=msg;
					}
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("Cannot find SlipRdDesc for Eway=%s, Dir=%d, Ref=%f: %s",ewayName,dir,refPt,e2.what());
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","getNextEntExiDescFromDB",msg);
				}
				catch(...){
					msg.Format("Cannot find SlipRdDesc for Eway=%s, Dir=%d, Ref=%f",ewayName,dir,refPt);
					CLogger::writeLog(CLogger::WARN,"CEngCtrl","getNextEntExiDescFromDB",msg);
				}
				break;  //only want first record
				//m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows
			m_pRecordset->Close();
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Cannot find SlipRdDesc for Eway=%s, Dir=%d, Ref=%f: %s",ewayName,dir,refPt,e.what());
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","getNextEntExiDescFromDB",msg);
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
//		throw new exception(msg);
	}
	catch(...){
		msg.Format("Cannot find SlipRdDesc for Eway=%s, Dir=%d, Ref=%f",ewayName,dir,refPt);
		CLogger::writeLog(CLogger::ERR,"CEngCtrl","getNextEntExiDescFromDB",msg);
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
//		throw new exception(msg);
	}
	return slipRdDesc;
}//getNextEntExiDescFromDB