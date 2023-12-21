#if !defined(AFX_PASSWORDERROR_H__981E58F0_B0E4_4B0D_85CD_CBD31C8E3CDF__INCLUDED_)
#define AFX_PASSWORDERROR_H__981E58F0_B0E4_4B0D_85CD_CBD31C8E3CDF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// PasswordError.h : header file
//

#include "ControllableDialog.h"		//*YL*


/////////////////////////////////////////////////////////////////////////////
// CPasswordError dialog

class CPasswordError : public CControllableDialog
{
// Construction
public:
	CPasswordError(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CPasswordError)
	enum { IDD = IDD_DLG_PASSWORD };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CPasswordError)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CPasswordError)
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_PASSWORDERROR_H__981E58F0_B0E4_4B0D_85CD_CBD31C8E3CDF__INCLUDED_)
