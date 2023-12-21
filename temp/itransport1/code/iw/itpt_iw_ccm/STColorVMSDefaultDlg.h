#if !defined(AFX_STCOLORVMSDEFAULTDLG_H__2310FD65_71A8_4BED_BB4B_D5ECF48176EF__INCLUDED_)
#define AFX_STCOLORVMSDEFAULTDLG_H__2310FD65_71A8_4BED_BB4B_D5ECF48176EF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STColorVMSDefaultDlg.h : header file
//

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
using namespace vms;

/////////////////////////////////////////////////////////////////////////////
// CSTColorVMSDefaultDlg dialog

class CSTColorVMSDefaultDlg : public CControllableDialog
{
// Construction
public:
	CSTColorVMSDefaultDlg(CWnd* pParent = NULL);   // standard constructor

	CString m_EquipType;;
	int		m_iPage;
	int		m_iPageModify;
	CString m_EVMSDefaultColor;
	CString m_AVMSDefaultColor;
	int m_mode;
	
	CGlobeVar::ST_COLORVMS stCurDefVMS;
	CGlobeVar::ST_COLORVMS_PAGE stCurDefStatus;
	CGlobeVar::ST_COLORVMS_PAGE stNewDefStatus;
	CGlobeVar::ST_COLORVMS_PAGE stBlankDefStatus;
	CArray < CGlobeVar::ST_COLORVMS_PAGE, CGlobeVar::ST_COLORVMS_PAGE > aCurDefStatus;

private:
	CIWErrorLog log;

	void DoAction(CString sType, CString sCommand);

	void ShowCurrentStatus(CGlobeVar::ST_COLORVMS_PAGE status);
	CGlobeVar::ST_COLORVMS_PAGE GetCurrentStatus(CString stColorVMS);
	void GetCurrentPage(CString stColorVMS);
	void ClearCurStatus(int size);
	void InitFlash();
	void InitPalette(CString color);
	void GetDefaultVMSColor();
	void ShowWindowTL(BOOL bShow);
	void ShowWindowBL(BOOL bShow);
	void ResetVMS();
	void ResetCurrentVms();
	void ResetProposedVms();
	void EnableCurrentPanel(BOOL bEnable);
	void EnableProposedPanel(BOOL bEnable);
	void SetCurrentPanel(CString encodedStr);
	void SetProposedPanel(CString encodedStr);
	CString GetDefaultVmsPage();
	void EnableConfirmCancelClear(BOOL bEnable);
	BOOL CollectNewInput();
	void SetCurrentLib();
	void ShowErrorDialog(CString sItemText);
	void SetEqtType();
	void UpdateProposedFlash();
	void UpdateProposedPageType();

// Dialog Data
	//{{AFX_DATA(CSTColorVMSDefaultDlg)
	enum { IDD = IDD_DLG_ST_COLOR_VMS_DEFAULT };
	CButton	m_Clear;
	CButton	m_Cancel;
	CButton	m_Confirm;
	CButton	m_Modify;
	CSpinButtonCtrl	m_spin;
	CComboBox	m_pageType;
	CComboBox	m_proposedFlash;
	CEdit	m_currFlash;
	CButton	m_ApplyPage;
	VmsViewerCtrl m_currVmsCtrl;
	VmsViewerCtrl m_propVmsCtrl;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTColorVMSDefaultDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTColorVMSDefaultDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnModify();
	afx_msg void OnConfirm();
	afx_msg void OnCancel();
	afx_msg void OnClear();
	afx_msg void OnPageApply();
	afx_msg void OnSelchangeFlash();
	afx_msg void OnSelchangePageType();
	afx_msg void OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STCOLORVMSDEFAULTDLG_H__2310FD65_71A8_4BED_BB4B_D5ECF48176EF__INCLUDED_)
