#if !defined(AFX_STGENCONTROLDLG_H__89731D0A_5026_4994_B5E0_DA78C46DCD1C__INCLUDED_)
#define AFX_STGENCONTROLDLG_H__89731D0A_5026_4994_B5E0_DA78C46DCD1C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STGenControlDlg.h : header file
//

#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTGenControlDlg dialog

class CSTGenControlDlg : public CPMCSDialog
{
// Construction
public:
	CSTGenControlDlg(CWnd* pParent = NULL);   // standard constructor


	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::GEN_ST stCurStatus;
	CGlobeVar::GEN_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::GEN_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::GEN_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSTGenControlDlg)
	enum { IDD = IDD_DLG_ST_GEN_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CStatic	m_cRes3;
	CButton	m_bResMaint;
	CButton	m_bResCont;
	CStatic	m_TagMode;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	int		m_nTurnOn;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTGenControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTGenControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnCloseupStartStopCtl();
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

#endif // !defined(AFX_STGENCONTROLDLG_H__89731D0A_5026_4994_B5E0_DA78C46DCD1C__INCLUDED_)
