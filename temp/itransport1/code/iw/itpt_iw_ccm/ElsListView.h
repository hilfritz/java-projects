#if !defined(AFX_ELSLISTVIEW_H__0D5DB241_E035_4D72_AE4F_6233FCA8BAA8__INCLUDED_)
#define AFX_ELSLISTVIEW_H__0D5DB241_E035_4D72_AE4F_6233FCA8BAA8__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ElsListView.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CElsListView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif
#include "MainFrm.h"
#include "PrntReport.h"	
#include "IRListFilterDlg.h"

//01/04/2006 
#include "ResizableFormView.h" 

class CIWApp;
class IRListData;
class IRSpeedListData;
class CElsListView : public CResizableFormView //CFormView
{
protected:
	CElsListView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CElsListView)
// Form Data
public:
	//{{AFX_DATA(CElsListView)
	enum { IDD = IDD_VIEW_ELS_LIST };
	CButton	m_BtnFinishIR;
	CButton	m_BtnCCTV;
	CReportCtrl	m_ElsList;
	CString	m_sCountIR;
	//}}AFX_DATA

// Attributes
public:
	CMDIChildWnd *pParentFrame;
	void InitImgLists();
	void InitList();
// Operations
public:

	CIWApp *pApp;
	CMainFrame *pFrame;
	void IPwithGlideCmd(long ir_id, long glide_flag);
	void UpdateIRBuffer(IRListData ir_item);
	void UpdateIRSpeedBuffer(IRSpeedListData ir_speed_item);
	bool Search_IR_ELS_ID(CString sID, int &index);
	void ReloadIRList();
	void UpdateELS_ID(long IR_ID, long ELS_ID);
	bool FilterIRItem(IRListData ir_item);
	void FilterIRItemWithID(long ir_id);
	void DeleteRecord(long ir_id);
	bool FoundInIRList(CString sID, int &index);

	bool IsZoneOperatorValid(int);	// Leong HC - 05/12
	void UpdateIRItemColor(long ir_id);

	CArray<IRListData, IRListData>irListDataBuffer;
	CArray<IRSpeedListData, IRSpeedListData>irSpeedListDataBuffer;

	void InsertRecord(IRListData  IrListData, int index,COLORREF bCurColor, CString colorCode, int irSpeed);
	void GetPictgmImgList_IRPic(CImageList* m_ImageListTmp, int iW, int iH);
	int GetPctgmLoc_IRPic(CString sColourCode);
	void GetIRColorCodeAndSpeed(long irId, CString &colorCode, int &speed);
	CString GetNewIRColorCode(int index, int speed);

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CElsListView)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
	virtual void OnPrint(CDC* pDC, CPrintInfo* pInfo);
	virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
	//}}AFX_VIRTUAL

// Implementation
protected:
	virtual ~CElsListView();
	CMutex	m_mutex;
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CElsListView)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnFilter();
	afx_msg void OnSpecSort();
	afx_msg void OnRclickElsList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnDblclkElsList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnFinishIr();
	afx_msg void OnClose();
	afx_msg void OnCctv();
	afx_msg void OnItemChangedElsList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnFilePrintReport();
	afx_msg void OnDestroy();
	afx_msg void OnClickElsList(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
	void OnIWHelp();

private:
	bool IsIRInLocalBuffer(IRListData ir_item, int &Location);
	bool IsIRInLocalBuffer(long ir_id, int &Location);
	bool IsIRInLocalSpeedBuffer(IRSpeedListData ir_speed_item, int &Location);
	CString GetIFMAPStatusDesc(short nIP_Status);
	CString CalculatePriority(IRListData IrListData);
	BOOL CompareAndSwap(int pos);
	void SortArray();
	LRESULT Select_Anti_IR(WPARAM, LPARAM);

	bool SetZoneFiltering(IRListData ir_item);
	bool SetIncidentTypeFiltering(IRListData ir_item);
	CIRListFilterDlg m_Filter;  
    void KPEIRUpdated(long ir_id) ;
	COLORREF GetFilterColor(IRListData ir_item);
	
private:	
	bool IsObstacleFieldEmpty();
	CString GetObstacleIRType();
	CIWErrorLog log; 
	BOOL bBtnCCTV;		
	BOOL bBtnFinishIR;
	BOOL bBtnRemoveIR;								//*ZB*

	CPrntReport m_PrntReport;
	
	CImageArea m_ImageArea;
	CImageList m_ImageList_IRPic;
	CArray <CGlobeVar::IR_PICTOGRAM, CGlobeVar::IR_PICTOGRAM> aIRSpeedPicData;
	CArray <CGlobeVar::IR_SPEEDBAND, CGlobeVar::IR_SPEEDBAND> aIRSpeedBandData;

};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELSLISTVIEW_H__0D5DB241_E035_4D72_AE4F_6233FCA8BAA8__INCLUDED_)
