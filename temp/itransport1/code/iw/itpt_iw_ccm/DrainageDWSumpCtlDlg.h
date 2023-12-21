#if !defined(AFX_DRAINAGEDWSUMPCTLDLG_H__813E499D_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_DRAINAGEDWSUMPCTLDLG_H__813E499D_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DrainageDWSumpCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CDrainageDWSumpCtlDlg dialog

class CDrainageDWSumpCtlDlg : public CPMCSDialog
{
// Construction
public:
	CDrainageDWSumpCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_DWS stCurStatus;
	CGlobeVar::ST_DWS stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ST_DWS stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_DWS GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CDrainageDWSumpCtlDlg)
	enum { IDD = IDD_DLG_DRAINAGE_DWSUMP_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDERes;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurDWSLS;
	CString	m_strCurMode;
	CString	m_sOpeState;
	int		m_nDisable;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDrainageDWSumpCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDrainageDWSumpCtlDlg)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnDisable();
	afx_msg void OnEnable();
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

#endif // !defined(AFX_DRAINAGEDWSUMPCTLDLG_H__813E499D_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
