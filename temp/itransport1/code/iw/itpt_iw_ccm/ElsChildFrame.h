#if !defined(AFX_ELSCHILDFRAME_H__6A515A15_E1FE_41E4_B36E_F71846A99454__INCLUDED_)
#define AFX_ELSCHILDFRAME_H__6A515A15_E1FE_41E4_B36E_F71846A99454__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ElsChildFrame.h : header file
//
#include "ChildFrm.h"
#include "IWErrorLog.h"
/////////////////////////////////////////////////////////////////////////////
// CElsChildFrame frame

class CElsChildFrame : public CChildFrame
{
	DECLARE_DYNCREATE(CElsChildFrame)
protected:
	CElsChildFrame();           // protected constructor used by dynamic creation

// Attributes
public:
	CIWErrorLog log;
// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CElsChildFrame)
	protected:
	virtual BOOL PreCreateWindow(CREATESTRUCT& cs);
	//}}AFX_VIRTUAL

// Implementation
protected:
	virtual ~CElsChildFrame();

	// Generated message map functions
	//{{AFX_MSG(CElsChildFrame)
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg void OnClose();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELSCHILDFRAME_H__6A515A15_E1FE_41E4_B36E_F71846A99454__INCLUDED_)
