#if !defined(AFX_LOCDBRSIRIFMAPSTATUS_H__F25840BC_838E_4D71_889E_1855B1E0C065__INCLUDED_)
#define AFX_LOCDBRSIRIFMAPSTATUS_H__F25840BC_838E_4D71_889E_1855B1E0C065__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRIfmApStatus.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRIfmApStatus recordset

class CLocDbRsIRIfmApStatus : public CRecordset
{
public:
	CLocDbRsIRIfmApStatus(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRIfmApStatus)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRIfmApStatus, CRecordset)
	long	m_OBJECTID;
	int		m_TEM_AP_STATUS_ID;
	CString	m_TEM_AP_STATUS_DESC;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRIfmApStatus)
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

#endif // !defined(AFX_LOCDBRSIRIFMAPSTATUS_H__F25840BC_838E_4D71_889E_1855B1E0C065__INCLUDED_)
