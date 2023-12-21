#if !defined(AFX_STCOLORVMSCTLDLG_H__BE7000C1_2E4B_4FE4_AF7C_841F225D95C2__INCLUDED_)
#define AFX_STCOLORVMSCTLDLG_H__BE7000C1_2E4B_4FE4_AF7C_841F225D95C2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STColorVMSCtlDlg.h : header file
//

#pragma warning(disable: 4786) // Visual C++ 6.0 does not support std container very well

#include "VmsViewerCtrl.h"
#include "VmsLibDlg.h"
#include "ControllableDialog.h"
#include "GlobeVar.h"
#include "IWErrorLog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTColorVMSCtlDlg dialog

class CSTColorVMSCtlDlg : public CControllableDialog
{
// Construction
public:
	CSTColorVMSCtlDlg(CWnd* pParent = NULL);   // standard constructor
	~CSTColorVMSCtlDlg();

	void DoAction(CString sType, CString sCommand);
	void ShowCurrentStatus();
	void ShowNewStatus();	
	
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	
	BOOL GetCurrentStatus();
	void GetDefaultVMSColor();

	void ParsePPViewEditCommand(CString  sCommand, CString& cmdType);
	void DisplayResult( CString sCommand);
	void SetAlarmStatus(CString status);
	void SetCurBrightness(long level);
	
	CGlobeVar::ST_COLORVMS_PAGE stCurStatus;
	CGlobeVar::ST_COLORVMS_PAGE stNewStatus;
    CGlobeVar::ST_COLORVMS_PAGE stBlankStatus;

    CGlobeVar::ST_COLORVMS stCurColorVMS;
	CGlobeVar::ST_COLORVMS stNewColorVMS;
	
    CArray < CGlobeVar::ST_COLORVMS_PAGE, CGlobeVar::ST_COLORVMS_PAGE > aCurStatus;
    CArray < CGlobeVar::ST_COLORVMS_PAGE, CGlobeVar::ST_COLORVMS_PAGE > aNewStatus;

	void GetCurrentPage(CGlobeVar::ST_COLORVMS stColorVMS);
	void GetNewPage(CGlobeVar::ST_T_COLORVMS stColorVMS);
	CGlobeVar::ST_T_COLORVMS GetStringStatus(CString sMsg);


	void ClearCurStatus(int size);
	void ClearNewStatus(int size); 
	CString GetMessageCommand();

protected:
	enum STColorVmsApplyType { SINGLE_SELECT_NOPP, SINGLE_SELECT_PP,
		MULTIPLE_SELECT_NOPP, MULTIPLE_SELECT_PP, VIEW_EDIT_PP_MSG,
			VIEW_EDIT_PP_DIM, VIEW_PP_MSG_ONLY, VIEW_PP_DIM_ONLY, SINGLE_SELECT_FROM_GIS };
	enum AddCmdType { ADD_CMD_ALL, ADD_CMD_MSG, ADD_CMD_DIM };

	CIWErrorLog log;
	STColorVmsApplyType nApplyBehavior;
	CString m_EquipId;
	CString sMode;
	int m_mode;
	CString m_EVMSDefaultColor;
	CString m_AVMSDefaultColor;

	CString m_PPBrightness;

	void InitDialog();
	void InitDimCtrl();
	void InitPalette(CString defaultColor);
	void EnableButtons(BOOL bEnable);
	void ShowButtons(BOOL bShow);
	void ShowBrightnessCtrl(BOOL bShow);
	void ShowWindowTL(BOOL bShow);
	void ShowWindowBL(BOOL bShow);
	void ShowCurrentNoStatus();
	
	void ResetVMS();
	void ResetCurrentVms();
	void ResetProposedVms();
	void EnableCurrentPanel(BOOL bEnable);
	void EnableProposedPanel(BOOL bEnable);
	void ShowErrorDialog(CString message);

	void SetCurrentPanel(CString encodedStr);
	void SetProposedPanel(CString encodedStr);

	void SendCmdMsg();
	void SendCmdDim();
	void AddCmdMsg();
	void AddCmdDim();
	void AddToCmdList(AddCmdType cmdType);
	CString GetBrightnessCode(CComboBox& combo);

	CString GetDefaultVmsPage();

// Dialog Data
	//{{AFX_DATA(CSTColorVMSCtlDlg)
	enum { IDD = IDD_DLG_ST_COLOR_VMS_CTL };
	CStatic	m_cOpeState;
	VmsViewerCtrl m_vmsCtrlCur;
	VmsViewerCtrl m_vmsCtrlNew;
	CComboBox	m_newBrightness;
	CButton	m_ViewGis;
	CButton	m_Default;
	CButton	m_Clear;
	CButton	m_Apply;
	CButton	m_Lib;
	CStatic	m_flashLabelCur;
	CStatic	m_flashLabelNew;
	CStatic m_brightnessLabelCur;
	CString	m_sOpeState;
	CEdit	m_cddCtlStatus;
	CEdit	m_cdlCtlStatus;
	int		m_nBrightness;
	int		m_iCurPage;
	int		m_iNewPage;
	CSpinButtonCtrl m_spin;
	CSpinButtonCtrl m_spinNew;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTColorVMSCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTColorVMSCtlDlg)
	afx_msg void OnApply();
	afx_msg void OnVmsLib();
	virtual BOOL OnInitDialog();
	afx_msg void OnDefault();
	afx_msg void OnViewGis();
	afx_msg void OnClear();
	afx_msg void OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar);
	afx_msg void OnTimer(UINT nIDEvent);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STCOLORVMSCTLDLG_H__BE7000C1_2E4B_4FE4_AF7C_841F225D95C2__INCLUDED_)
