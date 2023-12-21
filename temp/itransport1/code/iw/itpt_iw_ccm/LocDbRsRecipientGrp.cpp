// LocDbRsRecipientGrp.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsRecipientGrp.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRecipientGrp

IMPLEMENT_DYNAMIC(CLocDbRsRecipientGrp, CRecordset)

CLocDbRsRecipientGrp::CLocDbRsRecipientGrp(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsRecipientGrp)
	m_OBJECTID = 0;
	m_GROUP_ID = _T("");
	m_GROUP_DESC = _T("");
	m_nFields = 3;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsRecipientGrp::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsRecipientGrp::GetDefaultSQL()
{
	return _T("[RECIPIENT_GROUPS]");
}

void CLocDbRsRecipientGrp::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsRecipientGrp)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Text(pFX, _T("[GROUP_ID]"), m_GROUP_ID);
	RFX_Text(pFX, _T("[GROUP_DESC]"), m_GROUP_DESC);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRecipientGrp diagnostics

#ifdef _DEBUG
void CLocDbRsRecipientGrp::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsRecipientGrp::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
