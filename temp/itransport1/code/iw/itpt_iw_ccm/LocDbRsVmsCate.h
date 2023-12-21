#if !defined(AFX_LOCDBRSVMSCATE_H__2B2E9082_0862_457C_8715_FD53254E028F__INCLUDED_)
#define AFX_LOCDBRSVMSCATE_H__2B2E9082_0862_457C_8715_FD53254E028F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsVmsCate.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsVmsCate recordset

class CLocDbRsVmsCate : public CRecordset
{
public:
	CLocDbRsVmsCate(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsVmsCate)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsVmsCate, CRecordset)
	long	m_CATEGORY_LABEL;
	CString	m_CATEGORY_NAME;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsVmsCate)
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

#endif // !defined(AFX_LOCDBRSVMSCATE_H__2B2E9082_0862_457C_8715_FD53254E028F__INCLUDED_)
