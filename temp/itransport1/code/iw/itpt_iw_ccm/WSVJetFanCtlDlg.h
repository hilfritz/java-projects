#if !defined(AFX_WSVJETFANCTLDLG_H__4509DCB6_EE4E_4B2F_AC14_3E1D22EBD00B__INCLUDED_)
#define AFX_WSVJETFANCTLDLG_H__4509DCB6_EE4E_4B2F_AC14_3E1D22EBD00B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVJetFanCtlDlg.h : header file
//
/*------------------WangDa created for WVT version-------------------*/

#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CWSVJetFanCtlDlg dialog

class CWSVJetFanCtlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVJetFanCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::JFN_ST stCurStatus;
	CGlobeVar::JFN_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::JFN_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::JFN_ST GetCurrentStatus();
    bool PassFrequencyStartChecking();
// Dialog Data
	//{{AFX_DATA(CWSVJetFanCtlDlg)
	enum { IDD = IDD_DLG_WVT_VEN_JETFAN_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CStatic	m_cRes3;
	CButton	m_bResMaint;
	CButton	m_bResCont;
	CStatic	m_TagMode;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	CString m_sFreqStart;
	int		m_nMode;
	CString	m_strCurDir;
	CComboBox	m_CtlStart;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWSVJetFanCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVJetFanCtlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnCloseupStartStopCtl();// NOTE: the ClassWizard will add member functions here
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

#endif // !defined(AFX_WSVJETFANCTLDLG_H__4509DCB6_EE4E_4B2F_AC14_3E1D22EBD00B__INCLUDED_)
