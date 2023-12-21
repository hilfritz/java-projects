#if !defined(AFX_SETTIMEDLG_H__D847598D_BD88_46F1_AFA3_19FAA5AE8805__INCLUDED_)
#define AFX_SETTIMEDLG_H__D847598D_BD88_46F1_AFA3_19FAA5AE8805__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SetTimeDlg.h : header file
//

#include "ControllableDialog.h"		//*YL*


/////////////////////////////////////////////////////////////////////////////
// CSetTimeDlg dialog

class CSetTimeDlg : public CControllableDialog
{
// Construction
public:
	CSetTimeDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CSetTimeDlg)
	enum { IDD = IDD_DLG_SET_TIME };
	CDateTimeCtrl	m_time_picker2;
	CDateTimeCtrl	m_time_picker1;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSetTimeDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL



public:
	CTime *pTime;
    bool m_TimerFormatNoSecond ; 

	CTime curTime; 
// Implementation
protected:
     
  
	
	// Generated message map functions
	//{{AFX_MSG(CSetTimeDlg)
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	afx_msg void OnNo();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SETTIMEDLG_H__D847598D_BD88_46F1_AFA3_19FAA5AE8805__INCLUDED_)
