#if !defined(AFX_DATAFORCALIB_H__44823DEF_9868_49F8_BE3E_FEFC0E133A4A__INCLUDED_)
#define AFX_DATAFORCALIB_H__44823DEF_9868_49F8_BE3E_FEFC0E133A4A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DataForCalib.h : header file
//

/**
 * <p>Title: CDataForCalib/p>
 * <p>Description: Dialog for user to enter parameters to retrieve data from DB for calibration</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20051209		6.2				Sim Ho		Change design. This dialog is used to get data from HIST_LINK_DATA. can be for od adjust or Calib
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CDataForCalib : public CDialog
{
// Construction
public:
	CDataForCalib(CWnd* pParent = NULL);   // standard constructor
	void setGUIEnv(bool isForCalib);

// Dialog Data
	//{{AFX_DATA(CDataForCalib)
	enum { IDD = IDD_DATA_FOR_CALIB };
	CString	m_ODFile;
	CString	m_StartTime;
	CString	m_EndTime;
	UINT	m_RepID;
	UINT	m_Detector_Int;
	UINT	m_Path_Int;
	UINT	m_Section_Int;
	UINT	m_BackupRepID;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDataForCalib)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDataForCalib)
	afx_msg void OnOdFileBrowser();
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool isForCalib_;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DATAFORCALIB_H__44823DEF_9868_49F8_BE3E_FEFC0E133A4A__INCLUDED_)
