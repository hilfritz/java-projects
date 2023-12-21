#if !defined(AFX_LOCDBRSIROPINION_H__97F9528E_4018_4D92_8DF1_73778D49F57F__INCLUDED_)
#define AFX_LOCDBRSIROPINION_H__97F9528E_4018_4D92_8DF1_73778D49F57F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIROpinion.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIROpinion recordset

class CLocDbRsIROpinion : public CRecordset
{
public:
	CLocDbRsIROpinion(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIROpinion)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIROpinion, CRecordset)
	long	m_OBJECTID;
	int		m_OPINION_ID;
	CString	m_OPINION_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIROpinion)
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

#endif // !defined(AFX_LOCDBRSIROPINION_H__97F9528E_4018_4D92_8DF1_73778D49F57F__INCLUDED_)
