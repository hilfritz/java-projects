#if !defined(AFX_CONFIRMMODESWITCHDLG_H__3FC01760_A4E3_44A1_B2FC_66571CB9D1A6__INCLUDED_)
#define AFX_CONFIRMMODESWITCHDLG_H__3FC01760_A4E3_44A1_B2FC_66571CB9D1A6__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ConfirmModeSwitchDlg.h : header file
//

#include "ControllableDialog.h"		//*YL*


/////////////////////////////////////////////////////////////////////////////
// CConfirmModeSwitchDlg dialog

class CConfirmModeSwitchDlg : public CControllableDialog
{
// Construction
public:
	CConfirmModeSwitchDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CConfirmModeSwitchDlg)
	enum { IDD = IDD_DLG_CONFIRM_MODE_SWITCH };
	BOOL	m_bShutdownOIE;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CConfirmModeSwitchDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CConfirmModeSwitchDlg)
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CONFIRMMODESWITCHDLG_H__3FC01760_A4E3_44A1_B2FC_66571CB9D1A6__INCLUDED_)
