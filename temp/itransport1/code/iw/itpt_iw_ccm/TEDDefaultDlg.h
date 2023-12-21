#if !defined(AFX_TEDDEFAULTDLG_H__C6B887F4_427A_4961_A306_90790D3C63AC__INCLUDED_)
#define AFX_TEDDEFAULTDLG_H__C6B887F4_427A_4961_A306_90790D3C63AC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TEDDefaultDlg.h : header file
//


#include "ControllableDialog.h"


/////////////////////////////////////////////////////////////////////////////
// CTEDDefaultDlg dialog

class CTEDDefaultDlg : public CControllableDialog
{
// Construction
public:
	CTEDDefaultDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CTEDDefaultDlg)
	enum { IDD = IDD_DLG_TED_DEFAULT };
	CStatic	m_StaticLine3a;
	CStatic	m_StaticLine3;
	CStatic	m_StaticLine2a;
	CStatic	m_StaticLine2;
	CStatic	m_StaticLine1a;
	CStatic	m_StaticLine1;
	CButton	m_StaticFrm2;
	CButton	m_StaticFrm1;
	CButton	m_StaticProposedFrm;
	CButton	m_TedConfirm;
	CButton	m_TedClear;
	CButton	m_TedCancel;
	CButton	m_TedModify;
	CStatic	m_CurLine3;
	CStatic	m_CurLine2;
	CStatic	m_CurLine1;
	CStatic	m_CurAltLine3;
	CStatic	m_CurAltLine2;
	CStatic	m_CurAltLine1;
	CEdit	m_Edit1;
	CEdit	m_Edit1A;
	CEdit	m_Edit2;
	CEdit	m_Edit2A;
	CEdit	m_Edit3A;
	CEdit	m_Edit3;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTEDDefaultDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL


public:
	CString sNewMsg;

	void DoAction(CString sType, CString sCommand);
	void ShowCurrentStatus(CString sMsg); 
	void HideCurrentStatus();
	void SetInputAreaEnable(BOOL bKey);
	void CopyDataToInputArea();
	BOOL CollectNewInput() ;
	void MsgTooLong();									


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTEDDefaultDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnTedClear();
	afx_msg void OnTedModify();
	afx_msg void OnTedConfirm();
	afx_msg void OnTedCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TEDDEFAULTDLG_H__C6B887F4_427A_4961_A306_90790D3C63AC__INCLUDED_)
