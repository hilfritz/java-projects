#if !defined(AFX_DRAINAGEMAINPUMP_H__813E499A_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_DRAINAGEMAINPUMP_H__813E499A_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DrainageMainPump.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CDrainageMainPump dialog

class CDrainageMainPump : public CPMCSDialog
{
// Construction
public:
	CDrainageMainPump(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_TMP stCurStatus;
	CGlobeVar::ST_TMP stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;

	int ShowCurrentStatus(CGlobeVar::ST_TMP stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_TMP GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CDrainageMainPump)
	enum { IDD = IDD_DLG_DRAINAGE_TUNNEL_MPUMP_CTL };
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
	//{{AFX_VIRTUAL(CDrainageMainPump)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDrainageMainPump)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnStop();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void ClearCurrentStatus();
	bool bPPEdit;
	bool bTagging;
	bool bGisEC;
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DRAINAGEMAINPUMP_H__813E499A_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
