// VMS2LibDlg.h: interface for the CVMS2LibDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMS2LIBDLG_H__39E813C1_0CA1_4503_BC84_C8D00AF5A586__INCLUDED_)
#define AFX_VMS2LIBDLG_H__39E813C1_0CA1_4503_BC84_C8D00AF5A586__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "VmsViewerCtrl.h"
#include "PgsVMSLibDlg.h"

class CVMS2LibDlg : public CPgsVMSLibDlg  
{
	// Construction
	public:
		CVMS2LibDlg(CWnd* pParent = NULL);   // standard constructor

		// Dialog Data
		//{{AFX_DATA(CRVMSLibDlg)
		enum { IDD = IDD_DLG_VMS2_LIB };
		//}}AFX_DATA

	private:
		CGlobeVar::ST_T_VMS2 PrepareData() const; 
		// Overrides
		int AddToParentList() const; 
		void ModifyParentList() const;
		void DeleteFromParentList() const;
		CString GetFromParentList() const;

		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CVMS2LibDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CVMS2LibDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_VMS2LIBDLG_H__39E813C1_0CA1_4503_BC84_C8D00AF5A586__INCLUDED_)
