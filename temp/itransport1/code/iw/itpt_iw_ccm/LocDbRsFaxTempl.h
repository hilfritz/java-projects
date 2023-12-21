#if !defined(AFX_LOCDBRSFAXTEMPL_H__C57E12AE_7C6F_4A8E_87A6_FACFAC377F66__INCLUDED_)
#define AFX_LOCDBRSFAXTEMPL_H__C57E12AE_7C6F_4A8E_87A6_FACFAC377F66__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsFaxTempl.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsFaxTempl recordset

class CLocDbRsFaxTempl : public CRecordset
{
public:
	CLocDbRsFaxTempl(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsFaxTempl)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsFaxTempl, CRecordset)
	long	m_OBJECTID;
	CString	m_IR_FIELDS;
	int		m_DISP_SEQ;
	CString	m_FIELD_DESC;
	CString	m_TEMPL_TYPE;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsFaxTempl)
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

#endif // !defined(AFX_LOCDBRSFAXTEMPL_H__C57E12AE_7C6F_4A8E_87A6_FACFAC377F66__INCLUDED_)
