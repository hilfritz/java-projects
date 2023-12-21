// LocDbRsSasiDetMap.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsSasiDetMap.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsSasiDetMap

IMPLEMENT_DYNAMIC(CLocDbRsSasiDetMap, CRecordset)

CLocDbRsSasiDetMap::CLocDbRsSasiDetMap(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsSasiDetMap)
	m_OBJECTID = 0;
	m_REGION_NAME = _T("");
	m_SA_NO = 0;
	m_SI_NO = 0;
	m_SITE_SEQ = 0;
	m_SITE_ID = 0;
	m_DET_ID = 0;
	m_LINK_ID = 0;
	m_nFields = 8;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsSasiDetMap::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsSasiDetMap::GetDefaultSQL()
{
	return _T("[SASI_DET_MAPPING]");
}

void CLocDbRsSasiDetMap::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsSasiDetMap)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Text(pFX, _T("[REGION_NAME]"), m_REGION_NAME);
	RFX_Int(pFX, _T("[SA_NO]"), m_SA_NO);
	RFX_Int(pFX, _T("[SI_NO]"), m_SI_NO);
	RFX_Int(pFX, _T("[SITE_SEQ]"), m_SITE_SEQ);
	RFX_Long(pFX, _T("[SITE_ID]"), m_SITE_ID);
	RFX_Int(pFX, _T("[DET_ID]"), m_DET_ID);
	RFX_Long(pFX, _T("[LINK_ID]"), m_LINK_ID);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsSasiDetMap diagnostics

#ifdef _DEBUG
void CLocDbRsSasiDetMap::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsSasiDetMap::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
