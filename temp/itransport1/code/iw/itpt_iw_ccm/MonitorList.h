#if !defined(AFX_MONITORLIST_H__EA4FE487_A1E9_4FA6_9ECA_CDB898069ABA__INCLUDED_)
#define AFX_MONITORLIST_H__EA4FE487_A1E9_4FA6_9ECA_CDB898069ABA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// MonitorList.h : header file
//


#include"MainFrm.h"	//*YL*


/////////////////////////////////////////////////////////////////////////////
// CMonitorList dialog

class CMonitorList : public CControllableDialog
{
// Construction
public:
	CMonitorList(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CMonitorList)
	enum { IDD = IDD_DLG_MONITORLIST };
	CButton	m_BtnOK;
	CReportCtrl	m_MonitorList;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CMonitorList)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL


//*YL*-----------------------------------------------------------------------
public:
	CString *pEqt_ID;
	CGlobeVar::ST_VideoMonitorInfoStruct stVideoMonitorInfo;
	CArray <CGlobeVar::ST_VideoMonitorInfoStruct, CGlobeVar::ST_VideoMonitorInfoStruct> aVideoMonitorInfo;

	void GetMonitorInfo();
//*YL*-----------------------------------------------------------------------


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CMonitorList)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	afx_msg void OnClickMonitorList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnDblclkMonitorList(NMHDR* pNMHDR, LRESULT* pResult);
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_MONITORLIST_H__EA4FE487_A1E9_4FA6_9ECA_CDB898069ABA__INCLUDED_)
