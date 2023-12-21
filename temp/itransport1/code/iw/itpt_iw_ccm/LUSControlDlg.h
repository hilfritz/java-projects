#if !defined(AFX_LUSCONTROLDLG_H__40D7798C_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
#define AFX_LUSCONTROLDLG_H__40D7798C_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LUSControlDlg.h : header file
//
#include "PMCSDialog.h"


#define	BM_GREEN_DOWN_ARROW	0
#define	BM_RED_CROSS		1
#define	BM_AMBER_CROSS		2
#define	BM_UNDEFINED		3
#define	BM_BLANK			4




/////////////////////////////////////////////////////////////////////////////
// CLUSControlDlg dialog

class CLUSControlDlg : public CPMCSDialog
{
// Construction
public:
	CLUSControlDlg(CWnd* pParent = NULL);   // standard constructor

	CBitmap oLusBmIcon[5];

	void DoAction(CString sType, CString sCommand);

	CGlobeVar::ST_LUS stCurStatus;
	CGlobeVar::ST_LUS stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int nSelIcon;
	int ShowCurrentStatus(CGlobeVar::ST_LUS stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_LUS GetCurrentStatus();

	LRESULT LUSGroupSelection(WPARAM, LPARAM);
//	void EnableButton(BOOL bEnable);


// Dialog Data
	//{{AFX_DATA(CLUSControlDlg)
	enum { IDD = IDD_DLG_LUS_CTL };
	CButton	m_Default;
	CButton	m_GisGroupSel;
	CStatic	m_cCDDRes;
	CStatic	m_Mark;
	CStatic	m_cOpeState;
	CStatic	m_NewIcon;
	CStatic	m_CurIcon;
	CString	m_sOpeState;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLUSControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CLUSControlDlg)
	afx_msg void OnGreenArrow();
	afx_msg void OnRedCross();
	afx_msg void OnAmberCross();
	afx_msg void OnApply();
	afx_msg void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnDefault();
	afx_msg void OnGisGrpSel();
	afx_msg void OnViewGis();
	afx_msg void OnBlank();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool bCurIPStatus;
	bool GetCurIPStatus();
	void SetCurIPStatus(bool bStatus);
	void SelectRadioBtn();
	void CheckRadioBtn(BOOL bState);
	void SetRadioBtn(BOOL bState);
	void ClearCurrentStatus();
	bool bPPEdit;
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);
	bool bGisEC;
	bool bReSendCommand;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_LUSCONTROLDLG_H__40D7798C_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
