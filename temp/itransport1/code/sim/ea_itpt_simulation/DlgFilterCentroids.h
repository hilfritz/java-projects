#if !defined(AFX_DLGFILTERCENTROIDS_H__AF76418F_310E_4F76_8257_807361EE162D__INCLUDED_)
#define AFX_DLGFILTERCENTROIDS_H__AF76418F_310E_4F76_8257_807361EE162D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgFilterCentroids.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgFilterCentroids dialog

class CDlgFilterCentroids : public CDialog
{
// Construction
public:
	CDlgFilterCentroids(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgFilterCentroids)
	enum { IDD = IDD_FILTERCENTROIDS };
	CString	m_DetPeriod;
	CString	m_FilePlanningCentroids;
	CString	m_FileUraMapLta;
	CString	m_OutputFolder;
	CString	m_PlanningMatrixFolder;
	float	m_MinPcuAgg;
	float	m_MinPcuDelete;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgFilterCentroids)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgFilterCentroids)
	virtual BOOL OnInitDialog();
	afx_msg void OnClose();
	virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnBrowserOutput();
	afx_msg void OnBrowserPlancentroid();
	afx_msg void OnBrowserPlanmatrix();
	afx_msg void OnBrowserUrazone();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGFILTERCENTROIDS_H__AF76418F_310E_4F76_8257_807361EE162D__INCLUDED_)
