// EngineControl.h: interface for the CEngineControl class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_ENGINECONTROL_H__AEF9DCB9_ACDD_4E88_AF04_EB5C6E53DFB2__INCLUDED_)
#define AFX_ENGINECONTROL_H__AEF9DCB9_ACDD_4E88_AF04_EB5C6E53DFB2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "SimPty.h"
#include "SimRequest.h"
#include "SimIR.h"
#include "SimIP.h"
#include "IPAction.h" 
#include "GlideSite.h" 
#include "ErpZone.h"
#include "IPActionMap.h" 


#include <afxtempl.h>
#include <afxsock.h> 
#include <vector>
#include "LinkData.h" 
#include <direct.h>  //for _getcwd
#include <stdlib.h> //for _getcwd
#include <stdio.h> //for _getcwd

using std::vector;



/**
 * <p>Title: CEngineControl/p>
 * <p>Description: Control Class used by Operation and Development Engines</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20051118		6.1				Sim Ho		Added clearIRBuffer() & clearIPBuffer() for SDE
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CEngineControl  
{
public:
	CEngineControl();
	virtual ~CEngineControl();
	//For python to read
	bool addIRToQueue(CString reqType,CSimIR* simir);
	bool addIPToQueue(CString reqType,CSimIP* simip);
	void loadGlideSiteFromFile();
	void loadSiteRegionFromDB();
	void loadOffsetFromFile();
	void loadSitePlanStatusFromDB(int dayCatHr);
	void loadSitePlanStatusFromFile();
	void loadSiteSplitPlanFromDB(CGlideSite* siteObj,int spNo);
	void loadSimActionMapFromDB();
	void loadSimActionValueFromDB();
	void loadSimErpLocFromDB();
	void loadErpRateFromDB();
	void clearBuffers();
	void clearIRBuffer();
	void clearIPBuffer();
	bool updateIRIPQueueWhenIRFinish(long IRID);
	void loadEwayKmLinkMappingFromDB();
	void insertMatrixCurDataToDB(int timeIndex); //for ODMatch
	void loadLinkIDForODMatchFromFile(CString mapFilename);//for ODMatch
	void loadHistLinkDataFromDB(CTime startCTime,CTime endCTime);//for ODMatch

	int getNumOfIR();
	int getNumOfIP();
	void loadIRFromDB();
	void loadIPFromDB();
	void endDBConnect();
	void startDBConnect();
	void writeSimInputToFile(CSimRequest* simRequest);
	static void deriveIRLinkChainage(long downstreamlink,long upstreamlink,float distToUpnode,CSimIR* simir);
	int deriveCatAndHourOfDay(CTime startCTime);

	void deleteSimActionValueFromDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction);
	void insertSimActionValueToDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction);
	static CMap < CString, LPCSTR, vector<CIPAction>, vector<CIPAction>&>map_SimActionValue; //key=EqtType, obj=vtr of CIPAction
	static CMap < CString, LPCSTR, CIPActionMap, CIPActionMap&>map_SimActionMap; //key=EqtID|LocType|LocCode|Dir|Rd, obj=CIPActionMap
	
	void deleteSimActionMapFromDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap);
	void insertSimActionMapToDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap);

	void writeNetworkUpdateInputToFile(CSimRequest* simRequest,CString method,CString newNetworkName,CString m_ListZoneAtt,CString controlPlanID);
	void writeHistoricalSPFilesBySite();
	void writeHistoricalLPFilesByRCSS();
	//KPE
	void loadAndConvertKPEEquipmentStatusFromDB(CTime curTime);
	//To keep a similar structure, KPE eqt status also packed into an IP
	//Also in stages of update
	static CMap < long,long,vector<CSimIP>, vector<CSimIP>& >map_KPEIP; //key=IRID, obj=vtr of SimIP withCIPCmd (Eqt Status stored as IP Cmd)


	void writeMonitorFile();
	int fileDelete();


private:
	static _ConnectionPtr m_pLiveConnection; //IMPORTANT - make static bcos of thread process
	static _ConnectionPtr m_pLiveConnection2; //IMPORTANT - make static bcos of thread process
	static _ConnectionPtr m_pHistConnection; //IMPORTANT - make static bcos of thread process
	static _ConnectionPtr m_pHistConnection2; //IMPORTANT - make static bcos of thread process
	static CMap < CString, LPCSTR, CGlideSite, CGlideSite&>map_GlideSite; //key=SIteID, obj=CGlideSIte
	static CMap < CString, LPCSTR, CGlideSite, CGlideSite&>map_HistGlideSite; //key=SIteID, obj=CGlideSIte
	static CMap < CString, LPCSTR, vector<long>, vector<long>&>map_SimErpLoc; //key=ZoneID, obj=vtr of LinkID
	static CMap < CString, LPCSTR,vector<CErpZone>, vector<CErpZone>&>map_SimErpRates; //key=startTimeInSec|EndTimeInSec, obj=vtr of CErpZone
	static CMap <long,long,vector<CSimIR>, vector<CSimIR>& > sim_IRQueue;  //Key=IRID, obj=vtr of CSimIR (progressive)
	static CMap <long,long,vector<CSimIP>, vector<CSimIP>& > sim_IPQueue;  //Key=IRID, obj=vtr of CSimIP (progressive)
	static CMap < CString, LPCSTR,vector<CLinkData>, vector<CLinkData>&>map_EwayLinkMap; //key=Rd|Dir, obj=vtr of CLinKData
	static CMap< long,long, CLinkData,CLinkData& > map_LinkData; //Key=linkID, obj=CLinkData
	
	void writeReqToInputFile(CFile* inputFile,CSimRequest* simRequest);
	void writeSignalToInputFile(CFile* inputFile,CSimRequest* simRequest);
	void writeERPToInputFile(CFile* inputFile,CSimRequest* simRequest);
	void writeIPToInputFile(CFile* inputFile,CSimRequest* simRequest);
	void writeIRToInputFile(CFile* inputFile,CSimRequest* simRequest);

	void convertIPCmdsToActions(CSimIP *simIP);
	void convertIRToActions(CSimIR *simIR);
	int getIRLastVeriState(long keyIRID);
	CTime convertCStringToCTime(CString strDatetime);
	CString printCtime(CTime ctime, int printCode);

	void processSignalPhaseTiming(CGlideSite* siteObj,int cycleLength);
	float getLinkLengthFromDB(long externalID);
	void loadKPEEqtStatusFromDB(CSimIP* simip,CString eqtType);
	CString deriveEqtTypeBasedOnEqtID(CString eqtID);
	void convertKPEEqtStatusToActions(CSimIP* simip);
	CString getNextEntExiDescFromDB(CString ewayName, int dir, float refPt);

};

#endif // !defined(AFX_ENGINECONTROL_H__AEF9DCB9_ACDD_4E88_AF04_EB5C6E53DFB2__INCLUDED_)
