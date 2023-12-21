// SimIP.cpp: implementation of the CSimIP class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "SimIP.h"
#include "IPCmd.h"
#include <vector>
#include "SimPty.h"
#include "IPAction.h"

using std::vector;

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CSimIP::CSimIP()
{

}

CSimIP::~CSimIP()
{

}

CSimIP::CSimIP(CORBA::Long IRID, CORBA::Long IPID, CTime startCTime, const itransport::IPCmdList& _ifm_ip)
{
	CString msg;
	try{
		setIRID(IRID);
		setIPID(IPID);
		setStartCTime(startCTime);
		//IMPORTANT - must set a Default End Time first.  When sending as request, Engine will set as entire duration of sim period
		//The real End Time comes a) next IP received b) IR over and this is a revert IP
		setEndCTime(CSimPty::NA_IR_CTIME);

		//Loop thru list, put into vtr
		int nSize =_ifm_ip.length();
		for (CORBA::ULong i=0; i<nSize; i++)
		{
			try{//IMPORTANT - if not wanted type, will throw exception. Do not add to vector but continue with other cmds
				CIPCmd ipcmd(_ifm_ip[i]);
				vtr_Cmds.push_back(ipcmd); //Add to vector
			}
			catch(exception &e){
				msg.Format("Not adding IPCmd to CSimIP: %s",e.what());
				CLogger::writeLog(CLogger::WARN,"CSimIP","constructor",msg);
			}
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimIP","constructor",e.what());
		throw; //rethrow exception
	}
}

void CSimIP::addIPAction(CIPAction ipact)
{
	vtr_Actions.push_back(ipact); //Add to vector
}

void CSimIP::addIPCmd(CIPCmd ipcmd)
{
	vtr_Cmds.push_back(ipcmd); //Add to vector
}

void CSimIP::setIRID(CORBA::Long newIRID)
{
	if(newIRID<CSimPty::NA_IRID || newIRID>CSimPty::MAX_IRID)
	{	
		CString msg;
		msg.Format("IR_ID=%ld out of range",newIRID);
		throw exception(msg);
	}
	else IR_ID=newIRID;
}

void CSimIP::setIPID(CORBA::Long newIPID)
{
	if(newIPID<CSimPty::NA_IPID || newIPID>CSimPty::MAX_IPID)
	{
		CString msg;
		msg.Format("IP_ID=%ld out of range",newIPID);
		throw exception(msg);
	}
	else IP_ID=newIPID;
}

long CSimIP::getIRID()
{
	return IR_ID;
}

long CSimIP::getIPID()
{
	return IP_ID;
}

int CSimIP::getNumCmds()
{
	return vtr_Cmds.size();
}

int CSimIP::getNumActions()
{
	return vtr_Actions.size();
}

void CSimIP::printAllCmds()
{
	CString msg;
	CIPCmd ipcmd;
	for(int i=0;i<vtr_Cmds.size();i++){
		ipcmd=vtr_Cmds.at(i);
		msg.Format("  CmdID=%ld, Sys=%s, CtrType=%s, Eqt=%s, CmdStatus=%s, OpeStaus=%s, TagStatus=%s, Ack=%ld, Cmd=%s",
			ipcmd.getCmdID(),ipcmd.getSysID(),ipcmd.getEqtCtrType(),ipcmd.getEqtSiteID(),
			ipcmd.getCmdStatus(),ipcmd.getOpeStatus(),ipcmd.getTaggingStatus(),ipcmd.getAck(),
			ipcmd.getCmdParam());
		CLogger::writeLog(CLogger::DBG,"CSimIP","printAllCmds",msg);
	}
}

void CSimIP::printCmd(int index)
{
	CString msg;
	CIPCmd ipcmd=vtr_Cmds.at(index);
	msg.Format("  CmdID=%ld, Sys=%s, CtrType=%s, Eqt=%s, CmdStatus=%s, OpeStaus=%s, TagStatus=%s, Ack=%ld, Cmd=%s",
		ipcmd.getCmdID(),ipcmd.getSysID(),ipcmd.getEqtCtrType(),ipcmd.getEqtSiteID(),
		ipcmd.getCmdStatus(),ipcmd.getOpeStatus(),ipcmd.getTaggingStatus(),ipcmd.getAck(),
		ipcmd.getCmdParam());
	CLogger::writeLog(CLogger::DBG,"CSimIP","printCmd",msg);
}

void CSimIP::printAllActions()
{
	CString msg;
	for(int i=0;i<vtr_Actions.size();i++){
		CIPAction ipact=vtr_Actions[i];
		msg.Format("  ActID=%d, EqtID=%s, ActType=%s, VehType=%d, Flink=%ld, Tlink=%ld, SpdLimRed=%g, RampStatus=%d, CL=%g, FLane=%d, TLane=%d, Ori=%d, Des=%d",
			(i+1),ipact.getEqtSiteID(),ipact.getActType(),ipact.getVehType(),ipact.getFLink(),ipact.getTLink(),ipact.getSpdLimRed(),ipact.getRampStatus(),ipact.getCompLevel(),
			ipact.getFLane(),ipact.getTLane(),ipact.getOri(),ipact.getDes());
		CLogger::writeLog(CLogger::DBG,"CSimIP","printAllActions",msg);
	}
}

void CSimIP::printAction(int index)
{
	CString msg;
	CIPAction ipact=vtr_Actions[index];
	msg.Format("  ID=%d, ActType=%s, VehType=%d, Flink=%ld, Tlink=%ld, SpdLimRed=%g, CL=%g, FLane=%d, TLane=%d, Ori=%d, Des=%d",
			(index+1),ipact.getActType(),ipact.getVehType(),ipact.getFLink(),ipact.getTLink(),ipact.getSpdLimRed(),
			ipact.getCompLevel(),
			ipact.getFLane(),ipact.getTLane(),ipact.getOri(),ipact.getDes());
	CLogger::writeLog(CLogger::DBG,"CSimIP","printAction",msg);
}

CIPCmd CSimIP::getIPCmd(int index)
{
	return vtr_Cmds.at(index);
}

CIPAction CSimIP::getIPAction(int index)
{
	return vtr_Actions.at(index);
}


void CSimIP::setEndCTime(CTime newCTime)
{
	int timeinsec=newCTime.GetHour()*3600+newCTime.GetMinute()*60+newCTime.GetSecond();
	if(timeinsec<CSimPty::NA_TIME)
	{
		CString msg;
		msg.Format("END_TIME=%d out of range",timeinsec);
		throw exception(msg);
	}
	else END_TIME=newCTime;
}

void CSimIP::setStartCTime(CTime newCTime)
{
	int timeinsec=newCTime.GetHour()*3600+newCTime.GetMinute()*60+newCTime.GetSecond();
	if(timeinsec<CSimPty::NA_TIME)
	{
		CString msg;
		msg.Format("START_TIME=%d out of range",timeinsec);
		throw exception(msg);
	}
	else START_TIME=newCTime;
}

CTime CSimIP::getEndCTime()
{
	return END_TIME;
}

CTime CSimIP::getStartCTime()
{
	return START_TIME;
}

int CSimIP::getEndTimeInSec(){
	int timeinsec=END_TIME.GetHour()*3600+END_TIME.GetMinute()*60+END_TIME.GetSecond();
	return timeinsec;
}

int CSimIP::getStartTimeInSec(){
	int timeinsec=START_TIME.GetHour()*3600+START_TIME.GetMinute()*60+START_TIME.GetSecond();
	return timeinsec;
}


