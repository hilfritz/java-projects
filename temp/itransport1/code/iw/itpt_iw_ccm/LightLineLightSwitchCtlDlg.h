#if !defined(AFX_LIGHTLINELIGHTSWITCHCTLDLG_H__813E4999_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_LIGHTLINELIGHTSWITCHCTLDLG_H__813E4999_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LightLineLightSwitchCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CLightLineLightSwitchCtlDlg dialog

class CLightLineLightSwitchCtlDlg : public CPMCSDialog
{
// Construction
public:
	CLightLineLightSwitchCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_LSW stCurStatus;
	CGlobeVar::ST_LSW stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ST_LSW stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);
	CGlobeVar::ST_LSW GetCurrentStatus();
	void EnableButton(BOOL bEnable);
// Dialog Data
	//{{AFX_DATA(CLightLineLightSwitchCtlDlg)
	enum { IDD = IDD_DLG_LIGHT_LINE_LSWITCH_CTL };
	CComboBox	m_CboCtrlMode;
	CButton	m_cStop;
	CButton	m_StaticDimCtrlFrm;
	CStatic	m_TagMode;
	CButton	m_StaticSliderFrm;
	CEdit	m_LightingPercent;
	CStatic	m_StaticPer;
	CStatic	m_cCDLRes;
	CStatic	m_cCDDRes;
	CSliderCtrl	m_ctlSlider;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurLevel;
	CString	m_strNewLevel;
	CString	m_strCurLLD;
	short	m_nPercent;
	CString	m_sOpeState;
	int		m_nStop;
	CString	m_sLLSNName;
	CString	m_sLLSNMode;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLightLineLightSwitchCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CLightLineLightSwitchCtlDlg)
	afx_msg void OnReleasedcaptureSlider1(NMHDR* pNMHDR, LRESULT* pResult);
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	virtual void OnOK();
	afx_msg void OnViewGis();
	afx_msg void OnLineLightingDimmingStart();
	afx_msg void OnLineLightingDimmingStop();
	afx_msg void OnSelchangeCboCtrlMode();
	afx_msg void OnCustomdrawLineLightingDimmingLevel(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void ClearCurrentStatus();
	bool bPPEdit;
	bool bTagging;
	bool bGisEC;
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);

	int	m_iPPControl;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_LIGHTLINELIGHTSWITCHCTLDLG_H__813E4999_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
