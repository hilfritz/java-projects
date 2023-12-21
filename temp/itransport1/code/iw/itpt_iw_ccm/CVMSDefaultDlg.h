#if !defined(AFX_CVMSDEFAULTDLG_H__EA98385D_FCC2_4E77_815C_06C55ED89534__INCLUDED_)
#define AFX_CVMSDEFAULTDLG_H__EA98385D_FCC2_4E77_815C_06C55ED89534__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CVMSDefaultDlg.h : header file
// Copyright: Steria Asia Pte Ltd 2010
// Author: Dinh Khac Thanh

#include "EAVMSDefaultDlg.h"
#include "VmsViewerCtrl.h"

/////////////////////////////////////////////////////////////////////////////
// CCVMSDefaultDlg dialog

class CCVMSDefaultDlg : public CEAVMSDefaultDlg
{
	// Construction
	public:
		CCVMSDefaultDlg(CWnd* pParent = NULL); 
	private:
		//Overrides
		CString GetDefaultVms() const;
		void InitTemplateList(CComboBox& combo, bool showBlank);
		CString GetBlankTemplateName();
		void SetButtonToggled();
		void SetButtonUnToggled();

		// Dialog Data
		//{{AFX_DATA(CCVMSDefaultDlg)
		enum { IDD = IDD_DLG_CVMS_DEFAULT };
		//}}AFX_DATA


		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CCVMSDefaultDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CCVMSDefaultDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CVMSDEFAULTDLG_H__EA98385D_FCC2_4E77_815C_06C55ED89534__INCLUDED_)
