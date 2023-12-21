// MappingBuffer.cpp: implementation of the CMappingBuffer class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "MappingBuffer.h"
#include "ZoneManager.h"
#include "TechAlarmData.h"
#include "MainFrm.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CMappingBuffer::CMappingBuffer()
{
}

CMappingBuffer::~CMappingBuffer()
{
}

//This one is kept for backward-compatibility purpose
CString CMappingBuffer::GetZoneDesc(int nZoneID)
{
	BYTE tmpID = nZoneID;

	// for equipment on connecting road between two EAC
	// the zone ID received should be from -10 to -98
	// 157 = 256 - 99
	// 246 = 256 - 10
	if ((tmpID >= 157) && (tmpID <= 246))
	{
		vms::getConnectingEACZone(tmpID);
	}

	return ZoneManager::GetZoneDesc(tmpID);
}

CString CMappingBuffer::ConvertTimeToString(long nTime)
{
	CString sTime;
	CTime curTime;

	curTime = nTime;

	if (curTime >0)
		sTime = curTime.Format( "%Y/%m/%d   %H:%M" );
	else
		sTime = _T("");

	return sTime;
}

/*
	 This function is used to return the time string in the format of
	 YYYY-MM-DD
  */
CString CMappingBuffer::ConvertIRTimeToString(long nTime)
{
	CString sTime;
	CTime curTime;

	curTime = nTime;

	if (curTime >0)
		sTime = curTime.Format( "%Y/%m/%d   %H:%M" );

	return sTime;
}

/*
The function return the TTD threshold alarm description,
returned type: CString
Param: CCM_Tech_Alarm_TTDThreshold
*/
CString CMappingBuffer::TTD_Desc(CCM_Tech_Alarm_TTDThreshold ttd_alarm)
{
	CString sTemp;
	CString desc = "Dest:";
	desc = desc+ttd_alarm.destination;
	desc = desc+",";
	desc = desc+"travel time:";
	sTemp.Format("%d",ttd_alarm.travelTime);
	desc = desc+sTemp;
	desc = desc+",";
	desc = desc+"threshold time:";

	sTemp.Format("%d",ttd_alarm.thresholdTime);
	desc = desc + sTemp;

	return desc;
}
