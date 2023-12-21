#if !defined(AFX_CAMERACTLDLG_H__71307C50_44AF_11D7_8D18_00B0D0A11347__INCLUDED_)
#define AFX_CAMERACTLDLG_H__71307C50_44AF_11D7_8D18_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CameraCtlDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CCameraCtlDlg dialog
#include "ReportCtrl.h"
#include "ControllableDialog.h"
#include "CameraExpresswaySurveillance.h"	// Added by ClassView

class CCameraCtlDlg : public CPMCSDialog
{
// Construction
public:
	CCameraCtlDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CCameraCtlDlg)
	enum { IDD = IDD_DLG_CAMERA_CTL };
	CStatic	m_cCDDRes;
	CComboBox	m_MonitorList;
	CEdit	m_CurPosSel;
	CStatic	m_cCDPRes;
	CStatic	m_Mark;
	CStatic	m_cOpeState;
	CString	m_sOpeState;
	CString	m_sLockStatus;
	int		m_nEnable;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CCameraCtlDlg)
	public:
	virtual BOOL Create(LPCTSTR lpszClassName, LPCTSTR lpszWindowName, DWORD dwStyle, const RECT& rect, CWnd* pParentWnd, UINT nID, CCreateContext* pContext = NULL);
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual void PreSubclassWindow();
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CCameraCtlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	afx_msg void OnEditchangeComboMonitor();
	afx_msg void OnSelchangeComboMonitor();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	int ShowCurrentStatus(ST_PTZ stTed);
	void SendEquipmentControl(CString sEquipID);
	void DoAction(CString sType, CString sCommand);
	void ClearCurrentStatus();
	ST_PTZ GetCurrentStatus();
	void AddToCmdList(CString sEquipID);
	void HideCurrentStatus(BOOL bHide);
	void HideNewStatus(BOOL bHide);
	void SelectCamera(UINT nID);

private:
	CString GetMonitorID(CString sName);
	void SendMontiorControl(CString sEquipID);
	void LoadMonitorList();
	void DisplayResult(CString sReply);
	ST_PTZ stCurStatus;
	ST_PTZ stNewStatus;
	bool bGisEC;
	bool bPPEdit;
	int m_nPosition;
	CString sSelEquipID;
	CString sSelEquipCmd;
	CArray <CGlobeVar::ST_VideoMonitorInfoStruct, CGlobeVar::ST_VideoMonitorInfoStruct> aVideoMonitorInfo;
	CString ConvertJEYEMonitorID(CString sID);
	CString ConvertMonitorIDJEYE(CString sID);
	
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CAMERACTLDLG_H__71307C50_44AF_11D7_8D18_00B0D0A11347__INCLUDED_)
