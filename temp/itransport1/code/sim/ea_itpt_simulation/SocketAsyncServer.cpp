// SocketAsyncServer.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "SocketAsyncServer.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define BUFFERSIZE 500 //To synchronise with DLL
//////////////////////////////// static varaibles  /////////////////////////////////////////////
CString CSocketAsyncServer::SERVER_IP="";
int CSocketAsyncServer::SERVER_PORT=0;

/////////////////////////////////////////////////////////////////////////////
// CSocketAsyncServer
CSocketAsyncServer::CSocketAsyncServer()
{
}

CSocketAsyncServer::~CSocketAsyncServer()
{
}


// Do not edit the following lines, which are needed by ClassWizard.
#if 0
BEGIN_MESSAGE_MAP(CSocketAsyncServer, CAsyncSocket)
	//{{AFX_MSG_MAP(CSocketAsyncServer)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()
#endif	// 0

/////////////////////////////////////////////////////////////////////////////
// CSocketAsyncServer member functions

void CSocketAsyncServer::OnAccept(int nErrorCode) 
{
	// TODO: Add your specialized code here and/or call the base class
	CString msg;
	try{
		if(nErrorCode!=0) {//Not ok
			getAndPrintLastError("OnAccept");
		}
		else{
			msg.Format("Client asking for connection, Client notifying Server ");
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","OnAccept",msg);

			//[2] Now can accept connection from client & send data to AIMSUN
			if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV || CSimPty::getCurrentSimEnv()==CSimPty::ENV_OFFLINE){
	//			CSIMDevEngine::sendInputDataToAIMSUN();  //Includes accepting connection and sending data
				CLogger::writeLog(CLogger::WARN,"CSocketAsyncServer","OnAccept","Change in design, sockets not used");
			}
			else if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
				if(SERVER_PORT==CSimPty::SOCK_ODPORT){
					//IMPORTANT - METHOD 1: If using Main Thread, then have to call this method
//					CSIMOpeEngine::sendMatchToODMatcher();
					//IMPORTANT - METHOD 2: above not called bcos SIMOpeEngine is using a Timer Process with blocking capability
					CLogger::writeLog(CLogger::WARN,"CSocketAsyncServer","OnAccept","Should use Socket Client instead");
				}
				else if(SERVER_PORT==CSimPty::SOCK_SECPORT){
					CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","OnAccept","PSS SocketClient asking for connection to SSS SocketServer ....");
					//Pass bck to SSS Ope Engine bcos there holds the SocketReceiver to be attached to this Server
					
					//CSIMOpeSecEngine::associateReceiverWithServer2();
				}
				else{
					//IMPORTANT - METHOD 1: If using Main Thread, then have to call this method
		//			CSIMOpeEngine::sendInputDataToAIMSUN();
					//IMPORTANT - METHOD 2: above not called bcos SIMOpeEngine is using a Timer Process with blocking capability
					CLogger::writeLog(CLogger::WARN,"CSocketAsyncServer","OnAccept","Unknown server, not receiving data");
				}			
			}
			else{
				msg.Format("Unknown Environment=%d, unknown action on accept",CSimPty::getCurrentSimEnv());
				CLogger::writeLog(CLogger::WARN,"CSocketAsyncServer","OnAccept",msg);
			}
		}
		CAsyncSocket::OnAccept(nErrorCode);  //Call the Base Class method, should be doing nothing but good habit
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","OnAccept",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","OnAccept","Unknown exception");
	}	
}//OnAccept

//Need to override for CMap
//void CSocketAsyncServer::operator=(const CSocketAsyncServer& rSrc){
//	
//}  // no implementation

//////////////////////////////////////////////////////////////////////////////////////
//Implementation
//////////////////////////////////////////////////////////////////////////////////////
void CSocketAsyncServer::startSocketServer(int sockPORT)
{
	CString msg;
	try{
		CString csSockAddr;
		UINT nSockPort; //for checking if really connected at this port
		BOOL isCreateOk=0;
		BOOL isListenOk=0;
		BOOL isGetSockNameOk=0;

		//[1] Create the Socket. Server must be created with known port
		isCreateOk=Create(sockPORT,SOCK_STREAM); 
		if(isCreateOk==0){//Not ok
			getAndPrintLastError("startSocketServer.Create");
		}
		else{
			//[2] Server must Start listening to requests. this is not used for Clients
			isListenOk=Listen();
			if(isListenOk==0){
				getAndPrintLastError("startSocketServer.Listen");
			}
			else{
				//[3] Do a check on the IP and Port
				isGetSockNameOk=GetSockName(csSockAddr, nSockPort);
				if(isGetSockNameOk==0){ //Get local sock name and add
					msg.Format("Socket Server cannot start: IP=%s, PORT=%u", csSockAddr, nSockPort);
					CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","startSocketServer",msg);
					getAndPrintLastError("startSocketServer.GetSockName");
				}
				else{
					SERVER_IP=csSockAddr;
					SERVER_PORT=nSockPort;
					msg.Format("Socket Server sucessfully started: IP=%s, PORT=%u", csSockAddr, nSockPort);
					CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","startSocketServer",msg);
				}//isGetSockNameOk
			}//isListenOk
		}//isCreateOk
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","startSocketServer",e.what());
		throw; //shld not continue if cannot start a Socket Server
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","startSocketServer","Unknown exception");
		throw; //shld not continue if cannot start a Socket Server
	}
}//startSocketServer

void CSocketAsyncServer::closeSocketConn()
{
	CString csSockAddr;
	CString msg;
	UINT nSockPort;
	BOOL isGetSockNameOk=0;

	try{
		CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","closeSocketConn","Called");

		isGetSockNameOk=GetSockName(csSockAddr, nSockPort);
		if(isGetSockNameOk==0){
			getAndPrintLastError("closeSocketConn.GetSockName");
			//CSocketAsyncServer::Close(); //Still must close no matter what
			Close(); //Still must close no matter what
		}
		else{
			//CSocketAsyncServer::Close(); 
			Close();  //To be consistent with the other function calls

			msg.Format("SocketServer IP=%s PORT=%u - Client Disconnected4\n", csSockAddr, nSockPort);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","closeSocketConn",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","closeSocketConn",e.what());
		throw;
	}	
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","closeSocketConn","Unknown error");
		throw;
	}
}//closeSocketConn

//IMPORTANT - SocketServer must work hand in hand with SocketReceiver
void CSocketAsyncServer::acceptSocketConn(CSocketReceiver* psockReceiver)
{
	CString csSockAddr;
	CString msg;
	UINT nSockPort;
	BOOL isAcceptOk=0;
	BOOL isGetSockNameOk=0;
	try{
		//Normal CSocket, this is blocking.  If no such behaviour override OnAccept
		isAcceptOk=Accept(*psockReceiver);  //After accepting a Receiver, will then use a Receiver to send and receive data
		
		if (isAcceptOk==0) {//not ok
			getAndPrintLastError("acceptSocketConn.Accept");
		}
		else{
			//Check if accepted ok
			isGetSockNameOk=psockReceiver->GetSockName(csSockAddr, nSockPort);
			if(isGetSockNameOk==0)	{
				getAndPrintLastError("acceptSocketConn.GetSockName");  //Will have remedy action (if any), or throw exception
			}
			else{
				msg.Format("SocketServer IP=%s, PORT=%u - Accepted SocketReceiver connection, ready to receive data ...", csSockAddr, nSockPort);
				CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","acceptSocketConn",msg);
			}//isGetSockNameOk
		}//isAcceptOk
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","acceptSocketConn",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","acceptSocketConn","Unknown exception");
		throw;
	}
}//acceptSocketConn

void CSocketAsyncServer::getAndPrintLastError(CString methodName)
{
	CString msg;
	int nErrorCode=0;
	try{
		nErrorCode=GetLastError();
		if(nErrorCode==WSANOTINITIALISED){
			//A successful AfxSocketInit must occur before using this API.
			msg.Format("Method:%s, Error=WSANOTINITIALISED",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAENETDOWN){
			//The Windows Sockets implementation detected that the network subsystem failed.
			msg.Format("Method:%s, Error=WSAENETDOWN",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAENOTCONN){
			//The socket is not connected.
			msg.Format("Method:%s, Error=WSAENOTCONN",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEINPROGRESS){
			//A blocking Windows Sockets operation is in progress.
			msg.Format("Method:%s, Error=WSAEINPROGRESS",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAENOTSOCK){
			//The descriptor is not a socket.
			msg.Format("Method:%s, Error=WSAENOTSOCK",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEOPNOTSUPP){
			//MSG_OOB was specified, but the socket is not of type SOCK_STREAM
			msg.Format("Method:%s, Error=WSAEOPNOTSUPP",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAESHUTDOWN){
			//The socket has been shut down; it is not possible to call Receive on a socket after ShutDown has been invoked with nHow set to 0 or 2.
			msg.Format("Method:%s, Error=WSAESHUTDOWN",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEWOULDBLOCK){
			//The socket is marked as nonblocking and the Receive operation would block.
			msg.Format("Method:%s, Error=WSAEWOULDBLOCK",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEMSGSIZE){
			// The datagram was too large to fit into the specified buffer and was truncated.
			msg.Format("Method:%s, Error=WSAEMSGSIZE",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEINVAL ){
			//The socket has not been bound with Bind.
			msg.Format("Method:%s, Error=WSAEINVAL",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAECONNABORTED ){
			//The virtual circuit was aborted due to timeout or other failure.
			msg.Format("Method:%s, Error=WSAECONNABORTED",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAECONNRESET ){
			//The virtual circuit was reset by the remote side. 
			msg.Format("Method:%s, Error=WSAECONNRESET",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
		else {
			msg.Format("Method:%s, Unknown Error=%d ",methodName,nErrorCode);
			CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","getAndPrintLastError",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","getAndPrintLastError",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketAsyncServer","getAndPrintLastError", "Unknown error");
		throw;
	}
}//getAndPrintLastError

void CSocketAsyncServer::OnConnect(int nErrorCode) 
{
	// TODO: Add your specialized code here and/or call the base class
	CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","OnConnect","Called");
	
	CAsyncSocket::OnConnect(nErrorCode);
}

void CSocketAsyncServer::OnReceive(int nErrorCode) 
{
	// TODO: Add your specialized code here and/or call the base class
	CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","OnReceive","Called");
	
	CAsyncSocket::OnReceive(nErrorCode);
}

void CSocketAsyncServer::OnClose(int nErrorCode) 
{
	// TODO: Add your specialized code here and/or call the base class
	CLogger::writeLog(CLogger::DBG,"CSocketAsyncServer","OnClose","Called");
	
	CAsyncSocket::OnClose(nErrorCode);
}
