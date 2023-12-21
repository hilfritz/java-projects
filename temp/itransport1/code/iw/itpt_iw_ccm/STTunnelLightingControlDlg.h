#if !defined(AFX_STTUNNELLIGHTINGCONTROLDLG_H__DF5C4A84_FCB8_433E_BC50_380881971E6E__INCLUDED_)
#define AFX_STTUNNELLIGHTINGCONTROLDLG_H__DF5C4A84_FCB8_433E_BC50_380881971E6E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STTunnelLightingControlDlg.h : header file
//

#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTTunnelLightingControlDlg dialog

class CSTTunnelLightingControlDlg : public CPMCSDialog
{
// Construction
public:
	CSTTunnelLightingControlDlg(CWnd* pParent = NULL);   // standard constructor
    
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::TLS_ST stCurStatus;
	CGlobeVar::TLS_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::TLS_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::TLS_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSTTunnelLightingControlDlg)
	enum { IDD = IDD_DLG_ST_LIGHT_TUNNEL_CTL };
	CStatic	m_cRes1;
	CStatic	m_TagMode;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
    CString	m_sCurStage;
	int		m_nMode;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTTunnelLightingControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTTunnelLightingControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnCloseupStartStopCtl();
		// NOTE: the ClassWizard will add member functions here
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

#endif // !defined(AFX_STTUNNELLIGHTINGCONTROLDLG_H__DF5C4A84_FCB8_433E_BC50_380881971E6E__INCLUDED_)
