#if !defined(AFX_LOCDBRSIROBSTACLETYPE_H__F27B9279_9A1A_4695_960E_8C84A5303267__INCLUDED_)
#define AFX_LOCDBRSIROBSTACLETYPE_H__F27B9279_9A1A_4695_960E_8C84A5303267__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRObstacleType.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRObstacleType recordset

class CLocDbRsIRObstacleType : public CRecordset
{
public:
	CLocDbRsIRObstacleType(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRObstacleType)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRObstacleType, CRecordset)
	long	m_OBJECTID;
	int		m_OBSTACLE_TYPE_ID;
	CString	m_OBSTACLE_TYPE_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRObstacleType)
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

#endif // !defined(AFX_LOCDBRSIROBSTACLETYPE_H__F27B9279_9A1A_4695_960E_8C84A5303267__INCLUDED_)
