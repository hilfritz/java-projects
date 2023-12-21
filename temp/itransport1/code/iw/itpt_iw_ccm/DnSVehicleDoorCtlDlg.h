#if !defined(AFX_DNSVEHICLEDOORCTLDLG_H__813E49A0_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
#define AFX_DNSVEHICLEDOORCTLDLG_H__813E49A0_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DnSVehicleDoorCtlDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CDnSVehicleDoorCtlDlg dialog

class CDnSVehicleDoorCtlDlg : public CPMCSDialog
{
// Construction
public:
	CDnSVehicleDoorCtlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	CGlobeVar::ST_VDO stCurStatus;
	CGlobeVar::ST_VDO stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;
	int ShowCurrentStatus(CGlobeVar::ST_VDO stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);
	CGlobeVar::ST_VDO GetCurrentStatus();

// Dialog Data
	//{{AFX_DATA(CDnSVehicleDoorCtlDlg)
	enum { IDD = IDD_DLG_DnS_VDOOR_CTL };
	CStatic	m_TagMode;
	CStatic	m_cCDDRes;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CString	m_strCurStatus;
	CString	m_sOpeState;
	int		m_nClose;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDnSVehicleDoorCtlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDnSVehicleDoorCtlDlg)
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	virtual void OnOK();
	afx_msg void OnViewGis();
	afx_msg void OnBtnDefault();
	afx_msg void OnClose();
	afx_msg void OnOpen();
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

#endif // !defined(AFX_DNSVEHICLEDOORCTLDLG_H__813E49A0_4EAA_11D7_8D1D_00B0D0A11347__INCLUDED_)
