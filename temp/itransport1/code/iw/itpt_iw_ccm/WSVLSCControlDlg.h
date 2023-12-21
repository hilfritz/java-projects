#if !defined(AFX_WSVLSCCONTROLDLG_H__636FB654_FA3E_4533_90C9_9042493808B7__INCLUDED_)
#define AFX_WSVLSCCONTROLDLG_H__636FB654_FA3E_4533_90C9_9042493808B7__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVLSCControlDlg.h : header file
//
/*-------------------------WangDa created for WVT version---------------------------------*/
/////////////////////////////////////////////////////////////////////////////
// CWSVLSCControlDlg dialog
#include "PMCSDialog.h"
class CWSVLSCControlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVLSCControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	CGlobeVar::LSC_ST stCurStatus;
	CGlobeVar::LSC_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::LSC_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::LSC_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CWSVLSCControlDlg)
	enum { IDD = IDD_DLG_WVT_LSC_CTL };
	CStatic m_Res1;
	CStatic m_Res2;
	CButton m_Grant;
	CString m_strState;
	CStatic m_State;
	CString m_strAlarm;
	CStatic m_Alarm;
	CStatic m_Request;
	CString m_strRequest;
	CStatic m_Tagging;
	CStatic m_Res;
	int m_nMode;
	CComboBox m_CtlEmer;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWSVLSCControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVLSCControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnRadioSa();
	afx_msg void OnRadioA();
	afx_msg void OnRadioE();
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

#endif // !defined(AFX_WSVLSCCONTROLDLG_H__636FB654_FA3E_4533_90C9_9042493808B7__INCLUDED_)
