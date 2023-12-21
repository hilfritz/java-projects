// TEPStatusDlg.h: interface for the CTEPStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TEPSTATUSDLG_H__D51C3539_9DFF_493A_88AA_A43A9AC34906__INCLUDED_)
#define AFX_TEPSTATUSDLG_H__D51C3539_9DFF_493A_88AA_A43A9AC34906__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "EmasVmsStatus.h"

class CTEPStatusDlg : public CEmasVmsStatus
{
	public:
		CTEPStatusDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
	private:
		// Dialog Data
		//{{AFX_DATA(CTEPStatusDlg)
		enum { IDD = IDD_DLG_TEP_STATUS };
		//}}AFX_DATA
		
		// Overrides
		CString GetDefaultVms();
		CString GetDefaultVmsPage();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CTEPStatusDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL
		
		// Implementation
	protected:
		// Generated message map functions
		//{{AFX_MSG(CTEPStatusDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_TEPSTATUSDLG_H__D51C3539_9DFF_493A_88AA_A43A9AC34906__INCLUDED_)
