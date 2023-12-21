#if !defined(AFX_TSDLIBDLG_H__D70F8D9B_663F_11D7_8D33_00B0D0A11347__INCLUDED_)
#define AFX_TSDLIBDLG_H__D70F8D9B_663F_11D7_8D33_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TSDLibDlg.h : header file
//
#include "VMSLibControlDialog.h"
#include "ImageArea.h"

/////////////////////////////////////////////////////////////////////////////
// CTSDLibDlg dialog

class CTSDLibDlg : public CVMSLibControlDialog
{
// Construction
public: 
	CTSDLibDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	void ShowCurrentStatus(CGlobeVar::ST_TSD stTid);
	void HideCurrentStatus(BOOL bHide); 
	CGlobeVar::ST_TSD GetCurrentStatus();

	CGlobeVar::ST_TSD stCurLibStatus;
// Dialog Data
	//{{AFX_DATA(CTSDLibDlg)
	enum { IDD = IDD_DLG_TSD_LIB };
	CStatic	m_CurFlash;
	CStatic	m_CurBright;
	CStatic	m_Mark;
	CImageArea	m_CurIcon;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTSDLibDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTSDLibDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TSDLIBDLG_H__D70F8D9B_663F_11D7_8D33_00B0D0A11347__INCLUDED_)
