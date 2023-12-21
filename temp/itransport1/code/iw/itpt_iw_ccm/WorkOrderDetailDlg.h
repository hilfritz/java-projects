#if !defined(AFX_WORKORDERDETAILDLG_H__043B6A31_12FF_481D_BA66_BC5F16CA8CB2__INCLUDED_)
#define AFX_WORKORDERDETAILDLG_H__043B6A31_12FF_481D_BA66_BC5F16CA8CB2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WorkOrderDetailDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CWorkOrderDetailDlg dialog
#include "ReportCtrl.h"

class CIWApp;
class CWorkOrderDetailDlg : public CDialog
{
// Construction

struct Contractor
{
	CString sCompany;
	CString sTel;
	CString sFax; 
};
public:
	CWorkOrderDetailDlg(CWnd* pParent = NULL);   // standard constructor
    /////////////////////////////////////////////////////////// yxb 20/08/2005 
	CWorkOrderDetailDlg(CFormView* m_pParentView); // modaless diglog constructor
    CFormView* m_pParentView;
    void PostNcDestroy()
	{ delete this; }
    //////////////////////////////////////////////////////////////////
public:
	itransport::UMH_ITPT_WO_var _wk_order;
public:

// Dialog Data
	//{{AFX_DATA(CWorkOrderDetailDlg)
	enum { IDD = IDD_WODETAILSGUI_DIALOG };
	CReportCtrl	m_List;
	CString	m_sCallerContactNo;
	CString	m_sCallerName;
	CString	m_sCSOName;
	CString	m_sAlarmID;
	CString	m_sActFailClass;
	CString	m_sActProbCode;
	CString	m_sActProbeCodeDesc;
	CString	m_sAlarmStartTime;
	CString	m_sContractorCO;
	CString	m_sContractorFax;
	CString	m_sContractorID;
	CString	m_sContractorTel;
	CString	m_sDesc;
	CString	m_sEqptCode;
	CString	m_sFaultOnSite;
	CString	m_sLocCode;
	CString	m_sParentWONum;
	CString	m_sRemarks;
	CString	m_sRptFailClass;
	CString	m_sRptProbCode;
	CString	m_sRptProbCodeDesc;
	CString	m_sStatus;
	CString	m_sStatusDateTime;
	CString	m_sType;
	CString	m_sWONum;
	CString	m_sWOPriority;
	CString	m_sCallInTime;
	CString	m_sAlarmCloseTime;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWorkOrderDetailDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWorkOrderDetailDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnDblclkTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnButtonWoDetailsClose();
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void UpdateCount();
	void OpenNewWorkOrderWindow(itransport::UMH_ITPT_WO_var _val);
	BOOL Search72HrWorkOrderBuffer(CString wk_no);
	BOOL SearchCurWorkOrderBuffer(CString wk_no);
	CIWApp *pApp;
	CMainFrame *pFrame;
	CString GetHierarchyDesc(long nID);
	void GetChildrenWo(CString sWoNum);
	void GetContractorInfo(CString sID, Contractor &contractor);
	void ShowWorkOrderDetail();
	void InsertNewAlarm(itransport::UMH_ITPT_WO_var wk_order);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_WORKORDERDETAILDLG_H__043B6A31_12FF_481D_BA66_BC5F16CA8CB2__INCLUDED_)
