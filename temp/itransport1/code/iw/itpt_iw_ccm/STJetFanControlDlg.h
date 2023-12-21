#if !defined(AFX_STJETFANCONTROLDLG_H__D72F38B4_D35E_4845_AECF_74E9F96BA7FF__INCLUDED_)
#define AFX_STJETFANCONTROLDLG_H__D72F38B4_D35E_4845_AECF_74E9F96BA7FF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STJetFanControlDlg.h : header file
//

#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTJetFanControlDlg dialog

class CSTJetFanControlDlg : public CPMCSDialog
{
// Construction
public:
	CSTJetFanControlDlg(CWnd* pParent = NULL);   // standard constructor
    
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::JFN_ST stCurStatus;
	CGlobeVar::JFN_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::JFN_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::JFN_ST GetCurrentStatus();
    bool PassFrequencyStartChecking();

// Dialog Data
	//{{AFX_DATA(CSTJetFanControlDlg)
	enum { IDD = IDD_DLG_ST_VEN_JETFAN_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CStatic	m_cRes3;
	CButton	m_bResMaint;
	CButton	m_bResCont;
	CStatic	m_TagMode;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	CString m_sFreqStart;
	int		m_nMode;
	CString	m_strCurDir;
	CComboBox	m_CtlStart;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTJetFanControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTJetFanControlDlg)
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

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STJETFANCONTROLDLG_H__D72F38B4_D35E_4845_AECF_74E9F96BA7FF__INCLUDED_)
