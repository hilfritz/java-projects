#if !defined(AFX_TESTWND_H__57CA9E08_3069_4EC5_9721_E189CDDC5177__INCLUDED_)
#define AFX_TESTWND_H__57CA9E08_3069_4EC5_9721_E189CDDC5177__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TestWnd.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CTestWnd window

class CTestWnd : public CWnd
{
// Construction
public:
	CTestWnd();

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTestWnd)
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CTestWnd();

	// Generated message map functions
protected:
	//{{AFX_MSG(CTestWnd)
	afx_msg void OnPaint();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TESTWND_H__57CA9E08_3069_4EC5_9721_E189CDDC5177__INCLUDED_)
