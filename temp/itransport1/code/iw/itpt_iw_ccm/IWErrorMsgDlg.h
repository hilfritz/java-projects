#if !defined(AFX_IWERRORMSGDLG_H__C3E4CADF_CCAE_4308_87F0_9505133EBA05__INCLUDED_)
#define AFX_IWERRORMSGDLG_H__C3E4CADF_CCAE_4308_87F0_9505133EBA05__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// IWErrorMsgDlg.h : header file
//

#include "resource.h"
#include "ControllableDialog.h"		//*YL*


/////////////////////////////////////////////////////////////////////////////
// IWErrorMsgDlg dialog

enum DIALOG_TYPE             
{
	ERROR_DIALOG = 1,
	QUESTION_DIALOG,
	SUCCESS_DIALOG,
	PROMPT_YESNO_DIALOG,
	PROMPT_OK_DIALOG
};   


class IWErrorMsgDlg : public CControllableDialog
{
// Construction
public:
	unsigned int nType;
	IWErrorMsgDlg(CWnd* pParent = NULL);   // standard constructor
	IWErrorMsgDlg(CString title, CString message, int type);

// Attributes
public:
	int		m_iReturn;
	
//	CString sMsg;
// Dialog Data
	//{{AFX_DATA(IWErrorMsgDlg)
	enum { IDD = IDD_IW_ERROR_DLG };
	CStatic	m_ExclaimIcon;
	CStatic	m_IWSuccess;
	CStatic	m_QuestionIcon;
	CButton	m_CtrlOK;
	CButton	m_CtrlYes;
	CButton	m_CtrlNo;
	CStatic	m_IWIcon;
	CString	m_sMsg;
	CString m_sTitle;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(IWErrorMsgDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(IWErrorMsgDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnYes();
	afx_msg void OnNo();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IWERRORMSGDLG_H__C3E4CADF_CCAE_4308_87F0_9505133EBA05__INCLUDED_)
