#if !defined(AFX_RVMSDEFAULTDLG_H__6E70AB61_6FEA_4E51_811F_29D81B90CEF4__INCLUDED_)
#define AFX_RVMSDEFAULTDLG_H__6E70AB61_6FEA_4E51_811F_29D81B90CEF4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// RVMSDefaultDlg.h : header file
// Copyright: Steria Asia Pte Ltd 2010
// Author: Dinh Khac Thanh

#include "EAVMSDefaultDlg.h"
#include "VmsViewerCtrl.h"

/////////////////////////////////////////////////////////////////////////////
// CRVMSDefaultDlg dialog

class CRVMSDefaultDlg : public CEAVMSDefaultDlg
{
	// Construction
	public:
		CRVMSDefaultDlg(CWnd* pParent = NULL); 
	private:
		//Overrides
		CString GetDefaultVms() const;
		void InitTemplateList(CComboBox& combo, bool showBlank);
		CString GetBlankTemplateName();

		// Dialog Data
		//{{AFX_DATA(CRVMSDefaultDlg)
		enum { IDD = IDD_DLG_RVMS_DEFAULT };
		//}}AFX_DATA


		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CRVMSDefaultDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CRVMSDefaultDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_RVMSDEFAULTDLG_H__6E70AB61_6FEA_4E51_811F_29D81B90CEF4__INCLUDED_)
