#if !defined(AFX_IRHISTLISTFILTERDLG_H__A4EF85D5_6561_46DE_BE04_D35B07168C9E__INCLUDED_)
#define AFX_IRHISTLISTFILTERDLG_H__A4EF85D5_6561_46DE_BE04_D35B07168C9E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// IRHISTListFilterDlg.h : header file
//

#include "ControllableDialog.h"	
#include "ZoneManager.h"

/////////////////////////////////////////////////////////////////////////////
// CIRHISTListFilterDlg dialog

class CIRHISTListFilterDlg : public CControllableDialog
{
	// Construction
	public:
		CIRHISTListFilterDlg(CWnd* pParent = NULL);   // standard constructor

		// Dialog Data
		//{{AFX_DATA(CIRHISTListFilterDlg)
		enum { IDD = IDD_DLG_IR_HIST_LIST_FILTER };
		CButton	m_chk_zone_6;
		CButton	m_chk_incident_art_reverseflow;
		CButton	m_chk_incident_art_plantfailure;
		CButton	m_chk_incident_art_fire;
		CButton	m_chk_zone_all;
		CButton	m_chk_zone_5;
		CButton	m_chk_zone_4;
		CButton	m_chk_zone_3;
		CButton	m_chk_zone_2;
		CButton	m_chk_zone_1;
		CButton	m_chk_tunnel;
		CButton	m_chk_fct;
		CButton	m_chk_wvt;
		CButton	m_chk_sgt;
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
		CButton m_chk_incident_art_accident;
		CButton	m_chk_dispatch_all;
		CButton	m_chk_dispatch_vrs;
		CButton	m_chk_dispatch_ltm;
		CButton	m_chk_dispatch_none;
		//}}AFX_DATA

		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CIRHISTListFilterDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL


		// Implementation
	public:
		void Check_All_Incident_Art(); 
		void Check_Not_All_Incident_Art(); 
		void Check_All_Zone(); 
		void Check_Not_All_Zone();
		void Check_All_EAC(); 
		void Check_Not_All_EAC(); 
		void Check_All_Dispatch(); 
		void Check_Not_All_Dispatch();

	public:
		bool SetIRZoneFilter(int zone_id);
		bool SetIRTypeFitler(CString strType);
		bool SetIRDispatchFitler(CString strType);

		void InitFilter();


		bool bIncidentAll;
		bool bIRType[13]; 
		bool bZone[NoOfZone];
		bool bZoneAll;
		bool bEACAll;

		bool bDispatch[3];
		bool bDispatchAll;

	protected:

		// Generated message map functions
		//{{AFX_MSG(CIRHISTListFilterDlg)
		virtual BOOL OnInitDialog();
		afx_msg void OnCheckZoneAll();
		afx_msg void OnCheckEACAll();
		afx_msg void OnCheckIncidentArtAll();
		afx_msg void OnCheckDispatchAll();
		virtual void OnOK();
		virtual void OnCancel();
		afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
		// NOTE: the ClassWizard will add member functions here
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
	private:
		void InitZoneFilter();
		void InitEACFilter();
		void InitIncidentFilter();
		void InitDispatchFilter();

		ZoneManager m_zoneManager;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IRHISTLISTFILTERDLG_H__A4EF85D5_6561_46DE_BE04_D35B07168C9E__INCLUDED_)
