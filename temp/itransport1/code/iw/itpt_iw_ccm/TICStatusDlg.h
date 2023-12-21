// TICStatusDlg.h: interface for the CTICStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TICSTATUSDLG_H__41049ECF_7242_4732_A47E_29930C801BE8__INCLUDED_)
#define AFX_TICSTATUSDLG_H__41049ECF_7242_4732_A47E_29930C801BE8__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif

#include "VMSDialog.h"
#include "GlobeVar.h"
#include "ImageArea.h"

class CTICStatusDlg : public CVMSDialog
{
	public:
		CTICStatusDlg(CWnd* pParent = NULL);
		~CTICStatusDlg();
		void DoAction(CString sType, CString sCommand);
	protected:
		void InitDialog();
		void InitIcon();
		void ResetIcon();
		bool GetCurrentStatus();
		bool GetCurrentStatus(bool showMsgbox);
		void ShowCurrentStatus();
		void ShowCurrentNoStatus();
		void ShowCurrDim();
		void ShowCurrToggleMode();
		void UpdateVmsPage();
		CString GetPctgmName(unsigned short rCode);

		int GetCurrDisplayMode() { return m_stTic.iDisplayMode; };
		void SetCurrDisplayMode(int mode) { m_stTic.iDisplayMode = mode; }
		int GetCurrToggleMode() { return m_stTic.iToggleMode; }
		void SetCurrToggleMode(int mode) { m_stTic.iToggleMode = mode; }
		int GetCurrDimMode() { return m_stTic.iDimMode; }
		void SetCurrDimMode(int mode) { m_stTic.iDimMode = mode; }
		int GetCurrDimLvl() { return m_stTic.iDimLvl; }
		void SetCurrDimLvl(int mode) { m_stTic.iDimLvl = mode; }

		CString MapPageNo(int index);
		CString GetDefaultVms();
		void SetButtonToggleUp();
		void SetButtonToggleDown();
		void SetButtonToggle();

	protected:
		int iCurPageIndex;
		int iBlankTemplateId;
		int iImageTemplateId;
		CString m_EquipId;
		CGlobeVar::ST_TIC m_stTic;
		//Dialog Data
		//{{AFX_DATA(CTICStatus)
		enum { IDD = IDD_DLG_TIC_STATUS };
		CImageArea m_vmsIcon;
		CEdit	m_currToggle;
		CEdit	m_currDimLvl;
		CEdit	m_currDimMode;
		CEdit	m_opeStatus;
		CStatic	m_page;
		CButton	m_enable;
		CButton	m_blank;
		CButton	m_flash;
		CButton m_toggleUp;
		CButton m_toggleDown;
		//}}AFX_DATA

		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CTICStatus)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CTICStatus)
		virtual BOOL OnInitDialog();
		afx_msg virtual void OnPageTgglUp();
		afx_msg virtual void OnPageTgglDown();
		//}}AFX_MSG
		
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_TICSTATUSDLG_H__41049ECF_7242_4732_A47E_29930C801BE8__INCLUDED_)
