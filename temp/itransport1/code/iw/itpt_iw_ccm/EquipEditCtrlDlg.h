#if !defined(AFX_EQUIPEDITCTRLDLG_H__0817CE73_0067_48F2_860C_C6A3E4C8F97A__INCLUDED_)
#define AFX_EQUIPEDITCTRLDLG_H__0817CE73_0067_48F2_860C_C6A3E4C8F97A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EquipEditCtrlDlg.h : header file
//
#include "XTabCtrl.h"
#include "EquipCtrlSubDlg.h"

/////////////////////////////////////////////////////////////////////////////
// CEquipEditCtrlDlg dialog

class CEquipEditCtrlDlg : public CControllableDialog
{
// Construction
public:
	void EMAS_Reply_Command(const char *CmdID, long ReplyCode);
	static int nDlgType;
	CString sEqtType;
	CString sEqtID;
	void InitTab();
	void DoAction(CString sType, CString sCommand);
	CEquipEditCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	CEquipCtrlSubDlg m_EquipCtrlSubDlg;

	LRESULT CloseEqtWindow(WPARAM wParam, LPARAM lParam);
// Dialog Data
	//{{AFX_DATA(CEquipEditCtrlDlg)
	enum { IDD = IDD_DLG_EQUIP_EDIT_CTL_ALL };
	CXTabCtrl	m_TabCtl;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEquipEditCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEquipEditCtrlDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnCancel();
	virtual void OnOK();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EQUIPEDITCTRLDLG_H__0817CE73_0067_48F2_860C_C6A3E4C8F97A__INCLUDED_)
