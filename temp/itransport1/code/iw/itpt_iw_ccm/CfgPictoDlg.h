#if !defined(AFX_CFGPICTODLG_H__D60407AC_6898_11D7_8D34_00B0D0A11347__INCLUDED_)
#define AFX_CFGPICTODLG_H__D60407AC_6898_11D7_8D34_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CfgPictoDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CCfgPictoDlg dialog

class CCfgPictoDlg : public CDialog
{
// Construction
public:
	CCfgPictoDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CCfgPictoDlg)
	enum { IDD = IDD_DLG_PICTO };
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CCfgPictoDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CCfgPictoDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CFGPICTODLG_H__D60407AC_6898_11D7_8D34_00B0D0A11347__INCLUDED_)
