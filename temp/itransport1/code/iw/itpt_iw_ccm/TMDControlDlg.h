#if !defined(AFX_TMDCONTROLDLG_H__4CA33D34_4D5E_11D7_8D1B_00B0D0A11347__INCLUDED_)
#define AFX_TMDCONTROLDLG_H__4CA33D34_4D5E_11D7_8D1B_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TMDControlDlg.h : header file
//
#include "VMSDialog.h"
#include "ImageArea.h"
#include "IWErrorLog.h"

/////////////////////////////////////////////////////////////////////////////
// CTMDControlDlg dialog

struct TMDMultiDefault
{
	CString eqtid;
	CGlobeVar::ST_TMD tmdvms;
};

class CTMDControlDlg : public CVMSDialog
{
// Construction
public:
	CTMDControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_TMD stCurStatus;
	CGlobeVar::ST_TMD stNewStatus;

	CString	sSelEquipID;
	CString sSelEquipCmd;

	CIWErrorLog log;
	bool bMutipleEqt;
	CString m_MultipleEqt;
	std::vector<TMDMultiDefault> m_MultiDefault;
	std::vector<CString> FailedEqt;

	CGlobeVar::ST_TMD GetCurrentStatus();
	int ShowCurrentStatus(CGlobeVar::ST_TMD stTmd);
	void HideCurrentStatus(BOOL bHide); 
	void ShowNewStatus(CGlobeVar::ST_T_TMD stTTmd);		//*YL*
	void HideNewStatus(BOOL bEnable);
	CString GetPctgmName(unsigned short rCode);			//*YL*

private:
	void DecodeCDDCmd(CString strEqValue);
	void DecodeCDLCmd(int iValSelected);
	bool bPPEdit;
	bool bBtnStatus;
	bool bGisEC;
	CString sFlashingDesc[4];
	
	void SendEquipmentControl(CString sEquipID);
	void SendMultiEquipmentControl();
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);
	void ClearCurrentStatus();
	void ClearAllStatus();
	void LineMsgOutput(CString &sMsgOut);
	void LineMsgOutput(CString &sMsgOut, const CGlobeVar::ST_TMD &stTmd);
	void SetNewTMDDefaultVMS(CString EquipmentID);
	bool IsEqtInMultiDefaultList(CString equipID);

public:

// Dialog Data
	//{{AFX_DATA(CTMDControlDlg)
	enum { IDD = IDD_DLG_TMD_CTL };
	CStatic	m_cCDLRes;
	CStatic	m_cCDDRes;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CStatic	m_CurBright;
	CStatic	m_CurFlash;
	CStatic	m_CurLine1;
	CStatic	m_CurLine2;
	CStatic	m_CurAltLine1;
	CStatic	m_CurAltLine2;
	CImageArea	m_NewIcon;
	CStatic	m_NewAltLine1;
	CStatic	m_NewAltLine2;
	CStatic	m_NewLine1;
	CStatic	m_NewLine2;
	CStatic	m_NewBright;
	CStatic	m_NewFlash;
	CImageArea	m_CurIcon;
	CString	m_sOpeState;
	int		m_nBrightness;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTMDControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTMDControlDlg)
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

#endif // !defined(AFX_TMDCONTROLDLG_H__4CA33D34_4D5E_11D7_8D1B_00B0D0A11347__INCLUDED_)
