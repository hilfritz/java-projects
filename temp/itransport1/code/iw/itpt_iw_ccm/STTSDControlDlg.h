#if !defined(AFX_STTSDCONTROLDLG_H__D97227CF_1648_4481_BE6B_64AFF93775BD__INCLUDED_)
#define AFX_STTSDCONTROLDLG_H__D97227CF_1648_4481_BE6B_64AFF93775BD__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// STTSDControlDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CSTTSDControlDlg dialog
#include "VmsViewerCtrl.h"
#include "ControllableDialog.h"
#include "WSVConstant.h"

class CSTTSDControlDlg : public CControllableDialog
{
// Construction
public:
	CSTTSDControlDlg(CWnd* pParent = NULL);   // standard constructor
	virtual ~CSTTSDControlDlg();
	virtual void DoAction(CString sType, CString sCommand);

// Dialog Data
	//{{AFX_DATA(CSTTSDControlDlg)
	enum { IDD = IDD_DLG_GREENW_REQ };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSTTSDControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CSTTSDControlDlg)
		// NOTE: the ClassWizard will add member functions here
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STTSDCONTROLDLG_H__D97227CF_1648_4481_BE6B_64AFF93775BD__INCLUDED_)
