#if !defined(AFX_READINGVIEW_H__95E79F21_3A93_4885_8E0E_CA4C537E2FF7__INCLUDED_)
#define AFX_READINGVIEW_H__95E79F21_3A93_4885_8E0E_CA4C537E2FF7__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ReadingView.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CReadingView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif


#include"MainFrm.h"
#include "PrntReport.h"			//*YL*


#include "ResizableFormView.h"

class CReadingView : public  CResizableFormView  //CFormView
{
protected:
	CReadingView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CReadingView)

// Form Data
public:
	//{{AFX_DATA(CReadingView)
	enum { IDD = IDD_VIEW_READING };
	CButton	m_ReadingListClearBtn;
	CButton	m_ViewGIS;
	CButton	m_ReadingListAckBtn;
	CReportCtrl	m_ReadingList;
	CString	m_sCount;
	//}}AFX_DATA

// Attributes
public:
	CMDIChildWnd *pParentFrame;	
	void InitList();

//ADDED BY SOO YUEN
class EquipmentReading 
{
public:
	CString StartTime;
	CString EndTime;
	CString	AlarmID;
	CString	Remarks;
	CString	Status;
};
CArray<EquipmentReading, EquipmentReading>equiptReadingValue;
// END OF ADDITION	
	
	
	
// Operations
public:
	void ReloadReadingAlarm();
	void DeleteClosedReadingAlarms();
	bool IsZoneOperatorValid();

	void StatusToAck(const char *alarm_id, long ack_date, const char * status);
	void StatusToWithoutAck(const char *alarm_id, long clear_date,const char * status);
	void InsertRecord(Reading_Alarm_PMCS reading_alarm_pmcs);
	void InsertRecord(Reading_Alarm_Fire reading_alarm_fire);

	void InsertRecord(Reading_Alarm_ST reading_alarm_st);

	void StatusToClose(const char *alarm_id, long clear_time, const char * status);

	void DisplayFilterResult();
	void SetEMASEqtFlag();

	bool SearchOpenPMCSAlarmBuffer();
	bool SearchOpenFireAlarmBuffer();

	void SetUMHFlag(CString sCur, CString sNew) ;
    void UpdateReadingAlarmListFromUMH(CString alarm_id, CString sState);
// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CReadingView)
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
	virtual ~CReadingView();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;


#endif

	// Generated message map functions
	//{{AFX_MSG(CReadingView)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnReadingAlarmAck();
	afx_msg void OnClickReadingList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnClrReadingList();
	afx_msg void OnEnvironMListFilter();
	afx_msg void OnViewgis();
	afx_msg void OnRclickReadingList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnFilePrintReport();
	afx_msg void OnHelp();
	afx_msg void OnReadingalarmFax();
	afx_msg void OnReadingalarmPage();
	afx_msg void OnReadingalarmSendtoUmh();
	afx_msg void OnUpdateReadingalarmSendtoUmh(CCmdUI* pCmdUI);
	afx_msg void OnDblclkReadingList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnRemoveSending();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	void EMASBtnStatus(CString sStatus);
	void STBtnStatus(CString sStatus);
	bool SearchReadingAlarmViewList(CString sID, int &index);

	CIWApp *pApp;
	CMainFrame *pFrame; 
	CPrntReport m_PrntReport;	//for report printing	//*YL*
	bool CheckSentToUMHMenu(int nSel);
	BOOL IsItemAllowSaveAgain(int nSel);
	void ShowReadingAlarmDetail(CString tAlarmID);
	void SendMultitiRemoveSending();
	void SetRemoveSendingButtonStatus();
	bool isFloodAlarm(CString sAlarmId);
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_READINGVIEW_H__95E79F21_3A93_4885_8E0E_CA4C537E2FF7__INCLUDED_)
