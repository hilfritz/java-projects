// PgsVMSDefaultDlg.h: interface for the CPgsVMSDefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PGSVMSDEFAULTDLG_H__0369DC48_8538_4116_90AC_9FF90B5D86A1__INCLUDED_)
#define AFX_PGSVMSDEFAULTDLG_H__0369DC48_8538_4116_90AC_9FF90B5D86A1__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
#include "VmsUtil.h"
using namespace vms;

class CPgsVMSDefaultDlg : public CControllableDialog  
{
	public:
		virtual ~CPgsVMSDefaultDlg();
		virtual void DoAction(CString sType, CString sCommand);

	protected:
		CPgsVMSDefaultDlg(UINT nIdTemplate, CWnd* pParent = NULL);
		void OnPageToggle();

		void InitDialog();
		void InitTL();
		void InitTR();
		void InitBL();
		void InitBR();
		void InitPageToggleCtrl();
		void InitMessageModeCombo();
		void InitDisplayModeCombo();
		void InitDimModeCombo();
		void InitBrightLvlCombo();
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

		void SetCurrentPanel(const CString& encodedStr);
		void SetProposedPanel(const CString& encodedStr);
		void ResetCurrentVms();
		void ResetProposedVms(int mode);

		void SetCurrDimMode();
		void SetCurrBrightLvl();
		void SetCurrMessageMode();
		void SetCurrDisplayMode();
		void SetCurrToggleTime();
		void SetCurrScrollTime();
		void SetCurrSchedule();

		void SetNewDimMode();
		void SetNewBrightLvl();
		void SetNewMessageMode();
		void SetNewDisplayMode();
		void SetNewToggleTime();
		void SetNewScrollTime();
		void SetNewSchedule();

		void ToggleMessageMode(BOOL);

		CString MapPageNo(int pageNo);

		void EnableCurrentPanel(BOOL bEnable);
		void EnableProposedPanel(BOOL bEnable);
		void EnableConfirmCancelClear(BOOL bEnable);

		bool IsValidToggleTime();
		bool IsValidScrollTime();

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
		void SetNewMessageMode(int mode) 
		{ 
			m_stNewPgsVms.iMessageMode = mode; 
			int i;
			switch (mode)
			{
				case MSG_MODE_REVERT:
					for (i = 0; i < 3; ++i)
						m_stNewPgsVms.pages[i].enabled = false;
					break;
				case MSG_MODE_3_PAGES:
					for (i = 0; i < 3; ++i)
						m_stNewPgsVms.pages[i].enabled = true;
					break;
				case MSG_MODE_1_PAGE:
					m_stNewPgsVms.pages[0].enabled = true;
					for ( i = 1; i < 3; ++i)
						m_stNewPgsVms.pages[i].enabled = false;
					break;
			}
		}
		int GetNewDisplayMode() { return m_stNewPgsVms.iDisplayMode; };
		void SetNewDisplayMode(int mode) { m_stNewPgsVms.iDisplayMode = mode; }
		int GetNewToggleTime() { return m_stNewPgsVms.iToggleTime; };
		void SetNewToggleTime(int time) { m_stNewPgsVms.iToggleTime = time; }
		int GetNewScrollTime() { return m_stNewPgsVms.iScrollingTime; };
		void SetNewScrollTime(int time) { m_stNewPgsVms.iScrollingTime = time; }
		int IsNewSchedule() { return m_stNewPgsVms.bSchedule; }
		void SetNewSchedule(bool bSchedule) { m_stNewPgsVms.bSchedule = bSchedule; }
		long GetNewStartTime() { return m_stNewPgsVms.lStartTime; }
		void SetNewStartTime(long startTime) { m_stNewPgsVms.lStartTime = startTime; }
		long GetNewEndTime() { return m_stNewPgsVms.lEndTime; }
		void SetNewEndTime(long endTime) { m_stNewPgsVms.lEndTime = endTime; }

		//Member variables
		VmsViewerCtrl m_vmsCtrlTL;
		VmsViewerCtrl m_vmsCtrlTR;
		VmsViewerCtrl m_vmsCtrlBL;
		VmsViewerCtrl m_vmsCtrlBR;

		CString sMode;
		BOOL bSelected, bToggled;
		enum { NoOfPage = 3 };	

		//Dialog data
		CEdit     m_currMsgMode;
		CEdit     m_currDisplayMode;
		CStatic m_currToggleTimeLbl;
		CStatic m_currScrollTimeLbl;
		CEdit     m_currToggleTime;
		CEdit     m_currScrollTime;
		CEdit     m_currDimMode;
		CEdit     m_currBrightLvl;
		CButton   m_currPageTggl;
		CButton m_currSchedule;
		CStatic m_currStartTime;
		CStatic m_currEndTime;
		CComboBox m_newMsgMode;
		CComboBox m_newDisplayMode;
		CComboBox m_newDimMode;
		CComboBox m_newBrightLvl;
		CStatic m_newToggleTimeLbl;
		CStatic m_newScrollTimeLbl;
		CEdit     m_newToggleTime;
		CEdit     m_newScrollTime;
		CButton   m_newPageTggl;
		CButton m_newSchedule;
		CStatic m_newStartTime;
		CStatic m_newEndTime;
		CButton   m_Confirm;
		CButton   m_Clear;
		CButton   m_Cancel;
		CButton   m_Modify;
		CStatic   m_pageBR;
		CStatic   m_pageBL;
		CStatic   m_pageTR;
		CStatic   m_pageTL;

	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    

		//{{AFX_MSG(CEAVMSDefaultDlg)
		afx_msg virtual void OnModify();
		afx_msg virtual void OnConfirm();
		afx_msg virtual void OnCancel();
		afx_msg virtual void OnClear();
		afx_msg virtual void OnCurPageTggl();
		afx_msg virtual void OnNewPageTggl();
		afx_msg virtual void OnSelchangeMsgMode();
		afx_msg virtual void OnSelchangeDisplayMode();
		afx_msg virtual void OnSelchangeDimMode();
		afx_msg virtual void OnSelchangeBrightLvl();
		afx_msg virtual void OnBLOk();
		afx_msg virtual void OnBROk();
		afx_msg void OnNewSchedule();
		afx_msg void OnNewStartTime();
		afx_msg void OnNewEndTime();
		virtual BOOL OnInitDialog();
		//}}AFX_MSG

		DECLARE_MESSAGE_MAP()

	protected:
		virtual CString GetDefaultVms() const = 0;
		virtual void SetButtonToggled();
		virtual void SetButtonUnToggled();

		CGlobeVar::ST_PGSVMS m_stCurrPgsVms, m_stNewPgsVms; 
};

#endif // !defined(AFX_PGSVMSDEFAULTDLG_H__0369DC48_8538_4116_90AC_9FF90B5D86A1__INCLUDED_)
