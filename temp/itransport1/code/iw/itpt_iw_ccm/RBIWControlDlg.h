#if !defined(AFX_RBIWCONTROLDLG_H__DF0DCA05_8115_4A11_BD24_D448D2020E9D__INCLUDED_)
#define AFX_RBIWCONTROLDLG_H__DF0DCA05_8115_4A11_BD24_D448D2020E9D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// RBIWControlDlg.h : header file
//

#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CRBIWControlDlg dialog
/*------------------------------------------WangDa created for WVT version------------------------------------------*/
class CRBIWControlDlg : public CPMCSDialog
{
// Construction
public:
	CRBIWControlDlg(CWnd* pParent = NULL);   // standard constructor
    
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::RBBI_ST stCurStatus;
	CGlobeVar::RBBI_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::RBBI_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::RBBI_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CRBIWControlDlg)
	enum { IDD = IDD_DLG_ST_RBIW_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CButton	m_PlayLoop;
	BOOL	m_bPlayLoop;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	CComboBox	m_RBBIMsg;
	CComboBox	m_Channel;
	int		m_nPlayStop;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CRBIWControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CRBIWControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnPlay();
	afx_msg void OnStop();
	afx_msg void OnLoopCheck();
	afx_msg void OnPreviewRBBI();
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
	void LoadRBBIMessage();
    CArray <CGlobeVar::RBBIMsgStruct_ST, CGlobeVar::RBBIMsgStruct_ST> aRBBIMsg;

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_RBIWCONTROLDLG_H__DF0DCA05_8115_4A11_BD24_D448D2020E9D__INCLUDED_)
