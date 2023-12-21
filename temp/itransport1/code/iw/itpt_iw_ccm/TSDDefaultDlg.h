#if !defined(AFX_TSDDEFAULTDLG_H__7DCBBA82_D5D3_4C4C_B9DD_7CC2B8493479__INCLUDED_)
#define AFX_TSDDEFAULTDLG_H__7DCBBA82_D5D3_4C4C_B9DD_7CC2B8493479__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TSDDefaultDlg.h : header file
//


#include "ControllableDialog.h"
#include "ImageArea.h"
#include "ReportCtrl.h"


/////////////////////////////////////////////////////////////////////////////
// CTSDDefaultDlg dialog

class CTSDDefaultDlg : public CControllableDialog
{
// Construction
public:
	CTSDDefaultDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CTSDDefaultDlg)
	enum { IDD = IDD_DLG_TSD_DEFAULT };
	CButton	m_chk_tsd_flashing;
	CStatic	m_cur_tsd_flashing;
	CImageArea	m_CurIcon;
	CStatic	m_StaticIcon;
	CButton	m_StaticProposedFrm;
	CButton	m_TsdClear;
	CButton	m_TsdCancel;
	CButton	m_TsdConfirm;
	CReportCtrl	m_ListPiclibTsd;
	CButton	m_TsdModify;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTSDDefaultDlg)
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

	unsigned short rCurGraphicCode;	

	
// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTSDDefaultDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnTsdClear();
	afx_msg void OnTsdModify();
	afx_msg void OnTsdConfirm();
	afx_msg void OnTsdCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TSDDEFAULTDLG_H__7DCBBA82_D5D3_4C4C_B9DD_7CC2B8493479__INCLUDED_)
