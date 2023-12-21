#if !defined(AFX_GLIDEACTIONLISTDLG_H__2B422768_AC43_43B1_93A9_2DE82E00C098__INCLUDED_)
#define AFX_GLIDEACTIONLISTDLG_H__2B422768_AC43_43B1_93A9_2DE82E00C098__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GlideActionListDlg.h : header file
//
#include "GlideDlg.h"
#include "GlideOIInterface.h"
#include "FunctionControl.h"
#include "ReportCtrl.h"	
/////////////////////////////////////////////////////////////////////////////
// CGlideActionListDlg dialog

class CGlideActionListDlg : public CGlideDlg
{
// Construction
public:
	CGlideActionListDlg(CWnd* pParent = NULL);   // standard constructor
	
	virtual void DoAction(CString sType, CString sCommand);
	BOOL	m_ValidateUser();
	void	m_InitSelection(BOOL bCtrl);
	void	m_LoadSelection();
	void    m_LoadActionList(CString m_strRegName);
	void    m_LoadActionList(CString m_strRegName, CString m_strAction);
	void	m_DisableAllControl();
	void	m_AddPPCmdToBuffer(PPCommandStruct);
	void	showCmdList(int i_selected);
	void	InitListHeader();
public:
	int		m_iWorkMode;		// 4 modes: Control = 0, PPAddEdit = 1, PPViewEdit = 2, ImplementView = 3
	CString	m_strRegID;
	CString m_strSiteID;
	CString	m_strActionList;
	int		m_iCmdIndex;
	CString _sRegName;

	PPCommandStruct m_PPCmdString;
// Dialog Data
	//{{AFX_DATA(CGlideActionListDlg)
	enum { IDD = IDD_DLG_GLIDEACTIONLIST };
	CReportCtrl	m_CmdList;
	CComboBox	m_GlideActionList;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGlideActionListDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CGlideActionListDlg)
	afx_msg void OnGlideAlApply();
	afx_msg void OnGlideAlCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnEditchangeGlideAlChangeval();
	afx_msg void OnSelchangeGlideAlChangeval();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GLIDEACTIONLISTDLG_H__2B422768_AC43_43B1_93A9_2DE82E00C098__INCLUDED_)
