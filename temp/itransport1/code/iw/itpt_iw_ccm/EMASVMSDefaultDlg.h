// EMASVMSDefaultDlg.h: interface for the CEMASVMSDefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_EMASVMSDEFAULTDLG_H__3D84A2D9_1A8D_4C98_8A5B_78039ED87A9D__INCLUDED_)
#define AFX_EMASVMSDEFAULTDLG_H__3D84A2D9_1A8D_4C98_8A5B_78039ED87A9D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
using namespace vms;

/////////////////////////////////////////////////////////////////////////////
// CEMASVMSDefaultDlg dialog
// Abstract base dialog for CEMASVMSDefaultDlg and CCVMSDefaultDlg
class CEMASVMSDefaultDlg : public CControllableDialog  
{
	public:
		virtual ~CEMASVMSDefaultDlg();
		virtual void DoAction(CString sType, CString sCommand);

	protected:
		CEMASVMSDefaultDlg(UINT nIdTemplate, CWnd* pParent = NULL);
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

		int GetTemplateType();
		void UpdatePageFromTravelTime(BOOL reloadTemplateList);
		void UpdateDisplayModeControls();
		void ShowWindowTL();
		void ShowWindowTR();
		void ShowWindowBL();
		void ShowWindowBR();
		void ShowCurrentStatus(CString encodedStr);
		void ShowNewStatus();
		CString FormMsgDefault(int dimMode, int dimLevel, int displayMode, int toggleMode, int msgPriority, CString flashing, CString message);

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

		int GetCurrDisplayMode() { return m_stCurrEmasVms.iDisplayMode; };
		void SetCurrDisplayMode(int mode) { m_stCurrEmasVms.iDisplayMode = mode; }

		int GetCurrToggleMode() { return m_stCurrEmasVms.iToggleMode; }
		void SetCurrToggleMode(int mode) { m_stCurrEmasVms.iToggleMode = mode; }

		int GetCurrMessagePriority() const { return m_stCurrEmasVms.iMsgPriority; }
		void SetCurrMessagePriority(int priority) { m_stCurrEmasVms.iMsgPriority = priority; }

		int GetCurrDimMode() { return m_stCurrEmasVms.iDimMode; }
		void SetCurrDimMode(int mode) { m_stCurrEmasVms.iDimMode = mode; }

		int GetCurrDimLvl() { return m_stCurrEmasVms.iDimLvl; }
		void SetCurrDimLvl(int mode) { m_stCurrEmasVms.iDimLvl = mode; }

		int GetNewDisplayMode() { return m_stNewEmasVms.iDisplayMode; }; // 1: Undefined or Blank, 2: Non-hybrid, 3: Hybrid
		void SetNewDisplayMode(int mode) { m_stNewEmasVms.iDisplayMode = mode; }

		int GetNewToggleMode() { return m_stNewEmasVms.iToggleMode; }
		void SetNewToggleMode(int mode) { m_stNewEmasVms.iToggleMode = mode; }

		int GetNewMessagePriority() const { return m_stNewEmasVms.iMsgPriority; }
		void SetNewMessagePriority(int priority) { m_stNewEmasVms.iMsgPriority = priority; }

		int GetNewDimMode() { return m_stNewEmasVms.iDimMode; }
		void SetNewDimMode(int mode) { m_stNewEmasVms.iDimMode = mode; }

		int GetNewDimLvl() { return m_stNewEmasVms.iDimLvl; }
		void SetNewDimLvl(int mode) { m_stNewEmasVms.iDimLvl = mode; }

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
		//{{AFX_DATA(CEMASVMSDefaultDlg)
		CComboBox	m_newToggle;
		CButton	m_newTravelTime;
		CButton m_newTravelTimePage;
		CComboBox	m_newDimLvl;
		CComboBox	m_newDimMode;
		CEdit	m_currDimLvl;
		CEdit	m_currDimMode;
		CEdit	m_currToggle;
		CButton	m_currTravelTime;
		CButton m_currTravelTimePage;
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

		//{{AFX_MSG(CEMASVMSDefaultDlg)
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
		afx_msg virtual void OnNewTravelTimePageChkBox();
		virtual BOOL OnInitDialog();
		//}}AFX_MSG

		DECLARE_MESSAGE_MAP()
	protected:
		virtual CString GetDefaultVms() const = 0;
		virtual CString GetDefaultVmsPage() const = 0;
		virtual void GetTemplateIdList(CStringArray& alist) = 0;
		virtual void GetTemplateList(std::vector<CString> templateIdList, CStringArray& alist) = 0;
		virtual void SetButtonToggled();
		virtual void SetButtonUnToggled();
		virtual short GetToggleDuration() = 0;
		virtual CString GetBlankTemplateName() = 0;
		virtual CString GetDefaultTemplateId(bool hybrid) = 0;
		virtual CString GetEqtType() = 0;
		virtual bool SupportHybrid() = 0;
		short GetToggleDurationByType(CString equipType);
		void InitTemplateList(CComboBox& combo);
		void InitTemplateId(std::vector<CString> templateIdList);
		bool IsBlankTemplate(CString templateId);
		bool IsHybridTravelTimeTemplate(CString templateId);
		CGlobeVar::ST_EMASVMS m_stCurrEmasVms, m_stNewEmasVms; 
		std::vector<CString> hybridTravelTimeTemplate;
		CString blankTemplate;
};

#endif // !defined(AFX_EMASVMSDEFAULTDLG_H__3D84A2D9_1A8D_4C98_8A5B_78039ED87A9D__INCLUDED_)
