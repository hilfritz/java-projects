#if !defined(AFX_SIMREQUEST_H__8812B4FE_9A77_4EA4_A86D_B03C7DB0B4EE__INCLUDED_)
#define AFX_SIMREQUEST_H__8812B4FE_9A77_4EA4_A86D_B03C7DB0B4EE__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "SimIR.h"
#include "SimIP.h"
#include <vector> 

/**
 * <p>Title: SimRequest</p>
 * <p>Description: Object to store Simulation Request data</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class CSimRequest  
{
public:
	CSimRequest();
	virtual ~CSimRequest();

	CSimRequest(int reqID, int reqCtr, const char *reqtype,CTime startTime,int durationInMin, int range, const char *zoneidlist,int detDataInt, int statDataInt);
	//Methods
	void setReqID(int newID);
	void setReqCtr(int newCtr);
	void setReqType(const char* newType);
	void setStartTime(CTime newCTime);
	void setDurationInSec(int newDurInSec);
	void setRange(int newRangeInMeter);
	void setStatisticsIntervalInSec(int newIntInSec);

	int getReqID();
	int getReqCtr();
	CString getReqType();
	int getCatAndHourOfDay();
	CTime getStartCTime();
	CTime getEndCTime();
	int getDurationInSec();  //In Sec
	int getStartTimeInSec();//Convert CTime to seconds
	int getEndTimeInSec();//Convert CTime to seconds
	int getStartDateInInt();//Convert CTime to seconds
	int getEndDateInInt();//Convert CTime to seconds
	int getRange();
	int getStatisticsIntervalInSec();
	void resetODList();
	void setMatchedODToList(int zoneID, int vehType,int odID);

	//New 
	void setDetectionIntervalInSec(int newIntInSec);
	int getDetectionIntervalInSec();
	void setZoneIDList(const char* zoneList);
	int getNumZoneIDInList();
	int getZoneIDFromList(int index);
	void setODListForCalib(const char* odList);
	void setExptIDListForCalib(CString exptList);  //only for Calibration, can you set your own
	CString deriveExptIDList();
	CString deriveODList();
	CString getZoneScenarioList();
	CString getZoneProblemNetList();

private:
	int REQ_ID;
	int REQ_CTR;
	CString REQ_TYPE;
	CTime SIM_STARTTIME;
	CTime SIM_ENDTIME;
	int DURATION; //In Seconds
	int RANGE; //In meters
	int DAYCAT_HROFDAY;
	int STATINT; //statistics collection interval in seconds
	int DETINT; //statistics collection interval in seconds

	//Called everytime SImSTarttime is set
	void setCatAndHourOfDay(CTime startTime);

	// Island, Z1,Z2,Z3,Z4,Z5. 0 means island
	vector< int> vtr_ZoneID;
	//this is dynamic, can be overridden by OD matcher, or get default from DayCatParam
	vector< int> vtr_CarOD;  //Indexed by Island, Z1,Z2,Z3,Z4,Z5
	vector< int> vtr_LgvOD;  //Indexed by Island, Z1,Z2,Z3,Z4,Z5
	vector< int> vtr_HgvOD;  //Indexed by Island, Z1,Z2,Z3,Z4,Z5
	//Note the below variables is more for Calib
	CString ODLIST;  //formatted to be written to input file
	CString EXPTIDLIST;
};

#endif // !defined(AFX_SIMREQUEST_H__8812B4FE_9A77_4EA4_A86D_B03C7DB0B4EE__INCLUDED_)
