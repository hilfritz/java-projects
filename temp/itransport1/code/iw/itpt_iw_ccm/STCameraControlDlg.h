#if !defined(AFX_STCAMERACONTROLDLG_H__0081126C_4DA4_4BE9_B921_D207740CA0E4__INCLUDED_)
#define AFX_STCAMERACONTROLDLG_H__0081126C_4DA4_4BE9_B921_D207740CA0E4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STCameraControlDlg.h : header file
//

#include "PMCSDialog.h"
#include "CameraExpresswaySurveillance.h"
/////////////////////////////////////////////////////////////////////////////
// CSTCameraControlDlg dialog


class CSTCameraControlDlg : public CPMCSDialog
{
// Construction
public:
	CSTCameraControlDlg(CWnd* pParent = NULL);   // standard constructor
    void DoAction(CString sType, CString sCommand);
	
	ST_PTZ stCurStatus;
	ST_PTZ stNewStatus;

	CString sSelEquipID;
	CString	sSelEquipCmd;

	int ShowCurrentStatus(ST_PTZ stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	ST_PTZ GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CSTCameraControlDlg)
	enum { IDD = IDD_DLG_ST_CAMERA_CTL };
	CStatic	m_cCDDRes;
	CComboBox	m_MonitorList;
	CComboBox	m_PositionSel;
	CStatic	m_cCDPRes;
	CStatic	m_Mark;
	CStatic	m_cOpeState;
	CString	m_sOpeState;
	CString	m_sLockStatus;
	int		m_nPosition;
	int		m_nEnable;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTCameraControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTCameraControlDlg)
		virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnDefault();
	afx_msg void OnViewGis();
	virtual BOOL OnInitDialog();
	afx_msg void OnEditchangeComboMonitor();
	afx_msg void OnSelchangeComboMonitor();
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
		private:
	CString GetMonitorID(CString sName);
	void SendMontiorControl(CString sEquipID);
	void LoadMonitorList();
	void ClearCurrentStatus();
	bool bPPEdit;
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);
	bool bGisEC;

	CArray <CGlobeVar::ST_VideoMonitorInfoStruct, CGlobeVar::ST_VideoMonitorInfoStruct> aVideoMonitorInfo;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STCAMERACONTROLDLG_H__0081126C_4DA4_4BE9_B921_D207740CA0E4__INCLUDED_)
