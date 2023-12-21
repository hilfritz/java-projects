#if !defined(AFX_LOCDBRSFIREAREAPLANCFG_H__0619F07C_EC26_4EB4_AD08_E75E56F5222F__INCLUDED_)
#define AFX_LOCDBRSFIREAREAPLANCFG_H__0619F07C_EC26_4EB4_AD08_E75E56F5222F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsFireareaPlanCfg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsFireareaPlanCfg recordset

class CLocDbRsFireareaPlanCfg : public CRecordset
{
public:
	CLocDbRsFireareaPlanCfg(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsFireareaPlanCfg)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsFireareaPlanCfg, CRecordset)
	long	m_OBJECTID;
	int		m_FIREAREA_ID;
	CString	m_FIRE_PLANT_PLAN;
	CString	m_TRAFFIC_FIRE_PLAN;
	CString	m_DEACT_VD_PLAN;
	CString	m_DEACT_PD_PLAN;
	CString	m_DEACT_EMD_PLAN;
	CString	m_DEACT_VENT_PLAN;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsFireareaPlanCfg)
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

#endif // !defined(AFX_LOCDBRSFIREAREAPLANCFG_H__0619F07C_EC26_4EB4_AD08_E75E56F5222F__INCLUDED_)
