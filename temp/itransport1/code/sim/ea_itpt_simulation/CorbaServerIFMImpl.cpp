// CorbaServerIFMImpl.cpp: implementation of the CCorbaServerIFMImpl class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "CorbaServerIFMImpl.h"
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

CCorbaServerIFMImpl::CCorbaServerIFMImpl()
{

}

CCorbaServerIFMImpl::~CCorbaServerIFMImpl()
{

}

CORBA::Boolean CCorbaServerIFMImpl::IS_SIMRequest(
												CORBA::Long _req_id, 
												const char* _req_type,
												CORBA::LongLong _start_time,
												CORBA::Long _duration,
												CORBA::Long _range_length,
												const char* _linkid_list,
												const char* _irlength_list,
												const char* _disttoupnode_list,
												const char* _zoneid_list,
												const itransport::structSIMIR& _inc,
												const itransport::IPCmdList& _ifm_ip){
	try{
		CString msg;
		msg.Format("********************** IS_SIMRequest() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_SIMRequest",msg);

		//Print aft construction of obj, easier
/*		CTime ctime(_start_time/1000); //IMPORTANT - Must divide by 1000 bcos converting from CORBA::LongLong
		msg.Format("  ReqID=%ld, ReqType=%s, StartTime=%s",_req_id,_req_type,ctime.Format("%d/%m/%Y %I:%M %p"));
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_SIMRequest",msg);
		msg.Format("  Duration=%ld, Range=%ld",_duration,_range_length);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_SIMRequest",msg);
		msg.Format("  LinkID=%s, Length=%s, DistToUpNode=%s",_linkid_list,_irlength_list,_disttoupnode_list);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_SIMRequest",msg);
		msg.Format("  IRID=%ld, UpPt=%g, LaneBlk=%s Type=%d, Dir=%d",
			_inc.id,_inc.up_point,_inc.lane_blockage,_inc.type, _inc.dir);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_SIMRequest",msg);

		CTime sdt(_inc.sdt_date/1000);
		CTime edt(_inc.edt_date/1000);
		CTime timerem(_inc.time_of_removal/1000);
		msg.Format("   StartDt=%s, EndDt=%s, TimeToRem=%s",
				sdt.Format("%d/%m/%Y %I:%M:%S"),edt.Format("%d/%m/%Y %I:%M:%S"),timerem.Format("%d/%m/%Y %I:%M:%S"));
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_SIMRequest",msg);
		
		if(strcmp(_req_type,CSimPty::REQ_SIP)==0){ //SIP Request
			msg.Format(" Num Of IP Cmds=%d",_ifm_ip.length());
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","IS_SIMRequest",msg);
		}*/

		//IMPORTANT - Add the IR to a Queue in SimDevEngine, compute AEI or SIP
//		((CSIMDevEngine*)AfxGetApp())->pCorbaSIM->addSIMRequestToSDE(_req_id,_req_type,_start_time,_duration,_range_length,_inc,_ifm_ip);
		//Alternative way to call is to make it static
		CCorbaSIM::addSIMRequestToSDE(_req_id,_req_type,_start_time,_duration,_range_length,_linkid_list,_irlength_list,_disttoupnode_list,_zoneid_list,_inc,_ifm_ip);
		
		msg.Format("********************** end IS_SIMRequest() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_SIMRequest",msg);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CCorbaServerIFMImpl","IS_SIMRequest","Error while receiving requests");
		return false;
	}
	return true;
}//end IS_SIMRequest

CORBA::Boolean CCorbaServerIFMImpl::IS_MSIMRequest(
													CORBA::Long _req_id,
													const char* _req_type,
													CORBA::LongLong _start_time,
													CORBA::Long _duration,
													CORBA::Long _range_length,
													const char* _linkid_list,
													const char* _irlength_list,
													const char* _disttoupnode_list, 
													const char* _zoneid_list,
													const itransport::sim::SIMIRList& _inc_list, //IMPORTANT - to have sim
													const itransport::sim::SIMIRIPList& _ifm_ip_list) //IMPORTANT - to have sim
{
	try{
		CString msg;
		msg.Format("********************** IS_MSIMRequest() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_MSIMRequest",msg);

//		Print after construction of object is easier
/*		CTime ctime(_start_time/1000); //IMPORTANT - Must divide by 1000 bcos converting from CORBA::LongLong
		msg.Format("  ReqID=%ld, ReqType=%s, StartTime=%s",_req_id,_req_type,ctime.Format("%d/%m/%Y %I:%M %p"));
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_MSIMRequest",msg);
		msg.Format("  Duration=%ld, Range=%ld",_duration,_range_length);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_MSIMRequest",msg);
		msg.Format("  LinKID=%s",_linkid_list);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_MSIMRequest",msg);
		msg.Format("  Length=%s",_irlength_list);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_MSIMRequest",msg);
		msg.Format("  DistToUpnode=%s",_disttoupnode_list);
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_MSIMRequest",msg);
		
		msg.Format("  Num of IR=%d",_inc_list.length());
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_MSIMRequest",msg);
		
		if(strcmp(_req_type,CSimPty::REQ_SIP)==0){ //SIP Request
			msg.Format(" Num Of IP=%d",_ifm_ip_list.length());
			CLogger::writeLog(CLogger::DBG,"CCorbaSIM","IS_MSIMRequest",msg);
		}*/

		//Alternative way to call is to make it static
		CCorbaSIM::addSIMMRequestToSDE(_req_id,_req_type,_start_time,_duration,_range_length,_linkid_list,_irlength_list,_disttoupnode_list,_zoneid_list,_inc_list,_ifm_ip_list);
		
		msg.Format("********************** end IS_MSIMRequest() **********************");
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFMImpl","IS_SIMRequest",msg);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CCorbaServerIFMImpl","IS_MSIMRequest","Error while receiving requests");
		return false;
	}
	return true;
}//end IS_MSIMRequest
