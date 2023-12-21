// PgsVMSControlDlg.h: interface for the CPgsVMSControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PGSVMSCONTROLDLG_H__793E62C5_22EE_465D_931F_7C4BE520C789__INCLUDED_)
#define AFX_PGSVMSCONTROLDLG_H__793E62C5_22EE_465D_931F_7C4BE520C789__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
#include "GlobeVar.h"
#include "IWErrorLog.h"

struct PGSMultiDefault
{
	CString eqtid;
	CGlobeVar::ST_PGSVMS pgsvms;
	CString eStr;
};

class CPgsVMSControlDlg : public CControllableDialog
{
	public:
		virtual ~CPgsVMSControlDlg();
		virtual void DoAction(CString sType, CString sCommand);
	protected:
		enum PgsVmsApplyType { SINGLE_SELECT_NOPP, SINGLE_SELECT_PP,
			MULTIPLE_SELECT_NOPP, MULTIPLE_SELECT_PP, VIEW_EDIT_PP_MSG,
			VIEW_EDIT_PP_DIM, VIEW_PP_MSG_ONLY, VIEW_PP_DIM_ONLY, SINGLE_SELECT_FROM_GIS };
		enum AddCmdType { ADD_CMD_ALL, ADD_CMD_MSG, ADD_CMD_DIM };
		enum { NONE, LEFT_CTRL, RIGHT_CTRL };
		enum { NoOfPage = 3 };

		CPgsVMSControlDlg(UINT nIdTemplate, CWnd* pParent = NULL);

		void InitDialog();
		void InitTL(CString encodedStr);
		void InitTR(CString encodedStr);
		void InitBL(CString encodedStr);
		void InitBR(CString encodedStr);
		void InitPageToggleCtrl();
		void InitDimCtrl(); //Init Dim mode and Bright Lvl drop down boxes
		void InitDisplayModeCtrl();
		void InitMessageModeCtrl();
		void InitPalette();

		void UpdateTL();
		void UpdateTR();
		void UpdateBL();
		void UpdateBR();

		void ShowCurrentStatus();
		void ShowCurrentNoStatus();
		void ShowNewStatus();
		BOOL GetCurrentStatus();
		void ParsePPViewEditCommand(CString  sCommand,
				CString& cmdType);
		void ShowWindowTL(BOOL bShow);
		void ShowWindowTR(BOOL bShow);
		void ShowWindowBL(BOOL bShow);
		void ShowWindowBR(BOOL bShow);
		void ShowDimCtrl(BOOL bShow);
		void ShowMessageCtrl(BOOL bShow);
		void ShowDisplayCtrl(BOOL bShow);
		void ShowSchedule(BOOL bShow);
		void ShowButtons(BOOL bShow);
		void EnableWindowMutipleSelection(BOOL bShow);

		void ToggleTL(BOOL);
		void ToggleTR(BOOL);
		void ToggleBL(BOOL);
		void ToggleBR(BOOL);
		void OnPageToggle();
		void EnableButtons();
		void DisableButtons();

		void SetCurrDim();
		void SetCurrDisplayMode();
		void SetCurrMessageMode();
		void SetCurrSchedule();
		void SetNewDim();
		void SetNewDisplayMode();
		void SetNewMessageMode();
		void SetNewSchedule();
		void SetNewToggleTime();
		void SetNewScrollTime();
		CString SetNewPGSDefaultVMS(CString EquipmentID);
		CString MapPageNo(int pageNo);

		void AddCmdMsg();
		void AddCmdDim();
		void SendCmdMsg();
		void SendMultiCmdMsg();
		void SendCmdDim();
		void SendMultiCmdDim();
		void AddToCmdList(AddCmdType cmdType);
		void SetOpeStatus(CString opeStatus);

		int GetCurrBrightLvl() { return m_stCurrPgsVms.iBrightLvl; }
		void SetCurrBrightLvl(int mode) { m_stCurrPgsVms.iBrightLvl = mode; }
		int GetCurrDimMode() { return m_stCurrPgsVms.iDimMode; }
		void SetCurrDimMode(int mode) { m_stCurrPgsVms.iDimMode = mode; }
		int GetCurrMessageMode() { return m_stCurrPgsVms.iMessageMode; }
		void SetCurrMessageMode(int mode) { m_stCurrPgsVms.iMessageMode = mode; }
		int GetCurrDisplayMode() { return m_stCurrPgsVms.iDisplayMode; };
		void SetCurrDisplayMode(int mode) { m_stCurrPgsVms.iDisplayMode = mode; }
		int GetCurrToggleTime() { return m_stCurrPgsVms.iToggleTime; };
		void SetCurrToggleTime(int time) { m_stCurrPgsVms.iToggleTime = time; }
		int GetCurrScrollTime() { return m_stCurrPgsVms.iScrollingTime; };
		void SetCurrScrollTime(int time) { m_stCurrPgsVms.iScrollingTime = time; }
		int IsCurrSchedule() { return m_stCurrPgsVms.bSchedule; }
		void SetCurrSchedule(bool bSchedule) { m_stCurrPgsVms.bSchedule = bSchedule; }
		long GetCurrStartTime() { return m_stCurrPgsVms.lStartTime; }
		void SetCurrStartTime(long startTime) { m_stCurrPgsVms.lStartTime = startTime; }
		long GetCurrEndTime() { return m_stCurrPgsVms.lEndTime; }
		void SetCurrEndTime(long endTime) { m_stCurrPgsVms.lEndTime = endTime; }

		int GetNewBrightLvl() { return m_stNewPgsVms.iBrightLvl; }
		void SetNewBrightLvl(int mode) { m_stNewPgsVms.iBrightLvl = mode; }
		int GetNewDimMode() { return m_stNewPgsVms.iDimMode; }
		void SetNewDimMode(int mode) { m_stNewPgsVms.iDimMode = mode; }
		int GetNewMessageMode() { return m_stNewPgsVms.iMessageMode; }
		void SetNewMessageMode(int mode) { m_stNewPgsVms.iMessageMode = mode; }
		int GetNewDisplayMode() { return m_stNewPgsVms.iDisplayMode; };
		void SetNewDisplayMode(int mode) { m_stNewPgsVms.iDisplayMode = mode; }
		int GetNewToggleTime() { return m_stNewPgsVms.iToggleTime; };
		void SetNewToggleTime(int time) { m_stNewPgsVms.iToggleTime = time; }
		int GetNewScrollTime() { return m_stNewPgsVms.iScrollingTime; };
		void SetNewScrollTime(int time) { m_stNewPgsVms.iScrollingTime = time; }
		int IsNewSchedule() { return m_stNewPgsVms.bSchedule; }
		void SetNewSchedule(bool bSchedule) { m_stNewPgsVms.bSchedule = bSchedule; }
		long GetNewStartTime() { return IsNewSchedule()?m_stNewPgsVms.lStartTime:0; }
		void SetNewStartTime(long startTime) { m_stNewPgsVms.lStartTime = startTime; }
		long GetNewEndTime() { return IsNewSchedule()?m_stNewPgsVms.lEndTime:0; }
		void SetNewEndTime(long endTime) { m_stNewPgsVms.lEndTime = endTime; }
		void ToggleMessageMode(BOOL);
	protected:
		// Overrides
		virtual CString GetDefaultVms() = 0;
		virtual void SetButtonToggled();
		virtual void SetButtonUnToggled();
	protected:
		CString m_EquipId, m_dimMode, m_brightLvl, m_displayMode, m_messageMode;
		CString m_toggleTime, m_scrollTime;
		int m_focusedCtrl;
		PgsVmsApplyType nApplyBehavior;
		CGlobeVar::ST_PGSVMS m_stCurrPgsVms, m_stNewPgsVms;
		bool bToggled;
		bool bMutipleEqt;
		CString m_MultipleEqt;
		std::vector<PGSMultiDefault> m_MultiDefault;
		std::vector<CString> FailedEqt;
		CIWErrorLog log;

		bool IsEqtInMultiDefaultList(CString equipID);
	protected:
		// Dialog Data
		//{{AFX_DATA(CPgsVMSControlDlg)
		CButton	m_ViewGis;
		CButton	m_VmsLib;
		CButton	m_Default;
		CButton	m_Apply;
		CButton	m_Clear;

		CEdit	m_opeStatus;
		CEdit	m_ctlStatus;

		CStatic	m_currBrightLvlLbl;
		CStatic	m_currDimModeLbl;
		CStatic m_currDisplayModeLbl;
		CStatic m_currMessageModeLbl;
		CStatic m_currToggleTimeLbl;
		CStatic m_currScrollTimeLbl;
		CEdit	m_currBrightLvl;
		CEdit	m_currDimMode;
		CEdit   m_currDisplayMode;
		CEdit   m_currMessageMode;
		CEdit   m_currToggleTime;
		CEdit   m_currScrollTime;
		CButton	m_currPageTggl;
		CButton m_currSchedule;
		CStatic m_currScheduleLbl;
		CStatic m_currStartTime;
		CStatic m_currEndTime;
		CStatic m_currStartTimeLbl;
		CStatic m_currEndTimeLbl;

		CStatic	m_newBrightLvlLbl;
		CStatic	m_newDimModeLbl;
		CStatic m_newDisplayModeLbl;
		CStatic m_newMessageModeLbl;
		CStatic m_newToggleTimeLbl;
		CStatic m_newScrollTimeLbl;
		CComboBox	m_newBrightLvl;
		CComboBox	m_newDimMode;
		CComboBox	m_newDisplayMode;
		CComboBox	m_newMessageMode;
		CEdit   m_newToggleTime;
		CEdit   m_newScrollTime;
		CButton	m_newPageTggl;
		CButton m_newSchedule;
		CStatic m_newScheduleLbl;
		CStatic m_newStartTime;
		CStatic m_newEndTime;
		CStatic m_newStartTimeLbl;
		CStatic m_newEndTimeLbl;

		CStatic	m_pageBR;
		CStatic	m_pageBL;
		CStatic	m_pageTR;
		CStatic	m_pageTL;
		VmsViewerCtrl m_vmsCtrlTL;
		VmsViewerCtrl m_vmsCtrlTR;
		VmsViewerCtrl m_vmsCtrlBL;
		VmsViewerCtrl m_vmsCtrlBR;
		//}}AFX_DATA

		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support

		//{{AFX_MSG(CPgsVMSControlDlg)
		virtual BOOL OnInitDialog();
		afx_msg void OnCurPageTggl();
		afx_msg void OnNewPageTggl();
		afx_msg void OnLPageClick(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg void OnRPageClick(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg void OnDefault();
		afx_msg virtual void OnVmsLib() = 0;
		afx_msg void OnClear();
		afx_msg void OnApply();
		afx_msg virtual void OnViewGis();
		afx_msg void OnSelchangeDimMode();
		afx_msg void OnSelchangeBrightLvl();
		afx_msg void OnSelchangeDisplayMode();
		afx_msg void OnSelchangeMessageMode();
		afx_msg void OnNewSchedule();
		afx_msg void OnNewStartTime();
		afx_msg void OnNewEndTime();
		afx_msg void OnTimer(UINT nIDEvent);
		//}}AFX_MSG

		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_PGSVMSCONTROLDLG_H__793E62C5_22EE_465D_931F_7C4BE520C789__INCLUDED_)
