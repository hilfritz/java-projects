#if !defined(AFX_MESSAGELOGDLG_H__F223AE8A_540E_41B2_ABDC_E409FF63815C__INCLUDED_)
#define AFX_MESSAGELOGDLG_H__F223AE8A_540E_41B2_ABDC_E409FF63815C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// MessageLogDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CMessageLogDlg dialog

#include "MessengerHandling.h"

class CMessageLogDlg : public CDialog
{
// Construction
public:
	CMessageLogDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CMessageLogDlg)
	enum { IDD = IDD_DLG_MESSAGE_LOG };
	CStatic	m_status;
	CEdit	m_log;
	CStatic	m_startTime;
	CStatic	m_endTime;
	CBitmapButton	m_StartTimeBtn;
	CBitmapButton	m_EndTimeBtn;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CMessageLogDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	long Start_Time_In_Secs, End_Time_In_Secs;
	void UpdateLog(CArray<MessageLog, MessageLog>& logList);

	// Generated message map functions
	//{{AFX_MSG(CMessageLogDlg)
	afx_msg void OnStartTime();
	afx_msg void OnEndTime();
	afx_msg void OnBtnStartTime();
	afx_msg void OnBtnEndTime();
	afx_msg void OnRetrieve();
	afx_msg HBRUSH OnCtlColor(CDC* pDC, CWnd* pWnd, UINT nCtlColor);
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_MESSAGELOGDLG_H__F223AE8A_540E_41B2_ABDC_E409FF63815C__INCLUDED_)
