#if !defined(AFX_ELS3DLG_H__4288DBDF_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_)
#define AFX_ELS3DLG_H__4288DBDF_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els3Dlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CEls3Dlg dialog

#include "ReportCtrl.h"
#include "IRDataAccident.h"

class CElsAllView;
class CEls3Dlg : public CDialog
{
// Construction
public:
	CEls3Dlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CEls3Dlg)
	enum { IDD = IDD_DLG_ELS_MONITORING };
	CEdit	m_FaxComments;
	CButton	m_CheckAutoFax;
	CStatic	m_MoveToShoulderLabel;
	CStatic	m_static_km2;
	CStatic	m_static_km1;
	CStatic	m_time_removed_to_shoulder;
	CBitmapButton	m_time_removed_to_shoulder_set;
	CStatic	m_congestion_e_km_label;
	CStatic	m_congestion_s_km_label;
	CStatic	m_congestion_s_time_label;
	CStatic	m_congestion_e_time_label;
	CBitmapButton	m_congestion_st_set;
	CBitmapButton	m_congestion_et_set;
	CStatic	m_congestion_s_time;
	CStatic	m_congestion_e_time;
	CEdit	m_congestion_s_km;
	CEdit	m_congestion_e_km;
	CButton	m_check_congestion;
	CString	m_sFaxComments;
	CString	m_static_km_name;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls3Dlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL

public:
	bool IsCongestionEndPtBoxFocused();
	bool GetCongestionStatus();
	void DisableCongestionCheckBox();
	void SetCongestionStartPoint();
	void DisableEditFields(BOOL flag);
	void SetRemovalTime(CIRDataBase *pIrIncident);
	void SetTextField(CIRDataBase *pIrIncident);
	bool RetrieveData(CIRDataBase *pIrIncident);
	int CreateContent(CDC *pDC, int YCoor); /* ver 6.33 - IR Printing */
	void SetCongestionEndPtXY(CString x, CString y) {
		stIrRec.sConEndPointX = x;
		stIrRec.sConEndPointY = y;
		stIrRec.Q_END_X_COOR = atof(x);
		stIrRec.Q_END_Y_COOR = atof(y);
	}

	void GetCongestionEndPtXY(CString& x, CString& y) {
		x = stIrRec.sConEndPointX;
		y = stIrRec.sConEndPointY;
	}

	void SetCongestionEndPtBoxArterial() {
		CString res = "(" + stIrRec.sConEndPointX + "," +
			stIrRec.sConEndPointY + ")";
		m_congestion_e_km.SetWindowText(res);
	}

	bool bTimeRemoval;
	struct IrRec
	{
		CString sConStartPointX;
		CString sConStartPointY;
		CString sConStartPointKm;

		CString sConEndPointX;
		CString sConEndPointY;
		double  Q_END_X_COOR;
		double  Q_END_Y_COOR;
		double  Q_END_POINT;
		long    START_TIME;
		long    END_TIME;
		long    TIME_OF_REMOVAL;
		bool    CONGT_STATUS;

		int     DIR;
		CString ROAD_NAME;
		CString sCorridorId; //For EA corridor only

		IrRec()
		{
			sConStartPointX="";
			sConStartPointY="";
			sConStartPointKm="";
			sConEndPointX="0";
			sConEndPointY="0";

			Q_END_POINT = -99.0;
			Q_END_X_COOR = 0.0;
			Q_END_Y_COOR = 0.0;

			START_TIME = 0;
			END_TIME = 0;
			TIME_OF_REMOVAL = 0;
		}
	};

	IrRec stIrRec;

	// ***************************************
	// for I/O use -- to|from database
	time_t  Removed_To_Shoulder_Time; // time in second, should be *1000 before sending out
	time_t  Congestion_Start_Time; // time in second, should be *1000 before sending out
	time_t  Congestion_End_Time; // time in second, should be *1000 before sending out
	float	Congestion_Start_Point; // down point ???
	float	Congestion_End_Point;   // up point ???
	BOOL	Congestion_Status;
	CString CongEndLocation;			//WangDa added for MCE version
	// ***************************************

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls3Dlg)
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	afx_msg void OnCheckCongestion();
	afx_msg void OnTimeRemovedToShoulderSet();
	afx_msg void OnCongestionStSet();
	afx_msg void OnCongestionEtSet();
	afx_msg void OnTimeRemovedToShoulder();
	afx_msg void OnCongestionSTime();
	afx_msg void OnCongestionETime();
	afx_msg void OnFaxremarkCheck();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	CIWApp *pApp;
	CMainFrame *pFrame;
	CElsAllView *pElsView;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS3DLG_H__4288DBDF_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_)
