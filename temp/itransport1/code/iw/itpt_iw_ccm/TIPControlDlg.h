// TIPControlDlg.h: interface for the CTIPControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TIPCONTROLDLG_H__7C352EDE_3371_4C0E_93C2_B2362B695EEF__INCLUDED_)
#define AFX_TIPCONTROLDLG_H__7C352EDE_3371_4C0E_93C2_B2362B695EEF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TIPControlDlg.h : header file
//
#include "VmsViewerCtrl.h"
#include "EMASVMSControlDlg.h"
#include "GlobeVar.h"
/////////////////////////////////////////////////////////////////////////////
// CTIPControlDlg dialog

class CTIPControlDlg : public CEMASVMSControlDlg
{
	public:
		CTIPControlDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
	private:
		// Dialog Data
		//{{AFX_DATA(CTIPControlDlg)
		enum { IDD = IDD_DLG_TIP_CTL };
		//}}AFX_DATA

		// Overrides
		CString GetDefaultVms();
		CString GetDefaultVmsPage();
		CString GetFirstVmsPage();
		void SetButtonToggled();
		void SetButtonUnToggled();
		short GetToggleDuration();
		short GetToggleDuration(bool showMsgbox);
		CString GetEqtType();
		bool SupportHybrid();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CTIPControlDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CTIPControlDlg)
		afx_msg void OnVmsLib();
		virtual BOOL OnInitDialog();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};
//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TIPCONTROLDLG_H__7C352EDE_3371_4C0E_93C2_B2362B695EEF__INCLUDED_)
