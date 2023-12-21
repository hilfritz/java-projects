#if !defined(AFX_WSVDCTCONTROLDLG_H__7FE38C10_31AF_4CC2_A44F_DE66420E5805__INCLUDED_)
#define AFX_WSVDCTCONTROLDLG_H__7FE38C10_31AF_4CC2_A44F_DE66420E5805__INCLUDED_

#include "PMCSDialog.h"
#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVDCTControlDlg.h : header file
//
/*---------------------WangDa created for WVT version---------------------*/
/////////////////////////////////////////////////////////////////////////////
// WSVDCTControlDlg dialog

class WSVDCTControlDlg : public CPMCSDialog
{
// Construction
public:

	WSVDCTControlDlg(CWnd* pParent = NULL);   // standard constructor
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
	//{{AFX_DATA(WSVDCTControlDlg)
	enum { IDD = IDD_DLG_WVT_DCT_CTL };
	CStatic	m_cRes;
	CButton	m_deactivate;
	CStatic	m_TagMode;
	CString	m_strCurAlarm;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(WSVDCTControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(WSVDCTControlDlg)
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

#endif // !defined(AFX_WSVDCTCONTROLDLG_H__7FE38C10_31AF_4CC2_A44F_DE66420E5805__INCLUDED_)
