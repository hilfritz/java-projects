// EAVMSControlDlg.h: interface for the CEAVMSControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_EAVMSCONTROLDLG_H__93E83E8C_2D7F_4258_8723_83449B0DAF1F__INCLUDED_)
#define AFX_EAVMSCONTROLDLG_H__93E83E8C_2D7F_4258_8723_83449B0DAF1F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#pragma warning(disable: 4786) // Visual C++ 6.0 does not support std container very well

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
#include "GlobeVar.h"
#include "IWErrorLog.h"

struct EAMultiDefault
{
	CString eqtid;
	CGlobeVar::ST_EAVMS eavms;
	CString eStr;
};

class CEAVMSControlDlg : public CControllableDialog  
{
	public:
		virtual ~CEAVMSControlDlg();
		virtual void DoAction(CString sType, CString sCommand);
	protected:
		enum EaVmsApplyType { SINGLE_SELECT_NOPP, SINGLE_SELECT_PP,
			MULTIPLE_SELECT_NOPP, MULTIPLE_SELECT_PP, VIEW_EDIT_PP_MSG,
			VIEW_EDIT_PP_DIM, VIEW_PP_MSG_ONLY, VIEW_PP_DIM_ONLY, SINGLE_SELECT_FROM_GIS };
		enum AddCmdType { ADD_CMD_ALL, ADD_CMD_MSG, ADD_CMD_DIM };
		enum { NONE, LEFT_CTRL, RIGHT_CTRL };
		enum { NoOfPage = 3 };	

		CEAVMSControlDlg(UINT nIdTemplate, CWnd* pParent = NULL);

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

		void UpdateTL();
		void UpdateTR();
		void UpdateBL();
		void UpdateBR();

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
		void SetNewToggleMode();
		void SetNewTravelTime();
		CString SetNewEADefaultVMS(CString EquipmentID);
		CString MapPageNo(int pageNo);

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
		void AddToCmdList(AddCmdType cmdType);
		void AddToMultipleCmdList(AddCmdType cmdType);
		void SetOpeStatus(CString opeStatus);

		int GetCurrDisplayMode() const { return m_stCurrEaVms.iDisplayMode; }
		void SetCurrDisplayMode(int mode) { m_stCurrEaVms.iDisplayMode = mode; }

		int GetCurrToggleMode() const { return m_stCurrEaVms.iToggleMode; }
		void SetCurrToggleMode(int mode) { m_stCurrEaVms.iToggleMode = mode; }

		int GetCurrDimMode() const { return m_stCurrEaVms.iDimMode; }
		void SetCurrDimMode(int mode) { m_stCurrEaVms.iDimMode = mode; }

		int GetCurrDimLvl() const { return m_stCurrEaVms.iDimLvl; }
		void SetCurrDimLvl(int mode) { m_stCurrEaVms.iDimLvl = mode; }

		int GetNewDisplayMode() const { return m_stNewEaVms.iDisplayMode; }
		void SetNewDisplayMode(int mode) { m_stNewEaVms.iDisplayMode = mode; }

		int GetNewToggleMode() const { return m_stNewEaVms.iToggleMode; }
		void SetNewToggleMode(int mode) { m_stNewEaVms.iToggleMode = mode; }

		int GetNewDimMode() const { return m_stNewEaVms.iDimMode; }
		void SetNewDimMode(int mode) { m_stNewEaVms.iDimMode = mode; }

		int GetNewDimLvl() const { return m_stNewEaVms.iDimLvl; }
		void SetNewDimLvl(int mode) { m_stNewEaVms.iDimLvl = mode; }
	protected:
		bool IsFlashValid() const;
		bool IsDisplayModeValid() const;
		bool IsBlankTemplateValid() const;
		bool IsEqtInMultiDefaultList(CString equipID);
	protected:
		// Overrides
		virtual CString GetDefaultVms() = 0;
		virtual void SetButtonToggled();
		virtual void SetButtonUnToggled();
	protected:
		CString m_EquipId;
		int m_focusedCtrl;
		EaVmsApplyType nApplyBehavior;
		CGlobeVar::ST_EAVMS m_stCurrEaVms, m_stNewEaVms; 
		bool bToggled;
		bool bMutipleEqt;
		bool bImplementMultiDefault;
		CString m_MultipleEqt;
		std::vector<EAMultiDefault> m_MultiDefault;
		std::vector<CString> m_MultiEquip;
		std::vector<CString> FailedEqt;
		CIWErrorLog log;
		CMutex m_mutex;
	protected:
		// Dialog Data
		//{{AFX_DATA(CEAVMSControlDlg)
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
		CEdit	m_currToggle;
		CStatic	m_currToggleLbl;
		CButton	m_currTravelTime;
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
		CEdit	m_ctlStatus;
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

		//{{AFX_MSG(CEAVMSControlDlg)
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
		afx_msg virtual void OnSelchangeDimMode();
		afx_msg virtual void OnSelchangeDimLvl();
		afx_msg virtual void OnSelchangeToggle();
		afx_msg virtual void OnSelchangeLFlash();
		afx_msg virtual void OnSelchangeRFlash();
		afx_msg void OnTimer(UINT nIDEvent);
		//}}AFX_MSG
		
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_EAVMSCONTROLDLG_H__93E83E8C_2D7F_4258_8723_83449B0DAF1F__INCLUDED_)
