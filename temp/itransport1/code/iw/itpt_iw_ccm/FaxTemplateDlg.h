/******************************************************************************************/
/* 								FaxTemplateDlg.h										  */
/*----------------------------------------------------------------------------------------*/ 
/* This class is to implement IW Fax template 											  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors : KokWee																		  */
/* Created :																			  */
/******************************************************************************************/

#if !defined(AFX_FAXTEMPLATEDLG_H__EF40E77F_3905_4818_9A14_C845A6F821CF__INCLUDED_)
#define AFX_FAXTEMPLATEDLG_H__EF40E77F_3905_4818_9A14_C845A6F821CF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// FaxTemplateDlg.h : header file
//
#include "ReportCtrl.h"


/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateDlg dialog

class CFaxTemplateDlg : public CDialog
{
// Construction
public:
	CFaxTemplateDlg(CWnd* pParent = NULL);   // standard constructor


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFaxTemplateDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CFaxTemplateDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnFaxSendButton();
	afx_msg void OnFaxPreviewButton();
	afx_msg void OnFaxAddRecipientButton();
	afx_msg void OnFaxRemoveRecipientButton();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
// Dialog Data
	//{{AFX_DATA(CFaxTemplateDlg)
	enum { IDD = IDD_DLG_FAXTEMPLATE };
	CReportCtrl	m_FaxRecipientList;
	CReportCtrl	m_RecipientList;
	CReportCtrl	m_EventList;
	CString	m_Remark;
	CString	m_SenderNo;
	CString	m_EventStatus;
	CString	m_ReferenceNo;
	CString	m_Sender;
	//}}AFX_DATA
	void GetSenderInfo();
	void InitrecipientList();

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FAXTEMPLATEDLG_H__EF40E77F_3905_4818_9A14_C845A6F821CF__INCLUDED_)
