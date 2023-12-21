#if !defined(AFX_ELS1REVERSEFLOW_H__A9D55BE9_AFD8_4AB3_B2BF_A955E2F1C2BE__INCLUDED_)
#define AFX_ELS1REVERSEFLOW_H__A9D55BE9_AFD8_4AB3_B2BF_A955E2F1C2BE__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1ReverseFlowDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CEls1ReverseFlowDlg dialog
#define XSTART		150
#define XEVENT1COL	XSTART + 600
#define NEXTLINE	45

class CEls1ReverseFlowDlg : public CDialog
{
// Construction
public:
	CEls1ReverseFlowDlg(CWnd* pParent = NULL);   // standard constructor
    
	void SetTextField(CIRDataReverseFlow *pIr);
	void RetrieveDlgData(CIRDataReverseFlow *pIr);
    int CreateContent(CDC *pDC, int YCoor);
    void DisableComments(BOOL flag);
// Dialog Data
	//{{AFX_DATA(CEls1ReverseFlowDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_REVERSEFLOW };
	CEdit	m_Comments;
	CString	m_strComments;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1ReverseFlowDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL

// Implementation
protected:
     CString GetComments();
	// Generated message map functions
	//{{AFX_MSG(CEls1ReverseFlowDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1REVERSEFLOW_H__A9D55BE9_AFD8_4AB3_B2BF_A955E2F1C2BE__INCLUDED_)
