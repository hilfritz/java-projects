#if !defined(AFX_MESSENGERDLG_H__0E8B11B7_266B_4601_9DC4_D0DC941C2A4D__INCLUDED_)
#define AFX_MESSENGERDLG_H__0E8B11B7_266B_4601_9DC4_D0DC941C2A4D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// MessengerDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CMessengerDlg dialog

class CMessengerDlg : public CDialog
{
// Construction
public:
	CMessengerDlg(CWnd* pParent = NULL);   // standard constructor

	void ReceiveMessage(CString sourceIw, CString msg);

// Dialog Data
	//{{AFX_DATA(CMessengerDlg)
	enum { IDD = IDD_DLG_MESSENGER };
	CButton	m_switchRecipientChk;
	CEdit	m_sendMsgEdit;
	CEdit	m_messagesEdit;
	CListBox	m_recipientList;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CMessengerDlg)
	public:
	virtual BOOL PreTranslateMessage(MSG* pMsg);
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual void PostNcDestroy();
	//}}AFX_VIRTUAL

// Implementation
protected:
	void AppendMessage(CStringArray& iwList, CString msg, bool sendReceiveFlag, bool successFlag = false);
	void ReloadRecipentList();
	void GetSelectedIWs(CStringArray& iwList);
	void GetAllIWs(CStringArray& iwList);

	CWnd* m_parent;

	// Generated message map functions
	//{{AFX_MSG(CMessengerDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSendBtn();
	afx_msg void OnSendAllBtn();
	afx_msg void OnCloseBtn();
	afx_msg void OnTimer(UINT nIDEvent);
	afx_msg HBRUSH OnCtlColor(CDC* pDC, CWnd* pWnd, UINT nCtlColor);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_MESSENGERDLG_H__0E8B11B7_266B_4601_9DC4_D0DC941C2A4D__INCLUDED_)
