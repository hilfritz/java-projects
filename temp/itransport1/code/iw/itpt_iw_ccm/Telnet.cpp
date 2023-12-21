// Telnet.cpp: implementation of the CTelnet class.
// Copyright: Steria Asia 2011
// Author: Dinh Khac Thanh
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "Telnet.h"
#include "ProtocolRx.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

static CIWErrorLog log;
static const char* TelnetErrorDesc[] = {
	"Failed to create socket",
	"Invalid IP address",
	"Invalid host name",
	"Failed to connect",
	"Failed to disconnect",
	"Failed to send data",
	"Failed to start receicing data thread"
};

CString CTelnetException::GetMessage()
{
	return CString(TelnetErrorDesc[code]) + " " + extraComment;
}
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CTelnet::CTelnet():
	m_connected(false), m_currentIP(0), m_currentPort(TELNET_PORT)
{
	WSADATA wd;
	WSAStartup(0x0202,&wd);
	virtualConsole = new HiddenConsole();
	
	if (!CreateSocket())
		throw CTelnetException(TELNET_FAILED_TO_CREATE_SOCKET);
}

CTelnet::~CTelnet()
{
	Disconnect();
	//The next while loop should not loop. When the socket
	//is closed, the thread should be terminated automatically.
	//It is left here just in case.
	socketRx.Terminate();
	while (!socketRx.threadTerminated) Sleep(500);
	WSACleanup();
	delete virtualConsole;
}

bool CTelnet::CreateSocket()
{
	m_hSocket = socket(PF_INET,SOCK_STREAM,IPPROTO_TCP);
	if (m_hSocket == INVALID_SOCKET) 
		return false;
	log.Trace("CreateSocket()", "Socket created successfully");
	return true;
}

unsigned long CTelnet::ResolveHost(CString host)
{
	unsigned long ip;
	if ((host[0] <= '9') && (host[0] >= '0'))
	{
		if ((ip = inet_addr(host)) == INADDR_NONE) 
			throw CTelnetException(TELNET_INVALID_IP_ADDRESS);
	}
	else
	{
		hostent* ent = gethostbyname(host);
		if(!ent) 
			throw CTelnetException(TELNET_INVALID_HOST_NAME);
		ip = *(unsigned long*)(ent->h_addr);
	}
	return ip;
}

/** 
 * @brief Connect to host:port
 * 
 * @param host - can be hostname or ip address
 * @param port - default to TELNET_PORT
 */
void CTelnet::LazyConnect(CString host, unsigned int port)
{
	unsigned long ip = ResolveHost(host);

	if (m_connected && (m_currentIP == ip) && (m_currentPort == port))
	{
		log.Trace("Connect()", "Same ip and port, return");
		return;
	}

	if (m_connected && ((m_currentIP != ip) || (m_currentPort != port)))
	{
		log.Trace("Connect()", "connected with different ip/port - disconnect first");
		Disconnect();
		CreateSocket();
	}

	sockaddr_in _sockaddr_in;
	_sockaddr_in.sin_family = AF_INET;
	_sockaddr_in.sin_port = htons(port);
	_sockaddr_in.sin_addr = *(in_addr*)&ip;

	int ret = connect(m_hSocket, (sockaddr*)&_sockaddr_in, sizeof(sockaddr));
	if (ret == SOCKET_ERROR)
		throw CTelnetException(TELNET_FAILED_TO_CONNECT);
	log.Trace("Connect()", "Connect successfull");

	m_connected = true;
	m_currentIP = ip;
	m_currentPort = port;
}

void CTelnet::Connect(CString host, unsigned int port)
{
	LazyConnect(host, port);
	StartReceiving();
}

void CTelnet::Disconnect()
{
	log.Trace("Disconnect()", "Starts");
	if (!m_connected)
	{
		log.Trace("Disconnect()", "Ends");
		return;
	}
	if (shutdown(m_hSocket, SD_BOTH) == SOCKET_ERROR)
		throw CTelnetException(TELNET_FAILED_TO_DISCONNECT);
	if (closesocket(m_hSocket) == SOCKET_ERROR)
		throw CTelnetException(TELNET_FAILED_TO_DISCONNECT);
	m_connected = false;
	log.Trace("Disconnect()", "Ends");
}

void CTelnet::Send(CString msg)
{
	if (send(m_hSocket, msg, msg.GetLength(), 0) == SOCKET_ERROR)
		throw CTelnetException(TELNET_FAILED_TO_SEND);
}

void CTelnet::SendLine(CString msg)
{
	Send(msg + "\n");
}

void CTelnet::WaitFor(CString str, int timeOut)
{
	int timeLeft = timeOut;
	while (1)
	{
		if (timeLeft == 0)
			return;
		if (timeLeft != TELNET_INFINITE)
			timeLeft--;

		if (StringUtil::IsMatch(str, *virtualConsole->GetBuffer()))
		{
			//virtualConsole->WriteToLog();
			virtualConsole->ClearBuffer();
			return;
		}
		else;
			//virtualConsole->WriteToLog();
		Sleep(1000);
	}
	return;
}

void CTelnet::StartReceiving()
{
	log.Trace("CTelnet::StartReceiving()", "starts");
	if (socketRx.IsStarted())
		return;
	if (!socketRx.Start(m_hSocket, virtualConsole, hThread))
		throw CTelnetException(TELNET_FAILED_TO_START_THREAD);
	log.Trace("CTelnet::StartReceiving()", "ends");
}
