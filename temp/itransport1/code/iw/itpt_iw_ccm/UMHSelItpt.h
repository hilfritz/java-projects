#if !defined(AFX_UMHSELITPT_H__9524EA35_6952_4C72_BCFF_F11B74E28373__INCLUDED_)
#define AFX_UMHSELITPT_H__9524EA35_6952_4C72_BCFF_F11B74E28373__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UMHSelItpt.h : header file
//
#include "ReportCtrl.h"
#include "TechAlarmShareData.h"

/////////////////////////////////////////////////////////////////////////////
// CUMHSelItpt dialog

class CUMHSelItpt : public CDialog
{
	// Construction
	public:
		CUMHSelItpt(CWnd* pParent = NULL);   // standard constructor
		CString sEquipment_ID;
		CString sEquipment_Type;
		CString sFailure_Class;

		// Dialog Data
		//{{AFX_DATA(CUMHSelItpt)
		enum { IDD = IDD_DLG_UMH_SEL_ITPT };
		CReportCtrl	m_List;
		CTreeCtrl	m_SelectTree;
		// NOTE: the ClassWizard will add data members here
		//}}AFX_DATA


		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CUMHSelItpt)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CUMHSelItpt)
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

		void LoadEquipmentList(CString sItemText);

		CArray <CGlobeVar::ST_ItptEqtInfoStruct, CGlobeVar::ST_ItptEqtInfoStruct> aItptEqtInfo;

		CIWApp *pApp ;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UMHSELITPT_H__9524EA35_6952_4C72_BCFF_F11B74E28373__INCLUDED_)
