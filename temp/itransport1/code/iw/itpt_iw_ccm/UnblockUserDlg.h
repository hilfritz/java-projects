#if !defined(AFX_UNBLOCKUSERDLG_H__A862C784_A830_4B8E_A09E_F69A16A4F3FA__INCLUDED_)
#define AFX_UNBLOCKUSERDLG_H__A862C784_A830_4B8E_A09E_F69A16A4F3FA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UnblockUserDlg.h : header file
//

#include "ReportCtrl.h"


/////////////////////////////////////////////////////////////////////////////
// CUnblockUserDlg dialog

class CUnblockUserDlg : public CControllableDialog
{
// Construction
public:
	CUnblockUserDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CUnblockUserDlg)
	enum { IDD = IDD_DLG_UNBLOCK_USER };
	CReportCtrl	m_BlockedUserList;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUnblockUserDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CUnblockUserDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnCancel();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> aUserList;
	CGlobeVar::ST_IWUserConfig	stIWUserConfig;
	
	void GetUserList();
	int UnblockUser(CString sUserID);
	
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UNBLOCKUSERDLG_H__A862C784_A830_4B8E_A09E_F69A16A4F3FA__INCLUDED_)
