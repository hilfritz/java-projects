// SocketClient.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "SocketClient.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define BUFFERSIZE 500 //To synchronise with DLL

//////////////////////////////// static varaibles  /////////////////////////////////////////////
CString CSocketClient::CLIENT_IP="";
int CSocketClient::CLIENT_PORT=0;
int CSocketClient::SERVER_PORT=0;

/////////////////////////////////////////////////////////////////////////////
// CSocketClient

CSocketClient::CSocketClient()
{
}

CSocketClient::~CSocketClient()
{
}


// Do not edit the following lines, which are needed by ClassWizard.
#if 0
BEGIN_MESSAGE_MAP(CSocketClient, CSocket)
	//{{AFX_MSG_MAP(CSocketClient)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()
#endif	// 0

/////////////////////////////////////////////////////////////////////////////
// CSocketClient member functions
void CSocketClient::startSocketClient()
{
	try{
		CString csSockAddr;
		CString msg;
		UINT nSockPort; //for checking if really connected at this port
		BOOL isCreateOk=0;
		BOOL isGetSockNameOk=0;

		//Create without a Port for Client.  This will be determined by system
//		isCreateOk=Create(sockPORT,SOCK_STREAM);  //not for client
		isCreateOk=Create(); 
		if(isCreateOk==0){//Not ok
			getAndPrintLastError("startSocketClient.Create");
		}
		else{
			//[3] Do a check on the IP and Port
			isGetSockNameOk=GetSockName(csSockAddr, nSockPort);
			if(isGetSockNameOk==0){ //Get local sock name and add
				msg.Format("Socket Client cannot start: IP=%s, PORT=%u", csSockAddr, nSockPort);
				CLogger::writeLog(CLogger::ERR,"CSocketClient","startSocketClient",msg);
				getAndPrintLastError("startSocketClient.GetSockName");
			}
			else{
				CLIENT_IP=csSockAddr;
				CLIENT_PORT=nSockPort;
				msg.Format("SocketClient sucessfully started: IP=%s, PORT=%u", csSockAddr, nSockPort);
				CLogger::writeLog(CLogger::DBG,"CSocketClient","startSocketClient",msg);
			}
		}//isCreateOk	
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","startSocketClient",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","startSocketClient","Unknown error");
		throw;
	}
}//startSocketClient

/* IMPORTANT - No need to override cos not implementing anything special
//Also this will never be called for CSocket
void CSocketClient::OnConnect(int nErrorCode) 
{
	CString msg;
	try{
		//[1] IMPORTANT - This is a blocking function. Will wait for Client to make connection before proceeding below
		CSocket::OnConnect(nErrorCode);

		if(nErrorCode!=0){
			getAndPrintLastError("OnConnect");
		}
		else{
			msg.Format("Socket Client connected sucessfully to Socket Server");
			CLogger::writeLog(CLogger::DBG,"CSocketClient","OnConnect",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::DBG,"CSocketClient","OnConnect",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::DBG,"CSocketClient","OnConnect","Unknown err");
	}
}//OnConnect
*/

//Need to override for CMap
void CSocketClient::operator=(const CSocketClient& rSrc){
	
}  // no implementation

BOOL CSocketClient::connectToSocketServer(CString serverIPAdd, int serverSockPort)
{
	try{
		CString csSockAddr;
		CString msg;
		UINT nSockPort;

		SERVER_PORT=serverSockPort;//set to this first bcos OnConnect needs this
	
		if (Connect(serverIPAdd,serverSockPort))  //Normal CSocket, this is blocking.  If no such behaviour override OnConnect cos this will call OnConnect
		{
//			if(GetSockName(csSockAddr, nSockPort))  //This is to get local host name
			if(GetPeerName(csSockAddr, nSockPort))  //this is get server name
			{
				msg.Format("Connected to Server: IP=%s, PORT=%u", csSockAddr, nSockPort);
				CLogger::writeLog(CLogger::DBG,"CSocketClient","connectToSocketServer",msg);
				return(TRUE);
			}
			else{
				SERVER_PORT=CSimPty::NA_SOCKPORT;
				CLogger::writeLog(CLogger::ERR,"CSocketClient","connectToSocketServer","Could not get Socket Server name");
				return(FALSE);
			}
		}
		else{
			SERVER_PORT=CSimPty::NA_SOCKPORT;
			msg.Format("Could not connect to Server: IP=%s, PORT=%u", serverIPAdd, serverSockPort);
			CLogger::writeLog(CLogger::ERR,"CSocketClient","connectToSocketServer",msg);
			return(FALSE);
		}
	}
	catch(exception &e){
		SERVER_PORT=CSimPty::NA_SOCKPORT;
		CLogger::writeLog(CLogger::ERR,"CSocketClient","connectToSocketServer",e.what());
		return(FALSE);
	}
	catch(...){
		SERVER_PORT=CSimPty::NA_SOCKPORT;
		CLogger::writeLog(CLogger::ERR,"CSocketClient","connectToSocketServer","Unknown exception");
		return(FALSE);
	}
}//connectToSocketServer

void CSocketClient::sendDataViaSocket(CString buffer)
{
	CString msg;
	int nErrorCode=0;
	try{
		if(buffer.GetLength()>BUFFERSIZE){ //Validity check
			msg.Format("Message too long=%d, not sending",buffer.GetLength());
		}
		else{
			nErrorCode=Send(buffer,buffer.GetLength());
			if(nErrorCode==SOCKET_ERROR){
				getAndPrintLastError("sendDataViaSocket.Send");
			}
			else{
				CLogger::writeLog(CLogger::DBG,"CSocketClient","sendDataViaSocket",buffer);
			}
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","sendDataViaSocket",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","sendDataViaSocket","Unknown Error");
		throw;
	}
}//sendDataViaSocket

//Notifies the listening Socket that there is data in buffer for it to retrieve by calling Receive
//Auto call by Client. works when socket is not started within a thread (which has no blocking behaviour)
void CSocketClient::OnReceive(int nErrorCode) 
{
	CString msg;
	try{
		if(nErrorCode!=0){
			getAndPrintLastError("OnReceive");
		}
		else{
			msg.Format("SocketServer going to send data, SocketServer notifying SocketClient ...");
			CLogger::writeLog(CLogger::DBG,"CSocketClient","OnReceive",msg);

			//2 Call socket process to receive data.  Inside this method, determine what to do with the msg
			receiveDataViaSocket();
		}		
		CSocket::OnReceive(nErrorCode);	 //Call the Base Class method, should be doing nothing but good habit
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","OnReceive",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","OnReceive","Unknown error");
	}
}//OnReceive

//1. This method can be called within a thread bcos thread has no blocking behaviour. If so OnReceive will never be called
//2. Also OnReceive is never called when within thread, so need to call this directly
//3.  For applications using OnReceive, not a problem cos this method is called from within OnReceive as well
void CSocketClient::receiveDataViaSocket()
{
	CString msg;
	CString extractmsg="";
	int buflen;
	CString lastChar=";\0\n/";
	char* buffer=new char[BUFFERSIZE];
	int nErrorCode=0;
	BOOL isGetSockNameOk=FALSE;
	CLogger::writeLog(CLogger::TEST,"CSocketClient","receiveDataViaSocket","Called");

	try{
		nErrorCode=Receive(buffer,BUFFERSIZE);  //blocking		

		if(nErrorCode==0){//connection closed
			getAndPrintLastError("receiveDataViaSocket.Receive");
		}
		else if(nErrorCode==SOCKET_ERROR){
			getAndPrintLastError("receiveDataViaSocket.Receive");
		}
		else if(nErrorCode>0){//num of bytes received
			msg.Format("%s",buffer); //Save buffer contents to CString
//			TRACE(msg);
			extractmsg=msg.SpanExcluding(lastChar);  //End of Msg is demarcated by ";"
			CLogger::writeLog(CLogger::DBG,"CSocketClient","receiveDataViaSocket",extractmsg);

			//3 Process the received data
			if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV || CSimPty::getCurrentSimEnv()==CSimPty::ENV_OFFLINE){//Includs calibration
		//		CSIMDevEngine::processResultsFromAIMSUN(extractmsg);
				CLogger::writeLog(CLogger::WARN,"CSocketClient","receiveDataViaSocket","Change in design, sockets not used");
			}
			else if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
				//Angserver sending OD ID to PSS
				if(SERVER_PORT==CSimPty::SOCK_ODPORT){
					CSIMOpeEngine::processResultsFromODMatcher(extractmsg);
				}
				//SSS Sending job complete to PSS
				else if(SERVER_PORT==CSimPty::SOCK_SECPORT){
					CSIMOpeEngine::processJobCompleteFromSSS(extractmsg);
				}
				else {
		//			CSIMOpeEngine::processResultsFromAIMSUN(extractmsg);
					CLogger::writeLog(CLogger::WARN,"CSocketClient","receiveDataViaSocket","Change in design, sockets not used");
				}
			}
			else{
				msg.Format("Unknown Environment=%d, unknown action",CSimPty::getCurrentSimEnv());
				CLogger::writeLog(CLogger::WARN,"CSocketClient","receiveDataViaSocket",msg);
			}
		}//receive ok
	}
	catch(exception &e){
		delete []buffer;
		Close();
		CLogger::writeLog(CLogger::ERR,"CSocketClient","receiveDataViaSocket",e.what());
		throw;
	}
	catch(...){
		delete []buffer;
		Close();
		CLogger::writeLog(CLogger::ERR,"CSocketClient","receiveDataViaSocket","Unknown error");
		throw;
	}
	delete []buffer;
}//receiveDataViaSocket

void CSocketClient::getAndPrintLastError(CString methodName)
{
	CString msg;
	int nErrorCode=0;
	try{
		nErrorCode=GetLastError();
		if(nErrorCode==WSANOTINITIALISED){
			//A successful AfxSocketInit must occur before using this API.
			msg.Format("Method:%s, Error=WSANOTINITIALISED",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAENETDOWN){
			//The Windows Sockets implementation detected that the network subsystem failed.
			msg.Format("Method:%s, Error=WSAENETDOWN",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAENOTCONN){
			//The socket is not connected.
			msg.Format("Method:%s, Error=WSAENOTCONN",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEINPROGRESS){
			//A blocking Windows Sockets operation is in progress.
			msg.Format("Method:%s, Error=WSAEINPROGRESS",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAENOTSOCK){
			//The descriptor is not a socket.
			msg.Format("Method:%s, Error=WSAENOTSOCK",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);

			//Remedy Action for SocketServer Closed Suddenly
			if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
				//Case 1.  SSS OpeEngine suddenly closed
				if(SERVER_PORT==CSimPty::SOCK_SECPORT && 
							(methodName.Find("OnSend")>=0 || methodName.Find("Send")>=0)){
						//OUTSTANDING - Quite difficult, but should restart SSS Ope Engine
					CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError","SSSOpeEngine is down, unable to have remedy action. Please restart Sec Sim Server");
				}//end Case 1

				//Case 2. OD Matcher(AngServer) suddenly closed while PSS is send OD Match init/cache/match to ANG
				else if(SERVER_PORT==CSimPty::SOCK_ODPORT && 
							(methodName.Find("OnSend")>=0 || methodName.Find("Send")>=0)){
					//Cannot have remedy action because you don't know which message to send again
					CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError","AIMSUN ODM down, PSS unable to send OD Match requests to AIMSUN ....");
					
/*					//Remedy Action:  Restart OD Matcher And send the message again
					CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError","Remedy Action: Restart AIMSUN for ODM, and restart SocketClient at PSS ...");
//					CSIMOpeEngine::sockClientOPEForODM.closeSocketConn(); //Should have been closed when ang exited
					BOOL bres=CSIMOpeEngine::startODMatcher();
					CSIMOpeEngine::sockClientOPEForODM.startSocketClient();  //will throw exception if cannot start
					BOOL bres2=CSIMOpeEngine::connectToODMatcher();  //This method will perform retries
					//If sucessfully connected
					if(bres2==TRUE)	{
						CSIMOpeEngine::sendInitToODMatcher(); //this will set DB pwd etc
						CSIMOpeEngine::sendCacheToODMatcher(CSimPty::OD_WEATHER_SUNNY); //this will load all Sunny and matrices corresponding to today into memory first
						CSIMOpeEngine::sendMatchToODMatcher(CSimPty::OD_WEATHER_SUNNY); //this will load all Sunny and matrices corresponding to today into memory first
					}*/

				}//end Case 2

			}//end Remedy Action		
		}
		else if(nErrorCode==WSAEOPNOTSUPP){
			//MSG_OOB was specified, but the socket is not of type SOCK_STREAM
			msg.Format("Method:%s, Error=WSAEOPNOTSUPP",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAESHUTDOWN){
			//The socket has been shut down; it is not possible to call Receive on a socket after ShutDown has been invoked with nHow set to 0 or 2.
			msg.Format("Method:%s, Error=WSAESHUTDOWN",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEWOULDBLOCK){
			//The socket is marked as nonblocking and the Receive operation would block.
			msg.Format("Method:%s, Error=WSAEWOULDBLOCK",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEMSGSIZE){
			// The datagram was too large to fit into the specified buffer and was truncated.
			msg.Format("Method:%s, Error=WSAEMSGSIZE",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEINVAL ){
			//The socket has not been bound with Bind.
			msg.Format("Method:%s, Error=WSAEINVAL",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAECONNABORTED ){
			//The virtual circuit was aborted due to timeout or other failure.
			msg.Format("Method:%s, Error=WSAECONNABORTED",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAECONNRESET ){
			//The virtual circuit was reset by the remote side. 
			msg.Format("Method:%s, Error=WSAECONNRESET",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);

			//Remedy Action for SocketServer Closed Suddenly
			if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
				//Case 1.  SSS OpeEngine suddenly closed
				if(SERVER_PORT==CSimPty::SOCK_SECPORT && 
							(methodName.Find("OnReceive")>=0 || methodName.Find("Receive")>=0)){
					int reqCtr=CSIMOpeEngine::getCurCtrRunSSS()-1;
					//Format the msg with as much info as possible. 
					//IMPORTANT thing is to send smtg to PSS so that it doesn't pause all jobs to SSS
					msg.Format("%s=%d,%d,%s,%d,%d,%d,%d,%d,%d,Incompleted due SocketServer shutdown;", 
						CSimPty::HDR_REQUEST,
						CSimPty::SOCK_SECPORT,
						reqCtr,
						CSimPty::REQ_PDT,
						0, //Start Date
						0, //Start time in sec
						0, //End Date
						0, //End time in sec
						CSimPty::SIM_DURSEC,
						0 //range
					);
					CSIMOpeEngine::processJobCompleteFromSSS(msg);
				}

				//Case 2. OD Matcher(AngServer) suddenly closed while PSSS is receiving data from ANG
				else if(SERVER_PORT==CSimPty::SOCK_ODPORT && 
							(methodName.Find("OnReceive")>=0 || methodName.Find("Receive")>=0)){
					int taskID=0;
					int matrixID=0;
					float statisticalIndex=CSimPty::OD_MIN_SI+1.0;  	//Just send statistically not ok result over to PSS
					msg.Format("<ANG ORDER=\"ODMatcher::result\" TASK_ID=\"%d\"> <MATRIX ID=\"%d\" SSI=\"%d\" /></ANG>\n",
						taskID,matrixID,statisticalIndex);
					CSIMOpeEngine::processResultsFromODMatcher(msg);
				}

			}//end Remedy Action
		}//WSAECONNRESET
		else {
			msg.Format("Method:%s, Unknown Error=%d ",methodName,nErrorCode);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","getAndPrintLastError",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","getAndPrintLastError",e.what());
		throw exception(e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","getAndPrintLastError", "Unknown error");
		throw;
	}
}//getAndPrintLastError

//Notifies the listening Socket connected Socket is closed
void CSocketClient::OnClose(int nErrorCode) 
{
	CString msg;
	try{
		CString methodName="OnClose";
		if(nErrorCode!=0){
			//This doesn't work for OnClose()
//			getAndPrintLastError("OnClose");

			if(nErrorCode==WSANOTINITIALISED){
				//A successful AfxSocketInit must occur before using this API.
				msg.Format("Method:%s, Error=WSANOTINITIALISED",methodName);
				CLogger::writeLog(CLogger::DBG,"CSocketClient","OnClose",msg);
				//Remedy action - close no matter what
				Close();
			}
			else if(nErrorCode==WSAENETDOWN){
				//The Windows Sockets implementation detected that the network subsystem failed.
				msg.Format("Method:%s, Error=WSAENETDOWN",methodName);
				CLogger::writeLog(CLogger::DBG,"CSocketClient","OnClose",msg);
				//Remedy action - close no matter what
				Close();
			}
			else if(nErrorCode==WSAECONNABORTED ){
				//The virtual circuit was aborted due to timeout or other failure.
				msg.Format("Method:%s, Error=WSAECONNABORTED",methodName);
				CLogger::writeLog(CLogger::DBG,"CSocketClient","OnClose",msg);
				//Remedy action - close no matter what
				Close();
			}
			else if(nErrorCode==WSAECONNRESET ){
				//The virtual circuit was reset by the remote side. 
				msg.Format("Method:%s, Error=WSAECONNRESET",methodName);
				CLogger::writeLog(CLogger::DBG,"CSocketClient","OnClose",msg);
				//Remedy action - close no matter what
				Close();
			}
			else {
				msg.Format("Method:%s, Unknown Error=%d ",methodName,nErrorCode);
				CLogger::writeLog(CLogger::DBG,"CSocketClient","OnClose",msg);
				//Remedy action - close no matter what
				Close();
			}
		}
		else{
			msg.Format("SocketClient asking to close connection, SocketClient notifying SocketServer");
			CLogger::writeLog(CLogger::DBG,"CSocketClient","OnClose",msg);
			closeSocketConn();
		}
		CSocket::OnClose(nErrorCode); //Call the Base Class method, should be doing nothing but good habit
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","OnClose",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","OnClose","Unknown error");
	}
}//end OnClose

void CSocketClient::closeSocketConn()
{
	CString csSockAddr;
	CString msg;
	UINT nSockPort;
	BOOL isGetSockNameOk=0;

	try{
		isGetSockNameOk=GetSockName(csSockAddr, nSockPort);
		if(isGetSockNameOk==0){
			getAndPrintLastError("closeSocketConn.GetSockName");
			Close(); //Still must close no matter what
		}
		else{
			msg.Format("SocketClient IP=%s PORT=%u - Client Disconnected\n", csSockAddr, nSockPort);
			CLogger::writeLog(CLogger::DBG,"CSocketClient","closeSocketConn",msg);
			Close();
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","closeSocketConn",e.what());
		throw;
	}	
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketClient","closeSocketConn","Unknown error");
		throw;
	}
}//closeSocketConn

