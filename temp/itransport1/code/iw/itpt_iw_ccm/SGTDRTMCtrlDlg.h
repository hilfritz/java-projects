#if !defined(AFX_SGTDRTMCTRLDLG_H__8E9528E1_DAF4_4D23_A843_12C5956D338F__INCLUDED_)
#define AFX_SGTDRTMCTRLDLG_H__8E9528E1_DAF4_4D23_A843_12C5956D338F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTDRTMCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTDRTMCtrlDlg dialog

class CSGTDRTMCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTDRTMCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	CGlobeVar::OTHERS_ST stCurStatus;
	CGlobeVar::OTHERS_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::OTHERS_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::OTHERS_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSGTDRTMCtrlDlg)
	enum { IDD = IDD_DLG_SGT_DRTM_CTL };
	CStatic	m_cRes;
	CComboBox m_timer;
	CStatic	m_TagMode;
	CString	m_strCurAlarm;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTDRTMCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTDRTMCtrlDlg)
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

#endif // !defined(AFX_SGTDRTMCTRLDLG_H__8E9528E1_DAF4_4D23_A843_12C5956D338F__INCLUDED_)
