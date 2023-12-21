#if !defined(AFX_EMASOPESTATUVIEW_H__B39F1B97_DFFA_425F_B70D_68FB4D8B6FDD__INCLUDED_)
#define AFX_EMASOPESTATUVIEW_H__B39F1B97_DFFA_425F_B70D_68FB4D8B6FDD__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EMASOPEStatuView.h : header file
//
#include "MainFrm.h"
#include "ReportCtrl.h"


#include "ResizableFormView.h"

/////////////////////////////////////////////////////////////////////////////
// CEMASOPEStatuView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#define WM_RELOAD_OPE_ALARM WM_USER+501

struct OPE_STATUS_Filter_struct
{
	bool nms;	
// 	bool tid;
// 	bool ted;
// 	bool tmd;
// 	bool ttd;
// 	bool tsd;
	bool lus;
	bool traffic;
	bool video;
	bool pmcs;
	bool fire;
	bool web;
	bool emas_ups;
	bool tip;
	bool tep;
	bool ttp;
	bool tsp;
	bool tic;
	bool fe;
	bool scss_wcss;
	bool cte_tunnel_fo;
	bool all;
};

class CEMASOPEStatuView : public CResizableFormView // CFormView
{
private:
	OPE_STATUS_Filter_struct  m_bFilter; 
	LRESULT RetrieveOPEAlarm(WPARAM, LPARAM);
protected:
	CEMASOPEStatuView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CEMASOPEStatuView)

// Form Data
public:
	//{{AFX_DATA(CEMASOPEStatuView)
	enum { IDD = IDD_VIEW_EQT_OPE_ALARM };
	CString	m_sCandidate;
	//}}AFX_DATA

// Attributes
public:

// Operations
public:
	void ReloadOPEAlarm();
	void InsertNewAlarm(itransport::OPE_Status_var ope_status);

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEMASOPEStatuView)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	CMDIChildWnd *pParentFrame;	
	void InitList();
	virtual ~CEMASOPEStatuView();

private:
	void UpdateCount();
	bool CheckSentToUMHMenu(int nSel);
	void InitFilter();
	bool IsInsertItem(CString sAlarmID);
	void GetCurrentOPEStatus();
	void FilterList();
		CReportCtrl	 m_List;
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CEMASOPEStatuView)
	afx_msg void OnButtonEmasopeFilter();
	afx_msg void OnButtonEmasopeRefresh();
	afx_msg void OnButtonEmasopeSearch();
	afx_msg void OnDestroy();
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnRclickTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnSendToUmh();
	afx_msg void OnButtonEmasopeReset();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EMASOPESTATUVIEW_H__B39F1B97_DFFA_425F_B70D_68FB4D8B6FDD__INCLUDED_)
