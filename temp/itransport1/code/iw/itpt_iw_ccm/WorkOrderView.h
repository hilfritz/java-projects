#if !defined(AFX_WORKORDERVIEW_H__2DA7CDB0_1B5B_494F_8F97_03B8347FFCEE__INCLUDED_)
#define AFX_WORKORDERVIEW_H__2DA7CDB0_1B5B_494F_8F97_03B8347FFCEE__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WorkOrderView.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CWorkOrderView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#include "ReportCtrl.h"

#include "ResizableFormView.h"

struct WORK_ORDER_Filter_struct
{
		bool emas;
		bool ea;
		bool jeye;
		bool call_in;
		bool glide;
		bool trafficscan;
		bool umh;
		bool fct;
		bool all;
};

class CIWApp;
class CWorkOrderView : public CResizableFormView //CFormView
{
private:
		WORK_ORDER_Filter_struct m_filter;
protected:
	CWorkOrderView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CWorkOrderView)

// Form Data
public:
	//{{AFX_DATA(CWorkOrderView)
	enum { IDD = IDD_VIEW_WORKORDER };
	CReportCtrl	m_List;
	//}}AFX_DATA

// Attributes
public:

// Operations
public:
	//void InsertNewAlarm(CCM_UMH_ITPT_WO wk_order);
	void InsertNewAlarm(itransport::UMH_ITPT_WO_var wk_order);
	void UpdateWorkOrder(itransport::UMH_ITPT_WO_var wk_order);
	void RemoveWorkOrder(itransport::UMH_ITPT_WO_var wk_order);
	void GetWorkOrder();
// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWorkOrderView)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	void InitList();
	virtual ~CWorkOrderView();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif
	CMDIChildWnd *pParentFrame;
	// Generated message map functions
	//{{AFX_MSG(CWorkOrderView)
	afx_msg void OnDestroy();
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnButtonWoFilter();
	afx_msg void OnDblclkTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CIWApp *pApp;
	CMainFrame *pFrame;
	void UpdateCount();
	CString GetHierarchyDesc(long nID);
	bool IsInsertItem(CString sAlarmID);

	void FilterWorkOrder();

	// this array is added to release the memeory of doouble click
//	CArray<void *, void *> ptrDlgArray;
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_WORKORDERVIEW_H__2DA7CDB0_1B5B_494F_8F97_03B8347FFCEE__INCLUDED_)
