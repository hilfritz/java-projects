#if !defined(AFX_EQUIPMENTSTATUSHIS_H__E03AAE89_316A_4AD3_9D62_E4CC3D8A19A1__INCLUDED_)
#define AFX_EQUIPMENTSTATUSHIS_H__E03AAE89_316A_4AD3_9D62_E4CC3D8A19A1__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EquipmentStatusHis.h : header file
//

#include "ReportCtrl.h"

#include "PrntReport.h"		//*YL*

#include "ResizableFormView.h"

/////////////////////////////////////////////////////////////////////////////
// CEquipmentStatusHis form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

class CEquipmentStatusHis : public CResizableFormView // CFormView
{
protected:
	CEquipmentStatusHis();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CEquipmentStatusHis)

// Form Data
public:
	//{{AFX_DATA(CEquipmentStatusHis)
	enum { IDD = IDD_DLG_EQUIP_STATUS_HIS };
	CStatic	m_EquipStatusHisET;
	CStatic	m_EquipStatusHisST;
	CStatic	m_cCount;
	CButton	m_ViewGIS;
	CReportCtrl	m_EquipStatusHisList;
	CBitmapButton	m_EndTimeBtn;
	CBitmapButton	m_StartTimeBtn;
	//}}AFX_DATA

// Attributes
public:
	CMDIChildWnd *pParentFrame;	


public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEquipmentStatusHis)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
	virtual void OnPrint(CDC* pDC, CPrintInfo* pInfo);
	virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
	//}}AFX_VIRTUAL

public:
	static UINT GetEqtStatusThread(LPVOID pParam);
	long lStart_Time_In_Secs;
	long lEnd_Time_In_Secs;
	CArray <CGlobeVar::ST_EquipStatusHisData, CGlobeVar::ST_EquipStatusHisData> aEquipStatusHisData;
	void OnFilterEquipStatusHis();

	int iThreadRetVal;				//*YL*
	CTime tStamp;					//*YL*
	const CCorbaIwClient *pCorbaClient;	//*YL*
	CString sUserID;				//*YL*

private:



	CPrntReport m_PrntReport;		//for report printing	//*YL*


// Implementation
protected:
	virtual ~CEquipmentStatusHis();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CEquipmentStatusHis)
	afx_msg void OnDestroy();
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnTrabtnSt();
	afx_msg void OnTrabtnEt();
	afx_msg void OnTraStarttime();
	afx_msg void OnTraEndtime();
	afx_msg void OnClose();
	afx_msg void OnClickEquipStatusHisList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnSearch();
	afx_msg void OnViewGis();
	afx_msg void OnFilter();
	afx_msg void OnFilePrintReport();
	afx_msg void OnHelp();
	afx_msg void OnHelpFinder();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EQUIPMENTSTATUSHIS_H__E03AAE89_316A_4AD3_9D62_E4CC3D8A19A1__INCLUDED_)

