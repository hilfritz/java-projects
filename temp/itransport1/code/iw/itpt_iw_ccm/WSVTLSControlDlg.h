#if !defined(AFX_WSVTLSCONTROLDLG_H__830E6C81_9E35_49FD_A3CC_57930090745F__INCLUDED_)
#define AFX_WSVTLSCONTROLDLG_H__830E6C81_9E35_49FD_A3CC_57930090745F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVTLSControlDlg.h : header file
//

/*-------------------WangDa created for WVT version------------------*/
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CWSVTLSControlDlg dialog

class CWSVTLSControlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVTLSControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::TLC_ST stCurStatus;
	CGlobeVar::TLC_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::TLC_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::TLC_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CWSVTLSControlDlg)
	enum { IDD = IDD_DLG_WVT_LIGHT_TUNNEL_CTL };
	CStatic	m_cRes1;
	CStatic	m_TagMode;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString m_strCurState;
	CString	m_sOpeState;
	int		m_nMode;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWSVTLSControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVTLSControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnCloseupStartStopCtl();// NOTE: the ClassWizard will add member functions here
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

#endif // !defined(AFX_WSVTLSCONTROLDLG_H__830E6C81_9E35_49FD_A3CC_57930090745F__INCLUDED_)
