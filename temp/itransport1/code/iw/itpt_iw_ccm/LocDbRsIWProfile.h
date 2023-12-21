#if !defined(AFX_LOCDBRSIWPROFILE_H__988AF71A_8650_46DC_BED5_4DAE37F7B6D3__INCLUDED_)
#define AFX_LOCDBRSIWPROFILE_H__988AF71A_8650_46DC_BED5_4DAE37F7B6D3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIWProfile.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWProfile recordset

class CLocDbRsIWProfile : public CRecordset
{
public:
	CLocDbRsIWProfile(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIWProfile)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIWProfile, CRecordset)
	CString	m_PROFILE_ID;
	CString	m_PROFILE_DESC;
	long	m_ZONE_BASED;
	long	m_TRAINING_FLAG;
	CString	m_CONTROL_MODE;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIWProfile)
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

#endif // !defined(AFX_LOCDBRSIWPROFILE_H__988AF71A_8650_46DC_BED5_4DAE37F7B6D3__INCLUDED_)
