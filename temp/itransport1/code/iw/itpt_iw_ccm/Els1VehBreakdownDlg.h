#if !defined(AFX_ELS1VEHBREAKDOWNDLG_H__79E4F191_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
#define AFX_ELS1VEHBREAKDOWNDLG_H__79E4F191_332C_11D7_8D0E_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1VehBreakdownDlg.h : header file
//

#include "ControllableDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CEls1VehBreakdownDlg dialog

class CEls1VehBreakdownDlg : public CControllableDialog
{
// Construction
public:
	bool bOver;
	void DisableEditFields(BOOL flag);
	void SetTextField(CIRDataVehicleBreakdown *pIrVehBreakdown);
	void RetrieveDlgData(CIRDataVehicleBreakdown *pIrVehBreakdown);
	CEls1VehBreakdownDlg(CWnd* pParent = NULL);   // standard constructor
	int CreateContent(CDC *pDC, int YCoor); // added by XS
    void DisableComments(BOOL flag);
// Dialog Data
	//{{AFX_DATA(CEls1VehBreakdownDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_VEH_BREAKDOWN };
	CEdit	m_Comments;
	CStatic	m_static_arrow_dt2;
	CStatic	m_static_arrow_bt;
	CEdit	m_danger_type_others;
	CComboBox	m_cbo_danger_type;
	CComboBox	m_cbo_breakdown_type;
	CEdit	m_breakdown_type_others;
	CString	m_strComments;
	CString	m_strDamage;
	CString	m_strDangerOther;
	CString	m_strBreakdownOther;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1VehBreakdownDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls1VehBreakdownDlg)
	afx_msg void OnSelchangeCboDangerType();
	afx_msg void OnSelchangeCboBreakdownType();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CString GetDangerTypeDesc(int nID);
	CString GetBreakdownTypeDesc(int nID);
	int GetDangerTypeID(CString sDesc);
	int GetBreakdownTypeID(CString sType);
	//added by XS
	CString GetBreakdownType();
	CString GetTypeOfDanger();
	CString GetDamageToGovt();
	CString GetComments();

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1VEHBREAKDOWNDLG_H__79E4F191_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
