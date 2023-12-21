#if !defined(AFX_LOCDBRSIRDANGERTYPE_H__82D4DD91_6119_4FC2_ADDE_4861C31D1D05__INCLUDED_)
#define AFX_LOCDBRSIRDANGERTYPE_H__82D4DD91_6119_4FC2_ADDE_4861C31D1D05__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRDangerType.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRDangerType recordset

class CLocDbRsIRDangerType : public CRecordset
{
public:
	CLocDbRsIRDangerType(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRDangerType)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRDangerType, CRecordset)
	long	m_OBJECTID;
	int		m_DANGER_TYPE_ID;
	CString	m_DANGER_TYPE_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRDangerType)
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

#endif // !defined(AFX_LOCDBRSIRDANGERTYPE_H__82D4DD91_6119_4FC2_ADDE_4861C31D1D05__INCLUDED_)
