#if !defined(AFX_LOCDBRSIRACCTYPE_H__F0EAA158_0979_4200_A40C_42D9166498AC__INCLUDED_)
#define AFX_LOCDBRSIRACCTYPE_H__F0EAA158_0979_4200_A40C_42D9166498AC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRAccType.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRAccType recordset

class CLocDbRsIRAccType : public CRecordset
{
public:
	CLocDbRsIRAccType(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRAccType)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRAccType, CRecordset)
	long	m_OBJECTID;
	int		m_ACC_TYPE_ID;
	CString	m_ACC_TYPE_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRAccType)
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

#endif // !defined(AFX_LOCDBRSIRACCTYPE_H__F0EAA158_0979_4200_A40C_42D9166498AC__INCLUDED_)
