#if !defined(AFX_TECHALARMHIS_H__E25A1417_68C1_11D7_8D37_00B0D0A11347__INCLUDED_)
#define AFX_TECHALARMHIS_H__E25A1417_68C1_11D7_8D37_00B0D0A11347__INCLUDED_

#include "TechAlarmShareData.h"	// Added by ClassView
#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TechAlarmHis.h : header file
//
#include"MainFrm.h"

#include "PrntReport.h"		//*YL*
#include "UMHCallInDlg.h"       // enum type for UMH_Type

#include "ResizableFormView.h"

/////////////////////////////////////////////////////////////////////////////
// CTechAlarmHis dialog

class CTechAlarmHis : public CResizableFormView // CFormView
{
// Construction
public:
	
	static long	nDuration;

	/* ver ERS */
	void FilterERSItem(CCM_Tech_Alarm_ERS& tech_alarm_ers);
    void InsertRecord(CCM_Tech_Alarm_ERS tech_alarm_ers);
    bool SetERSSourceFilter();
	void FilterERSBuffer();
	void SetERSDurationFilter(CCM_Tech_Alarm_ERS &tech_alarm_ers);
	void ShowERSAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);

    void FilterSTItem(CCM_Tech_Alarm_ST& tech_alarm_st);
    void InsertRecord(CCM_Tech_Alarm_ST tech_alarm_st);
    bool SetSTSourceFilter();
	void SetSTEquipFilter(CCM_Tech_Alarm_ST & stTechAlam);
    void FilterSTBuffer();
	void ShowSTAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);
	bool GetCallInSTFlag();
	void SetSTZoneFilter(CCM_Tech_Alarm_ST& stTechAlarm);
    void SetSTDurationFilter(CCM_Tech_Alarm_ST &tech_alarm_st);


	void InsertRecord(CCM_Tech_Alarm_GLIDE tech_alarm_glide);
	void InsertRecord(CCM_Tech_Alarm_EMAS tech_alarm_emas);
	void InsertRecord(CCM_Tech_Alarm_EA tech_alarm_ea);
	void InsertRecord(CCM_Tech_Alarm_Itpt tech_alarm_itpt);
    void InsertRecord(CCM_Tech_Alarm_JEYE tech_alarm_jeye);

	struct ST_AlarmHis
	{
		CString sHisData;
		int nStatus;
	};
	
	class TechAlarmHisData
	{
	public:
		long StartTime;
		long EndTime;
		CString	AlarmID;
		CString	Descriptions;
		CString Source;
		CString Zone;
		CString Status;
		CString AlarmNo;
		CString EqptID;
		bool bSource;
		bool bZone;
		bool bEquip;
		bool bDuration;

		TechAlarmHisData()
		{
			StartTime = 0;
			EndTime = 0;
			AlarmID = _T("");
			Descriptions = _T("");
			Source = _T("");
			Zone = _T("");
			Status = _T("");
			AlarmNo = _T("");
			EqptID = _T("");
			bSource = false;
			bZone = false;
			bEquip = false;
			bDuration = false;
		}
	};

	void InsertRecord(TechAlarmHisData techAlarmInputStruct);
	void OnFilterTechAlarm();
	CMDIChildWnd *pParentFrame;	

	CArray <ST_AlarmHis,ST_AlarmHis> AlarmHisData;
	CArray<TechAlarmHisData, TechAlarmHisData> TechAlarmHisDataBuffer;
	int nRow;
	CString sItemText;
	long Start_Time_In_Secs, End_Time_In_Secs;

protected:
	CTechAlarmHis();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CTechAlarmHis)


// Dialog Data
	//{{AFX_DATA(CTechAlarmHis)
	enum { IDD = IDD_DLG_TECH_ALARM_HIS };
	CStatic	m_cCount;
	CButton	m_ViewGIS;
	CBitmapButton	m_EndTimeBtn;
	CBitmapButton	m_StartTimeBtn;
	CReportCtrl	m_TechAlarmHisView;
	CStatic	m_HisViewEndTime;
	CStatic	m_HisViewStartTime;
	//}}AFX_DATA

protected:
	virtual ~CTechAlarmHis();


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTechAlarmHis)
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

	// Generated message map functions
	//{{AFX_MSG(CTechAlarmHis)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnDestroy();
	afx_msg void OnSearch();
	afx_msg void OnClose();
	afx_msg void OnBtnEndTime();
	afx_msg void OnBtnStartTime();
	afx_msg void OnClickSrtTime();
	afx_msg void OnClickEndTme();
	afx_msg void OnFilter();
	afx_msg void OnBtnEtime();
	afx_msg void OnViewGis();
	afx_msg void OnClickHisList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnDblclkHisList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnFilePrintReport();
	afx_msg void OnHelp();
	afx_msg void OnHelpFinder();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	void SetGLIDEDurationFilter(CCM_Tech_Alarm_GLIDE & tech_alarm_glide);
	void SetEMASDurationFilter(CCM_Tech_Alarm_EMAS &tech_alarm_emas);
	void SetEADurationFilter(CCM_Tech_Alarm_EA &tech_alarm_ea);
	void SetItptDurationFilter(CCM_Tech_Alarm_Itpt &tech_alarm_itpt);
    void SetJEYEDurationFilter(CCM_Tech_Alarm_JEYE &tech_alarm_jeye);
    bool IsTTDThresholdDurationMatched(CCM_Tech_Alarm_TTDThreshold _alarm);


	void SetGLIDEZoneFilter(CCM_Tech_Alarm_GLIDE& tech_alarm_glide);
	bool SetGLIDESourceFilter();
	
	void SetEMASEquipFilter(CCM_Tech_Alarm_EMAS& stTechAlarm);
	void SetEAEquipFilter(CCM_Tech_Alarm_EA& stTechAlarm);
	void SetEMASZoneFilter(CCM_Tech_Alarm_EMAS& stTechAlarm);
    

	void SetJEYEZoneFilter(CCM_Tech_Alarm_JEYE& stTechAlarm);


	bool SetEMASSourceFilter();
	bool SetEASourceFilter();
    bool SetJEYESourceFilter();

	bool ApplyZoneFilter(CTechAlarmData& data);
   

	void FilterGLIDEItem(CCM_Tech_Alarm_GLIDE& tech_alarm_glide);
	void FilterEMASItem(CCM_Tech_Alarm_EMAS &tech_alarm_emas);
	void FilterEAItem(CCM_Tech_Alarm_EA &tech_alarm_ea);
	void FilterItptItem(CCM_Tech_Alarm_Itpt &tech_alarm_itpt);
	void FilterJEYEItem(CCM_Tech_Alarm_JEYE &tech_alarm_jeye);

	void FilterGLIDEBuffer();
	void FilterEMASBuffer();
	void FilterEABuffer();
	void FilterItptBuffer();
    void FilterJEYEBuffer();


	bool SearchTechAlarmViewList(CString sID, int &index);
	CIWApp *pApp;
	CMainFrame *pFrame;
private:
	CTechAlarmShareData m_Filter;
	void ShowTTDThresholdDetail(UMH_ALARM_TYPE type, CString tAlarmID);
	void ShowEMASAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);
	void ShowGLIDEAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID);
    void ShowJEYEAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID); 

	void InsertRecord(CCM_Tech_Alarm_TTDThreshold ttd_alarm);
	bool IsTTDThresholdEquipMatched();
	bool IsAlarmStartTimeMatch(long nStartTime);
	bool IsSourceMatched();
	void FilterTTDThresholdItem(CCM_Tech_Alarm_TTDThreshold _alarm);
	void FilterTTDBuffer();
	bool GetCallInGlideFlag();
	bool GetCallInEmasFlag();
	bool GetCallInEaFlag();
	bool GetCallInItptFlag();
    bool GetCallInJeyeFlag();

	static UINT GetTechAlarmThread(LPVOID pParam);
	bool IsZoneMatched(BYTE zoneID);

	CPrntReport m_PrntReport;		//for report printing	//*YL*
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TECHALARMHIS_H__E25A1417_68C1_11D7_8D37_00B0D0A11347__INCLUDED_)
