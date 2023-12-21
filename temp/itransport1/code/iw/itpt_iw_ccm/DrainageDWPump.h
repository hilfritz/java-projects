#if !defined(AFX_DRAINAGEDWPUMP_H__813E499C_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_DRAINAGEDWPUMP_H__813E499C_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DrainageDWPump.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CDrainageDWPump dialog

class CDrainageDWPump : public CPMCSDialog
{
// Construction
public:
	CDrainageDWPump(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_DWP stCurStatus;
	CGlobeVar::ST_DWP stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ST_DWP stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);
	CGlobeVar::ST_DWP GetCurrentStatus();


// Dialog Data
	//{{AFX_DATA(CDrainageDWPump)
	enum { IDD = IDD_DLG_DRAINAGE_DWPUMP_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDRRes;
	CButton	m_RTtest;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDrainageDWPump)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDrainageDWPump)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void ClearCurrentStatus();
	bool bPPEdit;
	bool bTagging;
	bool bGisEC;
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DRAINAGEDWPUMP_H__813E499C_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
