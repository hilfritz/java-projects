/******************************************************************************************/
/* 										AvalancheDlg.h									  */
/*----------------------------------------------------------------------------------------*/ 
/* This class is to implement EMAS avalanche filtering function for IW					  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors : ZhuoLiang, KokWee															  */
/* Created :																			  */
/******************************************************************************************/

#if !defined(AFX_AVALANCHEDLG_H__2373D546_6CC3_4EB1_81B4_32CB070600FB__INCLUDED_)
#define AFX_AVALANCHEDLG_H__2373D546_6CC3_4EB1_81B4_32CB070600FB__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// AvalancheDlg.h : header file
//


#include "CorbaIwClient.h"
#include "GlobeVar.h"
#include "ControllableDialog.h"			//*YL*			
#include "EquipCtrlSubDlg.h"			//*YL*


/////////////////////////////////////////////////////////////////////////////
// CAvalancheDlg dialog

class CAvalancheDlg : public CControllableDialog
{
// Construction
public:
	CAvalancheDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CAvalancheDlg)
	enum { IDD = IDD_DLG_AVALANCHE };
	CButton	m_AvalancheApply;
	CStatic	m_cAVARes;
	CButton	m_ChkAll;
	CButton	m_ChkVentilation;
	CButton	m_ChkPower;
	CButton	m_ChkLighting;
	CButton	m_ChkFire;
	CButton	m_ChkDrainage;
	CButton	m_ChkDoorStairCase;
	CButton	m_ChkCommunication;
	CButton	m_ChkAircon;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CAvalancheDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CAvalancheDlg)
	afx_msg void OnAvalancheApply();
	virtual BOOL OnInitDialog();
	afx_msg void OnAllCheck();
	virtual void OnCancel();
	afx_msg void OnDoorstaircaseCheck();
	afx_msg void OnLightingCheck();
	afx_msg void OnAirconCheck();
	afx_msg void OnDrainageCheck();
	afx_msg void OnPowerCheck();
	afx_msg void OnCommunicationCheck();
	afx_msg void OnFireCheck();
	afx_msg void OnVentilationCheck();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

public:
    struct ST_AvalanchFilter {
						short rVentilation;
                        short rDoorAndStaircase;
                        short rAircon;
                        short rLighting;
                        short rDrainage;
                        short rPower;
                        short rCommunication;
                        short rFire;
    };
	
	ST_AvalanchFilter stAvalanchFilter;
	void SendReplyMsg(const char *CmdID, long ReplyCode);
	void DisplayResult(CString sReply);

	CArray<CEquipCtrlSubDlg::CmdReplyList, CEquipCtrlSubDlg::CmdReplyList> cmdReplyList;
};


//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_AVALANCHEDLG_H__2373D546_6CC3_4EB1_81B4_32CB070600FB__INCLUDED_)
