#if !defined(AFX_LOCDBRSIRBREAKDOWNTYPE_H__650B6F31_8C93_497A_8B26_8C529E8BE8E1__INCLUDED_)
#define AFX_LOCDBRSIRBREAKDOWNTYPE_H__650B6F31_8C93_497A_8B26_8C529E8BE8E1__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRBreakdownType.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRBreakdownType recordset

class CLocDbRsIRBreakdownType : public CRecordset
{
public:
	CLocDbRsIRBreakdownType(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRBreakdownType)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRBreakdownType, CRecordset)
	long	m_OBJECTID;
	int		m_BREAKDOWN_TYPE_ID;
	CString	m_BREAKDOWN_TYPE_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRBreakdownType)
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

#endif // !defined(AFX_LOCDBRSIRBREAKDOWNTYPE_H__650B6F31_8C93_497A_8B26_8C529E8BE8E1__INCLUDED_)
