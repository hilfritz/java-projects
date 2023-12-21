#if !defined(AFX_RVMSLIBDLG_H__144B0A58_9D70_4E7E_B76B_5841C2419A33__INCLUDED_)
#define AFX_RVMSLIBDLG_H__144B0A58_9D70_4E7E_B76B_5841C2419A33__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// RVMSLibDlg.h : header file
//
#include "VmsViewerCtrl.h"
#include "EAVMSLibDlg.h"
#include "IWErrorLog.h"

using namespace vms;

/////////////////////////////////////////////////////////////////////////////
// CRVMSLibDlg dialog
// Copyright 2010 Steria Asia Pte Ltd
// Author Dinh Khac Thanh

class CRVMSLibDlg : public CEAVMSLibDlg
{
	// Construction
	public:
		CRVMSLibDlg(CWnd* pParent = NULL);   // standard constructor

		// Dialog Data
		//{{AFX_DATA(CRVMSLibDlg)
		enum { IDD = IDD_DLG_RVMS_LIB };
		//}}AFX_DATA

	private:
		CGlobeVar::ST_T_RVMS PrepareData() const; 
		// Overrides
		int AddToParentList() const; 
		void ModifyParentList() const;
		void DeleteFromParentList() const;
		CString GetFromParentList();
		CString GetDefaultTemplateId() const;

		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CRVMSLibDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CRVMSLibDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_RVMSLIBDLG_H__144B0A58_9D70_4E7E_B76B_5841C2419A33__INCLUDED_)
