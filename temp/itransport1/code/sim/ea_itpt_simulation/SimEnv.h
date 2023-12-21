#if !defined(AFX_SIMENV_H__1FA06193_9726_4445_81DB_FBF62567FF8D__INCLUDED_)
#define AFX_SIMENV_H__1FA06193_9726_4445_81DB_FBF62567FF8D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// SimEnv.h : header file
//

/**
 * <p>Title: CSimEnv/p>
 * <p>Description: Dialog for user to select simulation environment</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSimEnv : public CDialog
{
// Construction
public:
	CSimEnv(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CSimEnv)
	enum { IDD = IDD_SIMENV };
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSimEnv)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	static int simulationEnv_;
	static int startingPort_;

	// Generated message map functions
	//{{AFX_MSG(CSimEnv)
	virtual void OnOK();
	afx_msg void OnOpeSss();
	afx_msg void OnOpePss();
	afx_msg void OnOffline();
	afx_msg void OnDev();
	virtual void OnCancel();
	afx_msg void OnCancelMode();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SIMENV_H__1FA06193_9726_4445_81DB_FBF62567FF8D__INCLUDED_)
