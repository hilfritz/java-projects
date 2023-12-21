
#if !defined(AFX_SOCKETSERVER_H__69547035_60F6_4FE5_B853_FA9B7EE744BF__INCLUDED_)
#define AFX_SOCKETSERVER_H__69547035_60F6_4FE5_B853_FA9B7EE744BF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <afxsock.h>
#include "SocketReceiver.h"

/**
 * <p>Title: SocketServer</p>
 * <p>Description: Object that acts as a socket server</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSocketServer : public CSocket  
{
public:
	CSocketServer();
	virtual ~CSocketServer();

	void startSocketServer(int sockPORT);
	void acceptSocketConn(CSocketReceiver* psockReceiver);
	void closeSocketConn();

	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSocketServer)
	public:
	virtual void OnAccept(int nErrorCode);
	virtual void operator=(const CSocketServer& rSrc);  // no implementation
	//}}AFX_VIRTUAL

	// Generated message map functions
	//{{AFX_MSG(CSocketServer)
		// NOTE - the ClassWizard will add and remove member functions here.
	//}}AFX_MSG
// Implementation
protected:
	static CString SERVER_IP;
	static int SERVER_PORT;
private:
	static void getAndPrintLastError(CString methodName);

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Developer Studio will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SOCKETSERVER_H__69547035_60F6_4FE5_B853_FA9B7EE744BF__INCLUDED_)
