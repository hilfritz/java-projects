#if !defined(AFX_SOCKETASYNCSERVER_H__7EC9549A_8887_4641_9686_84127BE7ACA1__INCLUDED_)
#define AFX_SOCKETASYNCSERVER_H__7EC9549A_8887_4641_9686_84127BE7ACA1__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SocketAsyncServer.h : header file
//



/////////////////////////////////////////////////////////////////////////////
// CSocketAsyncServer command target

class CSocketAsyncServer : public CAsyncSocket
{
// Attributes
public:

// Operations
public:
	CSocketAsyncServer();
	virtual ~CSocketAsyncServer();

	void startSocketServer(int sockPORT);
	void acceptSocketConn(CSocketReceiver* psockReceiver);
	void closeSocketConn();

// Overrides
public:
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSocketAsyncServer)
	public:
	virtual void OnAccept(int nErrorCode);
	virtual void OnConnect(int nErrorCode);
	virtual void OnReceive(int nErrorCode);
	virtual void OnClose(int nErrorCode);
	//}}AFX_VIRTUAL

	// Generated message map functions
	//{{AFX_MSG(CSocketAsyncServer)
		// NOTE - the ClassWizard will add and remove member functions here.
	//}}AFX_MSG

// Implementation
protected:
	static CString SERVER_IP;
	static int SERVER_PORT;
private:
	static void getAndPrintLastError(CString methodName);
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SOCKETASYNCSERVER_H__7EC9549A_8887_4641_9686_84127BE7ACA1__INCLUDED_)
