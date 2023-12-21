// CorbaServerDEMImpl.cpp: implementation of the CCorbaServerDEMImpl class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "CorbaServerDEMImpl.h"
#include "Logger.h"
#include "SimPty.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CCorbaServerDEMImpl::CCorbaServerDEMImpl()
{

}

CCorbaServerDEMImpl::~CCorbaServerDEMImpl()
{

}

CORBA::Boolean CCorbaServerDEMImpl::DS_IR_New(const itransport::structSIMIR& _inc)
{
	CString msg;
	BOOL bres;

	//Add the IR to PriSimEngine to prepare to put into aimsun ng
	try{
		CString msg;
		msg.Format("********************** DS_IR_New() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","DS_IR_New",msg);
		//Print for checking. But no need print here cos will print later aft constructing CSimIR
//		printIR(_inc);

		//IMPORTANT - Perform validity check aft constructing CSimIR cos easier to work with that object
		bres=CCorbaSIM::addSIMIRToSimOpeEngine(_inc);

		msg.Format("********************** end DS_IR_New() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","DS_IR_New",msg);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEMImpl","DS_IR_New","Error while receiving requests");		return false;
	}
	if(bres==TRUE) return true;
	else return false;
}//end DS_IR_New

CORBA::Boolean CCorbaServerDEMImpl::DS_IR_Update(const itransport::structSIMIR& _inc)
{
	CString msg;
	BOOL bres;
	try{
		msg.Format("********************** DS_IR_Update() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","DS_IR_Update",msg);
		//Print for checking. But no need print here cos will print later aft constructing CSimIR
//		printIR(_inc);

		//IMPORTANT - Perform validity check aft constructing CSimIR cos easier to work with that object
		bres=CCorbaSIM::addSIMIRToSimOpeEngine(_inc);

		msg.Format("********************** end DS_IR_Update() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","DS_IR_Update",msg);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEMImpl","DS_IR_Update","Error while receiving requests");
		return false;
	}
	if(bres==TRUE) return true;
	else return false;
}//end DS_IR_Update

CORBA::Boolean CCorbaServerDEMImpl::DS_IR_Finish(CORBA::Long _ir_id)
{
	CString msg;
	BOOL bres;

	try{
		CString msg;
		msg.Format("********************** DS_IR_Finish() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","DS_IR_Finish",msg);
		
		msg.Format("  IRID=%ld Finshed",_ir_id);
		CLogger::writeLog(CLogger::TEST,"CCorbaServerDEMImpl","DS_IR_Finish",msg);
		//IMPORTANT - Remove IR from buffer.  Can only do when IR finish cos even over, still got to simulate
		bres=CCorbaSIM::handleIRFinishSimOpeEngine(_ir_id);

		msg.Format("********************** end DS_IR_Finish() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","DS_IR_Finish",msg);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEMImpl","DS_IR_Finish","Error while receiving requests");
		return false;
	}
	if(bres==TRUE) return true;
	else return false;
}//end DS_IR_Finish

CORBA::Boolean CCorbaServerDEMImpl::DS_Ping()
{
	CString msg;
	try{
		//For Pinging Simulation to check whether Naming Service ok
		msg.Format("********************** DS_Ping() **********************");
		CLogger::writeLog(CLogger::TEST,"CCorbaServerDEMImpl","DS_Ping",msg);
		return true;
	}
	catch(exception &e)	{
		msg.Format("DS_Ping() Not Ok, Error: %s ",e.what());
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEMImpl","DS_Ping",msg);
		return false;
	}
	catch(...){
		msg.Format("DS_Ping() Not Ok");
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEMImpl","DS_Ping",msg);
		return false;
	}
}//end DS_Ping

CORBA::Boolean CCorbaServerDEMImpl::DS_Activated_IP(CORBA::Long _ir_id,
														CORBA::Long _ip_id,
														CORBA::LongLong _activated_date,
														const itransport::IPCmdList& _ap_list)
{
	CString msg;
	try{
		msg.Format("********************** DS_Activated_IP() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","DS_Activated_IP",msg);
		
//		msg.Format("  Num of Cmds=%d",_ap_list.length());
//		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","DS_Activated_IP",msg);

		//Add the IP to SimOpeEngine to prepare to put into aimsun ng
		CCorbaSIM::addSIMIPToSimOpeEngine(_ir_id, _ip_id, _activated_date, _ap_list);

		msg.Format("********************** end DS_Activated_IP() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","DS_Activated_IP",msg);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEMImpl","DS_Activated_IP","Error while receiving requests");
		return false;
	}
	return true;
}//end DS_Activated_IP

void CCorbaServerDEMImpl::printIR(const itransport::structSIMIR& _inc)
{
	CString msg;
	int type;
	int loc_type;
	int loc_code;
	int veri_state;
	int type_detail;
	int visibility;
	int dir;

	try{
		//Print for checking. Convert dates
		CTime sdt(_inc.sdt_date/1000);
		CTime edt(_inc.edt_date/1000);
		CTime congtsdt(_inc.congt_sdt_date/1000);
		CTime congtedt(_inc.congt_edt_date/1000);
		CTime timerem(_inc.time_of_removal/1000);
		CString dtFormat("%d/%m/%Y %H:%M:%S");
		//convert negative octet values for correct printing
		if(_inc.type>=255)	type=_inc.type-256; //IMPORTANT - octet unable to take care of negative values
		else type=_inc.type;
		if(_inc.loc_type>=255)	loc_type=_inc.loc_type-256; //IMPORTANT - octet unable to take care of negative values
		else loc_type=_inc.loc_type;
		if(_inc.loc_code>=255)	loc_code=_inc.loc_code-256; //IMPORTANT - octet unable to take care of negative values
		else loc_code=_inc.loc_code;
		if(_inc.veri_state>=255)	veri_state=_inc.veri_state-256; //IMPORTANT - octet unable to take care of negative values
		else veri_state=_inc.veri_state;
		if(_inc.type_detail>=255)	type_detail=_inc.type_detail-256; //IMPORTANT - octet unable to take care of negative values
		else type_detail=_inc.type_detail;
		if(_inc.visibility>=255)	visibility=_inc.visibility-256; //IMPORTANT - octet unable to take care of negative values
		else visibility=_inc.visibility;
		if(_inc.dir>=255)	dir=_inc.dir-256; //IMPORTANT - octet unable to take care of negative values
		else dir=_inc.dir;

		msg.Format("   ID=%ld, Type=%d, StartDt=%s, EndDt=%s, UpPt=%g, DnPt=%g",
			_inc.id,type,sdt.Format(dtFormat),edt.Format(dtFormat),_inc.up_point,_inc.dn_point);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","printIR",msg);

		msg.Format("   UpLink=%ld, DnLink=%ld, UpNode=%ld, DnNode=%ld, LocType=%d, LocCode=%d",
			_inc.up_link_id,_inc.dn_link_id,_inc.up_node_id,_inc.dn_node_id,loc_type,loc_code);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","printIR",msg);

		//Funny value printed for Dist to Upnode
		msg.Format("   Rd=%s, VeriState=%d, Lane=%s, DistToUpNode=%g",
			_inc.road_name,veri_state, _inc.lane_blockage,_inc.dist_to_link_upnode);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","printIR",msg);

		msg.Format("   CongStatus=%d, CongStartDt=%s, CongEndDt=%s, QEndPt=%g",
			_inc.congt_status,congtsdt.Format(dtFormat),congtedt.Format(dtFormat),_inc.q_end_point);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","printIR",msg);

		msg.Format("   TimeRem=%s, TypeDet=%d, Visi=%d, Dir=%d, LocDet=%s, Cause=%ld",
				timerem.Format(dtFormat),type_detail,visibility,dir,_inc.loc_detail,_inc.cause);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEMImpl","printIR",msg);

	}
	catch(exception &e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEMImpl","printIR",msg);
	}	
	catch(...){
		msg.Format("Error printing");
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEMImpl","printIR",msg);
	}
}//end printIR

