// PgsVMSLibDlg.h: interface for the CPgsVMSLibDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PGSVMSLIBDLG_H__64E98AA5_BF4D_4DEC_A364_CFC775EA5BA1__INCLUDED_)
#define AFX_PGSVMSLIBDLG_H__64E98AA5_BF4D_4DEC_A364_CFC775EA5BA1__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
using namespace vms;

class CPgsVMSLibDlg : public CControllableDialog    
{
	public:
		virtual ~CPgsVMSLibDlg();

		virtual void DoAction(CString sType, CString sCommand);
		virtual CString GetCurrentMessage();
		CButton       m_propBorder;
		CButton       m_Modify;
		CButton       m_Delete;
		CButton       m_Confirm;
		CButton       m_Clear;
		CButton       m_Cancel;
		CButton       m_Add;
		VmsViewerCtrl m_currVmsCtrl;
		VmsViewerCtrl m_propVmsCtrl;
	protected:
		CPgsVMSLibDlg(UINT nIdTemplate, CWnd* pParent = NULL);
		InitPalette();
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
		void SetCurrentVms();
		void ConfirmProposedVms();

		void UnlockParentList() const;
		virtual int AddToParentList() const = 0;
		virtual void ModifyParentList() const = 0;
		virtual void DeleteFromParentList() const = 0;
		virtual CString GetFromParentList() const = 0;

		CString sMode;
		int m_mode;
		long m_lListSelID;

		//{{AFX_MSG(CPgsVMSLibDlg)
		afx_msg virtual void OnAdd();
		afx_msg virtual void OnCancel();
		afx_msg virtual void OnClear();
		afx_msg virtual void OnConfirm();
		afx_msg virtual void OnDelete();
		afx_msg virtual void OnModify();
		virtual BOOL OnInitDialog();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_PGSVMSLIBDLG_H__64E98AA5_BF4D_4DEC_A364_CFC775EA5BA1__INCLUDED_)
