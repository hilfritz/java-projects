#if !defined(AFX_TAGGEDEQUIPMENTDLG_H__7D8128A0_C31A_4B46_BE29_A65CD24F8875__INCLUDED_)
#define AFX_TAGGEDEQUIPMENTDLG_H__7D8128A0_C31A_4B46_BE29_A65CD24F8875__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TaggedEquipmentDlg.h : header file
//


#include "ReportCtrl.h"
#include "ControllableDialog.h"


/////////////////////////////////////////////////////////////////////////////
// CTaggedEquipmentDlg dialog

class CTaggedEquipmentDlg : public CControllableDialog
{
// Construction
public:
	CTaggedEquipmentDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CTaggedEquipmentDlg)
	enum { IDD = IDD_DLG_TAGGED_EQUIPMENT };
	CReportCtrl	m_ListTagged;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTaggedEquipmentDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL
	

private:
	void LoadTaggedEquip();

public:
	CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> aTaggedEqt;


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTaggedEquipmentDlg)
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TAGGEDEQUIPMENTDLG_H__7D8128A0_C31A_4B46_BE29_A65CD24F8875__INCLUDED_)
