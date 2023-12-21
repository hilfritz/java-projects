#if !defined(AFX_BLANKDLG_H__972BD45E_20B2_482B_93D9_F20DF6374D87__INCLUDED_)
#define AFX_BLANKDLG_H__972BD45E_20B2_482B_93D9_F20DF6374D87__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// BlankDlg.h : header file
//
#include "ControllableDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CBlankDlg dialog

class CBlankDlg : public CControllableDialog
{
// Construction
public:
	CBlankDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CBlankDlg)
	enum { IDD = IDD_DLG_BLANK };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CBlankDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CBlankDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_BLANKDLG_H__972BD45E_20B2_482B_93D9_F20DF6374D87__INCLUDED_)
