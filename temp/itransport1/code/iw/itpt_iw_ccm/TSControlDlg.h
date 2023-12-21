#if !defined(AFX_TSCONTROLDLG_H__40D7798B_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
#define AFX_TSCONTROLDLG_H__40D7798B_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TSControlDlg.h : header file
//
#include "ControllableDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CTSControlDlg dialog

class CTSControlDlg : public CControllableDialog
{
// Construction
public:
	CTSControlDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CTSControlDlg)
	enum { IDD = IDD_DLG_TS_CTL };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTSControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTSControlDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TSCONTROLDLG_H__40D7798B_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
