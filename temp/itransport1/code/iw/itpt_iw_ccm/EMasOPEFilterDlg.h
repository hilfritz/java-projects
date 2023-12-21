#if !defined(AFX_EMASOPEFILTERDLG_H__3A2A572C_A020_40AB_8842_FB8A1FFD3083__INCLUDED_)
#define AFX_EMASOPEFILTERDLG_H__3A2A572C_A020_40AB_8842_FB8A1FFD3083__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EMasOPEFilterDlg.h : header file
//
#include "EMASOPEStatuView.h"
/////////////////////////////////////////////////////////////////////////////
// CEMasOPEFilterDlg dialog

class CEMasOPEFilterDlg : public CDialog
{
// Construction
public:
	OPE_STATUS_Filter_struct m_Filter;
	void SetFilter(OPE_STATUS_Filter_struct m_filter);
	CEMasOPEFilterDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CEMasOPEFilterDlg)
	enum { IDD = IDD_EMASOPEFILTERGUI_DIALOG };
	BOOL	m_bAll;
	BOOL	m_bFire;
	BOOL	m_bLUS;
 	BOOL	m_bPMCS;
// 	BOOL	m_bTED;
// 	BOOL	m_bTID;
// 	BOOL	m_bTMD;
	BOOL	m_bTRAFFIC;
// 	BOOL	m_bTSD;
// 	BOOL	m_bTTD;
	BOOL	m_bVIDEO;
	BOOL	m_bWEB;
	BOOL	m_bEMAS_UPS;
	BOOL	m_bNMS;
	BOOL	m_bTIP;
	BOOL	m_bTEP;
	BOOL	m_bTTP;
	BOOL	m_bTSP;
	BOOL	m_bTIC;
	BOOL	m_bFE;
	BOOL	m_bSCSSWCSS;
	BOOL	m_bCTETunnelsFO;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEMasOPEFilterDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEMasOPEFilterDlg)
	afx_msg void OnButtonEmasopeFilter();
	afx_msg void OnCheckEmasopeAll();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void SaveFilterSetting();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EMASOPEFILTERDLG_H__3A2A572C_A020_40AB_8842_FB8A1FFD3083__INCLUDED_)
