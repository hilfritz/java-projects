#if !defined(AFX_T3INFODLG_H__5B896239_A5D0_4403_BBBE_AAF6D148D446__INCLUDED_)
#define AFX_T3INFODLG_H__5B896239_A5D0_4403_BBBE_AAF6D148D446__INCLUDED_

#include "T3ConfirmDlg.h"	// Added by ClassView

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// T3InfoDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CT3InfoDlg dialog

class CT3InfoDlg : public CControllableDialog
{
// Construction
public:
	void DestroySubDialog();
	CT3InfoDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CT3InfoDlg)
	enum { IDD = IDD_DLG_T3_INFO };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CT3InfoDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CT3InfoDlg)
	afx_msg void OnNext();
	virtual BOOL OnInitDialog();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CT3ConfirmDlg* pDialog;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_T3INFODLG_H__5B896239_A5D0_4403_BBBE_AAF6D148D446__INCLUDED_)
