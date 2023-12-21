#if !defined(AFX_VENVISMETERCTLDLG_H__813E4994_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_VENVISMETERCTLDLG_H__813E4994_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// VenVisMeterCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CVenVisMeterCtlDlg dialog

class CVenVisMeterCtlDlg : public CPMCSDialog
{
// Construction
public:
	CVenVisMeterCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_VIS stCurStatus;
	CGlobeVar::ST_VIS stNewStatus;
	
	CString sSelEquipID;
	CString sSelEquipCmd;

	CGlobeVar::ST_VIS GetCurrentStatus();
	int ShowCurrentStatus(CGlobeVar::ST_VIS stTed);
	void HideCurrentStatus(BOOL bHide); 
	void HideNewStatus(BOOL bEnable);

// Dialog Data
	//{{AFX_DATA(CVenVisMeterCtlDlg)
	enum { IDD = IDD_DLG_VEN_VIS_METER_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDTRes;
	CButton	m_cStart;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_sOpeState;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CVenVisMeterCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CVenVisMeterCtlDlg)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool bPPEdit;
	bool bTagging;
	bool bGisEC;

	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);
	void ClearCurrentStatus();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_VENVISMETERCTLDLG_H__813E4994_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
