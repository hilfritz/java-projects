#if !defined(AFX_STNLTCONTROLDLG_H__5C6592EB_76CB_4DB8_85D7_B273EAAB8D07__INCLUDED_)
#define AFX_STNLTCONTROLDLG_H__5C6592EB_76CB_4DB8_85D7_B273EAAB8D07__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STNLTControlDlg.h : header file
//

#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTNLTControlDlg dialog

class CSTNLTControlDlg : public CPMCSDialog
{
// Construction
public:
	CSTNLTControlDlg(CWnd* pParent = NULL);   // standard constructor
  
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::NLT_ST stCurStatus;
	CGlobeVar::NLT_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::NLT_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::NLT_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSTNLTControlDlg)
	enum { IDD = IDD_DLG_ST_NLT_CTL };
	CStatic	m_cRes;
	CString	m_strCurStatus;
	CStatic m_strTagging;
	int		m_nTurnOn;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTNLTControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTNLTControlDlg)
		virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnTurnOn();
	afx_msg void OnTurnOff();
		// NOTE: the ClassWizard will add member functions here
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

#endif // !defined(AFX_STNLTCONTROLDLG_H__5C6592EB_76CB_4DB8_85D7_B273EAAB8D07__INCLUDED_)
