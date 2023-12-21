#if !defined(AFX_HISTWORKORDERVIEW_H__5E3F1330_FC95_486A_B68A_89525586ADA7__INCLUDED_)
#define AFX_HISTWORKORDERVIEW_H__5E3F1330_FC95_486A_B68A_89525586ADA7__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// HistWorkOrderView.h : header file
//
#include "ReportCtrl.h"
#include "WorkOrderView.h"
#include "UMHandling.h"


#include "ResizableFormView.h"

/////////////////////////////////////////////////////////////////////////////
// CHistWorkOrderView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

class CHistWorkOrderView : public CResizableFormView // CFormView
{
protected:
	CHistWorkOrderView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CHistWorkOrderView)

// Form Data
public:
	//{{AFX_DATA(CHistWorkOrderView)
	enum { IDD = IDD_VIEW_WORK_ORDER_HIST };
		// NOTE: the ClassWizard will add data members here

	CStatic	m_cCount;
	CStatic	m_IrEndTime;
	CStatic	m_IrStartTime;
	CBitmapButton	m_BtnEt;
	CBitmapButton	m_BtnSt;
	CReportCtrl	m_List;
	//}}AFX_DATA

// Attributes
public:

// Operations
public:
	CMDIChildWnd *pParentFrame;	

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CHistWorkOrderView)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	virtual ~CHistWorkOrderView();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CHistWorkOrderView)
	afx_msg void OnSrtTime();
	afx_msg void OnBtnStime();
	afx_msg void OnEnTme();
	afx_msg void OnBtnEtime();
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnOK();
	afx_msg void OnFilter();
	afx_msg void OnDblclkHisList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnSearch();
	afx_msg void OnClose();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	static UINT GetHistWOThread(LPVOID pParam);
	CString GetHierarchyDesc(long nID);
	bool IsInsertItem(CString sAlarmID);
	void InsertNewAlarm(itransport::UMH_ITPT_WO_var wk_order);


	void FilterWorkOrder();
	void InitList();

	long lStart_Time_In_Secs;
	long lEnd_Time_In_Secs;

	WORK_ORDER_Filter_struct m_filter;


//	CArray<void *, void *> ptrDlgArray;

};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_HISTWORKORDERVIEW_H__5E3F1330_FC95_486A_B68A_89525586ADA7__INCLUDED_)
