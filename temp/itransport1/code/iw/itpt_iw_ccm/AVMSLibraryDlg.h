#if !defined(AFX_AVMSLIBRARYDLG_H__C958D47C_CBE5_468C_9F0F_8D1D60E696ED__INCLUDED_)
#define AFX_AVMSLIBRARYDLG_H__C958D47C_CBE5_468C_9F0F_8D1D60E696ED__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// AVMSLibraryDlg.h : header file
/*--------------------------------WangDa created for WVT version-------------------------------*/

/////////////////////////////////////////////////////////////////////////////
// CAVMSLibraryDlg dialog
#include "VMSLibControlDialog.h"
#include "ImageArea.h"
#include "ReportCtrl.h"

class CAVMSLibraryDlg : public CVMSLibControlDialog
{
// Construction
public:
	CAVMSLibraryDlg(CWnd* pParent = NULL);   // standard constructor
	void HideCurrentStatus(BOOL bHide);
	void DoAction(CString sType, CString sCommand);
	BOOL ShrinkDialog();
    
	
    
	void GetCurrentPage(CGlobeVar::ST_T_SVMS stSVMS); 
	void SetCurrentLib(); 
	
	void ShowCurrentStatus(CGlobeVar::ST_T_SVMS_PAGE stPage);	
    void ClearCurStatus();
	
	CGlobeVar::ST_T_SVMS_PAGE GetCurrentStatus(long idx);		
	
	CGlobeVar::ST_T_SVMS_PAGE stBlankLibStatus;
	CGlobeVar::ST_T_SVMS_PAGE stCurLibStatus;					
	
	CArray < CGlobeVar::ST_T_SVMS_PAGE, CGlobeVar::ST_T_SVMS_PAGE > aCurStatus;
	CGlobeVar::ST_T_SVMS stCurLibVMS; 
	
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aSTPicSVMSData;		
	long lListSelID;									
	CString sListSelID;									
	BOOL CollectNewInput();							
	CString GetPctgmName(unsigned short rCode);			
	void DrawImgList();									
	void AddModHandler(CString sCmd);					
	void EnableInputArea(BOOL bStatus);					
	void CopyDataToInputArea();							
	CString sMode;										
	unsigned short rCurGraphicCode;						
	void MsgTooLong();									
    
    void ShowGraphicPage();
    void ShowTextPage();
private:
	void ShowErrorDialog(CString);
	CString sFlashingDesc[2];
	CIWErrorLog log;
// Dialog Data
	//{{AFX_DATA(CAVMSLibraryDlg)
	enum { IDD = IDD_DLG_WVT_AVMS_LIB };
	CEdit	m_PageType;
	CStatic	m_FlashingLabel;
	CStatic	m_StaticIcon;
	CButton	m_StaticProposed;
	CButton	m_Modify;
	CButton	m_Delete;
	CButton	m_Confirm;
	CButton	m_Clear;
	CButton	m_Cancel;
	CButton	m_Add;
	CStatic	m_StaticInhibition;
	CEdit	m_Edit3;
	CEdit	m_Edit2;
	CEdit	m_Edit1;
	CReportCtrl	m_ListPiclib;
	CButton	m_chk_inhibition;
	CStatic	m_cur_flashing;
	CStatic	m_cur_inhibition;
	CImageArea	m_CurIcon;
	CStatic	m_CurLine2;
	CStatic	m_CurLine1;
	CStatic	m_CurLine3;
	CStatic	m_Mark;
	CStatic	m_StaticLine3;
	CStatic	m_StaticLine2;
	CStatic	m_StaticLine1;
	CString	m_sEdit1;
	CString	m_sEdit2;
	CString	m_sEdit3;
	int		m_iPage;
	BOOL	m_bPageType;// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CAVMSLibraryDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CAVMSLibraryDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnModify();
	afx_msg void OnDelete();
	afx_msg void OnAdd();
	afx_msg void OnClear();
	afx_msg void OnConfirm();
	afx_msg void OnCancel();
	afx_msg void OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar);
	afx_msg void OnPageApply();
	afx_msg void OnChkPagetype();// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_AVMSLIBRARYDLG_H__C958D47C_CBE5_468C_9F0F_8D1D60E696ED__INCLUDED_)
