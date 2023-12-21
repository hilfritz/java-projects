#if !defined(AFX_TECHALARMVIEW_H__D1550904_3450_4BBB_ADEC_DFC5D935825E__INCLUDED_)
#define AFX_TECHALARMVIEW_H__D1550904_3450_4BBB_ADEC_DFC5D935825E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TechAlarmView.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CTechAlarmView form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#include"MainFrm.h"
#include "TechAlarmCfgDlg.h"	// Added by ClassView
#include "PrntReport.h"			//*YL*
#include "UMHCallInDlg.h"       // enum type for UMH_Type

#include "ResizableFormView.h"

class CTechAlarmView : public CResizableFormView // CFormView
{
protected:
	CTechAlarmView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CTechAlarmView)

// Form Data
public:
	//{{AFX_DATA(CTechAlarmView)
	enum { IDD = IDD_VIEW_TECH_ALARM };
	CButton	m_techAlarmFalseBtn;
	CButton	m_techAlarmClearBtn;
	CButton	m_BtnFilter;
	CButton	m_ViewGIS;
	CButton	m_techAlarmAckBtn;
	CReportCtrl	m_TechAlarmList;
	CString	m_sCount;
	//}}AFX_DATA

// Attributes
public:
	CMDIChildWnd *pParentFrame;
	void InitList();

// Operations
public:
	void SetUMHFlag(CString sCur, CString sNew);
	void UpdateTechAlarmListFromUMH(CString alarm_id, CString sState);
	bool ReloadTechAlarm();
	bool SetEMASSourceFilter();
	bool SetEASourceFilter();
	bool SetItptSourceFilter();
	void SetEMASEquipFilter(CCM_Tech_Alarm_EMAS & stTechAlarm);
	void SetEAEquipFilter(CCM_Tech_Alarm_EA & stTechAlarm);
	bool SetGLIDESourceFilter();
    bool SetJEYESourceFilter();
	void SetSTEquipFilter(CCM_Tech_Alarm_ST & stTechAlam);     //WangDa added for WVT
    void FilterSTItem(CCM_Tech_Alarm_ST& tech_alarm_st);
    void InsertRecord(CCM_Tech_Alarm_ST tech_alarm_st);
    bool SetSTSourceFilter();

	/* ver ERS */
	void FilterERSItem(CCM_Tech_Alarm_ERS& tech_alarm_ers);
    void InsertRecord(CCM_Tech_Alarm_ERS tech_alarm_ers);
    bool SetERSSourceFilter();

	void DeleteFromList(CString alarm_id);
	void FilterGLIDEItem(CCM_Tech_Alarm_GLIDE& tech_alarm_glide);
	void FilterEMASItem(CCM_Tech_Alarm_EMAS& tech_alarm_emas);
	void FilterEAItem(CCM_Tech_Alarm_EA& tech_alarm_ea);
	void FilterItptItem(CCM_Tech_Alarm_Itpt& tech_alarm_itpt);
	void FilterTTDThresholdItem(CCM_Tech_Alarm_TTDThreshold&
			tech_alarm_ttdThreshold);
    void FilterJEYEItem(CCM_Tech_Alarm_JEYE& tech_alarm_jeye);

	void DeleteClosedAlarms();
	void RectifyRecord(CString alarm_id,
					   long start_time,
					   long end_time,
					   CString status);
	void InsertRecord(CCM_Tech_Alarm_EMAS tech_alarm_emas);
	void InsertRecord(CCM_Tech_Alarm_EA tech_alarm_ea);
	void InsertRecord(CCM_Tech_Alarm_Itpt tech_alarm_itpt);

	void InsertRecord(CCM_Tech_Alarm_GLIDE tech_alarm_glide);
	void InsertRecord(CCM_Tech_Alarm_TTDThreshold ttd_alarm);
    void InsertRecord(CCM_Tech_Alarm_JEYE tech_alarm_jeye);

	void StatusToAck(const char *alarm_id, long ack_date, const char * status);
	void StatusWithoutAck(const char *alarm_id, long clear_date,
			const char * status);
	void StatusToClose(const char *alarm_id,  long clear_time,
		   	const char * status);
	void DeleteFalseAlarm(const char *alarm_id);

	void OnFilterTechAlarm();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTechAlarmView)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
	virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
	virtual void OnPrint(CDC* pDC, CPrintInfo* pInfo);
	//}}AFX_VIRTUAL

// Implementation
protected:
	virtual ~CTechAlarmView();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CTechAlarmView)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnFilter();
	afx_msg void OnRclickTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnDblclkTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnDestroy();
	afx_msg void OnAlarmAcknowledge();
	afx_msg void OnClickTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnClrTechAlarm();

  //  afx_msg void OnTechalarmSendtotsm();
	afx_msg void OnTechalarmSendtoUMH();
	afx_msg void OnTechalarmFax();
	afx_msg void OnFalseAlarm();
	afx_msg void OnViewGis();
	afx_msg void OnTechalarmPage();
	afx_msg void OnFilePrintReport();
	afx_msg void OnHelp();
	afx_msg void OnHelpFinder();
	afx_msg void OnContextHelp();
	afx_msg void OnRemoveSending();
	afx_msg void OnUpdateTechalarmSendtoUMH(CCmdUI* pCmdUI);
	//}}AFX_MSG

	DECLARE_MESSAGE_MAP()
private:
	bool IsTTDThresholdEquipMatched();
	bool IsSourceMatched();

	void FilterTTDBuffer();
	void ShowTTDThresholdDetail(UMH_ALARM_TYPE type, CString tAlarmID);
	void ShowGLIDEAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);
	void ShowEMASAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);
	void ShowEAAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);
	void ShowItptAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);
    void ShowJEYEAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);

	void ShowSTAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);
	bool GetCallInSTFlag();
	void FilterSTBuffer();
	void SetSTBtnStatus(CString sStatus);
	bool RemoveFromSTBuffer(CString alarm_id);
    void DeleteDueAlarmFromSTBuffer();

	/* ver ERS */
	void DeleteDueAlarmFromERSBuffer();
	bool RemoveFromERSBuffer(CString alarm_id);
	void ShowERSAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);
	void FilterERSBuffer();
	void SetERSBtnStatus(CString sStatus);

	void SendMultitiRemoveSending();
	CIWApp *pApp;
	CMainFrame *pFrame;
	CIWErrorLog log;
	bool CheckSentToUMHMenu(int nSel);
	bool IsAlarmStartTimeMatch(long nStartTime);
	BOOL IsItemAllowSaveAgain(int nSel);
	bool GetCallInGlideFlag();
	bool GetCallInEmasFlag();
	bool GetCallInEaFlag();
	bool GetCallInItptFlag();
    bool GetCallInJeyeFlag();

	void SendMultiClear();
	void SendMultiFalse();
	void SendMultiAlarmAck();
	void SetClearButtonStatus();
	void SetFalseButtonStatus();
	void SetAckButtonStatus();
	void SetViewGisButtonStatus();
	void SetRemoveSendingButtonStatus();

	bool IsZoneMatched(BYTE zoneID);

	void FilterGLIDEBuffer();
	void FilterEMASBuffer();
	void FilterEABuffer();
	void FilterItptBuffer();
	void FilterJEYEBuffer();

	void GLIDEBtnStatus(CString sStatus);
	void EMASBtnStatus(CString sStatus);
    void JEYEBtnStatus(CString sStatus);
    void STBtnStatus(CString sStatus);

	bool RemoveFromGlideBuffer(CString alarm_id);
	bool RemoveFromEMASBuffer(CString alarm_id);
	bool RemoveFromEABuffer(CString alarm_id);
    bool RemoveFromJEYEBuffer(CString alarm_id);

	bool RemoveFromBuffer(CString sAlarm_ID);

    bool RemoveFromTTDThresholdBuffer(CString alarm_id);

	/* if time is up for the alarm, delete it*/
	void DeleteDueAlarmFromGlideBuffer();
	void DeleteDueAlarmFromEMASBuffer();
	void DeleteDueAlarmFromEABuffer();
	void DeleteDueAlarmFromItptBuffer();
	void DeleteDueAlarmFromJEYEBuffer();
	void DeleteDueAlarmFromTTDThresholdBuffer();

	int GetZoneID(CString sHeader);
	bool IsZoneOperatorValid(CString alarm_id);
	void CheckOpenTechAlarm();
	bool SearchTechAlarmViewList(CString sID, int &index);

	CPrntReport m_PrntReport;	//for report printing	//*YL*

	CTechAlarmCfgDlg cur_filter;
	CTechAlarmShareData m_Filter;

    void UpdateButtonStatus();
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TECHALARMVIEW_H__D1550904_3450_4BBB_ADEC_DFC5D935825E__INCLUDED_)
