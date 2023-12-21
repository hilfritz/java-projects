#if !defined(AFX_LOCDBRSIRROADSTATE_H__E9C2E9E3_9DF7_4B5A_B7FC_C267A3D603AD__INCLUDED_)
#define AFX_LOCDBRSIRROADSTATE_H__E9C2E9E3_9DF7_4B5A_B7FC_C267A3D603AD__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRRoadState.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRRoadState recordset

class CLocDbRsIRRoadState : public CRecordset
{
public:
	CLocDbRsIRRoadState(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRRoadState)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRRoadState, CRecordset)
	long	m_OBJECTID;
	int		m_ROAD_STATE_ID;
	CString	m_ROAD_STATE_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRRoadState)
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

#endif // !defined(AFX_LOCDBRSIRROADSTATE_H__E9C2E9E3_9DF7_4B5A_B7FC_C267A3D603AD__INCLUDED_)
