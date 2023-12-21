// LinkDataCalib.cpp: implementation of the CLinkDataCalib class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "LinkDataCalib.h"
#include "DBConnect.h"
#include "Logger.h"
#include "LinkData.h"
#include "DetData.h"
#include "SimPty.h"
#include <vector>
#include "Math.h"
#include "GlideSite.h"
#include "Centroid.h"

using std::vector;

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif


//////////////////////////////////////////////////////////////////////
// Global Variables
//////////////////////////////////////////////////////////////////////
//Variables for Filter and aggregating centroids //xinhao
#define NUM_TIMEPERIODS 1
#define NUM_VEHTYPES 3  //Always 3 even if testing


//static variables
CList <CLinkData, CLinkData&>  CLinkDataCalib::vtr_LinkData(1);  //Increase in chunks on 1 object
CList <CDetData, CDetData&>  CLinkDataCalib::vtr_DetData(1);  //Increase in chunks on 1 object
int CLinkDataCalib::sys_Vol=CSimPty::NA_LK_VOL;
float CLinkDataCalib::sys_Spd=CSimPty::NA_LK_SPD;
int CLinkDataCalib::sys_TravelTime=CSimPty::NA_LK_TTIME;
CMap< CString, LPCSTR, CString, CString > CLinkDataCalib::map_StationLinkID;//Key=stationID_Dir, obj=ExternalID|SectionID|DetectorID|Factor
CMap < CString, LPCSTR, vector<CLinkData>, vector<CLinkData>& >  CLinkDataCalib::map_PathLinkID; //key=RepID|PathID, vector
CList<CString, CString&> CLinkDataCalib::vtr_RealSortedPathID; //RepID|PathID, in order of OD, then Rep ID
CList<CString, CString&> CLinkDataCalib::vtr_SimSortedPathID; //RepID|PathID, in order of OD, then Rep ID
//constant
const int CLinkDataCalib::FUNC_ODADJUST=0;
const int CLinkDataCalib::FUNC_SCALE=1;
const int CLinkDataCalib::FUNC_CALIB=2;
const int CLinkDataCalib::DEF_CYCLELENGTH=120; //IMPORTANT - if cannot find CL, arbritarily put a CL 
_ConnectionPtr CLinkDataCalib::m_pLiveConnection; //IMPORTANT - due to thread must make static
_ConnectionPtr CLinkDataCalib::m_pLiveConnection2;  //IMPORTANT - due to thread must make static
_ConnectionPtr CLinkDataCalib::m_pHistConnection;  //IMPORTANT - due to thread must make static

CMap < CString, LPCSTR, vector<int>, vector<int>&>CLinkDataCalib::map_MostFrequentLP; //key=RC|SS, obj=vtr of LP IDs (AM,Inter,PM,Night)
CMap < CString, LPCSTR, vector<int>, vector<int>&>CLinkDataCalib::map_RegionSite; //key=RC|SS, obj=vtr of Site IDs
CMap < CString, LPCSTR, vector<int>, vector<int>&>CLinkDataCalib::map_SSCycleLength; //key=RC|SS, obj=vtr of Cycle Length(AM,Inter,PM,Night)
CList <CGlideSite, CGlideSite&> CLinkDataCalib::vtr_MasterInt_AM;
CList <CGlideSite, CGlideSite&> CLinkDataCalib::vtr_MasterInt_Inter;
CList <CGlideSite, CGlideSite&> CLinkDataCalib::vtr_MasterInt_PM;
CList <CGlideSite, CGlideSite&> CLinkDataCalib::vtr_MasterInt_Night;
CMap < CString, LPCSTR, vector<CGlideSite>, vector<CGlideSite>&>CLinkDataCalib::map_LPPP_AM; //key=SIteID, obj=vtr of CGlideSites
CMap < CString, LPCSTR, vector<CGlideSite>, vector<CGlideSite>&>CLinkDataCalib::map_LPPP_Inter; //key=SIteID, obj=vtr of CGlideSites
CMap < CString, LPCSTR, vector<CGlideSite>, vector<CGlideSite>&>CLinkDataCalib::map_LPPP_PM; //key=SIteID, obj=vtr of CGlideSites
CMap < CString, LPCSTR, vector<CGlideSite>, vector<CGlideSite>&>CLinkDataCalib::map_LPPP_Night; //key=SIteID, obj=vtr of CGlideSites

CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_FromMatrixCarAm; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_FromMatrixLgvAm; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_FromMatrixHgvAm; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_FromMatrixCarPm; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_FromMatrixLgvPm; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_FromMatrixHgvPm; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_FromMatrixCarInter; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_FromMatrixLgvInter; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_FromMatrixHgvInter; //key=centroidID, obj=CCentroid
CMap < CString, LPCSTR, vector<int>, vector<int>&>CLinkDataCalib::map_URAMapLTA; //key=URA zone, obj=vtr of Centroid ID
CList <CCentroid, CCentroid&> CLinkDataCalib::list_CentroidToDelete;
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_FromMatrixAllVeh; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_ToMatrixCar; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_ToMatrixLgv; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_ToMatrixHgv; //key=centroidID, obj=CCentroid
CMap < int, int, CCentroid, CCentroid&>CLinkDataCalib::map_ToMatrixAllVeh; //key=centroidID, obj=CCentroid

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CLinkDataCalib::CLinkDataCalib()
{
	//IMPORTANT - due to thread process, must be static
	if(m_pLiveConnection==NULL)	
		m_pLiveConnection=CDBConnect::getLiveConnect(); //Any exception caught within CDBConnect
	if(m_pLiveConnection2==NULL) 
		m_pLiveConnection2=CDBConnect::getLiveConnect(); //Any exception caught within CDBConnect
	if(m_pHistConnection==NULL) 
		m_pHistConnection=CDBConnect::getHistConnect(); //Any exception caught within CDBConnect
}

CLinkDataCalib::~CLinkDataCalib()
{
	clearBuffer();
	endDBConnect();
 }

//For multiple calls, must clear buffer first
void CLinkDataCalib::clearBuffer()
{
	vtr_LinkData.RemoveAll();
	vtr_DetData.RemoveAll();
	map_StationLinkID.RemoveAll();
	map_PathLinkID.RemoveAll();
	vtr_RealSortedPathID.RemoveAll();
	vtr_SimSortedPathID.RemoveAll();
	map_MostFrequentLP.RemoveAll();
	map_RegionSite.RemoveAll();
	map_SSCycleLength.RemoveAll();
	map_LPPP_AM.RemoveAll();
	map_LPPP_PM.RemoveAll();
	map_LPPP_Inter.RemoveAll();
	map_LPPP_Night.RemoveAll();
	vtr_MasterInt_AM.RemoveAll();
	vtr_MasterInt_Inter.RemoveAll();
	vtr_MasterInt_PM.RemoveAll();
	vtr_MasterInt_Night.RemoveAll();
}

//Called when SimApp exits
void CLinkDataCalib::endDBConnect()
{
	if(m_pLiveConnection!=NULL){
		CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
	}
	if(m_pLiveConnection2!=NULL){
		CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
	}
	if(m_pHistConnection!=NULL){
		CDBConnect::endHistConnect(m_pHistConnection);	
		m_pHistConnection=NULL;
	}
}


void CLinkDataCalib::loadTMStationMapLinkIDFromFile(CString mapFilename)
{
	FILE *configFile;
	CString msg;
	CString s1,s2;
	CString key1,key2,mapLinkID1,mapLinkID2;
	CString obj1,obj2;
	CString station_id;
	char *strInput;
	char* token;
	char seps[]=",";
	_TCHAR *chrComment= _T("#");
	int n1;

	//1 Open File
	if ((configFile = fopen(mapFilename, "r")) == NULL)
	{
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib", "loadTMStationMapLinkIDFromFile", "File not found");
	}

	//2 String Tokenize
	while (!feof(configFile)) //Not end of file yet
	{
		fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
		s2=""+s1; //Must make a copy cos Find clears the contents
		n1=s2.Find(chrComment);

		if(n1<0) { //Not a commented line
			int ctr=0;
			strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
			token = strtok(strInput, seps);
			while( token != NULL ) 	// While there are tokens in "string"
			{
				if(ctr==0) {
					station_id=token;
				}
				else if(ctr==1) {
					key1=station_id+"_1"; //Direction=1
					obj1=token; //Ext ID
				}
				else if(ctr==2) {
					if(strcmp(token,"0")!=0){ //Dir 2 may or may not exist
						key2=station_id+"_2"; //Direction=2
						obj2=token; //Ext ID
					}
					else{
						key2="";
					}
				}
				else if(ctr==3) { //AIMSUN section ID, dir=1
					obj1=obj1+"|"+token;
				}
				else if(ctr==4) { //AIMSUN section ID, dir=2
					obj2=obj2+"|"+token;
				}
				else if(ctr==5) { //AIMSUN Detector ID, dir=1
					obj1=obj1+"|"+token;
				}
				else if(ctr==6) { //AIMSUN Detector ID, dir=2
					obj2=obj2+"|"+token;
				}
				else if(ctr==7) { //Rdname
				}
				else if(ctr==8) { //Factor
					obj1=obj1+"|"+token;
					obj2=obj2+"|"+token;
					if(key1.GetLength()>0){
						map_StationLinkID.SetAt(key1,obj1); //Should override if same key
						msg.Format("key1=%s, obj1=%s",key1,obj1);
						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationMapLinkIDFromFile",msg);
					}
					if(key2.GetLength()>0){
						map_StationLinkID.SetAt(key2,obj2); //Should override if same key
						msg.Format("  key2=%s, obj2=%s",key2,obj2);
						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationMapLinkIDFromFile",msg);
					}
				}
				token = strtok(NULL, seps); //next token
				++ctr;
			}//while still have tokens
			free(strInput);

		}//not commented line
	}//not end of file

	//4 Close File
	if (fclose(configFile) != 0)
	{
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadTMStationMapLinkIDFromFile","Cannot close File");
	}
	msg.Format(" Num of Detector From File=%d\n",map_StationLinkID.GetCount());
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationMapLinkIDFromFile",msg);

}//end loadTMStationMapLinkIDFromFile

void CLinkDataCalib::loadTMStationDataFromFile(CTime startCTime,CTime endCTime,int sectDataInt,CString dataFolder)
{
	CString msg;
	FILE *configFile;
	CString filename;
	CString s1; //for scanning input line
	CString mappedID,station_id_dir;
	char *strInput;
	char* token;
	char seps[]=",|";
	_TCHAR *chrHeader= _T(",Car,Taxi");  //To find first line
	int n1;
	int numIntInDay=(24*3600)/sectDataInt;  //Num of Data Intervals in 1 Day. Because TM stores data for 24 hr
	int initimeInSec=startCTime.GetHour()*3600+startCTime.GetMinute()*60+startCTime.GetSecond();
	int endtimeInSec=endCTime.GetHour()*3600+endCTime.GetMinute()*60+endCTime.GetSecond();
	if(endtimeInSec==0) endtimeInSec=24*3600; //Cannot be zero, convert to 24:00:00
	int numDataInt=(endtimeInSec-initimeInSec)/sectDataInt; //This is the user required data interval
	CTimeSpan ts(0,0,0,sectDataInt); //In minutes. IMPORTANT - interval must be less than 1 hour
	CTime dataStartTime;  //Date doesn't matter, just time
	CTime dataEndTime;			
	
	//Temporary variables
	int countCar,countLgv,countHgv;
	int volumeCar,volumeLgv,volumeHgv;
	float devVolume;
	int totCountAllVeh=0; //for detector (veh)
	int totVolumeAllVeh=0; //for section (veh/h)
	float speed=CSimPty::NA_LK_SPD;
	int traveltime=CSimPty::NA_LK_TTIME;
	float linklength=CSimPty::NA_LK_LENGTH;
	int numOfDays=0;
	int timeInt=0;
	bool isEway=false;

	//Total count across all days in same interval.  Index in array is for diff time intervals
	CArray<float,float> arr_Speed;
	CArray<int,int> arr_sumCountCarTaxi; //sum across days, index is for diff time intervals
	CArray<int,int> arr_sumCountLGV;
	CArray<int,int> arr_sumCountHGVBus;
	CArray<int,int> arr_sumCountAllVeh;
	//IMPORTANT - for OD Matching, deviation, min, max across days in same interval
	CArray<int,int> arr_sumVolCarTaxi; //Sum across days, index is for diff time intervals
	CArray<int,int> arr_sumVolLGV;
	CArray<int,int> arr_sumVolHGVBus;
	CArray<int,int> arr_sumVolAllVeh;

	CArray<int,int> arr_sumVol2CarTaxi; //square vol, then Sum across days
	CArray<int,int> arr_sumVol2LGV;
	CArray<int,int> arr_sumVol2HGVBus;
	CArray<int,int> arr_sumVol2AllVeh;
	
	CArray<int,int> arr_minVolCarTaxi;
	CArray<int,int> arr_minVolLGV;
	CArray<int,int> arr_minVolHGVBus;
	CArray<int,int> arr_minVolAllVeh;

	CArray<int,int> arr_maxVolCarTaxi;
	CArray<int,int> arr_maxVolLGV;
	CArray<int,int> arr_maxVolHGVBus;
	CArray<int,int> arr_maxVolAllVeh;


	try{
		//[1] Loop through Link ID List & Dir
		POSITION pos=map_StationLinkID.GetStartPosition();
		while(pos!=NULL){
			map_StationLinkID.GetNextAssoc(pos,station_id_dir,mappedID);
			filename=dataFolder+station_id_dir+".csv";
			//IMPORTANT - different files have diff format, but no need to differentiate
			if(station_id_dir.Find("wcs")>0) isEway=true;
			else isEway=false;

			//For new each file (or new link/Det), reset the following
			arr_Speed.RemoveAll();
			arr_sumCountCarTaxi.RemoveAll();
			arr_sumCountLGV.RemoveAll();
			arr_sumCountHGVBus.RemoveAll();
			arr_sumCountAllVeh.RemoveAll();
			arr_sumVolCarTaxi.RemoveAll();
			arr_sumVolLGV.RemoveAll();
			arr_sumVolHGVBus.RemoveAll();
			arr_sumVolAllVeh.RemoveAll();
			arr_sumVol2CarTaxi.RemoveAll();
			arr_sumVol2LGV.RemoveAll();
			arr_sumVol2HGVBus.RemoveAll();
			arr_sumVol2AllVeh.RemoveAll();
			arr_minVolCarTaxi.RemoveAll();
			arr_minVolLGV.RemoveAll();
			arr_minVolHGVBus.RemoveAll();
			arr_minVolAllVeh.RemoveAll();
			arr_maxVolCarTaxi.RemoveAll();
			arr_maxVolLGV.RemoveAll();
			arr_maxVolHGVBus.RemoveAll();
			arr_maxVolAllVeh.RemoveAll();
			for(int k=0;k<numDataInt;k++){ //Init.  Only array index of 4 (aggregated for 5 days)
				arr_Speed.Add(CSimPty::NA_LK_SPD);
				arr_sumCountCarTaxi.Add(0);
				arr_sumCountLGV.Add(0);
				arr_sumCountHGVBus.Add(0);
				arr_sumCountAllVeh.Add(0);

				arr_sumVolCarTaxi.Add(0);
				arr_sumVolLGV.Add(0);
				arr_sumVolHGVBus.Add(0);
				arr_sumVolAllVeh.Add(0);
				arr_sumVol2CarTaxi.Add(0);
				arr_sumVol2LGV.Add(0);
				arr_sumVol2HGVBus.Add(0);
				arr_sumVol2AllVeh.Add(0);
				arr_minVolCarTaxi.Add(0);
				arr_minVolLGV.Add(0);
				arr_minVolHGVBus.Add(0);
				arr_minVolAllVeh.Add(0);
				arr_maxVolCarTaxi.Add(0);
				arr_maxVolLGV.Add(0);
				arr_maxVolHGVBus.Add(0);
				arr_maxVolAllVeh.Add(0);
			}
			numOfDays=0; //reset

			//[2] Open File (Each file is 1 link, with 5 days of data)
			if ((configFile = fopen(filename, "r")) == NULL){
				msg.Format("File=%s not found",filename);
				CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadTMStationDataFromFile",msg);
			}
			else{
				while (!feof(configFile)) //Not end of file yet
				{
					n1=-1; //reset
					fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
					n1=s1.Find(chrHeader);  //Header=",Car" which marks start of a day's data
//					TRACE("n1=%d Line=%s\n",n1,s1);

					if(n1>=0){
						//[3] Go through 24 hours(1 DAY's) data
						dataStartTime=CTime(1970,1,2,0,0,0);
						dataEndTime=dataStartTime+ts;
						timeInt=0;
						//In Each Day, loop thru Time intervals
						for(int k=0;k<numIntInDay;k++){
							fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
	//						TRACE(" k=%d, %s\n",k,s1);
							CString d1 = dataStartTime.Format( "%Y/%m/%d %H:%M:%S" );
							CString d2 = dataEndTime.Format( "%Y/%m/%d %H:%M:%S" );

							//Only get data if it is in the user required timeframe
							if(dataStartTime>=startCTime && dataEndTime<=endCTime){
								//[4] Tokenize each Line
								int ctrtoken=0; //reset
								countCar=0;
								countLgv=0;
								countHgv=0;
								volumeCar=0;
								volumeLgv=0;
								volumeHgv=0;
								totCountAllVeh=0;
								totVolumeAllVeh=0;

								strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
								token = strtok(strInput, seps);
								while( token != NULL ) 	// While there are tokens in "string"
								{
									if(ctrtoken==1){  //Car & Taxi
										countCar= atoi(token);
										 //IMPORTANT - Sum in the same interval across diff days bos later going to find average over 5 days
										arr_sumCountCarTaxi[timeInt] += countCar; 
										
										volumeCar=countCar*(3600/sectDataInt); //Convert from 15 min count to Hourly volume
										arr_sumVolCarTaxi[timeInt]+=volumeCar;  //Used for computing deviation
										arr_sumVol2CarTaxi[timeInt]+=(volumeCar*volumeCar);
										if(numOfDays==0){  //first day. Just set as min and max
											arr_minVolCarTaxi[timeInt] =volumeCar;
											arr_maxVolCarTaxi[timeInt] =volumeCar;
										}
										else{
											if(volumeCar<arr_minVolCarTaxi[timeInt]) arr_minVolCarTaxi[timeInt]=volumeCar;
											if(volumeCar>arr_maxVolCarTaxi[timeInt]) arr_maxVolCarTaxi[timeInt]=volumeCar;
										}
									}
									else if(ctrtoken==3){ //LGV
										countLgv= atoi(token);
										arr_sumCountLGV[timeInt] += countLgv;

										volumeLgv=countLgv*(3600/sectDataInt); //Convert from 15 min count to Hourly volume
										arr_sumVolLGV[timeInt]+=volumeLgv;
										arr_sumVol2LGV[timeInt]+=(volumeLgv*volumeLgv);
										if(numOfDays==0){  //first day
											arr_minVolLGV[timeInt] =volumeLgv;
											arr_maxVolLGV[timeInt] =volumeLgv;
										}
										else{
											if(volumeLgv<arr_minVolLGV[timeInt]) arr_minVolLGV[timeInt]=volumeLgv;
											if(volumeLgv>arr_maxVolLGV[timeInt]) arr_maxVolLGV[timeInt]=volumeLgv;
										}
									}
									//Note - For arterial files-ctr4 is HGV and ctr5 is Bus
									//For Eway files, ctr4 is HGV+Bus, ctr5 is VHGV.  we include all. so need differentiate
									else if(ctrtoken==4){ //HGV.  IMPORTANT must combine bus & HGV together
										countHgv= atoi(token);
									}
									else if(ctrtoken==5){ //Bus
										countHgv= countHgv+atoi(token); //IMPORTANT must combine bus & HGV together
										arr_sumCountHGVBus[timeInt] += countHgv;

										volumeHgv=countHgv*(3600/sectDataInt); //Convert from 15 min count to Hourly volume
										arr_sumVolHGVBus[timeInt]+=volumeHgv;
										arr_sumVol2HGVBus[timeInt]+=(volumeHgv*volumeHgv);
										if(numOfDays==0){  //first day
											arr_minVolHGVBus[timeInt] =volumeHgv;
											arr_maxVolHGVBus[timeInt] =volumeHgv;
										}
										else{
											if(volumeHgv<arr_minVolHGVBus[timeInt]) arr_minVolHGVBus[timeInt]=volumeHgv;
											if(volumeHgv>arr_maxVolHGVBus[timeInt]) arr_maxVolHGVBus[timeInt]=volumeHgv;
										}

										//Do for All Veh Types
										totCountAllVeh=countCar+countLgv+countHgv;
										arr_sumCountAllVeh[timeInt]+= totCountAllVeh;

										totVolumeAllVeh=volumeCar+volumeLgv+volumeHgv;
										arr_sumVolAllVeh[timeInt]+=totVolumeAllVeh;
										arr_sumVol2AllVeh[timeInt]+=(totVolumeAllVeh*totVolumeAllVeh);
										if(numOfDays==0){  //first day
											arr_minVolAllVeh[timeInt] =totVolumeAllVeh;
											arr_maxVolAllVeh[timeInt] =totVolumeAllVeh;
										}
										else{
											if(totVolumeAllVeh<arr_minVolAllVeh[timeInt]) arr_minVolAllVeh[timeInt]=totVolumeAllVeh;
											if(totVolumeAllVeh>arr_maxVolAllVeh[timeInt]) arr_maxVolAllVeh[timeInt]=totVolumeAllVeh;
										}
										
										msg.Format("TimeInt=%d, Start=%s, End=%s",timeInt,d1,d2);
										CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);
										msg.Format("   CAR: SumCount=%d.   MinVol=%d, MaxVol=%d, SumVol=%d, SumVol2=%d",
												arr_sumCountCarTaxi[timeInt],
												arr_minVolCarTaxi[timeInt],
												arr_maxVolCarTaxi[timeInt],
												arr_sumVolCarTaxi[timeInt],
												arr_sumVol2CarTaxi[timeInt]
										);
										CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);
										msg.Format("   LGV: SumCount=%d.   MinVol=%d, MaxVol=%d, SumVol=%d, SumVol2=%d",
												arr_sumCountLGV[timeInt],
												arr_minVolLGV[timeInt],
												arr_maxVolLGV[timeInt],
												arr_sumVolLGV[timeInt],
												arr_sumVol2LGV[timeInt]
										);
										CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);
										msg.Format("   HGV: SumCount=%d.   MinVol=%d, MaxVol=%d, SumVol=%d, SumVol2=%d",
												arr_sumCountHGVBus[timeInt],
												arr_minVolHGVBus[timeInt],
												arr_maxVolHGVBus[timeInt],
												arr_sumVolHGVBus[timeInt],
												arr_sumVol2HGVBus[timeInt]
										);
										CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);
										msg.Format("   ALLVEH: SumCount=%d.   MinVol=%d, MaxVol=%d, SumVol=%d, SumVol2=%d",
												arr_sumCountAllVeh[timeInt],
												arr_minVolAllVeh[timeInt],
												arr_maxVolAllVeh[timeInt],
												arr_sumVolAllVeh[timeInt],
												arr_sumVol2AllVeh[timeInt]
										);
										CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);
									}
									else if(ctrtoken==8){ //Speed (only for wcs files
										arr_Speed[timeInt]+=atof(token);
										msg.Format("k=%d  StartTime=%s, EndTime=%s, Speed=%g",k,d1,d2,arr_Speed[timeInt]);
										CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadTMStationDataFromFile",msg);
									}

									token = strtok(NULL, seps); //next token
									ctrtoken++;
								}//[4] End tokenizing
								free(strInput);
								++timeInt;
							}//within user required timeframe
							dataStartTime=dataEndTime;
							dataEndTime=dataEndTime+ts;						
						}// End of One Day's Data (all intervals)
						++numOfDays;
						msg.Format(" ## Key=%s, Day=%d  NumOfTimeInt=%d",station_id_dir, numOfDays,arr_sumCountCarTaxi.GetSize());
						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);
					}//[3] Found Start of Day: ",Car"

				}//[2] End of file
				msg.Format("##### EOF: NumOfDays=%d  in File=%s",numOfDays,filename);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);

				//[5] Get Average Link Volume then add
				//Should be same as data start time
				dataStartTime=startCTime;  //Date doesn't matter, just time
				dataEndTime=startCTime+ts;			
				CList<CLinkData, CLinkData&> list_CarTaxi;  //Temporary lists
				CList<CLinkData, CLinkData&> list_LGV;
				CList<CLinkData, CLinkData&> list_HGVBus;
				CList<CLinkData, CLinkData&> list_AllVeh; //For CTYPE=0
				CList<CDetData, CDetData&> detlist_CarTaxi;  //Temporary lists
				CList<CDetData, CDetData&> detlist_LGV;
				CList<CDetData, CDetData&> detlist_HGVBus;
				CList<CDetData, CDetData&> detlist_AllVeh; //For CTYPE=0
				long sectID,externalID,detID;
				//Must separate into diff veh types before adding into vector cos later using to compute ave
				for(int m=0;m<numDataInt;m++){ 
					sectID=CSimPty::NA_LINKID;
					externalID=CSimPty::NA_LINKID;
					int ctrtoken=0; //reset
					strInput=_strdup(LPCTSTR(mappedID)); //obj=Link|Sect|det|Factor
					token = strtok(strInput, seps);
					while(token!=NULL){
						if(ctrtoken==0) externalID=atol(token);
						if(ctrtoken==1) sectID=atol(token);
						if(ctrtoken==2) detID=atol(token); //very special arrangement where every link has a detector
						//if(ctrtoken==3) //factor not used
						token = strtok(NULL, seps); //next token
						++ctrtoken;
					}
					free(strInput);
					if(arr_Speed[m]!=CSimPty::NA_LK_SPD) {
						speed=(float)arr_Speed[m]/(float)numOfDays; //speed averaged across all data collection days
						linklength=getLinkLengthFromDB(externalID);
						if(linklength!=CSimPty::NA_LK_LENGTH){
							traveltime = static_cast<int>(linklength / (speed * 1000/3600));
//							msg.Format("%ld, %g, %g, %d",externalID,linklength,speed,traveltime);
//							CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);
						}
					}
					
					//IMPORTANT - DETECMEA stores count (unit=veh)
					countCar=(float)arr_sumCountCarTaxi[m]/(float)numOfDays; //15 min count averaged across all data collection days
					CDetData detdata1(detID,station_id_dir,station_id_dir,CSimPty::VEH_CARTAXI,dataStartTime,dataEndTime,
												speed,countCar,CSimPty::NA_LK_OCC,CSimPty::NA_LK_DENSITY,CSimPty::NA_LK_HEADWAY);
					//IMPORTANT - SECTSTA stores flow (unit=veh/h). Must convert 15min count to Hourly volume
					volumeCar=(float)arr_sumVolCarTaxi[m]/(float)numOfDays; //ave across num of days
					CLinkData linkdata1(sectID,externalID,CSimPty::NA_LK_LENGTH,CSimPty::VEH_CARTAXI,
													dataStartTime,dataEndTime,speed,volumeCar,traveltime);
					//For OD Match, only use VOLUME(both det and link).  IMPORTANT convert from 15 min count to volume
					linkdata1.setDetExtID(station_id_dir);
					if(numOfDays>1){ //Cannot compute dev if only 1 day
						devVolume=sqrt( (float) (arr_sumVol2CarTaxi[m]*numOfDays-arr_sumVolCarTaxi[m]*arr_sumVolCarTaxi[m])/(float)(numOfDays*numOfDays-numOfDays));
					}
					else devVolume=0;
					msg.Format("  numOfDays=%d, arr_sumVolCarTaxi=%d, arr_sumVol2CarTaxi =%d, devVolume=%g",
									   numOfDays,arr_sumVolCarTaxi[m],arr_sumVol2CarTaxi[m],devVolume);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);
					linkdata1.setVolumeMin(arr_minVolCarTaxi[m]);
					linkdata1.setVolumeMax(arr_maxVolCarTaxi[m]);
					linkdata1.setVolumeDev(devVolume);
					if((m==numDataInt-1) && linkdata1.getEndTime()==0){ //Change 24:00:00 to 23:59:59 else AIMSUN error
						linkdata1.setEndTime(86399);
						detdata1.setEndTime(86399);
					}				
					list_CarTaxi.AddTail(linkdata1);
					detlist_CarTaxi.AddTail(detdata1);

					countLgv=(float)arr_sumCountLGV[m]/(float)numOfDays; //ave across num of days
					CDetData detdata2(detID,station_id_dir,station_id_dir,CSimPty::VEH_LGV,dataStartTime,dataEndTime,
												speed,countLgv,CSimPty::NA_LK_OCC,CSimPty::NA_LK_DENSITY,CSimPty::NA_LK_HEADWAY);
					volumeLgv=(float)arr_sumVolLGV[m]/(float)numOfDays; //ave across num of days
					CLinkData linkdata2(sectID,externalID,CSimPty::NA_LK_LENGTH,CSimPty::VEH_LGV,
													dataStartTime,dataEndTime,speed,volumeLgv,traveltime);
					//For OD Match, only use VOLUME(both det and link).  IMPORTANT convert from 15 min count to volume
					linkdata2.setDetExtID(station_id_dir);
					if(numOfDays>1){ //Cannot compute dev if only 1 day
						devVolume=sqrt( (float)(arr_sumVol2LGV[m]*numOfDays-arr_sumVolLGV[m]*arr_sumVolLGV[m])/(float)(numOfDays*numOfDays-numOfDays));
					}
					else devVolume=0;
					linkdata2.setVolumeMin(arr_minVolLGV[m]);
					linkdata2.setVolumeMax(arr_maxVolLGV[m]);
					linkdata2.setVolumeDev(devVolume);
					if((m==numDataInt-1) && linkdata2.getEndTime()==0){ //Change 24:00:00 to 23:59:59 else AIMSUN error
						linkdata2.setEndTime(86399);
						detdata2.setEndTime(86399);
					}				
					list_LGV.AddTail(linkdata2);
					detlist_LGV.AddTail(detdata2);
					
					countHgv=(float)arr_sumCountHGVBus[m]/(float)numOfDays; //ave across num of days
					CDetData detdata3(detID,station_id_dir,station_id_dir,CSimPty::VEH_HGVBUS,dataStartTime,dataEndTime,
												speed,countHgv,CSimPty::NA_LK_OCC,CSimPty::NA_LK_DENSITY,CSimPty::NA_LK_HEADWAY);
					volumeHgv=(float)arr_sumVolHGVBus[m]/(float)numOfDays; //ave across num of days
					CLinkData linkdata3(sectID,externalID,CSimPty::NA_LK_LENGTH,CSimPty::VEH_HGVBUS,
													dataStartTime,dataEndTime,speed,volumeHgv,traveltime);
					//For OD Match, only use VOLUME(both det and link).  IMPORTANT convert from 15 min count to volume
					linkdata3.setDetExtID(station_id_dir);
					if(numOfDays>1){ //Cannot compute dev if only 1 day
						devVolume=sqrt( (float)(arr_sumVol2HGVBus[m]*numOfDays-arr_sumVolHGVBus[m]*arr_sumVolHGVBus[m])/(float)(numOfDays*numOfDays-numOfDays));
					}
					else devVolume=0;
					linkdata3.setVolumeMin(arr_minVolHGVBus[m]);
					linkdata3.setVolumeMax(arr_maxVolHGVBus[m]);
					linkdata3.setVolumeDev(devVolume);
					if((m==numDataInt-1) && linkdata3.getEndTime()==0){ //Change 24:00:00 to 23:59:59 else AIMSUN error
						linkdata3.setEndTime(86399);
						detdata3.setEndTime(86399);
					}				
					list_HGVBus.AddTail(linkdata3); 
					detlist_HGVBus.AddTail(detdata3);

					//For all VehTypes
					totCountAllVeh=countCar+countLgv+countHgv;
					CDetData detdata4(detID,station_id_dir,station_id_dir,CSimPty::VEH_ALL,dataStartTime,dataEndTime,
												speed,totCountAllVeh,CSimPty::NA_LK_OCC,CSimPty::NA_LK_DENSITY,CSimPty::NA_LK_HEADWAY);
					totVolumeAllVeh=volumeCar+volumeLgv+volumeHgv;
					CLinkData linkdata4(sectID,externalID,CSimPty::NA_LK_LENGTH,CSimPty::VEH_ALL,
													dataStartTime,dataEndTime,speed,totVolumeAllVeh,traveltime);
					//For OD Match, only use VOLUME(both det and link).  IMPORTANT convert from 15 min count to volume
					linkdata4.setDetExtID(station_id_dir);
					if(numOfDays>1){ //Cannot compute dev if only 1 day
						devVolume=sqrt( (float)(arr_sumVol2AllVeh[m]*numOfDays-arr_sumVolAllVeh[m]*arr_sumVolAllVeh[m])/(float)(numOfDays*numOfDays-numOfDays));
					}
					else devVolume=0;
					linkdata4.setVolumeMin(arr_minVolAllVeh[m]);
					linkdata4.setVolumeMax(arr_maxVolAllVeh[m]);
					linkdata4.setVolumeDev(devVolume);
					if((m==numDataInt-1) && linkdata4.getEndTime()==0){ //Change 24:00:00 to 23:59:59 else AIMSUN error
						linkdata4.setEndTime(86399);
						detdata4.setEndTime(86399);
					}
					list_AllVeh.AddTail(linkdata4); 
					detlist_AllVeh.AddTail(detdata4); 
					
					msg.Format("m=%d, Link=%ld,%ld, IniTime=%d, EndTime=%d, CARVol=%d, LGVVol=%d, HGVVol=%d, AllVol=%d, Spd=%g, TT=%d",
									   m,linkdata1.getExternalID(),linkdata1.getSectionID(),linkdata1.getInitialTime(),linkdata1.getEndTime(),
									   linkdata1.getVolume(),linkdata2.getVolume(),linkdata3.getVolume(),linkdata4.getVolume(),
									   linkdata1.getSpeed(),linkdata1.getTravelTime());
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);
					msg.Format("m=%d, Det=%ld,%s, IniTime=%d, EndTime=%d, CARCount=%d, LGVCount=%d, HGVCount=%d, AllCount=%d, Spd=%g",
									   m,detdata1.getDetectorID(),detdata1.getExternalID(),detdata1.getInitialTime(),detdata1.getEndTime(),detdata1.getCount(),detdata2.getCount(),detdata3.getCount(),detdata4.getCount(),detdata1.getSpeed());
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);

					//Reset after each File(5 days)
					speed=CSimPty::NA_LK_SPD;
					traveltime=CSimPty::NA_LK_TTIME;
					linklength=CSimPty::NA_LK_LENGTH;
					dataStartTime=dataEndTime;
					dataEndTime=dataEndTime+ts;
					totCountAllVeh=0;
					totVolumeAllVeh=0;
				}//end [5] Running thru 4 time intervals
				//IMPORTANT - vtr_LinkData is sorted by Veh Type 1st , then by Time
				vtr_LinkData.AddTail(&list_CarTaxi);
				vtr_LinkData.AddTail(&list_LGV);
				vtr_LinkData.AddTail(&list_HGVBus);
				vtr_LinkData.AddTail(&list_AllVeh);
				vtr_DetData.AddTail(&detlist_CarTaxi);
				vtr_DetData.AddTail(&detlist_LGV);
				vtr_DetData.AddTail(&detlist_HGVBus);
				vtr_DetData.AddTail(&detlist_AllVeh);

				//[6] Close File
				if (fclose(configFile) != 0)
				{
					CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadTMStationDataFromFile","Cannot close File");
				}
				msg.Format(" Size of vtr_LinkData=%d, vtr_DetData=%d",vtr_LinkData.GetCount(),vtr_DetData.GetCount());
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadTMStationDataFromFile",msg);
		
			}//[2] can open file
		}//[1] loop thru all stations & directions

	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadTMStationDataFromFile",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadTMStationDataFromFile","Unknown error");
	}

}//end loadTMStationDataFromFile

/*REMOVE later
//To load the Mapping of OD to Path ID 
//And SectID to itransport Link ID in each Path for each Replication
void CLinkDataCalib::loadODPathMapLinkIDFromFile(CList <int,int> *vtr_RealRepID, CList <int,int> *vtr_SimRepID, CString file_PopularOD)
{
	FILE *configFile;
	CString msg;
	CString s1,s2;
	char *strInput;
	char* token;
	char seps[]=",";
	_TCHAR *chrHeader= _T("#");

	try{
		//[A1] Connect to DB to get PathDef, Link Length,PathSect
		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would have thrown exception

		//[A2] Open PathDef File to get Path ID
		CString key_RepPathID;
		int numsect;
		int origin, dest;
		int repID,pathID;
		CMap < CString, LPCSTR, int, int > tmp_MapPath; //key=RepID|PathID, obj=NumSect
	
		if ((configFile = fopen(file_PopularOD, "r")) == NULL){
			msg.Format("  File=%s not found",file_PopularOD);
			CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadODPathMapLinkIDFromFile",msg);
		}

		//[A3] String Tokenize
		while (!feof(configFile)) //Not end of file yet
		{
			fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
			int ctr=0;
			s2=s1; //Make a copy
			int n1=s2.Find(chrHeader);  //Header="#" which marks unwanted paths
//			TRACE("n1=%d, s2=%s\n",n1,s2);
		
			strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
			token = strtok(strInput, seps);
			while( token != NULL && n1<0) 	// While there are tokens in "string" and it is not a commented line with #
			{
				if(ctr==0) {//EMME2 Origin
				}
				else if(ctr==1) {//EMME2 Dest
				}
				else if(ctr==2) { //AIMSUN Origin
					origin=atoi(token);
				}
				else if(ctr==3){//AIMSUN Dest
					dest=atoi(token);

					//For each set of OD, get the path ID for each replication
					POSITION pos=vtr_RealRepID->GetHeadPosition();
					for(int r=0;r<vtr_RealRepID->GetCount();r++){
						repID=vtr_RealRepID->GetNext(pos);
						//IMPORTANT - same OD but different repID can have different path ID for same path
						getPathDefFromDB(repID,origin,dest,&pathID,&numsect);
						
						if(numsect>0){
							getPathSectFromDB(repID,pathID,numsect);
							key_RepPathID.Format("%d|%d",repID,pathID);
							tmp_MapPath.SetAt(key_RepPathID,numsect);
							vtr_RealSortedPathID.AddTail(key_RepPathID); //IMPORTANT - used to iterate later

							msg.Format("  REAL tmp_MapPath: Key=%s, NumSect=%d Sizeof vtr_RealSortedPathID=%d",key_RepPathID,numsect,vtr_RealSortedPathID.GetCount());
							CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadODPathMapLinkIDFromFile",msg);
						}
						//reset
						pathID=0;
						numsect=0;
					}//end loop thru Real Rep

					pos=vtr_SimRepID->GetHeadPosition();
					for(r=0;r<vtr_SimRepID->GetCount();r++){
						repID=vtr_SimRepID->GetNext(pos);

						getPathDefFromDB(repID,origin,dest,&pathID,&numsect);
						if(numsect>0){
							getPathSectFromDB(repID,pathID,numsect);
							key_RepPathID.Format("%d|%d",repID,pathID);
							tmp_MapPath.SetAt(key_RepPathID,numsect);
							vtr_SimSortedPathID.AddTail(key_RepPathID); //IMPORTANT - used to iterate later

							msg.Format("  SIM tmp_MapPath: Key=%s, NumSect=%d Sizeof vtr_SimSortedPathID=%d",key_RepPathID,numsect,vtr_SimSortedPathID.GetCount());
							CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadODPathMapLinkIDFromFile",msg);
						}
						//reset
						pathID=0;
						numsect=0;
					}//end loop thru Sim Rep ID
				}//end 3rd column
				//Can ignore the rest of the columns
				token = strtok(NULL, seps); //next token
				ctr++;
			}//while still have tokens
			free(strInput);
		}//not end of file

		//[A4] Close File
		if (fclose(configFile) != 0){
			CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadODPathMapLinkIDFromFile","Cannot close File");
		}
		msg.Format(" Size of tmp_MapPath=%d\n",tmp_MapPath.GetCount());
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadODPathMapLinkIDFromFile",msg);

	}//end try
	catch(_com_error e)
	{
		msg.Format("DBCom error: %s",(LPCSTR)e.Description());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadODPathMapLinkIDFromFile",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(exception e){
		msg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadODPathMapLinkIDFromFile",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadODPathMapLinkIDFromFile",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//end loadODPathMapLinkIDFromFile*/

/*REMOVE later
//Method for ScaleFactor & Calibration
void CLinkDataCalib::loadLinkDataFromDBPathBased(CTime startCTime,
											CTime endCTime,
											int sectDataInt)
{	
	CString strMsg; //For printing
	CString sqlQuery1,sqlQuery2;
	
	int initimeInSec=startCTime.GetHour()*3600+startCTime.GetMinute()*60+startCTime.GetSecond();
	int endtimeInSec=endCTime.GetHour()*3600+endCTime.GetMinute()*60+endCTime.GetSecond();
	int numIntervals=(endtimeInSec-initimeInSec)/sectDataInt;
	CTimeSpan ts(0,0,0,sectDataInt); //value in sec
	CTime dataStartTime=startCTime;
	CTime dataEndTime=startCTime+ts;

	int ctrIntWithData=0;
	float sys_LinkLength=0.0; //Length of path, for computing ave sys tt (sec/km)
	vector <CLinkData> list_LinkData;  //Create a new vtr for this path
	CLinkData linkInVtr;
	CString keyRepPathID;
	int repID,pathID;
	char *strInput;
	char *token;
	char keyseps[]   = "|"; //separator of /, space and :
	long externalID=CSimPty::NA_LINKID;
	float speed=CSimPty::NA_LK_SPD;
	int volume=CSimPty::NA_LK_VOL;
	int traveltime=CSimPty::NA_LK_TTIME; //in seconds
	try{
		//[1] Connect to DB if not already connected
		if(m_pHistConnection==NULL)
			m_pHistConnection=CDBConnect::getHistConnect(); //Any problems would have thrown exception
	
		if(m_pHistConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 

			//[2] Run thru Replication and Paths
			POSITION pos=map_PathLinkID.GetStartPosition();
			for(int i=0;i<map_PathLinkID.GetCount();i++){
				map_PathLinkID.GetNextAssoc(pos, keyRepPathID, list_LinkData);
				strInput=_strdup((LPCSTR) keyRepPathID);
				token = strtok(strInput, keyseps);
				repID=atoi(token);
				token = strtok(NULL, keyseps); //Get next
				pathID=atoi(token);
				
				//[3] Run thru each section ID in this Rep and Path
				for(int j=0;j<list_LinkData.size();j++){
					linkInVtr=(CLinkData) list_LinkData[j];

					//[4] Run thru time intervals.
					//Get Average values e.g. itpt data at freq of 5 min but we want sectdata at 15 min, must find average across the 15 min
					for(int t=0;t<numIntervals;t++){
						sqlQuery1.Format("SELECT LINK_ID,AVG(SPEED),AVG(VOL) FROM %s WHERE ",CDBConnect::TB_HIST_LINKDATA);
						sqlQuery1+="DATE_TIME>{TS '"+dataStartTime.Format("%Y-%m-%d : %H-%M-%S")+"'} AND ";
						sqlQuery1+="DATE_TIME<={TS '"+dataEndTime.Format("%Y-%m-%d : %H-%M-%S")+"'} "; //Must be exclusive or else extra record
						sqlQuery2.Format("AND LINK_ID =%ld ",linkInVtr.getExternalID());
						sqlQuery1=sqlQuery1+sqlQuery2+"GROUP BY LINK_ID";  

						//IMPORTANT - sorting so that later can compute average values easily
						//Also different link ID will demarcate the cut off average time
						strMsg.Format("t=%d %s",t,sqlQuery1);
						CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadLinkDataFromDBPathBased",strMsg);

						//[5] Execute Query
						m_pHistConnection->Execute((LPCTSTR) sqlQuery1,NULL,adExecuteNoRecords);
						m_pRecordset->Open((LPCTSTR) sqlQuery1,(IDispatch*)m_pHistConnection,adOpenDynamic,adLockPessimistic,adCmdText);

						_bstr_t recordvalue;  //To get values of record		
						while(!m_pRecordset->adoEOF) //[4] Run through rows
						{
							try{
								recordvalue = m_pRecordset->Fields->GetItem("LINK_ID")->Value ;
								externalID=atol((LPCSTR) recordvalue);

								recordvalue = m_pRecordset->Fields->GetItem("AVG(SPEED)")->Value ;
								if(recordvalue.length()>0) speed=atof((LPCSTR) recordvalue);
						
								recordvalue = m_pRecordset->Fields->GetItem("AVG(VOL)")->Value ;
								if(recordvalue.length()>0) volume=atoi((LPCSTR) recordvalue);

//								strMsg.Format("CHECK: link=%ld speed=%g vol=%d",externalID,speed,volume);
//								CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadITPTLinkDataFromDB",strMsg);
							}
							catch(exception &e2){
								strMsg.Format(" Invalid LinkData, Link=%ld Spd=%g Vol=%d: %s",externalID,speed,volume,e2.what());
								CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadLinkDataFromDBPathBased",strMsg);
							}
							catch(...){
								strMsg.Format(" Invalid LinkData, Link=%ld Spd=%g Vol=%d",externalID,speed,volume);
								CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadLinkDataFromDBPathBased",strMsg);
							}
							m_pRecordset->MoveNext(); //Move to next row
						}//end[5]  rows of data for each time interval (e.g. 15 mins)
						m_pRecordset->Close();

						//Check data validity.  If data not valid, do not add to vector
						if(speed!=CSimPty::NA_LK_SPD && volume!=CSimPty::NA_LK_VOL) { 
							//Compute Link Travel Time
							if(linkInVtr.getLinkLength()!=CSimPty::NA_LK_LENGTH)
								traveltime=linkInVtr.getLinkLength() / (speed*1000/3600);
							CLinkData linkdata(CSimPty::NA_LINKID,externalID,linkInVtr.getLinkLength(),CSimPty::VEH_ALL,
														dataStartTime,dataEndTime,speed,volume,traveltime);
							
							if(t==(numIntervals-1) && linkdata.getEndTime()==0){
								linkdata.setEndTime(86399); //Convert 24:00:00 to 23:59:59
							}

							sys_Vol+=volume;  //Add up all link volume to compute sys volume later
							sys_Spd+=speed;
							sys_TravelTime+=traveltime;
							sys_LinkLength+=linkdata.getLinkLength(); //in meters

							strMsg.Format(" ValidData: LinkID=%ld, Length=%g, Vol=%d, Spd=%g, TT=%d, InitTime=%d, EndTime=%d",linkdata.getExternalID(),linkdata.getLinkLength(), linkdata.getVolume(),linkdata.getSpeed(),linkdata.getTravelTime(),linkdata.getInitialTime(), linkdata.getEndTime());
							CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadLinkDataFromDBPathBased",strMsg);
							vtr_LinkData.AddTail(linkdata);							
							++ctrIntWithData;
						}//valid data 

						//Reset
						dataStartTime=dataEndTime;
						dataEndTime+=ts;
						externalID=CSimPty::NA_LINKID;
						speed=CSimPty::NA_LK_SPD;
						volume=CSimPty::NA_LK_VOL;
						traveltime=CSimPty::NA_LK_TTIME; //in seconds
					}//end [4] run thru time intervals

					//Need to record links with incomplete datqa
					if(numIntervals!=ctrIntWithData){
						strMsg.Format("LinkData incomplete, Check Link=%ld, NumIntervalsWithData=%d",linkInVtr.getExternalID(),ctrIntWithData);
						CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadLinkDataFromDBPathBased",strMsg);

						//May want to exclude this path from DB cos incomplete data result in errorneuos computation of path travel time
//						throw exception(strMsg);
						
						//REMOVE later - Temporary for testing purpose, allow the program to go thru
						dataStartTime=startCTime;
						dataEndTime=startCTime+ts;
						speed=90.0; //Just put in some arbitrary values
						volume=0;
						for(int j=0;j<ctrIntWithData;j++){	 //Clean away incomplete data
							vtr_LinkData.RemoveTail();
						}
						for(int i=0;i<numIntervals;i++){							
							//Compute Link Travel Time
							if(linkInVtr.getLinkLength()!=CSimPty::NA_LK_LENGTH)
								traveltime=linkInVtr.getLinkLength() / (speed*1000/3600);
							CLinkData linkdata(CSimPty::NA_LINKID,linkInVtr.getExternalID(),linkInVtr.getLinkLength(),CSimPty::VEH_ALL,
														dataStartTime,dataEndTime,speed,volume,traveltime);
							if(i==(numIntervals-1) && linkdata.getEndTime()==0){
								linkdata.setEndTime(86399); //Convert 24:00:00 to 23:59:59
							}

							sys_Vol+=volume;  //Add up all link volume to compute sys volume later
							sys_Spd+=speed;
							sys_TravelTime+=traveltime;
							sys_LinkLength+=linkdata.getLinkLength(); //in meters

							strMsg.Format("  outstanding - FictitiousData: LinkID=%ld, Length=%g, Vol=%d, Spd=%g, TT=%d, InitTime=%d, EndTime=%d",linkdata.getExternalID(),linkdata.getLinkLength(), linkdata.getVolume(),linkdata.getSpeed(),linkdata.getTravelTime(),linkdata.getInitialTime(), linkdata.getEndTime());
							CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadLinkDataFromDBPathBased",strMsg);
							vtr_LinkData.AddTail(linkdata);
							dataStartTime=dataEndTime;
							dataEndTime+=ts;
						}//temporary solution REMOVE later
					}//validity check fail

					ctrIntWithData=0; //reset
					dataStartTime=startCTime;
					dataEndTime=startCTime+ts;
					externalID=CSimPty::NA_LINKID;
					speed=CSimPty::NA_LK_SPD;
					volume=CSimPty::NA_LK_VOL;
					traveltime=CSimPty::NA_LK_TTIME; //in seconds

				} //[3] end looping thru all sections in 1 path
				free(strInput);
			}//[2] end loop thru all Paths
		} //if connection not null

		//[5] IMPORTANT - Compute system average values
		if(vtr_LinkData.GetCount()>0){
			sys_Vol=static_cast<int>(sys_Vol/vtr_LinkData.GetCount());
			sys_Spd=sys_Spd/vtr_LinkData.GetCount();
			sys_TravelTime=static_cast<int>(sys_TravelTime/(sys_LinkLength/1000)); //IMPORTANT - in sec/km
		}
		else{
			sys_Vol=CSimPty::NA_LK_VOL;
			sys_Spd=CSimPty::NA_LK_SPD;
			sys_TravelTime=CSimPty::NA_LK_TTIME;
		}
		strMsg.Format("  Num of Link Data=%d, SysVol=%d veh/h, SysSpd=%g km/h, SysTT=%d sec/km",vtr_LinkData.GetCount(),sys_Vol,sys_Spd,sys_TravelTime);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadLinkDataFromDBPathBased",strMsg);
	}
	catch(_com_error e)
	{
		strMsg.Format("DBCom error: %s",(LPCSTR)e.Description());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadLinkDataFromDBPathBased",strMsg);
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw exception(strMsg);
	}
	catch(exception e){
		strMsg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadLinkDataFromDBPathBased",strMsg);
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw exception(strMsg);
	}
	catch(...){
		strMsg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadLinkDataFromDBPathBased",strMsg);
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw exception(strMsg);
	}

}//loadLinkDataFromDBPathBased*/

void CLinkDataCalib::dataCheckAndLoadFromAIMSUNSectSta(int repID, int sectDataInt){
	CString msg;
	try{
		int size = vtr_LinkData.GetCount();
		CLinkData linkData ;
		POSITION position ;
	
		for(int index = 0; index < size; index++){
			position = vtr_LinkData.FindIndex(index);
			linkData = (CLinkData)vtr_LinkData.GetAt(position);

			//Only attempt to get from SECTSTA when missing volume data. TM data is backup
			if(linkData.getVolume() == CSimPty::NA_LK_VOL || linkData.getVolume() ==0){ //IMPORTANT - add criteria of 0 bcos can have all vol=0
				msg.Format("Index=%d, Link=%ld, InvalidVol=%g, load from Rep=%d", 
					index,linkData.getExternalID(),linkData.getVolume(),repID);
				CLogger::writeLog(CLogger::DBG, "CLinkDataCalib", "dataCheckAndLoadFromAIMSUNSectSta", msg);
				loadFromAIMSUNSectsta(repID, index, sectDataInt);		
			}
		}

		if(position != NULL)
			position = NULL;
	}
	catch(_com_error e)
	{
		msg.Format("DBCom error: %s",(LPCSTR)e.Description());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib", "dataCheckAndLoadFromAIMSUNSectSta", msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);	
		m_pLiveConnection=NULL;
		throw exception(msg);
	}
	catch(exception e){
		msg.Format("Error: %s", e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","dataCheckAndLoadFromAIMSUNSectSta",msg);
		if(m_pLiveConnection!=NULL)CDBConnect::endLiveConnect(m_pLiveConnection);	
		m_pLiveConnection=NULL;
		throw exception(msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","dataCheckAndLoadFromAIMSUNSectSta",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);	
		m_pLiveConnection=NULL;
		throw exception(msg);
	}

}//end dataCheckAndLoadFromAIMSUNSectSta

//If this method is called, there is missing data from HIST_LINK_DATA
//We will use TM station data as backup
void CLinkDataCalib::loadFromAIMSUNSectsta(int nRepID,int index,int sectDataInt){
	CString strMsg; //For printing
	CString sqlQuery1, sqlQuery2, sqlQueryWhere;

	int volume = CSimPty::NA_LK_VOL;
	float speed = CSimPty::NA_LK_SPD;	
	int travelTime=CSimPty::NA_LK_TTIME;
	int startTime = 0;
	int endTime = 0;
	long externalID = CSimPty::NA_LINKID;	
	CLinkData oriLinkData ; //stores original data from HIST_LINK_DATA
	int detcount = CSimPty::NA_LK_VOL;
	CDetData oriDetData ; //stores original data from HIST_LINK_DATA
	
	try{
		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		if(m_pLiveConnection!=NULL){
			//IMPORTANT - both CList must be synchronised in number of entries
			POSITION linkposition = vtr_LinkData.FindIndex(index);
			POSITION detposition = vtr_DetData.FindIndex(index);
			oriLinkData = (CLinkData) vtr_LinkData.GetAt(linkposition);
			oriDetData = (CDetData) vtr_DetData.GetAt(detposition);
			
			/** initialize value */
			externalID = oriLinkData.getExternalID();
			volume = oriLinkData.getVolume();
			startTime = oriLinkData.getInitialTime();
			endTime = oriLinkData.getEndTime();
			speed = oriLinkData.getSpeed();
			travelTime=oriLinkData.getTravelTime();
			//For det, get the original values
			detcount = oriDetData.getCount();

			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 		
		
			//IMPORTANT - Must exclude summary row
			sqlQueryWhere.Format("WHERE EXTERNALID = %ld AND RID = %d AND CTYPE =%d AND (TFROM <= %d AND TTO > %d) AND (TFROM < %d AND TTO >= %d) ",
										externalID,nRepID,CSimPty::VEH_ALL, startTime, startTime, endTime,endTime);
			sqlQuery1.Format("SELECT EXTERNALID, AVG(SPD1) AS SPEED, AVG(FLOW) AS VOL FROM %s ", CDBConnect::TB_SECTSTA);
			sqlQuery1=sqlQuery1+sqlQueryWhere+"AND (TTO-TFROM)!=";
			sqlQuery2.Format("(SELECT MAX(TTO-TFROM) FROM %s ",CDBConnect::TB_SECTSTA);
			sqlQuery2=sqlQuery2+sqlQueryWhere+") ";
			sqlQuery1 = sqlQuery1 + sqlQuery2 + "GROUP BY EXTERNALID";
			strMsg.Format("%s",sqlQuery1);			
			CLogger::writeLog(CLogger::TEST, "CLinkDataCalib", "loadFromAIMSUNSectsta", strMsg);
		
			//[5] Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery1, NULL, adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery1,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

			_bstr_t recordvalue;  //To get values of record					
			
			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("SPEED")->Value ;
					if(recordvalue.length()>0) speed=atof((LPCSTR) recordvalue);
					//Don't replace if already got value from HIST_LINK_DATA
					if(speed!=CSimPty::NA_LK_SPD && speed!=0) {
						oriLinkData.setSpeed(speed);
						oriDetData.setSpeed(speed);
					}

					recordvalue = m_pRecordset->Fields->GetItem("VOL")->Value ;
					if(recordvalue.length()>0) volume=atoi((LPCSTR) recordvalue);
					if(volume!=CSimPty::NA_LK_VOL && volume!=0) {
						oriLinkData.setVolume(volume);
						detcount=static_cast<int>(volume/(3600/sectDataInt)); //Change from veh/h to count
						oriDetData.setCount(detcount);
					}

					//Compute Link Travel Time
					//Don't replace if already got value from HIST_LINK_DATA
					if(travelTime==CSimPty::NA_LK_TTIME) { //Only do if did not have data from HIST_LINK_DATA
						if(speed == CSimPty::NA_LK_SPD || oriLinkData.getLinkLength()==CSimPty::NA_LK_LENGTH) {
							travelTime = CSimPty::NA_LK_TTIME;
						}
						else {
							travelTime = oriLinkData.getLinkLength() / (speed * 1000/3600);
						}
						oriLinkData.setTravelTime(travelTime);
					}

					vtr_LinkData.SetAt(linkposition,oriLinkData); //Replace
					vtr_DetData.SetAt(detposition,oriDetData); //Replace
					strMsg.Format(" BackupData: i=%d, LinkID=%ld, Vol=%d, Spd=%g, TT=%d, InitTime=%d, EndTime=%d, Length=%g",
									index, oriLinkData.getExternalID(), oriLinkData.getVolume(),
									oriLinkData.getSpeed(),oriLinkData.getTravelTime(),oriLinkData.getInitialTime(), 
									oriLinkData.getEndTime(),oriLinkData.getLinkLength());
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadFromAIMSUNSectsta",strMsg);
					strMsg.Format(" BackupData: i=%d, DetID=%s, Count=%d, Spd=%g, InitTime=%d, EndTime=%d",
									index, oriDetData.getExternalID(), oriDetData.getCount(),oriDetData.getSpeed(),
									oriDetData.getInitialTime(), oriDetData.getEndTime());
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadFromAIMSUNSectsta",strMsg);
				}
				catch(exception &e2){
					strMsg.Format(" InvalidData: Link=%ld Spd=%g Vol=%d: %s",externalID,speed,volume,e2.what());
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadFromAIMSUNSectsta",strMsg);
				}
				catch(...){
					strMsg.Format(" InvalidData: Link=%ld Spd=%g Vol=%d",externalID,speed,volume);
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadFromAIMSUNSectsta",strMsg);
				}
				m_pRecordset->MoveNext(); //Move to next row
			}//end[5]  rows of data for each time interval (e.g. 15 mins)
			m_pRecordset->Close();	
		}
	}
	catch(_com_error e)
	{
		strMsg.Format("DBCom error: %s",(LPCSTR)e.Description());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadFromAIMSUNSectsta",strMsg);
		if(m_pLiveConnection!=NULL) CDBConnect::endHistConnect(m_pLiveConnection);
		throw exception(strMsg);
	}
	catch(exception e){
		strMsg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadFromAIMSUNSectsta",strMsg);
		if(m_pLiveConnection!=NULL) CDBConnect::endHistConnect(m_pLiveConnection);
		throw exception(strMsg);
	}
	catch(...){
		strMsg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadFromAIMSUNSectsta",strMsg);
		if(m_pLiveConnection!=NULL) CDBConnect::endHistConnect(m_pLiveConnection);
		throw exception(strMsg);
	}
	
}//end loadFromAIMSUNSectsta

//For Calibration, Search for incident free data from HIST_LINK_DATA and process into LinkData
//Also process into DetData at the same time
//Both will follow sectDataInt
void CLinkDataCalib::loadLinkDataFromDBLinkBased(CTime startCTime,CTime endCTime,int dataInt)
{	
	int iniTimeInSec = startCTime.GetHour() * 3600 + startCTime.GetMinute() * 60 +startCTime.GetSecond(); //chg to seconds
	int endTimeInSec = endCTime.GetHour() * 3600 +endCTime.GetMinute() * 60 +endCTime.GetSecond();
	int numIntervals = (endTimeInSec - iniTimeInSec) / dataInt;
	long detID, sectID;
	int ctrValidSpd = 0;
	int ctrValidVol = 0;
	int lkvolume = CSimPty::NA_LK_VOL;
	int detcount = CSimPty::NA_LK_VOL;
	int travelTime = CSimPty::NA_LK_TTIME; //in seconds
	float lkVolFactor=0.0;
	
	CTimeSpan timeSpan(0, 0, 0, dataInt); //value in second
	CTime startTime = startCTime;
	CTime endTime = startCTime + timeSpan;
	long externalID = CSimPty::NA_LINKID;
	float sys_LinkLength = 0.0; // length of path, for computing ave system tt (sec/km) 
	float speed = CSimPty::NA_LK_SPD;
	float floatLinkLength = 0.0;	
	int numHistIR = 0;	

	CString msg; //For printing
	CString sqlQuery1, sqlQuery2, objMap, keyStationID;
	char *strInput;
	char *token;
	char keySeps[]   = "|"; //separator of /, space and :		

	try{
		//[1] Connect to DB
		if(m_pHistConnection==NULL)
			m_pHistConnection=CDBConnect::getHistConnect(); //Any problems would have thrown exception
		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would have thrown exception
	
		if(m_pHistConnection!=NULL && m_pLiveConnection!=NULL ){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 

			//[2] Run thru Replication and Paths			
			POSITION pos=map_StationLinkID.GetStartPosition();
			while(pos!=NULL){
				map_StationLinkID.GetNextAssoc(pos, keyStationID, objMap);	//key=StationID_Dir	
				strInput=_strdup((LPCSTR) objMap);
				int ctr=0;
				token = strtok(strInput, keySeps); //obj=LinkID|SectID|DetID|Factor
				while(token!=NULL){
					if(ctr==0) externalID = atol(token);
					if(ctr==1) sectID=atol(token);
					if(ctr==2) detID = atol(token);
					if(ctr==3) lkVolFactor=atof(token);

					token = strtok(NULL, keySeps); //Get next
					++ctr;
				}

				///[3] get Link Length based on the given Link ID. IMPORTANT - use Live Connection
				floatLinkLength = getLinkLengthFromDB(externalID); 

				//[4]  Check if link data within this interval belongs to any IR duration. If so, cannot use inc data for Calib
				//MPORTANT - use HIST Connection
				numHistIR = getNumHistIRFromDB(externalID,startCTime,endCTime); 

				if(numHistIR==0){//Must be Incident Free
					//[5] Run thru time intervals.
					//Get Ave values e.g. itpt data at freq of 5 min but we want sectdata at 15 min, must find ave across the 15 min
					for(int t = 0; t < numIntervals; t++){
						sqlQuery1.Format("SELECT LINK_ID,AVG(SPEED),AVG(VOL) FROM %s WHERE ",CDBConnect::TB_HIST_LINKDATA);
						sqlQuery1 +="DATE_TIME>{TS '" + startTime.Format("%Y-%m-%d : %H-%M-%S")+"'} AND ";
						sqlQuery1 +="DATE_TIME<={TS '"+ endTime.Format("%Y-%m-%d : %H-%M-%S")+"'} "; //Must be exclusive or else extra record
						sqlQuery2.Format("AND LINK_ID =%ld ", externalID);
						sqlQuery1 = sqlQuery1 + sqlQuery2 + "GROUP BY LINK_ID";  
						//IMPORTANT - sorting so that later can compute average values easily
						//Also different link ID will demarcate the cut off average time
						msg.Format("t=%d %s",t,sqlQuery1);
						CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadLinkDataFromDBLinkBased", msg);

						//Execute Query						
						m_pHistConnection->Execute((LPCTSTR) sqlQuery1,NULL,adExecuteNoRecords);
						m_pRecordset->Open((LPCTSTR) sqlQuery1,(IDispatch*)m_pHistConnection,adOpenDynamic,adLockPessimistic,adCmdText);
						_bstr_t recordValue;  //To get values of record					
						
						//[6] No DB Record. Also must add to vector vtr_LinkData, so that later can try retrieve from bckupRep in SECTSTA
						if(m_pRecordset->adoEOF){
							speed = CSimPty::NA_LK_SPD;
							travelTime = CSimPty::NA_LK_TTIME;
							lkvolume= CSimPty::NA_LK_VOL;  //IMPORTANT units=veh/h
							detcount=CSimPty::NA_LK_VOL;  //IMPORTANT units=counts
							//Formulate LinkData.   At the same time formulate DetData
							CLinkData linkdata(sectID, externalID, floatLinkLength, CSimPty::VEH_ALL,startTime, endTime, speed, lkvolume, travelTime);
							CDetData detdata(detID,keyStationID,keyStationID,CSimPty::VEH_ALL,startTime, endTime, 
								speed,detcount,CSimPty::NA_LK_OCC,CSimPty::NA_LK_DENSITY,CSimPty::NA_LK_HEADWAY);
							 //Convert 24:00:00 to 23:59:59. Else got error
							if(t == (numIntervals - 1) && linkdata.getEndTime()==0){
								linkdata.setEndTime(86399);
								detdata.setEndTime(86399);
							}
							sys_LinkLength += floatLinkLength; //in meters

							msg.Format(" NoDataInDB: t=%d, LinkID=%ld, Vol=%d, Spd=%g, TT=%d, InitTime=%d, EndTime=%d, Length=%g",
											t,linkdata.getExternalID(), linkdata.getVolume(),
											linkdata.getSpeed(),linkdata.getTravelTime(),linkdata.getInitialTime(), 
											linkdata.getEndTime(),linkdata.getLinkLength());
							CLogger::writeLog(CLogger::DBG,"CLinkDataCalib", "loadLinkDataFromDBLinkBased",msg);
							vtr_LinkData.AddTail(linkdata);	
							msg.Format(" NoDataInDB: t=%d, DetID=%s, Count=%d, Spd=%g, InitTime=%d, EndTime=%d",
											t,detdata.getExternalID(), detdata.getCount(),detdata.getSpeed(),detdata.getInitialTime(), detdata.getEndTime());
							CLogger::writeLog(CLogger::DBG,"CLinkDataCalib", "loadLinkDataFromDBLinkBased",msg);
							vtr_DetData.AddTail(detdata);
						}//No record in DB
						else{ //[7] Got record in DB
							while(!m_pRecordset->adoEOF) //Run through rows
							{
								try{
									try{ //7a IMPORTANT - Could have empty values in DB, will throw exception
										recordValue = m_pRecordset->Fields->GetItem("AVG(SPEED)")->Value ;
										if(recordValue.length()>0) {
											speed = atof((LPCSTR)recordValue);
											//IMPORTANT - values like 0 bring down the average. Don't consider as valid values
											//But don't protect first, Vol more critical
//											if(speed<=CSimPty::MIN_LK_SPD) speed =CSimPty::NA_LK_SPD;
										}
									}
									catch(...){
										speed=CSimPty::NA_LK_SPD;
										msg.Format("  EmptySpd: t=%d, Link=%ld DetID=%s, Spd=%g",t,externalID, keyStationID,speed);
										CLogger::writeLog(CLogger::TEST, "CLinkDataCalib","loadLinkDataFromDBLinkBased",msg);
									}

									try{ //7b IMPORTANT - Could have empty values in DB, will throw exception
										recordValue = m_pRecordset->Fields->GetItem("AVG(VOL)")->Value ;
										if(recordValue.length()>0) {
											lkvolume = atoi((LPCSTR)recordValue);			
										}
										//IMPORTANT - values like Vol=15 bring down the average. Don't consider as valid values
										if(lkvolume<=CSimPty::MIN_LK_VOL) {
											lkvolume =CSimPty::NA_LK_VOL;
										}
									}
									catch(...){
										lkvolume=CSimPty::NA_LK_VOL;
										msg.Format("  EmptyVol: t=%d, Link=%ld DetID=%s, Vol=%d",t,externalID, keyStationID, lkvolume);
										CLogger::writeLog(CLogger::TEST, "CLinkDataCalib","loadLinkDataFromDBLinkBased",msg);
									}
										
									//7c Compute Link Travel Time
									if(speed == CSimPty::NA_LK_SPD || floatLinkLength==CSimPty::NA_LK_LENGTH) {
										travelTime = CSimPty::NA_LK_TTIME;
									}
									else {
										travelTime = floatLinkLength / (speed * 1000/3600);
										sys_Spd += speed;
										sys_TravelTime += travelTime;
										++ctrValidSpd;
									}

									//[8 Further process Lk Vol based on LTA given factor and process detvol
									if(lkvolume != CSimPty::NA_LK_VOL) {
										msg.Format("  B4Process: t=%d, Link=%ld DetID=%s, Factor=%g, Vol=%d",t,externalID, keyStationID, lkVolFactor, lkvolume);
										CLogger::writeLog(CLogger::DBG, "CLinkDataCalib","loadLinkDataFromDBLinkBased",msg);
										lkvolume=lkvolume*lkVolFactor;
										//IMPORTANT - Switch veh/h to count for Detector
										detcount=static_cast<int>(lkvolume/(3600/dataInt));  
										sys_Vol += lkvolume;  //Add up all link volume to compute sys volume later
										++ctrValidVol;
									}
									else{
										detcount= CSimPty::NA_LK_VOL;
									}

									//[9] Formulate DetData at the same time
									CLinkData linkdata(sectID, externalID, floatLinkLength, CSimPty::VEH_ALL,startTime, endTime, speed, lkvolume, travelTime);
									CDetData detdata(detID,keyStationID,keyStationID,CSimPty::VEH_ALL,startTime, endTime, 
											speed,detcount,CSimPty::NA_LK_OCC,CSimPty::NA_LK_DENSITY,CSimPty::NA_LK_HEADWAY);
									
									//Convert 24:00:00 to 23:59:59
									if(t == (numIntervals - 1) && linkdata.getEndTime()==0){
										linkdata.setEndTime(86399); 
										detdata.setEndTime(86399); 
									}

									sys_LinkLength += floatLinkLength; //in meters

									msg.Format(" ValidData: t=%d, LinkID=%ld, Vol=%d, Spd=%g, TT=%d, InitTime=%d, EndTime=%d, Length=%g",
													t,linkdata.getExternalID(), linkdata.getVolume(),
													linkdata.getSpeed(),linkdata.getTravelTime(),linkdata.getInitialTime(), 
													linkdata.getEndTime(),linkdata.getLinkLength());
									CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadLinkDataFromDBLinkBased",msg);
									vtr_LinkData.AddTail(linkdata);	
									msg.Format(" ValidData: t=%d, DetID=%s, Count=%d, Spd=%g, InitTime=%d, EndTime=%d",
													t,detdata.getExternalID(), detdata.getCount(),
													detdata.getSpeed(),detdata.getInitialTime(), detdata.getEndTime());
									CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadLinkDataFromDBLinkBased",msg);
									vtr_DetData.AddTail(detdata);	
								}
								catch(exception &e2){
									msg.Format(" InvalidData: t=%d, Link=%ld, DetID=%s, Spd=%g Vol=%d: %s",t,externalID, keyStationID, speed, lkvolume, e2.what());
									CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadLinkDataFromDBLinkBased2",msg);
								}
								catch(...){
									msg.Format(" InvalidData: t=%d, Link=%ld, DetID=%s, Spd=%g Vol=%d",t,externalID, keyStationID, speed, lkvolume);
									CLogger::writeLog(CLogger::WARN, "CLinkDataCalib","loadLinkDataFromDBLinkBased",msg);
								}
								m_pRecordset->MoveNext(); //Move to next row
							}
						}//end[5]  rows of data for each time interval (e.g. 15 mins)
					
						//Reset
						startTime = endTime;
						endTime += timeSpan;
						speed = CSimPty::NA_LK_SPD;
						lkvolume = CSimPty::NA_LK_VOL;
						detcount = CSimPty::NA_LK_VOL;
						travelTime = CSimPty::NA_LK_TTIME; //in seconds
						m_pRecordset->Close();		
					}//end [4] run thru time intervals
				}//no Hist IR for this link and time period
				
				//OUTSTANDING - check time intervals if not enough, don't add to vtr

				startTime = startCTime;
				endTime = startCTime + timeSpan;
				externalID = CSimPty::NA_LINKID;
				speed = CSimPty::NA_LK_SPD;
				lkvolume = CSimPty::NA_LK_VOL;
				detcount = CSimPty::NA_LK_VOL;
				travelTime = CSimPty::NA_LK_TTIME; //in seconds
				numHistIR=0;
				free(strInput);
			}//[2] end loop thru all Paths
		} //if connection not null

		//[5] IMPORTANT - Compute system average values
		if(ctrValidVol>0)
			sys_Vol = static_cast<int>(sys_Vol/ctrValidVol);
		else
			sys_Vol = CSimPty::NA_LK_VOL;
		if(ctrValidSpd>0){
			sys_Spd = sys_Spd/ctrValidSpd;
			sys_TravelTime = static_cast<int>(sys_TravelTime/(sys_LinkLength/1000)); //IMPORTANT - in sec/km
		}
		else{
			sys_Spd = CSimPty::NA_LK_SPD;
			sys_TravelTime = CSimPty::NA_LK_TTIME;
		}
		msg.Format("  Num of Link Data=%d, CtrValidVol=%d, SysVol=%d veh/h, CtrValidSpd=%d, SysSpd=%g km/h, SysTT=%d sec/km",
					  vtr_LinkData.GetCount(), ctrValidVol,sys_Vol, ctrValidSpd,sys_Spd, sys_TravelTime);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadLinkDataFromDBLinkBased",msg);
	}
	catch(_com_error e)
	{
		msg.Format("DBCom error: %s",(LPCSTR)e.Description());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadLinkDataFromDBLinkBased",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw exception(msg);
	}
	catch(exception e){
		msg.Format("Error: %s", e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadLinkDataFromDBLinkBased",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw exception(msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadLinkDataFromDBLinkBased",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw exception(msg);
	}

}//loadLinkDataFromDBLinkBased

/*REMOVE later
void CLinkDataCalib::computeAveTTErrorPathBased(CTime startCTime,CTime endCTime, int pathDataInt,CList<int,int> *vtr_SimRepID,CList<int,int> *vtr_RealRepID)
{
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveTTErrorPathBased","Called ...");

	CString msg; //For printing
	CString sqlRealQuery,sqlSimQuery;
	CString sqlRealPathID,sqlSimPathID;

	int initime=startCTime.GetHour()*3600+startCTime.GetMinute()*60+startCTime.GetSecond();
	int endtime=endCTime.GetHour()*3600+endCTime.GetMinute()*60+endCTime.GetSecond();
	int numIntervals=(endtime-initime)/pathDataInt;
	int def_ctype=CSimPty::VEH_ALL; //Calibrate for all veh types
	int tfrom,tto;
	int rpathID,rrepID,spathID,srepID;
	int lastSimRepID,lastRealRepID;
	char *strInput;
	char *token;
	char keyseps[]="|";
//	vector <CLinkData> list_LinkData;  //Create a new vtr for this path
	lastSimRepID=vtr_SimRepID->GetTail();
	lastRealRepID=vtr_RealRepID->GetTail();
	int indexAtSim=0;
	float aveSimTT,aveRealTT;
	float aveErrorInPath=0.0;
	float totAveError=0.0;
	int ctrDataInt=0;
	_RecordsetPtr m_pRecordset; //to receive data

	try{
		// Connect to DB
		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would have thrown exception
		if(m_pLiveConnection!=NULL)
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 

		//[1] Loop thru REAL Paths
		//IMPORTANT - The order of RepID in vtr_SimRepID must correspond to that in map_PathLinkID
		POSITION rpos=vtr_RealSortedPathID.GetHeadPosition();
		POSITION spos=vtr_SimSortedPathID.GetHeadPosition();
		for(int r=0;r<vtr_RealSortedPathID.GetCount();r++){ 
			strInput=_strdup((LPCSTR) vtr_RealSortedPathID.GetNext(rpos));
			token = strtok(strInput, keyseps);
			rrepID=atoi(token);
			token = strtok(NULL, keyseps); //Get next token
			rpathID=atoi(token);
		
			//1a Real Replications
			if(rrepID!=lastRealRepID){ //Not the last row for this series of Sim Replications
				msg.Format("(RID=%d and ID=%d) OR ",rrepID,rpathID);
				sqlRealPathID+=msg;
//				TRACE("1a r=%d msg=%s\n",r,sqlRealPathID);
			}
			//1b Last row for this series of Sim Replications 
			else if(rrepID==lastRealRepID){
				msg.Format("(RID=%d and ID=%d)",rrepID,rpathID);
				sqlRealPathID+=msg;
//				TRACE("1b r=%d msg=%s\n",r,sqlRealPathID);

				//[2] Simulated Replications
				for(int s=indexAtSim;s<vtr_SimSortedPathID.GetCount();s++){ 
					strInput=_strdup((LPCSTR) vtr_SimSortedPathID.GetNext(spos));
					token = strtok(strInput, keyseps);
					srepID=atoi(token);
					token = strtok(NULL, keyseps); //Get next token
					spathID=atoi(token);
			
					//2a Not the last row for this series of Sim Replications
					if(srepID!=lastSimRepID){ 
						msg.Format("(RID=%d and ID=%d) OR ",srepID,spathID);
						sqlSimPathID+=msg;
//						TRACE("2a s=%d msg=%s\n",s,sqlSimPathID);
					}
					//2b Last row for this series of Sim Replications
					else if(srepID==lastSimRepID){
						msg.Format("(RID=%d and ID=%d)",srepID,spathID);
						sqlSimPathID+=msg;	
//						TRACE("2b s=%d msg=%s\n",s,sqlSimPathID);
						indexAtSim=s+1;

						msg.Format("RealPath=%s, SimPath=%s",sqlRealPathID,sqlSimPathID);
						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveTTErrorPathBased",msg);

						break;
					}//2b found last Sim RepID for this set of OD
					free(strInput);
				}//end[2] run thru Sim rep

				//[3] Loop thru Time Intervals
				tfrom=initime;
				tto=initime+pathDataInt;
				for(int t=0;t<numIntervals;t++){
					sqlRealQuery.Format("SELECT AVG(TTIME1) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and (",
										CDBConnect::TB_PATHSTA,def_ctype,tfrom,tto);
					sqlSimQuery=""+sqlRealQuery;

					sqlRealQuery=sqlRealQuery+sqlRealPathID+")";
					sqlSimQuery=sqlSimQuery+sqlSimPathID+")";

					msg.Format("3Real t=%d,  %s",t,sqlRealQuery);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","computeAveTTErrorPathBased",msg);

					msg.Format("3SIM  t=%d, %s",t,sqlSimQuery);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","computeAveTTErrorPathBased",msg);

					//Execute REAL Query
					for(int q=0;q<2;q++){
						if(q==0){
							m_pLiveConnection->Execute((LPCTSTR) sqlRealQuery,NULL,adExecuteNoRecords);
							m_pRecordset->Open((LPCTSTR) sqlRealQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
						}
						else if(q==1){
							m_pLiveConnection->Execute((LPCTSTR) sqlSimQuery,NULL,adExecuteNoRecords);
							m_pRecordset->Open((LPCTSTR) sqlSimQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
						}
						_bstr_t recordvalue;  //To get values of record		

						while(!m_pRecordset->adoEOF) //[4] Run through rows
						{
							try{
								recordvalue = m_pRecordset->Fields->GetItem("AVG(TTIME1)")->Value ;
								if(q==0) aveRealTT=atof((LPCSTR) recordvalue);
								if(q==1) {
									aveSimTT=atof((LPCSTR) recordvalue);
//									msg.Format("  aveRealTT=%g aveSimTT=%g",aveRealTT, aveSimTT);
//									CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","computeAveTravelTimeError",msg);
								}
							}
							catch(exception &e2){
								msg.Format("InvalidPathData, %s",e2.what());
								CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","computeAveTTErrorPathBased",msg);
							}
							catch(...){
								msg.Format("InvalidPathData");
								CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","computeAveTTErrorPathBased",msg);
							}
							m_pRecordset->MoveNext(); //Move to next row
						}//end[4]  rows
						m_pRecordset->Close();
					}//end running thru both Real & sim

					//Compute Ave Error
					aveErrorInPath=fabs((aveRealTT-aveSimTT)/aveRealTT);
					totAveError+=aveErrorInPath;
					++ctrDataInt;
					msg.Format("t=%d,  tfrom=%d, tto=%d, aveRealTT=%g, aveSimTT=%g, aveErrorInPath=%g, totAveError=%g",t,tfrom,tto, aveRealTT,aveSimTT,aveErrorInPath,totAveError);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveTTErrorPathBased",msg);

					//reset
					tfrom=tto;
					tto+=pathDataInt;
					aveRealTT=0.0;
					aveSimTT=0.0;
					aveErrorInPath=0;
				}//end [3] loop thru all time int

				//Reset
				sqlRealPathID="";
				sqlSimPathID="";
			}//1b found last real rep in this set of OD
			free(strInput);
		}//[1] end loop thru all paths

		totAveError=totAveError/ctrDataInt;
		if(totAveError<=CSimPty::CAL_MAXERR){
			msg.Format("CALIBRATION, ctrDataInt=%d,  totAveError=%g, <CAL_MAXERR=%g, Results Ok",ctrDataInt,totAveError,CSimPty::CAL_MAXERR);
		}
		else{
			msg.Format("CALIBRATION, ctrDataInt=%d,  totAveError=%g, >CAL_MAXERR=%g, Results Not Ok",ctrDataInt,totAveError,CSimPty::CAL_MAXERR);
		}
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveTTErrorPathBased",msg);

		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
	}
	catch(exception e){
		msg.Format("Error %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","computeAveTTErrorPathBased",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","computeAveTTErrorPathBased",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}

}//computeAveTTErrorPathBased*/

void CLinkDataCalib::writeAveResultToSectsta(CTime startCTime,CTime endCTime, int sectDataInt,
							CList<int,int> *vtr_SimRepID,CList<int,int> *vtr_RealRepID,int simResultID,int realResultID)
{
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToSectsta","Called ...");

	CString msg; //For printing
	CString sqlRealQuery,sqlSimQuery;
	CString sqlRealRID,sqlSimRID;
	_RecordsetPtr m_pRecordset; //to receive data
	CString sqlDelete,sqlInsert,sqlValues;
		
	int initime=startCTime.GetHour()*3600+startCTime.GetMinute()*60+startCTime.GetSecond();
	int endtime=endCTime.GetHour()*3600+endCTime.GetMinute()*60+endCTime.GetSecond();
	int numIntervals=0;
	int tfrom,tto;
	int aveSimTT=CSimPty::NA_LK_TTIME;
	int aveRealTT=CSimPty::NA_LK_TTIME;
	int aveSimVol=CSimPty::NA_LK_VOL;
	int aveRealVol=CSimPty::NA_LK_VOL;
	float aveSimSpd=CSimPty::NA_LK_SPD;
	float aveRealSpd=CSimPty::NA_LK_SPD;
	int totSimTT=CSimPty::NA_LK_TTIME;
	int totRealTT=CSimPty::NA_LK_TTIME;
	int totSimVol=CSimPty::NA_LK_VOL;
	int totRealVol=CSimPty::NA_LK_VOL;
	float totSimSpd=CSimPty::NA_LK_SPD;
	float totRealSpd=CSimPty::NA_LK_SPD;
	int ctrSimTT=0;
	int ctrRealTT=0;
	int ctrSimVol=0;
	int ctrRealVol=0;
	int ctrSimSpd=0;
	int ctrRealSpd=0;
	char *strInput;
	char *token;
	char seps[]="|";
	CString mappedID,station_id_dir;
	long externalID,sectID,detID;
	bool needToCompute=false;

	//For inserting results into SECTSTA
	float def_density=0.0;
	float def_spd2=-1.0;
	float def_hspd1=0.0;
	float def_hspd2=-1.0;
	int def_ttime2=-1;
	int def_dtime1=0;
	int def_dtime2=-1;
	int def_stime1=0;
	int def_stime2=-1;
	float def_nstops=0.0;
	float def_qmean=0.0;
	float def_qmax=0.0;
	float def_travel=0.0;
	float def_traveltime=0.0;
	float def_fuelc=-1.0;

	try{
		if(sectDataInt>0){
			numIntervals=(endtime-initime)/sectDataInt;
		}
		else{
			throw exception("Cannot compute result when sectDataInt=0");
		}
		//[1] Connect to DB. Must have 2,1 for query and the other for insert
		if(m_pLiveConnection==NULL)	
			m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would have thrown exception
		if(m_pLiveConnection2==NULL) 
			m_pLiveConnection2=CDBConnect::getLiveConnect(); //Any problems would have thrown exception
		
		if(m_pLiveConnection!=NULL){
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
		}

		//[2] Get all Real and Sim Rep ID
		POSITION spos=vtr_SimRepID->GetHeadPosition();
		for(int i=0;i<vtr_SimRepID->GetCount();i++){
			int srepID=vtr_SimRepID->GetNext(spos);
			if(i==0) msg.Format("%d",srepID);
			else msg.Format(", %d",srepID);
			sqlSimRID+=msg;
		}
		POSITION rpos=vtr_RealRepID->GetHeadPosition();
		for(int j=0;j<vtr_RealRepID->GetCount();j++){
			int rrepID=vtr_RealRepID->GetNext(rpos);
			if(j==0) msg.Format("%d",rrepID);
			else msg.Format(",%d",rrepID);
			sqlRealRID+=msg;
		}
		//Delete Results from DB but only when user has specified to compute result on GUI
		if(vtr_RealRepID->GetCount()>0){
			sqlDelete.Format("DELETE FROM %s WHERE RID IN(%d)",
					CDBConnect::TB_SECTSTA,realResultID);
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToSectsta",sqlDelete);
			m_pLiveConnection2->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);
		}
		if(vtr_SimRepID->GetCount()>0){
			sqlDelete.Format("DELETE FROM %s WHERE RID IN(%d)",
				CDBConnect::TB_SECTSTA,simResultID);
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToSectsta",sqlDelete);
			m_pLiveConnection2->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);
		}

		sqlInsert.Format("INSERT INTO %s (RID,SECTID,EXTERNALID,TFROM,TTO,CTYPE,FLOW,DENSITY,SPD1,SPD2,HSPD1,HSPD2,TTIME1,TTIME2,DTIME1,DTIME2,STIME1,STIME2,NSTOPS,QMEAN,QMAX,TRAVEL,FUELC,TRAVELTIME) ",CDBConnect::TB_SECTSTA);
		
		//[3] Loop thru Calibration Links
		POSITION pos=map_StationLinkID.GetStartPosition();
		while(pos!=NULL){
			//Key=stationID_Dir, obj=ExternalID|SectionID|DetectorID|Factor
			map_StationLinkID.GetNextAssoc(pos,station_id_dir,mappedID);
			strInput=_strdup(LPCTSTR(mappedID));
			int ctr=0;
			token = strtok(strInput, seps);
			while(token!=NULL){
				if(ctr==0) externalID=atol(token);
				if(ctr==1) sectID=atol(token);
				if(ctr==2) detID=atol(token);
//				if(ctr==3) factor
				token = strtok(NULL, seps); //next token
				++ctr;
			}
		
			tfrom=initime;
			tto=initime+sectDataInt;
			//[4] Loop thru time
			for(int t=0;t<numIntervals;t++){
				//[5] Loop thru Calibration Varables - Spd, Vol, TT
				msg.Format("QUERY: t=%d, SectID=%ld, TFROM=%d, TTO=%d, ExtID=%ld",t, sectID,tfrom,tto,externalID);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToSectsta",msg);

				for(int v=0;v<3;v++){
					if(v==0){//VOL
						sqlRealQuery.Format("SELECT AVG(FLOW) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and SECTID=%ld and FLOW!=%d and RID IN(%s)",
								CDBConnect::TB_SECTSTA,CSimPty::VEH_ALL,tfrom,tto,sectID,CSimPty::NA_LK_VOL,sqlRealRID);
						sqlSimQuery.Format("SELECT AVG(FLOW) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and SECTID=%ld and FLOW!=%d and RID IN(%s)",
								CDBConnect::TB_SECTSTA,CSimPty::VEH_ALL,tfrom,tto,sectID,CSimPty::NA_LK_VOL,sqlSimRID);
					}
					else if(v==1){//SPD1
						sqlRealQuery.Format("SELECT AVG(SPD1) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and SECTID=%ld and SPD1!=%g and RID IN(%s)",
								CDBConnect::TB_SECTSTA,CSimPty::VEH_ALL,tfrom,tto,sectID,CSimPty::NA_LK_SPD,sqlRealRID);
						sqlSimQuery.Format("SELECT AVG(SPD1) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and SECTID=%ld and SPD1!=%g and RID IN(%s)",
								CDBConnect::TB_SECTSTA,CSimPty::VEH_ALL,tfrom,tto,sectID,CSimPty::NA_LK_SPD,sqlSimRID);
					}
					else if(v==2){//TTIME1
						sqlRealQuery.Format("SELECT AVG(TTIME1) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and SECTID=%ld and TTIME1!=%d and RID IN(%s)",
								CDBConnect::TB_SECTSTA,CSimPty::VEH_ALL,tfrom,tto,sectID,CSimPty::NA_LK_TTIME,sqlRealRID);
						sqlSimQuery.Format("SELECT AVG(TTIME1) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and SECTID=%ld and TTIME1!=%d and RID IN(%s)",
								CDBConnect::TB_SECTSTA,CSimPty::VEH_ALL,tfrom,tto,sectID,CSimPty::NA_LK_TTIME,sqlSimRID);
					}

					//[6] Loop thru Real and Sim
					for(int q=0;q<2;q++){
						needToCompute=false;
						if(q==0 && vtr_RealRepID->GetCount()>0){			//Execute REAL Query
							needToCompute=true;
							msg.Format("REAL t=%d, %s",t,sqlRealQuery);
							CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","writeAveResultToSectsta",msg);
							m_pLiveConnection->Execute((LPCTSTR) sqlRealQuery,NULL,adExecuteNoRecords);
							m_pRecordset->Open((LPCTSTR) sqlRealQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
						}
						else if(q==1 && vtr_SimRepID->GetCount()>0){ //Execute SIM Query
							needToCompute=true;
							msg.Format("SIM  t=%d, %s",t,sqlSimQuery);
							CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","writeAveResultToSectsta",msg);
							m_pLiveConnection->Execute((LPCTSTR) sqlSimQuery,NULL,adExecuteNoRecords);
							m_pRecordset->Open((LPCTSTR) sqlSimQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
						}
						
						if(needToCompute==true){
							_bstr_t recordvalue;  //To get values of record	
							while(!m_pRecordset->adoEOF) //[7] Run through rows
							{
								try{
									if(v==0){
										recordvalue = m_pRecordset->Fields->GetItem("AVG(FLOW)")->Value ;
										if(q==0) aveRealVol=atoi((LPCSTR) recordvalue);
										if(q==1) aveSimVol=atoi((LPCSTR) recordvalue);
									}
									else if(v==1){
										recordvalue = m_pRecordset->Fields->GetItem("AVG(SPD1)")->Value ;
										if(q==0) aveRealSpd=atof((LPCSTR) recordvalue);
										if(q==1) aveSimSpd=atof((LPCSTR) recordvalue);
									}
									else if(v==2){
										recordvalue = m_pRecordset->Fields->GetItem("AVG(TTIME1)")->Value ;
										if(q==0) aveRealTT=atoi((LPCSTR) recordvalue);
										if(q==1) aveSimTT=atoi((LPCSTR) recordvalue);
									}
	/*									msg.Format("t=%d, TFROM=%d, TTO=%d, aveRealVol=%d aveSimVol=%d,    aveRealSpd=%g aveSimSpd=%g,    aveRealTT=%d aveSimTT=%d",
											t, tfrom,tto,aveRealVol,aveSimVol,aveRealSpd,aveSimSpd,aveRealTT,aveSimTT);
										CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToSectsta",msg);*/
								}
								catch(exception &e2){
									if(q==0){
										if(v==0) msg.Format("Empty Real Vol: %s",e2.what());
										if(v==1) msg.Format("Empty Real Spd: %s",e2.what());
										if(v==2) msg.Format("Empty Real TT: %s",e2.what());
									}
									if(q==1) {
										if(v==0) msg.Format("Empty Sim Vol: %s",e2.what());
										if(v==1) msg.Format("Empty Sim Spd: %s",e2.what());
										if(v==2) msg.Format("Empty Sim TT: %s",e2.what());
									}
									CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","writeAveResultToSectsta",msg);
								}
								catch(...){
									if(q==0) {
										if(v==0) msg.Format("Empty Real Vol");
										if(v==1) msg.Format("Empty Real Spd");
										if(v==2) msg.Format("Empty Real TT");
									}
									if(q==1){
										if(v==0) msg.Format("Empty Sim Vol");
										if(v==1) msg.Format("Empty Sim Spd");
										if(v==2) msg.Format("Empty Sim TT");
									}
									CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","writeAveResultToSectsta",msg);
								}
								m_pRecordset->MoveNext(); //Move to next row
							}//end[7]  rows
							m_pRecordset->Close();
						}//if need to sim
					}//end[6] running thru both Real & sim
				}//end [5] 3 variables

				//[8] Insert to SECTSTA as Result
				//8a REAL
				if(vtr_RealRepID->GetCount()>0){
					sqlValues.Format("VALUES(%d,%ld,%ld,%d,%d,%d,%d,%g,%g,%g,%g,%g,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%g)",
							realResultID,sectID,externalID, //itransport LinkID
							tfrom,tto,CSimPty::VEH_ALL,
							aveRealVol,def_density,aveRealSpd,def_spd2,def_hspd1,def_hspd2,
							aveRealTT,def_ttime2,def_dtime1,def_dtime2,def_stime1,def_stime2,
							def_nstops,def_qmean,def_qmax,def_travel,def_fuelc,def_traveltime
					);
					msg.Format(" INSERT Real: RID=%d, SectID=%ld, AveLinkVol=%d\tAveTT=%d\tAveLinkSpd=%g",
						realResultID,sectID,aveRealVol,aveRealTT,aveRealSpd);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToSectsta",msg);
					sqlValues=sqlInsert+sqlValues;
					m_pLiveConnection2->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);

					//Reset
					if(aveRealVol>CSimPty::NA_LK_VOL){
						totRealVol+=aveRealVol;
						++ctrRealVol;
					}
					if(aveRealSpd>CSimPty::NA_LK_SPD) {
						totRealSpd+=aveRealSpd;
						++ctrRealSpd;
					}
					if(aveRealTT>CSimPty::NA_LK_TTIME){
						totRealTT+=aveRealTT;
						++ctrRealTT;
					}
					aveRealVol=CSimPty::NA_LK_VOL;
					aveRealSpd=CSimPty::NA_LK_SPD;
					aveRealTT=CSimPty::NA_LK_TTIME;
				}//end 8a Real
				//8b SIM
				if(vtr_SimRepID->GetCount()>0){
					sqlValues.Format("VALUES(%d,%ld,%ld,%d,%d,%d,%d,%g,%g,%g,%g,%g,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%g)",
							simResultID,
							sectID,
							externalID, //itransport LinkID
							tfrom,tto,CSimPty::VEH_ALL,
							aveSimVol,def_density,aveSimSpd,def_spd2,def_hspd1,def_hspd2,
							aveSimTT,def_ttime2,def_dtime1,def_dtime2,def_stime1,def_stime2,
							def_nstops,def_qmean,def_qmax,def_travel,def_fuelc,def_traveltime
					);
					sqlValues=sqlInsert+sqlValues;
					msg.Format(" INSERT Sim:  RID=%d, SectID=%ld, AveLinkVol=%d\tAveTT=%d\tAveLinkSpd=%g",
						simResultID,sectID,aveSimVol,aveSimTT,aveSimSpd);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToSectsta",msg);
					m_pLiveConnection2->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);
					//reset
					if(aveSimVol>CSimPty::NA_LK_VOL){
						totSimVol+=aveSimVol;
						++ctrSimVol;
					}
					if(aveSimSpd>CSimPty::NA_LK_SPD){
						totSimSpd+=aveSimSpd;
						++ctrSimSpd;
					}
					if(aveSimTT>CSimPty::NA_LK_TTIME) {
						totSimTT+=aveSimTT;
						++ctrSimTT;
					}
					aveSimVol=CSimPty::NA_LK_VOL;
					aveSimSpd=CSimPty::NA_LK_SPD;
					aveSimTT=CSimPty::NA_LK_TTIME;
				}//end 8b Sim
				tfrom=tto;
				tto+=sectDataInt;
			}//end [4] loop thru all time int

			//[9] Summary row
			//9a Real
			if(vtr_RealRepID->GetCount()>0){
				if(ctrRealTT>0) totRealTT=static_cast<int>(totRealTT/ctrRealTT);
				if(ctrRealVol>0) totRealVol=static_cast<int>(totRealVol/ctrRealVol);
				if(ctrRealSpd>0.0) totRealSpd=totRealSpd/ctrRealSpd;
				sqlValues.Format("VALUES(%d,%ld,%ld,%d,%d,%d,%d,%g,%g,%g,%g,%g,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%g)",
							realResultID,sectID,externalID, //itransport LinkID
							initime,endtime,CSimPty::VEH_ALL,
							totRealVol,def_density,totRealSpd,def_spd2,def_hspd1,def_hspd2,
							totRealTT,def_ttime2,def_dtime1,def_dtime2,def_stime1,def_stime2,
							def_nstops,def_qmean,def_qmax,def_travel,def_fuelc,def_traveltime
				);
				msg.Format("SUM Real Result: RID=%d, TFROM=%d, TTO=%d, SectID=%ld, LinkID=%ld, AveLinkVol=%d\tAveTT=%d\tAveLinkSpd=%g",
						realResultID,initime,endtime,sectID,externalID,totRealVol,totRealTT,totRealSpd);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToSectsta",msg);
				sqlValues=sqlInsert+sqlValues;
				m_pLiveConnection2->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);
			}
			//9b Sim
			if(vtr_SimRepID->GetCount()>0){
				if(ctrSimTT>0) totSimTT=static_cast<int>(totSimTT/ctrSimTT);
				if(ctrSimVol>0) totSimVol=static_cast<int>(totSimVol/ctrSimVol);
				if(ctrSimSpd>0.0) totSimSpd=totSimSpd/ctrSimSpd;

				sqlValues.Format("VALUES(%d,%ld,%ld,%d,%d,%d,%d,%g,%g,%g,%g,%g,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%g)",
							simResultID,sectID,externalID, //itransport LinkID
							initime,endtime,CSimPty::VEH_ALL,
							totSimVol,def_density,totSimSpd,def_spd2,def_hspd1,def_hspd2,
							totSimTT,def_ttime2,def_dtime1,def_dtime2,def_stime1,def_stime2,
							def_nstops,def_qmean,def_qmax,def_travel,def_fuelc,def_traveltime
				);
				sqlValues=sqlInsert+sqlValues;
				msg.Format("SUM Sim  Result: RID=%d, TFROM=%d, TTO=%d, SectID=%ld, LinkID=%ld, AveLinkVol=%d\tAveTT=%d\tAveLinkSpd=%g",
					simResultID,initime,endtime,sectID,externalID,totSimVol,totSimTT,totSimSpd);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToSectsta",msg);
				m_pLiveConnection2->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);
			}

			//Reset
			totRealVol=CSimPty::NA_LK_VOL;
			totSimVol=CSimPty::NA_LK_VOL;
			totRealSpd=CSimPty::NA_LK_SPD;
			totSimSpd=CSimPty::NA_LK_SPD;
			totRealTT=CSimPty::NA_LK_TTIME;
			totSimTT=CSimPty::NA_LK_TTIME;
			ctrRealVol=0;
			ctrSimVol=0;
			ctrRealSpd=0;
			ctrSimSpd=0;
			ctrRealTT=0;
			ctrSimTT=0;
			free(strInput);
		}//end [3] loop thru calib links
	}
	catch(exception e){
		msg.Format("Error %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeAveResultToSectsta",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeAveResultToSectsta",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}

}//writeAveResultToSectsta

void CLinkDataCalib::writeAveResultToDetecmea(CTime startCTime,CTime endCTime, int detDataInt,
							CList<int,int> *vtr_SimRepID,CList<int,int> *vtr_RealRepID,int simResultID,int realResultID)
{
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToDetecmea","Called ...");

	CString msg; //For printing
	CString sqlRealQuery,sqlSimQuery;
	CString sqlRealRID="";
	CString sqlSimRID="";
	_RecordsetPtr m_pRecordset; //to receive data
	CString sqlDelete,sqlInsert,sqlValues;
		
	int initime=startCTime.GetHour()*3600+startCTime.GetMinute()*60+startCTime.GetSecond();
	int endtime=endCTime.GetHour()*3600+endCTime.GetMinute()*60+endCTime.GetSecond();
	int numIntervals=0;
	int tfrom,tto;
	int aveSimVol=CSimPty::NA_LK_VOL;
	int aveRealVol=CSimPty::NA_LK_VOL;
	float aveSimSpd=CSimPty::NA_LK_SPD;
	float aveRealSpd=CSimPty::NA_LK_SPD;
	char *strInput;
	char *token;
	char seps[]="|";
	CString mappedID,station_id_dir;
	long externalID,sectID,detID;

	//For inserting results into SECTSTA
	float def_density=CSimPty::NA_LK_DENSITY;
	float def_headway=CSimPty::NA_LK_HEADWAY;
	float def_occ=CSimPty::NA_LK_OCC;
	bool needToCompute=false;

	try{
		if(detDataInt>0){
			numIntervals=(endtime-initime)/detDataInt;
		}
		else{
			throw exception("Cannot compute result when detDataInt=0");
		}

		//[1] Connect to DB. Must have 2,1 for query and the other for insert
		if(m_pLiveConnection==NULL)	
			m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would have thrown exception
		if(m_pLiveConnection2==NULL) 
			m_pLiveConnection2=CDBConnect::getLiveConnect(); //Any problems would have thrown exception
		
		if(m_pLiveConnection!=NULL){
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
		}
		//Delete Results from DB but only when user has specified to compute result on GUI
		if(vtr_SimRepID->GetCount()>0){
			sqlDelete.Format("DELETE FROM %s WHERE RID IN(%d)",
					CDBConnect::TB_DETECMEA,simResultID);
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToDetecmea",sqlDelete);
			m_pLiveConnection2->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);
		}
		if(vtr_RealRepID->GetCount()>0){
			sqlDelete.Format("DELETE FROM %s WHERE RID IN(%d)",
					CDBConnect::TB_DETECMEA,realResultID);
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToDetecmea",sqlDelete);
			m_pLiveConnection2->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);
		}

		//IMPORTANT - we may not want to compute result for Sim bcos already handled by Python. In this case, the vtr will be empty
		//[2] Get all Real and Sim Rep ID into a SQl String
		POSITION spos=vtr_SimRepID->GetHeadPosition();
		for(int i=0;i<vtr_SimRepID->GetCount();i++){
			int srepID=vtr_SimRepID->GetNext(spos);
			if(i==0) msg.Format("%d",srepID);
			else msg.Format(", %d",srepID);
			sqlSimRID+=msg;
		}
		POSITION rpos=vtr_RealRepID->GetHeadPosition();
		for(int j=0;j<vtr_RealRepID->GetCount();j++){
			int rrepID=vtr_RealRepID->GetNext(rpos);
			if(j==0) msg.Format("%d",rrepID);
			else msg.Format(",%d",rrepID);
			sqlRealRID+=msg;
		}

		sqlInsert.Format("INSERT INTO %s (RID,IDDET,NAMEDET,EXTERNALID,TFROM,TTO,CTYPE,COUNTVEH,SPEED,OCCUPANCY,DENSITY,HEADWAY) ",CDBConnect::TB_DETECMEA);

		//[3] Loop thru Calibration Links
		POSITION pos=map_StationLinkID.GetStartPosition();
		while(pos!=NULL){
			//Key=stationID_Dir, obj=ExternalID|SectionID|DetectorID|Factor
			map_StationLinkID.GetNextAssoc(pos,station_id_dir,mappedID);
			strInput=_strdup(LPCTSTR(mappedID));
			int ctr=0;
			token = strtok(strInput, seps);
			while(token!=NULL){
				if(ctr==0) externalID=atol(token);  //itransport Link ID
				if(ctr==1) sectID=atol(token);
				if(ctr==2) detID=atol(token);
				//if(ctr==3)  //factor
				token = strtok(NULL, seps); //next token
				++ctr;
			}

			tfrom=initime;
			tto=initime+detDataInt;
			//[4] Loop thru time
			for(int t=0;t<numIntervals;t++){
				//[5] Loop thru Calibration Varables - Spd, Vol
				msg.Format("QUERY: t=%d, TFROM=%d, TTO=%d, sqlRealRID=%s, sqlSimRID=%s, DetD=%ld, station_id_dir=%s",
					t,tfrom,tto,sqlRealRID,sqlSimRID,detID,station_id_dir);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToDetecmea",msg);

				for(int v=0;v<2;v++){ //Loop thru variables
					if(v==0){//VOL
						//IMPORTANT - use External ID or NameDet better because network may change, DetID will change too
//						sqlRealQuery.Format("SELECT AVG(COUNTVEH) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and IDDET=%ld and COUNTVEH!=%d and RID IN(%s)",
						sqlRealQuery.Format("SELECT AVG(COUNTVEH) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and (NAMEDET='%s' OR EXTERNALID='%s') and COUNTVEH!=%d and RID IN(%s)",
								CDBConnect::TB_DETECMEA,CSimPty::VEH_ALL,tfrom,tto,station_id_dir,station_id_dir,CSimPty::NA_LK_VOL,sqlRealRID);
						sqlSimQuery.Format("SELECT AVG(COUNTVEH) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and (NAMEDET='%s' OR EXTERNALID='%s') and COUNTVEH!=%d and RID IN(%s)",
								CDBConnect::TB_DETECMEA,CSimPty::VEH_ALL,tfrom,tto,station_id_dir,station_id_dir,CSimPty::NA_LK_VOL,sqlSimRID);
					}
					else if(v==1){//SPEED
						sqlRealQuery.Format("SELECT AVG(SPEED) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and (NAMEDET='%s' OR EXTERNALID='%s') and SPEED!=%g and RID IN(%s)",
								CDBConnect::TB_DETECMEA,CSimPty::VEH_ALL,tfrom,tto,station_id_dir,station_id_dir,CSimPty::NA_LK_SPD,sqlRealRID);
						sqlSimQuery.Format("SELECT AVG(SPEED) FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and (NAMEDET='%s' OR EXTERNALID='%s') and SPEED!=%g and RID IN(%s)",
								CDBConnect::TB_DETECMEA,CSimPty::VEH_ALL,tfrom,tto,station_id_dir,station_id_dir,CSimPty::NA_LK_SPD,sqlSimRID);
					}

					//OUTSTANDING - Compute Deviation but store where??

					//[6] Loop thru Real and Sim
					for(int q=0;q<2;q++){
						needToCompute=false; //reset
						if(q==0 && vtr_RealRepID->GetCount()>0){			//Execute REAL Query
							needToCompute=true;
							msg.Format("REAL t=%d, %s",t,sqlRealQuery);
							CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","writeAveResultToDetecmea",msg);
							m_pLiveConnection->Execute((LPCTSTR) sqlRealQuery,NULL,adExecuteNoRecords);
							m_pRecordset->Open((LPCTSTR) sqlRealQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
						}
						else if(q==1 && vtr_SimRepID->GetCount()>0){ //Execute SIM Query
							needToCompute=true;
							msg.Format("SIM  t=%d, %s",t,sqlSimQuery);
							CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","writeAveResultToDetecmea",msg);
							m_pLiveConnection->Execute((LPCTSTR) sqlSimQuery,NULL,adExecuteNoRecords);
							m_pRecordset->Open((LPCTSTR) sqlSimQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
						}
						if(needToCompute==true){
							_bstr_t recordvalue;  //To get values of record							
							while(!m_pRecordset->adoEOF) //[7] Run through rows
							{
								try{
									if(v==0){
										recordvalue = m_pRecordset->Fields->GetItem("AVG(COUNTVEH)")->Value ;
										if(q==0) aveRealVol=atoi((LPCSTR) recordvalue);
										if(q==1) aveSimVol=atoi((LPCSTR) recordvalue);
									}
									else if(v==1){
										recordvalue = m_pRecordset->Fields->GetItem("AVG(SPEED)")->Value ;
										if(q==0) aveRealSpd=atof((LPCSTR) recordvalue);
										if(q==1) aveSimSpd=atof((LPCSTR) recordvalue);
									}
									msg.Format(" t=%d, v=%d, q=%d, TFROM=%d, TTO=%d, aveRealVol=%d aveSimVol=%d,    aveRealSpd=%g aveSimSpd=%g",
											t,v,q, tfrom,tto,aveRealVol,aveSimVol,aveRealSpd,aveSimSpd);
									if(v==1 && q==1)
										CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","writeAveResultToDetecmea",msg);
								}
								catch(exception &e2){
									if(q==0){
										if(v==0) msg.Format("Empty Real Vol: t=%d, v=%d, q=%d,%s",t,v,q, e2.what());
										if(v==1) msg.Format("Empty Real Spd: t=%d, v=%d, q=%d,%s",t,v,q, e2.what());
									}
									if(q==1) {
										if(v==0) msg.Format("Empty Sim Vol: t=%d, v=%d, q=%d,%s",t,v,q, e2.what());
										if(v==1) msg.Format("Empty Sim Spd: t=%d, v=%d, q=%d,%s",t,v,q, e2.what());
									}
									CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","writeAveResultToDetecmea",msg);
								}
								catch(...){
									if(q==0) {
										if(v==0) msg.Format("Empty Real Vol: t=%d, v=%d, q=%d",t,v,q);
										if(v==1) msg.Format("Empty Real Spd: t=%d, v=%d, q=%d",t,v,q);
									}
									if(q==1){
										if(v==0) msg.Format("Empty Sim Vol: t=%d, v=%d, q=%d",t,v,q);
										if(v==1) msg.Format("Empty Sim Spd: t=%d, v=%d, q=%d",t,v,q);
									}
									CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","writeAveResultToDetecmea",msg);
								}
								m_pRecordset->MoveNext(); //Move to next row
							}//end[7]  rows
							m_pRecordset->Close();
						}//if need to compute
					}//end[6] running thru both Real & sim

				}//end [5] 3 variables

				//[8] Insert to SECTSTA as Result
				//8a REAL
				if(vtr_RealRepID->GetCount()>0){
					sqlValues.Format("VALUES(%d,%ld,'%s','%s',%d,%d,%d,%d,%g,%g,%g,%g)",
							realResultID,detID,
							station_id_dir, //TMStationID_Dir
							station_id_dir, //TMStationID_Dir
							tfrom,tto,CSimPty::VEH_ALL,
							aveRealVol,
							aveRealSpd,
							def_occ,def_density,def_headway
						);
					msg.Format(" INSERT Real: RID=%d, DetID=%ld, ExtID=%s, AveLinkVol=%d\tAveLinkSpd=%g",
						realResultID,detID,station_id_dir,aveRealVol,aveRealSpd);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToDetecmea",msg);
					sqlValues=sqlInsert+sqlValues;
					m_pLiveConnection2->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);
				}
				//8b SIM.  Actually no need to compute cos already done at Python
				if(vtr_SimRepID->GetCount()>0){
					sqlValues.Format("VALUES(%d,%ld,'%s','%s',%d,%d,%d,%d,%g,%g,%g,%g)",
							simResultID,detID,
							station_id_dir, //TMStationID_Dir
							station_id_dir, //TMStationID_Dir
							tfrom,tto,CSimPty::VEH_ALL,
							aveSimVol,
							aveSimSpd,
							def_occ,def_density,def_headway
						);
					sqlValues=sqlInsert+sqlValues;
					msg.Format(" INSERT Sim: RID=%d, DetID=%ld, ExtID=%s, AveLinkVol=%d\tAveLinkSpd=%g",
						simResultID,detID,station_id_dir,aveSimVol,aveSimSpd);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeAveResultToDetecmea",msg);
					m_pLiveConnection2->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);
				}

				aveRealVol=CSimPty::NA_LK_VOL;
				aveSimVol=CSimPty::NA_LK_VOL;
				aveRealSpd=CSimPty::NA_LK_SPD;
				aveSimSpd=CSimPty::NA_LK_SPD;
				tfrom=tto;
				tto+=detDataInt;
			}//end [4] loop thru all time int
			free(strInput);
		}//end [3] loop thru calib links
	}
	catch(exception e){
		msg.Format("Error %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeAveResultToDetecmea",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeAveResultToDetecmea",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}

}//writeAveResultToDetecmea


void CLinkDataCalib::computePairedTTestLinkBased(CTime startCTime,CTime endCTime, int sectDataInt,int simResultID,int realResultID)
{
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computePairedTTestLinkBased","Called ...");

	CString msg; //For printing
	CString sqlRealQuery,sqlSimQuery;
	_RecordsetPtr m_pRecordset; //to receive data
		
	int initime=startCTime.GetHour()*3600+startCTime.GetMinute()*60+startCTime.GetSecond();
	int endtime=endCTime.GetHour()*3600+endCTime.GetMinute()*60+endCTime.GetSecond();
	int numIntervals=(endtime-initime)/sectDataInt;
	int tfrom,tto;
	int aveSimVol=CSimPty::NA_LK_VOL;
	int aveRealVol=CSimPty::NA_LK_VOL;
	//For AveAbsErr
	float ratioDiff=0.0;
	float aveAbsErr=0.0;
	//For TTest
	float absDiff=0.0;
	float sumDiff=0;
	float sumSqDiff=0;
	float meanDiff=0.0;
	int ctrSampleSize=0;
	float stdDev=0.0;
	float tStatistics=0.0;
	float critT=0.0;

	char *strInput;
	char *token;
	char seps[]="|";
	CString mappedID,station_id_dir;
	long externalID,sectID;

	try{
		//[1] Connect to DB. Must have 2,1 for query and the other for insert
		if(m_pLiveConnection==NULL) 
			m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would have thrown exception

		if(m_pLiveConnection!=NULL){
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
		}
		msg.Format("SectID,ExtID,TFrom,Tto,RealVol,SimVol,Diff,RatioErr");
		writeCalibResultsToFile(msg);

		//[2] Loop thru Calibration Links
		POSITION pos=map_StationLinkID.GetStartPosition();
		while(pos!=NULL){
			//Key=stationID_Dir, obj=ExternalID|SectionID|DetectorID|factor
			map_StationLinkID.GetNextAssoc(pos,station_id_dir,mappedID);
			strInput=_strdup(LPCTSTR(mappedID));
			int ctr=0;
			token = strtok(strInput, seps);
			while(token!=NULL){
				if(ctr==0) externalID=atol(token);
				if(ctr==1) sectID=atol(token);
//				if(ctr==2) detID=atol(token); //not reqrd
//				if(ctr==3) factor //not reqrd
				token = strtok(NULL, seps); //next token
				++ctr;
			}
		
			tfrom=initime;
			tto=initime+sectDataInt;
			//[3] Loop thru time
			for(int t=0;t<numIntervals;t++){
				sqlRealQuery.Format("SELECT FLOW FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and SECTID=%ld and RID=%d",
						CDBConnect::TB_SECTSTA,CSimPty::VEH_ALL,tfrom,tto,sectID,realResultID);
				sqlSimQuery.Format("SELECT FLOW FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and SECTID=%ld and RID=%d",
						CDBConnect::TB_SECTSTA,CSimPty::VEH_ALL,tfrom,tto,sectID,simResultID);

				//[4] Loop thru Real and Sim
				for(int q=0;q<2;q++){
					if(q==0){			//Execute REAL Query
						msg.Format("REAL t=%d, %s",t,sqlRealQuery);
						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computePairedTTestLinkBased",msg);
						m_pLiveConnection->Execute((LPCTSTR) sqlRealQuery,NULL,adExecuteNoRecords);
						m_pRecordset->Open((LPCTSTR) sqlRealQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
					}
					else if(q==1){ //Execute SIM Query
						msg.Format("SIM  t=%d, %s",t,sqlSimQuery);
						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computePairedTTestLinkBased",msg);
						m_pLiveConnection->Execute((LPCTSTR) sqlSimQuery,NULL,adExecuteNoRecords);
						m_pRecordset->Open((LPCTSTR) sqlSimQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
					}		
					_bstr_t recordvalue;  //To get values of record		

					while(!m_pRecordset->adoEOF) //[5] Run through rows
					{
						try{
							recordvalue = m_pRecordset->Fields->GetItem("FLOW")->Value ;
							if(q==0) aveRealVol=atoi((LPCSTR) recordvalue);
							if(q==1) aveSimVol=atoi((LPCSTR) recordvalue);
						}
						catch(exception &e2){
							if(q==0) msg.Format("EmptyData: %s %s",sqlRealQuery,e2.what());
							if(q==1) msg.Format("EmptyData: %s %s",sqlSimQuery,e2.what());
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","computePairedTTestLinkBased",msg);
						}
						catch(...){
							if(q==0) msg.Format("EmptyValues: %s",sqlRealQuery);
							if(q==1) msg.Format("EmptyValues: %s",sqlSimQuery);
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","computePairedTTestLinkBased",msg);
						}
						m_pRecordset->MoveNext(); //Move to next row
					}//end[5]  rows
					m_pRecordset->Close();
				}//end[4] running thru both Real & sim

				//[6] Compute Err. Only for valid data
				if(aveRealVol!=CSimPty::NA_LK_VOL && aveSimVol!=CSimPty::NA_LK_VOL){

					//Method 2: Paired T-Test
					absDiff=static_cast<float>(aveRealVol-aveSimVol);  //IMPORTANT - don't absolute for T-Test
					sumDiff+=absDiff;
					sumSqDiff+=(absDiff*absDiff);
					++ctrSampleSize;
					msg.Format("t=%d, TFROM=%d, TTO=%d, sectID=%ld, realVol=,%d, simVol=,%d, Diff=%g, SumDiff=%g, SumSqDiff=%g, Ctr=%d"
									,t, tfrom,tto,sectID,aveRealVol,aveSimVol,absDiff,sumDiff,sumSqDiff,ctrSampleSize);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computePairedTTestLinkBased",msg);

					//Method 1:  Ave Abs Error
					ratioDiff=fabs(absDiff)/static_cast<float>(aveRealVol);
					aveAbsErr+=ratioDiff;
					msg.Format("%ld,%ld,%d,%d,%d,%d,%g,%g",
						sectID,externalID, tfrom,tto,aveRealVol,aveSimVol,absDiff,ratioDiff);
					writeCalibResultsToFile(msg);
				}
				else{
					msg.Format("t=%d, TFROM=%d, TTO=%d, sectID=%ld, aveRealVol=%d, aveSimVol=%d. Not using to compute error."
									,t, tfrom,tto,sectID,aveRealVol,aveSimVol);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computePairedTTestLinkBased",msg);
				}
				//Reset
				aveRealVol=CSimPty::NA_LK_VOL;
				aveSimVol=CSimPty::NA_LK_VOL;
				tfrom=tto;
				tto+=sectDataInt;
				absDiff=0.0;
				ratioDiff=0.0;
			}//end [3] time int
			free(strInput);
		}//end [2] Calib links

		//[7] Compute Statistics
		if(ctrSampleSize>=CSimPty::CAL_MINSIZE){
			//Method 1: Compare Ave Abs error < than 20%
			if(aveAbsErr > CSimPty::CAL_MAXERR){
				msg.Format("Method1,n=%d,aveAbsErr=%g,>CAL_MAXERR=%g,Calibration not OK",
					ctrSampleSize,aveAbsErr,CSimPty::CAL_MAXERR);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computePairedTTestLinkBased",msg);
				writeCalibResultsToFile(msg);
			}
			else{
				msg.Format("Method1,n=%d,aveAbsErr=%g,<=CAL_MAXERR=%g,Calibration OK",
					ctrSampleSize,aveAbsErr,CSimPty::CAL_MAXERR);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computePairedTTestLinkBased",msg);
				writeCalibResultsToFile(msg);
			}

			//Method 2: Paired T Test
			meanDiff=sumDiff/static_cast<float>(ctrSampleSize);
			stdDev=ctrSampleSize*sumSqDiff-sumDiff*sumDiff;
			stdDev=stdDev/(ctrSampleSize*(ctrSampleSize-1));
			stdDev=sqrt(stdDev);

			tStatistics=meanDiff*sqrt(ctrSampleSize)/stdDev;
			//OUTSTANDING - need to confirm this part
			if(ctrSampleSize<=36){
				critT=CSimPty::CRITT_40;
			}
			else if(ctrSampleSize>40 && ctrSampleSize<=120){
				critT=CSimPty::CRITT_120;
			}
			else if(ctrSampleSize>120){
				critT=CSimPty::CRITT_INFINITE;
			}

			if(tStatistics>critT || tStatistics<-critT){
				msg.Format("Method2,n=%d,MeanDiff=%g,StdDev=%g,tStat=%g,>critT=%g,Null hypothesis rejected, calibration not OK",
					ctrSampleSize,meanDiff,stdDev,tStatistics,critT);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computePairedTTestLinkBased",msg);
				writeCalibResultsToFile(msg);
			}
			else{
				msg.Format("Method2,n=%d,MeanDiff=%g,StdDev=%g,tStat=%g,<critT=%g,Null hypothesis accepted, calibration OK",
					ctrSampleSize,meanDiff,stdDev,tStatistics,critT);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computePairedTTestLinkBased",msg);
				writeCalibResultsToFile(msg);
			}
		}//sample size <30
		else{
			msg.Format("Sample size=%d too small for calibration. Please reselect links.",ctrSampleSize);
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computePairedTTestLinkBased",msg);
			writeCalibResultsToFile(msg);
		}
	}
	catch(exception e){
		msg.Format("Error %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","computePairedTTestLinkBased",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","computePairedTTestLinkBased",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}

}//computePairedTTestLinkBased

//Based on Detecmea data since AIMSUN still got problems storing into SECTSTA
void CLinkDataCalib::computeAveRelErrDetBased(int reqID,CTime startCTime,CTime endCTime, int detDataInt,int simResultID,int realResultID)
{
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased","Called ...");

	CString msg,msg2; //For printing
	CString sqlRealQuery,sqlSimQuery;
	_RecordsetPtr m_pRecordset; //to receive data
		
	int initime=startCTime.GetHour()*3600+startCTime.GetMinute()*60+startCTime.GetSecond();
	int endtime=endCTime.GetHour()*3600+endCTime.GetMinute()*60+endCTime.GetSecond();
	int numIntervals=0;
	int tfrom,tto;
	int aveSimCount=CSimPty::NA_LK_VOL;
	int aveRealCount=CSimPty::NA_LK_VOL;
	float absCountDiff=0.0;
	float ratioCountDiff=0.0;
	float aveSimSpd=CSimPty::NA_LK_SPD;
	float aveRealSpd=CSimPty::NA_LK_SPD;
	float absSpdDiff=0.0;
	float ratioSpdDiff=0.0;
	float aveRealTT=CSimPty::NA_LK_TTIME;
	float aveSimTT=CSimPty::NA_LK_TTIME;
	float absTTDiff=0.0;
	float ratioTTDiff=0.0;
	float aveAbsCountErr=0.0;
	float aveAbsSpdErr=0.0;
	float aveAbsTTErr=0.0;
	int ctrCountData=0;
	int ctrSpdData=0;
	int ctrTTData=0;
	char *strInput;
	char *token;
	char seps[]="|";
	CString mappedID,station_id_dir;
	long externalID,sectID,detID;
	float linkLength=0.0;
	bool isCalibByVol=false;
	bool isCalibBySpd=false;
	bool isCalibByTT=false;
	try{
		if(detDataInt>0){
			numIntervals=(endtime-initime)/detDataInt;
		}
		else{
			throw exception("Cannot compute as detDataInt=0");
		}
		//Temporary properties
		if(CSimPty::getProperty("isCalibByVol")=="true") isCalibByVol=true;
		if(CSimPty::getProperty("isCalibBySpd")=="true") isCalibBySpd=true;
		if(CSimPty::getProperty("isCalibByTT")=="true") isCalibByTT=true;

		//[1] Connect to DB. Must have 2,1 for query and the other for insert
		if(m_pLiveConnection==NULL) 
			m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would have thrown exception

		if(m_pLiveConnection!=NULL){
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
		}
		msg.Format("\nExptID,%d",reqID);
		writeCalibResultsToFile(msg);
		msg.Format("DetID,StationID,ExtID,TFrom,Tto");
		if(isCalibByVol==true) msg+=",RealCount,SimCount,Diff,RatioErr";
		if(isCalibBySpd==true) msg+=",RealSpd,SimSpd,Diff,RatioErr";
		if(isCalibByTT==true) msg+=",RealTT,SimTT,Diff,RatioErr";
		writeCalibResultsToFile(msg);

		//[2] Loop thru Calibration Links
		POSITION pos=map_StationLinkID.GetStartPosition();
		while(pos!=NULL){
			//Key=stationID_Dir, obj=ExternalID|SectionID|DetectorID|factor
			map_StationLinkID.GetNextAssoc(pos,station_id_dir,mappedID);
			strInput=_strdup(LPCTSTR(mappedID));
			token = strtok(strInput, seps);
			int ctr=0;
			while(token!=NULL){
				if(ctr==0) externalID=atol(token);  //itpt link id
				if(ctr==1) sectID=atol(token);
				if(ctr==2) detID=atol(token); 
				//if(ctr==3)  factor

				token = strtok(NULL, seps); //next token
				++ctr;
			}
		
			tfrom=initime;
			tto=initime+detDataInt;
			//[3] Loop thru time
			for(int t=0;t<numIntervals;t++){
				//IMPORTANT - this method strictly uses DETECMEA and not SECTSTA
				sqlRealQuery.Format("SELECT COUNTVEH,SPEED FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and IDDET=%ld and RID=%d",
						CDBConnect::TB_DETECMEA,CSimPty::VEH_ALL,tfrom,tto,detID,realResultID);
				sqlSimQuery.Format("SELECT COUNTVEH,SPEED FROM %s WHERE CTYPE=%d and TFROM=%d and TTO=%d and IDDET=%ld and RID=%d",
						CDBConnect::TB_DETECMEA,CSimPty::VEH_ALL,tfrom,tto,detID,simResultID);

				//OUTSTANDING  - load in deviation from ???
				//Also need to code in deviation limits

				//[4] Loop thru Real and Sim
				for(int q=0;q<2;q++){
					if(q==0){			//Execute REAL Query
						msg.Format("REAL t=%d, %s",t,sqlRealQuery);
						CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","computeAveRelErrDetBased",msg);
						m_pLiveConnection->Execute((LPCTSTR) sqlRealQuery,NULL,adExecuteNoRecords);
						m_pRecordset->Open((LPCTSTR) sqlRealQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
					}
					else if(q==1){ //Execute SIM Query
						msg.Format("SIM  t=%d, %s",t,sqlSimQuery);
						CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","computeAveRelErrDetBased",msg);
						m_pLiveConnection->Execute((LPCTSTR) sqlSimQuery,NULL,adExecuteNoRecords);
						m_pRecordset->Open((LPCTSTR) sqlSimQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
					}		
					_bstr_t recordvalue;  //To get values of record		

					while(!m_pRecordset->adoEOF) //[5] Run through rows
					{
						try{
							recordvalue = m_pRecordset->Fields->GetItem("COUNTVEH")->Value ;
							if(q==0) aveRealCount=atoi((LPCSTR) recordvalue);
							if(q==1) aveSimCount=atoi((LPCSTR) recordvalue);

							recordvalue = m_pRecordset->Fields->GetItem("SPEED")->Value ;
							if(q==0) aveRealSpd=atof((LPCSTR) recordvalue);
							if(q==1) aveSimSpd=atof((LPCSTR) recordvalue);
						}
						catch(exception &e2){
							if(q==0) msg.Format("EmptyRealData: %s %s",sqlRealQuery,e2.what());
							if(q==1) msg.Format("EmptySimData: %s %s",sqlSimQuery,e2.what());
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","computeAveRelErrDetBased",msg);
						}
						catch(...){
							if(q==0) msg.Format("EmptyRealData: %s",sqlRealQuery);
							if(q==1) msg.Format("EmptySimData: %s",sqlSimQuery);
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","computeAveRelErrDetBased",msg);
						}
						m_pRecordset->MoveNext(); //Move to next row
					}//end[5]  rows
					m_pRecordset->Close();
				}//end[4] running thru both Real & sim

				//[6] Compute Err. Only for valid data
				if(aveRealCount!=CSimPty::NA_LK_VOL && aveSimCount!=CSimPty::NA_LK_VOL){
					absCountDiff=static_cast<float>(aveRealCount-aveSimCount);
					ratioCountDiff=fabs(absCountDiff)/static_cast<float>(aveRealCount);
					aveAbsCountErr+=ratioCountDiff;
					++ctrCountData;
				}
				else{//No Valid Count Data
					msg.Format(" NoValidCount: t=%d, TFROM=%d, TTO=%d, DetID=%s,SectID=%ld, aveRealCount=%d, aveSimCount=%d. Not using to compute error."
									,t, tfrom,tto,station_id_dir,sectID,aveRealCount,aveSimCount);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
				}

				if(aveRealSpd!=CSimPty::NA_LK_SPD && aveSimSpd!=CSimPty::NA_LK_SPD){
					absSpdDiff=static_cast<float>(aveRealSpd-aveSimSpd);
					ratioSpdDiff=fabs(absSpdDiff)/static_cast<float>(aveRealSpd);
					aveAbsSpdErr+=ratioSpdDiff;
					++ctrSpdData;
					//Got Valid spd, then can do TT computation
					linkLength=getLinkLengthFromDB(externalID);
					if(linkLength!=CSimPty::NA_LK_LENGTH){
						aveRealTT=3600.0*linkLength/(aveRealSpd*1000.0); //Convert to seconds
						aveSimTT=3600.0*linkLength/(aveSimSpd*1000.0); //Convert to seconds
						absTTDiff=static_cast<float>(aveRealTT-aveSimTT);
						ratioTTDiff=fabs(absTTDiff)/static_cast<float>(aveRealTT);
						aveAbsTTErr+=ratioTTDiff;
						++ctrTTData;
					}
				}
				else{//No Valid Spd Data
					msg.Format("NoValidSpd: t=%d, TFROM=%d, TTO=%d, DetID=%s,SectID=%ld, aveRealSpd=%g, aveSimSpd=%g. Not using to compute error."
									,t, tfrom,tto,station_id_dir,sectID,aveRealSpd,aveSimSpd);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
				}
				//Write to Log file
				msg.Format("%ld,%s,%ld,%d,%d",detID,station_id_dir, externalID, tfrom,tto);
				if(isCalibByVol==true)	{
					msg2.Format(",%d,%d,%g,%g",	aveRealCount,aveSimCount,absCountDiff,ratioCountDiff);
					msg+=msg2;
				}
				if(isCalibBySpd==true) {
					msg2.Format(",%g,%g,%g,%g",	aveRealSpd,aveSimSpd,absSpdDiff,ratioSpdDiff);
					msg+=msg2;
				}
				if(isCalibByTT==true) {
					msg2.Format(",%g,%g,%g,%g",	aveRealTT,aveSimTT,absTTDiff,ratioTTDiff);
					msg+=msg2;
				}
				writeCalibResultsToFile(msg);

				//Reset
				aveRealCount=CSimPty::NA_LK_VOL;
				aveSimCount=CSimPty::NA_LK_VOL;
				aveRealSpd=CSimPty::NA_LK_SPD;
				aveSimSpd=CSimPty::NA_LK_SPD;
				aveRealTT=CSimPty::NA_LK_TTIME;
				aveSimTT=CSimPty::NA_LK_TTIME;
				tfrom=tto;
				tto+=detDataInt;
				absCountDiff=0.0;
				ratioCountDiff=0.0;
				absSpdDiff=0.0;
				ratioSpdDiff=0.0;
				absTTDiff=0.0;
				ratioTTDiff=0.0;
			}//end [3] time int
			free(strInput);
		}//end [2] Calib links

		//[7] Compute Statistics
		if(isCalibByVol==true){
			if(ctrCountData>=CSimPty::CAL_MINSIZE){
				aveAbsCountErr=aveAbsCountErr/ctrCountData;
				if(aveAbsCountErr > CSimPty::CAL_MAXERR){
					msg.Format("By Count,n=%d,aveAbsCountErr=%g,>CAL_MAXERR=%g,Calibration not OK",	ctrCountData,aveAbsCountErr,CSimPty::CAL_MAXERR);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
					writeCalibResultsToFile(msg);
				}
				else{
					msg.Format("By Count,n=%d,aveAbsCountErr=%g,<=CAL_MAXERR=%g, Calibration OK",ctrCountData,aveAbsCountErr,CSimPty::CAL_MAXERR);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
					writeCalibResultsToFile(msg);
				}
			}//sample size <30
			else{
				msg.Format("By Count,n=%d,Sample size too small for calibration. Please reselect links.",ctrCountData);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
				writeCalibResultsToFile(msg);
			}
		}
		//By Spd
		if(isCalibBySpd==true){
			if(ctrSpdData>=CSimPty::CAL_MINSIZE){
				aveAbsSpdErr=aveAbsSpdErr/ctrSpdData;
				if(aveAbsSpdErr > CSimPty::CAL_MAXERR){
					msg.Format("By Spd,n=%d,aveAbsSpdErr=%g,>CAL_MAXERR=%g, Calibration not OK",ctrSpdData,aveAbsSpdErr,CSimPty::CAL_MAXERR);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
					writeCalibResultsToFile(msg);
				}
				else{
					msg.Format("By Spd,n=%d,aveAbsSpdErr=%g,<=CAL_MAXERR=%g, Calibration OK",ctrSpdData,aveAbsSpdErr,CSimPty::CAL_MAXERR);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
					writeCalibResultsToFile(msg);
				}
			}//sample size <30
			else{
				msg.Format("By Spd,n=%d,Sample size too small for calibration. Please reselect links.",ctrSpdData);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
				writeCalibResultsToFile(msg);
			}
		}
		//By Travel Time
		if(isCalibByTT==true){
			if(ctrTTData>=CSimPty::CAL_MINSIZE){
				aveAbsTTErr=aveAbsTTErr/ctrTTData;
				if(aveAbsTTErr > CSimPty::CAL_MAXERR){
					msg.Format("By TravelTime,n=%d,aveAbsTTErr=%g,>CAL_MAXERR=%g,Calibration not OK",ctrTTData,aveAbsTTErr,CSimPty::CAL_MAXERR);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
					writeCalibResultsToFile(msg);
				}
				else{
					msg.Format("By TravelTime,n=%d,aveAbsTTErr=%g,<= CAL_MAXERR=%g,Calibration OK",ctrTTData,aveAbsTTErr,CSimPty::CAL_MAXERR);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
					writeCalibResultsToFile(msg);
				}
			}//sample size <30
			else{
				msg.Format("By TravelTime,n=%d,Sample size too small for calibration. Please reselect links.",ctrTTData);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","computeAveRelErrDetBased",msg);
				writeCalibResultsToFile(msg);
			}
		}

	}
	catch(exception e){
		msg.Format("Error %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","computeAveRelErrDetBased",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","computeAveRelErrDetBased",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}

}//computeAveRelErrDetBased


float CLinkDataCalib::getLinkLengthFromDB(long externalLinkID)
{
	CString msg; //For printing
	CString sqlQuery;
	float lklength=CSimPty::NA_LK_LENGTH;
	CString layerName;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			//IMPORTANT - Field no longer available
/*			sqlQuery.Format("SELECT LENGTH FROM %s WHERE LINK_ID=%ld",
				CDBConnect::TB_GISCARRIAGEWAY,externalLinkID);
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getLinkLengthFromDB",sqlQuery);
*/

			//2a Get the Layer name
			sqlQuery.Format("SELECT LAYER_ID FROM %s WHERE TABLE_NAME = 'GIS_CARRIAGEWAY' ",CDBConnect::TB_SDELAYERS);
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getLinkLengthFromDB",sqlQuery);
			//[3] Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

			_bstr_t recordvalue;  //To get values of record		
			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("LAYER_ID")->Value ;
					layerName.Format("f%s", (LPCSTR) recordvalue);
//					msg.Format("  layerName=%s",layerName);
//					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getLinkLengthFromDB",msg);
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("Cannot find layer name, not using this Link=%ld: %s",externalLinkID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getLinkLengthFromDB",msg);
				}
				catch(...){
					msg.Format("Cannot find layer name not using this Link=%ld",externalLinkID);
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getLinkLengthFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows
			m_pRecordset->Close();


			//2b Get link length by joining 2 tables 
			sqlQuery.Format("SELECT ta.LEN,tb.LINK_ID FROM GISDBO.%s ta, %s tb WHERE ta.FID=tb.SHAPE AND tb.LINK_ID=%ld"
				,layerName,CDBConnect::TB_GISCARRIAGEWAY,externalLinkID);
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getLinkLengthFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("LEN")->Value ;
					if(recordvalue.length()>0)
						lklength=atof((LPCSTR) recordvalue);
					else{
						lklength=CSimPty::NA_LK_LENGTH;
					}
					msg.Format("  LinkID=%ld, Length=%g",externalLinkID, lklength);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getLinkLengthFromDB",msg);
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("Cannot find link length, not using this Link=%ld: %s",externalLinkID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getLinkLengthFromDB",msg);
				}
				catch(...){
					msg.Format("Cannot find link length, not using this Link=%ld",externalLinkID);
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getLinkLengthFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows

			m_pRecordset->Close();
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Cannot find link length for Link=%ld, %s",externalLinkID,e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","getLinkLengthFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Cannot find link length for Link=%ld",externalLinkID);
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","getLinkLengthFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	return lklength;
}//getLinkLengthFromDB

int CLinkDataCalib::getNumHistIRFromDB( long externalID,CTime startCTime, CTime endCTime)
{
	CString msg; //For printing
	CString sqlQuery,sqlLinkID;
	int numIR=0;

	try{
		if(m_pHistConnection==NULL)
			m_pHistConnection=CDBConnect::getHistConnect();

		if(m_pHistConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			sqlQuery.Format("SELECT COUNT(IR_ID) FROM %s WHERE ",CDBConnect::TB_HIST_IR);
			sqlQuery +="END_TIME>={TS '" + startCTime.Format("%Y-%m-%d : %H-%M-%S")+"'} AND ";
			sqlQuery +="START_TIME<={TS '"+ endCTime.Format("%Y-%m-%d : %H-%M-%S")+"'} "; //Must be exclusive or else extra record
			sqlLinkID.Format("AND (UP_LINK_ID =%ld OR DN_LINK_ID=%ld) ", externalID, externalID);
			sqlQuery = sqlQuery + sqlLinkID;
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getNumHistIRFromDB",sqlQuery);

			//[3] Execute Query
			m_pHistConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pHistConnection,adOpenDynamic,adLockPessimistic,adCmdText);
			_bstr_t recordvalue;  //To get values of record		

			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("COUNT(IR_ID)")->Value ;
					numIR=atol((LPCSTR) recordvalue);
					if(numIR==0)
						msg.Format("LinkID=%ld, NumIR=%ld.  Can use this link for calibration",externalID, numIR);
					else
						msg.Format("LinkID=%ld, NumIR=%ld.  Cannot use this link for calibration",externalID, numIR);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","getNumHistIRFromDB",msg);
				}
				catch(exception &e2){
					msg.Format("Cannot check HistIR for externaID=%ld: %s",externalID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getNumHistIRFromDB",msg);
				}
				catch(...){
					msg.Format("Cannot check HistIR for externaID=%ld",externalID);
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getNumHistIRFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows

			m_pRecordset->Close();
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Cannot check HistIR for externaID=%ld: %s",externalID,e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","getNumHistIRFromDB",msg);
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Cannot check HistIR for externaID=%ld",externalID);
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","getNumHistIRFromDB",msg);
		if(m_pHistConnection!=NULL) CDBConnect::endHistConnect(m_pHistConnection);
		m_pHistConnection=NULL;
		throw new exception(msg);
	}
	return numIR;
}//getNumHistIRFromDB

/*REMOVE later
void CLinkDataCalib::getPathDefFromDB(int repID, int origin, int dest, int *pathID, int *numSect)
{
	CString msg; //For printing
	CString sqlQuery;
	try{
		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			sqlQuery.Format("SELECT ID,NBSECT FROM %s WHERE RID=%d and ORIGIN=%d and DEST=%d",
									CDBConnect::TB_PATHDEF,repID,origin,dest);
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","getPathDefFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

			_bstr_t recordvalue;  //To get values of record		

			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("ID")->Value ;
					*pathID=atoi((LPCSTR) recordvalue);
			
					recordvalue = m_pRecordset->Fields->GetItem("NBSECT")->Value ;
					*numSect=atoi((LPCSTR) recordvalue);
				
					msg.Format("  RepID=%d, OD=%d|%d, PathID=%d, NumSect=%d",repID,origin,dest, *pathID, *numSect);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","getPathDefFromDB",msg);
				}
				catch(exception &e2){
					msg.Format("InvalidPathData, RepID=%d and OD=%d|%d: %s",repID,origin,dest,e2.what());
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getPathDefFromDB",msg);
				}
				catch(...){
					msg.Format("InvalidPathData, RepID=%d and OD=%d|%d",repID,origin,dest);
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getPathDefFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows

			m_pRecordset->Close();
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Cannot instantiate data, not using this RepID=%d and OD=%d|%d: %s",repID,origin,dest,e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","getPathDefFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Cannot instantiate data, not using this RepID=%d and OD=%d|%d",repID,origin,dest);
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","getPathDefFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//getPathDefFromDB*/

/*REMOVE later
void CLinkDataCalib::getPathSectFromDB(int repID, int pathID, int numSect)
{
	CString msg; //For printing
	CString sqlQuery;
	CString curRepPathID;
	BOOL lookupres;
	long sectID,externalID;
	int sectPos;
	int ctrValidSect=0;

	try{
		//[A1] Connect to DB to get PathDef, Link Length,PathSect
		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would have thrown exception
		if(m_pLiveConnection2==NULL)
			m_pLiveConnection2=CDBConnect::getLiveConnect(); //Any problems would have thrown exception

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			sqlQuery.Format("SELECT SECT_POS,SECT_ID,EXTERNALID FROM %s WHERE RID=%d and ID=%d ORDER BY SECT_POS",
									CDBConnect::TB_PATHSECT,repID,pathID);
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","getPathSectFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

			_bstr_t recordvalue;  //To get values of record		

			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("SECT_POS")->Value ;
					sectPos=atoi((LPCSTR) recordvalue);

					recordvalue = m_pRecordset->Fields->GetItem("SECT_ID")->Value ;
					sectID=atol((LPCSTR) recordvalue);

					recordvalue = m_pRecordset->Fields->GetItem("EXTERNALID")->Value ;
					if(recordvalue.length()>0)
						externalID=atol((LPCSTR) recordvalue);
					else{
						externalID=CSimPty::NA_LINKID;
						msg.Format("No match between sectID=%ld and itransport link id",sectID);
						CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getPathSectFromDB",msg);
						throw new exception(msg);
					}

					if(sectPos==1){
						vector <CLinkData> list_LinkData;  //Create a new vtr for this path
						CLinkData linkdata; //Other param not important, just sect & ext id
						linkdata.setSectionID(sectID);
						linkdata.setExternalID(externalID);
						float lklength=getLinkLengthFromDB(externalID);
						linkdata.setLinkLength(lklength);

						list_LinkData.push_back(linkdata);
						curRepPathID.Format("%d|%d",repID,pathID);
						map_PathLinkID.SetAt(curRepPathID,list_LinkData); //insert into CMap
						++ctrValidSect;
						msg.Format("  Key=%s, SectPos=%d, SectID=%ld, ExtID=%ld, Length=%g, Size=%d",curRepPathID,sectPos,linkdata.getSectionID(),linkdata.getExternalID(),linkdata.getLinkLength(),list_LinkData.size());
						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","getPathSectFromDB",msg);
					}
					else{
						//Add link into vector
						CLinkData linkdata;
						vector <CLinkData> list_LinkData;
						linkdata.setSectionID(sectID);
						linkdata.setExternalID(externalID);
						float lklength=getLinkLengthFromDB(externalID);
						linkdata.setLinkLength(lklength);
								
						lookupres=map_PathLinkID.Lookup(curRepPathID,list_LinkData); //Get the original link data list out
						list_LinkData.push_back(linkdata); //Add 1more link data
						curRepPathID.Format("%d|%d",repID,pathID);
						map_PathLinkID.SetAt(curRepPathID,list_LinkData); //put bck after adding 1 more link
						++ctrValidSect;
						msg.Format("  Key=%s, SectPos=%d, SectID=%ld, ExtID=%ld, Length=%g, Size=%d",curRepPathID,sectPos,linkdata.getSectionID(),linkdata.getExternalID(),linkdata.getLinkLength(),list_LinkData.size());
						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","getPathSectFromDB",msg);
					}
				}
				catch(exception &e2){
					msg.Format("Invalid PathSectData, RepID=%d Path=%d sectPos=%d sectID=%ld extID=%ld:%s",repID,pathID,sectID,externalID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getPathSectFromDB",msg);
				}
				catch(...){
					msg.Format("Invalid PathSectData, RepID=%d Path=%d sectPos=%d sectID=%ld extID=%ld",repID,pathID,sectID,externalID);
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getPathSectFromDB",msg);
				}
				//reset
				sectPos=-1;
				sectID=CSimPty::NA_LINKID;
				externalID=CSimPty::NA_LINKID;

				m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows

			m_pRecordset->Close();
		}//if connection not null
		
		if(ctrValidSect!=numSect){
			msg.Format("NumOfValidSect=%d does not match that in PathDef=%d",ctrValidSect,numSect);
			throw new exception(msg);
		}
	}
	catch(exception e){
		msg.Format("Invalid PathSectData,RepID=%d and Path=%d:%s",repID,pathID,e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","getPathSectFromDB",msg);
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Invalid PathSectData,RepID=%d and Path=%d",repID,pathID);
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","getPathSectFromDB",msg);
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}
}//getPathSectFromDB*/

void CLinkDataCalib::writeITPTLinkDataToDB(int functID,int replicationID,CTime startTime, CTime endTime,int sectDataInt,int pathDataInt, int detDataInt)
{
	CString strMsg; //For printing
	CTime curTime=CTime::GetCurrentTime();

	try{
		//[1] Connect to DB
		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would have thrown exception
	
		if(m_pLiveConnection!=NULL){
			
			//[2] Write to SECTSTA for section data
			writeToAIMSUNSectsta(replicationID,startTime, endTime,sectDataInt);

			if(functID==FUNC_ODADJUST || functID==FUNC_CALIB){
				//[3] Write to DETECMEA for detector data
				writeToAIMSUNDetecMea(replicationID,startTime, endTime,detDataInt);
			}
			else if(functID==FUNC_SCALE){ //Getting traffic data by path based method
				//[4] Write to PATHSTA for travel time info
				writeToAIMSUNPathsta(replicationID,startTime, endTime,pathDataInt);
			}

			//[5] Write to REPLICAT (summary of all data collected)
			writeToAIMSUNVehTypes(replicationID);
			writeToAIMSUNReplicat(replicationID,startTime, endTime,sectDataInt,detDataInt);

			
//			writeToAIMSUNRepscen(replicationID,startTime, endTime,sectDataInt);
//			writeToAIMSUNRepexp(replicationID,startTime, endTime,sectDataInt);
//			writeToAIMSUNSyssta(replicationID,startTime, endTime,sectDataInt);
		}//if connection not null
	}
	catch(_com_error e)
	{
		strMsg.Format("DBCom error: %s",(LPCSTR)e.Description());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeITPTLinkDataToDB",strMsg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
	}
	catch(...){
		strMsg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeITPTLinkDataToDB",strMsg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
	}
	strMsg.Format("  Num of LinkData=%d, Num of DetData=%d",vtr_LinkData.GetCount(),vtr_DetData.GetCount());
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeITPTLinkDataToDB",strMsg);
}//loadITPTLinkDataFromDB

void CLinkDataCalib::writeToAIMSUNReplicat(int replicationID,CTime startTime, CTime endTime,int sectDataInt,int detDataInt)
{
	try{
		CString strMsg,sqlDelete,sqlInsert,sqlValues;
		//Default values for REPLICAT that itransport does not have
		int def_done=1;
		int def_seed=1;
		int def_type=3;  //Must be 3 cos real data
		float def_warmup=0.0;
		int def_metricunits=1;
		CTime exeTime=CTime::GetCurrentTime(); //Time of writing data to DB

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		//[1] Delete this replication if any from REPLICAT
		sqlDelete.Format("DELETE FROM %s WHERE RID=%d",CDBConnect::TB_REPLICAT,replicationID);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNReplicat",sqlDelete);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);

		//[2] Insert to REPLICAT
		float initime=static_cast<float>(startTime.GetHour()*3600+startTime.GetMinute()*60+startTime.GetSecond());
		float endtime=static_cast<float>(endTime.GetHour()*3600+endTime.GetMinute()*60+endTime.GetSecond());
		sqlInsert.Format("INSERT INTO %s (RID,DONE,SEED,TYPE,SIMULATEDDATE,INITIMESIMUL,ENDTIMESIMUL,WARMUP,EXECUTIONDATE,EXECUTIONTIME,PERIODSTA,PERIODDETEC,METRICUNITS) ",CDBConnect::TB_REPLICAT);
		sqlValues.Format("VALUES(%d,%d,%d,%d,%s,%g,%g,%g,%s,%s,%g,%g,%d)",
						replicationID,def_done,def_seed,def_type,
						startTime.Format("'%d/%m/%Y'"), //IMPORTANT - to be this format
						initime,endtime,
						def_warmup,
						exeTime.Format("'%#m/%#d/%Y'"),exeTime.Format("'%#I:%M:%S %p'"),
						static_cast<float>(sectDataInt),
						static_cast<float>(detDataInt),
						def_metricunits);
		sqlInsert+=sqlValues;
//		TRACE("SQL=%s",sqlInsert);
		strMsg.Format("Insert repID=%d to %s",replicationID,CDBConnect::TB_REPLICAT);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNReplicat",strMsg);
		//Execute Query
		m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);
	}
	catch(...){
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//writeToAIMSUNReplicat

void CLinkDataCalib::writeToAIMSUNRepscen(int replicationID,CTime startTime, CTime endTime,int dataInterval)
{
	try{
		CString strMsg,sqlDelete,sqlInsert,sqlValues;
		//Default values

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		sqlDelete.Format("DELETE FROM %s WHERE RID=%d",CDBConnect::TB_REPSCEN,replicationID);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNRepscen",sqlDelete);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);

		//Insert to REPSCEN
		sqlInsert.Format("INSERT INTO %s (RID,NETWORK,INITIALSTATE,ODMATRIX,INITIALMESSAGES,INITIALINCIDENTS,ARRIVALTYPE,POLLUTANTS,FUELCOSUM) ",CDBConnect::TB_REPSCEN);
		sqlValues.Format("VALUES(%d,%s,%d,%s,%d,%d,%d,%d,%d)",
				replicationID,"'C:/Program Files/TSS/network'",0,"'ANG_mf3'",0,0,0,0,0);
		sqlInsert+=sqlValues;
	//			TRACE("SQL=%s",sqlInsert);
		strMsg.Format("Insert repID=%d to %s",replicationID,CDBConnect::TB_REPSCEN);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNRepscen",strMsg);
		//Execute Query
		m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);
	}catch(...){
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//end writeToAIMSUNRepscen

void CLinkDataCalib::writeToAIMSUNRepexp(int replicationID,CTime startTime, CTime endTime,int dataInterval)
{
	try{
		CString strMsg,sqlDelete,sqlInsert,sqlValues;

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		sqlDelete.Format("DELETE FROM %s WHERE RID=%d",CDBConnect::TB_REPEXP,replicationID);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNRepexp",sqlDelete);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);
		
		//3c Insert to REPEXP
		sqlInsert.Format("INSERT INTO %s (RID,SIMULSTEP,REACTIONTIMEATSTOP,QUEUEINGUPSPEED,QUEUEINGLEAVINGSPEED,APPLY2LANESCARFOLLOWING,NBVEHS2LANESCF,MAXDISTANCE2LANESCF,MAXSPEEDDIFF2LANESCF,MAXSPEEDDIFFONRAMP2LCF,PERCENTOVERTAKE,PERCENTRECOVER,",CDBConnect::TB_REPEXP);
		sqlValues.Format("ONRAMPV33,GENERICTYPERB,CYCLERB,DYNAMIC,NBINTERVALSRB,WEIGHTCAPACITY,SCALEFACTOR,PBINOMIALRB,MAXPATHTREESRB,BETAFACTOR,GAMMAFACTOR,COSTPERVEHTYPE,INITIALPATHTREESRB,MAXALTERROUTESRB,ALPHAFACTOR)");
		sqlInsert+=sqlValues;
		sqlValues.Format("VALUES(%d,%g,%g,%g,%g,%d,%d,%g,%g,%g,%g,%g,%d,%d,%g,%d,%g,%g,%g,%g,%d,%g,%g,%d,%d,%d,%g)",
					replicationID,0.75,1.0,1.0,4.0,0,4,100.0,50.0,70.0,0.9,0.95,1,0,900.0,0,1.0,0.0,1.0,0.0,0,0.0,0.0,0,1,0,1.0);
		sqlInsert+=sqlValues;
//		TRACE("SQL=%s",sqlInsert); //IMPORTANT - dun log this too long cause error
		strMsg.Format("Insert repID=%d to %s",replicationID,CDBConnect::TB_REPEXP);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNRepexp",strMsg);
		//Execute Query
		m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);//writeToAIMSUNSyssta
	}
	catch(...){
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//writeToAIMSUNRepexp

void CLinkDataCalib::writeToAIMSUNSyssta(int replicationID,CTime startTime, CTime endTime,int dataInterval)
{
	CString strMsg,sqlDelete,sqlInsert,sqlValues;
	//Default values for SYSSTA that itransport does not have
	int def_ctype=0; //set vehicle types to 0 to represent all
	float def_density=0.0;
	float def_spd2=-1.0;
	float def_hspd1=0.0;
	float def_hspd2=-1.0;
	int def_ttime2=-1;
	int def_dtime1=0;
	int def_dtime2=-1;
	int def_stime1=0;
	int def_stime2=-1;
	float def_nstops=0.0;
	float def_travel=0.0;
	float def_traveltime=0.0;
	float def_fuelc=-1.0;
	try{
		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		sqlDelete.Format("DELETE FROM %s WHERE RID=%d",CDBConnect::TB_SYSSTA,replicationID);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNSyssta",sqlDelete);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);

		//3d Insert to SYSSTA
		int initime=startTime.GetHour()*3600+startTime.GetMinute()*60+startTime.GetSecond();
		int endtime=endTime.GetHour()*3600+endTime.GetMinute()*60+endTime.GetSecond();
		sqlInsert.Format("INSERT INTO %s (RID,TFROM,TTO,CTYPE,FLOW,DENSITY,SPD1,SPD2,HSPD1,HSPD2,TTIME1,TTIME2,DTIME1,DTIME2,STIME1,STIME2,NSTOPS,TRAVEL,FUELC,TRAVELTIME) ",CDBConnect::TB_SYSSTA);
		sqlValues.Format("VALUES(%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g)",
					replicationID,initime,endtime,def_ctype,
					sys_Vol,def_density,sys_Spd,def_spd2,def_hspd1,def_hspd2,
					sys_TravelTime,def_ttime2,def_dtime1,def_dtime2,def_stime1,def_stime2,
					def_nstops,def_travel,def_fuelc,def_traveltime);
		sqlInsert+=sqlValues;
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNSyssta",sqlInsert);
		m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);
	}
	catch(...){
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//writeToAIMSUNSyssta

void CLinkDataCalib::writeToAIMSUNSectsta(int replicationID,CTime startTime, CTime endTime,int dataInterval)
{
	try{
		CString strMsg,sqlDelete,sqlInsert,sqlValues;
		//Default values for SECTSTA that itransport does not have
//		int def_sectid=0; //we don't have sectid, so just put in an arbitrary value
		float def_density=0.0;
		float def_spd2=-1.0;
		float def_hspd1=0.0;
		float def_hspd2=-1.0;
		int def_ttime2=-1;
		int def_dtime1=0;
		int def_dtime2=-1;
		int def_stime1=0;
		int def_stime2=-1;
		float def_nstops=0.0;
		float def_qmean=0.0;
		float def_qmax=0.0;
		float def_travel=0.0;
		float def_traveltime=0.0;
		float def_fuelc=-1.0;
		int initime=startTime.GetHour()*3600+startTime.GetMinute()*60+startTime.GetSecond();
		int endtime=endTime.GetHour()*3600+endTime.GetMinute()*60+endTime.GetSecond();
		int aveVolume=CSimPty::NA_LK_VOL;
		float aveSpeed=CSimPty::NA_LK_SPD;
		int aveTTime=CSimPty::NA_LK_TTIME;
		int ctrValidVol=0;
		int ctrValidSpd=0;
		int ctrValidTT=0;
		long prevLinkID=CSimPty::NA_LINKID; //Ext ID
		long prevSectID=CSimPty::NA_LINKID;
		int prevVehType=0; // 0=all veh types, >0 specific veh types

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		//[1] Delete from table
		sqlDelete.Format("DELETE FROM %s WHERE RID=%d",CDBConnect::TB_SECTSTA,replicationID);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNSectsta",sqlDelete);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);

		//[2] Insert to SECTSTA by runnin thru all links
		POSITION pos=vtr_LinkData.GetHeadPosition();
		for(int i=0;i<vtr_LinkData.GetCount();i++)
		{
			CLinkData linkdata=vtr_LinkData.GetNext(pos);
			//[3a] Write summary row for link
			if(i>0 && i<vtr_LinkData.GetCount() && //if Not last row & start of new Link
				(linkdata.getExternalID()!=prevLinkID || linkdata.getVehType()!=prevVehType)){ //Either new link ID or new veh Type
				if(ctrValidVol>0) aveVolume=static_cast<int>(aveVolume/ctrValidVol);
				if(ctrValidSpd>0) aveSpeed=aveSpeed/ctrValidSpd;
				if(ctrValidTT>0) aveTTime=static_cast<int>(aveTTime/ctrValidTT);
				
				sqlInsert.Format("INSERT INTO %s (RID,SECTID,EXTERNALID,TFROM,TTO,CTYPE,FLOW,DENSITY,SPD1,SPD2,HSPD1,HSPD2,TTIME1,TTIME2,DTIME1,DTIME2,STIME1,STIME2,NSTOPS,QMEAN,QMAX,TRAVEL,FUELC,TRAVELTIME) ",CDBConnect::TB_SECTSTA);
				sqlValues.Format("VALUES(%d,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%g)",
						replicationID,
						prevSectID,
						prevLinkID, //itransport LinkID
						initime,endtime,prevVehType,
						aveVolume,def_density,aveSpeed,def_spd2,def_hspd1,def_hspd2,
						aveTTime,def_ttime2,def_dtime1,def_dtime2,def_stime1,def_stime2,
						def_nstops,def_qmean,def_qmax,def_travel,def_fuelc,def_traveltime
					);
				sqlInsert+=sqlValues;
				strMsg.Format(" i=%d, LinkID=%ld, ctype=%d, ctrSpd=%d, AveLinkSpd=%g, ctrVol=%d, AveLinkVol=%d, ctrTT=%d, AveTT=%d",
					i,prevLinkID,prevVehType,ctrValidSpd,aveSpeed,ctrValidVol,aveVolume,ctrValidTT,aveTTime);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNSectsta",strMsg);
				m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);

				aveVolume=CSimPty::NA_LK_VOL; //Reset to count for new link
				aveSpeed=CSimPty::NA_LK_SPD;
				aveTTime=CSimPty::NA_LK_TTIME;
				ctrValidSpd=0;
				ctrValidVol=0;
				ctrValidTT=0;
			}//end summary row of prev link

			//3b Write records for intervals of data
			sqlInsert.Format("INSERT INTO %s (RID,SECTID,EXTERNALID,TFROM,TTO,CTYPE,FLOW,DENSITY,SPD1,SPD2,HSPD1,HSPD2,TTIME1,TTIME2,DTIME1,DTIME2,STIME1,STIME2,NSTOPS,QMEAN,QMAX,TRAVEL,FUELC,TRAVELTIME) ",CDBConnect::TB_SECTSTA);
			sqlValues.Format("VALUES(%d,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%g)",
						replicationID,
						linkdata.getSectionID(),
						linkdata.getExternalID(),
						linkdata.getInitialTime(),linkdata.getEndTime(),linkdata.getVehType(),
						linkdata.getVolume(),def_density,linkdata.getSpeed(),def_spd2,def_hspd1,def_hspd2,
						linkdata.getTravelTime(),def_ttime2,def_dtime1,def_dtime2,def_stime1,def_stime2,
						def_nstops,def_qmean,def_qmax,def_travel,def_fuelc,def_traveltime);
			sqlInsert+=sqlValues;
			strMsg.Format("i=%d, SQL=%s",i,sqlInsert);
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","writeToAIMSUNSectsta",strMsg);
			m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);

			//3c Cumulate for summary row
			if(linkdata.getVolume()!=CSimPty::NA_LK_VOL){
				aveVolume+=linkdata.getVolume();
				++ctrValidVol;
			}
			if(linkdata.getSpeed()!=CSimPty::NA_LK_SPD){
				aveSpeed+=linkdata.getSpeed();
				++ctrValidSpd;
			}
			if(linkdata.getTravelTime()!=CSimPty::NA_LK_TTIME){
				aveTTime+=linkdata.getTravelTime();
				++ctrValidTT;
			}


			if(i==vtr_LinkData.GetCount()-1){ //last row, must summarize
				if(ctrValidVol>0) aveVolume=static_cast<int>(aveVolume/ctrValidVol);
				if(ctrValidSpd>0) aveSpeed=aveSpeed/ctrValidSpd;
				if(ctrValidTT>0) aveTTime=static_cast<int>(aveTTime/ctrValidTT);
				
				sqlInsert.Format("INSERT INTO %s (RID,SECTID,EXTERNALID,TFROM,TTO,CTYPE,FLOW,DENSITY,SPD1,SPD2,HSPD1,HSPD2,TTIME1,TTIME2,DTIME1,DTIME2,STIME1,STIME2,NSTOPS,QMEAN,QMAX,TRAVEL,FUELC,TRAVELTIME) ",CDBConnect::TB_SECTSTA);
				sqlValues.Format("VALUES(%d,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%d,%d,%d,%d,%d,%d,%g,%g,%g,%g,%g,%g)",
						replicationID,prevSectID, prevLinkID,
						initime,endtime,prevVehType,
						aveVolume,def_density,aveSpeed,def_spd2,def_hspd1,def_hspd2,
						aveTTime,def_ttime2,def_dtime1,def_dtime2,def_stime1,def_stime2,
						def_nstops,def_qmean,def_qmax,def_travel,def_fuelc,def_traveltime);
				sqlInsert+=sqlValues;
//				TRACE("%s\n",sqlInsert);
				strMsg.Format(" i=%d, LinkID=%ld, ctype=%d, ctrSpd=%d, AveLinkSpd=%g, ctrVol=%d, AveLinkVol=%d, ctrTT=%d, AveTT=%d",
					i,prevLinkID,prevVehType,ctrValidSpd,aveSpeed,ctrValidVol,aveVolume,ctrValidTT,aveTTime);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNSectsta",strMsg);
				m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);
			}

			prevLinkID=linkdata.getExternalID();
			prevSectID=linkdata.getSectionID();
			prevVehType=linkdata.getVehType();
		}//end runnin thru all links
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeToAIMSUNSectsta",e.what());
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeToAIMSUNSectsta","Unknown error");
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//end writeToAIMSUNSectsta

void CLinkDataCalib::writeToAIMSUNDetecMea(int replicationID,CTime startTime, CTime endTime,int dataInterval)
{
	try{
		CString strMsg,sqlDelete,sqlInsert,sqlValues;
		int initime=startTime.GetHour()*3600+startTime.GetMinute()*60+startTime.GetSecond();
		int endtime=endTime.GetHour()*3600+endTime.GetMinute()*60+endTime.GetSecond();
		int aveCount=CSimPty::NA_LK_VOL;
		float aveSpeed=CSimPty::NA_LK_SPD;
		float aveOccupancy=CSimPty::NA_LK_OCC;
		float aveDensity=CSimPty::NA_LK_DENSITY;
		float aveHeadway=CSimPty::NA_LK_HEADWAY;
		int ctrDets=0;
		long prevDetID=CSimPty::NA_DETID; //Det ID for AIMSUN
		CString prevExternalID="";
		int prevVehType=0; // 0=all veh types, >0 specific veh types

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		//[1] Delete from table
		sqlDelete.Format("DELETE FROM %s WHERE RID=%d",CDBConnect::TB_DETECMEA,replicationID);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNDetecMea",sqlDelete);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);

		sqlInsert.Format("INSERT INTO %s (RID,IDDET,NAMEDET,EXTERNALID,TFROM,TTO,CTYPE,COUNTVEH,SPEED,OCCUPANCY,DENSITY,HEADWAY) ",CDBConnect::TB_DETECMEA);
		//[2] Insert to DETECMEA by runnin thru all Detectors
		POSITION pos=vtr_DetData.GetHeadPosition();
		for(int i=0;i<vtr_DetData.GetCount();i++)
		{
			CDetData detdata=vtr_DetData.GetNext(pos);
			//[3a] Write summary row for link
			if(i>0 && i<vtr_DetData.GetCount() && //if Not last row & start of new Link
				(detdata.getDetectorID()!=prevDetID || detdata.getVehType()!=prevVehType)){ //Either new link ID or new veh Type
				aveCount=static_cast<int>(aveCount/ctrDets);
				aveSpeed=aveSpeed/ctrDets;
				aveOccupancy=aveOccupancy/ctrDets;
				aveDensity=aveDensity/ctrDets;
				aveHeadway=aveHeadway/ctrDets;
				
				sqlValues.Format("VALUES(%d,%ld,'%s','%s',%d,%d,%d,%d,%g,%g,%g,%g)",
						replicationID,
						prevDetID,
						prevExternalID, //TMStationID_Dir
						prevExternalID, //TMStationID_Dir
						initime,endtime,prevVehType,
						aveCount,
						aveSpeed,
						aveOccupancy,
						aveDensity,
						aveHeadway
					);
				sqlValues=sqlInsert+""+sqlValues;
//				TRACE("%s\n",sqlValues);
				strMsg.Format(" i=%d, prevDetID=%ld, %s, ctrDets=%d, AveVol=%d, AveCount=%g, AveOcc=%g",i,prevDetID,prevExternalID,ctrDets,aveCount,aveSpeed,aveOccupancy);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNDetecMea",strMsg);
//No need				m_pLiveConnection->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);

				aveCount=0; //Reset to count for new det
				aveSpeed=0.0;
				aveOccupancy=0.0;
				aveDensity=0.0;
				aveHeadway=0.0;
				ctrDets=0;
			}//end summary row of prev det

			//3b Write records for intervals of data
			sqlValues.Format("VALUES(%d,%ld,'%s','%s',%d,%d,%d,%d,%g,%g,%g,%g)",
						replicationID,
						detdata.getDetectorID(),
						detdata.getExternalID(),
						detdata.getExternalID(),
						detdata.getInitialTime(),detdata.getEndTime(),detdata.getVehType(),
						detdata.getCount(),
						detdata.getSpeed(),
						detdata.getOccupancy(),
						detdata.getDensity(),
						detdata.getHeadway()
						);
			sqlValues=sqlInsert+""+sqlValues;
			strMsg.Format("i=%d, SQL=%s",i,sqlValues);
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","writeToAIMSUNDetecMea",strMsg);
			m_pLiveConnection->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);

			//3c Cumulate for summary row
			aveCount+=detdata.getCount();
			aveSpeed+=detdata.getSpeed();
			aveOccupancy+=detdata.getOccupancy();
			aveDensity+=detdata.getDensity();
			aveHeadway+=detdata.getHeadway();
			++ctrDets;
			if(i==vtr_DetData.GetCount()-1){ //last row, must summarize
				aveCount=static_cast<int>(aveCount/ctrDets);
				aveSpeed=aveSpeed/ctrDets;
				aveOccupancy=aveOccupancy/ctrDets;
				aveDensity=aveDensity/ctrDets;
				aveHeadway=aveHeadway/ctrDets;
				
				sqlValues.Format("VALUES(%d,%ld,'%s','%s',%d,%d,%d,%d,%g,%g,%g,%g)",
						replicationID,prevDetID, prevExternalID,prevExternalID,
						initime,endtime,prevVehType,
						aveCount,
						aveSpeed,
						aveOccupancy,
						aveDensity,
						aveHeadway
						);
				sqlValues=sqlInsert+""+sqlValues;
				strMsg.Format(" i=%d, prevDetID=%ld, %s, ctrDets=%d, AveCount=%d, AveSpd=%g, AveOcc=%g",i,prevDetID,prevExternalID,ctrDets,aveCount,aveSpeed,aveOccupancy);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNDetecMea",strMsg);
//No need				m_pLiveConnection->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);
			}
			prevDetID=detdata.getDetectorID();
			prevExternalID=detdata.getExternalID();
			prevVehType=detdata.getVehType();
		}//end runnin thru all links
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeToAIMSUNDetecMea",e.what());
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeToAIMSUNDetecMea","Unknown error");
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//end writeToAIMSUNDetecMea

//Method for ScaleFactor & Calibration
void CLinkDataCalib::writeToAIMSUNPathsta(int replicationID,CTime startCTime, CTime endCTime,int pathDataInt)
{
	CString strMsg,strMsg1; //For printing
	CString sqlDelete,sqlQuery1,sqlQuery2;
	CString sqlInsert,sqlValues;
	int initime=startCTime.GetHour()*3600+startCTime.GetMinute()*60+startCTime.GetSecond();
	int endtime=endCTime.GetHour()*3600+endCTime.GetMinute()*60+endCTime.GetSecond();
	int numIntervals=(endtime-initime)/pathDataInt; //IMPORTANT - this may be different from the data freq in SECTSTA
	int dataStartTime=initime;
	int dataEndTime=dataStartTime+pathDataInt;

	int def_ctype=CSimPty::VEH_ALL; //set vehicle types to 0 to represent all
	int	def_nbveh=1; //At least 1 veh in this path
	int	def_nbvehass=1; //At least 1 veh in this path

	vector <CLinkData> list_LinkData;  //Create a new vtr for this path
	CString key;
	char *strInput;
	char *token;
	char keyseps[]="|";
	int pathID,repID;
	int pathTTime=0;
	long extID=CSimPty::NA_LINKID; //This means that the time interval is same as SECTSTA
	
	//For Computing Scale Factor
	int aveTTInPath=CSimPty::NA_LK_TTIME;
	float scaleFactor=0.0;

	try{
		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		//[1] Delete from table
		sqlDelete.Format("DELETE FROM %s WHERE RID=%d",CDBConnect::TB_PATHSTA,replicationID);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNPathsta",sqlDelete);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);

		//[2] Do a 2nd Connection to DB for reading data
		if(m_pLiveConnection2==NULL)
			m_pLiveConnection2=CDBConnect::getLiveConnect(); //Any problems would have thrown exception

		if(m_pLiveConnection!=NULL || m_pLiveConnection2!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[3] Run thru replications and Paths
			POSITION pos=map_PathLinkID.GetStartPosition();
			while(pos!=NULL){
				map_PathLinkID.GetNextAssoc(pos, key, list_LinkData);
				strInput=_strdup((LPCSTR) key);
				token = strtok(strInput, keyseps);
				//outstanding - shld check repID ID agst user specified. Cater for mutiple rep ID
				repID=atoi(token);
				token = strtok(NULL, keyseps); //Get next
				pathID=atoi(token);

				sqlQuery1.Format("SELECT EXTERNALID,AVG(TTIME1) FROM %s WHERE RID=%d AND EXTERNALID IN ",				
										 CDBConnect::TB_SECTSTA,repID);	
				//Cannot use this method, This will make CString too long				
				//[4] Run thru all links in this path
/*				for(int j=0;j<list_LinkData.size();j++){
					CLinkData linkInVtr=(CLinkData) list_LinkData[j];
					if(j<list_LinkData.size()-1){
						strMsg1.Format("%ld,",linkInVtr.getExternalID());
					}
					else{
						strMsg1.Format("%ld)",linkInVtr.getExternalID());
					}
					sqlQuery1+=strMsg1;
					strMsg.Format("Num=%d %d",sqlQuery1.GetLength(),strMsg1.GetLength());
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNPathsta",strMsg);
				}//end [4]*/
				strMsg1.Format("(SELECT EXTERNALID FROM %s WHERE RID=%d AND ID=%d)",CDBConnect::TB_PATHSECT,repID,pathID);
				sqlQuery1+=strMsg1;
				
				//[5] Get the average TT of the link in this path within pathDataInt
				//This is bcos pathDataInt may not = sectDataInt
				for(int t=0;t<numIntervals;t++){
					strMsg1.Format("AND (TFROM>=%d and TTO<%d) GROUP BY EXTERNALID",dataStartTime,dataEndTime);
					sqlQuery2.Format("%s %s",sqlQuery1,strMsg1);

					strMsg.Format("t=%d %s",t,sqlQuery2);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNPathsta",sqlQuery2);

					//[6] Execute Query and Loop thru diff link id.  Sum to get the TT of this path
					m_pLiveConnection2->Execute((LPCTSTR) sqlQuery2,NULL,adExecuteNoRecords);
					m_pRecordset->Open((LPCTSTR) sqlQuery2,(IDispatch*)m_pLiveConnection2,adOpenDynamic,adLockPessimistic,adCmdText);

					_bstr_t recordvalue;  //To get values of record		

					while(!m_pRecordset->adoEOF) //[4] Run through rows
					{
						try{ //sum across sections in the path
							recordvalue = m_pRecordset->Fields->GetItem("EXTERNALID")->Value ;
							extID=atol((LPCSTR) recordvalue);

							recordvalue = m_pRecordset->Fields->GetItem("AVG(TTIME1)")->Value ;
							pathTTime+=atoi((LPCSTR) recordvalue); //IMPORTANT - Sum up across all the link IDs in this path
						
							strMsg.Format(" From SECTSTA: repID=%d ,pathID=%d ,extID=%ld, Cum pathTTime=%d",repID,pathID,extID,pathTTime);
							CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","writeToAIMSUNPathsta",strMsg);
						}
						catch(exception &e2){
							strMsg.Format("Cannot instantiate LinkData, not using this Link %s",e2.what());
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","writeToAIMSUNPathsta",strMsg);
						}
						catch(...){
							strMsg.Format("Cannot instantiate LinkData, not using this Link");
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","writeToAIMSUNPathsta",strMsg);
						}
						m_pRecordset->MoveNext(); //Move to next row
					}//end[6] of all rows in query. i.e. end of sections in path
					m_pRecordset->Close();

					//[7] Write To PathSta
					sqlInsert.Format("INSERT INTO %s (RID,ID,TFROM,TTO,CTYPE,NBVEH,NBVEHASS,TTIME1) ",CDBConnect::TB_PATHSTA);
					sqlValues.Format("VALUES(%d,%d,%d,%d,%d,%d,%d,%d)",
						repID,
						pathID,
						dataStartTime, 
						dataEndTime,
						def_ctype,
						def_nbveh,
						def_nbvehass,
						pathTTime
					);
					sqlInsert+=sqlValues;
					strMsg.Format(" Insert PAHTSTA: repID=%d, pathID=%d, tfrom=%d, tto=%d, pathTTime=%d sec",repID,pathID,dataStartTime,dataEndTime,pathTTime);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNPathsta",strMsg);
					m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);

					aveTTInPath+=pathTTime; //Fo computing ave TT for this path across all intervals

					//reset
					dataStartTime=dataEndTime;
					dataEndTime+=pathDataInt;
					pathTTime=0;
					extID=CSimPty::NA_LINKID;
				}//end [5] loop thru time int

				//PATHSTA no need summary row, compute ave TT for each path for scale factor
				aveTTInPath=static_cast<int>(aveTTInPath/numIntervals);
				scaleFactor+=(aveTTInPath/60.0); //Change to minutes for computing of scale factor
				strMsg.Format(" For ScaleFactor: repID=%d, pathID=%d,aveTT=%d sec",repID,pathID,aveTTInPath);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNPathsta",strMsg);
				
				//Reset
				aveTTInPath=0;
				dataStartTime=initime;
				dataEndTime=dataStartTime+pathDataInt;
				free(strInput);
			}//end[3] loop thru all Paths

			//Compute Scale Factor based on sum of all paths' travel time
			strMsg.Format("NumPaths=%d, TotalTT=%g min, ",map_PathLinkID.GetCount(),scaleFactor);
			scaleFactor=60/(scaleFactor/map_PathLinkID.GetCount());
			strMsg1.Format(" SCALE FACTOR=%g",scaleFactor);
			strMsg=strMsg+strMsg1;
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNPathsta",strMsg);

		}//if connection not null
	}
	catch(_com_error e)
	{
		strMsg.Format("DBCom error: %s",(LPCSTR)e.Description());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeToAIMSUNPathsta",strMsg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
	}
	catch(exception e){
		strMsg.Format("Error: %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeToAIMSUNPathsta",strMsg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
	}
	catch(...){
		strMsg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeToAIMSUNPathsta",strMsg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
	}

}//writeToAIMSUNPathsta

void CLinkDataCalib::writeToAIMSUNVehTypes(int replicationID)
{
	try{
		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		CString strMsg,sqlDelete,sqlInsert,sqlValues;
		sqlDelete.Format("DELETE FROM %s WHERE RID=%d",CDBConnect::TB_VEHTYPES,replicationID);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNVehTypes",sqlDelete);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);

		//Insert to VEHTYPES
		sqlInsert.Format("INSERT INTO %s (RID,CTYPE,NAME) ",CDBConnect::TB_VEHTYPES);
		
		//Car + Taxi		
		sqlValues.Format("VALUES(%d,%d,'%s')",
							replicationID,
							CSimPty::VEH_CARTAXI,
							"Car+Taxi");
		sqlValues=sqlInsert+sqlValues;
		strMsg.Format("SQL=%s",sqlValues);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNVehTypes",strMsg);
		m_pLiveConnection->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);

		//LGV		
		sqlValues.Format("VALUES(%d,%d,'%s')",
							replicationID,
							CSimPty::VEH_LGV,
							"LGV");
		sqlValues=sqlInsert+sqlValues;
		strMsg.Format("SQL=%s",sqlValues);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNVehTypes",strMsg);
		m_pLiveConnection->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);

		//HGV+Bus		
		sqlValues.Format("VALUES(%d,%d,'%s')",replicationID,CSimPty::VEH_HGVBUS,"HGV+Bus");
		sqlValues=sqlInsert+sqlValues;
		strMsg.Format("SQL=%s",sqlValues);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeToAIMSUNVehTypes",strMsg);
		m_pLiveConnection->Execute((LPCTSTR) sqlValues,NULL,adExecuteNoRecords);

	}catch(...){
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//end writeToAIMSUNVehTypes


void CLinkDataCalib::writeCalibResultsToFile(const CString content)
{
	CFile logFile;
	CFileException e;
	CString	strFile,strMsg;
//	CTime ct = CTime::GetCurrentTime().GetTime();

	strFile=_T(".\\Log\\CalibLog.csv");
	strMsg.Format("%s\n",content);

	//Open File
	logFile.Open (strFile, CFile::modeCreate | CFile::modeWrite|CFile::modeNoTruncate,&e);
	logFile.SeekToEnd();
	//Print to File
	logFile.Write(strMsg,strlen(strMsg));	
	logFile.Close ();
}//end writeCalibResultsToFile


void CLinkDataCalib::loadMostFrequentLPFromFileByDate(CString dataFolder,CList<CString,LPCSTR> *vtr_DateList,CString LPCat,CString strRCList)
{
	CString msg;
	FILE *inputFile;
	CString inputFilename;
	CString s1; //for scanning input line
	int n1=0;
	char* strInput;
	char* token;
	char seps[]=",|";
	_TCHAR *chrComment= _T("#");
	int numLP=5; //Only 4 possible LP, plus 0
	CString key_RCSS;
	int selectedLP=0;
	CString strDate;
	//For output
	CFile outputFile;
	CFileException fe;
	CString	outputFilename;
	CMap < CString, LPCSTR, vector<int>, vector<int>&>map_AMLP; //key=RC|SS, obj=vector of num of times each LP is selected
	CMap < CString, LPCSTR, vector<int>, vector<int>&>map_InterLP; //key=RC|SS, obj=vector of num of times each LP is selected
	CMap < CString, LPCSTR, vector<int>, vector<int>&>map_PMLP; //key=RC|SS, obj=vector of num of times each LP is selected
	CMap < CString, LPCSTR, vector<int>, vector<int>&>map_NightLP; //key=RC|SS, obj=vector of num of times each LP is selected


	try{
		//[1] Loop through dates tp get filename
		POSITION pos=vtr_DateList->GetHeadPosition();
		for(int d=0;d<vtr_DateList->GetCount();d++){
			strDate=vtr_DateList->GetNext(pos);
			inputFilename=dataFolder+strDate+".csv";

			//[2] Open File (Each file is 1 day of data) and read in LP data
			if ((inputFile = fopen(inputFilename, "r")) == NULL){
				msg.Format("File=%s not found",inputFilename);
				CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
			}
			else{
				msg.Format("Opening File=%s",inputFilename);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);

				while (!feof(inputFile)) //Not end of file yet
				{
					n1=-1; //reset
					fscanf(inputFile, " %[^\n]", s1 );   //Scan entire line into s1
					n1=s1.Find(chrComment);  //Don't read commented lines
//					TRACE("n1=%d Line=%s\n",n1,s1);

					if(n1<0){//[3] not commented line
						//[3] Tokenize each Line
						int ctrtoken=0; //reset
						strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
						token = strtok(strInput, seps);
						while( token != NULL ) 	// While there are tokens in "string"
						{
							if(ctrtoken==0){  //RC
								key_RCSS=token;
								
								//Check if RC is the user defined list
								int index=strRCList.Find(key_RCSS);
//								msg.Format("  key_RCSS=%s, List=%s, Index=%d",key_RCSS,strRCList, index);
//								CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMostFrequentLPFromFile",msg);
								if(index<0) break; //Don't add to CMap if not wanted RC
							}
							else if(ctrtoken==1){  //SS
								key_RCSS="RC"+key_RCSS+"|"+token; //IMPORTANT - Must have RC in front
								msg.Format("  Key=%s",key_RCSS);
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
							}
							else if(ctrtoken==2){  //AM Peak
								//check if there is previous RC|SS.  If not must init arrays
								vector <int> list_AMCtr;  //Create a new vtr for this path
								if(map_AMLP.Lookup(key_RCSS,list_AMCtr)==0){ //Not found new Key
									//Init the array to store LP count
									for(int k=0;k<numLP;k++){//numLP=5 bcos we cater for LPID=0
										list_AMCtr.push_back(0);
									}
								}
								//Depending on which LP selected, add the ctr by 1, so that we can count the most frequent LP across diff days
								selectedLP=atoi(token);
								if(selectedLP==0) ++list_AMCtr[0];
								else if(selectedLP==1) ++list_AMCtr[1];
								else if(selectedLP==2) ++list_AMCtr[2];
								else if(selectedLP==3) ++list_AMCtr[3];
								else if(selectedLP==4) ++list_AMCtr[4];
								map_AMLP.SetAt(key_RCSS,list_AMCtr); //set back to CMap
								msg.Format("  AM  :\tNumLP0=%d\tNumLP1=%d\tNumLP2=%d\tNumLP3=%d\tNumLP4=%d ",
														list_AMCtr[0],list_AMCtr[1],list_AMCtr[2],list_AMCtr[3],list_AMCtr[4]);
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
							}//end AM Peak
							else if(ctrtoken==3){  //Inter Peak
								vector <int> list_InterCtr;  //Create a new vtr for this path
								if(map_InterLP.Lookup(key_RCSS,list_InterCtr)==0){ //Not found new Key
									//Init the array to store LP count
									for(int k=0;k<numLP;k++){ 
										list_InterCtr.push_back(0);
									}
								}
								//Depending on which LP selected, add the ctr by 1
								selectedLP=atoi(token);
								if(selectedLP==0) ++list_InterCtr[0];
								else if(selectedLP==1) ++list_InterCtr[1];
								else if(selectedLP==2) ++list_InterCtr[2];
								else if(selectedLP==3) ++list_InterCtr[3];
								else if(selectedLP==4) ++list_InterCtr[4];
								map_InterLP.SetAt(key_RCSS,list_InterCtr); //set back to CMap
								msg.Format("  Inter:\tNumLP0=%d\tNumLP1=%d\tNumLP2=%d\tNumLP3=%d\tNumLP4=%d ",
														list_InterCtr[0],list_InterCtr[1],list_InterCtr[2],list_InterCtr[3],list_InterCtr[4]);
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
							}//Inter peak
							else if(ctrtoken==4){  //PM Peak
								vector <int> list_PMCtr;  //Create a new vtr for this path
								if(map_PMLP.Lookup(key_RCSS,list_PMCtr)==0){ //Not found new Key
									//Init the array to store LP count
									for(int k=0;k<numLP;k++){
										list_PMCtr.push_back(0);
									}
								}
								//Depending on which LP selected, add the ctr by 1
								selectedLP=atoi(token);
								if(selectedLP==0) ++list_PMCtr[0];
								else if(selectedLP==1) ++list_PMCtr[1];
								else if(selectedLP==2) ++list_PMCtr[2];
								else if(selectedLP==3) ++list_PMCtr[3];
								else if(selectedLP==4) ++list_PMCtr[4];
								map_PMLP.SetAt(key_RCSS,list_PMCtr); //set back to CMap
								msg.Format("  PM  :\tNumLP0=%d\tNumLP1=%d\tNumLP2=%d\tNumLP3=%d\tNumLP4=%d ",
														list_PMCtr[0],list_PMCtr[1],list_PMCtr[2],list_PMCtr[3],list_PMCtr[4]);
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
							}//PM Peak
							else if(ctrtoken==5){  //Night 
								vector <int> list_NightCtr;  //Create a new vtr for this path
								if(map_NightLP.Lookup(key_RCSS,list_NightCtr)==0){ //Not found new Key
									//Init the array to store LP count
									for(int k=0;k<numLP;k++){
										list_NightCtr.push_back(0);
									}
								}
								//Depending on which LP selected, add the ctr by 1
								selectedLP=atoi(token);
								if(selectedLP==0) ++list_NightCtr[0];
								else if(selectedLP==1) ++list_NightCtr[1];
								else if(selectedLP==2) ++list_NightCtr[2];
								else if(selectedLP==3) ++list_NightCtr[3];
								else if(selectedLP==4) ++list_NightCtr[4];
								map_NightLP.SetAt(key_RCSS,list_NightCtr); //set back to CMap
								msg.Format("  Nite:\tNumLP0=%d\tNumLP1=%d\tNumLP2=%d\tNumLP3=%d\tNumLP4=%d ",
														list_NightCtr[0],list_NightCtr[1],list_NightCtr[2],list_NightCtr[3],list_NightCtr[4]);
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
							} //Night 

							token = strtok(NULL, seps); //next token
							ctrtoken++;
						}//[4] End tokenizing line
						//Reset
						selectedLP=0;
						key_RCSS="";
						free(strInput);
					}//[3] Not a commented line

				}//End of file
				//[5] Close File
				if (fclose(inputFile) != 0)
				{
					CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadMostFrequentLPFromFileByDate","Cannot close File");
				}
				//All Size of hashtables shld be same
				msg.Format("EOF: Date=%s,  Num Of RC|SS=%d",strDate,map_AMLP.GetCount());
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
			}//[2] can open file
		}//[1] loop thru all dates (files)

		//[6] Consolidate all days, Find the most frequently selected LP for each Time Period
		vector <int> list_LPCtr; 
		int  maxIndex=0;
//		CString strLPList,tempLPList;
		//6a AM
		pos=map_AMLP.GetStartPosition();
		while(pos!=NULL){
			map_AMLP.GetNextAssoc(pos,key_RCSS,list_LPCtr);
			maxIndex=0;  //This will be the LP ID 
			for(int j=0;j<list_LPCtr.size();j++){
				if(list_LPCtr[j]>maxIndex)	maxIndex=j;
			}
			vector <int> vtrLPID;
			vtrLPID.push_back(maxIndex);
			map_MostFrequentLP.SetAt(key_RCSS,vtrLPID); //set back to CMap
			msg.Format("AM  : Key=%s, LP=%d, Size=%d",key_RCSS,maxIndex,vtrLPID.size());
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
		}//end 6a AM
		//6b Inter
		pos=map_InterLP.GetStartPosition();
		while(pos!=NULL){
			map_InterLP.GetNextAssoc(pos,key_RCSS,list_LPCtr);
			vector <int> vtrLPID;
			map_MostFrequentLP.Lookup(key_RCSS,vtrLPID); //retrieve from CMap to append
			maxIndex=0;
			for(int j=0;j<list_LPCtr.size();j++){
				if(list_LPCtr[j]>maxIndex)	maxIndex=j;
			}
			vtrLPID.push_back(maxIndex);
			map_MostFrequentLP.SetAt(key_RCSS,vtrLPID); //set back to CMap
			msg.Format("Inter  : Key=%s, LP=%d, Size=%d",key_RCSS,maxIndex,vtrLPID.size());
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
		}//end 6b Inter
		//6c PM
		pos=map_PMLP.GetStartPosition();
		while(pos!=NULL){
			map_PMLP.GetNextAssoc(pos,key_RCSS,list_LPCtr);
			vector <int> vtrLPID;
			map_MostFrequentLP.Lookup(key_RCSS,vtrLPID); //retrieve from CMap to append
			maxIndex=0;
			for(int j=0;j<list_LPCtr.size();j++){
				if(list_LPCtr[j]>maxIndex)	maxIndex=j;
			}
			vtrLPID.push_back(maxIndex);
			map_MostFrequentLP.SetAt(key_RCSS,vtrLPID); //set back to CMap
			msg.Format("PM  : Key=%s, LP=%d, Size=%d",key_RCSS,maxIndex,vtrLPID.size());
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
		}//end 6c PM
		//6d Night
		pos=map_NightLP.GetStartPosition();
		while(pos!=NULL){
			map_NightLP.GetNextAssoc(pos,key_RCSS,list_LPCtr);
			vector <int> vtrLPID;
			map_MostFrequentLP.Lookup(key_RCSS,vtrLPID); //retrieve from CMap to append
			maxIndex=0;
			for(int j=0;j<list_LPCtr.size();j++){
				if(list_LPCtr[j]>maxIndex)	maxIndex=j;
			}
			vtrLPID.push_back(maxIndex);
			map_MostFrequentLP.SetAt(key_RCSS,vtrLPID); //set back to CMap
			msg.Format("Night  : Key=%s, LP=%d, Size=%d",key_RCSS,maxIndex,vtrLPID.size());
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
		}//end 6d Night

		//[7] Run thru map_MostFrequentLP and write the most frequent LP (across all days) to File (for records)
		CString strRC,strSS;
		outputFilename=dataFolder+LPCat+".csv";
		outputFile.Open (outputFilename, CFile::modeCreate | CFile::modeWrite|CFile::modeNoTruncate,&fe);
		outputFile.SeekToEnd();
		msg.Format("\n#RC,SS,LP_AM,LP_Inter,LP_PM,LP_Night\n");
		outputFile.Write(msg,strlen(msg));	
		//Print to File
		pos=map_MostFrequentLP.GetStartPosition();
		while(pos!=NULL){
			vector <int> vtrLPID;
			map_MostFrequentLP.GetNextAssoc(pos,key_RCSS,vtrLPID);
			strInput=_strdup(LPCTSTR(key_RCSS)); //Converting from CString to char*
			strRC = strtok(strInput, seps);
			strSS = strtok(NULL, seps);
			msg.Format("%s,%s,%d,%d,%d,%d\n",strRC,strSS,vtrLPID[0],vtrLPID[1],vtrLPID[2],vtrLPID[3]);
			outputFile.Write(msg,strlen(msg));
			free(strInput);
		}//end running thru all RC and SS
		outputFile.Close ();
		msg.Format("No of RC|SS in map_MostFrequentLP=%d. Write to File:%s",map_MostFrequentLP.GetCount(),outputFilename);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadMostFrequentLPFromFileByDate",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadMostFrequentLPFromFileByDate","Unknown error");
	}

}//end loadMostFrequentLPFromFileByDate

void CLinkDataCalib::loadMostFrequentLPFromFile(CString inputFilename,CString LPCat,CString strRCList)
{
	CString msg;
	FILE *inputFile;
	CString s1; //for scanning input line
	int n1=0;
	char* strInput;
	char* token;
	char seps[]=",|";
	_TCHAR *chrComment= _T("#");
	int numLP=5; //Only 4 possible LP, plus 0
	CString key_RCSS;
	int selectedLP=0;

	try{
			//[2] Open File (Each file is 1 day of data) and read in LP data
			if ((inputFile = fopen(inputFilename, "r")) == NULL){
				msg.Format("File=%s not found",inputFilename);
				throw new exception(msg);
			}
			else{
				msg.Format("Opening File=%s",inputFilename);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMostFrequentLPFromFile",msg);

				while (!feof(inputFile)) //Not end of file yet
				{
					n1=-1; //reset
					fscanf(inputFile, " %[^\n]", s1 );   //Scan entire line into s1
					n1=s1.Find(chrComment);  //Don't read commented lines
//					TRACE("n1=%d Line=%s\n",n1,s1);

					if(n1<0){//[3] not commented line
						//[3] Tokenize each Line
						int ctrtoken=0; //reset
						strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
						token = strtok(strInput, seps);
						while( token != NULL ) 	// While there are tokens in "string"
						{
							if(ctrtoken==0){  //RC
								key_RCSS=token;
								
								//Check if RC is the user defined list
								int index=strRCList.Find(key_RCSS);
//								msg.Format("  key_RCSS=%s, List=%s, Index=%d",key_RCSS,strRCList, index);
//								CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMostFrequentLPFromFile",msg);
								if(index<0) break; //Don't add to CMap if not wanted RC
							}
							else if(ctrtoken==1){  //SS
								key_RCSS=key_RCSS+"|"+token; //IMPORTANT - Must have RC in front
								msg.Format("  Key=%s",key_RCSS);
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMostFrequentLPFromFile",msg);
							}
							else if(ctrtoken==2){  //AM Peak
								selectedLP=atoi(token);

								vector <int> vtrLPID;
								int lookup=map_MostFrequentLP.Lookup(key_RCSS,vtrLPID); 
								vtrLPID.push_back(selectedLP);
								map_MostFrequentLP.SetAt(key_RCSS,vtrLPID); //set back to CMap
							}//end AM Peak
							else if(ctrtoken==3){  //Inter Peak
								selectedLP=atoi(token);

								vector <int> vtrLPID;
								int lookup=map_MostFrequentLP.Lookup(key_RCSS,vtrLPID); 
								vtrLPID.push_back(selectedLP);
								map_MostFrequentLP.SetAt(key_RCSS,vtrLPID); //set back to CMap
							}//Inter peak
							else if(ctrtoken==4){  //PM Peak
								selectedLP=atoi(token);

								vector <int> vtrLPID;
								int lookup=map_MostFrequentLP.Lookup(key_RCSS,vtrLPID); 
								vtrLPID.push_back(selectedLP);
								map_MostFrequentLP.SetAt(key_RCSS,vtrLPID); //set back to CMap
							}//PM Peak
							else if(ctrtoken==5){  //Night 
								selectedLP=atoi(token);

								vector <int> vtrLPID;
								int lookup=map_MostFrequentLP.Lookup(key_RCSS,vtrLPID); 
								vtrLPID.push_back(selectedLP);
								map_MostFrequentLP.SetAt(key_RCSS,vtrLPID); //set back to CMap
								msg.Format("Key=%s, LPAM=%d, LPInter=%d, LPPM=%d, LPNight=%d, size=%d",
									key_RCSS,vtrLPID[0],vtrLPID[1],vtrLPID[2],vtrLPID[3],vtrLPID.size());
								CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMostFrequentLPFromFile",msg);
							} //Night 

							token = strtok(NULL, seps); //next token
							ctrtoken++;
						}//[4] End tokenizing line
						//Reset
						selectedLP=0;
						key_RCSS="";
						free(strInput);
					}//[3] Not a commented line

				}//End of file
				//[5] Close File
				if (fclose(inputFile) != 0)
				{
					CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadMostFrequentLPFromFile","Cannot close File");
				}
			}//[2] can open file
			msg.Format("No of RC|SS in map_MostFrequentLP=%d.",map_MostFrequentLP.GetCount());
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMostFrequentLPFromFile",msg);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadMostFrequentLPFromFile",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadMostFrequentLPFromFile","Unknown error");
	}

}//end loadMostFrequentLPFromFile

void CLinkDataCalib::loadSiteRegionFromDB()
{
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadSiteRegionFromDB","Called");
	CString msg; //For printing
	CString sqlQuery;
	CString strRC,strSS,key_RCSS;
	int siteID;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			sqlQuery.Format("SELECT * FROM %s ORDER BY REGION_NAME,SS_NO",
				CDBConnect::TB_REGION);
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadSiteRegionFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadSiteRegionFromDB",sqlQuery);

			_bstr_t recordvalue;  //To get values of record		

			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					recordvalue = m_pRecordset->Fields->GetItem("SITE_ID")->Value ;
					siteID=atoi((LPCSTR) recordvalue);

					recordvalue = m_pRecordset->Fields->GetItem("REGION_NAME")->Value ;
					strRC=(LPCSTR) recordvalue;

					recordvalue = m_pRecordset->Fields->GetItem("SS_NO")->Value ;
					strSS=(LPCSTR) recordvalue;

					key_RCSS.Format("%s|%s",strRC,strSS);
					vector <int> vtr_SiteID;  //Create a new vtr for this path
					map_RegionSite.Lookup(key_RCSS,vtr_SiteID);
					vtr_SiteID.push_back(siteID);

					map_RegionSite.SetAt(key_RCSS,vtr_SiteID);
					msg.Format("  key_RCSS=%s, siteID=%d",key_RCSS, siteID);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadSiteRegionFromDB",msg);
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("Problem with REGION: %s",e2.what());
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadSiteRegionFromDB",msg);
				}
				catch(...){
					msg.Format("Problem with REGION");
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadSiteRegionFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows

			msg.Format("  NumOf RC|SS in map_Region=%d",map_RegionSite.GetCount());
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadSiteRegionFromDB",msg);
			m_pRecordset->Close();
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading Region, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadSiteRegionFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading Region");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadSiteRegionFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//loadSiteRegionFromDB


void CLinkDataCalib::loadOffsetCycleLengthFromDB(CString dataFolder,CString LPCat)
{
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadOffsetCycleLengthFromDB","Called");
	CString msg; //For printing
	CString sqlQuery,sqlCriteria;
	CString strRC,strSS,key_RCSS;
	int siteID;
	char* strInput;
	char* token;
	char seps[]=",|";
	int cycleLength=CLinkDataCalib::DEF_CYCLELENGTH;

	//For output
//	CFile outputFile;
//	CFileException fe;
//	CString	outputFilename;
//	CString outmsg,outmsg1;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 

			//Print to File.  For info only
//			outputFilename=dataFolder+LPCat+".csv";
//			outputFile.Open (outputFilename, CFile::modeCreate | CFile::modeWrite|CFile::modeNoTruncate,&fe);
//			outputFile.SeekToEnd();
//			outmsg.Format("\n#RC,SS,CL_AM,CL_Inter,CL_PM,CL_Night\n");
//			outputFile.Write(outmsg,strlen(outmsg));	


			//[1] Loop thru map_MostFrequentLP
			POSITION pos=map_MostFrequentLP.GetStartPosition();
			while(pos!=NULL){
				vector <int> vtrLPID;
				map_MostFrequentLP.GetNextAssoc(pos,key_RCSS,vtrLPID);

				strInput=_strdup(LPCTSTR(key_RCSS)); //Converting from CString to char*
				strRC = strtok(strInput, seps);
				strSS = strtok(NULL, seps);
//				outmsg.Format("%s,%s,",strRC,strSS);

				//[2] Run thru 4 time periods for each SS and RC
				for(int i=0;i<4;i++){
					sqlQuery.Format("SELECT LCL_OFFSET,HCL_OFFSET FROM %s WHERE REGION_NAME='%s' and SS_NO=%s and PLAN_NO=%d",
							CDBConnect::TB_SS_OFFSET_PLAN,strRC,strSS,vtrLPID[i]);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadOffsetCycleLengthFromDB",sqlQuery);

					//[3] Execute Query
					m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
					m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

					_bstr_t recordvalue;  //To get values of record		

					while(!m_pRecordset->adoEOF) //[4] Run through rows (shld have only 1 row
					{
						try{
							if(i==0 || i==2){//AM and PM Peak
								recordvalue = m_pRecordset->Fields->GetItem("HCL_OFFSET")->Value ;
								cycleLength=atoi((LPCSTR) recordvalue);
							}
							else{//Inter and night
								recordvalue = m_pRecordset->Fields->GetItem("LCL_OFFSET")->Value ;
								cycleLength=atoi((LPCSTR) recordvalue);
							}
						}
						catch(exception &e2){ //Empty record in DB
							msg.Format("NoData for %s in SS_OFFSET_PLAN. Assume CL=%s: %s",key_RCSS,e2.what(),cycleLength);
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadOffsetCycleLengthFromDB",msg);
						}
						catch(...){
							msg.Format("NoData for %s in SS_OFFSET_PLAN. Assume CL=%s",key_RCSS,cycleLength);
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadOffsetCycleLengthFromDB",msg);
						}
						//IMPORTANT - don't put 0 value will cause app to hang
						if(cycleLength<=0){
							cycleLength=CLinkDataCalib::DEF_CYCLELENGTH;
						}
						vector <int> vtrCL;
						if(map_SSCycleLength.Lookup(key_RCSS,vtrCL)==0){//Not found
							vtrCL.push_back(cycleLength);
//							outmsg1.Format("%d",cycleLength);
						}
						else{
							vtrCL.push_back(cycleLength);
//							outmsg1.Format(",%d",cycleLength);
						}			
//						outmsg+=outmsg1; //Append the CL
						map_SSCycleLength.SetAt(key_RCSS,vtrCL);
						//Reset
						cycleLength=CLinkDataCalib::DEF_CYCLELENGTH;
//						msg.Format("  key_RCSS=%s, strCLList=%s",key_RCSS, outmsg);
//						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadOffsetCycleLengthFromDB",msg);
						m_pRecordset->MoveNext(); //Move to Next

					}//end[4]  rows
					m_pRecordset->Close();
				}//end [2] run thru time periods
//				outmsg+=_T("\n");
//				outputFile.Write(outmsg,strlen(outmsg));	
//				msg.Format("  key_RCSS=%s, strCLList=%s",key_RCSS, outmsg);
//				CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadOffsetCycleLengthFromDB",msg);
				free(strInput);

			}//end running thru all RC|SS
			//[5] Close File
//			outputFile.Close ();
//			msg.Format("  NumOf RC|SS in map_SSCycleLength=%d. Write to File:%s",map_SSCycleLength.GetCount(),outputFilename);
			msg.Format("  NumOf RC|SS in map_SSCycleLength=%d. Write to File:%s",map_SSCycleLength.GetCount());
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadOffsetCycleLengthFromDB",msg);
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading from SS_OFFSET_PLAN, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadOffsetCycleLengthFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading from SS_OFFSET_PLAN");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadOffsetCycleLengthFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//loadOffsetCycleLengthFromDB

void CLinkDataCalib::loadMasterIntersectionFromDB()
{
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMasterIntersectionFromDB","Called");
	CString msg; //For printing
	CString sqlQuery,sqlCriteria;
	CString strRC,strSS,key_RCSS;
	int siteID;
	char* strInput;
	char* token;
	char seps[]=",|";
	int ctrIfMI;
	int PP_OFFSET=0; //IMPORTANT - offset definetly 0 for MI
	int LP_OFFSET=0;
	int ssNo=0;

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 

			//[1] Loop thru map_MostFrequentLP
			POSITION pos=map_MostFrequentLP.GetStartPosition();
			while(pos!=NULL){
				vector <int> vtrLPID;
				map_MostFrequentLP.GetNextAssoc(pos,key_RCSS,vtrLPID);
				strInput=_strdup(LPCTSTR(key_RCSS)); //Converting from CString to char*
				strRC = strtok(strInput, seps);
				strSS = strtok(NULL, seps);

				//[2] Run thru 4 time periods for each SS and RC
				for(int i=0;i<4;i++){
					sqlQuery.Format("SELECT COUNT(*) FROM %s WHERE REGION_NAME='%s' and SS_NO=%s and PLAN_NO=%d and SITE_ID=0",
							CDBConnect::TB_SS_LINK_PLAN,strRC,strSS,vtrLPID[i]);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMasterIntersectionFromDB",sqlQuery);

					//[3] Execute Query
					m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
					m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

					_bstr_t recordvalue;  //To get values of record		

					while(!m_pRecordset->adoEOF) //[4] Run through rows (shld have only 1 row
					{
						try{
								recordvalue = m_pRecordset->Fields->GetItem("COUNT(*)")->Value ;
								ctrIfMI=atoi((LPCSTR) recordvalue);
///								msg.Format("key_RCSS=%s, ctrPeriod=%d, LP=%s, ctrIfMI=%d",key_RCSS, ctrPeriod,strLP,ctrIfMI);
//								CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);

									if(ctrIfMI>0){//If found record, this is a MI
										//Get all sites within this RC|SS.  All are MI
										vector <int> vtr_SiteID;  //Create a new vtr for this path
										if(map_RegionSite.Lookup(key_RCSS,vtr_SiteID)!=0){//found key
										msg.Format("key_RCSS=%s, i=%d, LP=%d, ctrIfMI=%d, NumOfSites in this RC|SS=%d",key_RCSS, i,vtrLPID[i],ctrIfMI,vtr_SiteID.size());
										CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);
										for(int j=0;j<vtr_SiteID.size();j++){//run thru all sites in this RC|SS
											siteID=vtr_SiteID[j];
											ssNo=atoi(strSS);
											CGlideSite siteobj(siteID,CSimPty::NA_NODEID,CSimPty::NA_NODEID,strRC,ssNo,PP_OFFSET,LP_OFFSET);
											if(i==0){
												vtr_MasterInt_AM.AddTail(siteobj);
												msg.Format("  key_RCSS=%s, AM MI=%d,  Size=%d",key_RCSS, siteobj.getSiteID(),vtr_MasterInt_AM.GetCount());
												CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);
											}
											else if(i==1){
												vtr_MasterInt_Inter.AddTail(siteobj);
												msg.Format("  key_RCSS=%s, Inter MI=%d,  Size=%d",key_RCSS, siteobj.getSiteID(),vtr_MasterInt_Inter.GetCount());
												CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);
											}
											else if(i==2){
												vtr_MasterInt_PM.AddTail(siteobj);
												msg.Format("  key_RCSS=%s, PM MI=%d,  Size=%d",key_RCSS, siteobj.getSiteID(),vtr_MasterInt_PM.GetCount());
												CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);
											}
											else if(i==3){
												vtr_MasterInt_Night.AddTail(siteobj);
												msg.Format("  key_RCSS=%s, Night MI=%d,  Size=%d",key_RCSS, siteobj.getSiteID(),vtr_MasterInt_Night.GetCount());
												CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);
											}
											else
												CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadMasterIntersectionFromDB","Too many time periods. Please check code");

										}//end run thru all sites in this RC|SS
									}//found key in map_RegionSIte
								}//Got count, this is a MI
						}
						catch(exception &e2){ //Empty record in DB
							msg.Format("NoData for %s in SS_LINK_PLAN: %s",key_RCSS,e2.what());
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);
						}
						catch(...){
							msg.Format("NoData for %s in SS_LINK_PLAN.",key_RCSS);
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);
						}
						m_pRecordset->MoveNext(); //Move to Next
					}//end[4]  rows
					//Reset
					ctrIfMI=0;
					m_pRecordset->Close();
				}//end [2] run thru time periods
				free(strInput);
			}//end running thru all RC|SS
			msg.Format("  vtr_MasterInt_AM=%d, vtr_MasterInt_Inter=%d,vtr_MasterInt_PM=%d,vtr_MasterInt_Night=%d",
				vtr_MasterInt_AM.GetCount(),vtr_MasterInt_Inter.GetCount(),vtr_MasterInt_PM.GetCount(),vtr_MasterInt_Inter.GetCount());
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);

		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading from SS_LINK_PLAN, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading from SS_LINK_PLAN");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadMasterIntersectionFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//loadMasterIntersectionFromDB

//Split All Veh Type into individual type using an estimated percentage
void CLinkDataCalib::splitAllVehTypeDataInDB(int repID,CTime startCTime,CTime endCTime){
	CString msg,sqlDelete1,sqlInsert1,sqlValues1;
	CString sqlDelete2,sqlInsert2,sqlValues2;
	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}
		int initime=startCTime.GetHour()*3600+startCTime.GetMinute()*60+startCTime.GetSecond();
		int endtime=endCTime.GetHour()*3600+endCTime.GetMinute()*60+endCTime.GetSecond();

		//For DETECMEA
		sqlDelete1.Format("DELETE FROM %s WHERE RID=%d AND CTYPE IN(%d,%d,%d) AND (TFROM>=%d and TTO<=%d)",
			CDBConnect::TB_DETECMEA,repID,CSimPty::VEH_CARTAXI,CSimPty::VEH_LGV,CSimPty::VEH_HGVBUS,initime,endtime);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","splitAllVehTypeDataInDB",sqlDelete1);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete1,NULL,adExecuteNoRecords);

		sqlInsert1.Format("INSERT INTO %s (RID,IDDET,NAMEDET,TFROM,TTO,CTYPE,COUNTVEH,SPEED,OCCUPANCY,DENSITY,HEADWAY,EXTERNALID) ",
			CDBConnect::TB_DETECMEA);

		//For SECSTA
		sqlDelete2.Format("DELETE FROM %s WHERE RID=%d AND CTYPE IN(%d,%d,%d) AND (TFROM>=%d and TTO<=%d)",
			CDBConnect::TB_SECTSTA,repID,CSimPty::VEH_CARTAXI,CSimPty::VEH_LGV,CSimPty::VEH_HGVBUS,initime,endtime);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","splitAllVehTypeDataInDB",sqlDelete2);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete2,NULL,adExecuteNoRecords);

		sqlInsert2.Format("INSERT INTO %s (RID,SECTID,TFROM,TTO,CTYPE,FLOW,DENSITY,SPD1,SPD2,HSPD1,HSPD2,TTIME1,TTIME2,DTIME1,DTIME2,STIME1,STIME2,NSTOPS,QMEAN,QMAX,TRAVEL,FUELC,TRAVELTIME,EXTERNALID) ",
			CDBConnect::TB_SECTSTA);

		//Loop 3 Times for 3 types
		for(int v=0;v<3;v++){
			//Copy VEH_ALL as Car+Taxi, apply a %
			if(v==0){
				sqlValues1.Format("SELECT RID,IDDET,NAMEDET,TFROM,TTO,%d,COUNTVEH*%g,SPEED,OCCUPANCY,DENSITY,HEADWAY,EXTERNALID FROM %s WHERE RID=%d AND CTYPE=%d AND (TFROM>=%d and TTO<=%d)",
					CSimPty::VEH_CARTAXI,CSimPty::RATIO_CARTAXI,CDBConnect::TB_DETECMEA,repID,CSimPty::VEH_ALL,initime,endtime);
				sqlValues2.Format("SELECT RID,SECTID,TFROM,TTO,%d,FLOW*%g,DENSITY,SPD1,SPD2,HSPD1,HSPD2,TTIME1,TTIME2,DTIME1,DTIME2,STIME1,STIME2,NSTOPS,QMEAN,QMAX,TRAVEL,FUELC,TRAVELTIME,EXTERNALID FROM %s WHERE RID=%d AND CTYPE=%d AND (TFROM>=%d and TTO<=%d)",
					CSimPty::VEH_CARTAXI,CSimPty::RATIO_CARTAXI,CDBConnect::TB_SECTSTA,repID,CSimPty::VEH_ALL,initime,endtime);
			}
			else if(v==1){
				sqlValues1.Format("SELECT RID,IDDET,NAMEDET,TFROM,TTO,%d,COUNTVEH*%g,SPEED,OCCUPANCY,DENSITY,HEADWAY,EXTERNALID FROM %s WHERE RID=%d AND CTYPE=%d AND (TFROM>=%d and TTO<=%d)",
					CSimPty::VEH_LGV,CSimPty::RATIO_LGV,CDBConnect::TB_DETECMEA,repID,CSimPty::VEH_ALL,initime,endtime);
				sqlValues2.Format("SELECT RID,SECTID,TFROM,TTO,%d,FLOW*%g,DENSITY,SPD1,SPD2,HSPD1,HSPD2,TTIME1,TTIME2,DTIME1,DTIME2,STIME1,STIME2,NSTOPS,QMEAN,QMAX,TRAVEL,FUELC,TRAVELTIME,EXTERNALID FROM %s WHERE RID=%d AND CTYPE=%d AND (TFROM>=%d and TTO<=%d)",
					CSimPty::VEH_LGV,CSimPty::RATIO_LGV,CDBConnect::TB_SECTSTA,repID,CSimPty::VEH_ALL,initime,endtime);
			}
			else if(v==2){
				sqlValues1.Format("SELECT RID,IDDET,NAMEDET,TFROM,TTO,%d,COUNTVEH*%g,SPEED,OCCUPANCY,DENSITY,HEADWAY,EXTERNALID FROM %s WHERE RID=%d AND CTYPE=%d AND (TFROM>=%d and TTO<=%d)",
					CSimPty::VEH_HGVBUS,CSimPty::RATIO_HGVBUS,CDBConnect::TB_DETECMEA,repID,CSimPty::VEH_ALL,initime,endtime);
				sqlValues2.Format("SELECT RID,SECTID,TFROM,TTO,%d,FLOW*%g,DENSITY,SPD1,SPD2,HSPD1,HSPD2,TTIME1,TTIME2,DTIME1,DTIME2,STIME1,STIME2,NSTOPS,QMEAN,QMAX,TRAVEL,FUELC,TRAVELTIME,EXTERNALID FROM %s WHERE RID=%d AND CTYPE=%d AND (TFROM>=%d and TTO<=%d)",
					CSimPty::VEH_HGVBUS,CSimPty::RATIO_HGVBUS,CDBConnect::TB_SECTSTA,repID,CSimPty::VEH_ALL,initime,endtime);
			}

			//For DETECMEA
			sqlValues1=sqlInsert1+sqlValues1;
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","splitAllVehTypeDataInDB",sqlValues1);
			m_pLiveConnection->Execute((LPCTSTR) sqlValues1,NULL,adExecuteNoRecords);

			//For SECSTA
			sqlValues2=sqlInsert2+sqlValues2;
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","splitAllVehTypeDataInDB",sqlValues2);
			m_pLiveConnection->Execute((LPCTSTR) sqlValues2,NULL,adExecuteNoRecords);

		}//run thru all veh types
	}catch(...){
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		throw;
	}
}//splitAllVehTypeDataInDB

void CLinkDataCalib::loadOffsetRelationshipsFromDB()
{
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadOffsetRelationshipsFromDB","Called");
	CString msg; //For printing
	CString sqlQuery,sqlCriteria;
	CString strRC,strSS,key_RCSS;
	//strLPList,strLP;
	CString strSubMISiteID;
	char* strInput;
	char* token;
	char seps[]=",|";
	int lpValue=0;
	int ppValue=0;
	char* strInput2;
	char* token2;
	char seps2[]=",|";

	try{
		if(m_pLiveConnection==NULL){
			m_pLiveConnection=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 

			//[1] Loop thru map_MostFrequentLP
			POSITION pos=map_MostFrequentLP.GetStartPosition();
			while(pos!=NULL){
				vector <int> vtrLPID;
				map_MostFrequentLP.GetNextAssoc(pos,key_RCSS,vtrLPID);
				strInput=_strdup(LPCTSTR(key_RCSS)); //Converting from CString to char*
				strRC = strtok(strInput, seps);
				strSS = strtok(NULL, seps);

				//[2] Run thru 4 time periods for each SS and RC
				//2a To get Sites for this RC|SS
				vector <int> vtr_SiteIDinRCSS;
				map_RegionSite.Lookup(key_RCSS,vtr_SiteIDinRCSS);
				for(int j=0;j<4;j++){
					msg.Format("RC|SS=%s, j=%d, LPNO=%d",key_RCSS,j,vtrLPID[j]);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);

					sqlQuery.Format("SELECT * FROM %s WHERE REGION_NAME='%s' and SS_NO=%s and PLAN_NO=%d and SITE_ID!=0",
							CDBConnect::TB_SS_LINK_PLAN,strRC,strSS,vtrLPID[j]);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadOffsetRelationshipsFromDB",sqlQuery);

					//[3] Execute Query To get LP Values
					m_pLiveConnection->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
					m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

					_bstr_t recordvalue;  //To get values of record		
					while(!m_pRecordset->adoEOF) //[4] Run through rows (shld have only 1 row
					{
						try{
							msg.Format("RC|SS=%s, j=%d, LPNO=%d",key_RCSS,j,vtrLPID[j]);
							CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);
							recordvalue = m_pRecordset->Fields->GetItem("SITE_ID")->Value ;
							strSubMISiteID=(LPCSTR) recordvalue;				

							if(j==0){//AM  Peak
								recordvalue = m_pRecordset->Fields->GetItem("HCL")->Value ;
								lpValue=atoi((LPCSTR) recordvalue);
							}
							else if(j==1){//Inter
								recordvalue = m_pRecordset->Fields->GetItem("LCL")->Value ;
								lpValue=atoi((LPCSTR) recordvalue);
							}
							else if(j==2){//PM Peak
								recordvalue = m_pRecordset->Fields->GetItem("HCL")->Value ;
								lpValue=atoi((LPCSTR) recordvalue);
							}
							else if(j==3){//Night
								recordvalue = m_pRecordset->Fields->GetItem("LCL")->Value ;
								lpValue=atoi((LPCSTR) recordvalue);
							}
						}
						catch(exception &e2){ //Empty record in DB
							msg.Format("NoData for %s in SS_LINK_PLAN: %s",key_RCSS,e2.what());
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);
						}
						catch(...){
							msg.Format("NoData for %s in SS_LINK_PLAN.",key_RCSS);
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);
						}
						m_pRecordset->MoveNext(); //Move to Next
					}//end[4]  rows

					if(strSubMISiteID.Compare("0")!=0 && strSubMISiteID.GetLength()>0){//Not a MI
				
						//[6] Create the object and add to CMap
						for(int s=0;s<vtr_SiteIDinRCSS.size();s++){ //Run thru all sites on this RC|SS
							int siteID=vtr_SiteIDinRCSS[s];
							//[6a] To get PP Values
							if(j==0){//AM , use HCL
								ppValue=getPPValueFromDB(siteID,vtrLPID[j],j);
								CGlideSite siteobj(siteID,CSimPty::NA_NODEID,CSimPty::NA_NODEID,strRC,atoi(strSS),ppValue,lpValue);
								vector <CGlideSite> vtr_GlideSite;
								map_LPPP_AM.Lookup(strSubMISiteID,vtr_GlideSite);
								vtr_GlideSite.push_back(siteobj);

								map_LPPP_AM.SetAt(strSubMISiteID,vtr_GlideSite);
								msg.Format("  AM SubMI=%s, RC|SS=%s, Site=%d, PPValue=%d, LPValue=%d, Size=%d",
									strSubMISiteID, key_RCSS,siteobj.getSiteID(),siteobj.getPPOffset(),siteobj.getLPOffset(),vtr_GlideSite.size());
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);
							}
							else if(j==1){//Inter , use LCL
								ppValue=getPPValueFromDB(siteID,vtrLPID[j],j);
								CGlideSite siteobj(siteID,CSimPty::NA_NODEID,CSimPty::NA_NODEID,strRC,atoi(strSS),ppValue,lpValue);
								vector <CGlideSite> vtr_GlideSite;
								map_LPPP_Inter.Lookup(strSubMISiteID,vtr_GlideSite);
								vtr_GlideSite.push_back(siteobj);

								map_LPPP_Inter.SetAt(strSubMISiteID,vtr_GlideSite);
								msg.Format("  Inter SubMI=%s, RC|SS=%s, Site=%d, PPValue=%d, LPValue=%d, Size=%d",
									strSubMISiteID, key_RCSS,siteobj.getSiteID(),siteobj.getPPOffset(),siteobj.getLPOffset(),vtr_GlideSite.size());
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);
							}
							else if(j==2){//PM , use HCL
								ppValue=getPPValueFromDB(siteID,vtrLPID[j],j);
								CGlideSite siteobj(siteID,CSimPty::NA_NODEID,CSimPty::NA_NODEID,strRC,atoi(strSS),ppValue,lpValue);
								vector <CGlideSite> vtr_GlideSite;
								map_LPPP_PM.Lookup(strSubMISiteID,vtr_GlideSite);
								vtr_GlideSite.push_back(siteobj);

								map_LPPP_PM.SetAt(strSubMISiteID,vtr_GlideSite);
								msg.Format("  PM SubMI=%s, RC|SS=%s, Site=%d, PPValue=%d, LPValue=%d, Size=%d",
									strSubMISiteID, key_RCSS,siteobj.getSiteID(),siteobj.getPPOffset(),siteobj.getLPOffset(),vtr_GlideSite.size());
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);
							}
							else{//Night
								ppValue=getPPValueFromDB(siteID,vtrLPID[j],j);
								CGlideSite siteobj(siteID,CSimPty::NA_NODEID,CSimPty::NA_NODEID,strRC,atoi(strSS),ppValue,lpValue);
								vector <CGlideSite> vtr_GlideSite;
								map_LPPP_Night.Lookup(strSubMISiteID,vtr_GlideSite);
								vtr_GlideSite.push_back(siteobj);

								map_LPPP_Night.SetAt(strSubMISiteID,vtr_GlideSite);
								msg.Format("  Night SubMI=%s, RC|SS=%s, Site=%d, PPValue=%d, LPValue=%d, Size=%d",
									strSubMISiteID, key_RCSS,siteobj.getSiteID(),siteobj.getPPOffset(),siteobj.getLPOffset(),vtr_GlideSite.size());
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);
							}
						}//end [6] loop thru all sites in RC|SS
					}//Not A MI
					//[7] Reset
					lpValue=CSimPty::NA_OFFSET;
					ppValue=CSimPty::NA_OFFSET;
					strSubMISiteID=_T("");
					m_pRecordset->Close();
				}//end [2] run thru time periods
				free(strInput);
			}//end running thru all RC|SS
			msg.Format("  Sites in map_LPPP_AM=%d, map_LPPP_Inter=%d, map_LPPP_PM=%d, map_LPPP_Night=%d",map_LPPP_AM.GetCount(),map_LPPP_Inter.GetCount(),map_LPPP_PM.GetCount(),map_LPPP_Night.GetCount());
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);

		}//if connection not null
	}
	catch(exception e){
		msg.Format("Error loading from SS_LINK_PLAN, %s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Error loading from SS_LINK_PLAN");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadOffsetRelationshipsFromDB",msg);
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw new exception(msg);
	}
}//loadOffsetRelationshipsFromDB


int CLinkDataCalib::getPPValueFromDB(int siteID,int planNo,int ctrPeriod)
{
	CString msg; //For printing
	CString sqlQuery;
	int ppValue=CSimPty::NA_OFFSET;

	try{
		if(m_pLiveConnection2==NULL){
			m_pLiveConnection2=CDBConnect::getLiveConnect();
		}

		if(m_pLiveConnection2!=NULL){
			_RecordsetPtr m_pRecordset; //to receive data
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			//[2] Format SQL
			sqlQuery.Format("SELECT LCL_OFFSET,HCL_OFFSET FROM %s WHERE SITE_ID=%d and PLAN_NO=%d",
					CDBConnect::TB_SITE_OFFSET_PLAN,siteID,planNo);
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getPPValueFromDB",sqlQuery);

			//[3] Execute Query
			m_pLiveConnection2->Execute((LPCTSTR) sqlQuery,NULL,adExecuteNoRecords);
			m_pRecordset->Open((LPCTSTR) sqlQuery,(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

			_bstr_t recordvalue;  //To get values of record		

			while(!m_pRecordset->adoEOF) //[4] Run through rows
			{
				try{
					if(ctrPeriod==0|| ctrPeriod==2) //AM and PM
						recordvalue = m_pRecordset->Fields->GetItem("HCL_OFFSET")->Value ;
					else{
						recordvalue = m_pRecordset->Fields->GetItem("LCL_OFFSET")->Value ;
					}
					ppValue=atoi((LPCSTR) recordvalue);
					msg.Format("  siteID=%d, PlanNo=%d, ppValue=%d",siteID, planNo,ppValue);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","getPPValueFromDB",msg);
				}
				catch(exception &e2){ //Empty record in DB
					msg.Format("Cannot instantiate LinkData, not using this siteID=%d: %s",siteID,e2.what());
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getPPValueFromDB",msg);
				}
				catch(...){
					msg.Format("Cannot instantiate LinkData, not using this siteID=%d",siteID);
					CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","getPPValueFromDB",msg);
				}
				m_pRecordset->MoveNext(); //Move to next row
			}//end[4]  rows

			m_pRecordset->Close();
		}//if connection not null
	}
	catch(exception e){
		msg.Format("Cannot find link length for siteID=%d %s",siteID,e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","getPPValueFromDB",msg);
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Cannot find link length for siteID=%d",siteID);
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","getPPValueFromDB",msg);
		if(m_pLiveConnection2!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection2);
		m_pLiveConnection2=NULL;
		throw new exception(msg);
	}
	return ppValue;
}//getPPValueFromDB

void CLinkDataCalib::chainAndComputeOffsetValues(CString dataFolder,CString LPCat)
{
	CString msg;
	int lookupres,lookupres2,lookupres3;
	CString strMISiteID;
	int deptSiteID;
	int rawOffsetValue,cumOffsetValue;
	CString strRCSS;
	int cycleLength;
	char *strInput;
	char* token;
	char seps[]=",";
	int  ctrMI;
	//For output
	CFile outputFile;
	CFileException fe;
	CString	outputFilename,outmsg;
	CMap < CString, LPCSTR, CGlideSite, CGlideSite&>map_tempSubMI; //key=SIteID, obj=vtr of CGlideSites

	try{
		//Run thru 4 Time Periods
		for(int t=0;t<4;t++){
			//IMPORTANT - DO NOT change filename, will affect other codes
			if(t==0) outputFilename=CSimPty::FN_OFFSET+"LP_"+LPCat+"_AMOffset.csv";
			else if(t==1) outputFilename=CSimPty::FN_OFFSET+"LP_"+LPCat+"_InterOffset.csv";
			else if(t==2) outputFilename=CSimPty::FN_OFFSET+"LP_"+LPCat+"_PMOffset.csv";
			else if(t==3) outputFilename=CSimPty::FN_OFFSET+"LP_"+LPCat+"_NightOffset.csv";
			msg.Format("## t=%d, Opening file: %s",t,outputFilename);
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","chainAndComputeOffsetValues",msg);
//			outputFile.Open (outputFilename, CFile::modeCreate | CFile::modeWrite|CFile::modeNoTruncate,&fe);
			outputFile.Open (outputFilename, CFile::modeCreate | CFile::modeWrite,&fe);
			outputFile.SeekToEnd();
			outmsg.Format("\n#RC,SS,SiteID,RawOffset,CycleLength,Offset\n");
			outputFile.Write(outmsg,strlen(outmsg));	

			//[1] Run thru AM MI (Layer0)
			POSITION pos;
			if(t==0){
				pos=vtr_MasterInt_AM.GetHeadPosition();
				ctrMI=vtr_MasterInt_AM.GetCount();
			}
			else if(t==1){
				pos=vtr_MasterInt_Inter.GetHeadPosition();
				ctrMI=vtr_MasterInt_Inter.GetCount();
			}
			else if(t==2){
				pos=vtr_MasterInt_PM.GetHeadPosition();
				ctrMI=vtr_MasterInt_PM.GetCount();
			}
			else if(t==3){
				pos=vtr_MasterInt_Night.GetHeadPosition();
				ctrMI=vtr_MasterInt_Night.GetCount();
			}

			for(int i=0;i<ctrMI;i++)
			{
				CGlideSite miSite;
				if(t==0) miSite=vtr_MasterInt_AM.GetNext(pos);
				else if(t==1) miSite=vtr_MasterInt_Inter.GetNext(pos);
				else if(t==2) miSite=vtr_MasterInt_PM.GetNext(pos);
				else if(t==3) miSite=vtr_MasterInt_Night.GetNext(pos);
				strMISiteID.Format("%d",miSite.getSiteID());
				//1a Definetly 0 for Master Intersection
				rawOffsetValue=0;
				//1b Get CL for MI
				strRCSS.Format("%s|%d",miSite.getRegionName(),miSite.getSSNo());
				vector <int> vtrCL;
				lookupres=map_SSCycleLength.Lookup(strRCSS,vtrCL);
				if(lookupres!=0){
					cycleLength=vtrCL[t]; //Get CL depending on time period
				}
				else{
					cycleLength=CLinkDataCalib::DEF_CYCLELENGTH; //Arbritary cycle length
				}//end getting CL
				cumOffsetValue=0; //Def not negative value
				msg.Format("1 RC|SS=%s, MI=%s, RawOffset=%d, CL=%d, OffsetValue=%d",strRCSS,strMISiteID,rawOffsetValue,cycleLength,cumOffsetValue);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","chainAndComputeOffsetValues",msg);

				outmsg.Format("%s,%d,%s,%d,%d,%d\n",miSite.getRegionName(),miSite.getSSNo(),strMISiteID,rawOffsetValue,cycleLength,cumOffsetValue); 
				outputFile.Write(outmsg,strlen(outmsg));	

				//[2] Find sites dept on MI 
				vector<CGlideSite> vtrDeptSiteObj;
				if(t==0) lookupres=map_LPPP_AM.Lookup(strMISiteID,vtrDeptSiteObj);
				else if(t==1) lookupres=map_LPPP_Inter.Lookup(strMISiteID,vtrDeptSiteObj);
				else if(t==2) lookupres=map_LPPP_PM.Lookup(strMISiteID,vtrDeptSiteObj);
				else if(t==3) lookupres=map_LPPP_Night.Lookup(strMISiteID,vtrDeptSiteObj);

				while(vtrDeptSiteObj.size()>0){
					//2a Run thru dept site
					for(int j=0;j<vtrDeptSiteObj.size();j++){
						CGlideSite deptSite=vtrDeptSiteObj[j];
						CString subMISiteID;
						subMISiteID.Format("%d",deptSite.getSiteID());
						rawOffsetValue=deptSite.getPPOffset()+deptSite.getLPOffset();
						//Get CL for Dept Site
						strRCSS.Format("%s|%d",deptSite.getRegionName(),deptSite.getSSNo());
						vector <int> vtrCL;
						lookupres=map_SSCycleLength.Lookup(strRCSS,vtrCL);
						if(lookupres!=0){
							cycleLength=vtrCL[t];//Get CL depending on time period
						}
						else{
							cycleLength=CLinkDataCalib::DEF_CYCLELENGTH; //Arbritary cycle length
						}//end getting CL
						cumOffsetValue=rawOffsetValue;
						if(rawOffsetValue<0){//if negative value, use CL to subtract until positive
							while(cumOffsetValue<0){
								cumOffsetValue+=cycleLength;
							}
						}//if raw offset <0					
						msg.Format("2a RC|SS=%s, DeptSite=%s, RawOffset=%d, CL=%d, Offset=%d",strRCSS,subMISiteID,rawOffsetValue,cycleLength,cumOffsetValue);
						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","chainAndComputeOffsetValues",msg);
						outmsg.Format("%s,%d,%s,%d,%d,%d\n",deptSite.getRegionName(),deptSite.getSSNo(),subMISiteID,rawOffsetValue,cycleLength,cumOffsetValue);
						outputFile.Write(outmsg,strlen(outmsg));	

						vector<CGlideSite> vtrDeptSiteObj2;
						if(t==0) lookupres2=map_LPPP_AM.Lookup(subMISiteID,vtrDeptSiteObj2); //Just to check if also a Sub MI
						else if(t==1) lookupres2=map_LPPP_Inter.Lookup(subMISiteID,vtrDeptSiteObj2); //Just to check if also a Sub MI
						else if(t==2) lookupres2=map_LPPP_PM.Lookup(subMISiteID,vtrDeptSiteObj2); //Just to check if also a Sub MI
						else if(t==3) lookupres2=map_LPPP_Night.Lookup(subMISiteID,vtrDeptSiteObj2); //Just to check if also a Sub MI
						//2b if dept site is also a MI, add to a temp CMap first
						if(lookupres2!=0){
							CGlideSite tempObj; //in case there is prev entry in map_tempSubMI
							lookupres3=map_tempSubMI.Lookup(subMISiteID,tempObj);
							if(lookupres3!=0){
								rawOffsetValue=tempObj.getPPOffset()+tempObj.getLPOffset();
								deptSite.addLPOffset(rawOffsetValue);
							}
							map_tempSubMI.SetAt(subMISiteID,deptSite);
							msg.Format("2b Add SubMISite to Map:%d, PP=%d LP=%d",deptSite.getSiteID(),deptSite.getPPOffset(),deptSite.getLPOffset());
							CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","chainAndComputeOffsetValues",msg);
						}
					}//end 2a

					vtrDeptSiteObj.clear();//Clear the vtr after loopin thru
					msg.Format("Clear vector %d, map_tempSubMI=%d",vtrDeptSiteObj.size(),map_tempSubMI.GetCount());
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","chainAndComputeOffsetValues",msg);

					//2c  Run thru Sub MI in temp CMap, move to vtrDeptSiteObj
					POSITION pos2=map_tempSubMI.GetStartPosition();
					while(pos2!=NULL){
						CGlideSite subMIObj;
						CString subMISiteID;
						map_tempSubMI.GetNextAssoc(pos2,subMISiteID,subMIObj);
						//IMPORTANT - must carry this value down to its dept sites
						rawOffsetValue=subMIObj.getPPOffset()+subMIObj.getLPOffset(); 

						vector<CGlideSite> vtrDeptSiteObj3;
						CGlideSite tempObj3;
						if(t==0) lookupres2=map_LPPP_AM.Lookup(subMISiteID,vtrDeptSiteObj3); //Just to check if also a Sub MI
						else if(t==1) lookupres2=map_LPPP_Inter.Lookup(subMISiteID,vtrDeptSiteObj3); //Just to check if also a Sub MI
						else if(t==2) lookupres2=map_LPPP_PM.Lookup(subMISiteID,vtrDeptSiteObj3); //Just to check if also a Sub MI
						else if(t==3) lookupres2=map_LPPP_Night.Lookup(subMISiteID,vtrDeptSiteObj3); //Just to check if also a Sub MI
						for(int k=0;k<vtrDeptSiteObj3.size();k++){
							tempObj3=vtrDeptSiteObj3[k];
							tempObj3.addLPOffset(rawOffsetValue);//add to the LP value			
							vtrDeptSiteObj.push_back(tempObj3);
							msg.Format("2c Add DeptSite of SubMI=%s to Vtr:%d, PP=%d LP=%d",subMISiteID,tempObj3.getSiteID(),tempObj3.getPPOffset(),tempObj3.getLPOffset());
							CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","1 chainAndComputeOffsetValues",msg);
						}					
					}//end loop thru map_tempSubMI
					map_tempSubMI.RemoveAll(); //clear after moving to vtr
				}//while there are sites in vtrDeptSiteObj
			}//end [1] run thru AM MI
			//[3] Close File
			outputFile.Close ();

		}//loop thru 4 time periods
	}
	catch(exception e){
		msg.Format("Error:%s",e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","chainAndComputeOffsetValues",msg);
		throw new exception(msg);
	}
	catch(...){
		msg.Format("Unknown Error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","chainAndComputeOffsetValues",msg);
		throw new exception(msg);
	}

}//chainAndComputeOffsetValues


void CLinkDataCalib::writeITPTLinkDataForODMatch(int replicationID,CTime startTime, CTime endTime,int dataInt,bool isWriteDetData,bool isWriteLinkData)
{
	try{
		CString msg,sqlDelete,sqlInsert,sqlValues;
		long prevLinkID;
		int prevVehType;

		if(m_pLiveConnection==NULL)
			m_pLiveConnection=CDBConnect::getLiveConnect();

		//[1] Delete this replication if any from REPLICAT
		sqlDelete.Format("DELETE FROM %s WHERE RID=%d",CDBConnect::TB_SIM_MATRIXPROFILE,replicationID);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeITPTLinkDataForODMatch",sqlDelete);
		m_pLiveConnection->Execute((LPCTSTR) sqlDelete,NULL,adExecuteNoRecords);

		//[2] Insert to REPLICAT
		CTimeSpan ts=endTime-startTime;
		int numIndex=(int)(ts.GetTotalSeconds()/dataInt);
		int indexID=1;

		//[2] Insert to SECTSTA by runnin thru all links
		POSITION pos=vtr_LinkData.GetHeadPosition();
		for(int i=0;i<vtr_LinkData.GetCount();i++)
		{
			CLinkData linkdata=vtr_LinkData.GetNext(pos);

			//IMPORTANT - OD matching definetly by veh type, no need to write ctype=0 data into this table
			if(linkdata.getVehType()!=CSimPty::VEH_ALL){
				//[3a] Summary row not required for this table
				if(i>0 && i<vtr_LinkData.GetCount() && //if Not last row & start of new Link
					(linkdata.getExternalID()!=prevLinkID || linkdata.getVehType()!=prevVehType)){ //Either new link ID or new veh Type
					indexID=1; //reset
				}
				if(indexID>numIndex){
					msg.Format("indexID=%d> Num of Index Intervals=%d.  Please check data",indexID,numIndex);
					throw new exception(msg);
				}

				//Write records for intervals of LINK data. Must be sorted in increasing time
				if(isWriteLinkData==true){
					sqlInsert.Format("INSERT INTO %s (RID,TIMEINDEX,EXTERNALID,FLOW1,FLOW2,MINFLOW,MAXFLOW,CTYPE) ",CDBConnect::TB_SIM_MATRIXPROFILE);
					sqlValues.Format("VALUES(%d,%d,%ld,%d,%g,%d,%d,%d)",
							replicationID,
							indexID,
							linkdata.getExternalID(),
							linkdata.getVolume(),
							linkdata.getVolumeDev(),
							linkdata.getVolumeMin(),
							linkdata.getVolumeMax(),
							linkdata.getVehType()
					);
					sqlInsert+=sqlValues;
					msg.Format("i=%d, SQL=%s",i,sqlInsert);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","writeITPTLinkDataForODMatch",msg);
					m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);
				
					msg.Format("i=%d, Insert Link=%ld, Ctype=%d, Vol=%d, Dev=%g, Min=%d, Max=%d",
										i,linkdata.getExternalID(),linkdata.getVehType(),
										linkdata.getVolume(),linkdata.getVolumeDev(),linkdata.getVolumeMin(),linkdata.getVolumeMax());
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeITPTLinkDataForODMatch",msg);
				}//if isWriteLinkData is true

				//Write records for intervals of DETECTOR data. 
				//IMPORTANT - Currently AIMSUN only can use RealDataSet from Detectors for adjustment
				//But data written into this table must match SIM_CURDATA (only got link data), else SSI will decrease
				if(isWriteDetData==true){
					sqlInsert.Format("INSERT INTO %s (RID,TIMEINDEX,EXTERNALID,FLOW1,FLOW2,MINFLOW,MAXFLOW,CTYPE) ",CDBConnect::TB_SIM_MATRIXPROFILE);
					sqlValues.Format("VALUES(%d,%d,'%s',%d,%g,%d,%d,%d)",
							replicationID,
							indexID,
							linkdata.getDetExtID(), //detector external ID
							linkdata.getVolume(),
							linkdata.getVolumeDev(),
							linkdata.getVolumeMin(),
							linkdata.getVolumeMax(),
							linkdata.getVehType()
					);
					sqlInsert+=sqlValues;
					msg.Format("i=%d, SQL=%s",i,sqlInsert);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","writeITPTLinkDataForODMatch",msg);
					m_pLiveConnection->Execute((LPCTSTR) sqlInsert,NULL,adExecuteNoRecords);

					msg.Format("i=%d, Insert Det=%s, Ctype=%d, Vol=%d, Dev=%g, Min=%d, Max=%d",
										i,linkdata.getDetExtID(),linkdata.getVehType(),
										linkdata.getVolume(),linkdata.getVolumeDev(),linkdata.getVolumeMin(),linkdata.getVolumeMax());
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","writeITPTLinkDataForODMatch",msg);
				}//if isWriteDetData is true

				prevLinkID=linkdata.getExternalID();
				prevVehType=linkdata.getVehType();
				++indexID;
			}//VehType=ALL, no need do
		}//end runnin thru all links		
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeITPTLinkDataForODMatch",e.what());
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","writeITPTLinkDataForODMatch","Unknown error");
		if(m_pLiveConnection!=NULL) CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
		throw;
	}
}//writeITPTLinkDataForODMatch

void CLinkDataCalib::loadCentroidCoordFromFile(CString file_PlanningCentroids)
{
	FILE *configFile;
	CString msg;
	CString s1,s2;
	char *strInput;
	char* token;
	char seps[]=",";
	_TCHAR *chrComment= _T("xi,yi");
	int n1;

	int centroidID;
	float xCoord;
	float yCoord;

	//1 Open File
	if ((configFile = fopen(file_PlanningCentroids, "r")) == NULL)
	{
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib", "loadCentroidCoordFromFile", "File not found");
	}

	//2 String Tokenize
	while (!feof(configFile)) //Not end of file yet
	{
		fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
		s2=""+s1; //Must make a copy cos Find clears the contents
		n1=s2.Find(chrComment);

		if(n1<0) { //Not a headr line
			int ctr=0;
			strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
			token = strtok(strInput, seps);
			while( token != NULL ) 	// While there are tokens in "string"
			{
				if(ctr==0) {
					centroidID=atoi(token);
				}
				else if(ctr==1) {
					xCoord=atof(token);
				}
				else if(ctr==2) {
					yCoord=atof(token);
					//formulate object
					CCentroid centroidObj(centroidID,xCoord,yCoord);
//					msg.Format(" Centroid=%d, XCoord=%g, YCoord=%g",centroidID,xCoord,yCoord);
//					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadCentroidCoordFromFile",msg);
					//Put into different matrices
					map_FromMatrixCarAm.SetAt(centroidID,centroidObj);
					map_FromMatrixLgvAm.SetAt(centroidID,centroidObj);
					map_FromMatrixHgvAm.SetAt(centroidID,centroidObj);
					map_FromMatrixCarPm.SetAt(centroidID,centroidObj);
					map_FromMatrixLgvPm.SetAt(centroidID,centroidObj);
					map_FromMatrixHgvPm.SetAt(centroidID,centroidObj);
					map_FromMatrixCarInter.SetAt(centroidID,centroidObj);
					map_FromMatrixLgvInter.SetAt(centroidID,centroidObj);
					map_FromMatrixHgvInter.SetAt(centroidID,centroidObj);
				}
				token = strtok(NULL, seps); //next token
				++ctr;
			}//while still have tokens
			free(strInput);

		}//not commented line
	}//not end of file

	//4 Close File
	if (fclose(configFile) != 0)
	{
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadCentroidCoordFromFile","Cannot close File");
	}
	msg.Format(" Num of Centroids From File=%d\n",map_FromMatrixCarAm.GetCount());
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadCentroidCoordFromFile",msg);

}//end loadCentroidCoordFromFile

void CLinkDataCalib::loadURAMapLTAZonesFromFile(CString file_URAMapLTAZones)
{
	FILE *configFile;
	CString msg;
	CString s1,s2;
	char *strInput;
	char* token;
	char seps[]=",";
//	_TCHAR *chrComment= _T("xi,yi");
//	int n1;

	CString uraZone;
	int centroidID;
	CMap <int,int,int,int>map_Temp; //key=Centroid ID, obj=Num of times mapped. Just a temp map to ensure that 1 centroid only goes to 1 ura zone
	int tmpCtr;
	int lookup;
	int firstColIndex;
	int secondColIndex;

	//1 Open File
	if ((configFile = fopen(file_URAMapLTAZones, "r")) == NULL)
	{
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib", "loadURAMapLTAZonesFromFile", "File not found");
	}

	//2 String Tokenize
	//Scan away headers
	fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
	fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
	fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
	fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
	fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
	fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
	while (!feof(configFile)) //Not end of file yet
	{
		fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
		s2=""+s1; //Must make a copy cos Find clears the contents

		//count tokens, cos got different behaviour
		int ctr=0;
		strInput=_strdup(LPCTSTR(s2)); //Converting from CString to char*
		token = strtok(strInput, seps);
		while( token != NULL ) 	// While there are tokens in "string"
		{
			token = strtok(NULL, seps); //next token
			++ctr;
		}
		if(ctr==7){
			firstColIndex=2;
			secondColIndex=3;
		}
		else if(ctr==5 || ctr==3){
			firstColIndex=0;
			secondColIndex=1;
		}
		else if(ctr==0){
		}
		else{	
			throw exception("Unknown file format");
		}

		//Tokenize 2nd time
//		n1=s2.Find(chrComment);
//		if(n1<0) { //Not a headr line
			ctr=0;
			strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
			token = strtok(strInput, seps);
			while( token != NULL ) 	// While there are tokens in "string"
			{
				if(ctr==firstColIndex) {
					uraZone=token;
				}
				if(ctr==secondColIndex) {
					centroidID=atoi(token);
					
					//The mapping is not unique,but we want to ensure 1 planning centroid ->1ura zone to avoid computation error later
					lookup=map_Temp.Lookup(centroidID,tmpCtr);
					if(lookup==0){//not found. first map
						tmpCtr=1;
						map_Temp.SetAt(centroidID,tmpCtr);

						vector<int> vtr_CentroidID;
						map_URAMapLTA.Lookup(uraZone,vtr_CentroidID);
						vtr_CentroidID.push_back(centroidID);
						map_URAMapLTA.SetAt(uraZone,vtr_CentroidID);
//						msg.Format(" URA Zone=%s, Centroid=%d, Num=%d",uraZone,centroidID,vtr_CentroidID.size());
//						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadURAMapLTAZonesFromFile",msg);
					}
					else{
						++tmpCtr;
						map_Temp.SetAt(centroidID,tmpCtr);
					}						
				}
				token = strtok(NULL, seps); //next token
				++ctr;
			}//while still have tokens
			free(strInput);

//		}//not commented line
	}//not end of file

	//4 Close File
	if (fclose(configFile) != 0)
	{
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadURAMapLTAZonesFromFile","Cannot close File");
	}
	msg.Format(" Num of URA Zones From File=%d\n",map_URAMapLTA.GetCount());
	CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadURAMapLTAZonesFromFile",msg);

}//end loadURAMapLTAZonesFromFile

void CLinkDataCalib::loadPlanningMatrixFromFile(CString matrixFolder)
{
	FILE *configFile;
	CString msg;
	CString s1,s2;
	char *strInput;
	char* token;
	char seps[]=": \t";
	CString inputFile;

	int fromCentroidID;
	int toCentroidID;
	float numTrips;
	int lookup;
	float ctrTrips;
	char *strInput2;
	char* token2;
	char seps2[]="= ";
	CString emmeID="";

	//Run thru 3 time periods and 3 vehicle types
	for(int t=1;t<=NUM_TIMEPERIODS;t++){
		for(int v=1;v<=NUM_VEHTYPES;v++){
			ctrTrips=0.0;
			if(t==1 && v==1) inputFile=matrixFolder+"Planning_CarTaxi_am.txt";
			else if(t==1 && v==2) inputFile=matrixFolder+"Planning_LGV_am.txt";
			else if(t==1 && v==3) inputFile=matrixFolder+"Planning_HGVCB_am.txt";
			else if(t==2 && v==1) inputFile=matrixFolder+"Planning_CarTaxi_inter.txt";
			else if(t==2 && v==2) inputFile=matrixFolder+"Planning_LGV_inter.txt";
			else if(t==2 && v==3) inputFile=matrixFolder+"Planning_HGVCB_inter.txt";
			else if(t==3 && v==1) inputFile=matrixFolder+"Planning_CarTaxi_pm.txt";
			else if(t==3 && v==2) inputFile=matrixFolder+"Planning_LGV_pm.txt";
			else if(t==3 && v==3) inputFile=matrixFolder+"Planning_HGVCB_pm.txt";

			//1 Open File
			if ((configFile = fopen(inputFile, "r")) == NULL)
			{
				throw exception("File not found");
			}
			else{
				msg.Format("Opened File=%s",inputFile);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadPlanningMatrixFromFile",msg);
			}

			//2 String Tokenize
			//Scan away headers
			fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
			fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
			fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
			fscanf(configFile, " %[^\n]", s1 );   //this contains emme matrix id
			int ctr2=0;
			strInput2=_strdup(LPCTSTR(s1)); //Converting from CString to char*
			token2 = strtok(strInput2, seps2);
			while( token != NULL ) 	// While there are tokens in "string"
			{
				token = strtok(NULL, seps); //next token
				if(ctr2==2) {
					emmeID=token;
//					TRACE(emmeID);  
					break;
				}
				++ctr2;
			}

			while (!feof(configFile)) //Not end of file yet
			{
				fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
				s2=""+s1; //Must make a copy cos Find clears the contents

				//count tokens, cos got different behaviour
				int ctr=0;
				strInput=_strdup(LPCTSTR(s2)); //Converting from CString to char*
				token = strtok(strInput, seps);
				while( token != NULL ) 	// While there are tokens in "string"
				{
					token = strtok(NULL, seps); //next token
					++ctr;
				}
				if(ctr==7 || ctr==5 ||ctr==3 || ctr==0){
				}
				else{	
					throw exception("Unknown file format");
				}

				//Tokenize 2nd time
		//		n1=s2.Find(chrComment);
		//		if(n1<0) { //Not a headr line
				ctr=0;
				strInput=_strdup(LPCTSTR(s1)); //Converting from CString to char*
				token = strtok(strInput, seps);
				while( token != NULL ) 	// While there are tokens in "string"
				{
					if(ctr==0) {
						fromCentroidID=atoi(token);
					}
					if(ctr==1 || ctr==3 || ctr==5) {
						toCentroidID=atoi(token);
					}
					if(ctr==2 || ctr==4 || ctr==6) {
						numTrips=atof(token);
						ctrTrips+=numTrips;

						CCentroid centroidObj;
						if(t==1 && v==1) lookup=map_FromMatrixCarAm.Lookup(fromCentroidID,centroidObj);
						else if(t==1 && v==2) lookup=map_FromMatrixLgvAm.Lookup(fromCentroidID,centroidObj);
						else if(t==1 && v==3) lookup=map_FromMatrixHgvAm.Lookup(fromCentroidID,centroidObj);
						else if(t==2 && v==1) lookup=map_FromMatrixCarInter.Lookup(fromCentroidID,centroidObj);
						else if(t==2 && v==2) lookup=map_FromMatrixLgvInter.Lookup(fromCentroidID,centroidObj);
						else if(t==2 && v==3) lookup=map_FromMatrixHgvInter.Lookup(fromCentroidID,centroidObj);
						else if(t==3 && v==1) lookup=map_FromMatrixCarPm.Lookup(fromCentroidID,centroidObj);
						else if(t==3 && v==2) lookup=map_FromMatrixLgvPm.Lookup(fromCentroidID,centroidObj);
						else if(t==3 && v==3) lookup=map_FromMatrixHgvPm.Lookup(fromCentroidID,centroidObj);
						
						if(lookup==0){//not found. first map
							msg.Format(" Unknown Centroid=%d, Please check Centroid file",fromCentroidID);
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","loadPlanningMatrixFromFile",msg);
						}
						else{//found
							centroidObj.setTripIntoMap(toCentroidID,numTrips);
							centroidObj.setEmmeMatrixID(emmeID);  //Need this later to output matrix
							
							if(t==1 && v==1) map_FromMatrixCarAm.SetAt(fromCentroidID,centroidObj);
							else if(t==1 && v==2) map_FromMatrixLgvAm.SetAt(fromCentroidID,centroidObj);
							else if(t==1 && v==3) map_FromMatrixHgvAm.SetAt(fromCentroidID,centroidObj);
							else if(t==2 && v==1) map_FromMatrixCarInter.SetAt(fromCentroidID,centroidObj);
							else if(t==2 && v==2) map_FromMatrixLgvInter.SetAt(fromCentroidID,centroidObj);
							else if(t==2 && v==3) map_FromMatrixHgvInter.SetAt(fromCentroidID,centroidObj);
							else if(t==3 && v==1) map_FromMatrixCarPm.SetAt(fromCentroidID,centroidObj);
							else if(t==3 && v==2) map_FromMatrixLgvPm.SetAt(fromCentroidID,centroidObj);
							else if(t==3 && v==3) map_FromMatrixHgvPm.SetAt(fromCentroidID,centroidObj);
							msg.Format(" From Centroid=%d, To Centroid=%d, NumTrips=%g",fromCentroidID,toCentroidID,numTrips);
							CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadPlanningMatrixFromFile",msg);
						}	
						toCentroidID=0;
						numTrips=0.0; //reset

					}
					token = strtok(NULL, seps); //next token
					++ctr;
				}//while still have tokens
				free(strInput);
	//		}//not commented line
			}//not end of file

			//4 Close File
			if (fclose(configFile) != 0)
			{
				CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","loadPlanningMatrixFromFile","Cannot close File");
			}
			msg.Format("Num of Trips in File=%g\n",ctrTrips);
			CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","loadPlanningMatrixFromFile",msg);

			//Print to check.
			POSITION pos;
			int cid=0;
			CCentroid obj;
			if(t==1 && v==1) pos=map_FromMatrixCarAm.GetStartPosition();
			if(t==1 && v==2) pos=map_FromMatrixLgvAm.GetStartPosition();
			if(t==1 && v==3) pos=map_FromMatrixHgvAm.GetStartPosition();
			while(pos!=NULL){
				if(t==1 && v==1) map_FromMatrixCarAm.GetNextAssoc(pos,cid,obj);
				if(t==1 && v==2) map_FromMatrixLgvAm.GetNextAssoc(pos,cid,obj);
				if(t==1 && v==3) map_FromMatrixHgvAm.GetNextAssoc(pos,cid,obj);
				
				float trips=0.0;
				int toCid=0;
				myMap::const_iterator i;
				for (i = obj.map_NumTrips.begin(); i != obj.map_NumTrips.end();++i)
				{ 
					toCid=i->first;
					trips=i->second;  //get object

					if(trips>0.0){
						msg.Format(" FromCentroid=%d, x=%g, y=%g.   ToCentroid(i)=%d, trips=%g",
							cid,obj.getXCoord(),obj.getYCoord(),toCid,trips);
						CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","loadPlanningMatrixFromFile",msg);
					}
				}
			}

		}//end loop thru veh types
	}///end loop thru time

}//loadPlanningMatrixFromFile

void CLinkDataCalib::filterCentroids(CString determiningPeriod,float deleteMinPcu)
{
	CString msg;
	try{
		POSITION pos;
		int fromCentroidID;
		int toCentroidID;
		int lookup1=0;
		int lookup2=0;
		int lookup3=0;
		int lookup11=0;
		float carTrips=0.0;
		float lgvTrips=0.0;
		float hgvTrips=0.0;
		float allVehTrips=0.0;

		//Always start with Car matrix
		msg.Format(" determiningPeriod=%s",determiningPeriod);
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","filterCentroids",msg);

		if(determiningPeriod=="am") pos=map_FromMatrixCarAm.GetStartPosition();
		else if(determiningPeriod=="inter") pos=map_FromMatrixCarInter.GetStartPosition();
		else if(determiningPeriod=="pm") pos=map_FromMatrixCarPm.GetStartPosition();
		else throw exception("Unknown determining period");

		while(pos!=NULL){
			CCentroid centroidAllVehFrom;  //regardless of time
			CCentroid centroidCarFrom;
			CCentroid centroidLgvFrom;
			CCentroid centroidHgvFrom;

			if(determiningPeriod=="am") {
				map_FromMatrixCarAm.GetNextAssoc(pos,fromCentroidID,centroidCarFrom);
				lookup2=map_FromMatrixLgvAm.Lookup(fromCentroidID,centroidLgvFrom);
				lookup3=map_FromMatrixHgvAm.Lookup(fromCentroidID,centroidHgvFrom);
				msg.Format("fromCentroidID=%d, lookup2=%d, lookup3=%d",fromCentroidID,lookup2,lookup3);
				CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","filterCentroids",msg);
			}
			else if(determiningPeriod=="inter") {
				map_FromMatrixCarInter.GetNextAssoc(pos,fromCentroidID,centroidCarFrom);
				lookup2=map_FromMatrixLgvInter.Lookup(fromCentroidID,centroidLgvFrom);
				lookup3=map_FromMatrixHgvInter.Lookup(fromCentroidID,centroidHgvFrom);
			}
			else if(determiningPeriod=="pm") {
				map_FromMatrixCarPm.GetNextAssoc(pos,fromCentroidID,centroidCarFrom);
				lookup2=map_FromMatrixLgvPm.Lookup(fromCentroidID,centroidLgvFrom);
				lookup3=map_FromMatrixHgvPm.Lookup(fromCentroidID,centroidHgvFrom);
			}
			centroidAllVehFrom.copyCentroid(&centroidCarFrom);  //copy the car object to all veh

			//IMPORTANT - loop thru all ToCentroids in this FromCentroid
			myMap::const_iterator i;
			for (i = centroidAllVehFrom.map_NumTrips.begin(); i != centroidAllVehFrom.map_NumTrips.end();++i){
				toCentroidID=i->first;
				carTrips=centroidCarFrom.getTripFromMap(toCentroidID);  //sure have cos we are looping from car matrix

				if(lookup2!=0) lgvTrips=centroidLgvFrom.getTripFromMap(toCentroidID);
				else lgvTrips=0.0;

				if(lookup3!=0) hgvTrips=centroidHgvFrom.getTripFromMap(toCentroidID);
				else hgvTrips=0.0;

				//Print to check
				allVehTrips=carTrips+lgvTrips+hgvTrips;
				if(allVehTrips>0.0){
					msg.Format(" 1 SumFromMatrix: FromCentroid=%d, ToCentroid=%d, Trips: car=%g, lgv=%g, hgv=%g, AllVeh=%g",
						fromCentroidID,toCentroidID,carTrips,lgvTrips,hgvTrips,allVehTrips);
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","filterCentroids",msg);
				}
				centroidAllVehFrom.setTripIntoMap(toCentroidID,allVehTrips);  //override
				map_FromMatrixAllVeh.SetAt(fromCentroidID,centroidAllVehFrom);  //set bck to Cmap

				//[2] Formulate To Matrix
				CCentroid centroidAllVehTo;
				lookup11=map_ToMatrixAllVeh.Lookup(toCentroidID,centroidAllVehTo);

				//No matter whether found or not, still must set trips
				centroidAllVehTo.setCentroidID(toCentroidID);
				centroidAllVehTo.setXCoord(0.0); //don't need this here, just arbitrarily set
				centroidAllVehTo.setYCoord(0.0);
				centroidAllVehTo.setTripIntoMap(fromCentroidID,allVehTrips);
				map_ToMatrixAllVeh.SetAt(toCentroidID,centroidAllVehTo);
				
				//Print to Check
				if(allVehTrips>0.0){
					msg.Format(" 2 FormulateToMatrix: ToCentroid=%d, FromCentroid=%d, TripsAllVeh=%g",
						toCentroidID,fromCentroidID,centroidAllVehTo.getTripFromMap(fromCentroidID));
					CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","filterCentroids",msg);
				}
			}//run thru all To Centroids in each FromCentroid		
			
		}//loop thru keys(FromCentroids) determining matrix
		msg.Format(" ## 2 Size of FromMatrixAllVeh=%d, ToMatrixAllVeh=%d",map_FromMatrixAllVeh.GetCount(),map_ToMatrixAllVeh.GetCount());
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","filterCentroids",msg);

		//[3] After looping thru everythin, then can Check Total Attraction
		POSITION pos2=map_ToMatrixAllVeh.GetStartPosition();
		CCentroid centroidAllVehTo2;
		CCentroid centroidAllVehFrom2;
		while(pos2!=NULL){
			map_ToMatrixAllVeh.GetNextAssoc(pos2,toCentroidID,centroidAllVehTo2);
			float totAttraction=centroidAllVehTo2.computeTotalTrips();

			if(totAttraction>deleteMinPcu){
				msg.Format(" 3 ToCentroid=%d, totAttraction=%g > deleteMinPcu, No need to Delete",toCentroidID,totAttraction);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","filterCentroids",msg);
			}
			else{
				msg.Format(" 3 ToCentroid=%d, totAttraction=%g < deleteMinPcu, May have to Delete",toCentroidID,totAttraction);
				CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","filterCentroids",msg);

				//[4] Double check with TotalProduction.  when this centroid is a FromCentroid
				lookup1=map_FromMatrixAllVeh.Lookup(toCentroidID,centroidAllVehFrom2);
				float totProduction=0.0;  //if unable to find , auto set the tot prdtn to 0

				if(lookup1==0){
					msg.Format("  4 FromCentroid=%d not found.  Unable to check TotPrd. Confirm Delete",toCentroidID);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","filterCentroids",msg);
				}
				else{//found centroid in FromMatrix
					totProduction=centroidAllVehFrom2.computeTotalTrips();
					if(totProduction<=deleteMinPcu) msg.Format(" 4 FromCentroid=%d, TotPrd=%g <deleteMinPcu. Confirm Delete",toCentroidID,totProduction);
					else msg.Format("  4 FromCentroid=%d, TotPrd=%g > deleteMinPcu. No need Delete",toCentroidID,totProduction);
					CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","filterCentroids",msg);
				}
				if(totProduction<=deleteMinPcu){
					list_CentroidToDelete.AddTail(centroidAllVehTo2);  //IMPORTANT - must "To "

					//IMPORTANT - must delete from Master matrices. This only removes the centroid as an Origin matrix
					map_FromMatrixAllVeh.RemoveKey(toCentroidID);
					map_ToMatrixAllVeh.RemoveKey(toCentroidID);
					map_FromMatrixCarAm.RemoveKey(toCentroidID);
					map_FromMatrixLgvAm.RemoveKey(toCentroidID);
					map_FromMatrixHgvAm.RemoveKey(toCentroidID);
					map_FromMatrixCarInter.RemoveKey(toCentroidID);
					map_FromMatrixLgvInter.RemoveKey(toCentroidID);
					map_FromMatrixHgvInter.RemoveKey(toCentroidID);
					map_FromMatrixCarPm.RemoveKey(toCentroidID);
					map_FromMatrixLgvPm.RemoveKey(toCentroidID);
					map_FromMatrixHgvPm.RemoveKey(toCentroidID);

					//Next remove the centroid as a destination
					POSITION pos;
					int centroidID=0;
					pos=map_FromMatrixAllVeh.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_FromMatrixAllVeh.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_FromMatrixAllVeh.SetAt(centroidID,centroidTemp);
					}
					pos=map_ToMatrixAllVeh.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_ToMatrixAllVeh.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_ToMatrixAllVeh.SetAt(centroidID,centroidTemp);
					}

					pos=map_FromMatrixCarAm.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_FromMatrixCarAm.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_FromMatrixCarAm.SetAt(centroidID,centroidTemp);
					}
					pos=map_FromMatrixLgvAm.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_FromMatrixLgvAm.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_FromMatrixLgvAm.SetAt(centroidID,centroidTemp);
					}
					pos=map_FromMatrixHgvAm.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_FromMatrixHgvAm.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_FromMatrixHgvAm.SetAt(centroidID,centroidTemp);
					}

					pos=map_FromMatrixCarInter.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_FromMatrixCarInter.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_FromMatrixCarInter.SetAt(centroidID,centroidTemp);
					}
					pos=map_FromMatrixLgvInter.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_FromMatrixLgvInter.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_FromMatrixLgvInter.SetAt(centroidID,centroidTemp);
					}
					pos=map_FromMatrixHgvInter.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_FromMatrixHgvInter.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_FromMatrixHgvInter.SetAt(centroidID,centroidTemp);
					}

					pos=map_FromMatrixCarPm.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_FromMatrixCarPm.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_FromMatrixCarPm.SetAt(centroidID,centroidTemp);
					}
					pos=map_FromMatrixLgvPm.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_FromMatrixLgvPm.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_FromMatrixLgvPm.SetAt(centroidID,centroidTemp);
					}
					pos=map_FromMatrixHgvPm.GetStartPosition();
					while(pos!=NULL){
						CCentroid centroidTemp;
						map_FromMatrixHgvPm.GetNextAssoc(pos,centroidID,centroidTemp);
						centroidTemp.deleteCentroidInMap(toCentroidID);
						map_FromMatrixHgvPm.SetAt(centroidID,centroidTemp);
					}

				}

			}//totalAttraction very low

		}//loop thru all veh ToMatrix
		msg.Format(" ## Num Of Centroids To Delete=%d, Size of CarAmMatrix=%d",list_CentroidToDelete.GetCount(),map_FromMatrixCarAm.GetCount());
		CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","filterCentroids",msg);


	}
	catch(exception e){
		msg.Format("Error: %s", e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","filterCentroids",msg);
		throw;
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","filterCentroids",msg);
		throw;
	}

}//end filterCentroids

void CLinkDataCalib::aggregateCentroids(CString determiningPeriod,float aggregateMinPcu)
{
	CString msg;
	try{
		CString strUraZone;
		vector<int> vtrCentroidID;
		int lookup1=0;
		int lookup2=0;
		int lookup3=0;
		int lookup4=0;
		float totZonePrdt=0.0;
		float totZoneAttr=0.0;

		//[1] loop thru URA zones, get the centroids within each URA zone
		POSITION pos=map_URAMapLTA.GetStartPosition();
		while(pos!=NULL){
			map_URAMapLTA.GetNextAssoc(pos,strUraZone,vtrCentroidID);
			totZonePrdt=0.0; //reset
			totZoneAttr=0.0;

			for(int c=0;c<vtrCentroidID.size();c++){
				int centroidID=vtrCentroidID.at(c);
				//1a Check total production for this URA zone
				CCentroid fromCentroid;
				lookup1=map_FromMatrixAllVeh.Lookup(centroidID,fromCentroid);
				if(lookup1!=0){  //found centroid
					totZonePrdt+=fromCentroid.computeTotalTrips();
				}
				//1b check total attr for this URA zone
				CCentroid toCentroid;
				lookup2=map_ToMatrixAllVeh.Lookup(centroidID,toCentroid);
				if(lookup2!=0){ //found centroid
					totZoneAttr+=toCentroid.computeTotalTrips();
				}
			}//loop thru centroids in this URA zone			
			msg.Format("strUraZone=%s, totZonePrdt=%g,  totZoneAttr=%g",strUraZone,totZonePrdt,totZoneAttr);
			CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","aggregateCentroids",msg);

			if(totZonePrdt<=aggregateMinPcu || totZoneAttr<=aggregateMinPcu){
				if(totZonePrdt<=aggregateMinPcu) msg.Format(" Aggregate strUraZone=%s bcos totZonePrdt=%g <aggregateMinPcu=%g",strUraZone,totZonePrdt,aggregateMinPcu);
				else msg.Format("  1 Aggregate strUraZone=%s bcos totZoneAttr=%g <aggregateMinPcu=%g",strUraZone,totZoneAttr,aggregateMinPcu);
				CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","aggregateCentroids",msg);
				
				//[2] Need to aggregate the trips from the rest of the centroids to 1 of the centroids(shld be first)
				for(int t=1;t<=NUM_TIMEPERIODS;t++){ //need to aggregate for all time periods & veh types
					for(int v=1;v<=NUM_VEHTYPES;v++){
						int centroidIDToAgg=0;
						int foundIndex=-1;						
						CCentroid centroidAgg;

						//2a  Finding the first centroid that can be used to aggregate trips
						for(int c=0;c<vtrCentroidID.size();c++){ //loop thru centroids in URA zone again
							centroidIDToAgg=vtrCentroidID.at(c);

							if(t==1 && v==1) lookup3=map_FromMatrixCarAm.Lookup(centroidIDToAgg,centroidAgg);
							else if(t==1 && v==2) lookup3=map_FromMatrixLgvAm.Lookup(centroidIDToAgg,centroidAgg);
							else if(t==1 && v==3) lookup3=map_FromMatrixHgvAm.Lookup(centroidIDToAgg,centroidAgg);
							else if(t==2 && v==1) lookup3=map_FromMatrixCarInter.Lookup(centroidIDToAgg,centroidAgg);
							else if(t==2 && v==2) lookup3=map_FromMatrixLgvInter.Lookup(centroidIDToAgg,centroidAgg);
							else if(t==2 && v==3) lookup3=map_FromMatrixHgvInter.Lookup(centroidIDToAgg,centroidAgg);
							else if(t==3 && v==1) lookup3=map_FromMatrixCarPm.Lookup(centroidIDToAgg,centroidAgg);
							else if(t==3 && v==2) lookup3=map_FromMatrixLgvPm.Lookup(centroidIDToAgg,centroidAgg);
							else if(t==3 && v==3) lookup3=map_FromMatrixHgvPm.Lookup(centroidIDToAgg,centroidAgg);
							//sometimes can't find bcos removed at filterCentroids already, then find next in list
							if(lookup3!=0){
								foundIndex=c;
								float currentTrips=centroidAgg.computeTotalTrips();
								msg.Format("  2 TimePeriod=%d, Veh=%d. Found Index=%d, CentroidID=%d to aggregate, currentTrips=%g",t,v,foundIndex,centroidIDToAgg,currentTrips);
								CLogger::writeLog(CLogger::TEST,"CLinkDataCalib","aggregateCentroids",msg);
								break;
							}
						}//loop thru to find first centroid						

						if(foundIndex==-1){
							msg.Format("  2 TimePeriod=%d, Veh=%d. Could not find centroid to aggregate, foundIndex=%d. Trips will be lost",t,v,foundIndex);
							CLogger::writeLog(CLogger::WARN,"CLinkDataCalib","aggregateCentroids",msg);
						}
						else{//found centroid to act as aggregate
							int centroidIDToDelete=0;
							for(int d=(foundIndex+1);d<vtrCentroidID.size();d++){  //delete the rest of centroids after centroidAgg
								centroidIDToDelete=vtrCentroidID.at(d);
								
								CCentroid centroidToDelete;
								if(t==1 && v==1) lookup4=map_FromMatrixCarAm.Lookup(centroidIDToDelete,centroidToDelete);
								else if(t==1 && v==2) lookup4=map_FromMatrixLgvAm.Lookup(centroidIDToDelete,centroidToDelete);
								else if(t==1 && v==3) lookup4=map_FromMatrixHgvAm.Lookup(centroidIDToDelete,centroidToDelete);
								else if(t==2 && v==1) lookup4=map_FromMatrixCarInter.Lookup(centroidIDToDelete,centroidToDelete);
								else if(t==2 && v==2) lookup4=map_FromMatrixLgvInter.Lookup(centroidIDToDelete,centroidToDelete);
								else if(t==2 && v==3) lookup4=map_FromMatrixHgvInter.Lookup(centroidIDToDelete,centroidToDelete);
								else if(t==3 && v==1) lookup4=map_FromMatrixCarPm.Lookup(centroidIDToDelete,centroidToDelete);
								else if(t==3 && v==2) lookup4=map_FromMatrixLgvPm.Lookup(centroidIDToDelete,centroidToDelete);
								else if(t==3 && v==3) lookup4=map_FromMatrixHgvPm.Lookup(centroidIDToDelete,centroidToDelete);
								
								if(lookup4!=0){//IMPORTANT - transfer trips ORIGINATIING from centroidToDelete to centroidAgg
									float tripsToTransfer=centroidToDelete.computeTotalTrips();
									centroidAgg.addTripsFrom(&centroidToDelete);
									centroidAgg.deleteCentroidInMap(centroidIDToDelete);  //IMPORTANT - need to erase this centroid as a destination
									float tripsTotal=centroidAgg.computeTotalTrips();
									msg.Format("   Deleting CentroidID=%d, Transfer %g trips to AggCentroid=%d, TotalTrips=%g",centroidIDToDelete,tripsToTransfer,centroidIDToAgg,tripsTotal);
									CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","aggregateCentroids",msg);


									//IMPORTANT - transfer trips DESTINATION AT centroidToDelete to centroidAgg
									POSITION pos;
									CCentroid centroidtemp;
									int cid=0;
									float tripsDes=0.0;
									if(t==1 && v==1) {
										pos=map_FromMatrixCarAm.GetStartPosition();
										while(pos!=NULL){
											map_FromMatrixCarAm.GetNextAssoc(pos,cid,centroidtemp);
											tripsDes=centroidtemp.getTripFromMap(centroidIDToDelete);
											centroidtemp.addTripIntoMap(centroidAgg.getCentroidID(),tripsDes); //Divert to centroidagg as destination
											centroidtemp.deleteCentroidInMap(centroidIDToDelete);
											map_FromMatrixCarAm.SetAt(cid,centroidtemp);
										}//end 
									}
									else if(t==1 && v==2){
										pos=map_FromMatrixLgvAm.GetStartPosition();
										while(pos!=NULL){
											map_FromMatrixLgvAm.GetNextAssoc(pos,cid,centroidtemp);
											tripsDes=centroidtemp.getTripFromMap(centroidIDToDelete);
											centroidtemp.addTripIntoMap(centroidAgg.getCentroidID(),tripsDes); //Divert to centroidagg as destination
											centroidtemp.deleteCentroidInMap(centroidIDToDelete);
											map_FromMatrixLgvAm.SetAt(cid,centroidtemp);
										}//end 
									}
									else if(t==1 && v==3){
										pos=map_FromMatrixHgvAm.GetStartPosition();
										while(pos!=NULL){
											map_FromMatrixHgvAm.GetNextAssoc(pos,cid,centroidtemp);
											tripsDes=centroidtemp.getTripFromMap(centroidIDToDelete);
											centroidtemp.addTripIntoMap(centroidAgg.getCentroidID(),tripsDes); //Divert to centroidagg as destination
											centroidtemp.deleteCentroidInMap(centroidIDToDelete);
											map_FromMatrixHgvAm.SetAt(cid,centroidtemp);
										}//end 
									}
									else if(t==2 && v==1){
										pos=map_FromMatrixCarInter.GetStartPosition();
										while(pos!=NULL){
											map_FromMatrixCarInter.GetNextAssoc(pos,cid,centroidtemp);
											tripsDes=centroidtemp.getTripFromMap(centroidIDToDelete);
											centroidtemp.addTripIntoMap(centroidAgg.getCentroidID(),tripsDes); //Divert to centroidagg as destination
											centroidtemp.deleteCentroidInMap(centroidIDToDelete);
											map_FromMatrixCarInter.SetAt(cid,centroidtemp);
										}//end 
									}
									else if(t==2 && v==2){
										pos=map_FromMatrixLgvInter.GetStartPosition();
										while(pos!=NULL){
											map_FromMatrixLgvInter.GetNextAssoc(pos,cid,centroidtemp);
											tripsDes=centroidtemp.getTripFromMap(centroidIDToDelete);
											centroidtemp.addTripIntoMap(centroidAgg.getCentroidID(),tripsDes); //Divert to centroidagg as destination
											centroidtemp.deleteCentroidInMap(centroidIDToDelete);
											map_FromMatrixLgvInter.SetAt(cid,centroidtemp);
										}//end 
									}
									else if(t==2 && v==3){
										pos=map_FromMatrixHgvInter.GetStartPosition();
										while(pos!=NULL){
											map_FromMatrixHgvInter.GetNextAssoc(pos,cid,centroidtemp);
											tripsDes=centroidtemp.getTripFromMap(centroidIDToDelete);
											centroidtemp.addTripIntoMap(centroidAgg.getCentroidID(),tripsDes); //Divert to centroidagg as destination
											centroidtemp.deleteCentroidInMap(centroidIDToDelete);
											map_FromMatrixHgvInter.SetAt(cid,centroidtemp);
										}//end 
									}
									else if(t==3 && v==1){
										pos=map_FromMatrixCarPm.GetStartPosition();
										while(pos!=NULL){
											map_FromMatrixCarPm.GetNextAssoc(pos,cid,centroidtemp);
											tripsDes=centroidtemp.getTripFromMap(centroidIDToDelete);
											centroidtemp.addTripIntoMap(centroidAgg.getCentroidID(),tripsDes); //Divert to centroidagg as destination
											centroidtemp.deleteCentroidInMap(centroidIDToDelete);
											map_FromMatrixCarPm.SetAt(cid,centroidtemp);
										}//end 
									}
									else if(t==3 && v==2){
										pos=map_FromMatrixLgvPm.GetStartPosition();
										while(pos!=NULL){
											map_FromMatrixLgvPm.GetNextAssoc(pos,cid,centroidtemp);
											tripsDes=centroidtemp.getTripFromMap(centroidIDToDelete);
											centroidtemp.addTripIntoMap(centroidAgg.getCentroidID(),tripsDes); //Divert to centroidagg as destination
											centroidtemp.deleteCentroidInMap(centroidIDToDelete);
											map_FromMatrixLgvPm.SetAt(cid,centroidtemp);
										}//end 
									}
									else if(t==3 && v==3){
										pos=map_FromMatrixHgvPm.GetStartPosition();
										while(pos!=NULL){
											map_FromMatrixHgvPm.GetNextAssoc(pos,cid,centroidtemp);
											tripsDes=centroidtemp.getTripFromMap(centroidIDToDelete);
											centroidtemp.addTripIntoMap(centroidAgg.getCentroidID(),tripsDes); //Divert to centroidagg as destination
											centroidtemp.deleteCentroidInMap(centroidIDToDelete);
											map_FromMatrixHgvPm.SetAt(cid,centroidtemp);
										}//end 
									}


								}
								//Put back  centroidAgg
								if(t==1 && v==1) map_FromMatrixCarAm.SetAt(centroidIDToAgg,centroidAgg);
								else if(t==1 && v==2) map_FromMatrixLgvAm.SetAt(centroidIDToAgg,centroidAgg);
								else if(t==1 && v==3) map_FromMatrixHgvAm.SetAt(centroidIDToAgg,centroidAgg);
								else if(t==2 && v==1) map_FromMatrixCarInter.SetAt(centroidIDToAgg,centroidAgg);
								else if(t==2 && v==2) map_FromMatrixLgvInter.SetAt(centroidIDToAgg,centroidAgg);
								else if(t==2 && v==3) map_FromMatrixHgvInter.SetAt(centroidIDToAgg,centroidAgg);
								else if(t==3 && v==1) map_FromMatrixCarPm.SetAt(centroidIDToAgg,centroidAgg);
								else if(t==3 && v==2) map_FromMatrixLgvPm.SetAt(centroidIDToAgg,centroidAgg);
								else if(t==3 && v==3) map_FromMatrixHgvPm.SetAt(centroidIDToAgg,centroidAgg);
								
								//remove the other centroid
								if(t==1 && v==1) list_CentroidToDelete.AddTail(centroidToDelete);  //only need to add once to list

								if(t==1 && v==1) map_FromMatrixCarAm.RemoveKey(centroidIDToDelete);
								else if(t==1 && v==2) map_FromMatrixLgvAm.RemoveKey(centroidIDToDelete);
								else if(t==1 && v==3) map_FromMatrixHgvAm.RemoveKey(centroidIDToDelete);
								else if(t==2 && v==1) map_FromMatrixCarInter.RemoveKey(centroidIDToDelete);
								else if(t==2 && v==2) map_FromMatrixLgvInter.RemoveKey(centroidIDToDelete);
								else if(t==2 && v==3) map_FromMatrixHgvInter.RemoveKey(centroidIDToDelete);
								else if(t==3 && v==1) map_FromMatrixCarPm.RemoveKey(centroidIDToDelete);
								else if(t==3 && v==2) map_FromMatrixLgvPm.RemoveKey(centroidIDToDelete);
								else if(t==3 && v==3) map_FromMatrixHgvPm.RemoveKey(centroidIDToDelete);
							}//loop thru centroids to delete
							msg.Format("   Finish AggCentroid=%d, TotalTrips=%g",centroidIDToAgg,centroidAgg.computeTotalTrips());
							CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","aggregateCentroids",msg);

						}//found centroid to aggregate

					}//loop thru veh
				}//loop thru time

			}//need to agg
		}//loop thru all ura zones
	}
	catch(exception e){
		msg.Format("Error: %s", e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","aggregateCentroids",msg);
		throw;
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","aggregateCentroids",msg);
		throw;
	}

}//end aggregateCentroids

void CLinkDataCalib::writeBaseCentroidsAndMatricesToFile(CString outputFolder)
{
	CFile logFile;
	CFileException e;
	CFile logFile2;
	CFileException e2;
	CString	centroidDeleteFilename,centroidAggFilename,matrixFilename;
	CString strMsg,msg;
	int fromCentroidID=0;
	CCentroid centroidObj;
	CMap < int, int, CCentroid, CCentroid&>map_CentroidsWanted; //key=centroidID, obj=CCentroid
	int lookup=0;

	try{

		//[1] Open File and write out deleted centroids
		centroidDeleteFilename=outputFolder+"Base_CentroidsToDelete.csv";
		BOOL isOpen=logFile.Open (centroidDeleteFilename, CFile::modeCreate | CFile::modeWrite,&e);
		if(isOpen==0) {
			msg.Format("Unable to open file=%s",centroidDeleteFilename);
			throw exception(msg);
		}
		logFile.SeekToEnd();
		strMsg.Format("#CentroidID,XCoord,YCoord\n");
		logFile.Write(strMsg,strlen(strMsg));	

		POSITION pos=list_CentroidToDelete.GetHeadPosition();
		while(pos!=NULL){
			CCentroid obj=list_CentroidToDelete.GetNext(pos);
			strMsg.Format("%d,%g,%g\n",obj.getCentroidID(),obj.getXCoord(),obj.getYCoord());
			logFile.Write(strMsg,strlen(strMsg));		//Print to File
		}
		logFile.Close();

		//[2] Write out Base matrices
		POSITION pos2;
		bool isPrintHeader=false;
		for(int t=1;t<=NUM_TIMEPERIODS;t++){
			for(int v=1;v<=NUM_VEHTYPES;v++){
				if(t==1 && v==1) matrixFilename=outputFolder+"Base_CarTaxi_am.txt";
				else if(t==1 && v==2) matrixFilename=outputFolder+"Base_LGV_am.txt";
				else if(t==1 && v==3) matrixFilename=outputFolder+"Base_HGVCB_am.txt";
				else if(t==2 && v==1) matrixFilename=outputFolder+"Base_CarTaxi_inter.txt";
				else if(t==2 && v==2) matrixFilename=outputFolder+"Base_LGV_inter.txt";
				else if(t==2&& v==3) matrixFilename=outputFolder+"Base_HGVCB_inter.txt";
				else if(t==3 && v==1) matrixFilename=outputFolder+"Base_CarTaxi_pm.txt";
				else if(t==3 && v==2) matrixFilename=outputFolder+"Base_LGV_pm.txt";
				else if(t==3&& v==3) matrixFilename=outputFolder+"Base_HGVCB_pm.txt";

				isOpen=logFile.Open (matrixFilename, CFile::modeCreate | CFile::modeWrite,&e);
				if(isOpen==0) {
					msg.Format("Unable to open file=%s",matrixFilename);
					throw exception(msg);
				}
				logFile.SeekToEnd();
				isPrintHeader=false; 
				strMsg.Format("c EMME/2 Module:  3.14(v9.03)  Date: 04-09-16 11:51   User: EB96/CET-Tech...wl\n");
				logFile.Write(strMsg,strlen(strMsg));					
				strMsg.Format("c Project:        Simulation Module (i-transport)\n");
				logFile.Write(strMsg,strlen(strMsg));					
				strMsg.Format("t matrices\n");
				logFile.Write(strMsg,strlen(strMsg));

				if(t==1 && v==1) pos2=map_FromMatrixCarAm.GetStartPosition();
				else if(t==1 && v==2) pos2=map_FromMatrixLgvAm.GetStartPosition();
				else if(t==1 && v==3) pos2=map_FromMatrixHgvAm.GetStartPosition();
				else if(t==2 && v==1) pos2=map_FromMatrixCarInter.GetStartPosition();
				else if(t==2 && v==2) pos2=map_FromMatrixLgvInter.GetStartPosition();
				else if(t==2 && v==3) pos2=map_FromMatrixHgvInter.GetStartPosition();
				else if(t==3 && v==1) pos2=map_FromMatrixCarPm.GetStartPosition();
				else if(t==3 && v==2) pos2=map_FromMatrixLgvPm.GetStartPosition();
				else if(t==3 && v==3) pos2=map_FromMatrixHgvPm.GetStartPosition();

				while(pos2!=NULL){
					CCentroid dummyObj;
					if(t==1 && v==1) map_FromMatrixCarAm.GetNextAssoc(pos2,fromCentroidID,centroidObj);
					else if(t==1 && v==2) map_FromMatrixLgvAm.GetNextAssoc(pos2,fromCentroidID,centroidObj);
					else if(t==1 && v==3) map_FromMatrixHgvAm.GetNextAssoc(pos2,fromCentroidID,centroidObj);
					else if(t==2 && v==1) map_FromMatrixCarInter.GetNextAssoc(pos2,fromCentroidID,centroidObj);
					else if(t==2 && v==2) map_FromMatrixLgvInter.GetNextAssoc(pos2,fromCentroidID,centroidObj);
					else if(t==2 && v==3) map_FromMatrixHgvInter.GetNextAssoc(pos2,fromCentroidID,centroidObj);
					else if(t==3 && v==1) map_FromMatrixCarPm.GetNextAssoc(pos2,fromCentroidID,centroidObj);
					else if(t==3 && v==2) map_FromMatrixLgvPm.GetNextAssoc(pos2,fromCentroidID,centroidObj);
					else if(t==3 && v==3) map_FromMatrixHgvPm.GetNextAssoc(pos2,fromCentroidID,centroidObj);
					
					if(isPrintHeader==false){
						strMsg.Format("a matrix=%s  amCaTa     0 amCar plus amTaxi \n",centroidObj.getEmmeMatrixID());
						logFile.Write(strMsg,strlen(strMsg));					
						isPrintHeader=true;
					}

					//add to dummy cmap
					lookup=map_CentroidsWanted.Lookup(fromCentroidID,dummyObj);
					if(lookup==0){//not found
						dummyObj.setCentroidID(fromCentroidID);
						dummyObj.setXCoord(centroidObj.getXCoord());
						dummyObj.setYCoord(centroidObj.getYCoord());
						map_CentroidsWanted.SetAt(fromCentroidID,dummyObj);
						msg.Format(" wanted fromCentroidID=%d",fromCentroidID);
						CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","aggregateCentroids",msg);
					}

					int toCentroidID=0;
					float trips=0.0;
					myMap::const_iterator i;
					for (i = centroidObj.map_NumTrips.begin(); i != centroidObj.map_NumTrips.end();++i)
					{ 
						toCentroidID=i->first;
						trips=i->second;  //get object

						//convert from pcu to trips
						if(v==1) trips=trips/CSimPty::PCUFACTOR_CAR;
						else if(v==2) trips=trips/CSimPty::PCUFACTOR_LGV;
						else if(v==3) trips=trips/CSimPty::PCUFACTOR_HGV;

						if(trips>0.0){  //only write those >0.0
							strMsg.Format("%d %d %g\n",fromCentroidID,toCentroidID,trips);
							logFile.Write(strMsg,strlen(strMsg));

							//add to dummy cmap
							lookup=map_CentroidsWanted.Lookup(toCentroidID,dummyObj);
							if(lookup==0){//not found
								dummyObj.setCentroidID(toCentroidID);
								dummyObj.setXCoord(centroidObj.getXCoord());
								dummyObj.setYCoord(centroidObj.getYCoord());
								map_CentroidsWanted.SetAt(toCentroidID,dummyObj);
								msg.Format(" wanted toCentroidID=%d",toCentroidID);
								CLogger::writeLog(CLogger::DBG,"CLinkDataCalib","aggregateCentroids",msg);
							}
						}
					}//end loop thru ToCentroids of this FromCentroid

				}//loop thru all FromCentroids in matrix
				logFile.Close();

			}//loop thru veh types
		}//loop thru time periods


		//[3] Write out centroids that are wanted
		centroidAggFilename=outputFolder+"Base_Centroids.csv";
		isOpen=logFile.Open (centroidAggFilename, CFile::modeCreate | CFile::modeWrite,&e);
		if(isOpen==0) {
			msg.Format("Unable to open file=%s",centroidAggFilename);
			throw exception(msg);
		}
		logFile.SeekToEnd();
		strMsg.Format("#CentroidID,XCoord,YCoord\n");
		logFile.Write(strMsg,strlen(strMsg));	

		pos2=map_CentroidsWanted.GetStartPosition();
		while(pos2!=NULL){
			map_CentroidsWanted.GetNextAssoc(pos2,fromCentroidID,centroidObj);
			strMsg.Format("%d,%g,%g\n",centroidObj.getCentroidID(),centroidObj.getXCoord(),centroidObj.getYCoord());
			logFile.Write(strMsg,strlen(strMsg));		//Print to File
		}
		logFile.Close();

	}
	catch(exception e){
		msg.Format("Error: %s", e.what());
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","aggregateCentroids",msg);
		throw;
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"CLinkDataCalib","aggregateCentroids",msg);
		throw;
	}
}//end writeCalibResultsToFile
