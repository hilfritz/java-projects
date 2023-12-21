#if !defined(AFX_LOCDBRSIRPARTNERTYPE_H__F0A66681_814E_40D2_A472_9AD3B1D6CA5E__INCLUDED_)
#define AFX_LOCDBRSIRPARTNERTYPE_H__F0A66681_814E_40D2_A472_9AD3B1D6CA5E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRPartnerType.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRPartnerType recordset

class CLocDbRsIRPartnerType : public CRecordset
{
public:
	CLocDbRsIRPartnerType(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRPartnerType)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRPartnerType, CRecordset)
	long	m_OBJECTID;
	int		m_PARTNER_TYPE_ID;
	CString	m_PARTNER_TYPE_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRPartnerType)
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

#endif // !defined(AFX_LOCDBRSIRPARTNERTYPE_H__F0A66681_814E_40D2_A472_9AD3B1D6CA5E__INCLUDED_)
