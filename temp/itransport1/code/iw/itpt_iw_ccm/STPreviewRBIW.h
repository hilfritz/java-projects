#if !defined(AFX_STPREVIEWRBIW_H__D44CDC3F_3331_460C_BB06_FE30D14B0DCF__INCLUDED_)
#define AFX_STPREVIEWRBIW_H__D44CDC3F_3331_460C_BB06_FE30D14B0DCF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STPreviewRBIW.h : header file
//
#include "ReportCtrl.h"
/////////////////////////////////////////////////////////////////////////////
// CSTPreviewRBIW dialog

class CSTPreviewRBIW : public CDialog
{
// Construction
public:
	CSTPreviewRBIW(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType);

	bool bFCT;
	bool bWVT;
	bool bSGT;
// Dialog Data
	//{{AFX_DATA(CSTPreviewRBIW)
	enum { IDD = IDD_DLG_ST_RBIW_PREVIEW };
	CReportCtrl	m_RBBIAudioList;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTPreviewRBIW)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTPreviewRBIW)
	virtual BOOL OnInitDialog();
	afx_msg void OnPlay();// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STPREVIEWRBIW_H__D44CDC3F_3331_460C_BB06_FE30D14B0DCF__INCLUDED_)
