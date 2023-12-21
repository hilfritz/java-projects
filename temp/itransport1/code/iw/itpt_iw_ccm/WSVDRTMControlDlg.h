#if !defined(AFX_WSVDRTMCONTROLDLG_H__2106EF8B_FA7C_4091_B7B9_6A71706E7AF4__INCLUDED_)
#define AFX_WSVDRTMCONTROLDLG_H__2106EF8B_FA7C_4091_B7B9_6A71706E7AF4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVDRTMControlDlg.h : header file
//
/*---------------------WangDa created for WVT version---------------------*/
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CWSVDRTMControlDlg dialog

class CWSVDRTMControlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVDRTMControlDlg(CWnd* pParent = NULL);   // standard constructor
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
	//{{AFX_DATA(CWSVDRTMControlDlg)
	enum { IDD = IDD_DLG_WVT_DRTM_CTL };
	CStatic	m_cRes;
	CComboBox m_timer;
	CStatic	m_TagMode;
	CString	m_strCurAlarm;// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWSVDRTMControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVDRTMControlDlg)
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

#endif // !defined(AFX_WSVDRTMCONTROLDLG_H__2106EF8B_FA7C_4091_B7B9_6A71706E7AF4__INCLUDED_)
