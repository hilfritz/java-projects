#if !defined(AFX_LOGIN_H__E25A1416_68C1_11D7_8D37_00B0D0A11347__INCLUDED_)
#define AFX_LOGIN_H__E25A1416_68C1_11D7_8D37_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Login.h : header file
//

#include "ControllableDialog.h"		//*YL*
#include "ZoneManager.h"
#include "IWErrorLog.h"


/////////////////////////////////////////////////////////////////////////////
// CLogin dialog

class CLogin : public CControllableDialog
{
// Construction
public:
	static	unsigned short	m_bZone[NoOfZone];


	CLogin(CWnd* pParent = NULL);   // standard constructor
	const CCorbaIwClient *pCorbaClient;
// Dialog Data
	//{{AFX_DATA(CLogin)
	enum { IDD = IDD_DLG_LOGIN };
	CButton	m_CtlZone6;
	CButton	m_CtlZone5;
	CButton	m_CtlZone4;
	CButton	m_CtlZone3;
	CButton	m_CtlZone2;
	CButton	m_CtlZone1;
	CEdit	m_userLoginName;
	CComboBox	m_userLoginZone;
	CString	m_userLoginPassWord;
	CString	m_UserID;
	CButton	m_CtlZoneTunnel;
	CButton	m_CtlZoneFCT;
	CButton m_CtlZoneWVT;   //WangDa added for WVT version
	CButton	m_CtlZoneSGT;	//Zhenbiao added for SGT version 2014-05-28
	CButton m_CtlEAC50;
	CButton m_CtlEAC51;
	CButton m_CtlEAC52;
	CButton m_CtlEAC53;
	CButton m_CtlEAC54;
	CButton m_CtlEAC55;
	CButton m_CtlEAC56;
	CButton m_CtlEAC57;
	CButton m_CtlEAC58;
	CButton m_CtlEAC59;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLogin)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CLogin)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
public:
	CString sWindowTitle;
	CIWErrorLog log;
private:
	ZoneManager m_zoneManager;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_LOGIN_H__E25A1416_68C1_11D7_8D37_00B0D0A11347__INCLUDED_)
