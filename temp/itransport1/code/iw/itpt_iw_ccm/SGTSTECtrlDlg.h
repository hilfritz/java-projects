#if !defined(AFX_SGTSTECTRLDLG_H__00B7006B_C467_4A20_B677_5D8197CB4856__INCLUDED_)
#define AFX_SGTSTECTRLDLG_H__00B7006B_C467_4A20_B677_5D8197CB4856__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTSTECtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTSTECtrlDlg dialog

class CSGTSTECtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTSTECtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	CGlobeVar::STE_ST stCurStatus;
	CGlobeVar::STE_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::STE_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::STE_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CSGTSTECtrlDlg)
	enum { IDD = IDD_DLG_SGT_STE_CTL };
	CStatic	m_TagMode;
	CStatic	m_cRes;
	CString	m_strTopStatus;
	CString m_strBottomStatus;
	int		m_nTurnOn;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTSTECtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTSTECtrlDlg)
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

#endif // !defined(AFX_SGTSTECTRLDLG_H__00B7006B_C467_4A20_B677_5D8197CB4856__INCLUDED_)
