#if !defined(AFX_LOCDBRSIRVISIBILITY_H__2194E2BD_940D_4FC3_BBCA_4062F88CD71C__INCLUDED_)
#define AFX_LOCDBRSIRVISIBILITY_H__2194E2BD_940D_4FC3_BBCA_4062F88CD71C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRVisibility.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRVisibility recordset

class CLocDbRsIRVisibility : public CRecordset
{
public:
	CLocDbRsIRVisibility(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRVisibility)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRVisibility, CRecordset)
	long	m_OBJECTID;
	int		m_VISIBILITY_ID;
	CString	m_VISIBILITY_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRVisibility)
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

#endif // !defined(AFX_LOCDBRSIRVISIBILITY_H__2194E2BD_940D_4FC3_BBCA_4062F88CD71C__INCLUDED_)
