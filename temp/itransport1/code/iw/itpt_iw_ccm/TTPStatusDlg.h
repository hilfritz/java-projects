// TTPStatusDlg.h: interface for the CTTPStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TTPSTATUSDLG_H__80741C0F_6F14_4DEA_9C89_A1645DF949FF__INCLUDED_)
#define AFX_TTPSTATUSDLG_H__80741C0F_6F14_4DEA_9C89_A1645DF949FF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "EmasVmsStatus.h"

class CTTPStatusDlg : public CEmasVmsStatus
{
	public:
		CTTPStatusDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
	private:
		// Dialog Data
		//{{AFX_DATA(CTTPStatusDlg)
		enum { IDD = IDD_DLG_TTP_STATUS };
		//}}AFX_DATA
		
		// Overrides
		CString GetDefaultVms();
		CString GetDefaultVmsPage();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CTTPStatusDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL
		
		// Implementation
	protected:
		// Generated message map functions
		//{{AFX_MSG(CTTPStatusDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_TTPSTATUSDLG_H__80741C0F_6F14_4DEA_9C89_A1645DF949FF__INCLUDED_)
