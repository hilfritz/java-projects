#if !defined(AFX_UMHSELFCT_H__6736C404_6C72_4F6B_88B5_B52BFC5F1F12__INCLUDED_)
#define AFX_UMHSELFCT_H__6736C404_6C72_4F6B_88B5_B52BFC5F1F12__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UMHSelFCT.h : header file
//
#include "ReportCtrl.h"
#include "TechAlarmShareData.h"

/////////////////////////////////////////////////////////////////////////////
// CUMHSelFCT dialog

class CUMHSelFCT : public CDialog
{
// Construction
public:
	CUMHSelFCT(CWnd* pParent = NULL);   // standard constructor
    CString sEquipment_ID;
    CString sEquipment_Type;
	CString sFailure_Class;
// Dialog Data
	//{{AFX_DATA(CUMHSelFCT)
	enum { IDD = IDD_DLG_UMH_SEL_FCT };
	CReportCtrl	m_List;
	CTreeCtrl	m_SelectTree;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUMHSelFCT)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CUMHSelFCT)
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	afx_msg void OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult);
	virtual void OnOK();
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

	CIWApp *pApp ;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UMHSELFCT_H__6736C404_6C72_4F6B_88B5_B52BFC5F1F12__INCLUDED_)
