#if !defined(AFX_ELS3MULTICONGENDPTDLG_H__18E2FFCA_662C_477B_9D1D_627575993F63__INCLUDED_)
#define AFX_ELS3MULTICONGENDPTDLG_H__18E2FFCA_662C_477B_9D1D_627575993F63__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els3MultiCongEndPtDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CEls3MultiCongEndPtDlg dialog

class CEls3MultiCongEndPtDlg : public CDialog
{
// Construction
public:
	CEls3MultiCongEndPtDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CEls3MultiCongEndPtDlg)
	enum { IDD = IDD_DLG_ELS_MONITORING_MULTIPLE_CONG_END_PT };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls3MultiCongEndPtDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls3MultiCongEndPtDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS3MULTICONGENDPTDLG_H__18E2FFCA_662C_477B_9D1D_627575993F63__INCLUDED_)
