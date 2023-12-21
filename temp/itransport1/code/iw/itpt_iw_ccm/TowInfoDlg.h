#if !defined(AFX_TOWINFODLG_H__F66C1794_2876_11D7_8D05_00B0D0A11347__INCLUDED_)
#define AFX_TOWINFODLG_H__F66C1794_2876_11D7_8D05_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TowInfoDlg.h : header file
//

#include "ControllableDialog.h"		//*YL*

/////////////////////////////////////////////////////////////////////////////
// CTowInfoDlg dialog

class CTowInfoDlg : public CControllableDialog
{
// Construction
public:
	CTowInfoDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CTowInfoDlg)
	enum { IDD = IDD_DLG_TOW_INFO };
	CButton	m_save;
	CEdit	m_CompanyName;
	CEdit	m_tow_veh_tc_report_no;
	CEdit	m_tow_veh_pic_id;
	CEdit	m_tow_veh_no;
	CEdit	m_carpark_lot;
	CEdit	m_carpark_block;
	CEdit	m_carpark_area;
	CComboBox	m_cbo_tow_veh_type;
	CComboBox	m_cbo_tow_veh_company_name;
	CComboBox	m_cbo_incident_veh_type;
	CEdit	m_incident_veh_no;
	CComboBox	m_cbo_status;
	CStatic	m_tow_veh_arrival_time;
	CStatic	m_tow_veh_notification_time;
	CStatic	m_tow_veh_departure_time;
	CBitmapButton	m_tow_veh_departure_time_btn;
	CBitmapButton	m_tow_veh_notification_time_btn;
	CBitmapButton	m_tow_veh_arrival_time_btn;
	CString	m_sTowVehNo;
	CString	m_sIncidentVehNo;
	CString	m_sCompanyName;
	CString	m_sPersonInCharge;
	CString	m_sTCReportNo;
	CString	m_sCarParkArea;
	CString	m_sCarParkBlock;
	CString	m_sCarParkLot;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTowInfoDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL


//*YL*------------------------------------------------
public:
	void SetFlag(bool bFlag);
	void DisableAllEditableControls();
	struct TowData
	{
		CString strIncidentVehNo;
		CString strIncidentVehType;
		CString strStatus;
		CString strCarParkArea;
		CString strCarParkBlock;
		CString strCarParkLot;
		CString strTowVehNo;
		CString strTowVehType;
		CString strCompanyName;
		CString strPersonInCharge;
		time_t Tow_Notification_Time; 
		time_t Tow_Arrival_Time; 
		time_t Tow_Departure_Time; 
		CString strTCReportNo;
	};

	CString strStatus;
	TowData stTowData;
private:
	bool bCurFlag;
	bool GetFlag();
	time_t Tow_Notification_Time; // time in second, should be *1000 before sending out
	time_t Tow_Arrival_Time; // time in second, should be *1000 before sending out
	time_t Tow_Departure_Time; // time in second, should be *1000 before sending out
//*YL*------------------------------------------------
	
// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTowInfoDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnTowVehNotificationTime();
	afx_msg void OnTowVehArrivalTime();
	afx_msg void OnTowVehDepartureTime();
	afx_msg void OnTowVehNotificationTimeBtn();
	afx_msg void OnTowVehArrivalTimeBtn();
	afx_msg void OnTowVehDepartureTimeBtn();
	afx_msg void OnSave();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TOWINFODLG_H__F66C1794_2876_11D7_8D05_00B0D0A11347__INCLUDED_)
