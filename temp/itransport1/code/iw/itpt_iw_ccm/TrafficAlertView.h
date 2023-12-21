#if !defined(AFX_TRAFFICALERTVIEW_H__560799F0_AC05_40D4_A239_C228CB2051A7__INCLUDED_)
#define AFX_TRAFFICALERTVIEW_H__560799F0_AC05_40D4_A239_C228CB2051A7__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TrafficAlertView.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#include"MainFrm.h"
#include "PrntReport.h"			//*YL*



#include "ResizableFormView.h"


class TrafficAlertSnapshot;
class CTrafficAlertView : public CResizableFormView //CFormView
{
	public:

	protected:
		CTrafficAlertView();           // protected constructor used by dynamic creation
		DECLARE_DYNCREATE(CTrafficAlertView)

			// Form Data
	public:
			//{{AFX_DATA(CTrafficAlertView)
			enum { IDD = IDD_VIEW_TRAFFIC_ALERT };
			CButton	m_BtnViewGis;
			CButton	m_BtnCamera;
			CButton	m_AckUnverified;
			CButton	m_AckTrue;
			CButton	m_AckFalse;
			CReportCtrl	m_TrafficAlertList;
			CString	m_sCount;
			//}}AFX_DATA

			// Attributes
	public:
			CMDIChildWnd *pParentFrame;	
			void InitList();


			//CArray <TrafficAlertData, TrafficAlertData> trafficAlertData;	//*YL*
			CArray <CGlobeVar::ST_TrafficAlertData, CGlobeVar::ST_TrafficAlertData> trafficAlertData; //*YL*
			//typedef TrafficAlertData testTrafficData;	//*YL*


			// Operations
	public:
			void InitFilter();
			void OnFilterTrafficAlert();
			BOOL IsTrafficAlertShown(CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct);
			void UpdateViewData(int);
			//void InsertRecord(ST_TrafficAlertData trafficAlertInputStruct);	//*YL*
			void InsertRecord(CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct);	//*YL*
			void RefreshGIS();					//*YL*
			void RefreshGIS(CString sSource, CString sEqtId, CString sLinkId, CString sSegmentId);
			BOOL bInitDlg;						//*YL*
			BOOL bSingleAlert;					//*YL*
			unsigned short rUpdateAlert;		//*YL* (0 = Not Update; 
			//		1 = Update but not displaying;
			//		2 = Update and displaying)

			//WSJ
			//void UponReceiptOfAck(const char* alert_id, long ack_date);				//*YL*
			void UponReceiptOfAck(const char* alert_id, long ack_date, char qualif);	//*YL*
			void DeleteClosedAlerts();

			// Overrides
			// ClassWizard generated virtual function overrides
			//{{AFX_VIRTUAL(CTrafficAlertView)
	public:
			virtual void OnInitialUpdate();
	protected:
			virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
			virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
			virtual void OnPrint(CDC* pDC, CPrintInfo* pInfo);
			virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
			//}}AFX_VIRTUAL


			//*YL*-----------------------------------------------------------
#define T_ALERT_COLUMN_EQT_ID			0
#define T_ALERT_COLUMN_LINK_ID			1
#define T_ALERT_COLUMN_SEGMENT_ID		2
#define T_ALERT_COLUMN_STATUS			3
#define T_ALERT_COLUMN_TIME				4
#define T_ALERT_COLUMN_TRAFFIC_ALERT_ID 5
#define T_ALERT_COLUMN_ROAD_NAME		6
#define T_ALERT_COLUMN_FROM				7
#define T_ALERT_COLUMN_TO				8
#define T_ALERT_COLUMN_ZONE				9
#define T_ALERT_COLUMN_DESCRIPTION		10
#define T_ALERT_COLUMN_SOURCE			11

	public:
			void ReloadTrafficAlert();
			void AlertAcknowledge(char cAckType);
			BOOL IsUpdateNeeded(CString sID);
			CString GetImageFileName(CString sAlertId);

	private:
			CPrntReport m_PrntReport;	//for report printing	//*YL*
			//*YL*-----------------------------------------------------------


			// Implementation
	protected:
			virtual ~CTrafficAlertView();
#ifdef _DEBUG
			virtual void AssertValid() const;
			virtual void Dump(CDumpContext& dc) const;
#endif

	public:
			// Generated message map functions
			//{{AFX_MSG(CTrafficAlertView)
			afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
			afx_msg void OnFilter();
			afx_msg void OnDestroy();
			afx_msg void OnClickTrafficAlertList(NMHDR* pNMHDR, LRESULT* pResult);
			afx_msg void OnAckFalse();
			afx_msg void OnAckTrue();
			afx_msg void OnAckUnverified();
			afx_msg void OnViewGis();
			afx_msg void OnCamera();
			afx_msg void OnFilePrintReport();
			afx_msg void OnHelp();
			afx_msg LRESULT OnSnapshotDlgClosed(WPARAM wParam, LPARAM lParam);
			//}}AFX_MSG
			DECLARE_MESSAGE_MAP()

	private:
				CIWApp *pApp;
				CMainFrame *pFrame;	
				TrafficAlertSnapshot* snapshotDlg;
				bool m_bSnapshotDlgOpen;
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TRAFFICALERTVIEW_H__560799F0_AC05_40D4_A239_C228CB2051A7__INCLUDED_)

