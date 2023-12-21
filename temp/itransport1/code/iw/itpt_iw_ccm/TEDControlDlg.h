#if !defined(AFX_TEDCONTROLDLG_H__40D77988_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
#define AFX_TEDCONTROLDLG_H__40D77988_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TEDControlDlg.h : header file
//

#include "VMSDialog.h"
#include "IWErrorLog.h"
/////////////////////////////////////////////////////////////////////////////
// CTEDControlDlg dialog

struct TEDMultiDefault
{
	CString eqtid;
	CGlobeVar::ST_TED tedvms;
};

class CTEDControlDlg : public CVMSDialog
{
// Construction
public:
	CTEDControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);

	CGlobeVar::ST_TED stCurStatus;
	CGlobeVar::ST_TED stNewStatus;
	CGlobeVar::ST_TED stTagStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;

	CIWErrorLog log;
	bool bMutipleEqt;
	CString m_MultipleEqt;
	std::vector<TEDMultiDefault> m_MultiDefault;
	std::vector<CString> FailedEqt;

	CGlobeVar::ST_TED GetCurrentStatus();
	int ShowCurrentStatus(CGlobeVar::ST_TED stTed);
	void HideCurrentStatus(BOOL bHide); 
	void ShowNewStatus(CGlobeVar::ST_T_TED stTTed);	//*YL*
	void HideNewStatus(BOOL bEnable);

private:
	void DecodeCDLCmd(int iValSelected);
	void DecodeCDDString(CString strEqValue);
	void ClearAllStatus();
	void ClearCurrentStatus();
	void AddToCmdList(CString sEquipID);
	void SendEquipmentControl(CString sEquipID);
	void SendMultiEquipmentControl();
	void LineMsgOutput(CString &sMsgOut);
	void DisplayResult(CString sReply);
	void LineMsgOutput(CString &sMsgOut, const CGlobeVar::ST_TED &stTed);
	void SetNewTEDDefaultVMS(CString EquipmentID);
	bool IsEqtInMultiDefaultList(CString equipID);

	bool bPPEdit;
	bool bGisEC;
	bool bBtnStatus;

public:
// Dialog Data
	//{{AFX_DATA(CTEDControlDlg)
	enum { IDD = IDD_DLG_TED_CTL };
	CStatic	m_cCDLRes;
	CStatic	m_cCDDRes;
	CStatic	m_cOpeState;
	CButton	m_Default;
	CButton	m_VmsLib;
	CStatic	m_NewLine3;
	CStatic	m_NewLine2;
	CStatic	m_NewLine1;
	CStatic	m_NewAltLine3;
	CStatic	m_NewAltLine2;
	CStatic	m_NewAltLine1;
	CStatic	m_CurBright;
	CStatic	m_CurLine1;
	CStatic	m_CurLine2;
	CStatic	m_CurLine3;
	CStatic	m_CurAltLine3;
	CStatic	m_CurAltLine2;
	CStatic	m_CurAltLine1;
	CStatic	m_Mark;
	CString	m_sOpeState;
	int		m_nBrightness;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTEDControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTEDControlDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnApply();
	afx_msg void OnVmsLib();
	afx_msg void OnRadioBrightness();
	afx_msg void OnDefault();
	afx_msg void OnCancel();
	afx_msg void OnViewGis();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TEDCONTROLDLG_H__40D77988_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
