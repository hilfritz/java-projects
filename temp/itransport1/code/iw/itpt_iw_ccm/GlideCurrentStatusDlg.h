#if !defined(AFX_GLIDECURRENTSTATUSDLG_H__95160427_44E1_4280_BF24_EDF431B6E92D__INCLUDED_)
#define AFX_GLIDECURRENTSTATUSDLG_H__95160427_44E1_4280_BF24_EDF431B6E92D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GlideCurrentStatusDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CGlideCurrentStatusDlg dialog

class CGlideCurrentStatusDlg : public CDialog
{
// Construction
public:
	void SetSiteID(long id);
	
	CGlideCurrentStatusDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CGlideCurrentStatusDlg)
	enum { IDD = IDD_DLG_GLIDE_CUR_STATUS };
	CString	m_sConMode;
	CString	m_sCycleLen;
	CString	m_sLinkPlan;
	CString	m_sOffsetPlan;
	CString	m_sOPLock;
	CString	m_sSPLock;
	CString	m_sSplitPlan;
	CString	m_sSSLock;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGlideCurrentStatusDlg)
	public:
	virtual BOOL DestroyWindow();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CGlideCurrentStatusDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void InitConModeMap();
	long site_id;
	void GetCurrentStatus(long site_id);
	CMap<long,long,CString,CString> ControllerModeMap;

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GLIDECURRENTSTATUSDLG_H__95160427_44E1_4280_BF24_EDF431B6E92D__INCLUDED_)
