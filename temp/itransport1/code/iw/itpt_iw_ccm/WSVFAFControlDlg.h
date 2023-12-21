#if !defined(AFX_WSVFAFCONTROLDLG_H__171ED0B7_FA8A_482C_AFB1_D79B1796C452__INCLUDED_)
#define AFX_WSVFAFCONTROLDLG_H__171ED0B7_FA8A_482C_AFB1_D79B1796C452__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVFAFControlDlg.h : header file
//
/*--------------------WangDa created for WVT version-----------------------*/

#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CWSVFAFControlDlg dialog

class CWSVFAFControlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVFAFControlDlg(CWnd* pParent = NULL);   // standard constructor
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
	//{{AFX_DATA(CWSVFAFControlDlg)
	enum { IDD = IDD_DLG_WVT_FAF_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CButton	m_bResMaint;
	CButton	m_bResCont;
	CStatic	m_TagMode;
	CStatic	m_cRes;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWSVFAFControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVFAFControlDlg)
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

#endif // !defined(AFX_WSVFAFCONTROLDLG_H__171ED0B7_FA8A_482C_AFB1_D79B1796C452__INCLUDED_)
