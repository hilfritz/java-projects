#if !defined(AFX_SGTRBIWCTRLDLG_H__2494F9A6_0A23_499A_AFE8_357B004988DC__INCLUDED_)
#define AFX_SGTRBIWCTRLDLG_H__2494F9A6_0A23_499A_AFE8_357B004988DC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTRBIWCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTRBIWCtrlDlg dialog

class CSGTRBIWCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTRBIWCtrlDlg(CWnd* pParent = NULL);   // standard constructor

	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::RBBI_ST stCurStatus;
	CGlobeVar::RBBI_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::RBBI_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::RBBI_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CSGTRBIWCtrlDlg)
	enum { IDD = IDD_DLG_SGT_RBIW_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CButton	m_PlayLoop;
	BOOL	m_bPlayLoop;
	CStatic	m_cOpeState;
	CString	m_sOpeState;
	CComboBox	m_RBBIMsg;
	CComboBox	m_Channel;
	int		m_nPlayStop;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTRBIWCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTRBIWCtrlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnPlay();
	afx_msg void OnStop();
	afx_msg void OnLoopCheck();
	afx_msg void OnPreviewRBBI();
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
	void LoadRBBIMessage();
    CArray <CGlobeVar::RBBIMsgStruct_ST, CGlobeVar::RBBIMsgStruct_ST> aRBBIMsg;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SGTRBIWCTRLDLG_H__2494F9A6_0A23_499A_AFE8_357B004988DC__INCLUDED_)
