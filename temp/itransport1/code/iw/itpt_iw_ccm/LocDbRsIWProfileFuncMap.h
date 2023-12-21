#if !defined(AFX_LOCDBRSIWPROFILEFUNCMAP_H__D8B11EFC_1C88_4300_A7BB_EBA3629021D1__INCLUDED_)
#define AFX_LOCDBRSIWPROFILEFUNCMAP_H__D8B11EFC_1C88_4300_A7BB_EBA3629021D1__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIWProfileFuncMap.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWProfileFuncMap recordset

class CLocDbRsIWProfileFuncMap : public CRecordset
{
public:
	CLocDbRsIWProfileFuncMap(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIWProfileFuncMap)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIWProfileFuncMap, CRecordset)
	CString	m_PROFILE_ID;
	CString	m_FUNC_ID;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIWProfileFuncMap)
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

#endif // !defined(AFX_LOCDBRSIWPROFILEFUNCMAP_H__D8B11EFC_1C88_4300_A7BB_EBA3629021D1__INCLUDED_)
