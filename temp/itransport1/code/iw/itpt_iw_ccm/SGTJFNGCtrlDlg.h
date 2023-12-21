#if !defined(AFX_SGTJFNGCTRLDLG_H__ACC9FEAF_BDBE_4F08_98F8_5CD85BA1E759__INCLUDED_)
#define AFX_SGTJFNGCTRLDLG_H__ACC9FEAF_BDBE_4F08_98F8_5CD85BA1E759__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTJFNGCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTJFNGCtrlDlg dialog

class CSGTJFNGCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTJFNGCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);

	CGlobeVar::JFN_ST stCurStatus;
	CGlobeVar::JFN_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::JFN_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::JFN_ST GetCurrentStatus();
	void initCombo();
// Dialog Data
	//{{AFX_DATA(CSGTJFNGCtrlDlg)
	enum { IDD = IDD_DLG_SGT_JFNG_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CString	m_strCurDir;
	CString m_strMaintMode;
	CString m_tagging;
	CString m_alarm;
	CStatic	m_sstrCurDir;
	CStatic m_sstrMaintMode;
	CStatic m_stagging;
	CStatic m_salarm;
	CComboBox	m_CtlDir;
	CComboBox	m_Maint;
	int		m_nMode;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTJFNGCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTJFNGCtrlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnEmerMode();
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
	bool CheckLSCControllable();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SGTJFNGCTRLDLG_H__ACC9FEAF_BDBE_4F08_98F8_5CD85BA1E759__INCLUDED_)
