#if !defined(AFX_CAMERAEXPRESSWAYSURVEILLANCE_H__73A9E476_3992_43A0_91E7_27BC6557C797__INCLUDED_)
#define AFX_CAMERAEXPRESSWAYSURVEILLANCE_H__73A9E476_3992_43A0_91E7_27BC6557C797__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CameraExpresswaySurveillance.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CCameraExpresswaySurveillance dialog
class ST_PTZ
{
public:
	CString State;
	bool bLock;

	long cdd_ack; // for monitor control
	long cdp_ack; // for camera  control
public:
	ST_PTZ ()
	{
		State = _T("");
		bLock = false;
		
		cdd_ack = 87;
		cdp_ack = 87;
	}
	
	ST_PTZ GetStatus(ST_PTZ stPtz)
	{
		stPtz.bLock = bLock;
		stPtz.State = State;

		stPtz.cdd_ack = cdd_ack;
		stPtz.cdp_ack = cdp_ack;

		return stPtz;
	}
	
};

class CCameraExpresswaySurveillance : public CPMCSDialog
{
// Construction
public:
	CCameraExpresswaySurveillance(CWnd* pParent = NULL);   // standard constructor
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
	//{{AFX_DATA(CCameraExpresswaySurveillance)
	enum { IDD = IDD_DLG_CAMERA_EXPRESSWAY_SURVEILLANCE };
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
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CCameraExpresswaySurveillance)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CCameraExpresswaySurveillance)
	virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnDefault();
	afx_msg void OnViewGis();
	virtual BOOL OnInitDialog();
	afx_msg void OnEditchangeComboMonitor();
	afx_msg void OnSelchangeComboMonitor();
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

#endif // !defined(AFX_CAMERAEXPRESSWAYSURVEILLANCE_H__73A9E476_3992_43A0_91E7_27BC6557C797__INCLUDED_)
