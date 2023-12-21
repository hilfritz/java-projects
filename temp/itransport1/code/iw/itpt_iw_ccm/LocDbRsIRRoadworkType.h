#if !defined(AFX_LOCDBRSIRROADWORKTYPE_H__99AC1BB6_6978_469B_859D_E1215E141343__INCLUDED_)
#define AFX_LOCDBRSIRROADWORKTYPE_H__99AC1BB6_6978_469B_859D_E1215E141343__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRRoadworkType.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRRoadworkType recordset

class CLocDbRsIRRoadworkType : public CRecordset
{
public:
	CLocDbRsIRRoadworkType(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRRoadworkType)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRRoadworkType, CRecordset)
	long	m_OBJECTID;
	int		m_RDWK_TYPE_ID;
	CString	m_RDWK_TYPE_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRRoadworkType)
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

#endif // !defined(AFX_LOCDBRSIRROADWORKTYPE_H__99AC1BB6_6978_469B_859D_E1215E141343__INCLUDED_)
