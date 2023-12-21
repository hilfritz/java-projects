#if !defined(AFX_LOCDBRSIRTOWINGTYPE_H__574186B4_4C34_4C9F_A48B_CE0310E12D85__INCLUDED_)
#define AFX_LOCDBRSIRTOWINGTYPE_H__574186B4_4C34_4C9F_A48B_CE0310E12D85__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRTowingType.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRTowingType recordset

class CLocDbRsIRTowingType : public CRecordset
{
public:
	CLocDbRsIRTowingType(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRTowingType)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRTowingType, CRecordset)
	long	m_OBJECTID;
	int		m_TOWING_TYPE_ID;
	CString	m_TOWING_TYPE_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRTowingType)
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

#endif // !defined(AFX_LOCDBRSIRTOWINGTYPE_H__574186B4_4C34_4C9F_A48B_CE0310E12D85__INCLUDED_)
