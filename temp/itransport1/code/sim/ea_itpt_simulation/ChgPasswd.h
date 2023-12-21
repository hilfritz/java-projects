#if !defined(AFX_CHGPASSWD_H__3B10DEFF_0E58_4703_9409_9F610D484EC2__INCLUDED_)
#define AFX_CHGPASSWD_H__3B10DEFF_0E58_4703_9409_9F610D484EC2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ChgPasswd.h : header file
//

/**
 * <p>Title: CChgPassword/p>
 * <p>Description: Dialog for user to change DB password</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CChgPasswd : public CDialog
{
// Construction
public:
	CChgPasswd(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CChgPasswd)
	enum { IDD = IDD_CHGPASSWD };
	CButton	m_DBLivePwd;
	CButton	m_DBHistPwd;
	CString	m_DBLivePwdValue;
	CString	m_DBHistPwdValue;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CChgPasswd)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CChgPasswd)
	afx_msg void OnDBLivePwd();
	afx_msg void OnDBHistPwd();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CHGPASSWD_H__3B10DEFF_0E58_4703_9409_9F610D484EC2__INCLUDED_)
