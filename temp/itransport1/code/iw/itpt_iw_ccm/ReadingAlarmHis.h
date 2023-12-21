#if !defined(AFX_READINGALARMHIS_H__CE9A0B38_E676_4F74_8945_1BD0C480DF9E__INCLUDED_)
#define AFX_READINGALARMHIS_H__CE9A0B38_E676_4F74_8945_1BD0C480DF9E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ReadingAlarmHis.h : header file
//

#include "ReportCtrl.h"

#include "PrntReport.h"		//*YL*

/////////////////////////////////////////////////////////////////////////////
// CReadingAlarmHis form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#include "ResizableFormView.h"

class CReadingAlarmHis : public CResizableFormView //CFormView
{
protected:
	CReadingAlarmHis();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CReadingAlarmHis)

// Form Data
public:
	//{{AFX_DATA(CReadingAlarmHis)
	enum { IDD = IDD_VIEW_READINGALARMHIS };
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
	//{{AFX_VIRTUAL(CReadingAlarmHis)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
	virtual void OnPrint(CDC* pDC, CPrintInfo* pInfo);
	virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
	//}}AFX_VIRTUAL

// Implementation
protected:
	virtual ~CReadingAlarmHis();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CReadingAlarmHis)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnSrtTime();
	afx_msg void OnEnTme();
	afx_msg void OnBtnStime();
	afx_msg void OnBtnEtime();
	afx_msg void OnSearch();
	afx_msg void OnViewGis();
	afx_msg void OnFilter();
	afx_msg void OnFilePrintReport();
	afx_msg void OnClose();
	afx_msg void OnHelp();
	afx_msg void OnHelpFinder();
	afx_msg void OnDblclkHisList(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:

	

private:
	static UINT GetReadingAlarmThread(LPVOID pParam);
	CReadingAlarmHandling* pReadingAlarmHandling;
	void InsertRecord(Reading_Alarm_PMCS reading_alarm_pmcs);
	void InsertRecord(Reading_Alarm_Fire reading_alarm_fire);
	void InsertRecord(Reading_Alarm_ST reading_alarm_st);
	void DisplayFilterResult();
	void SetEMASEqtFlag();
	void InitializeDlg();
	
	long lStart_Time_In_Secs;
	long lEnd_Time_In_Secs;

	CPrntReport m_PrntReport;	//for report printing	//*YL*
};

	
/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_READINGALARMHIS_H__CE9A0B38_E676_4F74_8945_1BD0C480DF9E__INCLUDED_)
