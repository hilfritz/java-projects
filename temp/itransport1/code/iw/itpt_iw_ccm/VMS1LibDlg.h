// VMS1LibDlg.h: interface for the CVMS1LibDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMS1LIBDLG_H__E7985508_59B4_44AB_85CE_2D0B04CEF92A__INCLUDED_)
#define AFX_VMS1LIBDLG_H__E7985508_59B4_44AB_85CE_2D0B04CEF92A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "VmsViewerCtrl.h"
#include "PgsVMSLibDlg.h"
using namespace vms;

class CVMS1LibDlg : public CPgsVMSLibDlg  
{
	// Construction
	public:
		CVMS1LibDlg(CWnd* pParent = NULL);   // standard constructor

		// Dialog Data
		//{{AFX_DATA(CRVMSLibDlg)
		enum { IDD = IDD_DLG_VMS1_LIB };
		//}}AFX_DATA

	private:
		CGlobeVar::ST_T_VMS1 PrepareData() const; 
		// Overrides
		int AddToParentList() const; 
		void ModifyParentList() const;
		void DeleteFromParentList() const;
		CString GetFromParentList() const;

		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CVMS1LibDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CVMS1LibDlg)
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_VMS1LIBDLG_H__E7985508_59B4_44AB_85CE_2D0B04CEF92A__INCLUDED_)
