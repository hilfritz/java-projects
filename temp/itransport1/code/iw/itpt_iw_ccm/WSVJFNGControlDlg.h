#if !defined(AFX_WSVJFNGCONTROLDLG_H__57A27109_3553_4468_AA4F_248331ED1A25__INCLUDED_)
#define AFX_WSVJFNGCONTROLDLG_H__57A27109_3553_4468_AA4F_248331ED1A25__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVJFNGControlDlg.h : header file
/*---------WangDa created for WVT version-------------*/
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CWSVJFNGControlDlg dialog

class CWSVJFNGControlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVJFNGControlDlg(CWnd* pParent = NULL);   // standard constructor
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
	//{{AFX_DATA(CWSVJFNGControlDlg)
	enum { IDD = IDD_DLG_WVT_JFNG_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CString	m_strCurMode;
	CString m_strSuggestedMode;
	CString	m_strCurDir;
	CString m_strMaintMode;
	CString m_tagging;
	CString m_alarm;
	CStatic	m_sstrCurMode;
	CStatic m_sstrSuggestedMode;
	CStatic	m_sstrCurDir;
	CStatic m_sstrMaintMode;
	CStatic m_stagging;
	CStatic m_salarm;
	CComboBox	m_Ventilation;
	CComboBox	m_CtlDir;
	CComboBox	m_Maint;
	int		m_nMode;

		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWSVJFNGControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVJFNGControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnEmerMode();
	afx_msg void OnVenMode();// NOTE: the ClassWizard will add member functions here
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

#endif // !defined(AFX_WSVJFNGCONTROLDLG_H__57A27109_3553_4468_AA4F_248331ED1A25__INCLUDED_)
