#if !defined(AFX_ACTIONPLANDELAYDLG_H__46EF9EF2_DCFD_4F2D_B9C6_0D03F87BEC42__INCLUDED_)
#define AFX_ACTIONPLANDELAYDLG_H__46EF9EF2_DCFD_4F2D_B9C6_0D03F87BEC42__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ActionPlanDelayDlg.h : header file
//

#include "ControllableDialog.h"
#include "ActionPlanOIInterface.h"
#include "IWErrorMsgDlg.h"

/////////////////////////////////////////////////////////////////////////////
// CActionPlanDelayDlg dialog

class CIWApp;
class CActionPlanDelayDlg : public CControllableDialog
{
// Construction
public:
	void SetDelayVal(int nDelay);
	CActionPlanDelayDlg(CWnd* pParent = NULL);   // standard constructor

	// Inheritance from CControllableDialog class
	void	DoAction(CString sType, CString sCommand);

	// Member functions
	BOOL	m_CheckUserInput();
	void	m_LoadSelection();
	void	m_AddPPCmdToBuffer(PPCommandStruct);

	// Member variables
	int	m_iWorkMode;	// 0 - Add to PP; 1 - Edit and Modify; 2 - View Only
	int	m_iCmdIndex;
	int	m_iDelay;
	long m_iPlanID;
	PPCommandStruct		m_PPCmdString;
	PPCommandStruct     m_IPCmdString;

// Dialog Data
	//{{AFX_DATA(CActionPlanDelayDlg)
	enum { IDD = IDD_DLG_ACTION_PLAN_DELAY };
	CString	m_Delay;
	BOOL	m_bFCT;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CActionPlanDelayDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CActionPlanDelayDlg)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	CIWApp *pApp;
	CMainFrame *pFrame;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ACTIONPLANDELAYDLG_H__46EF9EF2_DCFD_4F2D_B9C6_0D03F87BEC42__INCLUDED_)
