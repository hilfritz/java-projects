#if !defined(AFX_FORCEUSERLOGOUT_H__3BE933DE_3E82_4F7F_AEC6_DF2F748C2F73__INCLUDED_)
#define AFX_FORCEUSERLOGOUT_H__3BE933DE_3E82_4F7F_AEC6_DF2F748C2F73__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ForceUserLogout.h : header file
//

#include "ReportCtrl.h"
#include "ControllableDialog.h"		//*YL*

/////////////////////////////////////////////////////////////////////////////
// CForceUserLogout dialog

class CForceUserLogout : public CControllableDialog
{
// Construction
public:
	CForceUserLogout(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CForceUserLogout)
	enum { IDD = IDD_FORCE_LOGOUT_DIALOG };
	CReportCtrl	m_UserList;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CForceUserLogout)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CForceUserLogout)
	virtual BOOL OnInitDialog();
	afx_msg void OnForceLogout();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void InitList();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FORCEUSERLOGOUT_H__3BE933DE_3E82_4F7F_AEC6_DF2F748C2F73__INCLUDED_)
