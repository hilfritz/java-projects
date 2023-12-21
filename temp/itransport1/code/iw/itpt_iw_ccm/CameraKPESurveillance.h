#if !defined(AFX_CAMERAKPESURVEILLANCE_H__9D35685C_0F41_4B69_AC67_A3AEDA8965A3__INCLUDED_)
#define AFX_CAMERAKPESURVEILLANCE_H__9D35685C_0F41_4B69_AC67_A3AEDA8965A3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CameraKPESurveillance.h : header file
//

#include "CameraExpresswaySurveillance.h"

/////////////////////////////////////////////////////////////////////////////
// CCameraKPESurveillance dialog

class CCameraKPESurveillance : public CPMCSDialog
{
// Construction
public:
	CCameraKPESurveillance(CWnd* pParent = NULL);   // standard constructor
   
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
	//{{AFX_DATA(CCameraKPESurveillance)
	enum { IDD = IDD_DLG_CAMERA_KPE_SURVEILLANCE };
	CStatic	m_cCDDRes;
	CComboBox	m_MonitorList;
	CComboBox	m_PositionSel;
	CStatic	m_cCDPRes;
	CStatic	m_Mark;
	CStatic	m_cOpeState;
	CString	m_sOpeState;
	
	int		m_nPosition;

		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CCameraKPESurveillance)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
    virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnDefault();
	afx_msg void OnViewGis();
	virtual BOOL OnInitDialog();
	afx_msg void OnEditchangeComboMonitor();
	afx_msg void OnSelchangeComboMonitor();
	// Generated message map functions
	//{{AFX_MSG(CCameraKPESurveillance)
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
    CString ConvertKPEMonitorID(CString sID);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CAMERAKPESURVEILLANCE_H__9D35685C_0F41_4B69_AC67_A3AEDA8965A3__INCLUDED_)
