#if !defined(AFX_WSVMVFCONTROLDLG_H__B9F7086E_2D10_45CB_8BCF_E1FCB2D0E361__INCLUDED_)
#define AFX_WSVMVFCONTROLDLG_H__B9F7086E_2D10_45CB_8BCF_E1FCB2D0E361__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVMVFControlDlg.h : header file
//
/*------------------WangDa created for WVT version---------------------*/
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CWSVMVFControlDlg dialog

class CWSVMVFControlDlg : public CPMCSDialog
{
// Construction
public:
	CWSVMVFControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::MVF_ST stCurStatus;
	CGlobeVar::MVF_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::MVF_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::MVF_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CWSVMVFControlDlg)
	enum { IDD = IDD_DLG_WVT_MVF_CTL };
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
	//{{AFX_VIRTUAL(CWSVMVFControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CWSVMVFControlDlg)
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

#endif // !defined(AFX_WSVMVFCONTROLDLG_H__B9F7086E_2D10_45CB_8BCF_E1FCB2D0E361__INCLUDED_)
