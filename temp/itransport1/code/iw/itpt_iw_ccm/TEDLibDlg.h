#if !defined(AFX_TEDLIBDLG_H__D70F8D98_663F_11D7_8D33_00B0D0A11347__INCLUDED_)
#define AFX_TEDLIBDLG_H__D70F8D98_663F_11D7_8D33_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TEDLibDlg.h : header file
//
#include "VMSLibControlDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CTEDLibDlg dialog

class CTEDLibDlg : public CVMSLibControlDialog
{
// Construction
public:
	CTEDLibDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	BOOL ShrinkDialog();
	//CGlobeVar::ST_TED GetCurrentStatus();						//*YL*
	//CGlobeVar::ST_TED stCurLibStatus;							//*YL*
	CGlobeVar::ST_T_TED GetCurrentStatus(long idx);				//*YL*	
	CGlobeVar::ST_T_TED stCurLibStatus;							//*YL*
	void HideCurrentStatus(BOOL bHide); 
	//void ShowCurrentStatus(CGlobeVar::ST_TED stTed);			//*YL*
	void ShowCurrentStatus(CGlobeVar::ST_T_TED stTTed);			//*YL*

	long lListSelID;											//*YL*
	CString sListSelID;											//*YL*
	BOOL CollectNewInput();										//*YL* 
	void AddModHandler(CString sCmd);							//*YL*
	void EnableInputArea(BOOL bStatus);							//*YL*
	void CopyDataToInputArea();									//*YL*
	CString sMode;												//*YL*
	void MsgTooLong();											//*YL*


// Dialog Data
	//{{AFX_DATA(CTEDLibDlg)
	enum { IDD = IDD_DLG_TED_LIB };
	CButton	m_StaticFrm1;
	CButton	m_StaticFrm2;
	CStatic	m_StaticLine1;
	CStatic	m_StaticLine1a;
	CStatic	m_StaticLine2;
	CStatic	m_StaticLine2a;
	CStatic	m_StaticLine3;
	CStatic	m_StaticLine3a;
	CButton	m_StaticProposed;
	CButton	m_TedModify;
	CButton	m_TedDelete;
	CButton	m_TedConfirm;
	CButton	m_TedClear;
	CButton	m_TedCancel;
	CButton	m_TedAdd;
	CStatic	m_StaticInhibition;
	CEdit	m_Edit3a;
	CEdit	m_Edit3;
	CEdit	m_Edit2a;
	CEdit	m_Edit2;
	CEdit	m_Edit1a;
	CEdit	m_Edit1;
	CButton	m_chk_ted_inhibition;
	CStatic	m_cur_ted_inhibition;
	CStatic	m_Mark;
	CStatic	m_CurLine1;
	CStatic	m_CurLine2;
	CStatic	m_CurLine3;
	CStatic	m_CurAltLine3;
	CStatic	m_CurAltLine2;
	CStatic	m_CurAltLine1;
	CString	m_sEdit1;
	CString	m_sEdit2;
	CString	m_sEdit3;
	CString	m_sEdit1a;
	CString	m_sEdit2a;
	CString	m_sEdit3a;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTEDLibDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTEDLibDlg)
	afx_msg void OnTedClear();
	afx_msg void OnTedDelete();
	afx_msg void OnTedModify();
	afx_msg void OnTedAdd();
	virtual BOOL OnInitDialog();
	afx_msg void OnTedConfirm();
	afx_msg void OnTedCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TEDLIBDLG_H__D70F8D98_663F_11D7_8D33_00B0D0A11347__INCLUDED_)
