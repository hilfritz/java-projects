#if !defined(AFX_ACTIONPLANDETAILDLG_H__E7B05FD1_1310_4138_80E2_C69DE3DE92CF__INCLUDED_)
#define AFX_ACTIONPLANDETAILDLG_H__E7B05FD1_1310_4138_80E2_C69DE3DE92CF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ActionPlanDetailDlg.h : header file
//
#include "ReportCtrl.h"
#include "ReportUnSort.h"
#include "ControllableDialog.h"

//#include "MainFrm.h"
/////////////////////////////////////////////////////////////////////////////
// CActionPlanDetailDlg dialog

class CActionPlanView;
class CActionPlanDetailDlg : public CControllableDialog
{
// Construction
public:
	void SetActionPlanViewParent(CActionPlanView* pParent) 
	{ 
		m_pParent = pParent; 
	}
	void EnableOrderButton(BOOL bStatus);
	bool IsOrderChanged();
	void IsConfiguration(bool bConfig);
	CActionPlanDetailDlg(CWnd* pParent = NULL);   // standard constructor

	void m_InitConfigureList();
	void m_InitImplementList();

// Dialog Data
	//{{AFX_DATA(CActionPlanDetailDlg)
	enum { IDD = IDD_DLG_ACTION_PLAN_DETAIL };
	CBitmapButton	m_cUp;
	CBitmapButton	m_cDown;
	CReportUnSort	m_DetailList;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CActionPlanDetailDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CActionPlanDetailDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnUp();
	afx_msg void OnDown();
	afx_msg void OnDblClickDetailList(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CActionPlanView* m_pParent;
	bool bOrderChanged;
	bool bShowButton;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ACTIONPLANDETAILDLG_H__E7B05FD1_1310_4138_80E2_C69DE3DE92CF__INCLUDED_)
