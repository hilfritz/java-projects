// TIPStatusDlg.h: interface for the CTIPStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TIPSTATUSDLG_H__292BE597_7616_4F61_97F0_0D66D2446E51__INCLUDED_)
#define AFX_TIPSTATUSDLG_H__292BE597_7616_4F61_97F0_0D66D2446E51__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "EmasVmsStatus.h"

class CTIPStatusDlg : public CEmasVmsStatus
{
	public:
		CTIPStatusDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
	private:
		// Dialog Data
		//{{AFX_DATA(CTIPStatusDlg)
		enum { IDD = IDD_DLG_TIP_STATUS };
		//}}AFX_DATA
		
		// Overrides
		CString GetDefaultVms();
		CString GetDefaultVmsPage();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CTIPStatusDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL
		
		// Implementation
	protected:
		// Generated message map functions
		//{{AFX_MSG(CTIPStatusDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_TIPSTATUSDLG_H__292BE597_7616_4F61_97F0_0D66D2446E51__INCLUDED_)
