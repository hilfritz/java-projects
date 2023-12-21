// LocDbRsIRWeatherDetail.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRWeatherDetail.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRWeatherDetail

IMPLEMENT_DYNAMIC(CLocDbRsIRWeatherDetail, CRecordset)

CLocDbRsIRWeatherDetail::CLocDbRsIRWeatherDetail(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRWeatherDetail)
	m_OBJECTID = 0;
	m_WEATHER_EVENT_ID = 0;
	m_WEATHER_DETAIL_ID = 0;
	m_WEATHER_DETAIL_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 5;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRWeatherDetail::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRWeatherDetail::GetDefaultSQL()
{
	return _T("[IR_WEATHER_DETAIL]");
}

void CLocDbRsIRWeatherDetail::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRWeatherDetail)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[WEATHER_EVENT_ID]"), m_WEATHER_EVENT_ID);
	RFX_Int(pFX, _T("[WEATHER_DETAIL_ID]"), m_WEATHER_DETAIL_ID);
	RFX_Text(pFX, _T("[WEATHER_DETAIL_DESC]"), m_WEATHER_DETAIL_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRWeatherDetail diagnostics

#ifdef _DEBUG
void CLocDbRsIRWeatherDetail::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRWeatherDetail::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
