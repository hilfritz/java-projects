#if !defined(AFX_PARTNERDLG_H__B56AC0A0_286D_11D7_8D05_00B0D0A11347__INCLUDED_)
#define AFX_PARTNERDLG_H__B56AC0A0_286D_11D7_8D05_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// PartnerDlg.h : header file
//

#include "ControllableDialog.h"		//*YL*

/////////////////////////////////////////////////////////////////////////////
// CPartnerDlg dialog

class CPartnerDlg : public CControllableDialog
{
// Construction
public:
	CPartnerDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CPartnerDlg)
	enum { IDD = IDD_DLG_ELS_PARTNERS };
	CButton	m_save;
	CEdit	m_veh_no;
	CEdit	m_person_in_charge;
	CComboBox	m_cbo_partner_type;
	CBitmapButton	m_partner_arrival_time_btn;
	CBitmapButton	m_partner_notification_time_btn;
	CBitmapButton	m_partner_departure_time_btn;
	CStatic	m_partner_arrival_time;
	CStatic	m_partner_departure_time;
	CStatic	m_partner_notification_time;
	CString	m_sPersonInCharge;
	CString	m_sVehicleNo;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CPartnerDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

public:
	void SetFlag(bool bFlag);
	void DisableAllEditableControls();
	struct PartnerData
	{
		CString strPartnerType;
		CString strVehNo;
		CString strPersonInCharge;
		time_t Partner_Notification_Time; // time in second
		time_t Partner_Arrival_Time; // time in second
		time_t Partner_Departure_Time; // time in second
	};

	CString strStatus;
	PartnerData stPartnerData;

private:
	bool bCurFlag;
	bool GetFlag();
	time_t Partner_Notification_Time; // time in second
	time_t Partner_Arrival_Time; // time in second
	time_t Partner_Departure_Time; // time in second

// Implementation
protected:
	void SelectPartnerCombo(CString partner);

	// Generated message map functions
	//{{AFX_MSG(CPartnerDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnPartnerArrivalTime();
	afx_msg void OnPartnerNotificationTime();
	afx_msg void OnPartnerDepartureTime();
	afx_msg void OnPartnerNotificationTimeBtn();
	afx_msg void OnPartnerArrivalTimeBtn();
	afx_msg void OnPartnerDepartureTimeBtn();
	afx_msg void OnSave();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_PARTNERDLG_H__B56AC0A0_286D_11D7_8D05_00B0D0A11347__INCLUDED_)
