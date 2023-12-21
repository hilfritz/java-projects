// Simulation.h : main header file for the SIMULATION application
//

#if !defined(AFX_SIMULATION_H__EE519ABC_7736_4BFF_996B_50C81A135F70__INCLUDED_)
#define AFX_SIMULATION_H__EE519ABC_7736_4BFF_996B_50C81A135F70__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"       // main symbols
#include "CorbaSIM.h"
#include "Logger.h"
#include "SIMDevEngine.h"
#include "SIMOpeEngine.h"
#include "SIMOpeSecEngine.h"
#include "LinkDataCalib.h"
/////////////////////////////////////////////////////////////////////////////

/**
 * <p>Title: CSimulationApp/p>
 * <p>Description: Main Simulation Application, entry point for all function calls</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20051125		6.2				Sim Ho		Added launchGlideSMDataGen()
 * 20051121		6.1				Sim Ho		Added runPythonGetSiteIDToFile() & runPythonGetSectionIDToFile()
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSimulationApp : public CWinApp
{
public:
	
	CSimulationApp();

	static CSIMDevEngine *pDevEngine;
	static CSIMOpeEngine *pOpeEngine;
	static CSIMOpeSecEngine *pOpeSecEngine;
	static CLinkDataCalib *pLinkDataCalib;
	static CSimPty* pSimPty;
	static bool isMonitorAngThreadTerminated;

	static	CList<int,int> vtr_RealRepID_;
	static	CList<int,int> vtr_SimRepID_;
	static CTime dataStartTime_;
	static CTime dataEndTime_;
	static int reqID_;
	static int sectDataInt_;
	static int pathDataInt_;
	static int detDataInt_;
	static int simResultID_;
	static int realResultID_;

	void setupSimEnvironment();

	void computeCalibErrorLinkBased();
	void pretendToReloadPty();

	//---------- PAth based, but not using
//	void computeCalibErrorPathBased();
//	static void getRealLinkDataForCalibPathBased(CString file_PopularOD,CTime startTime,CTime endTime,int nRepID,
//				int nSectDataInt,int nDetDataInt,int nPathDataInt);
//	static void launchSDEForCalibPathBased(CString file_PopularOD,CString strRealRepID,CString strSimRepID,int experimentID,CTime simStartTime,
//			int durationInMin,int rangeInMeter,int pathDataInt,int realResultID,int simResultID);

	
// Added on 29-DEC-2004 by LDS	
	void getRealLinkDataFromTMFiles(CString file_StationMapLink,CString dataFolder,CTime dataStartTime,CTime dataEndTime,int nRepID,
		        int nSectDataInt,int nDetDataInt,int nPathDataInt);
//SimHo 20050111
	void getRealLinkDataFromDB(CString file_StationMapLink,CTime startTime,CTime endTime,int nRepID,
				int nSectDataInt,int nDetDataInt,int nPathDataInt,int nODAdjustRepID);
	void launchSDEForCalibLinkBased(CString file_StationMapLink,CString strRealRepID,CString strSimRepID,CString exptIDList,CTime simStartTime,
			int durationInMin,int rangeInMeter,int detDataInt,int sectDataInt,int realResultID,int simResultID,CString strODList,CString strZoneList);
//SimHo 20050223
	void computeOffsetFromDB(CString datafolder,CString datelist,CString LPCat,CString outputFolder,CString rcList);

	void getVtrIPAction(CString eqtType,CList<CIPAction,CIPAction&> *vtr_IPAction);
	void insertSimActionValueToDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction);
	void deleteSimActionValueFromDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction);

	void getVtrIPActionMap(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtr_IPActionMap);
	void insertSimActionMapToDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtr_IPActionMap);
	void deleteSimActionMapFromDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtr_IPActionMap);

	void filterCentroidAndMatrices(CString file_PlanningCentroids,CString file_URAMapLTAZones,CString matrixFolder,CString determiningPeriod,float deleteMinPcu,float aggregateMinPcu,CString outputFolder);
	void setSignalControlPlanToAIMSUN(CString newNetwork,CString m_SPFilename,CString m_CPID_Am,CString m_CPID_Inter,CString m_CPID_Pm,CString m_CPID_Night);
	void updateSimNetwork(CString newNetwork,CString m_CPID, CString m_ListZoneAtt) ;
	void finishGenerateSPFiles();
	void pauseAndRestartEngineForPwdChg();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSimulationApp)
	public:
	virtual BOOL InitInstance();
	virtual int ExitInstance();
	//}}AFX_VIRTUAL

// Implementation
	//{{AFX_MSG(CSimulationApp)
	afx_msg void OnAppAbout();
	afx_msg void OnRunCalib();
	afx_msg void OnDataForOD();
	afx_msg void OnDataForCalib();
	afx_msg void OnExit();
	afx_msg void OnGetoffset();
	afx_msg void OnReloadpty();
	afx_msg void OnChgPwd();
	afx_msg void OnOpeUpdateNetwork();
	afx_msg void OnOperationAddvmsactionIrtype();
	afx_msg void OnOperationAddvmsactionIrvisibility();
	afx_msg void OnOperationAddvmsactionLus();
	afx_msg void OnOperationAddvmsactionTed();
	afx_msg void OnOperationAddvmsactionTtd();
	afx_msg void OnDevelopmentAddvmsactionIrtype();
	afx_msg void OnDevelopmentAddvmsactionIrvisibility();
	afx_msg void OnDevelopmentAddvmsactionLus();
	afx_msg void OnDevelopmentAddvmsactionTed();
	afx_msg void OnDevelopmentAddvmsactionTtd();
	afx_msg void OnDevelopmentAddvmsactionTid();
	afx_msg void OnDevelopmentAddvmsactionTmd();
	afx_msg void OnOperationAddvmsactionTid();
	afx_msg void OnOperationAddvmsactionTmd();
	afx_msg void OnDevelopmentGetvmsassoclinks();
	afx_msg void OnDevelopmentEditvmsactionmapLus();
	afx_msg void OnDevelopmentEditvmsactionmapTed();
	afx_msg void OnDevelopmentEditvmsactionmapTid();
	afx_msg void OnDevelopmentEditvmsactionmapTmd();
	afx_msg void OnDevelopmentEditvmsactionmapTtd();
	afx_msg void OnOperationEditvmsactionmapLus();
	afx_msg void OnOperationEditvmsactionmapTed();
	afx_msg void OnOperationEditvmsactionmapTid();
	afx_msg void OnOperationEditvmsactionmapTmd();
	afx_msg void OnOperationEditvmsactionmapTtd();
	afx_msg void OnDevtFilterCentroids();
	afx_msg void OnDevelopmentUpdatenetwork();
	afx_msg void OnGenLPFiles();
	afx_msg void OnDevtSetSignalControlPlans();
	afx_msg void OnOpeCollecthistoricalspdata();
	afx_msg void OnOpeGenerateSPFiles();
	afx_msg void OnDevtEditvmsactionAvms();
	afx_msg void OnDevtEditvmsactionEvms();
	afx_msg void OnDevtEditvmsactionTvms();
	afx_msg void OnDevtEditvmsactionVsl();
	afx_msg void OnDevtEditvmsactionKpetid();
	afx_msg void OnDevtEditvmsMapAvmskpe();
	afx_msg void OnDevtEditvmsMapEvmskpe();
	afx_msg void OnDevtEditvmsMapTidkpe();
	afx_msg void OnDevtEditvmsMapTvmskpe();
	afx_msg void OnDevtEditvmsMapVslkpe();
	afx_msg void OnOpeEditvmsactionAvmskpe();
	afx_msg void OnOpeEditvmsactionEvmskpe();
	afx_msg void OnOpeEditvmsactionTidkpe();
	afx_msg void OnOpeEditvmsactionTvmskpe();
	afx_msg void OnOpeEditvmsactionVslkpe();
	afx_msg void OnOpeEditvmsMapAvmskpe();
	afx_msg void OnOpeEditvmsMapEvmskpe();
	afx_msg void OnOpeEditvmsMapTidkpe();
	afx_msg void OnOpeEditvmsMapTvmskpe();
	afx_msg void OnOpeEditvmsMapVslkpe();
	afx_msg void OnDevtEditvmsassoclinksTfskpe();
	afx_msg void OnDevtEditvmsassoclinksBarrierkpe();
	afx_msg void OnDevtEditvmsassoclinksTledkpe();
	afx_msg void OnDevtEditvmsactionTledkpe();
	afx_msg void OnDevtEditvmsactionTfskpe();
	afx_msg void OnDevtEditvmsactionBarrierkpe();
	afx_msg void OnDevtEditvmsassoclinksLuskpe();
	afx_msg void OnDevtEditvmsactionLuskpe();
	//}}AFX_MSG

private:
	BOOL m_bATLInited;
	BOOL InitATL();
	DECLARE_MESSAGE_MAP()

	void launchSIMDevEngine();
	void launchSIMOpeEngine();
	void launchSIMOpeSecEngine();
	BOOL launchSecureFTPApplication();
	BOOL launchGetVMSAssocLinks();
	BOOL runPythonGetSectIDToFile();
	BOOL runPythonGetSiteIDToFile();
	BOOL runPythonSetSignalControlPlan();
	BOOL launchGlideSMDataGen();
	BOOL runPythonSaveNetworkToFolder();

	static BOOL startAngServerAtSSS();
	static bool startMonitorAngServerThread();
	static UINT thread_MonitorAngServer(LPVOID pParameter);


};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SIMULATION_H__EE519ABC_7736_4BFF_996B_50C81A135F70__INCLUDED_)
