#if !defined(AFX_DRAINAGEMAINSUMP_H__813E499B_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_DRAINAGEMAINSUMP_H__813E499B_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DrainageMainSump.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CDrainageMainSump dialog

class CDrainageMainSump : public CPMCSDialog
{
// Construction
public:
	CDrainageMainSump(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_TMS stCurStatus;
	CGlobeVar::ST_TMS stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;

	int ShowCurrentStatus(CGlobeVar::ST_TMS stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_TMS GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CDrainageMainSump)
	enum { IDD = IDD_DLG_DRAINAGE_TUNNEL_MSUMP_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDDRes;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurStatus;
	CString	m_strCurMode;
	CString	m_strCurMSWL;
	CString	m_strCurSCLSI;
	CString	m_sOpeState;
	int		m_nOFF;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDrainageMainSump)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDrainageMainSump)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnOff();
	afx_msg void OnOn();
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

#endif // !defined(AFX_DRAINAGEMAINSUMP_H__813E499B_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
