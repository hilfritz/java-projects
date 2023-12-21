#if !defined(AFX_STFAFCONTROLDLG_H__7FAF11C9_1CA1_4E30_9B0B_2D1C9CF4ED75__INCLUDED_)
#define AFX_STFAFCONTROLDLG_H__7FAF11C9_1CA1_4E30_9B0B_2D1C9CF4ED75__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STFAFControlDlg.h : header file
//

#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTFAFConControlDlg dialog

class CSTFAFControlDlg : public CPMCSDialog
{
// Construction
public:
	CSTFAFControlDlg(CWnd* pParent = NULL);   // standard constructor

	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::FAF_ST stCurStatus;
	CGlobeVar::FAF_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::FAF_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::FAF_ST GetCurrentStatus();


// Dialog Data
	//{{AFX_DATA(CSTFAFConControlDlg)
	enum { IDD = IDD_DLG_ST_FAF_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CButton	m_bResMaint;
	CButton	m_bResCont;
	CStatic	m_TagMode;
	CStatic	m_cRes;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTFAFConControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTFAFConControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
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

#endif // !defined(AFX_STFAFCONTROLDLG_H__7FAF11C9_1CA1_4E30_9B0B_2D1C9CF4ED75__INCLUDED_)
