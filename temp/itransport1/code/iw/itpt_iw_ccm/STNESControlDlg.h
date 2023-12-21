#if !defined(AFX_STNESCONTROLDLG_H__6DB6786A_5B87_4E1B_B8D4_C5552ED96D86__INCLUDED_)
#define AFX_STNESCONTROLDLG_H__6DB6786A_5B87_4E1B_B8D4_C5552ED96D86__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STNESControlDlg.h : header file
//

#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTNESControlDlg dialog

class CSTNESControlDlg : public CPMCSDialog
{
// Construction
public:
	CSTNESControlDlg(CWnd* pParent = NULL);   // standard constructor

	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::NES_ST stCurStatus;
	CGlobeVar::NES_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::NES_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::NES_ST GetCurrentStatus();


// Dialog Data
	//{{AFX_DATA(CSTNESControlDlg)
	enum { IDD = IDD_DLG_ST_NES_CTL };

    CStatic	m_TagMode;
	CStatic	m_cRes;
	CString	m_strCurStatus;
	int		m_nTurnOn;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTNESControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTNESControlDlg)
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

#endif // !defined(AFX_STNESCONTROLDLG_H__6DB6786A_5B87_4E1B_B8D4_C5552ED96D86__INCLUDED_)
