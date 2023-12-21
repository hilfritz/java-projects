#if !defined(AFX_WORKORDERFILTERDLG_H__F325E658_45D1_47A9_ADF1_EAB3DB5922B0__INCLUDED_)
#define AFX_WORKORDERFILTERDLG_H__F325E658_45D1_47A9_ADF1_EAB3DB5922B0__INCLUDED_

#include "EMASOPEStatuView.h"	// Added by ClassView
#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WorkOrderFilterDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CWorkOrderFilterDlg dialog
#include "WorkOrderView.h"

class CWorkOrderFilterDlg : public CDialog
{
// Construction
public:
	WORK_ORDER_Filter_struct m_Filter;
	void SetFilter(WORK_ORDER_Filter_struct m_filter);
	CWorkOrderFilterDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CWorkOrderFilterDlg)
	enum { IDD = IDD_WORKORDERFILTER_DLG };
	BOOL	m_bALL;
	BOOL	m_bCALLIN;
	BOOL	m_bEMAS;
	BOOL	m_bEA;
	BOOL	m_bGLIDE;
	BOOL	m_bJEYE;
	BOOL	m_bTRAFFICSCAN;
	BOOL	m_bUMH;
	BOOL	m_bST;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWorkOrderFilterDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWorkOrderFilterDlg)
	afx_msg void OnButtonWoFilter();
	virtual BOOL OnInitDialog();
	afx_msg void OnCheckWoFilterAll();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void SaveFilterSetting();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_WORKORDERFILTERDLG_H__F325E658_45D1_47A9_ADF1_EAB3DB5922B0__INCLUDED_)
