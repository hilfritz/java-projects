#if !defined(AFX_EAVMSSTATUS_H__CE251730_7C86_4511_BCE3_01F9F88AC37E__INCLUDED_)
#define AFX_EAVMSSTATUS_H__CE251730_7C86_4511_BCE3_01F9F88AC37E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EaVmsStatus.h : header file
//

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
#include "GlobeVar.h"

class CEaVmsStatus : public CControllableDialog  
{
	public:
		virtual ~CEaVmsStatus();
		virtual void DoAction(CString sType, CString sCommand);
	protected:
		CEaVmsStatus(UINT nIdTemplate, CWnd* pParent = NULL);
		void InitDialog();
		void InitPalette();
		bool GetCurrentStatus();
		bool GetCurrentStatus(bool showMsgbox);
		void ShowCurrentStatus();
		void ShowCurrentNoStatus();
		void ShowCurrDim();
		void ShowCurrToggleMode();
		void ShowCurrTravelTime();
		void UpdateVmsCtrl();

		int GetCurrDisplayMode() { return m_stEaVms.iDisplayMode; };
		void SetCurrDisplayMode(int mode) { m_stEaVms.iDisplayMode = mode; }
		int GetCurrToggleMode() { return m_stEaVms.iToggleMode; }
		void SetCurrToggleMode(int mode) { m_stEaVms.iToggleMode = mode; }
		int GetCurrDimMode() { return m_stEaVms.iDimMode; }
		void SetCurrDimMode(int mode) { m_stEaVms.iDimMode = mode; }
		int GetCurrDimLvl() { return m_stEaVms.iDimLvl; }
		void SetCurrDimLvl(int mode) { m_stEaVms.iDimLvl = mode; }

		CString MapPageNo(int pageNo);
	protected:
		//Overrides
		virtual CString GetDefaultVms() = 0;
		virtual void SetButtonToggleUp();
		virtual void SetButtonToggleDown();

	protected:
		CIWErrorLog log;
		CString m_EquipId;
		CGlobeVar::ST_EAVMS m_stEaVms; 
		//Dialog Data
		//{{AFX_DATA(CEaVmsStatus)
		//enum { IDD = IDD_DLG_RVMS_STATUS };
		VmsViewerCtrl m_vmsCtrl;
		CEdit	m_currToggle;
		CButton	m_currTravelTime;
		CEdit	m_currDimLvl;
		CEdit	m_currDimMode;
		CEdit	m_opeStatus;
		CStatic	m_page;
		CButton	m_enable;
		CEdit	m_template;
		CEdit	m_flash;
		CButton m_toggleUp;
		CButton m_toggleDown;
		//}}AFX_DATA

		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CEaVmsStatus)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CEaVmsStatus)
		virtual BOOL OnInitDialog();
		afx_msg virtual void OnPageTgglUp();
		afx_msg virtual void OnPageTgglDown();
		//}}AFX_MSG
		
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EAVMSSTATUS_H__CE251730_7C86_4511_BCE3_01F9F88AC37E__INCLUDED_)
