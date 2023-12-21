#if !defined(AFX_GLIDEBLANK_H__42534490_7EED_49B2_AD04_0DDC2167DD41__INCLUDED_)
#define AFX_GLIDEBLANK_H__42534490_7EED_49B2_AD04_0DDC2167DD41__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GlideBlank.h : header file
//
#include "GlideDlg.h"

/////////////////////////////////////////////////////////////////////////////
// CGlideBlank dialog

class CGlideBlank : public CGlideDlg
{
// Construction
public:
	CGlideBlank(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CGlideBlank)
	enum { IDD = IDD_DLG_GLIDEBLANK };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGlideBlank)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CGlideBlank)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GLIDEBLANK_H__42534490_7EED_49B2_AD04_0DDC2167DD41__INCLUDED_)
