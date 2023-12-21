#if !defined(AFX_GETOFFSET_H__4673A08A_821F_4231_8046_F541E29F362A__INCLUDED_)
#define AFX_GETOFFSET_H__4673A08A_821F_4231_8046_F541E29F362A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// GetOffset.h : header file
//

/**
 * <p>Title: CGetOffset/p>
 * <p>Description: Dialog for user to enter parameters to generate Offset plans</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CGetOffset : public CDialog
{
// Construction
public:
	CGetOffset(CWnd* pParent = NULL);   // standard constructor
	void setIsDataFromDB(bool isDataFromDB);

// Dialog Data
	//{{AFX_DATA(CGetOffset)
	enum { IDD = IDD_GETOFFSET };
	CString	m_LPDataFolder;
	CString	m_LPDates;
	CString	m_LPOutputFolder;
	CString	m_LPCat;
	CString	m_RCList;
	CString	m_LblLPData;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGetOffset)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CGetOffset)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnLpBrowser();
	afx_msg void OnLpoutputBrowser();
	afx_msg void OnSelchangeComboLpcat();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool isDataFromDB_; //if false, it is from GLIDE SMD
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_GETOFFSET_H__4673A08A_821F_4231_8046_F541E29F362A__INCLUDED_)
