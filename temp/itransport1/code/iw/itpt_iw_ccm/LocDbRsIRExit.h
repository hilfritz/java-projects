#if !defined(AFX_LOCDBRSIREXIT_H__AF475183_DF6C_45E1_8D70_8F57D542A612__INCLUDED_)
#define AFX_LOCDBRSIREXIT_H__AF475183_DF6C_45E1_8D70_8F57D542A612__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRExit.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRExit recordset

class CLocDbRsIRExit : public CRecordset
{
public:
	CLocDbRsIRExit(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRExit)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRExit, CRecordset)
	long	m_OBJECTID;
	CString	m_EXIT_CODE;
	CString	m_EXIT_NAME;
	CString	m_EWAY_LAB;
	int		m_DIR;
	double	m_KM_MARK;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRExit)
	public:
	virtual CString GetDefaultConnect();    // Default connection string
	virtual CString GetDefaultSQL();    // Default SQL for Recordset
	virtual void DoFieldExchange(CFieldExchange* pFX);  // RFX support
	//}}AFX_VIRTUAL

// Implementation
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_LOCDBRSIREXIT_H__AF475183_DF6C_45E1_8D70_8F57D542A612__INCLUDED_)
