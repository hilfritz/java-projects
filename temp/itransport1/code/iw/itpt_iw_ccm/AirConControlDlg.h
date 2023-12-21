#if !defined(AFX_AIRCONCONTROLDLG_H__40D7798D_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
#define AFX_AIRCONCONTROLDLG_H__40D7798D_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// AirConControlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CAirConControlDlg dialog

class CAirConControlDlg : public CPMCSDialog
{
// Construction
public:
	CAirConControlDlg(CWnd* pParent = NULL);   // standard constructor

	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_AIR stCurStatus;
	CGlobeVar::ST_AIR stNewStatus;

	CString sSelEquipID;
	CString	sSelEquipCmd;

	int ShowCurrentStatus(CGlobeVar::ST_AIR stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_AIR GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CAirConControlDlg)
	enum { IDD = IDD_DLG_ACON_JET_FAN_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDSRes;
	CStatic	m_cCDRRes;
	CButton	m_RTtest;
	CComboBox	m_CtlStart;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurStatus;
	CString	m_strCurRI;
	CString	m_sOpeState;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CAirConControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CAirConControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnCloseupStartStopCtl();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void ClearCurrentStatus();
	bool bPPEdit;
	bool bGisEC;
	bool bTagging;
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_AIRCONCONTROLDLG_H__40D7798D_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
