// TEPControlDlg.h: interface for the CTEPControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TEPCONTROLDLG_H__3125BF1F_D738_49D0_81BE_83C72967A40C__INCLUDED_)
#define AFX_TEPCONTROLDLG_H__3125BF1F_D738_49D0_81BE_83C72967A40C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TEPControlDlg.h : header file
//
#include "VmsViewerCtrl.h"
#include "EMASVMSControlDlg.h"
#include "GlobeVar.h"
/////////////////////////////////////////////////////////////////////////////
// CTEPControlDlg dialog

class CTEPControlDlg : public CEMASVMSControlDlg
{
	public:
		CTEPControlDlg(CWnd* pParent = NULL);   // standard constructor
		void DoAction(CString sType, CString sCommand);
	private:
		// Dialog Data
		//{{AFX_DATA(CTEPControlDlg)
		enum { IDD = IDD_DLG_TEP_CTL };
		//}}AFX_DATA

		// Overrides
		CString GetDefaultVms();
		CString GetDefaultVmsPage();
		CString GetFirstVmsPage();
		void SetButtonToggled();
		void SetButtonUnToggled();
		short GetToggleDuration();
		short GetToggleDuration(bool showMsgbox);
		CString GetEqtType();
		bool SupportHybrid();
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CTEPControlDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CTEPControlDlg)
		afx_msg void OnVmsLib();
		virtual BOOL OnInitDialog();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};
//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TEPCONTROLDLG_H__3125BF1F_D738_49D0_81BE_83C72967A40C__INCLUDED_)
