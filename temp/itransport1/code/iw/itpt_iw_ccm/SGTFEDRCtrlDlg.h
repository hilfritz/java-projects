#if !defined(AFX_SGTFEDRCTRLDLG_H__FC2B5278_9A6B_4184_8036_698D90346E0B__INCLUDED_)
#define AFX_SGTFEDRCTRLDLG_H__FC2B5278_9A6B_4184_8036_698D90346E0B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTFEDRCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTFEDRCtrlDlg dialog

class CSGTFEDRCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTFEDRCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);	
	CGlobeVar::DOR_ST stCurStatus;
	CGlobeVar::DOR_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::DOR_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::DOR_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CSGTFEDRCtrlDlg)
	enum { IDD = IDD_DLG_SGT_FEDR_CTL };
	CStatic	m_cRes;
	CStatic	m_TagMode;
	CString	m_strCurStatus;
	CString	m_strCurAlarm;
	int		m_nTurnOn;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTFEDRCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTFEDRCtrlDlg)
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

#endif // !defined(AFX_SGTFEDRCTRLDLG_H__FC2B5278_9A6B_4184_8036_698D90346E0B__INCLUDED_)
