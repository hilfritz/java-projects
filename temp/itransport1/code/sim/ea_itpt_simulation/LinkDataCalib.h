// LinkDataCalib.h: interface for the CLinkDataCalib class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_LINKDATACALIB_H__77579D2E_85E5_4B65_BF08_66D736900D44__INCLUDED_)
#define AFX_LINKDATACALIB_H__77579D2E_85E5_4B65_BF08_66D736900D44__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "LinkData.h"
#include <vector>
#include "DetData.h"
#include "GlideSite.h"
#include "Centroid.h"

using std::vector;

/**
 * <p>Title: CLinkDataCalib/p>
 * <p>Description: Control class to do calibration tasks</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CLinkDataCalib  
{
public:
	CLinkDataCalib();
	virtual ~CLinkDataCalib();
	void clearBuffer();
	void endDBConnect();
	void writeITPTLinkDataForODMatch(int replicationID,CTime startTime,CTime endTime,int dataInt,bool isWriteDetData,bool isWriteLinkData);
	void writeITPTLinkDataToDB(int functID,int replicationID,CTime startTime,CTime endTime,int sectDataInt,int pathDataInt,int detDataInt);
	void loadTMStationMapLinkIDFromFile(CString mapFilename);
	void loadTMStationDataFromFile(CTime startTime,CTime endTime,int dataInterval,CString dataFolder);
	void loadLinkDataFromDBLinkBased(CTime startTime,CTime endTime,int dataInt);
	void dataCheckAndLoadFromAIMSUNSectSta(int repID, int sectDataInt);
	void splitAllVehTypeDataInDB(int repID,CTime startTime,CTime endTime);
	void loadMostFrequentLPFromFileByDate(CString datafolder,CList<CString,LPCSTR> *vtr_DateList,CString LPCat,CString strRCList);
	void loadMostFrequentLPFromFile(CString datafolder,CString LPCat,CString strRCList);
	void loadSiteRegionFromDB();
	void loadOffsetCycleLengthFromDB(CString datafolder,CString LPCat);
	void loadMasterIntersectionFromDB();
	void loadOffsetRelationshipsFromDB();
	void chainAndComputeOffsetValues(CString datafolder,CString LPCat);

	void writeAveResultToSectsta(CTime startTime,CTime endTime, int sectDataInt,CList<int,int> *vtr_SimRepID,CList<int,int> *vtr_RealRepID,int simResultID,int realResultID);
	void writeAveResultToDetecmea(CTime startTime,CTime endTime, int detDataInt,CList<int,int> *vtr_SimRepID,CList<int,int> *vtr_RealRepID,int simResultID,int realResultID);
	void computePairedTTestLinkBased(CTime startTime,CTime endTime, int sectDataInt,int simResultID,int realResultID);
	void computeAveRelErrDetBased(int reqID,CTime startTime,CTime endTime, int detDataInt,int simResultID,int realResultID);
	static const int FUNC_ODADJUST;
	static const int FUNC_SCALE;
	static const int FUNC_CALIB;
	static const int DEF_CYCLELENGTH; 

	//------------Path, REMOVE Later no longer used
//	void computeAveTTErrorPathBased(CTime startTime,CTime endTime, int pathDataInt,CList<int,int> *vtr_SimRepID,CList<int,int> *vtr_RealRepID);
//	void loadLinkDataFromDBPathBased(CTime startTime,CTime endTime,int dataInt);	
//	void loadODPathMapLinkIDFromFile(CList <int,int> *vtr_RealRepID, CList <int,int> *vtr_SimRepID, CString file_PopularOD);	

	//------------Filter Centroids
	void loadCentroidCoordFromFile(CString file_PlanningCentroids);
	void loadURAMapLTAZonesFromFile(CString file_URAMapLTAZones);
	void loadPlanningMatrixFromFile(CString matrixFolder);
	void filterCentroids(CString determiningPeriod,float deleteMinPcu);
	void aggregateCentroids(CString determiningPeriod,float aggregateMinPcu);
	void writeBaseCentroidsAndMatricesToFile(CString outputFolder);

private:
	static int sys_Vol;
	static float sys_Spd;
	static int sys_TravelTime;
	static _ConnectionPtr m_pLiveConnection; //IMPORTANT - due to thread must make static
	static _ConnectionPtr m_pLiveConnection2;  //IMPORTANT - due to thread must make static
	static _ConnectionPtr m_pHistConnection;  //IMPORTANT - due to thread must make static
		
	static CList <CLinkData, CLinkData&> vtr_LinkData;
	static CList <CDetData, CDetData&> vtr_DetData;
	//[1] For Storing mapping of OD Path ID to series of i-transport Link IDs. Must use vector, Cannot use CArray, CList
	//Used for Scale Factor & Calibration
	static CMap < CString, LPCSTR, vector<CLinkData>, vector<CLinkData>& > map_PathLinkID; //key=RepID|PathID, obj=Vtr of CLinkData

	//[2] For Storing mapping of TM Station to i-transport Link ID. Used for OD Adjustment
	static CMap< CString, LPCSTR, CString, CString > map_StationLinkID; //Key=stationID_Dir, obj=ExternalID|SectionID|DetectorID|Factor
	static CList<CString,CString&> vtr_SimSortedPathID; //contains Path ID in certain order, OD->Real Paths->Sim Paths
	static CList<CString,CString&> vtr_RealSortedPathID; //contains Path ID in certain order, OD->Real Paths->Sim Paths
	//[3] For Computing Offsets
	static CMap < CString, LPCSTR, vector<int>, vector<int>&>map_MostFrequentLP; //key=RC|SS, obj=vtr of LP IDs (AM,Inter,PM,Night)
	static CMap < CString, LPCSTR, vector<int>, vector<int>&>map_RegionSite; //key=RC|SS, obj=vtr of Site IDs
	static CMap < CString, LPCSTR, vector<int>, vector<int>&>map_SSCycleLength; //key=RC|SS, obj=vtr of Cycle Length(AM,Inter,PM,Night)
	static CList <CGlideSite, CGlideSite&> vtr_MasterInt_AM;
	static CList <CGlideSite, CGlideSite&> vtr_MasterInt_PM;
	static CList <CGlideSite, CGlideSite&> vtr_MasterInt_Inter;
	static CList <CGlideSite, CGlideSite&> vtr_MasterInt_Night;
	static CMap < CString, LPCSTR, vector<CGlideSite>, vector<CGlideSite>&>map_LPPP_AM; //key=SIteID, obj=vtr of Sites
	static CMap < CString, LPCSTR, vector<CGlideSite>, vector<CGlideSite>&>map_LPPP_Inter; //key=SIteID, obj=vtr of Sites
	static CMap < CString, LPCSTR, vector<CGlideSite>, vector<CGlideSite>&>map_LPPP_PM; //key=SIteID, obj=vtr of Sites
	static CMap < CString, LPCSTR, vector<CGlideSite>, vector<CGlideSite>&>map_LPPP_Night; //key=SIteID, obj=vtr of Sites

	static void writeToAIMSUNReplicat( int replicationID,CTime startTime, CTime endTime,int sectDataInt, int detDataInt);
	static void writeToAIMSUNRepscen(int replicationID,CTime startTime, CTime endTime,int sectDataInt);
	static void writeToAIMSUNRepexp(int replicationID,CTime startTime, CTime endTime,int sectDataInt);
	static void writeToAIMSUNSyssta(int replicationID,CTime startTime, CTime endTime,int sectDataInt);
	static void writeToAIMSUNSectsta(int replicationID,CTime startTime, CTime endTime,int sectDataInt);
	static void writeToAIMSUNDetecMea(int replicationID,CTime startTime, CTime endTime,int sectDataInt);
	static void  writeToAIMSUNPathsta(int replicationID,CTime startTime, CTime endTime,int pathDataInt);
	static void  writeToAIMSUNVehTypes(int replicationID);
	float getLinkLengthFromDB( long externalLinkID);
	int getNumHistIRFromDB(long externalLinkID,CTime startCTime,CTime endCTime);
	void loadFromAIMSUNSectsta(int repID, int index,int sectDataInt);
	int getPPValueFromDB(int siteID,int planNo,int ctrPeriod);
	static void writeCalibResultsToFile(const CString content);

	//------------Path, REMOVE Later no longer used
//	void getPathDefFromDB(int repID, int origin, int dest, int *pathID, int *numSect);
//	void getPathSectFromDB( int repID, int pathID, int numSect);

	//------------ Centroids
	static CMap < int, int, CCentroid, CCentroid&>map_FromMatrixCarAm; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_FromMatrixLgvAm; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_FromMatrixHgvAm; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_FromMatrixCarPm; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_FromMatrixLgvPm; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_FromMatrixHgvPm; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_FromMatrixCarInter; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_FromMatrixLgvInter; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_FromMatrixHgvInter; //key=centroidID, obj=CCentroid
	static CMap < CString, LPCSTR, vector<int>, vector<int>&>map_URAMapLTA; //key=URA zone, obj=vtr of Centroid ID
	//no need diff time
	static CMap < int, int, CCentroid, CCentroid&>map_FromMatrixAllVeh; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_ToMatrixCar; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_ToMatrixLgv; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_ToMatrixHgv; //key=centroidID, obj=CCentroid
	static CMap < int, int, CCentroid, CCentroid&>map_ToMatrixAllVeh; //key=centroidID, obj=CCentroid
	static CList <CCentroid, CCentroid&> list_CentroidToDelete;

};

#endif // !defined(AFX_LINKDATACALIB_H__77579D2E_85E5_4B65_BF08_66D736900D44__INCLUDED_)
