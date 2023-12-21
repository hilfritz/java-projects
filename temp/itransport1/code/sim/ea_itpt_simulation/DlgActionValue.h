#if !defined(AFX_DLGACTIONVALUE_H__B92FEA72_17AB_4B0F_8787_32A64F13895E__INCLUDED_)
#define AFX_DLGACTIONVALUE_H__B92FEA72_17AB_4B0F_8787_32A64F13895E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgActionValue.h : header file
//

#include "ReportCtrl.h"

/**
 * <p>Title: CDlgActionValue/p>
 * <p>Description: Dialog for user to enter parameters to Edit Sim Action Value</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 6.0
 *
 *  Date			Version		 Author         Description
 * 20050920		6.0				Sim Ho		Enhancement after fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CDlgActionValue : public CDialog
{
// Construction
public:
	CDlgActionValue(CWnd* pParent = NULL);   // standard constructor
	void setEqtTypeForGUIEnv(CString eqtType);
	static CString eqtType_;
	static CList <CIPAction,CIPAction&>vtr_IPAction_;  //Main Original vector. Only used during initialization, shall not be updated afterward
	static CList <CIPAction,CIPAction&>vtr_IPActionToInsert_; //temp vector for insert
	static CList <CIPAction,CIPAction&>vtr_IPActionToDelete_; //temp vector for delete
	static void insertSimActionValueToDB(CString eqtType,CIPAction ipact);
	static void editSimActionValueToDB(CString eqtType,CIPAction ipact);
	static void constructIPActionObj(int row,CIPAction *editedObj);

// Dialog Data
	//{{AFX_DATA(CDlgActionValue)
	enum { IDD = IDD_MAIN_ACTIONVALUE };
	static CReportCtrl	m_ListActionValue ;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgActionValue)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgActionValue)
	virtual BOOL OnInitDialog();
	afx_msg void OnBtnAdd();
	afx_msg void OnBtnCancel();
	afx_msg void OnBtnDelete();
	afx_msg void OnBtnEdit();
	afx_msg void OnClose();
	afx_msg void OnBtnOk();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	static void insertRowToList(int rowIndex,CIPAction ipAct);
	static void deleteRowFromList(int rowIndex);

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGACTIONVALUE_H__B92FEA72_17AB_4B0F_8787_32A64F13895E__INCLUDED_)
