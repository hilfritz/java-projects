#if !defined(AFX_ELSALLVIEW_H__E892043B_0DEB_4005_8F20_3DD74FF03AF3__INCLUDED_)
#define AFX_ELSALLVIEW_H__E892043B_0DEB_4005_8F20_3DD74FF03AF3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ElsAllView.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CElsAllView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#include <vector>
#include "XTabCtrl.h"
#include "ElsExpressBaseDlg.h"
#include "ElsArterialBaseDlg.h"

#include "Els2Dlg.h"
#include "Els3Dlg.h"
#include "Els3JunctionDlg.h"
#include "Els4Dlg.h"
#include "IRDataBase.h"
#include "IWErrorLog.h"

#define WM_DISABLE_PRE_IP		WM_USER+501
#define WM_SET_ACTIVE_IP_ID		WM_USER+502
#define WM_FILL_IN_IP_CONTENT	WM_USER+503
#define WM_SET_ACTIVE_AP_ID1    WM_USER+504
#define WM_SET_ACTIVE_AP_ID2    WM_USER+505
#define WM_SET_MANUAL_BUTTON    WM_USER+506

#define WM_FILL_IN_AP_CONTENT	WM_USER+507

//added by XS
const int DRAWWIDTH = 4000;
const int DRAWHEIGHT = 6000;

class CControllableDialog;
class CIWApp;
class CElsAllView : public CFormView
{
	protected:
		CElsAllView();           // protected constructor used by dynamic creation
		DECLARE_DYNCREATE(CElsAllView)

			// Form Data
	public:
			//{{AFX_DATA(CElsAllView)
	enum { IDD = IDD_VIEW_ELS_ALL };
	CButton	m_bRemoveIR;
	CXTabCtrl	m_TabCtl;
	//}}AFX_DATA

			// Attributes
	public:
			CIWApp *pApp;
			CMainFrame *pFrame;

			std::vector<CString> sElsTypeTitle;  // 3 KPE IR 30-> 36

			bool bEditEnable;          //10/10/2005
			CElsExpressBaseDlg  m_ElsExpressBaseDlg;
			CElsArterialBaseDlg m_ElsArterialBaseDlg;
			CEls2Dlg            m_pElsDlg2;
			CEls3Dlg            m_pElsDlg3;
			CEls3JunctionDlg    m_pElsJunctionDlg3;
			CEls4Dlg            m_pElsDlg4;
			int eElsType;
			BOOL bInit;
			CIRDataAccident				cIrDataAccident;
			CIRDataDiversion			cIrDataDiversion;
			CIRDataMiscellaneous		cIrDataMiscellaneous;
			CIRDataObstacle				cIrDataObstacle;
			CIRDataRoadBlock			cIrDataRoadBlock;
			CIRDataRoadWork				cIrDataRoadWork;
			CIRDataSlowTraffic			cIrDataSlowTraffic;
			CIRDataUnattendedVehicle	cIrDataUnattendedVehicle;
			CIRDataVehicleBreakdown		cIrDataVehicleBreakdown;
			CIRDataWeather				cIrDataWeather;

			CIRDataSlowTraffic cIrDataJunction2;
			CIRDataSlowTraffic cIrDataJunction3;
			CIRDataSlowTraffic cIrDataJunction4;

			/// KPE IR 01/10/2005
			CIRDataFire cIrDataFire;
			CIRDataPlantFailure cIrDataPlantFailure;
			CIRDataReverseFlow cIrDataReverseFlow;
			CIWErrorLog log;

			void InitDialog();
			void InitPosition();
			BOOL bInitFinished;
			CWnd *focusControl;

			CMDIChildWnd *pParentFrame;
			void InitialMenu();

			CString GetAutoFaxRecipient();

			// Operations
	private:
			void SetIrType(int elsType, CIRDataBase* ir);
			void SetGisIrSave(GisProtocol::SendGisIrSave& stSendGisIrSave);
			CIRDataBase* GetIrFromType(int elsType);
			CString sStartPoint, sEndPoint;
			float fStartPoint, fEndPoint;

	public:
			void EnableSaveButton(BOOL bEnable);
			static void InitlizeCCMCriticalSection();
			void PrintWindow();
			void OnPrintActiveWindow();
			void StartPrintPreview();
			void StartPrint();
			void SetCurCongestionStatus(bool bStatus);
			bool GetCurCongestionStatus();
			long GetIRID();
			void SetIRID(long ir_id);
			CString GetELS_ID1();
			CString GetELS_ID2();
			void m_HandleImplementReply(CString strReply);
			CString sCurrentIRType;
			bool CloseIRWindow();
			CString GetCurrentIRStatus();
			CString GetIR_ID();
			void UpdateElS_ID2(long ELS_ID1, long ELS_ID2);
			void UpdateELS_ID1(long IR_ID, long ELS_ID1);
			int SendIR(CIRDataBase *pIrIncident, bool &bOverStatus);
			int SendIR(CIRDataBase *pIrIncident1, CIRDataBase *pIrIncident2, CIRDataBase *pIrIncident3, CIRDataBase *pIrIncident4, bool &bOverStatus);
			int SendJunctionIR(JunctionType junctionType, CIRDataBase *pIrIncident1, CIRDataBase *pIrIncident2, CIRDataBase *pIrIncident3, CIRDataBase *pIrIncident4, bool &bOverStatus);
			int SaveExpressIR(CIRDataBase *pIrIncident);
			int SaveArterialIR(CIRDataBase *pIrIncident);
			int SaveJunctionIR(JunctionType junctionType, CIRDataBase *pIrIncident1, CIRDataBase *pIrIncident2, CIRDataBase *pIrIncident3, CIRDataBase *pIrIncident4);
			void UpdateIPAction();

			bool GetAutoFaxStatus();
			void SetAutoFaxStatus(bool bStatus);

			LRESULT  SetActiveIPID(WPARAM wParam, LPARAM lParam);
			LRESULT  SetActiveAPID1(WPARAM wParam, LPARAM lParam);
			LRESULT  SetActiveAPID2(WPARAM wParam, LPARAM lParam);
			LRESULT  DisablePreIP(WPARAM wParam, LPARAM lParam);
			LRESULT  Fill_IP_CONTENT(WPARAM wParam, LPARAM lParam);
			LRESULT  SetManualControlButtonStatus(WPARAM wParam, LPARAM lParam);

			LRESULT  Fill_AP_CONTENT(WPARAM wParam, LPARAM lParam);
			// Overrides
			// ClassWizard generated virtual function overrides
			//{{AFX_VIRTUAL(CElsAllView)
	public:
			virtual void OnInitialUpdate();
			virtual void OnPrepareDC(CDC* pDC, CPrintInfo* pInfo = NULL);
	protected:
			virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
			virtual void OnActivateView(BOOL bActivate, CView* pActivateView, CView* pDeactiveView);
			virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
			virtual void OnPrint(CDC* pDC, CPrintInfo* pInfo);
			virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
			//}}AFX_VIRTUAL


			// Implementation
	protected:
			BOOL CreateContent(CDC* pDC);
			int CreateContentHeader(CDC *pDC);/* ver 6.33 - IR Printing */
			BOOL CreateContent_Tow(CDC* pDC); /* ver 6.33 - IR Printing */
			BOOL CreateContent_Event(CDC *pDC); /* ver 6.33 - IR Printing */
			BOOL CreateContent_Event_Ext(CDC *pDC); /* ver 6.33 - IR Printing */
			BOOL CreateContent_Event_Ext_2(CDC *pDC); /* ver 6.33 - IR Printing */
			BOOL CreateContent_Event_Ext_3(CDC *pDC); /* ver 6.33 - IR Printing */
			BOOL CreateContent_Event_Ext_4(CDC *pDC); /* ver 6.36 - IR Printing */
			BOOL CreateContent_Event_Ext_5(CDC *pDC); /* ver 6.36 - IR Printing */
			BOOL CreateContent_Event_Ext_6(CDC *pDC); /* ver 6.36 - IR Printing */
			BOOL CreateContent_Event_Ext_7(CDC *pDC); /* ver 6.36 - IR Printing */


			virtual ~CElsAllView();
			//added by XS
			int m_NumCols, m_NumRows;
			int m_PageHeight, m_PageWidth;

#ifdef _DEBUG
			virtual void AssertValid() const;
			virtual void Dump(CDumpContext& dc) const;
#endif

			// Generated message map functions
			//{{AFX_MSG(CElsAllView)
			afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
			afx_msg void OnSave();
			afx_msg void OnCloseDialog();
			afx_msg void OnHelp();
			afx_msg void OnHelpFinder();
			afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
			afx_msg void OnIrPrintPreview();
			afx_msg void OnIrPrint();
	afx_msg void OnRemoveirfromweb();
	//}}AFX_MSG
			DECLARE_MESSAGE_MAP()
	private:
		bool IsIPCtlEnabled();
		bool bCurCongestionStatus;
		long cur_ir_id;
		void APCommandReply(CString strReply);
		void IPCommandReply(CString strReply);
		//added by XS
		CString GetIRTitle(int elsType);
		int ExpresswayPrintView(CDC *pDC, int YCoor);
		int ArteriaPrintView(CDC *pDC, int YCoor);
		CString GetEndTime();
		CString GetStartTime();
		CString GetLocationType();
		CString GetUpNodeDistance();
		CString GetUpSiteID();
		CString GetDownSite();
		CString GetUpNode();
		CString GetDownNode();
		CString GetDirection();
		CString GetStartPoint();
		CString GetEndPoint();
		CString GetImageCaptured();
		CString GetSource();
		CString GetLaneBlockage();
		CString GetIRLinkID(); /* ver 6.36 IR printing get link IR ID*/
		int CreateSubContent(CDC *pDC, int YCoor);

		BOOL IsExpresswayIR();
		BOOL IsArterialIR();
		BOOL IsTunnelIR();
		BOOL IsEAIR();
		BOOL IsJunctionIR();

		bool bAutoFaxStatus;

	private:
		void SetTimeRemoveToShoulderFlag();
		void SetTowFlag();
		CIWErrorLog Log;
		static CRITICAL_SECTION CriticalSection; 
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELSALLVIEW_H__E892043B_0DEB_4005_8F20_3DD74FF03AF3__INCLUDED_)
