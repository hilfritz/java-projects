#if !defined(AFX_OPRCMDHIS_H__3A65A8EC_C3FE_4804_B732_69F57085557C__INCLUDED_)
#define AFX_OPRCMDHIS_H__3A65A8EC_C3FE_4804_B732_69F57085557C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// OprCmdHis.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// COprCmdHis form view

#include "ReportCtrl.h"

#include "PrntReport.h"		//*YL*



#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#include "ResizableFormView.h"

class COprCmdHis : public  CResizableFormView //CFormView
{
protected:
	COprCmdHis();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(COprCmdHis)

// Form Data
public:
	//{{AFX_DATA(COprCmdHis)
	enum { IDD = IDD_VIEW_OPRCMDHIS };
	CStatic	m_cCount;
	CBitmapButton	m_BtnEt;
	CBitmapButton	m_BtnSt;
	CStatic	m_IrStartTime;
	CStatic	m_IrEndTime;
	CReportCtrl	m_CmdLogList;
	BOOL	m_MiscCheck;
	BOOL	m_ManualCtrlCheck;
	BOOL	m_HandleIRCheck;
	BOOL	m_ConfigurationPPCheck;
	BOOL	m_ActivatePPCheck;
	CString	m_UserID;
	BOOL	m_ActivateIPCheck;
	//}}AFX_DATA

// Attributes
public:
	CMDIChildWnd *pParentFrame;	

// Operations
public:
	static UINT GetCmdLogThread(LPVOID pParam);
	void StartPrintPreview();
	void StartPrint();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(COprCmdHis)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
	virtual void OnPrint(CDC* pDC, CPrintInfo* pInfo);
	virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
	//}}AFX_VIRTUAL

private:

	std::vector<int> vPageRecord;	
	long lStart_Time_In_Secs;
	long lEnd_Time_In_Secs;
	void Reset();

	CPrntReport m_PrntReport;	//for report printing	//*YL*


	// To interpret user selection
	CTime* TTime;
	CTime* STime;
	CTime* ETime;

	std::vector<CString> WrapHistCMDLog(CString input, int length);
	int GetLineNum();
	void GetLineNumInPage();

    CArray <CString, CString> logArray; // to store extract data 
    BOOL ExtractToFile(CString sFilePath);

// Implementation
protected:
	virtual ~COprCmdHis();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(COprCmdHis)
	afx_msg void OnCmdLogResetButton();
	afx_msg void OnCmdLogRetrieveButton();
	afx_msg void OnCmdLogStartTime();
	afx_msg void OnCmdLogEndTime();
	afx_msg void OnBtnSt();
	afx_msg void OnBtnEt();
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnClose();
	afx_msg void OnFilePrintReport();
	afx_msg void OnHelp();
	afx_msg void OnHelpFinder();
	afx_msg void OnExtractFile();
	afx_msg void OnOpeCMDPrintPreview();
	afx_msg void OnOpeCMDPrint();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_OPRCMDHIS_H__3A65A8EC_C3FE_4804_B732_69F57085557C__INCLUDED_)
