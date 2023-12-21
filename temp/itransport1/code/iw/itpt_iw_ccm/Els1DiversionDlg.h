#if !defined(AFX_ELS1DIVERSIONDLG_H__79E4F18D_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
#define AFX_ELS1DIVERSIONDLG_H__79E4F18D_332C_11D7_8D0E_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1DiversionDlg.h : header file
//
#include "ControllableDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CEls1DiversionDlg dialog

class CEls1DiversionDlg : public CControllableDialog
{
// Construction
public:
	void SetTextField(CIRDataDiversion *pIrDiv);
	void RetrieveDlgData(CIRDataDiversion *pIrDiv);
	CEls1DiversionDlg(CWnd* pParent = NULL);   // standard constructor
	int CreateContent(CDC *pDC, int YCoor); // added by XS
    void DisableComments(BOOL flag);
// Dialog Data
	//{{AFX_DATA(CEls1DiversionDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_DIVERSION };
	CEdit	m_Comments;
	CString	m_strComments;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1DiversionDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL


//*YL*------------------------------------------------
	// ***************************************
	// for I/O use -- to|from database
//	CString strComments;
	// ***************************************
//*YL*------------------------------------------------


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls1DiversionDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CString GetComments(); // added by XS
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1DIVERSIONDLG_H__79E4F18D_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
