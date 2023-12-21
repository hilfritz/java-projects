#if !defined(AFX_DBDLG_H__D8ACECA7_7545_4A3D_81A0_0A38003F50EF__INCLUDED_)
#define AFX_DBDLG_H__D8ACECA7_7545_4A3D_81A0_0A38003F50EF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DBDlg.h : header file
//
#include "ReportCtrl.h"

/**
 * <p>Title: CDBDlg/p>
 * <p>Description: Test Dialog for developer to test connection to DB</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Liu Dongshan		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class CDBDlg : public CDialog
{
// Construction
public:
	CDBDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDBDlg)
	enum { IDD = IDD_DB_DIALOG };
	CReportCtrl	m_ListCtrl;
	//}}AFX_DATA

public:
	void ReadDB();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDBDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDBDlg)
	afx_msg void OnReadDb();
	virtual BOOL OnInitDialog();
	afx_msg void OnWriteLog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DBDLG_H__D8ACECA7_7545_4A3D_81A0_0A38003F50EF__INCLUDED_)
