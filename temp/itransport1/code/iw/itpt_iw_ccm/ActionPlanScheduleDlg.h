#if !defined(AFX_ACTIONPLANSCHEDULEDLG_H__753E7F54_E537_4170_9754_B0C80E72613D__INCLUDED_)
#define AFX_ACTIONPLANSCHEDULEDLG_H__753E7F54_E537_4170_9754_B0C80E72613D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ActionPlanScheduleDlg.h : header file
//
#include "ReportCtrl.h"
#include "ControllableDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CActionPlanScheduleDlg dialog

class CActionPlanScheduleDlg : public CControllableDialog
{
// Construction
public:
	CActionPlanScheduleDlg(CWnd* pParent = NULL);   // standard constructor
	void m_InitList();

// Dialog Data
	//{{AFX_DATA(CActionPlanScheduleDlg)
	enum { IDD = IDD_DLG_ACTION_PLAN_SCHEDULE };
	CReportCtrl	m_PlanSchedule;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CActionPlanScheduleDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CActionPlanScheduleDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ACTIONPLANSCHEDULEDLG_H__753E7F54_E537_4170_9754_B0C80E72613D__INCLUDED_)
