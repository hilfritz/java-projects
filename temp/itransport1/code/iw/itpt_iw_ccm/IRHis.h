#if !defined(AFX_IRHIS_H__709BA261_4C48_425E_A8FE_4630844D256F__INCLUDED_)
#define AFX_IRHIS_H__709BA261_4C48_425E_A8FE_4630844D256F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// IRHis.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CIRHis form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif


#include "ReportCtrl.h"
#include "ElsListView.h"
#include "IRHISTListFilterDlg.h"

#include "PrntReport.h"	
#include "IRDataBase.h"	// Added by ClassView

#include "ResizableFormView.h"


class CIWApp;
class CIRHis : public CResizableFormView //CFormView
{
protected:
	CIRHis();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CIRHis)

// Form Data
public:
	//{{AFX_DATA(CIRHis)
	enum { IDD = IDD_VIEW_IR_HIS };
	CButton	m_bRemoveIR;
	CEdit	m_cVehID;
	CStatic	m_cCount;
	CButton	m_FrmIRID;
	CButton	m_FrmTime;
	CStatic	m_LblTo;
	CStatic	m_LblFrom;
	CEdit	m_EditIRID;
	CStatic	m_IrStartTime;
	CStatic	m_IrEndTime;
	CBitmapButton	m_BtnEt;
	CBitmapButton	m_BtnSt;
	CReportCtrl	m_IRHisList;
	int		m_iSearchBy;
	long	m_lIRID;
	CString	m_sVehID;
	//}}AFX_DATA

// Attributes
public:
	CMDIChildWnd *pParentFrame;	
	long lStart_Time_In_Secs;
	long lEnd_Time_In_Secs;
	CArray<IRListData, IRListData> irListDataBuffer;
	CIWApp *pApp;
	CMainFrame *pFrame;
	
private:
	CIWErrorLog log;
	itransport::Itpt_IR_Seq_var IR_His_List;
	itransport::Itpt_IR_var IR_His;
	CIRHISTListFilterDlg m_Filter;  
	CString sSearchBy;
	CPrntReport m_PrntReport;

// Operations
public:
	void InitList();
	void UpdateHistIRComments(long ir_id,CString sComments);
	void StartPrintPreview();
	void StartPrint();
		
private:
	void ClearList();
	void UpdateCount();
	bool CheckFieldValid();
	
	static UINT GetHistIRThread(LPVOID pParam);
	static UINT GetHistIRByVehicleID(LPVOID pParam);

	
	BOOL GetSingleHistIR(long lIRID);
	IRListData ConvertIR(itransport::Itpt_IR_var IR_His);
	void SearchSingleHistIR();
	bool CheckTimeValid();
	
	bool LoadHistIP(long nIR_ID);

	void InsertRecord(IRListData IrListData);
	bool FoundInIRList(CString sID, int &index);
	CString CalculatePriority(IRListData IrListData);
	void FilterIRList();
	
	bool SetZoneFiltering(IRListData ir_item);
	bool SetIncidentTypeFiltering(IRListData ir_item);
	bool SetDispatchFiltering(IRListData ir_item);


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIRHis)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
	virtual void OnPrint(CDC* pDC, CPrintInfo* pInfo);
	virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
	//}}AFX_VIRTUAL


// Implementation
protected:
	virtual ~CIRHis();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CIRHis)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnBtnSt();
	afx_msg void OnBtnEt();
	afx_msg void OnIrStartTime();
	afx_msg void OnIrEndTime();
	afx_msg void OnBtnClose();
	afx_msg void OnSearch();
	afx_msg void OnFilter();
	afx_msg void OnSpecSort();
	afx_msg void OnDblclkFilterlist(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnRadioTime();
	afx_msg void OnRadioIrId();
	afx_msg void OnFilePrintReport();
	afx_msg void OnHelp();
	afx_msg void OnHelpFinder();
	afx_msg void OnRadioVehicle();
	afx_msg void OnRemovefromweb();
	afx_msg void OnDelete();
	afx_msg void OnHisIrPrintPreview();
	afx_msg void OnHisIrPrint();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

	LRESULT UpdateFilterList(WPARAM, LPARAM);
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IRHIS_H__709BA261_4C48_425E_A8FE_4630844D256F__INCLUDED_)
