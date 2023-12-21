#if !defined(AFX_GLIDECYCTIMEDLG_H__032E1513_257B_4402_92FC_63192FBB324A__INCLUDED_)
#define AFX_GLIDECYCTIMEDLG_H__032E1513_257B_4402_92FC_63192FBB324A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GlideCycTimeDlg.h : header file
//

#include "GlideDlg.h"
#include "GlideOIInterface.h"

/////////////////////////////////////////////////////////////////////////////
// CGlideCycTimeDlg dialog

class CGlideCycTimeDlg : public CGlideDlg
{
// Construction
public:
	CGlideCycTimeDlg(CWnd* pParent = NULL);   // standard constructor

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
	int		m_iCycTime;
	int		m_iLockTime;
	int		m_iCmdIndex;
	int		m_iMaxLock;
	BOOL	m_bLock;
	CString	m_strSiteID;

	CGlideOIInterface	m_GlideOIInterface;
	GlideCycTimeStruct	m_CycPlanDetails;	
	PPCommandStruct		m_PPCmdString;

// Dialog Data
	//{{AFX_DATA(CGlideCycTimeDlg)
	enum { IDD = IDD_DLG_GLIDECYCLETIME };
	CComboBox	m_CycTimePlanID;
	CString	m_CycTimeLockTime;
	CString	m_CycTimeCycLength;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGlideCycTimeDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CGlideCycTimeDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnGlideCycTimeApply();
	afx_msg void OnGlideCycTimeCancel();
	afx_msg void OnSelchangeGlideCLPlanID();
	afx_msg void OnGlideCycTimeSelPlanCheck();
	afx_msg void OnGlideCycTimeLock();
	afx_msg void OnGlideCycTimeUnlock();
	afx_msg void OnChangeGlideCycTimeLockDuration();
	afx_msg void OnChangeGlideCycTimeCycLength();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
//	void ShowErrorMsg(int nRes);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GLIDECYCTIMEDLG_H__032E1513_257B_4402_92FC_63192FBB324A__INCLUDED_)
