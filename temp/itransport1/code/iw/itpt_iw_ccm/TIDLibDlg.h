#if !defined(AFX_TIDLIBDLG_H__D70F8D99_663F_11D7_8D33_00B0D0A11347__INCLUDED_)
#define AFX_TIDLIBDLG_H__D70F8D99_663F_11D7_8D33_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TIDLibDlg.h : header file
//
#include "VMSLibControlDialog.h"
#include "ImageArea.h"
#include "ReportCtrl.h"	//*YL*

/////////////////////////////////////////////////////////////////////////////
// CTIDLibDlg dialog

class CTIDLibDlg : public CVMSLibControlDialog
{
// Construction
public:
	void HideCurrentStatus(BOOL bHide);
	CTIDLibDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	BOOL ShrinkDialog();
	//void ShowCurrentStatus(CGlobeVar::ST_TID stTid);	//*YL*
	void ShowCurrentStatus(CGlobeVar::ST_T_TID stTTid);	//*YL*
	//CGlobeVar::ST_TID GetCurrentStatus();				//*YL*
	//CGlobeVar::ST_TID stCurLibStatus;					//*YL*
	CGlobeVar::ST_T_TID GetCurrentStatus(long idx);		//*YL*
	CGlobeVar::ST_T_TID stCurLibStatus;					//*YL*

	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;	//*YL*	
	long lListSelID;									//*YL*
	CString sListSelID;									//*YL*
	BOOL CollectNewInput();								//*YL* 
	CString GetPctgmName(unsigned short rCode);			//*YL*
	void DrawImgList();									//*YL*
	void AddModHandler(CString sCmd);					//*YL*
	void EnableInputArea(BOOL bStatus);					//*YL*
	void CopyDataToInputArea();							//*YL*
	CString sMode;										//*YL*
	unsigned short rCurGraphicCode;						//*YL*
	void MsgTooLong();									//*YL*

private:
	CString sFlashingDesc[4];
	CString m_currentMessage;

// Dialog Data
	//{{AFX_DATA(CTIDLibDlg)
	enum { IDD = IDD_DLG_TID_LIB };
	CStatic	m_FlashingLabel;
	CStatic	m_StaticIcon;
	CButton	m_StaticProposed;
	CButton	m_TidModify;
	CButton	m_TidDelete;
	CButton	m_TidConfirm;
	CButton	m_TidClear;
	CButton	m_TidCancel;
	CButton	m_TidAdd;
	CStatic	m_StaticInhibition;
	CEdit	m_Edit4;
	CEdit	m_Edit3;
	CEdit	m_Edit2;
	CEdit	m_Edit1;
	CReportCtrl	m_ListPiclibTid;
	CButton	m_chk_tid_inhibition;
	CButton	m_chk_tid_flashing;
	CStatic	m_cur_tid_flashing;
	CStatic	m_cur_tid_inhibition;
	CImageArea	m_CurIcon;
	CStatic	m_CurLine2;
	CStatic	m_CurLine1;
	CStatic	m_CurAltLine2;
	CStatic	m_CurAltLine1;
	CStatic	m_Mark;
	CStatic	m_StaticLine2a;
	CStatic	m_StaticLine2;
	CStatic	m_StaticLine1a;
	CStatic	m_StaticLine1;
	CString	m_sEdit1;
	CString	m_sEdit2;
	CString	m_sEdit3;
	CString	m_sEdit4;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTIDLibDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTIDLibDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnTidModify();
	afx_msg void OnTidDelete();
	afx_msg void OnTidAdd();
	afx_msg void OnTidClear();
	afx_msg void OnTidConfirm();
	afx_msg void OnTidCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TIDLIBDLG_H__D70F8D99_663F_11D7_8D33_00B0D0A11347__INCLUDED_)
