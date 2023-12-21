#if !defined(AFX_TMDLIBDLG_H__D70F8D9A_663F_11D7_8D33_00B0D0A11347__INCLUDED_)
#define AFX_TMDLIBDLG_H__D70F8D9A_663F_11D7_8D33_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TMDLibDlg.h : header file
//
#include "VMSLibControlDialog.h"
#include "ImageArea.h"


#include "ReportCtrl.h"	//*YL*


/////////////////////////////////////////////////////////////////////////////
// CTMDLibDlg dialog

class CTMDLibDlg : public CVMSLibControlDialog
{
// Construction
public:
	void HideCurrentStatus(BOOL bHide); 
	CTMDLibDlg(CWnd* pParent = NULL);   // standard constructor
	void DoAction(CString sType, CString sCommand);
	BOOL ShrinkDialog();
	//void ShowCurrentStatus(CGlobeVar::ST_TMD stTid);			//*YL*
	//CGlobeVar::ST_TMD GetCurrentStatus();						//*YL*
	//CGlobeVar::ST_TMD stCurLibStatus;							//*YL*
	void ShowCurrentStatus(CGlobeVar::ST_T_TMD stTTmd);			//*YL*
	CGlobeVar::ST_T_TMD GetCurrentStatus(long idx);				//*YL*
	CGlobeVar::ST_T_TMD stCurLibStatus;							//*YL*

	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;	//*YL*
	long lListSelID;											//*YL*
	CString sListSelID;											//*YL*
	BOOL CollectNewInput();										//*YL* 
	CString GetPctgmName(unsigned short rCode);					//*YL*
	void DrawImgList();											//*YL*
	void AddModHandler(CString sCmd);							//*YL*
	void EnableInputArea(BOOL bStatus);							//*YL*
	void CopyDataToInputArea();									//*YL*
	CString sMode;												//*YL*
	unsigned short rCurGraphicCode;								//*YL*
	void MsgTooLong();											//*YL*


// Dialog Data
	//{{AFX_DATA(CTMDLibDlg)
	enum { IDD = IDD_DLG_TMD_LIB };
	CStatic	m_FlashingLabel;
	CButton	m_StaticProposed;
	CStatic	m_StaticLine2a;
	CStatic	m_StaticLine2;
	CStatic	m_StaticLine1a;
	CStatic	m_StaticLine1;
	CStatic	m_StaticIcon;
	CButton	m_TmdModify;
	CButton	m_TmdDelete;
	CButton	m_TmdConfirm;
	CButton	m_TmdClear;
	CButton	m_TmdCancel;
	CButton	m_TmdAdd;
	CStatic	m_StaticInhibition;
	CEdit	m_Edit4;
	CEdit	m_Edit3;
	CEdit	m_Edit2;
	CEdit	m_Edit1;
	CReportCtrl	m_ListPiclibTmd;
	CStatic	m_cur_tmd_inhibition;
	CStatic	m_cur_tmd_flashing;
	CButton	m_chk_tmd_inhibition;
	CButton	m_chk_tmd_flashing;
	CStatic	m_CurLine1;
	CStatic	m_CurLine2;
	CStatic	m_CurAltLine1;
	CStatic	m_CurAltLine2;
	CImageArea	m_CurIcon;
	CStatic	m_Mark;
	CString	m_sEdit1;
	CString	m_sEdit2;
	CString	m_sEdit3;
	CString	m_sEdit4;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTMDLibDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTMDLibDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnTmdClear();
	afx_msg void OnTmdDelete();
	afx_msg void OnTmdModify();
	afx_msg void OnTmdAdd();
	afx_msg void OnTmdConfirm();
	afx_msg void OnTmdCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CString sFlashingDesc[4];
		
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TMDLIBDLG_H__D70F8D9A_663F_11D7_8D33_00B0D0A11347__INCLUDED_)
