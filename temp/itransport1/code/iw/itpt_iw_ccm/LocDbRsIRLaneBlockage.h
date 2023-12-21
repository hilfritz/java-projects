#if !defined(AFX_LOCDBRSIRLANEBLOCKAGE_H__6DBF7AAA_13D0_46B0_8BED_2A385C6DF544__INCLUDED_)
#define AFX_LOCDBRSIRLANEBLOCKAGE_H__6DBF7AAA_13D0_46B0_8BED_2A385C6DF544__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRLaneBlockage.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRLaneBlockage recordset

class CLocDbRsIRLaneBlockage : public CRecordset
{
public:
	CLocDbRsIRLaneBlockage(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRLaneBlockage)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRLaneBlockage, CRecordset)
	long	m_OBJECTID;
	CString	m_LANE_BLOCKAGE_ID;
	CString	m_LANE_BLOCKAGE_DESC;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRLaneBlockage)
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

#endif // !defined(AFX_LOCDBRSIRLANEBLOCKAGE_H__6DBF7AAA_13D0_46B0_8BED_2A385C6DF544__INCLUDED_)
