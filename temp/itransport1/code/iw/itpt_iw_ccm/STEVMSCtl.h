#if !defined(AFX_STEVMSCTL_H__D18C2336_4EE0_43B2_B961_FE88581F461A__INCLUDED_)
#define AFX_STEVMSCTL_H__D18C2336_4EE0_43B2_B961_FE88581F461A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STEVMSCtl.h : header file
//
#include "ImageArea.h"
#include "VMSDialog.h"
#include "IWErrorLog.h"
/////////////////////////////////////////////////////////////////////////////
// CSTEVMSCtl dialog
/*----------------------------------WangDa created for WVT version------------------------------*/

struct WVTEVMSMultiDefault
{
	CString eqtid;
	CGlobeVar::ST_T_EVMS wvtevms;
	CGlobeVar::EVMS_PAGE wvtevmsstatus;
};

class CSTEVMSCtl : public CVMSDialog
{
// Construction
public:
	CSTEVMSCtl(CWnd* pParent = NULL);   // standard constructor
   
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

	bool bMutipleEqt;
	CString m_MultipleEqt;
	std::vector<WVTEVMSMultiDefault> m_MultiDefault;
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
	void SetNewWVTDefaultEVMS(CString EquipmentID);
	bool IsEqtInMultiDefaultList(CString equipID);
	
	
	bool bBtnStatus;
	bool bGisEC;
	bool bPPEdit;
	bool bTagging;
	CString sFlashingDesc[2];
   
// Dialog Data
	//{{AFX_DATA(CSEVMSCtl)
	enum { IDD = IDD_DLG_ST_EVMS_CTL };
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
	//{{AFX_VIRTUAL(CSTEVMSCtl)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTEVMSCtl)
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

#endif // !defined(AFX_STEVMSCTL_H__D18C2336_4EE0_43B2_B961_FE88581F461A__INCLUDED_)
