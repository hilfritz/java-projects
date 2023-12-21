#if !defined(AFX_LOCDBRSIRTPCLEARANCE_H__71309FAA_AA77_470E_8A89_AEF24CA92C31__INCLUDED_)
#define AFX_LOCDBRSIRTPCLEARANCE_H__71309FAA_AA77_470E_8A89_AEF24CA92C31__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRTpClearance.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRTpClearance recordset

class CLocDbRsIRTpClearance : public CRecordset
{
public:
	CLocDbRsIRTpClearance(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRTpClearance)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRTpClearance, CRecordset)
	long	m_OBJECTID;
	int		m_TP_CLEARANCE_ID;
	CString	m_TP_CLEARANCE_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRTpClearance)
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

#endif // !defined(AFX_LOCDBRSIRTPCLEARANCE_H__71309FAA_AA77_470E_8A89_AEF24CA92C31__INCLUDED_)
