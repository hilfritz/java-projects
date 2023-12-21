#if !defined(AFX_ELSEXPRESSBASEDLG_H__1539DEFF_F152_44DE_9D8D_5FDE6697CF08__INCLUDED_)
#define AFX_ELSEXPRESSBASEDLG_H__1539DEFF_F152_44DE_9D8D_5FDE6697CF08__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ElsExpressBaseDlg.h : header file
//

#include "XTabCtrl.h"
#include "ControllableDialog.h"

#include "Els1AccidentDlg.h"
#include "Els1DiversionDlg.h"
#include "Els1MiscellaneousDlg.h"
#include "Els1ObstacleDlg.h"
#include "Els1RoadBlockDlg.h"
#include "Els1Roadworks.h"
#include "Els1SlowTrafficDlg.h"
#include "Els1UnattendedVehiclesDlg.h"
#include "Els1VehBreakdownDlg.h"
#include "Els1WeatherDlg.h"

#include "Els1FireDlg.h"
#include "Els1PlantFailureDlg.h"
#include "Els1ReverseFlowDlg.h"
#include "IWErrorLog.h"


#include <queue>
using namespace std;
/////////////////////////////////////////////////////////////////////////////
// CElsExpressBaseDlg dialog

class CElsExpressBaseDlg : public CControllableDialog
{
// Construction
public:
	CElsExpressBaseDlg(CWnd* pParent = NULL);   // standard constructor

	struct IrRec
	{
		long ELS_ID1;
		long ELS_ID2;
		CString ROAD_NAME;

		CString sStartPointX;
		CString sStartPointY;
		CString sEndPointX;
		CString sEndPointY;
		CString sConPointX;
		CString sConPointY;

		CString sOrigX;
		CString sOrigY;

		float UP_POINT;
		float DN_POINT;
		float Q_END_POINT;
		BYTE  DIR;
		BYTE ZONE_ID;
		CString Loc_Detail;
		BYTE  LCC;
		long DN_LINK_ID;
		long UP_LINK_ID;
		double START_X_COOR;
		double START_Y_COOR;
		double END_X_COOR;
		double END_Y_COOR;
		long   DIST_TO_UPNODE;
		float  DIST_TO_UP_LINK;
		double Q_END_X_COOR;
		double Q_END_Y_COOR;

		double TUNNEL_X_COOR;
		double TUNNEL_Y_COOR;
		CString sTunnelX;
		CString sTunnelY;
		CString sOrigTunX;
		CString sOrigTunY;

		long UP_NODE_ID;
		long DN_NODE_ID;
		long UP_NODE_SITE_ID;
		long DN_NODE_SITE_ID;
		CString DN_NODE_DESC;
		CString UP_NODE_DESC;

		// time info 
		long ir_start_time;
		long ir_end_time;

		//added by XS
		BOOL simulated;
		CString LaneBlockage;

		CString FAX_COMMENTS;
			
		BOOL DISPATCHED_VRS;
		BOOL DISPATCHED_LTM;
		long DISPATCH_VRS_TIME;
		long DISPATCH_LTM_TIME;

		//Newly added for enhancement phase 1
		BOOL important;
	};

	IrRec stIrRec;
	CFormView *pParentView;

	typedef queue<char*> CHARQUEUE;
	CHARQUEUE VeriStatusQue;

	int eElsType;
	CEls1AccidentDlg			m_pElsDlg1Accident;
	CEls1DiversionDlg			m_pElsDlg1Diversion;
	CEls1MiscellaneousDlg		m_pElsDlg1Miscellance;
	CEls1ObstacleDlg			m_pElsDlg1Obstacle;
	CEls1RoadBlockDlg			m_pElsDlg1Roadblock;
	CEls1Roadworks				m_pElsDlg1Roadworks;
	CEls1SlowTrafficDlg			m_pElsDlg1SlowTraffic;
	CEls1UnattendedVehiclesDlg	m_pElsDlg1UnattendVeh;
	CEls1VehBreakdownDlg		m_pElsDlg1VehBreakdown;
	CEls1WeatherDlg				m_pElsDlg1Weather;
     
	CEls1FireDlg				m_pElsDlg1Fire;
	CEls1PlantFailureDlg		m_pElsDlg1PlantFailure;
	CEls1ReverseFlowDlg			m_pElsDlg1ReverseFlow;


	void InitTab();
// Dialog Data
	//{{AFX_DATA(CElsExpressBaseDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_EXPRESS_BASE };
	CButton	m_importantChk;
	CButton       m_cExpand;
	CButton       m_cSimulation;
	CStatic       m_LocationSub;
	CStatic       m_LocationCode;
	CComboBox     m_cVeriState;
	CStatic       m_static_arrow;
	CEdit         m_source_others;
	CComboBox     m_cbo_source;
	CStatic       m_start_time;
	CStatic       m_end_time;
	CEdit         m_RoadName;
	CStatic       m_Direction;
	CStatic       m_Lane2Title;
	CStatic       m_LaneBlockage;
	CStatic       m_ShouldTitle;
	CStatic	      m_Lane7Title;
	CStatic	      m_Lane6Title;
	CStatic       m_Lane5Title;
	CStatic       m_Lane4Title;
	CStatic       m_Lane3Title;
	CStatic       m_Lane1Title;
	CEdit         m_StartPoint;
	CEdit         m_EndPoint;
	CBitmapButton m_StartTimeBn;
	CBitmapButton m_EndTimeBn;
	CStatic       m_Shoulder;
	CStatic	      m_Lane7;
	CStatic	      m_Lane6;//6 and 7 lane added by Zhenbiao - 22/04/2014
	CStatic       m_Lane5;
	CStatic       m_Lane4;
	CStatic       m_Lane3;
	CStatic       m_Lane2;
	CStatic       m_Lane1;
	CXTabCtrl     m_TabCtl;
	CString       m_strIRID;
	CString       m_sRelatedELS;
	CString       m_sSourceOther;
	CString       m_sCAM_ID;
	CButton       m_cDispatchVRS;
	CButton       m_cDispatchLTM;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CElsExpressBaseDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL

	BOOL m_expanded;
	
protected:
	HICON m_hIcon;

public:
	CString GetELS_ID2();
	CString GetCurrentELS_ID();
	CString GetCurrentIRStatus();
	CString GetCurrentIR_ID();
	
	CString GetLaneBlockage(); // ver 6.31
	int IsLaneBlockageValid();

	void ShowLocationType(int iSel, CString loc_detail);
	void ShowEALocationType(int iSel, CString loc_detail);
	void ShowJunctionLocationType(int iSel, CString loc_detail);
	void SetTextField(CIRDataBase *pIrIncident);
	bool RetrieveDlgData(CIRDataBase *pIrIncident);
	#define BMP_MENU_NUMBER1	4 // 4 items in the popup menu currently
	#define BMP_LOGO_NUMBER		6 // 6 logo totally

	int nActualLane;
	int iLaneID;
	CStatic *bmpCurrentBox;
	void OnStaticBmpBox();
	void RedrawBmpBox(CStatic *bmpBox, int idBmp);
	int GetMenuItemIndex(int iCmdID);
	void ShowLaneBlockage(int iNumber);
	void ShowLaneBlockage_NoShoulder(int iNumber);

	void DisableEditFields(BOOL flag);
    void DisableEditFieldsForKPEIR(BOOL flag);

	CBitmap BmpMenuLib1[BMP_LOGO_NUMBER];

	// ***************************************
	// for I/O use -- to|from database

	CString strIR_ID;
	CString strIR_Type;
	CString strELS_D1;
	CString strELS_D2;
	CString strIFM_AP_Status;
	CString strLocation_Type;
	CString strLocation_Detail; // ?
	CString strRoad_Name;
	CString strDir;
	float fStart_Point;
	float fEnd_Point;
	CString strSource;
	CString strSource_Others;
	CString strCam_ID;
	CString strRelated_IR;

	int iLaneStatus[LANE_NUMBER_EXP]; // Lane Blockage ID, translate to String before sending out
	int iActualLaneStatus[LANE_NUMBER_EXP]; // Lane Blockage ID, translate to String before sending out

	time_t  Start_Time_Exp; // time in second, should be *1000 before sending out
	time_t  End_Time_Exp; // time in second, should be *1000 before sending out
	// ***************************************

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CElsExpressBaseDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangeExpressTab(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnViewGis();
	afx_msg void OnBmShoulder();
	afx_msg void OnBmLane5();
	afx_msg void OnBmLane4();
	afx_msg void OnBmLane3();
	afx_msg void OnBmLane2();
	afx_msg void OnBmLane1();
	afx_msg void OnPaint();
	afx_msg void OnEndTime();
	afx_msg void OnStartTime();
	afx_msg void OnBtStartTime();
	afx_msg void OnBtEndTime();
	afx_msg void OnSelchangeCboSource();
	afx_msg void OnViewEls();
	afx_msg void OnExpandToggle();
	afx_msg void OnSimulated();
	afx_msg void OnImportant();
	afx_msg void OnBmLane6();
	afx_msg void OnBmLane7();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool SearchCurIRList(long cause);
	void FillDirection();
	void FillEADirection();
	void FillJunctionDirection();
	void FillTunnelDirection();
	void FillTunnelRoadName();
	void FillTunnelStartPointKM();
	void FillStartPointKM();
	void FillEAStartPointKM();
	void FillJunctionStartPointKM();
	void FillJunctionRoadName();
	void TUN_WriteToLocalBufferFromSocket();
	void EX_WriteToLocalBufferFromSocket();
	void EA_WriteToLocalBufferFromSocket();
	void JUNC_WriteToLocalBufferFromSocket();
	void LoadLocationCode();
	void LoadSource();
	void LoadBitmapBtns();

	void LoadVerificationStatus();
    void LoadVerificationStatus_KPE();

	void Get_ELS_ID();
	void NewIR(CIRDataBase *pIrIncident);
	bool VerifyDataValid(CIRDataBase *pIrIncident, CString & strComText);
	void GetLocationType(CIRDataBase *pIrIncident);
	void RetrieveFromLocalBuffer(CIRDataBase *pIrIncident);
	void SetLaneBlockage(CString sLaneBlock);
	void StoreToLocalBuffer(CIRDataBase * pIrIncident);
	void CheckPPorIP(char * sStatus, BYTE & IFM_AP_STATUS);
	//CString GetLaneBlockage(); //ver 6.31
	CIWErrorLog log;
	CString prevLaneBlock;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELSEXPRESSBASEDLG_H__1539DEFF_F152_44DE_9D8D_5FDE6697CF08__INCLUDED_)
