#if !defined(AFX_CONTROLLABLEDIALOG_H__F415D170_FF84_476F_A8CC_B836E5ACD2BF__INCLUDED_)
#define AFX_CONTROLLABLEDIALOG_H__F415D170_FF84_476F_A8CC_B836E5ACD2BF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ControllableDialog.h : header file
//
#include "GlobeVar.h"
#include "FunctionControl.h"			

/////////////////////////////////////////////////////////////////////////////
// CControllableDialog dialog
class CIWApp;
class CMainFrame;
class CTestMain;
class CTestMainWnd;
class CControllableDialog : public CDialog
{
	// Construction
	public:
		//	CControllableDialog(CWnd* pParent = NULL);   // standard constructor
		CControllableDialog(UINT nIDTemplate, CWnd* pParent = NULL);   // standard constructor

		CControllableDialog *pResponseDlg;
		virtual void DoAction(CString sType, CString sCommand);
		void InitResponseDialog(CControllableDialog *pDlg);
		void ShrinkDialog(CStatic * m_Mark);

		//	CMainFrame *pFrame;
		BOOL bAddEquipPPlan;
		BOOL bEditViewPPlan;
		BOOL bImplementPPlanView;
		BOOL bEquipmentControl;
		CString REPLY_STATE[100];
		CFunctionControl m_FunctionControl;	//*YL*

		CIWApp *pApp;
		CMainFrame *pFrame; 
		// Dialog Data
		//{{AFX_DATA(CControllableDialog)
		//enum { IDD = IDD_DLG_BLANK };
		// NOTE: the ClassWizard will add data members here
		//}}AFX_DATA


		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CControllableDialog)
	public:
		virtual BOOL PreTranslateMessage(MSG* pMsg);
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL


		// Implementation
	protected:
		HICON		m_hIcon;				


		// Generated message map functions
		//{{AFX_MSG(CControllableDialog)
		virtual void OnCancel();
		virtual void OnOK();
		virtual BOOL OnInitDialog();
		afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CONTROLLABLEDIALOG_H__F415D170_FF84_476F_A8CC_B836E5ACD2BF__INCLUDED_)
