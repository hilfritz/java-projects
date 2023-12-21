#if !defined(AFX_LIGHTSTUNNELCTLDLG_H__813E4998_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_LIGHTSTUNNELCTLDLG_H__813E4998_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LightSTunnelCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CLightSTunnelCtlDlg dialog

class CLightSTunnelCtlDlg : public CPMCSDialog
{
// Construction
public:
	CLightSTunnelCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_LLS stCurStatus;
	CGlobeVar::ST_LLS stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ST_LLS stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_LLS GetCurrentStatus();


// Dialog Data
	//{{AFX_DATA(CLightSTunnelCtlDlg)
	enum { IDD = IDD_DLG_LIGHT_LINE_STUNNEL_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDLRes;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	int		m_nDisable;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLightSTunnelCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CLightSTunnelCtlDlg)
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
    void SendDefaultDimmingLevel(CString sEquipID); 
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_LIGHTSTUNNELCTLDLG_H__813E4998_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
