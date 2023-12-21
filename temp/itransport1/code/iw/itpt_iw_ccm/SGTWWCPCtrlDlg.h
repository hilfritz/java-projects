#if !defined(AFX_SGTWWCPCTRLDLG_H__72431719_DEE9_46D5_98B9_AA946206DA9B__INCLUDED_)
#define AFX_SGTWWCPCTRLDLG_H__72431719_DEE9_46D5_98B9_AA946206DA9B__INCLUDED_
#include "PMCSDialog.h"
#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTWWCPCtrlDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CSGTWWCPCtrlDlg dialog

class CSGTWWCPCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTWWCPCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::WWCP_ST stCurStatus;
	CGlobeVar::WWCP_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::WWCP_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::WWCP_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CSGTWWCPCtrlDlg)
	enum { IDD = IDD_DLG_SGT_WWCP_CTL };
	CString m_strCurAlarm;
	CButton m_stop;
	CStatic m_cTagMode;
	CStatic m_cRes1;
	CStatic m_cRes2;
	CString m_strMode;
	CString m_strManualStatus;
	int		m_nTurnOn;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTWWCPCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTWWCPCtrlDlg)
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

#endif // !defined(AFX_SGTWWCPCTRLDLG_H__72431719_DEE9_46D5_98B9_AA946206DA9B__INCLUDED_)
