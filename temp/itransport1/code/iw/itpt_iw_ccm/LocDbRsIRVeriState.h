#if !defined(AFX_LOCDBRSIRVERISTATE_H__851EDD9B_8593_4529_933F_03CA64733801__INCLUDED_)
#define AFX_LOCDBRSIRVERISTATE_H__851EDD9B_8593_4529_933F_03CA64733801__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRVeriState.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRVeriState recordset

class CLocDbRsIRVeriState : public CRecordset
{
public:
	CLocDbRsIRVeriState(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRVeriState)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRVeriState, CRecordset)
	long	m_OBJECTID;
	int		m_VERI_STATE_ID;
	CString	m_VERI_STATE_DESC;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRVeriState)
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

#endif // !defined(AFX_LOCDBRSIRVERISTATE_H__851EDD9B_8593_4529_933F_03CA64733801__INCLUDED_)
