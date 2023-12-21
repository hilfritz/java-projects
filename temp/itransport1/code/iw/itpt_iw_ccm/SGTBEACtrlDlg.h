#if !defined(AFX_SGTBEACTRLDLG_H__6E3BCD3F_E72F_45BB_8ED4_0774B6F98823__INCLUDED_)
#define AFX_SGTBEACTRLDLG_H__6E3BCD3F_E72F_45BB_8ED4_0774B6F98823__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTBEACtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTBEACtrlDlg dialog

class CSGTBEACtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTBEACtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	CGlobeVar::BEA_ST stCurStatus;
	CGlobeVar::BEA_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::BEA_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::BEA_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CSGTBEACtrlDlg)
	enum { IDD = IDD_DLG_SGT_LIGHT_BEACON_CTL };
	CStatic	m_TagMode;
	CStatic	m_cRes;
	CString	m_strCurStatus;
	int		m_nTurnOn;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTBEACtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTBEACtrlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnTurnOn();
	afx_msg void OnTurnOff();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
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

#endif // !defined(AFX_SGTBEACTRLDLG_H__6E3BCD3F_E72F_45BB_8ED4_0774B6F98823__INCLUDED_)
