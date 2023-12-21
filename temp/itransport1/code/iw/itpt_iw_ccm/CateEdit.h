#if !defined(AFX_CATEEDIT_H__AAD94A6C_ED8F_43AD_BE73_DC74522AFF86__INCLUDED_)
#define AFX_CATEEDIT_H__AAD94A6C_ED8F_43AD_BE73_DC74522AFF86__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CateEdit.h : header file
//


#include "ControllableDialog.h"


/////////////////////////////////////////////////////////////////////////////
// CCateEdit dialog

class CCateEdit : public CControllableDialog
{
// Construction
public:
	CCateEdit(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CCateEdit)
	enum { IDD = IDD_DLG_CATEEDIT };
	CStatic	m_Title;
	CEdit	m_CateEdit;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CCateEdit)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

 
public:
	CString *pCateName;
	CString sTitle;


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CCateEdit)
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CATEEDIT_H__AAD94A6C_ED8F_43AD_BE73_DC74522AFF86__INCLUDED_)
