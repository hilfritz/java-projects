#if !defined(AFX_SGTITDRCTRLDLG_H__57703AB6_6927_4049_BE18_EF031611754B__INCLUDED_)
#define AFX_SGTITDRCTRLDLG_H__57703AB6_6927_4049_BE18_EF031611754B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTITDRCtrlDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTITDRCtrlDlg dialog

class CSGTITDRCtrlDlg : public CPMCSDialog
{
// Construction
public:
	CSGTITDRCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);	
	CGlobeVar::DOR_ST stCurStatus;
	CGlobeVar::DOR_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::DOR_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::DOR_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSGTITDRCtrlDlg)
	enum { IDD = IDD_DLG_SGT_ITDR_CTL };
	CStatic	m_cRes;
	CStatic	m_TagMode;
	CString	m_strCurStatus;
	CString	m_strCurAlarm;
	int		m_nTurnOn;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTITDRCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTITDRCtrlDlg)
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

#endif // !defined(AFX_SGTITDRCTRLDLG_H__57703AB6_6927_4049_BE18_EF031611754B__INCLUDED_)
