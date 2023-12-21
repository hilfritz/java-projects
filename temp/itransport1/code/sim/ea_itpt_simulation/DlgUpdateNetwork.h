#if !defined(AFX_DLGUPDATENETWORK_H__0D37089E_AAD9_43FC_B7E8_67CF019A1806__INCLUDED_)
#define AFX_DLGUPDATENETWORK_H__0D37089E_AAD9_43FC_B7E8_67CF019A1806__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgUpdateNetwork.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgUpdateNetwork dialog

class CDlgUpdateNetwork : public CDialog
{
// Construction
public:
	CDlgUpdateNetwork(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgUpdateNetwork)
	enum { IDD = IDD_UPDATENETWORK };
	CString	m_ListZoneAtt;
	CString	m_CPID;
	CString	m_NewNetworkName;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgUpdateNetwork)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgUpdateNetwork)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	afx_msg void OnNewnetworkFileBrowser();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGUPDATENETWORK_H__0D37089E_AAD9_43FC_B7E8_67CF019A1806__INCLUDED_)
