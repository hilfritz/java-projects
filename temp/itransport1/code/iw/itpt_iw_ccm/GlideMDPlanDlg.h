#if !defined(AFX_GLIDEMDPLANDLG_H__39977EA8_DA80_434E_BBA1_E0EDD5156FAA__INCLUDED_)
#define AFX_GLIDEMDPLANDLG_H__39977EA8_DA80_434E_BBA1_E0EDD5156FAA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GlideMDPlanDlg.h : header file
//

#include "GlideDlg.h"
#include "GlideOIInterface.h"

/////////////////////////////////////////////////////////////////////////////
// CGlideMDPlanDlg dialog

class CGlideMDPlanDlg : public CGlideDlg
{
// Construction
public:
	CGlideMDPlanDlg(CWnd* pParent = NULL);   // standard constructor

	virtual void DoAction(CString sType, CString sCommand);
	void	m_InitSelection();
	void	m_LoadSelection();
	void	m_DisableAllControl();
	BOOL	m_CheckUserInput();
	BOOL	m_ValidateUser();

public:
	int		m_iWorkMode;	// 4 modes: Control = 0, PPAddEdit = 1, PPViewEdit = 2, ImplementView = 3
	int		m_iCurPlan;
	int		m_iLockTime;
	int		m_iMaxLock;
	BOOL	m_bLock;
	CString	m_strSiteID;

	CGlideOIInterface	m_GlideOIInterface;

// Dialog Data
	//{{AFX_DATA(CGlideMDPlanDlg)
	enum { IDD = IDD_DLG_GLIDEMDPLAN };
	CString	m_MDLockTime;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGlideMDPlanDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CGlideMDPlanDlg)
	afx_msg void OnGlideMDPlanApply();
	afx_msg void OnGlideMDPlanCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnGlideMDPlanLock();
	afx_msg void OnGlideMDPlanUnlock();
	afx_msg void OnChangeGlideMDPlanLockDuration();
	afx_msg void OnGlideMDPlanMarriage();
	afx_msg void OnGlideMDPlanDivorce();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
//	void ShowErrorMsg(int nRes);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GLIDEMDPLANDLG_H__39977EA8_DA80_434E_BBA1_E0EDD5156FAA__INCLUDED_)
