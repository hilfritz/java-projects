#if !defined(AFX_LOCDBRSIRLOCTYPE_H__062C16EA_0340_413D_8639_AD8B097C1778__INCLUDED_)
#define AFX_LOCDBRSIRLOCTYPE_H__062C16EA_0340_413D_8639_AD8B097C1778__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRLocType.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRLocType recordset

class CLocDbRsIRLocType : public CRecordset
{
public:
	CLocDbRsIRLocType(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRLocType)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRLocType, CRecordset)
	long	m_OBJECTID;
	int		m_LOC_TYPE_ID;
	CString	m_LOC_TYPE_DESC;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRLocType)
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

#endif // !defined(AFX_LOCDBRSIRLOCTYPE_H__062C16EA_0340_413D_8639_AD8B097C1778__INCLUDED_)
