// IPCmd.cpp: implementation of the CIPCmd class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "IPCmd.h"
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

CIPCmd::CIPCmd()
{

}

CIPCmd::~CIPCmd()
{

}

CIPCmd::CIPCmd(const itransport::structIPCmd& _ipcmd)
{
	try{
		setCmdID(_ipcmd.cmd_id);
		setSysID(_ipcmd.sys_id);
		setEqtCtrType(_ipcmd.eqt_ctrl_type);
		setEqtSiteID(_ipcmd.eqt_site_id);
		setCmdParam(_ipcmd.cmd_parameter_list);
		setCmdStatus(_ipcmd.cmd_status);
		setAck(_ipcmd.ack);
		setOpeStatus(_ipcmd.eqt_ope_status);
		setTaggingStatus(_ipcmd.eqt_tagging_status);
		//for KPE only
		setLocType(CSimPty::NA_IR_LOCTYPE);
		setLocCode(CSimPty::NA_IR_LOCCODE);
		setDir(CSimPty::NA_IR_DIR);
		setRdname(" ");
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::WARN,"CIPCmd","constructor",e.what());
		throw; //rethrow exception
	}
}

void CIPCmd::setCmdID(CORBA::Long newCmdID)
{
	if(newCmdID<CSimPty::NA_IP_CMDID || newCmdID>CSimPty::MAX_IP_CMDID){
		CString msg;
		msg.Format("CMD_ID=%ld out of range",newCmdID);
		throw exception(msg);
	}
	else CMD_ID=newCmdID;
}


void CIPCmd::setAck(CORBA::Long newAck)
{
	/* no need validity check
	if(ACK<CSimPty::NA_IP_CMDID || ACK>CSimPty::MAX_IP_CMDID){
		CString msg;
		msg.Format("ACK=%ld out of range",newAck);
		throw exception(msg);
	}
	else ACK=newAck;*/

	ACK=newAck;
}

void CIPCmd::setSysID(CORBA::String_var newSysid)
{
	CString msg;
	SYS_ID=newSysid;
	if(SYS_ID.Compare(CSimPty::IP_SYS_GL)==0 
		|| SYS_ID.Compare(CSimPty::IP_SYS_DL)==0 
		|| SYS_ID.Compare(CSimPty::IP_SYS_IT)==0)
	{
		msg.Format("Not simulating SYS_ID=%s",SYS_ID);
		throw exception(msg);
	}
	if(SYS_ID.Compare(CSimPty::IP_SYS_DL)!=0 && SYS_ID.Compare(CSimPty::IP_SYS_EM)!=0 && SYS_ID.Compare(CSimPty::IP_SYS_GL)!=0 && 
		SYS_ID.Compare(CSimPty::IP_SYS_IT)!=0 &&
		SYS_ID.Compare(CSimPty::IP_SYS_ST)!=0 &&
		SYS_ID.Compare(CSimPty::IP_SYS_EA)!=0 &&
		SYS_ID.Compare(CSimPty::IP_SYS_KPE)!=0)
	{
		msg.Format("SYS_ID=%s unknown value",newSysid);
		throw exception(msg);
	}
}

void CIPCmd::setSysID(CString newSysid)
{
	CString msg;
	SYS_ID=newSysid;
	if(SYS_ID.Compare(CSimPty::IP_SYS_GL)==0 || SYS_ID.Compare(CSimPty::IP_SYS_DL)==0 || SYS_ID.Compare(CSimPty::IP_SYS_IT)==0)
	{
		msg.Format("Not simulating SYS_ID=%s",SYS_ID);
		throw exception(msg);
	}
	if(SYS_ID.Compare(CSimPty::IP_SYS_DL)!=0 && SYS_ID.Compare(CSimPty::IP_SYS_EM)!=0 && SYS_ID.Compare(CSimPty::IP_SYS_GL)!=0 && 
		SYS_ID.Compare(CSimPty::IP_SYS_IT)!=0 &&
		SYS_ID.Compare(CSimPty::IP_SYS_ST)!=0 &&
		SYS_ID.Compare(CSimPty::IP_SYS_EA)!=0 &&
		SYS_ID.Compare(CSimPty::IP_SYS_KPE)!=0)

	{
		msg.Format("SYS_ID=%s unknown value",newSysid);
		throw exception(msg);
	}	
}

void CIPCmd::setEqtCtrType(CORBA::String_var newCtrType)
{
	CString msg;
	CTRL_TYPE=newCtrType;
	//If any of the following types, no need to simulate in AIMSUN
	if(CTRL_TYPE.Compare(CSimPty::IP_CTR_FAX)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_PAGE)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_PHONE)==0)
	{
		msg.Format("Not simulating CTRL_TYPE=%s",CTRL_TYPE);
		throw exception(msg);
	}
	else if(CTRL_TYPE.Compare(CSimPty::IP_CTR_SP)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_CL)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_LP)==0 ||
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_OP)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_APS)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_AL)==0 ||
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_GWR)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_DP)==0)
	{
		msg.Format("Not simulating CTRL_TYPE=%s",CTRL_TYPE);
		throw exception(msg);
	}
	else if(CTRL_TYPE.Compare(CSimPty::IP_CTR_TID)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_TED)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_TMD)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_TTD)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_TSD)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_LUS)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_SP)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_CL)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_LP)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_OP)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_APS)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_AL)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_GWR)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_DP)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_KPELUS)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_KPETID)!=0 &&CTRL_TYPE.Compare(CSimPty::IP_CTR_KPEAVMS)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_KPEEVMS)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_KPETVMS)!=0 &&CTRL_TYPE.Compare(CSimPty::IP_CTR_KPETLED)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_KPETFS)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_KPEVSL)!=0  && CTRL_TYPE.Compare(CSimPty::IP_CTR_KPEBARRIER)!=0 
	   && CTRL_TYPE.Compare(CSimPty::IP_CTR_EARVMS)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_EACVMS)!=0)
	{
		msg.Format("CTRL_TYPE=%s unknown type",CTRL_TYPE);
		throw exception(msg);
	}
}

void CIPCmd::setEqtCtrType(CString newCtrType)
{
	CString msg;
	CTRL_TYPE=newCtrType;
	//If any of the following types, no need to simulate in AIMSUN
	if(CTRL_TYPE.Compare(CSimPty::IP_CTR_FAX)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_PAGE)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_PHONE)==0)
	{
		msg.Format("Not simulating CTRL_TYPE=%s",CTRL_TYPE);
		throw exception(msg);
	}
	else if(CTRL_TYPE.Compare(CSimPty::IP_CTR_SP)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_CL)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_LP)==0 ||
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_OP)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_APS)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_AL)==0 ||
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_GWR)==0 || CTRL_TYPE.Compare(CSimPty::IP_CTR_DP)==0)
	{
		msg.Format("Not simulating CTRL_TYPE=%s",CTRL_TYPE);
		throw exception(msg);
	}
	else if(CTRL_TYPE.Compare(CSimPty::IP_CTR_TID)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_TED)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_TMD)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_TTD)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_TSD)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_LUS)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_SP)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_CL)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_LP)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_OP)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_APS)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_AL)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_GWR)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_DP)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_KPELUS)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_KPETID)!=0 &&CTRL_TYPE.Compare(CSimPty::IP_CTR_KPEAVMS)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_KPEEVMS)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_KPETVMS)!=0 &&CTRL_TYPE.Compare(CSimPty::IP_CTR_KPETLED)!=0 &&
	   CTRL_TYPE.Compare(CSimPty::IP_CTR_KPETFS)!=0 && CTRL_TYPE.Compare(CSimPty::IP_CTR_KPEVSL)!=0  && CTRL_TYPE.Compare(CSimPty::IP_CTR_KPEBARRIER)!=0 )
	{
		msg.Format("CTRL_TYPE=%s unknown type",CTRL_TYPE);
		throw exception(msg);
	}
}

void CIPCmd::setEqtSiteID(CORBA::String_var newSiteID)
{
	SITE_ID=newSiteID;
}

void CIPCmd::setEqtSiteID(CString newSiteID)
{
	SITE_ID=newSiteID;
}


void CIPCmd::setCmdParam(CORBA::String_var newCmdParam)
{
	CMD_PARAM=newCmdParam;
}

void CIPCmd::setCmdParam(CString newCmdParam)
{
	CMD_PARAM=newCmdParam;
}

void CIPCmd::setCmdStatus(CORBA::String_var newCmdStatus)
{
	CMD_STATUS=newCmdStatus;
	if(CMD_STATUS.GetLength()<0 || CMD_STATUS.GetLength()>2)
	{
		CString msg;
		msg.Format("CMD_STATUS=%s out of range",newCmdStatus);
		throw exception(msg);
	}
}

void CIPCmd::setCmdStatus(CString newCmdStatus)
{
	CMD_STATUS=newCmdStatus;
	if(CMD_STATUS.GetLength()<0 || CMD_STATUS.GetLength()>2)
	{
		CString msg;
		msg.Format("CMD_STATUS=%s out of range",newCmdStatus);
		throw exception(msg);
	}
}

void CIPCmd::setOpeStatus(CORBA::String_var newOpeStatus)
{
	OPE_STATUS=newOpeStatus;
	//No need validity check cos not using this variable
/*	if(OPE_STATUS.GetLength()<0 || OPE_STATUS.GetLength()>2)
	{
		CString msg;
		msg.Format("OPE_STATUS=%s out of range",newOpeStatus);
		throw exception(msg);
	}*/
}

void CIPCmd::setOpeStatus(CString newOpeStatus)
{
	OPE_STATUS=newOpeStatus;
	//No need validity check cos not using this variable
/*	if(OPE_STATUS.GetLength()<0 || OPE_STATUS.GetLength()>2)
	{
		CString msg;
		msg.Format("OPE_STATUS=%s out of range",newOpeStatus);
		throw exception(msg);
	}*/
}

void CIPCmd::setTaggingStatus(CString newTagStatus)
{
	TAGGING_STATUS=newTagStatus;
	//No need validity check cos not using this variable
/*	if(TAGGING_STATUS.GetLength()<0 || TAGGING_STATUS.GetLength()>2)
	{
		CString msg;
		msg.Format("TAGGING_STATUS=%s out of range",newTagStatus);
		throw exception(msg);
	}*/
}

void CIPCmd::setTaggingStatus(CORBA::String_var newTagStatus)
{
	TAGGING_STATUS=newTagStatus;
	//No need validity check cos not using this variable
/*	if(TAGGING_STATUS.GetLength()<0 || TAGGING_STATUS.GetLength()>2)
	{
		CString msg;
		msg.Format("TAGGING_STATUS=%s out of range",newTagStatus);
		throw exception(msg);
	}*/
}
	
long CIPCmd::getCmdID()
{
	return CMD_ID;
}

long CIPCmd::getAck()
{
	return ACK;
}

CString CIPCmd::getSysID()
{
	return SYS_ID;
}

CString CIPCmd::getEqtCtrType()
{
	return CTRL_TYPE;
}

CString CIPCmd::getEqtSiteID()
{
	return SITE_ID;
}

CString CIPCmd::getCmdParam()
{
	return CMD_PARAM;
}

CString CIPCmd::getCmdStatus()
{
	return CMD_STATUS;
}

CString CIPCmd::getOpeStatus()
{
	return OPE_STATUS;
}

CString CIPCmd::getTaggingStatus()
{
	return TAGGING_STATUS;
}

void CIPCmd::setLocType(int newValue)
{
	if(newValue!=CSimPty::NA_IR_LOCTYPE && newValue!=CSimPty::IR_LOCTYPE_EWAY &&
		newValue!=CSimPty::IR_LOCTYPE_TUN && newValue!=CSimPty::IR_LOCTYPE_ART
		&& newValue!=CSimPty::IR_LOCTYPE_EA){
		CString msg;
		msg.Format("LOCTYPE=%d out of range",newValue);
		throw exception(msg);
	}
	else LOCTYPE=newValue;
}

void CIPCmd::setLocCode(int newValue)
{
	if(newValue!=CSimPty::NA_IR_LOCCODE && newValue!=CSimPty::IR_LOCCODE_MAIN &&
		newValue!=CSimPty::IR_LOCCODE_EXI && newValue!=CSimPty::IR_LOCCODE_ENT){
		CString msg;
		msg.Format("LOCCODE=%d out of range",newValue);
		throw exception(msg);
	}
	else LOCCODE=newValue;
}

void CIPCmd::setDir(int newValue)
{
	if(newValue!=CSimPty::NA_IR_DIR && newValue!=CSimPty::IR_DIR_FT &&
		newValue!=CSimPty::IR_DIR_TF){
		CString msg;
		msg.Format("DIR=%d out of range",newValue);
		throw exception(msg);
	}
	else DIR=newValue;
}

void CIPCmd::setRdname(CString newValue)
{
	if(newValue.GetLength()<1){
		CString msg;
		msg.Format("RDNAME=%s out of range",newValue);
		throw exception(msg);
	}
	else RDNAME=newValue;
}

int CIPCmd::getLocType()
{
	return LOCTYPE;
}

int CIPCmd::getLocCode()
{
	return LOCCODE;
}

int CIPCmd::getDir()
{
	return DIR;
}

CString CIPCmd::getRdname()
{
	return RDNAME;
}
