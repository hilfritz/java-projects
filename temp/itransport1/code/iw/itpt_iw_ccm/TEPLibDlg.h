// TEPLibDlg.h: interface for the CTEPLibDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TEPLIBDLG_H__79D57E72_8068_4BB6_976E_CED631A34B8E__INCLUDED_)
#define AFX_TEPLIBDLG_H__79D57E72_8068_4BB6_976E_CED631A34B8E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TEPLibDlg.h : header file
//
#include "VmsViewerCtrl.h"
#include "EMASVMSLibDlg.h"
using namespace vms;

class CTEPLibDlg : public CEMASVMSLibDlg
{
	// Construction
	public:
		CTEPLibDlg(CWnd* pParent = NULL);   // standard constructor

		// Dialog Data
		//{{AFX_DATA(CTEPLibDlg)
		enum { IDD = IDD_DLG_TEP_LIB };
		//}}AFX_DATA

	private:
		CGlobeVar::ST_T_TEP PrepareData() const; 
		// Overrides
		int AddToParentList() const; 
		void ModifyParentList() const;
		void DeleteFromParentList() const;
		CString GetFromParentList();
		CString GetDefaultTemplateId() const;
		CString GetDefaultVmsPage() const;
		short GetToggleDuration();
		CString GetEqtType();

		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CTEPLibDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CTEPLibDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TEPLIBDLG_H__79D57E72_8068_4BB6_976E_CED631A34B8E__INCLUDED_)
