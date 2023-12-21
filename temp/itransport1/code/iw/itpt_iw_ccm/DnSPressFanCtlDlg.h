#if !defined(AFX_DNSPRESSFANCTLDLG_H__813E49A2_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_DNSPRESSFANCTLDLG_H__813E49A2_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DnSPressFanCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CDnSPressFanCtlDlg dialog

class CDnSPressFanCtlDlg : public CPMCSDialog
{
// Construction
public:
	void ClearCurrentStatus();
	CDnSPressFanCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_PFA stCurStatus;
	CGlobeVar::ST_PFA stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ST_PFA stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);
	CGlobeVar::ST_PFA GetCurrentStatus();

	// Dialog Data
	//{{AFX_DATA(CDnSPressFanCtlDlg)
	enum { IDD = IDD_DLG_DnS_PRESS_FAN_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDSRes;
	CStatic	m_cCDRRes;
	CButton	m_RTtest;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	int		m_nStop;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDnSPressFanCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDnSPressFanCtlDlg)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnStop();
	afx_msg void OnStart();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool bPPEdit;
	bool bTagging;
	bool bGisEC;
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DNSPRESSFANCTLDLG_H__813E49A2_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
