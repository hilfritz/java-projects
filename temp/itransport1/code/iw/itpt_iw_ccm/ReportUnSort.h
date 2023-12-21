#if !defined(AFX_REPORTUNSORT_H__2C9BA5FE_F3CE_4F3E_BB0E_B5958D81CB3E__INCLUDED_)
#define AFX_REPORTUNSORT_H__2C9BA5FE_F3CE_4F3E_BB0E_B5958D81CB3E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ReportUnSort.h : header file
//
#include "ReportCtrl.h"

/////////////////////////////////////////////////////////////////////////////
// CReportUnSort window

class CReportUnSort : public CReportCtrl
{
// Construction
public:
	CReportUnSort();

// Attributes
public:

// Operations
public:


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CReportUnSort)
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CReportUnSort();

	// Generated message map functions
protected:
	//{{AFX_MSG(CReportUnSort)
	afx_msg void OnColumnClick(NMHDR* pNMHDR, LRESULT* pResult);
	// NOTE - the ClassWizard will add and remove member functions here.
	//}}AFX_MSG

	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_REPORTUNSORT_H__2C9BA5FE_F3CE_4F3E_BB0E_B5958D81CB3E__INCLUDED_)
