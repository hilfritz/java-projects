#if !defined(AFX_RecommendedAction_H__91BFCD40_2D33_4F40_A717_3384119E7FCC__INCLUDED_)
#define AFX_RecommendedAction_H__91BFCD40_2D33_4F40_A717_3384119E7FCC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// RecommendedAction.h : header file
//

#include "ActionPlanOIInterface.h"

/////////////////////////////////////////////////////////////////////////////
// CRecommendedAction dialog

class CRecommendedAction : public CDialog
{
// Construction
public:
	CRecommendedAction(CWnd* pParent = NULL);   // standard constructor
    PPCommandStruct     m_IPCmdString;
// Dialog Data
	//{{AFX_DATA(CRecommendedAction)
	enum { IDD = IDD_DLG_ACTION_PLAN_KPE };
	CEdit	m_ActionEdit;
	CString *pAction;
	
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CRecommendedAction)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
     
	// Generated message map functions
	//{{AFX_MSG(CRecommendedAction)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_RecommendedAction_H__91BFCD40_2D33_4F40_A717_3384119E7FCC__INCLUDED_)
