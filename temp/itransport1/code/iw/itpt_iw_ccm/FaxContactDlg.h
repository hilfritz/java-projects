/******************************************************************************************/
/* 								FaxContactDlg.h											  */
/*----------------------------------------------------------------------------------------*/ 
/*	This class is to implement IW Fax address book single contact properties dialog		  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 11/08/2003														  */
/* Last modified	: 11/08/2003														  */
/******************************************************************************************/

#if !defined(AFX_FAXCONTACTDLG_H__74FC62F6_D564_4C4B_83FA_D4471BCC19B5__INCLUDED_)
#define AFX_FAXCONTACTDLG_H__74FC62F6_D564_4C4B_83FA_D4471BCC19B5__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// FaxContactDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CFaxContactDlg dialog

class CFaxContactDlg : public CControllableDialog
{
// Construction
public:
	CFaxContactDlg(CWnd* pParent = NULL); 

	void InsertData(CString name, CString salutation, CString designation, CString organisation, CString hp, CString phone, CString pager, CString fax);
	void ResetData();

	CString GetName()			{ return m_Name; }
	CString GetOrganisation()	{ return m_Organisation; }
	CString GetSalutation()		{ return m_Salutation; }
	CString GetDesignation()	{ return m_Designation; }
	CString	GetHandphoneNo()	{ return m_HandphoneNo; }
	CString	GetPhoneNo()		{ return m_PhoneNo; }
	CString	GetPagerNo()		{ return m_PagerNo; }
	CString	GetFaxNo()			{ return m_FaxNo; }

	void	SetNewContact(BOOL flag);
// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFaxContactDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CFaxContactDlg)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	// Dialog Data
	//{{AFX_DATA(CFaxContactDlg)
	enum { IDD = IDD_DLG_FAXCONTACT };
	CString	m_Name;
	CString	m_Organisation;
	CString	m_Salutation;
	CString	m_Designation;
	CString	m_FaxNo;
	CString	m_HandphoneNo;
	CString	m_PagerNo;
	CString	m_PhoneNo;
	//}}AFX_DATA
	BOOL m_NewContactF;

	void MsgTooLong(CString sField, int iLen);	//*YL*
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FAXCONTACTDLG_H__74FC62F6_D564_4C4B_83FA_D4471BCC19B5__INCLUDED_)
