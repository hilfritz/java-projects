#if !defined(AFX_LOCDBRSIRDIR_H__F462FC87_BA71_41C9_AE58_CD7CF29A4B2E__INCLUDED_)
#define AFX_LOCDBRSIRDIR_H__F462FC87_BA71_41C9_AE58_CD7CF29A4B2E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRDir.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRDir recordset

class CLocDbRsIRDir : public CRecordset
{
public:
	CLocDbRsIRDir(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRDir)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRDir, CRecordset)
	long	m_OBJECTID;
	int		m_DIR_ID;
	CString	m_EWAY_NAME;
	CString	m_DIR_DESC;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRDir)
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

#endif // !defined(AFX_LOCDBRSIRDIR_H__F462FC87_BA71_41C9_AE58_CD7CF29A4B2E__INCLUDED_)
