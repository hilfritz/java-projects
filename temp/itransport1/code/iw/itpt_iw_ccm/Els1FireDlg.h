#if !defined(AFX_ELS1FIREDLG_H__FD665B99_067F_455F_AD6D_367D797B9E92__INCLUDED_)
#define AFX_ELS1FIREDLG_H__FD665B99_067F_455F_AD6D_367D797B9E92__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1FireDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CEls1FireDlg dialog

class CEls1FireDlg : public CDialog
{
// Construction
public:
	CEls1FireDlg(CWnd* pParent = NULL);   // standard constructor
    
	void SetTextField(CIRDataFire *pIr);
	void RetrieveDlgData(CIRDataFire *pIr);
    int CreateContent(CDC *pDC, int YCoor);
    void DisableComments(BOOL flag);
// Dialog Data
	//{{AFX_DATA(CEls1FireDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_FIRE };
	CEdit	m_Comments;
	CString	m_strComments;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1FireDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL

// Implementation
protected:
     CString GetComments();
	// Generated message map functions
	//{{AFX_MSG(CEls1FireDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1FIREDLG_H__FD665B99_067F_455F_AD6D_367D797B9E92__INCLUDED_)
