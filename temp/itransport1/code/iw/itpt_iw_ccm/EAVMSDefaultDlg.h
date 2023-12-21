// EAVMSDefaultDlg.h: interface for the CEAVMSDefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_EAVMSDEFAULTDLG_H__7EDFFD87_9A86_4280_A4CC_3C87E8BA19A4__INCLUDED_)
#define AFX_EAVMSDEFAULTDLG_H__7EDFFD87_9A86_4280_A4CC_3C87E8BA19A4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
using namespace vms;

/////////////////////////////////////////////////////////////////////////////
// Copyright 2010 Steria Asia Pte Ltd
// Author Dinh Khac Thanh
//
// CEAVMSDefaultDlg dialog
// Abstract base dialog for CRVMSDefaultDlg and CCVMSDefaultDlg
class CEAVMSDefaultDlg : public CControllableDialog  
{
	public:
		virtual ~CEAVMSDefaultDlg();
		virtual void DoAction(CString sType, CString sCommand);

	protected:
		CEAVMSDefaultDlg(UINT nIdTemplate, CWnd* pParent = NULL);
		void OnPageToggle();

		void InitDialog();
		void InitTL();
		void InitTR();
		void InitBL();
		void InitBR();
		void InitDimCtrl();
		void InitToggleCtrl();
		void InitFlashCtrl();
		void InitPageToggleCtrl();
		void InitPalette();

		void UpdateTL();
		void UpdateTR();
		void UpdateBL();
		void UpdateBR();

		void ShowWindowTL();
		void ShowWindowTR();
		void ShowWindowBL();
		void ShowWindowBR();
		void ShowCurrentStatus(CString encodedStr);
		void ShowNewStatus();

		void SetCurrDim();
		void SetCurrToggleMode();
		void SetCurrTravelTime();
		void SetNewDim();
		void SetNewToggleMode();
		void SetNewTravelTime();
		void ResetNewDim();
		void ResetNewToggleMode();
		void ResetNewTravelTime();
		void SetCurrentPanel(const CString& encodedStr);
		void SetProposedPanel(const CString& encodedStr);
		void ResetCurrentVms();
		void ResetProposedVms(int mode);

		CString MapPageNo(int pageNo);

		void EnableCurrentPanel(BOOL bEnable);
		void EnableProposedPanel(BOOL bEnable);
		void EnableConfirmCancelClear(BOOL bEnable);
		BOOL IsReadyToEnable(int pageNo);
		BOOL IsReadyToDisable(int pageNo);

		int GetCurrDisplayMode() { return m_stCurrEaVms.iDisplayMode; };
		void SetCurrDisplayMode(int mode) { m_stCurrEaVms.iDisplayMode = mode; }

		int GetCurrToggleMode() { return m_stCurrEaVms.iToggleMode; }
		void SetCurrToggleMode(int mode) { m_stCurrEaVms.iToggleMode = mode; }

		int GetCurrDimMode() { return m_stCurrEaVms.iDimMode; }
		void SetCurrDimMode(int mode) { m_stCurrEaVms.iDimMode = mode; }

		int GetCurrDimLvl() { return m_stCurrEaVms.iDimLvl; }
		void SetCurrDimLvl(int mode) { m_stCurrEaVms.iDimLvl = mode; }

		int GetNewDisplayMode() { return m_stNewEaVms.iDisplayMode; };
		void SetNewDisplayMode(int mode) { m_stNewEaVms.iDisplayMode = mode; }

		int GetNewToggleMode() { return m_stNewEaVms.iToggleMode; }
		void SetNewToggleMode(int mode) { m_stNewEaVms.iToggleMode = mode; }

		int GetNewDimMode() { return m_stNewEaVms.iDimMode; }
		void SetNewDimMode(int mode) { m_stNewEaVms.iDimMode = mode; }

		int GetNewDimLvl() { return m_stNewEaVms.iDimLvl; }
		void SetNewDimLvl(int mode) { m_stNewEaVms.iDimLvl = mode; }

		//Member variables
		VmsViewerCtrl m_vmsCtrlTL;
		VmsViewerCtrl m_vmsCtrlTR;
		VmsViewerCtrl m_vmsCtrlBL;
		VmsViewerCtrl m_vmsCtrlBR;

		CString sMode;
		CString m_EquipId, m_equipCmd, m_dimMode, m_dimLvl, m_displayMode,
				m_toggleMode;
		BOOL bSelected, bToggled;
		enum { NoOfPage = 3 };	

		// Dialog Data
		//{{AFX_DATA(CRVMSDefaultDlg)
		CComboBox	m_newToggle;
		CButton	m_newTravelTime;
		CComboBox	m_newDimLvl;
		CComboBox	m_newDimMode;
		CEdit	m_currDimLvl;
		CEdit	m_currDimMode;
		CEdit	m_currToggle;
		CButton	m_currTravelTime;
		CComboBox	m_flashBR;
		CComboBox	m_flashBL;
		CComboBox	m_templateBR;
		CComboBox	m_templateBL;
		CStatic	m_templateLabelTR;
		CStatic	m_templateLabelBR;
		CStatic	m_pageBR;
		CStatic	m_pageBL;
		CStatic	m_pageTR;
		CStatic	m_pageTL;
		CStatic	m_flashLabelTR;
		CStatic	m_flashLabelTL;
		CStatic	m_flashLabelBR;
		CStatic	m_flashLableBL;
		CButton	m_enableTR;
		CButton	m_enableTL;
		CButton	m_enableBR;
		CButton	m_enableBL;
		CEdit	m_templateTR;
		CEdit	m_templateTL;
		CButton	m_newPageTggl;
		CEdit	m_flashTR;
		CEdit	m_flashTL;
		CButton	m_currPageTggl;
		CButton	m_Confirm;
		CButton	m_Clear;
		CButton	m_Cancel;
		CButton	m_Modify;
		//}}AFX_DATA

		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support

		//{{AFX_MSG(CEAVMSDefaultDlg)
		afx_msg virtual void OnModify();
		afx_msg virtual void OnConfirm();
		afx_msg virtual void OnCancel();
		afx_msg virtual void OnClear();
		afx_msg virtual void OnEnableBL();
		afx_msg virtual void OnEnableBR();
		afx_msg virtual void OnCurPageTggl();
		afx_msg virtual void OnNewPageTggl();
		afx_msg virtual void OnBLOk();
		afx_msg virtual void OnBROk();
		afx_msg virtual void OnSelchangeTemplateBL();
		afx_msg virtual void OnSelchangeTemplateBR();
		afx_msg virtual void OnSelchangeFlashBL();
		afx_msg virtual void OnSelchangeFlashBR();
		afx_msg virtual void OnSelchangeDimMode();
		afx_msg virtual void OnSelchangeDimLvl();
		afx_msg virtual void OnSelchangeToggleCombo();
		afx_msg virtual void OnNewTravelTimeChkBox();
		virtual BOOL OnInitDialog();
		//}}AFX_MSG

		DECLARE_MESSAGE_MAP()
	protected:
			virtual CString GetDefaultVms() const = 0;
			virtual void InitTemplateList(CComboBox& combo, bool showBlank) = 0;
			virtual void SetButtonToggled();
			virtual void SetButtonUnToggled();
			virtual CString GetBlankTemplateName() = 0;

			CGlobeVar::ST_EAVMS m_stCurrEaVms, m_stNewEaVms; 
};

#endif // !defined(AFX_EAVMSDEFAULTDLG_H__7EDFFD87_9A86_4280_A4CC_3C87E8BA19A4__INCLUDED_)
