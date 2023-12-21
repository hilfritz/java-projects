#if !defined(AFX_ELS1MISCELLANEOUSDLG_H__79E4F18E_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
#define AFX_ELS1MISCELLANEOUSDLG_H__79E4F18E_332C_11D7_8D0E_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1MiscellaneousDlg.h : header file
//
#include "ControllableDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CEls1MiscellaneousDlg dialog

class CEls1MiscellaneousDlg : public CControllableDialog
{
// Construction
public:
	void SetTextField(CIRDataMiscellaneous *pIrMisc);
	void RetrieveDlgData(CIRDataMiscellaneous *pIrMisc);
	CEls1MiscellaneousDlg(CWnd* pParent = NULL);   // standard constructor
	int CreateContent(CDC *pDC, int YCoor); // added by XS
     void DisableComments(BOOL flag);
	 
// Dialog Data
	//{{AFX_DATA(CEls1MiscellaneousDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_MISCELLANEOUS };
	CEdit	m_Comments;
	CString	m_strComments;
	CString	m_strSituation;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1MiscellaneousDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL



// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls1MiscellaneousDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CString GetComments();//added by XS
	CString getSituationDescription(short situation);	//WangDa added for MCE version
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1MISCELLANEOUSDLG_H__79E4F18E_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
