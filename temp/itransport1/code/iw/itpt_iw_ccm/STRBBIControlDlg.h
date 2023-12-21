#if !defined(AFX_STRBBICONTROLDLG_H__696CD03D_E05A_4F6A_B04F_88023C533E0C__INCLUDED_)
#define AFX_STRBBICONTROLDLG_H__696CD03D_E05A_4F6A_B04F_88023C533E0C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STRBBIControlDlg.h : header file
//

#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTRBBIControlDlg dialog

class CSTRBBIControlDlg : public CPMCSDialog
{
// Construction
public:
	CSTRBBIControlDlg(CWnd* pParent = NULL);   // standard constructor
    
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::RBBI_ST stCurStatus;
	CGlobeVar::RBBI_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::RBBI_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::RBBI_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSTRBBIControlDlg)
	enum { IDD = IDD_DLG_ST_RBBI_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CButton	m_PlayLoop;
	BOOL	m_bPlayLoop;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	CComboBox	m_RBBIMsg;
	int		m_nPlayStop;
	int  	m_nInterval;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTRBBIControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTRBBIControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnPlay();
	afx_msg void OnStop();
	afx_msg void OnLoopCheck();
	afx_msg void OnPreviewRBBI();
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
	void LoadRBBIMessage();
    CArray <CGlobeVar::RBBIMsgStruct_ST, CGlobeVar::RBBIMsgStruct_ST> aRBBIMsg;

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STRBBICONTROLDLG_H__696CD03D_E05A_4F6A_B04F_88023C533E0C__INCLUDED_)
