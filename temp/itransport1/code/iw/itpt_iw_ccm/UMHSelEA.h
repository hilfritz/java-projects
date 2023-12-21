#if !defined(AFX_UMHSELEA_H__9A6E6D4B_9A44_4326_81BC_638D222EF25B__INCLUDED_)
#define AFX_UMHSELEA_H__9A6E6D4B_9A44_4326_81BC_638D222EF25B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UMHSelEA.h : header file
//
#include "ReportCtrl.h"
#include "TechAlarmShareData.h"

/////////////////////////////////////////////////////////////////////////////
// CUMHSelEA dialog

class CUMHSelEA : public CDialog
{
	// Construction
	public:
		CUMHSelEA(CWnd* pParent = NULL);   // standard constructor
		CString sEquipment_ID;
		CString sEquipment_Type;
		CString sFailure_Class;

		// Dialog Data
		//{{AFX_DATA(CUMHSelEA)
		enum { IDD = IDD_DLG_UMH_SEL_EA };
		CReportCtrl	m_List;
		CTreeCtrl	m_SelectTree;
		// NOTE: the ClassWizard will add data members here
		//}}AFX_DATA

		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CUMHSelEA)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:
		// Generated message map functions
		//{{AFX_MSG(CUMHSelEA)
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

		void LoadEquipmentList(CString sSubSrc, CString sItemText);

		CArray<CGlobeVar::ST_EAEqtInfoStruct,CGlobeVar::ST_EAEqtInfoStruct> aEAEqtInfo;
		CArray <CGlobeVar::ST_PGSEqtInfoStruct, CGlobeVar::ST_PGSEqtInfoStruct> aPGSEqtInfo;

		CIWApp *pApp ;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UMHSELEA_H__9A6E6D4B_9A44_4326_81BC_638D222EF25B__INCLUDED_)
