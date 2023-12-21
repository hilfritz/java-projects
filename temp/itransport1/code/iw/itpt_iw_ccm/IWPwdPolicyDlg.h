#if !defined(AFX_IWPWDPOLICYDLG_H__DDE7CA04_089E_481C_B7C0_7A16A5D8761F__INCLUDED_)
#define AFX_IWPWDPOLICYDLG_H__DDE7CA04_089E_481C_B7C0_7A16A5D8761F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// IWPwdPolicyDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CIWPwdPolicyDlg dialog

class CIWPwdPolicyDlg : public CControllableDialog
{
// Construction
public:
	CIWPwdPolicyDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CIWPwdPolicyDlg)
	enum { IDD = IDD_DLG_IW_PWD_POLICY };
	UINT	m_Expiry;
	UINT	m_Reminder;
	UINT	m_Retry;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIWPwdPolicyDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CIWPwdPolicyDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnCancel();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	void ErrMsg();
 
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IWPWDPOLICYDLG_H__DDE7CA04_089E_481C_B7C0_7A16A5D8761F__INCLUDED_)
