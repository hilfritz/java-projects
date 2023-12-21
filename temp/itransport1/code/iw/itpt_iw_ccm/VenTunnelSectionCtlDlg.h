#if !defined(AFX_VENTUNNELSECTIONCTLDLG_H__813E4993_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_VENTUNNELSECTIONCTLDLG_H__813E4993_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// VenTunnelSectionCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CVenTunnelSectionCtlDlg dialog

class CVenTunnelSectionCtlDlg : public CPMCSDialog
{
// Construction
public:
	CVenTunnelSectionCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_TSF stCurStatus;
	CGlobeVar::ST_TSF stNewStatus;

	CString sSelEquipID;
	CString sSelEquipCmd;

	CGlobeVar::ST_TSF GetCurrentStatus();
	int ShowCurrentStatus(CGlobeVar::ST_TSF stTed);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);

	void ClrChkBox();					//*YL*

// Dialog Data
	//{{AFX_DATA(CVenTunnelSectionCtlDlg)
	enum { IDD = IDD_DLG_VEN_LEVEL_CTL };
	CButton	m_ChkBox4;
	CButton	m_ChkBox3;
	CButton	m_ChkBox2;
	CButton	m_ChkBox1;
	CStatic	m_TagMode;
	CStatic	m_cCDVRes;
	CComboBox	m_comboLevel;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurLevel;
	CString	m_sOpeState;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CVenTunnelSectionCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CVenTunnelSectionCtlDlg)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnChkBox1();
	afx_msg void OnChkBox2();
	afx_msg void OnChkBox3();
	afx_msg void OnChkBox4();
	afx_msg void OnBtnDefault();
	afx_msg void OnCloseupVenLevel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void SetTunnelBoxCheckBox(BOOL status);
	bool bPPEdit;
	bool bGisEC;
	bool bTagging;

	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);
	void ClearCurrentStatus();

	void CheckBoxHandler();		//*YL*
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_VENTUNNELSECTIONCTLDLG_H__813E4993_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
