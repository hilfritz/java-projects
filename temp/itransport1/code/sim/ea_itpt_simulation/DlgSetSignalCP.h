#if !defined(AFX_DLGSETSIGNALCP_H__99022BDF_977B_4277_B88F_8EA241E4BABC__INCLUDED_)
#define AFX_DLGSETSIGNALCP_H__99022BDF_977B_4277_B88F_8EA241E4BABC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgSetSignalCP.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgSetSignalCP dialog

class CDlgSetSignalCP : public CDialog
{
// Construction
public:
	CDlgSetSignalCP(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgSetSignalCP)
	enum { IDD = IDD_SETSIGNALCP };
	CString	m_SPFilename;
	CString	m_CPID_Am;
	CString	m_CPID_Inter;
	CString	m_CPID_Night;
	CString	m_CPID_Pm;
	CString	m_NewNetworkName;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgSetSignalCP)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgSetSignalCP)
	virtual BOOL OnInitDialog();
	afx_msg void OnSpBrowser();
	virtual void OnOK();
	afx_msg void OnNewnetworkFileBrowser();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGSETSIGNALCP_H__99022BDF_977B_4277_B88F_8EA241E4BABC__INCLUDED_)
