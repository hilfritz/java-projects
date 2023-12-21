// IPActionMap.cpp: implementation of the CIPActionMap class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "IPActionMap.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CIPActionMap::CIPActionMap()
{
}

CIPActionMap::~CIPActionMap()
{

}

CIPActionMap::CIPActionMap(CString eqtID,float km, CString incRd, int incDir, int incLoctype,int incLoccode, CString incLocdetail, long eqtLink, long Flink, long Tlink,bool isStored)
{
	try{
		setEqtID(eqtID);
		setKmMark(km);
		setFLink(Flink);
		setTLink(Tlink);
		setEqtLink(eqtLink);
		setIncRd(incRd);
		setIncLocType(incLoctype);
		setIncLocCode(incLoccode);
		setIncDir(incDir);
		setIncLocDetail(incLocdetail);
		setIsStoredInDB(isStored);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CIPActionMap","constructor",e.what());
		throw; //rethrow exception
	}
}//constructor

void CIPActionMap::setEqtID(CString value){
	CString msg;
	if(value.GetLength()>0){
//		CLogger::writeLog(CLogger::ERR,"CIPActionMap","setEqtID",value);
		EQT_ID=value;

//		if(value.Find("lus")>=0){
		if(value.Find(CSimPty::EQTSUFFIX_LUS)>=0){
			EQT_TYPE=CSimPty::IP_CTR_LUS;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_TID)>=0){
			EQT_TYPE=CSimPty::IP_CTR_TID;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_TMD)>=0){
			EQT_TYPE=CSimPty::IP_CTR_TMD;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_TTD)>=0){
			EQT_TYPE=CSimPty::IP_CTR_TTD;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_TED)>=0){
			EQT_TYPE=CSimPty::IP_CTR_TED;	
		}
		//KPE
		else if(value.Find(CSimPty::EQTSUFFIX_KPELUS)>=0){
			EQT_TYPE=CSimPty::IP_CTR_KPELUS;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_KPETID)>=0){
			EQT_TYPE=CSimPty::IP_CTR_KPETID;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_KPEAVMS)>=0){
			EQT_TYPE=CSimPty::IP_CTR_KPEAVMS;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_KPEEVMS)>=0){
			EQT_TYPE=CSimPty::IP_CTR_KPEEVMS;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_KPETVMS)>=0){
			EQT_TYPE=CSimPty::IP_CTR_KPETVMS;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_KPETLED)>=0){
			EQT_TYPE=CSimPty::IP_CTR_KPETLED;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_KPETFS)>=0){
			EQT_TYPE=CSimPty::IP_CTR_KPETFS;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_KPEVSL)>=0){
			EQT_TYPE=CSimPty::IP_CTR_KPEVSL;	
		}
		else if(value.Find(CSimPty::EQTSUFFIX_KPEBARRIER)>=0){
			EQT_TYPE=CSimPty::IP_CTR_KPEBARRIER;	
		}
		else{
			EQT_TYPE="UNKNOWN";
		}
	}else{
		msg.Format("Invalid EQT_ID=%s",value);
		throw exception(msg);
	}
}//end setEqtID

void CIPActionMap::setKmMark(float newKm){
	if(newKm<CSimPty::NA_IR_KM || newKm>CSimPty::MAX_IR_KM)
	{		
		CString msg;
		msg.Format("KM_MARK=%g out of range",newKm);
		throw exception(msg);
	}
	else KM_MARK=newKm;
}//end setKmMark

void CIPActionMap::setFLink(long linkid){
	CString msg;
	if(linkid<CSimPty::NA_LINKID || linkid>CSimPty::MAX_LINKID){
		msg.Format("FLINK=%ld out of range",linkid);
		throw exception(msg);
	}
	else{
		FLINK=linkid;
	}
}//end setFLink

void CIPActionMap::setTLink(long linkid){
	CString msg;
	if(linkid<CSimPty::NA_LINKID || linkid>CSimPty::MAX_LINKID){
		msg.Format("TLINK=%ld out of range",linkid);
		throw exception(msg);
	}
	else{
		TLINK=linkid;
	}
}//end setTLink

void CIPActionMap::setEqtLink(long linkid){
	CString msg;
	if(linkid<CSimPty::NA_LINKID || linkid>CSimPty::MAX_LINKID){
		msg.Format("EQTLINK=%ld out of range",linkid);
		throw exception(msg);
	}
	else{
		EQTLINK=linkid;
	}
}//end setEqtLink

void CIPActionMap::setIsStoredInDB(bool isStored){
	isStoredInDB=isStored;
}

void CIPActionMap::setIncRd(CString newRd){
	CString msg;
	if(newRd.GetLength()<=0 || newRd.GetLength()>CSimPty::MAX_IR_RDNAME)
	{
		CString msg;
		msg.Format("INC_RD=%s out of range",newRd);
		throw exception(msg);
	}
	else{
		INC_RD=newRd;
	}
}//end setIncRd

void CIPActionMap::setIncLocType(int newLocType){
	CString msg;
	INC_LOCTYPE=newLocType;
	if(INC_LOCTYPE!=CSimPty::IR_LOCTYPE_EWAY 
		&& INC_LOCTYPE!=CSimPty::IR_LOCTYPE_TUN 
		&& INC_LOCTYPE!=CSimPty::IR_LOCTYPE_ART 
		&& INC_LOCTYPE!=CSimPty::IR_LOCTYPE_EA
		&& INC_LOCTYPE!=CSimPty::NA_IR_LOCTYPE)
	{
		CString msg;
		msg.Format("INC_LOCTYPE=%d unknown value",INC_LOCTYPE);
		throw exception(msg);
	}
}

void CIPActionMap::setIncLocCode(int newLocCode){
	CString msg;
	INC_LOCCODE=newLocCode;
	if(INC_LOCCODE!=CSimPty::IR_LOCCODE_MAIN 
		&& INC_LOCCODE!=CSimPty::IR_LOCCODE_EXI
		&& INC_LOCCODE!=CSimPty::IR_LOCCODE_ENT
		&& INC_LOCCODE!=CSimPty::IR_LOCCODE_JUNC
		&& INC_LOCCODE!=CSimPty::IR_LOCCODE_ENT_TO_EAC
		&& INC_LOCCODE!=CSimPty::IR_LOCCODE_EXI_FROM_EAC
		&& INC_LOCCODE!=CSimPty::IR_LOCCODE_FLYOVER
		&& INC_LOCCODE!=CSimPty::IR_LOCCODE_UNDERPASS
		&& INC_LOCCODE!=CSimPty::NA_IR_LOCCODE )
	{
		CString msg;
		msg.Format("INC_LOCCODE=%d unknown value",INC_LOCCODE);
		throw exception(msg);
	}
}

void CIPActionMap::setIncDir(int newDir){
	CString msg;
	INC_DIR=newDir;
	if(INC_DIR!=CSimPty::IR_DIR_FT && INC_DIR!=CSimPty::IR_DIR_TF && 
		INC_DIR!=CSimPty::NA_IR_DIR)
	{
		CString msg;
		msg.Format("INC_DIR=%d out of range",INC_DIR);
		throw exception(msg);
	}
}

void CIPActionMap::setIncLocDetail(CString newLocDet){
	CString msg;
	if(newLocDet.GetLength()<=0 || newLocDet.GetLength()>CSimPty::MAX_IR_RDNAME)
	{
		CString msg;
		msg.Format("INC_LOCDETAIL=%s out of range",newLocDet);
		throw exception(msg);
	}
	else{
		INC_LOCDETAIL=newLocDet;
	}
}

CString CIPActionMap::getEqtID(){
	return EQT_ID;
}

float CIPActionMap::getKmMark(){
	return KM_MARK;
}

long CIPActionMap::getFLink(){
	return FLINK;
}

long CIPActionMap::getTLink(){
	return TLINK;
}

long CIPActionMap::getEqtLink(){
	return EQTLINK;
}

CString CIPActionMap::getIncRd(){
	return INC_RD;
}

int CIPActionMap::getIncLocType(){
	return INC_LOCTYPE;
}

int CIPActionMap::getIncLocCode(){
	return INC_LOCCODE;
}

bool CIPActionMap::getIsStoredInDB(){
	return isStoredInDB;
}

int CIPActionMap::getIncDir(){
	return INC_DIR;
}

CString CIPActionMap::getIncLocDetail(){
	return INC_LOCDETAIL;
}

CString CIPActionMap::getEqtType(){
	return EQT_TYPE;
}

void CIPActionMap::copyActionMap(CIPActionMap* oriAct)
{
	try{
		setEqtID(oriAct->getEqtID());
		setKmMark(oriAct->getKmMark());
		setFLink(oriAct->getFLink());
		setTLink(oriAct->getTLink());
		setEqtLink(oriAct->getEqtLink());
		setIncRd(oriAct->getIncRd());
		setIncLocType(oriAct->getIncLocType());
		setIncLocCode(oriAct->getIncLocCode());
		setIncDir(oriAct->getIncDir());
		setIncLocDetail(oriAct->getIncLocDetail());
		setIsStoredInDB(oriAct->getIsStoredInDB());
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CIPActionMap","copyActionMap",e.what());
		throw; //rethrow exception
	}
}
