#if !defined(AFX_ADDVMSACTIONMAP_H__43DCDE20_DA9A_45D6_9EC8_6B4D550DBB72__INCLUDED_)
#define AFX_ADDVMSACTIONMAP_H__43DCDE20_DA9A_45D6_9EC8_6B4D550DBB72__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// AddVMSActionMap.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CAddVMSActionMap dialog

class CAddVMSActionMap : public CDialog
{
// Construction
public:
	CAddVMSActionMap(CWnd* pParent = NULL);   // standard constructor
	void setEqtTypeForGUIEnv(CString eqtType,bool isNewObj, CIPActionMap ipact);

// Dialog Data
	//{{AFX_DATA(CAddVMSActionMap)
	enum { IDD = IDD_ADDACTIONMAP };
	CString	m_EqtID;
	float	m_EqtKm;
	long	m_EqtLink;
	long	m_FLink;
	long	m_TLink;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CAddVMSActionMap)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CAddVMSActionMap)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnSelendokComboIncrd();
	afx_msg void OnSelendokComboIncdir();
	afx_msg void OnSelendokComboLoccode();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
		CString eqtType_;
		CIPActionMap ipAct_;
		bool isNewObj_;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ADDVMSACTIONMAP_H__43DCDE20_DA9A_45D6_9EC8_6B4D550DBB72__INCLUDED_)
