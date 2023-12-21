/******************************************************************************************/
/* 								FaxTemplateForm.h										  */
/*----------------------------------------------------------------------------------------*/ 
/*					This class is to implement IW Fax template form						  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 20/08/2003														  */
/* Last modified	: 20/08/2003														  */
/******************************************************************************************/
#if !defined(AFX_FAXTEMPLATEFORM_H__ED3CCAFC_75D7_4F28_806B_88AA359D4EC3__INCLUDED_)
#define AFX_FAXTEMPLATEFORM_H__ED3CCAFC_75D7_4F28_806B_88AA359D4EC3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// FaxTemplateForm.h : header file
//
#include "ReportCtrl.h"
#include "MainFrm.h"
#include "FaxTemplateDoc.h"


/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateForm form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#define ACCIDENT			0
#define ROADWORK			1
#define VEHICLEBREAKDOWN	3
#define WEATHER				4
#define OBSTACLE			5
#define ROADBLOCK			7
#define SLOWTRAFFIC			8
#define MISCELLANEOUS		9
#define DIVERSION			11
#define UNATTENDEDVEHICLE	14

// For draw the content of fax in the correct location
// IMPORTANT : Do not change the values
#define XSTART		150
#define XEND		1850
#define XHEADER1COL	XSTART+300
#define XHEADER2COL XHEADER1COL + 950
#define XHEADER3COL XHEADER2COL + 180
#define XEVENTCOL	XSTART + 900
#define YSTART		-120
#define YEND		-2400
#define NEXTLINE	45


class FaxPdfWriter;
class CFaxTemplateForm : public CFormView
{
	friend class FaxPdfWriter;
	friend class FaxHTTPManager;
protected:
	CFaxTemplateForm();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CFaxTemplateForm)

// Form Data
public:
	CMDIChildWnd *pParentFrame;	
#ifdef _DEBUG
	CFaxTemplateDoc* GetDocument();
#endif
	CString		GetFaxLog();

private:
	void SetSelection();
	CString sCurFaxRefNo;
	void GetFaxRefNo();
	//{{AFX_DATA(CFaxTemplateForm)
	enum { IDD = IDD_DLG_FAXTEMPLATE };
	CStatic m_Status;
	CReportCtrl	m_FaxRecipientList;
	CReportCtrl	m_RecipientList;
	CReportCtrl	m_EventList;
	CString	m_Remark;
	CString	m_EventStatus;
	CString	m_ReferenceNo;
	BOOL	m_RemarkChk;
	int		m_SelectedType;
	//}}AFX_DATA
	CString m_FaxLog;
	CString	m_Sender;		
	CString	m_SenderNo;
	CString m_FaxServer;
	EventLabelVector*	m_IRLabels;
	EventLabelVector*	m_TALabels;
	RecipientVector		 m_Recipients;
	GroupRecipientVector m_GroupRecipients;

	CString ConvertDateTime(long sec);
	void	GetSenderInfo();
	void	InitEventList();
	void	InitrecipientList();

	EventLabelVector* InterpretIR();
	EventLabelVector* InterpretTA();

	void SendSingleFax(CString recipient, CString faxNo);
	bool SendFax();
	bool SendFax2Http();
	void Reset();
	BOOL CreateFaxContent(CDC* pDC);

// Attributes
public:
	static CString	m_FaxType;
	static int		m_nIRID;
	static CString	m_nTAID;
	static CString sParentType;
	static CString m_sSource; 

	static bool m_bDirectSend; 
	
	 

// Operations
public:
	
    long	SendIRFax(CString sRecipient,  CString sFaxComments);

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFaxTemplateForm)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual void OnPrint(CDC* pDC, CPrintInfo* pInfo);
	virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
	virtual void OnEndPrinting(CDC* pDC, CPrintInfo* pInfo);
	virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
	//}}AFX_VIRTUAL

// Implementation
protected:
	virtual ~CFaxTemplateForm();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CFaxTemplateForm)
	afx_msg void OnFaxSendButton();
	afx_msg void OnFaxPreviewButton();
	afx_msg void OnFaxAddRecipientButton();
	afx_msg void OnFaxRemoveRecipientButton();
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnFaxCancelButton();
	afx_msg void OnDblClkFaxEventList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnFaxRemarkCheck();
	afx_msg void OnFaxTemplateIRTypeRadio();
	afx_msg void OnFaxTemplateTATypeRadio();
	afx_msg void OnHelp();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

#ifndef _DEBUG  // debug version in FaxTemplateForm.cpp
inline CFaxTemplateDoc* GetDocument()
  { return (CFaxTemplateDoc*)m_pDocument; }
#endif

};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FAXTEMPLATEFORM_H__ED3CCAFC_75D7_4F28_806B_88AA359D4EC3__INCLUDED_)
