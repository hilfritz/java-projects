#if !defined(AFX_SGTDSVCTRLDLG_H__7E557DD8_090B_4F6A_B14A_C43F402FFDB3__INCLUDED_)
#define AFX_SGTDSVCTRLDLG_H__7E557DD8_090B_4F6A_B14A_C43F402FFDB3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTDSVCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTDSVCtrlDlg dialog

class CSGTDSVCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTDSVCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::DSV_ST stCurStatus;
	CGlobeVar::DSV_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::DSV_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::DSV_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSGTDSVCtrlDlg)
	enum { IDD = IDD_DLG_SGT_DSV_CTL };
	CStatic	m_TagMode;
	CStatic	m_cRes;
	CString	m_strCurStatus;
	CString	m_strAlarmState;
	int		m_nTurnOn;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTDSVCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTDSVCtrlDlg)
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

#endif // !defined(AFX_SGTDSVCTRLDLG_H__7E557DD8_090B_4F6A_B14A_C43F402FFDB3__INCLUDED_)
