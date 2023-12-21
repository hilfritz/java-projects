#if !defined(AFX_USERCONFIG_H__EBF7C579_65B6_41A4_9107_BAA1968387AA__INCLUDED_)
#define AFX_USERCONFIG_H__EBF7C579_65B6_41A4_9107_BAA1968387AA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UserConfig.h : header file
//

#include "ControllableDialog.h"

#define MAX_PW_CHAR	20
#define MIN_PW_CHAR 12

/////////////////////////////////////////////////////////////////////////////
// CUserConfig dialog

class CUserConfig : public CControllableDialog
{
// Construction
public:
	CUserConfig(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CUserConfig)
	enum { IDD = IDD_DLG_USER_CFG };
	CButton	m_ChkBlocked;
	CEdit	m_EditUserPassword2;
	CEdit	m_EditUserPassword;
	CEdit	m_EditUserName;
	CEdit	m_EditUserID;
	CEdit	m_EditUserDesc;
	CComboBox	m_CboProfileID;
	CString	m_StrEditUserID;
	CString	m_StrEditUserName;
	CString	m_StrEditUserPassword;
	CString	m_StrEditUserPassword2;
	CString	m_StrEditUserDesc;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUserConfig)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL


public:	
	CString sOpMode;
	CString sOldPassword;
	CString sNewPassword;
	CGlobeVar::ST_IWUserConfig stIWUserConfig;
	void ErrMsg();

	BOOL isPWDValid_Upper(CString pwdStr);
	BOOL isPWDValid_Lower(CString pwdStr);
	BOOL isPWDValid_Number(CString pwdStr);
	BOOL isPWDValid_Punct(CString pwdStr);
	BOOL isPWDValid(CString pwdStr);


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CUserConfig)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_USERCONFIG_H__EBF7C579_65B6_41A4_9107_BAA1968387AA__INCLUDED_)
