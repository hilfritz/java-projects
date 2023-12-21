#if !defined(AFX_NORTSTATUSVIEW_H__B1FBFF8F_0511_488E_B81B_19CE055AFAAC__INCLUDED_)
#define AFX_NORTSTATUSVIEW_H__B1FBFF8F_0511_488E_B81B_19CE055AFAAC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// NoRTStatusView.h : header file
//

#include "ReportCtrl.h"
#include "ResizableFormView.h"
#include "NoAttrListFilterDlg.h"
/////////////////////////////////////////////////////////////////////////////
// CNoRTStatusView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

class CNoRTStatusView : public CResizableFormView
{
protected:
	CNoRTStatusView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CNoRTStatusView)

	CMDIChildWnd *pParentFrame;	
	CIWApp *pApp ;
    CMainFrame* pFrame ;

	void InitList();
	CIWErrorLog log;
	CNoAttrListFilterDlg m_Filter;

	CArray <itransport::EMAS_NoRT_Struct, itransport::EMAS_NoRT_Struct> noRTAttrData; 
	void GetCurrentNoAttrList();
	void InsertRecord(itransport::EMAS_NoRT_Struct _no_rt);
	void UpdateCount();
	CString GetCodeDescription(CString sTemp);
	
    bool FilterListItem(itransport::EMAS_NoRT_Struct _struct);
    bool SetEqptTypeFiltering(itransport::EMAS_NoRT_Struct _struct);
	bool SetZoneFiltering(itransport::EMAS_NoRT_Struct _struct);
		
// Form Data
public:
	//{{AFX_DATA(CNoRTStatusView)
	enum { IDD = IDD_VIEW_EQT_OPE_NO_RT };
	CReportCtrl	m_NoRTList;
	//}}AFX_DATA

// Attributes
public:

// Operations
public:



// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CNoRTStatusView)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	virtual ~CNoRTStatusView();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CNoRTStatusView)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnButtonNoRTAck();
	afx_msg void OnButtonNoRTViewGIS();
	afx_msg void OnButtonNoRTRefresh();
	afx_msg void OnDblclkNoRtList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnFilter();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_NORTSTATUSVIEW_H__B1FBFF8F_0511_488E_B81B_19CE055AFAAC__INCLUDED_)
