#if !defined(AFX_ADDACTIONVALUE_H__B97DDB0C_3BFE_4AB0_B746_85A4701AFA86__INCLUDED_)
#define AFX_ADDACTIONVALUE_H__B97DDB0C_3BFE_4AB0_B746_85A4701AFA86__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// AddActionValue.h : header file
//

/**
 * <p>Title: CAddActionValue/p>
 * <p>Description: Dialog for user to enter parameters to Add a Sim Action Value</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 6.0
 *
 *  Date			Version		 Author         Description
 * 20050920		6.0				Sim Ho		Enhancement after fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CAddActionValue : public CDialog
{
// Construction
public:
	CAddActionValue(CWnd* pParent = NULL);   // standard constructor
	void setEqtTypeForGUIEnv(CString eqtType,bool isNewObj, CIPAction ipact);

// Dialog Data
	//{{AFX_DATA(CAddActionValue)
	enum { IDD = IDD_ADDACTIONVALUE };
	CString	m_ActionType;
	float	m_CompLevel;
	int		m_Flane;
	CString	m_Line1;
	CString	m_Line2;
	CString	m_Line1a;
	CString	m_Line1b;
	CString	m_Line2a;
	CString	m_Line2b;
	CString	m_Line3;
	CString	m_Line3a;
	CString	m_Line3b;
	float	m_NewValue;
	int		m_Tlane;
	CString	m_LblNewValue;
	CString	m_LblTlane;
	CString	m_LblFlane;
	CString	m_LblLine1;
	CString	m_LblLine1a;
	CString	m_LblLine1b;
	CString	m_LblLine2;
	CString	m_LblLine2a;
	CString	m_LblLine2b;
	CString	m_LblLine3;
	CString	m_LblLine3a;
	CString	m_LblLine3b;
	CString	m_LblCompLevel;
	int		m_VehClass;
	CString	m_LblIRTypeVisi;
	CString	m_Line1c;
	CString	m_Line1d;
	CString	m_Line1e;
	CString	m_Line1f;
	CString	m_Line1g;
	CString	m_Line1h;
	CString	m_Line1i;
	CString	m_Line2c;
	CString	m_Line2d;
	CString	m_Line2e;
	CString	m_Line2f;
	CString	m_Line2g;
	CString	m_Line2h;
	CString	m_Line2i;
	CString	m_Line3c;
	CString	m_Line3d;
	CString	m_Line3e;
	CString	m_Line3f;
	CString	m_Line3g;
	CString	m_Line3h;
	CString	m_Line3i;
	CString	m_LblLine1c;
	CString	m_LblLine1d;
	CString	m_LblLine1e;
	CString	m_LblLine1f;
	CString	m_LblLine1g;
	CString	m_LblLine1h;
	CString	m_LblLine1i;
	CString	m_LblLine2c;
	CString	m_LblLine2d;
	CString	m_LblLine2e;
	CString	m_LblLine2f;
	CString	m_LblLine2g;
	CString	m_LblLine2h;
	CString	m_LblLine2i;
	CString	m_LblLine3c;
	CString	m_LblLine3d;
	CString	m_LblLine3e;
	CString	m_LblLine3f;
	CString	m_LblLine3g;
	CString	m_LblLine3h;
	CString	m_LblLine3i;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CAddActionValue)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CAddActionValue)
	virtual void OnOK();
	virtual void OnCancel();
	virtual BOOL OnInitDialog();
	afx_msg void OnSelendokComboChgtype();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
		CString eqtType_;
		CIPAction ipAct_;
		bool isNewObj_;
		void setActTypeComboBox(CIPAction ipAct) ;
		void setCmdListEditBox(CIPAction ipAct) ;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ADDACTIONVALUE_H__B97DDB0C_3BFE_4AB0_B746_85A4701AFA86__INCLUDED_)
