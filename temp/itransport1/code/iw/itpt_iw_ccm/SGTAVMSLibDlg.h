#if !defined(AFX_SGTAVMSLIBDLG_H__972BED78_FCE9_427F_BFFF_D8B24F0C305C__INCLUDED_)
#define AFX_SGTAVMSLIBDLG_H__972BED78_FCE9_427F_BFFF_D8B24F0C305C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SGTAVMSLibDlg.h : header file
//
#include "VmsViewerCtrl.h"
#include "STColorVMSLibDlg.h"
#include "IWErrorLog.h"

using namespace vms;
/////////////////////////////////////////////////////////////////////////////
// CSGTAVMSLibDlg dialog

class CSGTAVMSLibDlg : public CSTColorVMSLibDlg
{
// Construction
public:
	CSGTAVMSLibDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CSGTAVMSLibDlg)
	enum { IDD = IDD_DLG_ST_COLOR_AVMS_LIB };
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
	//{{AFX_VIRTUAL(CSGTAVMSLibDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSGTAVMSLibDlg)
		// NOTE: the ClassWizard will add member functions here
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SGTAVMSLIBDLG_H__972BED78_FCE9_427F_BFFF_D8B24F0C305C__INCLUDED_)
