#if !defined(AFX_ELS3JUNCTIONDLG_H__AA548616_CD59_4F1C_AC11_321C4C9569A4__INCLUDED_)
#define AFX_ELS3JUNCTIONDLG_H__AA548616_CD59_4F1C_AC11_321C4C9569A4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els3JunctionDlg.h : header file
// Copyright Steria Asia Pte Ltd 2010
// Author: Dinh Khac Thanh
#include "GisProtocol.h"
#include "IRDataBase.h"

/////////////////////////////////////////////////////////////////////////////
// CEls3JunctionDlg dialog

enum JunctionType
{
	T_JUNCTION_SPECIAL = 2,
	T_JUNCTION = 3,  //3 approaches
	CROSS_JUNCTION = 4  //4 approaches
};

class CEls3JunctionDlg : public CDialog
{
	// Construction
	public:
		CEls3JunctionDlg(CWnd* pParent = NULL);   // standard constructor
		void SetJunctionType(JunctionType type);
		JunctionType GetJunctionType() { return m_junctionType; }
		void DisableEditFields(BOOL flag);
		void SetTextField1(CIRDataBase *pIrIncident);
		void SetTextField2(CIRDataBase *pIrIncident);
		void SetTextField3(CIRDataBase *pIrIncident);
		void SetTextField4(CIRDataBase *pIrIncident);

		bool RetrieveData1(CIRDataBase *pIrIncident);
		bool RetrieveData2(CIRDataBase *pIrIncident);
		bool RetrieveData3(CIRDataBase *pIrIncident);
		bool RetrieveData4(CIRDataBase *pIrIncident);
		void SetRemovalTime(CIRDataBase *pIrIncident);

		void SetIrRecHeader1(GisProtocol::RecGisIrJcr& stGisIrJcr);
		void SetIrRecHeader2(GisProtocol::RecGisIrJcr& stGisIrJcr);
		void SetIrRecHeader3(GisProtocol::RecGisIrJcr& stGisIrJcr);
		void SetIrRecHeader4(GisProtocol::RecGisIrJcr& stGisIrJcr);

		void SetIrRecEndPoint1(GisProtocol::RecGisIrJce& stGisIrJce);
		void SetIrRecEndPoint2(GisProtocol::RecGisIrJce& stGisIrJce);
		void SetIrRecEndPoint3(GisProtocol::RecGisIrJce& stGisIrJce);
		void SetIrRecEndPoint4(GisProtocol::RecGisIrJce& stGisIrJce);

		int GetCongestionEndTime1() const { return m_tEndTimeA; }
		int GetCongestionEndTime2() const { return m_tEndTimeB; }
		int GetCongestionEndTime3() const { return m_tEndTimeC; }
		int GetCongestionEndTime4() const { return m_tEndTimeD; }

		CString GetConEndPoint1X();
		CString GetConEndPoint1Y();
		CString GetConEndPoint2X();
		CString GetConEndPoint2Y();
		CString GetConEndPoint3X();
		CString GetConEndPoint3Y();
		CString GetConEndPoint4X();
		CString GetConEndPoint4Y();

		int GetDir1();
		int GetDir2();
		int GetDir3();
		int GetDir4();

		CString GetConStartPointKm1();
		CString GetConStartPointKm2();
		CString GetConStartPointKm3();
		CString GetConStartPointKm4();

		CString GetRoadName1();
		CString GetRoadName2();
		CString GetRoadName3();
		CString GetRoadName4();

		BOOL GetCongestionStatus1();
		BOOL GetCongestionStatus2();
		BOOL GetCongestionStatus3();
		BOOL GetCongestionStatus4();

		void SetIrSubIncident1(CIRDataBase* pIrIncident)
		{
			irSubIncident1 = *pIrIncident;
		}

		void SetIrSubIncident2(CIRDataBase* pIrIncident)
		{
			irSubIncident2 = *pIrIncident;
		}

		void SetIrSubIncident3(CIRDataBase* pIrIncident)
		{
			irSubIncident3 = *pIrIncident;
		}

		int CreateContent(CDC *pDC, int YCoor);
		struct IrRec
		{
			int 	id;
			int     DIR;
			CString ROAD_NAME;
			int noOfLanes;
			CString Loc_Detail;
			BYTE  LCC;
			BYTE ZONE_ID;

			long LINK_ID;
			long upNodeId;
			CString sUpNodeDesc;
			long upNodeSiteId;
			long downNodeId;
			CString sDownNodeDesc;
			long downNodeSiteId;
			long DIST_TO_UPNODE;
			float  DIST_TO_UP_LINK;

			CString sConStartPointKm;
			CString sConEndPointX;
			CString sConEndPointY;
			double  Q_END_X_COOR;
			double  Q_END_Y_COOR;
			double  Q_END_POINT;
			long    START_TIME;
			long    END_TIME;
			long    TIME_OF_REMOVAL; //only applicable for stIrRec1
			bool    CONGT_STATUS;
			bool simulated;
		};

		bool newJunctionIr;
	private:
		JunctionType m_junctionType;
		CString GetLaneBlockage(int noOfLanes);
		void SetIrRecEndPoint(IrRec& stIrRec, GisProtocol::RecGisIrJce&  stGisIrJce);
		void SyncSimulatedFlag();
		void SetTextField(CIRDataBase *pIrIncident, IrRec& irRec);
		bool RetrieveData(CIRDataBase *pIrIncident, IrRec& irRec);
		void ShowError(int error);
		void ShowDebugInfo(int direction, double startKm, double congEndKm);
		void InitIrRec(IrRec& irRec);
		void FillRoadNames();
		void SetCurCongestionStatus();
		void EnableGroupA(BOOL enable);
		void EnableGroupB(BOOL enable);
		void EnableGroupC(BOOL enable);
		void EnableGroupD(BOOL enable);
		CString GetCurrTime(time_t& time);
		CString GetCurrTimeDlg(time_t& time);
		bool VerifyDirection(IrRec& irRec);
		bool VerifyDirection(CIRDataBase* pIrIncident);
		time_t  Removed_To_Shoulder_Time; // time in second, should be *1000 before sending out
		time_t m_tStartTimeA;
		time_t m_tStartTimeB;
		time_t m_tStartTimeC;
		time_t m_tStartTimeD;
		time_t m_tEndTimeA;
		time_t m_tEndTimeB;
		time_t m_tEndTimeC;
		time_t m_tEndTimeD;

		CIRDataBase irSubIncident1;
		CIRDataBase irSubIncident2;
		CIRDataBase irSubIncident3;
	public:
		IrRec stIrRec1;
		IrRec stIrRec2;
		IrRec stIrRec3;
		IrRec stIrRec4;
		// Dialog Data
		//{{AFX_DATA(CEls3JunctionDlg)
		enum { IDD = IDD_DLG_ELS_MONITORING_JUNCTION };
		CButton	m_info4;
		CButton	m_info3;
		CButton	m_info2;
		CButton	m_info1;
		CButton	m_junctionTypeBtn;
		CStatic	m_timeMovedToShoulder;
		CEdit	m_FaxComments;
		CBitmapButton	m_timeMovedToShoulderBtn;
		CEdit	m_roadNameD;
		CEdit	m_roadNameC;
		CEdit	m_roadNameB;
		CEdit	m_roadNameA;
		CButton	m_CheckAutoFax;
		CStatic	m_startTimeD;
		CStatic	m_startTimeC;
		CStatic	m_startTimeB;
		CStatic	m_endTimeLblD;
		CStatic	m_endTimeLblC;
		CStatic	m_endTimeLblB;
		CStatic	m_endTimeLblA;
		CEdit	m_endPointC;
		CStatic	m_startTimeA;
		CStatic	m_startTimeLblD;
		CStatic	m_startTimeLblC;
		CStatic	m_startTimeLblB;
		CStatic	m_startTimeLblA;
		CBitmapButton m_startTimeBtnD;
		CBitmapButton m_startTimeBtnC;
		CBitmapButton m_startTimeBtnB;
		CBitmapButton m_startTimeBtnA;
		CStatic	m_roadNameLblD;
		CStatic	m_roadNameLblC;
		CStatic	m_roadNameLblB;
		CStatic	m_roadNameLblA;
		CStatic	m_endTimeD;
		CStatic	m_endTimeB;
		CStatic	m_endTimeC;
		CStatic	m_endTimeA;
		CBitmapButton	m_endTimeBtnD;
		CBitmapButton	m_endTimeBtnC;
		CBitmapButton	m_endTimeBtnB;
		CBitmapButton	m_endTimeBtnA;
		CEdit	m_endPointD;
		CEdit	m_endPointB;
		CEdit	m_endPointA;
		CStatic	m_endPointLblD;
		CStatic	m_endPointLblC;
		CStatic	m_endPointLblB;
		CStatic	m_endPointLblA;
		CButton	m_congestChkBoxD;
		CButton	m_congestChkBoxC;
		CButton	m_congestChkBoxB;
		CButton	m_congestChkBoxA;
		//}}AFX_DATA

		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CEls3JunctionDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
		//}}AFX_VIRTUAL

		// Implementation
	protected:
		// Generated message map functions
		//{{AFX_MSG(CEls3JunctionDlg)
		virtual BOOL OnInitDialog();
		afx_msg void OnTimeRemovedToShoulderSet();
		afx_msg void OnStarttimeBtnA();
		afx_msg void OnEndtimeBtnA();
		afx_msg void OnStarttimeBtnB();
		afx_msg void OnEndtimeBtnB();
		afx_msg void OnStarttimeBtnC();
		afx_msg void OnEndtimeBtnC();
		afx_msg void OnStarttimeBtnD();
		afx_msg void OnEndtimeBtnD();
		afx_msg void OnEndtimeA();
		afx_msg void OnEndtimeB();
		afx_msg void OnEndtimeC();
		afx_msg void OnEndtimeD();
		afx_msg void OnStarttimeA();
		afx_msg void OnStarttimeB();
		afx_msg void OnStarttimeC();
		afx_msg void OnStarttimeD();
		afx_msg void OnCongestAChk();
		afx_msg void OnCongestBChk();
		afx_msg void OnCongestCChk();
		afx_msg void OnCongestDChk();
		afx_msg void OnTimeRemovedToShoulder();
		afx_msg void OnFaxremarkCheck();
		afx_msg void OnJunctionType();
		afx_msg void OnInfo1();
		afx_msg void OnInfo2();
		afx_msg void OnInfo3();
		afx_msg void OnInfo4();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS3JUNCTIONDLG_H__AA548616_CD59_4F1C_AC11_321C4C9569A4__INCLUDED_)
