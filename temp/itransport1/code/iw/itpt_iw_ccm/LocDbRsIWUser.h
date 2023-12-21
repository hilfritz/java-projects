#if !defined(AFX_LOCDBRSIWUSER_H__990C5D4D_54EE_4420_BF37_60C3A43DDD74__INCLUDED_)
#define AFX_LOCDBRSIWUSER_H__990C5D4D_54EE_4420_BF37_60C3A43DDD74__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIWUser.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWUser recordset

class CLocDbRsIWUser : public CRecordset
{
public:
	CLocDbRsIWUser(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIWUser)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIWUser, CRecordset)
	CString	m_USER_ID;
	CString	m_USER_NAME;
	CString	m_PASS_WORD;
	CString	m_USER_DESC;
	CString	m_PROFILE_ID;
	//CTime	m_LAST_PWD_DATE;	//*YL*
	CString	m_LAST_PWD_DATE;	//*YL*
	int		m_Blocked;			//*YL*
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIWUser)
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

#endif // !defined(AFX_LOCDBRSIWUSER_H__990C5D4D_54EE_4420_BF37_60C3A43DDD74__INCLUDED_)
