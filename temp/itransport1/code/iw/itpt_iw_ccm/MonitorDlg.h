#if !defined(AFX_MONITORDLG_H__04FD23DE_A7B8_4870_A058_1B7BE997705A__INCLUDED_)
#define AFX_MONITORDLG_H__04FD23DE_A7B8_4870_A058_1B7BE997705A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// MonitorDlg.h : header file
//
#include "PMCSDialog.h"
/////////////////////////////////////////////////////////////////////////////
// CMonitorDlg dialog

class ST_MON
{
public:
	CString State;

	long cdd_ack;
public:
	ST_MON ()
	{
		State = _T("");

		cdd_ack = 87;
				
	}
	
	CString GetStatus(ST_MON stMon)
	{
		stMon.State = State;
		stMon.cdd_ack = cdd_ack;
		
		return stMon.State;
	}
	
};

class CMonitorDlg : public CPMCSDialog
{
// Construction
public:
	CMonitorDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	
	ST_MON stCurStatus;
	ST_MON stNewStatus;
	CString sSelEquipID;
	int ShowCurrentStatus(ST_MON stTed);
	void HideCurrentStatus(BOOL bHide); 

	void HideNewStatus(BOOL bEnable);

	ST_MON GetCurrentStatus();
	CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> aEMASEqtInfo;
// Dialog Data
	//{{AFX_DATA(CMonitorDlg)
	enum { IDD = IDD_DLG_MONITOR };
	CButton	m_Default;
	CStatic	m_cCDDRes;
	CComboBox	m_cCameraList;
	CStatic	m_cOpeState;
	CString	m_sOpeState;
	CString	m_sTextToDisplay;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CMonitorDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CMonitorDlg)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnDefault();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void ClearCurrentStatus();
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);


};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_MONITORDLG_H__04FD23DE_A7B8_4870_A058_1B7BE997705A__INCLUDED_)
