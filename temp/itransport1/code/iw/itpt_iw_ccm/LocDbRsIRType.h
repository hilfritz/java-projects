#if !defined(AFX_LOCDBRSIRTYPE_H__840C9ADA_BB96_4370_8E44_0E43EE9B8CE3__INCLUDED_)
#define AFX_LOCDBRSIRTYPE_H__840C9ADA_BB96_4370_8E44_0E43EE9B8CE3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRType.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRType recordset

class CLocDbRsIRType : public CRecordset
{
public:
	CLocDbRsIRType(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRType)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRType, CRecordset)
	long	m_OBJECTID;
	int		m_TYPE_ID;
	CString	m_TYPE_DESC;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRType)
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

#endif // !defined(AFX_LOCDBRSIRTYPE_H__840C9ADA_BB96_4370_8E44_0E43EE9B8CE3__INCLUDED_)
