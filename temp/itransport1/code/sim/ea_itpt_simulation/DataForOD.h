#if !defined(AFX_DATAFOROD_H__850505AB_FCEE_4693_B064_4323410C4805__INCLUDED_)
#define AFX_DATAFOROD_H__850505AB_FCEE_4693_B064_4323410C4805__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DataForOD.h : header file
//

/**
 * <p>Title: CDataForOD/p>
 * <p>Description: Dialog for user to enter parameters to retrieve data from DB for OD adjustment</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20051209		6.2				Sim Ho		Change in design. This dialog is used for getting data from TM. can be for Calib or OD Adjust
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class CDataForOD : public CDialog
{
// Construction
public:
	CDataForOD(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDataForOD)
	enum { IDD = IDD_DATA_FOR_OD };
	CString	m_LinkMapFile;
	CString	m_TMDataFolder;
	CString	m_StartTime;
	CString	m_EndTime;
	UINT	m_RepID;
	UINT	m_DetDataInt;
	UINT	m_SectDataInt;
	int		m_PathDataInt;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDataForOD)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDataForOD)
	afx_msg void OnLmBrowser();
	afx_msg void OnTmDataBrowser();
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DATAFOROD_H__850505AB_FCEE_4693_B064_4323410C4805__INCLUDED_)
