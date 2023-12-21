#if !defined(AFX_CAMERALISTDLG_H__B86E3B60_2917_11D7_8D06_00B0D0A11347__INCLUDED_)
#define AFX_CAMERALISTDLG_H__B86E3B60_2917_11D7_8D06_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CameraListDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CCameraListDlg dialog

class CCameraListDlg : public CDialog
{
// Construction
public:
	CCameraListDlg(CWnd* pParent = NULL);   // standard constructor
	void InitListCtrl(CListCtrl& list);

// Dialog Data
	//{{AFX_DATA(CCameraListDlg)
	enum { IDD = IDD_DLG_CAMERA_LIST };
	CListCtrl	m_CameraList;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CCameraListDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CCameraListDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CAMERALISTDLG_H__B86E3B60_2917_11D7_8D06_00B0D0A11347__INCLUDED_)
