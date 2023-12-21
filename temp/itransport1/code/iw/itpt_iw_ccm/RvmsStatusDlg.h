// RvmsStatusDlg.h: interface for the CRvmsStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_RVMSSTATUSDLG_H__9FECA02E_F259_4956_8185_8EFAE7F6A0A9__INCLUDED_)
#define AFX_RVMSSTATUSDLG_H__9FECA02E_F259_4956_8185_8EFAE7F6A0A9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "EaVmsStatus.h"

class CRvmsStatusDlg : public CEaVmsStatus
{
	public:
		CRvmsStatusDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
	private:
		// Dialog Data
		//{{AFX_DATA(CRvmsStatusDlg)
		enum { IDD = IDD_DLG_RVMS_STATUS };
		//}}AFX_DATA

		// Overrides
		CString GetDefaultVms();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CRvmsStatusDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:
		// Generated message map functions
		//{{AFX_MSG(CRvmsStatusDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_RVMSSTATUSDLG_H__9FECA02E_F259_4956_8185_8EFAE7F6A0A9__INCLUDED_)
