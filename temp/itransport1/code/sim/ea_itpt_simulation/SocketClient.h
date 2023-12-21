#if !defined(AFX_SOCKETCLIENT_H__A2C75C12_72B8_4D23_9ED9_51FEEE4F0916__INCLUDED_)
#define AFX_SOCKETCLIENT_H__A2C75C12_72B8_4D23_9ED9_51FEEE4F0916__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

/**
 * <p>Title: SocketClient</p>
 * <p>Description: Object that acts as a socket client</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class CSocketClient : public CSocket
{
// Attributes
public:

// Operations
public:
	CSocketClient();
	virtual ~CSocketClient();
	void startSocketClient();
	BOOL connectToSocketServer(CString serverIPAdd, int serverSockPort);
	void receiveDataViaSocket();
	void sendDataViaSocket(CString buffer);
	void closeSocketConn();

// Overrides
public:
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSocketClient)
	virtual void OnClose(int nErrorCode);
	virtual void OnReceive(int nErrorCode);
	virtual void operator=(const CSocketClient& rSrc);  // no implementation
	//IMPORTANT no need override cos we don't want to implement anything there	
	//virtual void OnConnect(int nErrorCode);
	//}}AFX_VIRTUAL

	// Generated message map functions
	//{{AFX_MSG(CSocketClient)
		// NOTE - the ClassWizard will add and remove member functions here.
	//}}AFX_MSG

// Implementation
protected:
	static CString CLIENT_IP;
	static int CLIENT_PORT;
	static int SERVER_PORT;
private:
	void getAndPrintLastError(CString methodName);

};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SOCKETCLIENT_H__A2C75C12_72B8_4D23_9ED9_51FEEE4F0916__INCLUDED_)
