#if !defined(AFX_ELS1UNATTENDEDVEHICLESDLG_H__79E4F190_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
#define AFX_ELS1UNATTENDEDVEHICLESDLG_H__79E4F190_332C_11D7_8D0E_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1UnattendedVehiclesDlg.h : header file
//
#include "ControllableDialog.h"


/////////////////////////////////////////////////////////////////////////////
// CEls1UnattendedVehiclesDlg dialog

class CEls1UnattendedVehiclesDlg : public CControllableDialog
{
// Construction
public:
	bool bOver;
	void DisableEditFields(BOOL flag);
	void SetTextField(CIRDataUnattendedVehicle *pIrUnattended);
	void RetrieveDlgData(CIRDataUnattendedVehicle *pIrUnattended);
	CEls1UnattendedVehiclesDlg(CWnd* pParent = NULL);   // standard constructor
	int CreateContent(CDC *pDC, int YCoor); // added by XS
    
	void DisableComments(BOOL flag);

// Dialog Data
	//{{AFX_DATA(CEls1UnattendedVehiclesDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_UNATTENDED_VEH };
	CEdit	m_Comments;
	CStatic	m_cClearance;
	CStatic	m_static_arrow;
	CEdit	m_danger_type_others;
	CComboBox	m_cbo_danger_type;
	CString	m_strComments;
	CString	m_strDamage;
	CString	m_strDangerOther;
	CString	m_strValuable;
	CString	m_strTPID;
	CString	m_strOthers;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1UnattendedVehiclesDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls1UnattendedVehiclesDlg)
	afx_msg void OnSelchangeCboDangerType();
	afx_msg void OnClearance();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CString GetDangerTypeDesc(int nID);
	int GetDangerTypeID(CString sType);
	CBitmap red_ball, green_ball;
	bool bClearance;

	//added by XS
	CString GetTypeOfDanger();
	CString GetValuables();
	CString GetDamageToGovt();
	CString GetClearanceByTP();
	CString GetOthers();
	CString GetTP_ID();
	CString GetComments();

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1UNATTENDEDVEHICLESDLG_H__79E4F190_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
