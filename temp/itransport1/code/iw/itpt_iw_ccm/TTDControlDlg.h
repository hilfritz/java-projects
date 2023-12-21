#if !defined(AFX_TTDCONTROLDLG_H__40D77989_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
#define AFX_TTDCONTROLDLG_H__40D77989_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TTDControlDlg.h : header file
//
#include "VMSDialog.h"
#include "IWErrorLog.h"

/////////////////////////////////////////////////////////////////////////////
// CTTDControlDlg dialog

struct TTDMultiDefault
{
	CString eqtid;
	CGlobeVar::ST_TTD ttdvms;
};

class CTTDControlDlg : public CVMSDialog
{
// Construction
public:
	CTTDControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_TTD stCurStatus;
	CGlobeVar::ST_TTD stNewStatus;
	CString	sSelEquipID;
	CString sSelEquipCmd;

	CIWErrorLog log;
	bool bMutipleEqt;
	CString m_MultipleEqt;
	std::vector<TTDMultiDefault> m_MultiDefault;
	std::vector<CString> FailedEqt;

	CGlobeVar::ST_TTD GetCurrentStatus();
	int ShowCurrentStatus(CGlobeVar::ST_TTD stTid);
	void HideCurrentStatus(BOOL bHide); 
	void ShowNewStatus(CGlobeVar::ST_T_TTD stTtd);	//*YL*
	void HideNewStatus(BOOL bEnable);
	void ParseCommand(CString sCommand);

private:
	void DecodeCDBCmd(int iValSelected);
	void DecodeCDLString(CString strEqValue);
	void ClearAllStatus();
	void ClearCurrentStatus();
	void AddToCmdList(CString sEquipID);
	void SendEquipmentControl(CString sEquipID);
	void SendMultiEquipmentControl();
	void LineMsgOutput(CString &sMsgOut);
	void DisplayResult(CString sReply);
	void LineMsgOutput(CString &sMsgOut, const CGlobeVar::ST_TTD &stTtd);
	void SetNewTTDDefaultVMS(CString EquipmentID);
	bool IsEqtInMultiDefaultList(CString equipID);

	bool bPPEdit;
	bool bBtnStatus;
	bool bGisEC;
	CString sFlashingDesc[4];
public:

//    BOOL ShrinkDialog();
// Dialog Data
	//{{AFX_DATA(CTTDControlDlg)
	enum { IDD = IDD_DLG_TTD_CTL };
	CStatic	m_cCDLRes;
	CStatic	m_cCDBRes;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CStatic	m_NewAlt1;
	CStatic	m_NewLine1;
	CStatic	m_NewFlash;
	CStatic	m_NewAlt2;
	CButton	m_Default;
	CStatic	m_CurLine1;
	CStatic	m_CurFlash;
	CStatic	m_CurBright;
	CStatic	m_CurAlt2;
	CStatic	m_CurAlt1;
	CString	m_sOpeState;
	int		m_nBrightness;
	BOOL	m_bFlashMode;
	CStatic	 m_CurDest1;
	CStatic	 m_CurDest1a;
	CStatic	 m_CurDest2;
	CStatic	 m_CurDest2a;
	CStatic	 m_CurDest3;
	CStatic	 m_CurDest3a;
	CStatic	 m_CurTime1;
	CStatic	 m_CurTime1a;
	CStatic	 m_CurTime2;
	CStatic	 m_CurTime2a;
	CStatic	 m_CurTime3;
	CStatic	 m_CurTime3a;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTTDControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTTDControlDlg)
	afx_msg void OnApply();
	afx_msg void OnVmsLib();
	virtual BOOL OnInitDialog();
	afx_msg void OnRadioBrightness();
	afx_msg void OnDefault();
	afx_msg void OnCancel();
	afx_msg void OnViewGis();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TTDCONTROLDLG_H__40D77989_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
