#if !defined(AFX_UDPCONSOCK_H__FA33D4AB_23E4_426C_96CD_2AD9AA4C70B5__INCLUDED_)
#define AFX_UDPCONSOCK_H__FA33D4AB_23E4_426C_96CD_2AD9AA4C70B5__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UDPConSock.h : header file
//



/////////////////////////////////////////////////////////////////////////////
// CUDPConSock command target

class CUDPConSock : public CAsyncSocket
{
// Attributes
public:

// Operations
public:
	CUDPConSock();
	virtual ~CUDPConSock();

// Overrides
public:
	CString m_strRecv;
	int nOnce;
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUDPConSock)
	public:
	virtual void OnReceive(int nErrorCode);
	//}}AFX_VIRTUAL

	// Generated message map functions
	//{{AFX_MSG(CUDPConSock)
		// NOTE - the ClassWizard will add and remove member functions here.
	//}}AFX_MSG

// Implementation
protected:
private:
	void DecodeMsg(BYTE *pBuffer);
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UDPCONSOCK_H__FA33D4AB_23E4_426C_96CD_2AD9AA4C70B5__INCLUDED_)
