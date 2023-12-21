

#if !defined(AFX_KPEOPESTATUVIEW_H__1DD0B951_6ADE_4E8D_8212_42A16993EB6D__INCLUDED_)
#define AFX_KPEOPESTATUVIEW_H__1DD0B951_6ADE_4E8D_8212_42A16993EB6D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// KPEOPEStatuView.h : header file
//


#include "ReportCtrl.h"

#include "CorbaIwClient.h"
#include <AFXTEMPL.H>

#include "ResizableFormView.h"
/////////////////////////////////////////////////////////////////////////////
// CKPEOPEStatuView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#define WM_RELOAD_OPE_ALARM_KPE WM_USER+801


struct OPE_STAUTS_Filter_struct_KPE
{
	bool tid;
	bool lus;
	bool avms;
	bool evms;
	bool tvms;
	bool tled;
	bool tfs;
	bool vsl;
	bool cctc;
	bool bar;
	bool aidc;
	bool all;
	//WangDa added for MCE version
	bool midc;
	bool avmm;
	bool evmm;
	bool mvms;
	bool vslm;
	bool tclm;
	bool tfsm;
};

class CIWApp;
class CKPEOPEStatuView : public CResizableFormView
{
protected:
	CKPEOPEStatuView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CKPEOPEStatuView);
    OPE_STAUTS_Filter_struct_KPE  m_bFilter; 

	CMDIChildWnd *pParentFrame;	
    
	void InitList();
    void GetCurrentOPEStatus();
    CWinThread *pOPEStatusThread;
    CIWErrorLog log;
	CMap<CString, LPCSTR,itransport::KPEEqtStatus,itransport::KPEEqtStatus& > kpe_ope_status_map;

	static UINT LoadOPEStatusThread(LPVOID pParam);
     CIWApp *pApp ;
     CMainFrame* pFrame ;
 
	 void InsertNewItem(itransport::KPEEqtStatus_var ope_status);
	 void UpdateCount();
     void InitFilter();
	 void FilterList();
	 bool IsInsertItem(CString sEQTID);
private:

   LRESULT RetrieveOPEAlarm(WPARAM wParam, LPARAM lParam);
// Form Data
public:
	//{{AFX_DATA(CKPEOPEStatuView)
	enum { IDD = IDD_VIEW_EQT_OPE_ALARM_KPE };
	CReportCtrl	m_List;
	CString	m_sCandidate;
	//}}AFX_DATA

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CKPEOPEStatuView)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	virtual ~CKPEOPEStatuView();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CKPEOPEStatuView)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnButtonKpeopeSearch();
	afx_msg void OnButtonKpeopeRefresh();
	afx_msg void OnButtonKpeopeReset();
	afx_msg void OnButtonKpeopeFilter();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_KPEOPESTATUVIEW_H__1DD0B951_6ADE_4E8D_8212_42A16993EB6D__INCLUDED_)
