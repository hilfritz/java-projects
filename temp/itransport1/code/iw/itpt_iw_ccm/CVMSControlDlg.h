#if !defined(AFX_CVMSCONTROLDLG_H__3CCA1D04_14F2_4AAD_8E1E_C802C1DF8554__INCLUDED_)
#define AFX_CVMSCONTROLDLG_H__3CCA1D04_14F2_4AAD_8E1E_C802C1DF8554__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CVMSControlDlg.h : header file
//
#include "VmsViewerCtrl.h"
#include "EAVMSControlDlg.h"
#include "GlobeVar.h"
/////////////////////////////////////////////////////////////////////////////
// CCVMSControlDlg dialog

class CCVMSControlDlg : public CEAVMSControlDlg
{
	public:
		CCVMSControlDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
	private:
		// Dialog Data
		//{{AFX_DATA(CCVMSControlDlg)
		enum { IDD = IDD_DLG_CVMS_CTL };
		//}}AFX_DATA

		// Overrides
		CString GetDefaultVms();
		void SetButtonToggled();
		void SetButtonUnToggled();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CCVMSControlDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CCVMSControlDlg)
		afx_msg void OnVmsLib();
		virtual BOOL OnInitDialog();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};
//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CVMSCONTROLDLG_H__3CCA1D04_14F2_4AAD_8E1E_C802C1DF8554__INCLUDED_)
