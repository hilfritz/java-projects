#if !defined(AFX_ELS1ACCIDENTDLG_H__4288DBDD_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_)
#define AFX_ELS1ACCIDENTDLG_H__4288DBDD_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1AccidentDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CEls1AccidentDlg dialog
#include "ControllableDialog.h"
#include "IRDataAccident.h"

class CEls1AccidentDlg : public CControllableDialog
{
// Construction
public:
	CEls1AccidentDlg(CWnd* pParent = NULL);   // standard constructor
	
   void DisableComments(BOOL flag);
//	Create(CWnd* pParent=NULL,RecGisIrEcr stRecGisIrEcr=NULL);

// Dialog Data
	//{{AFX_DATA(CEls1AccidentDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_ACCIDENT };
	CButton	m_nbOfVeh;
	CComboBox	m_RoadState;
	CStatic	m_static_arrow_dt;
	CStatic	m_static_arrow_at;
	CEdit	m_danger_type_others;
	CEdit	m_accident_type_others;
	CComboBox	m_cbo_danger_type;
	CComboBox	m_cbo_accident_type;
	CEdit	m_Comments;
	short	m_nSerious;
	short	m_nFatal;
	short	m_nSlight;
	CString	m_strComments;
	CString	m_strDamage;
	CString	m_sDangerTypeOther;
	CString	m_sAccidentTypeOther;
	short   m_nVeh; //add 2007-09-07 MJR-62 by H.B.
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1AccidentDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL


// Yinghe
public:
	bool bOver;
	void DisableEditFields(BOOL flag);
	void SetTextField(CIRDataAccident *pIrAccidentPtr);
	void RetrieveDlgData(CIRDataAccident *pIrAccidentPtr);
	int CreateContent(CDC *pDC, int YCoor); // added by XS
// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls1AccidentDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangeCboAccidentType();
	afx_msg void OnSelchangeCboDangerType();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CString GetRoadStateDesc(int nID);
	CString GetDangerTypeDesc(int nID);
	CString GetAccidentTypeDesc(int nID);
	int GetDangerTypeID(CString sType);
	int GetAccidentTypeID(CString sType);
	int GetRoadStateID(CString sType);
	
	//added by XS
	CString GetStateOfRoadWay();
	CString GetAccidentType();
	CString GetTypeOfDanger();
	CString GetDamageToGovt();
	CString GetSeveritySlight();
	CString GetSeveritySerious();
	CString GetSeverityFatal();
	CString GetComments();
	CString GetVehicleInvolved(); //add 2007-09-07 MJR-62 by H.B.
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1ACCIDENTDLG_H__4288DBDD_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_)
