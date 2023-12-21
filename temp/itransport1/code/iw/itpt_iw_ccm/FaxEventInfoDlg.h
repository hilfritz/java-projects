/******************************************************************************************/
/* 								FaxEventInfoDlg.h										  */
/*----------------------------------------------------------------------------------------*/ 
/*	This class is to implement IW Fax Event configuration dialog					      */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 11/08/2003														  */
/* Last modified	: 11/08/2003														  */
/******************************************************************************************/

#if !defined(AFX_FAXEVENTINFODLG_H__D70B3B9D_4E3D_43DF_A104_D1A9363BA4DC__INCLUDED_)
#define AFX_FAXEVENTINFODLG_H__D70B3B9D_4E3D_43DF_A104_D1A9363BA4DC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// FaxEventInfoDlg.h : header file
//
#include "ReportCtrl.h"

/////////////////////////////////////////////////////////////////////////////
// CFaxEventInfoDlg dialog

class CFaxEventInfoDlg : public CControllableDialog
{
// Construction
public:
	CFaxEventInfoDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CFaxEventInfoDlg)
	enum { IDD = IDD_DLG_FAXEVENTINFO };
	CReportCtrl	m_DBEventList;
	CReportCtrl	m_FaxEventList;
	CString	m_Label;
	int		m_SelectedType;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFaxEventInfoDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CFaxEventInfoDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnFaxAddEventButton();
	afx_msg void OnEventLabelApplyButton();
	afx_msg void OnClickFaxEventLabelList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnFaxEventLabelMoveUpButton();
	afx_msg void OnFaxEventLabelMoveDownButton();
	virtual void OnOK();
	afx_msg void OnFaxRemoveEventButton();
	virtual void OnCancel();
	afx_msg void OnFaxIRTypeRadio();
	afx_msg void OnFaxTATypeRadio();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	void InitialEventList();

private:
	EventLabelVector*	m_IRLabels;
	EventLabelVector*	m_TALabels;
	EventLabelVector*	m_EventLabels;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FAXEVENTINFODLG_H__D70B3B9D_4E3D_43DF_A104_D1A9363BA4DC__INCLUDED_)
