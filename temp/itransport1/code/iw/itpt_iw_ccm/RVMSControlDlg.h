#if !defined(AFX_RVMSCONTROLDLG_H__674F0F6F_BD1D_408C_8A87_3DEEB45BA5C4__INCLUDED_)
#define AFX_RVMSCONTROLDLG_H__674F0F6F_BD1D_408C_8A87_3DEEB45BA5C4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#pragma warning(disable: 4786) // Visual C++ 6.0 does not support std container very well

/////////////////////////////////////////////////////////////////////////////
// CRVMSControlDlg dialog
// RVMSControlDlg.h : header file
// Author: Dinh Khac Thanh
// Copyright Steria Asia Pte Ltd 2010


#include "VmsViewerCtrl.h"
#include "EAVMSControlDlg.h"
#include "GlobeVar.h"

class CRVMSControlDlg : public CEAVMSControlDlg
{
	public:
		CRVMSControlDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
	private:
		// Dialog Data
		//{{AFX_DATA(CRVMSControlDlg)
		enum { IDD = IDD_DLG_RVMS_CTL };
		//}}AFX_DATA

		// Overrides
		CString GetDefaultVms();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CRVMSControlDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CRVMSControlDlg)
		afx_msg void OnVmsLib();
		virtual BOOL OnInitDialog();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_RVMSCONTROLDLG_H__674F0F6F_BD1D_408C_8A87_3DEEB45BA5C4__INCLUDED_)
