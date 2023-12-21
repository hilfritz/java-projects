#if !defined(AFX_WSVIASCCONTROLDLG_H__E0F7886B_E989_4404_9DB3_81BA15320F1E__INCLUDED_)
#define AFX_WSVIASCCONTROLDLG_H__E0F7886B_E989_4404_9DB3_81BA15320F1E__INCLUDED_
#include "PMCSDialog.h"
#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVIASCControlDlg.h : header file
//
/*------------WangDa created for WVT version---------------*/
/////////////////////////////////////////////////////////////////////////////
// CWSVIASCControlDlg dialog

class CWSVIASCControlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVIASCControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);	
	CGlobeVar::OTHERS_ST stCurStatus;
	CGlobeVar::OTHERS_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::OTHERS_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::OTHERS_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CWSVIASCControlDlg)
	enum { IDD = IDD_DLG_WVT_IASC_CTL };
	CStatic	m_cRes;
	CStatic	m_TagMode;
	CString	m_strCurAlarm;
	int		m_nTurnOn;	// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWSVIASCControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVIASCControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();// NOTE: the ClassWizard will add member functions here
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

#endif // !defined(AFX_WSVIASCCONTROLDLG_H__E0F7886B_E989_4404_9DB3_81BA15320F1E__INCLUDED_)
