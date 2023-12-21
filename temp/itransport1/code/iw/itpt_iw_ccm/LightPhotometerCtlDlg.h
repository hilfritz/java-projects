#if !defined(AFX_LIGHTPHOTOMETERCTLDLG_H__813E4995_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_LIGHTPHOTOMETERCTLDLG_H__813E4995_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LightPhotometerCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CLightPhotometerCtlDlg dialog

class CLightPhotometerCtlDlg : public CPMCSDialog
{
// Construction
public:
	CLightPhotometerCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_PHO stCurStatus;
	CGlobeVar::ST_PHO stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ST_PHO stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_PHO GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CLightPhotometerCtlDlg)
	enum { IDD = IDD_DLG_LIGHT_PHOTOMETER_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDWRes;
	CButton	m_cStart;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strLTCTRL;
	CString	m_strWISSTATUS;
	CString	m_sOpeState;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLightPhotometerCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CLightPhotometerCtlDlg)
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

#endif // !defined(AFX_LIGHTPHOTOMETERCTLDLG_H__813E4995_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
