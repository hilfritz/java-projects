// TTPControlDlg1.h: interface for the CTTPControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TTPCONTROLDLG1_H__EF14B39D_DA56_46AA_AE09_F1FB6D55A661__INCLUDED_)
#define AFX_TTPCONTROLDLG1_H__EF14B39D_DA56_46AA_AE09_F1FB6D55A661__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#pragma warning(disable: 4786) // Visual C++ 6.0 does not support std container very well

/////////////////////////////////////////////////////////////////////////////
// CTTPControlDlg dialog
// TTPControlDlg.h : header file

#include "VmsViewerCtrl.h"
#include "EMASVMSControlDlg.h"
#include "GlobeVar.h"

class CTTPControlDlg : public CEMASVMSControlDlg
{
public:
	CTTPControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
private:
	// Dialog Data
	//{{AFX_DATA(CTTPControlDlg)
	enum { IDD = IDD_DLG_TTP_CTL };
	//}}AFX_DATA

	// Overrides
	CString GetDefaultVms();
	CString GetDefaultVmsPage();
	CString GetFirstVmsPage();
	short GetToggleDuration();
	short GetToggleDuration(bool showMsgbox);
	CString GetEqtType();
	bool SupportHybrid();
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTTPControlDlg)
protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL
	
	// Implementation
protected:
	
	// Generated message map functions
	//{{AFX_MSG(CTTPControlDlg)
	afx_msg void OnVmsLib();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TTPCONTROLDLG1_H__EF14B39D_DA56_46AA_AE09_F1FB6D55A661__INCLUDED_)
