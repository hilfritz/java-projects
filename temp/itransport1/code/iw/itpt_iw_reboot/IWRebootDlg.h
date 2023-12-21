// IWRebootDlg.h : header file
//

#if !defined(AFX_IWREBOOTDLG_H__B4B0C1D4_7DCF_4AA7_9B4B_8F229C995CDF__INCLUDED_)
#define AFX_IWREBOOTDLG_H__B4B0C1D4_7DCF_4AA7_9B4B_8F229C995CDF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

/////////////////////////////////////////////////////////////////////////////
// CIWRebootDlg dialog

class CIWRebootDlg : public CDialog
{
// Construction
public:
	CIWRebootDlg(CWnd* pParent = NULL);	// standard constructor

// Dialog Data
	//{{AFX_DATA(CIWRebootDlg)
	enum { IDD = IDD_IWREBOOT_DIALOG };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA

	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIWRebootDlg)
	public:
	virtual BOOL DestroyWindow();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);	// DDX/DDV support
	virtual void OnOK();
	virtual void OnCancel();
	//}}AFX_VIRTUAL

// Implementation
protected:
	HICON m_hIcon;
	int m_nTimer;
	int m_nSecond;
	int m_nSecondText;
    void setProgress(long nProgress);
	void RestartOS();
	// Generated message map functions
	//{{AFX_MSG(CIWRebootDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnPaint();
	afx_msg HCURSOR OnQueryDragIcon();
	afx_msg void OnTimer(UINT nIDEvent);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IWREBOOTDLG_H__B4B0C1D4_7DCF_4AA7_9B4B_8F229C995CDF__INCLUDED_)
