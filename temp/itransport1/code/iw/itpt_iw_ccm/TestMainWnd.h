#if !defined(AFX_TESTMAINWND_H__017DBEA2_D450_4B49_9885_D054137A21AB__INCLUDED_)
#define AFX_TESTMAINWND_H__017DBEA2_D450_4B49_9885_D054137A21AB__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TestMainWnd.h : header file
//
#include "GlobeVar.h"

/////////////////////////////////////////////////////////////////////////////
// CTestMainWnd window

class CElsArterialBaseDlg;
class CTestMainWnd : public CFrameWnd
{
// Construction
public:
	CTestMainWnd();

// Attributes
public:
	CElsArterialBaseDlg* m_elsArtDlg; 
	CGlobeVar m_Globe;

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTestMainWnd)
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CTestMainWnd();

	// Generated message map functions
protected:
	//{{AFX_MSG(CTestMainWnd)
		// NOTE - the ClassWizard will add and remove member functions here.
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TESTMAINWND_H__017DBEA2_D450_4B49_9885_D054137A21AB__INCLUDED_)
