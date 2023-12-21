// EMASVMSLibDlg.h: interface for the CEMASVMSLibDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_EMASVMSLIBDLG_H__82884AC4_B4A6_4FAF_AA30_A4662422DFBA__INCLUDED_)
#define AFX_EMASVMSLIBDLG_H__82884AC4_B4A6_4FAF_AA30_A4662422DFBA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
using namespace vms;

/////////////////////////////////////////////////////////////////////////////
// CEMASVMSLibDlg dialog
// Abstract base dialog for TIPLibDlg and TTPLibDlg
// Applying Template Method pattern
// @see http://en.wikipedia.org/wiki/Template_method_pattern

class CEMASVMSLibDlg : public CControllableDialog  
{
public:
	virtual ~CEMASVMSLibDlg();
	virtual void DoAction(CString sType, CString sCommand);
	virtual CString GetCurrentMessage();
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

protected:
	CEMASVMSLibDlg(UINT nIdTemplate, CWnd* pParent = NULL);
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
	void ShowCurrentStatus(CString encodedRvms);
	void InitFlash();
	void InitPalette();
	void SetCurrentVms();
	void ConfirmProposedVms();
	short GetToggleDurationByType(CString equipType);

	void UnlockParentList() const;
	virtual int AddToParentList() const = 0;
	virtual void ModifyParentList() const = 0;
	virtual void DeleteFromParentList() const = 0;
	virtual CString GetFromParentList() = 0;
	virtual CString GetDefaultTemplateId() const = 0;
	virtual CString GetDefaultVmsPage() const = 0;
	virtual short GetToggleDuration() = 0;

	CIWErrorLog log;
	CString sMode;
	int m_mode;
	long m_lListSelID;
	unsigned short m_rFlashing;

	//{{AFX_MSG(CEMASVMSLibDlg)
	afx_msg virtual void OnAdd();
	afx_msg virtual void OnCancel();
	afx_msg virtual void OnClear();
	afx_msg virtual void OnConfirm();
	afx_msg virtual void OnDelete();
	afx_msg virtual void OnModify();
	afx_msg virtual void OnSelchangeFlash();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_EMASVMSLIBDLG_H__82884AC4_B4A6_4FAF_AA30_A4662422DFBA__INCLUDED_)
