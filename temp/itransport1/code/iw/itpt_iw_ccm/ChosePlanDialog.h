#if !defined(AFX_CHOSEPLANDIALOG_H__DD9DD1EE_327F_41DC_BC63_F041D4A6B1BD__INCLUDED_)
#define AFX_CHOSEPLANDIALOG_H__DD9DD1EE_327F_41DC_BC63_F041D4A6B1BD__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ChosePlanDialog.h : header file
//

#include "ControllableDialog.h"		//*YL*


/////////////////////////////////////////////////////////////////////////////
// CChosePlanDialog dialog

class CChosePlanDialog : public CControllableDialog
{
// Construction
public:
	CChosePlanDialog(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CChosePlanDialog)
	enum { IDD = IDD_CHOOSE_PLAN };
	int		m_nType;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CChosePlanDialog)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CChosePlanDialog)
	virtual BOOL OnInitDialog();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnCancel();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CHOSEPLANDIALOG_H__DD9DD1EE_327F_41DC_BC63_F041D4A6B1BD__INCLUDED_)
