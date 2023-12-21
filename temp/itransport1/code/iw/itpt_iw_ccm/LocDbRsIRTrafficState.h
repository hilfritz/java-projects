#if !defined(AFX_LOCDBRSIRTRAFFICSTATE_H__D620EF09_953D_4D32_B09E_C6DB9AA62F84__INCLUDED_)
#define AFX_LOCDBRSIRTRAFFICSTATE_H__D620EF09_953D_4D32_B09E_C6DB9AA62F84__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRTrafficState.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRTrafficState recordset

class CLocDbRsIRTrafficState : public CRecordset
{
public:
	CLocDbRsIRTrafficState(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRTrafficState)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRTrafficState, CRecordset)
	long	m_OBJECTID;
	int		m_TRAFFIC_STATE_ID;
	CString	m_TRAFFIC_STATE_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRTrafficState)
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

#endif // !defined(AFX_LOCDBRSIRTRAFFICSTATE_H__D620EF09_953D_4D32_B09E_C6DB9AA62F84__INCLUDED_)
