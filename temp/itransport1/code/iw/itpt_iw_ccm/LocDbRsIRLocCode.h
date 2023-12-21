#if !defined(AFX_LOCDBRSIRLOCCODE_H__40D0407B_AD91_4564_8645_A66A1902CB58__INCLUDED_)
#define AFX_LOCDBRSIRLOCCODE_H__40D0407B_AD91_4564_8645_A66A1902CB58__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRLocCode.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRLocCode recordset

class CLocDbRsIRLocCode : public CRecordset
{
public:
	CLocDbRsIRLocCode(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRLocCode)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRLocCode, CRecordset)
	long	m_OBJECTID;
	int		m_LOC_TYPE_ID;
	int		m_LOC_CODE_ID;
	CString	m_LOC_CODE_DESC;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRLocCode)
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

#endif // !defined(AFX_LOCDBRSIRLOCCODE_H__40D0407B_AD91_4564_8645_A66A1902CB58__INCLUDED_)
