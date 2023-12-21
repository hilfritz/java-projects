// CvmsStatusDlg.h: interface for the CCvmsStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_CVMSSTATUSDLG_H__875B1DD2_316C_4AB6_8595_F4C10A1ECFC1__INCLUDED_)
#define AFX_CVMSSTATUSDLG_H__875B1DD2_316C_4AB6_8595_F4C10A1ECFC1__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "EaVmsStatus.h"

class CCvmsStatusDlg : public CEaVmsStatus
{
	public:
		CCvmsStatusDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
	private:
		// Dialog Data
		//{{AFX_DATA(CCvmsStatusDlg)
		enum { IDD = IDD_DLG_CVMS_STATUS };
		//}}AFX_DATA

		// Overrides
		CString GetDefaultVms();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CCvmsStatusDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:
		// Generated message map functions
		//{{AFX_MSG(CCvmsStatusDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_CVMSSTATUSDLG_H__875B1DD2_316C_4AB6_8595_F4C10A1ECFC1__INCLUDED_)
