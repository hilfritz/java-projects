/******************************************************************************************/
/* 								FaxEventEditDlg.cpp										  */
/*----------------------------------------------------------------------------------------*/ 
/*	This class is to implement IW Fax template event edit dialog						  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 20/08/2003														  */
/* Last modified	: 20/08/2003														  */
/******************************************************************************************/
#if !defined(AFX_FAXEVENTEDITDLG_H__7BD76991_E9A5_46F5_84CB_1ED7D2E714AD__INCLUDED_)
#define AFX_FAXEVENTEDITDLG_H__7BD76991_E9A5_46F5_84CB_1ED7D2E714AD__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// FaxEventEditDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CFaxEventEditDlg dialog

class CFaxEventEditDlg : public CControllableDialog
{
// Construction
public:
	CFaxEventEditDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CFaxEventEditDlg)
	enum { IDD = IDD_DLG_FAXTEMPLATE_EVENTEDIT };
	CString	m_EventValue;
	CString	m_EventLabel;
	//}}AFX_DATA
	CString GetEventValue()	{ return m_EventValue; };
	CString GetEventLabel()	{ return m_EventLabel; };
	void SetEventProperty(CString label, CString val) { m_EventLabel = label; m_EventValue = val;};

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFaxEventEditDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CFaxEventEditDlg)
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FAXEVENTEDITDLG_H__7BD76991_E9A5_46F5_84CB_1ED7D2E714AD__INCLUDED_)
