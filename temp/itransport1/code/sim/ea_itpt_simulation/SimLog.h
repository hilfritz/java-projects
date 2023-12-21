#if !defined(AFX_SIMLOG_H__69AD9632_478D_4ED8_89CA_DA9AC9A9A733__INCLUDED_)
#define AFX_SIMLOG_H__69AD9632_478D_4ED8_89CA_DA9AC9A9A733__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SimLog.h : header file
//
#define WM_DISPLAY_CONTENT   WM_USER+101
/////////////////////////////////////////////////////////////////////////////
// CSimLog dialog

/**
 * <p>Title: CLogger/p>
 * <p>Description: Dialog for displaying logged messages</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Yongwei		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSimLog : public CDialog
{
// Construction
public:
	void DisplayContent(CString str);
	CSimLog(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CSimLog)
	enum { IDD = IDD_LOG };
	CEdit	m_EditLog;
	CString	m_TextArea;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSimLog)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	BOOL m_bInit;
	// Generated message map functions
	//{{AFX_MSG(CSimLog)
	afx_msg void OnSize(UINT nType, int cx, int cy);
	virtual BOOL OnInitDialog();
	//}}AFX_MSG

	LRESULT DisplayContents(WPARAM, LPARAM);
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SIMLOG_H__69AD9632_478D_4ED8_89CA_DA9AC9A9A733__INCLUDED_)
