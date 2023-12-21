// VMS2ControlDlg.h: interface for the VMS2ControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMS2CONTROLDLG_H__BB81B548_B20F_46FF_B08B_0C7B61820956__INCLUDED_)
#define AFX_VMS2CONTROLDLG_H__BB81B548_B20F_46FF_B08B_0C7B61820956__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "PgsVMSControlDlg.h"
#include "GlobeVar.h"

class VMS2ControlDlg : public CPgsVMSControlDlg  
{
	public:
		VMS2ControlDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
		~VMS2ControlDlg();
	private:
		// Dialog Data
		//{{AFX_DATA(VMS2ControlDlg)
		enum { IDD = IDD_DLG_VMS2_CTL };
		//}}AFX_DATA

		// Overrides
		CString GetDefaultVms();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(VMS2ControlDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(VMS2ControlDlg)
		afx_msg void OnVmsLib();
		virtual BOOL OnInitDialog();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_VMS2CONTROLDLG_H__BB81B548_B20F_46FF_B08B_0C7B61820956__INCLUDED_)
