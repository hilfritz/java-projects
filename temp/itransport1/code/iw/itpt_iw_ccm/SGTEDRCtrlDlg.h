#if !defined(AFX_SGTEDRCTRLDLG_H__0076C611_EB91_44C9_A88D_8FD6CB936618__INCLUDED_)
#define AFX_SGTEDRCTRLDLG_H__0076C611_EB91_44C9_A88D_8FD6CB936618__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTEDRCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTEDRCtrlDlg dialog

class CSGTEDRCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTEDRCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);	
	CGlobeVar::EDR_ST stCurStatus;
	CGlobeVar::EDR_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::EDR_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::EDR_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSGTEDRCtrlDlg)
	enum { IDD = IDD_DLG_SGT_EDR_CTL };
	CStatic	m_cRes1;
	CStatic m_cRes2;
	CButton m_unlock;
	CStatic	m_TagMode;
	CString	m_strCurStatus;
	CString	m_strCurAlarm;
	CString m_strLockStatus;
	int		m_nTurnOn;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTEDRCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTEDRCtrlDlg)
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

#endif // !defined(AFX_SGTEDRCTRLDLG_H__0076C611_EB91_44C9_A88D_8FD6CB936618__INCLUDED_)
