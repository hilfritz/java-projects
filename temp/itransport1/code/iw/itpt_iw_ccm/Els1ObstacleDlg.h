#if !defined(AFX_ELS1OBSTACLEDLG_H__79E4F18B_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
#define AFX_ELS1OBSTACLEDLG_H__79E4F18B_332C_11D7_8D0E_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1ObstacleDlg.h : header file
//

#include "ControllableDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CEls1ObstacleDlg dialog

class CEls1ObstacleDlg : public CControllableDialog
{
// Construction
public:
	bool bOver;
	void DisableEditFields(BOOL flag);
	void SetTextField(CIRDataObstacle *pIrObst);
	void RetrieveDlgData(CIRDataObstacle *pIrObst);
	CEls1ObstacleDlg(CWnd* pParent = NULL);   // standard constructor
	int CreateContent(CDC *pDC, int YCoor); // added by XS
    void DisableComments(BOOL flag);

// Dialog Data
	//{{AFX_DATA(CEls1ObstacleDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_OBSTACLE };
	CEdit	m_Comments;
	CStatic	m_static_arrow;
	CEdit	m_obstacle_type_others;
	CComboBox	m_cbo_obstacle_type;
	CString	m_strComments;
	CString	m_strObstacle_Other;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1ObstacleDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL



// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls1ObstacleDlg)
	afx_msg void OnSelchangeCboObstacleType();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	CString GetObstacleTypeDesc(int nID);
	int GetObstacleTypeID(CString sType);
	//added by XS
	CString GetObstacleType();
	CString GetComments();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1OBSTACLEDLG_H__79E4F18B_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
