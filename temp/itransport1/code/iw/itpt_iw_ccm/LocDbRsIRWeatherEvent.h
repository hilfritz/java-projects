#if !defined(AFX_LOCDBRSIRWEATHEREVENT_H__F1D7F18A_FD3A_46B1_BB99_3319CC8C99D4__INCLUDED_)
#define AFX_LOCDBRSIRWEATHEREVENT_H__F1D7F18A_FD3A_46B1_BB99_3319CC8C99D4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRWeatherEvent.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRWeatherEvent recordset

class CLocDbRsIRWeatherEvent : public CRecordset
{
public:
	CLocDbRsIRWeatherEvent(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRWeatherEvent)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRWeatherEvent, CRecordset)
	long	m_OBJECTID;
	int		m_WEATHER_EVENT_ID;
	CString	m_WEATHER_EVENT_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRWeatherEvent)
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

#endif // !defined(AFX_LOCDBRSIRWEATHEREVENT_H__F1D7F18A_FD3A_46B1_BB99_3319CC8C99D4__INCLUDED_)
