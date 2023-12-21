#if !defined(AFX_POWERDIESELGENERATORCTLDLG_H__813E49A5_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_POWERDIESELGENERATORCTLDLG_H__813E49A5_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// PowerDieselGeneratorCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CPowerDieselGeneratorCtlDlg dialog

class CPowerDieselGeneratorCtlDlg : public CPMCSDialog
{
// Construction
public:
	CPowerDieselGeneratorCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_GEN stCurStatus;
	CGlobeVar::ST_GEN stNewStatus;
	CString sSelEquipID	;
	CString sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ST_GEN stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_GEN GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CPowerDieselGeneratorCtlDlg)
	enum { IDD = IDD_DLG_POWER_DIESEL_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDRRes;
	CButton	m_RTtest;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurCBC;
	CString	m_strCurGAM;
	CString	m_strCurGRI;
	CString	m_sOpeState;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CPowerDieselGeneratorCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CPowerDieselGeneratorCtlDlg)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void ClearCurrentStatus();
	bool bPPEdit;
	bool bTagging;
	bool bGisEC;
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_POWERDIESELGENERATORCTLDLG_H__813E49A5_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
