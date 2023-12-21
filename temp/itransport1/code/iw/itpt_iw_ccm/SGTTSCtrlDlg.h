#if !defined(AFX_SGTTSCTRLDLG_H__F90EC5D9_D199_49BC_9DB3_FC42C81368D9__INCLUDED_)
#define AFX_SGTTSCTRLDLG_H__F90EC5D9_D199_49BC_9DB3_FC42C81368D9__INCLUDED_
#include "PMCSDialog.h"
#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTTSCtrlDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CSGTTSCtrlDlg dialog

class CSGTTSCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTTSCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	CGlobeVar::TS_ST stCurStatus;
	CGlobeVar::TS_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::TS_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::TS_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CSGTTSCtrlDlg)
	enum { IDD = IDD_DLG_SGT_TS_CTL };
	CString m_strCurAlarm;
	CString	m_strCurState;
	CStatic	m_cTagMode;
	CStatic	m_cDispRes;
	CStatic	m_cDimRes;
	CComboBox m_Ctrl;
	CStatic m_CurBright;
	int		m_nBrightness;

		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTTSCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTTSCtrlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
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

#endif // !defined(AFX_SGTTSCTRLDLG_H__F90EC5D9_D199_49BC_9DB3_FC42C81368D9__INCLUDED_)
