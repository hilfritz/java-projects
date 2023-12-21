#if !defined(AFX_UMHSELST_H__A58FFFB3_CD10_46EC_BA62_83B8EBDB94A2__INCLUDED_)
#define AFX_UMHSELST_H__A58FFFB3_CD10_46EC_BA62_83B8EBDB94A2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UMHSelST.h : header file
//

#include "ControllableDialog.h"
#include "EquipCtrlSubDlg.h"	// Added by ClassView
#include "ReportCtrl.h"
#include "TechAlarmShareData.h"

/////////////////////////////////////////////////////////////////////////////
// CUMHSelST dialog

class CUMHSelST : public CControllableDialog
{
// Construction
public:
	CUMHSelST(CWnd* pParent = NULL);   // standard constructor
	
	CString sEquipment_ID;

    CString sEquipment_Type;
	CString sFailure_Class;

	CUMHSelEquipment(CWnd* pParent = NULL);   // standard constructor
	CIWApp *pApp ;
	CMainFrame *pFrame;

// Dialog Data
	//{{AFX_DATA(CUMHSelST)
	enum { IDD = IDD_DLG_UMH_SEL_ST };
	CTreeCtrl	m_SelectTree;
	CReportCtrl	m_List;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUMHSelST)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CUMHSelST)
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult);
	virtual void OnOK();
	virtual void OnCancel();
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void InitEqtArray();

	void LoadEquipmentList(CString sAbbrev, CString sItemText);
	CString GetAbbrevName(CString sItemText);
	TV_INSERTSTRUCT TreeCtrlItem;
	
	CEquipCtrlSubDlg m_EquipCtrlSubDlg;

	
	
	CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> aEMASEqtInfo;
	CArray<CGlobeVar::ST_VideoMonitorInfoStruct, CGlobeVar::ST_VideoMonitorInfoStruct> aVideoMonitorInfo;
	CGlobeVar :: ST_EMASEqtInfoStruct stEMASEqtInfo;

	BOOL InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM    lParam);
	BOOL InitTreeRootItem(HTREEITEM hParent,HTREEITEM *hItem, LPTSTR sTitle, LPARAM lParam);
	void InitListHeader();
	CTechAlarmShareData tech_alarm;

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UMHSELST_H__A58FFFB3_CD10_46EC_BA62_83B8EBDB94A2__INCLUDED_)
