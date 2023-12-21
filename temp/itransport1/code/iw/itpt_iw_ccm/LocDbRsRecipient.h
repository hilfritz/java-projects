#if !defined(AFX_LOCDBRSRECIPIENT_H__AAA2B3DE_2C6D_4585_B127_F434A241E931__INCLUDED_)
#define AFX_LOCDBRSRECIPIENT_H__AAA2B3DE_2C6D_4585_B127_F434A241E931__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsRecipient.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRecipient recordset

class CLocDbRsRecipient : public CRecordset
{
public:
	CLocDbRsRecipient(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsRecipient)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsRecipient, CRecordset)
	long	m_OBJECTID;
	CString	m_NAME;
	CString	m_SALUTATION;
	CString	m_ORGANIZATION;
	long	m_PGR_NO;
	long	m_FAX_NO;
	CString	m_PHONE_NO;
	CString m_HANDPHONE;
	CString m_DESIGNATION;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsRecipient)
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

#endif // !defined(AFX_LOCDBRSRECIPIENT_H__AAA2B3DE_2C6D_4585_B127_F434A241E931__INCLUDED_)
