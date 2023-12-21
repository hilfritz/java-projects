#if !defined(AFX_CALIBRATION_H__D491D86D_ED4B_49F8_BF03_D575543E4072__INCLUDED_)
#define AFX_CALIBRATION_H__D491D86D_ED4B_49F8_BF03_D575543E4072__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Calibration.h : header file
//

/**
 * <p>Title: CCalibration/p>
 * <p>Description: Dialog for user to enter calibration parameters</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CCalibration : public CDialog
{
// Construction
public:
	CCalibration(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CCalibration)
	enum { IDD = IDD_CALIBRATION };
	CString	m_ODFile;
	CString	m_StartDateTime;
	CString	m_RealRepID;
	CString	m_SimRepID;
	UINT	m_Duration;
	UINT	m_PathDataInt;
	UINT	m_RealResultID;
	UINT	m_SimResultID;
	UINT	m_DetDataInt;
	UINT	m_SectDataInt;
	CString	m_ExptZ1;
	CString	m_ExptZ2;
	CString	m_ExptZ3;
	CString	m_ExptZ4;
	CString	m_ExptZ5;
	CString	m_ODCarZ1;
	CString	m_ODCarZ2;
	CString	m_ODCarZ3;
	CString	m_ODCarZ4;
	CString	m_ODCarZ5;
	CString	m_ODHgvZ1;
	CString	m_ODHgvZ2;
	CString	m_ODHgvZ3;
	CString	m_ODHgvZ4;
	CString	m_ODHgvZ5;
	CString	m_ODLgvZ1;
	CString	m_ODLgvZ2;
	CString	m_ODLgvZ3;
	CString	m_ODLgvZ4;
	CString	m_ODLgvZ5;
	CString	m_ExptIsland;
	CString	m_ODCarIsland;
	CString	m_ODHgvIsland;
	CString	m_ODLgvIsland;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CCalibration)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CCalibration)
	afx_msg void OnOdFileBrowser();
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CALIBRATION_H__D491D86D_ED4B_49F8_BF03_D575543E4072__INCLUDED_)
