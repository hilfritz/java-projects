// EmasVmsStatus.h: interface for the CEmasVmsStatus class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_EMASVMSSTATUS_H__9659FADD_03B6_4AF3_AB30_F22E24C94E27__INCLUDED_)
#define AFX_EMASVMSSTATUS_H__9659FADD_03B6_4AF3_AB30_F22E24C94E27__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EmasVmsStatus.h : header file
//

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
#include "GlobeVar.h"

class CEmasVmsStatus : public CControllableDialog  
{
	public:
		virtual ~CEmasVmsStatus();
		virtual void DoAction(CString sType, CString sCommand);
	protected:
		CEmasVmsStatus(UINT nIdTemplate, CWnd* pParent = NULL);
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

		int GetCurrDisplayMode() { return m_stEmasVms.iDisplayMode; };
		void SetCurrDisplayMode(int mode) { m_stEmasVms.iDisplayMode = mode; }
		int GetCurrToggleMode() { return m_stEmasVms.iToggleMode; }
		void SetCurrToggleMode(int mode) { m_stEmasVms.iToggleMode = mode; }
		int GetCurrDimMode() { return m_stEmasVms.iDimMode; }
		void SetCurrDimMode(int mode) { m_stEmasVms.iDimMode = mode; }
		int GetCurrDimLvl() { return m_stEmasVms.iDimLvl; }
		void SetCurrDimLvl(int mode) { m_stEmasVms.iDimLvl = mode; }

		CString MapPageNo(int pageNo);
	protected:
		//Overrides
		virtual CString GetDefaultVms() = 0;
		virtual CString GetDefaultVmsPage() = 0;
		virtual void SetButtonToggleUp();
		virtual void SetButtonToggleDown();
		virtual void SetButtonToggle();

	protected:
		CIWErrorLog log;
		CString m_EquipId;
		CGlobeVar::ST_EMASVMS_Ctrl m_stEmasVms; 
		//Dialog Data
		//{{AFX_DATA(CEmasVmsStatus)
		//enum { IDD = IDD_DLG_RVMS_STATUS };
		VmsViewerCtrl m_vmsCtrl;
		CEdit	m_currToggle;
		CButton	m_currTravelTime;
		CButton m_currTravelTimePage;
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
		//{{AFX_VIRTUAL(CEmasVmsStatus)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CEmasVmsStatus)
		virtual BOOL OnInitDialog();
		afx_msg virtual void OnPageTgglUp();
		afx_msg virtual void OnPageTgglDown();
		//}}AFX_MSG
		
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_EMASVMSSTATUS_H__9659FADD_03B6_4AF3_AB30_F22E24C94E27__INCLUDED_)
