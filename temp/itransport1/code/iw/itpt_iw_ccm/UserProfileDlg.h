#if !defined(AFX_USERPROFILEDLG_H__0259E86D_305E_4B77_B918_1A6E2A70EBF8__INCLUDED_)
#define AFX_USERPROFILEDLG_H__0259E86D_305E_4B77_B918_1A6E2A70EBF8__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UserProfileDlg.h : header file
//


#include "MainFrm.h"
#include "UserConfig.h"
#include "ProfileConfig.h"
#include "ControllableDialog.h"


#define COL_USER_ID				0
#define COL_USER_NAME			1
#define COL_USER_DESC			2
#define COL_USER_PROFILE_ID		3

#define COL_PROFILE_ID			0
#define COL_PROFILE_DESC		1

#define COL_FUNCTION_ID			0
#define COL_FUNCTION_DESC		1


/////////////////////////////////////////////////////////////////////////////
// CUserProfileDlg dialog

class CUserProfileDlg : public CControllableDialog
{
// Construction
public:
	CUserProfileDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CUserProfileDlg)
	enum { IDD = IDD_DLG_USER_PROFILE };
	CButton	m_FrmUserConfig;
	CButton	m_FrmProfileConfig;
	CReportCtrl	m_ProfileList;
	CReportCtrl	m_FunctionList;
	CButton	m_BtnModifyUser;
	CButton	m_BtnModifyProfile;
	CButton	m_BtnDeleteUser;
	CButton	m_BtnDeleteProfile;
	CButton	m_BtnAddUser;
	CButton	m_BtnAddProfile;
	CReportCtrl	m_UserList;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUserProfileDlg)
	public:
//	virtual BOOL PreTranslateMessage(MSG* pMsg);
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL


public:
	CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> aUserList;
	CArray <CGlobeVar::ST_IWUserProfileConfig, CGlobeVar::ST_IWUserProfileConfig> aProfileList;
	CArray <CGlobeVar::ST_IWFuncConfig, CGlobeVar::ST_IWFuncConfig> aFunctionList;

	CGlobeVar::ST_IWUserConfig stIWUserConfig;
	CGlobeVar::ST_IWUserProfileConfig stIWUserProfileConfig;
	CGlobeVar::ST_IWFuncConfig stIWFuncConfig;

	CString sUserID;

	void GetUserList();
	void GetProfileList();
	void GetFunctionList();


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CUserProfileDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnButtonAddUser();
	afx_msg void OnClickUserList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnClickProfileList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnButtonAddProfile();
	afx_msg void OnButtonModifyUser();
	afx_msg void OnButtonDeleteUser();
	afx_msg void OnButtonModifyProfile();
	afx_msg void OnButtonDeleteProfile();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnCancel();
	afx_msg void OnHelp();
	afx_msg void OnHelpFinder();
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_USERPROFILEDLG_H__0259E86D_305E_4B77_B918_1A6E2A70EBF8__INCLUDED_)
