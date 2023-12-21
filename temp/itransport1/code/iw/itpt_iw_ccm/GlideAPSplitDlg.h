#if !defined(AFX_GLIDEAPSPLITDLG_H__3E03C465_1086_4C51_8998_17B04E110C3F__INCLUDED_)
#define AFX_GLIDEAPSPLITDLG_H__3E03C465_1086_4C51_8998_17B04E110C3F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GlideAPSplitDlg.h : header file
//

#include "GlideDlg.h"
#include "GlideOIInterface.h"
#include "FunctionControl.h"	//*YL*
#include "IWErrorLog.h"

/////////////////////////////////////////////////////////////////////////////
// CGlideAPSplitDlg dialog
enum ASPhaseTime{
	Percentage = 1,
	Second
};

class CGlideAPSplitDlg : public CGlideDlg
{
// Construction
public:


	CGlideAPSplitDlg(CWnd* pParent = NULL);   // standard constructor

	virtual void DoAction(CString sType, CString sCommand);
	void	m_InitPlan();
	void	m_InitSelection();
	void	m_LoadSelection();
	void	m_DisableAllControl();
	void	m_AddPPCmdToBuffer(PPCommandStruct);
	BOOL	m_CheckUserInput();
	BOOL	m_ValidateUser();

public:
	int		m_iWorkMode;		// 4 modes: Control = 0, PPAddEdit = 1, PPViewEdit = 2, ImplementView = 3
	int		m_iCurPhase;
	int		m_iLockTime;
	int		m_iSelectedVal[MAX_PHASE];
	int		m_iSelectedChangeType[MAX_PHASE];
	int		m_iSelectedValType[MAX_PHASE];
	int		m_iSelectedSkipPhase[MAX_PHASE];
	int		m_iMaxPctChangeLimit;
	int		m_iMinPctChangeLimit;
	int		m_iMaxSecChangeLimit[MAX_PHASE];
	int		m_iCmdIndex;
	int		m_iMaxLock;
	int		m_iCurPhaseTime[MAX_PHASE];
	int		m_iIPPhase;			//added by Zhenbiao for recording the IP phase value;
	int		m_iIPVal;			//added by Zhenbiao for recording the IP splitchange value;
	int		m_iIPLock;			//added by Zhenbiao for recording the IP splitchange value;
	char	m_PhaseID[MAX_PHASE];
	BOOL	m_bLock;
	CString	m_strSiteID;
	CIWErrorLog log;

	CGlideOIInterface		m_GlideOIInterface;
	GlideSplitPlanStruct	m_SpPlanDetails;
	PPCommandStruct			m_PPCmdString;

// Dialog Data
	//{{AFX_DATA(CGlideAPSplitDlg)
	enum { IDD = IDD_DLG_GLIDEAPSPLIT };
	CComboBox	m_APSplitPhaseID;
	CComboBox	m_APSplitvalueType;
	CComboBox	m_APSplitChangeVal;
	CListBox	m_APSplitChangeType;
	CString	m_APSplitLockTime;
	CString	m_sPhaseInfo;
	CString	m_sPhaseTimeUnit;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGlideAPSplitDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CGlideAPSplitDlg)
	afx_msg void OnGlideAPSplitApply();
	afx_msg void OnGlideAPSplitCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnGlideAPSPlanSkipPhaseCheck();
	afx_msg void OnSelchangeGlideAPSPlanValueType();
	afx_msg void OnSelchangeGlideAPSPlanPhaseID();
	afx_msg void OnGlideAPSPlanLock();
	afx_msg void OnGlideAPSPlanUnlock();
	afx_msg void OnChangeGlideAPSPlanLockDuration();
	afx_msg void OnSelchangeGlideAPSPlanChangeValue();
	afx_msg void OnSelchangeGlideAPSPlanChangeType();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	ASPhaseTime iCurVal;
	ASPhaseTime GetCurrentPhaseTime() const;
	void SetCurrentPhaseTime(ASPhaseTime iVal);
	void CheckStretchPhase(int iVal);
	void SetChangeVal(int iVal, int iPhase);//added by Zhenbiao
	CFunctionControl m_FunctionControl;		//*YL*
	BOOL bOP;								//*YL*

//	void ShowErrorMsg(int nRes);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GLIDEAPSPLITDLG_H__3E03C465_1086_4C51_8998_17B04E110C3F__INCLUDED_)
