#if !defined(AFX_TTDDEFAULTDLG_H__EBF1FCFB_3B34_4B9A_9F2A_307C3645C860__INCLUDED_)
#define AFX_TTDDEFAULTDLG_H__EBF1FCFB_3B34_4B9A_9F2A_307C3645C860__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TTDDefaultDlg.h : header file
//


#include "ControllableDialog.h"


/////////////////////////////////////////////////////////////////////////////
// CTTDDefaultDlg dialog

class CTTDDefaultDlg : public CControllableDialog
{
// Construction
public:
	CTTDDefaultDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CTTDDefaultDlg)
	enum { IDD = IDD_DLG_TTD_DEFAULT };
	CStatic	m_StaticLine1b;
	CStatic	m_StaticLine1a;
	CButton	m_StaticProposedFrm;
	CButton	m_TtdCancel;
	CButton	m_TtdClear;
	CButton	m_TtdConfirm;
	CStatic	m_CurAltLine2;
	CStatic	m_CurAltLine1;
	CEdit	m_Edit1;
	CEdit	m_Edit2;
	CEdit	m_Edit3;
	CButton	m_TtdModify;
	CStatic	m_CurLine1;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTTDDefaultDlg)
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
	//{{AFX_MSG(CTTDDefaultDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnTtdClear();
	afx_msg void OnTtdModify();
	afx_msg void OnTtdConfirm();
	afx_msg void OnTtdCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TTDDEFAULTDLG_H__EBF1FCFB_3B34_4B9A_9F2A_307C3645C860__INCLUDED_)
