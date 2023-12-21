#if !defined(AFX_DLGMAINACTIONMAP_H__92663118_3D34_41C9_B873_DFA54F91CD6A__INCLUDED_)
#define AFX_DLGMAINACTIONMAP_H__92663118_3D34_41C9_B873_DFA54F91CD6A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgMainActionMap.h : header file
//
#include "ReportCtrl.h"
#include "IPActionMap.h"

/////////////////////////////////////////////////////////////////////////////
// CDlgMainActionMap dialog

class CDlgMainActionMap : public CDialog
{
// Construction
public:
	CDlgMainActionMap(CWnd* pParent = NULL);   // standard constructor
	void setEqtTypeForGUIEnv(CString eqtType);
	static CString eqtType_;
	static CList <CIPActionMap,CIPActionMap&>vtr_IPActionMap_;  //Main Original vector. Only used during initialization, shall not be updated afterward
	static CList <CIPActionMap,CIPActionMap&>vtr_IPActionMapToInsert_; //temp vector for insert
	static CList <CIPActionMap,CIPActionMap&>vtr_IPActionMapToDelete_; //temp vector for delete
	static void insertSimActionMapToDB(CString eqtType,CIPActionMap ipact);
	static void editSimActionMapToDB(CString eqtType,CIPActionMap ipact);
	static void constructIPActionMapObj(int row,CIPActionMap *editedObj);

// Dialog Data
	//{{AFX_DATA(CDlgMainActionMap)
	enum { IDD = IDD_MAIN_ACTIONMAP };
	static CReportCtrl	m_ListActionMap;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgMainActionMap)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgMainActionMap)
	afx_msg void OnBtnAdd();
	afx_msg void OnBtnDelete();
	afx_msg void OnBtnEdit();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnClose();
	afx_msg void OnBtnOk();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	static void insertRowToList(int rowIndex,CIPActionMap ipAct);
	static void deleteRowFromList(int rowIndex);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGMAINACTIONMAP_H__92663118_3D34_41C9_B873_DFA54F91CD6A__INCLUDED_)
