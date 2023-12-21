#if !defined(AFX_ELS1SLOWTRAFFICDLG_H__79E4F18F_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
#define AFX_ELS1SLOWTRAFFICDLG_H__79E4F18F_332C_11D7_8D0E_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1SlowTrafficDlg.h : header file
//

#include "ControllableDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CEls1SlowTrafficDlg dialog

class CEls1SlowTrafficDlg : public CControllableDialog
{
// Construction
public:
	void DisableEditFields(BOOL flag);
	void SetTextField(CIRDataSlowTraffic *pIrSlowPtr);
	void RetrieveDlgData(CIRDataSlowTraffic *pIrSlowPtr);
	CEls1SlowTrafficDlg(CWnd* pParent = NULL);   // standard constructor
	int CreateContent(CDC *pDC, int YCoor); // added by XS
    void DisableComments(BOOL flag); 
// Dialog Data
	//{{AFX_DATA(CEls1SlowTrafficDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_SLOW_TRAFFIC };
	CEdit	m_Comments;
	CComboBox	m_TrafficState;
	CString	m_strComments;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1SlowTrafficDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL


//*YL*------------------------------------------------
	// ***************************************
	// for I/O use -- to|from database
//	CString strAccident_Type;
//	CString strState_Of_Traffic;
//	CString strComments;
	// ***************************************
//*YL*------------------------------------------------


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls1SlowTrafficDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
//added by XS
private:
	CString GetStateOfTraffic();
	CString GetComments();
	int GetTrafficStateID(CString sState); // ver 6.30

	//to display correct traffic state
	CString CEls1SlowTrafficDlg::GetTrafficStateDesc(int nID);// ver 6.31 
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1SLOWTRAFFICDLG_H__79E4F18F_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
