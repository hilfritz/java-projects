// SIMDevEngine.h: interface for the CSIMDevEngine class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_SIMDEVENGINE_H__AB50D9EE_1143_4CCA_8DE9_9606ED866F7E__INCLUDED_)
#define AFX_SIMDEVENGINE_H__AB50D9EE_1143_4CCA_8DE9_9606ED866F7E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "SimRequest.h"
#include <afxtempl.h>
#include "SocketServer.h"
#include "SocketReceiver.h"
#include <afxsock.h> 

#include "SimIR.h"
#include "SimIP.h"
#include "IPAction.h" 
#include "GlideSite.h" 
#include <vector>
#include "LinkData.h" 
#include "EngineControl.h" 

using std::vector;

/**
 * <p>Title: CSIMDevEngine/p>
 * <p>Description: Development Engine which handles requests from IFM</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20051121		6.1				Sim Ho		Added writeNetworkUpdateInputToFile() 
 * 20051118		6.1				Sim Ho		Added inside thread_HandleSimReq() to clear IR and IP buffer at EngineControl
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSIMDevEngine  
{
public:
	CSIMDevEngine(); //only 1 DevEngine to be instantiated
	virtual ~CSIMDevEngine();
	void initBuffer();
	bool pauseEngine(int reason);
	void restartEngine(int reason);
	void terminateEngine(int reason);

	static CCorbaSIM corbaSIM;
	//Use CList to facilitate multiple requests next time when there is more licenses
	static CList <CSimRequest, CSimRequest&> sim_ReqQueue;
	bool startCorba();
	bool stopCorba();
	bool addReqToQueue(CSimRequest req,CList <CSimIR, CSimIR&> *vtr_SimIR,CList <CSimIP, CSimIP&> *vtr_SimIP);
	
	
	//-------- Socket, but no longer used
	static CMap <int,int,CSocketReceiver,CSocketReceiver&> socketMap;
	static void sendInputDataToAIMSUN(); //Called by socket OnAccept
	static void processResultsFromAIMSUN(CString buffermsg);//Called by socket OnReceive

	void insertSimActionValueToDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction);
	void getVtrIPAction(CString eqtType,CList<CIPAction,CIPAction&> *vtr_IPAction);
	void deleteSimActionValueFromDB(CString eqtType,CList<CIPAction,CIPAction&> *vtrIPAction);

	void insertSimActionMapToDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap);
	void getVtrIPActionMap(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap);
	void deleteSimActionMapFromDB(CString eqtType,CList<CIPActionMap,CIPActionMap&> *vtrIPActionMap);
	
	void writeNetworkUpdateInputToFile(CString method, CString newNetworkName, CString m_ListZoneAtt,int dayCat, CString controlPlanID);

private:
	static CEngineControl* pEngineControl;
	bool startThread();
	static UINT thread_HandleSimReq(LPVOID pParameter); //MUST be static bcos AfxBeginThread
	static BOOL startAIMSUN(CSimRequest *psimreq); //Must be static bcos called within thread
	//----- Socket stuff but no longer used
	static CSocketServer sockServer;  //Only need 1 socket server, can have multiple clients (receivers)
	static void loadSimOutputFromFile(int reqID);

};

#endif // !defined(AFX_SIMDEVENGINE_H__AB50D9EE_1143_4CCA_8DE9_9606ED866F7E__INCLUDED_)
