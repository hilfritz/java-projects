#if !defined(AFX_WSVBEACONTROLDLG_H__37199968_B238_41B5_B025_EF878F61CA70__INCLUDED_)
#define AFX_WSVBEACONTROLDLG_H__37199968_B238_41B5_B025_EF878F61CA70__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVBEAControlDlg.h : header file
//
/*--------------------WangDa created for WVT version------------------*/

#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CWSVBEAControlDlg dialog

class CWSVBEAControlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVBEAControlDlg(CWnd* pParent = NULL);   // standard constructor

	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::BEA_ST stCurStatus;
	CGlobeVar::BEA_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::BEA_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::BEA_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CWSVBEAControlDlg)
	enum { IDD = IDD_DLG_WVT_LIGHT_BEACON_CTL };
	CStatic	m_TagMode;
	CStatic	m_cRes;
	CString	m_strCurStatus;
	int		m_nTurnOn;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWSVBEAControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support

	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVBEAControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnTurnOn();
	afx_msg void OnTurnOff();// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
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

#endif // !defined(AFX_WSVBEACONTROLDLG_H__37199968_B238_41B5_B025_EF878F61CA70__INCLUDED_)
