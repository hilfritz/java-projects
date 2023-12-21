//{{AFX_INCLUDES()
//}}AFX_INCLUDES
#if !defined(AFX_72HOURWORKORDERVIEW_H__8CBB88A5_07D8_4E25_BE93_8F02C40F3C58__INCLUDED_)
#define AFX_72HOURWORKORDERVIEW_H__8CBB88A5_07D8_4E25_BE93_8F02C40F3C58__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// 72HourWorkOrderView.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// C72HourWorkOrderView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#include "ReportCtrl.h"
#include "WorkOrderView.h"
#include "ResizableFormView.h"

class CIWApp;
class C72HourWorkOrderView : public CResizableFormView // CFormView
{
public:
		void InsertNewAlarm(itransport::UMH_ITPT_WO_var wk_order);
		void UpdateWorkOrder(itransport::UMH_ITPT_WO_var wk_order);
		void RemoveWorkOrder(itransport::UMH_ITPT_WO_var wk_order);

private:
	void UpdateCount();
	CString GetHierarchyDesc(long nID);
		bool IsInsertItem(CString sAlarmID);
		void GetWorkOrder();
		void InitList();
		void FilterWorkOrder();
		WORK_ORDER_Filter_struct m_filter;
protected:
	C72HourWorkOrderView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(C72HourWorkOrderView)

// Form Data
public:
	//{{AFX_DATA(C72HourWorkOrderView)
	enum { IDD = IDD_WOMAINGUI_DIALOG };
	CReportCtrl	m_List;
	//}}AFX_DATA

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(C72HourWorkOrderView)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	CMDIChildWnd *pParentFrame;	
	virtual ~C72HourWorkOrderView();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(C72HourWorkOrderView)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnButtonWoFilter();
	afx_msg void OnDblclkTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CIWApp *pApp;
	CMainFrame *pFrame;
	//CArray<void *, void *> ptrDlgArray;

};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_72HOURWORKORDERVIEW_H__8CBB88A5_07D8_4E25_BE93_8F02C40F3C58__INCLUDED_)
