#if !defined(AFX_CONFIRMDLG_H__55983739_B192_465B_970C_97F74C70F848__INCLUDED_)
#define AFX_CONFIRMDLG_H__55983739_B192_465B_970C_97F74C70F848__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ConfirmDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CConfirmDlg dialog

class CConfirmDlg : public CDialog
{
// Construction
public:
	CConfirmDlg(CWnd* pParent = NULL);   // standard constructor
	void SetMessage(CString msg) { m_message = msg; }

// Dialog Data
	//{{AFX_DATA(CConfirmDlg)
	enum { IDD = IDD_DIALOG3 };
	CStatic	m_cMessage;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CConfirmDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	CString m_message;

	// Generated message map functions
	//{{AFX_MSG(CConfirmDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CONFIRMDLG_H__55983739_B192_465B_970C_97F74C70F848__INCLUDED_)
