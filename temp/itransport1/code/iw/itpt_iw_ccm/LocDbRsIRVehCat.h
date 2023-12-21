#if !defined(AFX_LOCDBRSIRVEHCAT_H__5ABF03B9_76D0_4CEC_9BAC_594DE19BEECA__INCLUDED_)
#define AFX_LOCDBRSIRVEHCAT_H__5ABF03B9_76D0_4CEC_9BAC_594DE19BEECA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRVehCat.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRVehCat recordset

class CLocDbRsIRVehCat : public CRecordset
{
public:
	CLocDbRsIRVehCat(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRVehCat)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRVehCat, CRecordset)
	long	m_OBJECTID;
	int		m_VEH_CAT_ID;
	CString	m_VEH_CAT_DESC;
	int		m_TOW_FLAG;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRVehCat)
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

#endif // !defined(AFX_LOCDBRSIRVEHCAT_H__5ABF03B9_76D0_4CEC_9BAC_594DE19BEECA__INCLUDED_)
