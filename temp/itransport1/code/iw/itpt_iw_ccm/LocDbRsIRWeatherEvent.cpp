// LocDbRsIRWeatherEvent.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRWeatherEvent.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRWeatherEvent

IMPLEMENT_DYNAMIC(CLocDbRsIRWeatherEvent, CRecordset)

CLocDbRsIRWeatherEvent::CLocDbRsIRWeatherEvent(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRWeatherEvent)
	m_OBJECTID = 0;
	m_WEATHER_EVENT_ID = 0;
	m_WEATHER_EVENT_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRWeatherEvent::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRWeatherEvent::GetDefaultSQL()
{
	return _T("[IR_WEATHER_EVENT]");
}

void CLocDbRsIRWeatherEvent::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRWeatherEvent)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[WEATHER_EVENT_ID]"), m_WEATHER_EVENT_ID);
	RFX_Text(pFX, _T("[WEATHER_EVENT_DESC]"), m_WEATHER_EVENT_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRWeatherEvent diagnostics

#ifdef _DEBUG
void CLocDbRsIRWeatherEvent::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRWeatherEvent::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
