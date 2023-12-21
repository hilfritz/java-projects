#if !defined(AFX_ELS1ROADWORKS_H__79E4F18A_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
#define AFX_ELS1ROADWORKS_H__79E4F18A_332C_11D7_8D0E_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1Roadworks.h : header file
//

#include "ControllableDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CEls1Roadworks dialog

class CEls1Roadworks : public CControllableDialog
{
// Construction
public:
	bool bOver;
	void DisableEditFields(BOOL flag);
	void RetrieveDlgData(CIRDataRoadWork *pIrRdWrk);
	void SetTextField(CIRDataRoadWork *pIrRdWrk);
	CEls1Roadworks(CWnd* pParent = NULL);   // standard constructor
	int CreateContent(CDC *pDC, int YCoor); // added by XS
	void DisableComments(BOOL flag);
// Dialog Data
	//{{AFX_DATA(CEls1Roadworks)
	enum { IDD = IDD_DLG_ELS_EVENT_ROADWORKS };
	CEdit	m_Comments;
	CEdit	m_roadwork_type_others;
	CStatic	m_static_arrow;
	CComboBox	m_cbo_roadwork_type;
	CString	m_strContractorName;
	CString	m_strSuperName;
	CString	m_strSuperNo;
	CString	m_strWorkPermitNo;
	CString	m_strComments;
	CString	m_strRoadWkOthers;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1Roadworks)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL


//*YL*------------------------------------------------
	// ***************************************
	// for I/O use -- to|from database
//	CString strAccident_Type;
//	CString strType_Of_Roadwork;
//	CString strType_Of_Roadwork_Others;
//	int iNumber_Of_Fatal;
//	int iNumber_Of_Seriously_Injured;
//	int iNumber_Of_Slightly_Injured;
//	CString strComments;
	// ***************************************
//*YL*------------------------------------------------


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls1Roadworks)
	afx_msg void OnSelchangeCboRoadworkType();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CString GetRdwkDesc(int nID);
	int GetRdWkTypeID(CString sType);

	//added by XS
	CString GetRoadWorkType();
	CString GetContractorName();
	CString GetSupervisorName();
	CString GetWorkPermitNO();
	CString GetSupervisorHPNo();
	CString GetComments();

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1ROADWORKS_H__79E4F18A_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
