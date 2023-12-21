#if !defined(AFX_GISWAITINGPAGE_H__2822764B_4CB0_4313_8703_F8AE509C0521__INCLUDED_)
#define AFX_GISWAITINGPAGE_H__2822764B_4CB0_4313_8703_F8AE509C0521__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GISWaitingPage.h : header file
//
#include "ImageArea.h"
#include "IWErrorLog.h"	
/////////////////////////////////////////////////////////////////////////////
// CGISWaitingPage dialog


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

const int CHK_GIS= 201;

class CGISWaitingPage : public CDialog
{
// Construction
public:
	virtual void PostNcDestroy();
	CGISWaitingPage(CWnd* pParent = NULL);   // standard constructor
	//CGISWaitingPage(CFormView* pParentView = NULL);   // constructor
	CIWErrorLog log;
// Dialog Data
	//{{AFX_DATA(CGISWaitingPage)
	enum { IDD = IDD_DLG_GISWAITING_PAGE };
	CImageArea	m_BackGround1;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGISWaitingPage)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	// Generated message map functions
	//{{AFX_MSG(CGISWaitingPage)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	afx_msg void OnTimer(UINT nIDEvent);
	afx_msg void OnPaint();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	//CFormView* m_pParentView;
	CWnd* m_pParentView;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GISWAITINGPAGE_H__2822764B_4CB0_4313_8703_F8AE509C0521__INCLUDED_)
