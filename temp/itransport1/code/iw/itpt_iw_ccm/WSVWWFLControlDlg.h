#if !defined(AFX_WSVWWFLCONTROLDLG_H__CA05D016_392B_435D_8AB6_D5A4C9116A3A__INCLUDED_)
#define AFX_WSVWWFLCONTROLDLG_H__CA05D016_392B_435D_8AB6_D5A4C9116A3A__INCLUDED_
#include "PMCSDialog.h"
#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVWWFLControlDlg.h : header file
//
/*-------------------WangDa created for WVT version-------------------*/
/////////////////////////////////////////////////////////////////////////////
// CWSVWWFLControlDlg dialog

class CWSVWWFLControlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVWWFLControlDlg(CWnd* pParent = NULL);   // standard constructor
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
	//{{AFX_DATA(CWSVWWFLControlDlg)
	enum { IDD = IDD_DLG_WVT_WWFL_CTL };
	CString m_strCurAlarm;
	CButton m_stop;
	CStatic m_cTagMode;
	CStatic m_cRes;// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWSVWWFLControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVWWFLControlDlg)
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

#endif // !defined(AFX_WSVWWFLCONTROLDLG_H__CA05D016_392B_435D_8AB6_D5A4C9116A3A__INCLUDED_)
