// IWMonitorDlg.h : header file
//

#if !defined(AFX_IWMONITORDLG_H__70B4D399_0AED_464F_A6D6_D399FEA5F18E__INCLUDED_)
#define AFX_IWMONITORDLG_H__70B4D399_0AED_464F_A6D6_D399FEA5F18E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "TrayDialog.h"


/////////////////////////////////////////////////////////////////////////////
// CIWMonitorDlg dialog

class CIWMonitorDlg : public CTrayDialog
{
// Construction
public:
	void ActiveProcess();
	CIWMonitorDlg(CWnd* pParent = NULL);	// standard constructor

// Dialog Data
	//{{AFX_DATA(CIWMonitorDlg)
	enum { IDD = IDD_IWMONITOR_DIALOG };
	
	//}}AFX_DATA

	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIWMonitorDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);	// DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	HICON m_hIcon;
    CListCtrl	m_lcProcesses;
    CListCtrl	m_IWStatus;
	bool     m_bCheckArcGIS;
	bool     m_SMSSend_CCM;
	bool     m_SMSSend_ArcGIS;
	// Generated message map functions
	//{{AFX_MSG(CIWMonitorDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg void OnPaint();
	afx_msg HCURSOR OnQueryDragIcon();
	afx_msg void OnExit();
	afx_msg void OnAbout();
	afx_msg void OnTest();
	afx_msg void OnTimer(UINT nIDEvent);
	afx_msg void OnDestroy();
	virtual void OnOK();
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};



//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IWMONITORDLG_H__70B4D399_0AED_464F_A6D6_D399FEA5F18E__INCLUDED_)
