#if !defined(AFX_VMSLIBCATEDLG_H__825778EA_81B6_4694_AC58_03CEFC6E5C9B__INCLUDED_)
#define AFX_VMSLIBCATEDLG_H__825778EA_81B6_4694_AC58_03CEFC6E5C9B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// VmsLibCateDlg.h : header file
//


#include "GlobeVar.h"			//*YL*
#include "MainFrm.h"			//*YL*
#include "ControllableDialog.h"	//*YL*


/////////////////////////////////////////////////////////////////////////////
// CVmsLibCateDlg dialog

class CVmsLibCateDlg : public CControllableDialog
{
// Construction
public:
	CVmsLibCateDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CVmsLibCateDlg)
	enum { IDD = IDD_DLG_VMSLIB_CATEDIT };
	CButton	m_CateModify;
	CStatic	m_CateLabel;
	CButton	m_CateRemove;
	CButton	m_CateAddNew;
	CComboBox	m_CateType;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CVmsLibCateDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

 
//*YL*-----------------------------------------------------
public:
	int iCateID;
	int iSelIdx;
	CArray <CGlobeVar::ST_VMSMsgCateStruct, CGlobeVar::ST_VMSMsgCateStruct> aCateList;
	CGlobeVar::ST_VMSMsgCateStruct stCateStruct;
	CString sCateName;

	void RefreshDropList(BOOL bInit);
//*YL*-----------------------------------------------------


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CVmsLibCateDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangeCateType();
	afx_msg void OnCateAddnew();
	afx_msg void OnCateRemove();
	afx_msg void OnCateCancel();
	afx_msg void OnCateModify();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_VMSLIBCATEDLG_H__825778EA_81B6_4694_AC58_03CEFC6E5C9B__INCLUDED_)
