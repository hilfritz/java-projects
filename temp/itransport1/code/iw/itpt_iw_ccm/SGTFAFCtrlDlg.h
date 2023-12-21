#if !defined(AFX_SGTFAFCTRLDLG_H__BDC3C331_2494_4F23_BC02_6595DA2A3F0F__INCLUDED_)
#define AFX_SGTFAFCTRLDLG_H__BDC3C331_2494_4F23_BC02_6595DA2A3F0F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTFAFCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTFAFCtrlDlg dialog

class CSGTFAFCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTFAFCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::FAF_ST stCurStatus;
	CGlobeVar::FAF_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::FAF_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::FAF_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSGTFAFCtrlDlg)
	enum { IDD = IDD_DLG_SGT_FAF_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CStatic m_cRes3;
	CButton	m_bResMaint;
	CButton	m_bResCont;
	CStatic	m_TagMode;
	CStatic	m_cRes;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	int		m_nTurnOn;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTFAFCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTFAFCtrlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnFanRun();
	afx_msg void OnFanStop();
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

#endif // !defined(AFX_SGTFAFCTRLDLG_H__BDC3C331_2494_4F23_BC02_6595DA2A3F0F__INCLUDED_)
