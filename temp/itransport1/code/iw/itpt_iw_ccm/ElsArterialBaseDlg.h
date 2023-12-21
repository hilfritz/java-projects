#if !defined(AFX_ELSARTERIALBASEDLG_H__9FD399F8_2B47_4664_9EF1_132B9060E74C__INCLUDED_)
#define AFX_ELSARTERIALBASEDLG_H__9FD399F8_2B47_4664_9EF1_132B9060E74C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ElsArterialBaseDlg.h : header file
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

#include "IRDataBase.h"
#include <queue>

using namespace std;
//*YL*----------------------------------------------------

/////////////////////////////////////////////////////////////////////////////
// CElsArterialBaseDlg dialog
class CElsArterialBaseDlg : public CControllableDialog
{
// Construction
public:
	CElsArterialBaseDlg(CWnd* pParent = NULL);   // standard constructor
	struct IrRec
	{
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
		BYTE  ZONE_ID;
		CString Loc_Detail;
		BYTE LCC;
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

		long   UP_NODE_ID;
		long   DN_NODE_ID;
		long DN_SITE_ID;
		long UP_SITE_ID;

		long UP_NODE_SITE_ID;
		long DN_NODE_SITE_ID;

		CString DN_NODE_DESC;
		CString UP_NODE_DESC;

		CString ROAD_NAME;

		double TUNNEL_X_COOR;
		double TUNNEL_Y_COOR;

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

	int eElsType;
	CFormView *pParentView;
	void InitTab();

// Dialog Data
	//{{AFX_DATA(CElsArterialBaseDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_ART_BASE };
	CButton	m_cExpand;
	CButton	m_cSimulation;
	CEdit	m_DownNodeDescription;
	CEdit	m_UpNodeDescription;
	CEdit	m_RoadName;
	CStatic	m_LocationCode;
	CComboBox	m_cVeriState;
	CStatic	m_Lane6Title;
	CStatic	m_Lane5Title;
	CStatic	m_Lane4Title;
	CStatic	m_Lane3Title;
	CStatic	m_Lane2Title;
	CStatic	m_Lane1Title;
	CStatic	m_LaneRS2Title;
	CStatic	m_LaneRS1Title;
	CStatic	m_LaneLS2Title;
	CStatic	m_LaneLS1Title;
	CStatic	m_Lane6;
	CStatic	m_Lane5;
	CStatic	m_Lane4;
	CStatic	m_Lane3;
	CStatic	m_Lane2;
	CStatic	m_Lane1;
	CStatic	m_Lane_RS2;
	CStatic	m_Lane_RS1;
	CStatic	m_Lane_LS2;
	CStatic	m_Lane_LS1;
	CStatic	m_DownNode;
	CStatic	m_UpNode;
	CStatic	m_DownNodeDesc;
	CStatic	m_DownSiteID;
	CStatic	m_UpSiteID;
	CStatic	m_UpNodeDistance;
	CStatic	m_UpNodeDesc;
	CStatic	m_static_arrow;
	CEdit	m_source_others;
	CComboBox	m_cbo_source;
	CStatic	m_end_time;
	CStatic	m_start_time;
	CBitmapButton	m_bt_start_time;
	CBitmapButton	m_bt_end_time;
	CXTabCtrl	m_TabCtl;
	CString	m_strIRID;
	CString	m_sRleatedELS;
	CString	m_sCAM_ID;
	CString	m_sSourceOther;
	CButton	m_cDispatchVRS;
	CButton	m_cDispatchLTM;
	CButton	m_importantChk;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CElsArterialBaseDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL

protected:
	HICON m_hIcon;
	BOOL m_expanded;
public:
	CString GetCurrentELS_ID();
	CString GetCurrentIRStatus();
	CString GetCurrentIR_ID();

	CString GetLaneBlockage(); //ver 6.31

	void ShowLocationType(int nSel);
	void SetTextField(CIRDataBase *pIrIncident);
	bool RetrieveData(CIRDataBase *pIrIncident);

	#define BMP_MENU_NUMBER2	5 // 5 items in the popup menu currently
	#define BMP_LOGO_NUMBER		6 // 6 logo totally
	typedef queue<char*> CHARQUEUE;
	CHARQUEUE VeriStatusQue;

	int iLaneID;
	CStatic *bmpCurrentBox;
	void OnStaticBmpBox();
	void RedrawBmpBox(CStatic *bmpBox, int idBmp);
	int GetMenuItemIndex(int iCmdID);
	CBitmap BmpMenuLib1[BMP_LOGO_NUMBER];
	void    DisableEditFields(BOOL flag);
	// ***************************************
	// for I/O use -- to|from database

	CString strIR_ID;
	CString strIR_Type;
	CString strIFM_AP_Status;
	CString strLocation_Type;
	CString strRoad_Name;
	CString strUp_Node;
	CString strDown_Node;
	CString strUp_Side_ID;
	CString strEnd_Side_ID;
	float fStart_Point;
	float fEnd_Point;
	CString strSource;
	CString strSource_Others;
	CString strCam_ID;
	CString strRelated_IR;

	int iLaneStatus[LANE_NUMBER_ART]; // Lane Blockage ID, translate to String before sending out
	int iActualLaneStatus[LANE_NUMBER_ART]; // Lane Blockage ID, translate to String before sending out
	time_t  Start_Time_Art; // time in second, should be *1000 before sending out
	time_t  End_Time_Art; // time in second, should be *1000 before sending out
	// ***************************************

// Implementation
protected:
	BOOL OnToolTipNotify(UINT id, NMHDR *pNMHDR,LRESULT *pResult);

	// Generated message map functions
	//{{AFX_MSG(CElsArterialBaseDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnPaint();
	afx_msg void OnLaneLS2();
	afx_msg void OnLaneLS1();
	afx_msg void OnLane6();
	afx_msg void OnLane1();
	afx_msg void OnLane2();
	afx_msg void OnLane3();
	afx_msg void OnLane4();
	afx_msg void OnLane5();
	afx_msg void OnLaneRS2();
	afx_msg void OnLaneRS1();
	afx_msg void OnStartTime();
	afx_msg void OnEndTime();
	afx_msg void OnBtStartTime();
	afx_msg void OnBtEndTime();
	afx_msg void OnSelchangeCboSource();
	afx_msg void OnViewGis();
	afx_msg void OnViewEls();
	afx_msg void OnExpandToggle();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool SearchCurIRList(long cause);
	void LoadIcons();
	void AR_WriteToLocalBufferFromSocket();
	void LoadVerificationStatus();
	void LoadSource();
	bool VerifyDataValid(CIRDataBase *pIrIncident,CString & strComText);
	void NewIR(CIRDataBase *pIrIncident);
	void GetLocationType(CIRDataBase *pIrIncident);
	void RetrieveFromLocalBuffer(CIRDataBase *pIrIncident);
	void SetLaneBlockage(CIRDataBase *pIrIncident);
	void StoreToLocalBuffer(CIRDataBase *pIrIncident);
	void CheckPPorIP(char *sStatus,BYTE & IFM_AP_STATUS);
	//CString GetLaneBlockage(); //ver 6.31
	void    ShowLaneBlockage(int iNumber);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELSARTERIALBASEDLG_H__9FD399F8_2B47_4664_9EF1_132B9060E74C__INCLUDED_)
