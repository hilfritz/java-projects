#if !defined(AFX_SGTEVMSCTRLDLG_H__134C06A0_8932_4EFC_B8D7_C403623DACBD__INCLUDED_)
#define AFX_SGTEVMSCTRLDLG_H__134C06A0_8932_4EFC_B8D7_C403623DACBD__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTEVMSCtrlDlg.h : header file
//
#include "ImageArea.h"
#include "VMSDialog.h"
#include "IWErrorLog.h"
/////////////////////////////////////////////////////////////////////////////
// CSGTEVMSCtrlDlg dialog

class CSGTEVMSCtrlDlg : public CVMSDialog
{
// Construction
public:
	CSGTEVMSCtrlDlg(CWnd* pParent = NULL);   // standard constructor
	void ParseCommand(CString sCommand);
	
	
	void DoAction(CString sType, CString sCommand);
	
	int ShowCurrentStatus(CGlobeVar::EVMS_PAGE   stEVMS);
	void ShowNewStatus(CGlobeVar::EVMS_PAGE   stPage);	
	
	void HideCurrentStatus(BOOL bHide); 
	
	void HideNewStatus(BOOL bEnable);
	
	CString GetPctgmName(unsigned short rCode);	
	CGlobeVar::EVMS_PAGE GetCurrentStatus();
	
	CGlobeVar::EVMS_PAGE stCurStatus;
	CGlobeVar::EVMS_PAGE stNewStatus;
    CGlobeVar::EVMS_PAGE stBlankStatus;
    CGlobeVar::EVMS_ST stCurEVMS;
	
	CGlobeVar::ST_T_EVMS stNewEVMS;
	
    CArray < CGlobeVar::EVMS_PAGE, CGlobeVar::EVMS_PAGE > aCurStatus;
    CArray < CGlobeVar::EVMS_PAGE, CGlobeVar::EVMS_PAGE > aNewStatus;
	
	
    void GetCurrentPage(CGlobeVar::EVMS_ST stEVMS);
	void GetNewPage(CGlobeVar::ST_T_EVMS stEVMS) ;
	
	CGlobeVar::EVMS_PAGE GetStringStatus(CString stVMS);  
	void GetStringPage(CString stVMS) ; 
	void ShowStringStatus(CGlobeVar::EVMS_PAGE stPage) ;
	
	void ClearCurStatus();
	void ClearNewStatus(); 
	
	
	CIWErrorLog log;
	CString sSelEquipID;
	CString sSelEquipCmd;
private:
	
	void DecodeDimCmd(int iValSelected);
	void ClearCurrentStatus();
	void ClearAllStatus();
	void AddToCmdList(CString sEquipID);
	void SendEquipmentControl(CString sEquipID);
	
	void DisplayResult(CString sReply);
    
	
	
	bool bBtnStatus;
	bool bGisEC;
	bool bPPEdit;
	bool bTagging;
	CString sFlashingDesc[2];

// Dialog Data
	//{{AFX_DATA(CSGTEVMSCtrlDlg)
	enum { IDD = IDD_DLG_SGT_EVMS_CTL };
	CStatic	m_cOpeState;
	CStatic	m_cDispRes;
	CStatic	m_cDimRes;
	CImageArea	m_NewIcon;
	CImageArea	m_CurIcon;
	CStatic	m_CurLine1;
	CStatic	m_CurLine2;
	CStatic	m_CurLine3;
	CStatic	m_NewLine1;
    CStatic	m_NewLine2;
	CStatic	m_NewLine3;
	CStatic	m_NewFlash;
	CStatic	m_CurFlash;
	CStatic	m_CurBright;
	CString	m_sOpeState;
	int		m_nBrightness;
	int		m_iPage;
	int		m_iNewPage;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTEVMSCtrlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTEVMSCtrlDlg)
	afx_msg void OnApply();
	afx_msg void OnVmsLib();
	afx_msg void OnRadioBrightness();
	virtual BOOL OnInitDialog();
	afx_msg void OnDefault();
	afx_msg void OnCancel();
	afx_msg void OnViewGis();
	afx_msg void OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar);
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SGTEVMSCTRLDLG_H__134C06A0_8932_4EFC_B8D7_C403623DACBD__INCLUDED_)
