// SIMOpeEngine.h: interface for the CSIMOpeEngine class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_SIMOPEENGINE_H__F6B39311_36B3_4897_B6FC_599FB567B6A5__INCLUDED_)
#define AFX_SIMOPEENGINE_H__F6B39311_36B3_4897_B6FC_599FB567B6A5__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "SimIR.h"
#include "SimIP.h"
#include "IPAction.h" 
#include <afxtempl.h>
#include <afxsock.h> 
#include "SocketServer.h" 
#include "SocketReceiver.h" 
#include "SocketClient.h" 
#include "GlideSite.h" 
#include <vector>
#include "LinkData.h" 
#include "EngineControl.h" 

using std::vector;

/**
 * <p>Title: CSIMOpeEngine/p>
 * <p>Description: Primary Operation Engine which handles data from DEM and performs traffic predition</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20051213		6.2				Sim Ho		Added startSubGenerateSPFileThread() for historical SP analysis
 * 20051121		6.1				Sim Ho		Added writeNetworkUpdateInputToFile() 
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSIMOpeEngine  
{
public:
	CSIMOpeEngine();
	virtual ~CSIMOpeEngine();
	static CCorbaSIM corbaSIM;
	void initBuffer();
	static bool pauseEngine(int reason);
	static void restartEngine(int reason);
	void terminateEngine(int reason);
	bool addIRToQueue(CSimIR simir);
	bool addIPToQueue(CSimIP simip);
	bool updateIRIPQueueWhenIRFinish(long IRID);
	static bool startCorba();
	static bool stopCorba();

	//---------  Socket stuff but socket no longer used
	static CMap <int,int,CSocketReceiver,CSocketReceiver&> socketMap;
	//METHOD 2: blocking within main thread
//	void stopTimerProcess();
//	static void sendInputDataToAIMSUN(CSocketReceiver *sockRecv);
	//METHOD 1: blocking within CSocketServer and CSocketReceiver 
	static void sendInputDataToAIMSUN();
//	static void formatAndSendSockMsgSignal();
//	static void formatAndSendSockMsgERP();
//	static void formatAndSendSockMsgReq();
//	static void formatSockMsgIR(CList <CString,LPCSTR>*list_IRBuffer);
//	static void formatSockMsgIP(CList <CString,LPCSTR>*list_IPBuffer);

	static BOOL connectToODMatcher();
	static void sendInitToODMatcher();
	static	void sendCacheToODMatcher(int vehtype,CString weather,CString season);
	static int sendMatchToODMatcher(CString weather,CString season);
	static void sendKillToODMatcher();
	static void processResultsFromODMatcher(CString receivedMsg);
	static BOOL startODMatcher(); //Start ang exe application
	static CSocketClient sockClientOPEForODM; //Socket Client to send OD Match requests and receive best matched OD ID from AIMSUN OD Matcher


	//New Design. Use sockets to communicate btw PSS and SSS
	static BOOL connectToSSSSocketServer();
	static void sendJobStartToOSESockServer();
	static void processJobCompleteFromSSS(CString receivedMsg);
	static BOOL connectToSSSSocketServerForReload();
	static void sendReloadDailyToOSESockServer();

	void getVtrIPAction(CString eqtType,CList<CIPAction,CIPAction&> *vtr_IPAction);
	void deleteSimActionValueFromDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction);
	void insertSimActionValueToDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction);

	void getVtrIPActionMap(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtr_IPActionMap);
	void deleteSimActionMapFromDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap);
	void insertSimActionMapToDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap);

	static int getCurCtrRunPSS();
	static int getCurCtrRunSSS();

	void writeNetworkUpdateInputToFile(CString method, CString newNetworkName, CString m_ListZoneAtt,int dayCat, CString controlPlanID);
	static bool startSubGenerateSPFileThread();
	static UINT thread_SubGenerateSPFileProcess(LPVOID pParameter); //MUST be static bcos AfxBeginThread

private:
	static CSimRequest simRequest;//Global var to store req param
	static CEngineControl* pEngineControl;

	//METHOD 1:  Main Thread
	bool startMainThread();
	static UINT thread_MainProcess(LPVOID pParameter); //MUST be static bcos AfxBeginThread
	static bool startSubPSSThread();
	static UINT thread_SubPSSProcess(LPVOID pParameter); //MUST be static bcos AfxBeginThread
	static bool startSubSSSThread();
	static UINT thread_SubSSSProcess(LPVOID pParameter); //MUST be static bcos AfxBeginThread
	static bool startSubSSSThreadToReloadDaily();
	static UINT thread_SubSSSReloadDailyProcess(LPVOID pParameter);

	//METHOD 2: For Timer
//	void startTimerProcess();
//	static VOID CALLBACK MyTimerProc(HWND hwnd, UINT uMsg,UINT uIDEvent, DWORD dwTime);


	//------------- Socket connection, but no longer used
	//static CSocketServer sockPriServer;  //for PSS
	//static CSocketServer sockSecServer; //for SSS	
	static CSocketClient sockClientOPEForOSE;  //Socket Client to send job requests and receive ack from OpeSecEngine
	static CSocketClient sockClientOPEForOSEReload;  //Socket Client to send reload daily toOpeSecEngine
	
	static BOOL startAIMSUN(int sockPort);
//	static void processResultsFromAIMSUN(CSocketReceiver *sockRecv); for METHOD 1
	static void processResultsFromAIMSUN(CString receivedmsg);
	static bool isMainThreadTerminated;
	static bool isCorbaStopped;

	static bool startSubODMatcherThread();
	static UINT thread_SubODMatchProcess(LPVOID pParameter); //MUST be static bcos AfxBeginThread
	static bool isODMatchComplete;

	//To Track the job run
	static bool isPrevPSSJobComplete;
	static bool isPrevSSSJobComplete;
	static int ctrRunPSS;
	static int ctrRunSSS;
	static bool isSSSReloaded;

	static BOOL killAIMSUNAtPSS();

//vicky
	//static void writeMonitorFile();
//	static int fileDelete ();
};

#endif // !defined(AFX_SIMOPEENGINE_H__F6B39311_36B3_4897_B6FC_599FB567B6A5__INCLUDED_)
