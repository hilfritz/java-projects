// EMASVMSControlDlg.h: interface for the EMASVMSControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_EMASVMSCONTROLDLG_H__E62EA216_1C28_4531_BE48_C8DB1A3F9DD8__INCLUDED_)
#define AFX_EMASVMSCONTROLDLG_H__E62EA216_1C28_4531_BE48_C8DB1A3F9DD8__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#pragma warning(disable: 4786) // Visual C++ 6.0 does not support std container very well

#include "VmsViewerCtrl.h"
#include "VmsLibDlg.h"
#include "ControllableDialog.h"
#include "GlobeVar.h"
#include "IWErrorLog.h"

struct EMASMultiDefault
{
	CString eqtid;
	CGlobeVar::ST_EMASVMS emasvms;
	CString eStr;
};

class CEMASVMSControlDlg : public CControllableDialog  
{
	public:
		virtual ~CEMASVMSControlDlg();
		virtual void DoAction(CString sType, CString sCommand);

	protected:
		enum EmasVmsApplyType { SINGLE_SELECT_NOPP, SINGLE_SELECT_PP,
			MULTIPLE_SELECT_NOPP, MULTIPLE_SELECT_PP, VIEW_EDIT_PP_MSG,
			VIEW_EDIT_PP_DIM, VIEW_PP_MSG_ONLY, VIEW_PP_DIM_ONLY, SINGLE_SELECT_FROM_GIS };
		enum AddCmdType { ADD_CMD_ALL, ADD_CMD_MSG, ADD_CMD_DIM };
		enum { NONE, LEFT_CTRL, RIGHT_CTRL };
		enum { NoOfPage = 3 };

		CEMASVMSControlDlg(UINT nIdTemplate, CWnd* pParent = NULL);

		void InitDialog();
		void InitTL(CString encodedStr);
		void InitTR(CString encodedStr);
		void InitBL(CString encodedStr);
		void InitBR(CString encodedStr);
		void InitPageToggleCtrl();
		void InitDimCtrl();
		void InitFlashCtrl();
		void InitToggleCtrl();
		void InitPalette();

		CString GetSelectedName(CComboBox& combo);
		void UpdateFlashCtrl(int toggleMode);

		void UpdateTL();
		void UpdateTR();
		void UpdateBL();
		void UpdateBR();

		void UpdateDisplayModeControls();
		void ShowCurrentStatus();
		void ShowCurrentNoStatus();
		void ShowNewStatus();
		bool GetCurrentStatus();
		bool GetCurrentStatus(bool showMsgbox);
		void ParsePPViewEditCommand(CString  sCommand, CString& cmdType);
		void GetMultiEquipID(CString  sEquipID);
		void ShowWindowTL(BOOL bShow);
		void ShowWindowTR(BOOL bShow);
		void ShowWindowBL(BOOL bShow);
		void ShowWindowBR(BOOL bShow);
		void ShowDimCtrl(BOOL bShow);
		void ShowTravelToggleCtrl(BOOL bShow);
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
		void SetCurrToggleMode();
		void SetCurrTravelTime();
		void SetNewDim();
		void UpdateDimLvl();
		void SetNewToggleMode();
		void SetNewTravelTime();
		CString SetNewEMASDefaultVMS(CString EquipmentID);
		CString MapPageNo(int pageNo);

		BOOL IsEnabled(int pageNo);
		BOOL IsReadyToEnable(int pageNo);
		BOOL IsReadyToDisable(int pageNo);

		void SendCmdMsg();
		void SendMultiCmdMsg();
		void SendCmdDim();
		void SendMultiCmdDim();
		void AddCmdMsg();
		void AddMultipleCmdMsg();
		void AddCmdDim();
		void AddMultipleCmdDim();

		CString FormMsgControl(int displayMode, int toggleMode, int msgPriority, CString flashing, CString message);
		CString FormDimControl(int dimMode, int dimLevel);

		void AddToCmdList(AddCmdType cmdType);
		void AddToMultipleCmdList(AddCmdType cmdType);
		void SetOpeStatus(CString opeStatus);
		void DisplayResult( CString sCommand );

		int GetCurrDisplayMode() const { return m_stCurrEmasVms.iDisplayMode; }
		void SetCurrDisplayMode(int mode) { m_stCurrEmasVms.iDisplayMode = mode; }

		int GetCurrentState() const { return m_stCurrEmasVms.iVmsStat; }
		void SetCurrentState(int state) { m_stCurrEmasVms.iVmsStat = state; }

		int GetCurrToggleMode() const { return m_stCurrEmasVms.iToggleMode; }
		void SetCurrToggleMode(int mode) { m_stCurrEmasVms.iToggleMode = mode; }

		int GetCurrDimMode() const { return m_stCurrEmasVms.iDimMode; }
		void SetCurrDimMode(int mode) { m_stCurrEmasVms.iDimMode = mode; }

		int GetCurrDimLvl() const { return m_stCurrEmasVms.iDimLvl; }
		void SetCurrDimLvl(int mode) { m_stCurrEmasVms.iDimLvl = mode; }

		int GetNewDisplayMode() const { return m_stNewEmasVms.iDisplayMode; }
		void SetNewDisplayMode(int mode) { m_stNewEmasVms.iDisplayMode = mode; }

		int GetNewToggleMode() const { return m_stNewEmasVms.iToggleMode; }
		void SetNewToggleMode(int mode) { m_stNewEmasVms.iToggleMode = mode; }

		int GetNewMessagePriority() const { return m_stNewEmasVms.iMsgPriority; }
		void SetNewMessagePriority(int priority) { m_stNewEmasVms.iMsgPriority = priority; }

		int GetNewDimMode() const { return m_stNewEmasVms.iDimMode; }
		void SetNewDimMode(int mode) { m_stNewEmasVms.iDimMode = mode; }

		int GetNewDimLvl() const { return m_stNewEmasVms.iDimLvl; }
		void SetNewDimLvl(int mode) { m_stNewEmasVms.iDimLvl = mode; }
	protected:
		bool IsFlashValid() const;
		bool IsDisplayModeValid() const;
		bool IsBlankTemplateValid() const;
		bool IsBlankTemplate(CString templateId);
		bool IsHybridTravelTimeTemplate(CString templateId);
		bool IsEqtInMultiDefaultList(CString equipID);
		std::vector<CString> GetTemplateIdList(CVmsLibDlg* libDlg);
		virtual short GetToggleDuration() = 0;
		virtual short GetToggleDuration(bool showMsgbox) = 0;
		short GetToggleDurationByType(CString equipType, bool showMsgbox);
	protected:
		// Overrides
		virtual CString GetDefaultVms() = 0;
		virtual CString GetDefaultVmsPage() = 0;
		virtual CString GetFirstVmsPage() = 0;
		virtual void SetButtonToggled();
		virtual void SetButtonUnToggled();
		virtual CString GetEqtType() = 0;
		virtual bool SupportHybrid() = 0;
	protected:
		CString m_EquipId;
		int m_focusedCtrl;
		EmasVmsApplyType nApplyBehavior;
		CGlobeVar::ST_EMASVMS m_stCurrEmasVms, m_stNewEmasVms;
		bool bToggled;
		bool bMutipleEqt;
		bool bImplementMultiDefault;
		CString m_MultipleEqt;
		std::vector<EMASMultiDefault> m_MultiDefault;
		std::vector<CString> m_MultiEquip;
		std::vector<CString> FailedEqt;
		CIWErrorLog log;
		std::vector<CString> hybridTravelTimeTemplate;
		CString blankTemplate;
		int templateType; // 0: Undefined or Blank, 1: Non-hybrid, 2: Hybrid
		CMutex m_mutex;
	protected:
		// Dialog Data
		//{{AFX_DATA(CEMASVMSControlDlg)
		VmsViewerCtrl m_vmsCtrlTL;
		VmsViewerCtrl m_vmsCtrlTR;
		VmsViewerCtrl m_vmsCtrlBL;
		VmsViewerCtrl m_vmsCtrlBR;
		CComboBox	m_newDimLvl;
		CComboBox	m_newDimMode;
		CButton	m_ViewGis;
		CButton	m_VmsLib;
		CButton	m_Default;
		CButton	m_Clear;
		CComboBox	m_newToggle;
		CStatic	m_newToggleLbl;
		CButton	m_newTravelTime;
		CButton m_newTravelTimePage;
		CEdit	m_currToggle;
		CStatic	m_currToggleLbl;
		CButton	m_currTravelTime;
		CButton m_currTravelTimePage;
		CStatic	m_newDimLvlLbl;
		CStatic	m_newDimModeLbl;
		CStatic	m_currDimLvlLbl;
		CStatic	m_currDimModeLbl;
		CEdit	m_currDimLvl;
		CEdit	m_currDimMode;
		CStatic	m_flashLabelTL;
		CStatic	m_templateLabelTL;
		CStatic	m_templateLabelBL;
		CEdit	m_opeStatus;
		CEdit	m_cddCtlStatus;
		CEdit	m_cdlCtlStatus;
		CButton	m_Apply;
		CEdit	m_templateBR;
		//CEdit	m_flashBR;
		CComboBox m_flashBR;
		CEdit	m_templateBL;
		//CEdit	m_flashBL;
		CComboBox m_flashBL;
		CButton	m_enableBR;
		CButton	m_enableBL;
		CStatic	m_flashLabelBL;
		CButton	m_enableTR;
		CButton	m_enableTL;
		CStatic	m_flashLabelTR;
		CStatic	m_flashLabelBR;
		CStatic	m_templateLabelTR;
		CStatic	m_templateLabelBR;
		CEdit	m_templateTR;
		CEdit	m_templateTL;
		CEdit	m_flashTR;
		CEdit	m_flashTL;
		CStatic	m_pageBR;
		CStatic	m_pageBL;
		CStatic	m_pageTR;
		CStatic	m_pageTL;
		CButton	m_newPageTggl;
		CButton	m_currPageTggl;
		CStatic m_newGroupBox;
		CStatic m_newConfigBox;
		//}}AFX_DATA

		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support

		//{{AFX_MSG(CEMASVMSControlDlg)
		virtual BOOL OnInitDialog();
		afx_msg virtual void OnCurPageTggl();
		afx_msg virtual void OnNewPageTggl();
		afx_msg virtual void OnLPageClick(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg virtual void OnRPageClick(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg virtual void OnDefault();
		afx_msg virtual void OnVmsLib() = 0;
		afx_msg virtual void OnClear();
		afx_msg virtual void OnApply();
		afx_msg virtual void OnViewGis();
		afx_msg virtual void OnEnableBL();
		afx_msg virtual void OnEnableBR();
		afx_msg virtual void OnNewTravelTime();
		afx_msg virtual void OnNewTravelTimePage();
		afx_msg virtual void OnSelchangeDimMode();
		afx_msg virtual void OnSelchangeDimLvl();
		afx_msg virtual void OnSelchangeToggle();
		afx_msg virtual void OnSelchangeLFlash();
		afx_msg virtual void OnSelchangeRFlash();
		afx_msg void OnTimer(UINT nIDEvent);
		//}}AFX_MSG
		
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_EMASVMSCONTROLDLG_H__E62EA216_1C28_4531_BE48_C8DB1A3F9DD8__INCLUDED_)
