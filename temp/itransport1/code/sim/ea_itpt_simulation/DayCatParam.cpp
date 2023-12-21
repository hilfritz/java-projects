// DayCatParam.cpp: implementation of the CDayCatParam class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "DayCatParam.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CDayCatParam::CDayCatParam()
{

}

CDayCatParam::~CDayCatParam()
{

}

CDayCatParam::CDayCatParam(int dayCatHr, CString scenarioList, CString probnetList, CString pdtPssExpList, CString pdtSssExpList, CString aeiExpList, CString odList)
{
	try{
		setCatAndHourOfDay(dayCatHr);
		setScenarioList(scenarioList);
		setProbNetList(probnetList);
		setPDTPssExpIDList(pdtPssExpList);
		setPDTSssExpIDList(pdtSssExpList);
		setAEIExpIDList(aeiExpList);
		setODList(odList);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDayCatParam","constructor",e.what());
		throw; //rethrow exception
	}
}//constructor

void CDayCatParam::setPDTPssExpIDList(CString newList){
	CString msg;
	char seps[]=",";
	char* token;
	char *strInput;	

	try{
		strInput=_strdup(LPCTSTR(newList)); //Converting from CString to char*
		token = strtok(strInput, seps);
		int ctr=0;
		int exp=0;
		while( token != NULL ) 	// While there are tokens in "string"
		{
			exp=atoi(token);
			if(exp<CSimPty::NA_EXPID || exp>CSimPty::MAX_EXPID){
				msg.Format("exp=%d out of range",exp);
				throw exception(msg);
			}
			else
				++ctr;
			token = strtok(NULL, seps);
		}
		if(ctr==CSimPty::MAX_ZONEID)
			PDT_PSS_EXP_LIST=newList;
		else{
			msg.Format("Num of PDT_PSS_EXP_LIST=%d != NumZone=%d",ctr,CSimPty::MAX_ZONEID);
			throw exception(msg);
		}
		free(strInput);
	}
	catch(exception &e){
		msg.Format("Err at setPDTPssExpIDList: %s",e.what());
		throw exception(msg);
	}
}//end setPDTPssExpIDList

void CDayCatParam::setPDTSssExpIDList(CString newList){
	CString msg;
	char seps[]=",";
	char* token;
	char *strInput;	

	try{
		strInput=_strdup(LPCTSTR(newList)); //Converting from CString to char*
		token = strtok(strInput, seps);
		int ctr=0;
		int exp=0;
		while( token != NULL ) 	// While there are tokens in "string"
		{
			exp=atoi(token);
			if(exp<CSimPty::NA_EXPID || exp>CSimPty::MAX_EXPID){
				msg.Format("exp=%d out of range",exp);
				throw exception(msg);
			}
			else
				++ctr;
			token = strtok(NULL, seps);
		}
		if(ctr==CSimPty::MAX_ZONEID)
			PDT_SSS_EXP_LIST=newList;
		else{
			msg.Format("Num of PDT_SSS_EXP_LIST=%d != NumZone=%d",ctr,CSimPty::MAX_ZONEID);
			throw exception(msg);
		}
		free(strInput);
	}
	catch(exception &e){
		msg.Format("Err at setPDTSssExpIDList: %s",e.what());
		throw exception(msg);
	}
}//end setPDTSssExpIDList



void CDayCatParam::setAEIExpIDList(CString newList){
	CString msg;
	char seps[]=",";
	char* token;
	char *strInput;	

	try{
		strInput=_strdup(LPCTSTR(newList)); //Converting from CString to char*
		token = strtok(strInput, seps);
		int ctr=0;
		int exp=0;
		while( token != NULL ) 	// While there are tokens in "string"
		{
			exp=atoi(token);
			if(exp<CSimPty::NA_EXPID || exp>CSimPty::MAX_EXPID){
				msg.Format("exp=%d out of range",exp);
				throw exception(msg);
			}
			else
				++ctr;		
			token = strtok(NULL, seps);
		}
		if(ctr==CSimPty::MAX_ZONEID)
			AEI_EXP_LIST=newList;
		else{
			msg.Format("Num of AEI_EXP_LIST=%d != NumZone=%d",ctr,CSimPty::MAX_ZONEID);
			throw exception(msg);
		}
		free(strInput);
	}
	catch(exception &e){
		msg.Format("Err at setAEIExpIDList: %s",e.what());
		throw exception(msg);
	}
}//setAEIExpIDList

void CDayCatParam::setScenarioList(CString newList){
	CString msg;
	char seps[]=",";
	char* token;
	char *strInput;	

	try{
		strInput=_strdup(LPCTSTR(newList)); //Converting from CString to char*
		token = strtok(strInput, seps);
		int ctr=0;
		int scenarioID=0;
		while( token != NULL ) 	// While there are tokens in "string"
		{
			scenarioID=atoi(token);  //check validity of the scenario ID
			if(scenarioID<CSimPty::NA_EXPID || scenarioID>CSimPty::MAX_EXPID){
				msg.Format("scenarioID=%d out of range",scenarioID);
				throw exception(msg);
			}
			else
				++ctr;  //count the number of scenarios
			token = strtok(NULL, seps);
		}
		if(ctr==CSimPty::MAX_ZONEID)
			ZONE_SCENARIO=newList;
		else{
			msg.Format("Num of ZONE_SCENARIO=%d != NumZone=%d",ctr,CSimPty::MAX_ZONEID);
			throw exception(msg);
		}
		free(strInput);
	}
	catch(exception &e){
		msg.Format("Err at setScenarioList: %s",e.what());
		throw exception(msg);
	}
}//setScenarioList

void CDayCatParam::setProbNetList(CString newList){
	CString msg;
	char seps[]=",";
	char* token;
	char *strInput;	

	try{
		strInput=_strdup(LPCTSTR(newList)); //Converting from CString to char*
		token = strtok(strInput, seps);
		int ctr=0;
		int probnet=0;
		while( token != NULL ) 	// While there are tokens in "string"
		{
			probnet=atoi(token);
			if(probnet<CSimPty::NA_EXPID || probnet>CSimPty::MAX_EXPID){
				msg.Format("probnet=%d out of range",probnet);
				throw exception(msg);
			}
			else
				++ctr;
			token = strtok(NULL, seps);
		}
		if(ctr==CSimPty::MAX_ZONEID)  //validation check whether num of probnet is correct
			ZONE_PROBNET=newList;
		else{
			msg.Format("Num of ZONE_PROBNET=%d != NumZone=%d",ctr,CSimPty::MAX_ZONEID);
			throw exception(msg);
		}
		free(strInput);
	}
	catch(exception &e){
		msg.Format("Err at setProbNetList: %s",e.what());
		throw exception(msg);
	}
}//setProbNetList

void CDayCatParam::setODList(CString newList){
	CString msg;
	char seps[]="|";
	char* token;
	char *strInput;	
	vector <CString> list_OD; //temp to separate into zones
	char seps2[]=",";
	char* token2;
	char *strInput2;	
	CString odList=""; //Car|Lgv|Hgv
	int ctr=0;

	try{
		//Separate the od by zones 1st
		strInput=_strdup(LPCTSTR(newList)); //Converting from CString to char*
		token = strtok(strInput, seps);
		while( token != NULL ) 	// While there are tokens in "string"
		{
			odList=token;
			list_OD.push_back(odList);
			++ctr;
			token = strtok(NULL, seps); //next token
		}

		if(ctr!=CSimPty::MAX_ZONEID){
			msg.Format("Num of OD=%d not equal to MaxNumOfZone=%d",ctr,CSimPty::MAX_ZONEID);
			throw exception(msg);
		}
		else{

			for(int z=0;z<list_OD.size();z++){ 
					//for each zone, separate by veh type
					odList=list_OD.at(z);
					strInput2=_strdup(LPCTSTR(odList)); //Converting from CString to char*
					token2 = strtok(strInput2, seps2);
					vtr_CarOD.push_back(atoi(token2));
					token2 = strtok(NULL, seps2); //next token
					vtr_LgvOD.push_back(atoi(token2));
					token2 = strtok(NULL, seps2); //next token
					vtr_HgvOD.push_back(atoi(token2));
					free(strInput2);
			}//run thru zones
		}
		free(strInput);
	}
	catch(exception &e){
		msg.Format("Err at setODList: %s",e.what());
		throw exception(msg);
	}
}//setODList

CString CDayCatParam::getPDTPssExpIDList(){
	return PDT_PSS_EXP_LIST;
}//getPDTPssExpIDList

CString CDayCatParam::getPDTSssExpIDList(){
	return PDT_SSS_EXP_LIST;
}//getPDTSssExpIDList

CString CDayCatParam::getAEIExpIDList(){
	return AEI_EXP_LIST;
}//getAEIExpIDList

CString CDayCatParam::getScenarioList(){
	return ZONE_SCENARIO;
}//getScenarioList

CString CDayCatParam::getProbNetList(){
	return ZONE_PROBNET;
}//getProbNetList


CString CDayCatParam::getAllODList(){
	CString msg;
	CString tmp;
	CString strODList="";
	try{
		for(int z=0;z<CSimPty::MAX_ZONEID;z++){
			if(z==0){
				tmp.Format("%d,%d,%d",vtr_CarOD.at(z),vtr_LgvOD.at(z),vtr_HgvOD.at(z));
			}
			else{
				tmp.Format("|%d,%d,%d",vtr_CarOD.at(z),vtr_LgvOD.at(z),vtr_HgvOD.at(z));
			}
			strODList=strODList+tmp;
		}//run thru zones
	}
	catch(exception &e){
		msg.Format("Err at getAllODList: %s",e.what());
		throw exception(msg);
	}
	return strODList;
}//getAllODList

//IMPORTANT - zoneid=0 means island
int CDayCatParam::getODFromList(int zoneID, int vehType){
	CString msg;
	int odID=CSimPty::NA_ODID;
	if(zoneID<CSimPty::NA_ZONEID || zoneID>CSimPty::MAX_ZONEID){
		msg.Format("getODFromList: Unknown Zone ID=%d ",zoneID);
		throw exception(msg);
	}

	if(vehType==CSimPty::VEH_CARTAXI)
		odID=vtr_CarOD.at(zoneID);
	else if(vehType==CSimPty::VEH_LGV)
		odID=vtr_LgvOD.at(zoneID);
	else if(vehType==CSimPty::VEH_HGVBUS)
		odID=vtr_HgvOD.at(zoneID);
	else{
		msg.Format("getODFromList: Unknown vehType=%d ",vehType);
		throw exception(msg);
	}
	return odID;
}//getODFromList

void CDayCatParam::setCatAndHourOfDay(int dayCat)
{
	DAYCAT_HROFDAY=dayCat;
}

