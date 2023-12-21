#if !defined(AFX_STBVMSCONTROLDLG_H__75ED2C7C_CFF8_4569_983B_053FE46D42C4__INCLUDED_)
#define AFX_STBVMSCONTROLDLG_H__75ED2C7C_CFF8_4569_983B_053FE46D42C4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STBVMSControlDlg.h : header file
//
#include "ImageArea.h"
#include "VMSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CSTBVMSControlDlg dialog

class CSTBVMSControlDlg : public CVMSDialog
{
// Construction
public:
	CSTBVMSControlDlg(CWnd* pParent = NULL);   // standard constructor
   
	void ParseCommand(CString sCommand);


	void DoAction(CString sType, CString sCommand);

	int ShowCurrentStatus(CGlobeVar::BVMS_PAGE   stBVMS);
	void ShowNewStatus(CGlobeVar::BVMS_PAGE   stPage);	

	void HideCurrentStatus(BOOL bHide); 
	
	void HideNewStatus(BOOL bEnable);

	CString GetPctgmName(unsigned short rCode);	
	CGlobeVar::BVMS_PAGE GetCurrentStatus();

	CGlobeVar::BVMS_PAGE stCurStatus;
	CGlobeVar::BVMS_PAGE stNewStatus;
    CGlobeVar::BVMS_PAGE stBlankStatus;
    CGlobeVar::BVMS_ST stCurBVMS;

	CGlobeVar::ST_T_BVMS stNewBVMS;

    CArray < CGlobeVar::BVMS_PAGE, CGlobeVar::BVMS_PAGE > aCurStatus;
    CArray < CGlobeVar::BVMS_PAGE, CGlobeVar::BVMS_PAGE > aNewStatus;
   

    void GetCurrentPage(CGlobeVar::BVMS_ST stBVMS);
	void GetNewPage(CGlobeVar::ST_T_BVMS stBVMS) ;
  
	CGlobeVar::BVMS_PAGE GetStringStatus(CString stVMS);  
	void GetStringPage(CString stVMS) ; 
	void ShowStringStatus(CGlobeVar::BVMS_PAGE stPage) ;

	void ClearCurStatus();
	void ClearNewStatus(); 


	CString sSelEquipID;
	CString sSelEquipCmd;
private:
	void ShowErrorDialog(CString);
	void DecodeDimCmd(int iValSelected);
	void ClearCurrentStatus();
	void ClearAllStatus();
	void AddToCmdList(CString sEquipID);
	void SendEquipmentControl(CString sEquipID);

	void DisplayResult(CString sReply);
    
	CIWErrorLog log;
	
	bool bBtnStatus;
	bool bGisEC;
	bool bPPEdit;
	CString sFlashingDesc[2];
   
// Dialog Data
	//{{AFX_DATA(CSTBVMSControlDlg)
	enum { IDD = IDD_DLG_ST_BVMS_CTL };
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
	//{{AFX_VIRTUAL(CSTBVMSControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTBVMSControlDlg)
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

#endif // !defined(AFX_STBVMSCONTROLDLG_H__75ED2C7C_CFF8_4569_983B_053FE46D42C4__INCLUDED_)
