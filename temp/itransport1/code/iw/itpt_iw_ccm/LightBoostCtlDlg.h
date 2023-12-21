#if !defined(AFX_LIGHTBOOSTCTLDLG_H__96E191AB_4969_4BB8_8ED7_C7E96CCCF7EB__INCLUDED_)
#define AFX_LIGHTBOOSTCTLDLG_H__96E191AB_4969_4BB8_8ED7_C7E96CCCF7EB__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LightBoostCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CLightBoostCtlDlg dialog

class CLightBoostCtlDlg : public CPMCSDialog
{
// Construction
public:
	CLightBoostCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_BSW stCurStatus;
	CGlobeVar::ST_BSW stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ST_BSW stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_BSW GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CLightBoostCtlDlg)
	enum { IDD = IDD_DLG_LIGHT_BOOST_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDLRes;
	CStatic	m_cCDERes;
	CComboBox	m_cBoostLevel;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strNOBLB;
	CString	m_sOpeState;
	int		m_nDisable;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLightBoostCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CLightBoostCtlDlg)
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

#endif // !defined(AFX_LIGHTBOOSTCTLDLG_H__96E191AB_4969_4BB8_8ED7_C7E96CCCF7EB__INCLUDED_)
