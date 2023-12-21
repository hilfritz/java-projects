#if !defined(AFX_TRAFFICALERTCFGDLG_H__15B86C7E_D80D_4BC3_A9D5_20E885C0BF0D__INCLUDED_)
#define AFX_TRAFFICALERTCFGDLG_H__15B86C7E_D80D_4BC3_A9D5_20E885C0BF0D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TrafficAlertCfgDlg.h : header file
//


#define ALERT_VIEW_FILTER_NONE			0x0000
#define ALERT_VIEW_FILTER_ALL			0xFFFFF7F

#define ALERT_VIEW_FILTER_SOURCE_ALL	0x007F
#define ALERT_VIEW_FILTER_SOURCE_AID	0x0001
#define ALERT_VIEW_FILTER_SOURCE_DET	0x0002
#define ALERT_VIEW_FILTER_SOURCE_FCT	0x0004
#define ALERT_VIEW_FILTER_SOURCE_SOS	0x0008
#define ALERT_VIEW_FILTER_SOURCE_UCD	0x0010
#define ALERT_VIEW_FILTER_SOURCE_CLA	0x0020
#define ALERT_VIEW_FILTER_SOURCE_EA	    0x0040


#define ALERT_VIEW_FILTER_ZONE_ALL		0xFFFFF00
#define ALERT_VIEW_FILTER_TUNNEL		0x0100
#define ALERT_VIEW_FILTER_ZONE_1		0x0200
#define ALERT_VIEW_FILTER_ZONE_2		0x0400
#define ALERT_VIEW_FILTER_ZONE_3		0x0800
#define ALERT_VIEW_FILTER_ZONE_4		0x1000
#define ALERT_VIEW_FILTER_ZONE_5		0x2000
#define ALERT_VIEW_FILTER_ZONE_6		0x4000
#define ALERT_VIEW_FILTER_FCT	     	0x8000
#define ALERT_VIEW_FILTER_WVT			0x10000
#define ALERT_VIEW_FILTER_SGT			0x20000
#define ALERT_VIEW_FILTER_EAC_50		0x40000
#define ALERT_VIEW_FILTER_EAC_51		0x80000
#define ALERT_VIEW_FILTER_EAC_52		0x100000
#define ALERT_VIEW_FILTER_EAC_53		0x200000
#define ALERT_VIEW_FILTER_EAC_54		0x400000
#define ALERT_VIEW_FILTER_EAC_55		0x800000
#define ALERT_VIEW_FILTER_EAC_56		0x1000000
#define ALERT_VIEW_FILTER_EAC_57		0x2000000
#define ALERT_VIEW_FILTER_EAC_58		0x4000000
#define ALERT_VIEW_FILTER_EAC_59		0x8000000


#include "ControllableDialog.h"		//*YL*


/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertCfgDlg dialog

class CTrafficAlertCfgDlg : public CControllableDialog
{
// Construction
public:
	CTrafficAlertCfgDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CTrafficAlertCfgDlg)
	enum { IDD = IDD_DLG_TRAFFIC_ALERT_CGF };
	CButton	m_trafficAlertCfgEA;
	CButton	m_trafficAlertCfgZone6;
	CButton	m_trafficAlertCfgZoneFCT;   
	CButton m_trafficAlertCfgZoneWVT;
	CButton m_trafficAlertCfgZoneSGT;
	CButton	m_trafficAlertCfgDETFCT;    
	CButton	m_trafficAlertCfgCLA;
	CButton	m_trafficAlertCfgUCD;
	CButton	m_trafficAlertCfgDET;
	CButton	m_trafficAlertCfgAID;
	CButton	m_trafficAlertCfgAllSources;
	CButton	m_trafficAlertCfgAllZones;
	CButton	m_trafficAlertCfgSOS;
	CButton	m_trafficAlertCfgZone5;
	CButton	m_trafficAlertCfgTunnel;
	CButton	m_trafficAlertCfgZone4;
	CButton	m_trafficAlertCfgZone3;
	CButton	m_trafficAlertCfgZone2;
	CButton	m_trafficAlertCfgZone1;
	CButton m_trafficAlertCfgEAC50;
	CButton m_trafficAlertCfgEAC51;
	CButton m_trafficAlertCfgEAC52;
	CButton m_trafficAlertCfgEAC53;
	CButton m_trafficAlertCfgEAC54;
	CButton m_trafficAlertCfgEAC55;
	CButton m_trafficAlertCfgEAC56;
	CButton m_trafficAlertCfgEAC57;
	CButton m_trafficAlertCfgEAC58;
	CButton m_trafficAlertCfgEAC59;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTrafficAlertCfgDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

	void CheckSourceHandler();
	void CheckZoneHandler();
	void CheckEACHandler();
	//void CheckAllHandler();

public:
	unsigned int iTrafficAlertFilterCode;
	CString sCaller;

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTrafficAlertCfgDlg)
	afx_msg void OnTrafficAlertCheckAllSource();
	afx_msg void OnTrafficAlertCheckAllZone();
	afx_msg void OnTrafficAlertCheckAllEAC();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TRAFFICALERTCFGDLG_H__15B86C7E_D80D_4BC3_A9D5_20E885C0BF0D__INCLUDED_)
