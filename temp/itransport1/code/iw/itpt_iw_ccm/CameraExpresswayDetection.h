#if !defined(AFX_CAMERAEXPRESSWAYDETECTION_H__7DEBE16D_6AD6_426C_B7F2_BE75105C24C5__INCLUDED_)
#define AFX_CAMERAEXPRESSWAYDETECTION_H__7DEBE16D_6AD6_426C_B7F2_BE75105C24C5__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CameraExpresswayDetection.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CCameraExpresswayDetection dialog
class ST_DET
{
public:
	CString State;
	bool bSti;
	bool bStq;

	long cdd_ack;
public:
	ST_DET ()
	{
		State = _T("");
		bSti = false;
		bStq = false;

		cdd_ack = 87;
	}
	
	
	ST_DET GetStatus(ST_DET stDet)
	{
		stDet.bSti = bSti;
		stDet.bStq = bStq;
		stDet.State = State;

		stDet.cdd_ack = cdd_ack;
			
		return stDet;
	}
	
};
class CCameraExpresswayDetection : public CPMCSDialog
{
// Construction
public:
	CCameraExpresswayDetection(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	ST_DET stCurStatus;
	ST_DET stNewStatus;
	CString sSelEquipID;
	int ShowCurrentStatus(ST_DET stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	ST_DET GetCurrentStatus();
// Dialog Data
	//{{AFX_DATA(CCameraExpresswayDetection)
	enum { IDD = IDD_DLG_CAMERA_EXPRESSWAY_DETECTION };
	CStatic	m_cCDDRes;
	CComboBox	m_MonitorList;
	CStatic	m_cOpeState;
	CString	m_sOpeState;
	CString	m_sPI;
	CString	m_sQLE;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CCameraExpresswayDetection)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CCameraExpresswayDetection)
	afx_msg void OnViewGis();
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	void DisplayResult(CString sReply);
	CString GetMonitorID(CString sName);
	void LoadMonitorList();
	void ClearCurrentStatus();
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	bool bGisEC;

	CArray <CGlobeVar::ST_VideoMonitorInfoStruct, CGlobeVar::ST_VideoMonitorInfoStruct> aVideoMonitorInfo;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CAMERAEXPRESSWAYDETECTION_H__7DEBE16D_6AD6_426C_B7F2_BE75105C24C5__INCLUDED_)
