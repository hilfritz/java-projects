//{{AFX_INCLUDES()
//}}AFX_INCLUDES
#if !defined(AFX_UMHCALLINDLG_H__4C757A3E_18CE_4B8D_AE6E_1BC56B50A9DE__INCLUDED_)
#define AFX_UMHCALLINDLG_H__4C757A3E_18CE_4B8D_AE6E_1BC56B50A9DE__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UMHCallInDlg.h : header file
//

#include "TechAlarmData.h"


/////////////////////////////////////////////////////////////////////////////
// UMHCallInDlg dialog

enum UMH_ALARM_TYPE
{
	UMH_EMAS = 0,
	SEND_EMAS_UMH,
	SEND_GLIDE_UMH,
	UMH_OPE,
	UMH_GLIDE,
	UMH_PUBLIC,
	UMH_SAVED_PUBLIC,
	CREATE_EMAS_ALARM,
	CREATE_GLIDE_ALARM,
	UMH_CALLIN_EMAS,
	UMH_CALLIN_GLIDE,
	SEND_EMAS_CI_UMH,
	SEND_GLIDE_CI_UMH,
	TTD_THRESHOLD,
    UMH_JEYE,
    SEND_JEYE_UMH,
	CREATE_JEYE_ALARM,
	UMH_CALLIN_JEYE,
	SEND_JEYE_CI_UMH, 
	//UMH2-------------
	UMH_ERS, /* ver ERS */
    UMH_ST,
    SEND_ST_UMH,
	CREATE_ST_ALARM,
	UMH_CALLIN_ST,
	SEND_ST_CI_UMH,
	UMH_READINGALARM_FIRE,
	UMH_READINGALARM_PMCS,
	UMH_READINGALARM_ST,
	UMH_CALLIN_READINGALARM_FIRE,
	UMH_CALLIN_READINGALARM_PMCS, 
	UMH_CALLIN_READINGALARM_ST,
    SEND_READINGALARM_FIRE_UMH,
	SEND_READINGALARM_PMCS_UMH,
	SEND_READINGALARM_ST_UMH,
    SEND_READINGALARM_FIRE_CI_UMH,
	SEND_READINGALARM_PMCS_CI_UMH,
    SEND_READINGALARM_ST_CI_UMH,
	UMH_CALLIN_TTD_THRESHOLD,
	SEND_TTD_THRESHOLD,
	CREATE_EA_ALARM,
	UMH_EA,
	SEND_EA_UMH,
	SEND_EA_CI_UMH,
	UMH_CALLIN_EA,
	CREATE_ITPT_ALARM,
	SEND_ITPT_CI_UMH,
	UMH_CALLIN_ITPT
};

class CIWApp;
class UMHCallInDlg : public CDialog
{
// Construction

public:
	 ////////// modaless dialog  yxb 20/08/2005 memory leak
// 	 void PostNcDestroy()
// 	{ delete this; }
	////////// modaless dialog  Zhenbiao 19/05/2014 memory leak
	virtual void PostNcDestroy();

	//UMHCallInDlg(CFormView* pParentView)  ;
	//////////////////
	void SetSaveButton(BOOL status);
	CString sNewSiteID;
	CString sNewControlBoxID;
	CString sNewEMASEqtID;
	CString sNewEAEqtID;
	CString sNewItptEqtID;
	
	CString sNewJEYEEqtID;
	CString sNewJEYEEqtType;

	CCM_Tech_Alarm_GLIDE tech_alarm_glide; 
	CCM_Tech_Alarm_EMAS tech_alarm_emas;
	CCM_Tech_Alarm_EA tech_alarm_ea;
	CCM_Tech_Alarm_Itpt tech_alarm_itpt;
	CCM_Tech_Alarm_TTDThreshold tech_alarm_ttdthreshold;
    CCM_Tech_Alarm_JEYE tech_alarm_jeye;
	
    CString sNewSTEqtID;
	CString sNewSTEqtType;
	CString sNewSTFailureClass;
	Reading_Alarm_ST  reading_alarm_st;

	CCM_Tech_Alarm_ST tech_alarm_ST;
	CCM_Tech_Alarm_ERS tech_alarm_ERS;/* ver ERS */
	
	Reading_Alarm_Fire  reading_alarm_fire;
    Reading_Alarm_PMCS  reading_alarm_pmcs;

	void SetType(UMH_ALARM_TYPE type);
	void SetFailureClass(CString strFC);
	UMHCallInDlg(CWnd* pParent = NULL);   // standard constructor

	itransport::OPE_Status_var ope_status; 
// Dialog Data
	//{{AFX_DATA(UMHCallInDlg)
	enum { IDD = IDD_DLG_UMH_CALL_IN };
	CEdit	m_cProbCodeDesc;
	CComboBox	m_cmbProblemCode;
	CStatic	m_cCallInTime;
	CBitmapButton	m_BtnCallTime;
	CStatic	m_IrStartTime;
	CBitmapButton	m_BtnSt;
	CComboBox	m_cmbFailureClass;
	CComboBox	m_cmbPriority;
	CComboBox	m_cmbReportBy;
	CComboBox	m_cOrigin;
	CString	m_sAlarmID;
	CString	m_sContactNo;
	CString	m_sCallerName;
	CString	m_sCSOName;
	CString	m_sEQTID;
	CString	m_sProbCodeDesc;
	CString	m_sRemarks;
	CString	m_sZone;
	CString	m_scmbReportBy;
	CString	m_sControlBoxID;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(UMHCallInDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(UMHCallInDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnButtonAlarmDetailsSend();
	afx_msg void OnButtonAlarmDetailsSave();
	afx_msg void OnBtnStime();
	afx_msg void OnStartTime();
	afx_msg void OnCallInTime();
	afx_msg void OnBtnCallinTime();
	afx_msg void OnSelchangeComboAlarmDetailsRptprobcode();
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void PrepareCallinAlarm(itransport::ITPT_UMH_ITSAlarmOpen& _alarm);
	void PrepareAlarm(itransport::ITPT_UMH_ITSAlarmOpen& _alarm);
	void Show_TTDThreshlod_Details();
	long GetSourceID(CString sID);
	bool IsRegionAlarm(int source_id);
	bool CheckProblemCodeField();
	void WriteToLog(CString sMethodName,
		   	itransport::ITPT_UMH_ITSAlarmOpen_var _val);
	void WriteToLog(CString sMethodName,
			itransport::Tech_Alarm_GLIDE_var glide_alarm);
	void WriteToLog(CString sMethodName,
			itransport::Tech_Alarm_EMAS_var emas_alarm );
	void WriteToLog(CString sMethodName,
			itransport::Tech_Alarm_EA_var ea_alarm );
	void WriteToLog(CString sMethodName,
			itransport::Tech_Alarm_Itpt_var ea_alarm );
    void WriteToLog(CString sMethodName,
			itransport::Tech_Alarm_JEYE_var jeye_alarm );
   


	bool CheckReportByField();
	bool CheckID();
	BOOL bButtonStatus;
	CString GetGLIDEAlarmCode(long nType);
	long GetGLIDEAlarmType(CString sAlarmCode);
	
	CString GetWorkOrderPriority(long nKey);
	CString sCurFailureClass;
	CString GetFailureClass();
	void LoadProblemCode();


	void ShowOPE();
	bool CallInGLIDE_Alarm(bool bSend);
	bool CallInEMAS_Alarm(bool bSend);
	bool CallInEA_Alarm(bool bSend);
	bool CallInItpt_Alarm(bool bSend);
    bool CallInJEYE_Alarm(bool bSend);
    
    

	bool SaveNewST();
	void ShowNewST();
	bool SendNewST();
	void SendSTAlarm();
	void Show_ST_Alarm_Details(); 
	void WriteToLog(CString sMethodName, itransport::Tech_Alarm_ST_var ST_alarm );
	bool CallInST_Alarm(bool bSend);

	/* ver ERS */
	void Show_ERS_Alarm_Details(); 
	void WriteToLog(CString sMethodName, itransport::Tech_Alarm_ERS_var ERS_alarm );
    ///////////////////////////////////////////////////////////////////////////////

	bool CallInReadingAlarmPMCS(bool bSend);
    bool CallInReadingAlarmFire(bool bSend);

	long lStart_Time_In_Secs;
	long lCallIn_Time_In_Secs;
	void LoadFailureClass();
	void LoadWOPriority();
	void LoadReportBy();

	bool SaveNewGLIDE();
	bool SaveNewEMAS();
	bool SaveNewEA();
	bool SaveNewItpt();
	bool SaveNewJEYE();
   


	void ShowNewGLIDE();
	void ShowNewEMAS();
	void ShowNewEA();
	void ShowNewItpt();
    void ShowPUBLIC();
	void ShowNewJEYE();
	

	bool SendNewGLIDE();
    bool SendNewJEYE();
	bool SendNewEMAS();
	bool SendNewEA();
	bool SendNewItpt();
	 

	void SendEMASAlarm();
	void SendEAAlarm();
	void SendGlideAlarm();
	void SendOpeAlarm();
  	void SendJEYEAlarm();

	
	
	void Show_GLIDE_Alarm_Details();
	void Show_EMAS_Alarm_Details();
	void Show_EA_Alarm_Details();
	void Show_Itpt_Alarm_Details();
    void Show_JEYE_Alarm_Details();
    
    
	void Show_ReadingAlarmFire_Details();
    void Show_ReadingAlarmPMCS_Details();

	void DisableSomeItems();
	UMH_ALARM_TYPE m_Type;

	CIWApp *pApp;
	CWnd*  m_pParentView;


	void SendFireReadingAlarm();
	void SendPMCSReadingAlarm();
	void SendTTDThresholdAlarm();

	bool SaveNewReadingAlarmFire();
    bool SaveNewReadingAlarmPMCS();
	bool SaveNewTTD_THRESHOLD();
	bool CallInTTDThresholdAlarm(bool bSend);
	bool SendCallInReadingAlarmPMCS();
	bool SendCallInReadingAlarmFire();
	bool SendCallInTTDThresholdAlarm();


	void SendSTReadingAlarm();
	bool SaveNewReadingAlarmST();
	bool SendCallInReadingAlarmST();
	bool CallInReadingAlarmST(bool bSend);
	void Show_ReadingAlarmST_Details();

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	void ShowCallerOrigin();
	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	void GetSplitStrArray(CStringArray &array, CString sData,CString sSplitFlag);
	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	void Show_Caller_Origin(UMH_ALARM_TYPE type);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UMHCALLINDLG_H__4C757A3E_18CE_4B8D_AE6E_1BC56B50A9DE__INCLUDED_)
