#if !defined(AFX_SGTCALCTRLDLG_H__8D8BBFEF_EF3F_4FF8_9035_CD4B037CEB25__INCLUDED_)
#define AFX_SGTCALCTRLDLG_H__8D8BBFEF_EF3F_4FF8_9035_CD4B037CEB25__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTCALCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTCALCtrlDlg dialog

class CSGTCALCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTCALCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	CGlobeVar::CAL_ST stCurStatus;
	CGlobeVar::CAL_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::CAL_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::CAL_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSGTCALCtrlDlg)
	enum { IDD = IDD_DLG_SGT_CAL_CTL };
	CStatic	m_cRes;
	CComboBox m_calendar;
	CString	  m_strCalState;	
	CStatic	m_TagMode;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTCALCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTCALCtrlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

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

#endif // !defined(AFX_SGTCALCTRLDLG_H__8D8BBFEF_EF3F_4FF8_9035_CD4B037CEB25__INCLUDED_)
