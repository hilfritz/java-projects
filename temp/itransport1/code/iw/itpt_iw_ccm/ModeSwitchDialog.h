#if !defined(AFX_MODESWITCHDIALOG_H__C7367DAD_B8CD_4A60_8A50_5B13131F0D75__INCLUDED_)
#define AFX_MODESWITCHDIALOG_H__C7367DAD_B8CD_4A60_8A50_5B13131F0D75__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ModeSwitchDialog.h : header file
//

#include "ControllableDialog.h"


/////////////////////////////////////////////////////////////////////////////
// CModeSwitchDialog dialog

class CModeSwitchDialog : public CControllableDialog
{
// Construction
public:
	CModeSwitchDialog(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CModeSwitchDialog)
	enum { IDD = IDD_DLG_MODE_SWITCH };
	CButton	m_cStartService;
	int		m_nType;
	int		m_nMode;
	BOOL	m_bStartService;
	int		m_nPreMode;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CModeSwitchDialog)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CModeSwitchDialog)
	virtual BOOL OnInitDialog();
	afx_msg void OnPlatform();
	afx_msg void OnFallback();
	virtual void OnOK();
	afx_msg void OnService();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_MODESWITCHDIALOG_H__C7367DAD_B8CD_4A60_8A50_5B13131F0D75__INCLUDED_)
