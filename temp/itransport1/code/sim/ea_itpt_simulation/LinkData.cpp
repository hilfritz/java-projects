// LinkData.cpp: implementation of the CLinkData class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "LinkData.h"
#include "SimPty.h"
#include "time.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CLinkData::CLinkData()
{ //Must be empty constructor else CList won't work
/*	try{ //set default param
		setSectionID(CSimPty::NA_LINKID); 
		setExternalID(CSimPty::NA_LINKID);
		setLinkLength(CSimPty::NA_LK_LENGTH);
		setVehType(CSimPty::VEH_ALL);
		setInitialTime(CSimPty::NA_TIME);
		setEndTime(CSimPty::NA_TIME);
		setSpeed(CSimPty::NA_LK_SPD);
		setVolume(CSimPty::NA_LK_VOL);
		setTravelTime(CSimPty::NA_LK_TTIME);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CLinkData","constructor",e.what());
		throw; //rethrow exception
	}*/
}

CLinkData::~CLinkData()
{

}

//Itransport link constructor
CLinkData::CLinkData(long sectID, long externalID,float linklength,int vehType,CTime initime,CTime endtime, float speed, int vol,int traveltime)
{
	try{

		setSectionID(sectID); //Unable to know AIMSUN NG section id, just set a default value
		setExternalID(externalID);
		setLinkLength(linklength);
		setVehType(vehType);
		setInitialCTime(initime);
		setEndCTime(endtime);
		setSpeed(speed);
		setVolume(vol);
		setTravelTime(traveltime);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CLinkData","constructor",e.what());
		throw; //rethrow exception
	}
}//end constructor for itpt link

void CLinkData::setSectionID(long newID)
{
	if(newID<CSimPty::NA_LINKID)
	{
		CString msg;
		msg.Format("section_ID=%ld out of range",newID);
		throw exception(msg);
	}
	else section_ID=newID;
}

void CLinkData::setExternalID(long newID)
{
	if(newID<CSimPty::NA_LINKID)
	{
		CString msg;
		msg.Format("external_ID=%ld out of range",newID);
		throw exception(msg);
	}
	else external_ID=newID;
}

void CLinkData::setDetExtID(CString newID)
{
	if(newID.GetLength()<=0)
	{
		CString msg;
		msg.Format("det_ExternalID=%s out of range",newID);
		throw exception(msg);
	}
	else det_ExternalID=newID;
}

void CLinkData::setInitialTime(int newtime)
{
	try{
		CString msg;
		int hour=newtime/3600;
		int minute=(newtime-hour*60)%60;
		int second=newtime-hour*3600-minute*60;
		if(hour<0 || hour>24)
		{
			msg.Format("hour=%d out of range",hour);
			throw exception(msg);
		}
		else if(minute<0 || minute>60)
		{
			msg.Format("minute=%d out of range",minute);
			throw exception(msg);
		}
		else if(second<0 || second>60)
		{
			msg.Format("second=%d out of range",second);
			throw exception(msg);
		}
		else ini_time=CTime(1970,1,1,hour,minute,second);
	}
	catch(exception &e){
		throw;
	}
}

void CLinkData::setEndTime(int newtime)
{
	try{
		CString msg;
		int hour=newtime/3600;
		int minute=(newtime-hour*60)%60;
		int second=newtime-hour*3600-minute*60;
		if(hour<0 || hour>24)
		{
			msg.Format("hour=%d out of range",hour);
			throw exception(msg);
		}
		else if(minute<0 || minute>60)
		{
			msg.Format("minute=%d out of range",minute);
			throw exception(msg);
		}
		else if(second<0 || second>60)
		{
			msg.Format("second=%d out of range",second);
			throw exception(msg);
		}
		else end_time=CTime(1970,1,1,hour,minute,second);
	}
	catch(exception &e){
		throw;
	}
}

void CLinkData::setInitialCTime(CTime newCtime)
{
	ini_time=newCtime;
}


void CLinkData::setEndCTime(CTime newCtime)
{
	end_time=newCtime;
}

void CLinkData::setTravelTime(int newtime)
{
	if(newtime<CSimPty::NA_LK_TTIME || newtime>CSimPty::MAX_LK_TTIME)
	{
		CString msg;
		msg.Format("traveltime=%d out of range",newtime);
		throw exception(msg);
	}
	else traveltime=newtime;
}

void CLinkData::setSpeed(float newspd)
{
	if(newspd<CSimPty::NA_LK_SPD || newspd>CSimPty::MAX_LK_SPD)
	{
		CString msg;
		msg.Format("speed=%g out of range",newspd);
		throw exception(msg);
	}
	else speed=newspd;
}

void CLinkData::setLinkLength(float newlength)
{
	if(newlength<CSimPty::NA_LK_LENGTH || newlength>CSimPty::MAX_LK_LENGTH)
	{
		CString msg;
		msg.Format("LinkLength=%g out of range",newlength);
		throw exception(msg);
	}
	else link_length=newlength;
}

void CLinkData::setUserDefCost(float newvalue)
{
	if(newvalue<CSimPty::NA_LK_UDC)
	{
		CString msg;
		msg.Format("userDefCost=%g out of range",newvalue);
		throw exception(msg);
	}
	else userDefCost=newvalue;
}

void CLinkData::setVolume(int newvol)
{
	if(newvol<CSimPty::NA_LK_VOL || newvol>CSimPty::MAX_LK_VOL)
	{
		CString msg;
		msg.Format("volume=%ld out of range",newvol);
		throw exception(msg);
	}
	else volume=newvol;
}

void CLinkData::setVolumeDev(float newvol)
{
	if(newvol<0.0 || newvol>(float) CSimPty::MAX_LK_VOL)
	{
		CString msg;
		msg.Format("devVolume=%g out of range",newvol);
		throw exception(msg);
	}
	else devVolume=newvol;
}

void CLinkData::setVolumeMin(int newvol)
{
	if(newvol<CSimPty::NA_LK_VOL || newvol>CSimPty::MAX_LK_VOL)
	{
		CString msg;
		msg.Format("minVolume=%d out of range",newvol);
		throw exception(msg);
	}
	else minVolume=newvol;
}

void CLinkData::setVolumeMax(int newvol)
{
	if(newvol<CSimPty::NA_LK_VOL || newvol>CSimPty::MAX_LK_VOL)
	{
		CString msg;
		msg.Format("maxVolume=%d out of range",newvol);
		throw exception(msg);
	}
	else maxVolume=newvol;
}

void CLinkData::setVehType(int newtype)
{
	if(newtype!=CSimPty::VEH_CARTAXI && newtype!=CSimPty::VEH_LGV &&
	  newtype!=CSimPty::VEH_HGVBUS && newtype!=CSimPty::VEH_ALL)
	{
		CString msg;
		msg.Format("VehType=%d unknown",newtype);
		throw exception(msg);
	}
	else veh_type=newtype;
}

void CLinkData::setNumLane(int newvalue)
{
	if(newvalue<CSimPty::NA_IR_LANEID || newvalue>CSimPty::MAX_IR_LANEID)
	{
		CString msg;
		msg.Format("NumLane=%d unknown",newvalue);
		throw exception(msg);
	}
	else numLane=newvalue;
}

long CLinkData::getSectionID()
{
	return section_ID;
}

long CLinkData::getExternalID()
{
	return external_ID;
}

CString CLinkData::getDetExtID()
{
	return det_ExternalID;
}

int CLinkData::getInitialTime() //in sec
{
	return (ini_time.GetHour()*3600+ini_time.GetMinute()*60+ini_time.GetSecond());
}

CTime CLinkData::getInitialCTime() 
{
	return ini_time;
}

CTime CLinkData::getEndCTime() 
{
	return end_time;
}

int CLinkData::getTravelTime() //in sec
{
	return traveltime;
}

int CLinkData::getEndTime() //in sec
{
	return (end_time.GetHour()*3600+end_time.GetMinute()*60+end_time.GetSecond());
}

float CLinkData::getSpeed()
{
	return speed;
}

float CLinkData::getLinkLength()
{
	return link_length;
}

float CLinkData::getUserDefCost()
{
	return userDefCost;
}

int CLinkData::getVolume()
{
	return volume;
}

float CLinkData::getVolumeDev()
{
	return devVolume;
}

int CLinkData::getVolumeMin()
{
	return minVolume;
}

int CLinkData::getVolumeMax()
{
	return maxVolume;
}

int CLinkData::getVehType()
{
	return veh_type;
}

int CLinkData::getNumLane()
{
	return numLane;
}