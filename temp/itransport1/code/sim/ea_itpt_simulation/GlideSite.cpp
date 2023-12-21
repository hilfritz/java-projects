// GlideSite.cpp: implementation of the CGlideSite class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "GlideSite.h"
#include "SimPty.h"

#include <vector>
using std::vector;

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

#define MAXSPID 16
#define MAXLPID 16
#define MAXOPID 16

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
CGlideSite::CGlideSite()
{
	try{
		//Additional
		setStaticOffsetValue(CSimPty::CAT_SAT_AM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SAT_PM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SAT_INTER,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SAT_NIGHT,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SUN_AM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SUN_PM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SUN_INTER,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SUN_NIGHT,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_WKDAY_AM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_WKDAY_PM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_WKDAY_INTER,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_WKDAY_NIGHT,CSimPty::NA_OFFSET);


		setPhaseA(CSimPty::NA_PHASETIME);
		setPhaseB(CSimPty::NA_PHASETIME);
		setPhaseC(CSimPty::NA_PHASETIME);
		setPhaseD(CSimPty::NA_PHASETIME);
		setPhaseE(CSimPty::NA_PHASETIME);
		setPhaseF(CSimPty::NA_PHASETIME);
		setPhaseG(CSimPty::NA_PHASETIME);

		setStaticPhaseTiming(CSimPty::CAT_SAT_AM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SAT_PM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SAT_INTER,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SAT_NIGHT,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SUN_AM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SUN_PM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SUN_INTER,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SUN_NIGHT,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_WKDAY_AM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_WKDAY_PM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_WKDAY_INTER,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_WKDAY_NIGHT,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		
		//Init the vectors
		resetSplitPlanCtr(CSimPty::CAT_SAT_AM);
		resetSplitPlanCtr(CSimPty::CAT_SAT_PM);
		resetSplitPlanCtr(CSimPty::CAT_SAT_INTER);
		resetSplitPlanCtr(CSimPty::CAT_SAT_NIGHT);
		resetSplitPlanCtr(CSimPty::CAT_SUN_AM);
		resetSplitPlanCtr(CSimPty::CAT_SUN_PM);
		resetSplitPlanCtr(CSimPty::CAT_SUN_INTER);
		resetSplitPlanCtr(CSimPty::CAT_SUN_NIGHT);
		resetSplitPlanCtr(CSimPty::CAT_WKDAY_AM);
		resetSplitPlanCtr(CSimPty::CAT_WKDAY_PM);
		resetSplitPlanCtr(CSimPty::CAT_WKDAY_INTER);
		resetSplitPlanCtr(CSimPty::CAT_WKDAY_NIGHT);
		resetCumCycleLength(CSimPty::CAT_SAT_AM);
		resetCumCycleLength(CSimPty::CAT_SAT_PM);
		resetCumCycleLength(CSimPty::CAT_SAT_INTER);
		resetCumCycleLength(CSimPty::CAT_SAT_NIGHT);
		resetCumCycleLength(CSimPty::CAT_SUN_AM);
		resetCumCycleLength(CSimPty::CAT_SUN_PM);
		resetCumCycleLength(CSimPty::CAT_SUN_INTER);
		resetCumCycleLength(CSimPty::CAT_SUN_NIGHT);
		resetCumCycleLength(CSimPty::CAT_WKDAY_AM);
		resetCumCycleLength(CSimPty::CAT_WKDAY_PM);
		resetCumCycleLength(CSimPty::CAT_WKDAY_INTER);
		resetCumCycleLength(CSimPty::CAT_WKDAY_NIGHT);

		resetLinkPlanCtr(CSimPty::CAT_SAT_AM);
		resetLinkPlanCtr(CSimPty::CAT_SAT_PM);
		resetLinkPlanCtr(CSimPty::CAT_SAT_INTER);
		resetLinkPlanCtr(CSimPty::CAT_SAT_NIGHT);
		resetLinkPlanCtr(CSimPty::CAT_SUN_AM);
		resetLinkPlanCtr(CSimPty::CAT_SUN_PM);
		resetLinkPlanCtr(CSimPty::CAT_SUN_INTER);
		resetLinkPlanCtr(CSimPty::CAT_SUN_NIGHT);
		resetLinkPlanCtr(CSimPty::CAT_WKDAY_AM);
		resetLinkPlanCtr(CSimPty::CAT_WKDAY_PM);
		resetLinkPlanCtr(CSimPty::CAT_WKDAY_INTER);
		resetLinkPlanCtr(CSimPty::CAT_WKDAY_NIGHT);

		resetOffsetPlanCtr(CSimPty::CAT_SAT_AM);
		resetOffsetPlanCtr(CSimPty::CAT_SAT_PM);
		resetOffsetPlanCtr(CSimPty::CAT_SAT_INTER);
		resetOffsetPlanCtr(CSimPty::CAT_SAT_NIGHT);
		resetOffsetPlanCtr(CSimPty::CAT_SUN_AM);
		resetOffsetPlanCtr(CSimPty::CAT_SUN_PM);
		resetOffsetPlanCtr(CSimPty::CAT_SUN_INTER);
		resetOffsetPlanCtr(CSimPty::CAT_SUN_NIGHT);
		resetOffsetPlanCtr(CSimPty::CAT_WKDAY_AM);
		resetOffsetPlanCtr(CSimPty::CAT_WKDAY_PM);
		resetOffsetPlanCtr(CSimPty::CAT_WKDAY_INTER);
		resetOffsetPlanCtr(CSimPty::CAT_WKDAY_NIGHT);
}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","constructor",e.what());
		throw; //rethrow exception
	}
}//empty constructor

CGlideSite::CGlideSite(int siteid,int itptNodeid,int aimsunNodeid,CString region,int ssno,int ppOffset, int lpOffset)
{
	try{
		setSiteID(siteid);
		setItptNodeID(itptNodeid);
		setAimsunNodeID(aimsunNodeid);
		setRegionName(region);
		setSSNo(ssno);
		setPPOffset(ppOffset);
		setLPOffset(lpOffset);
		//Additional
		setStaticOffsetValue(CSimPty::CAT_SAT_AM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SAT_PM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SAT_INTER,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SAT_NIGHT,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SUN_AM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SUN_PM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SUN_INTER,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_SUN_NIGHT,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_WKDAY_AM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_WKDAY_PM,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_WKDAY_INTER,CSimPty::NA_OFFSET);
		setStaticOffsetValue(CSimPty::CAT_WKDAY_NIGHT,CSimPty::NA_OFFSET);

		setPhaseA(CSimPty::NA_PHASETIME);
		setPhaseB(CSimPty::NA_PHASETIME);
		setPhaseC(CSimPty::NA_PHASETIME);
		setPhaseD(CSimPty::NA_PHASETIME);
		setPhaseE(CSimPty::NA_PHASETIME);
		setPhaseF(CSimPty::NA_PHASETIME);
		setPhaseG(CSimPty::NA_PHASETIME);

		setStaticPhaseTiming(CSimPty::CAT_SAT_AM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SAT_PM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SAT_INTER,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SAT_NIGHT,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SUN_AM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SUN_PM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SUN_INTER,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_SUN_NIGHT,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_WKDAY_AM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_WKDAY_PM,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_WKDAY_INTER,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		setStaticPhaseTiming(CSimPty::CAT_WKDAY_NIGHT,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME,CSimPty::NA_PHASETIME);
		//Init the vectors
		resetSplitPlanCtr(CSimPty::CAT_SAT_AM);
		resetSplitPlanCtr(CSimPty::CAT_SAT_PM);
		resetSplitPlanCtr(CSimPty::CAT_SAT_INTER);
		resetSplitPlanCtr(CSimPty::CAT_SAT_NIGHT);
		resetSplitPlanCtr(CSimPty::CAT_SUN_AM);
		resetSplitPlanCtr(CSimPty::CAT_SUN_PM);
		resetSplitPlanCtr(CSimPty::CAT_SUN_INTER);
		resetSplitPlanCtr(CSimPty::CAT_SUN_NIGHT);
		resetSplitPlanCtr(CSimPty::CAT_WKDAY_AM);
		resetSplitPlanCtr(CSimPty::CAT_WKDAY_PM);
		resetSplitPlanCtr(CSimPty::CAT_WKDAY_INTER);
		resetSplitPlanCtr(CSimPty::CAT_WKDAY_NIGHT);
		resetCumCycleLength(CSimPty::CAT_SAT_AM);
		resetCumCycleLength(CSimPty::CAT_SAT_PM);
		resetCumCycleLength(CSimPty::CAT_SAT_INTER);
		resetCumCycleLength(CSimPty::CAT_SAT_NIGHT);
		resetCumCycleLength(CSimPty::CAT_SUN_AM);
		resetCumCycleLength(CSimPty::CAT_SUN_PM);
		resetCumCycleLength(CSimPty::CAT_SUN_INTER);
		resetCumCycleLength(CSimPty::CAT_SUN_NIGHT);
		resetCumCycleLength(CSimPty::CAT_WKDAY_AM);
		resetCumCycleLength(CSimPty::CAT_WKDAY_PM);
		resetCumCycleLength(CSimPty::CAT_WKDAY_INTER);
		resetCumCycleLength(CSimPty::CAT_WKDAY_NIGHT);
		resetLinkPlanCtr(CSimPty::CAT_SAT_AM);
		resetLinkPlanCtr(CSimPty::CAT_SAT_PM);
		resetLinkPlanCtr(CSimPty::CAT_SAT_INTER);
		resetLinkPlanCtr(CSimPty::CAT_SAT_NIGHT);
		resetLinkPlanCtr(CSimPty::CAT_SUN_AM);
		resetLinkPlanCtr(CSimPty::CAT_SUN_PM);
		resetLinkPlanCtr(CSimPty::CAT_SUN_INTER);
		resetLinkPlanCtr(CSimPty::CAT_SUN_NIGHT);
		resetLinkPlanCtr(CSimPty::CAT_WKDAY_AM);
		resetLinkPlanCtr(CSimPty::CAT_WKDAY_PM);
		resetLinkPlanCtr(CSimPty::CAT_WKDAY_INTER);
		resetLinkPlanCtr(CSimPty::CAT_WKDAY_NIGHT);

		resetOffsetPlanCtr(CSimPty::CAT_SAT_AM);
		resetOffsetPlanCtr(CSimPty::CAT_SAT_PM);
		resetOffsetPlanCtr(CSimPty::CAT_SAT_INTER);
		resetOffsetPlanCtr(CSimPty::CAT_SAT_NIGHT);
		resetOffsetPlanCtr(CSimPty::CAT_SUN_AM);
		resetOffsetPlanCtr(CSimPty::CAT_SUN_PM);
		resetOffsetPlanCtr(CSimPty::CAT_SUN_INTER);
		resetOffsetPlanCtr(CSimPty::CAT_SUN_NIGHT);
		resetOffsetPlanCtr(CSimPty::CAT_WKDAY_AM);
		resetOffsetPlanCtr(CSimPty::CAT_WKDAY_PM);
		resetOffsetPlanCtr(CSimPty::CAT_WKDAY_INTER);
		resetOffsetPlanCtr(CSimPty::CAT_WKDAY_NIGHT);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","constructor",e.what());
		throw; //rethrow exception
	}
}

CGlideSite::~CGlideSite()
{
}

void CGlideSite::setSiteID(int newID){
	if(newID<CSimPty::NA_SITEID)
	{
		CString msg;
		msg.Format("CGlideSite: site_ID=%d out of range",newID);
		throw exception(msg);
	}
	else site_ID=newID;
}

void CGlideSite::setItptNodeID(int newID){
	if(newID<CSimPty::NA_NODEID)
	{
		CString msg;
		msg.Format("CGlideSite: itpt_NodeID=%d out of range",newID);
		throw exception(msg);
	}
	else itpt_NodeID=newID;
}

void CGlideSite::setAimsunNodeID(int newID){
	if(newID<CSimPty::NA_NODEID)
	{
		CString msg;
		msg.Format("CGlideSite: aimsun_NodeID=%d out of range",newID);
		throw exception(msg);
	}
	else aimsun_NodeID=newID;
}

void CGlideSite::setRegionName(CString newRC){
	if(newRC.GetLength()<0)
	{
		CString msg;
		msg.Format("CGlideSite: site=%d regionName=%s unknown",site_ID,newRC);
		throw exception(msg);
	}
	else regionName=newRC;
}

void CGlideSite::setSSNo(int newSS){
	if(newSS<CSimPty::NA_SSNO)
	{
		CString msg;
		msg.Format("CGlideSite: subsystemNo=%d out of range",newSS);
		throw exception(msg);
	}
	else subsystemNo=newSS;
}

void CGlideSite::setLPOffset(int newvalue){
	if(newvalue<CSimPty::NA_OFFSET)
	{
		CString msg;
		msg.Format("CGlideSite: LPOffset=%d out of range",newvalue);
		throw exception(msg);
	}
	else lp_Offset=newvalue;
}

void CGlideSite::addLPOffset(int newvalue){
	CString msg;
	if(newvalue<CSimPty::NA_OFFSET)
	{
		msg.Format("CGlideSite: LPOffset=%d out of range",newvalue);
		throw exception(msg);
	}
	else lp_Offset+=newvalue;
	if(lp_Offset<CSimPty::NA_OFFSET)
	{
		msg.Format("CGlideSite: LPOffset=%d out of range",lp_Offset);
		lp_Offset-=newvalue;
		throw exception(msg);
	}
}

void CGlideSite::setPPOffset(int newvalue){
	if(newvalue<CSimPty::NA_OFFSET)
	{
		CString msg;
		msg.Format("CGlideSite: PPOffset=%d out of range",newvalue);
		throw exception(msg);
	}
	else pp_Offset=newvalue;
}



void CGlideSite::setStaticOffsetValue(int dayCat,int newvalue){
	CString msg;
	if(newvalue<CSimPty::NA_OFFSET)
	{
		CString msg;
		msg.Format("CGlideSite: offset=%d out of range",newvalue);
		throw exception(msg);
	}
	else {
		if(dayCat==CSimPty::CAT_WKDAY_AM) wkdayAM_Offset=newvalue;
		else if(dayCat==CSimPty::CAT_WKDAY_INTER) wkdayInter_Offset=newvalue;
		else if(dayCat==CSimPty::CAT_WKDAY_PM) wkdayPM_Offset=newvalue;
		else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) wkdayNight_Offset=newvalue;

		else if(dayCat==CSimPty::CAT_SAT_AM) satAM_Offset=newvalue;
		else if(dayCat==CSimPty::CAT_SAT_INTER) satInter_Offset=newvalue;
		else if(dayCat==CSimPty::CAT_SAT_PM) satPM_Offset=newvalue;
		else if(dayCat==CSimPty::CAT_SAT_NIGHT) satNight_Offset=newvalue;

		else if(dayCat==CSimPty::CAT_SUN_AM) sunAM_Offset=newvalue;
		else if(dayCat==CSimPty::CAT_SUN_INTER) sunInter_Offset=newvalue;
		else if(dayCat==CSimPty::CAT_SUN_PM) sunPM_Offset=newvalue;
		else if(dayCat==CSimPty::CAT_SUN_NIGHT) sunNight_Offset=newvalue;
		else {
			msg.Format("Unknown cat=%d",dayCat);
			CLogger::writeLog(CLogger::DBG,"CGlideSite","setStaticOffsetValue",msg);
		}
	}
}//setStaticOffsetValue



void CGlideSite::setPhaseA(int newvalue){
	if(newvalue<CSimPty::MIN_PHASETIME || newvalue>CSimPty::MAX_PHASETIME)
	{
		CString msg;
		msg.Format("CGlideSite: Phase A=%d out of range",newvalue);
		throw exception(msg);
	}
	else pt_A=newvalue;
}

void CGlideSite::setPhaseB(int newvalue){
	if(newvalue<CSimPty::MIN_PHASETIME || newvalue>CSimPty::MAX_PHASETIME)
	{
		CString msg;
		msg.Format("CGlideSite: Phase B=%d out of range",newvalue);
		throw exception(msg);
	}
	else {
		pt_B=newvalue; 
	}
}

void CGlideSite::setPhaseC(int newvalue){
	if(newvalue<CSimPty::MIN_PHASETIME || newvalue>CSimPty::MAX_PHASETIME)
	{
		CString msg;
		msg.Format("CGlideSite: Phase C=%d out of range",newvalue);
		throw exception(msg);
	}
	else pt_C=newvalue;
}

void CGlideSite::setPhaseD(int newvalue){
	if(newvalue<CSimPty::MIN_PHASETIME || newvalue>CSimPty::MAX_PHASETIME)
	{
		CString msg;
		msg.Format("CGlideSite: Phase D=%d out of range",newvalue);
		throw exception(msg);
	}
	else pt_D=newvalue;
}

void CGlideSite::setPhaseE(int newvalue){
	if(newvalue<CSimPty::MIN_PHASETIME || newvalue>CSimPty::MAX_PHASETIME)
	{
		CString msg;
		msg.Format("CGlideSite: Phase E=%d out of range",newvalue);
		throw exception(msg);
	}
	else pt_E=newvalue;
}

void CGlideSite::setPhaseF(int newvalue){
	if(newvalue<CSimPty::MIN_PHASETIME || newvalue>CSimPty::MAX_PHASETIME)
	{
		CString msg;
		msg.Format("CGlideSite: Phase F=%d out of range",newvalue);
		throw exception(msg);
	}
	else pt_F=newvalue;
}

void CGlideSite::setPhaseG(int newvalue){
	if(newvalue<CSimPty::MIN_PHASETIME || newvalue>CSimPty::MAX_PHASETIME)
	{
		CString msg;
		msg.Format("CGlideSite: Phase G=%d out of range",newvalue);
		throw exception(msg);
	}
	else pt_G=newvalue;
}

int CGlideSite::getSiteID(){
	return site_ID;
}

int CGlideSite::getItptNodeID(){
	return itpt_NodeID;
}

int CGlideSite::getAimsunNodeID(){
	return aimsun_NodeID;
}

CString CGlideSite::getRegionName(){
	return regionName;
}

int CGlideSite::getSSNo(){
	return subsystemNo;
}

int CGlideSite::getLPOffset(){
	return lp_Offset;
}

int CGlideSite::getPPOffset(){
	return pp_Offset;
}

int CGlideSite::getStaticOffsetValue(int dayCat){
	CString msg;
	int offset=CSimPty::NA_OFFSET;
	if(dayCat==CSimPty::CAT_WKDAY_AM) offset=wkdayAM_Offset;
	else if(dayCat==CSimPty::CAT_WKDAY_INTER) offset=wkdayInter_Offset;
	else if(dayCat==CSimPty::CAT_WKDAY_PM) offset=wkdayPM_Offset;
	else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) offset=wkdayNight_Offset;

	else if(dayCat==CSimPty::CAT_SAT_AM) offset=satAM_Offset;
	else if(dayCat==CSimPty::CAT_SAT_INTER) offset=satInter_Offset;
	else if(dayCat==CSimPty::CAT_SAT_PM) offset=satPM_Offset;
	else if(dayCat==CSimPty::CAT_SAT_NIGHT) offset=satNight_Offset;

	else if(dayCat==CSimPty::CAT_SUN_AM) offset=sunAM_Offset;
	else if(dayCat==CSimPty::CAT_SUN_INTER) offset=sunInter_Offset;
	else if(dayCat==CSimPty::CAT_SUN_PM) offset=sunPM_Offset;
	else if(dayCat==CSimPty::CAT_SUN_NIGHT) offset=sunNight_Offset;
	else {
		msg.Format("Unknown cat=%d",dayCat);
		CLogger::writeLog(CLogger::DBG,"CGlideSite","getStaticOffsetValue",msg);
	}	
	return offset;
}//getStaticOffsetValue

int CGlideSite::getPhaseA(){
	//Debugging SimHo 20051114, cannot protect this way bcos haven't convert from bits to integer yet
//	if(pt_A<CSimPty::NA_PHASETIME) pt_A=CSimPty::NA_PHASETIME;
	return pt_A;
}

int CGlideSite::getPhaseB(){
//	if(pt_B<CSimPty::NA_PHASETIME) pt_B=CSimPty::NA_PHASETIME;
	return pt_B;
}

int CGlideSite::getPhaseC(){
//	if(pt_C<CSimPty::NA_PHASETIME) pt_C=CSimPty::NA_PHASETIME;
	return pt_C;
}

int CGlideSite::getPhaseD(){
//	if(pt_D<CSimPty::NA_PHASETIME) pt_D=CSimPty::NA_PHASETIME;
	return pt_D;
}

int CGlideSite::getPhaseE(){
//	if(pt_E<CSimPty::NA_PHASETIME) pt_E=CSimPty::NA_PHASETIME;
	return pt_E;
}

int CGlideSite::getPhaseF(){
//	if(pt_F<CSimPty::NA_PHASETIME) pt_F=CSimPty::NA_PHASETIME;
	return pt_F;
}

int CGlideSite::getPhaseG(){
//	if(pt_G<CSimPty::NA_PHASETIME) pt_G=CSimPty::NA_PHASETIME;
	return pt_G;
}


void CGlideSite::setStaticPhaseTiming(int dayCat,int ptA,int ptB,int ptC,int ptD,int ptE,int ptF,int ptG){
	CString msg;
	if(ptA<CSimPty::MIN_PHASETIME || ptA>CSimPty::MAX_PHASETIME){
		msg.Format("CGlideSite: ptA=out of range",ptA);
		throw exception(msg);
	}
	else if(ptB<CSimPty::MIN_PHASETIME || ptB>CSimPty::MAX_PHASETIME){
		msg.Format("CGlideSite: ptB=out of range",ptB);
		throw exception(msg);
	}
	else if(ptC<CSimPty::MIN_PHASETIME || ptC>CSimPty::MAX_PHASETIME){
		msg.Format("CGlideSite: ptC=out of range",ptC);
		throw exception(msg);
	}	
	else if(ptD<CSimPty::MIN_PHASETIME || ptD>CSimPty::MAX_PHASETIME){
		msg.Format("CGlideSite: ptD=out of range",ptD);
		throw exception(msg);
	}	
	else if(ptE<CSimPty::MIN_PHASETIME || ptE>CSimPty::MAX_PHASETIME){
		msg.Format("CGlideSite: ptE=out of range",ptE);
		throw exception(msg);
	}	
	else if(ptF<CSimPty::MIN_PHASETIME || ptF>CSimPty::MAX_PHASETIME){
		msg.Format("CGlideSite: ptF=out of range",ptF);
		throw exception(msg);
	}	
	else if(ptG<CSimPty::MIN_PHASETIME || ptG>CSimPty::MAX_PHASETIME){
		msg.Format("CGlideSite: ptG=out of range",ptG);
		throw exception(msg);
	}	
	else {
		if(dayCat==CSimPty::CAT_WKDAY_AM) {
			wkdayAM_pt.clear();
			wkdayAM_pt.push_back(ptA);
			wkdayAM_pt.push_back(ptB);
			wkdayAM_pt.push_back(ptC);
			wkdayAM_pt.push_back(ptD);
			wkdayAM_pt.push_back(ptE);
			wkdayAM_pt.push_back(ptF);
			wkdayAM_pt.push_back(ptG);
		}
		else if(dayCat==CSimPty::CAT_WKDAY_INTER){
			wkdayInter_pt.clear();
			wkdayInter_pt.push_back(ptA);
			wkdayInter_pt.push_back(ptB);
			wkdayInter_pt.push_back(ptC);
			wkdayInter_pt.push_back(ptD);
			wkdayInter_pt.push_back(ptE);
			wkdayInter_pt.push_back(ptF);
			wkdayInter_pt.push_back(ptG);
		}
		else if(dayCat==CSimPty::CAT_WKDAY_PM){
			wkdayPM_pt.clear();
			wkdayPM_pt.push_back(ptA);
			wkdayPM_pt.push_back(ptB);
			wkdayPM_pt.push_back(ptC);
			wkdayPM_pt.push_back(ptD);
			wkdayPM_pt.push_back(ptE);
			wkdayPM_pt.push_back(ptF);
			wkdayPM_pt.push_back(ptG);
		}
		else if(dayCat==CSimPty::CAT_WKDAY_NIGHT){
			wkdayNight_pt.clear();
			wkdayNight_pt.push_back(ptA);
			wkdayNight_pt.push_back(ptB);
			wkdayNight_pt.push_back(ptC);
			wkdayNight_pt.push_back(ptD);
			wkdayNight_pt.push_back(ptE);
			wkdayNight_pt.push_back(ptF);
			wkdayNight_pt.push_back(ptG);
		}

		else if(dayCat==CSimPty::CAT_SAT_AM){
			satAM_pt.clear();
			satAM_pt.push_back(ptA);
			satAM_pt.push_back(ptB);
			satAM_pt.push_back(ptC);
			satAM_pt.push_back(ptD);
			satAM_pt.push_back(ptE);
			satAM_pt.push_back(ptF);
			satAM_pt.push_back(ptG);
		}
		else if(dayCat==CSimPty::CAT_SAT_INTER){
			satInter_pt.clear();
			satInter_pt.push_back(ptA);
			satInter_pt.push_back(ptB);
			satInter_pt.push_back(ptC);
			satInter_pt.push_back(ptD);
			satInter_pt.push_back(ptE);
			satInter_pt.push_back(ptF);
			satInter_pt.push_back(ptG);
		}
		else if(dayCat==CSimPty::CAT_SAT_PM){
			satPM_pt.clear();
			satPM_pt.push_back(ptA);
			satPM_pt.push_back(ptB);
			satPM_pt.push_back(ptC);
			satPM_pt.push_back(ptD);
			satPM_pt.push_back(ptE);
			satPM_pt.push_back(ptF);
			satPM_pt.push_back(ptG);
		}
		else if(dayCat==CSimPty::CAT_SAT_NIGHT){
			satNight_pt.clear();
			satNight_pt.push_back(ptA);
			satNight_pt.push_back(ptB);
			satNight_pt.push_back(ptC);
			satNight_pt.push_back(ptD);
			satNight_pt.push_back(ptE);
			satNight_pt.push_back(ptF);
			satNight_pt.push_back(ptG);
		}

		else if(dayCat==CSimPty::CAT_SUN_AM){
			sunAM_pt.clear();
			sunAM_pt.push_back(ptA);
			sunAM_pt.push_back(ptB);
			sunAM_pt.push_back(ptC);
			sunAM_pt.push_back(ptD);
			sunAM_pt.push_back(ptE);
			sunAM_pt.push_back(ptF);
			sunAM_pt.push_back(ptG);
		}
		else if(dayCat==CSimPty::CAT_SUN_INTER){
			sunInter_pt.clear();
			sunInter_pt.push_back(ptA);
			sunInter_pt.push_back(ptB);
			sunInter_pt.push_back(ptC);
			sunInter_pt.push_back(ptD);
			sunInter_pt.push_back(ptE);
			sunInter_pt.push_back(ptF);
			sunInter_pt.push_back(ptG);
		}
		else if(dayCat==CSimPty::CAT_SUN_PM){
			sunPM_pt.clear();
			sunPM_pt.push_back(ptA);
			sunPM_pt.push_back(ptB);
			sunPM_pt.push_back(ptC);
			sunPM_pt.push_back(ptD);
			sunPM_pt.push_back(ptE);
			sunPM_pt.push_back(ptF);
			sunPM_pt.push_back(ptG);
		}
		else if(dayCat==CSimPty::CAT_SUN_NIGHT){
			sunNight_pt.clear();
			sunNight_pt.push_back(ptA);
			sunNight_pt.push_back(ptB);
			sunNight_pt.push_back(ptC);
			sunNight_pt.push_back(ptD);
			sunNight_pt.push_back(ptE);
			sunNight_pt.push_back(ptF);
			sunNight_pt.push_back(ptG);
		}
		else {
			msg.Format("Unknown cat=%d",dayCat);
			CLogger::writeLog(CLogger::DBG,"CGlideSite","setStaticOffsetValue",msg);
		}	
	}
}//setStaticPhaseTiming

int  CGlideSite::getStaticSignalPhaseTiming(int dayCat, int index){
	CString msg;
	int phaseTime=CSimPty::NA_PHASETIME;
	if(dayCat==CSimPty::CAT_WKDAY_AM) phaseTime=wkdayAM_pt.at(index);
	else if(dayCat==CSimPty::CAT_WKDAY_INTER) phaseTime=wkdayInter_pt.at(index);
	else if(dayCat==CSimPty::CAT_WKDAY_PM) phaseTime=wkdayPM_pt.at(index);
	else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) phaseTime=wkdayNight_pt.at(index);

	else if(dayCat==CSimPty::CAT_SAT_AM) phaseTime=satAM_pt.at(index);
	else if(dayCat==CSimPty::CAT_SAT_INTER) phaseTime=satInter_pt.at(index);
	else if(dayCat==CSimPty::CAT_SAT_PM) phaseTime=satPM_pt.at(index);
	else if(dayCat==CSimPty::CAT_SAT_NIGHT) phaseTime=satNight_pt.at(index);

	else if(dayCat==CSimPty::CAT_SUN_AM) phaseTime=sunAM_pt.at(index);
	else if(dayCat==CSimPty::CAT_SUN_INTER) phaseTime=sunInter_pt.at(index);
	else if(dayCat==CSimPty::CAT_SUN_PM) phaseTime=sunPM_pt.at(index);
	else if(dayCat==CSimPty::CAT_SUN_NIGHT) phaseTime=sunNight_pt.at(index);
	else {
		msg.Format("Unknown cat=%d",dayCat);
		CLogger::writeLog(CLogger::DBG,"CGlideSite","getStaticSignalPhaseTiming",msg);
	}	
	return phaseTime;
}//getStaticSignalPhaseTiming


void CGlideSite::printStaticSignalTimingSat(){
	CString msg;
	msg.Format(" Sat AM: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		satAM_pt.at(0),satAM_pt.at(1),satAM_pt.at(2),satAM_pt.at(3),
		satAM_pt.at(4),satAM_pt.at(5),satAM_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingSat",msg);
	msg.Format(" Sat Inter: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		satInter_pt.at(0),satInter_pt.at(1),satInter_pt.at(2),satInter_pt.at(3),
		satInter_pt.at(4),satInter_pt.at(5),satInter_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingSat",msg);
	msg.Format(" Sat PM: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		satPM_pt.at(0),satPM_pt.at(1),satPM_pt.at(2),satPM_pt.at(3),
		satPM_pt.at(4),satPM_pt.at(5),satPM_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingSat",msg);
	msg.Format(" Sat Night: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		satNight_pt.at(0),satNight_pt.at(1),satNight_pt.at(2),satNight_pt.at(3),
		satNight_pt.at(4),satNight_pt.at(5),satNight_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingSat",msg);

}//printStaticSignalTimingSat

void CGlideSite::printStaticSignalTimingSun(){
	CString msg;
	msg.Format(" Sun AM: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		sunAM_pt.at(0),sunAM_pt.at(1),sunAM_pt.at(2),sunAM_pt.at(3),
		sunAM_pt.at(4),sunAM_pt.at(5),sunAM_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingSun",msg);
	msg.Format(" Sun Inter: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		sunInter_pt.at(0),sunInter_pt.at(1),sunInter_pt.at(2),sunInter_pt.at(3),
		sunInter_pt.at(4),sunInter_pt.at(5),sunInter_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingSun",msg);
	msg.Format(" Sun PM: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		sunPM_pt.at(0),sunPM_pt.at(1),sunPM_pt.at(2),sunPM_pt.at(3),
		sunPM_pt.at(4),sunPM_pt.at(5),sunPM_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingSun",msg);
	msg.Format(" Sun Night: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		sunNight_pt.at(0),sunNight_pt.at(1),sunNight_pt.at(2),sunNight_pt.at(3),
		sunNight_pt.at(4),sunNight_pt.at(5),sunNight_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingSun",msg);
}//printStaticSignalTimingSun

void CGlideSite::printStaticSignalTimingWkday(){
	CString msg;
	msg.Format(" Wkday AM: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		wkdayAM_pt.at(0),wkdayAM_pt.at(1),wkdayAM_pt.at(2),wkdayAM_pt.at(3),
		wkdayAM_pt.at(4),wkdayAM_pt.at(5),wkdayAM_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingWkday",msg);
	msg.Format(" Wkday Inter: Site=%d, ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		site_ID,wkdayInter_pt.at(0),wkdayInter_pt.at(1),wkdayInter_pt.at(2),wkdayInter_pt.at(3),
		wkdayInter_pt.at(4),wkdayInter_pt.at(5),wkdayInter_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingWkday",msg);
	msg.Format(" Wkday PM: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		wkdayPM_pt.at(0),wkdayPM_pt.at(1),wkdayPM_pt.at(2),wkdayPM_pt.at(3),
		wkdayPM_pt.at(4),wkdayPM_pt.at(5),wkdayPM_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingWkday",msg);
	msg.Format(" Wkday Night: ptA=%d, ptB=%d, ptC=%d, ptD=%d, ptE=%d, ptF=%d, ptG=%d",
		wkdayNight_pt.at(0),wkdayNight_pt.at(1),wkdayNight_pt.at(2),wkdayNight_pt.at(3),
		wkdayNight_pt.at(4),wkdayNight_pt.at(5),wkdayNight_pt.at(6));
	CLogger::writeLog(CLogger::TEST,"CGlideSite","printStaticSignalTimingWkday",msg);
}//printStaticSignalTimingWkday

void CGlideSite::addCumCycleLength(int dayCat,int cycleLength){
	CString msg;
	try{
		if(cycleLength>0){
			if(dayCat==CSimPty::CAT_WKDAY_AM) cumCL_wkdayAM+=cycleLength;
			else if(dayCat==CSimPty::CAT_WKDAY_INTER) cumCL_wkdayInter+=cycleLength;
			else if(dayCat==CSimPty::CAT_WKDAY_PM) cumCL_wkdayPM+=cycleLength;
			else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) cumCL_wkdayNight+=cycleLength;

			else if(dayCat==CSimPty::CAT_SAT_AM) cumCL_satAM+=cycleLength;
			else if(dayCat==CSimPty::CAT_SAT_INTER) cumCL_satInter+=cycleLength;
			else if(dayCat==CSimPty::CAT_SAT_PM) cumCL_satPM+=cycleLength;
			else if(dayCat==CSimPty::CAT_SAT_NIGHT) cumCL_satNight+=cycleLength;

			else if(dayCat==CSimPty::CAT_SUN_AM) cumCL_sunAM+=cycleLength;
			else if(dayCat==CSimPty::CAT_SUN_INTER) cumCL_sunInter+=cycleLength;
			else if(dayCat==CSimPty::CAT_SUN_PM) cumCL_sunPM+=cycleLength;
			else if(dayCat==CSimPty::CAT_SUN_NIGHT) cumCL_sunNight+=cycleLength;
			else {
				msg.Format("Unknown cat=%d",dayCat);
				CLogger::writeLog(CLogger::WARN,"CGlideSite","addcumCL",msg);
			}
		}
		else{
			msg.Format("Unknown Cycle Length=%d",cycleLength);
			CLogger::writeLog(CLogger::WARN,"CGlideSite","addcumCL",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","addcumCL",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","addcumCL","Unknown exception");
	}
}//addcumCL

void CGlideSite::resetCumCycleLength(int dayCat){
	CString msg;
	try{
		if(dayCat==CSimPty::CAT_WKDAY_AM) cumCL_wkdayAM=0;
		else if(dayCat==CSimPty::CAT_WKDAY_INTER) cumCL_wkdayInter=0;
		else if(dayCat==CSimPty::CAT_WKDAY_PM) cumCL_wkdayPM=0;
		else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) cumCL_wkdayNight=0;

		else if(dayCat==CSimPty::CAT_SAT_AM) cumCL_satAM=0;
		else if(dayCat==CSimPty::CAT_SAT_INTER) cumCL_satInter=0;
		else if(dayCat==CSimPty::CAT_SAT_PM) cumCL_satPM=0;
		else if(dayCat==CSimPty::CAT_SAT_NIGHT) cumCL_satNight=0;

		else if(dayCat==CSimPty::CAT_SUN_AM) cumCL_sunAM=0;
		else if(dayCat==CSimPty::CAT_SUN_INTER) cumCL_sunInter=0;
		else if(dayCat==CSimPty::CAT_SUN_PM) cumCL_sunPM=0;
		else if(dayCat==CSimPty::CAT_SUN_NIGHT) cumCL_sunNight=0;
		else {
			msg.Format("Unknown cat=%d",dayCat);
			CLogger::writeLog(CLogger::DBG,"CGlideSite","resetCumCycleLength",msg);
		}	
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","resetCumCycleLength",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","resetCumCycleLength","Unknown exception");
	}
}//resetCumCycleLength

void CGlideSite::addSplitPlanCtr(int dayCat,int spID){
	CString msg;
	try{
		//spID can be 0,1,2,3,4. 
		if(spID<=MAXSPID){//protect against unknown SP ID
			if(dayCat==CSimPty::CAT_WKDAY_AM) ctrSP_wkdayAM[spID]+=1;
			else if(dayCat==CSimPty::CAT_WKDAY_INTER) ctrSP_wkdayInter[spID]+=1;
			else if(dayCat==CSimPty::CAT_WKDAY_PM) ctrSP_wkdayPM[spID]+=1;
			else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) ctrSP_wkdayNight[spID]+=1;

			else if(dayCat==CSimPty::CAT_SAT_AM) ctrSP_satAM[spID]+=1;
			else if(dayCat==CSimPty::CAT_SAT_INTER) ctrSP_satInter[spID]+=1;
			else if(dayCat==CSimPty::CAT_SAT_PM) ctrSP_satPM[spID]+=1;
			else if(dayCat==CSimPty::CAT_SAT_NIGHT) ctrSP_satNight[spID]+=1;

			else if(dayCat==CSimPty::CAT_SUN_AM) ctrSP_sunAM[spID]+=1;
			else if(dayCat==CSimPty::CAT_SUN_INTER) ctrSP_sunInter[spID]+=1;
			else if(dayCat==CSimPty::CAT_SUN_PM) ctrSP_sunPM[spID]+=1;
			else if(dayCat==CSimPty::CAT_SUN_NIGHT) ctrSP_sunNight[spID]+=1;
			else {
				msg.Format("Unknown cat=%d",dayCat);
				CLogger::writeLog(CLogger::WARN,"CGlideSite","addSplitPlanCtr",msg);
			}
		}
		else{
			msg.Format("Unknown SP ID=%d",spID);
			CLogger::writeLog(CLogger::WARN,"CGlideSite","addSplitPlanCtr",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","addSplitPlanCtr",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","addSplitPlanCtr","Unknown exception");
	}
}//addSplitPlanCtr

void CGlideSite::addLinkPlanCtr(int dayCat,int lpID){
	CString msg;
	try{
		//spID can be 0,1,2,3,4. 
		if(lpID<=MAXLPID){//protect against unknown SP ID
			if(dayCat==CSimPty::CAT_WKDAY_AM) ctrLP_wkdayAM[lpID]+=1;
			else if(dayCat==CSimPty::CAT_WKDAY_INTER) ctrLP_wkdayInter[lpID]+=1;
			else if(dayCat==CSimPty::CAT_WKDAY_PM) ctrLP_wkdayPM[lpID]+=1;
			else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) ctrLP_wkdayNight[lpID]+=1;

			else if(dayCat==CSimPty::CAT_SAT_AM) ctrLP_satAM[lpID]+=1;
			else if(dayCat==CSimPty::CAT_SAT_INTER) ctrLP_satInter[lpID]+=1;
			else if(dayCat==CSimPty::CAT_SAT_PM) ctrLP_satPM[lpID]+=1;
			else if(dayCat==CSimPty::CAT_SAT_NIGHT) ctrLP_satNight[lpID]+=1;

			else if(dayCat==CSimPty::CAT_SUN_AM) ctrLP_sunAM[lpID]+=1;
			else if(dayCat==CSimPty::CAT_SUN_INTER) ctrLP_sunInter[lpID]+=1;
			else if(dayCat==CSimPty::CAT_SUN_PM) ctrLP_sunPM[lpID]+=1;
			else if(dayCat==CSimPty::CAT_SUN_NIGHT) ctrLP_sunNight[lpID]+=1;
			else {
				msg.Format("Unknown cat=%d",dayCat);
				CLogger::writeLog(CLogger::WARN,"CGlideSite","addLinkPlanCtr",msg);
			}
		}
		else{
			msg.Format("Unknown LP ID=%d",lpID);
			CLogger::writeLog(CLogger::WARN,"CGlideSite","addLinkPlanCtr",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","addLinkPlanCtr",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","addLinkPlanCtr","Unknown exception");
	}
}//addLinkPlanCtr

void CGlideSite::addOffsetPlanCtr(int dayCat,int opID){
	CString msg;
	try{
		//spID can be 0,1,2,3,4. 
		if(opID<=MAXOPID){//protect against unknown SP ID
			if(dayCat==CSimPty::CAT_WKDAY_AM) ctrOP_wkdayAM[opID]+=1;
			else if(dayCat==CSimPty::CAT_WKDAY_INTER) ctrOP_wkdayInter[opID]+=1;
			else if(dayCat==CSimPty::CAT_WKDAY_PM) ctrOP_wkdayPM[opID]+=1;
			else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) ctrOP_wkdayNight[opID]+=1;

			else if(dayCat==CSimPty::CAT_SAT_AM) ctrOP_satAM[opID]+=1;
			else if(dayCat==CSimPty::CAT_SAT_INTER) ctrOP_satInter[opID]+=1;
			else if(dayCat==CSimPty::CAT_SAT_PM) ctrOP_satPM[opID]+=1;
			else if(dayCat==CSimPty::CAT_SAT_NIGHT) ctrOP_satNight[opID]+=1;

			else if(dayCat==CSimPty::CAT_SUN_AM) ctrOP_sunAM[opID]+=1;
			else if(dayCat==CSimPty::CAT_SUN_INTER) ctrOP_sunInter[opID]+=1;
			else if(dayCat==CSimPty::CAT_SUN_PM) ctrOP_sunPM[opID]+=1;
			else if(dayCat==CSimPty::CAT_SUN_NIGHT) ctrOP_sunNight[opID]+=1;
			else {
				msg.Format("Unknown cat=%d",dayCat);
				CLogger::writeLog(CLogger::WARN,"CGlideSite","addOffsetPlanCtr",msg);
			}
		}
		else{
			msg.Format("Unknown OP ID=%d",opID);
			CLogger::writeLog(CLogger::WARN,"CGlideSite","addOffsetPlanCtr",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","addOffsetPlanCtr",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","addOffsetPlanCtr","Unknown exception");
	}
}//addOffsetPlanCtr

int CGlideSite::computeMostFrequentSPID(int dayCat){
	CString msg;
	int maxCtr=0;
	int mostFrequentSPID=0;
	try{
		//spID can be 0,1,2,3,4.  
		if(dayCat==CSimPty::CAT_WKDAY_AM) {
			for(int s=0;s<ctrSP_wkdayAM.size();s++){
//				msg.Format("SP ID=%d, ctr=%d, maxCtr=%d, MostFrequentSPID=%d",s,ctrSP_wkdayAM[s],maxCtr,mostFrequentSPID);
//				CLogger::writeLog(CLogger::DBG,"CGlideSite","computeMostFrequentSPID",msg);
				if(ctrSP_wkdayAM[s]>maxCtr){
					maxCtr=ctrSP_wkdayAM[s];
					mostFrequentSPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_INTER) {
			for(int s=0;s<ctrSP_wkdayInter.size();s++){
				if(ctrSP_wkdayInter[s]>maxCtr){
					maxCtr=ctrSP_wkdayInter[s];
					mostFrequentSPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_PM) {
			for(int s=0;s<ctrSP_wkdayPM.size();s++){
				if(ctrSP_wkdayPM[s]>maxCtr){
					maxCtr=ctrSP_wkdayPM[s];
					mostFrequentSPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) {
			for(int s=0;s<ctrSP_wkdayNight.size();s++){
				if(ctrSP_wkdayNight[s]>maxCtr){
					maxCtr=ctrSP_wkdayNight[s];
					mostFrequentSPID=s;
				}
			}
		}

		else if(dayCat==CSimPty::CAT_SAT_AM) {
			for(int s=0;s<ctrSP_satAM.size();s++){
				if(ctrSP_satAM[s]>maxCtr){
					maxCtr=ctrSP_satAM[s];
					mostFrequentSPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_INTER) {
			for(int s=0;s<ctrSP_satInter.size();s++){
				if(ctrSP_satInter[s]>maxCtr){
					maxCtr=ctrSP_satInter[s];
					mostFrequentSPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_PM) {
			for(int s=0;s<ctrSP_satPM.size();s++){
				if(ctrSP_satPM[s]>maxCtr){
					maxCtr=ctrSP_satPM[s];
					mostFrequentSPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_NIGHT) {
			for(int s=0;s<ctrSP_satNight.size();s++){
				if(ctrSP_satNight[s]>maxCtr){
					maxCtr=ctrSP_satNight[s];
					mostFrequentSPID=s;
				}
			}
		}

		else if(dayCat==CSimPty::CAT_SUN_AM) {
			for(int s=0;s<ctrSP_sunAM.size();s++){
				if(ctrSP_sunAM[s]>maxCtr){
					maxCtr=ctrSP_sunAM[s];
					mostFrequentSPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_INTER) {
			for(int s=0;s<ctrSP_sunInter.size();s++){
				if(ctrSP_sunInter[s]>maxCtr){
					maxCtr=ctrSP_sunInter[s];
					mostFrequentSPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_PM) {
			for(int s=0;s<ctrSP_sunPM.size();s++){
				if(ctrSP_sunPM[s]>maxCtr){
					maxCtr=ctrSP_sunPM[s];
					mostFrequentSPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_NIGHT) {
			for(int s=0;s<ctrSP_sunNight.size();s++){
				if(ctrSP_sunNight[s]>maxCtr){
					maxCtr=ctrSP_sunNight[s];
					mostFrequentSPID=s;
				}
			}
		}
		else {
			msg.Format("Unknown cat=%d",dayCat);
			CLogger::writeLog(CLogger::DBG,"CGlideSite","computeMostFrequentSPID",msg);
		}
		msg.Format("maxCtr=%d, MostFrequentSPID=%d",maxCtr,mostFrequentSPID);
		CLogger::writeLog(CLogger::TEST,"CGlideSite","computeMostFrequentSPID",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","computeMostFrequentSPID",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","computeMostFrequentSPID","Unknown exception");
	}
	return mostFrequentSPID;
}//computeMostFrequentSPID

int CGlideSite::computeMostFrequentLPID(int dayCat){
	CString msg;
	int maxCtr=0;
	int mostFrequentLPID=0;
	try{
		//LPID can be 0,1,2,3,4.  
		if(dayCat==CSimPty::CAT_WKDAY_AM) {
			for(int s=0;s<ctrLP_wkdayAM.size();s++){
//				msg.Format("LP ID=%d, ctr=%d, maxCtr=%d, MostFrequentLPID=%d",s,ctrLP_wkdayAM[s],maxCtr,mostFrequentLPID);
//				CLogger::writeLog(CLogger::DBG,"CGlideSite","computeMostFrequentLPID",msg);
				if(ctrLP_wkdayAM[s]>maxCtr){
					maxCtr=ctrLP_wkdayAM[s];
					mostFrequentLPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_INTER) {
			for(int s=0;s<ctrLP_wkdayInter.size();s++){
				if(ctrLP_wkdayInter[s]>maxCtr){
					maxCtr=ctrLP_wkdayInter[s];
					mostFrequentLPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_PM) {
			for(int s=0;s<ctrLP_wkdayPM.size();s++){
				if(ctrLP_wkdayPM[s]>maxCtr){
					maxCtr=ctrLP_wkdayPM[s];
					mostFrequentLPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) {
			for(int s=0;s<ctrLP_wkdayNight.size();s++){
				if(ctrLP_wkdayNight[s]>maxCtr){
					maxCtr=ctrLP_wkdayNight[s];
					mostFrequentLPID=s;
				}
			}
		}

		else if(dayCat==CSimPty::CAT_SAT_AM) {
			for(int s=0;s<ctrLP_satAM.size();s++){
				if(ctrLP_satAM[s]>maxCtr){
					maxCtr=ctrLP_satAM[s];
					mostFrequentLPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_INTER) {
			for(int s=0;s<ctrLP_satInter.size();s++){
				if(ctrLP_satInter[s]>maxCtr){
					maxCtr=ctrLP_satInter[s];
					mostFrequentLPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_PM) {
			for(int s=0;s<ctrLP_satPM.size();s++){
				if(ctrLP_satPM[s]>maxCtr){
					maxCtr=ctrLP_satPM[s];
					mostFrequentLPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_NIGHT) {
			for(int s=0;s<ctrLP_satNight.size();s++){
				if(ctrLP_satNight[s]>maxCtr){
					maxCtr=ctrLP_satNight[s];
					mostFrequentLPID=s;
				}
			}
		}

		else if(dayCat==CSimPty::CAT_SUN_AM) {
			for(int s=0;s<ctrLP_sunAM.size();s++){
				if(ctrLP_sunAM[s]>maxCtr){
					maxCtr=ctrLP_sunAM[s];
					mostFrequentLPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_INTER) {
			for(int s=0;s<ctrLP_sunInter.size();s++){
				if(ctrLP_sunInter[s]>maxCtr){
					maxCtr=ctrLP_sunInter[s];
					mostFrequentLPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_PM) {
			for(int s=0;s<ctrLP_sunPM.size();s++){
				if(ctrLP_sunPM[s]>maxCtr){
					maxCtr=ctrLP_sunPM[s];
					mostFrequentLPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_NIGHT) {
			for(int s=0;s<ctrLP_sunNight.size();s++){
				if(ctrLP_sunNight[s]>maxCtr){
					maxCtr=ctrLP_sunNight[s];
					mostFrequentLPID=s;
				}
			}
		}
		else {
			msg.Format("Unknown cat=%d",dayCat);
			CLogger::writeLog(CLogger::DBG,"CGlideSite","computeMostFrequentLPID",msg);
		}
		msg.Format("maxCtr=%d, MostFrequentLPID=%d",maxCtr,mostFrequentLPID);
		CLogger::writeLog(CLogger::TEST,"CGlideSite","computeMostFrequentLPID",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","computeMostFrequentLPID",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","computeMostFrequentLPID","Unknown exception");
	}
	return mostFrequentLPID;
}//computeMostFrequentLPID

int CGlideSite::computeMostFrequentOPID(int dayCat){
	CString msg;
	int maxCtr=0;
	int mostFrequentOPID=0;
	try{
		//OPID can be 0,1,2,3,4.  
		if(dayCat==CSimPty::CAT_WKDAY_AM) {
			for(int s=0;s<ctrOP_wkdayAM.size();s++){
//				msg.Format("OP ID=%d, ctr=%d, maxCtr=%d, MostFrequentOPID=%d",s,ctrOP_wkdayAM[s],maxCtr,mostFrequentOPID);
//				CLogger::writeLog(CLogger::DBG,"CGlideSite","computeMostFrequentOPID",msg);
				if(ctrOP_wkdayAM[s]>maxCtr){
					maxCtr=ctrOP_wkdayAM[s];
					mostFrequentOPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_INTER) {
			for(int s=0;s<ctrOP_wkdayInter.size();s++){
				if(ctrOP_wkdayInter[s]>maxCtr){
					maxCtr=ctrOP_wkdayInter[s];
					mostFrequentOPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_PM) {
			for(int s=0;s<ctrOP_wkdayPM.size();s++){
				if(ctrOP_wkdayPM[s]>maxCtr){
					maxCtr=ctrOP_wkdayPM[s];
					mostFrequentOPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) {
			for(int s=0;s<ctrOP_wkdayNight.size();s++){
				if(ctrOP_wkdayNight[s]>maxCtr){
					maxCtr=ctrOP_wkdayNight[s];
					mostFrequentOPID=s;
				}
			}
		}

		else if(dayCat==CSimPty::CAT_SAT_AM) {
			for(int s=0;s<ctrOP_satAM.size();s++){
				if(ctrOP_satAM[s]>maxCtr){
					maxCtr=ctrOP_satAM[s];
					mostFrequentOPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_INTER) {
			for(int s=0;s<ctrOP_satInter.size();s++){
				if(ctrOP_satInter[s]>maxCtr){
					maxCtr=ctrOP_satInter[s];
					mostFrequentOPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_PM) {
			for(int s=0;s<ctrOP_satPM.size();s++){
				if(ctrOP_satPM[s]>maxCtr){
					maxCtr=ctrOP_satPM[s];
					mostFrequentOPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_NIGHT) {
			for(int s=0;s<ctrOP_satNight.size();s++){
				if(ctrOP_satNight[s]>maxCtr){
					maxCtr=ctrOP_satNight[s];
					mostFrequentOPID=s;
				}
			}
		}

		else if(dayCat==CSimPty::CAT_SUN_AM) {
			for(int s=0;s<ctrOP_sunAM.size();s++){
				if(ctrOP_sunAM[s]>maxCtr){
					maxCtr=ctrOP_sunAM[s];
					mostFrequentOPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_INTER) {
			for(int s=0;s<ctrOP_sunInter.size();s++){
				if(ctrOP_sunInter[s]>maxCtr){
					maxCtr=ctrOP_sunInter[s];
					mostFrequentOPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_PM) {
			for(int s=0;s<ctrOP_sunPM.size();s++){
				if(ctrOP_sunPM[s]>maxCtr){
					maxCtr=ctrOP_sunPM[s];
					mostFrequentOPID=s;
				}
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_NIGHT) {
			for(int s=0;s<ctrOP_sunNight.size();s++){
				if(ctrOP_sunNight[s]>maxCtr){
					maxCtr=ctrOP_sunNight[s];
					mostFrequentOPID=s;
				}
			}
		}
		else {
			msg.Format("Unknown cat=%d",dayCat);
			CLogger::writeLog(CLogger::DBG,"CGlideSite","computeMostFrequentOPID",msg);
		}
		msg.Format("maxCtr=%d, MostFrequentOPID=%d",maxCtr,mostFrequentOPID);
		CLogger::writeLog(CLogger::TEST,"CGlideSite","computeMostFrequentOPID",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","computeMostFrequentOPID",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","computeMostFrequentOPID","Unknown exception");
	}
	return mostFrequentOPID;
}//computeMostFrequentOPID

int CGlideSite::computeAveCycleLength(int dayCat){
	CString msg;
	int totalCtr=0;
	int aveCL=0;
	try{
		//spID can be 0,1,2,3,4.  
		if(dayCat==CSimPty::CAT_WKDAY_AM) {
			for(int s=0;s<ctrSP_wkdayAM.size();s++){
				totalCtr+=ctrSP_wkdayAM[s];
			}
			if(totalCtr>0) aveCL=cumCL_wkdayAM/totalCtr;
		}
		else if(dayCat==CSimPty::CAT_WKDAY_INTER) {
			for(int s=0;s<ctrSP_wkdayInter.size();s++){
				totalCtr+=ctrSP_wkdayInter[s];
			}
			if(totalCtr>0) aveCL=cumCL_wkdayInter/totalCtr;
		}
		else if(dayCat==CSimPty::CAT_WKDAY_PM) {
			for(int s=0;s<ctrSP_wkdayPM.size();s++){
				totalCtr+=ctrSP_wkdayPM[s];
			}
			if(totalCtr>0) aveCL=cumCL_wkdayPM/totalCtr;
		}
		else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) {
			for(int s=0;s<ctrSP_wkdayNight.size();s++){
				totalCtr+=ctrSP_wkdayNight[s];
			}
			if(totalCtr>0) aveCL=cumCL_wkdayNight/totalCtr;
		}

		else if(dayCat==CSimPty::CAT_SAT_AM) {
			for(int s=0;s<ctrSP_satAM.size();s++){
				totalCtr+=ctrSP_satAM[s];
			}
			if(totalCtr>0) aveCL=cumCL_satAM/totalCtr;
		}
		else if(dayCat==CSimPty::CAT_SAT_INTER) {
			for(int s=0;s<ctrSP_satInter.size();s++){
				totalCtr+=ctrSP_satInter[s];
			}
			if(totalCtr>0) aveCL=cumCL_satInter/totalCtr;
		}
		else if(dayCat==CSimPty::CAT_SAT_PM) {
			for(int s=0;s<ctrSP_satPM.size();s++){
				totalCtr+=ctrSP_satPM[s];
			}
			if(totalCtr>0) aveCL=cumCL_satPM/totalCtr;
		}
		else if(dayCat==CSimPty::CAT_SAT_NIGHT) {
			for(int s=0;s<ctrSP_satNight.size();s++){
				totalCtr+=ctrSP_satNight[s];
			}
			if(totalCtr>0) aveCL=cumCL_satNight/totalCtr;
		}

		else if(dayCat==CSimPty::CAT_SUN_AM) {
			for(int s=0;s<ctrSP_sunAM.size();s++){
				totalCtr+=ctrSP_sunAM[s];
			}
			if(totalCtr>0) aveCL=cumCL_sunAM/totalCtr;
		}
		else if(dayCat==CSimPty::CAT_SUN_INTER) {
			for(int s=0;s<ctrSP_sunInter.size();s++){
				totalCtr+=ctrSP_sunInter[s];
			}
			if(totalCtr>0) aveCL=cumCL_sunInter/totalCtr;
		}
		else if(dayCat==CSimPty::CAT_SUN_PM) {
			for(int s=0;s<ctrSP_sunPM.size();s++){
				totalCtr+=ctrSP_sunPM[s];
			}
			if(totalCtr>0) aveCL=cumCL_sunPM/totalCtr;
		}
		else if(dayCat==CSimPty::CAT_SUN_NIGHT) {
			for(int s=0;s<ctrSP_sunNight.size();s++){
				totalCtr+=ctrSP_sunNight[s];
			}
			if(totalCtr>0) aveCL=cumCL_sunNight/totalCtr;
		}
		else {
			msg.Format("Unknown cat=%d",dayCat);
			CLogger::writeLog(CLogger::DBG,"CGlideSite","computeAveCycleLength",msg);
		}
		msg.Format("SiteID=%d, dayCat=%d, totalCtr=%d, aveCL=%d",site_ID,dayCat,totalCtr,aveCL);
		CLogger::writeLog(CLogger::DBG,"CGlideSite","computeAveCycleLength",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","computeAveCycleLength",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","computeAveCycleLength","Unknown exception");
	}
	return aveCL;
}//computeAveCycleLength


void CGlideSite::resetSplitPlanCtr(int dayCat){
	CString msg;
	try{
		//spID can be 0,1,2,3,4.  
		if(dayCat==CSimPty::CAT_WKDAY_AM) 	{	//Init the vectors
			ctrSP_wkdayAM.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_wkdayAM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_INTER)	{	//Init the vectors
			ctrSP_wkdayInter.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_wkdayInter.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_PM)	{	//Init the vectors
			ctrSP_wkdayPM.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_wkdayPM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) 	{	//Init the vectors
			ctrSP_wkdayNight.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_wkdayNight.push_back(0);
			}
		}

		else if(dayCat==CSimPty::CAT_SAT_AM)	{	//Init the vectors
			ctrSP_satAM.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_satAM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_INTER)	{	//Init the vectors
			ctrSP_satInter.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_satInter.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_PM) 	{	//Init the vectors
			ctrSP_satPM.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_satPM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_NIGHT) 	{	//Init the vectors
			ctrSP_satNight.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_satNight.push_back(0);
			}
		}

		else if(dayCat==CSimPty::CAT_SUN_AM)	{	//Init the vectors
			ctrSP_sunAM.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_sunAM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_INTER) 	{	//Init the vectors
			ctrSP_sunInter.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_sunInter.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_PM) 	{	//Init the vectors
			ctrSP_sunPM.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_sunPM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_NIGHT) 	{	//Init the vectors
			ctrSP_sunNight.clear();
			for(int i=0;i<=MAXSPID;i++){
				ctrSP_sunNight.push_back(0);
			}
		}
		else {
			msg.Format("Unknown cat=%d",dayCat);
			CLogger::writeLog(CLogger::DBG,"CGlideSite","resetSplitPlanCtr",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","resetSplitPlanCtr",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","resetSplitPlanCtr","Unknown exception");
	}
}//resetSplitPlanCtr

void CGlideSite::resetLinkPlanCtr(int dayCat){
	CString msg;
	try{
		//spID can be 0,1,2,3,4.  
		if(dayCat==CSimPty::CAT_WKDAY_AM) 	{	//Init the vectors
			ctrLP_wkdayAM.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_wkdayAM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_INTER)	{	//Init the vectors
			ctrLP_wkdayInter.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_wkdayInter.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_PM)	{	//Init the vectors
			ctrLP_wkdayPM.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_wkdayPM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) 	{	//Init the vectors
			ctrLP_wkdayNight.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_wkdayNight.push_back(0);
			}
		}

		else if(dayCat==CSimPty::CAT_SAT_AM)	{	//Init the vectors
			ctrLP_satAM.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_satAM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_INTER)	{	//Init the vectors
			ctrLP_satInter.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_satInter.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_PM) 	{	//Init the vectors
			ctrLP_satPM.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_satPM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_NIGHT) 	{	//Init the vectors
			ctrLP_satNight.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_satNight.push_back(0);
			}
		}

		else if(dayCat==CSimPty::CAT_SUN_AM)	{	//Init the vectors
			ctrLP_sunAM.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_sunAM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_INTER) 	{	//Init the vectors
			ctrLP_sunInter.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_sunInter.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_PM) 	{	//Init the vectors
			ctrLP_sunPM.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_sunPM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_NIGHT) 	{	//Init the vectors
			ctrLP_sunNight.clear();
			for(int i=0;i<=MAXLPID;i++){
				ctrLP_sunNight.push_back(0);
			}
		}
		else {
			msg.Format("Unknown cat=%d",dayCat);
			CLogger::writeLog(CLogger::DBG,"CGlideSite","resetLinkPlanCtr",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","resetLinkPlanCtr",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","resetLinkPlanCtr","Unknown exception");
	}
}//resetLinkPlanCtr

void CGlideSite::resetOffsetPlanCtr(int dayCat){
	CString msg;
	try{
		//spID can be 0,1,2,3,4.  
		if(dayCat==CSimPty::CAT_WKDAY_AM) 	{	//Init the vectors
			ctrOP_wkdayAM.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_wkdayAM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_INTER)	{	//Init the vectors
			ctrOP_wkdayInter.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_wkdayInter.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_PM)	{	//Init the vectors
			ctrOP_wkdayPM.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_wkdayPM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_WKDAY_NIGHT) 	{	//Init the vectors
			ctrOP_wkdayNight.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_wkdayNight.push_back(0);
			}
		}

		else if(dayCat==CSimPty::CAT_SAT_AM)	{	//Init the vectors
			ctrOP_satAM.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_satAM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_INTER)	{	//Init the vectors
			ctrOP_satInter.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_satInter.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_PM) 	{	//Init the vectors
			ctrOP_satPM.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_satPM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SAT_NIGHT) 	{	//Init the vectors
			ctrOP_satNight.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_satNight.push_back(0);
			}
		}

		else if(dayCat==CSimPty::CAT_SUN_AM)	{	//Init the vectors
			ctrOP_sunAM.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_sunAM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_INTER) 	{	//Init the vectors
			ctrOP_sunInter.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_sunInter.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_PM) 	{	//Init the vectors
			ctrOP_sunPM.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_sunPM.push_back(0);
			}
		}
		else if(dayCat==CSimPty::CAT_SUN_NIGHT) 	{	//Init the vectors
			ctrOP_sunNight.clear();
			for(int i=0;i<=MAXOPID;i++){
				ctrOP_sunNight.push_back(0);
			}
		}
		else {
			msg.Format("Unknown cat=%d",dayCat);
			CLogger::writeLog(CLogger::DBG,"CGlideSite","resetOffsetPlanCtr",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","resetOffsetPlanCtr",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CGlideSite","resetOffsetPlanCtr","Unknown exception");
	}
}//resetOffsetPlanCtr


