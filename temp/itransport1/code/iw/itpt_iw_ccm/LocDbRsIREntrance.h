#if !defined(AFX_LOCDBRSIRENTRANCE_H__3282F5F7_2229_4650_A30A_DA3FCEF411A8__INCLUDED_)
#define AFX_LOCDBRSIRENTRANCE_H__3282F5F7_2229_4650_A30A_DA3FCEF411A8__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIREntrance.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIREntrance recordset

class CLocDbRsIREntrance : public CRecordset
{
public:
	CLocDbRsIREntrance(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIREntrance)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIREntrance, CRecordset)
	long	m_OBJECTID;
	CString	m_ENTRANCE_CODE;
	CString	m_ENTRANCE_NAME;
	CString	m_EWAY_LAB;
	int		m_DIR;
	double	m_KM_MARK;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIREntrance)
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

#endif // !defined(AFX_LOCDBRSIRENTRANCE_H__3282F5F7_2229_4650_A30A_DA3FCEF411A8__INCLUDED_)
