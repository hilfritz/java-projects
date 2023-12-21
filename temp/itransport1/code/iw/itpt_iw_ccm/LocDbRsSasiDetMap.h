#if !defined(AFX_LOCDBRSSASIDETMAP_H__D03298DC_786F_446F_9DEB_0C0637CFED89__INCLUDED_)
#define AFX_LOCDBRSSASIDETMAP_H__D03298DC_786F_446F_9DEB_0C0637CFED89__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsSasiDetMap.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsSasiDetMap recordset

class CLocDbRsSasiDetMap : public CRecordset
{
public:
	CLocDbRsSasiDetMap(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsSasiDetMap)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsSasiDetMap, CRecordset)
	long	m_OBJECTID;
	CString	m_REGION_NAME;
	int		m_SA_NO;
	int		m_SI_NO;
	int		m_SITE_SEQ;
	long	m_SITE_ID;
	int		m_DET_ID;
	long	m_LINK_ID;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsSasiDetMap)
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

#endif // !defined(AFX_LOCDBRSSASIDETMAP_H__D03298DC_786F_446F_9DEB_0C0637CFED89__INCLUDED_)
