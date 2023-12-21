/******************************************************************************************/
/* 										TtdThresholdDlg.h								  */
/*----------------------------------------------------------------------------------------*/ 
/* This class is to implement EMAS TTD equipment travel time threshold					  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors : KokWee																		  */
/* Created :																			  */
/******************************************************************************************/
#if !defined(AFX_TTDTHRESHOLDDLG_H__4B253434_FD1F_4026_8284_16DBDF513D0E__INCLUDED_)
#define AFX_TTDTHRESHOLDDLG_H__4B253434_FD1F_4026_8284_16DBDF513D0E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TtdThresholdDlg.h : header file
//
#include "ReportCtrl.h"


#include "GlobeVar.h"	//*YL*
#include "MainFrm.h"	//*YL*


/////////////////////////////////////////////////////////////////////////////
// CTtdThresholdDlg dialog

class CTtdThresholdDlg : public CControllableDialog
{
// Construction
public:
	CTtdThresholdDlg(CWnd* pParent = NULL);   // standard constructor


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTtdThresholdDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

	
//*YL*--------------------------------------------------------------
public:
	CString sTTDID;
	int iDataBufIdx;
	CArray <CGlobeVar::ST_TTDThresholdStruct, CGlobeVar::ST_TTDThresholdStruct> aTTDThresholdList;
//*YL*--------------------------------------------------------------
	
	
// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTtdThresholdDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnClickTtdEqtList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnThresholdApply();
	afx_msg void OnChangeThreshold1Edit();
	afx_msg void OnChangeThreshold2Edit();
	afx_msg void OnChangeThreshold3Edit();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg void OnChangeThreshold4Edit();
	afx_msg void OnChangeThreshold5Edit();
	afx_msg void OnChangeThreshold6Edit();
	afx_msg void OnItemchangedTtdeqtList(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	// Dialog Data
	//{{AFX_DATA(CTtdThresholdDlg)
	enum { IDD = IDD_DLG_TTD_THRESHOLD };
	CReportCtrl	m_TTDEqtList;
	int		m_MaxThreshold1;
	int		m_MaxThreshold2;
	int		m_MaxThreshold3;
	int		m_MinThreshold1;
	int		m_MinThreshold2;
	int		m_MinThreshold3;
	int		m_Threshold1;
	int		m_Threshold2;
	int		m_Threshold3;
	CString	m_Destination3;
	CString	m_Destination1;
	CString	m_Destination2;
	CString	m_Destination4;
	CString	m_Destination5;
	CString	m_Destination6;
	int		m_MaxThreshold4;
	int		m_MaxThreshold5;
	int		m_MaxThreshold6;
	int		m_MinThreshold4;
	int		m_MinThreshold5;
	int		m_MinThreshold6;
	int		m_Threshold4;
	int		m_Threshold5;
	int		m_Threshold6;
	CString     m_sRecords;
	//}}AFX_DATA
	CSpinButtonCtrl	m_ThresholdSpin1;
	CSpinButtonCtrl	m_ThresholdSpin2;
	CSpinButtonCtrl	m_ThresholdSpin3;
	CSpinButtonCtrl	m_ThresholdSpin4;
	CSpinButtonCtrl	m_ThresholdSpin5;
	CSpinButtonCtrl	m_ThresholdSpin6;
	float		max_factor; //added ver 6.29 by H.B.
	float		min_factor;	//added ver 6.29 by H.B.

private:
	void UpdateSelection();
	void GetTTDEqtList();
	void ComputeThreshold();
	void ResetThresholdEditBox();
	void GetTTDDestinations(CString eqtID);
	void GetThresholdFactor(); //added ver 6.29 by H.B. 

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TTDTHRESHOLDDLG_H__4B253434_FD1F_4026_8284_16DBDF513D0E__INCLUDED_)
