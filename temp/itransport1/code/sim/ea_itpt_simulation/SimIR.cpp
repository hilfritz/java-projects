// SimIR.cpp: implementation of the CSimIR class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "SimIR.h"
#include "SimPty.h"
#include <exception>
#include "Math.h"
#include <vector>

using std::vector;

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

//Empty Constructor
CSimIR::CSimIR()
{

}//end empty constructor

CSimIR::~CSimIR()
{

}

//Constructor with structSIMIR
CSimIR::CSimIR(const itransport::structSIMIR& _inc)
{
	try{
		setIRID(_inc.id);
		setCongtEndTime(_inc.congt_edt_date);
		setCongtStartTime(_inc.congt_sdt_date);
		setCongtStatus(_inc.congt_status);
		setVeriState(_inc.veri_state);
		setDnNodeID(_inc.dn_node_id);
		setDnPoint(_inc.dn_point);
		setEndTime(_inc.edt_date);
		setLaneBlockage(_inc.lane_blockage);
		setQEndPoint(_inc.q_end_point);
		setStartTime(_inc.sdt_date);
		setTimeOfRemoval(_inc.time_of_removal);
		setType(_inc.type);
		setTypeDetail(_inc.type_detail);
		setUpNodeID(_inc.up_node_id);
		setUpPoint(_inc.up_point);
		setVisibility(_inc.visibility);
		setLocCode(_inc.loc_code);
		setLocType(_inc.loc_type);
		setRoadname(_inc.road_name);
		//Added Sim Ho 20050331
		setDir(_inc.dir);
		setLocDetail(_inc.loc_detail);
		setCause(_inc.cause);
		//IMPORTANT - note that disttoupnode, dnlinkid, uplink, and length are not set yet.  need to be explicitly set
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimIR","constructor",e.what());
		throw; //rethrow exception
	}
}//end construction with structSIMIR

void CSimIR::setIRID(CORBA::Long newIRID)
{
	if(newIRID<CSimPty::NA_IRID || newIRID>CSimPty::MAX_IRID)
	{
		CString msg;
		msg.Format("IR_ID=%ld out of range",newIRID);
		throw exception(msg);
	}
	else IR_ID=newIRID;
}

void CSimIR::setCause(CORBA::Long newIRID)
{
	if(newIRID<CSimPty::NA_IRID || newIRID>CSimPty::MAX_IRID)
	{
		CString msg;
		msg.Format("CAUSE=%ld out of range",newIRID);
		throw exception(msg);
	}
	else CAUSE=newIRID;
}

void CSimIR::setCongtEndTime(CORBA::LongLong newTime)
{
	if(newTime<CSimPty::NA_TIME)
	{
		CString msg;
		msg.Format("CONGT_END_TIME=%ld out of range",newTime);
		throw exception(msg);
	}
	else CONGT_END_TIME=CTime(newTime/1000);
}

void CSimIR::setCongtStartTime(CORBA::LongLong newTime)
{
	if(newTime<CSimPty::NA_TIME)
	{
		CString msg;
		msg.Format("CONGT_START_TIME=%ld out of range",newTime);
		throw exception(msg);
	}
	else CONGT_START_TIME=CTime(newTime/1000);
}

void CSimIR::setCongtStartCTime(CTime newTime)
{
	if(newTime<CSimPty::NA_IR_CTIME){
		CString msg;
		msg.Format("CONGT_START_TIME=%s out of range",newTime.Format("%d/%m/%Y %H:%M:%S"));
		throw exception(msg);
	}
	else{
		CONGT_START_TIME=newTime;
	}
}

void CSimIR::setCongtEndCTime(CTime newTime)
{
	if(newTime<CSimPty::NA_IR_CTIME){
		CString msg;
		msg.Format("CONGT_END_TIME=%s out of range",newTime.Format("%d/%m/%Y %H:%M:%S"));
		throw exception(msg);
	}
	else{
		CONGT_END_TIME=newTime;
	}
}

void CSimIR::setCongtStatus(CORBA::Octet newStatus)
{
	if(newStatus>=255)//negative value
		CONGT_STATUS=newStatus-256; //IMPORTANT - octet unable to take care of negative values
	else
		CONGT_STATUS=newStatus;
	if(CONGT_STATUS!=CSimPty::IR_CONGT_NO && CONGT_STATUS!=CSimPty::IR_CONGT_YES)
	{
		CString msg;
		msg.Format("CONGT_STATUS=%d out of range",CONGT_STATUS);
		throw exception(msg);
	}
}

void CSimIR::setCongtStatus(int newStatus)
{
	if(newStatus!=CSimPty::IR_CONGT_NO && newStatus!=CSimPty::IR_CONGT_YES)
	{
		CString msg;
		msg.Format("CONGT_STATUS=%d out of range",newStatus);
		throw exception(msg);
	}
	else{
		CONGT_STATUS=newStatus;
	}
}

void CSimIR::setVeriState(CORBA::Octet newState)
{
	if(newState>=255)//negative value
		VERISTATE=newState-256; //IMPORTANT - octet unable to take care of negative values
	else
		VERISTATE=newState;
	if(VERISTATE!=CSimPty::IR_VERI_CONFIRM && VERISTATE!=CSimPty::IR_VERI_PROGRESS && VERISTATE!=CSimPty::IR_VERI_OVER)
	{
		CString msg;
		msg.Format("VERISTATE=%d out of range",VERISTATE);
		throw exception(msg);
	}
}

void CSimIR::setVeriState(int newState)
{
	VERISTATE=newState;
	if(VERISTATE!=CSimPty::IR_VERI_CONFIRM && VERISTATE!=CSimPty::IR_VERI_PROGRESS && VERISTATE!=CSimPty::IR_VERI_OVER)
	{
		CString msg;
		msg.Format("VERISTATE=%d out of range",VERISTATE);
		throw exception(msg);
	}
}

void CSimIR::setDnNodeID(CORBA::Long newID)
{
	if(newID<CSimPty::NA_NODEID)
	{
		CString msg;
		msg.Format("DN_NODE_ID=%ld out of range",newID);
		throw exception(msg);
	}
	else DN_NODE_ID=newID;
}

void CSimIR::setDnPoint(CORBA::Float newKm)
{
	if(newKm<CSimPty::NA_IR_KM || newKm>CSimPty::MAX_IR_KM)
	{		
		CString msg;
		msg.Format("DN_POINT=%g out of range",newKm);
		throw exception(msg);
	}
	else DN_POINT=newKm;
}

void CSimIR::setEndTime(CORBA::LongLong newTime)
{
	if(newTime<CSimPty::NA_TIME)
	{
		CString msg;
		msg.Format("END_TIME=%ld out of range",newTime);
		throw exception(msg);
	}
	else END_TIME=CTime(newTime/1000);
}

void CSimIR::setEndCTime(CTime newTime)
{
	if(newTime<CSimPty::NA_IR_CTIME){
		CString msg;
		msg.Format("END_TIME=%s out of range",newTime.Format("%d/%m/%Y %H:%M:%S"));
		throw exception(msg);
	}
	else{
		END_TIME=newTime;
	}
}

void CSimIR::setStartCTime(CTime newTime)
{
	if(newTime<CSimPty::NA_IR_CTIME){
		CString msg;
		msg.Format("START_TIME=%s out of range",newTime.Format("%d/%m/%Y %H:%M:%S"));
		throw exception(msg);
	}
	else{
		START_TIME=newTime;
	}
}

void CSimIR::setLaneBlockage(CORBA::String_var newLaneBlk)
{
	LANE_BLOCKAGE=newLaneBlk;
	if(LANE_BLOCKAGE.GetLength()!=CSimPty::MAX_IR_LANEID)	
	{
		CString msg;
		msg.Format("LANE_BLOCKAGE=%s out of range",LANE_BLOCKAGE);
		throw exception(msg);
	}
}

void CSimIR::setLaneBlockage(CString newLaneBlk)
{
	if(newLaneBlk.GetLength()!=CSimPty::MAX_IR_LANEID)	
	{
		CString msg;
		msg.Format("LANE_BLOCKAGE=%s out of range",newLaneBlk);
		throw exception(msg);
	}
	else{
		LANE_BLOCKAGE=newLaneBlk;
	}
}

void CSimIR::setQEndPoint(CORBA::Float newKm)
{
	if(newKm<CSimPty::NA_IR_KM || newKm>CSimPty::MAX_IR_KM)
	{		
		CString msg;
		msg.Format("Q_END_POINT=%g out of range",newKm);
		throw exception(msg);
	}
	else Q_END_POINT=newKm;
//	TRACE("aft setQEndPoint()=%g \n",Q_END_POINT);
}

void CSimIR::setStartTime(CORBA::LongLong newTime)
{
	if(newTime<CSimPty::NA_TIME)
	{
		CString msg;
		msg.Format("START_TIME=%ld out of range",newTime);
		throw exception(msg);
	}
	else START_TIME=CTime(newTime/1000);
}

void CSimIR::setTimeOfRemoval(CORBA::LongLong newTime)
{
	if(newTime<CSimPty::NA_TIME)
	{
		CString msg;
		msg.Format("TIME_OF_REMOVAL=%ld out of range",newTime);
		throw exception(msg);
	}
	else TIME_OF_REMOVAL=CTime(newTime/1000);
}

void CSimIR::setCTimeOfRemoval(CTime newTime)
{
	if(newTime<CSimPty::NA_IR_CTIME){
		CString msg;
		msg.Format("TIME_OF_REMOVAL=%s out of range",newTime.Format("%d/%m/%Y %H:%M:%S"));
		throw exception(msg);
	}
	else{
		TIME_OF_REMOVAL=newTime;
	}
}

void CSimIR::setType(CORBA::Octet newType)
{
	CString msg;
	if(newType>=255)//negative value
		TYPE=newType-256; //IMPORTANT - octet unable to take care of negative values
	else
		TYPE=newType;
	POSITION pos=CSimPty.VTR_SIM_IRTYPE.Find(TYPE);
	if(pos==NULL) //Not found means not a simulated type
	{
		msg.Format("TYPE=%d unknown value",TYPE);
		throw exception(msg);
	}
}

void CSimIR::setType(int newType)
{
	CString msg;
	TYPE=newType;
	POSITION pos=CSimPty.VTR_SIM_IRTYPE.Find(TYPE);
	if(pos==NULL) //Not found means not a simulated type
//	if(TYPE!=CSimPty::IR_TYPE_ACC && TYPE!=CSimPty::IR_TYPE_RDWK && TYPE!=CSimPty::IR_TYPE_VEHBRK &&
//		TYPE!=CSimPty::IR_TYPE_OBS && TYPE!=CSimPty::IR_TYPE_SLOWTRAF && TYPE!=CSimPty::IR_TYPE_UNATTENDVEH &&
//		TYPE!=CSimPty::IR_TYPE_WEATHER && TYPE!=CSimPty::IR_TYPE_RDBLK && TYPE!=CSimPty::IR_TYPE_MISC &&
//		TYPE!=CSimPty::IR_TYPE_DIVERSION)
	{
		msg.Format("TYPE=%d unknown value",TYPE);
		throw exception(msg);
	}
}


void CSimIR::setTypeDetail(CORBA::Octet newTypeDet)
{
	if(newTypeDet>=255)//negative value
		TYPE_DETAIL=newTypeDet-256; //IMPORTANT - octet unable to take care of negative values
	else
		TYPE_DETAIL=newTypeDet;
//	TRACE("setTypeDetail()=%d \n",TYPE_DETAIL);
	if(TYPE_DETAIL<CSimPty::NA_IR_TYPEDET) 
	{
		CString msg;
		msg.Format("TYPE_DETAIL=%d out of range",TYPE_DETAIL);
		throw exception(msg);
	}
}

void CSimIR::setTypeDetail(int newTypeDet)
{
	TYPE_DETAIL=newTypeDet;
	if(TYPE_DETAIL<CSimPty::NA_IR_TYPEDET) 
	{
		CString msg;
		msg.Format("TYPE_DETAIL=%d out of range",TYPE_DETAIL);
		throw exception(msg);
	}
}


void CSimIR::setUpNodeID(CORBA::Long newID)
{
	if(newID<CSimPty::NA_NODEID)
	{
		CString msg;
		msg.Format("UP_NODE_ID=%ld out of range",newID);
		throw exception(msg);
	}
	else UP_NODE_ID=newID;
}

void CSimIR::setUpPoint(CORBA::Float newKm)
{
	if(newKm<CSimPty::NA_IR_KM || newKm>CSimPty::MAX_IR_KM)
	{		
		CString msg;
		msg.Format("UP_POINT=%g out of range",newKm);
		throw exception(msg);
	}
	else UP_POINT=newKm;
}

void CSimIR::setVisibility(CORBA::Octet newVis)
{//-1 denotes not app
	CString msg;
	if(newVis>=255)//negative value
		VISIBILITY=newVis-256; //IMPORTANT - octet unable to take care of negative values
	else
		VISIBILITY=newVis;

	if(VISIBILITY==CSimPty::IR_VISI_UNKNOWN){//IMPORTANT - IW sometimes no value for this field
		VISIBILITY=CSimPty::IR_VISI_NORM; //just set to normal
	}
	else if(VISIBILITY!=CSimPty::NA_IR_VISI && VISIBILITY!=CSimPty::IR_VISI_NORM && 
		VISIBILITY!=CSimPty::IR_VISI_REDUCE && VISIBILITY!=CSimPty::IR_VISI_GREATREDUCE)
	{
		msg.Format("VISIBILITY=%d out of range",VISIBILITY);
		throw exception(msg);
	}
}//end setVisibility

void CSimIR::setVisibility(int newVis)
{//-1 denotes not app
	VISIBILITY=newVis;
	if(VISIBILITY==CSimPty::IR_VISI_UNKNOWN){//IMPORTANT - IW can have empty values
		VISIBILITY=CSimPty::IR_VISI_NORM;
	}
	else if(VISIBILITY!=CSimPty::NA_IR_VISI && VISIBILITY!=CSimPty::IR_VISI_NORM && 
		VISIBILITY!=CSimPty::IR_VISI_REDUCE && VISIBILITY!=CSimPty::IR_VISI_GREATREDUCE)
	{
		CString msg;
		msg.Format("VISIBILITY=%d out of range",VISIBILITY);
		throw exception(msg);
	}
}


void CSimIR::setDir(CORBA::Octet newDir)
{//-1 denotes not app
	if(newDir>=255)//negative value
		DIR=newDir-256; //IMPORTANT - octet unable to take care of negative values
	else
		DIR=newDir;
	if(DIR!=CSimPty::IR_DIR_FT && DIR!=CSimPty::IR_DIR_TF && DIR!=CSimPty::NA_IR_DIR)
	{
		CString msg;
		msg.Format("DIR=%d out of range",DIR);
		throw exception(msg);
	}
}

void CSimIR::setDir(int newDir)
{
	DIR=newDir;
	if(DIR!=CSimPty::IR_DIR_FT && DIR!=CSimPty::IR_DIR_TF && DIR!=CSimPty::NA_IR_DIR)
	{
		CString msg;
		msg.Format("DIR=%d out of range",DIR);
		throw exception(msg);
	}
}

void CSimIR::setLocCode(CORBA::Octet newLocCode)
{
	if(newLocCode>=255)//negative value
		LOC_CODE=newLocCode-256; //IMPORTANT - octet unable to take care of negative values
	else
		LOC_CODE=newLocCode;
	if(LOC_CODE!=CSimPty::IR_LOCCODE_MAIN && LOC_CODE!=CSimPty::IR_LOCCODE_EXI && LOC_CODE!=CSimPty::IR_LOCCODE_ENT )
	{
		CString msg;
		msg.Format("LOC_CODE=%d unknown value",LOC_CODE);
		throw exception(msg);
	}
}

void CSimIR::setLocCode(int newLocCode)
{
	LOC_CODE=newLocCode;
	if(LOC_CODE!=CSimPty::IR_LOCCODE_MAIN && LOC_CODE!=CSimPty::IR_LOCCODE_EXI && LOC_CODE!=CSimPty::IR_LOCCODE_ENT )
	{
		CString msg;
		msg.Format("LOC_CODE=%d unknown value",LOC_CODE);
		throw exception(msg);
	}
}

void CSimIR::setLocType(CORBA::Octet newLocType)
{
	if(newLocType>=255)//negative value
		LOC_TYPE=newLocType-256; //IMPORTANT - octet unable to take care of negative values
	else
		LOC_TYPE=newLocType;
	if(LOC_TYPE!=CSimPty::IR_LOCTYPE_EWAY && LOC_TYPE!=CSimPty::IR_LOCTYPE_TUN 
		&& LOC_TYPE!=CSimPty::IR_LOCTYPE_ART && LOC_TYPE!=CSimPty::IR_LOCTYPE_EA)
	{
		CString msg;
		msg.Format("LOC_TYPE=%d unknown value",LOC_TYPE);
		throw exception(msg);
	}
}

void CSimIR::setLocType(int newLocType)
{
	LOC_TYPE=newLocType;
	if(LOC_TYPE!=CSimPty::IR_LOCTYPE_EWAY && LOC_TYPE!=CSimPty::IR_LOCTYPE_TUN 
		&& LOC_TYPE!=CSimPty::IR_LOCTYPE_ART && LOC_TYPE!=CSimPty::IR_LOCTYPE_EA)
	{
		CString msg;
		msg.Format("LOC_TYPE=%d unknown value",LOC_TYPE);
		throw exception(msg);
	}
}

void CSimIR::setRoadname(CORBA::String_var newRd)
{
	ROADNAME=newRd;
	if(ROADNAME.GetLength()<0 || ROADNAME.GetLength()>CSimPty::MAX_IR_RDNAME)
	{
		CString msg;
		msg.Format("ROADNAME=%s out of range",ROADNAME);
		throw exception(msg);
	}
}

void CSimIR::setRoadname(CString newRd)
{
	if(newRd.GetLength()<0 || newRd.GetLength()>CSimPty::MAX_IR_RDNAME)
	{
		CString msg;
		msg.Format("ROADNAME=%s out of range",newRd);
		throw exception(msg);
	}
	else{
		ROADNAME=newRd;
	}
}

void CSimIR::setLocDetail(CORBA::String_var newLocDet)
{
	LOC_DETAIL=newLocDet;
	if(LOC_DETAIL.GetLength()<0 || LOC_DETAIL.GetLength()>CSimPty::MAX_IR_RDNAME)
	{
		CString msg;
		msg.Format("LOC_DETAIL=%s out of range",newLocDet);
		throw exception(msg);
	}
}

void CSimIR::setLocDetail(CString newLocDet)
{
	if(newLocDet.GetLength()<0 || newLocDet.GetLength()>CSimPty::MAX_IR_RDNAME)
	{
		CString msg;
		msg.Format("LOC_DETAIL=%s out of range",newLocDet);
		throw exception(msg);
	}
	else{
		LOC_DETAIL=newLocDet;
	}
}

long CSimIR::getIRID()
{
	return IR_ID;
}

long CSimIR::getCause()
{
	return CAUSE;
}

CTime CSimIR::getCongtEndCTime()
{
	return CONGT_END_TIME;
}

CTime CSimIR::getCongtStartCTime()
{
	return CONGT_START_TIME;
}

int CSimIR::getCongtStatus()
{
	return CONGT_STATUS;
}

int CSimIR::getVeriState()
{
	return VERISTATE;
}


long CSimIR::getDnNodeID()
{
	return DN_NODE_ID;
}

float CSimIR::getDnPoint()
{
	return DN_POINT;
}

CTime CSimIR::getEndCTime()
{
	return END_TIME;
}

CString CSimIR::getLaneBlockage()
{
	return LANE_BLOCKAGE;
}


CString CSimIR::getLanesBlockInString()
{
	CString returnStr=""; //IMPORTANT - must be no space
	CString tmp;
	CString strlaneblk=LANE_BLOCKAGE;
	int lanenum=0;

	//IMPORTANT - Lane blockage.  If there are >1 lane blocked, send as >1 incidents to AIMSUN
	int ctr=0;
	for(int m=5;m<strlaneblk.GetLength();m++){ //Omit shoulder because in AIMSUN network, no such lane
		if(strlaneblk[m]==CSimPty::IR_LANE_EVENT || strlaneblk[m]==CSimPty::IR_LANE_CLOSED_LTA || strlaneblk[m]==CSimPty::IR_LANE_CLOSED_EVENT){
			lanenum=strlaneblk.GetLength()-m;

			if(ctr==0) tmp.Format("%d",lanenum);
			else  tmp.Format("|%d",lanenum);
			returnStr=returnStr+tmp;
			++ctr;
//			TRACE("lane Blocked=%d\n",lanenum);
		}
	}
	return returnStr;
}//end getLanesBlockInString

CString CSimIR::getRoadname()
{
	return ROADNAME;
}

CString CSimIR::getLocDetail()
{
	return LOC_DETAIL;
}

float CSimIR::getQEndPoint()
{
	return Q_END_POINT;
}

CTime CSimIR::getStartCTime()
{
	return START_TIME;
}

CTime CSimIR::getCTimeOfRemoval()
{
	return TIME_OF_REMOVAL;
}

int CSimIR::getType()
{
	return TYPE;
}

int CSimIR::getTypeDetail()
{
	return TYPE_DETAIL;
}

long CSimIR::getUpNodeID()
{
	return UP_NODE_ID;
}

float CSimIR::getUpPoint()
{
	return UP_POINT;
}

int CSimIR::getVisibility()
{
	return VISIBILITY;
}

int CSimIR::getDir()
{
	return DIR;
}

int CSimIR::getLocCode()
{
	return LOC_CODE;
}

int CSimIR::getLocType()
{
	return LOC_TYPE;
}

float CSimIR::computeTotLengthInMeter(){ //IMPORTANT - in Meters
	float irlength =CSimPty::DEF_IR_LENGTH; 
	float upPtInMeter=UP_POINT*1000.00;
	float dnPtInMeter=DN_POINT*1000.00;

	if(CONGT_STATUS==CSimPty::IR_CONGT_YES){//got congt
		//IMPORTANT - congt is simulated by AIMSUN, not included in inc length
		//irlength=fabs(Q_END_POINT-DN_POINT)*1000.0;
//		irlength=float(fabs(UP_POINT-DN_POINT))*1000.0;  //not working very well due to double
		if(UP_POINT>=DN_POINT) 	irlength=upPtInMeter-dnPtInMeter;
		else irlength=dnPtInMeter-upPtInMeter;
	}
	else{//No congt
//		irlength=float(fabs(UP_POINT-DN_POINT))*1000.0;
		if(UP_POINT>=DN_POINT) 	irlength=upPtInMeter-dnPtInMeter;
		else irlength=dnPtInMeter-upPtInMeter;
	}
	//IMPORTANT - adjusting done at API, so can pass in 0.0
	return irlength;
}//end computeTotLengthInMeter

//IMPORTANT - Date is not taken into consideration
int CSimIR::getStartTimeInSec(){//Convert CTime to seconds
	int timeinsec=START_TIME.GetHour()*3600+START_TIME.GetMinute()*60+START_TIME.GetSecond();
	return timeinsec;
}

//IMPORTANT - Date is not taken into consideration
int CSimIR::getEndTimeInSec(){
	int timeinsec=END_TIME.GetHour()*3600+END_TIME.GetMinute()*60+END_TIME.GetSecond();
	return timeinsec;
}

//IMPORTANT - Date is not taken into consideration
int CSimIR::getCongtStartTimeInSec(){
	int timeinsec=CONGT_START_TIME.GetHour()*3600+CONGT_START_TIME.GetMinute()*60+CONGT_START_TIME.GetSecond();
	return timeinsec;
}

//IMPORTANT - Date is not taken into consideration
int CSimIR::getCongtEndTimeInSec(){
	int timeinsec=CONGT_END_TIME.GetHour()*3600+CONGT_END_TIME.GetMinute()*60+CONGT_END_TIME.GetSecond();
	return timeinsec;
}

void CSimIR::printAttributes(){
	CString msg;
	CString dtFormat("%d/%m/%Y %H:%M:%S");
	try{
		msg.Format("   IRID=%ld, Type=%d, StartDt=%s, EndDt=%s, UpPt=%g, DnPt=%g",
			getIRID(),getType(),getStartCTime().Format(dtFormat),getEndCTime().Format(dtFormat),getUpPoint(),getDnPoint());
		CLogger::writeLog(CLogger::DBG,"CSimIR","printAttributes",msg);

		int numLinks=getNumLinkIDInList();
		msg.Format("     UpLink=%ld, DnLink=%ld, UpNode=%ld, DnNode=%ld, LocType=%d, LocCode=%d",
			getLinkIDFromList(numLinks-1),getLinkIDFromList(0),getUpNodeID(),getDnNodeID(),getLocType(),getLocCode());
		CLogger::writeLog(CLogger::DBG,"CSimIR","printAttributes",msg);

		//Get the first element, multiple links print later
		msg.Format("     Rd=%s, VeriState=%d, Lane=%s, DistToUpNode=%g",
			getRoadname(),getVeriState(),getLaneBlockage(),getDistToUpnodeFromList(0));
		CLogger::writeLog(CLogger::DBG,"CSimIR","printAttributes",msg);

		msg.Format("     CongtStatus=%d, CongtStartDt=%s, CongtEndDt=%s, QEndPt=%g",
			getCongtStatus(),getCongtStartCTime().Format(dtFormat),getCongtEndCTime().Format(dtFormat),getQEndPoint());
		CLogger::writeLog(CLogger::DBG,"CSimIR","printAttributes",msg);
			
		msg.Format("     TimeRem=%s, TypeDet=%d, Visi=%d, Dir=%d, LocDet=%s, Cause=%ld",
			getCTimeOfRemoval().Format(dtFormat),getTypeDetail(),getVisibility(),getDir(),getLocDetail(),getCause());
		CLogger::writeLog(CLogger::DBG,"CSimIR","printAttributes",msg);

		//IMPORTANT - Chainage of links for a single IR
		if(getNumLinkIDInList()==vtr_IRLength.size() && getNumLinkIDInList()==vtr_DistToUpnode.size()){
			for(int i=0;i<getNumLinkIDInList();i++){
				msg.Format("     MultipleLinks:  i=%d, LinkID=%ld, IRLength=%g, DistToUpNode=%g",
					i, getLinkIDFromList(i),getLengthFromList(i),getDistToUpnodeFromList(i));
				CLogger::writeLog(CLogger::DBG,"CSimIR","printAttributes",msg);
			}
		}

	}	
	catch(...){
		msg.Format("Error printing");
		CLogger::writeLog(CLogger::ERR,"CSimIR","printAttributes",msg);
	}
}//printAttributes

long CSimIR::getLinkIDFromList(int index)
{
	return vtr_LinkID.at(index);
}


float CSimIR::getLengthFromList(int index)
{
	return vtr_IRLength.at(index);
}

float CSimIR::getDistToUpnodeFromList(int index)
{
	return vtr_DistToUpnode.at(index);
}

void CSimIR::setListLinkID(const char* newList)
{
	CString msg;
	char seps[]=",";
	char* token;
	char *strInput;	
	strInput=_strdup(LPCTSTR(newList)); //Converting from CString to char*
	
	if(strlen(strInput)>0){
		token = strtok(strInput, seps);
		long linkid=0;
		vtr_LinkID.clear(); //good to clear 1st
		while( token != NULL ) 	// While there are tokens in "string"
		{
			linkid=atol(token);
			if(linkid<CSimPty::NA_LINKID || linkid>CSimPty::MAX_LINKID){
				msg.Format("LinkID=%ld out of range",linkid);
				throw exception(msg);
			}
			else{
				vtr_LinkID.push_back(linkid);
				msg.Format("Add LinkID=%ld to vtr_LinkID, Size=%d",linkid,vtr_LinkID.size());
				CLogger::writeLog(CLogger::TEST,"CSimIR","setListLinkID",msg);
				token = strtok(NULL, seps); //next token
			}
		}
	}
	else{
		free(strInput);
		msg.Format("LinkID=%s unknown value",newList);
		throw exception(msg);
	}
	free(strInput);
}//end setListLinkID


void CSimIR::setListIRLength(const char* newList)
{
	CString msg;
	char seps[]=",";
	char* token;
	char *strInput;	
	strInput=_strdup(LPCTSTR(newList)); //Converting from CString to char*
	float NA_DIST=CSimPty::NA_IR_KM*1000; //change to m
	float MAX_DIST=CSimPty::MAX_IR_KM*1000; //change to m
	
	if(strlen(strInput)>0){
		token = strtok(strInput, seps);
		float irlength=0;
		vtr_IRLength.clear(); //good to clear 1st
		while( token != NULL ) 	// While there are tokens in "string"
		{
			irlength=atof(token);
			if(irlength<NA_DIST || irlength >MAX_DIST){
				msg.Format("IRLength=%g  out of range",irlength);
				throw exception(msg);
			}
			else{
				vtr_IRLength.push_back(irlength);
				msg.Format("Add IRLength=%g to vtr_LinkID, Size=%d",irlength,vtr_IRLength.size());
				CLogger::writeLog(CLogger::TEST,"CSimIR","setListIRLength",msg);
				token = strtok(NULL, seps); //next token
			}
		}
	}
	else{
		free(strInput);
		msg.Format("IR Length=%s unknown value",newList);
		throw exception(msg);
	}
	free(strInput);
}//end setListIRLength

void CSimIR::setListDistToUpnode(const char* newList)
{
	CString msg;
	char seps[]=",";
	char* token;
	char *strInput;	
	strInput=_strdup(LPCTSTR(newList)); //Converting from CString to char*
	
	float NA_DIST=CSimPty::NA_IR_DISTTOUPNODE;  //-1.0
	float MAX_DIST=CSimPty::MAX_IR_KM*1000; //change to m
	
	if(strlen(strInput)>0){
		token = strtok(strInput, seps);
		float dist=0;
		vtr_DistToUpnode.clear(); //good to clear 1st
		while( token != NULL ) 	// While there are tokens in "string"
		{
			dist=atof(token);
			if(dist<NA_DIST || dist >MAX_DIST){
				msg.Format("DistToUpnode=%g  out of range",dist);
				throw exception(msg);
			}
			else{
				vtr_DistToUpnode.push_back(dist);
				msg.Format("Add DistToUpnode=%g to vtr_LinkID, Size=%d",dist,vtr_DistToUpnode.size());
				CLogger::writeLog(CLogger::TEST,"CSimIR","setListDistToUpnode",msg);
				token = strtok(NULL, seps); //next token
			}
		}
	}
	else{
		free(strInput);
		msg.Format("DistToUpnode=%s unknown value",newList);
		throw exception(msg);
	}
	free(strInput);
}//end setListDistToUpnode

int CSimIR::getNumLinkIDInList()
{
	return vtr_LinkID.size();
}

void CSimIR::getLinkLengthDistListInString(CList<CString, LPCSTR>*vtr_List)
{
	CString msg;
	CString strLinkList="";
	CString strDistToUpnodeList="";
	CString strIRLengthList="";

	if(vtr_LinkID.size()!=vtr_IRLength.size() || vtr_LinkID.size()!=vtr_DistToUpnode.size()){
		throw exception("CSimIR vector sizes not equal");
	}

	for(int j=0;j<vtr_LinkID.size();j++){
		if(j==0) {
			msg.Format("%ld",vtr_LinkID.at(j));
			strLinkList=strLinkList+msg;
			msg.Format("%g",vtr_DistToUpnode.at(j));
			strDistToUpnodeList=strDistToUpnodeList+msg;
			msg.Format("%g",vtr_IRLength.at(j));
			strIRLengthList=strIRLengthList+msg;
		}
		else {
			msg.Format("|%ld",vtr_LinkID.at(j));
			strLinkList=strLinkList+msg;
			msg.Format("|%g",vtr_DistToUpnode.at(j));
			strDistToUpnodeList=strDistToUpnodeList+msg;
			msg.Format("|%g",vtr_IRLength.at(j));
			strIRLengthList=strIRLengthList+msg;
		}
	}
	//Order is IMPORTANT
	vtr_List->RemoveAll(); ///good to clear first
	vtr_List->AddTail(strLinkList);
	vtr_List->AddTail(strDistToUpnodeList);
	vtr_List->AddTail(strIRLengthList);
}//end getLinkLengthDistListInString


int CSimIR::getNumActions()
{
	return vtr_Actions.size();
}

void CSimIR::printAllActions()
{
	CString msg;
	for(int i=0;i<vtr_Actions.size();i++){
		CIPAction ipact=vtr_Actions[i];
		msg.Format("  ActID=%d, ActType=%s, VehType=%d, Flink=%ld, Tlink=%ld, SpdLimRed=%g, CL=%g, FLane=%d, TLane=%d, Ori=%d, Des=%d",
			(i+1),ipact.getActType(),ipact.getVehType(),ipact.getFLink(),ipact.getTLink(),ipact.getSpdLimRed(),ipact.getCompLevel(),
			ipact.getFLane(),ipact.getTLane(),ipact.getOri(),ipact.getDes());
		CLogger::writeLog(CLogger::DBG,"CSimIR","printAllActions",msg);
	}
}

void CSimIR::printAction(int index)
{
	CString msg;
	CIPAction ipact=vtr_Actions[index];
	msg.Format("  ID=%d, ActType=%s, VehType=%d, Flink=%ld, Tlink=%ld, SpdLimRed=%g, CL=%g, FLane=%d, TLane=%d, Ori=%d, Des=%d",
			(index+1),ipact.getActType(),ipact.getVehType(),ipact.getFLink(),ipact.getTLink(),ipact.getSpdLimRed(),
			ipact.getCompLevel(),
			ipact.getFLane(),ipact.getTLane(),ipact.getOri(),ipact.getDes());
	CLogger::writeLog(CLogger::DBG,"CSimIR","printAction",msg);
}

CIPAction CSimIR::getIPAction(int index)
{
	return vtr_Actions.at(index);
}

void CSimIR::addIPAction(CIPAction ipact)
{
	vtr_Actions.push_back(ipact); //Add to vector
}
