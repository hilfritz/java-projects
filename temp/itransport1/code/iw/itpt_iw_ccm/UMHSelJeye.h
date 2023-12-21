#if !defined(AFX_UMHSELJEYE_H__DBA51936_A33E_4767_870B_A49FAFAA21E0__INCLUDED_)
#define AFX_UMHSELJEYE_H__DBA51936_A33E_4767_870B_A49FAFAA21E0__INCLUDED_


#include "ReportCtrl.h"
#include "TechAlarmShareData.h"

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// UMHSelJeye.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CUMHSelJeye dialog

class CUMHSelJeye : public CDialog
{
// Construction
public:
	CUMHSelJeye(CWnd* pParent = NULL);   // standard constructor
    CString sEquipment_ID;
    CString sEquipment_Type;

// Dialog Data
	//{{AFX_DATA(CUMHSelJeye)
	enum { IDD = IDD_DLG_UMH_SEL_JEYE };
	CTreeCtrl	m_SelectTree;
	CReportCtrl	m_List;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUMHSelJeye)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CUMHSelJeye)
	virtual void OnCancel();
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
  void InitListHeader();
  void InitEqtArray();
  BOOL InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM    lParam);
  BOOL InitTreeRootItem(HTREEITEM hParent,HTREEITEM *hItem, CString sTitle, LPARAM lParam); 
  
  CTechAlarmShareData tech_alarm;
  TV_INSERTSTRUCT TreeCtrlItem;
  	
  void LoadEquipmentList( CString sItemText);

   CArray<CGlobeVar::ST_JEYEEqtInfoStruct,CGlobeVar::ST_JEYEEqtInfoStruct> aJEYEEqtInfo;
   
  
   CIWApp *pApp ;

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_UMHSELJEYE_H__DBA51936_A33E_4767_870B_A49FAFAA21E0__INCLUDED_)
