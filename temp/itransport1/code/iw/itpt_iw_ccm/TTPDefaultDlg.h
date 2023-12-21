// TTPDefaultDlg.h: interface for the CTTPDefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TTPDEFAULTDLG_H__A04F262C_5F8B_4523_BC77_086C84ACF4F0__INCLUDED_)
#define AFX_TTPDEFAULTDLG_H__A04F262C_5F8B_4523_BC77_086C84ACF4F0__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "EMASVMSDefaultDlg.h"
#include "VmsViewerCtrl.h"

/////////////////////////////////////////////////////////////////////////////
// CTTPDefaultDlg dialog

class CTTPDefaultDlg : public CEMASVMSDefaultDlg
{
	// Construction
	public:
		CTTPDefaultDlg(CWnd* pParent = NULL); 
	private:
		//Overrides
		CString GetDefaultVms() const;
		CString GetDefaultVmsPage() const;
		void GetTemplateIdList(CStringArray& alist);
		void GetTemplateList(std::vector<CString> templateIdList, CStringArray& alist);
		CString GetBlankTemplateName();
		CString GetDefaultTemplateId(bool hybrid);
		short GetToggleDuration();
		CString GetEqtType();
		bool SupportHybrid();

		// Dialog Data
		//{{AFX_DATA(CTTPDefaultDlg)
		enum { IDD = IDD_DLG_TTP_DEFAULT };
		//}}AFX_DATA


		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CTTPDefaultDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CTTPDefaultDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TTPDEFAULTDLG_H__A04F262C_5F8B_4523_BC77_086C84ACF4F0__INCLUDED_)
