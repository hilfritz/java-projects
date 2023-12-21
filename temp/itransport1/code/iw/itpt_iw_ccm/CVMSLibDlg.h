#if !defined(AFX_CVMSLIBDLG_H__E8F6C407_9D6E_4496_A210_DDFD4B0E1862__INCLUDED_)
#define AFX_CVMSLIBDLG_H__E8F6C407_9D6E_4496_A210_DDFD4B0E1862__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CVMSLibDlg.h : header file
//
#include "VmsViewerCtrl.h"
#include "EAVMSLibDlg.h"
using namespace vms;

/////////////////////////////////////////////////////////////////////////////
// CCVMSLibDlg dialog
// Copyright 2010 Steria Asia Pte Ltd
// Author Dinh Khac Thanh

class CCVMSLibDlg : public CEAVMSLibDlg
{
	// Construction
	public:
		CCVMSLibDlg(CWnd* pParent = NULL);   // standard constructor

		// Dialog Data
		//{{AFX_DATA(CCVMSLibDlg)
		enum { IDD = IDD_DLG_CVMS_LIB };
		//}}AFX_DATA

	private:
		CGlobeVar::ST_T_CVMS PrepareData() const; 
		// Overrides
		int AddToParentList() const; 
		void ModifyParentList() const;
		void DeleteFromParentList() const;
		CString GetFromParentList();
		CString GetDefaultTemplateId() const;

		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CCVMSLibDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CCVMSLibDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CVMSLIBDLG_H__E8F6C407_9D6E_4496_A210_DDFD4B0E1862__INCLUDED_)
