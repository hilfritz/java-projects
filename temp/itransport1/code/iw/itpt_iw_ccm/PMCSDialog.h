// PMCSDialog.h: interface for the CPMCSDialog class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PMCSDIALOG_H__216D21A9_7090_40CD_95EC_0EBA0DE2A2C7__INCLUDED_)
#define AFX_PMCSDIALOG_H__216D21A9_7090_40CD_95EC_0EBA0DE2A2C7__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "ControllableDialog.h"

class CPMCSDialog : public CControllableDialog  
{
public:
	CPMCSDialog(UINT nIDTemplate, CWnd* pParent = NULL);   // standard constructor
	virtual ~CPMCSDialog();

// function
protected:
	void EnableButton(BOOL bEnable);
	void EnableButton_ST(BOOL bEnable);
// variables
protected:
	CButton	m_Apply;
	CButton	m_Cancel;
	CButton m_ViewGIS;
	CButton m_BtnDefault;
	unsigned int nApplyBehavior;
	BOOL bDisableVMSLibButton;

	CString GetTaggingDesc(int iMode);		
	BOOL bDefaultVal;						
	void DelayAwhile();
};

#endif // !defined(AFX_PMCSDIALOG_H__216D21A9_7090_40CD_95EC_0EBA0DE2A2C7__INCLUDED_)
