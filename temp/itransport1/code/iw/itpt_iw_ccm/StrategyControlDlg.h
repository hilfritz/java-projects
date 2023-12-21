#if !defined(AFX_STRATEGYCONTROLDLG_H__EF9E7E19_0C0D_4976_A689_C4316A4FBFB2__INCLUDED_)
#define AFX_STRATEGYCONTROLDLG_H__EF9E7E19_0C0D_4976_A689_C4316A4FBFB2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// StrategyControlDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CStrategyControlDlg dialog
#include "PMCSDialog.h"

class ST_STG
{
public:
	short sac;
	short cac;

	long cdr_ack;
public:
	ST_STG ()
	{
		sac = 0;
		cac = 0;
		cdr_ack = 0;
	}
	
	int GetSac()
	{
		return sac;
	}
	
	int GetCac()
	{
		return cac;
	}

};

class CStrategyControlDlg : public CPMCSDialog
{
// Construction
public:
	void HideNewStatus(BOOL bHide);
	void HideCurrentStatus(BOOL bHide);


	ST_STG GetCurrentStatus();
	ST_STG stCurStatus;
	ST_STG stNewStatus;
	void ShowCurrentStatus(ST_STG stStg);
	
	void DoAction(CString sType, CString sCommand);
	CStrategyControlDlg(CWnd* pParent = NULL);   // standard constructor
	CString sSelEquipID;

// Dialog Data
	//{{AFX_DATA(CStrategyControlDlg)
	enum { IDD = IDD_DLG_STRATEGY_CLASS };
	CStatic	m_cCACRes;
	CButton	m_cNewMode;
	CEdit	m_cCurMode;
	CStatic	m_Mark;
	CString	m_sCurMode;
	int		m_nActiveMode;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CStrategyControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CStrategyControlDlg)
	virtual void OnOK();
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()


//*YL*----------------------------------------------------------------
private:
	void ClearCurrentStatus();
	bool bPPEdit;
	bool bTagging;
	bool bGisEC;
	void SendEquipmentControl(CString sEquipID);
	void AddToCmdList(CString sEquipID);
	void DisplayResult(CString sReply);
//*YL*----------------------------------------------------------------

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STRATEGYCONTROLDLG_H__EF9E7E19_0C0D_4976_A689_C4316A4FBFB2__INCLUDED_)
