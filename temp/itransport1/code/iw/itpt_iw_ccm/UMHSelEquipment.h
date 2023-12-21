#if !defined(AFX_UMHSELEQUIPMENT_H__603F4680_2171_4664_935E_1C5B375B2D93__INCLUDED_)
#define AFX_UMHSELEQUIPMENT_H__603F4680_2171_4664_935E_1C5B375B2D93__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UMHSelEquipment.h : header file
//
#include "ControllableDialog.h"
#include "EquipCtrlSubDlg.h"	// Added by ClassView
#include "ReportCtrl.h"
#include "TechAlarmShareData.h"
/////////////////////////////////////////////////////////////////////////////
// CUMHSelEquipment dialog


class CIWApp;
class CUMHSelEquipment : public CControllableDialog
{
// Construction
public:
	CString sEquipment_ID;
	CUMHSelEquipment(CWnd* pParent = NULL);   // standard constructor
	CIWApp *pApp ;
	CMainFrame *pFrame;
// Dialog Data
	//{{AFX_DATA(CUMHSelEquipment)
	enum { IDD = IDD_DLG_UMH_SEL_EQT };
	CTreeCtrl	m_SelectTree;
	CReportCtrl	m_List;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUMHSelEquipment)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CUMHSelEquipment)
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult);
	virtual void OnOK();
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void InitEqtArray();
//	CString GetExpresswayName(unsigned short rEWAY_CODE);
	void LoadEquipmentList(CString sAbbrev, CString sItemText);
	CString GetAbbrevName(CString sItemText);
	TV_INSERTSTRUCT TreeCtrlItem;
	
	CEquipCtrlSubDlg m_EquipCtrlSubDlg;

	CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> aEMASEqtInfo;
	CArray<CGlobeVar::ST_VideoMonitorInfoStruct, CGlobeVar::ST_VideoMonitorInfoStruct> aVideoMonitorInfo;
	CArray<CGlobeVar::JEyeCamInfoStruct,CGlobeVar::JEyeCamInfoStruct> aJEyeCameraInfo;
	CGlobeVar :: ST_EMASEqtInfoStruct stEMASEqtInfo;

//	CArray<CGlobeVar::ST_EWayConfigStruct, CGlobeVar::ST_EWayConfigStruct> aTableEWAY_CODE_LAB;
//	CGlobeVar :: ST_EWayConfigStruct stEWayConfigStruct;

	BOOL InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM    lParam);
	BOOL InitTreeRootItem(HTREEITEM hParent,HTREEITEM *hItem, LPTSTR sTitle, LPARAM lParam);
	void InitListHeader();
	CTechAlarmShareData tech_alarm;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UMHSELEQUIPMENT_H__603F4680_2171_4664_935E_1C5B375B2D93__INCLUDED_)
