#if !defined(AFX_WSVTSCONTROLDLG_H__430CCA1E_45B2_4F34_8120_FB1B11D3CB74__INCLUDED_)
#define AFX_WSVTSCONTROLDLG_H__430CCA1E_45B2_4F34_8120_FB1B11D3CB74__INCLUDED_
#include "PMCSDialog.h"
#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVTSControlDlg.h : header file
//
/*--------------WangDa created for WVT version---------------*/
/////////////////////////////////////////////////////////////////////////////
// CWSVTSControlDlg dialog

class CWSVTSControlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVTSControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	CGlobeVar::TS_ST stCurStatus;
	CGlobeVar::TS_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::TS_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::TS_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CWSVTSControlDlg)
	enum { IDD = IDD_DLG_WVT_TS_CTL };
	CString m_strCurAlarm;
	CString m_strCurMode;
	CString	m_strCurState;
	CStatic	m_cTagMode;
	CStatic	m_cRes;
	CComboBox m_Ctrl;
	
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWSVTSControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVTSControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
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

#endif // !defined(AFX_WSVTSCONTROLDLG_H__430CCA1E_45B2_4F34_8120_FB1B11D3CB74__INCLUDED_)
