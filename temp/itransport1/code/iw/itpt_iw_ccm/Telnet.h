// Telnet.h: interface for the CTelnet class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TELNET_H__180025D2_44E1_429A_A521_E4E443B275CF__INCLUDED_)
#define AFX_TELNET_H__180025D2_44E1_429A_A521_E4E443B275CF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "SocketRx.h"
#define TELNET_PORT 23
#define SSH_PORT 22
#define TELNET_INFINITE -1

enum TelnetErrorCode {
	TELNET_FAILED_TO_CREATE_SOCKET,
	TELNET_INVALID_IP_ADDRESS,
	TELNET_INVALID_HOST_NAME,
	TELNET_FAILED_TO_CONNECT,
	TELNET_FAILED_TO_DISCONNECT,
	TELNET_FAILED_TO_SEND,
	TELNET_FAILED_TO_START_THREAD
};

class CTelnetException
{
	public:
		CTelnetException(TelnetErrorCode errorCode, CString comment = "") 
		{
			code = errorCode;
			extraComment = comment;
		}
		CString GetMessage();
		TelnetErrorCode GetErrorCode() { return code; }
	private:
		TelnetErrorCode code;
		CString extraComment;
};

class CSocketRx;
class VirtualConsole;
class CTelnet  
{
	public:
		CTelnet();
		virtual ~CTelnet();
		void Connect(CString host, unsigned int port = TELNET_PORT);
		void LazyConnect(CString host, unsigned int port = TELNET_PORT);
		void Send(CString msg);
		void SendLine(CString msg);
		void WaitFor(CString str, int timeOut = TELNET_INFINITE);
		void StartReceiving();
		void Disconnect();
	private:
		unsigned long ResolveHost(CString host);
		bool CreateSocket();
		bool m_connected;
		unsigned long m_currentIP;
		int m_currentPort;
		SOCKET m_hSocket;
		CSocketRx socketRx; 
		VirtualConsole* virtualConsole;
		HANDLE hThread;
};

#endif // !defined(AFX_TELNET_H__180025D2_44E1_429A_A521_E4E443B275CF__INCLUDED_)
