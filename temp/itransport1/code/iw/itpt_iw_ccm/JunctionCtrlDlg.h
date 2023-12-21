#if !defined(AFX_JUNCTIONCTRLDLG_H__18F16380_4D7E_43F0_BE54_DE61B3CDBDC3__INCLUDED_)
#define AFX_JUNCTIONCTRLDLG_H__18F16380_4D7E_43F0_BE54_DE61B3CDBDC3__INCLUDED_

// JunctionCtrlDlg.h : header file
//

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "GlideDlg.h"
#include "XTabCtrl.h"
#include "GlideCycTimeDlg.h"
#include "GlideSplitPlanDlg.h"
#include "GlideOffsetPlanDlg.h"
#include "GlideLinkPlanDlg.h"
#include "GlideAPSplitDlg.h"
#include "GlideMDPlanDlg.h"
#include "GlideOIInterface.h"
#include "GlideBlank.h"
#include "GlideActionListDlg.h" /*ver 6.31 - Glide PP : a new Glide Predefined Plan - Action list*/

/////////////////////////////////////////////////////////////////////////////
// CJunctionCtrlDlg dialog

class CJunctionCtrlDlg : public CControllableDialog
{
// Construction
public:
	CJunctionCtrlDlg(CWnd* pParent = NULL);   // standard constructor

	// Inheritance from CControllableDialog class
	void DoAction(CString sType, CString sCommand);
	void InitResponseDialog(CControllableDialog *pDlg);

	// Initialization functions
	void InitArray();
	void InitJunction();
	void InitSelection();
	void InitTab();
	void DisableAllControl();

	// Member functions
	void	m_UpdateRegionID();
	int		m_iGetRegionID(CString strSite);
	int		m_iGetSiteID(CString strSite);

// Member Variables
public:
	struct STRUCT_JUNCT_PLAN
	{
		CString strPlanName;
		int		iControlDlgID;
		CGlideDlg	*pWnd;
	};
	STRUCT_JUNCT_PLAN  stJunctPlan[PLAN_TYPE];

	//////////////////////////////////////////////////////////////////////////
	// Added by LHC 19/05/2004, to implement the View Scats Access multiple dialog window
	BOOL m_bSendToWnd;
	BOOL m_bCaseSensitive;
	BOOL m_bExact;
	BOOL m_bAddPause;
	UINT m_nPause;
	BOOL m_bReActivate;
	UINT m_nReActivate;
	//////////////////////////////////////////////////////////////////////////
	
	int		m_iCurReg;
	int		m_iCurSite;
	int		m_iCurPlan;
	int		m_iWorkMode;	// 5 modes: Control = 0, PPAddEdit = 1, PPViewEdit = 2, ImplementView = 3, OffLine = 4
	int		m_iTotalRegion;
	int		m_iTabSelect;
	int		m_iCmdIndex;

	BOOL	m_bLoadFromGIS;
	BOOL	m_bAutoComplete;
	BOOL	m_bValidSiteEntry;

	CString	m_strRegionID[MAX_REGION];
	CString	m_strSiteID[MAX_REGION][MAX_SITE];
	CString	m_strSitePhone;
	CString	m_strSelectedSite;

	CGlideCycTimeDlg	m_GlideCycTime;
	CGlideSplitPlanDlg	m_GlideSplitPlan;
	CGlideOffsetPlanDlg	m_GlideOffsetPlan;
	CGlideLinkPlanDlg	m_GlideLinkPlan;
	CGlideAPSplitDlg	m_GlideAPSplitPlan;
	CGlideMDPlanDlg		m_GlideMDPlan;

	CGlideBlank		    m_GlideBlank;
	CGlideActionListDlg m_GlideActionList;/*ver 6.31 - Glide PP : a new Glide Predefined Plan - Action list*/

	CGlideOIInterface	m_GlideOIInterface;
	GlideRegionStruct	m_RegionDetails[MAX_REGION];

// Dialog Data
	//{{AFX_DATA(CJunctionCtrlDlg)
	enum { IDD = IDD_DLG_JUNCTION_CTRL };
	CButton	m_ViewScatsAcc;
	CComboBox	m_SiteID;
	CComboBox	m_RegionID;
	CXTabCtrl	m_TabCtrl;
	CString	m_TelNum;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CJunctionCtrlDlg)
	public:
	virtual BOOL PreTranslateMessage(MSG* pMsg);
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CJunctionCtrlDlg)
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnGlideCycleTimePlan();
	afx_msg void OnGlideSplitPlan();
	afx_msg void OnGlideOffsetPlan();
	afx_msg void OnGlideLinkPlan();
	afx_msg void OnGlideActivePhaseSplitPlan();
	afx_msg void OnGlideViewScatsAccess();
	afx_msg void OnSelchangeGlideRegionId();
	afx_msg void OnEditUpdateGlideSiteID();
	afx_msg void OnSelchangeGlideSiteID();
	afx_msg void OnKillFocusGlideSiteID();
	afx_msg void OnGlideMarriageDivorcePlan();
	afx_msg void OnGlideClose();
	afx_msg void OnGlideViewGIS();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	afx_msg void OnGlideAlplan();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:

	void IPViewEdit();
	void IntepreteDoAction(int CurPlan, CString szTemp);
	void SelectGlideTab(int m_iTabSelect);
	void ActionControlAccess(bool bAccess) ;
    void SelectBlankPage(); 
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_JUNCTIONCTRLDLG_H__18F16380_4D7E_43F0_BE54_DE61B3CDBDC3__INCLUDED_)
