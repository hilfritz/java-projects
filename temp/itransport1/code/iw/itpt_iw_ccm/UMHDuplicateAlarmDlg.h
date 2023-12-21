#if !defined(AFX_UMHDUPLICATEALARMDLG_H__6F82DDC9_4E4F_4D30_880A_658103886AB4__INCLUDED_)
#define AFX_UMHDUPLICATEALARMDLG_H__6F82DDC9_4E4F_4D30_880A_658103886AB4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UMHDuplicateAlarmDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CUMHDuplicateAlarmDlg dialog
#include "ReportCtrl.h"

class CUMHDuplicateAlarmDlg : public CDialog
{
// Construction
public:
	void SetDuplicateAlarm(itransport::UMH_Dup_Alarm dup_alarm);
	CUMHDuplicateAlarmDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CUMHDuplicateAlarmDlg)
	enum { IDD = IDD_DLG_UMH_DUP_ALARM };
	CReportCtrl	m_List;
	CString	m_sAlarmID;
	CString	m_sWO_Num1;
	CString	m_sWO_Num2;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUMHDuplicateAlarmDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	itransport::UMH_Dup_Alarm _alarm;
	// Generated message map functions
	//{{AFX_MSG(CUMHDuplicateAlarmDlg)
	afx_msg void OnYes();
	virtual BOOL OnInitDialog();
	afx_msg void OnDblclkWoList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnNo();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void LoadData();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UMHDUPLICATEALARMDLG_H__6F82DDC9_4E4F_4D30_880A_658103886AB4__INCLUDED_)
