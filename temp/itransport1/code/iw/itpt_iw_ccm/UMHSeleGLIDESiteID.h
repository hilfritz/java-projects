#if !defined(AFX_UMHSELEGLIDESITEID_H__8BF746F7_CF6E_483B_9508_57702A9BA2E4__INCLUDED_)
#define AFX_UMHSELEGLIDESITEID_H__8BF746F7_CF6E_483B_9508_57702A9BA2E4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UMHSeleGLIDESiteID.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CUMHSeleGLIDESiteID dialog

#define WM_CHECK_OK_BTN WM_USER+800


class CUMHSeleGLIDESiteID : public CDialog
{
// Construction
public:
	CIWApp *pApp;
	CString sFailureClass;
	CUMHSeleGLIDESiteID(CWnd* pParent = NULL);   // standard constructor
	CString sSite_ID;
	CString sControlBoxID;
// Dialog Data
	//{{AFX_DATA(CUMHSeleGLIDESiteID)
	enum { IDD = IDD_DLG_UMH_SELGLIDE };
	CComboBox	m_cmbFailureClass;
	CComboBox	m_cmbSiteID;
	CComboBox	m_cmbControlBox;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUMHSeleGLIDESiteID)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CUMHSeleGLIDESiteID)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnKillfocusComboControlBox();
	afx_msg void OnKillfocusComboSiteId();
	afx_msg void OnKillfocusComboFailureClass();
	afx_msg void OnSelchangeComboControlBox();
	afx_msg void OnSelchangeComboSiteId();

	afx_msg void OnSelchangeComboFailureClass();

	//}}AFX_MSG
	LRESULT CheckOKButton(WPARAM, LPARAM);
	DECLARE_MESSAGE_MAP()
private:
	void LoadRC();
    void LoadFailureClass();
    void LoadSiteID();
	void LoadControlBox();



};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UMHSELEGLIDESITEID_H__8BF746F7_CF6E_483B_9508_57702A9BA2E4__INCLUDED_)
