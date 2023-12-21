// DetData.cpp: implementation of the CDetData class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "DetData.h"
#include "SimPty.h"
#include "time.h"

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CDetData::CDetData()
{//Must be empty constructor else CList won't work
}

CDetData::~CDetData()
{
}

CDetData::CDetData(long det_ID, CString externalID,CString det_Name,int vehType,CTime initime,CTime endtime, float speed, int count,float occ,float density,float headway){
	try{
		setDetectorID(det_ID); //Unable to know AIMSUN NG section id, just set a default value
		setExternalID(externalID);
		setDetName(det_Name);
		setVehType(vehType);
		setInitialCTime(initime);
		setEndCTime(endtime);
		setSpeed(speed);
		setCount(count);
		setOccupancy(occ);
		setHeadway(headway);
		setDensity(density);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDetData","constructor",e.what());
		throw; //rethrow exception
	}
}//end constructor for detector

void CDetData::setDetectorID(long newID){
	if(newID<CSimPty::NA_DETID)
	{
		CString msg;
		msg.Format("CDetData: det_ID=%ld out of range",newID);
		throw exception(msg);
	}
	else det_ID=newID;
}

void CDetData::setExternalID(CString newID){
	if(newID.GetLength()<=0)
	{
		CString msg;
		msg.Format("CDetData: external_ID=%s unknown",newID);
		throw exception(msg);
	}
	else external_ID=newID;
}

void CDetData::setDetName(CString newName){
	if(newName.GetLength()<=0)
	{
		CString msg;
		msg.Format("CDetData: det_Name=%s unknown",newName);
		throw exception(msg);
	}
	else det_Name=newName;
}

void CDetData::setInitialTime(int newtime){
	try{
		CString msg;
		int hour=newtime/3600;
		int minute=(newtime-hour*60)%60;
		int second=newtime-hour*3600-minute*60;
		if(hour<0 || hour>24)
		{
			msg.Format("CDetData: hour=%d out of range",hour);
			throw exception(msg);
		}
		else if(minute<0 || minute>60)
		{
			msg.Format("CDetData: minute=%d out of range",minute);
			throw exception(msg);
		}
		else if(second<0 || second>60)
		{
			msg.Format("CDetData: second=%d out of range",second);
			throw exception(msg);
		}
		else ini_time=CTime(1970,1,1,hour,minute,second);
	}
	catch(exception &e){
		throw;
	}
}

void CDetData::setEndTime(int newtime){
	try{
		CString msg;
		int hour=newtime/3600;
		int minute=(newtime-hour*60)%60;
		int second=newtime-hour*3600-minute*60;
		if(hour<0 || hour>24)
		{
			msg.Format("CDetData: hour=%d out of range",hour);
			throw exception(msg);
		}
		else if(minute<0 || minute>60)
		{
			msg.Format("CDetData: minute=%d out of range",minute);
			throw exception(msg);
		}
		else if(second<0 || second>60)
		{
			msg.Format("CDetData: second=%d out of range",second);
			throw exception(msg);
		}
		else end_time=CTime(1970,1,1,hour,minute,second);
	}
	catch(exception &e){
		throw;
	}
}

void CDetData::setInitialCTime(CTime newCtime){
	ini_time=newCtime;
}

void CDetData::setEndCTime(CTime newCtime){
	end_time=newCtime;
}

void CDetData::setVehType(int newtype){
	if(newtype!=CSimPty::VEH_CARTAXI && newtype!=CSimPty::VEH_LGV &&
	  newtype!=CSimPty::VEH_HGVBUS && newtype!=CSimPty::VEH_ALL)
	{
		CString msg;
		msg.Format("CDetData: VehType=%d unknown",newtype);
		throw exception(msg);
	}
	else veh_type=newtype;
}

void CDetData::setSpeed(float newspd){
	if(newspd<CSimPty::NA_LK_SPD || newspd>CSimPty::MAX_LK_SPD)
	{
		CString msg;
		msg.Format("CDetData: speed=%g out of range",newspd);
		throw exception(msg);
	}
	else speed=newspd;
}

void CDetData::setCount(int newvalue){
	if(newvalue<CSimPty::NA_LK_VOL || newvalue>CSimPty::MAX_LK_VOL)
	{
		CString msg;
		msg.Format("CDetData: count=%d out of range",newvalue);
		throw exception(msg);
	}
	else count=newvalue;
}

void CDetData::setOccupancy(float newvalue){
	if(newvalue<CSimPty::NA_LK_OCC || newvalue>CSimPty::MAX_LK_OCC)
	{
		CString msg;
		msg.Format("CDetData: occ=%g out of range",newvalue);
		throw exception(msg);
	}
	else occ=newvalue;
}

void CDetData::setDensity(float newvalue){
	if(newvalue<CSimPty::NA_LK_DENSITY || newvalue>CSimPty::MAX_LK_DENSITY)
	{
		CString msg;
		msg.Format("CDetData: density=%g out of range",newvalue);
		throw exception(msg);
	}
	else density=newvalue;
}

void CDetData::setHeadway(float newvalue){
	if(newvalue<CSimPty::NA_LK_HEADWAY || newvalue>CSimPty::MAX_LK_HEADWAY)
	{
		CString msg;
		msg.Format("CDetData: headway=%g out of range",newvalue);
		throw exception(msg);
	}
	else headway=newvalue;
}	

long CDetData::getDetectorID(){
	return det_ID;
}

CString CDetData::getExternalID(){
	return external_ID;
}

CString CDetData::getDetName(){
	return det_Name;
}

int CDetData::getInitialTime(){
	return (ini_time.GetHour()*3600+ini_time.GetMinute()*60+ini_time.GetSecond());
}

int CDetData::getEndTime(){
	return (end_time.GetHour()*3600+end_time.GetMinute()*60+end_time.GetSecond());
}

float CDetData::getSpeed(){
	return speed;
}

int CDetData::getCount(){
	return count;
}

int CDetData::getVehType(){
	return veh_type;
}

float CDetData::getOccupancy(){
	return occ;
}

float CDetData::getDensity(){
	return density;
}

float CDetData::getHeadway(){
	return headway;
}


