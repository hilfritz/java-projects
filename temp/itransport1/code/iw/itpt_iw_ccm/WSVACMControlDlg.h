#if !defined(AFX_WSVACMCONTROLDLG_H__859EEC57_7C65_4632_94EC_5ED3F9EE964D__INCLUDED_)
#define AFX_WSVACMCONTROLDLG_H__859EEC57_7C65_4632_94EC_5ED3F9EE964D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// WSVACMControlDlg.h : header file
//
/*----------------WangDa created for WVT version-------------------*/
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// WSVACMControlDlg dialog

class WSVACMControlDlg : public CPMCSDialog
{
// Construction
public:
	WSVACMControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ACM_ST stCurStatus;
	CGlobeVar::ACM_ST stNewStatus;
	CString sSelEquipID;
	CString	sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ACM_ST st);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);
	CGlobeVar::ACM_ST GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(WSVACMControlDlg)
	enum { IDD = IDD_DLG_WVT_AIRCON_CTL };
	CStatic	m_cRes1;
	CStatic	m_cRes2;
	CButton	m_bResMaint;
	CButton	m_bResCont;
	CStatic	m_TagMode;
	CStatic	m_cOpeState;
	CString	m_strCurStatus;
	CString	m_sOpeState;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(WSVACMControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(WSVACMControlDlg)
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

#endif // !defined(AFX_WSVACMCONTROLDLG_H__859EEC57_7C65_4632_94EC_5ED3F9EE964D__INCLUDED_)
