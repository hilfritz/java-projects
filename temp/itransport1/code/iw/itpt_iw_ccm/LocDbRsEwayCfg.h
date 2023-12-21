#if !defined(AFX_LOCDBRSEWAYCFG_H__D8C21643_BB86_455E_BF72_260726766883__INCLUDED_)
#define AFX_LOCDBRSEWAYCFG_H__D8C21643_BB86_455E_BF72_260726766883__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsEwayCfg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsEwayCfg recordset

class CLocDbRsEwayCfg : public CRecordset
{
public:
	CLocDbRsEwayCfg(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsEwayCfg)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsEwayCfg, CRecordset)
	long	m_OBJECTID;
	int		m_EWAY_CODE;
	CString	m_EWAY_LAB;
	float	m_EWAY_SRP;
	float	m_EWAY_ERP;
	CString	m_EWAY_DUP;
	CString	m_EWAY_DDO;
	int		m_EWAY_IST;
	CString	m_EWAY_NAME;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsEwayCfg)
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

#endif // !defined(AFX_LOCDBRSEWAYCFG_H__D8C21643_BB86_455E_BF72_260726766883__INCLUDED_)
