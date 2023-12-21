#if !defined(AFX_GLIDEOFFSETPLANDLG_H__A03D5F2A_2291_4430_90EB_030F2953C308__INCLUDED_)
#define AFX_GLIDEOFFSETPLANDLG_H__A03D5F2A_2291_4430_90EB_030F2953C308__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GlideOffsetPlanDlg.h : header file
//

#include "GlideDlg.h"
#include "GlideOIInterface.h"

/////////////////////////////////////////////////////////////////////////////
// CGlideOffsetPlanDlg dialog

class CGlideOffsetPlanDlg : public CGlideDlg
{
// Construction
public:
	CGlideOffsetPlanDlg(CWnd* pParent = NULL);   // standard constructor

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
	GlideOffsetPlanStruct	m_OffPlanDetails;
	PPCommandStruct			m_PPCmdString;

// Dialog Data
	//{{AFX_DATA(CGlideOffsetPlanDlg)
	enum { IDD = IDD_DLG_GLIDEOFFSETPLAN };
	CComboBox	m_OffsetPlanID;
	CString	m_OffsetLockTime;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGlideOffsetPlanDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CGlideOffsetPlanDlg)
	afx_msg void OnGlideOffsetApply();
	afx_msg void OnGlideOffsetCancel();
	afx_msg void OnGlideOffSetSelPlanCheck();
	virtual BOOL OnInitDialog();
	afx_msg void OnGlideOffsetPlanLock();
	afx_msg void OnGlideOffsetPlanUnlock();
	afx_msg void OnChangeGlideOffsetPlanLockDuration();
	afx_msg void OnSelchangeGlideOffsetPlanID();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
//	void ShowErrorMsg(int nRes);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GLIDEOFFSETPLANDLG_H__A03D5F2A_2291_4430_90EB_030F2953C308__INCLUDED_)
