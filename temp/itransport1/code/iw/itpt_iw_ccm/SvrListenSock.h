#if !defined(AFX_SVRLISTENSOCK_H__E362814B_E64C_11D4_B430_0010A4F6CB56__INCLUDED_)
#define AFX_SVRLISTENSOCK_H__E362814B_E64C_11D4_B430_0010A4F6CB56__INCLUDED_

#if _MSC_VER >= 1000
#pragma once
#endif // _MSC_VER >= 1000
// SvrListenSock.h : header file
//
//class CIWDoc;

/////////////////////////////////////////////////////////////////////////////
// CSvrListenSock command target

class CSvrListenSock : public CSocket
{
// Attributes
public:

// Operations
public:
	CSvrListenSock();
	virtual ~CSvrListenSock();

	//CIWDoc* m_pDoc;

// Overrides
public:
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSvrListenSock)
	public:
	virtual void OnAccept(int nErrorCode);
	//}}AFX_VIRTUAL

	// Generated message map functions
	//{{AFX_MSG(CSvrListenSock)
		// NOTE - the ClassWizard will add and remove member functions here.
	//}}AFX_MSG

// Implementation
protected:
private:
	int nConnection;
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Developer Studio will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SVRLISTENSOCK_H__E362814B_E64C_11D4_B430_0010A4F6CB56__INCLUDED_)
