#if !defined(AFX_LOCDBRSZONECOVERAGE_H__0DD493EF_1F1C_42D8_9B3A_F29ADD865CFE__INCLUDED_)
#define AFX_LOCDBRSZONECOVERAGE_H__0DD493EF_1F1C_42D8_9B3A_F29ADD865CFE__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsZoneCoverage.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsZoneCoverage recordset

class CLocDbRsZoneCoverage : public CRecordset
{
public:
	CLocDbRsZoneCoverage(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsZoneCoverage)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsZoneCoverage, CRecordset)
	long	m_ID;
	long	m_COVERING_ZONE;
	long	m_COVERED_ZONE;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsZoneCoverage)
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

#endif // !defined(AFX_LOCDBRSZONECOVERAGE_H__0DD493EF_1F1C_42D8_9B3A_F29ADD865CFE__INCLUDED_)
