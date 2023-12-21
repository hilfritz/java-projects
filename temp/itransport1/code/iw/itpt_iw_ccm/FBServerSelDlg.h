#if !defined(AFX_FBSERVERSELDLG_H__531892E4_A861_43A8_B5EB_C5BF8EE42192__INCLUDED_)
#define AFX_FBSERVERSELDLG_H__531892E4_A861_43A8_B5EB_C5BF8EE42192__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// FBServerSelDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CFBServerSelDlg dialog

#define NO_OF_SERVER 6 

class CFBServerSelDlg : public CControllableDialog
{
// Construction
public:
	CFBServerSelDlg(CWnd* pParent = NULL);   // standard constructor
	CString GetIPAddress() { return m_ipAddress; }

private:
	void LoadIPAddress();
	int m_server;
	CString m_ipAddress;
	CString ipAddressList[NO_OF_SERVER];
	bool listedServer[NO_OF_SERVER];

// Dialog Data
	//{{AFX_DATA(CFBServerSelDlg)
	enum { IDD = IDD_DLG_FB_SERVER_SELECTION };
	CStatic	m_status;
	CButton	m_oim1;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFBServerSelDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CFBServerSelDlg)
	virtual void OnOK();
	afx_msg void OnOim1();
	afx_msg void OnOim2();
	afx_msg void OnTim1();
	afx_msg void OnTim2();
	afx_msg void OnTem1();
	afx_msg void OnTem2();
	afx_msg void OnRefresh();
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FBSERVERSELDLG_H__531892E4_A861_43A8_B5EB_C5BF8EE42192__INCLUDED_)
