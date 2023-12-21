#if !defined(AFX_USERCHECKDLG_H__386A0F1F_8EE4_4981_AAC1_C4F27C1D7381__INCLUDED_)
#define AFX_USERCHECKDLG_H__386A0F1F_8EE4_4981_AAC1_C4F27C1D7381__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UserCheckDlg.h : header file
//

#include "ControllableDialog.h"		//*YL*
enum { USER_CHECK, SSH_LOGIN };

/////////////////////////////////////////////////////////////////////////////
// CUserCheckDlg dialog

class CUserCheckDlg : public CControllableDialog
{
// Construction
public:
	CUserCheckDlg(CWnd* pParent = NULL);   // standard constructor
	void SetMode(int mode) { m_mode = mode; }

// Dialog Data
	//{{AFX_DATA(CUserCheckDlg)
	enum { IDD = IDD_DLG_USERCHECK };
	CButton	m_Ok;
	CButton	m_cancel;
	CEdit	m_cLoginID;
	CString	m_sPassword;
	CString	m_sLoginID;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUserCheckDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

public:
	CString sLoginID, sPassword;

// Implementation
protected:
	int m_mode;

	// Generated message map functions
	//{{AFX_MSG(CUserCheckDlg)
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_USERCHECKDLG_H__386A0F1F_8EE4_4981_AAC1_C4F27C1D7381__INCLUDED_)
