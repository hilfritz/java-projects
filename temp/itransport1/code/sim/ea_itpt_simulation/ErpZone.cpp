// ErpZone.cpp: implementation of the CErpZone class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "ErpZone.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CErpZone::CErpZone()
{

}

CErpZone::~CErpZone()
{

}

CErpZone::CErpZone(CString zoneID,CTime startTime,CTime endTime,float chgCar,float chgLgv,float chgHgv){
	try{
		setZoneID(zoneID);
		setStartCTime(startTime);
		setEndCTime(endTime);
		setChgCar(chgCar);
		setChgLgv(chgLgv);
		setChgHgv(chgHgv);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CErpZone","constructor",e.what());
		throw; //rethrow exception
	}
}//end construction 

	
void CErpZone::setZoneID(CString newID){
	if(newID.GetLength()<=0)	
	{
		CString msg;
		msg.Format("zoneID=%s out of range",newID);
		throw exception(msg);
	}
	else{
		zoneID=newID;
	}
}

void CErpZone::setStartCTime(CTime newTime){
	if(newTime<CSimPty::NA_IR_CTIME){
		CString msg;
		msg.Format("startTime=%s out of range",newTime.Format("%d/%m/%Y %H:%M:%S"));
		throw exception(msg);
	}
	else{
		startTime=newTime;
	}
}

void CErpZone::setEndCTime(CTime newTime){
	if(newTime<CSimPty::NA_IR_CTIME){
		CString msg;
		msg.Format("endTime=%s out of range",newTime.Format("%d/%m/%Y %H:%M:%S"));
		throw exception(msg);
	}
	else{
		endTime=newTime;
	}
}

void CErpZone::setChgCar(float newChg){
	if(newChg<CSimPty::NA_LK_UDC)
	{		
		CString msg;
		msg.Format("chgCar=%g out of range",newChg);
		throw exception(msg);
	}
	else chgCar=newChg;
}

void CErpZone::setChgLgv(float newChg){
	if(newChg<CSimPty::NA_LK_UDC)
	{		
		CString msg;
		msg.Format("chgLgv=%g out of range",newChg);
		throw exception(msg);
	}
	else chgLgv=newChg;
}

void CErpZone::setChgHgv(float newChg){
	if(newChg<CSimPty::NA_LK_UDC)
	{		
		CString msg;
		msg.Format("chgHgv=%g out of range",newChg);
		throw exception(msg);
	}
	else chgHgv=newChg;
}

CString CErpZone::getZoneID(){
	return zoneID;
}

CTime CErpZone::getStartCTime(){
	return startTime;
}

CTime CErpZone::getEndCTime(){
	return endTime;
}

float CErpZone::getChgCar(){
	return chgCar;
}

float CErpZone::getChgLgv(){
	return chgLgv;
}

float CErpZone::getChgHgv(){
	return chgHgv;
}

float CErpZone::computeAveUserDefCost(){
	CString msg;
	aveUseDefCost=CSimPty::NA_LK_UDC;
	try{
		//Compute Ave VOT by veh proportion. In Cents
		float aveVOT=CSimPty::RATIO_CARTAXI*CSimPty::VOT_CAR+
						CSimPty::RATIO_LGV*CSimPty::VOT_LGV+
						CSimPty::RATIO_HGVBUS*CSimPty::VOT_HGV;
	
		float aveChg=CSimPty::RATIO_CARTAXI*chgCar+CSimPty::RATIO_LGV*chgLgv+CSimPty::RATIO_HGVBUS*chgHgv;
		aveUseDefCost=aveChg*100.0*60.0/aveVOT;  //Change to cents and seconds
		msg.Format("  Zone=%s, chgCar=%g, chgLgv=%g, chgHgv=%g -->aveChg=$%g, aveVOT=%g cents/min/veh -->aveUseDefCost=%g sec/veh",
							zoneID,chgCar,chgLgv,chgHgv,aveChg,aveVOT,aveUseDefCost);
		CLogger::writeLog(CLogger::TEST,"CErpZone","computeAveUserDefCost",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CErpZone","computeAveUserDefCost",e.what());
	}
	return aveUseDefCost;
}//end computeAveUserDefCost

int CErpZone::getStartTimeInSec(){
	int timeinsec=startTime.GetHour()*3600+startTime.GetMinute()*60+startTime.GetSecond();
	return timeinsec;
}

int CErpZone::getEndTimeInSec(){
	int timeinsec=endTime.GetHour()*3600+endTime.GetMinute()*60+endTime.GetSecond();
	return timeinsec;
}

