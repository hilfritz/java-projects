#if !defined(AFX_EAOPESTATUVIEW_H__572B0485_FAB0_4C90_9243_EC2E5ED3D119__INCLUDED_)
#define AFX_EAOPESTATUVIEW_H__572B0485_FAB0_4C90_9243_EC2E5ED3D119__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EAOPEStatuView.h : header file
//

#include "ReportCtrl.h"
#include "ResizableFormView.h"

/////////////////////////////////////////////////////////////////////////////
// CEAOPEStatuView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

struct OPE_STATUS_Filter_EA
{
	bool all;
	bool rvms;
	bool cvms;
	bool dcam;
	bool det;
	bool aircon;
	bool sw;
	bool link;
	bool vms1;
	bool vms2;
	bool cms;
	bool ldt;
	OPE_STATUS_Filter_EA() :
	all(true), rvms(true), cvms(true), dcam(true), det(true), aircon(true),
	sw(true), link(true), vms1(true), vms2(true), cms(true), ldt(true) {}

	CString toString()
	{
		CString t = "true", f = "false";
		return CString("All = ") + (all?t:f) +
			CString("; Rvms = ") + (rvms?t:f) +
			CString("; Cvms = ") + (cvms?t:f) +
			CString("; Dcam = ") + (dcam?t:f) +
			CString("; Det = ") + (det?t:f) +
			CString("; Aircon = ") + (aircon?t:f) +
			CString("; Switch = ") + (sw?t:f) +
			CString("; Link = ") + (link?t:f) +
			CString("; Vms1 = ") + (vms1?t:f) +
			CString("; Vms2 = ") + (vms2?t:f) +
			CString("; Cms = ") + (cms?t:f) +
			CString("; Ldt = ") + (ldt?t:f);
	}
};

class CEAOPEStatuView : public CResizableFormView
{
protected:
	CEAOPEStatuView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CEAOPEStatuView)

	void InitList();
    void InitFilter();
	void FilterList();
    void GetCurrentOPEStatus();
	static UINT LoadOPEStatusThread(LPVOID pParam);

	void InsertNewItem(itransport::EAEqt_Status_var ope_status);
	void UpdateCount();
	bool IsInsertItem(CString sEQTID);

    OPE_STATUS_Filter_EA m_bFilter;
	CWinThread *pOPEStatusThread;
    CIWErrorLog log;
	CMap<CString, LPCSTR, itransport::EAEqt_Status,itransport::EAEqt_Status& > ope_status_map;
	CMDIChildWnd *pParentFrame;	
    CIWApp *pApp ;
    CMainFrame* pFrame ;
private:
   LRESULT RetrieveOPEAlarm(WPARAM wParam, LPARAM lParam);

// Form Data
public:
	//{{AFX_DATA(CEAOPEStatuView)
	enum { IDD = IDD_VIEW_EQT_OPE_ALARM_EA };
	CReportCtrl	m_List;
	CString	m_sCandidate;
	//}}AFX_DATA

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEAOPEStatuView)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	virtual ~CEAOPEStatuView();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CEAOPEStatuView)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnButtonOpeSearch();
	afx_msg void OnButtonOpeRefresh();
	afx_msg void OnButtonOpeReset();
	afx_msg void OnButtonOpeFilter();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EAOPESTATUVIEW_H__572B0485_FAB0_4C90_9243_EC2E5ED3D119__INCLUDED_)
