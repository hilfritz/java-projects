#if !defined(AFX_ACTIONPLANSEARCHDLG_H__4544479C_CA32_40FB_BF3A_34F4FB70C722__INCLUDED_)
#define AFX_ACTIONPLANSEARCHDLG_H__4544479C_CA32_40FB_BF3A_34F4FB70C722__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ActionPlanSearchDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CActionPlanSearchDlg dialog

class CActionPlanSearchDlg : public CControllableDialog
{
// Construction
public:
	CActionPlanSearchDlg(CWnd* pParent = NULL);   // standard constructor

	int	m_iPPType;
	int	m_iFireMode;
	int	m_iActivation;
	int m_iPPZone; /* ver 6.36 pp zone*/
// Dialog Data
	//{{AFX_DATA(CActionPlanSearchDlg)
	enum { IDD = IDD_DLG_ACTION_PLAN_SEARCHDLG };
	CComboBox	m_PP_Zone;
	CComboBox	m_PP_Type;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CActionPlanSearchDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	void InitPPZone();
	void InitPPType();

	// Generated message map functions
	//{{AFX_MSG(CActionPlanSearchDlg)
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ACTIONPLANSEARCHDLG_H__4544479C_CA32_40FB_BF3A_34F4FB70C722__INCLUDED_)
