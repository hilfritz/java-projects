#if !defined(AFX_TTDLIBDLG_H__D70F8D9C_663F_11D7_8D33_00B0D0A11347__INCLUDED_)
#define AFX_TTDLIBDLG_H__D70F8D9C_663F_11D7_8D33_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TTDLibDlg.h : header file
//
#include "VMSLibControlDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CTTDLibDlg dialog

class CTTDLibDlg : public CVMSLibControlDialog
{
// Construction
public:
	CTTDLibDlg(CWnd* pParent = NULL);   // standard constructor
	void HideCurrentStatus(BOOL bHide); 
	void DoAction(CString sType, CString sCommand);
	BOOL ShrinkDialog();
	//CGlobeVar::ST_TTD stCurLibStatus;					//*YL*
	//CGlobeVar::ST_TTD GetCurrentStatus();				//*YL*
	CGlobeVar::ST_T_TTD stCurLibStatus;					//*YL*
	CGlobeVar::ST_T_TTD GetCurrentStatus(long idx);		//*YL*

	//void ShowCurrentStatus(CGlobeVar::ST_TTD stTtd);	//*YL*
	void ShowCurrentStatus(CGlobeVar::ST_T_TTD stTTtd);	//*YL*

	long lListSelID;									//*YL*
	CString sListSelID;									//*YL*
	BOOL CollectNewInput();								//*YL* 
	void AddModHandler(CString sCmd);					//*YL*
	void EnableInputArea(BOOL bStatus);					//*YL*
	void CopyDataToInputArea();							//*YL*
	CString sMode;										//*YL*
	void MsgTooLong();									//*YL*


// Dialog Data
	//{{AFX_DATA(CTTDLibDlg)
	enum { IDD = IDD_DLG_TTD_LIB };
	CButton	m_StaticProposed;
	CStatic	m_StaticLine1b;
	CStatic	m_StaticLine1a;
	CStatic	m_StaticLine1;
	CButton	m_TtdModify;
	CButton	m_TtdDelete;
	CButton	m_Ttd_Confirm;
	CButton	m_TtdClear;
	CButton	m_TtdCancel;
	CButton	m_TtdAdd;
	CButton	m_chk_ttd_inhibition;
	CStatic	m_StaticInhibition;
	CEdit	m_Edit3;
	CEdit	m_Edit2;
	CEdit	m_Edit1;
	CStatic	m_cur_ttd_inhibition;
	CStatic	m_Mark;
	CStatic	m_CurLine1;
	CStatic	m_CurFlash;
	CStatic	m_CurAlt2;
	CStatic	m_CurAlt1;
	CString	m_sEdit1;
	CString	m_sEdit2;
	CString	m_sEdit3;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTTDLibDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
    
	

	// Generated message map functions
	//{{AFX_MSG(CTTDLibDlg)
	afx_msg void OnTtdClear();
	afx_msg void OnTtdDelete();
	afx_msg void OnTtdModify();
	afx_msg void OnTtdAdd();
	virtual BOOL OnInitDialog();
	afx_msg void OnTtdConfirm();
	afx_msg void OnTtdCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TTDLIBDLG_H__D70F8D9C_663F_11D7_8D33_00B0D0A11347__INCLUDED_)
