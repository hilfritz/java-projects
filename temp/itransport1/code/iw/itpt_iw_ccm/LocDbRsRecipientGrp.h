#if !defined(AFX_LOCDBRSRECIPIENTGRP_H__080497D6_DAD4_4495_98D4_81E4983EAB3B__INCLUDED_)
#define AFX_LOCDBRSRECIPIENTGRP_H__080497D6_DAD4_4495_98D4_81E4983EAB3B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsRecipientGrp.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRecipientGrp recordset

class CLocDbRsRecipientGrp : public CRecordset
{
public:
	CLocDbRsRecipientGrp(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsRecipientGrp)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsRecipientGrp, CRecordset)
	long	m_OBJECTID;
	CString	m_GROUP_ID;
	CString	m_GROUP_DESC;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsRecipientGrp)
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

#endif // !defined(AFX_LOCDBRSRECIPIENTGRP_H__080497D6_DAD4_4495_98D4_81E4983EAB3B__INCLUDED_)
