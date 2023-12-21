#if !defined(AFX_TIDDEFAULTDLG_H__7047DD03_E9EC_41A2_8348_8218BCDE21E4__INCLUDED_)
#define AFX_TIDDEFAULTDLG_H__7047DD03_E9EC_41A2_8348_8218BCDE21E4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TIDDefaultDlg.h : header file
//


#include "ControllableDialog.h"
#include "ImageArea.h"
#include "ReportCtrl.h"


/////////////////////////////////////////////////////////////////////////////
// CTIDDefaultDlg dialog

class CTIDDefaultDlg : public CControllableDialog
{
// Construction
public:
	CTIDDefaultDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CTIDDefaultDlg)
	enum { IDD = IDD_DLG_TID_DEFAULT };
	CStatic	m_FlashingLabel;
	CStatic	m_StaticLine1;
	CStatic	m_StaticLine1a;
	CStatic	m_StaticLine2;
	CStatic	m_StaticLine2a;
	CButton	m_StaticProposedFrm;
	CStatic	m_StaticIcon;
	CButton	m_TidConfirm;
	CButton	m_TidClear;
	CButton	m_TidCancel;
	CButton	m_TidModify;
	CButton	m_chk_tid_flashing;
	CReportCtrl	m_ListPiclibTid;
	CEdit	m_Edit4;
	CEdit	m_Edit3;
	CEdit	m_Edit2;
	CEdit	m_Edit1;
	CStatic	m_CurLine2;
	CStatic	m_CurLine1;
	CStatic	m_CurAltLine2;
	CStatic	m_CurAltLine1;
	CImageArea	m_CurIcon;
	CStatic	m_cur_tid_flashing;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTIDDefaultDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL


public:
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;
	CString sNewMsg;

	void DoAction(CString sType, CString sCommand);
	void ShowCurrentStatus(CString sMsg); 
	void HideCurrentStatus();
	void DrawImgList();
	void SetInputAreaEnable(BOOL bKey);
	void CopyDataToInputArea();		
	BOOL CollectNewInput() ;
	CString GetPctgmName(unsigned short rCode);
	void MsgTooLong();									

	unsigned short rCurGraphicCode;						


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTIDDefaultDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnTidModify();
	afx_msg void OnTidClear();
	afx_msg void OnTidCancel();
	afx_msg void OnTidConfirm();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
		
private:
	CString sFlashingDesc[4];

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TIDDEFAULTDLG_H__7047DD03_E9EC_41A2_8348_8218BCDE21E4__INCLUDED_)
