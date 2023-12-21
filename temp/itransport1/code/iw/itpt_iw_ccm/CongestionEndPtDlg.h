#if !defined(AFX_CONGESTIONENDPTDLG_H__E3487D4A_5489_423B_B4D0_61AEA22D6990__INCLUDED_)
#define AFX_CONGESTIONENDPTDLG_H__E3487D4A_5489_423B_B4D0_61AEA22D6990__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CongestionEndPtDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CCongestionEndPtDlg dialog

class CCongestionEndPtDlg : public CDialog
{
// Construction
public:
	CCongestionEndPtDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CCongestionEndPtDlg)
	enum { IDD = IDD_CONGESTION_END_PT };
	CEdit	m_roadName;
	CBitmapButton	m_endTimeBtn;
	CBitmapButton	m_startTimeBtn;
	CStatic	m_startTime;
	CStatic	m_endTime;
	CEdit	m_endPt;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CCongestionEndPtDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CCongestionEndPtDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnStartTimeBtn();
	afx_msg void OnEndTimeBtn();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CONGESTIONENDPTDLG_H__E3487D4A_5489_423B_B4D0_61AEA22D6990__INCLUDED_)
