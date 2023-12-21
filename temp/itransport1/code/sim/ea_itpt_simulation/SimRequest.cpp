// SimRequest.cpp: implementation of the CSimRequest class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "SimRequest.h"
#include "SimIR.h"
#include "SimIP.h"
#include <vector>
#include "SimPty.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
CSimRequest::CSimRequest()
{
	try{
		resetODList();
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimRequest","empty constructor",e.what());
		throw; //rethrow exception
	}
}

CSimRequest::~CSimRequest()
{

}

CSimRequest::CSimRequest(int reqID, int reqCtr, const char *reqtype,CTime startTime,int durationInMin, int range,const char *zoneidlist,int detDataIntInSec, int statDataIntInSec)
{
	try{
		setReqID(reqID);
		setReqCtr(reqCtr);
		setReqType(reqtype);
		setStartTime(startTime);
		setDurationInSec(durationInMin*60); 
		setRange(range);
		setZoneIDList(zoneidlist);
		//No need bcos already set in setStartTime()
		//IMPORTANT - Do computation to decide on Day category and Hour of day
//		setCatAndHourOfDay(startTime);
		setDetectionIntervalInSec(detDataIntInSec);
		setStatisticsIntervalInSec(statDataIntInSec);
		resetODList();
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSimRequest","constructor",e.what());
		throw; //rethrow exception
	}
}//constructor

void CSimRequest::setReqID(int newID)
{
	if(newID<CSimPty::NA_REQID || newID>CSimPty::MAX_REQID)
	{
		CString msg;
		msg.Format("REQ_ID=%d out of range",newID);
		throw exception(msg);
	}
	else REQ_ID=newID;
}

void CSimRequest::setReqCtr(int newCtr)
{
	int maxNumJobs=86400;
	if(newCtr<CSimPty::NA_REQID || newCtr>maxNumJobs)
	{
		CString msg;
		msg.Format("REQ_CTR=%d out of range",newCtr);
		throw exception(msg);
	}
	else REQ_CTR=newCtr;
}


void CSimRequest::setZoneIDList(const char* newList)
{
	CString msg;
	char seps[]=",";
	char* token;
	char *strInput;	
	strInput=_strdup(LPCTSTR(newList)); //Converting from CString to char*
	
	if(strlen(strInput)>0){
		vtr_ZoneID.clear();  //IMPORTANT - clear first

		token = strtok(strInput, seps);
		int zoneID=0;
		while( token != NULL ) 	// While there are tokens in "string"
		{
			zoneID=atoi(token);
			if(zoneID<CSimPty::NA_ZONEID || zoneID>CSimPty::MAX_ZONEID)
			{
				msg.Format("zoneID=%d out of range",zoneID);
				throw exception(msg);
			}
			else{
				vtr_ZoneID.push_back(zoneID);
//				msg.Format("Add ZoneID=%d to vtr_ZoneID, Size=%d",zoneID,vtr_ZoneID.size());
//				CLogger::writeLog(CLogger::DBG,"CSimRequest","setZoneIDList",msg);
			}
			token = strtok(NULL, seps); //next token
		}
	}
	else{
		free(strInput);
		msg.Format("ZoneID=%s unknown value",newList);
		throw exception(msg);
	}
	free(strInput);
}//end setZoneIDList



int CSimRequest::getNumZoneIDInList()
{
	return vtr_ZoneID.size();
}

//IMPORTANT - 0 means island
int CSimRequest::getZoneIDFromList(int index)
{
	return vtr_ZoneID.at(index);
}

void CSimRequest::setStatisticsIntervalInSec(int newValue)
{
	if(newValue<CSimPty::NA_LK_TTIME || newValue>CSimPty::MAX_LK_TTIME)
	{
		CString msg;
		msg.Format("STATINT=%d out of range",newValue);
		throw exception(msg);
	}
	else STATINT=newValue;
}

void CSimRequest::setDetectionIntervalInSec(int newValue)
{
	if(newValue<CSimPty::NA_LK_TTIME || newValue>CSimPty::MAX_LK_TTIME)
	{
		CString msg;
		msg.Format("DETINT=%d out of range",newValue);
		throw exception(msg);
	}
	else DETINT=newValue;
}

void CSimRequest::setReqType(const char* newType)
{
	REQ_TYPE=newType;

	if(REQ_TYPE.Compare(CSimPty::REQ_AEI)!=0 && REQ_TYPE.Compare(CSimPty::REQ_SIP)!=0
	  && REQ_TYPE.Compare(CSimPty::REQ_PDT)!=0 && REQ_TYPE.Compare(CSimPty::REQ_CAL)!=0) //for Calib
	{
		CString msg;
		msg.Format("REQ_TYPE=%s unknown value",REQ_TYPE);
		throw exception(msg);
	}
}

//IMPORTANT - only for Calib
void CSimRequest::setODListForCalib(const char* newList)
{
	ODLIST=newList;

/*	if(REQ_TYPE.Compare(CSimPty::REQ_AEI)!=0 && REQ_TYPE.Compare(CSimPty::REQ_SIP)!=0
	  && REQ_TYPE.Compare(CSimPty::REQ_PDT)!=0 && REQ_TYPE.Compare(CSimPty::REQ_CAL)!=0) //for Calib
	{
		CString msg;
		msg.Format("REQ_TYPE=%s unknown value",REQ_TYPE);
		throw exception(msg);
	}*/
}

//IMPORTANT - only for Calib
void CSimRequest::setExptIDListForCalib(CString newList)
{
	EXPTIDLIST=newList;

/*	if(REQ_TYPE.Compare(CSimPty::REQ_AEI)!=0 && REQ_TYPE.Compare(CSimPty::REQ_SIP)!=0
	  && REQ_TYPE.Compare(CSimPty::REQ_PDT)!=0 && REQ_TYPE.Compare(CSimPty::REQ_CAL)!=0) //for Calib
	{
		CString msg;
		msg.Format("REQ_TYPE=%s unknown value",REQ_TYPE);
		throw exception(msg);
	}*/
}

void CSimRequest::setStartTime(CTime newTime)
{
	if(newTime<CSimPty::NA_IR_CTIME){
		CString msg;
		msg.Format("SIM_STARTTIME=%s out of range",newTime.Format("%d/%m/%Y %H:%M:%S"));
		throw exception(msg);
	}
	else{
		SIM_STARTTIME=newTime;
		//Do computation to decide on Day category and Hour of day
		setCatAndHourOfDay(newTime);
	}
}

void CSimRequest::setCatAndHourOfDay(CTime startTime)
{
	CString msg;
	int dayOfWeek=SIM_STARTTIME.GetDayOfWeek();
	int hour=SIM_STARTTIME.GetHour();
	DAYCAT_HROFDAY=CSimPty::NA_CAT_DAYTIME; //set a default
	CString strdate=startTime.Format("%d/%m/%Y");

	try{
		char* strInput;
		char* token;
		char seps[]="|";  //IMPORTANT - special token to separate msg
		int indexHour=-1;

		//IMPORTANT - need to identify time period and category so we know which offset to use
		CString strTimePeriod;
		POSITION pos=CSimPty::VTR_TIMEPERIOD.GetHeadPosition();
		for(int t=0;t<CSimPty::VTR_TIMEPERIOD.GetCount();t++){
			strTimePeriod=CSimPty::VTR_TIMEPERIOD.GetNext(pos);
			strInput=_strdup(LPCTSTR(strTimePeriod));
			token=strtok(strInput, seps);
			int startHour=atoi(token); //Separate using "|"
			token = strtok(NULL, seps); //Next token
			int endHour=atoi(token); //Separate using "|"
			if(hour>=startHour && hour<endHour){
				indexHour=t;
				msg.Format("Found index=%d for hour=%d",indexHour, hour);
				CLogger::writeLog(CLogger::TEST,"CSimRequest","setCatAndHourOfDay",msg);
				break; //IMPORTANT - only can break if sorted in order
			}
			free(strInput);
		}

		if(CSimPty::MAP_PUBHOL.Lookup(strdate,msg)!=0){//Public Hol, treat as Sun
			if(indexHour==0 || indexHour==1 || indexHour==5) {
				DAYCAT_HROFDAY=CSimPty::CAT_SUN_NIGHT;
				msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_NIGHT ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
			}
			else if(indexHour==2) {
				DAYCAT_HROFDAY=CSimPty::CAT_SUN_AM;
				msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_AM ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
			}
			else if(indexHour==3) {
				DAYCAT_HROFDAY=CSimPty::CAT_SUN_INTER;
				msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_INTER ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
			}
			else if(indexHour==4) {
				DAYCAT_HROFDAY=CSimPty::CAT_SUN_PM;
				msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_PM ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
			}
		}//PH
		else{//not PH
			if(dayOfWeek==1){ //Sunday
				if(indexHour==0 || indexHour==1 || indexHour==5) {
					DAYCAT_HROFDAY=CSimPty::CAT_SUN_NIGHT;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_NIGHT ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==2) {
					DAYCAT_HROFDAY=CSimPty::CAT_SUN_AM;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_AM ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==3) {
					DAYCAT_HROFDAY=CSimPty::CAT_SUN_INTER;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_INTER ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==4) {
					DAYCAT_HROFDAY=CSimPty::CAT_SUN_PM;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SUN_PM ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
			}
			else if(dayOfWeek==7){ //Saturday
				if(indexHour==0 || indexHour==1 || indexHour==5) {
					DAYCAT_HROFDAY=CSimPty::CAT_SAT_NIGHT;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SAT_NIGHT ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==2) {
					DAYCAT_HROFDAY=CSimPty::CAT_SAT_AM;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SAT_AM ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==3) {
					DAYCAT_HROFDAY=CSimPty::CAT_SAT_INTER;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SAT_INTER ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==4) {
					DAYCAT_HROFDAY=CSimPty::CAT_SAT_PM;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_SAT_PM ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
			}
			else{//Wkday
				if(indexHour==0 || indexHour==1 || indexHour==5) {
					DAYCAT_HROFDAY=CSimPty::CAT_WKDAY_NIGHT;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_WKDAY_NIGHT ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==2) {
					DAYCAT_HROFDAY=CSimPty::CAT_WKDAY_AM;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_WKDAY_AM ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==3) {
					DAYCAT_HROFDAY=CSimPty::CAT_WKDAY_INTER;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_WKDAY_INTER ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
				else if(indexHour==4) {
					DAYCAT_HROFDAY=CSimPty::CAT_WKDAY_PM;
					msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->CAT_WKDAY_PM ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				}
			}
		}//not PH

		if(DAYCAT_HROFDAY==CSimPty::NA_CAT_DAYTIME){
				msg.Format("ReqStartTime=%s:  dayOfWeek=%d, indexHour=%d->NA_CAT_DAYTIME. Unable to categorise day and time. ",startTime.Format("%d/%m/%Y %I:%M:%S %p"),dayOfWeek,indexHour);
				CLogger::writeLog(CLogger::WARN,"CSimRequest","setCatAndHourOfDay",msg);
		}
		else{
			CLogger::writeLog(CLogger::DBG,"CSimRequest","setCatAndHourOfDay",msg);
		}
	}
	catch(...){
		msg.Format("Unable to categorise Day Cat =%d and Hour of Day=%d",dayOfWeek, hour);
		CLogger::writeLog(CLogger::WARN,"CSimRequest","setCatAndHourOfDay",msg);
		throw exception(msg);
	}
}//end setCatAndHourOfDay


void CSimRequest::setDurationInSec(int newDurInSec)
{//in minutes
	if(newDurInSec<CSimPty::NA_REQ_DUR || newDurInSec>CSimPty::MAX_REQ_DUR)
	{
		CString msg;
		msg.Format("DURATION=%d out of range",newDurInSec);
		throw exception(msg);
	}
	else {
		DURATION=newDurInSec;
		//IMPORTANT - the start time must be set first
		CTimeSpan ts(DURATION);//get duration in sec & into TimeSpan format
		SIM_ENDTIME=SIM_STARTTIME;
		SIM_ENDTIME+=ts;//Add duration to end time
	}
}

void CSimRequest::setRange(int newRangeInMeter)
{//in meter
	if(newRangeInMeter<CSimPty::NA_REQ_RANGE || newRangeInMeter>CSimPty::MAX_REQ_RANGE)
	{
		CString msg;
		msg.Format("RANGE=%d out of range",newRangeInMeter);
		throw exception(msg);
	}
	else RANGE=newRangeInMeter;
}

int CSimRequest::getReqID()
{
	return REQ_ID;
}

int CSimRequest::getReqCtr()
{
	return REQ_CTR;
}


int CSimRequest::getStatisticsIntervalInSec()
{
	return STATINT;
}

int CSimRequest::getDetectionIntervalInSec()
{
	return DETINT;
}


CString CSimRequest::getReqType()
{
	return REQ_TYPE;
}


void CSimRequest::resetODList(){
	CString msg;
	vtr_CarOD.clear();
	vtr_LgvOD.clear();
	vtr_HgvOD.clear();
	for(int z=0;z<CSimPty::MAX_ZONEID;z++){
		vtr_CarOD.push_back(CSimPty::NA_ZONEID);
		vtr_LgvOD.push_back(CSimPty::NA_ZONEID);
		vtr_HgvOD.push_back(CSimPty::NA_ZONEID);
	}
	msg.Format("Reset OD List to NA_ZONEID for vtr_CarOD Size=%d, vtr_LgvOD Size=%d, vtr_HgvOD Size=%d",vtr_CarOD.size(),vtr_LgvOD.size(),vtr_HgvOD.size());
	CLogger::writeLog(CLogger::DBG,"CSimRequest","resetODList",msg);	
}//resetODList

void CSimRequest::setMatchedODToList(int zoneID, int vehType,int odID){
	CString msg;
	if(zoneID<CSimPty::NA_ZONEID || zoneID>CSimPty::MAX_ZONEID){
		msg.Format("Unknown Zone=%d",zoneID);
		CLogger::writeLog(CLogger::ERR,"CSimRequest","setMatchedODToList",msg);
		throw exception(msg);
	}
	else{
		//Override the OD in the vector.  Note that zoneID=0 represents Island
		if(vehType==CSimPty::VEH_CARTAXI){
			vtr_CarOD[zoneID]=odID;
			msg.Format("Zone=%d, vtr_CarOD=%d",zoneID,vtr_CarOD[zoneID]);
			CLogger::writeLog(CLogger::DBG,"CSimRequest","setMatchedODToList",msg);
		}
		else if(vehType==CSimPty::VEH_LGV){
			vtr_LgvOD[zoneID]=odID;
			msg.Format("Zone=%d, vtr_LgvOD=%d",zoneID,vtr_LgvOD[zoneID]);
			CLogger::writeLog(CLogger::DBG,"CSimRequest","setMatchedODToList",msg);
		}
		else if(vehType==CSimPty::VEH_HGVBUS){
			vtr_HgvOD[zoneID]=odID;
			msg.Format("Zone=%d, vtr_HgvOD=%d",zoneID,vtr_HgvOD[zoneID]);
			CLogger::writeLog(CLogger::DBG,"CSimRequest","setMatchedODToList",msg);
		}
		else{
			msg.Format("Unknown VehType=%d",vehType);
			CLogger::writeLog(CLogger::ERR,"CSimRequest","setMatchedODToList",msg);
			throw exception(msg);
		}
	}
}//setMatchedODToList

CString CSimRequest::deriveExptIDList()
{
	CString msg;
	int lookupres=0;
	CDayCatParam catParam;
	if(	REQ_TYPE.Compare(CSimPty::REQ_PDT)==0){
			int catHr=getCatAndHourOfDay();
			int curPort=CSimPty::getCurrentPort();
			lookupres=CSimPty::MAP_SIMREQCONFIG.Lookup(catHr,catParam);
			if(lookupres!=0){//found
				//IMPORTANT - SimHo 20050824 New Design PSS and SSS store into different rep and hence must use different Exp ID
				if(curPort==CSimPty::SOCK_PRIPORT)
					EXPTIDLIST=catParam.getPDTPssExpIDList();
				else
					EXPTIDLIST=catParam.getPDTSssExpIDList();

				//For PDT, ZoneID is not set in Pty file or anywhere, this depends on user set Experiment ID in pty file
				char seps[]=",";
				char* token;
				char *strInput=_strdup(LPCTSTR(EXPTIDLIST)); //Converting from CString to char*
				int zoneIndex=0;  //IMPORTANT - start from 0 (Island)
				CString zonelist="";
				token = strtok(strInput, seps);
				while( token != NULL ) 	//Run thru the zones
				{
					int exptID=atoi(token);
					if(zoneIndex==0){
						if(exptID==CSimPty::NA_EXPID) //Experiment says no need to run this zone
							zonelist.Format("%d",CSimPty::NA_ZONEID);
						else zonelist.Format("%d",zoneIndex);
					}
					else{
						if(exptID==CSimPty::NA_EXPID) 
							msg.Format(",%d",CSimPty::NA_ZONEID);
						else msg.Format(",%d",zoneIndex);
						zonelist=zonelist+msg;
					}
					++zoneIndex;
					token = strtok(NULL, seps);
				}//run thru all zones
				setZoneIDList(zonelist);  //for consistency
				free(strInput);
			}
			else {
				throw new exception("SIM does not simulate this day category and time of day");
			}
	}//PDT
	else if(REQ_TYPE.Compare(CSimPty::REQ_AEI)==0 || REQ_TYPE.Compare(CSimPty::REQ_SIP)==0){
			int catHr=getCatAndHourOfDay();
			CString exptList="";
			
			lookupres=CSimPty::MAP_SIMREQCONFIG.Lookup(catHr,catParam);
			if(lookupres!=0){//found
				exptList=catParam.getAEIExpIDList();  //full configuration
			}
			else {
				throw new exception("SIM does not simulate this day category and time of day");
			}
			//For AEI/SIP, the experiment to run depends on user set zone in GUI
			//Tokenize to get the relevant zones bcos User may have specifed to run only specific zones
			char seps[]=",";
			char* token;
			char *strInput=_strdup(LPCTSTR(exptList)); //Converting from CString to char*
			int zoneIndex=0;	//IMPORTANT - 0 means island
			token = strtok(strInput, seps);
			while( token != NULL ) 	// While there are tokens in "string"
			{
				int zoneID=getZoneIDFromList(zoneIndex); //Array subscript
				if(zoneIndex==0){ //first element
					if(zoneID==CSimPty::NA_ZONEID)  //user say do not run this zone
						EXPTIDLIST.Format("%d",CSimPty::NA_ZONEID);
					else EXPTIDLIST=token;
				}
				else{
					if(zoneID==CSimPty::NA_ZONEID) msg.Format(",%d",CSimPty::NA_ZONEID);
					else msg.Format(",%s",token);
					EXPTIDLIST=EXPTIDLIST+msg;
				}
				++zoneIndex;
				token = strtok(NULL, seps);
			}//end tokenizing
			free(strInput);
	}//AEI/SIP
	//For CALIB already set at GUI
	msg.Format("EXPTIDLIST=%s",EXPTIDLIST);
	CLogger::writeLog(CLogger::DBG,"CSimRequest","deriveExptIDList",msg);
	return EXPTIDLIST;
}//deriveExptIDList

CString CSimRequest::deriveODList()
{
	CString msg;
	int lookupres=0;
	int carOD=CSimPty::NA_ODID;
	int lgvOD=CSimPty::NA_ODID;
	int hgvOD=CSimPty::NA_ODID;
//	int zoneID=CSimPty::NA_ZONEID;

	CDayCatParam catParam; //this contains default OD to be used if OD Match not performed
	if(	REQ_TYPE.Compare(CSimPty::REQ_PDT)==0){
			ODLIST="";  //IMPORTANT clear first
			int catHr=getCatAndHourOfDay();
			lookupres=CSimPty::MAP_SIMREQCONFIG.Lookup(catHr,catParam);
			if(lookupres!=0){//found
				for(int zoneID=0;zoneID<CSimPty::MAX_ZONEID;zoneID++){ 
					carOD=vtr_CarOD[zoneID];
					lgvOD=vtr_CarOD[zoneID];
					hgvOD=vtr_CarOD[zoneID];

					if(carOD==CSimPty::NA_ODID){//IMPORTANT - Unmatched,Override with Default from pty file
						carOD=catParam.getODFromList(zoneID,CSimPty::VEH_CARTAXI);
					}
					if(lgvOD==CSimPty::NA_ODID){//Unmatched
						lgvOD=catParam.getODFromList(zoneID,CSimPty::VEH_LGV);	//Get Default
					}
					if(hgvOD==CSimPty::NA_ODID){//Unmatched
						hgvOD=catParam.getODFromList(zoneID,CSimPty::VEH_HGVBUS);	//Get Default
					}

					if(zoneID==0) msg.Format("%d,%d,%d",carOD,lgvOD,hgvOD);
					else msg.Format("|%d,%d,%d",carOD,lgvOD,hgvOD);
					ODLIST=ODLIST+msg;
				}//run thru Island and 5 zones
			}
			else {
				throw new exception("SIM does not simulate this day category and time of day");
			}
	}//PDT
	else if(REQ_TYPE.Compare(CSimPty::REQ_AEI)==0 || REQ_TYPE.Compare(CSimPty::REQ_SIP)==0){
			int catHr=getCatAndHourOfDay();
			ODLIST="";  //IMPORTANT clear first
			lookupres=CSimPty::MAP_SIMREQCONFIG.Lookup(catHr,catParam);
			if(lookupres!=0){//found
				ODLIST=catParam.getAllODList();  //Cannot perform OD Match for AEI/SIP, so no need to process
			}
			else {
				throw new exception("SIM does not simulate this day category and time of day");
			}
	}//AEI/SIP
	//For CALIB already set at GUI
	msg.Format("ODLIST=%s",ODLIST);
	CLogger::writeLog(CLogger::DBG,"CSimRequest","deriveODList",msg);
	return ODLIST;
}//deriveODList


int CSimRequest::getCatAndHourOfDay()
{
	return DAYCAT_HROFDAY;
}

CTime CSimRequest::getStartCTime()
{
	return SIM_STARTTIME;
}

CTime CSimRequest::getEndCTime()
{
	return SIM_ENDTIME;
}

int CSimRequest::getDurationInSec()
{
	return DURATION; //in Sec
}


int CSimRequest::getRange()
{
	return RANGE; //in meters
}


int CSimRequest::getStartTimeInSec(){//Convert CTime to seconds
	int timeinsec=SIM_STARTTIME.GetHour()*3600+SIM_STARTTIME.GetMinute()*60+SIM_STARTTIME.GetSecond();
	return timeinsec;
}


int CSimRequest::getEndTimeInSec(){//Convert CTime to seconds
	int timeinsec=SIM_ENDTIME.GetHour()*3600+SIM_ENDTIME.GetMinute()*60+SIM_ENDTIME.GetSecond();
	return timeinsec;
}

int CSimRequest::getStartDateInInt(){//Convert CTime to seconds
	//Convert into format AIMSUN can accept
	int intdate=SIM_STARTTIME.GetYear()*10000+SIM_STARTTIME.GetMonth()*100+SIM_STARTTIME.GetDay();
	return intdate;
}

int CSimRequest::getEndDateInInt(){//Convert CTime to seconds
	//Convert into format AIMSUN can accept
	int intdate=SIM_ENDTIME.GetYear()*10000+SIM_ENDTIME.GetMonth()*100+SIM_ENDTIME.GetDay();
	return intdate;
}

CString CSimRequest::getZoneScenarioList()
{
	CString msg;
	CString zoneScenario="";
	int lookupres=0;
	CDayCatParam catParam; 
	int catHr=getCatAndHourOfDay(); //redundant actually cos Scenario doesn't change with time of day
	lookupres=CSimPty::MAP_SIMREQCONFIG.Lookup(catHr,catParam);
	if(lookupres!=0){//found
		zoneScenario=catParam.getScenarioList();
	}
	else {
		throw new exception("Err at getZoneScenarioList: SIM does not simulate this day category and time of day");
	}
	return zoneScenario;
}//getZoneScenarioList

CString CSimRequest::getZoneProblemNetList()
{
	CString msg;
	CString zoneScenario="";
	int lookupres=0;
	CDayCatParam catParam; 
	int catHr=getCatAndHourOfDay();  //redundand actually cos Probnet does not change with time of day
	lookupres=CSimPty::MAP_SIMREQCONFIG.Lookup(catHr,catParam);
	if(lookupres!=0){//found
		zoneScenario=catParam.getProbNetList();
	}
	else {
		throw new exception("Err at getZoneProblemNetList: SIM does not simulate this day category and time of day");
	}
	return zoneScenario;
}//getZoneProblemNetList