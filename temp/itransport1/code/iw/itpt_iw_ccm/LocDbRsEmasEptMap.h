#if !defined(AFX_LOCDBRSEMASEPTMAP_H__C71CD4F8_3E59_46EB_A3B4_3DBB6EEB19AA__INCLUDED_)
#define AFX_LOCDBRSEMASEPTMAP_H__C71CD4F8_3E59_46EB_A3B4_3DBB6EEB19AA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsEmasEptMap.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsEmasEptMap recordset

class CLocDbRsEmasEptMap : public CRecordset
{
public:
	CLocDbRsEmasEptMap(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsEmasEptMap)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsEmasEptMap, CRecordset)
	long	m_OBJECTID;
	CString	m_EQUIP_ID;
	long	m_LINK_ID;
	//}}AFX_FIELD

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsEmasEptMap)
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

#endif // !defined(AFX_LOCDBRSEMASEPTMAP_H__C71CD4F8_3E59_46EB_A3B4_3DBB6EEB19AA__INCLUDED_)
