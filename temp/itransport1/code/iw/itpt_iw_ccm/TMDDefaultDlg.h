#if !defined(AFX_TMDDEFAULTDLG_H__CB29F2F6_CBED_4990_B9E7_F183C4C283C5__INCLUDED_)
#define AFX_TMDDEFAULTDLG_H__CB29F2F6_CBED_4990_B9E7_F183C4C283C5__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TMDDefaultDlg.h : header file
//


#include "ControllableDialog.h"
#include "ImageArea.h"
#include "ReportCtrl.h"


/////////////////////////////////////////////////////////////////////////////
// CTMDDefaultDlg dialog

class CTMDDefaultDlg : public CControllableDialog
{
// Construction
public:
	CTMDDefaultDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CTMDDefaultDlg)
	enum { IDD = IDD_DLG_TMD_DEFAULT };
	CStatic	m_FlashingLabel;
	CStatic	m_StaticLine1;
	CStatic	m_StaticLine1a;
	CStatic	m_StaticLine2;
	CStatic	m_StaticLine2a;
	CButton	m_StaticProposedFrm;
	CStatic	m_StaticIcon;
	CButton	m_TmdConfirm;
	CButton	m_TmdClear;
	CButton	m_TmdCancel;
	CReportCtrl	m_ListPiclibTmd;
	CStatic	m_cur_tmd_flashing;
	CStatic	m_CurAltLine2;
	CStatic	m_CurAltLine1;
	CButton	m_TmdModify;
	CStatic	m_CurLine2;
	CStatic	m_CurLine1;
	CImageArea	m_CurIcon;
	CEdit	m_Edit4;
	CEdit	m_Edit3;
	CEdit	m_Edit2;
	CEdit	m_Edit1;
	CButton	m_chk_tmd_flashing;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTMDDefaultDlg)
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
	//{{AFX_MSG(CTMDDefaultDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnTmdClear();
	afx_msg void OnTmdModify();
	afx_msg void OnTmdConfirm();
	afx_msg void OnTmdCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CString sFlashingDesc[4];
		
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TMDDEFAULTDLG_H__CB29F2F6_CBED_4990_B9E7_F183C4C283C5__INCLUDED_)
