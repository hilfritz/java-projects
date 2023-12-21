#if !defined(AFX_SGTEVMSLIBDLG_H__9FC07A30_E8EA_4235_AAA6_0DDA04563F10__INCLUDED_)
#define AFX_SGTEVMSLIBDLG_H__9FC07A30_E8EA_4235_AAA6_0DDA04563F10__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTEVMSLibDlg.h : header file
//
#include "VmsViewerCtrl.h"
#include "STColorVMSLibDlg.h"
#include "IWErrorLog.h"

/////////////////////////////////////////////////////////////////////////////
// CSGTEVMSLibDlg dialog

class CSGTEVMSLibDlg : public CSTColorVMSLibDlg
{
// Construction
public:
	CSGTEVMSLibDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CSGTEVMSLibDlg)
	enum { IDD = IDD_DLG_ST_COLOR_EVMS_LIB };
	//int		m_iPage;
	//CSpinButtonCtrl m_spin;	
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA

private:
	// Overrides
	int AddToParentList(CGlobeVar::ST_T_COLORVMS newMsg) const; 
	void ModifyParentList(CGlobeVar::ST_T_COLORVMS msg) const;
	void DeleteFromParentList() const;
	CGlobeVar::ST_T_COLORVMS GetFromParentList();
	CString GetDefaultTemplateId() const;
	CString GetDefaultVmsPage() const;
	CString GetEqtType();


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSGTEVMSLibDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTEVMSLibDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SGTEVMSLIBDLG_H__9FC07A30_E8EA_4235_AAA6_0DDA04563F10__INCLUDED_)
