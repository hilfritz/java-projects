#if !defined(AFX_TECHALARMCFGDLG_H__138DB91B_5F83_42A2_9E7C_1BDC776F20EA__INCLUDED_)
#define AFX_TECHALARMCFGDLG_H__138DB91B_5F83_42A2_9E7C_1BDC776F20EA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TechAlarmCfgDlg.h : header file
//

#include "ReportCtrl.h"
#include "TechAlarmShareData.h"
#include "ControllableDialog.h"		//*YL*


/////////////////////////////////////////////////////////////////////////////
// CTechAlarmCfgDlg dialog

class CTechAlarmCfgDlg : public CControllableDialog
{
// Construction
public:
	CTechAlarmCfgDlg(CWnd* pParent = NULL);   // standard constructor
	
public: 
	void SetParent(CView *pParent);
	
private:
	CTechAlarmShareData m_Filter;
	int nRow;

public: 
	CTechAlarmShareData GetFilter();
	void SetFilter(CTechAlarmShareData filter);
// Dialog Data
	//{{AFX_DATA(CTechAlarmCfgDlg)
	enum { IDD = IDD_DLG_TECH_ALARM_CFG };
	CButton	m_techAlarmCfgEA;
	CButton	m_techAlarmCfgZone6;
	CButton	m_techAlarmCfgERS;
	CButton	m_techAlarmCfgZoneFCT;
	CStatic	m_IrEndTime;
	CStatic	m_IrStartTime;
	CBitmapButton	m_BtnEt;
	CBitmapButton	m_BtnSt;
	CButton	m_techAlarmCfgCtlRoom;
	CButton	m_BtnRemoveAll;
	CButton	m_BtnRemove;
	CButton	m_BtnAddAll;
	CButton	m_BtnAdd;
	CEdit	m_CtlDuration;
	CButton	m_techAlarmCfgTunnel;
	CReportCtrl	m_FilterListCtrl;
	CTreeCtrl	m_Tree;
	CButton	m_techAlarmCfgGLIDE;
	CButton	m_techAlarmCfgPublic;
	CButton	m_techAlarmCfgFCT;
	CButton	m_techAlarmCfgJEyes;
	CButton	m_techAlarmCfgEMAS;
	CButton	m_techAlarmCfgTP;
	CButton	m_techAlarmCfgAllSources;
	CButton	m_techAlarmCfgAllZones;
	CButton	m_techAlarmCfgZone2;
	CButton	m_techAlarmCfgZone1;
	CButton	m_techAlarmCfgZone5;
	CButton	m_techAlarmCfgZone4;
	CButton	m_techAlarmCfgZone3;
	CButton	m_techAlarmCfgZoneWVT;
	CButton	m_techAlarmCfgZoneSGT;
	CButton	m_techAlarmCfgAllEACs;
	CButton	m_techAlarmCfgEAC50;
	CButton	m_techAlarmCfgEAC51;
	CButton	m_techAlarmCfgEAC52;
	CButton	m_techAlarmCfgEAC53;
	CButton	m_techAlarmCfgEAC54;
	CButton	m_techAlarmCfgEAC55;
	CButton	m_techAlarmCfgEAC56;
	CButton	m_techAlarmCfgEAC57;
	CButton	m_techAlarmCfgEAC58;
	CButton	m_techAlarmCfgEAC59;
	long	m_nDuration;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTechAlarmCfgDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTechAlarmCfgDlg)
	afx_msg void OnTechAlarmCheckAllSource();
	afx_msg void OnTechAlarmCheckAllZone();
	afx_msg void OnTechAlarmCheckAllEAC();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnBtnAdd();
	afx_msg void OnBtnRemove();
	afx_msg void OnBtnRveall();
	afx_msg void OnSelchangedTreelst(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnBtnAddall();
	afx_msg void OnSourceEmas();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg void OnSourceJeye();
	afx_msg void OnSourceGlide();
	afx_msg void OnSourceFCT();
	afx_msg void OnSourcePublic();
	afx_msg void OnIrStartTime();
	afx_msg void OnBtnSt();
	afx_msg void OnIrEndTime();
	afx_msg void OnBtnEt();
	afx_msg void OnSourceERS();
	afx_msg void OnSourceEa();
	afx_msg void OnSourcePgs();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void SetFilterFlag(CString sSrc, int val);
	void InitEMASTree();
	bool CheckTimeRangeValid();
	long lEnd_Time_In_Secs;
	long lStart_Time_In_Secs;

	void SelectTemplateSource(CButton* pCheck, CString sSrc, HTREEITEM hTemplateTreeItem);
	void SelectSourcePublic();
	void SelectSourceFCT();
	void SelectSourceERS(); /* ver ERS */
	void SelectSourceGlide();
	void SelectSourceJeye();
	void SelectSourceEmas();
	void SelectSourceEa();
	void SelectSourcePgs();
	void SelectAllSource();
	bool IsItemInList(CString sEqt);
	void AddToList(CGlobeVar::ST_AllEquipmentType Eqt);
	void SourceChecked();
	void TemplateSource(CButton* pCheck, CString sSrc,HTREEITEM hTemplateTreeItem);
	CArray<int, int> SelIndexBuf;
	void ClearList();
	void UpdateSelectedList(CString sCategory,HTREEITEM hItem);
	CView *ParentWnd;
	CView* GetParent();
	void InitTree();
	void RecordFilterStatus();		//*YL*

	HTREEITEM   hEMAS;
	HTREEITEM   hEA;
	HTREEITEM   hPGS;
	HTREEITEM   hGLIDE;
	HTREEITEM   hJeye;
	HTREEITEM   hFCT; // rims only
	HTREEITEM   hWVT;    //WangDa added for WVT version
	HTREEITEM	hSGT;	 //Zhenbiao added for SGT version	
	HTREEITEM   hERS; /* ver ERS */
	HTREEITEM   hPublic;
	HTREEITEM	hAll;
	HTREEITEM hTemplate; 

	template <class T> void InitFilter(T & _CurClass);
	template <class T> void RecordFilter(T & _CurClass);
//	template <class T> void OnSourceGlide(T & _CurClass);
};


//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TECHALARMCFGDLG_H__138DB91B_5F83_42A2_9E7C_1BDC776F20EA__INCLUDED_)
