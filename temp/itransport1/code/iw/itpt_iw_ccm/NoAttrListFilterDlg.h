#if !defined(AFX_NOATTRLISTFILTERDLG_H__84820362_FB33_499B_882F_C4FA38EE6724__INCLUDED_)
#define AFX_NOATTRLISTFILTERDLG_H__84820362_FB33_499B_882F_C4FA38EE6724__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// NoAttrListFilterDlg.h : header file
//

#include "ControllableDialog.h"	
#include "ZoneManager.h"

/////////////////////////////////////////////////////////////////////////////
// CNoAttrListFilterDlg dialog

#define NoOfEqpt 11 //Zhenbiao modified for SGT version

class CNoAttrListFilterDlg : public CControllableDialog
{
// Construction
public:
	CNoAttrListFilterDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CNoAttrListFilterDlg)
	enum { IDD = IDD_DLG_NOATTR_LIST_FILTER };
	CButton	m_chk_wvt;
	CButton	m_chk_sgt; //Zhenbiao added for SGT version
	CButton	m_chk_zone_8;
	CButton	m_chk_zone_7;
	CButton	m_chk_zone_6;
	CButton	m_chk_zone_all;
	CButton	m_chk_zone_5;
	CButton	m_chk_zone_4;
	CButton	m_chk_zone_3;
	CButton	m_chk_zone_2;
	CButton	m_chk_zone_1;
	CButton	m_chk_cte;
	CButton	m_chk_fct;
	CButton	m_chk_eqpt_all;
	CButton	m_chk_tid;
	CButton	m_chk_tmd;
	CButton	m_chk_ted;
	CButton	m_chk_ttd;
	CButton	m_chk_tsd;
	CButton	m_chk_lus;
	CButton	m_chk_tip;
	CButton	m_chk_tep;
	CButton	m_chk_ttp;
	CButton	m_chk_tsp;
	CButton	m_chk_tic;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CNoAttrListFilterDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation

public:
		void Check_All_Eqpt(); 
		void Check_Not_All_Eqpt(); 
		void Check_All_Zone(); 
		void Check_Not_All_Zone(); 

		bool SetZoneFilter(int zone_id);
		bool SetEqptTypeFitler(CString strType);
		void InitFilter();
		
		bool bEqptAll;
		
		bool bEqptType[NoOfEqpt];
		
		bool bZone[NoOfZone];

		bool bZoneAll;

protected:

	// Generated message map functions
	//{{AFX_MSG(CNoAttrListFilterDlg)
		// NOTE: the ClassWizard will add member functions here
	virtual BOOL OnInitDialog();
	afx_msg void OnCheckZoneAll();
	afx_msg void OnCheckEqptAll();
	virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void InitZoneFilter();
	void InitEqptFilter();
	ZoneManager m_zoneManager;
};

//{{AFX_INSERT_LOCATION}}


// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_NOATTRLISTFILTERDLG_H__84820362_FB33_499B_882F_C4FA38EE6724__INCLUDED_)
