#if !defined(AFX_SGTLUSCTRLDLG_H__C6414D45_29C9_4D1E_8717_6FDB316A54AA__INCLUDED_)
#define AFX_SGTLUSCTRLDLG_H__C6414D45_29C9_4D1E_8717_6FDB316A54AA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTLUSCtrlDlg.h : header file
//
#include "PMCSDialog.h"


#define	BM_ST_BLANK				0
#define	BM_ST_RED_CROSS			1
#define	BM_ST_UNDEFINED1		2
#define	BM_ST_UNDEFINED2		3
#define	BM_ST_UNDEFINED3		4
#define	BM_ST_AMBER_CROSS		5
#define	BM_ST_GREEN_DOWN_ARROW	6

/////////////////////////////////////////////////////////////////////////////
// CSGTLUSCtrlDlg dialog

class CSGTLUSCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTLUSCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	CBitmap oLusBmIcon[7];
	
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::LUS_ST stCurStatus;
	CGlobeVar::LUS_ST stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int nSelIcon;
	int ShowCurrentStatus(CGlobeVar::LUS_ST stTed);
	void HideCurrentStatus(BOOL bHide); 
	
	void HideNewStatus(BOOL bEnable);
	
	CGlobeVar::LUS_ST GetCurrentStatus();
	
	LRESULT LUSGroupSelection(WPARAM, LPARAM);
// Dialog Data
	//{{AFX_DATA(CSGTLUSCtrlDlg)
	enum { IDD = IDD_DLG_SGT_LUS_CTL };
	CButton	m_Default;
	CButton	m_GisGroupSel;
	CStatic	m_cDispRes;
	CStatic	m_cDimRes;
	CStatic	m_Mark;
	CStatic	m_cOpeState;
	CStatic	m_NewIcon;
	CStatic	m_CurIcon;
	CString	m_sOpeState;
	int		m_nBrightness;
	CStatic	m_CurBright;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTLUSCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTLUSCtrlDlg)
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
	void DecodeDimCmd(int iValSelected);
	void DisableRadioBtn();
	bool bGisEC;
	bool bTagging;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SGTLUSCTRLDLG_H__C6414D45_29C9_4D1E_8717_6FDB316A54AA__INCLUDED_)
