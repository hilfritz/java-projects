// TTPLibDlg.h: interface for the TTPLibDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TTPLIBDLG_H__BA4A8954_52D5_4CCE_BDEE_A669E41DE0F1__INCLUDED_)
#define AFX_TTPLIBDLG_H__BA4A8954_52D5_4CCE_BDEE_A669E41DE0F1__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsViewerCtrl.h"
#include "EMASVMSLibDlg.h"
#include "IWErrorLog.h"

using namespace vms;

class CTTPLibDlg : public CEMASVMSLibDlg
{
	// Construction
public:
	CTTPLibDlg(CWnd* pParent = NULL);   // standard constructor	
	
	// Dialog Data
	//{{AFX_DATA(TTPLibDlg)
	enum { IDD = IDD_DLG_TTP_LIB };
	//}}AFX_DATA
	
private:
	CGlobeVar::ST_T_TTP PrepareData() const; 
	// Overrides
	int AddToParentList() const; 
	void ModifyParentList() const;
	void DeleteFromParentList() const;
	CString GetFromParentList();
	CString GetDefaultTemplateId() const;
	CString GetDefaultVmsPage() const;
	short GetToggleDuration();
	CString GetEqtType();
	
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(TTPLibDlg)
protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL
	
	// Implementation
protected:
	
	// Generated message map functions
	//{{AFX_MSG(TTPLibDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_TTPLIBDLG_H__BA4A8954_52D5_4CCE_BDEE_A669E41DE0F1__INCLUDED_)
