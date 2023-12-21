#if !defined(AFX_STPREVIEWRBIS_H__C85DAD07_77AF_4CA3_BA7C_C61EE89EACFB__INCLUDED_)
#define AFX_STPREVIEWRBIS_H__C85DAD07_77AF_4CA3_BA7C_C61EE89EACFB__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STPreviewRBIS.h : header file
//
#include "ReportCtrl.h"
/////////////////////////////////////////////////////////////////////////////
// CSTPreviewRBIS dialog

class CSTPreviewRBIS : public CDialog
{
// Construction
public:
	CSTPreviewRBIS(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CSTPreviewRBIS)
	enum { IDD = IDD_DLG_ST_RBIS_PREVIEW };
	CReportCtrl	m_RBISAudioList;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTPreviewRBIS)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTPreviewRBIS)
	virtual BOOL OnInitDialog();
	afx_msg void OnPlay();// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STPREVIEWRBIS_H__C85DAD07_77AF_4CA3_BA7C_C61EE89EACFB__INCLUDED_)
