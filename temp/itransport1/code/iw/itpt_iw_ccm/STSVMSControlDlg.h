#if !defined(AFX_STSVMSCONTROLDLG_H__75ED2C7C_CFF8_4569_983B_053FE46D42C4__INCLUDED_)
#define AFX_STSVMSCONTROLDLG_H__75ED2C7C_CFF8_4569_983B_053FE46D42C4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STSVMSControlDlg.h : header file
//
#include "ImageArea.h"
#include "VMSDialog.h"
#include "IWErrorLog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTSVMSControlDlg dialog

struct FCTAVMSMultiDefault
{
	CString eqtid;
	CGlobeVar::ST_T_SVMS fctavms;
	CGlobeVar::SVMS_PAGE fctavmsstatus;
};

class CSTSVMSControlDlg : public CVMSDialog
{
// Construction
public:
	CSTSVMSControlDlg(CWnd* pParent = NULL);   // standard constructor
   
	void ParseCommand(CString sCommand);


	void DoAction(CString sType, CString sCommand);

	int ShowCurrentStatus(CGlobeVar::SVMS_PAGE   stSVMS);
	void ShowNewStatus(CGlobeVar::SVMS_PAGE   stPage);	

	void HideCurrentStatus(BOOL bHide); 
	
	void HideNewStatus(BOOL bEnable);

	CString GetPctgmName(unsigned short rCode);	
	CGlobeVar::SVMS_PAGE GetCurrentStatus();

	CGlobeVar::SVMS_PAGE stCurStatus;
	CGlobeVar::SVMS_PAGE stNewStatus;
    CGlobeVar::SVMS_PAGE stBlankStatus;
    CGlobeVar::SVMS_ST stCurSVMS;

	CGlobeVar::ST_T_SVMS stNewSVMS;

    CArray < CGlobeVar::SVMS_PAGE, CGlobeVar::SVMS_PAGE > aCurStatus;
    CArray < CGlobeVar::SVMS_PAGE, CGlobeVar::SVMS_PAGE > aNewStatus;
   

    void GetCurrentPage(CGlobeVar::SVMS_ST stSVMS);
	void GetNewPage(CGlobeVar::ST_T_SVMS stSVMS) ;
  
	CGlobeVar::SVMS_PAGE GetStringStatus(CString stVMS);  
	void GetStringPage(CString stVMS) ; 
	void ShowStringStatus(CGlobeVar::SVMS_PAGE stPage) ;

	void ClearCurStatus();
	void ClearNewStatus(); 


	CString sSelEquipID;
	CString sSelEquipCmd;

	bool bMutipleEqt;
	CString m_MultipleEqt;
	std::vector<FCTAVMSMultiDefault> m_MultiDefault;
	std::vector<CString> FailedEqt;
private:
	void ShowErrorDialog(CString);
	void DecodeDimCmd(int iValSelected);
	void ClearCurrentStatus();
	void ClearAllStatus();
	void AddToCmdList(CString sEquipID);
	void SendEquipmentControl(CString sEquipID);
	void SendMultiEquipmentControl();
	void DisplayResult(CString sReply);
	void SetNewFCTDefaultAVMS(CString EquipmentID);
	bool IsEqtInMultiDefaultList(CString equipID);
    
	CIWErrorLog log;
	
	bool bBtnStatus;
	bool bGisEC;
	bool bPPEdit;
	CString sFlashingDesc[2];
	int iCurTotalPages;
    int iNewTotalPages;
// Dialog Data
	//{{AFX_DATA(CSTSVMSControlDlg)
	enum { IDD = IDD_DLG_ST_SVMS_CTL };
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
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTSVMSControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTSVMSControlDlg)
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

#endif // !defined(AFX_STSVMSCONTROLDLG_H__75ED2C7C_CFF8_4569_983B_053FE46D42C4__INCLUDED_)
