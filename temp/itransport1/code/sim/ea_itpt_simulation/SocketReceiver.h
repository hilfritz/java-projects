#if !defined(AFX_SOCKETRECEIVER_H__04EB2DD1_56D5_4AE4_B6F0_6FD8A5A89BEE__INCLUDED_)
#define AFX_SOCKETRECEIVER_H__04EB2DD1_56D5_4AE4_B6F0_6FD8A5A89BEE__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <afxsock.h>

/**
 * <p>Title: SocketReceiver</p>
 * <p>Description: Object that acts as a socket receiver, works with Socket Server to send and receive data</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class CSocketReceiver : public CSocket  
{
public:
	CSocketReceiver();
	virtual ~CSocketReceiver();

	//Implementation
	void sendDataViaSocket(CString buffer);
	void receiveDataViaSocket();
	void closeSocketConn();
	
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSocketReceiver)
	public:
	virtual void OnReceive(int nErrorCode);
	virtual void OnClose(int nErrorCode);
	virtual void operator=(const CSocketReceiver& rSrc);  // no implementation
	//}}AFX_VIRTUAL

	// Generated message map functions
	//{{AFX_MSG(CSocketReceiver)
		// NOTE - the ClassWizard will add and remove member functions here.
	//}}AFX_MSG
protected:
	static CString SERVER_IP;
	static int SERVER_PORT;
private:
	static void getAndPrintLastError(CString methodName);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Developer Studio will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SOCKETRECEIVER_H__04EB2DD1_56D5_4AE4_B6F0_6FD8A5A89BEE__INCLUDED_)
