#if !defined(AFX_ENVIRONMEASURELISTDLG_H__47AF76D9_DDD7_4B47_AD32_4B4B171C6BEB__INCLUDED_)
#define AFX_ENVIRONMEASURELISTDLG_H__47AF76D9_DDD7_4B47_AD32_4B4B171C6BEB__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EnvironMeasureListDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CEnvironMeasureListDlg dialog
#include"MainFrm.h"

class CEnvironMeasureListDlg : public CControllableDialog
{
// Construction
public:
	class All_Equipment_Type
	{
	public:
		CString sName;
		CString sAbbrev;
		unsigned int nStatus;

		All_Equipment_Type()
		{
		sName = _T("");
		sAbbrev = _T("");
		nStatus = 0;

		}
	};

    
	CEnvironMeasureListDlg(CWnd* pParent = NULL);   // standard constructor
    static CArray <All_Equipment_Type,All_Equipment_Type> EmasEqtC;
    static CArray <All_Equipment_Type,All_Equipment_Type> EmasEqtC_Backup;

	static void InitArray();
private:
	void InitList();
	void InitTree();
    
// Dialog Data
	//{{AFX_DATA(CEnvironMeasureListDlg)
	enum { IDD = IDD_DLG_ENVLST };
	CReportCtrl	m_EnvFilterLst;
	CTreeCtrl	m_EnvTreeFilterLst;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEnvironMeasureListDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEnvironMeasureListDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangedEnvtreelst(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnClickSelone();
	afx_msg void OnClickSelall();
	afx_msg void OnClickRemoveall();
	afx_msg void OnClickRemoveone();
	virtual void OnOK();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg void OnCreateUmhWviAlarm();
	afx_msg void OnUpdateCreateUmhWviAlarm(CCmdUI* pCmdUI);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ENVIRONMEASURELISTDLG_H__47AF76D9_DDD7_4B47_AD32_4B4B171C6BEB__INCLUDED_)
