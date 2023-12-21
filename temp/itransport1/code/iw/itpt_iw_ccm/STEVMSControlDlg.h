#if !defined(AFX_EVMSCONTROLDLG_H__15E1AD0D_3367_49D9_B33A_EEFCDB10097A__INCLUDED_)
#define AFX_EVMSCONTROLDLG_H__15E1AD0D_3367_49D9_B33A_EEFCDB10097A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EVMSControlDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CEVMSControlDlg dialog
#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
#include "WSVConstant.h"

class CEVMSControlDlg : public CControllableDialog
{
// Construction
public:
	CEVMSControlDlg(CWnd* pParent = NULL);   // standard constructor
	virtual ~CEVMSControlDlg();
	virtual void DoAction(CString sType, CString sCommand);
protected:
	enum EvmsApplyType { SINGLE_SELECT_NOPP, SINGLE_SELECT_PP,
		MULTIPLE_SELECT_NOPP, MULTIPLE_SELECT_PP, VIEW_EDIT_PP_MSG,
		VIEW_EDIT_PP_DIM, VIEW_PP_MSG_ONLY, VIEW_PP_DIM_ONLY, SINGLE_SELECT_FROM_GIS };
	enum AddCmdType { ADD_CMD_ALL, ADD_CMD_MSG, ADD_CMD_DIM };

// Dialog Data
	//{{AFX_DATA(CEVMSControlDlg)
	enum { IDD = IDD_DLG_EVMS_CTL };
	CButton	m_newTgglUp;
	CButton	m_newTgglDn;
	CButton	m_curTgglUp;
	CButton	m_curTgglDn;
	CEdit	m_newDuration;
	CEdit	m_curDuration;
	CEdit	m_opeStatus;
	CEdit	m_ctrlStatus;
	CButton	m_curVmsBorder;
	CButton	m_newVmsBorder;
	VmsViewerCtrl m_curVmsCtrl;
	VmsViewerCtrl m_newVmsCtrl;
	CButton	m_viewGis;
	CEdit	m_newMode;
	CComboBox	m_newFlash;
	CComboBox	m_newDimMode;
	CComboBox	m_newDimLvl;
	CEdit	m_curMode;
	CEdit	m_curFlash;
	CEdit	m_curDimMode;
	CEdit	m_curDimLvl;
	CButton	m_clear;
	CButton	m_apply;
	//}}AFX_DATA

protected:
	CString m_EquipId;
	WSV::EVMS m_stCurrEvms, m_stNewEvms;
	EvmsApplyType nApplyBehavior;


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEVMSControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	void InitToggleBtns();
	void InitDimCtrls();
	void InitFlashCtrls();
	void InitVmsCtrls();

	bool GetCurrentStatus();
	void ShowCurrentStatus();
	void ShowNewStatus();

	void UpdateCurrentPage();
	void UpdateNewPage();

	void SetNewStatus();

	void SendCmdMsg();
	void SendCmdDim();

	// Generated message map functions
	//{{AFX_MSG(CEVMSControlDlg)
	afx_msg void OnPageClick(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnApply();
	afx_msg void OnClear();
	afx_msg void OnViewGis();
	afx_msg void OnDefault();
	afx_msg void OnVmsLib();
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangeNewFlash();
	afx_msg void OnSelchangeNewDimMode();
	afx_msg void OnSelchangeNewDimLvl();
	afx_msg void OnCurPageTgglUp();
	afx_msg void OnCurPageTgglDn();
	afx_msg void OnNewPageTgglUp();
	afx_msg void OnNewPageTgglDn();
	afx_msg void OnKillfocusNewDuration();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////
// CSTEVMSControlDlg dialog

class CSTEVMSControlDlg : public CDialog
{
// Construction
public:
	CSTEVMSControlDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CSTEVMSControlDlg)
	enum { IDD = IDD_DLG_ST_EVMS_CTL };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTEVMSControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTEVMSControlDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};
//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EVMSCONTROLDLG_H__15E1AD0D_3367_49D9_B33A_EEFCDB10097A__INCLUDED_)
