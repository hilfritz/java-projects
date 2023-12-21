// TEPDefaultDlg.h: interface for the CTEPDefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TEPDEFAULTDLG_H__F1B7E95F_8BD9_4F54_BE51_D1FD7B7CD42E__INCLUDED_)
#define AFX_TEPDEFAULTDLG_H__F1B7E95F_8BD9_4F54_BE51_D1FD7B7CD42E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "EMASVMSDefaultDlg.h"
#include "VmsViewerCtrl.h"

/////////////////////////////////////////////////////////////////////////////
// CTEPDefaultDlg dialog

class CTEPDefaultDlg : public CEMASVMSDefaultDlg
{
	// Construction
	public:
		CTEPDefaultDlg(CWnd* pParent = NULL); 
	private:
		//Overrides
		CString GetDefaultVms() const;
		CString GetDefaultVmsPage() const;
		void GetTemplateIdList(CStringArray& alist);
		void GetTemplateList(std::vector<CString> templateIdList, CStringArray& alist);
		CString GetBlankTemplateName();
		CString GetDefaultTemplateId(bool hybrid);
		void SetButtonToggled();
		void SetButtonUnToggled();
		short GetToggleDuration();
		CString GetEqtType();
		bool SupportHybrid();

		// Dialog Data
		//{{AFX_DATA(CTEPDefaultDlg)
		enum { IDD = IDD_DLG_TEP_DEFAULT };
		//}}AFX_DATA


		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CTEPDefaultDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CTEPDefaultDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TEPDEFAULTDLG_H__F1B7E95F_8BD9_4F54_BE51_D1FD7B7CD42E__INCLUDED_)
