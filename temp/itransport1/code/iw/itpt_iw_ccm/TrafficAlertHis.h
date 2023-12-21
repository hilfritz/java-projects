#if !defined(AFX_TRAFFICALERTHIS_H__680EDFBD_601C_11D7_8D2C_00B0D0A11347__INCLUDED_)
#define AFX_TRAFFICALERTHIS_H__680EDFBD_601C_11D7_8D2C_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TrafficAlertHis.h : header file
//

#include"MainFrm.h"
#include "PrntReport.h"
#include "ResizableFormView.h"
#include "ReportCtrl.h"

/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertHis dialog

class CTrafficAlertHis : public CResizableFormView // CFormView
{
public:
	CMDIChildWnd *pParentFrame;

	// Construction
protected:
	CTrafficAlertHis();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CTrafficAlertHis)

// Dialog Data
	//{{AFX_DATA(CTrafficAlertHis)
	enum { IDD = IDD_DLG_TRAFFIC_ALERT_HIS };
	CStatic	m_cCount;
	CButton	m_ViewGis;
	CReportCtrl	m_TrafficAlertList;
	CBitmapButton	m_StartTimeBn;
	CBitmapButton	m_EndTimeBn;
	CStatic	m_HisTrafficViewET;
	CStatic	m_HisTrafficViewST;
	//}}AFX_DATA

public:
	long lStart_Time_In_Secs;
	long lEnd_Time_In_Secs;

	CArray <CGlobeVar::ST_TrafficAlertData, CGlobeVar::ST_TrafficAlertData> trafficAlertData;

	void OnFilterTrafficAlert();
	void UpdateViewData(int nItem);
	void InsertRecord(CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct);
	void InitFilter();

private:
	CPrntReport m_PrntReport;

protected:
	virtual ~CTrafficAlertHis();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTrafficAlertHis)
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

	// Generated message map functions
	//{{AFX_MSG(CTrafficAlertHis)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnTrabtnStartTime();
	afx_msg void OnTrabtnEndTime();
	afx_msg void OnTraStartTime();
	afx_msg void OnTraEndTime();
	afx_msg void OnClose();
	afx_msg void OnFilterSearch();
	afx_msg void OnFilter();
	afx_msg void OnClickFilterlist(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnViewGis();
	afx_msg void OnFilePrintReport();
	afx_msg void OnHelp();
	afx_msg void OnHelpFinder();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	static UINT GetTrafficAlertHisThread(LPVOID pParam);

private:
	CIWApp *pApp;
	CMainFrame *pFrame;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TRAFFICALERTHIS_H__680EDFBD_601C_11D7_8D2C_00B0D0A11347__INCLUDED_)
