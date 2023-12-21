

#if !defined(AFX_KPEOPEFILTERDLG_H__A2DE6C18_DA36_4A69_953F_1702EB175DD4__INCLUDED_)
#define AFX_KPEOPEFILTERDLG_H__A2DE6C18_DA36_4A69_953F_1702EB175DD4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// KpeOPEFilterDlg.h : header file
//
#include "KPEOPEStatuView.h"
/////////////////////////////////////////////////////////////////////////////
// CKpeOPEFilterDlg dialog

class CKpeOPEFilterDlg : public CDialog
{
// Construction
public:
	CKpeOPEFilterDlg(CWnd* pParent = NULL);   // standard constructor


	OPE_STAUTS_Filter_struct_KPE m_Filter;
	void SetFilter(OPE_STAUTS_Filter_struct_KPE m_filter);
// Dialog Data
	//{{AFX_DATA(CKpeOPEFilterDlg)
	enum { IDD = IDD_KPEOPEFILTERGUI_DIALOG };
	BOOL	m_bALL;
	BOOL	m_bBAR;
	BOOL	m_bAVMS;
	BOOL	m_bEVMS;
	BOOL	m_bLUS;
	BOOL	m_bTFS;
	BOOL	m_bTID;
	BOOL	m_bTLED;
	BOOL	m_bTVMS;
	BOOL	m_bVSL;
	BOOL	m_bCCTC;
	BOOL	m_bAIDC;
	BOOL	m_bAVMM;
	BOOL	m_bMIDC;
	BOOL	m_bMVMS;
	BOOL	m_bTCLM;
	BOOL	m_bTFSM;
	BOOL	m_bVSLM;
	BOOL	m_bEVMM;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CKpeOPEFilterDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
    void SaveFilterSetting();
	// Generated message map functions
	//{{AFX_MSG(CKpeOPEFilterDlg)
	afx_msg void OnButtonKpeopeFilter();
	afx_msg void OnCheckKpeopeAll();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_KPEOPEFILTERDLG_H__A2DE6C18_DA36_4A69_953F_1702EB175DD4__INCLUDED_)
