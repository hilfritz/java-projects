// LocDbRsEmasEptMap.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsEmasEptMap.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsEmasEptMap

IMPLEMENT_DYNAMIC(CLocDbRsEmasEptMap, CRecordset)

CLocDbRsEmasEptMap::CLocDbRsEmasEptMap(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsEmasEptMap)
	m_OBJECTID = 0;
	m_EQUIP_ID = _T("");
	m_LINK_ID = 0;
	m_nFields = 3;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsEmasEptMap::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsEmasEptMap::GetDefaultSQL()
{
	return _T("[EMAS_EQUIP_MAPPING]");
}


void CLocDbRsEmasEptMap::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsEmasEptMap)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Text(pFX, _T("[EQUIP_ID]"), m_EQUIP_ID);
	RFX_Long(pFX, _T("[LINK_ID]"), m_LINK_ID);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsEmasEptMap diagnostics

#ifdef _DEBUG
void CLocDbRsEmasEptMap::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsEmasEptMap::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
