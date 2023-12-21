#if !defined(AFX_ACTIONPLANVIEW_H__CA8B613A_CDA7_4BAA_9AD3_5AD1F04879B8__INCLUDED_)
#define AFX_ACTIONPLANVIEW_H__CA8B613A_CDA7_4BAA_9AD3_5AD1F04879B8__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ActionPlan.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CActionPlan form view

#ifndef __AFXEXT_H__
#include <afxext.h>
#endif

#include "XTabCtrl.h"
#include "ReportCtrl.h"
#include "IWErrorMsgDlg.h"

#include "ActionPlanDetailDlg.h"
#include "ActionPlanScheduleDlg.h"
#include "ActionPlanScheduleDetailDlg.h"
#include "ActionPlanSearchDlg.h"
#include "ActionPlanDelayDlg.h"
#include "ActionPlanOIInterface.h"
#include "EquipControlAllDlg.h"
#include "EquipEditCtrlDlg.h"
#include "JunctionCtrlDlg.h"
#include "IwErrorLog.h"
#include "ConfigFile.h"


class CIWApp;
class ActionPlanViewImpl;
class CActionPlanView : public CFormView
{
protected:
	CActionPlanView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CActionPlanView)

// Form Data
public:
	//{{AFX_DATA(CActionPlanView)
	enum { IDD = IDD_VIEW_ACTION_PLAN };
	CComboBox	m_PPZone;
	CEdit	m_ImplementStatus;
	CButton	m_SavePlan;
	CButton	m_SimulationPlan;
	CButton	m_DeleteCommand;
	CButton	m_EditCommand;
	CButton	m_AddCommand;
	CButton	m_DeletePlan;
	CButton	m_DuplicatePlan;
	CButton	m_ModifyPlan;
	CButton	m_ReleasePlan;
	CButton	m_ImplementPlan;
	CButton	m_SearchPlan;
	CButton	m_CreatePlan;
	CComboBox	m_CommandItem;
	CComboBox	m_PPType;
	CComboBox	m_FireZone;
	CXTabCtrl	m_TabCtl;
	CReportCtrl	m_ActionPlanList;
	CString	m_PPDescription;
	CString	m_TotalRecords;
	CString	m_PPID;
	//}}AFX_DATA

// Attributes
public:
	CMDIChildWnd *pParentFrame;	

	int		m_iWindowID;
	int		m_iWorkMode;				// 0 - PPViewEdit, 1 - ImplementView
	int		m_iLastPPSel;
	long	m_lExternalID;
	BOOL	m_bInit;
	BOOL	m_bCreateInProgress;
	BOOL	m_bModifyInProgress;
	BOOL	m_bDuplicateInProgress;
	BOOL	m_bCommandModified;
	BOOL	m_bScheduleModified;

	int		m_iThreadRetVal;
	
	long	m_lThreadRetPPID;
	long	m_lThreadRetExternalID;

	long	m_lThreadSendPPID;
	::itransport::PrdPlanStruct	m_PP_NewPlan;

	CString	m_PPTypeDisplay[5];
	CString	m_FireModeDisplay[2];
	CString	m_ActivationDisplay[2];
	CString	m_InhibitionDisplay[2];
	//CString	m_SchFreqTypeDisplay[4]; // ver 6.36 three new freq type
	CString	m_SchFreqTypeDisplay[7];

	CArray<PPCommandStruct, PPCommandStruct>	m_PPCmdLocalBuffer;
	CArray<PPEMASCtrlStruct, PPEMASCtrlStruct>	m_EMASCmdBuffer;
	CArray<PPEACtrlStruct, PPEACtrlStruct>	m_EACmdBuffer;
	CArray<PPPGSCtrlStruct, PPPGSCtrlStruct>	m_PGSCmdBuffer;
	CArray<PPScheduleStruct, PPScheduleStruct>	m_PPSchOriginal;
	CArray<PPScheduleStruct, PPScheduleStruct>	m_PPSchLocalBuffer;
	CArray<PPActiveListStruct, PPActiveListStruct>	m_ActivePPList;
	CArray<PPActiveListStruct, PPActiveListStruct>	m_ReleasePPList;

	CPPOIInterface	m_PPOIInterface;
	CCorbaIwClient	*m_pCorbaClient;
	CActionPlanDetailDlg	m_PlanDetailDlg;	
	CActionPlanScheduleDlg	m_PlanScheduleDlg;
	CActionPlanScheduleDetailDlg m_ScheduleDetailDlg;

// Operations
public:
	//Why the hell public methods need to put m_ prefix?
	//Are these guys sober? -- DKT
	void	InitList();
	void	InitTab();
	void	ResetPPHeaderField();
	void	ResetPPCmdList();
	void	ResetPPSchList();
	void	UpdatePPView();
	void	RestorePPView();
	void	DisablePlanEdit();
	void	EnablePlanEdit();
	void	DisableCommandControl();
	void	EnableCommandControl();
	void	LoadPlanByTimer(long);
	void	LoadCmdListInfo();
	void	LoadSchListInfo();
	void	RefreshCmdListInfo();
	void	RefreshSchListInfo();
	void	DecodeEMASCommand(CString, CString);
	void	RefreshActivePPView(long, CString, long, long);
	void	HandleImplementReply(CString);

	void	DecodeSTCommand(CString, CString);

	void DecodeEACommand(CString, CString);
	void DecodePGSCommand(CString, CString);

	PPCommandStruct	PPCmdTemp;
	CArray <PPCommandStruct, PPCommandStruct> PPExchangeBuffer;
	CArray <PPCommandStruct, PPCommandStruct> PPNewCmdString;

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CActionPlanView)
	public:
	virtual void OnInitialUpdate();
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual void OnActivateView(BOOL bActivate, CView* pActivateView, CView* pDeactiveView);
	//}}AFX_VIRTUAL

// Implementation
protected:
	virtual ~CActionPlanView();
private:
	void LoadNewCommandList(int cmdType);
	void InsertNewCommands(int, bool);
	void UpdateCommandList();
	bool IsValidControlType(int controlType);
	void ResetPPTypeCombo();
	void ResetPPZoneCombo();
	void DeletePPCommandFromList();
	bool bGISTrigger;
	bool IsTriggeredFromGIS();
	int TranslateToDisplayCode(int ReplyCode);
	CString GetReplyCodeDesc(int iDisplayStatus);
	void UpdateLocalBuffer(int index, int iReplyCode);
	void RemoveAllFiles(CString forlderPath);
	int nSelected;
	//pImpl pattern to avoid recompiling this header file
	friend class ActionPlanViewImpl;
	ActionPlanViewImpl* pImpl;
	CIWErrorLog log;
	CConfigFile m_ConfigFile;
	CString m_gisPath;

#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CActionPlanView)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnPPCreatePlan();
	afx_msg void OnPPSearchPlan();
	afx_msg void OnPPImplementPlan();
	afx_msg void OnPPDuplicatePlan();
	afx_msg void OnPPDeletePlan();
	afx_msg void OnPPModifyPlan();
	afx_msg void OnPPAddCommand();
	afx_msg void OnPPDeleteCommand();
	afx_msg void OnPPSimulation();
	afx_msg void OnPPSavePlan();
	afx_msg void OnPPCloseWindow();
	afx_msg void OnPPEditCommand();
	afx_msg void OnPPReleasePlan();
	afx_msg void OnPPFireModeYes();
	afx_msg void OnPPFireModeNo();
	afx_msg void OnClickTabCtl(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnChangePPDescription();
	afx_msg void OnPPActivationYes();
	afx_msg void OnPPActivationNo();
	afx_msg void OnPPInhibitionYes();
	afx_msg void OnPPInhibitionNo();
	afx_msg void OnSelchangePPType();
	afx_msg void OnItemchangedActionPlanList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnClickActionPlanList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnHelp();
	afx_msg void OnSelchangePpZone();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

public:
	void OnDblClickDetailList();
	CIWApp *pApp;
	CMainFrame *pFrame; 
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ACTIONPLANVIEW_H__CA8B613A_CDA7_4BAA_9AD3_5AD1F04879B8__INCLUDED_)
