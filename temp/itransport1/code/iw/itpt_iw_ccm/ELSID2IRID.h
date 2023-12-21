#if !defined(AFX_ELSID2IRID_H__B9694D46_05CD_4533_80C8_43E680C31171__INCLUDED_)
#define AFX_ELSID2IRID_H__B9694D46_05CD_4533_80C8_43E680C31171__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ELSID2IRID.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CELSID2IRID dialog
static enum { ELS, KPE, EA };

class CELSID2IRID : public CControllableDialog
{
// Construction
public:
	CELSID2IRID(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CELSID2IRID)
	enum { IDD = IDD_DLG_ELSID2IRID };
	long	m_lELSID;
	long	m_lIRID;
	int		m_SearchbyELSID;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CELSID2IRID)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
    bool   m_bSearchbyELSID;
	int m_ITS;

	// Generated message map functions
	//{{AFX_MSG(CELSID2IRID)
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg void OnRadioEls();
	afx_msg void OnRadioKpe();
	afx_msg void OnRadioEA();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELSID2IRID_H__B9694D46_05CD_4533_80C8_43E680C31171__INCLUDED_)
