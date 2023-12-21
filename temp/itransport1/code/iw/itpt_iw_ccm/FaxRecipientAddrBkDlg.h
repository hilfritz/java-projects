/******************************************************************************************/
/* 							FaxRecipientAddrBkDlg.h										  */
/*----------------------------------------------------------------------------------------*/ 
/*					This class is to implement IW Fax address book						  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 11/08/2003														  */
/* Last modified	: 11/08/2003														  */
/******************************************************************************************/

#if !defined(AFX_FAXRECIPIENTADDRBKDLG_H__411AC36A_2D15_488C_ACE8_8AC251E9A69C__INCLUDED_)
#define AFX_FAXRECIPIENTADDRBKDLG_H__411AC36A_2D15_488C_ACE8_8AC251E9A69C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// FaxRecipientAddrBkDlg.h : header file
//
#include "ReportCtrl.h"
#include "FaxContactDlg.h"
#include "FaxRecipient.h"
#include "FaxGroupContactDlg.h"

/////////////////////////////////////////////////////////////////////////////
// CFaxRecipientAddrBkDlg dialog

class CFaxRecipientAddrBkDlg : public CControllableDialog
{
// Construction
public:
//	CFaxRecipientAddrBkDlg(RecipientVector& recipient, GroupRecipientVector& grouprecipient, CWnd* pParent = NULL);   // standard constructor
	CFaxRecipientAddrBkDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CFaxRecipientAddrBkDlg)
	enum { IDD = IDD_DLG_FAXRECIPIENT_ADDRBK };
	CReportCtrl	m_RecipientList;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFaxRecipientAddrBkDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CFaxRecipientAddrBkDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnDblClkFaxRecipientList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnFaxRecipientEditButton();
	afx_msg void OnFaxRecipientNewButton();
	afx_msg void OnFaxRecipientNewContact();
	afx_msg void OnFaxRecipientNewGroup();
	afx_msg void OnFaxRecipientViewButton();
	afx_msg void OnFaxViewRecipientByContact();
	afx_msg void OnFaxViewRecipientByGroup();
	afx_msg void OnFaxRecipientRemoveButton();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	void UpdateAddrBk();
	void InitrecipientList();
	void InitrecipientGroupList();
	BOOL SetContactInfo();
	BOOL UpdateContact(BOOL New=TRUE);
	BOOL SetGroupContactInfo();

private:
	int							m_SelectedContact;
	BOOL						m_GroupFlag;
	CFaxGroupContactDlg			m_FaxGroupContact;
	CFaxContactDlg				m_FaxContact;
	RecipientVector*			m_Recipients;
	GroupRecipientVector*		m_GroupRecipients;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FAXRECIPIENTADDRBKDLG_H__411AC36A_2D15_488C_ACE8_8AC251E9A69C__INCLUDED_)
