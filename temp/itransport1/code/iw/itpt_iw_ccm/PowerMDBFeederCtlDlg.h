#if !defined(AFX_POWERMDBFEEDERCTLDLG_H__813E49A4_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_POWERMDBFEEDERCTLDLG_H__813E49A4_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// PowerMDBFeederCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CPowerMDBFeederCtlDlg dialog

class CPowerMDBFeederCtlDlg : public CPMCSDialog
{
// Construction
public:
	CPowerMDBFeederCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_LMO stCurStatus;
	CGlobeVar::ST_LMO stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ST_LMO stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	CGlobeVar::ST_LMO GetCurrentStatus();


// Dialog Data
	//{{AFX_DATA(CPowerMDBFeederCtlDlg)
	enum { IDD = IDD_DLG_POWER_MDB_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDCRes;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurCBC;
	CString	m_strCurKSC;
	CString	m_sOpeState;
	int		m_nClose;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CPowerMDBFeederCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CPowerMDBFeederCtlDlg)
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

#endif // !defined(AFX_POWERMDBFEEDERCTLDLG_H__813E49A4_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
