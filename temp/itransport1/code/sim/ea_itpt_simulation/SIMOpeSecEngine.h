// SIMOpeSecEngine.h: interface for the CSIMOpeSecEngine class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_SIMOPESECENGINE_H__76289548_7493_4E78_B190_C2C390FAFB92__INCLUDED_)
#define AFX_SIMOPESECENGINE_H__76289548_7493_4E78_B190_C2C390FAFB92__INCLUDED_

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
#include "SocketAsyncServer.h" 


/**
 * <p>Title: CSIMOpeSecEngine/p>
 * <p>Description: Secondary Operation Engine which handles job requests from PSS and monitors job status</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSIMOpeSecEngine  
{
public:
	CSIMOpeSecEngine();
	virtual ~CSIMOpeSecEngine();

	//---------  Socket stuff but socket no longer used
	static CMap <int,int,CSocketReceiver,CSocketReceiver&> socketMap;
	static bool isCurSSSJobComplete;  //tracks whether AIMSUN has finished prev job

	static void associateReceiverWithServer();
	static void receiveAndStartAIMSUN(CString receivedMsg);
	static int getCurrentReqCtr();
	static bool pauseEngine(int reason);
	static void restartEngine(int reason);
	void terminateEngine(int reason);
	static void associateReceiver2WithServer();


	//Not used cos CAsyncSocket is non blocking
	//static void associateReceiverWithServer2();

private:
	static CSimRequest simRequest;//Global var to store req param
	void initBuffer();
	//------------- Socket connection
	static CSocketServer sockSecServer; //for SSS
	static CEngineControl* pEngineControl;

	static BOOL startAIMSUN();
	static void sendJobEndToPSSSocketClient();
	static void startSocketServer();
	static void stopSocketServer();

	//Not used cos CAsyncSocket is non blocking
	//static CSocketAsyncServer sockSecServer2; //for SSS
	//static void startSocketServer2();
	//static void stopSocketServer2();


	bool startMainThread();
	static UINT thread_MainProcess(LPVOID pParameter);
	static bool isMainThreadTerminated;
	static UINT thread_SubSSSProcess(LPVOID pParameter);
	static bool startSubSSSThread();

	static bool isSocketServerClose;  //tracks whether socket server is started

	static BOOL killAIMSUNAtSSS();

};

#endif // !defined(AFX_SIMOPESECENGINE_H__76289548_7493_4E78_B190_C2C390FAFB92__INCLUDED_)
