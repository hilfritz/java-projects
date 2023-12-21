#if !defined(AFX_STEVMSDEFAULT_H__C36EDB1D_32E4_4430_8992_7BE9C8ACD4E3__INCLUDED_)
#define AFX_STEVMSDEFAULT_H__C36EDB1D_32E4_4430_8992_7BE9C8ACD4E3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STEVMSDefault.h : header file
//
/*---------------------------WangDa added for WVT version----------------------------*/
#include "ControllableDialog.h"
#include "ImageArea.h"
#include "ReportCtrl.h"
/////////////////////////////////////////////////////////////////////////////
// CSTEVMSDefault dialog

class CSTEVMSDefault : public CControllableDialog
{
// Construction
public:
	CSTEVMSDefault(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CSTEVMSDefault)
	enum { IDD = IDD_DLG_ST_EVMS_DEFAULT };
	CEdit	m_PageType;
	CButton	m_PageApply;
	CStatic	m_FlashingLabel;
	CStatic	m_StaticLine1;
	CStatic	m_StaticLine2;
	CStatic	m_StaticLine3;
	CButton	m_StaticProposed;
	CStatic	m_StaticIcon;
	CButton	m_Confirm;
	CButton	m_Clear;
	CButton	m_Cancel;
	CButton	m_Modify;
	CButton	m_chk_flashing;
	CReportCtrl	m_ListPiclib;
	CEdit	m_Edit3;
	CEdit	m_Edit2;
	CEdit	m_Edit1;
	CStatic	m_CurLine3;
	CStatic	m_CurLine2;
	CStatic	m_CurLine1;
	CImageArea	m_CurIcon;
	CStatic	m_cur_flashing;
	int		m_iPage;
	CString	m_sEdit1;
	CString	m_sEdit2;
	CString	m_sEdit3;
	int	m_bPageType;
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTEVMSDefault)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL
	
	public:
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aSTPicEVMSData;
		void DoAction(CString sType, CString sCommand);
		CGlobeVar::ST_T_EVMS_PAGE  GetCurrentStatus(CString stVMS);
		void GetCurrentPage(CString stVMS); 
		void SetCurrentLib(); 
		void ShowCurrentStatus(CGlobeVar::ST_T_EVMS_PAGE stPage);	
		void ClearCurStatus(); 	
		
		CGlobeVar::ST_T_EVMS_PAGE stBlankLibStatus;
		CGlobeVar::ST_T_EVMS_PAGE stCurLibStatus;					
		
		CArray < CGlobeVar::ST_T_EVMS_PAGE, CGlobeVar::ST_T_EVMS_PAGE > aCurStatus;
		
		
		
		CGlobeVar::ST_T_EVMS stCurLibVMS; 
		CString stCurVMS; 
		
		
		void HideCurrentStatus();
		void DrawImgList();
		void SetInputAreaEnable(BOOL bKey);
		void CopyDataToInputArea();		
		BOOL CollectNewInput() ;
		CString GetPctgmName(unsigned short rCode);
		void MsgTooLong(int len);									
		
		void ShowGraphicPage();
		void ShowTextPage();
		void ShowMixedPage();
	unsigned short rCurGraphicCode;
// Implementation
protected:
	
	// Generated message map functions
	//{{AFX_MSG(CSTEVMSDefault)
	virtual BOOL OnInitDialog();
	afx_msg void OnModify();
	afx_msg void OnClear();
	afx_msg void OnCancel();
	afx_msg void OnConfirm();
	afx_msg void OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar);
	afx_msg void OnPageApply();
	afx_msg void OnChkPagetype();// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	void ShowErrorDialog(CString);
	CString sFlashingDesc[2];
	CIWErrorLog log;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STEVMSDEFAULT_H__C36EDB1D_32E4_4430_8992_7BE9C8ACD4E3__INCLUDED_)
