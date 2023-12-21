#if !defined(AFX_VMSSAVESELECTION_H__CF45A27C_2E95_47F7_AE26_ADB27EE005F8__INCLUDED_)
#define AFX_VMSSAVESELECTION_H__CF45A27C_2E95_47F7_AE26_ADB27EE005F8__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// VMSSaveSelection.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CVMSSaveSelection dialog

class CVMSSaveSelection : public CDialog
{
// Construction
public:
	CVMSSaveSelection(CWnd* pParent = NULL);   // standard constructor
	bool bSelection;
	bool m_bLSelected;

// Dialog Data
	//{{AFX_DATA(CVMSSaveSelection)
	enum { IDD = IDD_DLG_VMS_SAVEOPTION };
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CVMSSaveSelection)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CVMSSaveSelection)
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_VMSSAVESELECTION_H__CF45A27C_2E95_47F7_AE26_ADB27EE005F8__INCLUDED_)
