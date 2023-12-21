#if !defined(AFX_LOCDBRSIRBREAKDOWN_H__4CB4E148_B7A0_4A3B_88B9_045CF57015A1__INCLUDED_)
#define AFX_LOCDBRSIRBREAKDOWN_H__4CB4E148_B7A0_4A3B_88B9_045CF57015A1__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRBreakdown.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRBreakdown recordset

class CLocDbRsIRBreakdown : public CRecordset
{
public:
	CLocDbRsIRBreakdown(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRBreakdown)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRBreakdown, CRecordset)
	long	m_OBJECTID;
	long	m_IR_ID;
	CTime	m_TIME_OF_REMOVAL;
	CString	m_DAMAGE;
	int		m_DANGER_TYPE;
	CString	m_DANGER_TYPE_OTH;
	int		m_BREAKDOWN_TYPE;
	CString	m_BREAKDOWN_TYPE_OTH;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRBreakdown)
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

#endif // !defined(AFX_LOCDBRSIRBREAKDOWN_H__4CB4E148_B7A0_4A3B_88B9_045CF57015A1__INCLUDED_)
