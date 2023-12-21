// IPAction.cpp: implementation of the CIPAction class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "IPAction.h"
#include "Logger.h"
#include <exception>
#include "SimPty.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CIPAction::CIPAction()
{//empty constructor
	try{
		setActType(CSimPty::IP_ACT_CHGSPD);
		setCmdList(" ");
		setCompLevel(CSimPty::NA_ACT_COMPLEVEL);
		setOri(CSimPty::DEF_ACT_CENTROID);
		setDes(CSimPty::DEF_ACT_CENTROID);
		setFLane(CSimPty::NA_IR_LANEID);
		setTLane(CSimPty::NA_IR_LANEID);
		setIRType(CSimPty::NA_IR_TYPE);
		setIRVisibility(CSimPty::NA_IR_VISI);
		setSpdLimRed(CSimPty::NA_LK_SPD);
		setVehType(CSimPty::VEH_ALL);
		setFLink(CSimPty::NA_LINKID);
		setTLink(CSimPty::NA_LINKID);
		setEqtSiteID(CSimPty::NA_IP_EQTID);
		setRampStatus(CSimPty::KPE_RAMP_OPEN);
//		CLogger::writeLog(CLogger::DBG,"CIPAction","constructor","Empty called");
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CIPAction","constructor",e.what());
		throw; //rethrow exception
	}
}

CIPAction::~CIPAction()
{

}

CIPAction::CIPAction(CString siteID, CString type,CString cmd,int vehtype,int flane,int tlane,int ori,int des,float spdlim,float complevel,long flink,long tlink,int irtype,int irvis, int rampstatus)
{
	try{
		setActType(type);
		setCmdList(cmd);
		setVehType(vehtype);
		setFLane(flane);
		setTLane(tlane);
		setOri(ori);
		setDes(des);
		setSpdLimRed(spdlim);
		setCompLevel(complevel);
		setFLink(flink);
		setTLink(tlink);
		setIRType(irtype);
		setIRVisibility(irvis);
		setEqtSiteID(siteID);
		setRampStatus(rampstatus);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CIPAction","constructor",e.what());
		throw; //rethrow exception
	}
}

void CIPAction::copyAction(CIPAction* oriAct)
{
	try{
		setEqtSiteID(oriAct->getEqtSiteID());
		setActType(oriAct->getActType());
		setCmdList(oriAct->getCmdList());
		setVehType(oriAct->getVehType());
		setFLane(oriAct->getFLane());
		setTLane(oriAct->getTLane());
		setOri(oriAct->getOri());
		setDes(oriAct->getDes());
		setSpdLimRed(oriAct->getSpdLimRed());
		setCompLevel(oriAct->getCompLevel());
		setFLink(oriAct->getFLink());
		setTLink(oriAct->getTLink());
		setIRType(oriAct->getIRType());
		setIRVisibility(oriAct->getIRVisibility());
		setRampStatus(oriAct->getRampStatus());
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CIPAction","copyAction",e.what());
		throw; //rethrow exception
	}
}


void CIPAction::setActType(CString newtype)
{
	ACT_TYPE=newtype;
	if(ACT_TYPE.Compare(CSimPty::IP_ACT_CHGSPD)!=0 && 
		ACT_TYPE.Compare(CSimPty::IP_ACT_FORCETURN)!=0 && 
		ACT_TYPE.Compare(CSimPty::IP_ACT_GREENRAMP)!=0 && 
		ACT_TYPE.Compare(CSimPty::IP_ACT_FLOWRAMP)!=0 &&
		ACT_TYPE.Compare(CSimPty::IP_ACT_LANECLOSE)!=0)
	{
		CString msg;
		msg.Format("ACT_TYPE=%s unknown value",newtype);
		throw exception(msg);
	}
}

void CIPAction::setCmdList(CString cmd)
{
	CMD_LIST=cmd;
	//SimHo 20050920 Allow to be blank
	if(cmd.GetLength()<0)
	{
		CString msg;
		msg.Format("CMD_LIST=%s unknown value",cmd);
		throw exception(msg);
	}
}

void CIPAction::setVehType(int newtype)
{
	if(newtype!=CSimPty::VEH_ALL && newtype>CSimPty::VEH_CARTAXI &&
		newtype!=CSimPty::VEH_HGVBUS && newtype>CSimPty::VEH_LGV){
		CString msg;
		msg.Format("VEH_TYPE=%d out of range",newtype);
		throw exception(msg);
	}
	else VEH_TYPE=newtype;
}

void CIPAction::setFLane(int newvalue)
{
	if(newvalue<CSimPty::NA_IR_LANEID || newvalue>CSimPty::MAX_IR_LANEID){
		CString msg;
		msg.Format("FLANE=%d out of range",newvalue);
		throw exception(msg);
	}
	else FLANE=newvalue;
}

void CIPAction::setTLane(int newvalue)
{
	if(newvalue<CSimPty::NA_IR_LANEID || newvalue>CSimPty::MAX_IR_LANEID){
		CString msg;
		msg.Format("TLANE=%d out of range",newvalue);
		throw exception(msg);
	}
	else TLANE=newvalue;
}

void CIPAction::setFLink(long newvalue)
{
	if(newvalue<CSimPty::NA_LINKID){
		CString msg;
		msg.Format("FLINK=%ld out of range",newvalue);
		throw exception(msg);
	}
	else FLINK=newvalue;
}

void CIPAction::setTLink(long newvalue)
{
	if(newvalue<CSimPty::NA_LINKID){
		CString msg;
		msg.Format("TLINK=%ld out of range",newvalue);
		throw exception(msg);
	}
	else TLINK=newvalue;
}

void CIPAction::setOri(int newvalue)
{
	if(newvalue<CSimPty::DEF_ACT_CENTROID){
		CString msg;
		msg.Format("ORI_CENTROID=%d out of range",newvalue);
		throw exception(msg);
	}
	else ORI_CENTROID=newvalue;
}

void CIPAction::setIRType(int newvalue)
{
	if(newvalue<CSimPty::NA_IR_TYPE){
		CString msg;
		msg.Format("IRTYPE=%d out of range",newvalue);
		throw exception(msg);
	}
	else IRTYPE=newvalue;
}

void CIPAction::setIRVisibility(int newvalue)
{
	CString msg;
	IRVISI=newvalue;
	if(newvalue==CSimPty::IR_VISI_UNKNOWN){//IMPORTANT - IW sometimes no value for this field
		IRVISI=CSimPty::IR_VISI_NORM; //just set to normal
	}
	else if(newvalue!=CSimPty::NA_IR_VISI && newvalue!=CSimPty::IR_VISI_NORM && 
		newvalue!=CSimPty::IR_VISI_REDUCE && newvalue!=CSimPty::IR_VISI_GREATREDUCE){
		msg.Format("IRVISI=%d out of range",newvalue);
		throw exception(msg);
	}
}

void CIPAction::setDes(int newvalue)
{
	if(newvalue<CSimPty::DEF_ACT_CENTROID){
		CString msg;
		msg.Format("DES_CENTROID=%d out of range",newvalue);
		throw exception(msg);
	}
	else DES_CENTROID=newvalue;
}

void CIPAction::setSpdLimRed(float newvalue)
{
	//IMPORTANT - this is a Percentage value
	//But we need a value for NA
//	if(newvalue<0.0 || newvalue>100.0){
	if(newvalue<-1.0 || newvalue>200.0){ //ok to exceed 100 , become spd increase
		CString msg;
		msg.Format("SPDLIM_REDUCE=%g out of range",newvalue);
		throw exception(msg);
	}
	else SPDLIM_REDUCE=newvalue;
}

void CIPAction::setRampStatus(int newvalue)
{
	//IMPORTANT - this is a Percentage value
	//But we need a value for NA
//	if(newvalue<0.0 || newvalue>100.0){
	if(newvalue!=CSimPty::KPE_RAMP_OPEN &&
		newvalue!=CSimPty::KPE_RAMP_CLOSE){ 
		CString msg;
		msg.Format("RAMPSTATUS=%d out of range",newvalue);
		throw exception(msg);
	}
	else RAMPSTATUS=newvalue;
}

void CIPAction::setCompLevel(float newvalue)
{
	if(newvalue<CSimPty::NA_ACT_COMPLEVEL || newvalue>100.0){
		CString msg;
		msg.Format("COMPLEVEL=%g out of range",newvalue);
		throw exception(msg);
	}
	else COMPLEVEL=newvalue;
}

CString CIPAction::getActType(){
	return ACT_TYPE;
}

CString CIPAction::getCmdList(){
	return CMD_LIST;
}

int CIPAction::getVehType(){
	return VEH_TYPE;
}

int CIPAction::getFLane(){
	return FLANE;
}

int CIPAction::getTLane(){
	return TLANE;
}

long CIPAction::getFLink(){
	return FLINK;
}

long CIPAction::getTLink(){
	return TLINK;
}

int CIPAction::getOri(){
	return ORI_CENTROID;
}

int CIPAction::getDes(){
	return DES_CENTROID;
}

int CIPAction::getIRType(){
	return IRTYPE;
}

int CIPAction::getIRVisibility(){
	return IRVISI;
}

float CIPAction::getSpdLimRed(){
	return SPDLIM_REDUCE;
}

int CIPAction::getRampStatus(){
	return RAMPSTATUS;
}

float CIPAction::getCompLevel(){
	return COMPLEVEL;
}

CString CIPAction::getEqtSiteID()
{
	return SITE_ID;
}

void CIPAction::setEqtSiteID(CString newSiteID)
{
	SITE_ID=newSiteID;
}


