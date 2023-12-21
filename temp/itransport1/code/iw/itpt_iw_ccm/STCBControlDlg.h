#if !defined(AFX_STCBCONTROLDLG_H__60BBA104_2F3D_443D_B8B0_D4563B67A355__INCLUDED_)
#define AFX_STCBCONTROLDLG_H__60BBA104_2F3D_443D_B8B0_D4563B67A355__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STCBControlDlg.h : header file
//

#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTCBControlDlg dialog

class CSTCBControlDlg : public CPMCSDialog
{
// Construction
public:
	CSTCBControlDlg(CWnd* pParent = NULL);   // standard constructor


	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::CB_ST stCurStatus;
	CGlobeVar::CB_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::CB_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::CB_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSTCBControlDlg)
	enum { IDD = IDD_DLG_ST_CB_CTL };
	CStatic	m_cRes1;
	CStatic	m_TagMode;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	int		m_nTurnOn;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTCBControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTCBControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnCloseupStartStopCtl();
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

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STCBCONTROLDLG_H__60BBA104_2F3D_443D_B8B0_D4563B67A355__INCLUDED_)
