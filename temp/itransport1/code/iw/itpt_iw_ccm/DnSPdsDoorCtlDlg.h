#if !defined(AFX_DNSPDSDOORCTLDLG_H__813E49A1_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_DNSPDSDOORCTLDLG_H__813E49A1_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DnSPdsDoorCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CDnSPdsDoorCtlDlg dialog

class CDnSPdsDoorCtlDlg : public CPMCSDialog
{
// Construction
public:
	CDnSPdsDoorCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_PDO stCurStatus;
	CGlobeVar::ST_PDO stNewStatus;

	CString sSelEquipID;
	CString sSelEquipCmd;

	int ShowCurrentStatus(CGlobeVar::ST_PDO stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_PDO GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CDnSPdsDoorCtlDlg)
	enum { IDD = IDD_DLG_DnS_PDOOR_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDWRes;
	CStatic	m_cCDERes;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurEast;
	CString	m_strCurWest;
	CString	m_strDoorStatus;
	CString	m_sOpeState;
	int		m_nEon;
	int		m_nWon;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDnSPdsDoorCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDnSPdsDoorCtlDlg)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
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

#endif // !defined(AFX_DNSPDSDOORCTLDLG_H__813E49A1_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
