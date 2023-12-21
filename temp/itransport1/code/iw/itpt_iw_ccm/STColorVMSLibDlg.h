#if !defined(AFX_STCOLORVMSLIBDLG_H__04A76BF8_CC59_4420_83B6_4A40374E9B82__INCLUDED_)
#define AFX_STCOLORVMSLIBDLG_H__04A76BF8_CC59_4420_83B6_4A40374E9B82__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STColorVMSLibDlg.h : header file
//
#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
using namespace vms;
/////////////////////////////////////////////////////////////////////////////
// CSTColorVMSLibDlg dialog

class CSTColorVMSLibDlg : public CControllableDialog
{
public:
	virtual ~CSTColorVMSLibDlg();
	virtual void DoAction(CString sType, CString sCommand);
	virtual CGlobeVar::ST_T_COLORVMS GetCurrentMessage();
	virtual CString GetEqtType() = 0;
	
	CStatic       m_propFlashLbl;
	CButton       m_propBorder;
	CComboBox     m_proposedFlash;
	CButton       m_Modify;
	CButton       m_Delete;
	CButton       m_Confirm;
	CButton       m_Clear;
	CButton       m_Cancel;
	CButton       m_Add;
	CEdit         m_currFlash;
	VmsViewerCtrl m_currVmsCtrl;
	VmsViewerCtrl m_propVmsCtrl;
	CSpinButtonCtrl m_spin;
	CComboBox		m_pageType;
	CButton			m_ApplyPage;
	CButton	m_chk_inhibition;
	CStatic	m_cur_inhibition;

	int		m_iPage;
	int		m_iPageModify;
	CString m_EVMSDefaultColor;
	CString m_AVMSDefaultColor;

	CGlobeVar::ST_T_COLORVMS stCurLibVMS;
	CGlobeVar::ST_T_COLORVMS_PAGE stCurLibStatus;
	CGlobeVar::ST_T_COLORVMS_PAGE stBlankLibStatus;

protected:
	CSTColorVMSLibDlg(UINT nIdTemplate, CWnd* pParent = NULL);
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	void Reset(int mode);
	void ResetCurrentVms(int mode);
	void ResetProposedVms(int mode);
	void EnableAddModifyDelete(BOOL enable);
	void EnableConfirmCancelClear(BOOL enable);
	void EnableCurrentPanel(BOOL bEnable);
	void EnableProposedPanel(BOOL bEnable);
	void SetCurrentPanel(CString encodedStr);
	void SetProposedPanel(CString encodedStr);
	void SetMode(int mode) { m_mode = mode; } 
	void ShowCurrentStatus(CGlobeVar::ST_T_COLORVMS_PAGE status);
	CGlobeVar::ST_T_COLORVMS_PAGE GetCurrentStatus(CGlobeVar::ST_T_COLORVMS status);
	void ClearCurStatus(int size);
	void GetCurrentPage(CGlobeVar::ST_T_COLORVMS stColorVMS);
	void ShowErrorDialog(CString sItemText);
	void InitFlash();
	void InitPalette(CString color);
	void SetCurrentVms();
	void ConfirmProposedVms();
	void GetDefaultVMSColor();
	BOOL CollectNewInput();
	void SetCurrentLib();

	CArray < CGlobeVar::ST_T_COLORVMS_PAGE, CGlobeVar::ST_T_COLORVMS_PAGE > aCurStatus;

	void SetEqtType();

	void UnlockParentList() const;
	virtual int AddToParentList(CGlobeVar::ST_T_COLORVMS newMsg) const = 0;
	virtual void ModifyParentList(CGlobeVar::ST_T_COLORVMS msg) const = 0;
	virtual void DeleteFromParentList() const = 0;
	virtual CGlobeVar::ST_T_COLORVMS GetFromParentList() = 0;
	virtual CString GetDefaultTemplateId() const = 0;
	virtual CString GetDefaultVmsPage() const = 0;

	CIWErrorLog log;
	CString sMode;
	int m_mode;
	long m_lListSelID;
	unsigned short m_rFlashing;
	CString m_eqtType;
	CString m_eqtLocation;

	//{{AFX_MSG(CSTColorVMSLibDlg)
	afx_msg virtual void OnAdd();
	afx_msg virtual void OnCancel();
	afx_msg virtual void OnClear();
	afx_msg virtual void OnConfirm();
	afx_msg virtual void OnDelete();
	afx_msg virtual void OnModify();
	afx_msg virtual void OnSelchangeFlash();
	afx_msg virtual void OnSelchangePageType();
	afx_msg virtual void OnPageApply();
	afx_msg virtual void OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar);
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STCOLORVMSLIBDLG_H__04A76BF8_CC59_4420_83B6_4A40374E9B82__INCLUDED_)
