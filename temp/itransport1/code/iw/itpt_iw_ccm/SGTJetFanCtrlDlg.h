#if !defined(AFX_SGTJETFANCTRLDLG_H__98E1FABB_5E3C_41FB_B210_5A1C7622D970__INCLUDED_)
#define AFX_SGTJETFANCTRLDLG_H__98E1FABB_5E3C_41FB_B210_5A1C7622D970__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTJetFanCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTJetFanCtrlDlg dialog

class CSGTJetFanCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTJetFanCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::JFN_ST stCurStatus;
	CGlobeVar::JFN_ST stNewStatus;
	CGlobeVar::JFN_ST stJFNGCurStatus;
	CGlobeVar::LSC_ST stLSCCurStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::JFN_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::JFN_ST GetCurrentStatus();
    bool PassFrequencyStopChecking();
// Dialog Data
	//{{AFX_DATA(CSGTJetFanCtrlDlg)
	enum { IDD = IDD_DLG_SGT_VEN_JETFAN_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CStatic	m_cRes3;
	CButton	m_bResMaint;
	CButton	m_bResCont;
	CStatic	m_TagMode;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	CString m_sFreqStop;
	int		m_nMode;
	CString	m_strCurDir;
	CString m_strFanMode;
	CComboBox	m_CtlStart;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTJetFanCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTJetFanCtrlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnCloseupStartStopCtl();
	afx_msg void OnEditchangeStartStopCtl();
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
	bool CheckLSCControllable();
	bool CheckJFNGMaintState();
	CString GetJFNGEquipID(CString JFNEquipID);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SGTJETFANCTRLDLG_H__98E1FABB_5E3C_41FB_B210_5A1C7622D970__INCLUDED_)
