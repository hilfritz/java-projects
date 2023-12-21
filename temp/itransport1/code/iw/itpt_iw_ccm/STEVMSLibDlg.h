#if !defined(AFX_EVMSLIBDLG_H__F9714FAE_5D82_4375_8D80_3AE65E7AF467__INCLUDED_)
#define AFX_EVMSLIBDLG_H__F9714FAE_5D82_4375_8D80_3AE65E7AF467__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STEVMSLibDlg.h : header file
//

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
#include "WSVConstant.h"
/////////////////////////////////////////////////////////////////////////////
// CEVMSLibDlg dialog

class CEVMSLibDlg : public CControllableDialog  
{
// Construction
public:
	CEVMSLibDlg(CWnd* pParent = NULL);
	virtual ~CEVMSLibDlg();
	virtual void DoAction(CString sType, CString sCommand);
	CString GetCurrentMessage();

// Dialog Data
	//{{AFX_DATA(CEVMSLibDlg)
	enum { IDD = IDD_DLG_EVMS_LIB };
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
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA
protected:
	CString sMode;
	int m_mode;
	long m_lListSelID;
	unsigned long m_rFlashing;

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEVMSLibDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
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
	void UnlockParentList() const;
	int AddToParentList() const;
	void ModifyParentList() const;
	void DeleteFromParentList() const;
	CString GetFromParentList();
	CString GetDefaultTemplateId() const;
	WSV::ST_T_EVMS PrepareData() const; 

	// Generated message map functions
	//{{AFX_MSG(CEVMSLibDlg)
	afx_msg virtual void OnAdd();
	afx_msg virtual void OnCancel();
	afx_msg virtual void OnClear();
	afx_msg virtual void OnConfirm();
	afx_msg virtual void OnDelete();
	afx_msg virtual void OnModify();
	afx_msg virtual void OnSelchangeFlash();
	virtual BOOL OnInitDialog();
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EVMSLIBDLG_H__F9714FAE_5D82_4375_8D80_3AE65E7AF467__INCLUDED_)
