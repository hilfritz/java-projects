#if !defined(AFX_PROFILECONFIG_H__4FE99BED_9A9F_4459_8847_610FB364A415__INCLUDED_)
#define AFX_PROFILECONFIG_H__4FE99BED_9A9F_4459_8847_610FB364A415__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ProfileConfig.h : header file
//

#include "ControllableDialog.h"
#include "ReportCtrl.h"


/////////////////////////////////////////////////////////////////////////////
// CProfileConfig dialog

class CProfileConfig : public CControllableDialog
{
// Construction
public:
	CProfileConfig(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CProfileConfig)
	enum { IDD = IDD_DLG_PROFILE_CFG };
	CButton	m_ChkZoneBased;
	CButton	m_RadPlatform;
	CButton	m_RadFallback;
	CButton	m_RadBoth;
	CButton	m_ChkTrainingFlag;
	CReportCtrl	m_FunctionList;
	CEdit	m_EditProfileID;
	CEdit	m_EditProfileDesc;
	CString	m_StrEditProfileID;
	CString	m_StrEditProfileDesc;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CProfileConfig)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL


public:	
	CString sOpMode;
	CGlobeVar::ST_IWUserProfileConfig stIWUserProfileConfig;


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CProfileConfig)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	afx_msg void OnBtnUncheckAll();
	afx_msg void OnBtnCheckSelFunc();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_PROFILECONFIG_H__4FE99BED_9A9F_4459_8847_610FB364A415__INCLUDED_)
