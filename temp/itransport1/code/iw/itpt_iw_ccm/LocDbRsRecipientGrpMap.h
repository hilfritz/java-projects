#if !defined(AFX_LOCDBRSRECIPIENTGRPMAP_H__35F450A7_7C4B_4A19_88AC_42EED85A457A__INCLUDED_)
#define AFX_LOCDBRSRECIPIENTGRPMAP_H__35F450A7_7C4B_4A19_88AC_42EED85A457A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsRecipientGrpMap.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRecipientGrpMap recordset

class CLocDbRsRecipientGrpMap : public CRecordset
{
public:
	CLocDbRsRecipientGrpMap(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsRecipientGrpMap)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsRecipientGrpMap, CRecordset)
	long	m_OBJECTID;
	CString	m_GROUP_ID;
	CString	m_RECIPIENT_NAME;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsRecipientGrpMap)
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

#endif // !defined(AFX_LOCDBRSRECIPIENTGRPMAP_H__35F450A7_7C4B_4A19_88AC_42EED85A457A__INCLUDED_)
