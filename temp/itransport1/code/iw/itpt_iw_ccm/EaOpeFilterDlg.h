#if !defined(AFX_EAOPEFILTERDLG_H__496B37D7_B33E_4172_97FD_27B88E0964AD__INCLUDED_)
#define AFX_EAOPEFILTERDLG_H__496B37D7_B33E_4172_97FD_27B88E0964AD__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EaOpeFilterDlg.h : header file
//
#include "EAOPEStatuView.h"
/////////////////////////////////////////////////////////////////////////////
// CEaOpeFilterDlg dialog

class CEaOpeFilterDlg : public CDialog
{
// Construction
public:
	OPE_STATUS_Filter_EA m_Filter;
	void SetFilter(OPE_STATUS_Filter_EA m_filter);
	CEaOpeFilterDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CEaOpeFilterDlg)
	enum { IDD = IDD_DLG_EA_OPE_FILTER };
	BOOL	m_bAircon;
	BOOL	m_bCMS;
	BOOL	m_bCVMS;
	BOOL	m_bDCAM;
	BOOL	m_bDET;
	BOOL	m_bLDT;
	BOOL	m_bLink;
	BOOL	m_bRVMS;
	BOOL	m_bVMS1;
	BOOL	m_bVMS2;
	BOOL	m_bSwitch;
	BOOL	m_bAll;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEaOpeFilterDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEaOpeFilterDlg)
	virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnAll();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void SaveFilterSetting();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EAOPEFILTERDLG_H__496B37D7_B33E_4172_97FD_27B88E0964AD__INCLUDED_)
