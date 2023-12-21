#if !defined(AFX_LOCDBRSIWFUNC_H__44ED93FD_DF50_4C81_AB0E_C27209A397B9__INCLUDED_)
#define AFX_LOCDBRSIWFUNC_H__44ED93FD_DF50_4C81_AB0E_C27209A397B9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIWFunc.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWFunc recordset

class CLocDbRsIWFunc : public CRecordset
{
public:
	CLocDbRsIWFunc(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIWFunc)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIWFunc, CRecordset)
	CString	m_FUNC_ID;
	CString	m_FUNC_DESC;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIWFunc)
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

#endif // !defined(AFX_LOCDBRSIWFUNC_H__44ED93FD_DF50_4C81_AB0E_C27209A397B9__INCLUDED_)
