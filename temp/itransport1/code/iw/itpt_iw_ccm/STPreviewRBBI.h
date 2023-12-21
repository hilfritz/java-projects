#if !defined(AFX_STPREVIEWRBBI_H__B63B4ED7_5364_4901_9545_D5AE93BF51CC__INCLUDED_)
#define AFX_STPREVIEWRBBI_H__B63B4ED7_5364_4901_9545_D5AE93BF51CC__INCLUDED_
/*--------------------WangDa created for WVT version-----------------*/
#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STPreviewRBBI.h : header file
//
#include "ReportCtrl.h"

/////////////////////////////////////////////////////////////////////////////
// CSTPreviewRBBI dialog

class CSTPreviewRBBI : public CDialog
{
// Construction
public:
	CSTPreviewRBBI(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CSTPreviewRBBI)
	enum { IDD = IDD_DLG_ST_RBBI_PREVIEW };
	CReportCtrl	m_RBBIAudioList;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTPreviewRBBI)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTPreviewRBBI)
	virtual BOOL OnInitDialog();
	afx_msg void OnPlay();

	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STPREVIEWRBBI_H__B63B4ED7_5364_4901_9545_D5AE93BF51CC__INCLUDED_)
