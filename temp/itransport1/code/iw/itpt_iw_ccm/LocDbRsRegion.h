#if !defined(AFX_LOCDBRSREGION_H__32D9AAC6_0692_489D_A0A0_AEB2220FA260__INCLUDED_)
#define AFX_LOCDBRSREGION_H__32D9AAC6_0692_489D_A0A0_AEB2220FA260__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsRegion.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRegion recordset

class CLocDbRsRegion : public CRecordset
{
public:
	CLocDbRsRegion(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsRegion)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsRegion, CRecordset)
	long	m_OBJECTID;
	long	m_SITE_ID;
	int		m_SS_NO;
	CString	m_REGION_NAME;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsRegion)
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

#endif // !defined(AFX_LOCDBRSREGION_H__32D9AAC6_0692_489D_A0A0_AEB2220FA260__INCLUDED_)
