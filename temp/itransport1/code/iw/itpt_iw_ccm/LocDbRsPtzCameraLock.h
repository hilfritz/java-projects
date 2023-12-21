#if !defined(AFX_LOCDBRSPTZCAMERALOCK_H__E7F16971_3FBD_4E39_8CA9_548E31CEDFB9__INCLUDED_)
#define AFX_LOCDBRSPTZCAMERALOCK_H__E7F16971_3FBD_4E39_8CA9_548E31CEDFB9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsPtzCameraLock.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsPtzCameraLock recordset

class CLocDbRsPtzCameraLock : public CRecordset
{
public:
	CLocDbRsPtzCameraLock(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsPtzCameraLock)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsPtzCameraLock, CRecordset)
	long	m_OBJECTID;
	CString	m_EQUIP_ID;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsPtzCameraLock)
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

#endif // !defined(AFX_LOCDBRSPTZCAMERALOCK_H__E7F16971_3FBD_4E39_8CA9_548E31CEDFB9__INCLUDED_)
