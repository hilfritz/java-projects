// TSPStatusDlg.h: interface for the CTSPStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TSPSTATUSDLG_H__C7BBAB4C_5358_44B6_A072_32ACC358EB24__INCLUDED_)
#define AFX_TSPSTATUSDLG_H__C7BBAB4C_5358_44B6_A072_32ACC358EB24__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif

#include "VMSDialog.h"
#include "GlobeVar.h"
#include "ImageArea.h"

class CTSPStatusDlg : public CVMSDialog
{
	public:
		CTSPStatusDlg(CWnd* pParent = NULL);
		~CTSPStatusDlg();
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

		int GetCurrDisplayMode() { return m_stTsp.iDisplayMode; };
		void SetCurrDisplayMode(int mode) { m_stTsp.iDisplayMode = mode; }
		int GetCurrToggleMode() { return m_stTsp.iToggleMode; }
		void SetCurrToggleMode(int mode) { m_stTsp.iToggleMode = mode; }
		int GetCurrDimMode() { return m_stTsp.iDimMode; }
		void SetCurrDimMode(int mode) { m_stTsp.iDimMode = mode; }
		int GetCurrDimLvl() { return m_stTsp.iDimLvl; }
		void SetCurrDimLvl(int mode) { m_stTsp.iDimLvl = mode; }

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
		CGlobeVar::ST_TSP m_stTsp;
		//Dialog Data
		//{{AFX_DATA(CTSPStatus)
		enum { IDD = IDD_DLG_TSP_STATUS };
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
		//{{AFX_VIRTUAL(CTSPStatus)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CTSPStatus)
		virtual BOOL OnInitDialog();
		afx_msg virtual void OnPageTgglUp();
		afx_msg virtual void OnPageTgglDown();
		//}}AFX_MSG
		
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_TSPSTATUSDLG_H__C7BBAB4C_5358_44B6_A072_32ACC358EB24__INCLUDED_)
