#if !defined(AFX_ELS1PLANTFAILUREDLG_H__D7367490_CDC1_43B4_89DD_BF6D2515F9FC__INCLUDED_)
#define AFX_ELS1PLANTFAILUREDLG_H__D7367490_CDC1_43B4_89DD_BF6D2515F9FC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1PlantFailureDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CEls1PlantFailureDlg dialog

class CEls1PlantFailureDlg : public CDialog
{
// Construction
public:
	CEls1PlantFailureDlg(CWnd* pParent = NULL);   // standard constructor
     
	void SetTextField(CIRDataPlantFailure *pIr);
	void RetrieveDlgData(CIRDataPlantFailure *pIr);
    int CreateContent(CDC *pDC, int YCoor);
	CString GetPlantFailureDesc(int nID);
	int GetPlantFailureID(CString sType);

	void DisableEditFields(BOOL flag);
    void DisableComments(BOOL flag);
// Dialog Data
	//{{AFX_DATA(CEls1PlantFailureDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_PLANTFAILURE };
	CEdit	m_Comments;
	CComboBox	m_cbo_plantfailure_type;
	CString	m_strComments;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1PlantFailureDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL

// Implementation
protected:
     CString GetComments();
	 
	// Generated message map functions
	//{{AFX_MSG(CEls1PlantFailureDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangeCboPlantfailureType();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1PLANTFAILUREDLG_H__D7367490_CDC1_43B4_89DD_BF6D2515F9FC__INCLUDED_)
