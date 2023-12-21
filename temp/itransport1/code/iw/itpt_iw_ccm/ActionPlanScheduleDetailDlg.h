#if !defined(AFX_ACTIONPLANSCHEDULEDETAILDLG_H__F1D9FE67_E662_4C54_AFC1_1F7C39C54AB9__INCLUDED_)
#define AFX_ACTIONPLANSCHEDULEDETAILDLG_H__F1D9FE67_E662_4C54_AFC1_1F7C39C54AB9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ActionPlanScheduleDetailDlg.h : header file
//

#include "ControllableDialog.h"
#include "IWErrorMsgDlg.h"

/////////////////////////////////////////////////////////////////////////////
// CActionPlanScheduleDetailDlg dialog

class CActionPlanScheduleDetailDlg : public CControllableDialog
{
// Construction
public:
	CActionPlanScheduleDetailDlg(CWnd* pParent = NULL);   // standard constructor

	// Inheritance from CControllableDialog class
	void	DoAction(CString sType, CString sCommand);

// Dialog Data
	//{{AFX_DATA(CActionPlanScheduleDetailDlg)
	enum { IDD = IDD_DLG_ACTION_PLAN_SCHEDULE_DETAIL };
	CEdit	m_StartTime;
	int		m_nMinute;
	int		m_nHour;
	int		m_nDay;
	CString	m_strDesc;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CActionPlanScheduleDetailDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
public:
	int		m_iTypeSelect;		//0 - Minute; 1 - Hour; 2 - Day; 3 - One Time; 4 -weekdays 5- sat; 6 sun
	int		m_iFrequency;
	BOOL	m_bImplementView;
	CString m_strSelectedDate;
	time_t	m_tmStartTime;

protected:
	// Generated message map functions
	//{{AFX_MSG(CActionPlanScheduleDetailDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnChangeStarttime();
	afx_msg void OnStarttime();
	afx_msg void OnPPScheduleFreqOneTime();
	afx_msg void OnPPScheduleFreqMinute();
	afx_msg void OnPPScheduleFreqHour();
	afx_msg void OnPPScheduleFreqDay();
	virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnPPScheduleFreqSat();
	afx_msg void OnPPScheduleFreqSunday();
	afx_msg void OnPPScheduleFreqWeekdays();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ACTIONPLANSCHEDULEDETAILDLG_H__F1D9FE67_E662_4C54_AFC1_1F7C39C54AB9__INCLUDED_)
