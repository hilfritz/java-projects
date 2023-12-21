// SocketReceiver.cpp: implementation of the CSocketReceiver class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "SocketReceiver.h"
#include "simulation.h"
#include "Logger.h"
#include <afxsock.h>
#include "SIMDevEngine.h"
#include "SimPty.h"

#define BUFFERSIZE 500 //To synchronise with DLL
//////////////////////////////// static varaibles  /////////////////////////////////////////////
CString CSocketReceiver::SERVER_IP="";
int CSocketReceiver::SERVER_PORT=0;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CSocketReceiver::CSocketReceiver()
{

}

CSocketReceiver::~CSocketReceiver()
{

}

///////////////////////////////// Overrides  /////////////////////////////////////
//Must override to get synchronous behaviour
//////////////////////////////////////////////////////////////////////////////////////

//Notifies the listening Socket that there is data in buffer for it to retrieve by calling Receive
//Auto Called when not within a thread
void CSocketReceiver::OnReceive(int nErrorCode) 
{
	CString msg;
	try{
		if(nErrorCode!=0){
			getAndPrintLastError("OnReceive");
		}
		else{//no error
			msg.Format("SocketClient going to send data, SocketClient notifying SocketServer ...");
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","OnReceive",msg);

			//2 Receive data via socket process
			receiveDataViaSocket();
		}
		CSocket::OnReceive(nErrorCode);	 //Call the Base Class method, should be doing nothing but good habit
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","OnReceive",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","OnReceive","Unknown error");
	}
}//OnReceive

//Notifies the listening Socket connected Socket is closed
void CSocketReceiver::OnClose(int nErrorCode) 
{
	CString msg;
	try{
		CString methodName="OnClose";
		if(nErrorCode!=0){
			//This doesn't work for OnClose().  Last error=0
//			getAndPrintLastError("OnClose");

			if(nErrorCode==WSANOTINITIALISED){
				//A successful AfxSocketInit must occur before using this API.
				msg.Format("Method:%s, Error=WSANOTINITIALISED",methodName);
				CLogger::writeLog(CLogger::DBG,"CSocketReceiver","OnClose",msg);
				//Remedy action - close no matter what
				Close();
			}
			else if(nErrorCode==WSAENETDOWN){
				//The Windows Sockets implementation detected that the network subsystem failed.
				msg.Format("Method:%s, Error=WSAENETDOWN",methodName);
				CLogger::writeLog(CLogger::DBG,"CSocketReceiver","OnClose",msg);
				//Remedy action - close no matter what
				Close();
			}
			else if(nErrorCode==WSAECONNABORTED ){
				//The virtual circuit was aborted due to timeout or other failure.
				msg.Format("Method:%s, Error=WSAECONNABORTED",methodName);
				CLogger::writeLog(CLogger::DBG,"CSocketReceiver","OnClose",msg);
				//Remedy action - close no matter what
				Close();
			}
			else if(nErrorCode==WSAECONNRESET ){
				//The virtual circuit was reset by the remote side. 
				msg.Format("Method:%s, Error=WSAECONNRESET",methodName);
				CLogger::writeLog(CLogger::DBG,"CSocketReceiver","OnClose",msg);
				//Remedy action - close no matter what
				Close();
			}
			else {
				msg.Format("Method:%s, Unknown Error=%d ",methodName,nErrorCode);
				CLogger::writeLog(CLogger::DBG,"CSocketReceiver","OnClose",msg);
				//Remedy action - close no matter what
				Close();
			}
		}
		else{  //No error
			msg.Format("SocketClient asking to close connection, SocketClient notifying SocketServer");
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","OnClose",msg);
			closeSocketConn();
		}
		CSocket::OnClose(nErrorCode);	 //Call the Base Class method, should be doing nothing but good habit
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","OnClose",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","OnClose","Unknown error");
	}
}//end OnClose

//Need to override for CMap
void CSocketReceiver::operator=(const CSocketReceiver& rSrc){
	
}  // no implementation

///////////////////////////////// Overrides  /////////////////////////////////////
//Must override to get synchronous behaviour
//////////////////////////////////////////////////////////////////////////////////////

//Used when socket is started within a thread cos thread has no blocking behaviour
//OnReceive will not work when socket is started within a thread.  Need to call this explicitly
void CSocketReceiver::receiveDataViaSocket()
{
	CString msg;
	CString extractmsg="";
	int buflen;
	CString lastChar=";\0\n";
	char* buffer=new char[BUFFERSIZE];
	CString csSockAddr;
	UINT nSockPort; //for checking if really connected at this port
	int nErrorCode=0;
	BOOL isGetSockNameOk=FALSE;
	char seps[]   = "=,";
	char *token;
	char *strInput;
	CString header="";

	try{
		//IMPORTANT - Blocking Behaviour below. if got error, will be here
		nErrorCode=Receive(buffer,BUFFERSIZE);  

		if(nErrorCode==0){//connection closed
			getAndPrintLastError("receiveDataViaSocket.Receive");
		}
		else if(nErrorCode==SOCKET_ERROR){
			getAndPrintLastError("receiveDataViaSocket.Receive");
		}
		else if(nErrorCode>0){//num of bytes received
			//[1] Save buffer contents to CString
			msg.Format("%s",buffer); 
			extractmsg=msg.SpanExcluding(lastChar);  //End of Msg is demarcated by ";"
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","receiveDataViaSocket",extractmsg);
			//tokenize the msg
			strInput=_strdup(LPCTSTR(extractmsg));
			token = strtok(strInput, seps );  //Header=REQ
			header=LPCTSTR(token); 
			free(strInput);

			//[2] Identify Who is Server and receiving data
			isGetSockNameOk=GetSockName(csSockAddr, nSockPort);
			if(isGetSockNameOk==0){
				getAndPrintLastError("receiveDataViaSocket.GetSockName");
			}
			else{//isGetSockNameOk
				SERVER_IP=csSockAddr;
				SERVER_PORT=nSockPort;
				msg.Format("SocketReceiver is connected to: SocketServer IP=%s, PORT=%u, determining handling action ..", csSockAddr, nSockPort);
				CLogger::writeLog(CLogger::DBG,"CSocketReceiver","receiveDataViaSocket",msg);
				
				//[3] Depending on who is Server, handle received msg
				if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_DEV || 
					CSimPty::getCurrentSimEnv()==CSimPty::ENV_OFFLINE){//Includes calibration
//					CSIMDevEngine::processResultsFromAIMSUN(extractmsg);
					CLogger::writeLog(CLogger::WARN,"CSocketReceiver","receiveDataViaSocket","Change in design, sockets not used");
				}
				else if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){
					//Identify who is sending data to client
					if(SERVER_PORT==CSimPty::SOCK_ODPORT){
//						CSIMOpeEngine::processResultsFromODMatcher(extractmsg);
						CLogger::writeLog(CLogger::WARN,"CSocketReceiver","receiveDataViaSocket","Should not be called, PSS is a SocketClient to ODMatcher");
					}
					else if(SERVER_PORT==CSimPty::SOCK_SECPORT){
						//PSS ask SSS to reload daily
						if(header.Compare(CSimPty::HDR_RELOAD_DAILY)==0){
							CSIMOpeSecEngine::pauseEngine(CSimPty::RELOAD_DAILY);
							CSimPty::reloadPty();
							CSIMOpeSecEngine::restartEngine(CSimPty::RELOAD_DAILY);
						}
						//REQ - PSS ask SSS to start AIMSUN job
						else if(header.Compare(CSimPty::HDR_REQUEST)==0){  //REQ
							CSIMOpeSecEngine::receiveAndStartAIMSUN(extractmsg);
						}
					}
					else{
//						CSIMOpeEngine::processResultsFromAIMSUN(extractmsg);
						CLogger::writeLog(CLogger::WARN,"CSocketReceiver","receiveDataViaSocket","Change in design, sockets not used");
					}
				}
				else{
					msg.Format("Unknown Environment=%d, unknown action",CSimPty::getCurrentSimEnv());
					CLogger::writeLog(CLogger::WARN,"CSocketReceiver","receiveDataViaSocket",msg);
				}
			}//isGetSockNameOk
		}//receive ok
	}
	catch(exception &e){
		delete []buffer;
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","receiveDataViaSocket",e.what());
		throw;
	}
	catch(...){
		delete []buffer;
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","receiveDataViaSocket","Unknown error");
		throw;
	}
	delete []buffer;
}//receiveDataViaSocket

void CSocketReceiver::sendDataViaSocket(CString buffer)
{
	CString msg;
	int nErrorCode=0;
	try{
		//Blocking behaviour below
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
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","sendDataViaSocket",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","sendDataViaSocket","Unknown error");
		throw;
	}
}//sendDataViaSocket

void CSocketReceiver::closeSocketConn()
{
	CString csSockAddr;
	CString msg;
	UINT nSockPort;
	BOOL isGetSockNameOk=0;

	try{
		isGetSockNameOk=GetSockName(csSockAddr, nSockPort);
		if(isGetSockNameOk==0){
			getAndPrintLastError("closeSocketConn.GetSockName");
		}
		else{
			msg.Format("SocketServer IP=%s PORT=%u - Client Disconnected\n", csSockAddr, nSockPort);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","closeSocketConn",msg);
			Close();
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","closeSocketConn",e.what());
		throw;
	}	
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","closeSocketConn","Unknown error");
		throw;
	}
}//closeSocketConn


void CSocketReceiver::getAndPrintLastError(CString methodName)
{
	CString msg;
	int nErrorCode=0;
	try{
		nErrorCode=GetLastError();
		if(nErrorCode==WSANOTINITIALISED){
			//A successful AfxSocketInit must occur before using this API.
			msg.Format("Method:%s, Error=WSANOTINITIALISED",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAENETDOWN){
			//The Windows Sockets implementation detected that the network subsystem failed.
			msg.Format("Method:%s, Error=WSAENETDOWN",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAENOTCONN){
			//The socket is not connected.
			msg.Format("Method:%s, Error=WSAENOTCONN",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEINPROGRESS){
			//A blocking Windows Sockets operation is in progress.
			msg.Format("Method:%s, Error=WSAEINPROGRESS",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAENOTSOCK){
			//The descriptor is not a socket.
			msg.Format("Method:%s, Error=WSAENOTSOCK",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEOPNOTSUPP){
			//MSG_OOB was specified, but the socket is not of type SOCK_STREAM
			msg.Format("Method:%s, Error=WSAEOPNOTSUPP",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAESHUTDOWN){
			//The socket has been shut down; it is not possible to call Receive on a socket after ShutDown has been invoked with nHow set to 0 or 2.
			msg.Format("Method:%s, Error=WSAESHUTDOWN",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEWOULDBLOCK){
			//The socket is marked as nonblocking and the Receive operation would block.
			msg.Format("Method:%s, Error=WSAEWOULDBLOCK",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEMSGSIZE){
			// The datagram was too large to fit into the specified buffer and was truncated.
			msg.Format("Method:%s, Error=WSAEMSGSIZE",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAEINVAL ){
			//The socket has not been bound with Bind.
			msg.Format("Method:%s, Error=WSAEINVAL",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAECONNABORTED ){
			//The virtual circuit was aborted due to timeout or other failure.
			msg.Format("Method:%s, Error=WSAECONNABORTED",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
		else if(nErrorCode==WSAECONNRESET ){
			//The virtual circuit was reset by the remote side. 
			msg.Format("Method:%s, Error=WSAECONNRESET",methodName);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);

			//Remedy Action:  SocketClient Suddenly Closed
			if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE){

				if(SERVER_PORT==CSimPty::SOCK_ODPORT){
//					CSIMOpeEngine::processResultsFromODMatcher(msg);
					CLogger::writeLog(CLogger::WARN,"CSocketReceiver","receiveDataViaSocket","Should not be called, PSS is a SocketClient to ODMatcher");
				}
				
				//IMPORTANT - PSS SocketClient died, ask SSS OpeEngine NOT to start a job
				else if(SERVER_PORT==CSimPty::SOCK_SECPORT && 
							(methodName.Find("OnReceive")>=0 || methodName.Find("Receive")>=0)){

					msg.Format("PSS Socket Client died suddenly, no need to start job ...");
					CLogger::writeLog(CLogger::WARN,"CSocketReceiver","receiveDataViaSocket",msg);

					//DO NOT really need this remedy action, keep it simple
/*					int reqCtr=CSIMOpeSecEngine::getCurrentReqCtr()+1; //Assume next job got problem
					msg.Format("%s=%d,%d,%s,%d,%d,%d,%d,%d,%d,Error receiving from PSS SocketClient DO NOT start job;", 
						CSimPty::HDR_REQUEST,
						CSimPty::NA_SOCKPORT,  //This indicates something is wrong, DO NOT start job
						reqCtr,
						CSimPty::REQ_PDT,
						0, //Start Date
						0, //Start time in sec
						0, //End Date
						0, //End time in sec
						CSimPty::SIM_DURSEC,
						0 //range
					);
					CSIMOpeSecEngine::receiveAndStartAIMSUN(msg);*/
				}
			}//ENV_OPE 
		}//WSAECONNRESET
		else {
			msg.Format("Method:%s, Unknown Error=%d ",methodName,nErrorCode);
			CLogger::writeLog(CLogger::DBG,"CSocketReceiver","getAndPrintLastError",msg);
		}
	}
	//Means got problem getting last error
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","getAndPrintLastError",e.what());
		throw;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CSocketReceiver","getAndPrintLastError", "Unknown error");
		throw;
	}
}//getAndPrintLastError
