#if !defined(AFX_GLIDESPLITPLANDLG_H__370B000A_CF79_42FD_86FF_515A8187AAAE__INCLUDED_)
#define AFX_GLIDESPLITPLANDLG_H__370B000A_CF79_42FD_86FF_515A8187AAAE__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GlideSplitPlanDlg.h : header file
//

#include "GlideDlg.h"
#include "GlideOIInterface.h"

/////////////////////////////////////////////////////////////////////////////
// CGlideSplitPlanDlg dialog

class CGlideSplitPlanDlg : public CGlideDlg
{
// Construction
public:
	CGlideSplitPlanDlg(CWnd* pParent = NULL);   // standard constructor

	virtual void DoAction(CString sType, CString sCommand);
	void	m_InitPlan();
	void	m_InitSelection();
	void	m_LoadSelection();
	void	m_DisableAllControl();
	void	m_AddPPCmdToBuffer(PPCommandStruct);
	BOOL	m_CheckUserInput();
	BOOL	m_ValidateUser();

public:
	int		m_iWorkMode;	// 4 modes: Control = 0, PPAddEdit = 1, PPViewEdit = 2, ImplementView = 3
	int		m_iCurPlan;
	int		m_iLockTime;
	int		m_iCmdIndex;
	int		m_iMaxLock;
	BOOL	m_bLock;
	CString	m_strSiteID;

	CGlideOIInterface		m_GlideOIInterface;
	GlideSplitPlanStruct	m_SpPlanDetails;
	PPCommandStruct			m_PPCmdString;

// Dialog Data
	//{{AFX_DATA(CGlideSplitPlanDlg)
	enum { IDD = IDD_DLG_GLIDESPLITPLAN };
	CComboBox	m_SplitPlanID;
	CString	m_SplitPlanLockTime;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGlideSplitPlanDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CGlideSplitPlanDlg)
	afx_msg void OnGlideSplitPlanApply();
	afx_msg void OnGlideSplitPlanCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnGlideSplitPlanSelPlanCheck();
	afx_msg void OnGlideSplitPlanLock();
	afx_msg void OnGlideSplitPlanUnlock();
	afx_msg void OnChangeGlideSplitPlanLockDuration();
	afx_msg void OnSelchangeGlideSplitPlanID();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
//	void ShowErrorMsg(int nRes);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GLIDESPLITPLANDLG_H__370B000A_CF79_42FD_86FF_515A8187AAAE__INCLUDED_)
