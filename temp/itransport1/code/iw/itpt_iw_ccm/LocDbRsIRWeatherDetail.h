#if !defined(AFX_LOCDBRSIRWEATHERDETAIL_H__FB4AD8AB_B9C1_4A6B_82A7_2C94D88DCC4A__INCLUDED_)
#define AFX_LOCDBRSIRWEATHERDETAIL_H__FB4AD8AB_B9C1_4A6B_82A7_2C94D88DCC4A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsIRWeatherDetail.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRWeatherDetail recordset

class CLocDbRsIRWeatherDetail : public CRecordset
{
public:
	CLocDbRsIRWeatherDetail(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsIRWeatherDetail)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsIRWeatherDetail, CRecordset)
	long	m_OBJECTID;
	int		m_WEATHER_EVENT_ID;
	int		m_WEATHER_DETAIL_ID;
	CString	m_WEATHER_DETAIL_DESC;
	int		m_DISP_SEQ;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsIRWeatherDetail)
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

#endif // !defined(AFX_LOCDBRSIRWEATHERDETAIL_H__FB4AD8AB_B9C1_4A6B_82A7_2C94D88DCC4A__INCLUDED_)
