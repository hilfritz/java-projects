#if !defined(AFX_LIGHTBOOSTGROUPDLG_H__0916E157_4933_48BB_A63F_50AF6DC12424__INCLUDED_)
#define AFX_LIGHTBOOSTGROUPDLG_H__0916E157_4933_48BB_A63F_50AF6DC12424__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LightBoostGroupDlg.h : header file
//
#include "PMCSDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CLightBoostGroupDlg dialog

class ST_BLG
{
public:
	CString State;
	short tagging;
	CString comments;
	long cdb_ack;
public:
	ST_BLG ()
	{
		State = _T("");
		tagging = 0;
		comments = _T("");
		cdb_ack = 87;
	}
	
	ST_BLG GetState(ST_BLG stBlg)
	{
		stBlg.State = State;
		stBlg.tagging = tagging;
		stBlg.cdb_ack = cdb_ack;
		return stBlg;
	}
	
};

class CLightBoostGroupDlg : public CPMCSDialog
{
// Construction
public:
	void DoAction(CString sType, CString sCommand);
	ST_BLG stCurStatus;
	ST_BLG stNewStatus;
	CString sSelEquipID;
	CString sSelEquipCmd;

	int ShowCurrentStatus(ST_BLG stBlg);
	ST_BLG GetCurrentStatus();
	void HideNewStatus(BOOL bHide);
	void HideCurrentStatus(BOOL bHide);
	CLightBoostGroupDlg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CLightBoostGroupDlg)
	enum { IDD = IDD_DLG_LIGHT_BOOST_GROUP };
	CStatic	m_TagMode;
	CStatic	m_cCDBRes;
	CStatic	m_cOpeStatus;
	CButton	m_cChkReset;
	CStatic	m_Mark;
	BOOL	m_bChkReset;
	CString	m_sState;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLightBoostGroupDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CLightBoostGroupDlg)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnViewGis();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void ClearCurrentStatus();
	bool bPPEdit;
	bool bTagging;
	bool bGisEC;
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_LIGHTBOOSTGROUPDLG_H__0916E157_4933_48BB_A63F_50AF6DC12424__INCLUDED_)
