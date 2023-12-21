// LocDbRsRecipientGrpMap.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsRecipientGrpMap.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif
 
/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRecipientGrpMap

IMPLEMENT_DYNAMIC(CLocDbRsRecipientGrpMap, CRecordset)

CLocDbRsRecipientGrpMap::CLocDbRsRecipientGrpMap(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsRecipientGrpMap)
	m_OBJECTID = 0;
	m_GROUP_ID = _T("");
	m_RECIPIENT_NAME = _T("");
	m_nFields = 3;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsRecipientGrpMap::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsRecipientGrpMap::GetDefaultSQL()
{
	return _T("[RECIPIENT_GROUP_MAPPING]");
}

void CLocDbRsRecipientGrpMap::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsRecipientGrpMap)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Text(pFX, _T("[GROUP_ID]"), m_GROUP_ID);
	RFX_Text(pFX, _T("[RECIPIENT_NAME]"), m_RECIPIENT_NAME);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRecipientGrpMap diagnostics

#ifdef _DEBUG
void CLocDbRsRecipientGrpMap::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsRecipientGrpMap::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
