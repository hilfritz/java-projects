// LocDbRsRegion.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsRegion.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRegion

IMPLEMENT_DYNAMIC(CLocDbRsRegion, CRecordset)

CLocDbRsRegion::CLocDbRsRegion(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsRegion)
	m_OBJECTID = 0;
	m_SITE_ID = 0;
	m_SS_NO = 0;
	m_REGION_NAME = _T("");
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsRegion::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsRegion::GetDefaultSQL()
{
	return _T("[REGION]");
}

void CLocDbRsRegion::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsRegion)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Long(pFX, _T("[SITE_ID]"), m_SITE_ID);
	RFX_Int(pFX, _T("[SS_NO]"), m_SS_NO);
	RFX_Text(pFX, _T("[REGION_NAME]"), m_REGION_NAME);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRegion diagnostics

#ifdef _DEBUG
void CLocDbRsRegion::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsRegion::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
