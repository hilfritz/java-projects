#if !defined(AFX_TRAFFICALERTDLG_H__680EDFBC_601C_11D7_8D2C_00B0D0A11347__INCLUDED_)
#define AFX_TRAFFICALERTDLG_H__680EDFBC_601C_11D7_8D2C_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TrafficAlertDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertDlg dialog

class CTrafficAlertDlg : public CDialog
{
// Construction
public:
	CTrafficAlertDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CTrafficAlertDlg)
	enum { IDD = IDD_DLG_TRAFFIC_ALERT };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTrafficAlertDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTrafficAlertDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TRAFFICALERTDLG_H__680EDFBC_601C_11D7_8D2C_00B0D0A11347__INCLUDED_)
