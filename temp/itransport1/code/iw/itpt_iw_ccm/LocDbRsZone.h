#if !defined(AFX_LOCDBRSZONE_H__3B198199_D7C9_43FF_8ADD_88342DD95A96__INCLUDED_)
#define AFX_LOCDBRSZONE_H__3B198199_D7C9_43FF_8ADD_88342DD95A96__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsZone.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsZone recordset

class CLocDbRsZone : public CRecordset
{
public:
	CLocDbRsZone(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsZone)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsZone, CRecordset)
	long	m_ID;
	long	m_ZONE_ID;
	CString	m_ZONE_DESC;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsZone)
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

#endif // !defined(AFX_LOCDBRSZONE_H__3B198199_D7C9_43FF_8ADD_88342DD95A96__INCLUDED_)
