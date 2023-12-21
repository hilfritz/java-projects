// FixedChildFrm.h : interface of the CFixedChildFrame class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_FixedChildFrm_H__4E1196E1_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
#define AFX_FixedChildFrm_H__4E1196E1_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


class CFixedChildFrame : public CMDIChildWnd
{
	DECLARE_DYNCREATE(CFixedChildFrame)
public:
	CFixedChildFrame();

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFixedChildFrame)
	virtual BOOL PreCreateWindow(CREATESTRUCT& cs);
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CFixedChildFrame();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

// Generated message map functions
protected:
	//{{AFX_MSG(CFixedChildFrame)
	
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FixedChildFrm_H__4E1196E1_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
