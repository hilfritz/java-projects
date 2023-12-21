/******************************************************************************************/
/* 							  FaxGroupContactDlg.cpp									  */
/*----------------------------------------------------------------------------------------*/ 
/*	This class is to implement IW Fax address book contact group properties	dialog		  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 11/08/2003														  */
/* Last modified	: 11/08/2003														  */
/******************************************************************************************/

#if !defined(AFX_FAXGROUPCONTACTDLG_H__14E6E636_877F_4B42_9995_6E9399DE84AB__INCLUDED_)
#define AFX_FAXGROUPCONTACTDLG_H__14E6E636_877F_4B42_9995_6E9399DE84AB__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// FaxGroupContactDlg.h : header file
//
#include "ReportCtrl.h"
#include "FaxRecipient.h"

/////////////////////////////////////////////////////////////////////////////
// CFaxGroupContactDlg dialog

class CFaxGroupContactDlg : public CControllableDialog
{
// Construction
public:
	CFaxGroupContactDlg(CWnd* pParent = NULL);   // standard constructor

	void InsertData(RecipientVector recipients, GroupRecipientVector &group, CFaxGroupRecipient& members);
	void InsertData(RecipientVector recipients, GroupRecipientVector &group);
	void ResetData();
	void SetNewGroupContact(BOOL flag);

// Dialog Data
	//{{AFX_DATA(CFaxGroupContactDlg)
	enum { IDD = IDD_DLG_FAXCONTACTGROUP };
	CReportCtrl	m_RecipientList;
	CReportCtrl	m_MemberList;
	CString	m_GroupName;
	CString	m_GroupDesc;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFaxGroupContactDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CFaxGroupContactDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnFaxAddGroupRecipientButton();
	afx_msg void OnFaxRemoveGroupRecipientButton();
	virtual void OnOK();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	void InitRecipient();


private:
	RecipientVector			m_Recipients;
	GroupRecipientVector*	m_GroupRecipients;
	MemberVector* m_Members;
	BOOL m_NewGroupContactF;

	void MsgTooLong(CString sField, int iLen);	//*YL*
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FAXGROUPCONTACTDLG_H__14E6E636_877F_4B42_9995_6E9399DE84AB__INCLUDED_)
