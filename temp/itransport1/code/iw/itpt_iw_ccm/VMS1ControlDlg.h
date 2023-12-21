// VMS1ControlDlg.h: interface for the VMS1ControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMS1CONTROLDLG_H__2127ECE0_4086_4DA9_8483_A04731D280F3__INCLUDED_)
#define AFX_VMS1CONTROLDLG_H__2127ECE0_4086_4DA9_8483_A04731D280F3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "PgsVMSControlDlg.h"
#include "GlobeVar.h"

class VMS1ControlDlg : public CPgsVMSControlDlg  
{
	public:
		VMS1ControlDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
		~VMS1ControlDlg();
	private:
		// Dialog Data
		//{{AFX_DATA(VMS1ControlDlg)
		enum { IDD = IDD_DLG_VMS1_CTL };
		//}}AFX_DATA

		// Overrides
		CString GetDefaultVms();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(VMS1ControlDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(VMS1ControlDlg)
		afx_msg void OnVmsLib();
		virtual BOOL OnInitDialog();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_VMS1CONTROLDLG_H__2127ECE0_4086_4DA9_8483_A04731D280F3__INCLUDED_)
