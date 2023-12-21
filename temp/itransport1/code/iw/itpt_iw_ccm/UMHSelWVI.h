#if !defined(AFX_UMHSELWVI_H__5AB3ACA4_3632_45F2_A034_0E8FDA3A974B__INCLUDED_)     //Created by: Wang Da for WVI version
#define AFX_UMHSELWVI_H__5AB3ACA4_3632_45F2_A034_0E8FDA3A974B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UMHSelWVI.h : header file
//
#include "ControllableDialog.h"
#include "EquipCtrlSubDlg.h"	// Added by ClassView
#include "ReportCtrl.h"
#include "TechAlarmShareData.h"
/////////////////////////////////////////////////////////////////////////////
// CUMHSelWVI dialog

class CUMHSelWVI : public CControllableDialog
{
// Construction
public:
	CUMHSelWVI(CWnd* pParent = NULL);   // standard constructor
	CString sEquipment_ID;
    CString sEquipment_Type;
	CString sFailure_Class;
	
	CUMHSelEquipment(CWnd* pParent = NULL);   // standard constructor
	CIWApp *pApp ;
	CMainFrame *pFrame;
// Dialog Data
	//{{AFX_DATA(CUMHSelWVI)
	enum { IDD = IDD_DLG_UMH_SEL_WVT };
	CTreeCtrl	m_SelectTree;
	CReportCtrl	m_List;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUMHSelWVI)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CUMHSelWVI)
	afx_msg void OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult);
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	void InitListHeader();
    void InitEqtArray();
    BOOL InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM    lParam);
    BOOL InitTreeRootItem(HTREEITEM hParent,HTREEITEM *hItem, CString sTitle, LPARAM lParam);

    CTechAlarmShareData tech_alarm;
    TV_INSERTSTRUCT TreeCtrlItem;
    void LoadEquipmentList(CString sAbbrev, CString sItemText);
	CGlobeVar :: ST_EMASEqtInfoStruct stEMASEqtInfo;
	CString GetAbbrevName(CString sItemText);

   CArray<CGlobeVar::ST_EMASEqtInfoStruct,CGlobeVar::ST_EMASEqtInfoStruct> aFCTEqtInfo;

//   CIWApp *pApp ;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UMHSELWVI_H__5AB3ACA4_3632_45F2_A034_0E8FDA3A974B__INCLUDED_)
