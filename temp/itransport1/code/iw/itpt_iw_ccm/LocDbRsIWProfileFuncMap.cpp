// LocDbRsIWProfileFuncMap.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIWProfileFuncMap.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWProfileFuncMap

IMPLEMENT_DYNAMIC(CLocDbRsIWProfileFuncMap, CRecordset)

CLocDbRsIWProfileFuncMap::CLocDbRsIWProfileFuncMap(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIWProfileFuncMap)
	m_PROFILE_ID = _T("");
	m_FUNC_ID = _T("");
	m_nFields = 2;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIWProfileFuncMap::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIWProfileFuncMap::GetDefaultSQL()
{
	return _T("[IWUSER_PROFILE_FUNC_MAPPING]");
}

void CLocDbRsIWProfileFuncMap::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIWProfileFuncMap)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Text(pFX, _T("[PROFILE_ID]"), m_PROFILE_ID);
	RFX_Text(pFX, _T("[FUNC_ID]"), m_FUNC_ID);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWProfileFuncMap diagnostics

#ifdef _DEBUG
void CLocDbRsIWProfileFuncMap::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIWProfileFuncMap::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
