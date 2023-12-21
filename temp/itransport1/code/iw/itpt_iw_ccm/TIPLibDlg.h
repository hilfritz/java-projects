// TIPLibDlg.h: interface for the CTIPLibDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TIPLIBDLG_H__DDDB9F7B_950C_4615_8196_14FE6360A65F__INCLUDED_)
#define AFX_TIPLIBDLG_H__DDDB9F7B_950C_4615_8196_14FE6360A65F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TIPLibDlg.h : header file
//
#include "VmsViewerCtrl.h"
#include "EMASVMSLibDlg.h"
using namespace vms;

class CTIPLibDlg : public CEMASVMSLibDlg
{
	// Construction
	public:
		CTIPLibDlg(CWnd* pParent = NULL);   // standard constructor

		// Dialog Data
		//{{AFX_DATA(CTIPLibDlg)
		enum { IDD = IDD_DLG_TIP_LIB };
		//}}AFX_DATA

	private:
		CGlobeVar::ST_T_TIP PrepareData() const; 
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
		//{{AFX_VIRTUAL(CTIPLibDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CTIPLibDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TIPLIBDLG_H__DDDB9F7B_950C_4615_8196_14FE6360A65F__INCLUDED_)
