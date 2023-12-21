#if !defined(AFX_SGTTLSCTRLDLG_H__AA244023_C51D_4B95_AA55_E4D33B3DA47B__INCLUDED_)
#define AFX_SGTTLSCTRLDLG_H__AA244023_C51D_4B95_AA55_E4D33B3DA47B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTTLSCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTTLSCtrlDlg dialog

class CSGTTLSCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTTLSCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::TLC_ST stCurStatus;
	CGlobeVar::TLC_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::TLC_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::TLC_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSGTTLSCtrlDlg)
	enum { IDD = IDD_DLG_SGT_LIGHT_TUNNEL_CTL };
	CStatic	m_cRes1;
	CStatic	m_TagMode;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString m_strCurState;
	CString m_strCurLocal;
	CString	m_sOpeState;
	int		m_nMode;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTTLSCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTTLSCtrlDlg)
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

#endif // !defined(AFX_SGTTLSCTRLDLG_H__AA244023_C51D_4B95_AA55_E4D33B3DA47B__INCLUDED_)
