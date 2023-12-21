// LocDbRsZone.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsZone.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsZone

IMPLEMENT_DYNAMIC(CLocDbRsZone, CRecordset)

CLocDbRsZone::CLocDbRsZone(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsZone)
	m_ID = 0;
	m_ZONE_ID = 0;
	m_ZONE_DESC = _T("");
	m_nFields = 3;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsZone::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsZone::GetDefaultSQL()
{
	return _T("[ZONE]");
}

void CLocDbRsZone::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsZone)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[ID]"), m_ID);
	RFX_Long(pFX, _T("[ZONE_ID]"), m_ZONE_ID);
	RFX_Text(pFX, _T("[ZONE_DESC]"), m_ZONE_DESC);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsZone diagnostics

#ifdef _DEBUG
void CLocDbRsZone::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsZone::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
