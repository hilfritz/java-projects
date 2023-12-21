#if !defined(AFX_STROBELIGHTSDLG_H__7894AFBE_43A0_409F_89BA_BA2AFFC6991E__INCLUDED_)
#define AFX_STROBELIGHTSDLG_H__7894AFBE_43A0_409F_89BA_BA2AFFC6991E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// StrobeLightsDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CStrobeLightsDlg dialog

class CStrobeLightsDlg : public CPMCSDialog
{
// Construction
public:
	CStrobeLightsDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_SLS stCurStatus;
	CGlobeVar::ST_SLS stNewStatus;
	
	CGlobeVar::ST_SLS GetCurrentStatus();
	void ShowCurrentStatus(CGlobeVar::ST_SLS stSls);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);
	

// Dialog Data
	//{{AFX_DATA(CStrobeLightsDlg)
	enum { IDD = IDD_DLG_STROBE_LIGHTS };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA
	CStatic	m_Mark;
	CString	m_strCurStatus;
	CString	m_strCurRI;

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CStrobeLightsDlg)
	protected:
	virtual void OnOK();
	virtual void OnCancel();
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CStrobeLightsDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STROBELIGHTSDLG_H__7894AFBE_43A0_409F_89BA_BA2AFFC6991E__INCLUDED_)
