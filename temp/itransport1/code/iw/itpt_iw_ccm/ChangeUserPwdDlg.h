#if !defined(AFX_CHANGEUSERPWDDLG_H__7980AEFD_52FC_46AE_9445_7D0A0A213328__INCLUDED_)
#define AFX_CHANGEUSERPWDDLG_H__7980AEFD_52FC_46AE_9445_7D0A0A213328__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ChangeUserPwdDlg.h : header file
//


#include "MainFrm.h"
#include "IWErrorMsgDlg.h"
#include "Crypto.h"
#include "ControllableDialog.h"

#define MAX_PW_CHAR	20
#define MIN_PW_CHAR 12
	
/////////////////////////////////////////////////////////////////////////////
// CChangeUserPwdDlg dialog

class CChangeUserPwdDlg : public CControllableDialog
{
// Construction
public:
	CChangeUserPwdDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CChangeUserPwdDlg)
	enum { IDD = IDD_DLG_CHANGE_USER_PWD };
	CEdit	m_OldPassword;
	CEdit	m_NewPassword2;
	CEdit	m_NewPassword;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CChangeUserPwdDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	CString sCurrentUserID;
	CString sCurrentUserName;
	CString sOldPassword;
	CGlobeVar::ST_IWUserConfig stIWUserConfig;
	CCrypto m_Crypto;
	int idx;

	BOOL isPWDValid_Upper(CString pwdStr);
	BOOL isPWDValid_Lower(CString pwdStr);
	BOOL isPWDValid_Number(CString pwdStr);
	BOOL isPWDValid_Punct(CString pwdStr);
	BOOL isPWDValid(CString pwdStr);
 

	// Generated message map functions
	//{{AFX_MSG(CChangeUserPwdDlg)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnCancel();
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CHANGEUSERPWDDLG_H__7980AEFD_52FC_46AE_9445_7D0A0A213328__INCLUDED_)
