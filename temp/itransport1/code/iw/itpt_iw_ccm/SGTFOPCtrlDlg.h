#if !defined(AFX_SGTFOPCTRLDLG_H__6E688442_0F69_48EA_ACC3_56B2D10B1896__INCLUDED_)
#define AFX_SGTFOPCTRLDLG_H__6E688442_0F69_48EA_ACC3_56B2D10B1896__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTFOPCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTFOPCtrlDlg dialog

class CSGTFOPCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTFOPCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::FOP_ST stCurStatus;
	CGlobeVar::FOP_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::FOP_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::FOP_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CSGTFOPCtrlDlg)
	enum { IDD = IDD_DLG_SGT_FOP_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CButton	m_bResMaint;
	CButton	m_bResCont;
	CStatic	m_TagMode;
	CStatic	m_cRes;
	CStatic m_AlarmState;
	CString	m_strCurStatus;
	CString	m_strAlarmState;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTFOPCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTFOPCtrlDlg)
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

#endif // !defined(AFX_SGTFOPCTRLDLG_H__6E688442_0F69_48EA_ACC3_56B2D10B1896__INCLUDED_)
