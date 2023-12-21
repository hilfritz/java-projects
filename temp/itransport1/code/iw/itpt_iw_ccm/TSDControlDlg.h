#if !defined(AFX_TSDCONTROLDLG_H__40D7798A_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
#define AFX_TSDCONTROLDLG_H__40D7798A_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TSDControlDlg.h : header file
//
#include "VMSDialog.h"
#include "ImageArea.h"
#include "ReportCtrl.h"	//*YL*

/////////////////////////////////////////////////////////////////////////////
// CTSDControlDlg dialog

class CTSDControlDlg : public CVMSDialog
{
// Construction
public:
	CTSDControlDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);

	CGlobeVar::ST_TSD stCurStatus;
	CGlobeVar::ST_TSD stNewStatus;

	CString sSelEquipID;
	CString sSelEquipCmd;

	int ShowCurrentStatus(CGlobeVar::ST_TSD stTid);
	void HideCurrentStatus(BOOL bHide); 

private:
	void DecodeCDLCmd(int iValSelected);
	void DecodeCDDCmd(CString strEqValue);
	void ShowEditView(bool bReadOnly);
	bool bPPEdit;
	bool bBtnStatus;
	bool bGisEC;
	CString sFlashingDesc[2];

	void SendEquipmentControl(CString sEquipID);
	void DisplayResult(CString sReply);
	void AddToCmdList(CString sEquipID);
	void ClearCurrentStatus();
	void ClearAllStatus();

protected:
	long lListSelID;											//*YL*
	CImageList m_ImageList;
	CImageArea m_ImageArea;	

	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;	
	CGlobeVar::ST_TSD GetCurrentStatus();
	void DrawImgList();
	void GetPictgmImgList();
	void ShowNewStatus(CGlobeVar::ST_TSD stTid);
	void HideNewStatus(BOOL bEnable);
	CString GetPctgmName(unsigned short rCode);

//*YL*
// Dialog Data
	//{{AFX_DATA(CTSDControlDlg)
	enum { IDD = IDD_DLG_TSD_CTL };
	CStatic	m_cCDLRes;
	CStatic	m_cCDDRes;
	CReportCtrl	m_ListPiclibTmd;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CImageArea	m_NewIcon;
	CStatic	m_NewBright;
	CStatic	m_NewFlash;
	CImageArea	m_CurIcon;
	CStatic	m_CurFlash;
	CStatic	m_CurBright;
	CString	m_sOpeState;
	BOOL	m_bFlashingMode;
	int		m_nBrightness;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTSDControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTSDControlDlg)
	afx_msg void OnApply();
	afx_msg void OnVmsLib();
	virtual BOOL OnInitDialog();
	afx_msg void OnRadioBrightness();
	afx_msg void OnDefault();
	afx_msg void OnCancel();
	afx_msg void OnViewGis();
	afx_msg void OnClickListPiclibTmd(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TSDCONTROLDLG_H__40D7798A_4DE1_11D7_8D1C_00B0D0A11347__INCLUDED_)
