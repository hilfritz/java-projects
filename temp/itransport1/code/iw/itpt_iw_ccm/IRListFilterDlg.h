#if !defined(AFX_IRLISTFILTERDLG_H__87A1CCD7_3C73_495B_837F_A763ED4452AC__INCLUDED_)
#define AFX_IRLISTFILTERDLG_H__87A1CCD7_3C73_495B_837F_A763ED4452AC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// IRListFilterDlg.h : header file
//

#include "ControllableDialog.h"		
#include "ZoneManager.h"


/////////////////////////////////////////////////////////////////////////////
// CIRListFilterDlg dialog

class CIRListFilterDlg : public CControllableDialog
{
// Construction
public:
	CIRListFilterDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CIRListFilterDlg)
	enum { IDD = IDD_DLG_IR_LIST_FILTER };
	CButton	m_chk_incident_art_reverseflow;
	CButton	m_chk_incident_art_plantfailure;
	CButton	m_chk_incident_art_fire;
	CButton	m_chk_zone_all;
	CButton	m_chk_zone_6;
	CButton	m_chk_zone_5;
	CButton	m_chk_zone_4;
	CButton	m_chk_zone_3;
	CButton	m_chk_zone_2;
	CButton	m_chk_zone_1;
	CButton	m_chk_tunnel;
	CButton	m_chk_fct;
	CButton m_chk_wvt;
	CButton m_chk_sgt;
	CButton m_chk_eac_all;
	CButton m_chk_eac_50;
	CButton m_chk_eac_51;
	CButton m_chk_eac_52;
	CButton m_chk_eac_53;
	CButton m_chk_eac_54;
	CButton m_chk_eac_55;
	CButton m_chk_eac_56;
	CButton m_chk_eac_57;
	CButton m_chk_eac_58;
	CButton m_chk_eac_59;
	CButton	m_chk_incident_art_veh_breakdown;
	CButton	m_chk_incident_art_weather;
	CButton	m_chk_incident_art_unattended_veh;
	CButton	m_chk_incident_art_slow_traffic;
	CButton	m_chk_incident_art_road_works;
	CButton	m_chk_incident_art_road_block;
	CButton	m_chk_incident_art_obstacles;
	CButton	m_chk_incident_art_miscellaneous;
	CButton	m_chk_incident_art_diversion;
	CButton	m_chk_incident_art_all;
	CButton	m_chk_incident_art_accident;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIRListFilterDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

	

public:
		void Check_All_Incident_Art(); 
		void Check_Not_All_Incident_Art(); 
		void Check_All_Zone(); 
		void Check_Not_All_Zone();
		void Check_All_EAC();
		void Check_Not_All_EAC();


public:
		bool SetIRZoneFilter(int zone_id);
		bool SetIRTypeFilter(CString strType);


		void InitFilter();
		
		// removed all the static declaration by Yinghe
		bool bIncidentAll;
		bool bIRType[13];  // for KPE from 10 -> 13
		bool bZone[NoOfZone];
		bool bZoneAll;
		bool bEACAll;



// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CIRListFilterDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnCheckZoneAll();
	afx_msg void OnCheckEACAll();
	afx_msg void OnCheckIncidentArtAll();
	virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void InitZoneFilter();
	void InitIncidentFilter();
	void InitEACFilter();

	ZoneManager m_zoneManager;

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IRLISTFILTERDLG_H__87A1CCD7_3C73_495B_837F_A763ED4452AC__INCLUDED_)
