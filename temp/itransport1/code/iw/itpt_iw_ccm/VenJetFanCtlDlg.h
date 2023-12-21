#if !defined(AFX_VENJETFANCTLDLG_H__813E4991_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_VENJETFANCTLDLG_H__813E4991_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// VenJetFanCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CVenJetFanCtlDlg dialog

class CVenJetFanCtlDlg : public CPMCSDialog
{
// Construction
public:
	CVenJetFanCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_JFA stCurStatus;
	CGlobeVar::ST_JFA stNewStatus;

	CString sSelEquipID;
	CString sSelEquipCmd;
	
	CGlobeVar::ST_JFA GetCurrentStatus();
	int ShowCurrentStatus(CGlobeVar::ST_JFA stTed);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);

// Dialog Data
	//{{AFX_DATA(CVenJetFanCtlDlg)
	enum { IDD = IDD_DLG_VEN_JETFAN_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDSRes;
	CStatic	m_cCDRRes;
	CButton	m_RTtest;
	CComboBox	m_comboStart;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurStatus;
	CString	m_strCurSTS;
	CString	m_sOpeState;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CVenJetFanCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CVenJetFanCtlDlg)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnCloseupStartStop();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool bPPEdit;
	bool bTagging;
	bool bGisEC;

	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);
	void ClearCurrentStatus();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_VENJETFANCTLDLG_H__813E4991_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
