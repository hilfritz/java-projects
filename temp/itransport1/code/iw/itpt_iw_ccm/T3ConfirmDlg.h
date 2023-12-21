#if !defined(AFX_T3CONFIRMDLG_H__1F4F08C5_CDAC_4EE9_8375_7E6FEF927D21__INCLUDED_)
#define AFX_T3CONFIRMDLG_H__1F4F08C5_CDAC_4EE9_8375_7E6FEF927D21__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// T3ConfirmDlg.h : header file
//

#include "ControllableDialog.h"		//*YL*


/////////////////////////////////////////////////////////////////////////////
// CT3ConfirmDlg dialog

class CT3ConfirmDlg : public CControllableDialog
{
// Construction
public:
	void DestroyT3ConfirmDlg();
	CT3ConfirmDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CT3ConfirmDlg)
	enum { IDD = IDD_T3_CONFIRM };
	CString	m_sUserID;
	CString	m_sPassword;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CT3ConfirmDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CT3ConfirmDlg)
	afx_msg void OnYes();
	afx_msg void OnNo();
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool IsUserValid();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_T3CONFIRMDLG_H__1F4F08C5_CDAC_4EE9_8375_7E6FEF927D21__INCLUDED_)
