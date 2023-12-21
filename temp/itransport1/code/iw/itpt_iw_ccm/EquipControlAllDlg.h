#if !defined(AFX_EquipControllAllDlg_H__0E8A77EE_4479_11D7_8D18_00B0D0A11347__INCLUDED_)
#define AFX_EquipControllAllDlg_H__0E8A77EE_4479_11D7_8D18_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#define EQUIP_CONTROL_TYPE_DEF
#define EQUIP_ID_SUBITEM	0

#include "ReportCtrl.h"
#include "XTabCtrl.h"

// EquipControllAllDlg.h : header file
//

#include "ControllableDialog.h"
#include "EquipCtrlSubDlg.h"
/////////////////////////////////////////////////////////////////////////////
// CEquipControlAllDlg dialog
class CIWApp;
class CEquipControlAllDlg : public CControllableDialog
{
// Construction
public:
	bool GetInferPlan();
	void SetInferPlan(bool bStatus);
	void EMAS_Reply_Command(const char *CmdID, long ReplyCode);
//	void LoadEwayList();
//	CString GetExpresswayName(unsigned short rEWAY_CODE);
	void DoAction(CString sType, CString sCommand);
	void EquipmentControll();
	void EquipmentAddtoPPlan();
	
	CString strTitle;
	
	CString m_strITS;

	CEquipControlAllDlg(CWnd* pParent = NULL);   // standard constructor

	CEquipCtrlSubDlg m_EquipCtrlSubDlg;
	CIWApp *pApp;
	CMainFrame *pFrame;
	void InitListHeader();
	void InitList();
	void InitTree();
	void InitTab();
	void InitInferCandidate();

	void InitResponseDialog(CControllableDialog *pDlg);

	//BOOL InitTreeRootItem(HTREEITEM *hItem, LPTSTR sTitle, LPARAM lParam);
	HTREEITEM FindItem(const CString& name, CTreeCtrl& tree, HTREEITEM hRoot);
	HTREEITEM FindChild(const CString& name, CTreeCtrl& tree, HTREEITEM hRoot);
	void InsertItemIntoTree(CStringArray& aRoots, CString sItem, CTreeCtrl& tree, int index, HTREEITEM hRoot);
	BOOL InitTreeRootItem(HTREEITEM hParent,HTREEITEM *hItem, CString sTitle, LPARAM lParam);
	BOOL InitTreeRootItem(HTREEITEM hParent,HTREEITEM *hItem, LPTSTR sTitle, LPARAM lParam);
	BOOL InitTreeSubItem(HTREEITEM hParent, LPTSTR sTitle, LPARAM lParam);
	BOOL InitTreeSubItem(HTREEITEM hParent, HTREEITEM *hItem, CString sTitle, LPARAM lParam);
	BOOL InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM    lParam);

	BOOL bCloseWindow;
	BOOL bPreIsSingleSelection;
	CString sPreSelectedID;
	CString strEq;
	CString strEqName;
	CString sCommand1, sCommand2;
	TV_INSERTSTRUCT TreeCtrlItem;
	
	CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> 
		aEMASEqtInfo;
	CArray <CGlobeVar::ST_EAEqtInfoStruct, CGlobeVar::ST_EAEqtInfoStruct>
		aEAEqtInfo;
	CArray <CGlobeVar::ST_PGSEqtInfoStruct, CGlobeVar::ST_PGSEqtInfoStruct>
		aPGSEqtInfo;
	CArray <CGlobeVar::ST_VideoMonitorInfoStruct,
		   CGlobeVar::ST_VideoMonitorInfoStruct> aVideoMonitorInfo;
	CArray <CGlobeVar::JEyeCamInfoStruct,CGlobeVar::JEyeCamInfoStruct>
		aJEyeCameraInfo;
	CArray <CGlobeVar::KPECamInfoStruct,CGlobeVar::KPECamInfoStruct> aKPECameraInfo;

//	CGlobeVar::ST_EWayConfigStruct stEWayConfigStruct;
	CGlobeVar::ST_EMASEqtInfoStruct stEMASEqtInfo;	
	CStringArray	sSelectedID;
	int				iSelectedItemCount;
	void GetSelectedItemsData();

	void EquipSingleSelection(CString sEquipId);
	void EquipMultiSelections(CString sEquipIds);
	void EquipNoSelection();

	CArray <CString, CString> aTunnelBox1;		
	CArray <CString, CString> aTunnelBox2;	
	CArray <CString, CString> aTunnelBox3;
	CArray <CString, CString> aTunnelBox4;

// Dialog Data
	//{{AFX_DATA(CEquipControlAllDlg)
	enum { IDD = IDD_DLG_EQUIP_CTL_ALL };
	CButton	m_buttonToggleDuration;
	CEdit	m_cToggleDuration;
	CStatic	m_LabelToggleDuration;
	CStatic	m_Loading;
	CButton	m_CloseWindow;
	CXTabCtrl	m_TabCtl;
	CReportCtrl	m_EquipList;
	CTreeCtrl	m_SelectTree;
	CString     m_sRecords;
	short		m_iToggleDuration;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEquipControlAllDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnNotify(WPARAM wParam, LPARAM lParam, LRESULT* pResult);
	virtual LRESULT WindowProc(UINT message, WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL

// Implementation
protected:
	// Generated message map functions
	//{{AFX_MSG(CEquipControlAllDlg)
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnClickList(NMHDR* pNMHDR, LRESULT* pResult);
	virtual void OnOK();
	afx_msg void OnItemchangedList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnClose();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	afx_msg void OnKeyUp(UINT nChar, UINT nRepCnt, UINT nFlags);
	afx_msg void OnKeydownList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnButtonToggleDuration();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CString GetAbbrevName(CString sItemText, CString its_id);
	void LoadEquipmentListITS(CString sAbbrev, CString sItemText, CString its_id);
//	void LoadEquipmentList(CString sAbbrev, CString sItemText);
	bool CandidateContains(CString tempStr);
	void ShowErrorDialog(CString);
	BOOL IsShowToggleDurationAuthorized();
	bool IsValidToggleDuration(short duration);
	void HideToggleDuration();
	void ShowToggleDuration(CString item, short duration, BOOL enable);
	std::vector<CString> sInferCandidate;
	bool bInferPlan;
	BOOL bKeyMove;
	CString currentNode;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EquipControllAllDlg_H__0E8A77EE_4479_11D7_8D18_00B0D0A11347__INCLUDED_)
