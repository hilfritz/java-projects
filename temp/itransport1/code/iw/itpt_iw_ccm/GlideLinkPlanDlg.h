#if !defined(AFX_GLIDELINKPLANDLG_H__973E4EAE_7C63_40CA_949B_DE983991F27F__INCLUDED_)
#define AFX_GLIDELINKPLANDLG_H__973E4EAE_7C63_40CA_949B_DE983991F27F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GlideLinkPlanDlg.h : header file
//

#include "GlideDlg.h"
#include "GlideOIInterface.h"

/////////////////////////////////////////////////////////////////////////////
// CGlideLinkPlanDlg dialog

class CGlideLinkPlanDlg : public CGlideDlg
{
// Construction
public:
	CGlideLinkPlanDlg(CWnd* pParent = NULL);   // standard constructor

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
	int		m_iCurMode;		// 3 modes: Adaptive = 0, Low = 1, High = 2
	int		m_iLockTime;
	int		m_iCmdIndex;
	int		m_iMaxLock;
	BOOL	m_bLock;
	CString	m_strSiteID;

	CGlideOIInterface	m_GlideOIInterface;
	GlideLinkPlanStruct	m_LinkPlanDetails;
	PPCommandStruct		m_PPCmdString;

// Dialog Data
	//{{AFX_DATA(CGlideLinkPlanDlg)
	enum { IDD = IDD_DLG_GLIDELINKPLAN };
	CComboBox	m_LinkPlanID;
	CString	m_LinkPlanTimeLock;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGlideLinkPlanDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CGlideLinkPlanDlg)
	afx_msg void OnGlideLinkPlanApply();
	afx_msg void OnGlideLinkPlanCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnGlideLinkPlanSelPlanCheck();
	afx_msg void OnGlideLinkPlanLock();
	afx_msg void OnGlideLinkPlanUnlock();
	afx_msg void OnChangeGlideLinkPlanLockDuration();
	afx_msg void OnSelchangeGlideLinkPlanID();
	afx_msg void OnGlideLinkPlanAdaptive();
	afx_msg void OnGlideLinkPlanLowCL();
	afx_msg void OnGlideLinkPlanHighCL();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
//	void ShowErrorMsg(int nRes);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GLIDELINKPLANDLG_H__973E4EAE_7C63_40CA_949B_DE983991F27F__INCLUDED_)
