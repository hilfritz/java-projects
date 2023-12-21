// LocDbRsZoneCoverage.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsZoneCoverage.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsZoneCoverage

IMPLEMENT_DYNAMIC(CLocDbRsZoneCoverage, CRecordset)

CLocDbRsZoneCoverage::CLocDbRsZoneCoverage(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsZoneCoverage)
	m_ID = 0;
	m_COVERING_ZONE = 0;
	m_COVERED_ZONE = 0;
	m_nFields = 3;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsZoneCoverage::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsZoneCoverage::GetDefaultSQL()
{
	return _T("[ZONE_COVERAGE]");
}

void CLocDbRsZoneCoverage::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsZoneCoverage)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[ID]"), m_ID);
	RFX_Long(pFX, _T("[COVERING_ZONE]"), m_COVERING_ZONE);
	RFX_Long(pFX, _T("[COVERED_ZONE]"), m_COVERED_ZONE);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsZoneCoverage diagnostics

#ifdef _DEBUG
void CLocDbRsZoneCoverage::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsZoneCoverage::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
