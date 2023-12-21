#if !defined(AFX_STJFNGCONTROLDLG_H__8B9D99D6_C635_4DCF_9ECA_0A799D8B7E20__INCLUDED_)
#define AFX_STJFNGCONTROLDLG_H__8B9D99D6_C635_4DCF_9ECA_0A799D8B7E20__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STJFNGControlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTJFNGControlDlg dialog

class CSTJFNGControlDlg : public CPMCSDialog
{
// Construction
public:
	CSTJFNGControlDlg(CWnd* pParent = NULL);   // standard constructor
    
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::JFN_ST stCurStatus;
	CGlobeVar::JFN_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::JFN_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::JFN_ST GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CSTJFNGControlDlg)
	enum { IDD = IDD_DLG_ST_JFNG_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CString	m_strCurStatus;
	CComboBox	m_CtlDir;
	int		m_nMode;
	CString	m_strCurDir;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTJFNGControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTJFNGControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnRadioA();
	afx_msg void OnRadioE();
	afx_msg void OnRadioM();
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

#endif // !defined(AFX_STJFNGCONTROLDLG_H__8B9D99D6_C635_4DCF_9ECA_0A799D8B7E20__INCLUDED_)
